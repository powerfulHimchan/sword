package com.powerfulhimchan.sword;

import java.util.*;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

final class DepartTest {
    static long starts, outcomes, restored, previews;
    static final EnumSet<Beat> reached=EnumSet.noneOf(Beat.class), arrivals=EnumSet.noneOf(Beat.class), finals=EnumSet.noneOf(Beat.class);
    static void from(OpeningStory previous) {
        assert previous.beat.isScene36End() && !previous.beat.isEnding();
        starts++; arrivals.add(previous.beat);
        Beat pick=previous.departPrompt();
        for (DepartChoice choice: DepartChoice.values()) {
            if (choice==DepartChoice.UNRECORDED) continue;
            OpeningStory s=OpeningRoutesTest.resume(previous);
            s.beat=s.beat.next(s);
            EnumSet<Beat> seen=EnumSet.noneOf(Beat.class);
            while(true) {
                Beat b=s.beat;
                assert b.isDepartScene() && b.isRoadChapter() && !b.isRiverChapter() && seen.add(b) : b;
                reached.add(b);
                assert s.passageCompanion()==previous.passageCompanion() && s.hasWoodPass()==previous.hasWoodPass();
                assert s.transferChoice==previous.transferChoice && s.turnChoice==previous.turnChoice;
                assert s.sawCartClothes()==previous.sawCartClothes() && s.knowsCartSideGate()==previous.knowsCartSideGate();
                assert s.readPickupNote()==previous.readPickupNote() && s.knowsCivilianEntrance()==previous.knowsCivilianEntrance();
                assert s.sawSideExitStairs()==previous.sawSideExitStairs() && s.sawWorkTallies()==previous.sawWorkTallies();
                assert s.shelteredOlderMan()==previous.shelteredOlderMan() && s.knowsEscortGate()==previous.knowsEscortGate();
                assert s.enteredUpperStore()==previous.enteredUpperStore() && !s.companionWaitingBelow();
                assert s.heardCartPeopleOrder()==seen.contains(DEPART_CART_ORDER) : b;
                assert s.knowsWorkerRoad()==seen.contains(DEPART_CART_WORKER_END);
                assert s.knowsLanternRoad()==seen.contains(DEPART_CART_LANTERN_END);
                assert s.heardShopDirections()==seen.contains(DEPART_NOTE_REPLY);
                assert s.sawMessengerYard()==seen.contains(DEPART_NOTE_FOLLOW);
                assert s.sawUpperCourtyard()==seen.contains(DEPART_OFFICE_UP);
                assert s.sawDepartSideStairs()==seen.contains(DEPART_OFFICE_MEET);
                assert s.sawReopenedEscortGate()==seen.contains(DEPART_GATE_KEEPER);
                assert s.reachedSideRoom()==seen.contains(DEPART_OFFICE_SIDE_END);
                assert s.heardElderNameMismatch()==seen.contains(DEPART_ELDER_TELL);
                assert s.movingElder()==seen.contains(DEPART_ELDER_MOVE);
                assert s.heardElderOtherVoices()==seen.contains(DEPART_ELDER_REPLY);
                assert s.enteredEscortPassage()==seen.contains(DEPART_GATE_ENTER);
                assert b.hasChoices()==(b==pick) && b.timeLimitMs()==(b==pick?5000:0);
                String line=s.dialogue(); assert line!=null && !line.isBlank() && s.currentCut()!=null;
                if (line.contains("도식")) assert s.passageCompanion() : line;
                if (line.contains("윗마당이라는")) assert s.readPickupNote() : line;
                if (b==DEPART_NOTE_QUESTION) assert line.contains("윗마당")==s.readPickupNote() : line;
                if (b==DEPART_ELDER_TELL) assert s.shelteredOlderMan();
                if (b==DEPART_GATE_KEEPER) assert !s.shelteredOlderMan();
                if (b==DEPART_ELDER_MOVE || b==DEPART_ELDER_MOVE_END)
                    assert s.currentCut()==Cut.DEPART_ELDER_STANDING && s.shelteredOlderMan();
                if (b==DEPART_GATE_ENTER_END)
                    assert s.currentCut()==Cut.ESCORT_GATE_INSIDE && s.enteredEscortPassage();

                OpeningStory copy=OpeningRoutesTest.resume(s);
                assert copy.beat==b && copy.departChoice==s.departChoice && copy.dialogue().equals(line) && copy.currentCut()==s.currentCut();
                assert copy.heardElderNameMismatch()==s.heardElderNameMismatch() && copy.movingElder()==s.movingElder()
                    && copy.heardShopDirections()==s.heardShopDirections() && copy.sawUpperCourtyard()==s.sawUpperCourtyard()
                    && copy.enteredEscortPassage()==s.enteredEscortPassage();
                restored++;
                if(b.isScene37End()) {finals.add(b);break;}
                if(b==pick) {
                    assert s.departChoice==DepartChoice.UNRECORDED;
                    assert DepartChoice.ADVANCE.labelFor(s)!=null && DepartChoice.ALTERNATE.labelFor(s)!=null && DepartChoice.TIMEOUT.labelFor(s)==null;
                    s.chooseDepart(choice);s.chooseDepart(DepartChoice.TIMEOUT);
                    assert s.departChoice==choice && s.beat==choice.resultFor(s);
                } else s.beat=b.next(s);
            }
            assert seen.contains(pick) && !s.beat.isEnding() && s.beat.next(s).isFinaleScene();
            FinaleTest.from(s);
            assert s.previousChoice()==pick && s.rewindChoice() && s.beat==pick && s.departChoice==DepartChoice.UNRECORDED;
            assert !s.knowsWorkerRoad() && !s.knowsLanternRoad() && !s.heardShopDirections() && !s.sawMessengerYard()
                && !s.sawUpperCourtyard() && !s.reachedSideRoom() && !s.movingElder() && !s.heardElderOtherVoices() && !s.enteredEscortPassage();
            assert s.transferChoice==previous.transferChoice && s.rewindChoice() && s.beat==previous.transferPrompt() && s.transferChoice==TransferChoice.UNRECORDED;
            assert !s.heardElderNameMismatch() && !s.heardCartPeopleOrder();
            outcomes++;
        }
    }
    static void verify() {
        assert starts>0 && outcomes==starts*3 && arrivals.size()==12 && finals.size()==15 : arrivals;
        EnumSet<Beat> absent=EnumSet.range(DEPART_CART_CONTENT,DEPART_GATE_LATE_END);
        absent.removeAll(reached);assert absent.isEmpty():absent;
        for (OutletChoice o:OutletChoice.values()) if(o!=OutletChoice.UNRECORDED)
        for (CrossChoice c:CrossChoice.values()) if(c!=CrossChoice.UNRECORDED)
        for (TransferChoice tr:TransferChoice.values()) if(tr!=TransferChoice.UNRECORDED)
        for (TrustChoice t:TrustChoice.values()) if(t!=TrustChoice.UNRECORDED)
        for (TurnChoice turn:TurnChoice.values()) if(turn!=TurnChoice.UNRECORDED) {
            OpeningStory s=new OpeningStory(PROLOGUE_RIVER,Repair.NONE,PostChoice.UNRECORDED,DikeChoice.UNRECORDED,StorehouseChoice.UNRECORDED);
            s.previewDepart(RoadChoice.FOLLOW,HoldChoice.RELEASE,CargoChoice.FOLLOW,AnvilChoice.TALK,o,PassageChoice.TRACE,t,c,LeadChoice.ADVANCE,turn,tr);
            assert s.beat.isDepartScene() && s.departChoice==DepartChoice.UNRECORDED && s.transferChoice==tr && s.previousChoice()==s.transferPrompt();
            previews++;
        }
        FinaleTest.verify();
        System.out.printf("PASS scene 37: %,d scene-36 contexts, %,d outcomes, %,d restores, %d arrivals, %d beats, %d finals, %d previews%n",starts,outcomes,restored,arrivals.size(),reached.size(),finals.size(),previews);
    }
}
