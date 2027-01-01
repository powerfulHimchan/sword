package com.powerfulhimchan.sword;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.graphics.Typeface;

import static com.powerfulhimchan.sword.SceneAction.Kind;
import static com.powerfulhimchan.sword.SceneAction.Print;
import static com.powerfulhimchan.sword.SceneAction.Result;

/** Vector details in the preview's 734-unit footer coordinates. */
final class ActionArtwork {
    private final Paint ink = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path path = new Path();
    private final Shader fill = gradient(14, 58, 0xffffdc87, 0xffe0a355, 0xffbb732d);
    private final Shader copper = gradient(2, 199, 0xff804128, 0xff5d3023, 0xff45221c);
    private final Shader target = gradient(14, 58, 0xffffdc82, 0xffe8af58, 0xffd09142);

    ActionArtwork(Typeface font) {
        ink.setTypeface(font);
        ink.setTextAlign(Paint.Align.CENTER);
        ink.setStrokeJoin(Paint.Join.ROUND);
        ink.setStrokeCap(Paint.Cap.ROUND);
    }

    private static Shader gradient(int y1, int y2, int a, int b, int c) {
        return new LinearGradient(0, y1, 0, y2, new int[]{a, b, c}, null, Shader.TileMode.CLAMP);
    }

    private void paint(int color, float width) {
        ink.setColor(color);
        ink.setStyle(width == 0 ? Paint.Style.FILL : Paint.Style.STROKE);
        ink.setStrokeWidth(width);
    }

    private void box(Canvas c, float x, float y, float w, float h, float r, int color, float edge) {
        paint(color, edge);
        c.drawRoundRect(x, y, x + w, y + h, r, r, ink);
    }

    private void line(Canvas c, float x, float y, float x2, float y2, int color, float width) {
        paint(color, width);
        c.drawLine(x, y, x2, y2, ink);
    }

    private void centered(Canvas c, String s, float x, float y, int color) {
        paint(color, 0);
        c.drawText(s, x, y - (ink.ascent() + ink.descent()) / 2, ink);
    }

    private void diamond(Canvas c, float x, float y, float r) {
        c.save();
        c.rotate(45, x, y);
        box(c, x-r, y-r, r*2, r*2, 0, 0xffcf975d, 0);
        c.restore();
    }

    void prompt(Canvas c, int w, int h, String title, SceneAction action, float position) {
        boolean simple = action.kind == Kind.TRACK;
        int height = simple ? 152 : 232;
        c.save();
        c.scale(w / 734f, h / (float) height);
        box(c, 1, 1, 732, height-2, 17, 0xff1c1922, 0);
        box(c, 1, 1, 732, height-2, 17, 0xff5e4a43, 2);
        ink.setTextSize(38);
        if (ink.measureText(title) > 686) ink.setTextSize(38 * 686 / ink.measureText(title));
        float offset = ink.measureText(title) / 2 + 34;
        if (offset < 290) {
            diamond(c, 367-offset, 78, 5);
            diamond(c, 367+offset, 78, 5);
            line(c, 60, 78, 352-offset, 78, 0xff684936, 2);
            line(c, 382+offset, 78, 674, 78, 0xff684936, 2);
        }
        centered(c, title, 367, 76, 0xfffff0d7);
        if (action.kind == Kind.CROSS) {
            boolean safe = action.canMove();
            String message = safe ? "등을 돌렸다  ·  지금 이동" : action.warning() ? "돌아보는 중" : "시선을 살피는 중";
            int color = safe ? 0xff9bdebc : action.warning() ? 0xffffb677 : 0xffdbc6b8;
            ink.setTextSize(35);
            centered(c, message, 367, 162, color);
            for (int i = 0; i < 5; i++) {
                float r = i == action.pose() ? 7 : 4;
                paint(i == action.pose() ? color : 0xff695450, 0);
                c.drawCircle(305 + 31*i, 203, r, ink);
            }
        } else if (!simple) {
            c.translate(40, 133);
            gauge(c, action, position);
        }
        c.restore();
    }

    private void gauge(Canvas c, SceneAction action, float value) {
        Kind kind = action.kind;
        float x = 654 * Math.max(0, Math.min(1, value));
        box(c, -8, 6, 670, 60, 15, 0xff120f16, 0);
        box(c, -8, 6, 670, 60, 15, 0xff89654b, 3);
        path.rewind();
        path.addRoundRect(0, 14, 654, 58, 9, 9, Path.Direction.CW);
        paint(0xff3a303b, 0);
        c.drawPath(path, ink);
        if (kind == Kind.ROW) {
            box(c, 0, 14, 65, 44, 8, 0xffa0443e, 0);
            box(c, 589, 14, 65, 44, 8, 0xffa0443e, 0);
            box(c, 228, 14, 198, 44, 6, 0xff396a61, 0);
            for (int i = 1; i < 20; i++) {
                float mark = i * 32.7f;
                line(c, mark, 26, mark, 46, 0x99ffe0b2, i == 10 ? 6 : 2);
            }
            box(c, x-12, 1, 24, 70, 8, 0xffffdc94, 0);
            box(c, x-12, 1, 24, 70, 8, 0xff221621, 4);
            return;
        }
        if (kind.isTiming()) {
            float left = 654 * SceneAction.LEFT, right = 654 * SceneAction.RIGHT;
            ink.setShader(target);
            c.drawRect(left, 14, right, 58, ink);
            ink.setShader(null);
            for (int i = 1; i < 20; i++) {
                float mark = i * 32.7f;
                if (mark < left || mark > right) line(c, mark, 27, mark, 45, 0xff72616b, 2);
            }
            if (value >= SceneAction.LEFT && value <= SceneAction.RIGHT) {
                box(c, left, 8, right-left, 56, 8, 0xffffeabc, 4);
            }
            int marker = action.result() == Result.SUCCESS ? 0xff9be8bf
                    : action.result() == Result.FAILURE ? 0xffff8c77 : 0xfffff5dc;
            box(c, x-8, 1, 16, 70, 7, marker, 0);
            box(c, x-8, 1, 16, 70, 7, 0xff1c1518, 4);
            path.rewind();
            path.moveTo(x-12, -16);
            path.lineTo(x+12, -16);
            path.lineTo(x, -2);
            paint(marker, 0);
            c.drawPath(path, ink);
            return;
        }
        c.save();
        c.clipPath(path);
        if (kind.isRepeatedTap()) stripes(c, 0xff493b45);
        if (x > 0) {
            c.save();
            c.clipRect(0, 14, x, 58);
            paint(0xffffffff, 0);
            if (action.result() == Result.SUCCESS) paint(0xff7fd6a5, 0);
            else if (action.result() == Result.FAILURE) paint(0xffd97565, 0);
            else ink.setShader(fill);
            c.drawRect(0, 14, x, 58, ink);
            ink.setShader(null);
            if (kind.isRepeatedTap()) stripes(c, 0x60a04c24);
            box(c, x-5, 14, 5, 44, 0, 0xfffff4bd, 0);
            c.restore();
        }
        if (kind.isHold() || kind.isRepeatedTap() || kind.isLever()) {
            int steps = kind == Kind.SORE_LEVERS ? 10 : 8;
            for (int i = 1; i < steps; i++) box(c, i*654f/steps-2, 14, 4, 44, 0, 0x99201b24, 0);
        }
        c.restore();
    }

    private void stripes(Canvas c, int color) {
        for (int i = -24; i < 654; i+=35) line(c, i, 58, i+22, 14, color, 5);
    }

    private void check(Canvas c, float x, float y, float size) {
        line(c, x-size, y, x-size*.28f, y+size*.68f, 0xffffe1a0, size*.29f);
        line(c, x-size*.28f, y+size*.68f, x+size, y-size*.69f, 0xffffe1a0, size*.29f);
    }

    void oar(Canvas c, int w, int h, int side, SceneAction action, boolean down) {
        c.save();
        c.scale(w / 356f, h / 212f);
        boolean ready = action.strokeAge() >= 390;
        boolean needed = ready && action.progress() * side > 18000;
        int color = needed ? 0xffffcf83 : ready ? 0xffbf9d85 : 0xff89796b;
        box(c, 3, 3, 350, 206, 20, down ? 0xff573725 : 0xff211c28, 0);
        box(c, 3, 3, 350, 206, 20, color, needed ? 5 : 2);
        c.save();
        float stroke = Integer.signum(action.strokes()) == side && !ready
                ? (float) Math.sin(Math.PI * action.strokeAge() / 390f) : 0f;
        c.translate(178, 71 + 14 * stroke);
        c.scale(side, 1);
        c.rotate(24 - 12 * stroke);
        line(c, -86, 0, 80, 0, color, 10);
        box(c, 22, -18, 74, 36, 10, color, 0);
        line(c, 39, 0, 84, 0, 0xff693f2b, 5);
        c.restore();
        ink.setTextSize(36);
        centered(c, side < 0 ? "왼쪽 노" : "오른쪽 노", 178, 162, color);
        if (!ready) {
            box(c, 53, 193, 250, 5, 2, 0xff544957, 0);
            box(c, 53, 193, 250 * action.strokeAge()/390f, 5, 2, 0xffc7a06c, 0);
        }
        c.restore();
    }

    void lever(Canvas c, int w, int h, int side, SceneAction action, boolean down) {
        c.save();
        c.scale(w / 356f, h / 212f);
        boolean ready = action.strokes() != side && action.result() == Result.ACTIVE;
        int edge = ready ? 0xffffcd83 : 0xff866955;
        box(c, 3, 3, 350, 206, 20, 0xff221821, 0);
        box(c, 3, 3, 350, 206, 20, edge, ready ? 4 : 2);
        for (int x : new int[]{110, 246}) {
            line(c, x, 25, x, 114, 0xff080911, 24);
            line(c, x, 25, x, 114, 0xff5d5357, 9);
        }
        int pose = action.detailFrame(5, action.position(), android.os.SystemClock.elapsedRealtime());
        float y = (pose-2)*side > 0 ? 45 + 24.5f * Math.abs(pose-2) : 45;
        box(c, 74, y-2, 208, 42, 10, 0xff100e16, 0);
        box(c, 74, y-8, 208, 40, 10, ready ? 0xff9d5228 : 0xff573727, 0);
        box(c, 74, y-8, 208, 40, 10, edge, 3);
        for (int x : new int[]{110, 246}) box(c, x-9, y-10, 18, 44, 4, edge, 0);
        ink.setTextSize(34);
        centered(c, side < 0 ? "왼쪽 손잡이" : "오른쪽 손잡이", 178, 163, ready ? 0xffffedcd : 0xffcbb8ab);
        c.restore();
    }

    void button(Canvas c, int w, int h, SceneAction action, boolean down) {
        c.save();
        c.scale(w / 734f, h / 212f);
        boolean success = action.result() == Result.SUCCESS;
        box(c, 2, 3, 730, 207, 22, 0xff4e291f, 0);
        box(c, 2, 3, 730, 207, 22, 0xff945127, 3);
        if (down && !success) c.translate(0, 7);
        paint(0xffffffff, 0);
        ink.setShader(copper);
        c.drawRoundRect(2, 2, 732, 199, 21, 21, ink);
        ink.setShader(null);
        box(c, 2, 2, 730, 197, 21, down || success ? 0xffffcf87 : 0xffc18a55, 4);
        box(c, 12, 12, 710, 177, 14, 0x66b77948, 2);
        if (success) {
            check(c, 367, 100, 38);
        } else if (action.result() == Result.FAILURE) {
            ink.setTextSize(46);
            centered(c, action.kind.isWatch() ? "눈이 마주쳤다" : "놓쳤다", 367, 98, 0xffffb59e);
        } else if (action.kind.isWatch()) {
            boolean tie = action.kind == Kind.UNTIE;
            boolean go = action.canMove();
            int color = go ? 0xffa4f1c0 : action.warning() ? 0xffffcb7c : 0xffffac93;
            String label = tie ? action.warning() ? "손 떼기" : go ? down ? "푸는 중" : "길게 누르기" : "움직이면 발각"
                    : "이동하기";
            ink.setTextSize(49);
            centered(c, label, 408, 98, color);
            float eye = go ? 4 : action.warning() ? 13 : 23;
            float x = 211;
            path.rewind();
            path.moveTo(x-40, 100);
            path.quadTo(x, 100-eye*2, x+40, 100);
            path.quadTo(x, 100+eye*2, x-40, 100);
            paint(color, 6);
            c.drawPath(path, ink);
            if (!go) {
                paint(color, 0);
                c.drawCircle(x + (action.pose() == 0 ? 0 : 10), 100, 10, ink);
            }
        } else if (action.kind == Kind.SUPPORT) {
            hand(c, down);
        } else {
            boolean pulling = action.kind.isRepeatedTap();
            ink.setTextSize(58);
            String label = switch (action.kind) {
                case PULL -> "당기기";
                case PUSH, CART -> "밀기";
                case DISTRACT -> "부르기";
                case CROSS -> "이동하기";
                default -> "망치질";
            };
            centered(c, label, 367, 98, 0xfffff0d7);
            for (int x = 183; x <= 551; x += 368) {
                if (pulling) {
                    c.save();
                    if (action.kind == Kind.PULL) c.rotate(180, x, 100);
                    for (int y = 83; y <= 106; y += 23) {
                        line(c, x-18, y+15, x, y, 0xfff8bf78, 7);
                        line(c, x, y, x+18, y+15, 0xfff8bf78, 7);
                    }
                    c.restore();
                } else diamond(c, x, 100, 9);
            }
        }
        c.restore();
    }

    private void hand(Canvas c, boolean down) {
        c.translate(367, 103);
        paint(down ? 0xffffdc9d : 0xffd7a15c, 6);
        for (int r = 40; r <= 57; r += 17) {
            c.drawArc(-19-r, -30-r, -19+r, -30+r, 167, 206, false, ink);
        }
        path.rewind();
        path.moveTo(-26, 65);
        path.lineTo(-64, 18);
        path.quadTo(-70, 7, -58, 2);
        path.quadTo(-50, -1, -31, 15);
        path.lineTo(-31, -32);
        path.cubicTo(-31, -49, -7, -49, -7, -32);
        path.lineTo(-7, -1);
        path.cubicTo(-5, -16, 14, -15, 16, -2);
        path.cubicTo(23, -12, 38, -8, 39, 3);
        path.cubicTo(53, -6, 65, 4, 63, 18);
        path.lineTo(60, 40);
        path.lineTo(50, 65);
        path.close();
        if (down) {
            paint(0x45ffeccf, 0);
            c.drawPath(path, ink);
        }
        paint(0xfffff0d7, 7);
        c.drawPath(path, ink);
    }

    void print(Canvas c, int w, int h, Print print, boolean pressed, SceneAction action) {
        c.save();
        c.scale(w / 236f, h / 288f);
        boolean reveal = action.selected() != null;
        boolean right = reveal && print == Print.TORN_HEEL;
        boolean wrong = !right && print == action.selected();
        if (pressed) c.translate(0, 5);
        box(c, 3, 3, 230, 277, 20, right ? 0xff503723 : wrong ? 0xff44272a : 0xff30232a, 0);
        box(c, 3, 3, 230, 277, 20, right || pressed ? 0xffffcc84 : wrong ? 0xffbf7568 : 0xff845c48, right ? 5 : 3);
        if (right) check(c, 200, 37, 14);
        if (wrong) {
            line(c, 187, 25, 211, 49, 0xffd89283, 5);
            line(c, 187, 49, 211, 25, 0xffd89283, 5);
        }
        c.translate(118, 140);
        c.scale(print.mirrored ? -1.18f : 1.18f, 1.18f);
        path.rewind();
        // Left sole pointing up: medial toe and recessed arch on the right.
        path.moveTo(-30, 22);
        path.cubicTo(-39, -8, -49, -73, -10, -84);
        path.cubicTo(12, -91, 42, -82, 43, -53);
        path.cubicTo(42, -21, 18, -4, 27, 22);
        path.close();
        path.moveTo(-29, 29);
        path.lineTo(29, 29);
        path.lineTo(29, 78);
        path.quadTo(29, 85, 21, 85);
        if (print == Print.INTACT) {
            path.lineTo(-21, 85);
            path.quadTo(-29, 85, -29, 78);
        } else {
            // Missing triangular lower-left corner; mirror only for the right-foot distractor.
            path.lineTo(-5, 85);
            path.lineTo(-29, 60);
        }
        path.close();
        paint(right ? 0xffffda8e : 0xffdeac72, 0);
        c.drawPath(path, ink);
        c.clipPath(path);
        // A traditional stitched sole, not a modern molded rubber zigzag tread.
        // The intact and mirrored heel silhouettes remain the actual clues.
        for (int y = -66; y <= 6; y += 18) {
            line(c, -30, y, -24, y, 0x50482c24, 3);
            line(c, 24, y, 30, y, 0x50482c24, 3);
        }
        for (int x = -18; x <= 18; x += 12) {
            line(c, x, 77, x, 82, 0x50482c24, 3);
        }
        c.restore();
    }
}
