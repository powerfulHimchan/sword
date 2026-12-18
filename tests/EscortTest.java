package com.powerfulhimchan.sword;

import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

/** Start at the four 0.6.0 stopping points. No chapter-one traversal. */
public final class EscortTest {
    private static final EnumSet<Beat> visited = EnumSet.noneOf(Beat.class);

    private static void run(Beat start, FireChoice first, FireOutcome result, EscortChoice choice) {
        OpeningStory s = new OpeningStory(Beat.restore(start.name()), Repair.GRIP, PostChoice.WAIT,
                DikeChoice.VILLAGE, StorehouseChoice.UNRECORDED);
        s.alarmChoice = AlarmChoice.WAREHOUSE;
        s.fireChoice = first;
        s.fireOutcome = result;
        assert start.next(s) == ESCORT_FAMILY;
        EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
        boolean visible = false;
        while (true) {
            Beat b = s.beat;
            assert path.add(b) && b.isWarehouseChapter() : b;
            visited.add(b);
            assert !s.dialogue().isBlank() && s.currentCut() != null;
            if (b == ESCORT_FACE) visible = true;
            assert b.speaker != (visible ? Speaker.BLACK_CLOAK : Speaker.PRISONER) : b;
            assert b.timeLimitMs() == (b == ESCORT_CHOICE ? 5000 : 0);
            if (b == ESCORT_REPORT_END || b == ESCORT_TRAIL_END || b == ESCORT_LATE_END) break;
            if (b.hasChoices()) {
                assert b == ESCORT_CHOICE && b.next(s) == b && s.previousChoice() == FIRE_CHOICE;
                s.chooseEscort(choice);
                s.chooseEscort(EscortChoice.REPORT);
                assert s.escortChoice == choice;
            } else {
                s.beat = b.next(s);
            }
        }
        assert path.contains(ESCORT_SPOT) == (result == FireOutcome.KEY_CLUE);
        assert path.contains(ESCORT_INTERCEPT) == (result == FireOutcome.TRUST);
        assert path.contains(ESCORT_RUN) == (result == FireOutcome.DELAY || result == FireOutcome.NARROW_ESCAPE);
        assert path.contains(ESCORT_KEY) == (result == FireOutcome.KEY_CLUE);
        assert path.contains(ESCORT_GRAB) && path.contains(ESCORT_THREE) && path.contains(ESCORT_TWO_TAPS);
        assert (s.beat == ESCORT_REPORT_END) == (choice == EscortChoice.REPORT);
        assert (s.beat == ESCORT_TRAIL_END) == (choice == EscortChoice.FOLLOW);
        assert (s.beat == ESCORT_LATE_END) == (choice == EscortChoice.TIMEOUT);
        assert s.rewindChoice() && s.beat == ESCORT_CHOICE && s.escortChoice == EscortChoice.UNRECORDED;
        assert s.fireChoice == first && s.fireOutcome == result;
        assert s.rewindChoice() && s.beat == FIRE_CHOICE && s.fireOutcome == FireOutcome.PENDING;
        s.escortChoice = choice;
        s.restart();
        assert s.escortChoice == EscortChoice.UNRECORDED;
    }

    public static void main(String[] args) {
        if (!EscortTest.class.desiredAssertionStatus()) throw new IllegalStateException("Run with -ea");
        for (EscortChoice choice : EscortChoice.values()) {
            if (choice == EscortChoice.UNRECORDED) continue;
            run(FIRE_SECRET, FireChoice.LURE, FireOutcome.KEY_CLUE, choice);
            run(FIRE_NARROW, FireChoice.LURE, FireOutcome.NARROW_ESCAPE, choice);
            run(FIRE_TRUST, FireChoice.EXPOSE, FireOutcome.TRUST, choice);
            run(FIRE_QUEUE, FireChoice.EXPOSE, FireOutcome.DELAY, choice);
        }
        EnumSet<Beat> missing = EnumSet.range(ESCORT_FAMILY, ESCORT_LATE_END);
        missing.removeAll(visited);
        assert missing.isEmpty() : missing;
        System.out.println("PASS 12 escort paths, " + (visited.size() - 4) + " new beats");
    }
}
