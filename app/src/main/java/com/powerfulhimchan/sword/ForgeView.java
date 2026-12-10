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
import static com.powerfulhimchan.sword.OpeningStory.Repair;

final class ForgeView extends View {
    private final LruCache<String, Bitmap> art = new LruCache<>(5);
    private final Paint paint = new Paint();
    private final Rect source = new Rect();
    private final RectF frame = new RectF();
    private final RectF inset = new RectF();
    private Bitmap illustration;
    private Bitmap detail;

    ForgeView(Context context) {
        super(context);
        setId(R.id.scene_art);
        setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_YES);
    }

    void show(Beat beat, Repair repair) {
        illustration = image(beat.cut.asset);
        detail = null;
        String description = beat.cut.description;
        if (beat == Beat.REPAIRING || beat == Beat.LANE) {
            switch (repair) {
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
        drawCrop(canvas, illustration, frame);

        if (detail != null) {
            float margin = width * .045f;
            float insetWidth = width * .57f;
            float insetHeight = Math.min(insetWidth / 1.65f, getHeight() * .29f);
            inset.set(frame.right - margin - insetWidth, frame.bottom - margin - insetHeight,
                    frame.right - margin, frame.bottom - margin);
            paint.setColor(0xff16121a);
            canvas.drawRect(inset.left - 6, inset.top - 6, inset.right + 6, inset.bottom + 6, paint);
            paint.setColor(0xffd7b185);
            canvas.drawRect(inset.left - 3, inset.top - 3, inset.right + 3, inset.bottom + 3, paint);
            drawCrop(canvas, detail, inset);
        }
    }

    private void drawCrop(Canvas canvas, Bitmap bitmap, RectF box) {
        float ratio = box.width() / box.height();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int cropWidth = Math.max(1, Math.min(width, Math.round(height * ratio)));
        int cropHeight = Math.max(1, Math.min(height, Math.round(width / ratio)));
        int x = (width - cropWidth) / 2;
        int y = (height - cropHeight) / 2;
        source.set(x, y, x + cropWidth, y + cropHeight);
        paint.setColor(0xffffffff);
        canvas.drawBitmap(bitmap, source, box, paint);
    }

    private Bitmap image(String name) {
        Bitmap bitmap = art.get(name);
        if (bitmap == null) {
            try (InputStream stream = getContext().getAssets().open(name)) {
                bitmap = BitmapFactory.decodeStream(stream);
                if (bitmap == null) {
                    throw new IOException("Invalid artwork: " + name);
                }
                art.put(name, bitmap);
            } catch (IOException exception) {
                throw new IllegalStateException("Missing scene artwork: " + name, exception);
            }
        }
        return bitmap;
    }
}
