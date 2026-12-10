package com.powerfulhimchan.sword;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

import java.io.IOException;
import java.io.InputStream;
import java.util.Random;

import static com.powerfulhimchan.sword.OpeningStory.Beat;
import static com.powerfulhimchan.sword.OpeningStory.Repair;

final class ForgeView extends View {
    private static final int WIDTH = 240;
    private static final int HEIGHT = 320;
    private static final int FLOOR = 271;
    private static final int BENCH = 220;
    private static final int DOOR_X = 185;
    private static final int DOOR_RIGHT = 229;
    private static final int DOOR_TOP = 134;
    private static final int DOOR_BOTTOM = 264;
    private static final int DARK = 0xff100e14;

    private final Bitmap forge;
    private final Bitmap lane;
    private final Bitmap minu;
    private final Bitmap captain;
    private final Bitmap master;
    private final Bitmap tabletop;
    private final Paint paint = new Paint();
    private final Rect source = new Rect();
    private final RectF destination = new RectF();
    private final RectF stage = new RectF(0, 0, WIDTH, HEIGHT);
    private final Path shape = new Path();

    private Beat beat = Beat.ARRIVAL;
    private Repair repair = Repair.NONE;
    private boolean playing;
    private long showAt;
    private long initialElapsed;

    ForgeView(Context context) {
        super(context);
        forge = read("forge.webp");
        lane = read("lane.webp");
        minu = read("minu.png");
        captain = read("hyeongseo.png");
        master = read("manbok.png");
        tabletop = buildTabletop();
        setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_YES);
    }

    void show(Beat beat, Repair repair, long elapsed, boolean playing) {
        this.beat = beat;
        this.repair = repair;
        this.playing = playing;
        showAt = SystemClock.uptimeMillis();
        initialElapsed = elapsed;
        invalidate();
    }

    void pause() {
        initialElapsed += SystemClock.uptimeMillis() - showAt;
        playing = false;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        canvas.drawColor(DARK);
        float scale = Math.min(getWidth() / (float) WIDTH, getHeight() / (float) HEIGHT);
        long now = SystemClock.uptimeMillis();
        long elapsed = initialElapsed + (playing ? now - showAt : 0);
        long ambience = playing ? now : showAt + initialElapsed;

        canvas.save();
        canvas.translate((getWidth() - WIDTH * scale) / 2, (getHeight() - HEIGHT * scale) / 2);
        canvas.scale(scale, scale);
        canvas.clipRect(stage);
        switch (beat) {
            case LANE -> drawLane(canvas, ambience);
            case CHOICE, REPAIRING -> drawCloseup(canvas, elapsed);
            case ZOOM, RETURN_TO_WIDE -> {
                drawForge(canvas, elapsed, ambience);
                float blend = smooth(fraction(elapsed, beat.durationMs));
                if (beat == Beat.RETURN_TO_WIDE) {
                    blend = 1f - blend;
                }
                canvas.saveLayerAlpha(0, 0, WIDTH, HEIGHT, Math.round(255 * blend));
                drawCloseup(canvas, beat == Beat.RETURN_TO_WIDE ? 2450 : 0);
                canvas.restore();
            }
            default -> drawForge(canvas, elapsed, ambience);
        }
        canvas.restore();
        if (playing) {
            postInvalidateDelayed(33);
        }
    }

    private void drawForge(Canvas canvas, long elapsed, long ambience) {
        paint.setColor(0xffffffff);
        canvas.drawBitmap(forge, null, stage, paint);

        float dawn = beat == Beat.DAWN ? smooth(fraction(elapsed, 1100))
                : (beat.isBeforeDawn() ? 0 : 1);
        box(canvas, 0, 0, WIDTH, HEIGHT, ((int) (23 * dawn) << 24) | 0x7ca3d2);
        drawWeather(canvas, ambience, DOOR_X + 2, DOOR_TOP, DOOR_RIGHT, DOOR_BOTTOM, 27);
        drawFire(canvas, ambience, dawn);
        drawDoor(canvas, doorOpen(elapsed));

        if (beat.isBeforeDawn()) {
            drawNightPeople(canvas, elapsed);
        } else {
            drawDawnPeople(canvas, elapsed);
        }
        if (beat == Beat.DAWN) {
            int fade = Math.round(170 * (1f - Math.abs(2 * fraction(elapsed, 1650) - 1f)));
            box(canvas, 0, 0, WIDTH, HEIGHT, fade << 24);
        }
    }

    private void drawNightPeople(Canvas canvas, long elapsed) {
        actor(canvas, minu, 66, FLOOR, 75, true, false, elapsed);
        if (beat == Beat.ARRIVAL && elapsed < 380) {
            return;
        }
        boolean leaving = beat == Beat.CAPTAIN_LEAVES;
        boolean walkingIn = beat == Beat.ARRIVAL && elapsed < 1370;
        boolean walking = walkingIn || leaving;
        float captainX = 154;
        int captainFeet = FLOOR;
        if (beat == Beat.ARRIVAL) {
            float walk = smooth(fraction(elapsed - 380, 940));
            captainX = lerp(208, 154, walk);
            captainFeet = Math.round(lerp(263, FLOOR, walk));
        } else if (leaving) {
            float walk = smooth(fraction(elapsed, 1250));
            captainX = lerp(154, 210, walk);
            captainFeet = Math.round(lerp(FLOOR, 264, walk));
        }
        if (!leaving || elapsed < 1250) {
            actor(canvas, captain, captainX, captainFeet, 81, leaving, walking, elapsed);
        }
        if (beat == Beat.ARRIVAL && elapsed < 1660) {
            float settingDown = smooth(fraction(elapsed - 1380, 280));
            if (!walkingIn && elapsed >= 1370) {
                drawHand(canvas, lerp(captainX - 9, 149, settingDown),
                        lerp(207, 215, settingDown), 0.40f, 0xff262736, false, 0);
            }
            drawSword(canvas, lerp(captainX - 55, 86, settingDown),
                    lerp(captainFeet - 58, BENCH - 8, settingDown), lerp(0.52f, 0.43f, settingDown),
                    Repair.NONE, 0);
        } else {
            drawSword(canvas, 86, BENCH - 8, 0.43f, Repair.NONE,
                    beat == Beat.ARRIVAL ? vibration(elapsed - 1660) : 0);
        }
    }

    private void drawDawnPeople(Canvas canvas, long elapsed) {
        float minuX = beat == Beat.MINU_LEAVES
                ? lerp(91, 213, smooth(fraction(elapsed - 160, 1600))) : 91;
        boolean walking = beat == Beat.MINU_LEAVES && elapsed > 160 && elapsed < 1780;
        boolean finished = beat == Beat.MINU_LEAVES && elapsed > 1800;
        if (!finished) {
            actor(canvas, minu, minuX, FLOOR, 75, true, walking, elapsed);
        }
        float manbokX = beat == Beat.TEST_SWORD ? lerp(38, 53, smooth(fraction(elapsed - 430, 500))) : 53;
        if (beat != Beat.DAWN && (beat != Beat.TEST_SWORD || elapsed >= 430)) {
            actor(canvas, master, manbokX, FLOOR, 80, true,
                    beat == Beat.TEST_SWORD && elapsed < 930, elapsed);
        }
        switch (beat) {
            case TEST_SWORD -> {
                float wipe = smooth(fraction(elapsed, 720));
                drawBlade(canvas, 98, BENCH - 9, 0.49f, repair);
                box(canvas, 110 + 27 * wipe, BENCH - 8, 119 + 27 * wipe,
                        BENCH - 2, 0xffb8a187);
                drawHand(canvas, 110 + 27 * wipe, BENCH - 13, 0.29f, 0xffc6ac86, false, 0);
                drawScabbard(canvas, 107, BENCH - 3, 0.47f, repair, 0);
            }
            case TEST_FIT -> {
                float lift = (float) Math.sin(Math.PI * fraction(elapsed - 160, 1270));
                drawSword(canvas, 104 - 4 * lift, BENCH - 9 - 11 * lift, 0.48f,
                        Repair.NONE, vibration(elapsed - 1060));
                drawHand(canvas, 147 - 4 * lift, BENCH - 9 - 11 * lift,
                        0.31f, 0xffc6ac86, true, lift);
            }
            case MINU_LEAVES -> {
                if (!finished) {
                    drawCarriedSword(canvas, minuX, FLOOR - 58, repair, walking, elapsed);
                }
            }
            default -> drawSword(canvas, 100, BENCH - 9, 0.52f, repair, 0);
        }
    }

    private float doorOpen(long elapsed) {
        return switch (beat) {
            case ARRIVAL -> smooth(fraction(elapsed, 420));
            case CAPTAIN_LEAVES -> 1 - smooth(fraction(elapsed - 1250, 200));
            case MINU_LEAVES -> smooth(fraction(elapsed - 1110, 420));
            case REQUEST, SURPRISE, PROMISE -> 1;
            default -> 0;
        };
    }

    private void drawDoor(Canvas canvas, float open) {
        float width = Math.round((DOOR_RIGHT - DOOR_X) * (1f - 0.91f * open));
        float right = DOOR_X + width;
        box(canvas, DOOR_X, DOOR_TOP, right, DOOR_BOTTOM, 0xff23191b);
        for (int i = 0; i < 4; i++) {
            float left = DOOR_X + i * width / 4;
            box(canvas, left + 1, DOOR_TOP + 2, left + width / 4f - 1,
                    DOOR_BOTTOM - 2, i % 2 == 0 ? 0xff49302a : 0xff382423);
            box(canvas, left + 2, DOOR_TOP + 3, left + 3, DOOR_TOP + 90, 0xff563730);
        }
        box(canvas, DOOR_X, DOOR_TOP + 17, right, DOOR_TOP + 21, 0xff684638);
        box(canvas, DOOR_X, DOOR_BOTTOM - 30, right, DOOR_BOTTOM - 26, 0xff634437);
        box(canvas, right - 5, DOOR_TOP + 66, right - 2, DOOR_TOP + 70, 0xffb28e65);
    }

    private void drawWeather(Canvas canvas, long time, int left, int top, int right, int bottom,
                             int count) {
        for (int i = 0; i < count; i++) {
            int x = left + i * 23 % (right - left);
            int y = top + (int) ((i * 47L + time / (7 + i % 4)) % (bottom - top));
            box(canvas, x, y, x + 1, Math.min(bottom, y + 3 + i % 5), 0x424b92c7);
        }
    }

    private void drawFire(Canvas canvas, long time, float dawn) {
        for (int i = 0; i < 7; i++) {
            int height = (int) ((5 + Math.sin(time / 130.0 + i * 2.1) * 4) * (1f - dawn * .65f));
            int x = 20 + i * 4;
            box(canvas, x, 211 - height, x + 3, 212, 0x91f56923);
            box(canvas, x + 1, 211 - height / 2, x + 2, 213, 0xadcaa05a);
        }
        for (int i = 0; i < 5; i++) {
            int rise = (int) ((time / 28 + i * 13) % 33);
            int x = 21 + (i * 11 + rise / 4) % 34;
            box(canvas, x, 213 - rise, x + 1, 214 - rise,
                    (Math.round((1f - rise / 34f) * (135 - dawn * 72)) << 24) | 0xff9c49);
        }
    }

    private void actor(Canvas canvas, Bitmap sprite, float x, int feet, int height,
                       boolean facesRight, boolean walking, long elapsed) {
        float width = height * sprite.getWidth() / (float) sprite.getHeight();
        canvas.save();
        canvas.translate(Math.round(x), feet);
        paint.setColor(0x55080308);
        canvas.drawOval(-width * .47f, -2, width * .48f, 3, paint);
        if (!facesRight) {
            canvas.scale(-1, 1);
        }
        if (!walking) {
            spritePart(canvas, sprite, 0, 0, sprite.getWidth(), sprite.getHeight(),
                    -width / 2, -height, width / 2, 0);
        } else {
            float stride = (float) Math.sin(elapsed / 73.0);
            float bob = -Math.abs(stride) * 2f;
            int shoeLine = (int) (sprite.getHeight() * 0.87f);
            int middle = sprite.getWidth() / 2;
            float shoesTop = -height * .135f;
            spritePart(canvas, sprite, 0, shoeLine, middle + 2, sprite.getHeight(),
                    -width / 2 - stride * 4, shoesTop - Math.max(stride, 0) * 3,
                    1 - stride * 4, -Math.max(stride, 0) * 3);
            spritePart(canvas, sprite, middle - 2, shoeLine, sprite.getWidth(), sprite.getHeight(),
                    -1 + stride * 4, shoesTop + Math.min(stride, 0) * 3,
                    width / 2 + stride * 4, Math.min(stride, 0) * 3);
            spritePart(canvas, sprite, 0, 0, sprite.getWidth(), shoeLine,
                    -width / 2, -height + bob, width / 2, shoesTop + bob + 1);
        }
        canvas.restore();
    }

    private void drawLane(Canvas canvas, long ambience) {
        paint.setColor(0xffffffff);
        canvas.drawBitmap(lane, null, stage, paint);
        drawWeather(canvas, ambience, 85, 0, WIDTH, 191, 22);
        actor(canvas, minu, 89, 294, 61, true, false, 0);
        drawCarriedSword(canvas, 89, 248, repair, false, 0);
    }

    private void drawCloseup(Canvas canvas, long elapsed) {
        paint.setColor(0xffffffff);
        canvas.drawBitmap(forge, null, stage, paint);
        box(canvas, 0, 0, WIDTH, HEIGHT, 0x99301514);
        paint.setColor(0xffffffff);
        canvas.drawBitmap(tabletop, null, stage, paint);
        float cast = vibration(elapsed - 1900);
        boolean tying = beat == Beat.REPAIRING;
        boolean tied = repair != Repair.NONE && (tying ? elapsed >= 1375 : beat == Beat.RETURN_TO_WIDE);
        float check = tying ? (float) Math.sin(Math.PI * fraction(elapsed - 1720, 570)) : 0;
        canvas.save();
        canvas.rotate(-13 + check * 6, 124, 126);
        drawSword(canvas, 17, 111 - check * 14, 1.83f,
                tied ? repair : Repair.NONE, repair == Repair.GRIP ? cast : 0);
        float tension = tying ? fraction(elapsed - 350, 950) : 0;
        if (!tied) {
            float bandX = tying ? lerp(80, repair == Repair.GRIP ? 190 : 164, smooth(tension)) : 80;
            float bandY = tying ? lerp(195, 127, smooth(tension)) : 195;
            drawLeather(canvas, bandX, bandY, 1 - tension * .55f);
        }
        if (tying) {
            float handsIn = smooth(fraction(elapsed, 400)) * (1 - smooth(fraction(elapsed - 2220, 230)));
            float target = repair == Repair.GRIP ? 185 : 157;
            float leftX = lerp(115, target - 36, handsIn);
            float rightX = lerp(229, target + 14, handsIn);
            float leftY = lerp(324, 161 - check * 14, handsIn);
            float rightY = lerp(336, 144 - check * 14, handsIn);
            drawHand(canvas, leftX, leftY, 1.05f, 0xffc6ac86, false, check);
            drawHand(canvas, rightX, rightY, 1.0f, 0xffc6ac86, true,
                    check + (float) Math.sin(tension * 12) * (tied ? 0 : .67f));
        }
        canvas.restore();
    }

    private Bitmap buildTabletop() {
        Bitmap texture = Bitmap.createBitmap(WIDTH, HEIGHT, Bitmap.Config.ARGB_8888);
        Canvas tile = new Canvas(texture);
        Random random = new Random(45);
        for (int row = 0; row < 6; row++) {
            int top = 68 + row * 43;
            int base = 0xff4f2e26 + row * 0x00020101;
            box(tile, 0, top, WIDTH, top + 42, base);
            box(tile, 0, top, WIDTH, top + 2, 0xff2e1c1b);
            box(tile, 0, top + 2, WIDTH, top + 3, 0xff885834);
            for (int i = 0; i < 67; i++) {
                int x = random.nextInt(WIDTH), y = top + 3 + random.nextInt(38);
                int color = i % 2 == 0 ? 0x426a3525 : 0x416f4b32;
                box(tile, x, y, x + 4 + random.nextInt(29), y + 1 + i % 2, color);
            }
        }
        return texture;
    }

    private void drawCarriedSword(Canvas canvas, float x, float y, Repair repair, boolean walking,
                                  long elapsed) {
        canvas.save();
        canvas.translate(x - 16, y + 30);
        canvas.rotate(-64 + (walking ? (float) Math.sin(elapsed / 73.0) * 4 : 0));
        drawSword(canvas, 0, -3, 0.56f, repair, 0);
        canvas.restore();
    }

    private void drawSword(Canvas canvas, float x, float y, float scale, Repair repair, float shake) {
        canvas.save();
        canvas.translate(Math.round(x), Math.round(y));
        canvas.scale(scale, scale);
        drawScabbard(canvas, 0, 0, 1, repair, shake);
        grip(canvas, repair, 0);
        canvas.restore();
    }

    private void drawBlade(Canvas canvas, float x, float y, float scale, Repair repair) {
        canvas.save();
        canvas.translate(x, y);
        canvas.scale(scale, scale);
        polygon(canvas, 0xff272630, 2, 10, 13, 3, 88, 3, 88, 17, 13, 17);
        polygon(canvas, 0xff879daf, 5, 10, 14, 5, 85, 5, 85, 15, 14, 15);
        polygon(canvas, 0xffd9e1e0, 6, 11, 16, 11, 84, 11, 84, 14, 14, 14);
        grip(canvas, repair, 0);
        canvas.restore();
    }

    private void drawScabbard(Canvas canvas, float x, float y, float scale, Repair repair, float shake) {
        canvas.save();
        canvas.translate(x, y);
        canvas.scale(scale, scale);
        polygon(canvas, 0x7f20151a, 0, 14, 10, 8, 87, 10, 101, 20, 22, 22);
        polygon(canvas, 0xff171720, 0, 9, 7, 3, 10, 2, 83, 1, 92, 4, 92, 16, 80, 19, 8, 18, 0, 15);
        polygon(canvas, 0xff393749, 4, 9, 11, 4, 86, 4, 87, 11, 12, 13);
        box(canvas, 12, 5, 77, 7, 0xff60526a);
        box(canvas, 13, 14, 80, 16, 0xff222332);
        box(canvas, 6, 6, 11, 14, 0xff6f6265);
        box(canvas, 11, 4, 13, 16, 0xff908187);
        box(canvas, 59, 8, 67, 11, 0xff876246);
        canvas.save();
        canvas.translate(0, shake);
        box(canvas, 78, 1, 87, 19, 0xff58474c);
        box(canvas, 78, 2, 86, 6, 0xffd2b18d);
        box(canvas, 78, 6, 80, 15, 0xffad9082);
        box(canvas, 83, 6, 86, 16, 0xff8e7674);
        box(canvas, 79, 16, 86, 18, 0xff70595a);
        if (repair == Repair.SCABBARD) {
            wrapping(canvas, 77, 88, 0, 19);
        }
        canvas.restore();
        canvas.restore();
    }

    private void grip(Canvas canvas, Repair repair, float y) {
        box(canvas, 87, 0 + y, 92, 19 + y, 0xff76615b);
        box(canvas, 87, 1 + y, 91, 6 + y, 0xffe0bb8c);
        polygon(canvas, 0xff1c1921, 91, 4 + y, 112, 3 + y, 116, 5 + y, 116, 13 + y,
                113, 15 + y, 91, 14 + y);
        for (int i = 0; i < 4; i++) {
            int x = 94 + i * 4;
            box(canvas, x, 5 + y, x + 2, 13 + y, 0xff645761);
            box(canvas, x + 2, 8 + y, x + 4, 10 + y, 0xff392e3c);
        }
        box(canvas, 113, 4 + y, 116, 14 + y, 0xffa38873);
        if (repair == Repair.GRIP) {
            wrapping(canvas, 92, 112, 3 + y, 15 + y);
        }
    }

    private void wrapping(Canvas canvas, int left, int right, float top, float bottom) {
        box(canvas, left, top, right, bottom, 0xffa77247);
        box(canvas, left, top + 1, right, top + 4, 0xffe5b17b);
        for (int x = left; x < right; x += 4) {
            box(canvas, x, top + 3, x + 1, bottom - 1, 0xff805138);
        }
        box(canvas, right - 4, bottom - 4, right + 1, bottom + 1, 0xffe1a56a);
        box(canvas, right - 2, bottom, right, bottom + 4, 0xffbd8555);
    }

    private void drawLeather(Canvas canvas, float x, float y, float scale) {
        canvas.save();
        canvas.translate(x, y);
        canvas.scale(scale, scale);
        polygon(canvas, 0xff3b211d, -4, 14, 16, 2, 67, 4, 70, 13, 64, 19, 7, 23);
        polygon(canvas, 0xffb77950, 0, 13, 17, 1, 67, 3, 68, 11, 63, 16, 7, 20);
        polygon(canvas, 0xffdc9e6a, 4, 12, 17, 3, 66, 4, 66, 7, 18, 7, 6, 15);
        for (int i = 10; i < 66; i += 6) {
            box(canvas, i, 14 - i / 20, i + 2, 15 - i / 20, 0xffe1aa77);
        }
        canvas.restore();
    }

    private void drawHand(Canvas canvas, float x, float y, float scale, int sleeve, boolean reverse,
                          float curl) {
        canvas.save();
        canvas.translate(x, y);
        canvas.scale(reverse ? -scale : scale, scale);
        canvas.rotate(curl * -12);
        polygon(canvas, 0xff432d2c, -12, 20, 1, 15, 12, 20, 17, 67, -23, 70);
        polygon(canvas, sleeve, -10, 23, 9, 21, 13, 67, -20, 68);
        box(canvas, -12, 27, 10, 33, 0xff8e725d);
        polygon(canvas, 0xff422b2b, -11, 21, -17, 15, -19, 7, -15, 3, -10, 9,
                -8, -8, -1, -13, 5, -11, 12, -8, 15, 1, 11, 16, 7, 23);
        polygon(canvas, 0xffad7258, -10, 19, -15, 13, -16, 7, -14, 6, -9, 11, -5, -8,
                0, -10, 7, -8, 12, -4, 12, 3, 9, 16, 6, 21);
        polygon(canvas, 0xffe4aa80, -6, 11, -3, -6, 0, -9, 3, -8, 5, 0, 8, -5, 10, -3,
                10, 5, 5, 14, -1, 16);
        box(canvas, 0, 1, 3, 8, 0xffc28b68);
        canvas.restore();
    }

    private void spritePart(Canvas canvas, Bitmap bitmap, int l, int t, int r, int b,
                            float left, float top, float right, float bottom) {
        paint.setColor(0xffffffff);
        source.set(l, t, r, b);
        destination.set(left, top, right, bottom);
        canvas.drawBitmap(bitmap, source, destination, paint);
    }

    private Bitmap read(String name) {
        try (InputStream stream = getContext().getAssets().open(name)) {
            return BitmapFactory.decodeStream(stream);
        } catch (IOException exception) {
            throw new IllegalStateException("Missing scene artwork: " + name, exception);
        }
    }

    private void box(Canvas canvas, float left, float top, float right, float bottom, int color) {
        paint.setColor(color);
        canvas.drawRect(left, top, right, bottom, paint);
    }

    private void polygon(Canvas canvas, int color, float... points) {
        shape.rewind();
        shape.moveTo(points[0], points[1]);
        for (int i = 2; i < points.length; i += 2) {
            shape.lineTo(points[i], points[i + 1]);
        }
        shape.close();
        paint.setColor(color);
        canvas.drawPath(shape, paint);
    }

    private static float fraction(long elapsed, long duration) {
        return Math.max(0f, Math.min(1f, (float) elapsed / duration));
    }

    private static float smooth(float t) {
        return t * t * (3f - 2f * t);
    }

    private static float lerp(float from, float to, float t) {
        return from + (to - from) * t;
    }

    private static float vibration(long since) {
        if (since < 0 || since > 230) {
            return 0;
        }
        return (float) Math.sin(since / 18.0) * 3 * (1f - since / 230f);
    }
}
