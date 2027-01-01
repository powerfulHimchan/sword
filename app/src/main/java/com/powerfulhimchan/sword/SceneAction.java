package com.powerfulhimchan.sword;

/** One playable beat. The caller advances time only while the scene is visible. */
final class SceneAction {
    enum Kind {
        PULL, STRIKE, TRACK, SUPPORT, CROSS, STAMP, DISTRACT, PUSH, LEDGER, SHUTTER, ESCAPE,
        LEVERS, SORE_LEVERS, SEARCH, CART, MANIFEST, TRAIL, KEY, ROW, UNTIE,
        LEAVES, LIGHTS, DIVE, FILING, KNOT;

        boolean isLanding() {
            return this == LEAVES || this == LIGHTS || this == DIVE || this == FILING || this == KNOT;
        }

        boolean isRecall() { return this == KEY || this == TRAIL; }
        boolean isWatch() { return this == CROSS || this == UNTIE; }
        boolean isHold() { return this == SUPPORT || this == UNTIE; }
        boolean timed() { return isRecall() || this == ROW || this == CART || this == MANIFEST; }

        boolean isLever() { return this == LEVERS || this == SORE_LEVERS; }

        boolean isDrag() { return this == LEDGER || this == SHUTTER || this == ESCAPE; }

        boolean isTiming() { return this == STRIKE || this == DISTRACT; }
        boolean isRepeatedTap() { return this == PULL || this == PUSH || this == CART; }
    }
    enum Result { ACTIVE, SUCCESS, FAILURE }
    enum Gaze { STREET, PLAYER, SHOP }
    private static final int LOOK_CYCLE = 4200;
    static final int PREVIEW_MS = 3000;
    static final int ROW_MS = 6000;
    private static final int STROKE_MS = 390;
    private static final int[] CURRENT = {78, -91, 96, -85};
    private int lastGuess = -1;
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

    // Unlike the story beats, the selected footprint is transient and is not saved.
    // TORN_HEEL remains the correct choice in the same slot; the opposite-foot distractor
    // now represents a right shoe because the recurring clue is the left heel.
    enum Print {
        INTACT(false), TORN_HEEL(false), TORN_RIGHT(true);

        final boolean mirrored;
        Print(boolean mirrored) { this.mirrored = mirrored; }
    }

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
    private long lastTapAt = Long.MIN_VALUE;
    static final int MIN_TAP_INTERVAL_MS = 50;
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
        if (kind.isLanding()) {
            restoreLanding(savedProgress, savedStrokes, savedElapsed);
            return;
        }
        if (kind.timed()) {
            elapsedMs = Math.min(Math.max(0, savedElapsed), limitMs());
            if (elapsedMs == limitMs()) result = Result.FAILURE;
            if (kind == Kind.MANIFEST) wrongRow = savedWrongRow;
        }
        if (kind.isRecall()) {
            // Keep the same shuffle and first miss after leaving the app.
            strokes = savedStrokes > 0 && savedStrokes <= options() ? savedStrokes
                    : java.util.concurrent.ThreadLocalRandom.current().nextInt(options()) + 1;
            progress = kind == Kind.TRAIL && savedProgress > 0 && savedProgress <= options() ? savedProgress : 0;
            return;
        }
        if (kind == Kind.ROW) {
            progress = Math.max(-FULL, Math.min(FULL, savedProgress));
            strokes = Math.abs((long) savedStrokes) <= elapsedMs + 1 ? savedStrokes : 0;
            if (Math.abs(progress) == FULL) result = Result.FAILURE;
            else if (elapsedMs == ROW_MS) result = Result.SUCCESS;
            return;
        }
        if (kind == Kind.UNTIE) elapsedMs = Math.max(0, savedElapsed) % LOOK_CYCLE;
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
            case LEAVES, LIGHTS, DIVE, FILING, KNOT, ROW, TRAIL, KEY, UNTIE, CART, MANIFEST, TRACK, CROSS, STAMP, LEDGER, SHUTTER, ESCAPE, SEARCH, LEVERS, SORE_LEVERS -> 0;
        };
        return new SceneAction(kind, value, GRACE_MS);
    }

    int elapsedMs() { return elapsedMs; }
    int limitMs() {
        return switch (kind) {
            case LEAVES -> LEAF_MS;
            case LIGHTS -> LIGHT_MS;
            case ROW -> ROW_MS;
            case KEY, TRAIL -> PREVIEW_MS + 5000;
            case CART -> CART_MS;
            default -> MANIFEST_MS;
        };
    }

    int options() { return kind == Kind.KEY ? 4 : 3; }
    boolean preview() { return elapsedMs < PREVIEW_MS; }
    int pattern(int slot) { return (slot - strokes + 1 + options()) % options(); }
    boolean missed(int slot) { return progress == slot + 1 || lastGuess == slot; }

    void guess(int slot, long now) {
        if (!kind.isRecall() || slot < 0 || slot >= options() || preview()) return;
        tick(now);
        if (result != Result.ACTIVE || missed(slot)) return;
        if (pattern(slot) == 0) result = Result.SUCCESS;
        else if (kind == Kind.KEY || progress > 0) {
            lastGuess = slot;
            result = Result.FAILURE;
        } else progress = slot + 1;
    }

    // Integrate each current separately, even if a long frame spans a reversal.
    private void drift(long delta) {
        int end = (int) Math.min(ROW_MS, elapsedMs + delta);
        while (elapsedMs < end) {
            int phase = elapsedMs / 1500;
            int stop = Math.min(end, (phase + 1) * 1500);
            progress += (stop - elapsedMs) * CURRENT[phase];
            elapsedMs = stop;
            if (Math.abs(progress) >= FULL) {
                progress = Integer.signum(progress) * FULL;
                result = Result.FAILURE;
                return;
            }
        }
        if (elapsedMs == ROW_MS) result = Result.SUCCESS;
    }

    int strokeAge() { return strokes == 0 ? STROKE_MS : elapsedMs + 1 - Math.abs(strokes); }

    boolean row(int side, long now) {
        if (kind != Kind.ROW || Math.abs(side) != 1) return false;
        tick(now);
        if (result != Result.ACTIVE || strokeAge() < STROKE_MS) return false;
        strokes = side * (elapsedMs + 1);
        progress -= side * 42000;
        if (Math.abs(progress) >= FULL) {
            progress = Integer.signum(progress) * FULL;
            result = Result.FAILURE;
        }
        return true;
    }

    int motionFrame(int count) {
        if (kind.isWatch()) return pose();
        if (kind == Kind.ROW) return rowingFrame();
        if (kind.isLever()) {
            // A released lever springs back before the next pull.
            return grace > 0 || result == Result.SUCCESS ? 1 + strokes : 1;
        }
        if (count == 2) return progress >= 65000 ? 1 : 0;
        return progress < 23000 ? 0 : progress < 73000 ? 1 : 2;
    }

    int rowingFrame() {
        int age = strokeAge();
        if (age >= STROKE_MS) return 3;
        return (strokes < 0 ? 0 : 6) + Math.min(2, age / 130);
    }
    Passenger wrongRow() { return wrongRow; }

    void inspectPassenger(Passenger row, long now) {
        if (kind != Kind.MANIFEST || row == null || row == wrongRow) return;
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
        return result == Result.ACTIVE && (kind.isLanding() || kind.isTiming() || kind == Kind.CROSS || kind == Kind.LEDGER
                || kind == Kind.ESCAPE || kind.timed() || kind == Kind.UNTIE
                || holding || progress > 0);
    }

    void tick(long now) {
        // Older batched input events must never run the model clock backwards.
        if (lastTime >= 0 && now <= lastTime) return;
        long delta = lastTime < 0 ? 0 : now - lastTime;
        lastTime = now;
        if (!running() || delta == 0) return;
        if (kind.isLanding()) {
            landingTick(delta);
            return;
        }
        if (kind == Kind.ROW) {
            drift(delta);
            return;
        }
        if (kind == Kind.UNTIE) {
            // A held finger cannot skip the guard by stalling until the next safe window.
            if (holding) {
                long safe = Math.max(0, 3400 - elapsedMs);
                fill(Math.min(delta, safe) * (FULL / HOLD_MS));
                if (result == Result.ACTIVE && elapsedMs + delta >= 3900) result = Result.FAILURE;
            }
            elapsedMs = (int) ((elapsedMs + delta) % LOOK_CYCLE);
            return;
        }
        if (kind.timed()) {
            elapsedMs = (int) Math.min(limitMs(), elapsedMs + delta);
            if (elapsedMs == limitMs()) result = Result.FAILURE;
            if (kind != Kind.CART || result != Result.ACTIVE) return;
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
        if (kind.isLanding()) { holding = false; strand = 0; }
        else if (holding) hold(false, now);
        holding = false;
        releaseDrag();
        lastTime = -1;
        lastTapAt = Long.MIN_VALUE;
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
    float noiseLevel() { return Math.min(1f, noise / .22f); }

    // Only motion builds noise. Waiting before a fast flick cannot buy a quiet opening.
    void drag(float fraction, long elapsedSinceMove, long now) {
        if (!kind.isDrag() || kind == Kind.ESCAPE || result != Result.ACTIVE) return;
        tick(now);
        if (result != Result.ACTIVE) return;
        if (!Float.isFinite(fraction)) return;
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
        if (kind.isLanding()) return switch (kind) {
            case LEAVES, LIGHTS -> 1f - elapsedMs / (float)limitMs();
            case DIVE -> 1f - progress / (float)BREATH_MS;
            case FILING -> Math.min(1f, (strokes + progress / (float)targetDepth()) / 3f);
            case KNOT -> (strokes + Math.max(0, progress) / 100f) / 3f;
            default -> throw new IllegalStateException();
        };
        if (kind == Kind.ROW) return .5f + progress / (2f * FULL);
        if (kind.isRecall()) return preview() ? 1f - elapsedMs / (float) PREVIEW_MS
                : (limitMs() - elapsedMs) / 5000f;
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
    private boolean acceptTap(long now) {
        if (lastTapAt != Long.MIN_VALUE && now - lastTapAt < MIN_TAP_INTERVAL_MS) return false;
        lastTapAt = now;
        return true;
    }

    int detailFrame(int count, float visibleProgress, long now) {
        if (kind.isWatch()) return watchFrame();
        if (kind == Kind.ROW) return MotionFrames.row(strokeAge(), Integer.signum(strokes));
        if (kind.isLever()) return MotionFrames.lever(lastTapAt == Long.MIN_VALUE ? 200 : Math.max(0, now - lastTapAt),
                strokes, result == Result.SUCCESS);
        return MotionFrames.progressive(visibleProgress, count);
    }

    int watchFrame() {
        return MotionFrames.watch(kind == Kind.CROSS ? progress : elapsedMs, kind == Kind.CROSS);
    }

    int beamFrame() { return MotionFrames.beam(elapsedMs); }

    boolean lever(int side, long now) {
        if (!kind.isLever() || (side != -1 && side != 1)) return false;
        tick(now);
        if (result != Result.ACTIVE || side == strokes || !acceptTap(now)) return false;
        strokes = side;
        fill(kind == Kind.SORE_LEVERS ? FULL / 10 : STEP);
        grace = GRACE_MS;
        return true;
    }

    void findShoe() {
        if (kind == Kind.SEARCH) result = Result.SUCCESS;
    }

    boolean pull(long now) {
        if (!kind.isRepeatedTap()) return false;
        tick(now);
        if (result != Result.ACTIVE || !acceptTap(now)) return false;
        fill(STEP);
        grace = GRACE_MS;
        return true;
    }

    void holdInView(boolean down, long now, Gaze shown) {
        if (kind == Kind.UNTIE && down) {
            // Do not punish a press made on the last displayed safe frame,
            // or award time for a safe frame the player has not yet seen.
            if (shown == null || (shown == Gaze.SHOP) != canMove()) return;
            if (shown == Gaze.SHOP) {
                tick(now);
                if (!canMove()) return;
            }
        }
        hold(down, now);
    }

    void hold(boolean down, long now) {
        if (!kind.isHold()) return;
        tick(now);
        if (result != Result.ACTIVE || down == holding) return;
        if (kind == Kind.UNTIE && down && !canMove()) {
            if (!warning()) result = Result.FAILURE;
            return;
        }
        holding = down;
        if (!down) grace = GRACE_MS;
    }

    // Judge the marker the player saw, even if the next frame is late.
    void strike() { strikeAt(position()); }

    void strikeAt(float displayedMarker) {
        if (kind.isTiming() && result == Result.ACTIVE && Float.isFinite(displayedMarker)) {
            result = displayedMarker >= LEFT && displayedMarker <= RIGHT ? Result.SUCCESS : Result.FAILURE;
        }
    }

    // Front, three-quarter, profile, shoulder, back. Pause to scan the street
    // on the outward turn. The shoulder leads the return before danger resumes.
    int pose() {
        int t = kind == Kind.CROSS ? progress : elapsedMs;
        if (kind == Kind.CROSS && t < 1200) return t < 1030 ? 2 : 1;
        if (t < 1770) return 0;
        if (t < 1910) return 1;
        if (t < 2050) return 2;
        if (t < 2220) return 3;
        if (t < 3400) return 4;
        if (t < 3740) return 3;
        if (kind == Kind.CROSS || t < 3900) return 2;
        return t < 4050 ? 1 : 0;
    }

    boolean warning() {
        int t = kind == Kind.CROSS ? progress : elapsedMs;
        return t >= 3400 && t < 3900;
    }

    boolean canMove() { return pose() == 4; }

    Gaze gaze() {
        if (canMove()) return Gaze.SHOP;
        return pose() == 0 ? Gaze.PLAYER : Gaze.STREET;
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

    // River action saves share the existing counters. Finger contact is always transient.
    static final int BREATH_MS = 2600;
    static final int LIGHT_MS = 12000;
    static final int LEAF_MS = 7000;
    static final int BEAM_MS = 4200;
    private static final int[] DEPTH = {42, 68, 33};
    private boolean remembered;
    private int strand;

    void rememberKey(boolean memorized) { remembered = memorized; }
    boolean showingKey() { return remembered || elapsedMs < 2600; }
    boolean canFile() { return remembered || elapsedMs >= 2600; }
    int depth(int slot) { return DEPTH[slot]; }
    int targetDepth() { return depth(Math.min(2, strokes)); }
    boolean inTolerance() { return Math.abs(targetDepth() - progress) <= 7; }
    boolean submerged() { return kind == Kind.DIVE && holding; }
    boolean pullingStrand() { return strand != 0; }

    private void restoreLanding(int value, int count, int elapsed) {
        progress = Math.max(kind == Kind.KNOT ? -60 : 0, value);
        strokes = Math.max(0, count);
        elapsedMs = Math.max(0, elapsed);
        if (kind == Kind.FILING) {
            strokes = Math.min(2, strokes);
            progress = Math.min(targetDepth() + 8, progress);
            if (progress > targetDepth() + 7) result = Result.FAILURE;
            elapsedMs = Math.min(2600, elapsedMs);
        }
        if (kind == Kind.KNOT) {
            elapsedMs %= BEAM_MS;
            strokes = Math.min(3, strokes);
            progress = Math.min(100, progress);
            if (strokes == 3) result = Result.SUCCESS;
        }
        if (kind == Kind.LEAVES || kind == Kind.LIGHTS) {
            elapsedMs = Math.min(limitMs(), elapsedMs);
            progress = kind == Kind.LEAVES ? progress & 7 : Math.min(1000, progress);
            if (elapsedMs == limitMs()) result = Result.FAILURE;
        }
        if (kind == Kind.DIVE) {
            elapsedMs = Math.min(BEAM_MS * 2, elapsedMs);
            progress = Math.min(BREATH_MS, progress);
            if (progress == BREATH_MS) result = Result.FAILURE;
            else if (elapsedMs == BEAM_MS * 2) result = Result.SUCCESS;
        }
    }

    int beamPose() {
        int t = elapsedMs % BEAM_MS;
        if (t < 1400 || t >= 3950) return 0;
        if (t < 1550 || t >= 3750) return 1;
        if (t < 1800 || t >= 3500) return 2;
        if (t < 2100 || t >= 3250) return 3;
        if (t < 2400 || t >= 2950) return 4;
        return 5;
    }

    boolean returning() {
        int t = elapsedMs % BEAM_MS;
        return t >= 1550 && t < 2100;
    }

    private void landingTick(long delta) {
        switch (kind) {
            case LEAVES, LIGHTS -> {
                elapsedMs = (int)Math.min(limitMs(), elapsedMs + delta);
                if (elapsedMs == limitMs()) result = Result.FAILURE;
            }
            case FILING -> elapsedMs = (int)Math.min(2600, elapsedMs + delta);
            case DIVE, KNOT -> {
                // Include skipped frames in the sweep, so backgrounding cannot skip a check.
                int t = elapsedMs % BEAM_MS;
                long step = kind == Kind.DIVE ? Math.min(delta, BEAM_MS * 2L - elapsedMs) : delta;
                boolean exposed = t < 3250 ? t + step >= 2100 : t + step >= BEAM_MS + 2100;
                if (kind == Kind.DIVE) {
                    if (exposed && !holding) result = Result.FAILURE;
                    progress = (int)Math.max(0, Math.min(BREATH_MS, progress + (holding ? step : -2*step)));
                    if (progress >= BREATH_MS) result = Result.FAILURE;
                    elapsedMs += (int)step;
                    if (elapsedMs == BEAM_MS * 2 && result == Result.ACTIVE) result = Result.SUCCESS;
                } else {
                    if (strand != 0 && t + step >= 3900) result = Result.FAILURE;
                    elapsedMs = (int)((elapsedMs + delta) % BEAM_MS);
                }
            }
            default -> throw new IllegalStateException(kind.name());
        }
    }

    void dive(boolean down, long now) {
        if (kind != Kind.DIVE) return;
        tick(now);
        if (result == Result.ACTIVE) holding = down;
    }

    void uncover(int leaf) {
        if (kind == Kind.LEAVES && result == Result.ACTIVE && leaf >= 0 && leaf < 3) progress |= 1 << leaf;
    }

    void inspectLeaf(int leaf) {
        if (kind != Kind.LEAVES || result != Result.ACTIVE || leaf < 0 || leaf >= 3) return;
        int bit = 1 << leaf;
        if ((progress & bit) == 0 || (strokes & bit) != 0) return;
        if (leaf == 1) result = Result.SUCCESS;
        else if (strokes != 0) result = Result.FAILURE;
        else strokes = bit;
    }

    void pan(int offset) {
        if (kind == Kind.LIGHTS && result == Result.ACTIVE) progress = Math.max(0, Math.min(1000, offset));
    }

    void inspectLight(boolean signal) {
        if (kind == Kind.LIGHTS && result == Result.ACTIVE) result = signal ? Result.SUCCESS : Result.FAILURE;
    }

    void fileMetal(int distance) {
        if (kind != Kind.FILING || !canFile() || result != Result.ACTIVE || distance <= 0) return;
        progress += distance;
        if (progress > targetDepth() + 7) result = Result.FAILURE;
    }

    void finishGroove() {
        if (kind != Kind.FILING || result != Result.ACTIVE || !canFile() || !inTolerance()) return;
        if (strokes == 2) result = Result.SUCCESS;
        else {
            strokes++;
            progress = 0;
        }
    }

    int looseEnd() { return strokes == 1 ? -1 : 1; }
    void gripEndInView(int side, boolean displayedSafe, boolean displayedWarning) {
        // Do not punish a tap on the last safe cel or reward an unseen safe cel.
        if (displayedSafe != canMove() || displayedWarning != warning()) return;
        gripEnd(side);
    }

    void gripEnd(int side) {
        if (kind != Kind.KNOT || result != Result.ACTIVE || Math.abs(side) != 1) return;
        if (!canMove()) {
            if (!warning()) result = Result.FAILURE;
        } else strand = side;
    }

    void releaseEnd() { strand = 0; }

    void pullEnd(int distance) {
        if (kind != Kind.KNOT || result != Result.ACTIVE || strand == 0 || distance <= 0) return;
        if (!canMove()) return;
        if (strand != looseEnd()) {
            progress = Math.max(-60, progress - distance);
        } else {
            progress += distance;
            if (progress >= 100) {
                progress = 0;
                strand = 0;
                if (++strokes == 3) result = Result.SUCCESS;
            }
        }
    }
}
