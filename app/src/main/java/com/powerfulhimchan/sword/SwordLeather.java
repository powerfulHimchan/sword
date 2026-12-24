package com.powerfulhimchan.sword;

import static com.powerfulhimchan.sword.OpeningStory.Cut;
import static com.powerfulhimchan.sword.OpeningStory.Repair;

/** Placement on the uncropped 480px illustration, before the phone viewport is applied. */
final class SwordLeather {
    final String asset;
    final float x, y, width, height, degrees;

    private SwordLeather(String asset, float x, float y, float width, float height, float degrees) {
        this.asset = asset;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.degrees = degrees;
    }

    // Each pose specifies the visible grip endpoints, its thickness and the scabbard collar.
    // The knot hangs down even when the sword is tilted. Omit a detail hidden by a hand or rope.
    static SwordLeather forCut(Cut cut, Repair repair) {
        if (repair == Repair.NONE) return null;
        return switch (cut) {
            case WORKBENCH -> onSword(repair, 327, 371, 380, 371, 17, 314, 371);
            case MINU_LEAVES -> onSword(repair, 440, 230, 454, 214, 9, 435, 237);
            case GUARD_POST -> onSword(repair, 110, 136, 105, 124, 5, 113, 142);
            case GUARD_POST_LIGHT -> onSword(repair, 100, 196, 114, 195, 5, 98, 197);
            case GUARD_POST_WAIT, GUARD_POST_PATH, GUARD_POST_CLIMB, GUARD_POST_MEET ->
                    onSword(repair, 91, 188, 106, 187, 5, 86, 188);
            case GUARD_POST_STAIRS -> repair == Repair.GRIP ? wrap(264, 195, 260, 180, 6) : null;
            case FLOODED_STAIR_BEND -> repair == Repair.GRIP ? wrap(265, 236, 256, 221, 5) : null;
            case FLOODED_STAIRS_MEET -> repair == Repair.GRIP ? wrap(278, 260, 283, 245, 5) : null;
            case GUARD_POST_RETURN -> onSword(repair, 314, 206, 318, 192, 6, 309, 216);
            case DIKE_PATH -> onSword(repair, 270, 218, 277, 202, 8, 266, 228);
            case DIKE_FORK -> onSword(repair, 79, 257, 87, 244, 6, 74, 264);
            case DIKE_SPLIT -> onSword(repair, 115, 266, 124, 249, 6, 109, 274);
            case DIKE_BRIDGE -> onSword(repair, 120, 262, 130, 248, 6, 114, 270);
            case DIKE_VILLAGE -> onSword(repair, 51, 182, 58, 174, 4, 48, 190);
            case VILLAGE_FIRST_HOUSE -> onSword(repair, 114, 231, 125, 216, 9, 107, 241);
            case VILLAGE_WINDOW_LIGHT -> onSword(repair, 94, 133, 105, 124, 6, 85, 140);
            case VILLAGE_HOUSE_EVACUATION -> onSword(repair, 160, 235, 178, 218, 9, 153, 243);
            case VILLAGE_FAMILY_JAEI -> onSword(repair, 206, 195, 217, 178, 9, 201, 207);
            case VILLAGE_CLIMB -> onSword(repair, 85, 120, 93, 113, 7, 80, 128);
            case VILLAGE_MOTHER -> onSword(repair, 323, 180, 333, 156, 10, 319, 187);
            case VILLAGE_ASK -> onSword(repair, 332, 181, 343, 153, 10, 327, 188);
            case VILLAGE_HANDOFF -> onSword(repair, 375, 176, 386, 153, 10, 369, 183);
            case BRIDGE_MINU_ARRIVES -> onSword(repair, 124, 198, 135, 158, 13, 123, 205);
            case BRIDGE_SECOND_LIGHT -> onSword(repair, 272, 201, 273, 180, 9, 267, 208);
            case BRIDGE_HANDOFF -> onSword(repair, 261, 239, 294, 218, 12, 256, 245);
            case BRIDGE_SWORD_TRANSFER -> onSword(repair, 273, 241, 311, 220, 12, 264, 246);
            case BRIDGE_LISTEN -> onSword(repair, 332, 281, 339, 269, 11, 326, 293);
            case BRIDGE_BOTH_LIGHTS -> onSword(repair, 215, 281, 223, 254, 10, 212, 287);
            case BRIDGE_LANTERN_SEARCH -> onSword(repair, 214, 281, 222, 260, 11, 211, 287);
            case BRIDGE_RETURN -> onSword(repair, 189, 315, 199, 294, 11, 184, 325);
            case BRIDGE_SHOUT -> onSword(repair, 190, 293, 205, 263, 10, 188, 300);
            case TWO_LANTERNS -> onSword(repair, 182, 315, 193, 290, 10, 177, 321);
            case CALL_RAILING -> onSword(repair, 99, 296, 107, 270, 10, 96, 302);
            case CALL_BLANKET -> onSword(repair, 100, 298, 108, 271, 10, 96, 305);
            case BRIDGE_ROPE -> onSword(repair, 342, 303, 331, 277, 10, 347, 311);
            case BRIDGE_BLANKET -> onSword(repair, 340, 301, 329, 274, 10, 344, 310);
            case LOWER_ROPE -> repair == Repair.GRIP ? wrap(284, 298, 292, 283, 10) : null;
            case ROPE_PULL -> onSword(repair, 342, 305, 352, 281, 10, 337, 314);
            case LAMP_SWITCH -> repair == Repair.SCABBARD ? knot(109, 319, 10) : null;
            case LAMP_RAISED -> onSword(repair, 327, 283, 335, 257, 10, 324, 292);
            case CAPTAIN_LAMP -> onSword(repair, 294, 302, 305, 274, 10, 289, 311);
            case MINU_THROW -> onSword(repair, 43, 201, 51, 182, 10, 39, 205);
            case MINU_THROW_HIGH -> onSword(repair, 37, 204, 47, 178, 11, 35, 208);
            case HURT_THROW -> onSword(repair, 48, 215, 54, 204, 9, 44, 220);
            case CAPTAIN_THROW -> onSword(repair, 259, 255, 280, 219, 10, 254, 263);
            case UPSTREAM -> onSword(repair, 260, 204, 265, 191, 5, 257, 210);
            case UPSTREAM_DROP -> onSword(repair, 220, 226, 225, 215, 6, 218, 233);
            case EMBER_PARRY -> repair == Repair.GRIP ? wrap(104, 339, 71, 337, 25) : knot(175, 361, 14);
            default -> null;
        };
    }

    private static SwordLeather onSword(Repair repair, int x1, int y1, int x2, int y2,
                                       int thickness, int collarX, int collarY) {
        return repair == Repair.GRIP ? wrap(x1, y1, x2, y2, thickness)
                : knot(collarX, collarY, thickness);
    }

    private static SwordLeather wrap(int x1, int y1, int x2, int y2, int thickness) {
        return new SwordLeather("leather-wrap.png", (x1 + x2)/2f, (y1 + y2)/2f,
                (float) Math.hypot(x2 - x1, y2 - y1) * 1.12f, thickness,
                (float) Math.toDegrees(Math.atan2(y2 - y1, x2 - x1)));
    }

    private static SwordLeather knot(int x, int y, int thickness) {
        // Knot centre in the cropped close-up is 30% across and 19% down.
        float w = thickness * 1.82f;
        float h = w * 102 / 78;
        return new SwordLeather("leather-knot.png", x + w * .20f, y + h * .31f, w, h, 0);
    }
}
