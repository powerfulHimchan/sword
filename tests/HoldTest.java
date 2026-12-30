package com.powerfulhimchan.sword;

import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

/** Scene 27 continues every scene-26 checkpoint without importing other routes' facts. */
final class HoldTest {
    private static int starts, endings, restores;
    private static final EnumSet<Beat> all = EnumSet.noneOf(Beat.class);

    static void from(OpeningStory previous) {
        assert previous.beat.isScene26End() && !previous.beat.isEnding();
        assert previous.holdChoice == HoldChoice.UNRECORDED;
        starts++;
        for (HoldChoice answer : HoldChoice.values()) {
            if (answer == HoldChoice.UNRECORDED) continue;
            OpeningStory s = OpeningRoutesTest.resume(previous);
            s.beat = s.beat.next(s);
            EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
            for (;;) {
                Beat b = s.beat;
                assert b.isHoldScene() && b.isRoadChapter() && !b.isRiverChapter() && path.add(b) : b;
                assert s.currentCut() != null && !s.dialogue().isBlank();
                assert s.roadChoice == previous.roadChoice && s.exitChoice == ExitChoice.CART;
                assert s.cellarChoice == previous.cellarChoice && s.liftOutcome == previous.liftOutcome
                        && s.struggleOutcome == previous.struggleOutcome && s.entryClue() == previous.entryClue();
                assert s.entryChoice == previous.entryChoice && s.emberOutcome == previous.emberOutcome
                        && s.repair == previous.repair;
                assert s.riverChoice == RiverChoice.UNRECORDED && s.landingChoice == LandingChoice.NONE;
                for (String other : new String[]{"소담", "연우", "김 대원", "다섯 꽃잎", "나루지기", "도장"})
                    assert !s.dialogue().contains(other) : b + " leaked " + other;
                // Stone floors no longer supply fresh physical wheel grooves.
                assert !s.dialogue().contains("바퀴 자국") && !s.dialogue().contains("수레 자국") : b;
                if (b == HOLD_RAMP_DOWN) assert s.dialogue().contains("등불이 사라진 쪽");
                if (b == HOLD_HALL) assert s.dialogue().contains("돌바닥") && !s.dialogue().contains("수레");
                // The exact earlier spoken order belongs only to LISTEN.
                if (s.dialogue().contains("아래층으로 데려가라는 말")) {
                    assert previous.roadChoice == RoadChoice.LISTEN && b == HOLD_LISTEN;
                }
                assert b.hasChoices() == (b == HOLD_PICK);
                assert b.timeLimitMs() == (b == HOLD_PICK ? 5000 : 0);
                assert b.action() == null;
                OpeningStory copy = OpeningRoutesTest.resume(s);
                assert copy.beat == b && copy.roadChoice == s.roadChoice && copy.holdChoice == s.holdChoice;
                assert copy.currentCut() == s.currentCut() && copy.dialogue().equals(s.dialogue());
                restores++;
                if (b.isScene27End()) break;
                if (b == HOLD_PICK) {
                    s.chooseHold(answer);
                    s.chooseHold(HoldChoice.TIMEOUT);
                    assert s.holdChoice == answer && s.beat == answer.result;
                } else s.beat = b.next(s);
                s = OpeningRoutesTest.resume(s);
            }
            assert path.contains(HOLD_RAMP) == (previous.roadChoice == RoadChoice.FOLLOW);
            assert path.contains(HOLD_RAMP_DOWN) == (previous.roadChoice == RoadChoice.FOLLOW);
            assert path.contains(HOLD_LISTEN) == (previous.roadChoice == RoadChoice.LISTEN);
            assert path.contains(HOLD_LISTEN_STEPS) == (previous.roadChoice == RoadChoice.LISTEN);
            assert path.contains(HOLD_MISSED) == (previous.roadChoice == RoadChoice.TIMEOUT);
            assert path.contains(HOLD_MISSED_STEPS) == (previous.roadChoice == RoadChoice.TIMEOUT);
            assert path.contains(HOLD_STAIRS_DOWN) == (previous.roadChoice != RoadChoice.FOLLOW);
            assert path.contains(HOLD_HALL) && path.contains(HOLD_PICK);
            assert path.contains(HOLD_RELEASE) == (answer == HoldChoice.RELEASE);
            assert path.contains(HOLD_ALARM) == (answer == HoldChoice.RELEASE);
            assert path.contains(HOLD_ORDER) == (answer == HoldChoice.WATCH);
            assert path.contains(HOLD_TRANSFER) == (answer == HoldChoice.WATCH);
            assert path.contains(HOLD_SUSPECT) == (answer == HoldChoice.TIMEOUT);
            assert s.beat == switch (answer) {
                case RELEASE -> HOLD_RELEASE_END;
                case WATCH -> HOLD_WATCH_END;
                case TIMEOUT -> HOLD_TIMEOUT_END;
                default -> throw new AssertionError();
            };
            assert !s.beat.isEnding() && s.beat.next(s).isCargoScene();
            CargoTest.from(s);
            OpeningStory back = OpeningRoutesTest.resume(s);
            assert back.previousChoice() == HOLD_PICK && back.rewindChoice();
            assert back.beat == HOLD_PICK && back.holdChoice == HoldChoice.UNRECORDED;
            assert back.roadChoice == previous.roadChoice && back.exitChoice == previous.exitChoice
                    && back.cellarChoice == previous.cellarChoice && back.liftOutcome == previous.liftOutcome;
            assert back.rewindChoice() && back.beat == ROAD_PICK && back.roadChoice == RoadChoice.UNRECORDED;
            assert back.rewindChoice() && back.beat == EXIT_CHOICE && back.exitChoice == ExitChoice.UNRECORDED;
            back.chooseExit(ExitChoice.TIMEOUT);
            while (!back.beat.isEnding()) {
                assert !back.beat.isRoadChapter();
                back.beat = back.beat.next(back);
            }
            assert back.beat == SEEN_END && back.roadChoice == RoadChoice.UNRECORDED
                    && back.holdChoice == HoldChoice.UNRECORDED;
            s.restart();
            assert s.roadChoice == RoadChoice.UNRECORDED && s.holdChoice == HoldChoice.UNRECORDED;
            all.addAll(path);
            endings++;
        }
    }

    static void verify() {
        assert starts == 26 * 3 * 2 * 3 : starts;
        assert endings == starts * 3 : endings;
        EnumSet<Beat> missing = EnumSet.range(HOLD_RAMP, HOLD_TIMEOUT_END);
        missing.removeAll(all);
        assert missing.isEmpty() : missing;
        for (RoadChoice route : RoadChoice.values()) {
            if (route == RoadChoice.UNRECORDED) continue;
            OpeningStory preview = new OpeningStory(PROLOGUE_RIVER, Repair.NONE, PostChoice.UNRECORDED,
                    DikeChoice.UNRECORDED, StorehouseChoice.UNRECORDED);
            preview.previewHold(route);
            assert preview.roadChoice == route && preview.holdChoice == HoldChoice.UNRECORDED;
            assert preview.beat == switch (route) {
                case FOLLOW -> HOLD_RAMP;
                case LISTEN -> HOLD_LISTEN;
                case TIMEOUT -> HOLD_MISSED;
                default -> throw new AssertionError();
            };
            assert preview.rewindChoice() && preview.beat == ROAD_PICK;
        }
        CargoTest.verify();
        System.out.printf("PASS scene 27: %d scene-26 entries, %d outcomes, %d restore checks, %d distinct beats, 3 shortcuts%n",
                starts,endings,restores,all.size());
    }
}
