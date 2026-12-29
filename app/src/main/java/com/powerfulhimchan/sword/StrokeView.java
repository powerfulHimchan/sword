package com.powerfulhimchan.sword;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

final class StrokeView extends View {
    interface Progress { void add(int amount); }
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private final RectF frame = new RectF();
    private final int slop;
    private Bitmap art;
    private Returned game;
    private Progress progress;
    private boolean filing;
    private float x, y, remainder;
    private int direction, finger = -1;

    StrokeView(Context context, Typeface face) {
        super(context);
        paint.setTypeface(face);
        paint.setTextAlign(Paint.Align.CENTER);
        slop = ViewConfiguration.get(context).getScaledTouchSlop();
        setClickable(true);
        setBackgroundColor(0xff15121a);
    }

    void bind(Returned scene, Bitmap illustration, Progress onChange) {
        game = scene;
        art = illustration;
        progress = onChange;
        filing = game.trial() == Returned.Trial.FILE;
        direction = 0;
        remainder = 0;
        cancelStroke();
        refresh();
    }

    void cancelStroke() { finger = -1; }

    private void refresh() {
        setContentDescription((filing ? "줄질 깊이, 목표 60에서 80, 두 번 탭하면 10 증가. "
                : "손 뿌리치기, 두 번 탭하면 25 증가. ") + game.depth() + "%");
        invalidate();
    }

    @Override protected void onDraw(Canvas canvas) {
        if (game == null) return;
        float size = Math.min(getWidth(), getHeight() / 1.18f);
        float left = (getWidth() - size) / 2, top = (getHeight() - size * 1.18f) / 2;
        frame.set(left, top, left + size, top + size);
        if (art != null) canvas.drawBitmap(art, null, frame, paint);
        canvas.translate(left, top + size);
        canvas.scale(size / 1000, size / 1000);
        paint.setTextSize(44);
        paint.setColor(0xffffdda7);
        String hint = filing ? "줄질 깊이  " : direction == 0 ? "좌우로 밀기  " : direction > 0 ? "← 왼쪽으로  " : "오른쪽으로 →  ";
        canvas.drawText(hint + game.depth() + "%", 500, 65, paint);
        paint.setColor(0xff514756);
        canvas.drawRoundRect(40, 96, 960, 142, 12, 12, paint);
        if (filing) {
            paint.setColor(0xff58ba85);
            canvas.drawRect(40 + Returned.LOW * 9.2f, 96, 40 + Returned.HIGH * 9.2f, 142, paint);
        }
        paint.setColor(filing && game.depth() > Returned.HIGH ? 0xffef886a : 0xffffdda7);
        float at = 40 + game.depth() * 9.2f;
        if (!filing) canvas.drawRoundRect(40, 96, at, 142, 12, 12, paint);
        canvas.drawRoundRect(at - 8, 84, at + 8, 154, 6, 6, paint);
    }

    @Override public boolean performClick() {
        super.performClick();
        if (game == null || !game.playing()) return false;
        progress.add(filing ? 10 : 25);
        refresh();
        return true;
    }

    @Override public boolean onTouchEvent(MotionEvent e) {
        if (game == null || !game.playing() || frame.isEmpty()) return false;
        switch (e.getActionMasked()) {
            case MotionEvent.ACTION_DOWN -> {
                x = e.getX();
                y = e.getY();
                finger = e.getPointerId(0);
            }
            case MotionEvent.ACTION_MOVE -> {
                if (finger != e.getPointerId(0) || e.getPointerCount() != 1) break;
                float dx = e.getX() - x, dy = e.getY() - y;
                if (Math.abs(dx) < slop && Math.abs(dy) < slop) break;
                int sign = dx > 0 ? 1 : -1;
                if (Math.abs(dx) > Math.abs(dy)) {
                    float distance = Math.abs(dx) / frame.width();
                    if (filing) {
                        remainder += distance * 32;
                        progress.add((int) remainder);
                        remainder %= 1;
                    } else if (sign != direction) {
                        if (distance < .22f) break;
                        direction = sign;
                        progress.add(25);
                    }
                    refresh();
                }
                x = e.getX();
                y = e.getY();
            }
            default -> cancelStroke();
        }
        return true;
    }
}
