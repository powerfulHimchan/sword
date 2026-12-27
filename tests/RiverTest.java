package com.powerfulhimchan.sword;

import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

public final class RiverTest {
    private static final EnumSet<Beat> visited = EnumSet.noneOf(Beat.class);
    private static int routes;

    private static void route(BoatChoice boat, GateChoice gate, PaperChoice paper,
                              boolean unseen, RiverChoice answer) {
        OpeningStory s = new OpeningStory(ALARM_CHOICE, Repair.GRIP, PostChoice.WAIT,
                DikeChoice.BRIDGE, StorehouseChoice.DOOR);
        boolean landing = boat != BoatChoice.UNRECORDED;
        s.duty = landing ? Duty.LANDING : Duty.WHEEL;
        s.boatChoice = boat;
        s.gateChoice = gate;
        s.paperChoice = paper;
        s.crossedUnseen = unseen;
        s.chooseAlarm(AlarmChoice.PURSUE);
        assert s.beat == RIVER_TITLE && s.beat.isTitle();
        assert s.beat.next(s) == ALARM_PURSUIT && !ALARM_PURSUIT.isEnding();
        assert s.currentCut() == Cut.RIVER_TITLE;
        // A pre-0.6.7 save may point directly at this former ending.
        s.beat = Beat.restore("ALARM_PURSUIT");
        EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
        for (;;) {
            Beat b = s.beat;
            assert b.isRiverChapter() && !b.isWarehouseChapter() && path.add(b) : b;
            assert !s.dialogue().isBlank() && s.currentCut() != null && b.action() == null : b;
            assert b.timeLimitMs() == (b == RIVER_CHOICE ? 5000 : 0);
            if (b.cut == Cut.ALARM_PURSUIT) assert (s.currentCut() == Cut.ALARM_PURSUIT) == unseen;
            if (b == PURSUIT_PAIR) {
                assert s.dialogue().contains("보따리") == unseen;
                assert s.currentCut() == (unseen ? Cut.RIVER_MEETING_BUNDLE : Cut.RIVER_MEETING);
            }
            if (b == BANK_ORDER) {
                assert s.dialogue().contains("여분 모자");
                assert s.dialogue().contains("보따리") == unseen;
            }
            if (b == MAT_HOME) assert b.speaker == Speaker.RIVER_GIRL;
            if (b == MAT_ORDER) assert path.contains(MAT_GONE) && path.contains(MAT_LAND);
            if (b == BANK_REPLY) assert path.contains(BANK_COVER);
            OpeningStory restored = OpeningRoutesTest.resume(s);
            assert restored.currentCut() == s.currentCut() && restored.dialogue().equals(s.dialogue());
            assert restored.riverChoice == s.riverChoice && b.next(restored) == b.next(s) : b;
            s = restored;
            if (b == RIVER_SAFE || b == RIVER_TRACK || b == RIVER_BLOCK) break;
            if (b == RIVER_CHOICE) {
                assert b.hasChoices() && b.next(s) == b && s.previousChoice() == ALARM_CHOICE;
                s.chooseRiver(RiverChoice.UNRECORDED);
                assert s.beat == b;
                s.chooseRiver(answer);
                s.chooseRiver(RiverChoice.TIMEOUT);
                assert s.riverChoice == answer && s.beat == answer.result;
            } else {
                assert !b.hasChoices();
                s.beat = b.next(s);
            }
        }
        assert path.contains(BANK_RECALL) == landing && path.contains(BANK_WHEEL) != landing;
        assert path.contains(BANK_SAVED) == (boat == BoatChoice.SECURE);
        assert path.contains(BANK_ADRIFT) == (landing && boat != BoatChoice.SECURE);
        assert path.contains(MAT_LIFT) && path.contains(MAT_ORDER) && path.contains(RIVER_CHOICE);
        assert s.beat == switch (answer) {
            case FREE -> RIVER_SAFE;
            case HIDE -> RIVER_TRACK;
            case TIMEOUT -> RIVER_BLOCK;
            default -> throw new AssertionError();
        };
        assert !s.beat.isEnding() && s.beat.next(s) != s.beat;
        BankTest.continueSave(s);
        assert s.rewindChoice() && s.beat == RIVER_CHOICE;
        assert s.riverChoice == RiverChoice.UNRECORDED && s.boatChoice == boat && s.crossedUnseen == unseen;
        assert s.rewindChoice() && s.beat == ALARM_CHOICE;
        assert s.alarmChoice == AlarmChoice.UNRECORDED;
        s.chooseAlarm(AlarmChoice.WAREHOUSE);
        assert s.beat == ALARM_RESCUE && s.beat.next(s) == FIRE_TITLE;
        s.restart();
        assert s.riverChoice == RiverChoice.UNRECORDED;
        visited.addAll(path);
        routes++;
    }

    public static void main(String[] args) {
        if (!RiverTest.class.desiredAssertionStatus()) throw new IllegalStateException("Run with -ea");
        for (BoatChoice boat : BoatChoice.values()) {
            for (GateChoice gate : GateChoice.values()) {
                if ((gate == GateChoice.UNRECORDED) == (boat == BoatChoice.UNRECORDED)) continue;
                for (PaperChoice paper : PaperChoice.values()) {
                    if (paper == PaperChoice.UNRECORDED) continue;
                    for (RiverChoice choice : RiverChoice.values()) {
                        if (choice == RiverChoice.UNRECORDED) continue;
                        route(boat, gate, paper, false, choice);
                        if (paper == PaperChoice.FOLLOW) route(boat, gate, paper, true, choice);
                    }
                }
            }
        }
        assert routes == 60;
        BankTest.verify();
        EnumSet<Beat> expected = EnumSet.range(PURSUIT_CALL, RIVER_BLOCK);
        expected.add(ALARM_PURSUIT);
        assert visited.equals(expected);
        RescueTimer clock = new RescueTimer(RIVER_CHOICE.timeLimitMs(), 5000);
        clock.start(100);
        clock.pause(3100);
        clock = new RescueTimer(5000, clock.remainingAt(7000));
        clock.start(9000);
        assert !clock.expired(10999) && clock.expired(11000);
        System.out.println("PASS " + routes + " river routes, " + visited.size()
                + " beats, 5s timer, saves, rewind and chapter switch");
    }
}
