package com.powerfulhimchan.sword;

import java.util.EnumSet;
import java.nio.file.Files;
import java.nio.file.Path;

final class BridgeGatePlacementTest {
    public static void main(String[] args) throws Exception {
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
        Path assets = Path.of("app/src/main/assets");
        for (OpeningStory.Cut cut : expected) {
            for (OpeningStory.Repair repair : OpeningStory.Repair.values()) {
                String asset = SwordLeather.artwork(cut, repair);
                if (!Files.isRegularFile(assets.resolve(asset))) throw new AssertionError(asset);
            }
        }
        String renderer = Files.readString(Path.of("app/src/main/java/com/powerfulhimchan/sword/ForgeView.java"));
        if (Files.exists(assets.resolve("bridge-gate.webp")) || renderer.contains("BridgeGatePlacement")
                || renderer.contains("bridge-gate.webp")) throw new AssertionError("Runtime gate overlay returned");
        if (expected.size() != 26) throw new AssertionError(expected.size());
        for (String asset : new String[]{"rope-lower-reach.webp", "rope-lower-reach-high.webp"}) {
            if (!Files.isRegularFile(assets.resolve(asset))) throw new AssertionError(asset);
        }
        if (OpeningStory.Beat.RESCUE_LOWER.cut != OpeningStory.Cut.LOWER_ROPE
                || OpeningStory.Beat.RESCUE_WARNING.cut != OpeningStory.Cut.ROPE_DRIFT
                || OpeningStory.Beat.RESCUE_QUESTION.cut != OpeningStory.Cut.ROPE_DRIFT
                || OpeningStory.Beat.PULL_SUGGEST.cut != OpeningStory.Cut.ROPE_DRIFT
                || OpeningStory.Beat.PULL_CLEAR.cut != OpeningStory.Cut.ROPE_LIFT)
            throw new AssertionError("Rope state reverted during rescue");
        System.out.println("PASS: 26 bridge scene assets checked for each repair choice; no gate overlay; ordered rope states");
    }
}
