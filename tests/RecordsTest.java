package com.powerfulhimchan.sword;

import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

/** Begin at the six saved scenes that used to end 0.6.2. */
public final class RecordsTest {
    private static final EnumSet<Beat> visited = EnumSet.noneOf(Beat.class);

    private static OpeningStory resume(Beat beat, EscortChoice escort, AlleyChoice choice) {
        OpeningStory s = new OpeningStory(Beat.restore(beat.name()), Repair.GRIP, PostChoice.WAIT,
                DikeChoice.VILLAGE, StorehouseChoice.DOOR);
        s.escortChoice = EscortChoice.valueOf(escort.name());
        s.alleyChoice = AlleyChoice.valueOf(choice.name());
        return s;
    }

    private static void check(EscortChoice escort, AlleyChoice choice, Beat first, Beat last) {
        OpeningStory s = resume(choice.result, escort, choice);
        assert s.beat.next(s) == first;
        EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
        while (true) {
            Beat b = s.beat;
            assert path.add(b) && b.isWarehouseChapter() : b;
            assert !s.dialogue().isBlank() && s.currentCut() != null;
            assert b.action() == null && !b.hasChoices() && b.timeLimitMs() == 0;
            assert s.previousChoice() == choice.prompt;
            OpeningStory restored = resume(b, escort, choice);
            assert restored.dialogue().equals(s.dialogue()) && restored.currentCut() == s.currentCut();
            assert restored.beat.next(restored) == b.next(s);
            assert restored.rewindChoice() && restored.beat == choice.prompt;
            assert restored.escortChoice == escort && restored.alleyChoice == AlleyChoice.UNRECORDED;
            if (b == last) break;
            assert !b.isEnding();
            s.beat = b.next(s);
        }
        assert s.beat == last && last.next(s) != last && s.alleyChoice == choice : s.beat;
        assert path.contains(RECORD_COMPARE) == (choice == AlleyChoice.POUCH);
        assert path.contains(RECORD_DRAIN) == (choice == AlleyChoice.POUCH);
        assert path.contains(RECORD_NOTE) == (choice == AlleyChoice.WRISTS);
        assert path.contains(RECORD_POUCH) == (choice == AlleyChoice.WRISTS);
        assert path.contains(CART_DESTROY) == (choice == AlleyChoice.WARN);
        assert path.contains(WATCH_BURN) == (choice == AlleyChoice.FOLLOW);
        assert path.contains(LAMP_TILT) == (choice == AlleyChoice.DOOR);
        assert path.contains(PAGE_HIDE) == (choice == AlleyChoice.WINDOW);
        path.remove(choice.result);
        assert path.stream().noneMatch(visited::contains);
        visited.addAll(path);
    }

    public static void main(String[] args) {
        if (!RecordsTest.class.desiredAssertionStatus()) throw new IllegalStateException("Run with -ea");
        check(EscortChoice.REPORT, AlleyChoice.POUCH, RECORD_COINS, RECORD_CHASE);
        check(EscortChoice.REPORT, AlleyChoice.WRISTS, RECORD_CATCH, RECORD_PURSUE);
        check(EscortChoice.FOLLOW, AlleyChoice.WARN, CART_SHOCK, CART_LEDGER);
        check(EscortChoice.FOLLOW, AlleyChoice.FOLLOW, WATCH_ARRIVE, WATCH_FEAR);
        check(EscortChoice.TIMEOUT, AlleyChoice.DOOR, LAMP_ENTRY, LAMP_LATE);
        check(EscortChoice.TIMEOUT, AlleyChoice.WINDOW, PAGE_PEEK, PAGE_WITNESS);
        assert visited.equals(EnumSet.range(RECORD_COINS, PAGE_WITNESS));
        System.out.println("PASS 6 records routes, " + visited.size() + " new beats, restore and rewind");
    }
}
