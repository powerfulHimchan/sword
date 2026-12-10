package com.powerfulhimchan.sword;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.LruCache;
import android.view.View;

import java.io.IOException;
import java.io.InputStream;

import static com.powerfulhimchan.sword.OpeningStory.Expression;
import static com.powerfulhimchan.sword.OpeningStory.Speaker;

final class PortraitView extends View {
    private final LruCache<Speaker, Bitmap> sheets = new LruCache<>(3);
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private final Rect cell = new Rect();
    private final RectF frame = new RectF();
    private final Path mask = new Path();
    private Bitmap portrait;

    PortraitView(Context context) {
        super(context);
        setId(R.id.speaker_portrait);
    }

    void show(Speaker speaker, Expression expression) {
        if (speaker == Speaker.NARRATOR) {
            setVisibility(GONE);
            setContentDescription(null);
            return;
        }

        portrait = sheet(speaker);
        int side = portrait.getWidth() / 3;
        int left = expression.ordinal() % 3 * side;
        int top = expression.ordinal() / 3 * side;
        cell.set(left, top, left + side, top + side);
        setContentDescription(speaker.name + " · " + expression.label);
        setVisibility(VISIBLE);
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float size = Math.min(getWidth(), getHeight());
        if (portrait == null || size < 2) {
            return;
        }
        float radius = size * .085f;
        frame.set(0, 0, size, size);
        mask.rewind();
        mask.addRoundRect(frame, radius, radius, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(mask);
        paint.setColor(0xffffffff);
        canvas.drawBitmap(portrait, cell, frame, paint);
        canvas.restore();

        frame.inset(1, 1);
        paint.setColor(0xff9d795f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2);
        canvas.drawRoundRect(frame, radius, radius, paint);
        paint.setStyle(Paint.Style.FILL);
    }

    private Bitmap sheet(Speaker speaker) {
        Bitmap bitmap = sheets.get(speaker);
        if (bitmap == null) {
            try (InputStream source = getContext().getAssets().open("portraits/" + speaker.portraitSheet)) {
                bitmap = BitmapFactory.decodeStream(source);
                if (bitmap == null || bitmap.getWidth() * 2 != bitmap.getHeight() * 3) {
                    throw new IOException("Invalid portrait grid: " + speaker.portraitSheet);
                }
                sheets.put(speaker, bitmap);
            } catch (IOException exception) {
                throw new IllegalStateException("Could not load portrait: " + speaker.portraitSheet, exception);
            }
        }
        return bitmap;
    }
}
