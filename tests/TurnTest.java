package com.powerfulhimchan.sword;

import java.util.*;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

final class TurnTest {
    static long starts, outcomes, restored, previews;
    static final EnumSet<Beat> reached = EnumSet.noneOf(Beat.class);
    static void from(OpeningStory previous, boolean distinct) {
        assert previous.beat.isScene34End();
        starts++;
        Beat pick = previous.turnPrompt();
        boolean has = previous.hasWoodPass(), companion = previous.passageCompanion();
        for (TurnChoice answer : TurnChoice.values()) {
            if (answer == TurnChoice.UNRECORDED) continue;
            OpeningStory s = OpeningRoutesTest.resume(previous);
            s.beat = s.beat.next(s);
            long seen = 0;
            while (true) {
                Beat b = s.beat;
                assert b.isTurnScene() && b.isRoadChapter() && !b.isRiverChapter();
                long flag = 1L << (b.ordinal() - TURN_CART_REAR.ordinal());
                assert (seen & flag) == 0 : b;
                seen |= flag;
                assert s.hasWoodPass() == has && s.passageCompanion() == companion;
                assert s.leadChoice == previous.leadChoice && s.crossChoice == previous.crossChoice
                    && s.trustChoice == previous.trustChoice && s.outletChoice == previous.outletChoice
                    && s.knowsBlacksmithMovesLast() == previous.knowsBlacksmithMovesLast()
                    && s.sawCellOccupantsNow() == previous.sawCellOccupantsNow()
                    && s.knowsKeyHolderLocation() == previous.knowsKeyHolderLocation()
                    && s.knowsRearCartOrder() == previous.knowsRearCartOrder()
                    && s.knowsRearDoorLocation() == previous.knowsRearDoorLocation()
                    && s.knowsPatrolDirections() == previous.knowsPatrolDirections()
                    && s.knowsInjuredCaptive() == previous.knowsInjuredCaptive();
                assert s.followsLoadedCart() == saw(seen, TURN_CART_FOLLOW);
                assert s.sawCargoStaging() == saw(seen, TURN_CART_PEEK);
                assert s.reportedManbokToPost() == saw(seen, TURN_GUARD_REPORT);
                assert s.sawPostPaperHandoff() == saw(seen, TURN_GUARD_PAPER);
                assert s.enteredUpperStore() == saw(seen, TURN_STAIR_ADMIT);
                assert s.knowsUpperYardLoading() == saw(seen, TURN_STAIR_ORDER);
                assert s.keeperSawMinu() == saw(seen, TURN_STAIR_APPROACH);
                assert s.followsEscortedMen() == saw(seen, TURN_CELL_FOLLOW);
                assert s.checkedEmptyCell() == saw(seen, TURN_CELL_INSPECT);
                assert s.sawEscortedMen() == saw(seen, TURN_CELL_MOVE);
                assert s.sawLoadedCart() == saw(seen, TURN_CART_LOAD);
                assert s.companionWaitingBelow() == (companion && saw(seen, TURN_STAIR_ADMIT));
                assert b.hasChoices() == (b == pick) && b.timeLimitMs() == (b == pick ? 5000 : 0);
                if (distinct) {
                    reached.add(b);
                    String line = s.dialogue();
                    assert line != null && !line.isBlank() && s.currentCut()!=null;
                    if (line.contains("도식")) assert companion : line;
                    if (line.contains("나무패를 확인한 뒤")) assert has : line;
                    if (line.contains("위쪽 마당")) assert saw(seen, TURN_STAIR_ORDER) : line;
                    OpeningStory copy = OpeningRoutesTest.resume(s);
                    assert copy.turnChoice == s.turnChoice && copy.beat == b && copy.dialogue().equals(line)
                        && copy.currentCut() == s.currentCut() && copy.companionWaitingBelow() == s.companionWaitingBelow();
                    restored++;
                }
                if (b.isScene35End()) break;
                if (b == pick) {
                    assert s.turnChoice == TurnChoice.UNRECORDED;
                    assert TurnChoice.ADVANCE.labelFor(s) != null && TurnChoice.ALTERNATE.labelFor(s)!=null
                        && TurnChoice.TIMEOUT.labelFor(s)==null;
                    s.chooseTurn(answer);
                    s.chooseTurn(TurnChoice.TIMEOUT);
                    assert s.turnChoice == answer && s.beat == answer.resultFor(s);
                } else s.beat = b.next(s);
            }
            assert saw(seen,pick) && !s.beat.isEnding() && s.beat.next(s).isTransferScene();
            if (distinct) TransferTest.from(s);
            if (pick == TURN_STAIR_PICK && answer == TurnChoice.ADVANCE)
                assert s.beat == (has ? TURN_STAIR_ADMIT_END : TURN_STAIR_DENY_END);
            assert s.turnChoice == answer;
            if (distinct) {
                assert s.previousChoice() == pick && s.rewindChoice() && s.beat==pick && s.turnChoice==TurnChoice.UNRECORDED;
                assert !s.followsLoadedCart() && !s.sawCargoStaging() && !s.reportedManbokToPost() && !s.sawPostPaperHandoff()
                    && !s.enteredUpperStore() && !s.keeperSawMinu() && !s.checkedEmptyCell() && !s.followsEscortedMen();
                assert s.rewindChoice() && s.beat==previous.leadPrompt() && s.leadChoice==LeadChoice.UNRECORDED;
            }
            outcomes++;
        }
    }
    static boolean saw(long bits,Beat b) {return (bits & (1L << (b.ordinal()-TURN_CART_REAR.ordinal())))!=0;}
    static void verify() {
        assert starts == 3070548 : starts;
        assert outcomes == starts*3;
        EnumSet<Beat> absent = EnumSet.range(TURN_CART_REAR, TURN_CELL_LATE_END);
        absent.removeAll(reached);
        assert absent.isEmpty():absent;
        for (OutletChoice o: OutletChoice.values()) if(o!=OutletChoice.UNRECORDED)
        for (CrossChoice c: CrossChoice.values()) if(c!=CrossChoice.UNRECORDED)
        for (LeadChoice l: LeadChoice.values()) if(l!=LeadChoice.UNRECORDED)
        for (TrustChoice t: TrustChoice.values()) if(t!=TrustChoice.UNRECORDED) {
            OpeningStory s = new OpeningStory(PROLOGUE_RIVER, Repair.NONE, PostChoice.UNRECORDED,
                    DikeChoice.UNRECORDED, StorehouseChoice.UNRECORDED);
            s.previewTurn(RoadChoice.FOLLOW, HoldChoice.RELEASE,CargoChoice.FOLLOW,AnvilChoice.TALK,
                    o,PassageChoice.TRACE,t,c,l);
            assert s.beat.isTurnScene() && s.leadChoice==l && s.turnChoice==TurnChoice.UNRECORDED;
            assert s.previousChoice()==s.leadPrompt();
            previews++;
        }
        TransferTest.verify();
        System.out.printf("PASS scene 35: %d prior histories, %d outcomes, %d restores, %d beats, %d previews%n",starts,outcomes,restored,reached.size(),previews);
    }
}
