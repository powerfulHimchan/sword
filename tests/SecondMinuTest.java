package com.powerfulhimchan.sword;

import java.util.EnumSet;
import java.util.HashSet;

import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;
import static com.powerfulhimchan.sword.SecondMinu.*;
import static com.powerfulhimchan.sword.SecondMinu.Result.*;

final class SecondMinuTest {
    private static final EnumSet<Beat> origins = EnumSet.noneOf(Beat.class);
    private static final HashSet<String> cuts = new HashSet<>();
    private static int paths, outcomes;

    static void continueSave(OpeningStory story) {
        assert continues(story.beat);
        origins.add(story.beat);
        paths++;
        SecondMinu scene = new SecondMinu(story);
        boolean threat = false;
        while (!scene.choosing() && !scene.playing()) {
            String text = scene.card().text;
            if (text.equals("다시 만들어. 또 실수하면 저 아이부터 데려갈 거야.")) threat = true;
            if (text.equals("서진 오빠……!")) assert story.whistleChoice == WhistleChoice.OTHER_MORE;
            if (text.contains("애 하나가 도망치는 바람에")) assert story.riverChoice != RiverChoice.HIDE;
            if (text.contains("애를 태운 배는 출발했습니다")) assert story.riverChoice == RiverChoice.HIDE;
            if (text.contains("창턱 아래로 내려오게")) assert scene.card().image.equals("shed-rescued.webp");
            if (story.beat == WORK_LATE && text.contains("발소리가 벌써")) assert scene.card().image.equals("key-runner.webp");
            if (text.equals("혹시 누나 이름이 소담이야?")) assert story.beat != DIVE_TREE;
            scene = resume(story, scene);
            scene.next();
        }
        assert threat == (story.beat == WORK_RUIN);
        if (scene.playing()) {
            assert scene.duration() == 8000;
            for (Result r : scene.route == Route.FORGE ? new Result[]{MEMORIZED, MISSED, SPOTTED}
                    : new Result[]{CROSSED, CAUGHT}) {
                SecondMinu copy = resume(story, scene);
                copy.finish(r);
                assert copy.result() == r;
                while (!copy.choosing()) {
                    copy = resume(story, copy);
                    copy.next();
                }
                decisions(story, copy);
            }
        } else decisions(story, scene);
    }

    private static SecondMinu resume(OpeningStory story, SecondMinu scene) {
        assert !scene.card().text.isBlank();
        cuts.add(scene.card().image);
        SecondMinu copy = restore(story, scene.save());
        assert copy != null && scene.save().equals(copy.save()) : scene.save();
        assert copy.card().text.equals(scene.card().text) && copy.card().image.equals(scene.card().image);
        return copy;
    }

    private static void decisions(OpeningStory story, SecondMinu scene) {
        assert scene.duration() == 5000 && !scene.labels[0].equals(scene.labels[1]);
        EnumSet<Decision> choices = EnumSet.noneOf(Decision.class);
        for (int i = 0; i < 3; i++) {
            SecondMinu copy = resume(story, scene);
            copy.choose(i);
            copy = resume(story, copy);
            assert copy.finished() && choices.add(copy.decision());
            BorrowedNameTest.run(story, copy, scene.save());
            assert (i == 2) == (copy.decision() == Decision.TIMEOUT);
            assert copy.rewind() && copy.save().equals(scene.save()) && !copy.rewind();
            copy.choose((i+1)%3);
            assert copy.finished();
            outcomes++;
        }
    }

    private static PierTrial start(Route route) { return new PierTrial(route, 0, 0, 0, -1); }

    static void verify() {
        assert paths == 2288 && origins.size() == 41;
        OpeningStory s = new OpeningStory(PROLOGUE_RIVER, Repair.NONE, PostChoice.UNRECORDED,
                DikeChoice.UNRECORDED, StorehouseChoice.UNRECORDED);
        int i = 0;
        for (Beat target : new Beat[]{LANE_FOLLOW, BEACON_TREEWAY, WORK_RUIN, WORK_ANGRY, LOOP_LAND}) {
            preview(s, i++);
            assert s.beat == target && restore(s, null) == null;
            assert restore(s, "bad/save") == null;
            assert s.rewindChoice() && s.beat.hasChoices();
        }
        PierTrial t = start(Route.FORGE);
        t.input(0, true);
        t.advance(1250);
        assert t.warning();
        t.input(1510, false);
        t = new PierTrial(Route.FORGE, 1510, t.progress(), 0, -1);
        t.input(2600, true);
        t.advance(4090);
        assert t.result() == MEMORIZED;
        t = start(Route.FORGE);
        t.input(200, true);
        t.advance(3100);
        assert t.result() == SPOTTED;
        t = start(Route.FORGE);
        t.advance(8000);
        assert t.result() == MISSED;
        t = start(Route.DOCK);
        t.input(700, true);
        t = new PierTrial(Route.DOCK, 700, t.progress(), t.misses(), t.lastStep());
        t.input(900, true);
        assert t.misses() == 1 && t.progress() == 1;
        t.input(2500, true);
        t.input(3860, true);
        assert t.result() == CROSSED;
        t = start(Route.DOCK);
        t.input(100, true);
        t.input(300, true);
        assert t.result() == CAUGHT;
        t = start(Route.DOCK);
        t.advance(8000);
        assert t.result() == CAUGHT;
        for (String cut : cuts) assert new java.io.File("app/src/main/assets", cut).isFile() : cut;
        BorrowedNameTest.verify(s);
        System.out.println("PASS scene 19: " + paths + " inputs, " + outcomes + " outcomes, 5 shortcuts, saves, rewind, both trials");
    }
}
