package com.powerfulhimchan.sword;

import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;
import static com.powerfulhimchan.sword.SceneAction.Kind.*;
import static com.powerfulhimchan.sword.SceneAction.Result.*;

/** Replay the new chapter tail from all reachable scene 21 states, including old saves. */
final class CellarTest {
    private static final EnumSet<Beat> visited = EnumSet.noneOf(Beat.class);
    private static int routes;

    static void from(OpeningStory save) {
        for (CellarChoice first : CellarChoice.values()) {
            if (first == CellarChoice.UNRECORDED) continue;
            for (ExitChoice last : ExitChoice.values()) {
                if (last == ExitChoice.UNRECORDED) continue;
                play(save, first, true, last);
                play(save, first, false, last);
            }
        }
    }

    private static void play(OpeningStory save, CellarChoice first, boolean opened, ExitChoice last) {
        OpeningStory s = OpeningRoutesTest.resume(save);
        EntryClue clue = s.entryClue();
        EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
        boolean sore = s.struggleOutcome == StruggleOutcome.HELD;
        s.beat = s.beat.next(s);
        for (;;) {
            Beat b = s.beat;
            assert path.add(b) && b.ordinal() > LOST_FIRST.ordinal() : b;
            assert !s.dialogue().isBlank() && s.currentCut() != null && s.entryClue() == clue : b;
            if (b.speaker == Speaker.APPRENTICE) assert !path.contains(HIDDEN_HOW);
            if (b.speaker == Speaker.SEOJIN) assert path.contains(HIDDEN_REAL);
            assert b.hasChoices() == (b == CELLAR_CHOICE || b == EXIT_CHOICE);
            assert b.timeLimitMs() == (b.hasChoices() ? 5000 : 0);
            // Once the captain has descended the floor hatch, only Minu is present.
            if (b == CELLAR_RED || b == CELLAR_CHOICE || b == CELLAR_LATE)
                assert s.currentCut() == Cut.CELLAR_HATCH_CHOICE : b;
            if (b == CELLAR_ROOM || b == HOMECOMING_KNOWN || b == CELLAR_STAY)
                assert s.currentCut() == Cut.CELLAR_ROOM : b;
            if (b == ROAD_END || b == MASK_END || b == SEEN_END) break;
            if (b == CELLAR_CHOICE) {
                s.chooseCellar(first);
                s.chooseCellar(CellarChoice.TIMEOUT);
                assert s.cellarChoice == first && s.beat == first.result;
            } else if (b == LIFT_TEST || b == LIFT_SORE) {
                assert b.action() == (sore ? SORE_LEVERS : LEVERS);
                s.finishAction(b, opened);
                s.finishAction(b, !opened);
                assert s.liftOutcome == (opened ? LiftOutcome.OPEN : LiftOutcome.BROKEN);
            } else if (b == HIDDEN_SEARCH) {
                assert !opened && b.action() == SEARCH;
                s.finishAction(b, false);
                assert s.beat == b;
                s.finishAction(b, true);
            } else if (b == EXIT_CHOICE) {
                s.chooseExit(last);
                s.chooseExit(ExitChoice.TIMEOUT);
                assert s.exitChoice == last && s.beat == last.result;
            } else {
                assert b.action() == null;
                s.beat = b.next(s);
            }
            if (b.hasChoices() || b.action() != null || b.isTitle()) s = OpeningRoutesTest.resume(s);
        }
        assert path.contains(HOMECOMING_KNOWN) == (save.beat == LOST_FIRST);
        assert path.contains(CELLAR_DOOR) != path.contains(HOMECOMING_KNOWN);
        assert path.contains(HOMECOMING_BANDAGE) == (save.entryChoice == EntryChoice.DELAY);
        assert path.contains(HOMECOMING_SORE) == sore && path.contains(LIFT_SORE) == sore;
        assert path.contains(HIDDEN_SEARCH) != opened && path.contains(LIFT_CLEAR) == opened;
        assert path.contains(HIDDEN_LEDGER) == (clue == EntryClue.NAME_ONLY || clue == EntryClue.FULL);
        assert path.contains(HIDDEN_REAL) && path.contains(EXIT_ORDER);
        assert path.contains(CELLAR_SMALL) == (first == CellarChoice.FOLLOW);
        assert path.contains(CELLAR_LATE) == (first == CellarChoice.TIMEOUT);
        assert path.contains(EXIT_CLOTH) == (first == CellarChoice.CLOTH);
        assert path.contains(EXIT_KEEP) == (first == CellarChoice.CLOTH);
        assert s.beat == switch (last) {
            case CART -> ROAD_END;
            case DISGUISE -> MASK_END;
            case TIMEOUT -> SEEN_END;
            default -> throw new AssertionError();
        };
        assert s.exitChoice == last;
        if (last == ExitChoice.CART) {
            assert !s.beat.isEnding() && s.beat.next(s) == ROAD_HALT;
            RoadTest.from(s);
        } else {
            assert !s.beat.isEnding() && s.beat.next(s).isEntranceScene();
            EntranceTest.from(s);
        }
        assert path.stream().filter(Beat::isTitle).count() == 1;
        OpeningStory redo = OpeningRoutesTest.resume(s);
        assert redo.rewindChoice() && redo.beat == EXIT_CHOICE;
        assert redo.exitChoice == ExitChoice.UNRECORDED && redo.cellarChoice == first;
        assert redo.liftOutcome == s.liftOutcome && redo.struggleOutcome == save.struggleOutcome;
        assert redo.rewindChoice() && redo.beat == CELLAR_CHOICE;
        assert redo.cellarChoice == CellarChoice.UNRECORDED && redo.liftOutcome == LiftOutcome.PENDING;
        assert redo.struggleOutcome == save.struggleOutcome && redo.previousChoice() == save.previousChoice();
        assert redo.rewindChoice() && redo.struggleOutcome == StruggleOutcome.PENDING;
        s.restart();
        assert s.cellarChoice == CellarChoice.UNRECORDED && s.exitChoice == ExitChoice.UNRECORDED;
        assert s.liftOutcome == LiftOutcome.PENDING;
        routes++;
        visited.addAll(path);
    }

    private static void levers(SceneAction.Kind kind, int taps) {
        SceneAction a = new SceneAction(kind, 0, 0);
        a.tick(0);
        a.tick(10000);
        assert a.result() == ACTIVE && !a.running();
        assert a.lever(1, 10000);
        assert !a.lever(1, 10090);
        a.pause(10100);
        assert a.progress() == SceneAction.FULL / taps && a.grace() == 0;
        a = new SceneAction(kind, a.progress(), a.grace(), a.strokes());
        assert !a.lever(1, 80000);
        a.tick(80001);
        assert a.progress() < SceneAction.FULL / taps;
        a.tick(81000);
        assert a.result() == FAILURE && !a.lever(-1, 81000);
        a = new SceneAction(kind, 0, 0);
        for (int i = 0; i < taps; i++) {
            assert a.result() == ACTIVE;
            assert a.lever(i % 2 == 0 ? -1 : 1, i * 100L);
        }
        assert a.result() == SUCCESS;
    }

    static void verify() {
        for (Beat prompt : new Beat[]{CELLAR_CHOICE, EXIT_CHOICE}) {
            RescueTimer timer = new RescueTimer(prompt.timeLimitMs(), prompt.timeLimitMs());
            timer.start(100);
            timer.pause(2100);
            timer = new RescueTimer(prompt.timeLimitMs(), timer.remainingAt(20000));
            timer.start(20000);
            assert !timer.expired(22999) && timer.expired(23000);
        }
        levers(LEVERS, 8);
        levers(SORE_LEVERS, 10);
        SceneAction search = new SceneAction(SEARCH, 0, 0);
        search.findShoe();
        assert search.result() == SUCCESS;
        EnumSet<Beat> missing = EnumSet.range(HOMECOMING_CHILD, SEEN_END);
        missing.removeAll(visited);
        assert missing.isEmpty() : missing;
        assert routes == 26 * 3 * 2 * 3 : routes;
        RoadTest.verify();
        EntranceTest.verify();
        System.out.println("PASS " + routes + " continuations, " + visited.size()
                + " beats, alternating levers, search, clues, titles, saves and rewind");
    }
}
