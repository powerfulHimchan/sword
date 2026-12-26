package com.powerfulhimchan.sword;

import java.util.EnumSet;

import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;
import static com.powerfulhimchan.sword.SceneAction.Kind.*;
import static com.powerfulhimchan.sword.SceneAction.Result.*;
import static com.powerfulhimchan.sword.OpeningRoutesTest.resume;

/** Continue each saved scene 17 result, including failed and expired choices. */
final class LandingTest {
    private static final EnumSet<Beat> visited = EnumSet.noneOf(Beat.class);
    private static final EnumSet<Beat> endings = EnumSet.noneOf(Beat.class);
    private static int paths;

    static void continueSave(OpeningStory start) {
        if (walk(start, true)) walk(start, false);
    }

    private static boolean walk(OpeningStory start, boolean win) {
        OpeningStory s = resume(start);
        s.beat = s.beat.next(s);
        boolean played = false;
        EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
        while (true) {
            Beat b = s.beat;
            assert path.add(b) && b.isRiverChapter() && b.ordinal() >= SCRAP_DESK.ordinal() : b;
            assert !s.dialogue().isBlank() && s.currentCut() != null : b;
            if (b == RUSE_WAIT) {
                assert path.contains(RUSE_CONTACT) && path.contains(RUSE_SENT) : start.beat;
            }
            if (b == DIVE_PICK) {
                assert s.bankChoice == BankChoice.BOAT;
                assert path.contains(DIVE_BOAT) != path.contains(DIVE_ALERT) : start.beat;
            }
            if (b == BEACON_HILL) {
                assert s.dialogue().contains("묶어 둔 배") == s.canCrossByBoat();
            }
            assert b.timeLimitMs() == (b.isLandingChoice() ? 5000 : 0) : b;
            OpeningStory copy = resume(s);
            assert copy.beat == b && copy.landingOutcome == s.landingOutcome;
            assert copy.dialogue().equals(s.dialogue()) && b.next(copy) == b.next(s);
            s = copy;
            visited.add(b);
            if (b.isEnding() || b.hasChoices()) break;
            if (b.action() == null) {
                s.beat = b.next(s);
            } else {
                assert !played && b.next(s) == b && b.action().isLanding() : b;
                played = true;
                s.finishAction(b, win);
                Beat result = s.beat;
                s.finishAction(b, !win);
                assert s.beat == result && result != b;
            }
        }
        assert (s.landingOutcome != LandingOutcome.PENDING) == played;
        assert s.previousChoice() == start.previousChoice();
        Beat pick = s.beat;
        if (pick.isEnding()) {
            checkEnd(s, start);
        } else {
            assert pick.isLandingChoice();
            EnumSet<Beat> results = EnumSet.noneOf(Beat.class);
            for (LandingChoice choice : LandingChoice.values()) {
                if (choice.prompt != pick) continue;
                assert (choice == LandingChoice.timeout(pick)) == (choice.label == null);
                OpeningStory game = resume(s);
                game.chooseLanding(pick, LandingChoice.NONE);
                assert game.beat == pick;
                game.chooseLanding(pick, choice);
                game.chooseLanding(pick, LandingChoice.timeout(pick));
                game = resume(game);
                assert game.landingChoice == choice && results.add(game.beat);
                checkEnd(game, start);
            }
            assert results.size() == 3;
        }
        return played;
    }

    private static void checkEnd(OpeningStory s, OpeningStory start) {
        SecondMinuTest.continueSave(s);
        assert s.beat.isEnding() && s.beat.next(s) == s.beat : s.beat;
        assert !s.dialogue().isBlank() && s.currentCut() != null;
        visited.add(s.beat);
        endings.add(s.beat);
        if (s.landingChoice != LandingChoice.NONE) {
            LandingOutcome outcome = s.landingOutcome;
            Beat pick = s.landingChoice.prompt;
            assert s.rewindChoice() && s.beat == pick;
            assert s.landingChoice == LandingChoice.NONE && s.landingOutcome == outcome;
        }
        assert s.rewindChoice() && s.beat == start.previousChoice();
        assert s.whistleOutcome == start.whistleOutcome && s.landingOutcome == LandingOutcome.PENDING;
        paths++;
    }

    private static SceneAction start(SceneAction.Kind kind) {
        SceneAction a = new SceneAction(kind, 0, 0);
        a.tick(0);
        return a;
    }

    private static SceneAction restore(SceneAction a) {
        return new SceneAction(a.kind, a.progress(), a.grace(), a.strokes(), a.elapsedMs(), null);
    }

    static void verify() {
        EnumSet<Beat> missing = EnumSet.range(SCRAP_DESK, LANE_LATE);
        missing.removeAll(visited);
        assert missing.isEmpty() : missing;
        OpeningStory s = new OpeningStory(PROLOGUE_RIVER, Repair.NONE, PostChoice.UNRECORDED,
                DikeChoice.UNRECORDED, StorehouseChoice.UNRECORDED);
        for (LandingSample sample : LandingSample.values()) {
            s.previewLanding(sample);
            s = resume(s);
            assert s.previousChoice() == sample.choice.prompt && visited.contains(s.beat);
            while (!s.beat.isEnding() && !s.beat.hasChoices() && s.beat.action() == null) s.beat = s.beat.next(s);
            assert s.beat == switch (sample) {
                case PAPER -> SCRAP_TEST;
                case FIRE -> BEACON_TEST;
                case WATER -> DIVE_TEST;
                case FILE -> WORK_TEST;
                case ROPE -> LOOP_TEST;
                case WINDOW -> SHED_PICK;
                case STREET -> LANE_PICK;
            } : sample;
        }
        SceneAction a = start(LEAVES);
        a.inspectLeaf(1);
        assert a.result() == ACTIVE;
        a.uncover(0);
        a.inspectLeaf(0);
        a = restore(a);
        a.inspectLeaf(0);
        a.uncover(1);
        a.inspectLeaf(1);
        assert a.result() == SUCCESS;
        a = start(LEAVES);
        a.tick(7000);
        assert a.result() == FAILURE;
        a = start(LIGHTS);
        a.pan(1100);
        a = restore(a);
        assert a.progress() == 1000;
        a.inspectLight(true);
        assert a.result() == SUCCESS;
        a = start(LIGHTS);
        a.tick(12000);
        assert a.result() == FAILURE;
        a = start(DIVE);
        a.dive(true, 1800);
        a.dive(false, 3450);
        a.dive(true, 6000);
        a.dive(false, 7750);
        a.tick(8400);
        assert a.result() == SUCCESS;
        a = start(DIVE);
        a.tick(8400);
        assert a.result() == FAILURE;
        a = start(DIVE);
        a.dive(true, 0);
        a.tick(2600);
        assert a.result() == FAILURE;
        a = start(FILING);
        a.fileMetal(99);
        assert a.progress() == 0 && a.showingKey();
        a.tick(2600);
        assert !a.showingKey();
        for (int i = 0; i < 3; i++) {
            a.fileMetal(a.targetDepth());
            a = restore(a);
            a.finishGroove();
        }
        assert a.result() == SUCCESS;
        a = start(FILING);
        a.rememberKey(true);
        a.fileMetal(a.targetDepth() + 8);
        assert a.result() == FAILURE;
        a = start(KNOT);
        a.tick(2300);
        a.gripEnd(-a.looseEnd());
        a.pullEnd(60);
        a = restore(a);
        assert a.progress() == -60;
        for (int i = 0; i < 3; i++) {
            a.gripEnd(a.looseEnd());
            a.pullEnd(160);
        }
        assert a.result() == SUCCESS;
        a = start(KNOT);
        a.tick(2300);
        a.gripEnd(a.looseEnd());
        a.tick(3900);
        assert a.result() == FAILURE;
        SecondMinuTest.verify();
        System.out.println("PASS scene 18: " + paths + " paths, " + visited.size()
                + " beats, " + endings.size() + " endings, 5 actions, 7 shortcuts");
    }
}
