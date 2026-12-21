package com.powerfulhimchan.sword;

import java.util.EnumSet;

import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;
import static com.powerfulhimchan.sword.SceneAction.Kind.ESCAPE;
import static com.powerfulhimchan.sword.SceneAction.Result.*;

/** Enter scene 21 from every saved scene 20 outcome and check the information actually revealed. */
public final class WitnessTest {
    private static final EnumSet<Beat> visited = EnumSet.noneOf(Beat.class);
    private static int paths;

    private static void route(Beat start, AlleyChoice alley, EmberChoice ember, EmberOutcome outcome,
                              EntryChoice entry, EntryClue clue, Beat end) {
        OpeningStory s = new OpeningStory(Beat.restore(start.name()), Repair.GRIP, PostChoice.WAIT,
                DikeChoice.VILLAGE, StorehouseChoice.DOOR);
        s.alleyChoice = alley;
        s.emberChoice = ember;
        s.emberOutcome = outcome;
        s.entryChoice = entry;
        assert s.entryClue() == clue && !s.beat.isEnding();
        EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
        s.beat = s.beat.next(s);
        while (true) {
            Beat b = s.beat;
            assert path.add(b) && b.isWarehouseChapter() && b.ordinal() >= ASK_DENY.ordinal() : b;
            assert s.currentCut() != null && !s.dialogue().isBlank() && Beat.restore(b.name()) == b;
            if (b == SHOW_MINE || path.contains(LURE_NAME)) clue = EntryClue.NAME_ONLY;
            assert s.entryClue() == clue : b;
            assert !b.isEnding();
            if (b == end) break;
            if (b == HUSH_CHOICE) {
                assert b.hasChoices() && b.timeLimitMs() == 5000;
                s.chooseSignal(end == HUSH_HOLD ? SignalChoice.CATCH
                        : end == HUSH_SLIP ? SignalChoice.CHASE : SignalChoice.TIMEOUT);
                Beat result = s.beat;
                s.chooseSignal(SignalChoice.TIMEOUT);
                assert s.beat == result;
            } else if (b == GRIP_TEST) {
                assert b.action() == ESCAPE && !b.hasChoices();
                s.finishAction(b, end == GRIP_REPLY);
                assert s.struggleOutcome == (end == GRIP_REPLY ? StruggleOutcome.FREE : StruggleOutcome.HELD);
            } else {
                s.beat = b.next(s);
            }
        }
        assert s.beat == end : start + " -> " + s.beat;
        assert path.contains(HUSH_FAIL) == (start == STUB_SIGNAL && outcome == EmberOutcome.BOOK_SAVED);
        assert path.contains(CART_NAME) == (start == ENTRY_REALIZE && alley == AlleyChoice.DOOR);
        assert path.contains(CART_JOB) == (start == AID_LOST);
        assert path.contains(RUN_DODGE) == (start == HIDE_HALT);
        assert path.contains(LOST_ARM) == (start == FIGHT_LATE);
        assert path.contains(GRIP_CATCH) == (start == REACH_ARM);
        assert path.contains(LURE_CATCH) == (start == HIDE_SURPRISE);
        assert s.beat.next(s).ordinal() > LOST_FIRST.ordinal();
        CellarTest.from(s);
        assert s.rewindChoice();
        assert s.struggleOutcome == StruggleOutcome.PENDING && s.signalChoice == SignalChoice.UNRECORDED;
        if (start == STUB_SIGNAL) assert s.beat == HUSH_CHOICE && s.emberOutcome == outcome;
        else if (entry != EntryChoice.UNRECORDED) assert s.beat == entry.prompt;
        else if (ember != EmberChoice.UNRECORDED) assert s.beat == ember.prompt;
        else assert s.beat == alley.prompt;
        s.restart();
        assert s.struggleOutcome == StruggleOutcome.PENDING && s.signalChoice == SignalChoice.UNRECORDED;
        visited.addAll(path);
        paths++;
    }

    private static void gesture() {
        SceneAction a = new SceneAction(ESCAPE, 0, 0);
        a.tick(0);
        a.drag(1f, 100, 100);
        assert a.result() == ACTIVE && a.strokes() == 0;
        a.swipe(1, 500);
        a.swipe(1, 800);
        assert a.strokes() == 1;
        a.swipe(-1, 1350);
        a.pause(2000);
        assert a.strokes() == -2 && a.position() == .5f;
        a = new SceneAction(ESCAPE, a.progress(), a.grace(), a.strokes());
        a.tick(80000);
        a.swipe(-1, 80050);
        assert a.strokes() == -2;
        a.swipe(1, 81100);
        a.swipe(-1, 82999);
        assert a.result() == SUCCESS && a.position() == 1f;
        a = new SceneAction(ESCAPE, 0, 0);
        a.tick(500);
        a.swipe(-1, 1000);
        a.swipe(1, 2000);
        a.swipe(-1, 3000);
        a.swipe(1, 5500);
        assert a.result() == FAILURE;
    }

    public static void main(String[] args) {
        if (!WitnessTest.class.desiredAssertionStatus()) throw new IllegalStateException("Run with -ea");
        gesture();
        EmberChoice none = EmberChoice.UNRECORDED;
        EmberOutcome pending = EmberOutcome.PENDING;
        route(ENTRY_REALIZE, AlleyChoice.POUCH, none, pending, EntryChoice.UNRECORDED, EntryClue.FULL, ASK_CONFIRM);
        route(STUB_SIGNAL, AlleyChoice.WRISTS, none, EmberOutcome.BOOK_SAVED, EntryChoice.UNRECORDED, EntryClue.NAME_ONLY, HUSH_HOLD);
        route(STUB_SIGNAL, AlleyChoice.WRISTS, none, EmberOutcome.BOOK_SAVED, EntryChoice.UNRECORDED, EntryClue.NAME_ONLY, HUSH_SLIP);
        route(STUB_SIGNAL, AlleyChoice.WRISTS, none, EmberOutcome.BOOK_SAVED, EntryChoice.UNRECORDED, EntryClue.NAME_ONLY, HUSH_GONE);
        route(STUB_SIGNAL, AlleyChoice.WRISTS, none, EmberOutcome.BOOK_SCORCHED, EntryChoice.UNRECORDED, EntryClue.PAGE_MISSING, HUSH_HOLD);
        route(STUB_SIGNAL, AlleyChoice.WRISTS, none, EmberOutcome.BOOK_SCORCHED, EntryChoice.UNRECORDED, EntryClue.PAGE_MISSING, HUSH_SLIP);
        route(STUB_SIGNAL, AlleyChoice.WRISTS, none, EmberOutcome.BOOK_SCORCHED, EntryChoice.UNRECORDED, EntryClue.PAGE_MISSING, HUSH_GONE);
        route(BACK_EMPTY, AlleyChoice.WARN, EmberChoice.REPORT, pending, EntryChoice.UNRECORDED, EntryClue.BOOK_MISSING, LOST_FIRST);
        route(SLICE_SPOTTED, AlleyChoice.WARN, EmberChoice.SCOUT, pending, EntryChoice.KNOCK, EntryClue.NONE, SHOW_MINE);
        route(SLICE_TRAIL, AlleyChoice.WARN, EmberChoice.SCOUT, pending, EntryChoice.WATCH, EntryClue.PAGE_MISSING, TAIL_AGAIN);
        route(SLICE_LOST, AlleyChoice.WARN, EmberChoice.SCOUT, pending, EntryChoice.CUT, EntryClue.PAGE_MISSING, LOST_FIRST);
        route(SMOKE_LOSS, AlleyChoice.WARN, EmberChoice.SMOKE, pending, EntryChoice.UNRECORDED, EntryClue.DESTROYED, LOST_FIRST);
        route(SILL_FEAR, AlleyChoice.FOLLOW, EmberChoice.PEEK, EmberOutcome.NAME_SEEN, EntryChoice.UNRECORDED, EntryClue.FULL, RUN_MISSING);
        route(HIDE_ALLEY, AlleyChoice.FOLLOW, EmberChoice.PEEK, EmberOutcome.DETECTED, EntryChoice.RUN, EntryClue.NONE, RUN_MISSING);
        route(HIDE_SURPRISE, AlleyChoice.FOLLOW, EmberChoice.PEEK, EmberOutcome.DETECTED, EntryChoice.CLIMB, EntryClue.NONE, GRIP_REPLY);
        route(HIDE_SURPRISE, AlleyChoice.FOLLOW, EmberChoice.PEEK, EmberOutcome.DETECTED, EntryChoice.CLIMB, EntryClue.NONE, GRIP_SMITH);
        route(HIDE_HALT, AlleyChoice.FOLLOW, EmberChoice.PEEK, EmberOutcome.DETECTED, EntryChoice.CHASED, EntryClue.NONE, RUN_MISSING);
        route(RELAY_HURRY, AlleyChoice.FOLLOW, EmberChoice.LEAVE, pending, EntryChoice.UNRECORDED, EntryClue.NONE, LOST_FIRST);
        route(ENTRY_REALIZE, AlleyChoice.DOOR, none, EmberOutcome.BOOK_SAVED, EntryChoice.UNRECORDED, EntryClue.FULL, CART_MATCH);
        route(AID_LOST, AlleyChoice.DOOR, none, EmberOutcome.BOOK_SCORCHED, EntryChoice.UNRECORDED, EntryClue.JOB_ONLY, CART_MATCH);
        route(REACH_ARM, AlleyChoice.WINDOW, EmberChoice.SHOUT, pending, EntryChoice.UNRECORDED, EntryClue.PAGE_MISSING, GRIP_REPLY);
        route(REACH_ARM, AlleyChoice.WINDOW, EmberChoice.SHOUT, pending, EntryChoice.UNRECORDED, EntryClue.PAGE_MISSING, GRIP_SMITH);
        route(TWIST_DEMAND, AlleyChoice.WINDOW, EmberChoice.OPEN, pending, EntryChoice.UNRECORDED, EntryClue.PAGE_MISSING, LOST_FIRST);
        route(FIGHT_FOLLOW, AlleyChoice.WINDOW, EmberChoice.LATE, pending, EntryChoice.FOLLOW, EntryClue.PAGE_MISSING, LOST_PAIR);
        route(FIGHT_SHOUT, AlleyChoice.WINDOW, EmberChoice.LATE, pending, EntryChoice.HELP, EntryClue.PAGE_MISSING, LOST_FIRST);
        route(FIGHT_LATE, AlleyChoice.WINDOW, EmberChoice.LATE, pending, EntryChoice.DELAY, EntryClue.PAGE_MISSING, LOST_FIRST);
        CellarTest.verify();
        assert paths == 26 && visited.equals(EnumSet.range(ASK_DENY, LOST_FIRST));
        System.out.println("PASS 20 saved starts, 26 paths, " + visited.size() + " beats, clues, swipe and rewind");
    }
}
