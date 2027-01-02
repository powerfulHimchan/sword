package com.powerfulhimchan.sword;

import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

final class GuardScoutTest {
    private static int starts, results, restores;
    private static final EnumSet<Beat> visited=EnumSet.noneOf(Beat.class);
    private static final EnumSet<Cut> cuts=EnumSet.noneOf(Cut.class);

    static void from(OpeningStory old) {
        assert old.beat.isGuardWatchEnd() && !old.beat.isEnding() && old.guardScoutChoice==GuardScoutChoice.UNRECORDED;
        boolean mask=old.exitChoice==ExitChoice.DISGUISE, trace=mask && old.guardWatchChoice==GuardWatchChoice.ADVANCE;
        boolean pair=!mask && old.minuBeyondGate();
        boolean order=old.receivedArmoryOrder(), fragment=old.overheardShiftFragment(), copy=old.recoveredArmoryCopy();
        boolean room=old.knowsMessengerRoom(), roster=old.heardShiftRoster(), stopped=old.stoppedByGuard();
        starts++;
        Beat prompt=mask?(trace?BSCOUT_TRACE_PICK:BSCOUT_BENCH_PICK):(pair?BSCOUT_PAIR_PICK:BSCOUT_REAR_PICK);
        for(GuardScoutChoice answer:GuardScoutChoice.values()) {
            if(answer==GuardScoutChoice.UNRECORDED) continue;
            OpeningStory s=OpeningRoutesTest.resume(old);
            s.beat=s.beat.next(s);
            EnumSet<Beat> path=EnumSet.noneOf(Beat.class);
            while(true) {
                Beat b=s.beat;
                assert path.add(b) && b.isGuardScoutScene() && b.isGuardChapter() && !b.isRoadChapter():b;
                assert b.name().startsWith(mask?(trace?"BSCOUT_TRACE_":"BSCOUT_BENCH_"):(pair?"BSCOUT_PAIR_":"BSCOUT_REAR_")):b;
                Cut cut=s.currentCut();cuts.add(cut);
                assert cut!=null && !s.dialogue().isBlank();
                if (b.cut==Cut.BSCOUT_STAIRS_HATCH) assert cut==(s.cellarChoice==CellarChoice.CLOTH?Cut.BSCOUT_STAIRS_HATCH_COLLECTED:Cut.BSCOUT_STAIRS_HATCH);
                assert s.exitChoice==old.exitChoice && s.entranceChoice==old.entranceChoice && s.guardWatchChoice==old.guardWatchChoice;
                assert s.cellarChoice==old.cellarChoice && s.liftOutcome==old.liftOutcome && s.struggleOutcome==old.struggleOutcome;
                assert s.receivedArmoryOrder()==order && s.overheardShiftFragment()==fragment && s.recoveredArmoryCopy()==copy;
                assert s.knowsMessengerRoom()==room && s.heardShiftRoster()==roster && s.stoppedByGuard()==stopped;
                assert s.repair==old.repair && s.entryClue()==old.entryClue() && s.entryDelayed()==old.entryDelayed();
                assert s.roadChoice==RoadChoice.UNRECORDED && s.finaleChoice==FinaleChoice.UNRECORDED;
                for(String leak:new String[]{"도식","연우","소담","나무패","만복 아저씨가 타고","수레 안에"})
                    assert !s.dialogue().contains(leak):b+" leaked "+leak;
                if(mask) assert !s.seojinBeyondGate() && !s.minuBeyondGate() && !s.bothAtHatch() && !s.seojinClimbingAlone();
                else {
                    assert s.seojinBeyondGate() && !s.sawPaperHandoff() && !s.knowsWaitingRoomDirection();
                    if(cut.name().contains("OPEN") || cut.name().contains("BROKEN"))
                        assert cut.name().contains(s.liftOutcome==LiftOutcome.BROKEN?"BROKEN":"OPEN"):cut;
                    if(pair) assert s.minuBeyondGate();
                    if(!pair && b==BSCOUT_REAR_PICK) assert !s.minuBeyondGate();
                }
                assert b.hasChoices()==(b==prompt) && b.timeLimitMs()==(b==prompt?5000:0);
                OpeningStory restored=OpeningRoutesTest.resume(s);
                assert restored.beat==b && restored.guardScoutChoice==s.guardScoutChoice;
                assert restored.currentCut()==cut && restored.dialogue().equals(s.dialogue());
                assert restored.receivedArmoryOrder()==order && restored.overheardShiftFragment()==fragment && restored.recoveredArmoryCopy()==copy;
                assert restored.knowsMessengerRoom()==room && restored.heardShiftRoster()==roster && restored.stoppedByGuard()==stopped;
                assert restored.sawPaperHandoff()==s.sawPaperHandoff() && restored.guardCheckingMessenger()==s.guardCheckingMessenger();
                assert restored.knowsWaitingRoomDirection()==s.knowsWaitingRoomDirection() && restored.guardWatchingMinu()==s.guardWatchingMinu();
                assert restored.minuBeyondGate()==s.minuBeyondGate() && restored.seojinBeyondGate()==s.seojinBeyondGate();
                assert restored.bothAtHatch()==s.bothAtHatch() && restored.seojinClimbingAlone()==s.seojinClimbingAlone()
                    && restored.waitingAtGate()==s.waitingAtGate();
                restores++;
                if(b.isGuardScoutEnd()) break;
                if(b==prompt) {
                    assert GuardScoutChoice.ADVANCE.labelFor(s)!=null && GuardScoutChoice.CAUTION.labelFor(s)!=null;
                    s.chooseGuardScout(answer);s.chooseGuardScout(GuardScoutChoice.TIMEOUT);
                    assert s.guardScoutChoice==answer;
                } else s.beat=b.next(s);
                s=OpeningRoutesTest.resume(s);
            }
            Beat end=switch(prompt) {
                case BSCOUT_TRACE_PICK -> switch(answer) {
                    case ADVANCE -> BSCOUT_TRACE_PEEK_END;case CAUTION -> BSCOUT_TRACE_RETREAT_END;
                    case TIMEOUT -> BSCOUT_TRACE_MISSED_END;default -> throw new AssertionError();
                };
                case BSCOUT_BENCH_PICK -> switch(answer) {
                    case ADVANCE -> BSCOUT_BENCH_ESCORT_END;case CAUTION -> BSCOUT_BENCH_RIGHT_END;
                    case TIMEOUT -> BSCOUT_BENCH_WAIT_END;default -> throw new AssertionError();
                };
                case BSCOUT_PAIR_PICK -> switch(answer) {
                    case ADVANCE -> BSCOUT_PAIR_UP_END;case CAUTION -> BSCOUT_PAIR_WAIT_END;
                    case TIMEOUT -> BSCOUT_PAIR_LATE_END;default -> throw new AssertionError();
                };
                case BSCOUT_REAR_PICK -> switch(answer) {
                    case ADVANCE -> BSCOUT_REAR_UP_END;case CAUTION -> BSCOUT_REAR_SEND_END;
                    case TIMEOUT -> BSCOUT_REAR_LATE_END;default -> throw new AssertionError();
                };
                default -> throw new AssertionError();
            };
            assert s.beat==end && !s.beat.isEnding() && s.beat.next(s).isGuardRelayScene();
            GuardRelayTest.from(s);
            assert s.sawPaperHandoff()==(trace && answer==GuardScoutChoice.ADVANCE);
            assert s.guardCheckingMessenger()==(mask&&!trace&&answer==GuardScoutChoice.ADVANCE);
            assert s.knowsWaitingRoomDirection()==(mask&&!trace&&answer==GuardScoutChoice.CAUTION);
            assert s.guardWatchingMinu()==(mask&&!trace&&answer==GuardScoutChoice.TIMEOUT);
            assert s.bothAtHatch()==(!mask&&answer!=GuardScoutChoice.CAUTION);
            assert s.waitingAtGate()==(pair&&answer==GuardScoutChoice.CAUTION);
            assert s.seojinClimbingAlone()==(!mask&&!pair&&answer==GuardScoutChoice.CAUTION);
            assert s.minuBeyondGate()==(!mask&&(pair||answer!=GuardScoutChoice.CAUTION));
            OpeningStory redo=OpeningRoutesTest.resume(s);
            assert redo.previousChoice()==prompt && redo.rewindChoice() && redo.beat==prompt;
            assert redo.guardScoutChoice==GuardScoutChoice.UNRECORDED && redo.guardWatchChoice==old.guardWatchChoice;
            assert redo.minuBeyondGate()==old.minuBeyondGate();
            assert redo.knowsMessengerRoom()==room && redo.heardShiftRoster()==roster && redo.recoveredArmoryCopy()==copy;
            assert redo.rewindChoice() && redo.beat==old.guardWatchPrompt() && redo.guardWatchChoice==GuardWatchChoice.UNRECORDED;
            assert redo.rewindChoice() && redo.beat==old.entrancePrompt();
            s.restart();assert s.guardScoutChoice==GuardScoutChoice.UNRECORDED;
            visited.addAll(path);results++;
        }
    }
    static void verify() {
        assert starts==2808:starts;
        assert results==starts*3:results;
        EnumSet<Beat> missing=EnumSet.range(BSCOUT_TRACE_FROM,BSCOUT_REAR_LATE_END);
        missing.removeAll(visited);assert missing.isEmpty():missing;
        EnumSet<Cut> newCuts=EnumSet.range(Cut.BSCOUT_TRACE_OPEN,Cut.BSCOUT_STAIRS_HATCH_COLLECTED);
        newCuts.removeAll(cuts);assert newCuts.isEmpty():newCuts;
        int previews=0;
        for(boolean key:new boolean[]{true,false}) for(ExitChoice route:new ExitChoice[]{ExitChoice.DISGUISE,ExitChoice.TIMEOUT})
            for(boolean liftOpen:new boolean[]{true,false}) for(EntranceChoice entry:EntranceChoice.values()) {
                if(entry==EntranceChoice.UNRECORDED) continue;
                for(GuardWatchChoice watch:GuardWatchChoice.values()) {
                    if(watch==GuardWatchChoice.UNRECORDED) continue;
                    OpeningStory s=new OpeningStory(PROLOGUE_RIVER,Repair.NONE,PostChoice.UNRECORDED,DikeChoice.UNRECORDED,StorehouseChoice.UNRECORDED);
                    s.previewGuardScout(key,route,entry,liftOpen,watch);
                    assert s.beat.isGuardScoutScene() && s.guardWatchChoice==watch && s.guardScoutChoice==GuardScoutChoice.UNRECORDED;
                    assert s.liftOutcome==(liftOpen?LiftOutcome.OPEN:LiftOutcome.BROKEN);
                    assert s.cellarChoice==(key?CellarChoice.CLOTH:CellarChoice.FOLLOW);
                    previews++;
                }
            }
        GuardRelayTest.verify();
        System.out.printf("PASS 28-B: %d watch endpoints, %d results, %d restores, %d beats, %d used cuts, %d previews%n",starts,results,restores,visited.size(),cuts.size(),previews);
    }
}
