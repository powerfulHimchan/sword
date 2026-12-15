package com.powerfulhimchan.sword;

import static com.powerfulhimchan.sword.SceneAction.Kind.*;
import static com.powerfulhimchan.sword.SceneAction.Result.*;

// From the repository root, with JDK 17:
// javac -d build/tests app/src/main/java/com/powerfulhimchan/sword/{OpeningStory,RescueTimer,SceneAction}.java tests/SceneActionTest.java
// java -ea -cp build/tests com.powerfulhimchan.sword.SceneActionTest
public final class SceneActionTest {
    public static void main(String[] args) {
        if (!SceneActionTest.class.desiredAssertionStatus()) throw new IllegalStateException("Run with -ea");
        for (OpeningStory.Beat beat : OpeningStory.Beat.values()) {
            int limit = beat.timeLimitMs();
            switch (beat) {
                case RESCUE_CHOICE, BOAT_CHOICE -> {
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
        assert SceneAction.TAPS == 8 && SceneAction.PULL_MS == 3000;
        assert new SceneAction(PULL, 3500, 7).result() == HELP;
        for (int delay : new int[]{2999, 3000, 3010}) {
            SceneAction rope = new SceneAction(PULL, 0, 0);
            rope.tick(0);
            rope.tick(30000);
            assert !rope.running() && rope.elapsed() == 0;
            for (int i = 0; i < 7; i++) rope.pull(30000 + i * 100);
            rope.pause(32000);
            assert rope.elapsed() == 2000 && rope.taps() == 7;
            rope = new SceneAction(PULL, rope.elapsed(), rope.taps());
            rope.tick(90000);
            rope.pull(90000 + delay - 2000);
            rope.assist();
            assert rope.result() == (delay < 3000 ? SUCCESS : HELP);
            assert rope.taps() == (delay < 3000 ? 8 : 7);
        }
        SceneAction idle = new SceneAction(PULL, 0, 0);
        idle.pull(100);
        idle.tick(3100);
        assert idle.result() == HELP;
        SceneAction support = new SceneAction(SUPPORT, 0, 0);
        support.hold(true, 0);
        support.hold(false, 800);
        support.hold(true, 3000);
        support.pause(3300);
        support.tick(6000);
        assert support.elapsed() == 1100 && !support.running();
        support = new SceneAction(SUPPORT, support.elapsed(), 0);
        support.hold(true, 7000);
        support.tick(7899);
        assert support.result() == ACTIVE;
        support.tick(7900);
        assert support.result() == SUCCESS && support.position() == 1f;
        for (int time : new int[]{0, 543, 544, 800, 1056, 1057, 1600}) {
            for (int at : new int[]{time, 3200 - time, 3200 + time}) {
                SceneAction hammer = new SceneAction(STRIKE, 0, 0);
                hammer.tick(0);
                hammer.tick(at);
                hammer.strike();
                assert hammer.result() == (time >= 544 && time <= 1056 ? SUCCESS : HELP) : at;
            }
        }
        for (SceneAction.Print print : SceneAction.Print.values()) {
            SceneAction track = new SceneAction(TRACK, 0, 0);
            track.inspect(print);
            track.inspect(SceneAction.Print.TORN_HEEL);
            assert track.result() == (print == SceneAction.Print.TORN_HEEL ? SUCCESS : HELP);
        }
        for (SceneAction.Kind kind : SceneAction.Kind.values()) {
            SceneAction action = new SceneAction(kind, 0, 0);
            action.assist();
            action.tick(10000);
            assert action.result() == HELP && !action.running();
        }
        System.out.println("PASS scene actions");
    }
}
