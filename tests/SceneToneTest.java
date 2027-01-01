package com.powerfulhimchan.sword;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public final class SceneToneTest {
    private static final Path ASSETS = Path.of("app/src/main/assets");
    public static void main(String[] args) throws Exception {
        if (!SceneToneTest.class.desiredAssertionStatus()) throw new IllegalStateException("Run with -ea");
        Path index = ASSETS.resolve("scene-tone.tsv");
        SceneTone tone = SceneTone.load(Files.newInputStream(index));
        Set<String> assets;
        try (var stream = Files.walk(ASSETS)) {
            assets = stream.filter(p -> p.toString().endsWith(".webp"))
                    .map(ASSETS::relativize).map(Path::toString).collect(Collectors.toSet());
        }
        Set<String> keys = new HashSet<>();
        for (String line : Files.readAllLines(index)) {
            if (line.startsWith("#") || line.isEmpty()) continue;
            assert keys.add(line.split("\\t")[0]) : line;
        }
        assert keys.equals(assets) : "Every artwork must be calibrated or explicitly protected";
        assert tone.size() == assets.size();
        int changed = 0;
        for (String asset : assets) {
            SceneTone.Grade grade = tone.grade(asset);
            if (!grade.identity()) changed++;
            float[] matrix = grade.matrix();
            assert matrix.length == 20;
            for (float value : matrix) assert Float.isFinite(value);
            assert Arrays.equals(Arrays.copyOfRange(matrix, 15, 20), new float[]{0,0,0,1,0});
            if (asset.startsWith("portraits/")) assert grade.identity() : asset;
            if (asset.startsWith("repair/")) {
                String base = asset.substring("repair/".length()).replace("-grip.webp", ".webp")
                        .replace("-scabbard.webp", ".webp");
                assert Arrays.equals(matrix, tone.grade(base).matrix()) : asset;
            }
        }
        assert changed > 0;
        for (String name : new String[]{"entry-page","entry-ink","entry-slip","record-note","wrapped-grip",
                "bound-scabbard","palm-scratch","ledger-page","false-order"}) {
            String asset = name + ".webp";
            assert assets.contains(asset) : asset;
            assert tone.grade(asset).identity() : asset;
        }
        float[] haul = tone.grade("haul.webp").matrix();
        int frames = 0;
        for (String asset : assets) {
            if (asset.startsWith("effort-haul-")) {
                assert Arrays.equals(tone.grade(asset).matrix(), haul) : asset;
                frames++;
            }
        }
        assert frames >= 5;
        for (String[] pair : new String[][]{
                {"list-jaei", "list-jaei-hurt"}, {"paper-desk", "paper-desk-hurt"},
                {"pass-lantern", "pass-lantern-hurt"}, {"river-meeting", "river-meeting-bundle"}, {"dawn-captain", "dawn-injured"}, {"road-gate", "road-fork"}, {"road-fork", "road-side"}, {"hold-hall", "hold-cell"}, {"hold-hall", "hold-release"}, {"hold-hall", "hold-escape"}, {"hold-hall", "hold-guard"}, {"hold-hall", "hold-escort"}, {"hold-hall", "hold-suspect"}, {"cargo-room", "cargo-depart"}, {"cargo-room", "cargo-empty"}, {"cargo-room", "cargo-late"}, {"cargo-room", "cargo-open"}, {"cargo-room", "cargo-refuge"}, {"anvil-hall", "anvil-pair"}, {"anvil-hall", "anvil-closed"}, {"anvil-hall", "anvil-closed-pair"}, {"anvil-work", "anvil-alone"}, {"anvil-work", "anvil-signal"}, {"anvil-work", "anvil-listen"}, {"outlet-solo", "outlet-pair"}, {"outlet-solo", "outlet-clear"}, {"outlet-solo", "outlet-clear-pair"}, {"outlet-solo", "outlet-dosik-go"}, {"outlet-solo", "outlet-late"}, {"outlet-solo", "outlet-late-pair"}, {"outlet-solo", "outlet-stay"}, {"outlet-yard", "outlet-yard-pair"}, {"passage-yard", "passage-yard-empty"}, {"passage-hall", "passage-hall-empty"}, {"trust-neighbor", "trust-point"}, {"trust-neighbor", "trust-closed"}, {"trust-tag-talk", "trust-tag-clear"}, {"trust-tag-talk", "trust-tag-take"}, {"trust-tag-talk", "trust-tag-one"}, {"trust-tag-talk", "trust-tag-watch"}, {"trust-tag-talk", "trust-tag-empty"}, {"trust-tag-talk", "cross-last-tag"}, {"trust-neighbor", "cross-lantern"}, {"trust-neighbor", "cross-empty"}, {"passage-hall", "cross-porter"}, {"passage-hall", "cross-cell-door"}, {"passage-stairs", "cross-check"}, {"cross-right", "turn-cart-load"}, {"cross-right", "turn-cart-follow"}, {"cross-right", "turn-cart-inside"}, {"cross-right", "turn-cart-closed"}, {"cross-market", "turn-guard-wait"}, {"cross-market", "turn-guard-talk"}, {"cross-market", "turn-guard-paper"}, {"cross-market", "turn-guard-follow"}, {"passage-stairs", "turn-stair-wait"}, {"passage-stairs", "turn-stair-admit"}, {"passage-stairs", "turn-stair-block"}, {"passage-hall", "turn-stair-down"}, {"passage-hall", "turn-cell-move"}, {"passage-hall", "turn-cell-follow"}, {"passage-cell", "turn-cell-room"}, {"passage-hall", "turn-cell-lock"}, {"passage-stairs", "lead-stair-clear"}, {"passage-stairs", "lead-stair-store"}, {"passage-stairs", "lead-stair-keeper"}, {"passage-hall", "lead-stair-return"}, {"passage-hall", "lead-cell-key"}, {"passage-hall", "lead-cell-empty"}, {"passage-cell", "lead-cell-peek"}, {"cargo-follow", "lead-cell-follow"}, {"cross-right", "lead-cart-split"}, {"cross-right", "lead-cart-empty"}, {"cross-right", "lead-cart-rear"}, {"cross-right", "lead-cart-yard"}, {"cross-market", "lead-guard-pause"}, {"cross-market", "lead-guard-ask"}, {"cross-market", "lead-guard-post"}, {"cross-market", "lead-guard-empty"}, {"approach-window", "record-peek"}, {"approach-window", "record-hide"}, {"approach-window", "ember-shout"}, {"approach-window", "ember-leave"}, {"approach-window", "ember-shutter"}, {"witness-secret", "cellar-room"}, {"cellar-room", "cellar-hatch-choice"}, {"gone-names-1", "gone-names-2"}, {"call-trial-1", "call-trial-2"}, {"call-trial-2", "call-trial-3"}, {"gone-hide-1", "gone-hide-2"}, {"gone-hide-3", "gone-hide-4"}, {"gone-hide-5", "gone-hide-6"}}) {
            assert assets.contains(pair[0] + ".webp") && assets.contains(pair[1] + ".webp");
            assert Arrays.equals(tone.grade(pair[0] + ".webp").matrix(),
                    tone.grade(pair[1] + ".webp").matrix()) : Arrays.toString(pair);
        }
        for (String asset : assets) {
            String base = (asset.startsWith("transfer-cart-") || asset.startsWith("depart-cart-") || asset.startsWith("finale-cart-")) ? "cross-right.webp"
                    : (asset.startsWith("transfer-note-") || asset.startsWith("depart-note-") || asset.startsWith("finale-note-")) ? "cross-market.webp"
                    : (asset.startsWith("transfer-office-") || asset.startsWith("depart-office-") || asset.startsWith("finale-office-")) ? "cargo-follow.webp"
                    : (asset.startsWith("transfer-escort-") || asset.startsWith("depart-escort-") || asset.startsWith("finale-elder-") || asset.startsWith("finale-gate-")) ? "passage-hall.webp" : null;
            if (base != null) assert Arrays.equals(tone.grade(asset).matrix(), tone.grade(base).matrix()) : asset;
        }
        assert tone.grade("unknown.webp").identity();
        System.out.printf("PASS %d artwork grades (%d corrected), preserved evidence, matched repair variants and %d haul frames%n", assets.size(), changed, frames);
    }
}
