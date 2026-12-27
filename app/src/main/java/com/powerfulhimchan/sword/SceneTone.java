package com.powerfulhimchan.sword;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/** Non-destructive display color correction for complete paintings, not UI or text. */
final class SceneTone {
    static final class Grade {
        final float saturation;
        final float mix;
        final float bias;
        Grade(float saturation, float mix, float bias) {
            if (Float.isNaN(saturation) || Float.isInfinite(saturation) || saturation < .90f || saturation > 1.31f
                    || Float.isNaN(mix) || Float.isInfinite(mix) || Math.abs(mix) > .171f
                    || Float.isNaN(bias) || Float.isInfinite(bias) || Math.abs(bias) > .056f) {
                throw new IllegalArgumentException("Out of bounds scene tone");
            }
            this.saturation = saturation; this.mix = mix; this.bias = bias;
        }
        boolean identity() { return saturation == 1f && mix == 0f && bias == 0f; }
        // RGB' = saturation*RGB + (1-saturation)*luma + mix*(R-B) + bias.
        // Warm lantern-lit skin is much less affected than muted cool backgrounds.
        // Android ColorMatrix uses 0..255 offsets; alpha is always untouched.
        float[] matrix() {
            float r = (1f-saturation)*.2126f + mix;
            float g = (1f-saturation)*.7152f;
            float b = (1f-saturation)*.0722f - mix;
            float offset = bias*255f;
            return new float[]{
                    r+saturation,g,b,0,offset,
                    r,g+saturation,b,0,offset,
                    r,g,b+saturation,0,offset,
                    0,0,0,1,0};
        }
    }

    static final Grade IDENTITY = new Grade(1f, 0f, 0f);
    private final Map<String, Grade> byAsset;
    private SceneTone(Map<String,Grade> byAsset) { this.byAsset = Collections.unmodifiableMap(byAsset); }
    Grade grade(String asset) { Grade grade = byAsset.get(asset); return grade == null ? IDENTITY : grade; }
    int size() { return byAsset.size(); }

    static SceneTone load(InputStream in) throws IOException {
        Map<String,Grade> grades = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isEmpty() || line.startsWith("#")) continue;
                String[] parts = line.split("\t");
                if (parts.length != 4) throw new IOException("Invalid scene tone entry");
                Grade grade;
                try { grade = new Grade(Float.parseFloat(parts[1]), Float.parseFloat(parts[2]), Float.parseFloat(parts[3])); }
                catch (IllegalArgumentException e) { throw new IOException("Invalid scene tone: " + parts[0], e); }
                if (grades.put(parts[0], grade) != null) throw new IOException("Duplicate scene tone: " + parts[0]);
            }
        }
        return new SceneTone(grades);
    }
}
