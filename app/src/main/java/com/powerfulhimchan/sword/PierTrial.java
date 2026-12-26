package com.powerfulhimchan.sword;

import static com.powerfulhimchan.sword.SecondMinu.Result;
import static com.powerfulhimchan.sword.SecondMinu.Route;

/** Uses foreground elapsed time. Check entire intervals, even if a frame was skipped. */
final class PierTrial {
    static final int LIMIT = 8000;
    private static final int[] TURNS = {1800, 4400, 6850};
    private static final int[] CLINKS = {600, 2050, 3570, 5020, 6600};
    private static final int WINDOW = 850;
    private final boolean peek;
    private int elapsed, progress, misses, lastStep = -1;
    private boolean held;
    private Result result = Result.PENDING;

    PierTrial(Route route, int elapsed, int progress, int misses, int lastStep) {
        peek = route == Route.FORGE;
        this.elapsed = elapsed;
        this.progress = progress;
        this.misses = misses;
        this.lastStep = lastStep;
    }

    int progress() { return progress; }
    int misses() { return misses; }
    int lastStep() { return lastStep; }
    boolean held() { return held; }
    boolean peek() { return peek; }
    Result result() { return result; }

    boolean watching() {
        for (int t : TURNS) if (elapsed >= t && elapsed < t + 760) return true;
        return false;
    }

    boolean warning() {
        for (int t : TURNS) if (elapsed >= t - 580 && elapsed < t) return true;
        return false;
    }

    int sound() {
        for (int t : CLINKS) if (elapsed >= t && elapsed < t + WINDOW) return t;
        return -1;
    }

    void advance(int now) {
        if (result != Result.PENDING || now < elapsed) return;
        now = Math.min(now, LIMIT);
        if (peek && held) {
            int until = now;
            for (int t : TURNS) {
                if (elapsed < t + 760 && now >= t) {
                    until = Math.max(elapsed, t);
                    result = Result.SPOTTED;
                    break;
                }
            }
            progress += until - elapsed;
            if (progress >= 3000) result = Result.MEMORIZED;
        }
        elapsed = now;
        if (elapsed == LIMIT && result == Result.PENDING) result = peek ? Result.MISSED : Result.CAUGHT;
    }

    void input(int now, boolean down) {
        advance(now);
        if (result != Result.PENDING) return;
        if (peek) {
            held = down;
            if (down && watching()) result = Result.SPOTTED;
        } else if (down) {
            int cue = sound();
            if (cue != -1 && cue != lastStep) {
                lastStep = cue;
                if (++progress == 3) result = Result.CROSSED;
            } else if (++misses == 2) result = Result.CAUGHT;
        }
    }

    String image() {
        if (peek) return watching() ? "smith-seen" : held ? "smith-back" : "smith-wall";
        return sound() < 0 ? "dock-haul" : "dock-steel";
    }

    String hint() {
        if (peek) return watching() ? "시선이 이쪽이다!  ·  숨기" :
                warning() ? "어깨가 움직인다!  ·  손 떼기" : "등을 돌렸다  ·  꾹 누르기";
        return sound() < 0 ? "기다리기" : lastStep == sound() ? "한 걸음 이동!" : "철그렁!  ·  지금 이동";
    }
}
