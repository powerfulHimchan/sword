package com.powerfulhimchan.sword;

import java.util.EnumSet;

import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;
import static com.powerfulhimchan.sword.SceneAction.Kind.*;
import static com.powerfulhimchan.sword.SceneAction.Result.*;
import static com.powerfulhimchan.sword.OpeningRoutesTest.resume;

/** Branch from the actual scene 16 saves, including the three timeout routes. */
final class WhistleTest {
    private static final EnumSet<Beat> visited = EnumSet.noneOf(Beat.class);
    private static final EnumSet<Beat> endings = EnumSet.noneOf(Beat.class);
    private static int paths;

    static void continueSave(OpeningStory start) {
        if (walk(start, true)) walk(start, false);
    }

    private static boolean walk(OpeningStory start, boolean success) {
        OpeningStory story = resume(start);
        story.beat = story.beat.next(story);
        boolean challenge = false;
        EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
        while (true) {
            Beat b = story.beat;
            assert path.add(b) && b.isRiverChapter() && !b.isEnding() : b;
            assert !story.dialogue().isBlank() && story.currentCut() != null;
            assert b.timeLimitMs() == (b.isWhistleChoice() ? 5000 : 0);
            OpeningStory copy = resume(story);
            assert copy.whistleOutcome == story.whistleOutcome && copy.beat == b;
            assert b.next(story) == b.next(copy);
            story = copy;
            if (b.hasChoices()) break;
            if (b.action() != null) {
                assert !challenge && b.next(story) == b;
                challenge = true;
                story.finishAction(b, success);
                Beat after = story.beat;
                story.finishAction(b, !success);
                assert story.beat == after;
            } else story.beat = b.next(story);
        }
        Beat pick = story.beat;
        assert pick.isWhistleChoice() && story.previousChoice() == start.previousChoice();
        assert pick == switch (start.beat) {
            case SODAM_TRAIL -> LIST_PICK;
            case SODAM_TOGETHER, SODAM_TO_ROAD -> FERRY_PICK;
            case SODAM_SEPARATED -> success ? FERRY_PICK : TRAIL_PICK;
            case REED_CHASE, REED_FOUND -> WHISTLE_PICK;
            case REED_GONE, REED_TIMEOUT -> TIE_PICK;
            case PIER_BOARD -> COPY_PICK;
            case PIER_BOUND -> success ? FREE_PICK : BOUND_PICK;
            case PIER_LOOSE -> OTHER_PICK;
            default -> throw new AssertionError(start.beat);
        } : pick;
        assert path.contains(FERRY_SEEN) == (start.beat == SODAM_TOGETHER);
        assert path.contains(FERRY_FRIEND) == (pick == FERRY_PICK && story.knowsForestTrail());
        assert path.contains(FERRY_SECURE) == (pick == FERRY_PICK && story.canCrossByBoat());
        assert path.contains(WHISTLE_MINU) == (pick == WHISTLE_PICK && story.bankOutcome == BankOutcome.READ);
        assert path.contains(WHISTLE_WATCH) == (start.beat == REED_FOUND && !success);
        assert path.contains(COPY_FULL) == (pick == COPY_PICK && success);
        assert path.contains(KNOT_REAL) == (start.beat == PIER_BOUND);
        assert (story.whistleOutcome != WhistleOutcome.PENDING) == challenge;
        visited.addAll(path);
        EnumSet<Beat> outcomes = EnumSet.noneOf(Beat.class);
        for (WhistleChoice option : WhistleChoice.values()) {
            if (option.prompt != pick) continue;
            assert (option.labelFor(story) == null) == (option == WhistleChoice.timeout(pick));
            OpeningStory game = resume(story);
            game.chooseWhistle(pick, WhistleChoice.NONE);
            assert game.beat == pick;
            game.chooseWhistle(pick, option);
            game.chooseWhistle(pick, WhistleChoice.timeout(pick));
            game = resume(game);
            assert game.whistleChoice == option && !game.beat.isEnding();
            assert game.beat.next(game) != game.beat && game.beat.isRiverChapter();
            assert (game.beat == FERRY_BORROW) == (option == WhistleChoice.FERRY_CROSS && !story.canCrossByBoat());
            assert outcomes.add(game.beat);
            visited.add(game.beat);
            endings.add(game.beat);
            LandingTest.continueSave(game);
            assert game.rewindChoice() && game.beat == pick && game.whistleChoice == WhistleChoice.NONE;
            assert game.whistleOutcome == story.whistleOutcome;
            assert game.rewindChoice() && game.beat == start.previousChoice();
            assert game.whistleOutcome == WhistleOutcome.PENDING;
            game = resume(story);
            game.chooseWhistle(pick, option);
            game.restart();
            assert game.whistleChoice == WhistleChoice.NONE && game.whistleOutcome == WhistleOutcome.PENDING;
            paths++;
        }
        assert outcomes.size() == 3;
        return challenge;
    }

    private static SceneAction restore(SceneAction a, long now) {
        a.pause(now);
        SceneAction copy = new SceneAction(a.kind, a.progress(), a.grace(), a.strokes(), a.elapsedMs(), null);
        copy.tick(20000);
        return copy;
    }

    static void verify() {
        LandingTest.verify();
        EnumSet<Beat> missing = EnumSet.range(LIST_ARRIVE, OTHER_LATE);
        missing.removeAll(visited);
        assert missing.isEmpty() && endings.size() == 28 : missing;
        for (SceneAction.Kind kind : new SceneAction.Kind[]{KEY, TRAIL}) {
            SceneAction a = new SceneAction(kind, 0, 0);
            a.tick(0);
            int slot = a.strokes() - 1;
            a.guess(slot, 2999);
            assert a.result() == ACTIVE;
            a.tick(3000);
            int wrong = (slot + 1) % a.options();
            if (kind == TRAIL) {
                a.guess(wrong, 3100);
                a.guess(wrong, 3200);
                assert a.result() == ACTIVE && a.missed(wrong);
            }
            a = restore(a, 4000);
            assert a.pattern(slot) == 0 && !a.preview();
            if (kind == TRAIL) assert a.missed(wrong);
            a.guess(slot, 23999);
            assert a.result() == SUCCESS;
            a = new SceneAction(kind, 0, 0);
            a.tick(0);
            a.tick(3000);
            a.guess(a.strokes() % a.options(), 3100);
            if (kind == TRAIL) a.guess((a.strokes()+1) % a.options(), 3200);
            assert a.result() == FAILURE;
            a = new SceneAction(kind, 0, 0);
            a.tick(0);
            a.tick(3000);
            a.guess(a.strokes()-1, 8000);
            assert a.result() == FAILURE;
        }
        SceneAction a = new SceneAction(ROW, 0, 0);
        a.tick(0);
        a.tick(6000);
        assert a.result() == FAILURE;
        a = new SceneAction(ROW, 0, 0);
        a.tick(0);
        assert a.row(1, 800) && !a.row(1, 850);
        a = restore(a, 900);
        assert a.rowingFrame() == 6 && !a.row(-1, 20100);
        for (int t = 20150; t <= 25100; t += 50) {
            a.tick(t);
            if (Math.abs(a.progress()) > 35000) a.row(Integer.signum(a.progress()), t);
        }
        assert a.result() == SUCCESS && a.elapsedMs() == 6000;
        a = new SceneAction(UNTIE, 0, 0);
        a.tick(0);
        a.hold(true, 0);
        assert a.result() == FAILURE;
        a = new SceneAction(UNTIE, 0, 0);
        a.tick(0);
        a.hold(true, 2220);
        a.tick(3400);
        assert a.warning() && a.result() == ACTIVE;
        a.hold(false, 3720);
        a = restore(a, 3800);
        assert a.progress() == 59000 && a.warning() && !a.holding();
        a.hold(true, 22620);
        a.tick(23440);
        assert a.result() == SUCCESS;
        a = new SceneAction(UNTIE, 0, 0);
        a.tick(0);
        a.hold(true, 2350);
        a.tick(6900);
        assert a.result() == FAILURE;
        for (SceneAction.Kind kind : new SceneAction.Kind[]{CROSS, UNTIE}) {
            a = new SceneAction(kind, 0, 0);
            int pose = a.pose();
            for (int t = 0; t < 8500; t += 16) {
                a.tick(t);
                assert Math.abs(a.pose() - pose) <= 1;
                assert (a.gaze() == SceneAction.Gaze.SHOP) == (a.pose() == 4);
                pose = a.pose();
            }
        }
        System.out.println("PASS scene 17: " + paths + " paths, " + visited.size() +
                " beats, " + endings.size() + " endings, memory, rowing, gaze and knots");
    }
}
