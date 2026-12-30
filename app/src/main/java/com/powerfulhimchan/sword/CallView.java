package com.powerfulhimchan.sword;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import static com.powerfulhimchan.sword.RollCall.Aim;

/** Full scene for throwing, three independent framed paintings for observation. */
final class CallView extends FrameLayout {
    private final RectF square = new RectF();
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private final Aim aim = new Aim();
    private SearchView.Pick listener;
    private Bitmap stairs;
    private int finger = -1;
    private float downX, downY;

    CallView(Context context) {
        super(context);
        setBackgroundColor(0xff15121a);
        setWillNotDraw(false);
        setClickable(true);
    }

    void bind(RollCall game, ForgeView forge, SearchView.Pick answer) {
        cancelDrag();
        removeAllViews();
        listener = answer;
        boolean throwing = game.task() == RollCall.Task.THROW;
        stairs = throwing ? forge.currentIllustration() : null;
        setFocusable(throwing);
        setImportantForAccessibility(throwing ? IMPORTANT_FOR_ACCESSIBILITY_YES : IMPORTANT_FOR_ACCESSIBILITY_NO);
        setContentDescription(throwing ? "나무통을 겨냥해 돌 던지기" : null);
        if (!throwing) {
            String[] description = {"가운데 빨간 보따리가 놓인 배", "뒤쪽 기둥에 빨간 천이 묶인 배", "붉은 옷을 입은 여자가 탄 배"};
            for (int i = 0; i < 3; i++) {
                int slot = i, boat = game.boat(slot);
                ImageView row = new ImageView(getContext());
                row.setScaleType(ImageView.ScaleType.CENTER_CROP);
                row.setImageBitmap(forge.boatArt(boat));
                row.setContentDescription(description[boat - 1]);
                row.setFocusable(true);
                row.setOnClickListener(v -> {
                    if (v.getParent() == this && game.playing()) answer.accept(slot);
                });
                addView(row, new LayoutParams(1, 1));
            }
        }
        requestLayout();
        invalidate();
    }

    @Override protected void onMeasure(int w, int h) {
        super.onMeasure(w, h);
        int width = getMeasuredWidth(), height = getMeasuredHeight();
        int size = Math.min(width, height);
        int left = (width - size) / 2, top = (height - size) / 2;
        square.set(left, top, left + size, top + size);
        // Preserve full hulls and the small stern post even on short screens.
        int rh = Math.max(1, Math.min(width, height / 3) - 4);
        int rw = Math.min(width, rh * 4 / 3);
        for (int i = 0; i < getChildCount(); i++) {
            getChildAt(i).measure(MeasureSpec.makeMeasureSpec(rw, MeasureSpec.EXACTLY),
                    MeasureSpec.makeMeasureSpec(rh, MeasureSpec.EXACTLY));
        }
    }

    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) {
        for (int i = 0; i < getChildCount(); i++) {
            View row = getChildAt(i);
            int width = row.getMeasuredWidth(), height = row.getMeasuredHeight();
            int x = (getWidth() - width) / 2, y = (getHeight() - height) / 2 + (i - 1) * (height + 4);
            row.layout(x, y, x + width, y + height);
        }
    }

    @Override protected void onDraw(Canvas c) {
        if (stairs == null) return;
        c.drawBitmap(stairs, null, square, paint);
        int save = c.save();
        c.clipRect(square);
        c.translate(square.left, square.top);
        c.scale(square.width(), square.height());
        paint.setColor(0xaa161527);
        c.drawCircle(Aim.X, Aim.Y, .069f, paint);
        paint.setColor(0xffffdb98);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(.005f);
        c.drawCircle(Aim.X, Aim.Y, .067f, paint);
        paint.setStyle(Paint.Style.FILL);
        if (finger < 0) c.drawCircle(Aim.X, Aim.Y, .021f, paint);
        else if (aim.ready()) {
            for (int i = 1; i <= 16; i++) {
                float t = i / 16f;
                c.drawCircle(aim.x(t), aim.y(t), i == 16 ? .017f : .007f, paint);
            }
        }
        c.restoreToCount(save);
    }

    void cancelDrag() {
        finger = -1;
        invalidate();
    }

    @Override public boolean performClick() {
        super.performClick();
        if (stairs != null && listener != null) listener.accept(1);
        return true;
    }

    @Override public boolean onTouchEvent(MotionEvent event) {
        if (stairs == null || square.isEmpty()) return true;
        int action = event.getActionMasked();
        if (action == MotionEvent.ACTION_DOWN) {
            downX = event.getX();
            downY = event.getY();
            float dx = (downX - square.left) / square.width() - Aim.X;
            float dy = (downY - square.top) / square.height() - Aim.Y;
            if (Math.hypot(dx, dy) <= .105) {
                finger = event.getPointerId(0);
                aim.pull(0, 0);
                invalidate();
            }
        } else if (action == MotionEvent.ACTION_CANCEL || action == MotionEvent.ACTION_POINTER_DOWN) {
            cancelDrag();
        } else if (finger >= 0) {
            int index = event.findPointerIndex(finger);
            if (index < 0) { cancelDrag(); return true; }
            aim.pull((event.getX(index) - downX) / square.width(), (event.getY(index) - downY) / square.height());
            invalidate();
            if (action == MotionEvent.ACTION_UP) {
                cancelDrag();
                if (aim.ready()) listener.accept(aim.hitsBarrel() ? 1 : 0);
            }
        }
        return true;
    }
}
