package com.powerfulhimchan.sword;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;

/** Match input to the visible object, independent of letterboxing and screen density. */
final class SceneDrag {
    private final SceneAction action;
    private final Bitmap object;
    private final Runnable refresh;
    private final boolean book;
    private final RectF target = new RectF();
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private float startX, startY, travel, swipe;
    private int finger = -1;
    private long lastMove;

    SceneDrag(SceneAction action, Bitmap object, Runnable refresh) {
        this.action = action;
        this.object = object;
        this.refresh = refresh;
        book = action.kind == SceneAction.Kind.LEDGER;
    }

    void draw(Canvas canvas, RectF frame) {
        float w = frame.width(), h = frame.height();
        if (action.kind == SceneAction.Kind.ESCAPE) {
            travel = w * .14f;
            target.set(frame);
            float x = frame.centerX(), y = frame.top + .79f * h;
            float d = .038f * w;
            paint.setColor(0xe31b1621);
            canvas.drawRoundRect(x - 4 * d, y - 1.4f * d, x + 4 * d, y + 1.4f * d, d, d, paint);
            paint.setStrokeWidth(.009f * w);
            paint.setStrokeCap(Paint.Cap.ROUND);
            // Track the finger up to the actual threshold. The dot returns to
            // center after a counted swipe, ready for the opposite direction.
            paint.setColor(0xffa6e7d1);
            canvas.drawCircle(x + swipe * 2.8f * d, y + .92f * d, d * .22f, paint);
            for (int sign = -1; sign <= 1; sign += 2) {
                paint.setColor(sign * action.strokes() > 0 ? 0xff67564c : 0xffffdda4);
                float tip = x + sign * 3 * d;
                canvas.drawLine(x + sign * .55f * d, y, tip, y, paint);
                canvas.drawLine(tip - sign * .8f * d, y - .7f * d, tip, y, paint);
                canvas.drawLine(tip - sign * .8f * d, y + .7f * d, tip, y, paint);
            }
            return;
        }
        travel = h * (book ? .28f : -.35f);
        if (book) {
            float half = .345f * w;
            float height = half * object.getHeight() / object.getWidth();
            float center = frame.top + h * .45f;
            target.set(frame.centerX() - half, center - height, frame.centerX() + half, center + height);
        } else {
            target.set(frame.left, frame.top, frame.right, frame.top + .89f * h);
        }
        target.offset(0, travel * action.dragPosition());
        canvas.save();
        canvas.clipRect(frame);
        canvas.drawBitmap(object, null, target, paint);
        if (!book && finger >= 0) {
            float heat = action.noiseLevel();
            float left = frame.left + w * .22f, top = frame.top + h * .09f;
            float length = w * .56f, r = w * .014f;
            paint.setColor(0xe31b1621);
            canvas.drawRoundRect(left-r, top-r, left+length+r, top+3*r, r, r, paint);
            paint.setColor(heat > .65f ? 0xffff7866 : 0xff8edeb4);
            canvas.drawRoundRect(left, top, left + length * heat, top+2*r, r, r, paint);
            paint.setColor(0xffffffff);
        }
        if (finger == -1 && action.result() == SceneAction.Result.ACTIVE) {
            float x = frame.centerX(), y = frame.top + (book ? .57f : .70f) * h;
            float d = book ? .035f * w : -.035f * w;
            paint.setColor(0xcf18141e);
            canvas.drawCircle(x, y, .068f * w, paint);
            paint.setColor(0xffffdda4);
            paint.setStrokeWidth(.009f * w);
            paint.setStrokeCap(Paint.Cap.ROUND);
            canvas.drawLine(x, y - d, x, y + d, paint);
            canvas.drawLine(x - d, y, x, y + d, paint);
            canvas.drawLine(x + d, y, x, y + d, paint);
            paint.setColor(0xffffffff);
        }
        canvas.restore();
    }

    private void sample(float x, float y, long time) {
        long now = InputTiming.elapsed(time);
        if (action.kind == SceneAction.Kind.ESCAPE) moveAcross(x, now);
        else action.drag((y - startY) / travel, Math.max(0, time - lastMove), now);
        lastMove = Math.max(lastMove, time);
    }

    private void moveAcross(float x, long now) {
        float shift = x - startX;
        // Track the furthest point so reversals count without lifting the finger.
        if (Math.abs(shift) >= travel) {
            action.swipe(shift > 0 ? 1 : -1, now);
            startX = x;
        } else if (action.strokes() * shift > 0) {
            startX = x;
        }
        swipe = (x - startX) / travel;
    }

    void cancel() {
        finger = -1;
        swipe = 0;
        action.releaseDrag();
    }

    void touch(MotionEvent event) {
        if (action.result() != SceneAction.Result.ACTIVE || travel == 0) return;
        int type = event.getActionMasked();
        if (type == MotionEvent.ACTION_DOWN) {
            // Allow a small finger-sized margin around thin painted handles.
            float pad = Math.abs(travel) * .10f;
            if (event.getX() < target.left-pad || event.getX() > target.right+pad
                    || event.getY() < target.top-pad || event.getY() > target.bottom+pad) return;
            finger = event.getPointerId(0);
            startX = event.getX();
            startY = event.getY();
            lastMove = event.getEventTime();
            return;
        }
        if (finger == -1) return;
        int index = event.findPointerIndex(finger);
        if (index < 0 || type == MotionEvent.ACTION_CANCEL) {
            cancel();
        } else if (type == MotionEvent.ACTION_MOVE || type == MotionEvent.ACTION_UP
                || (type == MotionEvent.ACTION_POINTER_UP && index == event.getActionIndex())) {
            // Preserve every sampled movement, including reversals delivered
            // in a MotionEvent batch. Judge the motion rather than frame count.
            for (int i = 0; i < event.getHistorySize() && action.result() == SceneAction.Result.ACTIVE; i++) {
                sample(event.getHistoricalX(index, i), event.getHistoricalY(index, i),
                        event.getHistoricalEventTime(i));
            }
            if (action.result() == SceneAction.Result.ACTIVE)
                sample(event.getX(index), event.getY(index), event.getEventTime());
            if (type != MotionEvent.ACTION_MOVE) cancel();
        }
        refresh.run();
    }
}
