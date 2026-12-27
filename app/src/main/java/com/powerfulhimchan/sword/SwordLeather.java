package com.powerfulhimchan.sword;

import static com.powerfulhimchan.sword.OpeningStory.Cut;
import static com.powerfulhimchan.sword.OpeningStory.Repair;

/** Select complete, independently painted cuts. Never paste a sword detail onto a bitmap. */
final class SwordLeather {
    private SwordLeather() {}

    static String artwork(Cut cut, Repair repair) {
        if (repair == Repair.NONE) return cut.asset;
        boolean painted = switch (cut) {
            case
                    BRIDGE_BLANKET, BRIDGE_BOTH_LIGHTS, BRIDGE_HANDOFF, BRIDGE_LANTERN_SEARCH,
                    BRIDGE_LISTEN, BRIDGE_MINU_ARRIVES, BRIDGE_RETURN, BRIDGE_ROPE,
                    BRIDGE_SECOND_LIGHT, BRIDGE_SHOUT, BRIDGE_SWORD_TRANSFER, CALL_BLANKET,
                    CALL_RAILING, CAPTAIN_LAMP, CAPTAIN_THROW, DIKE_BRIDGE,
                    DIKE_FORK, DIKE_PATH, DIKE_SPLIT, DIKE_VILLAGE,
                    EMBER_PARRY, EMBER_BEHIND, ENTRY_RETURN, ENTRY_EMPTY, GUARD_GO, WITNESS_WATCH,
                    FLOODED_STAIRS_MEET, FLOODED_STAIR_BEND, GUARD_POST_STAIRS, GUARD_POST, GUARD_POST_CLIMB, GUARD_POST_LIGHT,
                    GUARD_POST_MEET, GUARD_POST_PATH, GUARD_POST_RETURN, GUARD_POST_WAIT,
                    HURT_THROW, LAMP_RAISED, LAMP_SWITCH, LOWER_ROPE, LOWER_ROPE_HURT,
                    MINU_LEAVES, MINU_THROW, MINU_THROW_HIGH, ROPE_PULL, ROPE_PULL_HURT,
                    TWO_LANTERNS, UPSTREAM, UPSTREAM_DROP, VILLAGE_ASK,
                    VILLAGE_CLIMB, VILLAGE_FAMILY_JAEI, VILLAGE_FIRST_HOUSE, VILLAGE_HANDOFF,
                    VILLAGE_HOUSE_EVACUATION, VILLAGE_MOTHER, VILLAGE_WINDOW_LIGHT, WORKBENCH -> true;
            default -> false;
        };
        if (!painted) return cut.asset;
        String suffix = repair == Repair.GRIP ? "-grip.webp" : "-scabbard.webp";
        return "repair/" + cut.asset.substring(0, cut.asset.length() - ".webp".length()) + suffix;
    }

    static boolean isFullRepairArtwork(String asset) {
        return asset.startsWith("repair/");
    }
}
