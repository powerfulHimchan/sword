package com.powerfulhimchan.sword;

import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

/** Scene 31: distinct exterior and interior paths, including rescue, timeout and rewind. */
final class PassageTest {
    private static int starts, endings, restores, previews;
    private static final EnumSet<Beat> all = EnumSet.noneOf(Beat.class);

    static void from(OpeningStory previous) {
        assert previous.beat.isScene30End() && !previous.beat.isEnding();
        assert previous.passageChoice == PassageChoice.UNRECORDED;
        starts++;
        boolean exterior = previous.outletChoice == OutletChoice.EXIT;
        boolean companion = previous.holdChoice == HoldChoice.RELEASE && previous.outletChoice != OutletChoice.STAY;
        Beat pick = exterior ? PASSAGE_YARD_PICK : PASSAGE_IN_PICK;
        for (PassageChoice answer : PassageChoice.values()) {
            if (answer == PassageChoice.UNRECORDED) continue;
            OpeningStory s = OpeningRoutesTest.resume(previous);
            s.beat = s.beat.next(s);
            EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
            for (;;) {
                Beat b = s.beat;
                Cut cut = s.currentCut();
                String line = s.dialogue();
                assert b.isPassageScene() && b.isRoadChapter() && !b.isRiverChapter() && path.add(b) : b;
                assert !line.isBlank() && cut != null;
                assert exterior == (b.ordinal() <= PASSAGE_YARD_LATE_END.ordinal()) : b;
                assert s.outletChoice == previous.outletChoice && s.anvilChoice == previous.anvilChoice
                        && s.cargoChoice == previous.cargoChoice && s.holdChoice == previous.holdChoice
                        && s.roadChoice == previous.roadChoice && s.exitChoice == previous.exitChoice
                        && s.cellarChoice == previous.cellarChoice && s.repair == previous.repair
                        && s.entryChoice == previous.entryChoice && s.entryClue() == previous.entryClue();
                assert s.passageCompanion() == companion;
                if (line.contains("도식") || cut == Cut.OUTLET_YARD_PAIR || cut == Cut.OUTLET_LATE_PAIR)
                    assert companion : b;
                if (b == PASSAGE_YARD_FROM || b == PASSAGE_YARD_TRACE || b == PASSAGE_YARD_ESCAPE
                        || b == PASSAGE_IN_FROM_LATE || b == PASSAGE_IN_LATE_MOVE
                        || b == PASSAGE_IN_TRACE || b == PASSAGE_IN_CELL || b == PASSAGE_IN_LATE)
                    assert line.contains("도식") == companion : b;
                if (line.contains("날이 밝으면")) assert exterior && answer == PassageChoice.TRACE : b;
                if (cut == Cut.PASSAGE_CELL) assert !exterior && answer == PassageChoice.CHECK : b;
                if (cut == Cut.PASSAGE_STAIRS) assert !exterior && answer == PassageChoice.TRACE : b;
                if (cut == Cut.PASSAGE_DELIVERY) assert exterior && answer == PassageChoice.TRACE : b;
                if (cut == Cut.PASSAGE_STREET) assert exterior && answer == PassageChoice.CHECK : b;
                if (b == PASSAGE_IN_FROM_STAY) assert cut == Cut.OUTLET_STAY && !companion;
                assert !line.contains("동문") && !line.contains("새벽 종") && !line.contains("소담")
                        && !line.contains("수레 자국") && !line.contains("도착했다고") : b;
                assert b.hasChoices() == (b == pick);
                assert b.timeLimitMs() == (b == pick ? 5000 : 0) && b.action() == null;
                OpeningStory copy = OpeningRoutesTest.resume(s);
                assert copy.beat == b && copy.passageChoice == s.passageChoice
                        && copy.outletChoice == s.outletChoice && copy.currentCut() == cut && copy.dialogue().equals(line);
                restores++;
                if (b.isScene31End()) break;
                if (b == pick) {
                    assert s.passageChoice == PassageChoice.UNRECORDED;
                    assert PassageChoice.TRACE.labelFor(s).contains(exterior ? "짐꾼" : "계단");
                    assert PassageChoice.CHECK.labelFor(s).contains(exterior ? "작은 문" : "방 안");
                    assert PassageChoice.TIMEOUT.labelFor(s) == null;
                    s.choosePassage(answer);
                    s.choosePassage(PassageChoice.TIMEOUT);
                    assert s.passageChoice == answer && s.beat == answer.resultFor(s);
                } else s.beat = b.next(s);
            }
            assert path.contains(pick);
            assert path.contains(PASSAGE_IN_FROM_LATE) == (previous.outletChoice == OutletChoice.TIMEOUT);
            assert path.contains(PASSAGE_IN_FROM_STAY) == (previous.outletChoice == OutletChoice.STAY);
            assert path.contains(PASSAGE_IN_LATE_MOVE) == (previous.outletChoice == OutletChoice.TIMEOUT);
            assert path.contains(PASSAGE_YARD_ORDER) == (exterior && answer == PassageChoice.TRACE);
            assert path.contains(PASSAGE_IN_ORDER) == (!exterior && answer == PassageChoice.TRACE);
            assert s.beat == (exterior ? switch (answer) {
                case TRACE -> PASSAGE_YARD_TRACE_END; case CHECK -> PASSAGE_YARD_ESCAPE_END;
                case TIMEOUT -> PASSAGE_YARD_LATE_END; default -> throw new AssertionError();
            } : switch (answer) {
                case TRACE -> PASSAGE_IN_TRACE_END; case CHECK -> PASSAGE_IN_CELL_END;
                case TIMEOUT -> PASSAGE_IN_LATE_END; default -> throw new AssertionError();
            });
            assert !s.beat.isEnding() && s.beat.next(s).isTrustScene();
            OpeningStory back = OpeningRoutesTest.resume(s);
            assert back.previousChoice() == pick && back.rewindChoice() && back.beat == pick;
            assert back.passageChoice == PassageChoice.UNRECORDED && back.outletChoice == previous.outletChoice;
            assert back.rewindChoice() && back.beat == OUTLET_PICK && back.outletChoice == OutletChoice.UNRECORDED;
            assert back.anvilChoice == previous.anvilChoice && back.cargoChoice == previous.cargoChoice
                    && back.holdChoice == previous.holdChoice && back.roadChoice == previous.roadChoice;
            TrustTest.from(s);
            s.restart();
            assert s.passageChoice == PassageChoice.UNRECORDED && s.outletChoice == OutletChoice.UNRECORDED;
            all.addAll(path);
            endings++;
        }
    }

    static void verify() {
        assert starts == 37908 : starts;
        assert endings == starts * 3 : endings;
        EnumSet<Beat> absent = EnumSet.range(PASSAGE_YARD_FROM, PASSAGE_IN_LATE_END);
        absent.removeAll(all);
        assert absent.isEmpty() : absent;
        for (RoadChoice r : RoadChoice.values()) if (r != RoadChoice.UNRECORDED)
        for (HoldChoice h : HoldChoice.values()) if (h != HoldChoice.UNRECORDED)
        for (CargoChoice c : CargoChoice.values()) if (c != CargoChoice.UNRECORDED)
        for (AnvilChoice a : AnvilChoice.values()) if (a != AnvilChoice.UNRECORDED)
        for (OutletChoice o : OutletChoice.values()) if (o != OutletChoice.UNRECORDED) {
            OpeningStory p = new OpeningStory(PROLOGUE_RIVER, Repair.NONE, PostChoice.UNRECORDED,
                    DikeChoice.UNRECORDED, StorehouseChoice.UNRECORDED);
            p.previewPassage(r, h, c, a, o);
            assert p.roadChoice == r && p.holdChoice == h && p.cargoChoice == c
                    && p.anvilChoice == a && p.outletChoice == o && p.passageChoice == PassageChoice.UNRECORDED;
            assert p.beat == switch (o) {
                case EXIT -> PASSAGE_YARD_FROM;
                case STAY -> PASSAGE_IN_FROM_STAY;
                case TIMEOUT -> PASSAGE_IN_FROM_LATE;
                default -> throw new AssertionError();
            };
            assert p.rewindChoice() && p.beat == OUTLET_PICK;
            previews++;
        }
        assert previews == 243;
        TrustTest.verify();
        System.out.printf("PASS scene 31: %d scene-30 entries, %d outcomes, %d restored beats, %d distinct beats, %d previews%n",
                starts, endings, restores, all.size(), previews);
    }
}
