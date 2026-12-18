package com.powerfulhimchan.sword;

import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

/** Resume directly from each 0.6.1 endpoint with and without both clues. */
public final class AlleyTest {
    private static final EnumSet<Beat> visited = EnumSet.noneOf(Beat.class);

    private static void run(EscortChoice escort, JunctionChoice junction, FireOutcome fire,
                            Beat start, Beat prompt, AlleyChoice choice, Beat expected) {
        OpeningStory s = new OpeningStory(Beat.restore(start.name()), Repair.GRIP, PostChoice.WAIT,
                DikeChoice.VILLAGE, StorehouseChoice.UNRECORDED);
        s.escortChoice = escort;
        s.junctionChoice = junction;
        s.fireOutcome = fire;
        EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
        while (s.beat != expected) {
            assert !s.beat.isEnding() : s.beat;
            Beat b = s.beat;
            assert path.add(b) && b.isWarehouseChapter() && b.timeLimitMs() == 0 : b;
            assert !s.dialogue().isBlank() && s.currentCut() != null;
            if (b.hasChoices()) {
                assert b == prompt && b.next(s) == b;
                int options = 0;
                for (AlleyChoice other : AlleyChoice.values()) {
                    if (other.prompt == b) options++;
                    else s.chooseAlley(other);
                }
                assert options == 2 && s.beat == b && s.alleyChoice == AlleyChoice.UNRECORDED;
                s.chooseAlley(choice);
                s.chooseAlley(AlleyChoice.POUCH);
            } else {
                s.beat = b.next(s);
            }
        }
        assert s.beat == expected && s.alleyChoice == choice;
        assert s.beat.isWarehouseChapter() && s.beat.next(s) != expected;
        assert !s.dialogue().isBlank() && s.currentCut() == Cut.valueOf(expected.name());
        boolean follow = escort == EscortChoice.FOLLOW;
        assert path.contains(ALLEY_DRAWER) == (follow && junction == JunctionChoice.POST);
        assert path.contains(ALLEY_KEY) == (follow && fire == FireOutcome.KEY_CLUE);
        assert path.contains(ALLEY_INSIDE) == follow;
        assert path.contains(ALLEY_DISARM) == (escort == EscortChoice.REPORT);
        assert path.contains(ALLEY_RETURN) == (escort == EscortChoice.TIMEOUT);
        visited.addAll(path);
        visited.add(expected);
        assert s.rewindChoice() && s.beat == prompt && s.alleyChoice == AlleyChoice.UNRECORDED;
        assert s.escortChoice == escort && s.fireOutcome == fire && s.junctionChoice == junction;
        assert s.rewindChoice() && s.beat == ESCORT_CHOICE;
        s.alleyChoice = choice;
        s.restart();
        assert s.alleyChoice == AlleyChoice.UNRECORDED;
    }

    public static void main(String[] args) {
        if (!AlleyTest.class.desiredAssertionStatus()) throw new IllegalStateException("Run with -ea");
        for (JunctionChoice j : new JunctionChoice[]{JunctionChoice.POST, JunctionChoice.VILLAGE}) {
            for (FireOutcome f : FireOutcome.values()) {
                if (f == FireOutcome.PENDING) continue;
                run(EscortChoice.REPORT, j, f, ESCORT_REPORT_END, SEARCH_CHOICE, AlleyChoice.POUCH, SEARCH_POUCH);
                run(EscortChoice.REPORT, j, f, ESCORT_REPORT_END, SEARCH_CHOICE, AlleyChoice.WRISTS, SEARCH_WRISTS);
                run(EscortChoice.FOLLOW, j, f, ESCORT_TRAIL_END, SHADOW_CHOICE, AlleyChoice.WARN, SHADOW_WARN);
                run(EscortChoice.FOLLOW, j, f, ESCORT_TRAIL_END, SHADOW_CHOICE, AlleyChoice.FOLLOW, SHADOW_FOLLOW);
                run(EscortChoice.TIMEOUT, j, f, ESCORT_LATE_END, APPROACH_CHOICE, AlleyChoice.DOOR, APPROACH_DOOR);
                run(EscortChoice.TIMEOUT, j, f, ESCORT_LATE_END, APPROACH_CHOICE, AlleyChoice.WINDOW, APPROACH_WINDOW);
            }
        }
        EnumSet<Beat> missing = EnumSet.range(ALLEY_HANDOFF, APPROACH_WINDOW);
        missing.removeAll(visited);
        assert missing.isEmpty() : missing;
        System.out.println("PASS 48 alley paths, " + (visited.size() - 3) + " new beats");
    }
}
