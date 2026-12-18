package com.powerfulhimchan.sword;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.MotionEvent;

/** Match input to the visible object, independent of letterboxing and screen density. */
final class SceneDrag {
    private final SceneAction action;
    private final Bitmap object;
    private final Runnable refresh;
    private final boolean book;
    private final RectF target = new RectF();
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private float startY, travel;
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

    void cancel() {
        finger = -1;
        action.releaseDrag();
    }

    void touch(MotionEvent event) {
        if (action.result() != SceneAction.Result.ACTIVE || travel == 0) return;
        int type = event.getActionMasked();
        if (type == MotionEvent.ACTION_DOWN) {
            if (!target.contains(event.getX(), event.getY())) return;
            finger = event.getPointerId(0);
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
            long time = event.getEventTime();
            action.drag((event.getY(index) - startY) / travel, time - lastMove, SystemClock.elapsedRealtime());
            lastMove = time;
            if (type != MotionEvent.ACTION_MOVE) cancel();
        }
        refresh.run();
    }
}
