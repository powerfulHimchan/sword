package com.powerfulhimchan.sword;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/** One complete still, with transparent touch regions laid out in the same square. */
final class SearchView extends ViewGroup {
    interface Pick { void accept(int index); }
    private final Rect frame = new Rect();
    private final Paint paint = new Paint(Paint.FILTER_BITMAP_FLAG);
    private Bitmap art;
    private float[][] regions;
    private static final float[][] WALL = {
            {.09f,.12f,.32f,.58f}, {.24f,.66f,.61f,.98f}, {.63f,.50f,.98f,.83f}
    };
    private static final float[][] LANE = {
            {0,.18f,.46f,.99f}, {.54f,.18f,1,.99f}
    };

    SearchView(Context context) {
        super(context);
        setBackgroundColor(0xff15121a);
        setWillNotDraw(false);
        setClickable(true);
    }

    void bind(Erased game, Bitmap image, Pick listener) {
        removeAllViews();
        art = image;
        boolean escape = game.task() == Erased.Task.ESCAPE;
        regions = escape ? LANE : WALL;
        String[] descriptions = escape ? new String[]{"왼쪽 나무 상자", "오른쪽 돌담"}
                : new String[]{"벽에 걸린 끊어진 줄", "넘어진 의자", "바닥에 긁힌 자국이 있는 돌"};
        for (int i = 0; i < descriptions.length; i++) {
            int index = i;
            View target = new View(getContext());
            String light = !escape ? "" : game.darkSide() == i ? ", 그늘" : ", 등불이 비침";
            target.setContentDescription(descriptions[i] + light);
            target.setFocusable(true);
            target.setOnClickListener(v -> {
                if (v.getParent() == this && game.playing()) listener.accept(index);
            });
            addView(target, new LayoutParams(1, 1));
        }
        requestLayout();
        invalidate();
    }

    @Override protected void onMeasure(int w, int h) {
        super.onMeasure(w, h);
        int size = Math.min(getMeasuredWidth(), getMeasuredHeight());
        int left = (getMeasuredWidth() - size) / 2, top = (getMeasuredHeight() - size) / 2;
        frame.set(left, top, left + size, top + size);
        for (int i = 0; i < getChildCount(); i++) {
            float[] r = regions[i];
            getChildAt(i).measure(MeasureSpec.makeMeasureSpec(Math.round(size * (r[2] - r[0])), MeasureSpec.EXACTLY),
                    MeasureSpec.makeMeasureSpec(Math.round(size * (r[3] - r[1])), MeasureSpec.EXACTLY));
        }
    }

    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) {
        for (int i = 0; i < getChildCount(); i++) {
            View child = getChildAt(i);
            int x = frame.left + Math.round(frame.width() * regions[i][0]);
            int y = frame.top + Math.round(frame.height() * regions[i][1]);
            child.layout(x, y, x + child.getMeasuredWidth(), y + child.getMeasuredHeight());
        }
    }

    @Override protected void onDraw(Canvas canvas) {
        if (art != null) canvas.drawBitmap(art, null, frame, paint);
    }
}
