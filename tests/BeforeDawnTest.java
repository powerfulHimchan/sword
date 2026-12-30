package com.powerfulhimchan.sword;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;
import static com.powerfulhimchan.sword.BeforeDawn.Destination.*;
import static com.powerfulhimchan.sword.Erased.Path.*;
import static com.powerfulhimchan.sword.RollCall.Mark.*;
import static com.powerfulhimchan.sword.BorrowedName.Outcome.SOUND_KEY;

final class BeforeDawnTest {
    private static final Set<String> cuts = new HashSet<>(), cases = new HashSet<>(), outputs = new HashSet<>(), edges = new HashSet<>();
    private static int inputs, results, roundTrips;
    private static void check(SecondMinu s, BeforeDawn d) {
        String image = d.card().image, text = d.card().text;
        assert !text.isBlank() : d.save();
        assert Files.isRegularFile(java.nio.file.Path.of("app/src/main/assets", image)) : image;
        cuts.add(image);
        if (image.equals("dawn-injured.webp")) assert s.scene23().result() == CAPTAIN &&
                (s.scene24().choice() == 2 || s.scene24().mark() == TIMEOUT);
        if (image.equals("dawn-captain.webp")) assert s.scene23().result() == CAPTAIN &&
                s.scene24().choice() != 2 && s.scene24().mark() != TIMEOUT;
        if (image.equals("dawn-sword.webp")) assert s.decision() != SecondMinu.Decision.ESCAPE &&
                s.scene23().result() == CHILDREN && s.scene20().outcome() == SOUND_KEY && s.scene24().choice() == 0;
        if (image.equals("dawn-tag.webp")) assert s.scene23().result() == CHASE;
        if (image.equals("dawn-kim.webp")) assert s.scene23().result() == PASSAGE && s.scene24().choice() == 0;
        if (image.equals("dawn-stamp.webp")) assert (s.scene23().result() == SMITH || s.scene23().result() == TAKEN)
                && s.scene24().choice() == 1;
        if (text.contains("연우")) assert s.scene23().result() == MOTHER && s.scene24().mark() == RIGHT : text;
        if (text.contains("쪽지는 아이") || text.contains("아이들은 쪽지")) assert s.scene23().result() == CHILDREN
                && s.scene20().outcome() == SOUND_KEY && s.decision() != SecondMinu.Decision.ESCAPE;
    }
    private static void edge(String a, String b) {
        if (!a.equals(b) && (a.startsWith("dawn-") || b.startsWith("dawn-"))) edges.add(a + "\t" + b);
    }
    private static void walk(SecondMinu s, BeforeDawn d) {
        for (int i = 0; ; i++) {
            assert i < 65 : d.save();
            check(s, d);
            if (d.choosing() || d.finished()) return;
            if (d.chapterTitle()) {
                assert d.duration() == 0 && d.destination() != BeforeDawn.Destination.NONE;
                assert d.card().text.equals(d.chapterTitleText());
            }
            String current = d.card().image;
            d.next();
            edge(current, d.card().image);
        }
    }
    private static SecondMinu copy(OpeningStory story, SecondMinu s) {
        SecondMinu r = SecondMinu.restore(story, s.save());
        assert r != null && r.in25() && r.save().equals(s.save()) : s.save();
        assert r.card().image.equals(s.card().image) && r.card().text.equals(s.card().text);
        assert r.choosing() == s.choosing() && r.finished() == s.finished() && r.duration() == s.duration();
        assert r.scene25().chapterTitle() == s.scene25().chapterTitle();
        roundTrips++;
        return r;
    }
    static void run(OpeningStory story, SecondMinu prior) {
        inputs++;
        String key = story.beat + "/" + prior.route + "/" + prior.decision() + "/" + prior.result() + "/"
                + prior.scene20().outcome() + "/" + prior.scene21().end() + "/" + prior.scene22().result() + "/"
                + prior.scene22().grade() + "/" + prior.scene23().result() + "/" + prior.scene24().choice() + "/"
                + prior.scene24().mark() + "/" + prior.card().image;
        BeforeDawn d = new BeforeDawn(story, prior);
        edge(prior.card().image, d.card().image);
        walk(prior, d);
        assert d.choosing() && d.duration() == 5000 && !d.label(0).isBlank() && !d.label(0).equals(d.label(1));
        String back = d.save();
        for (int i = 0; i < 3; i++) {
            String current = d.card().image;
            d.choose(i);
            edge(current, d.card().image);
            walk(prior, d);
            assert d.finished() && d.chapterIntro() && d.destination() != BeforeDawn.Destination.NONE && d.choice() == i;
            if (i == 0) assert d.destination() == OLD_FERRY;
            if (i == 1) assert d.destination() == EAST_GATE;
            assert d.card().image.equals(d.destination() == OLD_FERRY ? "dawn-ferry.webp" : "dawn-east.webp");
            outputs.add(prior.route + "/" + prior.scene23().result() + "/" + prior.scene24().choice() + "/" + prior.scene24().mark() + "/" + i + "/" + d.destination());
            assert d.rewind() && d.save().equals(back) && d.destination() == BeforeDawn.Destination.NONE;
            results++;
        }
        if (cases.add(key)) {
            String legacy = prior.save();
            SecondMinu s = SecondMinu.restore(story, legacy);
            assert s != null && !s.in25() && s.finished() && s.save().equals(legacy);
            s.start25(story);
            copy(story, s);
            assert SecondMinu.restore(story, legacy + "|0:0") == null;
            assert SecondMinu.restore(story, legacy + "|999:-1") == null;
            while (!s.choosing()) s.next();
            String choice = s.save();
            for (int i = 0; i <= 2; i++) {
                SecondMinu v = copy(story, s);
                v.choose(i);
                while (!v.finished()) v.next();
                assert copy(story, v).rewind();
                assert v.rewind() && v.save().equals(choice);
            }
            // Rewind from the entry to scene 25 must return to exactly the
            // real preceding choice, without removing the earlier route history.
            SecondMinu e = SecondMinu.restore(story, legacy);
            SecondMinu oldRewind = SecondMinu.restore(story, legacy);
            assert oldRewind.rewind();
            e.start25(story);
            assert e.rewind() && e.save().equals(oldRewind.save());
        }
    }
    static void verify(OpeningStory story) {
        for (int i = 0; i < BeforeDawn.SHORTCUTS.length; i++) {
            SecondMinu s = BeforeDawn.preview(story, i);
            assert s.in25() : i;
            while (!s.choosing()) { copy(story, s); s.next(); }
            for (int j = 0; j < 3; j++) {
                SecondMinu v = copy(story, s);
                v.choose(j);
                while (!v.finished()) { copy(story, v); v.next(); }
                copy(story, v);
            }
        }
        for (String name : new String[]{"fork","ferry","east","tag","children","bridge","stamp","captain","injured","kim","sword"})
            assert cuts.contains("dawn-" + name + ".webp") : name;
        assert inputs > 100000 && results == inputs * 3 && outputs.size() > 100;
        String audit = System.getProperty("sword.dawnAudit");
        if (audit != null) {
            try { Files.write(Path.of(audit), edges.stream().sorted().toList()); }
            catch (java.io.IOException e) { throw new AssertionError(e); }
        }
        System.out.printf("PASS scene 25: %,d scene-24 endpoints, %,d results, %,d distinct contexts, %,d restore checks, %d route outcomes, %d art cuts, %d shortcuts%n",
                inputs, results, cases.size(), roundTrips, outputs.size(), cuts.size(), BeforeDawn.SHORTCUTS.length);
    }
}
