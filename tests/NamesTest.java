package com.powerfulhimchan.sword;

import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;
import static com.powerfulhimchan.sword.OpeningStory.EntryChoice.*;
import static com.powerfulhimchan.sword.OpeningStory.EntryClue.*;

/** Scene 20 only. Start with the 14 saves available at the end of 0.6.4. */
public final class NamesTest {
    private static final EnumSet<Beat> visited = EnumSet.noneOf(Beat.class);
    private static final EnumSet<Beat> starts = EnumSet.noneOf(Beat.class);
    private static int paths;

    private static OpeningStory load(Beat b, AlleyChoice alley, EmberChoice ember,
                                     EmberOutcome outcome, EntryChoice choice) {
        OpeningStory s = new OpeningStory(Beat.restore(b.name()), Repair.GRIP, PostChoice.WAIT,
                DikeChoice.VILLAGE, StorehouseChoice.DOOR);
        s.alleyChoice = alley;
        s.emberChoice = ember;
        s.emberOutcome = outcome;
        s.entryChoice = EntryChoice.valueOf(choice.name());
        return s;
    }

    private static void route(Beat start, AlleyChoice alley, EmberChoice ember, EmberOutcome outcome,
                              EntryChoice choice, Beat end, EntryClue clue) {
        starts.add(start);
        OpeningStory s = load(start, alley, ember, outcome, UNRECORDED);
        assert !start.isEnding() && s.entryClue() == NONE;
        s.beat = start.next(s);
        EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
        boolean sawPage = false;
        while (true) {
            Beat b = s.beat;
            assert path.add(b) && b.isWarehouseChapter() : b;
            assert !s.dialogue().isBlank() && s.currentCut() != null && b.action() == null;
            if (s.currentCut() == Cut.ENTRY_PAGE) {
                assert s.entryClue() == FULL;
                sawPage = true;
            }
            if (b == STUB_OPEN) assert (s.currentCut() == Cut.ENTRY_BURNT) == (outcome == EmberOutcome.BOOK_SCORCHED);
            OpeningStory restored = load(b, alley, ember, outcome, s.entryChoice);
            assert restored.currentCut() == s.currentCut() && restored.entryClue() == s.entryClue();
            assert restored.previousChoice() == s.previousChoice() && b.next(s) == b.next(restored);
            s = restored;
            if (b == end) break;
            assert !b.isEnding();
            if (b.hasChoices()) {
                assert b == choice.prompt && b.next(s) == b && b.timeLimitMs() == 5000;
                int buttons = 0;
                for (EntryChoice candidate : EntryChoice.values()) {
                    if (candidate.prompt == b && candidate.label != null) buttons++;
                }
                assert buttons == 2;
                if (choice.label == null) assert EntryChoice.timeout(b) == choice;
                s.chooseEntry(choice);
                s.chooseEntry(EntryChoice.timeout(b));
                assert s.beat == choice.result;
            } else {
                assert b.timeLimitMs() == 0;
                s.beat = b.next(s);
            }
        }
        assert s.beat == end && !s.beat.isEnding() && s.beat.next(s) != end : start + " -> " + s.beat;
        assert s.entryChoice == choice && s.entryClue() == clue : start;
        assert sawPage == (clue == FULL);
        assert path.contains(ENTRY_DATE) == (start == KEY_GLANCE);
        assert path.contains(ENTRY_START) == (start == FLOOR_EXIT);
        assert path.contains(STUB_NAME) == (start == DESK_SAVED);
        assert path.contains(AID_JOB) == (start == FLOOR_OUT);
        assert path.contains(STUB_ECHO) == (alley == AlleyChoice.WRISTS);
        OpeningStory reset = load(end, alley, ember, outcome, choice);
        reset.restart();
        assert reset.entryChoice == UNRECORDED && reset.entryClue() == NONE;
        if (choice != UNRECORDED) {
            assert s.rewindChoice() && s.beat == choice.prompt;
            assert s.entryChoice == UNRECORDED && s.emberOutcome == outcome && s.emberChoice == ember;
            assert s.entryClue() == (start == BLADE_LATE ? PAGE_MISSING : NONE);
        }
        if (ember != EmberChoice.UNRECORDED) {
            assert s.rewindChoice() && s.beat == ember.prompt && s.emberOutcome == EmberOutcome.PENDING;
        }
        assert s.rewindChoice() && s.beat == alley.prompt && s.entryClue() == NONE;
        paths++;
        visited.addAll(path);
    }

    public static void main(String[] args) {
        if (!NamesTest.class.desiredAssertionStatus()) throw new IllegalStateException("Run with -ea");
        EmberChoice none = EmberChoice.UNRECORDED;
        EmberOutcome pending = EmberOutcome.PENDING;
        route(KEY_GLANCE, AlleyChoice.POUCH, none, pending, UNRECORDED, ENTRY_REALIZE, FULL);
        route(DESK_SAVED, AlleyChoice.WRISTS, none, EmberOutcome.BOOK_SAVED, UNRECORDED, STUB_SIGNAL, NAME_ONLY);
        route(DESK_BURNT, AlleyChoice.WRISTS, none, EmberOutcome.BOOK_SCORCHED, UNRECORDED, STUB_SIGNAL, PAGE_MISSING);
        route(FORK_REPORT, AlleyChoice.WARN, EmberChoice.REPORT, pending, UNRECORDED, BACK_EMPTY, BOOK_MISSING);
        route(FORK_SCOUT, AlleyChoice.WARN, EmberChoice.SCOUT, pending, KNOCK, SLICE_SPOTTED, NONE);
        route(FORK_SCOUT, AlleyChoice.WARN, EmberChoice.SCOUT, pending, WATCH, SLICE_TRAIL, PAGE_MISSING);
        route(FORK_SCOUT, AlleyChoice.WARN, EmberChoice.SCOUT, pending, CUT, SLICE_LOST, PAGE_MISSING);
        route(FORK_MISSED, AlleyChoice.WARN, EmberChoice.SMOKE, pending, UNRECORDED, SMOKE_LOSS, DESTROYED);
        route(PEEK_SEEN, AlleyChoice.FOLLOW, EmberChoice.PEEK, EmberOutcome.NAME_SEEN, UNRECORDED, SILL_FEAR, FULL);
        route(PEEK_CAUGHT, AlleyChoice.FOLLOW, EmberChoice.PEEK, EmberOutcome.DETECTED, RUN, HIDE_ALLEY, NONE);
        route(PEEK_CAUGHT, AlleyChoice.FOLLOW, EmberChoice.PEEK, EmberOutcome.DETECTED, CLIMB, HIDE_SURPRISE, NONE);
        route(PEEK_CAUGHT, AlleyChoice.FOLLOW, EmberChoice.PEEK, EmberOutcome.DETECTED, CHASED, HIDE_HALT, NONE);
        route(PEEK_LEAVE, AlleyChoice.FOLLOW, EmberChoice.LEAVE, pending, UNRECORDED, RELAY_HURRY, NONE);
        route(FLOOR_EXIT, AlleyChoice.DOOR, none, EmberOutcome.BOOK_SAVED, UNRECORDED, ENTRY_REALIZE, FULL);
        route(FLOOR_OUT, AlleyChoice.DOOR, none, EmberOutcome.BOOK_SCORCHED, UNRECORDED, AID_LOST, JOB_ONLY);
        route(BLADE_TURN, AlleyChoice.WINDOW, EmberChoice.SHOUT, pending, UNRECORDED, REACH_ARM, PAGE_MISSING);
        route(BLADE_TARGET, AlleyChoice.WINDOW, EmberChoice.OPEN, pending, UNRECORDED, TWIST_DEMAND, PAGE_MISSING);
        route(BLADE_LATE, AlleyChoice.WINDOW, EmberChoice.LATE, pending, FOLLOW, FIGHT_FOLLOW, PAGE_MISSING);
        route(BLADE_LATE, AlleyChoice.WINDOW, EmberChoice.LATE, pending, HELP, FIGHT_SHOUT, PAGE_MISSING);
        route(BLADE_LATE, AlleyChoice.WINDOW, EmberChoice.LATE, pending, DELAY, FIGHT_LATE, PAGE_MISSING);
        assert starts.size() == 14 && paths == 20;
        assert visited.equals(EnumSet.range(WRIST_WARN, ENTRY_REALIZE));
        System.out.println("PASS 14 saved starts, 20 paths, " + visited.size() + " beats, clues, restore and rewind");
    }
}
