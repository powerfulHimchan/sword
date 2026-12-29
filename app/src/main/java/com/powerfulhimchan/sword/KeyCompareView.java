package com.powerfulhimchan.sword;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.HapticFeedbackConstants;
import android.view.MotionEvent;
import android.view.View;

/** One coordinate space for drawing and hit testing, including on short screens. */
final class KeyCompareView extends View {
    private static final float[] ROW = {190, 445, 700};
    private static final int[] LAST = {80, 126, 102};
    private final Paint pen = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final float[] offset = new float[3];
    private BorrowedName scene;
    interface Input { void accept(int tooth); }
    private Input changed;
    private int finger = -1, row = -1;
    private float start, before;
    private boolean dragged;

    KeyCompareView(Context context, Typeface typeface) {
        super(context);
        pen.setTypeface(typeface);
        pen.setTextAlign(Paint.Align.CENTER);
        setFocusable(true);
        setClickable(true);
        setBackgroundColor(0xff1b1418);
    }

    void bind(BorrowedName game, Input onChange) {
        scene = game;
        changed = onChange;
        finger = row = -1;
        offset[0] = (game.aligned() & 1) == 0 ? -138 : 0;
        offset[2] = (game.aligned() & 4) == 0 ? 138 : 0;
        refresh();
    }

    void cancelDrag() {
        if (row >= 0) offset[row] = before;
        finger = row = -1;
        invalidate();
    }

    private void refresh() {
        setContentDescription(scene.ready() ? "높이가 서로 다른 톱니를 누르세요. 손잡이에서 가까운 순서입니다."
                : "가운데 손잡이와 어긋난 열쇠를 좌우로 밀어 맞추세요. 두 번 탭하면 한 줄을 맞춥니다.");
        invalidate();
    }

    private float scale() { return Math.min(getWidth(), getHeight()) / 1000f; }
    private void color(int argb) {
        pen.setStyle(Paint.Style.FILL);
        pen.setShader(null);
        pen.setColor(argb);
    }
    private void text(Canvas c, String value, float x, float y, int size, int tint) {
        color(tint);
        pen.setTextSize(size);
        c.drawText(value, x, y, pen);
    }
    private void metal(float y) {
        pen.setShader(new LinearGradient(0, y - 28, 0, y + 110,
                new int[]{0xffa2673e, 0xffffe1a1, 0xffb87542, 0xfff3cb81}, null, Shader.TileMode.CLAMP));
    }
    private void drawKey(Canvas c, int r) {
        float y = ROW[r];
        boolean locked = offset[r] == 0 && r != row;
        c.save();
        c.translate(offset[r], 0);
        color(0xff180e10);
        c.drawRoundRect(247, y - 30, 815, y + 38, 12, 12, pen);
        metal(y);
        c.drawRoundRect(250, y - 25, 810, y + 25, 8, 8, pen);
        for (int i = 0; i < 3; i++) {
            float x = 520 + 125 * i, h = i == 0 ? 111 : i == 1 ? 79 : LAST[r];
            color(0xff130e13);
            c.drawRect(x - 39, y + 25, x + 39, y + h + 7, pen);
            metal(y);
            c.drawRect(x - 34, y, x + 34, y + h, pen);
            color(0xff714327);
            c.drawRect(x + 27, y + 25, x + 34, y + h, pen);
            if (scene.memorized) {
                float ref = i == 2 ? 53 : h;
                color(0xff9be8cf);
                c.drawRoundRect(x - 40, y + ref - 3, x + 40, y + ref + 3, 3, 3, pen);
            }
        }
        color(locked ? 0xffa9e1bc : 0xfff3bb73);
        c.drawCircle(250, y, 85, pen);
        color(0xff492f25);
        c.drawCircle(250, y, 73, pen);
        for (int i = 0; i < 5; i++) {
            color(0xffebb46e);
            c.drawOval(235, y - 59, 265, y - 17, pen);
            c.rotate(72, 250, y);
        }
        c.drawCircle(250, y, 11, pen);
        c.restore();
    }
    @Override protected void onDraw(Canvas c) {
        if (scene == null || scale() <= 0) return;
        float s = scale();
        c.save();
        c.translate((getWidth() - 1000*s)/2, (getHeight() - 1000*s)/2);
        c.scale(s,s);
        for (int r = 0; r < 3; r++) {
            float y = ROW[r];
            color(0xff38252a);
            c.drawRoundRect(14, y - 101, 986, y + 143, 32, 32, pen);
            color(0xff976c4e);
            pen.setStyle(Paint.Style.STROKE);
            pen.setStrokeWidth(5);
            c.drawCircle(250, y, 85, pen);
            drawKey(c, r);
        }
        text(c, scene.memorized ? "초록 선은 기억해 둔 원본의 높이" : "가운데 줄이 기준입니다", 500, 59, 40, 0xffaddac7);
        if (scene.ready()) {
            for (int i = 0; i < 3; i++) {
                int x = 520 + 125*i;
                color(0xff8e573b);
                c.drawRoundRect(x-54,867,x+54,971,24,24,pen);
                text(c, String.valueOf(i+1), x, 937, 50, 0xffffeac7);
            }
            text(c, "손잡이에서부터", 244, 932, 40, 0xfff4d3ac);
        } else text(c, "←   좌우로 밀기   →", 500, 931, 50, 0xfff4d3ac);
        c.restore();
    }

    private void snap(int r) {
        offset[r] = 0;
        scene.align(r);
        performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY);
        refresh();
        changed.accept(0);
    }

    @Override public boolean performClick() {
        super.performClick();
        if (scene != null && scene.comparing() && !scene.ready()) snap(offset[0] != 0 ? 0 : 2);
        return true;
    }

    @Override public boolean onTouchEvent(MotionEvent e) {
        if (scene == null || !scene.comparing() || scale() <= 0) return false;
        int action = e.getActionMasked();
        if (action == MotionEvent.ACTION_CANCEL) { cancelDrag(); return true; }
        if (action == MotionEvent.ACTION_DOWN) {
            finger = e.getPointerId(0);
            dragged = false;
        }
        int p = e.findPointerIndex(finger);
        if (p < 0) return true;
        float x = (e.getX(p) - getWidth()/2f)/scale()+500;
        float y = (e.getY(p) - getHeight()/2f)/scale()+500;
        if (action == MotionEvent.ACTION_DOWN) {
            start = x;
            for (int r = 0; r < 3; r++) {
                if (y >= ROW[r]-101 && y <= ROW[r]+143 && offset[r] != 0) {
                    row = r;
                    before = offset[r];
                }
            }
        }
        if (action == MotionEvent.ACTION_POINTER_UP && e.getActionIndex() != p) return true;
        boolean up = action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_POINTER_UP;
        if (Math.abs(x - start) > 36) dragged = true;
        if (row >= 0) {
            offset[row] = Math.max(-145, Math.min(145, before+x-start));
            invalidate();
            if (up) {
                int r = row;
                finger = row = -1;
                if (Math.abs(offset[r]) <= 64) snap(r);
                else offset[r] = before;
            }
        } else if (up) {
            finger = -1;
            if (scene.ready() && !dragged && x >= 458 && x < 833 && y >= 90 && y <= 980) {
                changed.accept(1 + (int)((x-458)/125));
            }
        }
        return true;
    }
}
