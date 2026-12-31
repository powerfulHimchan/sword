package com.powerfulhimchan.sword;

import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

/** Scene 33: geography, prior knowledge, timing, item and companion persistence. */
final class CrossTest {
    private static int starts, endings, restores, previews;
    private static final EnumSet<Beat> all = EnumSet.noneOf(Beat.class);
    private static final Set<String> contexts = new HashSet<>();

    static void from(OpeningStory previous) {
        assert previous.beat.isScene32End() && !previous.beat.isEnding();
        assert previous.crossChoice == CrossChoice.UNRECORDED;
        starts++;
        boolean exterior = previous.outletChoice == OutletChoice.EXIT;
        boolean companion = previous.holdChoice == HoldChoice.RELEASE && previous.outletChoice != OutletChoice.STAY;
        Beat pick = exterior ? CROSS_OUT_PICK : CROSS_IN_PICK;
        // Each of the actual inherited states exercises every result; save/restore every
        // beat for each distinct chapter-3A context (independent of earlier redundant paths).
        boolean distinct = contexts.add(previous.roadChoice + "/" + previous.holdChoice + "/" + previous.cargoChoice
                + "/" + previous.anvilChoice + "/" + previous.outletChoice + "/" + previous.passageChoice + "/" + previous.trustChoice);
        for (CrossChoice answer : CrossChoice.values()) {
            if (answer == CrossChoice.UNRECORDED) continue;
            OpeningStory s = OpeningRoutesTest.resume(previous);
            s.beat = s.beat.next(s);
            EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
            for (;;) {
                Beat b = s.beat;
                Cut cut = s.currentCut();
                String line = s.dialogue();
                assert b.isCrossScene() && b.isRoadChapter() && !b.isRiverChapter() && path.add(b) : b;
                assert !line.isBlank() && cut != null;
                assert exterior == (b.ordinal() <= CROSS_OUT_LATE_END.ordinal()) : b;
                assert s.trustChoice == previous.trustChoice && s.passageChoice == previous.passageChoice
                        && s.outletChoice == previous.outletChoice && s.anvilChoice == previous.anvilChoice
                        && s.cargoChoice == previous.cargoChoice && s.holdChoice == previous.holdChoice
                        && s.roadChoice == previous.roadChoice && s.exitChoice == previous.exitChoice
                        && s.cellarChoice == previous.cellarChoice && s.repair == previous.repair
                        && s.entryChoice == previous.entryChoice && s.entryClue() == previous.entryClue()
                        && s.liftOutcome == previous.liftOutcome && s.struggleOutcome == previous.struggleOutcome
                        && s.emberOutcome == previous.emberOutcome;
                assert s.passageCompanion() == companion && s.hasWoodPass() == previous.hasWoodPass();
                assert s.knowsUpperPassCheck() == path.contains(CROSS_IN_ORDER) : b;
                assert s.knowsInjuredCaptive() == path.contains(CROSS_IN_VOICE) : b;
                assert s.knowsRearCartOrder() == path.contains(CROSS_OUT_ORDER) : b;
                if (line.contains("도식")) assert companion : b;
                if (b == CROSS_OUT_FROM_RISK || b == CROSS_OUT_FROM_CAUTION || b == CROSS_OUT_FROM_LATE
                        || b == CROSS_OUT_TRACE || b == CROSS_OUT_TRACE_END || b == CROSS_OUT_HELP
                        || b == CROSS_OUT_HELP_END || b == CROSS_OUT_LATE || b == CROSS_IN_KEEPER
                        || b == CROSS_IN_TRACE || b == CROSS_IN_ROOM || b == CROSS_IN_LATE)
                    assert line.contains("도식") == companion : b;
                if (line.contains("밤마다")) assert exterior && previous.trustChoice == TrustChoice.RISK;
                if (line.contains("여인이 알려 준")) assert exterior && previous.trustChoice == TrustChoice.CAUTION;
                if (line.contains("아까 나무패 두 개")) assert !exterior && previous.trustChoice == TrustChoice.CAUTION;
                if (line.contains("나도 나무패")) assert !exterior && previous.hasWoodPass() && answer == CrossChoice.TRACE;
                if (b == CROSS_IN_KEEPER) assert cut == (previous.hasWoodPass() ? Cut.TRUST_TAG_ONE : Cut.TRUST_TAG_EMPTY);
                if (cut == Cut.CROSS_LAST_TAG) assert !exterior && previous.hasWoodPass() && b == CROSS_IN_FROM_RISK;
                if (cut == Cut.CROSS_CHECK) assert !exterior && answer == CrossChoice.TRACE;
                if (cut == Cut.CROSS_CELL_DOOR) assert !exterior && answer == CrossChoice.SEEK;
                if (cut == Cut.CROSS_RIGHT) assert exterior && answer == CrossChoice.TRACE;
                if (cut == Cut.CROSS_MARKET) assert exterior && answer == CrossChoice.SEEK;
                if (cut == Cut.CROSS_EMPTY) assert exterior && answer == CrossChoice.TIMEOUT;
                assert !line.contains("동문") && !line.contains("소담") && !line.contains("형서가") && !line.contains("구해 냈") : b;
                assert b.hasChoices() == (b == pick);
                assert b.timeLimitMs() == (b == pick ? 5000 : 0) && b.action() == null;
                if (distinct) {
                    OpeningStory copy = OpeningRoutesTest.resume(s);
                    assert copy.beat == b && copy.crossChoice == s.crossChoice && copy.trustChoice == s.trustChoice
                            && copy.currentCut() == cut && copy.dialogue().equals(line)
                            && copy.hasWoodPass() == s.hasWoodPass()
                            && copy.knowsUpperPassCheck() == s.knowsUpperPassCheck()
                            && copy.knowsInjuredCaptive() == s.knowsInjuredCaptive()
                            && copy.knowsRearCartOrder() == s.knowsRearCartOrder();
                    restores++;
                }
                if (b.isScene33End()) break;
                if (b == pick) {
                    assert s.crossChoice == CrossChoice.UNRECORDED;
                    assert CrossChoice.TRACE.labelFor(s).contains(exterior ? "오른쪽" : "계단");
                    assert CrossChoice.SEEK.labelFor(s).contains(exterior ? "왼쪽" : "방문");
                    assert CrossChoice.TIMEOUT.labelFor(s) == null;
                    s.chooseCross(answer);
                    s.chooseCross(CrossChoice.TIMEOUT);
                    assert s.crossChoice == answer && s.beat == answer.resultFor(s);
                } else s.beat = b.next(s);
            }
            assert path.contains(pick);
            assert s.beat == (exterior ? switch (answer) {
                case TRACE -> CROSS_OUT_TRACE_END; case SEEK -> CROSS_OUT_HELP_END; case TIMEOUT -> CROSS_OUT_LATE_END;
                default -> throw new AssertionError();
            } : switch (answer) {
                case TRACE -> CROSS_IN_TRACE_END; case SEEK -> CROSS_IN_ROOM_END; case TIMEOUT -> CROSS_IN_LATE_END;
                default -> throw new AssertionError();
            });
            assert path.contains(CROSS_OUT_FROM_RISK) == (exterior && previous.trustChoice == TrustChoice.RISK);
            assert path.contains(CROSS_OUT_FROM_CAUTION) == (exterior && previous.trustChoice == TrustChoice.CAUTION);
            assert path.contains(CROSS_OUT_FROM_LATE) == (exterior && previous.trustChoice == TrustChoice.TIMEOUT);
            assert path.contains(CROSS_IN_FROM_RISK) == (!exterior && previous.trustChoice == TrustChoice.RISK);
            assert path.contains(CROSS_IN_FROM_CAUTION) == (!exterior && previous.trustChoice == TrustChoice.CAUTION);
            assert path.contains(CROSS_IN_FROM_LATE) == (!exterior && previous.trustChoice == TrustChoice.TIMEOUT);
            assert !s.beat.isEnding() && s.beat.next(s).isLeadScene();
            LeadTest.from(s);
            if (distinct) {
                OpeningStory back = OpeningRoutesTest.resume(s);
                assert back.previousChoice() == pick && back.rewindChoice() && back.beat == pick;
                assert back.crossChoice == CrossChoice.UNRECORDED && back.trustChoice == previous.trustChoice
                        && back.hasWoodPass() == previous.hasWoodPass() && !back.knowsUpperPassCheck()
                        && !back.knowsInjuredCaptive() && !back.knowsRearCartOrder();
                assert back.rewindChoice() && back.beat == (exterior ? TRUST_OUT_PICK : TRUST_IN_PICK)
                        && back.trustChoice == TrustChoice.UNRECORDED && !back.hasWoodPass();
                assert back.rewindChoice() && back.beat == (exterior ? PASSAGE_YARD_PICK : PASSAGE_IN_PICK);
                s.restart();
                assert s.crossChoice == CrossChoice.UNRECORDED && s.trustChoice == TrustChoice.UNRECORDED;
            }
            all.addAll(path);
            endings++;
        }
    }

    static void verify() {
        assert starts == 341172 : starts;
        assert endings == starts * 3 : endings;
        EnumSet<Beat> absent = EnumSet.range(CROSS_OUT_FROM_RISK, CROSS_IN_LATE_END);
        absent.removeAll(all);
        assert absent.isEmpty() : absent;
        for (RoadChoice r : RoadChoice.values()) if (r != RoadChoice.UNRECORDED)
        for (HoldChoice h : HoldChoice.values()) if (h != HoldChoice.UNRECORDED)
        for (CargoChoice c : CargoChoice.values()) if (c != CargoChoice.UNRECORDED)
        for (AnvilChoice a : AnvilChoice.values()) if (a != AnvilChoice.UNRECORDED)
        for (OutletChoice o : OutletChoice.values()) if (o != OutletChoice.UNRECORDED)
        for (PassageChoice p : PassageChoice.values()) if (p != PassageChoice.UNRECORDED)
        for (TrustChoice t : TrustChoice.values()) if (t != TrustChoice.UNRECORDED) {
            OpeningStory s = new OpeningStory(PROLOGUE_RIVER, Repair.NONE, PostChoice.UNRECORDED,
                    DikeChoice.UNRECORDED, StorehouseChoice.UNRECORDED);
            s.previewCross(r, h, c, a, o, p, t);
            assert s.roadChoice == r && s.holdChoice == h && s.cargoChoice == c && s.anvilChoice == a
                    && s.outletChoice == o && s.passageChoice == p && s.trustChoice == t && s.crossChoice == CrossChoice.UNRECORDED;
            assert s.beat == (o == OutletChoice.EXIT ? switch (t) {
                case RISK -> CROSS_OUT_FROM_RISK; case CAUTION -> CROSS_OUT_FROM_CAUTION;
                case TIMEOUT -> CROSS_OUT_FROM_LATE; default -> throw new AssertionError();
            } : CROSS_IN_KEEPER);
            assert s.rewindChoice() && s.beat == (o == OutletChoice.EXIT ? TRUST_OUT_PICK : TRUST_IN_PICK);
            previews++;
        }
        assert previews == 2187;
        LeadTest.verify();
        System.out.printf("PASS scene 33: %d scene-32 histories, %d outcomes, %d contexts, %d restored beats, %d distinct beats, %d previews%n",
                starts, endings, contexts.size(), restores, all.size(), previews);
    }
}
