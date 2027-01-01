package com.powerfulhimchan.sword;

import java.util.*;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

final class TransferTest {
    static long starts, outcomes, restored, previews;
    static final EnumSet<Beat> reached = EnumSet.noneOf(Beat.class);
    static final EnumSet<Beat> arrivals = EnumSet.noneOf(Beat.class);
    // The previous suite exhaustively visits every scene-35 history. Here it passes
    // each of the distinct gameplay contexts, and we exercise every new answer.
    static void from(OpeningStory previous) {
        assert previous.beat.isScene35End() && !previous.beat.isEnding();
        starts++;
        arrivals.add(previous.beat);
        Beat pick = previous.transferPrompt();
        boolean companion = previous.passageCompanion(), admitted = previous.enteredUpperStore();
        for (TransferChoice answer : TransferChoice.values()) {
            if (answer == TransferChoice.UNRECORDED) continue;
            OpeningStory s = OpeningRoutesTest.resume(previous);
            s.beat = s.beat.next(s);
            EnumSet<Beat> seen = EnumSet.noneOf(Beat.class);
            while (true) {
                Beat b = s.beat;
                assert b.isTransferScene() && b.isRoadChapter() && !b.isRiverChapter() && seen.add(b) : b;
                reached.add(b);
                assert s.passageCompanion() == companion && s.hasWoodPass() == previous.hasWoodPass();
                assert s.turnChoice == previous.turnChoice && s.leadChoice == previous.leadChoice
                    && s.crossChoice == previous.crossChoice && s.trustChoice == previous.trustChoice
                    && s.sawCargoStaging() == previous.sawCargoStaging()
                    && s.followsLoadedCart() == previous.followsLoadedCart()
                    && s.reportedManbokToPost() == previous.reportedManbokToPost()
                    && s.sawPostPaperHandoff() == previous.sawPostPaperHandoff()
                    && s.enteredUpperStore() == admitted
                    && s.knowsUpperYardLoading() == previous.knowsUpperYardLoading()
                    && s.keeperSawMinu() == previous.keeperSawMinu()
                    && s.followsEscortedMen() == previous.followsEscortedMen()
                    && s.checkedEmptyCell() == previous.checkedEmptyCell();
                assert s.companionWaitingBelow() == (companion && admitted && !seen.contains(TRANSFER_STAIR_REJOIN));
                assert s.sawCartClothes() == seen.contains(TRANSFER_CART_CONTENT);
                assert s.knowsCartSideGate() == seen.contains(TRANSFER_CART_GATE);
                assert s.readPickupNote() == seen.contains(TRANSFER_NOTE_READ);
                assert s.knowsCivilianEntrance() == seen.contains(TRANSFER_NOTE_DOOR);
                assert s.sawSideExitStairs() == seen.contains(TRANSFER_OFFICE_FOLLOW);
                assert s.sawWorkTallies() == seen.contains(TRANSFER_OFFICE_READ);
                assert s.shelteredOlderMan() == seen.contains(TRANSFER_ESCORT_AID);
                assert s.knowsEscortGate() == seen.contains(TRANSFER_ESCORT_GATE);
                assert !s.shelteredOlderMan() || seen.contains(TRANSFER_ESCORT_WHISPER);
                assert b.hasChoices() == (b == pick) && b.timeLimitMs() == (b == pick ? 5000 : 0);
                String line = s.dialogue();
                assert line != null && !line.isBlank() && s.currentCut()!=null;
                if (line.contains("도식")) assert companion : line;
                if (line.contains("새벽 종 전, 윗마당에서 인수")) assert s.readPickupNote() : line;
                if (line.contains("종이를 받았던")) assert s.sawPostPaperHandoff() : line;
                if (line.contains("보따리 안에는 접힌")) assert s.sawCartClothes() : line;
                if (line.contains("의자에 앉혔다")) assert s.shelteredOlderMan() : line;
                // Both bundles remain on the same cart; the hiding room is a real
                // deeper space, with the seat screened from the corridor.
                if (b == TRANSFER_CART_YARD) assert line.contains("수레") && line.contains("그대로 실어 둔 채") : line;
                if (b == TRANSFER_CART_CONTENT) assert line.contains("수레 위에서 펼친") : line;
                if (b == TRANSFER_ESCORT_PAUSE) assert line.contains("복도에서는 그 안쪽이 가려져") : line;
                if (b == TRANSFER_ESCORT_AID) assert line.contains("안쪽 벽") && line.contains("문을 조금 당겨") && line.contains("나무 의자에") : line;
                OpeningStory copy = OpeningRoutesTest.resume(s);
                assert copy.transferChoice == s.transferChoice && copy.beat == b && copy.dialogue().equals(line)
                    && copy.currentCut() == s.currentCut() && copy.companionWaitingBelow()==s.companionWaitingBelow()
                    && copy.readPickupNote()==s.readPickupNote() && copy.shelteredOlderMan()==s.shelteredOlderMan();
                restored++;
                if (b.isScene36End()) break;
                if (b == pick) {
                    assert s.transferChoice == TransferChoice.UNRECORDED;
                    assert TransferChoice.ADVANCE.labelFor(s) != null && TransferChoice.ALTERNATE.labelFor(s)!=null
                        && TransferChoice.TIMEOUT.labelFor(s)==null;
                    s.chooseTransfer(answer);
                    s.chooseTransfer(TransferChoice.TIMEOUT);
                    assert s.transferChoice == answer && s.beat == answer.resultFor(s);
                } else s.beat = b.next(s);
            }
            assert seen.contains(pick) && !s.beat.isEnding() && s.beat.next(s).isDepartScene();
            DepartTest.from(s);
            assert !admitted || seen.contains(TRANSFER_STAIR_REJOIN);
            assert s.previousChoice()==pick && s.rewindChoice() && s.beat==pick && s.transferChoice==TransferChoice.UNRECORDED;
            assert !s.sawCartClothes() && !s.knowsCartSideGate() && !s.readPickupNote() && !s.knowsCivilianEntrance()
                && !s.sawSideExitStairs() && !s.sawWorkTallies() && !s.shelteredOlderMan() && !s.knowsEscortGate();
            assert s.turnChoice==previous.turnChoice && s.rewindChoice() && s.beat==previous.turnPrompt() && s.turnChoice==TurnChoice.UNRECORDED;
            outcomes++;
        }
    }
    static void verify() {
        assert starts > 0 && outcomes==starts*3 && arrivals.size()==13 : arrivals;
        EnumSet<Beat> absent = EnumSet.range(TRANSFER_CART_FOLLOW, TRANSFER_ESCORT_LATE_END);
        absent.removeAll(reached); assert absent.isEmpty() : absent;
        for (OutletChoice o: OutletChoice.values()) if(o!=OutletChoice.UNRECORDED)
        for (CrossChoice c: CrossChoice.values()) if(c!=CrossChoice.UNRECORDED)
        for (LeadChoice l: LeadChoice.values()) if(l!=LeadChoice.UNRECORDED)
        for (TrustChoice t: TrustChoice.values()) if(t!=TrustChoice.UNRECORDED)
        for (TurnChoice turn: TurnChoice.values()) if(turn!=TurnChoice.UNRECORDED) {
            OpeningStory s = new OpeningStory(PROLOGUE_RIVER, Repair.NONE, PostChoice.UNRECORDED,
                    DikeChoice.UNRECORDED, StorehouseChoice.UNRECORDED);
            s.previewTransfer(RoadChoice.FOLLOW, HoldChoice.RELEASE,CargoChoice.FOLLOW,AnvilChoice.TALK,
                    o,PassageChoice.TRACE,t,c,l,turn);
            assert s.beat.isTransferScene() && s.turnChoice==turn && s.transferChoice==TransferChoice.UNRECORDED;
            assert s.previousChoice()==s.turnPrompt();
            previews++;
        }
        DepartTest.verify();
        System.out.printf("PASS scene 36: %,d distinct scene-35 contexts, %,d outcomes, %,d restores, %d arrivals, %d beats, %d previews%n",starts,outcomes,restored,arrivals.size(),reached.size(),previews);
    }
}
