package com.powerfulhimchan.sword;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;
import static com.powerfulhimchan.sword.Returned.*;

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

    private static void read(SecondMinu s) {
        for (int i = 0; ; i++) {
            assert i < 85 : s.save();
            art.add(s.card().image);
            assert !s.card().text.isBlank();
            if (s.card().text.contains("손목에 흰 천")) assert s.scene21().finding() == DoNotAnswer.Finding.RIGHT;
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
        read(s);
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
            read(v);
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
            read(s);
            assert s.finished() && !s.choosing() && !s.playing();
            if (sample) copy(story, s);
            assert s.rewind() && state.equals(s.save());
            results++;
        }
    }

    static void verify(OpeningStory story) {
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
                default -> s.card().image;
            }) : i + " " + s.save() + " " + s.card().image;
            read(s);
            assert s.scene22().trial() == (i == 1 ? Trial.SLIP : i == 4 ? Trial.FILE : Trial.NONE) : s.save();
        }
        for (String name : art) assert Files.isRegularFile(Path.of("app/src/main/assets", name)) : name;
        System.out.printf("PASS scene 22: %d inputs, %d distinct states, %d results, %d cuts, %d shortcuts%n",
                inputs, variants.size(), results, art.size(), SHORTCUTS.length);
    }
}
