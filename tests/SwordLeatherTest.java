package com.powerfulhimchan.sword;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Cut.*;

public final class SwordLeatherTest {
    private static final Path ASSETS = Path.of("app/src/main/assets");

    private static String checkVisible(Cut cut, Repair repair) {
        String asset = SwordLeather.artwork(cut, repair);
        assert SwordLeather.isFullRepairArtwork(asset) : cut + " " + repair;
        assert asset.equals("repair/" + cut.asset.replace(".webp", repair == Repair.GRIP
                ? "-grip.webp" : "-scabbard.webp")) : asset;
        assert Files.isRegularFile(ASSETS.resolve(asset)) : asset;
        // The complete painting already includes the gate, so it must not receive another overlay.
        assert BridgeGatePlacement.forArtwork(cut, asset) == null : cut;
        return asset;
    }

    public static void main(String[] args) throws Exception {
        if (!SwordLeatherTest.class.desiredAssertionStatus()) throw new IllegalStateException("Run with -ea");
        OpeningStory story = new OpeningStory(Beat.CHOICE, Repair.NONE, PostChoice.UNRECORDED,
                DikeChoice.UNRECORDED, StorehouseChoice.UNRECORDED);
        for (Repair repair : new Repair[]{Repair.GRIP, Repair.SCABBARD}) {
            assert SwordLeather.artwork(story.currentCut(), story.repair).equals(story.currentCut().asset);
            story.choose(repair);
            // Every lantern approach is its own full painting, even if the character stays seated.
            Set<String> seated = new HashSet<>();
            for (Cut cut : new Cut[]{GUARD_POST_WAIT, GUARD_POST_LIGHT, GUARD_POST_PATH, GUARD_POST_CLIMB, GUARD_POST_MEET}) {
                assert seated.add(checkVisible(cut, repair));
            }
            checkVisible(story.currentCut(), repair);
            story.beat = story.beat.next(story);
            assert story.currentCut() == MINU_LEAVES;
            story = OpeningRoutesTest.resume(story);
            assert story.repair == repair;
            for (Cut cut : new Cut[]{MINU_LEAVES, GUARD_POST, GUARD_POST_WAIT, BRIDGE_MINU_ARRIVES,
                    BRIDGE_SECOND_LIGHT, BRIDGE_HANDOFF, BRIDGE_SWORD_TRANSFER, BRIDGE_LISTEN,
                    BRIDGE_LANTERN_SEARCH, BRIDGE_BOTH_LIGHTS, LOWER_ROPE, ROPE_PULL, LAMP_SWITCH,
                    MINU_THROW, MINU_THROW_HIGH, HURT_THROW, CAPTAIN_THROW, UPSTREAM, UPSTREAM_DROP, EMBER_PARRY}) {
                checkVisible(cut, story.repair);
            }
            assert story.rewindChoice() && story.beat == Beat.CHOICE && story.repair == Repair.NONE;
        }
        for (Cut cut : new Cut[]{GUARD_POST_STAIRS, FLOODED_STAIR_BEND, FLOODED_STAIRS_MEET}) {
            checkVisible(cut, Repair.GRIP);
            assert SwordLeather.artwork(cut, Repair.SCABBARD).equals(cut.asset);
        }
        Set<String> variants = new HashSet<>();
        int grip = 0, scabbard = 0;
        for (Cut cut : Cut.values()) {
            assert SwordLeather.artwork(cut, Repair.NONE).equals(cut.asset);
            for (Repair repair : new Repair[]{Repair.GRIP, Repair.SCABBARD}) {
                String asset = SwordLeather.artwork(cut, repair);
                if (asset.equals(cut.asset)) continue;
                assert variants.add(checkVisible(cut, repair)) : asset;
                if (repair == Repair.GRIP) grip++;
                else scabbard++;
            }
        }
        assert grip == 51 && scabbard == 48 : grip + "/" + scabbard;
        try (var files = Files.list(ASSETS.resolve("repair"))) {
            Set<String> actual = files.map(ASSETS::relativize).map(Path::toString).collect(Collectors.toSet());
            assert actual.equals(variants) : "Unreachable or missing complete paintings";
        }
        assert !Files.exists(ASSETS.resolve("leather-wrap.png"));
        assert !Files.exists(ASSETS.resolve("leather-knot.png"));
        for (Cut cut : new Cut[]{LOWER_ROPE, UPSTREAM, UPSTREAM_DROP, CAPTAIN_THROW, HAUL}) {
            assert BridgeGatePlacement.forArtwork(cut, cut.asset) == null : cut;
        }
        // The hurt and flooded storehouse branches cannot coincide.
        for (StorehouseChoice door : StorehouseChoice.values()) {
            OpeningStory route = new OpeningStory(Beat.THROW_ARC, Repair.GRIP, PostChoice.WAIT, DikeChoice.BRIDGE, door);
            assert route.currentCut() == (door == StorehouseChoice.WINDOW ? HURT_THROW
                    : door == StorehouseChoice.DOOR ? MINU_THROW_HIGH : MINU_THROW);
            assert !(route.jaeiHurt() && route.ledgeFlooded());
        }
        assert Beat.LOOP_NEAR.cut == LOOP_BOAT_BOUND;
        assert Beat.LOOP_SOON.cut == LOOP_BOAT_BOUND;
        assert Beat.LOOP_WARN.cut == LOOP_BOAT_BOUND;
        assert Beat.LOOP_DONE.cut == LOOP_BOAT;
        assert Beat.LOOP_QUIET.cut == LOOP_BOAT;
        System.out.printf("PASS %d complete repair paintings, branch-specific rope cues, reload and rewind%n", variants.size());
    }
}
