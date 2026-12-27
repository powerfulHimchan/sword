package com.powerfulhimchan.sword;

/** Presentation-only cel selection: never changes a story outcome or saved counter. */
final class MotionFrames {
    private MotionFrames() {}

    static int progressive(float position, int count) {
        return Math.max(0, Math.min(count - 1, Math.round(position * (count - 1))));
    }

    // Five old key poses with four hand-painted intermediate cels. The safe
    // full-back pose starts and ends at the exact original judgment boundaries.
    static int watch(int t, boolean streetOpening) {
        t = Math.floorMod(t, 4200);
        if (streetOpening && t < 1200) {
            if (t < 950) return 4;
            if (t < 1070) return 3;
            if (t < 1135) return 2;
            return 1;
        }
        if (t < 1700) return 0;
        if (t < 1770) return 1;
        if (t < 1840) return 2;
        if (t < 1910) return 3;
        if (t < 1980) return 4;
        if (t < 2050) return 5;
        if (t < 2135) return 6;
        if (t < 2220) return 7;
        if (t < 3400) return 8;
        if (t < 3520) return 7;
        if (t < 3650) return 6;
        if (t < 3740) return 5;
        if (t < 3820 || streetOpening) return 4;
        if (t < 3900) return 3;
        if (t < 4050) return 2;
        if (t < 4125) return 1;
        return 0;
    }

    // 11 rowing cels: neutral at 5, five images per side; 78 ms/cel.
    static int row(int age, int side) {
        if (age >= 390 || side == 0) return 5;
        int phase = Math.min(4, Math.max(0, age) / 78);
        return (side < 0 ? 0 : 6) + phase;
    }

    // 5 lever cels: both up at 2, one continuous left/right pull and release.
    static int lever(long age, int side, boolean success) {
        if (side == 0 || age >= 200 && !success) return 2;
        if (success || age >= 45 && age < 125) return 2 + 2 * side;
        if (age < 200) return 2 + side;
        return 2;
    }

    // Six original lantern poses, plus four genuine intermediate paintings.
    // High beam exposure remains a model decision, not a rendering threshold.
    static int beam(int t) {
        t = Math.floorMod(t, 4200);
        if (t < 1325 || t >= 4025) return 0;
        if (t < 1400 || t >= 3950) return 1;
        if (t < 1480 || t >= 3850) return 2;
        if (t < 1550 || t >= 3750) return 3;
        if (t < 1680 || t >= 3625) return 4;
        if (t < 1800 || t >= 3500) return 5;
        if (t < 1950 || t >= 3375) return 6;
        if (t < 2100 || t >= 3250) return 7;
        if (t < 2400 || t >= 2950) return 8;
        return 9;
    }

    static int timing(boolean distract, float marker, long resultAge, boolean success) {
        if (resultAge < 0) return distract && marker >= .34f ? 1 : 0;
        if (resultAge < 70) return 0;
        if (resultAge < 180) return 1;
        return success ? 2 : 3;
    }
}
