package com.powerfulhimchan.sword;

import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

/** Scene 32: separate trust/wood-pass consequences without borrowed branch knowledge. */
final class TrustTest {
    private static int starts, endings, restores, previews;
    private static final EnumSet<Beat> all = EnumSet.noneOf(Beat.class);

    static void from(OpeningStory previous) {
        assert previous.beat.isScene31End() && !previous.beat.isEnding();
        assert previous.trustChoice == TrustChoice.UNRECORDED && !previous.hasWoodPass();
        starts++;
        boolean exterior = previous.outletChoice == OutletChoice.EXIT;
        boolean companion = previous.holdChoice == HoldChoice.RELEASE && previous.outletChoice != OutletChoice.STAY;
        Beat pick = exterior ? TRUST_OUT_PICK : TRUST_IN_PICK;
        for (TrustChoice answer : TrustChoice.values()) {
            if (answer == TrustChoice.UNRECORDED) continue;
            OpeningStory s = OpeningRoutesTest.resume(previous);
            s.beat = s.beat.next(s);
            EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
            for (;;) {
                Beat b = s.beat;
                Cut cut = s.currentCut();
                String line = s.dialogue();
                assert b.isTrustScene() && b.isRoadChapter() && !b.isRiverChapter() && path.add(b) : b;
                assert !line.isBlank() && cut != null;
                assert exterior == (b.ordinal() <= TRUST_OUT_LATE_END.ordinal()) : b;
                assert s.passageChoice == previous.passageChoice && s.outletChoice == previous.outletChoice
                        && s.anvilChoice == previous.anvilChoice && s.cargoChoice == previous.cargoChoice
                        && s.holdChoice == previous.holdChoice && s.roadChoice == previous.roadChoice
                        && s.exitChoice == previous.exitChoice && s.cellarChoice == previous.cellarChoice
                        && s.repair == previous.repair && s.entryChoice == previous.entryChoice
                        && s.entryClue() == previous.entryClue() && s.liftOutcome == previous.liftOutcome
                        && s.struggleOutcome == previous.struggleOutcome && s.emberOutcome == previous.emberOutcome;
                assert s.passageCompanion() == companion;
                assert s.hasWoodPass() == (!exterior && s.trustChoice == TrustChoice.RISK);
                if (line.contains("도식")) assert companion : b;
                if (b == TRUST_OUT_FROM_TRACE || b == TRUST_OUT_FROM_CHECK || b == TRUST_OUT_FROM_LATE
                        || b == TRUST_OUT_GATE || b == TRUST_OUT_SEE || b == TRUST_OUT_TELL || b == TRUST_OUT_RISK_END
                        || b == TRUST_IN_FROM_TRACE || b == TRUST_IN_FROM_CHECK || b == TRUST_IN_FROM_LATE
                        || b == TRUST_IN_SEE || b == TRUST_IN_TAKE || b == TRUST_IN_POCKET
                        || b == TRUST_IN_WATCH || b == TRUST_IN_LATE)
                    assert line.contains("도식") == companion : b;
                if (line.contains("날이 밝으면")) assert exterior && previous.passageChoice == PassageChoice.TRACE
                        && answer == TrustChoice.RISK && b == TRUST_OUT_MORE : b;
                if (line.contains("장터로")) assert exterior && answer != TrustChoice.TIMEOUT : b;
                if (line.contains("밤마다")) assert exterior && answer == TrustChoice.RISK : b;
                if (cut == Cut.TRUST_TAG_TAKE || cut == Cut.TRUST_TAG_ONE)
                    assert !exterior && answer == TrustChoice.RISK && s.hasWoodPass() : b;
                if (cut == Cut.TRUST_TAG_WATCH) assert !exterior && answer == TrustChoice.CAUTION : b;
                if (cut == Cut.PASSAGE_CELL) assert !exterior && previous.passageChoice == PassageChoice.CHECK;
                if (cut == Cut.PASSAGE_STAIRS) assert !exterior && previous.passageChoice == PassageChoice.TRACE;
                if (cut == Cut.PASSAGE_DELIVERY) assert exterior && previous.passageChoice == PassageChoice.TRACE;
                assert !line.contains("동문") && !line.contains("새벽 종") && !line.contains("소담")
                        && !line.contains("수레 자국") && !line.contains("대장님이 기다") : b;
                assert b.hasChoices() == (b == pick);
                assert b.timeLimitMs() == (b == pick ? 5000 : 0) && b.action() == null;
                OpeningStory copy = OpeningRoutesTest.resume(s);
                assert copy.beat == b && copy.trustChoice == s.trustChoice && copy.passageChoice == s.passageChoice
                        && copy.outletChoice == s.outletChoice && copy.hasWoodPass() == s.hasWoodPass()
                        && copy.currentCut() == cut && copy.dialogue().equals(line);
                restores++;
                if (b.isScene32End()) break;
                if (b == pick) {
                    assert s.trustChoice == TrustChoice.UNRECORDED && !s.hasWoodPass();
                    assert TrustChoice.RISK.labelFor(s).contains(exterior ? "만복" : "나무패");
                    assert TrustChoice.CAUTION.labelFor(s).contains(exterior ? "큰길" : "가져갈");
                    assert TrustChoice.TIMEOUT.labelFor(s) == null;
                    s.chooseTrust(answer);
                    s.chooseTrust(TrustChoice.TIMEOUT);
                    assert s.trustChoice == answer && s.beat == answer.resultFor(s);
                } else s.beat = b.next(s);
            }
            assert path.contains(pick);
            assert path.contains(TRUST_OUT_FROM_TRACE) == (exterior && previous.passageChoice == PassageChoice.TRACE);
            assert path.contains(TRUST_OUT_FROM_CHECK) == (exterior && previous.passageChoice == PassageChoice.CHECK);
            assert path.contains(TRUST_OUT_FROM_LATE) == (exterior && previous.passageChoice == PassageChoice.TIMEOUT);
            assert path.contains(TRUST_OUT_GATE) == (exterior && previous.passageChoice != PassageChoice.CHECK);
            assert path.contains(TRUST_IN_FROM_TRACE) == (!exterior && previous.passageChoice == PassageChoice.TRACE);
            assert path.contains(TRUST_IN_FROM_CHECK) == (!exterior && previous.passageChoice == PassageChoice.CHECK);
            assert path.contains(TRUST_IN_FROM_LATE) == (!exterior && previous.passageChoice == PassageChoice.TIMEOUT);
            assert path.contains(TRUST_OUT_CLUE) == (exterior && answer == TrustChoice.RISK);
            assert path.contains(TRUST_OUT_MORE) == (exterior && answer == TrustChoice.RISK && previous.passageChoice == PassageChoice.TRACE);
            assert path.contains(TRUST_IN_ORDER) == !exterior;
            assert path.contains(TRUST_IN_POCKET) == (!exterior && answer == TrustChoice.RISK);
            assert path.contains(TRUST_IN_WATCH_MOVE) == (!exterior && answer == TrustChoice.CAUTION);
            assert s.beat == (exterior ? switch (answer) {
                case RISK -> TRUST_OUT_RISK_END; case CAUTION -> TRUST_OUT_CAUTION_END;
                case TIMEOUT -> TRUST_OUT_LATE_END; default -> throw new AssertionError();
            } : switch (answer) {
                case RISK -> TRUST_IN_RISK_END; case CAUTION -> TRUST_IN_CAUTION_END;
                case TIMEOUT -> TRUST_IN_LATE_END; default -> throw new AssertionError();
            });
            assert !s.beat.isEnding() && s.beat.next(s).isCrossScene();
            OpeningStory back = OpeningRoutesTest.resume(s);
            assert back.previousChoice() == pick && back.rewindChoice() && back.beat == pick;
            assert back.trustChoice == TrustChoice.UNRECORDED && !back.hasWoodPass()
                    && back.passageChoice == previous.passageChoice;
            assert back.rewindChoice() && back.beat == (exterior ? PASSAGE_YARD_PICK : PASSAGE_IN_PICK)
                    && back.passageChoice == PassageChoice.UNRECORDED && back.outletChoice == previous.outletChoice;
            assert back.rewindChoice() && back.beat == OUTLET_PICK && back.outletChoice == OutletChoice.UNRECORDED;
            assert back.anvilChoice == previous.anvilChoice && back.cargoChoice == previous.cargoChoice
                    && back.holdChoice == previous.holdChoice && back.roadChoice == previous.roadChoice;
            CrossTest.from(s);
            s.restart();
            assert s.trustChoice == TrustChoice.UNRECORDED && !s.hasWoodPass()
                    && s.passageChoice == PassageChoice.UNRECORDED && s.outletChoice == OutletChoice.UNRECORDED;
            all.addAll(path);
            endings++;
        }
    }

    static void verify() {
        assert starts == 113724 : starts;
        assert endings == starts * 3 : endings;
        EnumSet<Beat> absent = EnumSet.range(TRUST_OUT_FROM_TRACE, TRUST_IN_LATE_END);
        absent.removeAll(all);
        assert absent.isEmpty() : absent;
        for (RoadChoice r : RoadChoice.values()) if (r != RoadChoice.UNRECORDED)
        for (HoldChoice h : HoldChoice.values()) if (h != HoldChoice.UNRECORDED)
        for (CargoChoice c : CargoChoice.values()) if (c != CargoChoice.UNRECORDED)
        for (AnvilChoice a : AnvilChoice.values()) if (a != AnvilChoice.UNRECORDED)
        for (OutletChoice o : OutletChoice.values()) if (o != OutletChoice.UNRECORDED)
        for (PassageChoice t : PassageChoice.values()) if (t != PassageChoice.UNRECORDED) {
            OpeningStory p = new OpeningStory(PROLOGUE_RIVER, Repair.NONE, PostChoice.UNRECORDED,
                    DikeChoice.UNRECORDED, StorehouseChoice.UNRECORDED);
            p.previewTrust(r, h, c, a, o, t);
            assert p.roadChoice == r && p.holdChoice == h && p.cargoChoice == c && p.anvilChoice == a
                    && p.outletChoice == o && p.passageChoice == t && p.trustChoice == TrustChoice.UNRECORDED;
            assert p.beat == (o == OutletChoice.EXIT ? switch (t) {
                case TRACE -> TRUST_OUT_FROM_TRACE; case CHECK -> TRUST_OUT_FROM_CHECK;
                case TIMEOUT -> TRUST_OUT_FROM_LATE; default -> throw new AssertionError();
            } : switch (t) {
                case TRACE -> TRUST_IN_FROM_TRACE; case CHECK -> TRUST_IN_FROM_CHECK;
                case TIMEOUT -> TRUST_IN_FROM_LATE; default -> throw new AssertionError();
            });
            assert p.rewindChoice() && p.beat == (o == OutletChoice.EXIT ? PASSAGE_YARD_PICK : PASSAGE_IN_PICK);
            previews++;
        }
        assert previews == 729;
        CrossTest.verify();
        System.out.printf("PASS scene 32: %d scene-31 entries, %d outcomes, %d restored beats, %d distinct beats, %d previews%n",
                starts, endings, restores, all.size(), previews);
    }
}
