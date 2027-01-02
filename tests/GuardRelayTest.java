package com.powerfulhimchan.sword;

import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

final class GuardRelayTest {
    private static int starts, results, restores;
    private static final EnumSet<Beat> visited=EnumSet.noneOf(Beat.class);
    private static final EnumSet<Cut> cuts=EnumSet.noneOf(Cut.class);
    static void from(OpeningStory old) {
        assert old.beat.isGuardScoutEnd() && old.guardRelayChoice==GuardRelayChoice.UNRECORDED;
        boolean mask=old.exitChoice==ExitChoice.DISGUISE;
        boolean paper=old.sawPaperHandoff(), room=old.knowsMessengerRoom(), roster=old.heardShiftRoster(), stopped=old.stoppedByGuard();
        boolean order=old.receivedArmoryOrder(), fragment=old.overheardShiftFragment(), copied=old.recoveredArmoryCopy();
        boolean direction=old.knowsWaitingRoomDirection();
        Beat prompt=switch(old.beat) {
            case BSCOUT_TRACE_PEEK_END,BSCOUT_TRACE_MISSED_END -> BRELAY_TRACE_PICK;
            case BSCOUT_TRACE_RETREAT_END,BSCOUT_BENCH_WAIT_END -> BRELAY_BENCH_PICK;
            case BSCOUT_BENCH_ESCORT_END -> BRELAY_ESCORT_PICK;
            case BSCOUT_BENCH_RIGHT_END -> BRELAY_ROOM_PICK;
            case BSCOUT_PAIR_UP_END,BSCOUT_PAIR_LATE_END,BSCOUT_REAR_UP_END,BSCOUT_REAR_LATE_END -> BRELAY_HATCH_PICK;
            case BSCOUT_PAIR_WAIT_END -> BRELAY_PAIR_PICK;
            case BSCOUT_REAR_SEND_END -> BRELAY_REAR_PICK;
            default -> throw new AssertionError(old.beat);
        };
        starts++;
        for(GuardRelayChoice answer:GuardRelayChoice.values()) {
            if(answer==GuardRelayChoice.UNRECORDED)continue;
            OpeningStory s=OpeningRoutesTest.resume(old);
            s.beat=s.beat.next(s);
            EnumSet<Beat> path=EnumSet.noneOf(Beat.class);
            while(true) {
                Beat b=s.beat;Cut cut=s.currentCut();cuts.add(cut);
                assert path.add(b)&&b.isGuardRelayScene()&&b.isGuardChapter()&&!b.isRoadChapter():b;
                assert b.name().startsWith(prompt.name().replace("PICK","")):b;
                assert s.guardRelayPrompt()==prompt && cut!=null && !s.dialogue().isBlank();
                assert s.guardScoutChoice==old.guardScoutChoice && s.guardWatchChoice==old.guardWatchChoice && s.entranceChoice==old.entranceChoice;
                assert s.exitChoice==old.exitChoice && s.cellarChoice==old.cellarChoice && s.liftOutcome==old.liftOutcome && s.struggleOutcome==old.struggleOutcome;
                assert s.repair==old.repair && s.receivedArmoryOrder()==order && s.overheardShiftFragment()==fragment && s.recoveredArmoryCopy()==copied;
                assert s.knowsMessengerRoom()==room && s.heardShiftRoster()==roster && s.stoppedByGuard()==stopped;
                assert s.sawPaperHandoff()==paper && s.knowsWaitingRoomDirection()==direction;
                assert s.roadChoice==RoadChoice.UNRECORDED && s.finaleChoice==FinaleChoice.UNRECORDED;
                assert s.seojinBeyondGate()==!mask;
                assert !s.bothInForge() || prompt==BRELAY_HATCH_PICK;
                assert !s.captainBeyondGate() || prompt==BRELAY_PAIR_PICK || b==BRELAY_REAR_CAPTAIN_END;
                assert !s.heardNextShiftPlan() || prompt==BRELAY_ESCORT_PICK && answer==GuardRelayChoice.ADVANCE;
                assert !s.inspectedWaitingForms() || prompt==BRELAY_ROOM_PICK && answer==GuardRelayChoice.ADVANCE;
                assert !s.waitingRoomOccupiedByMinu() || direction && prompt==BRELAY_ROOM_PICK;
                if(b.cut==Cut.BSCOUT_STAIRS_HATCH) assert cut==(s.cellarChoice==CellarChoice.CLOTH?Cut.BSCOUT_STAIRS_HATCH_COLLECTED:Cut.BSCOUT_STAIRS_HATCH);
                if(!mask && (cut.name().contains("OPEN")||cut.name().contains("BROKEN")))
                    assert cut.name().contains(s.liftOutcome==LiftOutcome.BROKEN?"BROKEN":"OPEN"):cut;
                for(String leak:new String[]{"도식","연우","소담","나무패","수레 안에"}) assert !s.dialogue().contains(leak):b;
                assert b.hasChoices()==(b==prompt) && b.timeLimitMs()==(b==prompt?5000:0);
                OpeningStory restored=OpeningRoutesTest.resume(s);
                assert restored.beat==b && restored.guardRelayChoice==s.guardRelayChoice && restored.currentCut()==cut && restored.dialogue().equals(s.dialogue());
                assert restored.sawPaperHandoff()==paper && restored.knowsWaitingRoomDirection()==direction;
                assert restored.receivedArmoryOrder()==order && restored.overheardShiftFragment()==fragment && restored.recoveredArmoryCopy()==copied;
                assert restored.bothInForge()==s.bothInForge() && restored.minuBeyondGate()==s.minuBeyondGate() && restored.captainBeyondGate()==s.captainBeyondGate();
                assert restored.heardNextShiftPlan()==s.heardNextShiftPlan() && restored.inspectedWaitingForms()==s.inspectedWaitingForms();
                restores++;
                if(b.isEnding())break;
                if(b==prompt) {
                    assert GuardRelayChoice.ADVANCE.labelFor(s)!=null && GuardRelayChoice.CAUTION.labelFor(s)!=null && GuardRelayChoice.TIMEOUT.labelFor(s)==null;
                    s.chooseGuardRelay(answer);s.chooseGuardRelay(GuardRelayChoice.TIMEOUT);assert s.guardRelayChoice==answer;
                } else s.beat=b.next(s);
                s=OpeningRoutesTest.resume(s);
            }
            assert s.beat.next(s)==s.beat && s.beat.isEnding();
            assert s.heardNextShiftPlan()==(prompt==BRELAY_ESCORT_PICK && answer==GuardRelayChoice.ADVANCE);
            assert s.inspectedWaitingForms()==(prompt==BRELAY_ROOM_PICK && answer==GuardRelayChoice.ADVANCE);
            assert s.bothInForge()==(prompt==BRELAY_HATCH_PICK);
            assert s.captainBeyondGate()==(prompt==BRELAY_PAIR_PICK || prompt==BRELAY_REAR_PICK && answer==GuardRelayChoice.CAUTION);
            assert s.minuBeyondGate()==(!mask && (prompt!=BRELAY_REAR_PICK || answer!=GuardRelayChoice.CAUTION));
            OpeningStory redo=OpeningRoutesTest.resume(s);
            assert redo.previousChoice()==prompt && redo.rewindChoice() && redo.beat==prompt && redo.guardRelayChoice==GuardRelayChoice.UNRECORDED;
            assert redo.guardScoutChoice==old.guardScoutChoice && redo.sawPaperHandoff()==paper && redo.knowsWaitingRoomDirection()==direction;
            assert redo.rewindChoice() && redo.beat==old.guardScoutPrompt() && redo.guardScoutChoice==GuardScoutChoice.UNRECORDED;
            assert redo.rewindChoice() && redo.beat==old.guardWatchPrompt();
            s.restart();assert s.guardRelayChoice==GuardRelayChoice.UNRECORDED;
            visited.addAll(path);results++;
        }
    }
    static void verify() {
        assert starts==8424:starts;
        assert results==starts*3:results;
        EnumSet<Beat> missing=EnumSet.range(BRELAY_TRACE_SEEN,BRELAY_REAR_LATE_END);
        missing.removeAll(visited);assert missing.isEmpty():missing;
        EnumSet<Cut> newCuts=EnumSet.range(Cut.BRELAY_TRACE_FOLLOW,Cut.BRELAY_REAR_CAPTAIN);
        newCuts.removeAll(cuts);assert newCuts.isEmpty():newCuts;
        int previews=0;
        for(boolean key:new boolean[]{true,false}) for(ExitChoice route:new ExitChoice[]{ExitChoice.DISGUISE,ExitChoice.TIMEOUT})
            for(boolean lift:new boolean[]{true,false}) for(EntranceChoice entry:EntranceChoice.values()) {
                if(entry==EntranceChoice.UNRECORDED)continue;
                for(GuardWatchChoice watch:GuardWatchChoice.values()) {
                    if(watch==GuardWatchChoice.UNRECORDED)continue;
                    for(GuardScoutChoice scout:GuardScoutChoice.values()) {
                        if(scout==GuardScoutChoice.UNRECORDED)continue;
                        OpeningStory s=new OpeningStory(PROLOGUE_RIVER,Repair.NONE,PostChoice.UNRECORDED,DikeChoice.UNRECORDED,StorehouseChoice.UNRECORDED);
                        s.previewGuardRelay(key,route,entry,lift,watch,scout);
                        assert s.beat.isGuardRelayScene() && s.guardScoutChoice==scout && s.guardRelayChoice==GuardRelayChoice.UNRECORDED;
                        assert s.liftOutcome==(lift?LiftOutcome.OPEN:LiftOutcome.BROKEN);
                        assert s.cellarChoice==(key?CellarChoice.CLOTH:CellarChoice.FOLLOW);
                        previews++;
                    }
                }
            }
        System.out.printf("PASS 29-B: %d scout endpoints, %d results, %d restores, %d beats, %d used cuts, %d previews%n",starts,results,restores,visited.size(),cuts.size(),previews);
    }
}
