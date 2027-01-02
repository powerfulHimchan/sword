package com.powerfulhimchan.sword;

import static com.powerfulhimchan.sword.SceneAction.Kind.*;
import static com.powerfulhimchan.sword.SceneAction.Result.*;

// From the repository root, with JDK 17:
// javac -d build/tests app/src/main/java/com/powerfulhimchan/sword/{OpeningStory,RescueTimer,SceneAction,MotionFrames}.java tests/SceneActionTest.java
// java -ea -cp build/tests com.powerfulhimchan.sword.SceneActionTest
public final class SceneActionTest {
    public static void main(String[] args) {
        if (!SceneActionTest.class.desiredAssertionStatus()) throw new IllegalStateException("Run with -ea");
        for (OpeningStory.Beat beat : OpeningStory.Beat.values()) {
            int limit = beat.timeLimitMs();
            switch (beat) {
                case RESCUE_CHOICE, BOAT_CHOICE, PAPER_CHOICE, ALARM_CHOICE, ESCORT_CHOICE, FORK_CHOICE, BLADE_CHOICE,
                        SLICE_CHOICE, HIDE_CHOICE, FIGHT_CHOICE, HUSH_CHOICE, CELLAR_CHOICE, EXIT_CHOICE, ROAD_PICK, HOLD_PICK, CARGO_PICK, ANVIL_PICK, OUTLET_PICK, PASSAGE_YARD_PICK, PASSAGE_IN_PICK, TRUST_OUT_PICK, TRUST_IN_PICK, CROSS_OUT_PICK, CROSS_IN_PICK, LEAD_CART_PICK, LEAD_GUARD_PICK, LEAD_STAIR_PICK, LEAD_CELL_PICK, TURN_CART_PICK, TURN_GUARD_PICK, TURN_STAIR_PICK, TURN_CELL_PICK, TRANSFER_CART_PICK, TRANSFER_NOTE_PICK, TRANSFER_OFFICE_PICK, TRANSFER_ESCORT_PICK, DEPART_CART_PICK, DEPART_NOTE_PICK, DEPART_OFFICE_PICK, DEPART_ELDER_PICK, DEPART_GATE_PICK, FINALE_CART_PICK, FINALE_NOTE_PICK, FINALE_OFFICE_PICK, FINALE_ELDER_PICK, FINALE_GATE_PICK, BENTRY_MASK_PICK, BENTRY_SEEN_PICK, BWATCH_MASK_PICK, BWATCH_SEEN_PICK, BSCOUT_TRACE_PICK, BSCOUT_BENCH_PICK, BSCOUT_PAIR_PICK, BSCOUT_REAR_PICK, BRELAY_TRACE_PICK, BRELAY_BENCH_PICK, BRELAY_ESCORT_PICK, BRELAY_ROOM_PICK, BRELAY_HATCH_PICK, BRELAY_PAIR_PICK, BRELAY_REAR_PICK, RIVER_CHOICE,
                        SODAM_CHOICE, REED_CHOICE, PIER_CHOICE, LIST_PICK, FERRY_PICK, TRAIL_PICK, WHISTLE_PICK,
                        TIE_PICK, COPY_PICK, FREE_PICK, BOUND_PICK, OTHER_PICK,
                        SCRAP_PICK, BEACON_PICK, DIVE_PICK, SHED_PICK, SKIFF_PICK, WORK_PICK, LANE_PICK -> {
                    assert limit == 5000 && beat.hasChoices();
                    RescueTimer timer = new RescueTimer(limit, 10000);
                    assert timer.remainingAt(0) == 5000;
                    timer.start(100);
                    timer.pause(2100);
                    timer = new RescueTimer(limit, timer.remainingAt(20000));
                    timer.start(20000);
                    assert !timer.expired(22999) && timer.expired(23000);
                }
                default -> { assert limit == 0; }
            }
        }
        for (SceneAction.Kind kind : new SceneAction.Kind[]{PULL, SUPPORT}) {
            SceneAction idle = new SceneAction(kind, 0, 0);
            idle.tick(0);
            idle.tick(90000);
            assert idle.result() == ACTIVE && !idle.running();
        }

        SceneAction distract = new SceneAction(DISTRACT, 0, 0);
        distract.tick(0);
        distract.tick(800);
        distract.strike();
        assert distract.result() == SUCCESS;
        SceneAction early = new SceneAction(DISTRACT, 0, 0);
        early.strike();
        assert early.result() == FAILURE;
        SceneAction push = new SceneAction(PUSH, 0, 0);
        push.pull(0);
        push.tick(100);
        assert push.progress() == SceneAction.STEP;
        push.tick(1000);
        assert push.result() == FAILURE;
        SceneAction together = new SceneAction(PUSH, 0, 0);
        for (int i = 0; i < 8; i++) together.pull(i * 95);
        assert together.result() == SUCCESS;

        SceneAction fast = new SceneAction(PULL, 0, 0);
        for (int i = 0; i < 8; i++) {
            fast.pull(i * 100);
            assert fast.position() == (i+1) / 8f;
        }
        fast.tick(10000);
        assert fast.result() == SUCCESS;

        SceneAction rope = new SceneAction(PULL, 0, 0);
        rope.pull(0);
        rope.tick(100);
        assert rope.progress() == 12500;
        rope.tick(101);
        assert rope.progress() == 12478;
        rope.pull(200);
        assert rope.progress() == 22800;
        rope.pause(250);
        rope = new SceneAction(PULL, rope.progress(), rope.grace());
        rope.tick(10000);
        rope.tick(10050);
        assert rope.progress() == 22800;
        rope.tick(10051);
        assert rope.progress() == 22778;
        rope.tick(12000);
        rope.pull(12001);
        assert rope.result() == FAILURE && rope.position() == 0;

        SceneAction slow = new SceneAction(PULL, 0, 0);
        for (int i = 0; i < 20; i++) slow.pull(i * 400);
        assert slow.result() == SUCCESS; // No three-second deadline.
        assert SceneAction.fromLegacy(PULL, 2800, 4).position() == .5f;
        assert SceneAction.fromLegacy(SUPPORT, 500, 0).position() == .25f;

        SceneAction support = new SceneAction(SUPPORT, 0, 0);
        support.hold(true, 0);
        support.hold(false, 800);
        support.tick(900);
        assert support.progress() == 40000;
        support.hold(false, 950); // Moving outside repeatedly must not extend the grace period.
        support.hold(true, 1400);
        assert support.progress() == 29000;
        support.pause(1500);
        assert support.progress() == 34000 && !support.holding();
        support.tick(30000);
        support.hold(true, 30000);
        support.tick(31319);
        assert support.result() == ACTIVE;
        support.tick(31320);
        assert support.result() == SUCCESS && support.position() == 1f;
        SceneAction slipped = new SceneAction(SUPPORT, 0, 0);
        slipped.hold(true, 0);
        slipped.hold(false, 440);
        slipped.tick(1539);
        assert slipped.result() == ACTIVE;
        slipped.hold(true, 1540);
        assert slipped.result() == FAILURE && slipped.position() == 0;

        for (int time : new int[]{0, 543, 544, 800, 1056, 1057, 1600}) {
            for (int at : new int[]{time, 3200 - time, 3200 + time}) {
                SceneAction hammer = new SceneAction(STRIKE, 0, 0);
                hammer.tick(0);
                hammer.tick(at);
                hammer.strike();
                assert hammer.result() == (time >= 544 && time <= 1056 ? SUCCESS : FAILURE) : at;
            }
        }
        assert !SceneAction.Print.TORN_HEEL.mirrored;
        assert SceneAction.Print.TORN_RIGHT.mirrored;
        for (SceneAction.Print print : SceneAction.Print.values()) {
            SceneAction track = new SceneAction(TRACK, 0, 0);
            track.inspect(print);
            track.inspect(SceneAction.Print.TORN_HEEL);
            assert track.selected() == print;
            assert track.result() == (print == SceneAction.Print.TORN_HEEL ? SUCCESS : FAILURE);
        }
        for (SceneAction.Kind kind : new SceneAction.Kind[]{PUSH, CART, PULL, SUPPORT}) {
            assert new SceneAction(kind, 0, 0).motionFrame(3) == 0;
            assert new SceneAction(kind, 50000, 0).motionFrame(3) == 1;
            assert new SceneAction(kind, 90000, 0).motionFrame(3) == 2;
        }
        assert new SceneAction(SUPPORT, 90000, 0).motionFrame(2) == 1;
        SceneAction handles = new SceneAction(LEVERS, 0, 0);
        assert handles.motionFrame(3) == 1;
        assert handles.lever(-1, 0) && handles.motionFrame(3) == 0;
        handles.tick(120);
        assert handles.motionFrame(3) == 1;
        assert handles.lever(1, 200) && handles.motionFrame(3) == 2;
        SceneAction guarded = new SceneAction(UNTIE, 0, 0);
        guarded.tick(0);
        guarded.tick(3390);
        guarded.holdInView(true, 3410, SceneAction.Gaze.SHOP);
        assert guarded.result() == ACTIVE && !guarded.holding();
        SceneAction manifest = new SceneAction(MANIFEST, 0, 0);
        manifest.inspectPassenger(SceneAction.Passenger.JAEI, 0);
        manifest.inspectPassenger(SceneAction.Passenger.JAEI, 100);
        assert manifest.result() == ACTIVE;
        SceneAction watch = new SceneAction(CROSS, 0, 0);
        watch.tick(0);
        watch.tick(1199);
        assert watch.gaze() == SceneAction.Gaze.STREET;
        watch.tick(1200);
        assert watch.gaze() == SceneAction.Gaze.PLAYER;
        watch.pause(1700);
        watch = new SceneAction(CROSS, watch.progress(), 0);
        watch.tick(10000);
        assert watch.gaze() == SceneAction.Gaze.PLAYER;
        watch.tick(10700);
        assert watch.gaze() == SceneAction.Gaze.SHOP;
        watch.tick(11900);
        assert watch.gaze() == SceneAction.Gaze.STREET;
        for (SceneAction.Gaze shown : SceneAction.Gaze.values()) {
            SceneAction move = new SceneAction(CROSS, 0, 0);
            move.cross(shown);
            move.cross(SceneAction.Gaze.SHOP);
            assert move.result() == (shown == SceneAction.Gaze.SHOP ? SUCCESS : FAILURE);
        }
        SceneAction stamp = new SceneAction(STAMP, 0, 0);
        stamp.tick(0);
        stamp.tick(60000);
        assert !stamp.running() && stamp.result() == ACTIVE;
        stamp.stamp();
        assert stamp.result() == SUCCESS;
        System.out.println("PASS scene actions");
    }
}
