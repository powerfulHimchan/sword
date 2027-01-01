package com.powerfulhimchan.sword;

import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

/** Continue every actual 26-B ending, including old saves and both physical gate outcomes. */
final class GuardWatchTest {
    private static int starts, results, restores;
    private static final EnumSet<Beat> visited = EnumSet.noneOf(Beat.class);
    private static final EnumSet<Cut> cuts = EnumSet.noneOf(Cut.class);

    static void from(OpeningStory old) {
        assert old.beat.isGuardEntranceEnd() && !old.beat.isEnding();
        assert old.guardWatchChoice==GuardWatchChoice.UNRECORDED;
        boolean disguise=old.exitChoice==ExitChoice.DISGUISE;
        boolean order=old.receivedArmoryOrder(), fragment=old.overheardShiftFragment(), copy=old.recoveredArmoryCopy();
        starts++;
        for(GuardWatchChoice answer:GuardWatchChoice.values()) {
            if(answer==GuardWatchChoice.UNRECORDED) continue;
            OpeningStory s=OpeningRoutesTest.resume(old);
            s.beat=s.beat.next(s);
            Beat prompt=disguise?BWATCH_MASK_PICK:BWATCH_SEEN_PICK;
            EnumSet<Beat> path=EnumSet.noneOf(Beat.class);
            while(true) {
                Beat b=s.beat;
                assert path.add(b) && b.isGuardWatchScene() && b.isGuardChapter() && !b.isRoadChapter() : b;
                assert b.name().startsWith(disguise?"BWATCH_MASK_":"BWATCH_SEEN_");
                Cut cut=s.currentCut(); cuts.add(cut);
                assert cut!=null && !s.dialogue().isBlank();
                assert s.exitChoice==old.exitChoice && s.entranceChoice==old.entranceChoice;
                assert s.cellarChoice==old.cellarChoice && s.liftOutcome==old.liftOutcome;
                assert s.struggleOutcome==old.struggleOutcome && s.repair==old.repair && s.entryClue()==old.entryClue();
                assert s.receivedArmoryOrder()==order && s.overheardShiftFragment()==fragment && s.recoveredArmoryCopy()==copy;
                assert s.entryDelayed()==old.entryDelayed();
                assert s.roadChoice==RoadChoice.UNRECORDED && s.finaleChoice==FinaleChoice.UNRECORDED;
                for(String leak:new String[]{"도식","연우","소담","나무패","만복 아저씨가 타고","수레 안에"})
                    assert !s.dialogue().contains(leak):b+" leaked "+leak;
                if(disguise) {
                    assert !s.seojinBeyondGate() && !s.minuBeyondGate() && cut.name().startsWith("BWATCH_MASK_");
                    if(old.entranceChoice==EntranceChoice.CAUTION) assert b!=BWATCH_MASK_POCKET;
                    if(old.entranceChoice!=EntranceChoice.CAUTION) assert b!=BWATCH_MASK_OUTSIDE;
                } else {
                    assert !s.knowsMessengerRoom() && !s.heardShiftRoster() && !s.stoppedByGuard();
                    assert cut.name().startsWith(s.liftOutcome==LiftOutcome.BROKEN?"BWATCH_SEEN_BROKEN":"BWATCH_SEEN_OPEN"):cut;
                    assert !s.minuBeyondGate() || s.seojinBeyondGate();
                    if(b==BWATCH_SEEN_GATE) assert s.dialogue().contains(s.liftOutcome==LiftOutcome.BROKEN?"뜯어낸 틈":"나무토막");
                }
                assert b.hasChoices()==(b==prompt) && b.timeLimitMs()==(b==prompt?5000:0);
                OpeningStory restored=OpeningRoutesTest.resume(s);
                assert restored.beat==b && restored.guardWatchChoice==s.guardWatchChoice;
                assert restored.currentCut()==cut && restored.dialogue().equals(s.dialogue());
                assert restored.receivedArmoryOrder()==order && restored.overheardShiftFragment()==fragment && restored.recoveredArmoryCopy()==copy;
                assert restored.knowsMessengerRoom()==s.knowsMessengerRoom() && restored.heardShiftRoster()==s.heardShiftRoster()
                    && restored.stoppedByGuard()==s.stoppedByGuard();
                assert restored.seojinBeyondGate()==s.seojinBeyondGate() && restored.minuBeyondGate()==s.minuBeyondGate();
                restores++;
                if(b.isGuardWatchEnd()) break;
                if(b==prompt) {
                    assert GuardWatchChoice.ADVANCE.labelFor(s)!=null && GuardWatchChoice.CAUTION.labelFor(s)!=null;
                    s.chooseGuardWatch(answer); s.chooseGuardWatch(GuardWatchChoice.TIMEOUT);
                    assert s.guardWatchChoice==answer;
                } else s.beat=b.next(s);
                s=OpeningRoutesTest.resume(s);
            }
            assert s.beat==(disguise?switch(answer) {
                case ADVANCE -> BWATCH_MASK_TRACE_END; case CAUTION -> BWATCH_MASK_STAY_END;
                case TIMEOUT -> BWATCH_MASK_LATE_END; default -> throw new AssertionError();
            }:switch(answer) {
                case ADVANCE -> BWATCH_SEEN_JOIN_END; case CAUTION -> BWATCH_SEEN_STAY_END;
                case TIMEOUT -> BWATCH_SEEN_LATE_END; default -> throw new AssertionError();
            });
            assert s.knowsMessengerRoom()==(disguise && answer==GuardWatchChoice.ADVANCE);
            assert s.heardShiftRoster()==(disguise && answer==GuardWatchChoice.CAUTION);
            assert s.stoppedByGuard()==(disguise && answer==GuardWatchChoice.TIMEOUT);
            assert s.seojinBeyondGate()==!disguise;
            assert s.minuBeyondGate()==(!disguise && answer!=GuardWatchChoice.CAUTION);
            assert !s.beat.isEnding() && s.beat.next(s).isGuardScoutScene();
            GuardScoutTest.from(s);
            OpeningStory redo=OpeningRoutesTest.resume(s);
            assert redo.previousChoice()==prompt && redo.rewindChoice() && redo.beat==prompt;
            assert redo.guardWatchChoice==GuardWatchChoice.UNRECORDED && redo.entranceChoice==old.entranceChoice;
            assert redo.receivedArmoryOrder()==order && redo.overheardShiftFragment()==fragment && redo.recoveredArmoryCopy()==copy;
            assert redo.rewindChoice() && redo.beat==old.entrancePrompt() && redo.entranceChoice==EntranceChoice.UNRECORDED;
            assert redo.rewindChoice() && redo.beat==EXIT_CHOICE && redo.exitChoice==ExitChoice.UNRECORDED;
            assert redo.cellarChoice==old.cellarChoice && redo.liftOutcome==old.liftOutcome;
            s.restart(); assert s.guardWatchChoice==GuardWatchChoice.UNRECORDED;
            visited.addAll(path);results++;
        }
    }

    static void verify() {
        assert starts==936:starts;
        assert results==starts*3:results;
        EnumSet<Beat> missing=EnumSet.range(BWATCH_MASK_POCKET,BWATCH_SEEN_LATE_END);
        missing.removeAll(visited);assert missing.isEmpty():missing;
        assert cuts.size()==14:cuts;
        int previews=0;
        for(boolean key:new boolean[]{true,false}) for(ExitChoice route:new ExitChoice[]{ExitChoice.DISGUISE,ExitChoice.TIMEOUT})
            for(boolean liftOpen:new boolean[]{true,false}) for(EntranceChoice entry:EntranceChoice.values()) {
                if(entry==EntranceChoice.UNRECORDED) continue;
                OpeningStory s=new OpeningStory(PROLOGUE_RIVER,Repair.NONE,PostChoice.UNRECORDED,DikeChoice.UNRECORDED,StorehouseChoice.UNRECORDED);
                s.previewGuardWatch(key,route,entry,liftOpen);
                assert s.beat.isGuardWatchScene() && s.entranceChoice==entry && s.guardWatchChoice==GuardWatchChoice.UNRECORDED;
                assert s.liftOutcome==(liftOpen?LiftOutcome.OPEN:LiftOutcome.BROKEN);
                assert s.cellarChoice==(key?CellarChoice.CLOTH:CellarChoice.FOLLOW);
                previews++;
            }
        GuardScoutTest.verify();
        System.out.printf("PASS 27-B: %d real entrance outcomes, %d results, %d restores, %d beats, %d cuts, %d previews%n",starts,results,restores,visited.size(),cuts.size(),previews);
    }
}
