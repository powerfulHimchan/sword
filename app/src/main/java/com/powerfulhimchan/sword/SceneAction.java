package com.powerfulhimchan.sword;

/** A single interactive beat. All times are foreground milliseconds. */
final class SceneAction {
    enum Kind {
        PULL("밧줄 당기기"), STRIKE("쇠고리 수리"), TRACK("발자국 조사"), SUPPORT("계단 오르기");

        final String title;

        Kind(String title) {
            this.title = title;
        }
    }

    enum Result { ACTIVE, SUCCESS, HELP }
    enum Print { INTACT, TORN_HEEL, TORN_TOE }

    static final int TAPS = 8;
    static final int PULL_MS = 3_000;
    static final int HOLD_MS = 2000;
    static final int SWEEP_MS = 1600;
    static final float LEFT = .34f;
    static final float RIGHT = .66f;

    final Kind kind;
    private int elapsed;
    private int taps;
    private long lastTime = -1;
    private boolean holding;
    private Result result = Result.ACTIVE;

    SceneAction(Kind kind, int savedMs, int savedTaps) {
        this.kind = kind;
        taps = Math.max(0, Math.min(savedTaps, TAPS - 1));
        elapsed = Math.max(0, savedMs);
        if (kind == Kind.SUPPORT && elapsed >= HOLD_MS) result = Result.SUCCESS;
        if (kind == Kind.PULL && elapsed >= PULL_MS) result = Result.HELP;
    }

    int elapsed() { return elapsed; }
    int taps() { return taps; }
    Result result() { return result; }

    boolean running() {
        return result == Result.ACTIVE && switch (kind) {
            case PULL -> taps > 0;
            case STRIKE -> true;
            case SUPPORT -> holding;
            case TRACK -> false;
        };
    }

    void tick(long now) {
        if (running() && lastTime >= 0) {
            long total = elapsed + Math.max(0, now - lastTime);
            switch (kind) {
                case PULL -> {
                    elapsed = (int) Math.min(total, PULL_MS);
                    if (elapsed == PULL_MS) result = Result.HELP;
                }
                case STRIKE -> elapsed = (int) (total % (2 * SWEEP_MS));
                case SUPPORT -> {
                    elapsed = (int) Math.min(total, HOLD_MS);
                    if (elapsed == HOLD_MS) result = Result.SUCCESS;
                }
                case TRACK -> { }
            }
        }
        lastTime = now;
    }

    void pause(long now) {
        tick(now);
        holding = false;
        lastTime = -1;
    }

    float position() {
        return switch (kind) {
            case STRIKE -> Math.min(elapsed, 2 * SWEEP_MS - elapsed) / (float) SWEEP_MS;
            case PULL -> 1 - elapsed / (float) PULL_MS;
            case SUPPORT -> elapsed / (float) HOLD_MS;
            case TRACK -> 0;
        };
    }

    void pull(long now) {
        if (kind != Kind.PULL) return;
        tick(now);
        if (result == Result.ACTIVE && ++taps == TAPS) result = Result.SUCCESS;
    }

    void hold(boolean down, long now) {
        if (kind != Kind.SUPPORT) return;
        tick(now);
        holding = down;
    }

    // Judge against the last displayed tick, not a future frame.
    void strike() {
        if (kind == Kind.STRIKE && result == Result.ACTIVE) {
            result = position() >= LEFT && position() <= RIGHT ? Result.SUCCESS : Result.HELP;
        }
    }

    void inspect(Print print) {
        if (kind == Kind.TRACK && result == Result.ACTIVE) {
            result = print == Print.TORN_HEEL ? Result.SUCCESS : Result.HELP;
        }
    }

    void assist() {
        if (result == Result.ACTIVE) result = Result.HELP;
    }
}
