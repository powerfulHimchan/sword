package com.powerfulhimchan.sword;

/** A monotonic countdown that runs only while the rescue buttons are visible. */
final class RescueTimer {
    static final int DURATION_MS = 8_000;
    static final int WARNING_MS = 3_000;

    private long startedAt = -1;
    private int remaining;

    RescueTimer(int savedMillis) {
        remaining = Math.max(0, Math.min(DURATION_MS, savedMillis));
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
        return (int) Math.max(0, remaining - (now - startedAt));
    }

    void pause(long now) {
        remaining = remainingAt(now);
        startedAt = -1;
    }

    OpeningStory.RescueChoice resolve(OpeningStory.RescueChoice requested, long now) {
        return remainingAt(now) == 0 ? OpeningStory.RescueChoice.TIMEOUT : requested;
    }
}
