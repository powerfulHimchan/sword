package com.powerfulhimchan.sword;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;

/** Full-screen chapter break. Text is drawn separately from the artwork. */
final class ChapterCard extends View {
    private final Paint ink = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private final RectF scene = new RectF();
    private static final String HINT = "화면을 터치하여 계속";
    private Bitmap background;
    private ColorFilter tone;
    private String number;
    private String title;
    private LinearGradient veil;

    ChapterCard(Context context, Typeface font) {
        super(context);
        ink.setTypeface(font);
        ink.setTextAlign(Paint.Align.CENTER);
        setBackgroundColor(0xff090810);
        setFocusable(true);
    }

    void show(OpeningStory.Beat beat, Bitmap image, ColorFilter tone) {
        String nextNumber = switch (beat) {
            case CHAPTER_ONE -> "제1장";
            case ROAD_TITLE -> "제3장 A";
            case MASK_TITLE, SEEN_TITLE -> "제3장 B";
            default -> "제2장";
        };
        show(nextNumber, beat.dialogue, image, tone);
    }

    void show(String number, String title, Bitmap image, ColorFilter tone) {
        this.number = number;
        this.title = title;
        background = image;
        this.tone = tone;
        setContentDescription(number + " · " + title + ". " + HINT);
        setVisibility(VISIBLE);
        setAlpha(0);
        animate().alpha(1).setStartDelay(250).setDuration(550).start();
        invalidate();
    }

    void hide() {
        animate().cancel();
        setVisibility(GONE);
        background = null;
        tone = null;
    }

    @Override protected void onSizeChanged(int w, int h, int oldW, int oldH) {
        float edge = Math.max(w, h * .78f);
        scene.set((w - edge) / 2, (h - edge) / 2, (w + edge) / 2, (h + edge) / 2);
        veil = new LinearGradient(0, scene.top, 0, scene.bottom,
                new int[]{0xff090810, 0x4d090810, 0xba090810, 0xcc090810, 0x73090810, 0xff090810},
                new float[]{0, .21f, .43f, .60f, .78f, 1}, Shader.TileMode.CLAMP);
    }

    @Override protected void onDraw(Canvas c) {
        if (background == null) return;
        float x = getWidth() / 2f, y = getHeight() / 2f;
        float unit = Math.min(getWidth() / 360f, getHeight() / 540f);
        ink.setColorFilter(tone);
        c.drawBitmap(background, null, scene, ink);
        ink.setColorFilter(null);
        ink.setShader(veil);
        c.drawRect(scene, ink);
        ink.setShader(null);
        ink.setShadowLayer(5 * unit, 0, unit, 0xff000000);
        ink.setColor(0xffffcc86);
        ink.setTextSize(17 * unit);
        ink.setLetterSpacing(.17f);
        c.drawText(number, x, y - 26 * unit, ink);
        ink.setStrokeWidth(unit);
        for (int side : new int[]{-1, 1}) {
            c.drawLine(x + side * 49 * unit, y - 32 * unit,
                    x + side * 93 * unit, y - 32 * unit, ink);
        }
        ink.setLetterSpacing(.025f);
        ink.setTextSize(31 * unit);
        float maxWidth = getWidth() * .90f;
        if (ink.measureText(title) > maxWidth) ink.setTextSize(31 * unit * maxWidth / ink.measureText(title));
        ink.setColor(0xffffdda1);
        c.drawText(title, x, y + 25 * unit, ink);
        ink.setTextSize(14 * unit);
        ink.setColor(0xfff6ebdf);
        c.drawText(HINT, x, getHeight() * .87f, ink);
        ink.clearShadowLayer();
    }
}
