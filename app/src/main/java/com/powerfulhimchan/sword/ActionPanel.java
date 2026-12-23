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
    private final Runnable frame = this::update;
    private final Runnable finish;
    private boolean active;
    private int secondsShown = -1;
    private long lastPull = -1000;
    private float pullStart;

    ActionPanel(Context context, ForgeView forge, SceneAction action, String title,
                Typeface font, Runnable finish) {
        super(context);
        this.action = action;
        titleText = title;
        this.forge = forge;
        this.finish = finish;
        art = new ActionArtwork(font);
        setOrientation(VERTICAL);
        boolean footprints = action.kind == Kind.TRACK;
        boolean inScene = action.kind == Kind.MANIFEST || action.kind == Kind.STAMP || action.kind == Kind.SEARCH || action.kind.isDrag();
        if (inScene) {
            android.widget.TextView instructions = new android.widget.TextView(context);
            instructions.setText(switch (action.kind) {
                case LEDGER -> title + "\n\n3초 안에 아래로 끌어당기세요.";
                case SHUTTER, SEARCH, MANIFEST -> title;
                case ESCAPE -> title;
                default -> "도장 찍기\n\n" + title;
            });
            instructions.setTextColor(0xfffff0d7);
            instructions.setTypeface(font);
            instructions.setTextSize(18);
            instructions.setGravity(android.view.Gravity.CENTER);
            if (action.kind.isDrag() || action.kind == Kind.MANIFEST) {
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
                    String label = action.kind == Kind.CART
                            ? title + "  ·  " + ((SceneAction.CART_MS - action.elapsedMs() + 999) / 1000) + "초"
                            : title;
                    art.prompt(canvas, getWidth(), getHeight(), label, action, displayPosition());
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
        } else if (action.kind.isLever()) {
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
        } else {
            row.addView(new Control(context, null), new LayoutParams(-1, -1));
        }
    }

    private int dp(int value) {
        return Math.round(getResources().getDisplayMetrics().density * value);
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
        update();
    }

    void pauseAction() {
        active = false;
        removeCallbacks(frame);
        removeCallbacks(finish);
        setPressed(false);
        forge.cancelDrag();
        action.pause(SystemClock.elapsedRealtime());
        lastPull = -1000;
    }

    private float displayPosition() {
        float position = action.position();
        if (!action.kind.isRepeatedTap() && !action.kind.isLever()) return position;
        float f = Math.min(1f, (SystemClock.elapsedRealtime() - lastPull) / 80f);
        return pullStart + (position - pullStart) * f;
    }

    private void update() {
        if (!active) return;
        action.tick(SystemClock.elapsedRealtime());
        refresh();
    }

    private void refresh() {
        removeCallbacks(frame);
        if (action.kind == Kind.ESCAPE && action.result() == Result.ACTIVE) {
            int seconds = (SceneAction.ESCAPE_MS - action.progress() + 999) / 1000;
            if (seconds != secondsShown) {
                secondsShown = seconds;
                ((android.widget.TextView) prompt).setText(titleText + "\n\n그림을 좌우로 번갈아 미세요.  " + seconds + "초");
            }
        }
        if (action.kind == Kind.MANIFEST && action.result() == Result.ACTIVE) updateManifest();
        if (meter != null) {
            meter.setProgress(Math.round(1000 * action.position()));
            if (action.result() == Result.FAILURE) {
                ((android.widget.TextView) prompt).setText(switch (action.kind) {
                    case MANIFEST -> "장부가 닫혔다.";
                    case LEDGER -> "불이 장부에 옮겨붙었다.";
                    case ESCAPE -> "손을 뿌리치지 못했다.";
                    default -> "끼익…!";
                });
            }
        }
        if (action.kind == Kind.CROSS && action.result() == Result.ACTIVE) {
            forge.showGaze(action.gaze());
        } else {
            prompt.invalidate();
        }
        if (action.result() != Result.ACTIVE) {
            active = false;
            // Keep the selection visible before moving to its own story response.
            for (int i = 0; i < row.getChildCount(); i++) row.getChildAt(i).invalidate();
            if (action.result() == Result.SUCCESS) {
                performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY);
            }
            postDelayed(finish, action.kind == Kind.TRACK ? 850 : 500);
        } else if (action.running()) {
            if (action.kind == Kind.CROSS) {
                postDelayed(frame, SceneAction.LOOK_MS - action.progress() % SceneAction.LOOK_MS);
            } else {
                postOnAnimation(frame);
            }
        }
    }

    private final class Control extends Button {
        private final Print print;
        private int finger = -1;
        private long pressedAt = -1000;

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
                case LEVERS, SORE_LEVERS -> side < 0 ? "왼쪽 손잡이" : "오른쪽 손잡이";
                case MANIFEST, SEARCH, STAMP, LEDGER, SHUTTER, ESCAPE -> throw new IllegalStateException("Use the illustration");
                case SUPPORT -> "부축하기, 길게 누르기";
                case TRACK -> switch (print) {
                    case INTACT -> "온전한 발자국";
                    case TORN_HEEL -> "뒤꿈치 오른쪽이 파인 발자국";
                    case TORN_LEFT -> "뒤꿈치 왼쪽이 파인 발자국";
                };
            });
            setOnClickListener(v -> {
                if (!active) return;
                long now = SystemClock.elapsedRealtime();
                pressedAt = now;
                switch (action.kind) {
                    case LEVERS, SORE_LEVERS -> {
                        float start = displayPosition();
                        if (action.lever(side, now)) {
                            pullStart = start;
                            lastPull = now;
                            if (action.result() == Result.ACTIVE) {
                                performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY);
                            }
                            for (int i = 0; i < row.getChildCount(); i++) row.getChildAt(i).invalidate();
                        }
                    }
                    case PULL, PUSH, CART -> {
                        pullStart = displayPosition();
                        lastPull = now;
                        action.pull(now);
                        if (action.result() == Result.ACTIVE) {
                            performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY);
                        }
                    }
                    case STRIKE, DISTRACT -> action.strike();
                    case CROSS -> action.cross(forge.displayedGaze());
                    // Keyboard and accessibility clicks toggle the hold.
                    case SUPPORT -> action.hold(!action.holding(), now);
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
                if (action.kind == Kind.SUPPORT) {
                    action.hold(true, SystemClock.elapsedRealtime());
                    refresh();
                } else {
                    performClick();
                }
            } else if (finger >= 0) {
                int index = event.findPointerIndex(finger);
                boolean left = index < 0 || !pointInside(event.getX(index), event.getY(index));
                if (left || type == MotionEvent.ACTION_CANCEL || type == MotionEvent.ACTION_UP
                        || (type == MotionEvent.ACTION_POINTER_UP && index == event.getActionIndex())) {
                    finger = -1;
                    setPressed(false);
                    if (action.kind == Kind.SUPPORT) {
                        action.hold(false, SystemClock.elapsedRealtime());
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
            boolean down = action.kind == Kind.SUPPORT ? action.holding() : age < 125;
            if (side == 0) art.button(canvas, getWidth(), getHeight(), action, down);
            else art.lever(canvas, getWidth(), getHeight(), side, action, down);
            if (down && active && action.kind != Kind.SUPPORT) postInvalidateOnAnimation();
        }
    }
}
