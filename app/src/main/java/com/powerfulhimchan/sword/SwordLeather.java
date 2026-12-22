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
            case WORKBENCH -> onSword(repair, 361, 370, 381, 370, 16, 322, 371);
            case MINU_LEAVES -> onSword(repair, 441, 230, 452, 215, 9, 434, 241);
            case GUARD_POST -> onSword(repair, 109, 131, 106, 124, 4, 111, 137);
            case GUARD_POST_WAIT, GUARD_POST_LIGHT, GUARD_POST_PATH, GUARD_POST_CLIMB,
                    GUARD_POST_MEET -> onSword(repair, 106, 187, 116, 186, 6, 102, 188);
            case GUARD_POST_STAIRS -> repair == Repair.GRIP ? wrap(258, 191, 257, 177, 6) : null;
            case FLOODED_STAIR_BEND -> repair == Repair.GRIP ? wrap(262, 232, 258, 220, 5) : null;
            case FLOODED_STAIRS_MEET -> repair == Repair.GRIP ? wrap(273, 255, 277, 245, 5) : null;
            case GUARD_POST_RETURN -> onSword(repair, 307, 199, 311, 190, 6, 303, 210);
            case DIKE_PATH -> onSword(repair, 273, 217, 278, 203, 8, 267, 228);
            case DIKE_FORK -> onSword(repair, 84, 246, 89, 241, 5, 77, 256);
            case DIKE_SPLIT -> onSword(repair, 117, 263, 122, 251, 6, 109, 273);
            case DIKE_BRIDGE -> onSword(repair, 120, 254, 128, 246, 6, 114, 259);
            case DIKE_VILLAGE -> onSword(repair, 59, 178, 61, 170, 4, 56, 184);
            case VILLAGE_FIRST_HOUSE -> onSword(repair, 114, 228, 123, 218, 9, 108, 234);
            case VILLAGE_WINDOW_LIGHT -> onSword(repair, 94, 134, 103, 126, 6, 88, 140);
            case VILLAGE_HOUSE_EVACUATION -> onSword(repair, 163, 234, 177, 222, 9, 152, 244);
            case VILLAGE_FAMILY_JAEI -> onSword(repair, 212, 186, 217, 178, 9, 205, 195);
            case VILLAGE_CLIMB -> onSword(repair, 84, 123, 91, 116, 7, 80, 130);
            case VILLAGE_MOTHER -> onSword(repair, 324, 176, 329, 161, 11, 318, 186);
            case VILLAGE_ASK -> onSword(repair, 334, 178, 341, 159, 10, 329, 186);
            case VILLAGE_HANDOFF -> onSword(repair, 375, 174, 383, 161, 10, 365, 184);
            case BRIDGE_MINU_ARRIVES -> onSword(repair, 126, 197, 134, 163, 14, 122, 217);
            case BRIDGE_SECOND_LIGHT -> onSword(repair, 269, 201, 267, 184, 10, 262, 214);
            case BRIDGE_HANDOFF, BRIDGE_SWORD_TRANSFER ->
                    onSword(repair, 264, 240, 292, 224, 15, 247, 250);
            case BRIDGE_LISTEN -> onSword(repair, 325, 285, 335, 272, 11, 310, 299);
            case BRIDGE_BOTH_LIGHTS, BRIDGE_LANTERN_SEARCH ->
                    onSword(repair, 211, 282, 219, 262, 11, 207, 296);
            case BRIDGE_RETURN -> onSword(repair, 185, 313, 195, 295, 11, 178, 327);
            case BRIDGE_SHOUT -> onSword(repair, 192, 288, 200, 266, 10, 188, 301);
            case TWO_LANTERNS -> onSword(repair, 184, 310, 193, 293, 11, 179, 324);
            case CALL_RAILING, CALL_BLANKET -> onSword(repair, 103, 297, 107, 277, 11, 97, 310);
            case BRIDGE_ROPE, BRIDGE_BLANKET -> onSword(repair, 336, 301, 333, 283, 11, 342, 314);
            case LOWER_ROPE -> repair == Repair.GRIP ? wrap(280, 301, 289, 284, 10) : null;
            case ROPE_PULL -> onSword(repair, 333, 301, 337, 282, 11, 330, 314);
            case LAMP_SWITCH -> repair == Repair.SCABBARD ? knot(109, 320, 10) : null;
            case LAMP_RAISED -> onSword(repair, 326, 275, 330, 258, 10, 322, 287);
            case CAPTAIN_LAMP -> onSword(repair, 285, 298, 290, 279, 11, 282, 311);
            case MINU_THROW, MINU_THROW_HIGH -> onSword(repair, 46, 213, 53, 196, 11, 41, 225);
            case HURT_THROW -> onSword(repair, 48, 212, 51, 204, 10, 43, 225);
            case CAPTAIN_THROW -> onSword(repair, 267, 288, 274, 275, 10, 258, 300);
            case UPSTREAM -> onSword(repair, 262, 208, 264, 202, 5, 260, 214);
            case UPSTREAM_DROP -> onSword(repair, 241, 232, 246, 222, 6, 238, 236);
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
