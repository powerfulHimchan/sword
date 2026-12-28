package com.powerfulhimchan.sword;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/** Keep full paintings inside the viewport. Touch and rendering share the same square. */
final class InspectionView extends View {
    interface Answer { void accept(int pick); }
    private final RectF frame = new RectF();
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private final Typeface ink, bold;
    private final int slop;
    private final Shader paper = new LinearGradient(0, 0, 1000, 1000,
            new int[]{0xffbb8851, 0xfff3deb1, 0xfff0d2a2, 0xffbb8653}, null, Shader.TileMode.CLAMP);
    private Bitmap painting;
    private Answer callback;
    private DoNotAnswer.Task task = DoNotAnswer.Task.NONE;
    private float startX, startY;
    private int finger = -1;

    InspectionView(Context context, Typeface ink, Typeface bold) {
        super(context);
        this.ink = ink;
        this.bold = bold;
        slop = ViewConfiguration.get(context).getScaledTouchSlop();
        setBackgroundColor(0xff15121a);
    }

    void bind(DoNotAnswer.Task type, Bitmap bitmap, Answer onPick) {
        task = type;
        painting = bitmap;
        callback = onPick;
        finger = -1;
        setContentDescription(switch (type) {
            case FLOOR -> "양쪽 문짝을 자물쇠로 잠근 문. 오른쪽 상자 옆, 바닥에는 둥근 긁힘이 있다.";
            case GUARDS -> "경비대원 세 명. 양쪽은 검은 팔 보호대를 차고 가운데는 손목에 흰 천을 감고 있다.";
            case DOCUMENT -> "동문 경비대 인계 기록. 검 열두 자루, 경비대 복장 여섯 벌, 출입용 나무패 여섯 개. 교대 이후 인계할 것.";
            default -> "";
        });
        invalidate();
    }

    @Override protected void onSizeChanged(int w, int h, int oldW, int oldH) {
        float side = Math.min(w, h);
        frame.set((w-side)/2, (h-side)/2, (w+side)/2, (h+side)/2);
    }

    @Override protected void onDraw(Canvas c) {
        if (frame.isEmpty()) return;
        if (painting != null) {
            c.drawBitmap(painting, null, frame, paint);
        } else if (task == DoNotAnswer.Task.DOCUMENT) {
            c.save();
            c.translate(frame.left, frame.top);
            c.scale(frame.width()/1000, frame.height()/1000);
            paint.setShader(paper);
            c.drawRoundRect(26, 40, 974, 960, 14, 14, paint);
            paint.setShader(null);
            paint.setColor(0xff482b1b);
            paint.setTypeface(bold);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTextSize(69);
            c.drawText("동문 경비대 인계 기록", 500, 202, paint);
            paint.setStrokeWidth(4);
            c.drawLine(95, 265, 905, 265, paint);
            paint.setTypeface(ink);
            paint.setTextSize(58);
            row(c, "검", "열두 자루", 392);
            row(c, "경비대 복장", "여섯 벌", 530);
            row(c, "출입용 나무패", "여섯 개", 668);
            c.drawLine(95, 745, 905, 745, paint);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setColor(0xff873121);
            c.drawText("교대 이후 인계할 것", 500, 864, paint);
            c.restore();
        }
    }

    private void row(Canvas canvas, String item, String amount, int y) {
        paint.setTextAlign(Paint.Align.LEFT);
        canvas.drawText(item, 105, y, paint);
        paint.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText(amount, 895, y, paint);
    }

    @Override public boolean onTouchEvent(MotionEvent e) {
        if (painting == null || callback == null) return false;
        float x = e.getX(), y = e.getY();
        switch (e.getActionMasked()) {
            case MotionEvent.ACTION_DOWN -> {
                if (!frame.contains(x, y)) return false;
                startX = x;
                startY = y;
                finger = e.getPointerId(0);
            }
            case MotionEvent.ACTION_CANCEL, MotionEvent.ACTION_POINTER_DOWN -> finger = -1;
            case MotionEvent.ACTION_MOVE, MotionEvent.ACTION_UP -> {
                if (finger != e.getPointerId(0) || Math.hypot(x - startX, y - startY) > slop) finger = -1;
                if (e.getActionMasked() == MotionEvent.ACTION_UP && finger >= 0) {
                    finger = -1;
                    int pick = DoNotAnswer.hit(task, (x-frame.left)/frame.width(), (y-frame.top)/frame.height());
                    if (pick >= 0) {
                        performClick();
                        callback.accept(pick);
                    }
                }
            }
        }
        return true;
    }

    @Override public boolean performClick() {
        super.performClick();
        return true;
    }
}
