package com.powerfulhimchan.sword;

import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

/** Every carried-forward scene-28 save preserves its physical position and known facts. */
final class AnvilTest {
    private static int starts, endings, restores;
    private static final EnumSet<Beat> all = EnumSet.noneOf(Beat.class);

    static void from(OpeningStory previous) {
        assert previous.beat.isScene28End() && !previous.beat.isEnding();
        assert previous.anvilChoice == AnvilChoice.UNRECORDED;
        starts++;
        for (AnvilChoice answer : AnvilChoice.values()) {
            if (answer == AnvilChoice.UNRECORDED) continue;
            OpeningStory s = OpeningRoutesTest.resume(previous);
            s.beat = s.beat.next(s);
            EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
            boolean rescued = previous.holdChoice == HoldChoice.RELEASE;
            for (;;) {
                Beat b = s.beat;
                String line = s.dialogue();
                Cut cut = s.currentCut();
                assert b.isAnvilScene() && b.isRoadChapter() && !b.isRiverChapter() && path.add(b) : b;
                assert !line.isBlank() && cut != null;
                assert s.roadChoice == previous.roadChoice && s.holdChoice == previous.holdChoice
                        && s.cargoChoice == previous.cargoChoice;
                assert s.exitChoice == ExitChoice.CART && s.cellarChoice == previous.cellarChoice
                        && s.repair == previous.repair && s.liftOutcome == previous.liftOutcome
                        && s.struggleOutcome == previous.struggleOutcome && s.entryClue() == previous.entryClue()
                        && s.entryChoice == previous.entryChoice && s.emberOutcome == previous.emberOutcome;
                assert s.riverChoice == RiverChoice.UNRECORDED && s.landingChoice == LandingChoice.NONE;
                if (line.contains("도식") || cut == Cut.ANVIL_PAIR || cut == Cut.ANVIL_CLOSED_PAIR || cut == Cut.CARGO_REFUGE
                        || b.speaker == Speaker.DOSIK) assert rescued : b;
                if (b.cut == Cut.ANVIL_HALL) assert cut == (rescued ? Cut.ANVIL_PAIR : Cut.ANVIL_HALL);
                if (b == ANVIL_APPROACH || b == ANVIL_PEER || b == ANVIL_RETURN
                        || b == ANVIL_LISTEN_END || b == ANVIL_LATE) assert line.contains("빈방") : b;
                if (b.cut == Cut.ANVIL_CLOSED) assert cut == (rescued ? Cut.ANVIL_CLOSED_PAIR : Cut.ANVIL_CLOSED);
                if (line.contains("작업실에 남겨")) assert previous.cargoChoice == CargoChoice.FOLLOW : b;
                if (line.contains("경비대 옷")) assert previous.cargoChoice == CargoChoice.INSPECT : b;
                if (line.contains("새벽 종")) assert answer == AnvilChoice.LISTEN && s.anvilChoice == answer
                        && path.contains(ANVIL_DEADLINE) : b;
                if (line.contains("시간을 벌어")) assert answer == AnvilChoice.TALK && s.anvilChoice == answer
                        && path.contains(ANVIL_SIGNAL) : b;
                if (b == ANVIL_RECOGNIZE || b == ANVIL_HANDS) assert path.contains(ANVIL_PEER);
                assert !line.contains("바퀴 자국") && !line.contains("수레 자국");
                for (String other : new String[]{"소담", "연우", "김 대원", "김도현", "나루지기"})
                    assert !line.contains(other) : b + " imported " + other;
                assert b.hasChoices() == (b == ANVIL_PICK);
                assert b.timeLimitMs() == (b == ANVIL_PICK ? 5000 : 0);
                assert b.action() == null;
                OpeningStory copy = OpeningRoutesTest.resume(s);
                assert copy.beat == b && copy.roadChoice == s.roadChoice && copy.holdChoice == s.holdChoice
                        && copy.cargoChoice == s.cargoChoice && copy.anvilChoice == s.anvilChoice
                        && copy.dialogue().equals(line) && copy.currentCut() == cut;
                restores++;
                if (b.isScene29End()) break;
                if (b == ANVIL_PICK) {
                    s.chooseAnvil(answer);
                    s.chooseAnvil(AnvilChoice.TIMEOUT);
                    assert s.anvilChoice == answer && s.beat == answer.result;
                } else s.beat = b.next(s);
                s = OpeningRoutesTest.resume(s);
            }
            assert path.contains(ANVIL_FROM_FOLLOW) == (previous.cargoChoice == CargoChoice.FOLLOW);
            assert path.contains(ANVIL_FROM_INSPECT) == (previous.cargoChoice == CargoChoice.INSPECT);
            assert path.contains(ANVIL_FROM_TIMEOUT) == (previous.cargoChoice == CargoChoice.TIMEOUT);
            assert path.contains(ANVIL_REJOIN) == rescued && path.contains(ANVIL_TOGETHER) == rescued;
            assert path.contains(ANVIL_TELL_FOLLOW) == (rescued && previous.cargoChoice == CargoChoice.FOLLOW);
            assert path.contains(ANVIL_TELL_INSPECT) == (rescued && previous.cargoChoice == CargoChoice.INSPECT);
            assert path.contains(ANVIL_TELL_LATE) == (rescued && previous.cargoChoice == CargoChoice.TIMEOUT);
            assert path.contains(ANVIL_HINT_FOLLOW) == (previous.cargoChoice == CargoChoice.FOLLOW);
            assert path.contains(ANVIL_BAY) && path.contains(ANVIL_PEER) && path.contains(ANVIL_PICK);
            assert path.contains(ANVIL_PROMISE) == (answer == AnvilChoice.TALK);
            assert path.contains(ANVIL_DEADLINE) == (answer == AnvilChoice.LISTEN);
            assert path.contains(ANVIL_LATE) == (answer == AnvilChoice.TIMEOUT);
            assert s.beat == switch (answer) {
                case TALK -> ANVIL_TALK_END;
                case LISTEN -> ANVIL_LISTEN_END;
                case TIMEOUT -> ANVIL_TIMEOUT_END;
                default -> throw new AssertionError();
            };
            assert !s.beat.isEnding() && s.beat.next(s).isOutletScene();
            OutletTest.from(s);
            assert s.currentCut() == (answer == AnvilChoice.TIMEOUT ? (rescued ? Cut.ANVIL_CLOSED_PAIR : Cut.ANVIL_CLOSED)
                    : rescued ? Cut.ANVIL_PAIR : Cut.ANVIL_HALL);
            OpeningStory back = OpeningRoutesTest.resume(s);
            assert back.previousChoice() == ANVIL_PICK && back.rewindChoice();
            assert back.beat == ANVIL_PICK && back.anvilChoice == AnvilChoice.UNRECORDED;
            assert back.cargoChoice == previous.cargoChoice && back.holdChoice == previous.holdChoice
                    && back.roadChoice == previous.roadChoice && back.cellarChoice == previous.cellarChoice;
            assert back.rewindChoice() && back.beat == CARGO_PICK && back.cargoChoice == CargoChoice.UNRECORDED;
            assert back.rewindChoice() && back.beat == HOLD_PICK && back.holdChoice == HoldChoice.UNRECORDED;
            assert back.rewindChoice() && back.beat == ROAD_PICK && back.roadChoice == RoadChoice.UNRECORDED;
            assert back.rewindChoice() && back.beat == EXIT_CHOICE && back.exitChoice == ExitChoice.UNRECORDED;
            s.restart();
            assert s.anvilChoice == AnvilChoice.UNRECORDED && s.cargoChoice == CargoChoice.UNRECORDED
                    && s.holdChoice == HoldChoice.UNRECORDED && s.roadChoice == RoadChoice.UNRECORDED;
            all.addAll(path);
            endings++;
        }
    }

    static void verify() {
        assert starts == 26 * 3 * 2 * 3 * 3 * 3 : starts;
        assert endings == starts * 3 : endings;
        EnumSet<Beat> absent = EnumSet.range(ANVIL_FROM_FOLLOW, ANVIL_TIMEOUT_END);
        absent.removeAll(all);
        assert absent.isEmpty() : absent;
        for (RoadChoice r : RoadChoice.values()) {
            if (r == RoadChoice.UNRECORDED) continue;
            for (HoldChoice h : HoldChoice.values()) {
                if (h == HoldChoice.UNRECORDED) continue;
                for (CargoChoice c : CargoChoice.values()) {
                    if (c == CargoChoice.UNRECORDED) continue;
                    OpeningStory p = new OpeningStory(PROLOGUE_RIVER, Repair.NONE, PostChoice.UNRECORDED,
                            DikeChoice.UNRECORDED, StorehouseChoice.UNRECORDED);
                    p.previewAnvil(r, h, c);
                    assert p.roadChoice == r && p.holdChoice == h && p.cargoChoice == c
                            && p.anvilChoice == AnvilChoice.UNRECORDED;
                    assert p.beat == switch (c) {
                        case FOLLOW -> ANVIL_FROM_FOLLOW;
                        case INSPECT -> ANVIL_FROM_INSPECT;
                        case TIMEOUT -> ANVIL_FROM_TIMEOUT;
                        default -> throw new AssertionError();
                    };
                    assert p.rewindChoice() && p.beat == CARGO_PICK;
                }
            }
        }
        OutletTest.verify();
        System.out.printf("PASS scene 29: %d scene-28 entries, %d outcomes, %d restore checks, %d distinct beats, 27 preview combinations%n",
                starts, endings, restores, all.size());
    }
}
