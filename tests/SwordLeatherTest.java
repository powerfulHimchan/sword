package com.powerfulhimchan.sword;

import java.nio.file.Files;
import java.nio.file.Path;

import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Cut.*;

public final class SwordLeatherTest {
    private static void checkVisible(Cut cut, Repair repair) {
        SwordLeather detail = SwordLeather.forCut(cut, repair);
        assert detail != null : cut;
        assert detail.asset.equals(repair == Repair.GRIP ? "leather-wrap.png" : "leather-knot.png") : cut;
        assert Files.isRegularFile(Path.of("app/src/main/assets", detail.asset)) : detail.asset;
        double r = Math.hypot(detail.width, detail.height) / 2;
        assert r > 0 && detail.x >= r && detail.x <= 480 - r
                && detail.y >= r && detail.y <= 480 - r : cut;
        if (repair == Repair.SCABBARD) assert detail.degrees == 0 : cut;
    }

    public static void main(String[] args) {
        if (!SwordLeatherTest.class.desiredAssertionStatus()) throw new IllegalStateException("Run with -ea");
        OpeningStory story = new OpeningStory(Beat.CHOICE, Repair.NONE, PostChoice.UNRECORDED,
                DikeChoice.UNRECORDED, StorehouseChoice.UNRECORDED);
        for (Repair repair : new Repair[]{Repair.GRIP, Repair.SCABBARD}) {
            assert SwordLeather.forCut(story.currentCut(), story.repair) == null;
            story.choose(repair);
            // The sitting pose and sword are fixed while the lantern approaches.
            SwordLeather seated = SwordLeather.forCut(GUARD_POST_WAIT, repair);
            for (Cut cut : new Cut[]{GUARD_POST_LIGHT, GUARD_POST_PATH, GUARD_POST_CLIMB, GUARD_POST_MEET}) {
                checkVisible(cut, repair);
                SwordLeather next = SwordLeather.forCut(cut, repair);
                assert seated.x == next.x && seated.y == next.y && seated.degrees == next.degrees
                        && seated.width == next.width && seated.height == next.height : cut;
            }
            checkVisible(story.currentCut(), repair);
            story.beat = story.beat.next(story);
            assert story.currentCut() == MINU_LEAVES;
            story = OpeningRoutesTest.resume(story);
            assert story.repair == repair;
            for (Cut cut : new Cut[]{MINU_LEAVES, GUARD_POST, GUARD_POST_WAIT, BRIDGE_MINU_ARRIVES,
                    BRIDGE_SECOND_LIGHT, BRIDGE_HANDOFF, BRIDGE_SWORD_TRANSFER, BRIDGE_LISTEN,
                    BRIDGE_LANTERN_SEARCH, BRIDGE_BOTH_LIGHTS, ROPE_PULL}) {
                checkVisible(cut, story.repair);
            }
            assert story.rewindChoice() && story.beat == Beat.CHOICE && story.repair == Repair.NONE;
        }
        assert SwordLeather.forCut(LOWER_ROPE, Repair.SCABBARD) == null;
        assert SwordLeather.forCut(LAMP_SWITCH, Repair.GRIP) == null;
        int count = 0;
        for (Cut cut : Cut.values()) {
            assert SwordLeather.forCut(cut, Repair.NONE) == null;
            boolean visible = false;
            for (Repair repair : new Repair[]{Repair.GRIP, Repair.SCABBARD}) {
                if (SwordLeather.forCut(cut, repair) == null) continue;
                checkVisible(cut, repair);
                visible = true;
            }
            if (visible) count++;
        }
        System.out.printf("PASS leather artwork for %d cuts, reload and rewind%n", count);
    }
}
