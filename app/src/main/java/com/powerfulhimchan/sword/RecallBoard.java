package com.powerfulhimchan.sword;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.View;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/** The model and the choices use the same geometry, including the broken edge. */
final class RecallBoard extends LinearLayout {
    private SceneAction action;
    private ActionPanel panel;
    private int state = -1;

    RecallBoard(Context context) {
        super(context);
        setOrientation(VERTICAL);
        setLayoutDirection(LAYOUT_DIRECTION_LTR);
        setBackgroundColor(0xff15131d);
        int pad = Math.round(getResources().getDisplayMetrics().density * 6);
        setPadding(pad, pad, pad, pad);
    }

    void bind(SceneAction game, ActionPanel controls) {
        action = game;
        panel = controls;
        state = -1;
        refresh();
    }

    void refresh() {
        boolean preview = action.preview();
        int next = (preview ? 1 : 0) + 2 * action.progress() + 10 * action.result().ordinal();
        if (state == next) return;
        state = next;
        removeAllViews();
        boolean key = action.kind == SceneAction.Kind.KEY;
        int rows = !preview && key ? 2 : 1;
        int columns = preview ? 1 : action.options() / rows;
        for (int y = 0; y < rows; y++) {
            LinearLayout row = new LinearLayout(getContext());
            addView(row, new LayoutParams(-1, 0, 1));
            for (int x = 0; x < columns; x++) {
                int slot = y * columns + x;
                int shape = preview ? 0 : action.pattern(slot);
                Tile tile = new Tile(getContext(), key, shape, !preview && action.missed(slot),
                        !preview && shape == 0 && action.result() == SceneAction.Result.SUCCESS);
                if (!preview && !action.missed(slot) && action.result() == SceneAction.Result.ACTIVE) {
                    tile.setFocusable(true);
                    tile.setOnClickListener(v -> panel.guess(slot));
                }
                row.addView(tile, new LayoutParams(0, -1, 1));
            }
        }
    }

    private static final class Tile extends View {
        private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Path sole = new Path();
        private final int shape;
        private final boolean key, wrong, right;
        private Shader light;

        Tile(Context context, boolean key, int shape, boolean wrong, boolean right) {
            super(context);
            this.key = key;
            this.shape = shape;
            this.wrong = wrong;
            this.right = right;
            p.setStrokeCap(Paint.Cap.ROUND);
            sole.moveTo(-24, -71);
            sole.cubicTo(-62, -60, -37, -4, -32, 12);
            sole.cubicTo(-30, 32, -46, 73, 0, 74);
            sole.cubicTo(44, 74, 25, 31, 35, 8);
            sole.cubicTo(50, -38, 50, -85, -24, -71);
            setContentDescription(key
                    ? ((shape & 1) == 0 ? "위쪽이 깨진 손잡이" : "아래쪽이 깨진 손잡이")
                        + (shape < 2 ? ", 손잡이 쪽부터 짧은 이, 중간 이, 긴 이"
                            : ", 손잡이 쪽부터 긴 이, 중간 이, 짧은 이")
                    : switch (shape) {
                        case 0 -> "두 줄의 갈매기 무늬와 둥근 굽 자국";
                        case 1 -> "세 줄의 갈매기 무늬와 둥근 굽 자국";
                        default -> "두 줄의 갈매기 무늬와 가로줄 굽 자국";
                    });
        }

        @Override protected void onSizeChanged(int w, int h, int oldW, int oldH) {
            light = new RadialGradient(w / 2f, h / 2f, Math.max(w, h) * .76f,
                    key ? 0xff594036 : 0xff795443, 0xff211b23, Shader.TileMode.CLAMP);
        }

        @Override public boolean onTouchEvent(MotionEvent event) {
            boolean handled = super.onTouchEvent(event);
            if (handled) invalidate();
            return handled;
        }

        @Override protected void onDraw(Canvas c) {
            float w = getWidth(), h = getHeight();
            float m = Math.min(w, h) * .032f;
            p.setShader(light);
            p.setStyle(Paint.Style.FILL);
            c.drawRoundRect(m, m, w-m, h-m, 3*m, 3*m, p);
            p.setShader(null);
            stroke(wrong ? 0xffff9081 : right ? 0xff99dfbc : isPressed() ? 0xffffedbc : 0xffbd895c, m * .36f);
            c.drawRoundRect(m, m, w-m, h-m, 3*m, 3*m, p);
            c.save();
            c.translate(w / 2, h / 2);
            float scale = key ? Math.min(w / 232, h / 154) : Math.min(w / 120, h / 212);
            c.scale(scale, scale);
            if (key) drawKey(c);
            else drawPrint(c);
            if (wrong) {
                stroke(0xffff8877, 7);
                c.drawLine(-23,-23,23,23,p);
                c.drawLine(-23,23,23,-23,p);
            }
            c.restore();
        }

        private void stroke(int color, float width) {
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(width);
            p.setColor(color);
        }

        private void drawKey(Canvas c) {
            c.translate(0, -10);
            // The same medallion head, missing edge, and three teeth seen on the iron
            // armory key in COPY_IRON/COPY_EYE. Only the two clue features vary.
            Path head = new Path();
            head.addCircle(-60, 0, 32, Path.Direction.CW);
            Path chip = new Path();
            float side = (shape & 1) == 0 ? -1 : 1;
            chip.moveTo(-75, side * 38);
            chip.lineTo(-65, side * 24);
            chip.lineTo(-52, side * 23);
            chip.lineTo(-44, side * 38);
            chip.close();
            head.op(chip, Path.Op.DIFFERENCE);

            Path metal = new Path();
            metal.addRect(-30, -8, 93, 8, Path.Direction.CW);
            float[] teeth = shape < 2 ? new float[]{22, 33, 44} : new float[]{44, 33, 22};
            for (int i = 0; i < 3; i++) {
                float x = 35 + i * 20;
                metal.addRect(x, 4, x + 14, teeth[i], Path.Direction.CW);
            }
            metal.op(head, Path.Op.UNION);
            p.setStyle(Paint.Style.FILL);
            p.setColor(0xff77717a);
            c.drawPath(metal, p);
            stroke(0xff211a20, 4);
            c.drawPath(metal, p);
            stroke(0xffd3b486, 2);
            c.drawLine(-27, -5, 91, -5, p);
            p.setStyle(Paint.Style.FILL);
            p.setColor(0xff292631);
            c.drawCircle(-60, 0, 22, p);
            stroke(0xffb58d57, 3);
            c.drawCircle(-60, 0, 22, p);
            // Five-petal inset is fixed: the chip location and tooth order are the clues.
            p.setStyle(Paint.Style.FILL);
            p.setColor(0xffb58d57);
            for (int i = 0; i < 5; i++) {
                c.save();
                c.rotate(i * 72, -60, 0);
                c.drawOval(-65, -16, -55, -4, p);
                c.restore();
            }
            c.drawCircle(-60, 0, 3, p);
            stroke(0xffa9865d, 3);
            c.drawLine(-17, -9, -17, 9, p);
            c.drawLine(-10, -9, -10, 9, p);
        }

        private void drawPrint(Canvas c) {
            p.setStyle(Paint.Style.FILL);
            p.setColor(0xff2b1c20);
            c.drawPath(sole,p);
            stroke(0xffbb8d62, 3);
            c.drawPath(sole,p);
            stroke(0xffbb8d62, 8);
            for (int i = 0; i < (shape == 1 ? 3 : 2); i++) {
                int y = -53 + 22*i;
                c.drawLine(-21,y+12,0,y,p);
                c.drawLine(0,y,21,y+12,p);
            }
            if (shape == 2) c.drawLine(-16,44,16,44,p);
            else c.drawCircle(0,44,12,p);
        }
    }
}
