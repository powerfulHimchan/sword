package com.powerfulhimchan.sword;

/** A monotonic countdown that runs only while timed choice buttons are visible. */
final class RescueTimer {
    static final int WARNING_MS = 3_000;

    private long startedAt = -1;
    private int remaining;

    RescueTimer(int durationMillis, int savedMillis) {
        remaining = Math.max(0, Math.min(durationMillis, savedMillis));
    }

    void start(long now) {
        if (startedAt < 0) {
            startedAt = now;
        }
    }

    int remainingAt(long now) {
        if (startedAt < 0) {
            return remaining;
        }
        return (int) Math.max(0, remaining - Math.max(0, now - startedAt));
    }

    void pause(long now) {
        remaining = remainingAt(now);
        startedAt = -1;
    }

    boolean expired(long now) {
        return remainingAt(now) == 0;
    }
}
