package com.powerfulhimchan.sword;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.view.HapticFeedbackConstants;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import static com.powerfulhimchan.sword.SceneAction.Kind;
import static com.powerfulhimchan.sword.SceneAction.Print;
import static com.powerfulhimchan.sword.SceneAction.Result;

/** The prompt, meter and touch targets share the same fixed area as the story footer. */
final class ActionPanel extends LinearLayout {
    private final SceneAction action;
    private final ForgeView forge;
    private final ActionArtwork art;
    private final View prompt;
    private final String titleText;
    private android.widget.ProgressBar meter;
    private final LinearLayout row;
    private final Runnable frame = () -> {
        frameQueued = false;
        update();
    };
    private final Runnable finish;
    private boolean active, frameQueued, finishing;
    private long resultAt;
    private float shownTimingPosition = Float.NaN, judgedTimingPosition = Float.NaN;
    private int secondsShown = -1;
    private long lastPull = -1000;
    private float pullStart;
    private RecallBoard recall;
    private int meterColor;
    private boolean wasWarning;

    ActionPanel(Context context, ForgeView forge, SceneAction action, String title,
                Typeface font, Runnable finish) {
        super(context);
        this.action = action;
        titleText = title;
        this.forge = forge;
        this.finish = finish;
        art = new ActionArtwork(font);
        setOrientation(VERTICAL);
        forge.prepareMotion(action);
        boolean footprints = action.kind == Kind.TRACK;
        boolean inScene = action.kind.isLanding() || action.kind.isRecall() || action.kind == Kind.MANIFEST || action.kind == Kind.STAMP || action.kind == Kind.SEARCH || action.kind.isDrag();
        if (inScene) {
            android.widget.TextView instructions = new android.widget.TextView(context);
            instructions.setText(switch (action.kind) {
                case LEDGER -> title + "\n\n3초 안에 아래로 끌어당기세요.";
                case SHUTTER -> title + "\n\n소음 표시가 차오르면 천천히 미세요.";
                case LEAVES, LIGHTS, DIVE, FILING, KNOT, SEARCH, MANIFEST, KEY, TRAIL -> title;
                case ESCAPE -> title;
                default -> "도장 찍기\n\n" + title;
            });
            instructions.setTextColor(0xfffff0d7);
            instructions.setTypeface(font);
            instructions.setTextSize(18);
            instructions.setGravity(android.view.Gravity.CENTER);
            if (action.kind.isLanding() || action.kind.isDrag() || action.kind.isRecall() || action.kind == Kind.MANIFEST) {
                meter = new android.widget.ProgressBar(context, null, android.R.attr.progressBarStyleHorizontal);
                meter.setMax(1000);
                meter.setProgressTintList(android.content.res.ColorStateList.valueOf(0xffedbd83));
                addView(meter, new LayoutParams(-1, dp(18)));
            }
            prompt = instructions;
            addView(prompt, new LayoutParams(-1, 0, 1));
        } else {
            prompt = new View(context) {
                @Override protected void onDraw(Canvas canvas) {
                    String label = action.kind.timed()
                            ? title + "  ·  " + ((action.limitMs() - action.elapsedMs() + 999) / 1000) + "초"
                            : title;
                    float shown = displayPosition();
                    if (action.kind.isTiming()) shownTimingPosition = shown;
                    art.prompt(canvas, getWidth(), getHeight(), label, action, shown);
                }
            };
            prompt.setContentDescription(title);
            addView(prompt, new LayoutParams(-1, 0, footprints ? 152 : 232));
        }
        row = new LinearLayout(context);
        LayoutParams rowParams = new LayoutParams(-1, 0, footprints ? 288 : 212);
        rowParams.topMargin = dp(11);
        rowParams.bottomMargin = dp(4);
        if (!inScene) addView(row, rowParams);
        if (action.kind.isDrag()) {
            forge.enableDrag(action, () -> { if (active) refresh(); });
        } else if (action.kind == Kind.STAMP) {
            forge.enableStamp(() -> {
                if (!active) return;
                action.stamp();
                refresh();
            });
        } else if (action.kind == Kind.SEARCH) {
            forge.enableSearch(() -> {
                if (!active) return;
                action.findShoe();
                refresh();
            });
        } else if (action.kind == Kind.MANIFEST) {
            updateManifest();
        } else if (action.kind.isLever() || action.kind == Kind.ROW) {
            row.setLayoutDirection(LAYOUT_DIRECTION_LTR);
            for (int side : new int[]{-1, 1}) {
                LayoutParams slot = new LayoutParams(0, -1, 1);
                if (side == 1) slot.leftMargin = dp(8);
                row.addView(new Control(context, null, side), slot);
            }
        } else if (footprints) {
            for (Print print : Print.values()) {
                LayoutParams slot = new LayoutParams(0, -1, 1);
                if (row.getChildCount() > 0) slot.leftMargin = dp(6);
                row.addView(new Control(context, print), slot);
            }
        } else if (!inScene) {
            row.addView(new Control(context, null), new LayoutParams(-1, -1));
        }
    }

    private int dp(int value) {
        return Math.round(getResources().getDisplayMetrics().density * value);
    }

    void bindLanding(Runnable scrape) {
        forge.enableLanding(action, () -> { if (active) refresh(); }, scrape);
    }

    private void updateLanding() {
        forge.invalidate();
        boolean dive = action.kind == Kind.DIVE;
        boolean warning = dive ? action.returning() : action.kind == Kind.KNOT && action.warning();
        if (warning && !wasWarning) performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK);
        wasWarning = warning;
        int left = (action.limitMs() - action.elapsedMs() + 999)/1000;
        String detail = switch (action.kind) {
            case LEAVES -> (action.strokes() == 0 ? "두 번까지 선택" : "한 번 남음") + "  ·  " + left + "초";
            case LIGHTS -> "강 건너편을 살펴보세요  ·  " + left + "초";
            case FILING -> !action.canFile() ? "원본의 눈금을 기억하세요"
                    : action.inTolerance() ? "손을 떼고 초록색 버튼을 누르세요"
                    : "줄을 좌우로 미세요  ·  깊이 " + action.progress();
            case DIVE -> warning ? "지금 몸을 낮추세요!" : action.beamPose() >= 4 ? "숨을 참으세요" : "손을 떼고 숨을 고르세요";
            case KNOT -> warning ? "손을 떼세요!" : action.canMove() ? "헐거운 줄을 바깥으로" : "등을 돌릴 때까지 기다리세요";
            default -> throw new IllegalStateException();
        };
        if (action.result() != Result.ACTIVE) {
            detail = action.result() == Result.SUCCESS ? "성공" : switch (action.kind) {
                case LEAVES -> "조각이 떠내려갔다.";
                case LIGHTS -> "배가 불빛 쪽으로 밀려갔다.";
                case FILING -> "너무 깊이 깎였다.";
                default -> "들켰다!";
            };
        }
        android.widget.TextView text = (android.widget.TextView) prompt;
        String next = titleText + "\n\n" + detail;
        if (!next.contentEquals(text.getText())) text.setText(next);
        int tint = warning || action.result() == Result.FAILURE ||
                (dive || action.kind == Kind.LIGHTS || action.kind == Kind.LEAVES) && action.position()<.25f
                ? 0xffff8b73 : 0xff9dd9cb;
        if (meterColor != tint) {
            meterColor = tint;
            meter.setProgressTintList(android.content.res.ColorStateList.valueOf(tint));
        }
        meter.setProgress(Math.round(1000*action.position()));
    }

    void bindRecall(RecallBoard board) {
        recall = board;
        board.bind(action, this);
    }

    void guess(int slot) {
        if (!active) return;
        action.guess(slot, SystemClock.elapsedRealtime());
        secondsShown = -1;
        refresh();
    }

    private void updateRecall() {
        recall.refresh();
        boolean preview = action.preview();
        int end = preview ? SceneAction.PREVIEW_MS : action.limitMs();
        int seconds = (end - action.elapsedMs() + 999) / 1000;
        if (seconds == secondsShown) return;
        secondsShown = seconds;
        boolean key = action.kind == Kind.KEY;
        String label = preview ? (key ? titleText : "소담의 신발 밑창을 기억하세요")
                : (key ? "같은 열쇠를 고르세요" : titleText);
        String attempts = preview ? "잠시 후 그림이 바뀝니다" :
                !key && action.progress() == 0 ? "두 번까지 선택" : "한 번 남음";
        ((android.widget.TextView) prompt).setText(label + "\n\n" + attempts + "  ·  " + seconds + "초");
    }

    void inspectPassenger(SceneAction.Passenger row) {
        if (!active) return;
        action.inspectPassenger(row, SystemClock.elapsedRealtime());
        secondsShown = -1;
        refresh();
    }

    private void updateManifest() {
        int seconds = (SceneAction.MANIFEST_MS - action.elapsedMs() + 999) / 1000;
        if (seconds == secondsShown) return;
        secondsShown = seconds;
        String hint = action.wrongRow() == null ? "두 번까지 선택" : "한 번 남음";
        ((android.widget.TextView) prompt).setText(titleText + "\n\n" + hint + "  ·  " + seconds + "초");
    }

    void resumeAction() {
        active = true;
        finishing = false;
        shownTimingPosition = judgedTimingPosition = Float.NaN;
        forge.requestActionRefresh(true);
        if (android.os.Build.VERSION.SDK_INT >= 35)
            setRequestedFrameRate(View.REQUESTED_FRAME_RATE_CATEGORY_HIGH);
        update();
    }

    void pauseAction() {
        active = finishing = frameQueued = false;
        removeCallbacks(frame);
        setPressed(false);
        action.pause(SystemClock.elapsedRealtime());
        forge.cancelDrag();
        forge.requestActionRefresh(false);
        if (android.os.Build.VERSION.SDK_INT >= 35)
            setRequestedFrameRate(View.REQUESTED_FRAME_RATE_CATEGORY_DEFAULT);
        lastPull = -1000;
    }

    private void scheduleFrame() {
        if (!frameQueued) {
            frameQueued = true;
            postOnAnimation(frame);
        }
    }

    private float displayPosition() {
        float position = action.position();
        if (action.kind.isTiming() && action.result() != Result.ACTIVE && Float.isFinite(judgedTimingPosition))
            return judgedTimingPosition;
        if (action.result() != Result.ACTIVE || (!action.kind.isRepeatedTap() && !action.kind.isLever())) return position;
        float f = Math.max(0f, Math.min(1f, (SystemClock.elapsedRealtime() - lastPull) / 95f));
        float ease = 1 - (1 - f) * (1 - f);
        return pullStart + (position - pullStart) * ease;
    }

    private void update() {
        if (!active && !finishing) return;
        if (active) action.tick(SystemClock.elapsedRealtime());
        refresh();
    }

    private void refresh() {
        if (!active && !finishing) return;
        long now = SystemClock.elapsedRealtime();
        if (action.result() != Result.ACTIVE && !finishing) {
            finishing = true;
            active = false;
            resultAt = now;
            performHapticFeedback(action.result() == Result.SUCCESS
                    ? HapticFeedbackConstants.VIRTUAL_KEY : HapticFeedbackConstants.CLOCK_TICK);
        }
        if (action.kind == Kind.ESCAPE && action.result() == Result.ACTIVE) {
            int seconds = (SceneAction.ESCAPE_MS - action.progress() + 999) / 1000;
            if (seconds != secondsShown) {
                secondsShown = seconds;
                ((android.widget.TextView) prompt).setText(titleText + "\n\n그림을 좌우로 번갈아 미세요.  " + seconds + "초");
            }
        }
        if (action.kind == Kind.MANIFEST && action.result() == Result.ACTIVE) updateManifest();
        if (action.kind == Kind.SHUTTER && action.result() == Result.ACTIVE) {
            String next = titleText + "\n\n" + (action.noiseLevel() > .65f ? "소음이 커요. 잠깐 멈추고 천천히 미세요."
                    : "덧문을 위로 천천히 밀어 올리세요.");
            android.widget.TextView target = (android.widget.TextView) prompt;
            if (!next.contentEquals(target.getText())) target.setText(next);
        }
        if (recall != null) updateRecall();
        if (action.kind.isLanding()) updateLanding();
        else if (meter != null) {
            boolean draining = action.kind.isRecall() || action.kind == Kind.LEDGER || action.kind == Kind.MANIFEST;
            int tint = action.result() == Result.SUCCESS ? 0xff8ad4ad :
                    action.result() == Result.FAILURE || draining && action.position() < .25f
                            || action.kind == Kind.SHUTTER && action.noiseLevel() > .65f ? 0xffff8574 : 0xffedbd83;
            if (meterColor != tint) {
                meterColor = tint;
                meter.setProgressTintList(android.content.res.ColorStateList.valueOf(tint));
            }
            meter.setProgress(Math.round(1000 * action.position()));
            if (action.result() == Result.SUCCESS && action.kind.isRecall()) {
                ((android.widget.TextView) prompt).setText(action.kind == Kind.KEY ? "이 열쇠야." : "소담이 발자국이야.");
            }
            if (action.result() == Result.FAILURE) {
                ((android.widget.TextView) prompt).setText(switch (action.kind) {
                    case KEY -> "깨진 손잡이만 떠오른다.";
                    case TRAIL -> "발자국이 빗물에 지워졌다.";
                    case MANIFEST -> "장부가 닫혔다.";
                    case LEDGER -> "불이 장부에 옮겨붙었다.";
                    case ESCAPE -> "손을 뿌리치지 못했다.";
                    default -> "끼익…!";
                });
            }
        }
        forge.showMotion(action, displayPosition(), now, finishing ? now - resultAt : -1);
        if (action.kind.isWatch() || action.kind == Kind.ROW || action.kind.isLever()) {
            if (action.kind.isWatch()) {
                if (!wasWarning && action.warning() && action.holding()) {
                    performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK);
                }
                wasWarning = action.warning();
            }
            row.invalidate();
            for (int i = 0; i < row.getChildCount(); i++) row.getChildAt(i).invalidate();
        }
        prompt.invalidate();
        if (finishing) {
            // Render the complete reaction sequence before the story advances.
            for (int i = 0; i < row.getChildCount(); i++) row.getChildAt(i).invalidate();
            long duration = action.kind == Kind.TRACK ? 850 : action.kind.isTiming() ? 720 : 560;
            if (now - resultAt >= duration) {
                finishing = false;
                finish.run();
            } else scheduleFrame();
        } else if (action.running()) {
            scheduleFrame();
        }
    }

    private final class Control extends Button {
        private final Print print;
        private int finger = -1;
        private long pressedAt = -1000;
        private long touchAt = -1;

        private final int side;

        Control(Context context, Print print) {
            this(context, print, 0);
        }

        Control(Context context, Print print, int side) {
            super(context);
            this.print = print;
            this.side = side;
            setBackground(null);
            setStateListAnimator(null);
            setPadding(0, 0, 0, 0);
            setContentDescription(switch (action.kind) {
                case PULL -> "당기기";
                case PUSH, CART -> "밀기";
                case DISTRACT -> "부르기";
                case STRIKE -> "망치질";
                case CROSS -> "이동하기";
                case ROW -> side < 0 ? "왼쪽 노" : "오른쪽 노";
                case UNTIE -> "등을 보일 때 길게 눌러 밧줄 풀기";
                case LEVERS, SORE_LEVERS -> side < 0 ? "왼쪽 손잡이" : "오른쪽 손잡이";
                case LEAVES, LIGHTS, DIVE, FILING, KNOT, TRAIL, KEY, MANIFEST, SEARCH, STAMP, LEDGER, SHUTTER, ESCAPE -> throw new IllegalStateException("Use the illustration");
                case SUPPORT -> "부축하기, 길게 누르기";
                case TRACK -> switch (print) {
                    case INTACT -> "온전한 왼발 자국";
                    case TORN_HEEL -> "뒤꿈치 왼쪽이 비어 있는 왼발 자국";
                    case TORN_RIGHT -> "뒤꿈치 오른쪽이 비어 있는 오른발 자국";
                };
            });
            setOnClickListener(v -> {
                if (!active) return;
                long now = touchAt >= 0 ? touchAt : SystemClock.elapsedRealtime();
                pressedAt = SystemClock.elapsedRealtime();
                switch (action.kind) {
                    case ROW -> {
                        if (action.row(side, now)) performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY);
                        else pressedAt = -1000;
                    }
                    case LEVERS, SORE_LEVERS -> {
                        float start = displayPosition();
                        if (action.lever(side, now)) {
                            pullStart = start;
                            lastPull = SystemClock.elapsedRealtime();
                            if (action.result() == Result.ACTIVE) {
                                performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY);
                            }
                            for (int i = 0; i < row.getChildCount(); i++) row.getChildAt(i).invalidate();
                        } else pressedAt = -1000;
                    }
                    case PULL, PUSH, CART -> {
                        float start = displayPosition();
                        if (action.pull(now)) {
                            pullStart = start;
                            lastPull = SystemClock.elapsedRealtime();
                            if (action.result() == Result.ACTIVE) performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY);
                        } else pressedAt = -1000;
                    }
                    case STRIKE, DISTRACT -> {
                        judgedTimingPosition = shownTimingPosition;
                        action.strikeAt(judgedTimingPosition);
                    }
                    case CROSS -> action.cross(forge.displayedGaze());
                    // Keyboard and accessibility clicks toggle the hold.
                    case SUPPORT, UNTIE -> action.holdInView(!action.holding(), now, forge.displayedGaze());
                    case TRACK -> action.inspect(print);
                }
                invalidate();
                refresh();
            });
        }

        @Override public boolean onTouchEvent(MotionEvent event) {
            if (!active) return true;
            if (action.kind == Kind.TRACK) return super.onTouchEvent(event);
            int type = event.getActionMasked();
            if (type == MotionEvent.ACTION_DOWN) {
                finger = event.getPointerId(0);
                setPressed(true);
                if (action.kind.isHold()) {
                    action.holdInView(true, InputTiming.elapsed(event.getEventTime()), forge.displayedGaze());
                    refresh();
                } else {
                    touchAt = InputTiming.elapsed(event.getEventTime());
                    performClick();
                    touchAt = -1;
                }
            } else if (finger >= 0) {
                int index = event.findPointerIndex(finger);
                boolean left = index < 0 || !pointInside(event.getX(index), event.getY(index));
                if (left || type == MotionEvent.ACTION_CANCEL || type == MotionEvent.ACTION_UP
                        || (type == MotionEvent.ACTION_POINTER_UP && index == event.getActionIndex())) {
                    finger = -1;
                    setPressed(false);
                    if (action.kind.isHold()) {
                        action.hold(false, InputTiming.elapsed(event.getEventTime()));
                        refresh();
                    }
                }
            }
            return true;
        }

        private boolean pointInside(float x, float y) {
            return x >= 0 && y >= 0 && x < getWidth() && y < getHeight();
        }

        @Override protected void onDraw(Canvas canvas) {
            if (print != null) {
                art.print(canvas, getWidth(), getHeight(), print, isPressed(), action);
                return;
            }
            long age = SystemClock.elapsedRealtime() - pressedAt;
            boolean down = action.kind.isHold() ? action.holding() : age < 125;
            if (side == 0) art.button(canvas, getWidth(), getHeight(), action, down);
            else if (action.kind == Kind.ROW) art.oar(canvas, getWidth(), getHeight(), side, action, down);
            else art.lever(canvas, getWidth(), getHeight(), side, action, down);
            if (down && active && !action.kind.isHold()) postInvalidateOnAnimation();
        }
    }
}
