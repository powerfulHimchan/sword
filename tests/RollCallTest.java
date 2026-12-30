package com.powerfulhimchan.sword;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;
import static com.powerfulhimchan.sword.RollCall.*;

final class RollCallTest {
    private static final Set<String> cases = new HashSet<>(), cuts = new HashSet<>();
    private static int inputs, endings;
    private static SecondMinu copy(OpeningStory story, SecondMinu s) {
        SecondMinu r = SecondMinu.restore(story, s.save());
        assert r != null && r.in24() && s.save().equals(r.save()) : s.save();
        assert s.card().image.equals(r.card().image) && s.card().text.equals(r.card().text);
        assert s.duration() == r.duration();
        return r;
    }
    private static void read(OpeningStory story, SecondMinu s) {
        for (int i = 0; ; i++) {
            assert i < 90 && !s.card().text.isBlank() : s.save();
            String image = s.card().image;
            cuts.add(image);
            String line = s.card().text;
            if (image.equals("call-faint.webp")) assert s.scene22().grade() == Returned.Grade.HIDDEN;
            if (image.equals("call-clear.webp")) assert s.scene22().grade() == Returned.Grade.LIGHT;
            if (image.equals("call-erased.webp")) assert s.scene22().grade() == Returned.Grade.ERASED;
            if (line.contains("나무통이 옆으로")) {
                assert image.equals("call-toppled.webp") && s.scene24().mark() == Mark.RIGHT;
            }
            if (line.contains("돌계단에 부딪쳤다"))
                assert image.equals("call-trial-6.webp") && s.scene24().mark() == Mark.WRONG;
            if (line.contains("왼팔을 스쳤다"))
                assert image.equals("call-trial-8.webp") && (s.scene24().mark() == Mark.TIMEOUT || s.scene24().choice() == 2);
            if (line.contains("‘아들아.")) assert image.equals("call-letter.webp");
            if (line.contains("마지막 아이가 창틀")) assert image.equals("call-sill.webp");
            if (line.contains("한 명씩 문턱")) assert image.equals("call-door.webp");
            if (line.contains("칼집 끝이 담에")) assert image.equals("call-follow.webp");
            if (line.contains("앞문을 박차고")) assert image.equals("call-front.webp");
            if (line.contains("남자를 벽에 붙들었다")) assert image.equals("call-arrest.webp");
            if (line.contains("너 어제 동문을 지날 때")) {
                boolean withSodam = switch (story.beat) {
                    case LOOP_LAND, LOOP_WAIT, SHED_RESCUE -> true;
                    default -> false;
                };
                assert image.equals(withSodam ? "gone-detail-2.webp" : "gone-gate-8.webp");
            }
            if (s.card().text.contains("연우") || s.card().label.equals("연우"))
                assert s.scene24().mark() == Mark.RIGHT && s.scene23().result() == Erased.Path.MOTHER;
            if (s.card().text.contains("내가 지워")) assert s.scene22().grade() == Returned.Grade.ERASED;
            if (s.card().text.contains("작업대에 놓아둔 쪽지")) assert s.scene21().end() == DoNotAnswer.End.DENY;
            if (s.finished() || s.playing() || s.choosing()) break;
            s.next();
        }
    }
    static void run(OpeningStory story, SecondMinu prior, String back) {
        inputs++;
        String key = story.beat + "/" + story.hasGuardBadge() + "/" + prior.scene21().finding() + "/" + prior.decision() + "/" + prior.result() + "/" + prior.scene20().outcome()
                + "/" + prior.scene21().end() + "/" + prior.scene22().result() + "/" + prior.scene22().grade()
                + "/" + prior.scene23().mark() + "/" + prior.scene23().result();
        if (!cases.add(key)) return;
        SecondMinu s = SecondMinu.restore(story, prior.save());
        s.start24(story);
        SecondMinu entry = copy(story, s);
        assert entry.rewind() && entry.save().equals(back);
        assert SecondMinu.restore(story, prior.save() + "|0:0:0:NONE") == null;
        assert SecondMinu.restore(story, prior.save() + "|0:-1:-1:NONE") == null;
        read(story, s);
        if (s.playing()) {
            assert s.scene24().task() == Task.BOATS && s.duration() == 8000;
            for (int slot = 0; slot < 3; slot++) assert s.scene24().boat(slot) == slot + 1;
            for (int i = -1; i < 3; i++) {
                SecondMinu v = copy(story, s);
                if (i >= 0) {
                    assert v.scene24().boat(i) == s.scene24().boat(i);
                    cuts.add("call-trial-" + v.scene24().boat(i) + ".webp");
                }
                v.scene24().answer(i);
                assert v.scene24().mark() == (i < 0 ? Mark.TIMEOUT : s.scene24().boat(i) == 2 ? Mark.RIGHT : Mark.WRONG);
                read(story, v);
                choices(story, v);
            }
        } else choices(story, s);
    }
    private static void choices(OpeningStory story, SecondMinu s) {
        assert s.choosing() && s.duration() == 5000 && !s.label(0).equals(s.label(1)) : s.save();
        String back = copy(story, s).save();
        for (int i = 0; i <= 2; i++) {
            SecondMinu v = copy(story, s);
            v.choose(i);
            if (v.playing()) {
                assert v.duration() == 8000 && v.scene24().task() == Task.THROW;
                assert v.scene23().result() == Erased.Path.CAPTAIN && i == 1;
                for (int k = -1; k <= 1; k++) {
                    SecondMinu w = copy(story, v);
                    w.scene24().answer(k);
                    assert w.scene24().mark() == (k < 0 ? Mark.TIMEOUT : k > 0 ? Mark.RIGHT : Mark.WRONG);
                    end(story, w, i, back);
                }
                assert v.rewind() && v.save().equals(back);
            } else end(story, v, i, back);
        }
    }
    private static void end(OpeningStory story, SecondMinu s, int pick, String back) {
        read(story, s);
        assert s.finished() && s.scene24().choice() == pick;
        SecondMinu v = copy(story, s);
        assert v.rewind() && v.save().equals(back) : v.save();
        endings++;
        BeforeDawnTest.run(story, s);
    }
    static void verify(OpeningStory story) {
        Aim aim = new Aim();
        aim.pull(-.095f, .17f);
        assert aim.ready() && aim.hitsBarrel();
        aim.pull(-.065f, .17f); // To the left of the barrel, above the step
        assert aim.ready() && !aim.hitsBarrel();
        aim.pull(-.105f, .104f); // Below the barrel
        assert aim.ready() && !aim.hitsBarrel();
        aim.pull(.095f, .17f);
        assert aim.ready() && !aim.hitsBarrel();
        aim.pull(0, 0);
        assert !aim.ready() && !aim.hitsBarrel();
        Erased.Path[] paths = {Erased.Path.PASSAGE, Erased.Path.SMITH, Erased.Path.MOTHER, Erased.Path.CHASE,
                Erased.Path.CHILDREN, Erased.Path.CHILDREN, Erased.Path.CHILDREN, Erased.Path.SWORDS, Erased.Path.CAPTAIN, Erased.Path.HOME};
        for (int i = 0; i < SHORTCUTS.length; i++) {
            SecondMinu s = copy(story, RollCall.preview(story, i));
            assert s.scene23().result() == paths[i] : s.save();
            read(story, s);
            if (i == 2) {
                String prefix = s.save().substring(0, s.save().lastIndexOf('|') + 1);
                for (int order = 0; order < 6; order++) {
                    SecondMinu v = SecondMinu.restore(story, prefix + s.scene24().save().split(":")[0] + ":" + order + ":-1:NONE");
                    assert v.playing() && Set.of(v.scene24().boat(0), v.scene24().boat(1), v.scene24().boat(2)).size() == 3;
                }
            }
        }
        for (String name : new String[]{"faint","clear","erased","letter","sill","door","lead","follow","stop","front",
                "support","point","toppled","trial-6","trial-8","arrest","tag","print","apprentice","signal-7"})
            assert cuts.contains("call-" + name + ".webp") : name;
        for (String cut : cuts) assert Files.isRegularFile(Path.of("app/src/main/assets", cut)) : cut;
        BeforeDawnTest.verify(story);
        System.out.printf("PASS scene 24 logic: %d inputs, %d distinct states, %d outcomes, %d cuts, %d shortcuts%n",
                inputs, cases.size(), endings, cuts.size(), SHORTCUTS.length);
    }
}
