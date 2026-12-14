package com.powerfulhimchan.sword;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.LruCache;
import android.view.View;

import java.io.IOException;
import java.io.InputStream;

import static com.powerfulhimchan.sword.OpeningStory.Beat;
import static com.powerfulhimchan.sword.OpeningStory.Cut;

final class ForgeView extends View {
    private final LruCache<String, Bitmap> art = new LruCache<>(5);
    private final Paint paint = new Paint();
    private final Rect source = new Rect();
    private final RectF frame = new RectF();
    private final RectF inset = new RectF();
    private Bitmap illustration;
    private Bitmap detail;
    private boolean focusRight;
    private boolean ropeInset;
    private boolean lowering;

    ForgeView(Context context) {
        super(context);
        setId(R.id.scene_art);
        setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_YES);
    }

    void show(OpeningStory story) {
        Beat beat = story.beat;
        Cut cut = story.currentCut();
        // These wide views share the same 480px bridge background. Composite the
        // closed doors once when decoding, before any phone-specific crop.
        boolean bridgeView = switch (cut) {
            case BRIDGE_HANDOFF, BRIDGE_LISTEN, BRIDGE_LANTERN_SEARCH, BRIDGE_MINU_ARRIVES,
                    BRIDGE_RETURN, BRIDGE_SECOND_LIGHT, BRIDGE_SWORD_TRANSFER, BRIDGE_BOTH_LIGHTS,
                    BRIDGE_SHOUT, TWO_LANTERNS, BRIDGE_ROPE, BRIDGE_BLANKET, CALL_RAILING,
                    CALL_BLANKET, LOWER_ROPE, LAMP_SWITCH, UPSTREAM, UPSTREAM_DROP, CAPTAIN_THROW,
                    HAUL, OVER_RAIL, SAFE_DECK, WRAP_BLANKET, WRAP_CLOAK, POINT_BLANKET,
                    POINT_CLOAK -> true;
            default -> false;
        };
        illustration = image(cut.asset, bridgeView);
        focusRight = cut == Cut.ROPE_DRIFT || cut == Cut.ROPE_FLOOD
                || cut == Cut.ROPE_LIFT || cut == Cut.ROPE_LIFT_HIGH
                || cut == Cut.FUGITIVE;
        lowering = cut == Cut.LOWER_ROPE;
        ropeInset = beat == Beat.RESCUE_LOWER || beat == Beat.RESCUE_QUESTION;
        detail = null;
        String description = cut.description;
        if (beat == Beat.REPAIRING || beat == Beat.LANE) {
            switch (story.repair) {
                case GRIP -> {
                    detail = image("wrapped-grip.webp");
                    description += ". 확대 컷에 가죽끈을 감은 손잡이가 보인다.";
                }
                case SCABBARD -> {
                    detail = image("bound-scabbard.webp");
                    description += ". 확대 컷에 가죽끈으로 묶은 칼집 장식이 보인다.";
                }
                default -> { }
            }
        } else if (beat == Beat.WINDOW_SCRATCH && story.jaeiHurt()) {
            detail = image("palm-scratch.webp");
            description += ". 확대 컷에 재이의 손바닥에 난 가느다란 상처가 보인다.";
        } else if (ropeInset) {
            detail = image(story.ledgeFlooded() ? Cut.ROPE_FLOOD.asset : Cut.ROPE_DRIFT.asset);
            description += ". 확대 컷에 나루지기의 손끝에서 멀어진 밧줄이 보인다.";
        }
        setContentDescription(description);
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (illustration == null || getWidth() == 0 || getHeight() == 0) {
            return;
        }

        // Standardized portrait cuts share the same frame. On short screens,
        // keep enough of the picture visible for the table and people to stay in view.
        float width = Math.min(getWidth(), getHeight() * 1.04f);
        float left = (getWidth() - width) / 2;
        frame.set(left, 0, left + width, getHeight());
        // Keep the drifting rope or the fleeing figure visible on tall phones.
        drawCrop(canvas, illustration, frame, focusRight);

        if (detail != null) {
            float margin = width * .045f;
            float insetWidth = width * .57f;
            float insetHeight = Math.min(insetWidth / 1.65f, getHeight() * .29f);
            // Keep the rope visible over the right railing as it is lowered.
            float insetLeft = ropeInset ? frame.left + margin : frame.right - margin - insetWidth;
            inset.set(insetLeft, frame.bottom - margin - insetHeight,
                    insetLeft + insetWidth, frame.bottom - margin);
            paint.setColor(0xff16121a);
            canvas.drawRect(inset.left - 6, inset.top - 6, inset.right + 6, inset.bottom + 6, paint);
            paint.setColor(0xffd7b185);
            canvas.drawRect(inset.left - 3, inset.top - 3, inset.right + 3, inset.bottom + 3, paint);
            if (ropeInset) {
                int widthPx = detail.getWidth();
                int heightPx = detail.getHeight();
                source.set(widthPx / 2, heightPx / 8, widthPx, heightPx * 43 / 100);
                paint.setColor(0xffffffff);
                canvas.drawBitmap(detail, source, inset, paint);
            } else {
                drawCrop(canvas, detail, inset, false);
            }
        }
    }

    private void drawCrop(Canvas canvas, Bitmap bitmap, RectF box, boolean alignRight) {
        float ratio = box.width() / box.height();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int cropWidth = Math.max(1, Math.min(width, Math.round(height * ratio)));
        int cropHeight = Math.max(1, Math.min(height, Math.round(width / ratio)));
        int x = alignRight ? width - cropWidth : (width - cropWidth) / 2;
        if (lowering && bitmap == illustration) {
            // The hanging rope is at 90% of the full image width.
            x = Math.max(x, Math.round(width * .93f) - cropWidth);
        }
        int y = (height - cropHeight) / 2;
        source.set(x, y, x + cropWidth, y + cropHeight);
        paint.setColor(0xffffffff);
        canvas.drawBitmap(bitmap, source, box, paint);
    }

    private Bitmap image(String name) {
        return image(name, false);
    }

    private Bitmap image(String name, boolean bridgeView) {
        Bitmap bitmap = art.get(name);
        if (bitmap == null) {
            try (InputStream stream = getContext().getAssets().open(name)) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inMutable = bridgeView;
                bitmap = BitmapFactory.decodeStream(stream, null, options);
                if (bitmap == null) {
                    throw new IOException("Invalid artwork: " + name);
                }
                if (bridgeView) {
                    new Canvas(bitmap).drawBitmap(image("bridge-gate.webp"), 368, 88, null);
                }
                art.put(name, bitmap);
            } catch (IOException exception) {
                throw new IllegalStateException("Missing scene artwork: " + name, exception);
            }
        }
        return bitmap;
    }
}
