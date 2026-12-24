package com.powerfulhimchan.sword;

import java.util.EnumSet;

final class BridgeGatePlacementTest {
    public static void main(String[] args) {
        EnumSet<OpeningStory.Cut> expected = EnumSet.of(
                OpeningStory.Cut.BRIDGE_HANDOFF, OpeningStory.Cut.BRIDGE_LISTEN,
                OpeningStory.Cut.BRIDGE_LANTERN_SEARCH, OpeningStory.Cut.BRIDGE_MINU_ARRIVES,
                OpeningStory.Cut.BRIDGE_RETURN, OpeningStory.Cut.BRIDGE_SECOND_LIGHT,
                OpeningStory.Cut.BRIDGE_SWORD_TRANSFER, OpeningStory.Cut.BRIDGE_BOTH_LIGHTS,
                OpeningStory.Cut.BRIDGE_SHOUT, OpeningStory.Cut.TWO_LANTERNS,
                OpeningStory.Cut.BRIDGE_ROPE, OpeningStory.Cut.BRIDGE_BLANKET,
                OpeningStory.Cut.CALL_RAILING, OpeningStory.Cut.CALL_BLANKET,
                OpeningStory.Cut.LOWER_ROPE, OpeningStory.Cut.LAMP_SWITCH,
                OpeningStory.Cut.UPSTREAM, OpeningStory.Cut.UPSTREAM_DROP,
                OpeningStory.Cut.CAPTAIN_THROW, OpeningStory.Cut.HAUL,
                OpeningStory.Cut.OVER_RAIL, OpeningStory.Cut.SAFE_DECK,
                OpeningStory.Cut.WRAP_BLANKET, OpeningStory.Cut.WRAP_CLOAK,
                OpeningStory.Cut.POINT_BLANKET, OpeningStory.Cut.POINT_CLOAK);
        int found = 0;
        for (OpeningStory.Cut cut : OpeningStory.Cut.values()) {
            BridgeGatePlacement gate = BridgeGatePlacement.forCut(cut);
            if ((gate != null) != expected.contains(cut)) throw new AssertionError(cut);
            if (gate == null) continue;
            if (!(gate.left >= 0 && gate.left < gate.right && gate.right <= 480 &&
                    gate.top >= 0 && gate.top < gate.bottom && gate.bottom <= 480))
                throw new AssertionError("Invalid gate bounds " + cut);
            found++;
        }
        if (found != 26) throw new AssertionError(found);
        System.out.println("PASS: 26 closed bridge gate placements; all other cuts unchanged");
    }
}
