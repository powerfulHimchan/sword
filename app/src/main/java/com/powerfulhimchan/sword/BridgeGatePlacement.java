package com.powerfulhimchan.sword;

/** Closed gate sprite bounds for each newly painted bridge cut, in 480px source coordinates. */
final class BridgeGatePlacement {
    final int left, top, right, bottom;
    private BridgeGatePlacement(int left, int top, int right, int bottom) {
        this.left = left; this.top = top; this.right = right; this.bottom = bottom;
    }
    static BridgeGatePlacement forArtwork(OpeningStory.Cut cut, String asset) {
        if (SwordLeather.isFullRepairArtwork(asset)) return null;
        return switch (cut) {
            case LOWER_ROPE, UPSTREAM, UPSTREAM_DROP, CAPTAIN_THROW, HAUL -> null;
            default -> forCut(cut);
        };
    }
    static BridgeGatePlacement forCut(OpeningStory.Cut cut) {
        return switch (cut) {
            case BRIDGE_HANDOFF, BRIDGE_SWORD_TRANSFER -> new BridgeGatePlacement(397, 125, 462, 173);
            case BRIDGE_LISTEN -> new BridgeGatePlacement(397, 124, 457, 172);
            case BRIDGE_LANTERN_SEARCH -> new BridgeGatePlacement(397, 124, 457, 172);
            case BRIDGE_MINU_ARRIVES -> new BridgeGatePlacement(401, 124, 461, 172);
            case BRIDGE_RETURN -> new BridgeGatePlacement(403, 123, 462, 171);
            case BRIDGE_SECOND_LIGHT -> new BridgeGatePlacement(398, 125, 458, 174);
            case BRIDGE_BOTH_LIGHTS -> new BridgeGatePlacement(397, 125, 458, 174);
            case BRIDGE_SHOUT -> new BridgeGatePlacement(399, 119, 455, 168);
            case TWO_LANTERNS -> new BridgeGatePlacement(403, 125, 462, 175);
            case BRIDGE_ROPE -> new BridgeGatePlacement(406, 124, 463, 175);
            case BRIDGE_BLANKET -> new BridgeGatePlacement(402, 124, 461, 175);
            case CALL_RAILING -> new BridgeGatePlacement(406, 124, 465, 173);
            case CALL_BLANKET -> new BridgeGatePlacement(405, 124, 465, 174);
            case LOWER_ROPE -> new BridgeGatePlacement(401, 124, 464, 174);
            case LAMP_SWITCH -> new BridgeGatePlacement(395, 121, 455, 170);
            case UPSTREAM -> new BridgeGatePlacement(399, 112, 454, 163);
            case UPSTREAM_DROP -> new BridgeGatePlacement(397, 111, 453, 163);
            case CAPTAIN_THROW -> new BridgeGatePlacement(393, 114, 454, 165);
            case HAUL -> new BridgeGatePlacement(396, 114, 458, 165);
            case OVER_RAIL -> new BridgeGatePlacement(396, 115, 457, 165);
            case SAFE_DECK -> new BridgeGatePlacement(396, 115, 457, 165);
            case WRAP_BLANKET -> new BridgeGatePlacement(396, 115, 458, 166);
            case WRAP_CLOAK -> new BridgeGatePlacement(395, 114, 452, 166);
            case POINT_BLANKET -> new BridgeGatePlacement(395, 114, 452, 166);
            case POINT_CLOAK -> new BridgeGatePlacement(395, 114, 453, 166);
            default -> null;
        };
    }
}
