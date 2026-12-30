package com.powerfulhimchan.sword;

import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

/** Scene 30: new exit, distinct choice consequences, no teleportation or borrowed facts. */
final class OutletTest {
    private static int starts, endings, restores;
    private static final EnumSet<Beat> all = EnumSet.noneOf(Beat.class);

    static void from(OpeningStory previous) {
        assert previous.beat.isScene29End() && !previous.beat.isEnding();
        assert previous.outletChoice == OutletChoice.UNRECORDED;
        starts++;
        for (OutletChoice answer : OutletChoice.values()) {
            if (answer == OutletChoice.UNRECORDED) continue;
            OpeningStory s = OpeningRoutesTest.resume(previous);
            s.beat = s.beat.next(s);
            EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
            boolean rescued = previous.holdChoice == HoldChoice.RELEASE;
            for (;;) {
                Beat b = s.beat;
                String line = s.dialogue();
                Cut cut = s.currentCut();
                assert b.isOutletScene() && b.isRoadChapter() && !b.isRiverChapter() && path.add(b) : b;
                assert !line.isBlank() && cut != null;
                assert s.roadChoice == previous.roadChoice && s.holdChoice == previous.holdChoice
                        && s.cargoChoice == previous.cargoChoice && s.anvilChoice == previous.anvilChoice;
                assert s.exitChoice == ExitChoice.CART && s.cellarChoice == previous.cellarChoice
                        && s.repair == previous.repair && s.liftOutcome == previous.liftOutcome
                        && s.struggleOutcome == previous.struggleOutcome && s.entryClue() == previous.entryClue()
                        && s.entryChoice == previous.entryChoice && s.emberOutcome == previous.emberOutcome;
                assert s.riverChoice == RiverChoice.UNRECORDED && s.landingChoice == LandingChoice.NONE;
                if (line.contains("도식") || b.speaker == Speaker.DOSIK || cut == Cut.OUTLET_PAIR
                        || cut == Cut.OUTLET_CLEAR_PAIR || cut == Cut.OUTLET_LATE_PAIR
                        || cut == Cut.OUTLET_YARD_PAIR || cut == Cut.OUTLET_DOSIK_GO
                        || cut == Cut.ANVIL_PAIR || cut == Cut.ANVIL_CLOSED_PAIR) assert rescued : b;
                if (line.contains("새벽 종")) assert previous.anvilChoice == AnvilChoice.LISTEN : b;
                if (line.contains("시간을 벌") || line.contains("약속한 대로")
                        || line.contains("도움을 불러 달라고 하셨")) assert previous.anvilChoice == AnvilChoice.TALK : b;
                if (b == OUTLET_STAY_PLAN && !rescued && previous.holdChoice == HoldChoice.WATCH
                        && previous.anvilChoice != AnvilChoice.TALK) assert line.contains("끌려간 사람");
                if (cut == Cut.OUTLET_DOSIK_GO) assert rescued && answer == OutletChoice.STAY && path.contains(OUTLET_SEND);
                if (cut == Cut.OUTLET_YARD || cut == Cut.OUTLET_YARD_PAIR) {
                    assert answer == OutletChoice.EXIT && s.outletChoice == answer && path.contains(OUTLET_EXIT);
                }
                if (b.cut == Cut.OUTLET_OPEN) assert cut == (rescued ? Cut.OUTLET_PAIR : Cut.OUTLET_OPEN);
                if (b.cut == Cut.OUTLET_CLEAR) assert cut == (rescued ? Cut.OUTLET_CLEAR_PAIR : Cut.OUTLET_CLEAR);
                if (b.cut == Cut.OUTLET_LATE) assert cut == (rescued ? Cut.OUTLET_LATE_PAIR : Cut.OUTLET_LATE);
                if (b.cut == Cut.OUTLET_STAY) assert cut == Cut.OUTLET_STAY : "Dosik has already gone outside";
                for (String other : new String[]{"소담", "연우", "김 대원", "김도현", "나루지기", "바퀴 자국"})
                    assert !line.contains(other) : b + " imported " + other;
                assert b.hasChoices() == (b == OUTLET_PICK);
                assert b.timeLimitMs() == (b == OUTLET_PICK ? 5000 : 0) && b.action() == null;
                OpeningStory copy = OpeningRoutesTest.resume(s);
                assert copy.beat == b && copy.roadChoice == s.roadChoice && copy.holdChoice == s.holdChoice
                        && copy.cargoChoice == s.cargoChoice && copy.anvilChoice == s.anvilChoice
                        && copy.outletChoice == s.outletChoice && copy.dialogue().equals(line) && copy.currentCut() == cut;
                restores++;
                if (b.isScene30End()) break;
                if (b == OUTLET_PICK) {
                    assert OutletChoice.EXIT.labelFor(s).contains("도식") == rescued;
                    assert OutletChoice.STAY.labelFor(s).contains("도식") == rescued;
                    s.chooseOutlet(answer);
                    s.chooseOutlet(OutletChoice.TIMEOUT);
                    assert s.outletChoice == answer && s.beat == answer.result;
                } else s.beat = b.next(s);
                s = OpeningRoutesTest.resume(s);
            }
            assert path.contains(OUTLET_AFTER_TALK) == (previous.anvilChoice == AnvilChoice.TALK);
            assert path.contains(OUTLET_AFTER_LISTEN) == (previous.anvilChoice == AnvilChoice.LISTEN);
            assert path.contains(OUTLET_AFTER_TIMEOUT) == (previous.anvilChoice == AnvilChoice.TIMEOUT);
            assert path.contains(OUTLET_TELL_TALK) == (rescued && previous.anvilChoice == AnvilChoice.TALK);
            assert path.contains(OUTLET_TELL_LISTEN) == (rescued && previous.anvilChoice == AnvilChoice.LISTEN);
            assert path.contains(OUTLET_TELL_TIMEOUT) == (rescued && previous.anvilChoice == AnvilChoice.TIMEOUT);
            assert path.contains(OUTLET_LEAVE) && path.contains(OUTLET_ORDER) && path.contains(OUTLET_PICK);
            assert path.contains(OUTLET_EXIT) == (answer == OutletChoice.EXIT);
            assert path.contains(OUTLET_DOSIK_YARD) == (answer == OutletChoice.EXIT && rescued);
            assert path.contains(OUTLET_SEND) == (answer == OutletChoice.STAY && rescued);
            assert path.contains(OUTLET_DOSIK_PASS) == (answer == OutletChoice.STAY && rescued);
            assert path.contains(OUTLET_GATE_SHUT) == (answer == OutletChoice.STAY);
            assert path.contains(OUTLET_LATE) == (answer == OutletChoice.TIMEOUT);
            assert s.beat == switch (answer) {
                case EXIT -> OUTLET_EXIT_END;
                case STAY -> OUTLET_STAY_END;
                case TIMEOUT -> OUTLET_TIMEOUT_END;
                default -> throw new AssertionError();
            };
            assert !s.beat.isEnding() && s.beat.next(s).isPassageScene();
            assert s.currentCut() == switch (answer) {
                case EXIT -> rescued ? Cut.OUTLET_YARD_PAIR : Cut.OUTLET_YARD;
                case STAY -> Cut.OUTLET_STAY;
                case TIMEOUT -> rescued ? Cut.OUTLET_LATE_PAIR : Cut.OUTLET_LATE;
                default -> throw new AssertionError();
            };
            OpeningStory back = OpeningRoutesTest.resume(s);
            assert back.previousChoice() == OUTLET_PICK && back.rewindChoice();
            assert back.beat == OUTLET_PICK && back.outletChoice == OutletChoice.UNRECORDED;
            assert back.anvilChoice == previous.anvilChoice && back.cargoChoice == previous.cargoChoice
                    && back.holdChoice == previous.holdChoice && back.roadChoice == previous.roadChoice
                    && back.cellarChoice == previous.cellarChoice;
            assert back.rewindChoice() && back.beat == ANVIL_PICK && back.anvilChoice == AnvilChoice.UNRECORDED;
            assert back.rewindChoice() && back.beat == CARGO_PICK && back.cargoChoice == CargoChoice.UNRECORDED;
            assert back.rewindChoice() && back.beat == HOLD_PICK && back.holdChoice == HoldChoice.UNRECORDED;
            assert back.rewindChoice() && back.beat == ROAD_PICK && back.roadChoice == RoadChoice.UNRECORDED;
            assert back.rewindChoice() && back.beat == EXIT_CHOICE && back.exitChoice == ExitChoice.UNRECORDED;
            PassageTest.from(s);
            s.restart();
            assert s.outletChoice == OutletChoice.UNRECORDED && s.anvilChoice == AnvilChoice.UNRECORDED
                    && s.cargoChoice == CargoChoice.UNRECORDED && s.holdChoice == HoldChoice.UNRECORDED
                    && s.roadChoice == RoadChoice.UNRECORDED;
            all.addAll(path);
            endings++;
        }
    }

    static void verify() {
        assert starts == 26 * 3 * 2 * 3 * 3 * 3 * 3 : starts;
        assert endings == starts * 3 : endings;
        EnumSet<Beat> absent = EnumSet.range(OUTLET_AFTER_TALK, OUTLET_TIMEOUT_END);
        absent.removeAll(all);
        assert absent.isEmpty() : absent;
        for (RoadChoice r : RoadChoice.values()) {
            if (r == RoadChoice.UNRECORDED) continue;
            for (HoldChoice h : HoldChoice.values()) {
                if (h == HoldChoice.UNRECORDED) continue;
                for (CargoChoice c : CargoChoice.values()) {
                    if (c == CargoChoice.UNRECORDED) continue;
                    for (AnvilChoice a : AnvilChoice.values()) {
                        if (a == AnvilChoice.UNRECORDED) continue;
                        OpeningStory p = new OpeningStory(PROLOGUE_RIVER, Repair.NONE, PostChoice.UNRECORDED,
                                DikeChoice.UNRECORDED, StorehouseChoice.UNRECORDED);
                        p.previewOutlet(r, h, c, a);
                        assert p.roadChoice == r && p.holdChoice == h && p.cargoChoice == c
                                && p.anvilChoice == a && p.outletChoice == OutletChoice.UNRECORDED;
                        assert p.beat == switch (a) {
                            case TALK -> OUTLET_AFTER_TALK;
                            case LISTEN -> OUTLET_AFTER_LISTEN;
                            case TIMEOUT -> OUTLET_AFTER_TIMEOUT;
                            default -> throw new AssertionError();
                        };
                        assert p.rewindChoice() && p.beat == ANVIL_PICK;
                    }
                }
            }
        }
        PassageTest.verify();
        System.out.printf("PASS scene 30: %d scene-29 entries, %d outcomes, %d restore checks, %d distinct beats, 81 preview combinations%n",
                starts, endings, restores, all.size());
    }
}
