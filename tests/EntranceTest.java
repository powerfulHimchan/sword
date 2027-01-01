package com.powerfulhimchan.sword;

import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

/** Exercise both branch-B entrances from each actual reachable 2A history. */
final class EntranceTest {
    private static int starts, results, restores;
    private static final EnumSet<Beat> visited = EnumSet.noneOf(Beat.class);

    static void from(OpeningStory old) {
        assert old.beat == MASK_END || old.beat == SEEN_END;
        assert old.entranceChoice == EntranceChoice.UNRECORDED;
        boolean disguised = old.beat == MASK_END;
        starts++;
        for (EntranceChoice answer : EntranceChoice.values()) {
            if (answer == EntranceChoice.UNRECORDED) continue;
            OpeningStory s = OpeningRoutesTest.resume(old);
            s.beat = s.beat.next(s);
            EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
            Beat prompt = disguised ? BENTRY_MASK_PICK : BENTRY_SEEN_PICK;
            while (true) {
                Beat b = s.beat;
                assert path.add(b) && b.isEntranceScene() && b.isGuardChapter() && !b.isRoadChapter() : b;
                assert b.name().startsWith(disguised ? "BENTRY_MASK_" : "BENTRY_SEEN_");
                assert s.currentCut()!=null && !s.dialogue().isBlank();
                assert s.exitChoice == old.exitChoice && s.cellarChoice == old.cellarChoice;
                assert s.liftOutcome == old.liftOutcome && s.struggleOutcome == old.struggleOutcome;
                assert s.repair == old.repair && s.entryClue() == old.entryClue();
                assert s.roadChoice == RoadChoice.UNRECORDED && s.finaleChoice == FinaleChoice.UNRECORDED;
                for (String leak : new String[]{"도식", "연우", "소담", "나무패", "만복 아저씨가 타고", "수레 안에"})
                    assert !s.dialogue().contains(leak) : b + " leaked " + leak;
                if (disguised) assert !s.recoveredArmoryCopy();
                else assert !s.receivedArmoryOrder() && !s.overheardShiftFragment();
                assert b.hasChoices() == (b==prompt) && b.timeLimitMs() == (b==prompt ? 5000 : 0);
                OpeningStory restored = OpeningRoutesTest.resume(s);
                assert restored.beat==s.beat && restored.entranceChoice==s.entranceChoice;
                assert restored.currentCut()==s.currentCut() && restored.dialogue().equals(s.dialogue());
                assert restored.receivedArmoryOrder()==s.receivedArmoryOrder()
                    && restored.recoveredArmoryCopy()==s.recoveredArmoryCopy()
                    && restored.overheardShiftFragment()==s.overheardShiftFragment()
                    && restored.entryDelayed()==s.entryDelayed();
                restores++;
                if (b.isGuardEntranceEnd()) break;
                if (b==prompt) {
                    assert EntranceChoice.ADVANCE.labelFor(s)!=null && EntranceChoice.CAUTION.labelFor(s)!=null;
                    s.chooseEntrance(answer); s.chooseEntrance(EntranceChoice.TIMEOUT);
                    assert s.entranceChoice==answer;
                } else s.beat=b.next(s);
                s=OpeningRoutesTest.resume(s);
            }
            assert s.beat == (disguised ? switch(answer) {
                case ADVANCE -> BENTRY_MASK_END; case CAUTION -> BENTRY_MASK_WAIT_END;
                case TIMEOUT -> BENTRY_MASK_LATE_END; default -> throw new AssertionError();
            } : switch(answer) {
                case ADVANCE -> BENTRY_SEEN_LEAVE_END; case CAUTION -> BENTRY_SEEN_TAKE_END;
                case TIMEOUT -> BENTRY_SEEN_LATE_END; default -> throw new AssertionError();
            });
            assert s.receivedArmoryOrder()==(disguised && answer==EntranceChoice.ADVANCE);
            assert s.overheardShiftFragment()==(disguised && answer==EntranceChoice.CAUTION);
            assert s.recoveredArmoryCopy()==(!disguised && answer==EntranceChoice.CAUTION);
            assert s.entryDelayed()==(answer==EntranceChoice.TIMEOUT || (!disguised && answer==EntranceChoice.CAUTION));
            assert !s.beat.isEnding() && s.beat.next(s).isGuardWatchScene();
            GuardWatchTest.from(s);
            OpeningStory redo=OpeningRoutesTest.resume(s);
            assert redo.previousChoice()==prompt && redo.rewindChoice() && redo.beat==prompt;
            assert redo.entranceChoice==EntranceChoice.UNRECORDED && redo.exitChoice==old.exitChoice;
            assert redo.rewindChoice() && redo.beat==EXIT_CHOICE && redo.exitChoice==ExitChoice.UNRECORDED;
            assert redo.cellarChoice==old.cellarChoice && redo.liftOutcome==old.liftOutcome;
            s.restart(); assert s.entranceChoice==EntranceChoice.UNRECORDED;
            visited.addAll(path); results++;
        }
    }

    static void verify() {
        assert starts==26*3*2*2 : starts;
        assert results==starts*3 : results;
        EnumSet<Beat> missing=EnumSet.range(BENTRY_MASK_OPEN,BENTRY_SEEN_LATE_END);
        missing.removeAll(visited); assert missing.isEmpty() : missing;
        for(boolean key:new boolean[]{true,false}) for(ExitChoice route:new ExitChoice[]{ExitChoice.DISGUISE,ExitChoice.TIMEOUT}) {
            OpeningStory s=new OpeningStory(PROLOGUE_RIVER,Repair.NONE,PostChoice.UNRECORDED,DikeChoice.UNRECORDED,StorehouseChoice.UNRECORDED);
            s.previewEntrance(key,route);
            assert s.beat==(route==ExitChoice.DISGUISE?BENTRY_MASK_OPEN:BENTRY_SEEN_STAND);
            assert s.cellarChoice==(key?CellarChoice.CLOTH:CellarChoice.FOLLOW) && s.exitChoice==route;
        }
        GuardWatchTest.verify();
        System.out.printf("PASS 26-B: %d actual 2A histories, %d results, %d restores, %d beats; branch knowledge and rewind%n",starts,results,restores,visited.size());
    }
}
