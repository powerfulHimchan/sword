package com.powerfulhimchan.sword;

import java.io.File;
import java.util.HashSet;
import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;
import static com.powerfulhimchan.sword.SecondMinu.*;
import static com.powerfulhimchan.sword.BorrowedName.*;

final class BorrowedNameTest {
    private static final HashSet<String> art = new HashSet<>();
    private static int inputs, paths, trials;

    static void run(OpeningStory story, SecondMinu previous, String back) {
        inputs++;
        String save19 = previous.save();
        SecondMinu scene = restore(story, save19);
        assert scene != null && scene.finished() && !scene.in20();
        scene.start20(story);
        assert !scene.finished() && scene.in20();
        assert restore(story, back + "|0:0:NONE:NONE") == null;
        assert restore(story, save19 + "|0:5:FOUND:NONE") == null;
        assert restore(story, save19 + "|0:0:NONE:ANSWER") == null;
        boolean identified = (story.beat == LANE_FOLLOW || story.beat == LANE_LATE)
                && story.whistleChoice == WhistleChoice.OTHER_MORE;
        boolean asked = false;
        for (int i = 0; scene.duration() == 0; i++) {
            assert i < 60;
            String line = check(scene);
            if (line.contains("뭐라고 불러")) asked = true;
            if (line.contains("가장자리가 그을린")) assert story.beat == DIVE_TAKE;
            if (line.contains("소담이가 널")) assert identified;
            if (story.beat == LOOP_LOST || story.beat == LOOP_SPLIT || story.beat == SKIFF_LATE) {
                assert !line.contains("끌어왔다") && !line.contains("소담의 손");
                assert !scene.card().image.equals("loan-pier-4.webp");
            }
            if (line.contains("다 만들면 큰일")) assert scene.decision() == Decision.TOOLS;
            scene.next();
        }
        assert scene.comparing() == (previous.decision() == Decision.STAIRS);
        assert asked == (scene.comparing() && !identified);
        if (!scene.comparing()) {
            endings(story, scene, back);
            return;
        }
        trials++;
        assert scene.duration() == 8000;
        assert scene.scene20().memorized == (previous.result() == Result.MEMORIZED);
        assert restore(story, scene.save().replace(":0:NONE:", ":2:NONE:")) == null;
        for (int pick : new int[]{0,1,3}) {
            SecondMinu copy = resume(story, scene);
            copy.scene20().inspect(3);
            assert copy.comparing();
            copy.scene20().align(2);
            copy = resume(story, copy);
            assert copy.scene20().aligned() == 4;
            if (pick != 0) copy.scene20().align(0);
            copy.scene20().inspect(pick);
            assert !copy.comparing() && copy.scene20().comparison() == (pick == 3 ? Comparison.FOUND : Comparison.MISSED);
            boolean admitted = false;
            while (!copy.choosing()) {
                if (check(copy).contains("열리면 안 될")) admitted = true;
                copy.next();
            }
            assert admitted == (pick == 3);
            endings(story, copy, back);
        }
    }

    private static String check(SecondMinu scene) {
        Card card = scene.card();
        assert !card.text.isBlank() && !card.image.contains("null");
        if (card.text.contains("흙탕물 자국 두 줄")) assert card.image.equals("cart-trace-wet.webp");
        if (card.image.equals("cellar-ruts.webp")) assert !card.text.contains("바퀴 자국");
        art.add(card.image);
        return card.text;
    }

    private static SecondMinu resume(OpeningStory story, SecondMinu scene) {
        SecondMinu saved = restore(story, scene.save());
        assert saved != null && saved.in20() && saved.save().equals(scene.save()) : scene.save();
        assert check(saved).equals(check(scene)) && saved.card().image.equals(scene.card().image);
        return saved;
    }

    private static void endings(OpeningStory story, SecondMinu scene, String back) {
        assert scene.choosing() && scene.duration() == 5000 && !scene.label(0).equals(scene.label(1));
        EnumSet<Outcome> seen = EnumSet.noneOf(Outcome.class);
        for (int i = 0; i < 3; i++) {
            SecondMinu copy = resume(story, scene);
            copy.choose(i);
            copy = resume(story, copy);
            assert copy.finished() && seen.add(copy.scene20().outcome());
            DoNotAnswerTest.run(story, copy, scene.save());
            assert copy.rewind() && copy.save().equals(scene.save());
            assert copy.rewind() && copy.save().equals(back);
            paths++;
        }
    }

    static void verify(OpeningStory story) {
        Decision[] choices = {Decision.STAIRS, Decision.STAIRS, Decision.WAIT, Decision.TOOLS, Decision.CARGO};
        for (int i = 0; i < choices.length; i++) {
            SecondMinu scene = BorrowedName.preview(story, i);
            assert scene.in20() && scene.decision() == choices[i];
            while (scene.duration() == 0) {
                scene = resume(story, scene);
                scene.next();
            }
            assert scene.rewind() && !scene.in20() && scene.choosing();
        }
        for (String name : art) assert new File("app/src/main/assets", name).isFile() : name;
        assert inputs == 13572 && paths == 3 * (inputs + trials * 2);
        DoNotAnswerTest.verify(story);
        System.out.println("PASS scene 20: " + inputs + " inputs, " + trials + " comparisons, " + paths
                + " branches incl. wrong answer and timeout, " + art.size() + " cuts, saves, rewind and 5 shortcuts");
    }
}
