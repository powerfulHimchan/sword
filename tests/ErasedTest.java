package com.powerfulhimchan.sword;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;
import static com.powerfulhimchan.sword.Erased.*;
import static com.powerfulhimchan.sword.Returned.Result22;
import static com.powerfulhimchan.sword.Returned.Grade;
import static com.powerfulhimchan.sword.DoNotAnswer.End;
import static com.powerfulhimchan.sword.BorrowedName.Outcome;

final class ErasedTest {
    private static final Set<String> images = new HashSet<>(), variants = new HashSet<>();
    private static final EnumSet<Mark> marks = EnumSet.noneOf(Mark.class);
    private static final EnumSet<Erased.Path> endings = EnumSet.noneOf(Erased.Path.class);
    private static int results;

    private static SecondMinu copy(OpeningStory story, SecondMinu s) {
        SecondMinu v = SecondMinu.restore(story, s.save());
        assert v != null && v.save().equals(s.save()) : s.save();
        assert v.card().text.equals(s.card().text) && v.card().image.equals(s.card().image);
        assert v.duration() == s.duration();
        return v;
    }

    static void run(OpeningStory story, SecondMinu prior, String previous) {
        String key = prior.save() + "/" + story.hasGuardBadge();
        if (!variants.add(key)) return;
        SecondMinu s = copy(story, prior);
        s.start23(story);
        SecondMinu back = copy(story, s);
        assert back.rewind() && back.save().equals(previous) : previous;
        assert SecondMinu.restore(story, prior.save() + "|0:3:SAFE:NONE") == null;
        assert SecondMinu.restore(story, prior.save() + "|0:0:NONE:TAKEN") == null;
        read(story, s);
        if (!s.playing()) {
            choices(story, s);
            return;
        }
        boolean wall = s.scene23().task() == Task.WALL;
        assert s.duration() == (wall ? 8000 : 10000);
        if (wall) {
            for (int i = -1; i <= 2; i++) {
                SecondMinu v = copy(story, s);
                v.scene23().answer(i);
                assert v.scene23().mark() == (i == 2 ? Mark.FOUND : Mark.MISSED);
                read(story, v);
                choices(story, v);
            }
        } else {
            for (int step = 0; step < 3; step++) {
                s = copy(story, s);
                assert s.playing() && s.scene23().step() == step;
                images.add(s.card().image);
                int dark = switch (s.card().image) {
                    case "gone-hide-2.webp", "gone-hide-3.webp", "gone-hide-6.webp" -> 0;
                    case "gone-hide-1.webp", "gone-hide-4.webp", "gone-hide-5.webp" -> 1;
                    default -> throw new AssertionError(s.save());
                };
                for (int i : new int[]{-1,1-dark}) {
                    SecondMinu v = copy(story, s);
                    v.scene23().answer(i);
                    assert v.scene23().mark() == Mark.SEEN;
                    read(story, v);
                    choices(story, v);
                }
                s.scene23().answer(dark);
            }
            assert s.scene23().mark() == Mark.SAFE;
            read(story, s);
            choices(story, s);
        }
    }

    private static void read(OpeningStory story, SecondMinu s) {
        Grade grade = s.scene22().grade();
        Result22 arrival = s.scene22().result();
        for (int i = 0; ; i++) {
            assert i < 85 : s.save();
            images.add(s.card().image);
            String line = s.card().text;
            assert !line.isBlank();
            if (line.contains("흙 자국 두 줄")) assert s.card().image.equals("cart-trace-wet.webp");
            if (line.contains("계단이 없는 강 쪽 길")) assert s.card().image.equals("cart-trace-shore.webp");
            if (line.contains("김도현")) assert grade == Grade.HIDDEN;
            if (line.contains("내가…… 지워")) assert grade == Grade.ERASED;
            if (line.contains("혹시…… 아버지")) assert s.scene21().end() == End.DENY;
            if (line.contains("우리 아버지")) assert arrival == Result22.BOY && grade != Grade.NONE;
            if (line.contains("흰 천")) assert s.scene21().finding() == DoNotAnswer.Finding.RIGHT;
            if (line.contains("느슨하게")) assert story.beat == OpeningStory.Beat.THREAD_UP;
            if (line.contains("뻑뻑해")) assert arrival != Result22.OPENED;
            if (line.contains("서진이요")) assert s.scene20().outcome() == Outcome.FOLLOW_BOAT;
            if (s.playing() || s.choosing() || s.finished()) return;
            s.next();
        }
    }

    private static void choices(OpeningStory story, SecondMinu s) {
        assert s.choosing() && s.duration() == 5000 && !s.label(0).equals(s.label(1)) : s.save();
        marks.add(s.scene23().mark());
        String state = copy(story, s).save();
        EnumSet<Erased.Path> seen = EnumSet.noneOf(Erased.Path.class);
        for (int i = 0; i < 3; i++) {
            s.choose(i);
            assert seen.add(s.scene23().result());
            endings.add(s.scene23().result());
            read(story, s);
            assert s.finished() && !s.choosing() && !s.playing();
            RollCallTest.run(story, s, state);
            SecondMinu restored = copy(story, s);
            assert restored.rewind() && state.equals(restored.save());
            assert s.rewind() && state.equals(s.save());
            results++;
        }
    }

    static void verify(OpeningStory story) {
        RollCallTest.verify(story);
        assert marks.equals(EnumSet.allOf(Mark.class)) : marks;
        assert endings.size() == Erased.Path.values().length - 1 : endings;
        for (int i = 0; i < SHORTCUTS.length; i++) {
            SecondMinu s = copy(story, Erased.preview(story, i));
            assert s.in23();
            assert s.scene22().result() == switch (i) {
                case 0, 1 -> Result22.BLOCK;
                case 2 -> Result22.RETURN;
                case 3 -> Result22.PURSUE;
                case 4, 5, 6 -> Result22.BOY;
                case 7 -> Result22.CHEST;
                case 8 -> Result22.SIGNAL;
                case 9 -> Result22.WARNING;
                default -> Result22.CALL;
            } : i + " " + s.save();
            read(story, s);
            if (i == 8 || i == 9) assert s.scene23().task() == Task.ESCAPE;
        }
        for (String name : images) assert Files.isRegularFile(Path.of("app/src/main/assets", name)) : name;
        System.out.printf("PASS scene 23: %d entry states, %d outcomes, %d cuts, %d shortcuts%n",
                variants.size(), results, images.size(), SHORTCUTS.length);
    }
}
