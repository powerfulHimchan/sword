package com.powerfulhimchan.sword;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.SystemClock;
import android.view.HapticFeedbackConstants;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import static com.powerfulhimchan.sword.SceneAction.Kind;
import static com.powerfulhimchan.sword.SceneAction.Print;

/** Replaces only the controls in the fixed story footer during a playable beat. */
final class ActionPanel extends LinearLayout {
    interface Listener {
        void finished(boolean success);
    }

    private static final int GOLD = 0xffefb778;
    private final SceneAction action;
    private final Listener listener;
    private final Typeface font;
    private final Runnable frame = this::update;
    private Button primary;
    private View gauge;
    private boolean active;
    private int lastLabel = -1;

    ActionPanel(Context context, SceneAction action, Typeface font, Listener listener) {
        super(context);
        this.action = action;
        this.font = font;
        this.listener = listener;
        setOrientation(VERTICAL);
        LinearLayout row = new LinearLayout(context);
        if (action.kind == Kind.TRACK) {
            for (Print print : Print.values()) {
                Button item = new PrintButton(context, print);
                item.setOnClickListener(v -> {
                    if (!active) return;
                    action.inspect(print);
                    refresh();
                });
                addControl(row, item, 1);
            }
        } else {
            gauge = new Gauge(context);
            addView(gauge, new LayoutParams(-1, dp(32)));
            primary = new Button(context);
            addControl(row, primary, 2.4f);
            primary.setOnClickListener(v -> {
                if (!active) return;
                switch (action.kind) {
                    case PULL -> {
                        action.pull(SystemClock.elapsedRealtime());
                        v.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY);
                    }
                    case STRIKE -> action.strike();
                    // Switch access and keyboard users can toggle the hold.
                    case SUPPORT -> action.hold(!action.running(), SystemClock.elapsedRealtime());
                    default -> { }
                }
                refresh();
            });
            if (action.kind == Kind.SUPPORT) {
                primary.setOnTouchListener(this::holdTouch);
            }
        }
        Button help = new Button(context);
        help.setText(action.kind == Kind.SUPPORT ? "쉬어 가기" : "도움받기");
        addControl(row, help, 1);
        help.setTextColor(GOLD);
        help.setTextSize(13);
        help.setOnClickListener(v -> {
            if (!active) return;
            action.assist();
            refresh();
        });
        addView(row, new LayoutParams(-1, -2));
        showProgress();
    }

    private boolean holdTouch(View view, MotionEvent event) {
        if (!active) return true;
        boolean down;
        switch (event.getActionMasked()) {
            case MotionEvent.ACTION_DOWN -> down = true;
            case MotionEvent.ACTION_CANCEL, MotionEvent.ACTION_UP -> down = false;
            case MotionEvent.ACTION_MOVE -> {
                if (event.getX() >= 0 && event.getX() < view.getWidth()
                        && event.getY() >= 0 && event.getY() < view.getHeight()) return true;
                down = false;
            }
            default -> { return true; }
        }
        view.setPressed(down);
        action.hold(down, SystemClock.elapsedRealtime());
        refresh();
        return true;
    }

    private void addControl(LinearLayout row, Button button, float weight) {
        button.setTypeface(font);
        button.setTextSize(15);
        button.setTextColor(0xfff6ebdf);
        button.setPadding(dp(3), dp(4), dp(3), dp(4));
        button.setMinHeight(dp(action.kind == Kind.TRACK ? 76 : 56));
        GradientDrawable face = new GradientDrawable();
        face.setColor(0xff342632);
        face.setCornerRadius(dp(6));
        face.setStroke(dp(1), 0xff8e6950);
        button.setBackground(new RippleDrawable(ColorStateList.valueOf(0x55efb778), face, null));
        LayoutParams params = new LayoutParams(0, -2, weight);
        if (row.getChildCount() > 0) params.leftMargin = dp(5);
        row.addView(button, params);
    }

    void resumeAction() {
        active = true;
        update();
    }

    void pauseAction() {
        active = false;
        removeCallbacks(frame);
        if (primary != null) primary.setPressed(false);
        action.pause(SystemClock.elapsedRealtime());
    }

    private void update() {
        if (!active) return;
        action.tick(SystemClock.elapsedRealtime());
        refresh();
    }

    private void refresh() {
        removeCallbacks(frame);
        if (action.result() != SceneAction.Result.ACTIVE) {
            active = false;
            boolean success = action.result() == SceneAction.Result.SUCCESS;
            if (success) performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY);
            listener.finished(success);
            return;
        }
        showProgress();
        if (action.running()) postOnAnimation(frame);
    }

    private void showProgress() {
        if (gauge == null) return;
        gauge.invalidate();
        switch (action.kind) {
            case PULL -> {
                int seconds = (SceneAction.PULL_MS - action.elapsed() + 999) / 1000;
                int key = 10 * action.taps() + seconds;
                if (key != lastLabel) {
                    primary.setText("당기기  " + action.taps() + " / " + SceneAction.TAPS + "    " + seconds + "초");
                    lastLabel = key;
                }
            }
            case STRIKE -> {
                if (lastLabel < 0) primary.setText("망치질");
                lastLabel = 0;
            }
            case SUPPORT -> {
                int percent = (int) (action.position() * 100);
                if (percent != lastLabel) primary.setText("부축하기   " + percent + "%");
                lastLabel = percent;
            }
            default -> { }
        }
    }

    private int dp(int value) {
        return Math.round(getResources().getDisplayMetrics().density * value);
    }

    private final class Gauge extends View {
        private final Paint ink = new Paint(Paint.ANTI_ALIAS_FLAG);

        Gauge(Context context) { super(context); }

        @Override protected void onDraw(Canvas canvas) {
            float margin = dp(6), w = getWidth() - 2 * margin;
            float y = getHeight() / 2f;
            float x = margin + w * action.position();
            ink.setColor(0xff59414a);
            canvas.drawRect(margin, y - dp(4), margin + w, y + dp(4), ink);
            ink.setColor(GOLD);
            if (action.kind == Kind.STRIKE) {
                canvas.drawRect(margin + w * SceneAction.LEFT, y - dp(8),
                        margin + w * SceneAction.RIGHT, y + dp(8), ink);
                ink.setColor(0xff160f17);
                canvas.drawRect(x - dp(4), y - dp(13), x + dp(4), y + dp(13), ink);
                ink.setColor(0xfffff6da);
                canvas.drawRect(x - dp(2), y - dp(12), x + dp(2), y + dp(12), ink);
            } else {
                if (action.kind == Kind.PULL && action.position() < .35f) ink.setColor(0xffff7864);
                canvas.drawRect(margin, y - dp(4), x, y + dp(4), ink);
            }
        }
    }

    private static final class PrintButton extends Button {
        private final Path sole = new Path();
        private final Paint ink = new Paint(Paint.ANTI_ALIAS_FLAG);

        PrintButton(Context context, Print print) {
            super(context);
            setContentDescription(switch (print) {
                case INTACT -> "온전한 발자국";
                case TORN_HEEL -> "뒤꿈치 오른쪽이 삼각형으로 파인 발자국";
                case TORN_TOE -> "앞쪽이 파인 발자국";
            });
            ink.setColor(GOLD);
            sole.moveTo(5, 32);
            sole.cubicTo(-2, 16, 1, 1, 13, 1);
            if (print == Print.TORN_TOE) {
                sole.lineTo(13, 11);
                sole.lineTo(23, 7);
                sole.quadTo(28, 15, 23, 32);
            } else {
                sole.cubicTo(26, 1, 29, 16, 23, 32);
            }
            sole.close();
            sole.moveTo(5, 36);
            sole.lineTo(23, 36);
            if (print == Print.TORN_HEEL) {
                sole.lineTo(23, 42);
                sole.lineTo(12, 53);
            } else {
                sole.lineTo(23, 50);
                sole.quadTo(22, 53, 18, 53);
            }
            sole.lineTo(10, 53);
            sole.quadTo(5, 53, 5, 49);
            sole.close();
        }

        @Override protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float scale = Math.min(getWidth() / 38f, getHeight() / 68f);
            canvas.save();
            canvas.translate(getWidth() / 2f, getHeight() / 2f);
            canvas.scale(scale, scale);
            canvas.translate(-14, -27);
            canvas.drawPath(sole, ink);
            canvas.restore();
        }
    }
}
