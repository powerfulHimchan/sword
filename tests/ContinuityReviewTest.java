package com.powerfulhimchan.sword;

import java.nio.file.Files;
import java.nio.file.Path;

import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

/** Specific story/art continuity regressions and asset references from the whole-game review. */
public final class ContinuityReviewTest {
    private static OpeningStory at(Beat beat) {
        return new OpeningStory(beat, Repair.GRIP, PostChoice.WAIT, DikeChoice.BRIDGE, StorehouseChoice.DOOR);
    }

    public static void main(String[] args) throws Exception {
        if (!ContinuityReviewTest.class.desiredAssertionStatus()) throw new IllegalStateException("Run with -ea");

        OpeningStory s = at(RUSE_LATE);
        s.whistleChoice = WhistleChoice.COPY_LATE;
        for (Beat next : new Beat[]{RUSE_CONTACT, RUSE_SENT, RUSE_WAIT, RUSE_THINK}) {
            s.beat = s.beat.next(s);
            assert s.beat == next : s.beat;
        }
        assert s.dialogue().contains("이미 사람을 보냈다고");

        s = at(FERRY_LATE);
        s.duty = Duty.LANDING;
        for (BoatChoice boat : new BoatChoice[]{BoatChoice.SECURE, BoatChoice.SIGNAL, BoatChoice.TIMEOUT}) {
            s.boatChoice = boat;
            s.beat = FERRY_LATE;
            assert s.dialogue().contains("나루로 내려가는 돌계단") == (boat == BoatChoice.SECURE);
            s.beat = BEACON_HILL;
            assert s.dialogue().contains("묶어 둔 배") == (boat == BoatChoice.SECURE);
            assert s.dialogue().contains("어부들 집") == (boat != BoatChoice.SECURE);
        }

        s = at(FIRE_PUSH_TEST);
        s.finishAction(FIRE_PUSH_TEST, false);
        assert s.currentCut() == Cut.FIRE_GAP;
        s.beat = s.beat.next(s);
        assert s.beat == FIRE_BRACE && s.currentCut() == Cut.FIRE_GAP;
        s.beat = s.beat.next(s);
        assert s.beat == FIRE_QUEUE && s.currentCut() == Cut.FIRE_GAP;
        s = at(FIRE_PUSH_TEST);
        s.finishAction(FIRE_PUSH_TEST, true);
        assert s.currentCut() == Cut.FIRE_OPEN;

        for (Beat approach : new Beat[]{DIVE_BOAT, DIVE_ALERT}) {
            s = at(approach);
            assert s.dialogue().contains("말뚝") && (s.dialogue().contains("묶고") || s.dialogue().contains("감아"));
        }
        s = at(DIVE_PICK);
        s.bankChoice = BankChoice.BOAT;
        s.landingOutcome = LandingOutcome.HIDDEN;
        s.chooseLanding(DIVE_PICK, LandingChoice.DIVE_TAKE);
        assert s.currentCut() == Cut.DIVE_TAKEN && s.dialogue().contains("묶어 둔 배");
        assert s.rewindChoice() && s.beat == DIVE_PICK;
        s.chooseLanding(DIVE_PICK, LandingChoice.DIVE_LATE);
        assert s.currentCut() == Cut.DIVE_BURNED;
        assert s.rewindChoice() && s.beat == DIVE_PICK;
        s.chooseLanding(DIVE_PICK, LandingChoice.DIVE_TREE);
        assert s.dialogue().contains("말뚝에 묶어 둔 줄");

        // The crate, its loose lid, and the rope have distinct visible states.
        assert at(FIRE_GLANCE).currentCut() == Cut.FIRE_DISTRACT;
        assert at(FIRE_UNBAR).currentCut() == Cut.FIRE_DISTRACT_SUCCESS;
        assert at(FIRE_CAUGHT).currentCut() == Cut.FIRE_DISTRACT_CAUGHT;
        assert at(FIRE_STOP).currentCut() == Cut.FIRE_DISTRACT_CAUGHT;
        for (Repair repair : new Repair[]{Repair.GRIP, Repair.SCABBARD}) {
            OpeningStory hurt = new OpeningStory(RESCUE_LOWER, repair, PostChoice.WAIT, DikeChoice.BRIDGE, StorehouseChoice.WINDOW);
            assert hurt.currentCut() == Cut.LOWER_ROPE_HURT;
            hurt.beat = PULL_WAIT;
            assert hurt.currentCut() == Cut.ROPE_PULL_HURT;
            assert SwordLeather.isFullRepairArtwork(SwordLeather.artwork(hurt.currentCut(), repair));
            assert at(RESCUE_LOWER).currentCut() == Cut.LOWER_ROPE;
            assert at(PULL_WAIT).currentCut() == Cut.ROPE_PULL;
        }
        assert at(WINDOW_TILT).currentCut() == Cut.CRATE_TILT;
        assert at(WINDOW_SCRATCH).currentCut() == Cut.SCRATCH;
        assert at(WINDOW_FIND).currentCut() == Cut.WINDOW_ROPE_FOUND;
        assert at(WINDOW_OFFER).currentCut() == Cut.WINDOW_ROPE_FOUND;
        assert at(WINDOW_CATCH).currentCut() == Cut.ROPE_WINDOW;
        assert at(WINDOW_SET_DOWN).currentCut() == Cut.ROPE_WINDOW_GROUND;
        assert at(WINDOW_EXIT).currentCut() == Cut.WINDOW_EXIT;
        assert at(WINDOW_INJURY).currentCut() == Cut.SORE_HAND;
        assert at(WINDOW_CARRY).currentCut() == Cut.SORE_HAND_WRAPPED;
        assert at(WINDOW_HURRY).currentCut() == Cut.SORE_HAND_WRAPPED;
        String renderer = Files.readString(Path.of("app/src/main/java/com/powerfulhimchan/sword/ForgeView.java"));
        assert renderer.contains("if (illustration.getWidth() == illustration.getHeight()) minimumAspect = 1f;");
        assert at(WORK_GLANCE).currentCut() == Cut.WORK_ORIGINAL;
        assert LandingChoice.SHED_RESCUE.label.contains("창살");
        assert at(SMOKE_LOSS).dialogue().contains("날짜를 확인");
        assert at(ASK_BLADE).dialogue().contains("확인해 주실");
        assert at(LANE_OTHER).dialogue().contains("같이 갇혀 있던 오빠");

        assert at(VILLAGE_OFFER_TRIP).dialogue().contains("재이 씨");
        assert at(BRIDGE_NEEDS_ROPE).dialogue().contains("끌어올릴 밧줄");
        assert at(CELLAR_NEW).dialogue().contains("문 앞에서부터");
        assert at(SODAM_SEPARATED).dialogue().contains("자국");
        assert at(TRAIL_SOLE).dialogue().contains("발자국");
        for (Beat b : new Beat[]{COPY_TEST, COPY_FULL, COPY_PART, WORK_MEM, WORK_GLANCE, WORK_GUIDE, WORK_TEST})
            assert at(b).dialogue().contains("톱니") : b;

        Path assets = Path.of("app", "src", "main", "assets");
        for (Cut cut : Cut.values()) assert Files.isRegularFile(assets.resolve(cut.asset)) : cut.asset;
        for (Speaker speaker : Speaker.values()) {
            if (speaker.portraitSheet != null) {
                assert Files.isRegularFile(assets.resolve("portraits").resolve(speaker.portraitSheet)) : speaker;
            }
        }
        System.out.printf("PASS route-specific dialogue, fire and dive result cuts, rewind, %d cut and %d speaker references%n",
                Cut.values().length, Speaker.values().length);
    }
}
