package com.powerfulhimchan.sword;

import android.os.SystemClock;

/** MotionEvent uses uptime; game timers use elapsed realtime. Convert without
 * counting time spent suspended, and never invent a future event timestamp. */
final class InputTiming {
    private InputTiming() {}
    static long elapsed(long uptime) {
        long now = SystemClock.elapsedRealtime();
        return Math.min(now, Math.max(0, uptime + now - SystemClock.uptimeMillis()));
    }
}
