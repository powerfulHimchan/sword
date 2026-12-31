package com.powerfulhimchan.sword;

import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

/** Scene 34: every previous branch advances; facts only accrue after the observed result. */
final class LeadTest {
    private static int starts, endings, restores, previews;
    private static final EnumSet<Beat> all = EnumSet.noneOf(Beat.class);
    private static final Set<String> contexts = new HashSet<>();

    static void from(OpeningStory previous) {
        assert previous.beat.isScene33End() && previous.leadChoice == LeadChoice.UNRECORDED;
        starts++;
        boolean outside = previous.outletChoice == OutletChoice.EXIT;
        boolean trace = previous.crossChoice == CrossChoice.TRACE;
        boolean companion = previous.passageCompanion();
        Beat pick = outside ? (trace ? LEAD_CART_PICK : LEAD_GUARD_PICK) : (trace ? LEAD_STAIR_PICK : LEAD_CELL_PICK);
        assert previous.leadPrompt() == pick;
        boolean distinct = contexts.add(previous.roadChoice + "/" + previous.holdChoice + "/" + previous.cargoChoice
                + "/" + previous.anvilChoice + "/" + previous.outletChoice + "/" + previous.passageChoice
                + "/" + previous.trustChoice + "/" + previous.crossChoice);
        for (LeadChoice answer : LeadChoice.values()) {
            if (answer == LeadChoice.UNRECORDED) continue;
            OpeningStory s = OpeningRoutesTest.resume(previous);
            s.beat = s.beat.next(s);
            EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
            for (;;) {
                Beat b = s.beat;
                assert b.isLeadScene() && b.isRoadChapter() && !b.isRiverChapter() && path.add(b) : b;
                assert s.leadPrompt() == pick;
                assert s.crossChoice == previous.crossChoice && s.trustChoice == previous.trustChoice
                        && s.passageChoice == previous.passageChoice && s.outletChoice == previous.outletChoice
                        && s.anvilChoice == previous.anvilChoice && s.cargoChoice == previous.cargoChoice
                        && s.holdChoice == previous.holdChoice && s.roadChoice == previous.roadChoice
                        && s.exitChoice == previous.exitChoice && s.cellarChoice == previous.cellarChoice
                        && s.entryChoice == previous.entryChoice && s.entryClue() == previous.entryClue()
                        && s.repair == previous.repair && s.liftOutcome == previous.liftOutcome
                        && s.struggleOutcome == previous.struggleOutcome && s.emberOutcome == previous.emberOutcome;
                assert s.passageCompanion() == companion && s.hasWoodPass() == previous.hasWoodPass();
                assert s.knowsUpperPassCheck() == previous.knowsUpperPassCheck();
                assert s.knowsInjuredCaptive() == previous.knowsInjuredCaptive();
                assert s.knowsRearCartOrder() == previous.knowsRearCartOrder();
                assert s.knowsRearDoorLocation() == path.contains(LEAD_CART_REAR_SEE);
                assert s.knowsEmptyCartLocation() == path.contains(LEAD_CART_YARD);
                assert s.knowsPatrolDirections() == path.contains(LEAD_GUARD_REPLY);
                assert s.sawPatrolPost() == path.contains(LEAD_GUARD_FOLLOW);
                assert s.knowsBlacksmithMovesLast() == path.contains(LEAD_STAIR_ORDER);
                assert s.sawCellOccupantsNow() == path.contains(LEAD_CELL_PEEK);
                assert s.knowsKeyHolderLocation() == path.contains(LEAD_CELL_FOLLOW);
                assert b.hasChoices() == (b == pick) && b.timeLimitMs() == (b == pick ? 5000 : 0) && b.action() == null;
                if (distinct) {
                    String line = s.dialogue();
                    Cut cut = s.currentCut();
                    assert line != null && !line.isBlank() && cut != null;
                    if (line.contains("도식")) assert companion : b;
                    if (b == LEAD_GUARD_REPLY) assert line.contains("오른쪽으로 굽는 곳 왼쪽 초소");
                    if (b == LEAD_GUARD_FOLLOW) assert line.contains("오른쪽으로 굽기 직전") && line.contains("굽은 길");
                    if (line.contains("아까 수레") || line.contains("수레 지시")) assert outside && trace : b;
                    if (line.contains("문 너머 목소리")) assert previous.crossChoice == CrossChoice.SEEK && !outside : b;
                    if (line.contains("대장장이는 짐을")) assert b == LEAD_STAIR_ORDER && trace && !outside : b;
                    if (cut == Cut.LEAD_CELL_PEEK) assert pick == LEAD_CELL_PICK && answer == LeadChoice.ADVANCE;
                    if (cut == Cut.LEAD_STAIR_STORE) assert pick == LEAD_STAIR_PICK && answer == LeadChoice.ADVANCE;
                    if (cut == Cut.LEAD_CART_YARD) assert pick == LEAD_CART_PICK && answer == LeadChoice.ALTERNATE;
                    if (cut == Cut.LEAD_GUARD_POST) assert pick == LEAD_GUARD_PICK && answer == LeadChoice.ALTERNATE;
                    if (b == LEAD_CART_REAR || b == LEAD_CART_YARD || b == LEAD_GUARD_ASK || b == LEAD_GUARD_FOLLOW
                            || b == LEAD_STAIR_PEEK || b == LEAD_STAIR_BACK || b == LEAD_CELL_PEEK || b == LEAD_CELL_FOLLOW)
                        assert line.contains("도식") == companion : b;
                    OpeningStory copy = OpeningRoutesTest.resume(s);
                    assert copy.beat == b && copy.leadChoice == s.leadChoice && copy.crossChoice == s.crossChoice
                            && copy.currentCut() == cut && copy.dialogue().equals(line)
                            && copy.knowsRearDoorLocation() == s.knowsRearDoorLocation()
                            && copy.knowsEmptyCartLocation() == s.knowsEmptyCartLocation()
                            && copy.knowsPatrolDirections() == s.knowsPatrolDirections()
                            && copy.sawPatrolPost() == s.sawPatrolPost()
                            && copy.knowsBlacksmithMovesLast() == s.knowsBlacksmithMovesLast()
                            && copy.sawCellOccupantsNow() == s.sawCellOccupantsNow()
                            && copy.knowsKeyHolderLocation() == s.knowsKeyHolderLocation();
                    restores++;
                }
                if (b.isScene34End()) break;
                if (b == pick) {
                    assert s.leadChoice == LeadChoice.UNRECORDED;
                    assert LeadChoice.ADVANCE.labelFor(s) != null && LeadChoice.ALTERNATE.labelFor(s) != null;
                    assert !LeadChoice.ADVANCE.labelFor(s).equals(LeadChoice.ALTERNATE.labelFor(s));
                    assert LeadChoice.TIMEOUT.labelFor(s) == null;
                    s.chooseLead(answer);
                    s.chooseLead(LeadChoice.TIMEOUT);
                    assert s.leadChoice == answer && s.beat == answer.resultFor(s);
                } else s.beat = b.next(s);
            }
            assert path.contains(pick) && s.beat.next(s).isTurnScene();
            Beat expected = switch (pick) {
                case LEAD_CART_PICK -> switch(answer) {case ADVANCE -> LEAD_CART_REAR_END; case ALTERNATE -> LEAD_CART_YARD_END; case TIMEOUT -> LEAD_CART_LATE_END; default -> throw new AssertionError();};
                case LEAD_GUARD_PICK -> switch(answer) {case ADVANCE -> LEAD_GUARD_ASK_END; case ALTERNATE -> LEAD_GUARD_FOLLOW_END; case TIMEOUT -> LEAD_GUARD_LATE_END; default -> throw new AssertionError();};
                case LEAD_STAIR_PICK -> switch(answer) {case ADVANCE -> LEAD_STAIR_PEEK_END; case ALTERNATE -> LEAD_STAIR_BACK_END; case TIMEOUT -> LEAD_STAIR_LATE_END; default -> throw new AssertionError();};
                case LEAD_CELL_PICK -> switch(answer) {case ADVANCE -> LEAD_CELL_PEEK_END; case ALTERNATE -> LEAD_CELL_FOLLOW_END; case TIMEOUT -> LEAD_CELL_LATE_END; default -> throw new AssertionError();};
                default -> throw new AssertionError();
            };
            assert s.beat == expected : s.beat;
            assert path.contains(LEAD_GUARD_START) == (outside && previous.crossChoice == CrossChoice.SEEK);
            assert path.contains(LEAD_GUARD_LATE_START) == (outside && previous.crossChoice == CrossChoice.TIMEOUT);
            assert path.contains(LEAD_CELL_START) == (!outside && previous.crossChoice == CrossChoice.SEEK);
            assert path.contains(LEAD_CELL_LATE_START) == (!outside && previous.crossChoice == CrossChoice.TIMEOUT);
            TurnTest.from(s, distinct);
            if (distinct) {
                OpeningStory back = OpeningRoutesTest.resume(s);
                assert back.previousChoice() == pick && back.rewindChoice() && back.beat == pick
                        && back.leadChoice == LeadChoice.UNRECORDED && back.crossChoice == previous.crossChoice
                        && back.hasWoodPass() == previous.hasWoodPass();
                assert !back.knowsRearDoorLocation() && !back.knowsEmptyCartLocation() && !back.knowsPatrolDirections()
                        && !back.sawPatrolPost() && !back.knowsBlacksmithMovesLast() && !back.sawCellOccupantsNow()
                        && !back.knowsKeyHolderLocation();
                assert back.rewindChoice() && back.beat == (outside ? CROSS_OUT_PICK : CROSS_IN_PICK)
                        && back.crossChoice == CrossChoice.UNRECORDED;
                s.restart();
                assert s.leadChoice == LeadChoice.UNRECORDED && s.crossChoice == CrossChoice.UNRECORDED;
            }
            all.addAll(path);
            endings++;
        }
    }

    static void verify() {
        assert starts == 1023516 : starts;
        assert endings == starts * 3 : endings;
        EnumSet<Beat> absent = EnumSet.range(LEAD_CART_START, LEAD_CELL_LATE_END);
        absent.removeAll(all);
        assert absent.isEmpty() : absent;
        for (RoadChoice r : RoadChoice.values()) if (r != RoadChoice.UNRECORDED)
        for (HoldChoice h : HoldChoice.values()) if (h != HoldChoice.UNRECORDED)
        for (CargoChoice c : CargoChoice.values()) if (c != CargoChoice.UNRECORDED)
        for (AnvilChoice a : AnvilChoice.values()) if (a != AnvilChoice.UNRECORDED)
        for (OutletChoice o : OutletChoice.values()) if (o != OutletChoice.UNRECORDED)
        for (PassageChoice p : PassageChoice.values()) if (p != PassageChoice.UNRECORDED)
        for (TrustChoice t : TrustChoice.values()) if (t != TrustChoice.UNRECORDED)
        for (CrossChoice x : CrossChoice.values()) if (x != CrossChoice.UNRECORDED) {
            OpeningStory s = new OpeningStory(PROLOGUE_RIVER, Repair.NONE, PostChoice.UNRECORDED,
                    DikeChoice.UNRECORDED, StorehouseChoice.UNRECORDED);
            s.previewLead(r,h,c,a,o,p,t,x);
            assert s.roadChoice == r && s.holdChoice == h && s.cargoChoice == c && s.anvilChoice == a
                    && s.outletChoice == o && s.passageChoice == p && s.trustChoice == t && s.crossChoice == x
                    && s.leadChoice == LeadChoice.UNRECORDED;
            assert s.beat == (o == OutletChoice.EXIT ? switch(x) {
                case TRACE -> LEAD_CART_START; case SEEK -> LEAD_GUARD_START; case TIMEOUT -> LEAD_GUARD_LATE_START; default -> throw new AssertionError();
            } : switch(x) {
                case TRACE -> LEAD_STAIR_START; case SEEK -> LEAD_CELL_START; case TIMEOUT -> LEAD_CELL_LATE_START; default -> throw new AssertionError();
            });
            assert s.rewindChoice() && s.beat == (o == OutletChoice.EXIT ? CROSS_OUT_PICK : CROSS_IN_PICK);
            previews++;
        }
        assert previews == 6561;
        TurnTest.verify();
        System.out.printf("PASS scene 34: %d scene-33 histories, %d outcomes, %d contexts, %d restored beats, %d distinct beats, %d previews%n",
                starts, endings, contexts.size(), restores, all.size(), previews);
    }
}
