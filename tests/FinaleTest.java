package com.powerfulhimchan.sword;

import java.util.*;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

final class FinaleTest {
    static long starts, outcomes, restored, previews, aid, trace, late;
    static final EnumSet<Beat> reached=EnumSet.noneOf(Beat.class), arrivals=EnumSet.noneOf(Beat.class), finals=EnumSet.noneOf(Beat.class);
    static void from(OpeningStory previous) {
        assert previous.beat.isScene37End() && !previous.beat.isEnding();
        starts++; arrivals.add(previous.beat);
        Beat pick=previous.finalePrompt();
        for (FinaleChoice choice: FinaleChoice.values()) {
            if (choice==FinaleChoice.UNRECORDED) continue;
            OpeningStory s=OpeningRoutesTest.resume(previous);
            s.beat=s.beat.next(s);
            EnumSet<Beat> seen=EnumSet.noneOf(Beat.class);
            while(true) {
                Beat b=s.beat;
                assert b.isFinaleScene() && b.isRoadChapter() && !b.isRiverChapter() && seen.add(b) : b;
                reached.add(b);
                assert s.passageCompanion()==previous.passageCompanion() && s.hasWoodPass()==previous.hasWoodPass();
                assert s.departChoice==previous.departChoice && s.transferChoice==previous.transferChoice && s.turnChoice==previous.turnChoice;
                assert s.sawCartClothes()==previous.sawCartClothes() && s.knowsCartSideGate()==previous.knowsCartSideGate();
                assert s.readPickupNote()==previous.readPickupNote() && s.knowsCivilianEntrance()==previous.knowsCivilianEntrance();
                assert s.sawSideExitStairs()==previous.sawSideExitStairs() && s.sawWorkTallies()==previous.sawWorkTallies();
                assert s.shelteredOlderMan()==previous.shelteredOlderMan() && s.knowsEscortGate()==previous.knowsEscortGate();
                assert s.heardCartPeopleOrder()==previous.heardCartPeopleOrder() && s.knowsWorkerRoad()==previous.knowsWorkerRoad() && s.knowsLanternRoad()==previous.knowsLanternRoad();
                assert s.heardShopDirections()==previous.heardShopDirections() && s.sawMessengerYard()==previous.sawMessengerYard();
                assert s.sawUpperCourtyard()==previous.sawUpperCourtyard() && s.reachedSideRoom()==previous.reachedSideRoom();
                assert s.heardElderNameMismatch()==previous.heardElderNameMismatch() && s.movingElder()==previous.movingElder();
                assert s.heardElderOtherVoices()==previous.heardElderOtherVoices() && s.enteredEscortPassage()==previous.enteredEscortPassage();
                assert s.enteredUpperStore()==previous.enteredUpperStore() && !s.companionWaitingBelow();
                assert s.heardCartCivilianPlea()==seen.contains(FINALE_CART_PLEA);
                assert s.reportedForkGuard()==seen.contains(FINALE_CART_AID);
                assert s.followedCartEscort()==seen.contains(FINALE_CART_TRACE);
                assert s.heardRoadWitness()==seen.contains(FINALE_NOTE_TELL);
                assert s.roadWitnessAgreedToWalk()==seen.contains(FINALE_NOTE_AID);
                assert s.roadWitnessLeftAtEave()==seen.contains(FINALE_NOTE_TRACE);
                assert s.followedBlueManAtGate()==seen.contains(FINALE_NOTE_TRACE_FOLLOW);
                assert s.heardOfficeNameMismatch()==seen.contains(FINALE_OFFICE_REPLY);
                assert s.officeWitnessAgreedToWalk()==seen.contains(FINALE_OFFICE_AID_REPLY);
                assert s.followedPaperCarrier()==seen.contains(FINALE_OFFICE_TRACE);
                assert s.tanReturnedToElder()==seen.contains(FINALE_ELDER_MEET);
                assert s.heardTanReport()==seen.contains(FINALE_ELDER_TELL);
                assert s.elderWithTanInShelter()==seen.contains(FINALE_ELDER_TRACE);
                assert s.elderReadyToMoveWithTan()==seen.contains(FINALE_ELDER_AID);
                assert s.heardGateWitness()==seen.contains(FINALE_GATE_TELL);
                assert s.gateWitnessAgreedToWalk()==seen.contains(FINALE_GATE_AID);
                assert s.gateWitnessSheltered()==seen.contains(FINALE_GATE_TRACE);
                assert s.enteredFinaleGate()==seen.contains(FINALE_GATE_TRACE_ENTER);
                assert b.hasChoices()==(b==pick) && b.timeLimitMs()==(b==pick?5000:0);
                String line=s.dialogue();assert line!=null&&!line.isBlank()&&s.currentCut()!=null;
                if(line.contains("도식")) assert s.passageCompanion() : line;
                if(line.contains("상인이 알려 준")) assert s.heardShopDirections():line;
                if(b==FINALE_ELDER_MEET || b==FINALE_ELDER_TELL || b==FINALE_ELDER_OFFER) assert s.shelteredOlderMan();
                if(b==FINALE_GATE_MEET || b==FINALE_GATE_TELL) assert !s.shelteredOlderMan();
                if(b==FINALE_OFFICE_AID || b==FINALE_OFFICE_AID_REPLY) assert s.currentCut()==Cut.FINALE_OFFICE_TALK;
                if(b==FINALE_ELDER_MOVE) assert s.currentCut()==Cut.DEPART_ESCORT_ELDER && s.movingElder();
                if(b==FINALE_GATE_TRACE_END) assert s.currentCut()==Cut.ESCORT_GATE_INSIDE && s.enteredFinaleGate();

                assert s.chapterFourPath()==(s.finaleChoice==FinaleChoice.UNRECORDED?ChapterFourPath.UNDECIDED:s.finaleChoice==FinaleChoice.TRACE?ChapterFourPath.TRACE:ChapterFourPath.RESCUE);
                OpeningStory copy=OpeningRoutesTest.resume(s);
                assert copy.beat==b && copy.finaleChoice==s.finaleChoice && copy.dialogue().equals(line) && copy.currentCut()==s.currentCut();
                assert copy.chapterFourPath()==s.chapterFourPath() && copy.heardTanReport()==s.heardTanReport()
                    && copy.heardOfficeNameMismatch()==s.heardOfficeNameMismatch() && copy.roadWitnessLeftAtEave()==s.roadWitnessLeftAtEave()
                    && copy.gateWitnessSheltered()==s.gateWitnessSheltered() && copy.enteredFinaleGate()==s.enteredFinaleGate()
                    && copy.reportedForkGuard()==s.reportedForkGuard();
                restored++;
                if(b.isEnding()) {finals.add(b);break;}
                if(b==pick) {
                    assert s.finaleChoice==FinaleChoice.UNRECORDED;
                    assert FinaleChoice.AID.labelFor(s)!=null && FinaleChoice.TRACE.labelFor(s)!=null && FinaleChoice.TIMEOUT.labelFor(s)==null;
                    s.chooseFinale(choice);s.chooseFinale(FinaleChoice.TIMEOUT);
                    assert s.finaleChoice==choice && s.beat==choice.resultFor(s);
                } else s.beat=b.next(s);
            }
            assert seen.contains(pick) && s.beat.next(s)==s.beat;
            if(choice==FinaleChoice.AID){aid++;assert s.chapterFourPath()==ChapterFourPath.RESCUE;}
            else if(choice==FinaleChoice.TRACE){trace++;assert s.chapterFourPath()==ChapterFourPath.TRACE;}
            else {late++;assert s.chapterFourPath()==ChapterFourPath.RESCUE;}
            assert s.previousChoice()==pick && s.rewindChoice() && s.beat==pick && s.finaleChoice==FinaleChoice.UNRECORDED;
            assert s.chapterFourPath()==ChapterFourPath.UNDECIDED && !s.reportedForkGuard() && !s.followedCartEscort()
                && !s.roadWitnessAgreedToWalk() && !s.roadWitnessLeftAtEave() && !s.followedBlueManAtGate()
                && !s.officeWitnessAgreedToWalk() && !s.followedPaperCarrier() && !s.elderWithTanInShelter()
                && !s.elderReadyToMoveWithTan() && !s.gateWitnessAgreedToWalk() && !s.gateWitnessSheltered() && !s.enteredFinaleGate();
            assert s.departChoice==previous.departChoice && s.rewindChoice() && s.beat==previous.departPrompt() && s.departChoice==DepartChoice.UNRECORDED;
            assert !s.heardCartCivilianPlea() && !s.heardRoadWitness() && !s.heardOfficeNameMismatch() && !s.tanReturnedToElder() && !s.heardGateWitness();
            outcomes++;
        }
    }
    static void verify() {
        assert starts>0 && outcomes==starts*3 && arrivals.size()==15 && finals.size()==15 && aid==starts && trace==starts && late==starts : arrivals;
        EnumSet<Beat> absent=EnumSet.range(FINALE_CART_WORKER,FINALE_GATE_LATE_END);
        absent.removeAll(reached);assert absent.isEmpty():absent;
        for (OutletChoice o:OutletChoice.values()) if(o!=OutletChoice.UNRECORDED)
        for (CrossChoice c:CrossChoice.values()) if(c!=CrossChoice.UNRECORDED)
        for (TransferChoice tr:TransferChoice.values()) if(tr!=TransferChoice.UNRECORDED)
        for (TrustChoice t:TrustChoice.values()) if(t!=TrustChoice.UNRECORDED)
        for (TurnChoice turn:TurnChoice.values()) if(turn!=TurnChoice.UNRECORDED)
        for (DepartChoice dep:DepartChoice.values()) if(dep!=DepartChoice.UNRECORDED) {
            OpeningStory s=new OpeningStory(PROLOGUE_RIVER,Repair.NONE,PostChoice.UNRECORDED,DikeChoice.UNRECORDED,StorehouseChoice.UNRECORDED);
            s.previewFinale(RoadChoice.FOLLOW,HoldChoice.RELEASE,CargoChoice.FOLLOW,AnvilChoice.TALK,o,PassageChoice.TRACE,t,c,LeadChoice.ADVANCE,turn,tr,dep);
            assert s.beat.isFinaleScene() && s.finaleChoice==FinaleChoice.UNRECORDED && s.departChoice==dep && s.previousChoice()==s.departPrompt() && s.chapterFourPath()==ChapterFourPath.UNDECIDED;
            previews++;
        }
        System.out.printf("PASS scene 38: %,d scene-37 contexts, %,d outcomes, %,d restores, %d arrivals, %d beats, %d finals, %d previews; %,d rescue and %,d trace intentional splits, %,d timeout rescue priorities%n",starts,outcomes,restored,arrivals.size(),reached.size(),finals.size(),previews,aid,trace,late);
    }
}
