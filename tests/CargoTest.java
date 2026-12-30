package com.powerfulhimchan.sword;

import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

/** Actual scene-27 saved endpoints lead to scene 28 without importing facts from other branches. */
final class CargoTest {
    private static int starts, endings, restores;
    private static final EnumSet<Beat> all = EnumSet.noneOf(Beat.class);

    static void from(OpeningStory previous) {
        assert previous.beat.isScene27End() && !previous.beat.isEnding();
        assert previous.cargoChoice == CargoChoice.UNRECORDED;
        starts++;
        for (CargoChoice answer : CargoChoice.values()) {
            if (answer == CargoChoice.UNRECORDED) continue;
            OpeningStory s = OpeningRoutesTest.resume(previous);
            s.beat = s.beat.next(s);
            EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
            for (;;) {
                Beat b = s.beat;
                String line = s.dialogue();
                assert b.isCargoScene() && b.isRoadChapter() && !b.isRiverChapter() && path.add(b) : b;
                assert !line.isBlank() && s.currentCut() != null;
                assert s.roadChoice == previous.roadChoice && s.holdChoice == previous.holdChoice;
                assert s.exitChoice == ExitChoice.CART && s.cellarChoice == previous.cellarChoice;
                assert s.repair == previous.repair && s.liftOutcome == previous.liftOutcome
                        && s.struggleOutcome == previous.struggleOutcome && s.entryClue() == previous.entryClue();
                assert s.entryChoice == previous.entryChoice && s.emberOutcome == previous.emberOutcome;
                assert s.riverChoice == RiverChoice.UNRECORDED && s.landingChoice == LandingChoice.NONE;
                if (line.contains("도식") || b.speaker == Speaker.DOSIK || b.speaker == Speaker.FREED_CAPTIVE) {
                    assert previous.holdChoice == HoldChoice.RELEASE : b;
                }
                if (b.speaker == Speaker.DOSIK) assert path.contains(CARGO_NAME);
                if (line.contains("동문 쪽으로 먼저") || line.contains("작업실")) {
                    assert answer == CargoChoice.FOLLOW && s.cargoChoice == answer && path.contains(CARGO_TAIL) : b;
                }
                if (b == CARGO_UNIFORM || line.contains("상자 속 경비대 옷")) {
                    assert answer == CargoChoice.INSPECT && s.cargoChoice == answer && path.contains(CARGO_OPEN) : b;
                }
                assert !line.contains("바퀴 자국") && !line.contains("수레 자국");
                for (String other : new String[]{"소담", "연우", "김 대원", "김도현", "다섯 꽃잎", "나루지기"})
                    assert !line.contains(other) : b + " imported " + other;
                assert b.hasChoices() == (b == CARGO_PICK);
                assert b.timeLimitMs() == (b == CARGO_PICK ? 5000 : 0);
                assert b.action() == null;
                OpeningStory copy = OpeningRoutesTest.resume(s);
                assert copy.beat == b && copy.roadChoice == s.roadChoice && copy.holdChoice == s.holdChoice
                        && copy.cargoChoice == s.cargoChoice && copy.dialogue().equals(line)
                        && copy.currentCut() == s.currentCut();
                restores++;
                if (b.isScene28End()) break;
                if (b == CARGO_PICK) {
                    s.chooseCargo(answer);
                    s.chooseCargo(CargoChoice.TIMEOUT);
                    assert s.cargoChoice == answer && s.beat == answer.result;
                } else s.beat = b.next(s);
                s = OpeningRoutesTest.resume(s);
            }
            assert path.contains(CARGO_RELEASE_MOVE) == (previous.holdChoice == HoldChoice.RELEASE);
            assert path.contains(CARGO_NAME) == (previous.holdChoice == HoldChoice.RELEASE);
            assert path.contains(CARGO_WAIT) == (previous.holdChoice == HoldChoice.RELEASE);
            assert path.contains(CARGO_WATCH_ROOM) == (previous.holdChoice == HoldChoice.WATCH);
            assert path.contains(CARGO_LATE_CLEAR) == (previous.holdChoice == HoldChoice.TIMEOUT);
            assert path.contains(CARGO_ARRIVE) && path.contains(CARGO_PICK);
            assert path.contains(CARGO_DEST) == (answer == CargoChoice.FOLLOW);
            assert path.contains(CARGO_OPEN) == (answer == CargoChoice.INSPECT);
            assert path.contains(CARGO_OTHER) == (answer == CargoChoice.TIMEOUT);
            assert s.beat == switch (answer) {
                case FOLLOW -> CARGO_FOLLOW_END;
                case INSPECT -> CARGO_INSPECT_END;
                case TIMEOUT -> CARGO_TIMEOUT_END;
                default -> throw new AssertionError();
            };
            assert !s.beat.isEnding() && s.beat.next(s).isAnvilScene();
            AnvilTest.from(s);
            OpeningStory back = OpeningRoutesTest.resume(s);
            assert back.previousChoice() == CARGO_PICK && back.rewindChoice();
            assert back.beat == CARGO_PICK && back.cargoChoice == CargoChoice.UNRECORDED;
            assert back.holdChoice == previous.holdChoice && back.roadChoice == previous.roadChoice
                    && back.cellarChoice == previous.cellarChoice && back.exitChoice == previous.exitChoice;
            assert back.rewindChoice() && back.beat == HOLD_PICK && back.holdChoice == HoldChoice.UNRECORDED;
            assert back.rewindChoice() && back.beat == ROAD_PICK && back.roadChoice == RoadChoice.UNRECORDED;
            assert back.rewindChoice() && back.beat == EXIT_CHOICE && back.exitChoice == ExitChoice.UNRECORDED;
            s.restart();
            assert s.cargoChoice == CargoChoice.UNRECORDED && s.holdChoice == HoldChoice.UNRECORDED
                    && s.roadChoice == RoadChoice.UNRECORDED;
            all.addAll(path);
            endings++;
        }
    }

    static void verify() {
        assert starts == 26 * 3 * 2 * 3 * 3 : starts;
        assert endings == starts * 3 : endings;
        EnumSet<Beat> absent = EnumSet.range(CARGO_RELEASE_MOVE, CARGO_TIMEOUT_END);
        absent.removeAll(all);
        assert absent.isEmpty() : absent;
        for (RoadChoice r : RoadChoice.values()) {
            if (r == RoadChoice.UNRECORDED) continue;
            for (HoldChoice h : HoldChoice.values()) {
                if (h == HoldChoice.UNRECORDED) continue;
                OpeningStory p = new OpeningStory(PROLOGUE_RIVER, Repair.NONE, PostChoice.UNRECORDED,
                        DikeChoice.UNRECORDED, StorehouseChoice.UNRECORDED);
                p.previewCargo(r, h);
                assert p.holdChoice == h && p.roadChoice == r && p.cargoChoice == CargoChoice.UNRECORDED;
                assert p.beat == switch (h) {
                    case RELEASE -> CARGO_RELEASE_MOVE;
                    case WATCH -> CARGO_WATCH_MOVE;
                    case TIMEOUT -> CARGO_LATE_CALL;
                    default -> throw new AssertionError();
                };
                assert p.rewindChoice() && p.beat == HOLD_PICK;
            }
        }
        AnvilTest.verify();
        System.out.printf("PASS scene 28: %d scene-27 entries, %d outcomes, %d restore checks, %d distinct beats, 9 preview combinations%n",
                starts, endings, restores, all.size());
    }
}
