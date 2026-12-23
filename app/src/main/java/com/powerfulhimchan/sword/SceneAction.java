package com.powerfulhimchan.sword;

/** One playable beat. The caller advances time only while the scene is visible. */
final class SceneAction {
    enum Kind {
        PULL, STRIKE, TRACK, SUPPORT, CROSS, STAMP, DISTRACT, PUSH, LEDGER, SHUTTER, ESCAPE,
        LEVERS, SORE_LEVERS, SEARCH, CART, MANIFEST;

        boolean isLever() { return this == LEVERS || this == SORE_LEVERS; }

        boolean isDrag() { return this == LEDGER || this == SHUTTER || this == ESCAPE; }

        boolean isTiming() { return this == STRIKE || this == DISTRACT; }
        boolean isRepeatedTap() { return this == PULL || this == PUSH || this == CART; }
    }
    enum Result { ACTIVE, SUCCESS, FAILURE }
    enum Gaze { STREET, PLAYER, SHOP }
    static final int LOOK_MS = 1200;
    private static final int LOOK_CYCLE = LOOK_MS * Gaze.values().length;
    enum Passenger {
        GILSU("길수", "아랫마을", "침수"),
        SUNDEOK("순덕", "강변 마을", "침수"),
        JAEI("재이", "나루 창고", "화재"),
        MINU("민우", "대장간", "작업 지원"),
        YEONGBOK("영복", "아랫마을", "침수");

        final String name, origin, reason;
        Passenger(String name, String origin, String reason) {
            this.name = name;
            this.origin = origin;
            this.reason = reason;
        }
    }

    static final int CART_MS = 4000;
    static final int MANIFEST_MS = 5000;
    private int elapsedMs;
    private Passenger wrongRow;

    enum Print { INTACT, TORN_HEEL, TORN_LEFT }

    // Integer units keep the result independent of the display refresh rate.
    static final int FULL = 100_000;
    static final int STEP = FULL / 8;
    static final int ESCAPE_MS = 5000;
    static final int ESCAPE_STROKES = 4;
    // Escape uses the magnitude for its count. Both gestures save the last direction as the sign.
    private int strokes;
    static final int LEDGER_MS = 3000;
    private static final int SHUTTER_MS = 900;
    private float dragPosition;
    private float noise;

    static final int HOLD_MS = 2000;
    static final int GRACE_MS = 100;
    private static final int LOSS_PER_MS = 22; // 22% per second
    static final int SWEEP_MS = 1600;
    static final float LEFT = .34f;
    static final float RIGHT = .66f;

    final Kind kind;
    private int progress;
    private int grace;
    private long lastTime = -1;
    private boolean holding;
    private Result result = Result.ACTIVE;
    private Print selected;

    SceneAction(Kind kind, int savedProgress, int savedGrace) {
        this(kind, savedProgress, savedGrace, 0);
    }

    SceneAction(Kind kind, int savedProgress, int savedGrace, int savedStrokes) {
        this(kind, savedProgress, savedGrace, savedStrokes, 0, null);
    }

    SceneAction(Kind kind, int savedProgress, int savedGrace, int savedStrokes,
                int savedElapsed, Passenger savedWrongRow) {
        this.kind = kind;
        if (kind == Kind.MANIFEST || kind == Kind.CART) {
            elapsedMs = Math.min(Math.max(0, savedElapsed), limitMs());
            if (elapsedMs == limitMs()) result = Result.FAILURE;
            if (kind == Kind.MANIFEST) wrongRow = savedWrongRow;
        }
        if (kind.isLever()) {
            strokes = Integer.signum(savedStrokes);
        } else if (kind == Kind.ESCAPE) {
            strokes = Math.max(-ESCAPE_STROKES, Math.min(ESCAPE_STROKES, savedStrokes));
        }
        progress = switch (kind) {
            case STRIKE, DISTRACT -> Math.max(0, savedProgress) % (2 * SWEEP_MS);
            case CROSS -> Math.max(0, savedProgress) % LOOK_CYCLE;
            case MANIFEST, TRACK, STAMP, SHUTTER, SEARCH -> 0;
            case ESCAPE -> Math.max(0, Math.min(ESCAPE_MS, savedProgress));
            case LEDGER -> Math.max(0, Math.min(LEDGER_MS, savedProgress));
            default -> Math.min(FULL, Math.max(0, savedProgress));
        };
        grace = Math.max(0, Math.min(savedGrace, GRACE_MS));
        if (kind == Kind.ESCAPE && progress == ESCAPE_MS) result = Result.FAILURE;
        if (Math.abs(strokes) == ESCAPE_STROKES) result = Result.SUCCESS;
        if (progress == FULL) result = Result.SUCCESS;
        if (kind == Kind.LEDGER && progress == LEDGER_MS) result = Result.FAILURE;
    }

    static SceneAction fromLegacy(Kind kind, int millis, int taps) {
        int value = switch (kind) {
            case PULL, PUSH -> Math.min(7, Math.max(0, taps)) * STEP;
            case SUPPORT -> Math.min(HOLD_MS, Math.max(0, millis)) * (FULL / HOLD_MS);
            case STRIKE, DISTRACT -> millis;
            case CART, MANIFEST, TRACK, CROSS, STAMP, LEDGER, SHUTTER, ESCAPE, SEARCH, LEVERS, SORE_LEVERS -> 0;
        };
        return new SceneAction(kind, value, GRACE_MS);
    }

    int elapsedMs() { return elapsedMs; }
    int limitMs() { return kind == Kind.CART ? CART_MS : MANIFEST_MS; }
    Passenger wrongRow() { return wrongRow; }

    void inspectPassenger(Passenger row, long now) {
        if (kind != Kind.MANIFEST || row == null) return;
        tick(now);
        if (result != Result.ACTIVE) return;
        if (row == Passenger.MINU) result = Result.SUCCESS;
        else if (wrongRow != null) result = Result.FAILURE;
        else wrongRow = row;
    }

    int progress() { return progress; }
    int grace() { return grace; }
    boolean holding() { return holding; }
    Result result() { return result; }
    Print selected() { return selected; }

    boolean running() {
        return result == Result.ACTIVE && (kind.isTiming() || kind == Kind.CROSS || kind == Kind.LEDGER
                || kind == Kind.ESCAPE || kind == Kind.CART || kind == Kind.MANIFEST
                || holding || progress > 0);
    }

    void tick(long now) {
        long delta = lastTime < 0 ? 0 : Math.max(0, now - lastTime);
        lastTime = now;
        if (!running() || delta == 0) return;
        if (kind == Kind.CART || kind == Kind.MANIFEST) {
            elapsedMs = (int) Math.min(limitMs(), elapsedMs + delta);
            if (elapsedMs == limitMs()) result = Result.FAILURE;
            if (kind == Kind.MANIFEST || result != Result.ACTIVE) return;
        }
        if (kind.isTiming()) {
            progress = (int) ((progress + delta) % (2 * SWEEP_MS));
        } else if (kind == Kind.CROSS) {
            progress = (int) ((progress + delta) % LOOK_CYCLE);
        } else if (kind == Kind.ESCAPE) {
            progress = (int) Math.min(ESCAPE_MS, progress + delta);
            if (progress == ESCAPE_MS) result = Result.FAILURE;
        } else if (kind == Kind.LEDGER) {
            progress = (int) Math.min(LEDGER_MS, progress + delta);
            if (progress == LEDGER_MS) result = Result.FAILURE;
        } else if (holding) {
            fill(delta * (FULL / HOLD_MS));
        } else {
            long drainTime = Math.max(0, delta - grace);
            grace = (int) Math.max(0, grace - delta);
            progress = (int) Math.max(0, progress - drainTime * LOSS_PER_MS);
            if (progress == 0 && kind != Kind.CART) result = Result.FAILURE;
        }
    }

    void pause(long now) {
        tick(now);
        if (holding) hold(false, now);
        releaseDrag();
        lastTime = -1;
    }

    int strokes() { return strokes; }

    void swipe(int direction, long now) {
        if (kind != Kind.ESCAPE || Math.abs(direction) != 1) return;
        tick(now);
        if (result != Result.ACTIVE || direction * strokes > 0) return;
        strokes = direction * (Math.abs(strokes) + 1);
        if (Math.abs(strokes) == ESCAPE_STROKES) result = Result.SUCCESS;
    }

    float dragPosition() { return dragPosition; }

    // Only motion builds noise. Waiting before a fast flick cannot buy a quiet opening.
    void drag(float fraction, long elapsedSinceMove, long now) {
        if (!kind.isDrag() || kind == Kind.ESCAPE || result != Result.ACTIVE) return;
        tick(now);
        if (result != Result.ACTIVE) return;
        float next = Math.max(0f, Math.min(1f, fraction));
        if (kind == Kind.SHUTTER) {
            float allowance = Math.min(120, Math.max(0, elapsedSinceMove)) / (float) SHUTTER_MS;
            noise = Math.max(0, noise + Math.abs(next - dragPosition) - allowance);
            if (noise > .22f) result = Result.FAILURE;
        }
        dragPosition = next;
        if (next == 1f && result == Result.ACTIVE) result = Result.SUCCESS;
    }

    void releaseDrag() {
        if (result == Result.ACTIVE) dragPosition = noise = 0;
    }

    float position() {
        if (kind == Kind.MANIFEST) return 1f - elapsedMs / (float) MANIFEST_MS;
        if (kind == Kind.ESCAPE) return Math.abs(strokes) / (float) ESCAPE_STROKES;
        if (kind == Kind.LEDGER) return 1f - progress / (float) LEDGER_MS;
        if (kind == Kind.SHUTTER) return dragPosition;
        if (kind.isTiming()) {
            return Math.min(progress, 2 * SWEEP_MS - progress) / (float) SWEEP_MS;
        }
        return progress / (float) FULL;
    }

    private void fill(long amount) {
        progress = (int) Math.min(FULL, progress + amount);
        if (progress == FULL) result = Result.SUCCESS;
    }

    // A repeated side never resets the decay timer. Persist the last side with the gauge.
    boolean lever(int side, long now) {
        if (!kind.isLever() || (side != -1 && side != 1)) return false;
        tick(now);
        if (result != Result.ACTIVE || side == strokes) return false;
        strokes = side;
        fill(kind == Kind.SORE_LEVERS ? FULL / 10 : STEP);
        grace = GRACE_MS;
        return true;
    }

    void findShoe() {
        if (kind == Kind.SEARCH) result = Result.SUCCESS;
    }

    void pull(long now) {
        if (!kind.isRepeatedTap()) return;
        tick(now);
        if (result != Result.ACTIVE) return;
        fill(STEP);
        grace = GRACE_MS;
    }

    void hold(boolean down, long now) {
        if (kind != Kind.SUPPORT) return;
        tick(now);
        if (result != Result.ACTIVE || down == holding) return;
        holding = down;
        if (!down) grace = GRACE_MS;
    }

    // Judge the marker the player saw, even if the next frame is late.
    void strike() {
        if (kind.isTiming() && result == Result.ACTIVE) {
            result = position() >= LEFT && position() <= RIGHT ? Result.SUCCESS : Result.FAILURE;
        }
    }

    Gaze gaze() {
        return Gaze.values()[progress / LOOK_MS];
    }

    // The frame actually drawn can lag behind the timer on slower devices.
    void cross(Gaze shown) {
        if (kind == Kind.CROSS && result == Result.ACTIVE && shown != null) {
            result = shown == Gaze.SHOP ? Result.SUCCESS : Result.FAILURE;
        }
    }

    void stamp() {
        if (kind == Kind.STAMP && result == Result.ACTIVE) result = Result.SUCCESS;
    }

    void inspect(Print print) {
        if (kind == Kind.TRACK && result == Result.ACTIVE) {
            selected = print;
            result = print == Print.TORN_HEEL ? Result.SUCCESS : Result.FAILURE;
        }
    }
}
