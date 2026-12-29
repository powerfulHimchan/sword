package com.powerfulhimchan.sword;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;
import static com.powerfulhimchan.sword.SecondMinu.*;
import static com.powerfulhimchan.sword.DoNotAnswer.*;
import static com.powerfulhimchan.sword.DoNotAnswer.Task.*;

final class DoNotAnswerTest {
    private static int entries, paths, checks;
    private static final Set<String> art = new HashSet<>(), variants = new HashSet<>();
    private static final EnumSet<Beat> starts = EnumSet.noneOf(Beat.class);
    private static final EnumSet<Task> tests = EnumSet.noneOf(Task.class);
    private static SecondMinu resume(OpeningStory story, SecondMinu s) {
        String state = s.save();
        SecondMinu copy = restore(story, state);
        assert copy != null && copy.in21() && copy.save().equals(state) : state;
        assert copy.card().image.equals(s.card().image) && copy.card().text.equals(s.card().text);
        assert copy.duration() == s.duration();
        return copy;
    }

    static void run(OpeningStory story, SecondMinu prior, String previousPrompt) {
        entries++;
        starts.add(story.beat);
        boolean sample = variants.add(prior.save());
        SecondMinu s = restore(story, prior.save());
        assert s.finished() && s.in20() && !s.in21();
        s.start21(story);
        if (sample) {
            assert restore(story, previousPrompt + "|0:NONE:NONE") == null;
            assert restore(story, prior.save() + "|0:RIGHT:NONE") == null;
            assert restore(story, prior.save() + "|0:NONE:CALL") == null;
            assert restore(story, prior.save() + "|0:READ:NONE") == null;
            SecondMinu back = resume(story, s);
            assert back.rewind() && back.save().equals(previousPrompt);
        }
        advance(story, s, sample);
        Task task = s.scene21().task();
        if (task == NONE) {
            choices(story, s, previousPrompt, sample);
            return;
        }
        checks++;
        tests.add(task);
        if (task == DOCUMENT) {
            assert prior.scene20().outcome() == BorrowedName.Outcome.SOUND_KEY;
            assert s.duration() == 5000;
            s.scene21().answer(1);
            assert s.scene21().task() == DOCUMENT;
            s.scene21().answer(-1);
            s = resume(story, s);
            assert s.scene21().task() == RECALL && s.duration() == 5000;
            tests.add(RECALL);
        } else {
            assert s.duration() == 8000;
            if (task == FLOOR) assert prior.decision() == Decision.STAIRS;
            if (task == GUARDS) {
                assert prior.scene20().outcome() == BorrowedName.Outcome.FOLLOW_BOAT;
                assert s.card().image.equals("echo-finish-4.webp");
                assert s.card().text.contains("손목");
            }
        }
        for (int pick = -1; pick <= 2; pick++) {
            SecondMinu copy = resume(story, s);
            copy.scene21().answer(pick);
            assert copy.scene21().finding() == (pick < 0 ? Finding.LATE : pick == 1 ? Finding.RIGHT : Finding.WRONG);
            assert !copy.playing();
            if (task == GUARDS) {
                String first = pick == 1 ? "echo-finish-5.webp" : "echo-return.webp";
                assert first.equals(copy.card().image);
            }
            boolean voice = advance(story, copy, sample);
            assert voice == (task == FLOOR);
            choices(story, copy, previousPrompt, sample);
        }
    }

    private static boolean advance(OpeningStory story, SecondMinu s, boolean sample) {
        boolean voice = false, sawPorter = false;
        for (int n = 0; s.duration() == 0; n++) {
            assert n < 80 && !s.finished();
            check(s);
            String text = s.card().text;
            assert !text.equals("사람이 들어 있어?");
            if (s.card().image.equals("echo-porter.webp")) sawPorter = text.contains("흰 천");
            if (text.contains("철용이 아이를 안은 채")) assert s.card().image.equals("echo-lift.webp");
            if (text.contains("행인이 두 팔을")) assert s.card().image.equals("echo-passerby.webp");
            if (text.contains("뱃사공이 아이를 받아")) assert s.card().image.equals("echo-boarding.webp");
            if (text.equals("안에 사람들이 있어?")) {
                voice = true;
                assert s.card().kind == TextKind.THOUGHT && s.card().speaker == Speaker.MINU;
            }
            if (text.contains("느슨하게 해 주고")) assert story.beat == THREAD_UP;
            if (text.contains("제 동생이에요!")) assert story.beat == SHED_RESCUE;
            if (text.contains("열두 자루, 나무패") || text.contains("옷도 여섯 벌")) assert s.scene21().finding() == Finding.RIGHT;
            if (text.contains("서진이라는 아이")) assert story.beat != RUSE_GUARD;
            if (s.route == Route.DOCK) {
                if (s.card().speaker == Speaker.SODAM) assert story.beat == LOOP_LAND || story.beat == LOOP_WAIT || story.beat == SHED_RESCUE;
                if (story.beat == LOOP_SPLIT || story.beat == LOOP_LOST || story.beat == SKIFF_LATE)
                    assert !text.contains("손을 들려다") && !text.contains("소담아");
            }
            if (sample) resume(story, s);
            s.next();
        }
        check(s);
        if (s.scene21().task() == GUARDS) assert sawPorter;
        return voice;
    }

    private static void check(SecondMinu s) {
        assert !s.card().text.isBlank() && !s.card().image.contains("null");
        art.add(s.card().image);
    }
    private static void choices(OpeningStory story, SecondMinu s, String previousPrompt, boolean sample) {
        assert s.choosing() && s.duration() == 5000 && !s.label(0).equals(s.label(1));
        String before = s.save();
        EnumSet<End> results = EnumSet.noneOf(End.class);
        for (int i = 0; i < 3; i++) {
            s.choose(i);
            assert s.finished() && s.duration() == 0 && results.add(s.scene21().end());
            ReturnedTest.run(story, s, before);
            check(s);
            String image = s.card().image;
            if (s.scene21().end() == End.BRIDGE) {
                boolean friend = story.beat == THREAD_UP || story.beat == SCRAP_RESCUE;
                assert image.equals(friend ? "echo-finish-9.webp" : "echo-finish-7.webp");
            }
            if (s.scene21().end() == End.RIVER && s.label(1).contains("배를 확인")) {
                boolean boatman = story.beat == BEACON_HILL || story.beat == BEACON_TREEWAY;
                assert image.equals(boatman ? "echo-boatman.webp" : "echo-finish-8.webp");
            }
            if (s.scene21().end() == End.DENY) assert image.equals("echo-paper.webp");
            if (sample) {
                SecondMinu restored = resume(story, s);
                assert restored.rewind() && restored.save().equals(before);
                assert restored.rewind() && restored.save().equals(previousPrompt);
            }
            assert s.rewind() && before.equals(s.save());
            paths++;
        }
    }
    static void verify(OpeningStory story) {
        ReturnedTest.verify(story);
        assert entries == 48540 && starts.size() == 41 && paths == (entries + checks*3)*3;
        assert tests.equals(EnumSet.of(FLOOR, DOCUMENT, RECALL, GUARDS));
        for (int i = 0; i < SHORTCUTS.length; i++) {
            SecondMinu s = DoNotAnswer.preview(story, i);
            assert s.in21();
            advance(story, s, true);
            assert s.scene21().task() == switch(i) {
                case 0 -> FLOOR;
                case 5 -> DOCUMENT;
                case 7 -> GUARDS;
                default -> NONE;
            };
        }
        assert hit(FLOOR,.5f,.87f)==1 && hit(FLOOR,.5f,.52f)==0 && hit(FLOOR,.941f,.65f)==2;
        assert hit(FLOOR,.5f,.64f)==1 && hit(FLOOR,.39f,.72f)==1 && hit(FLOOR,.63f,.73f)==1;
        assert hit(FLOOR,.50f,.43f)==0 && hit(FLOOR,.90f,.58f)==2 && hit(FLOOR,.85f,.72f)==1;
        assert hit(GUARDS,.2f,.54f)==0 && hit(GUARDS,.53f,.8f)==1 && hit(GUARDS,.83f,.45f)==2;
        // Sample the actual elbow, wrap, fist and the two adjacent unwrapped wrists.
        assert hit(GUARDS, .325f, .49f)==1 && hit(GUARDS,.45f,.45f)==1 && hit(GUARDS,.56f,.38f)==1;
        assert hit(GUARDS, .33f, .66f)==0 && hit(GUARDS,.74f,.66f)==2;
        for (Task task : tests) assert hit(task,-.1f,.8f)==-1 && hit(task,.5f,1.01f)==-1;
        for (String name : art) assert Files.isRegularFile(Path.of("app/src/main/assets",name)) : name;
        System.out.printf("PASS scene 21: %d entries from %d origins, %d timed trials, %d results, %d unique saves, %d images, %d shortcuts%n",
                entries,starts.size(),checks,paths,variants.size(),art.size(),SHORTCUTS.length);
    }
}
