package com.powerfulhimchan.sword;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;

/** Coordinates are fractions of the uncropped square paper illustration. */
final class StampScene {
    private static final RectF PAPER = new RectF(.175f, .056f, .82f, .675f);
    // The original order's red impression and signature, in its 480 x 480 artwork.
    private static final Rect SEAL = new Rect(335, 298, 393, 356);
    private static final Rect SIGNATURE = new Rect(90, 269, 411, 384);
    private final Bitmap stamp;
    private final Bitmap order;
    private final Runnable finish;
    private final RectF target = new RectF();
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private float centerX, centerY, side;
    private float x = .5f, y = .83f;
    private int pointer = -1;
    private boolean stamped;

    StampScene(Bitmap stamp, Bitmap order, Runnable finish) {
        this.stamp = stamp;
        this.order = order;
        this.finish = finish;
    }

    void cancel() {
        if (stamped) return;
        pointer = -1;
        x = .5f;
        y = .83f;
    }

    boolean touch(MotionEvent event) {
        if (side == 0 || stamped) return false;
        int type = event.getActionMasked();
        if (type == MotionEvent.ACTION_DOWN) {
            float dx = (event.getX() - centerX) / side;
            float dy = (event.getY() - centerY) / side - .33f;
            if (Math.abs(dx) <= .105f && Math.abs(dy) <= .15f) pointer = event.getPointerId(0);
            return false;
        }
        if (pointer < 0) return false;
        int index = event.findPointerIndex(pointer);
        if (type == MotionEvent.ACTION_CANCEL || index < 0) {
            cancel();
            return false;
        }
        if (type != MotionEvent.ACTION_MOVE && type != MotionEvent.ACTION_UP
                && !(type == MotionEvent.ACTION_POINTER_UP && index == event.getActionIndex())) return false;
        x = .5f + (event.getX(index) - centerX) / side;
        y = .5f + (event.getY(index) - centerY) / side;
        if (type == MotionEvent.ACTION_UP
                || (type == MotionEvent.ACTION_POINTER_UP && index == event.getActionIndex())) {
            pointer = -1;
            if (PAPER.contains(x, y)) return true;
            cancel();
        }
        return false;
    }

    void press() {
        if (stamped) return;
        if (!PAPER.contains(x, y)) {
            x = .5f;
            y = .36f;
        }
        x = Math.max(PAPER.left + .08f, Math.min(PAPER.right - .08f, x));
        y = Math.max(PAPER.top + .08f, Math.min(PAPER.bottom - .08f, y));
        stamped = true;
        finish.run();
    }

    void draw(Canvas canvas, float cx, float cy, float size) {
        centerX = cx;
        centerY = cy;
        side = size;
        if (stamped) {
            target.set(x - .075f, y - .075f, x + .075f, y + .075f);
            canvas.drawBitmap(order, SEAL, target, paint);
        } else {
            if (pointer != -1) {
                // Show the exact drop area and the clamped impression under the finger.
                boolean valid = PAPER.contains(x, y);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(.006f);
                paint.setColor(valid ? 0xff327461 : 0xff9b512d);
                canvas.drawRoundRect(PAPER, .018f, .018f, paint);
                if (valid) {
                    float sx = Math.max(PAPER.left + .08f, Math.min(PAPER.right - .08f, x));
                    float sy = Math.max(PAPER.top + .08f, Math.min(PAPER.bottom - .08f, y));
                    canvas.drawCircle(sx, sy, .079f, paint);
                }
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(0xffffffff);
            }
            float halfHeight = .135f;
            float halfWidth = halfHeight * stamp.getWidth() / stamp.getHeight();
            target.set(x - halfWidth, y - halfHeight, x + halfWidth, y + halfHeight);
            paint.setAlpha(pointer == -1 ? 255 : 185);
            canvas.drawBitmap(stamp, null, target, paint);
            paint.setAlpha(255);
        }
    }

    static void compare(Canvas canvas, Bitmap order) {
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
        canvas.drawBitmap(order, SEAL, new RectF(.383f, .235f, .617f, .469f), paint);
        paint.setColor(0xff53311e);
        canvas.drawRect(.175f, .705f, .825f, .945f, paint);
        canvas.drawBitmap(order, SIGNATURE, new RectF(.18f, .71f, .82f, .94f), paint);
    }
}
