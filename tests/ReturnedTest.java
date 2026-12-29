package com.powerfulhimchan.sword;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;
import static com.powerfulhimchan.sword.Returned.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;
import static com.powerfulhimchan.sword.DoNotAnswer.End;
import static com.powerfulhimchan.sword.BorrowedName.Outcome;

final class ReturnedTest {
    private static final Set<String> art = new HashSet<>(), variants = new HashSet<>();
    private static final EnumSet<Grade> grades = EnumSet.noneOf(Grade.class);
    private static int inputs, results;

    private static SecondMinu copy(OpeningStory story, SecondMinu s) {
        SecondMinu v = SecondMinu.restore(story, s.save());
        assert v != null && v.save().equals(s.save()) : s.save();
        assert v.card().text.equals(s.card().text) && v.card().image.equals(s.card().image);
        assert v.duration() == s.duration();
        return v;
    }

    private static void read(OpeningStory story, SecondMinu s) {
        Outcome entry = s.scene20().outcome();
        End last = s.scene21().end();
        boolean post = entry == Outcome.FOLLOW_BOAT;
        boolean tied = story.beat == LOOP_SPLIT || story.beat == LOOP_LOST || story.beat == SKIFF_LATE;
        boolean boatman = story.beat == BEACON_HILL || story.beat == BEACON_TREEWAY;
        boolean movedKey = false, freed = false, identified = false, tookChild = false;
        for (int i = 0; ; i++) {
            assert i < 85 : s.save();
            art.add(s.card().image);
            assert !s.card().text.isBlank();
            String line = s.card().text;
            if (line.contains("쇳조각에 꽃잎 무늬")) assert last == End.STALL;
            if (line.contains("철용 아저씨 장식")) assert story.hasGuardBadge();
            if (line.contains("인계 기록엔")) assert entry == Outcome.SOUND_KEY
                    && s.scene21().finding() == DoNotAnswer.Finding.RIGHT;
            if (line.contains("이름이랑 대조")) assert s.scene22().grade() == Grade.HIDDEN;
            if (line.contains("열쇠") && (line.contains("만복") || line.contains("발치로"))) movedKey = true;
            if (line.contains("줄질 소리가 멎었다")) assert movedKey : s.save();
            if (line.contains("매듭을 풀어 주며")) freed = true;
            if (line.contains("손목에 흰 천")) {
                assert post && s.scene21().finding() == DoNotAnswer.Finding.RIGHT;
                identified = true;
            }
            if (line.contains("아이를 민우에게 안겨")) tookChild = true;
            if (line.contains("빈 배를 물가에")) assert !boatman && last == End.RIVER;
            if (line.contains("제 동생도 저 안에")) assert story.beat == SHED_RESCUE && entry == Outcome.ALLEY;
            if (line.contains("이 아저씨랑 같이 널 찾으러")) assert last == End.BRIDGE
                    && (story.beat == THREAD_UP || story.beat == SCRAP_RESCUE);
            if (s.choosing() && post) {
                assert freed == tied : s.save();
                assert identified == (s.scene21().finding() == DoNotAnswer.Finding.RIGHT);
            }
            if (s.choosing() && entry == Outcome.REFUGE && last == End.BLOCKED)
                assert tookChild == boatman;
            if (s.duration() != 0 || s.finished()) return;
            s.next();
        }
    }

    static void run(OpeningStory story, SecondMinu prior, String previous) {
        inputs++;
        boolean sample = variants.add(prior.save() + story.hasGuardBadge());
        SecondMinu s = copy(story, prior);
        s.start22(story);
        if (sample) {
            SecondMinu back = copy(story, s);
            assert back.rewind() && back.save().equals(previous);
            assert SecondMinu.restore(story, prior.save() + "|0:0:NONE:CALL") == null;
        }
        read(story, s);
        if (!s.playing()) {
            choices(story, s, sample);
            return;
        }
        boolean file = s.scene22().trial() == Trial.FILE;
        assert s.duration() == (file ? 8000 : 5000);
        for (int amount : file ? new int[]{0,59,60,80,81,100} : new int[]{0,75,100}) {
            SecondMinu v = copy(story, s);
            v.scene22().rub(amount);
            if (sample) v = copy(story, v);
            v.scene22().stop();
            assert v.scene22().grade() == (file ? amount < 60 ? Grade.LIGHT : amount > 80 ? Grade.ERASED : Grade.HIDDEN
                    : amount == 100 ? Grade.FREE : Grade.HELD);
            read(story, v);
            choices(story, v, sample);
        }
    }

    private static void choices(OpeningStory story, SecondMinu s, boolean sample) {
        assert s.choosing() && s.duration() == 5000 && !s.label(0).equals(s.label(1));
        String state = s.save();
        grades.add(s.scene22().grade());
        EnumSet<Result22> seen = EnumSet.noneOf(Result22.class);
        for (int i = 0; i < 3; i++) {
            s.choose(i);
            assert seen.add(s.scene22().result());
            if (sample) copy(story, s);
            read(story, s);
            assert s.finished() && !s.choosing() && !s.playing();
            if (sample) ErasedTest.run(story, s, state);
            if (sample) copy(story, s);
            assert s.rewind() && state.equals(s.save());
            results++;
        }
    }

    static void verify(OpeningStory story) {
        ErasedTest.verify(story);
        assert grades.equals(EnumSet.allOf(Grade.class)) : grades;
        for (int i = 0; i < SHORTCUTS.length; i++) {
            SecondMinu s = Returned.preview(story, i);
            assert s.in22();
            copy(story, s);
            assert s.card().image.equals(switch (i) {
                case 0 -> "back-forge-1.webp";
                case 1 -> "back-alleys-1.webp";
                case 2 -> "back-bridge-1.webp";
                case 3 -> "echo-finish-8.webp";
                case 5 -> "back-post-1.webp";
                case 4 -> "back-shop-1.webp";
                case 6 -> "back-alleys-7.webp";
                default -> throw new AssertionError(i);
            }) : i + " " + s.save() + " " + s.card().image;
            read(story, s);
            assert s.scene22().trial() == (i == 1 ? Trial.SLIP : i == 4 ? Trial.FILE : Trial.NONE) : s.save();
        }
        for (String name : art) assert Files.isRegularFile(Path.of("app/src/main/assets", name)) : name;
        System.out.printf("PASS scene 22: %d inputs, %d distinct states, %d results, %d cuts, %d shortcuts%n",
                inputs, variants.size(), results, art.size(), SHORTCUTS.length);
    }
}
