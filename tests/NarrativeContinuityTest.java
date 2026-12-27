package com.powerfulhimchan.sword;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

/** Follow actual early choices and inspect the later branch's story/visual consequences. */
public final class NarrativeContinuityTest {
    private static int paths;

    private static void checkRoute(Repair repair, PostChoice post, DikeChoice dike,
                                   StorehouseChoice warehouse, RescueChoice rescue, boolean success) {
        OpeningStory story = new OpeningStory(DIKE_CHOICE, repair, post, DikeChoice.UNRECORDED,
                StorehouseChoice.UNRECORDED);
        story.chooseAtDike(dike == DikeChoice.VILLAGE);
        EnumSet<Beat> visited = EnumSet.noneOf(Beat.class);
        boolean hurt = warehouse == StorehouseChoice.WINDOW;
        while (story.beat != OFFICE_TURN) {
            Beat beat = story.beat;
            assert visited.add(beat) : beat;
            if (beat == GO_DIRECTIONS || beat == GO_LAMP || beat == GO_AHEAD) {
                assert story.jaeiHurt() == hurt;
                assert story.currentCut() == (hurt ? Cut.PASS_LANTERN_HURT : Cut.PASS_LANTERN);
                if (beat == GO_LAMP) assert story.dialogue().contains("다치지 않은 오른손") == hurt;
                OpeningStory copy = OpeningRoutesTest.resume(story);
                assert copy.currentCut() == story.currentCut() && copy.dialogue().equals(story.dialogue());
            }
            if (beat == STOREHOUSE_CHOICE) {
                assert dike == DikeChoice.BRIDGE;
                story.chooseAtStorehouse(warehouse);
            } else if (beat == RESCUE_CHOICE) story.chooseRescue(rescue);
            else if (beat.action() != null) story.finishAction(beat, success);
            else {
                assert !beat.hasChoices() && !beat.isEnding() : beat;
                story.beat = beat.next(story);
            }
        }
        assert visited.contains(GO_LAMP) && visited.contains(HAUL_TEST);
        assert visited.contains(WINDOW_SCRATCH) == hurt;
        assert story.hasBlanket() == !hurt;
        // Retain the same injury state through later chapter B checkpoints,
        // including a saved/reloaded card, not just the initial rescue cut.
        for (Beat later : new Beat[]{LIST_TOWEL, LIST_BACK, SCRAP_DESK, SCRAP_HERE}) {
            OpeningStory saved = OpeningRoutesTest.resume(story);
            saved.beat = later;
            assert saved.jaeiHurt() == hurt;
            if (later == LIST_TOWEL) assert saved.dialogue().contains("아까 다친 왼손") == hurt;
            if (later == LIST_BACK) assert saved.currentCut() == (hurt ? Cut.LIST_JAEI_HURT : Cut.LIST_JAEI);
            if (later == SCRAP_DESK || later == SCRAP_HERE)
                assert saved.currentCut() == (hurt ? Cut.PAPER_DESK_HURT : Cut.PAPER_DESK);
            OpeningStory reloaded = OpeningRoutesTest.resume(saved);
            assert reloaded.currentCut() == saved.currentCut() && reloaded.dialogue().equals(saved.dialogue());
        }
        assert story.rewindChoice() && story.beat == RESCUE_CHOICE && story.jaeiHurt() == hurt;
        assert story.rewindChoice();
        assert story.beat == (dike == DikeChoice.BRIDGE ? STOREHOUSE_CHOICE : DIKE_CHOICE);
        assert !story.jaeiHurt();
        paths++;
    }

    public static void main(String[] args) throws Exception {
        if (!NarrativeContinuityTest.class.desiredAssertionStatus()) throw new IllegalStateException("Run with -ea");
        for (Repair repair : new Repair[]{Repair.GRIP, Repair.SCABBARD})
            for (PostChoice post : new PostChoice[]{PostChoice.WAIT, PostChoice.STAIRS})
                for (RescueChoice rescue : new RescueChoice[]{RescueChoice.THROW, RescueChoice.UPSTREAM, RescueChoice.TIMEOUT})
                    for (boolean success : new boolean[]{true,false}) {
                        checkRoute(repair,post,DikeChoice.BRIDGE,StorehouseChoice.WINDOW,rescue,success);
                        checkRoute(repair,post,DikeChoice.BRIDGE,StorehouseChoice.DOOR,rescue,success);
                        checkRoute(repair,post,DikeChoice.VILLAGE,StorehouseChoice.UNRECORDED,rescue,success);
                    }
        assert paths == 72;
        for (String asset : new String[]{"key-runner.webp", "shed-rescued.webp", "trail-help-way.webp",
                "trail-boat-block.webp", "pass-lantern-hurt.webp", "list-jaei-hurt.webp", "paper-desk-hurt.webp",
                "river-meeting-bundle.webp"}) assert Files.isRegularFile(Path.of("app/src/main/assets",asset));
        assert CHASE_NEAR.cut == Cut.TRAIL_BOAT_BLOCK && CHASE_SHOUT.cut == Cut.TRAIL_BOAT_BLOCK;
        assert CHASE_HELP.cut == Cut.TRAIL_HELP_WAY;
        assert HIDDEN_ROOM.dialogue.contains("불씨가 남아");
        assert CELLAR_ROOM.dialogue.contains("바닥");
        assert DAWN.dialogue.contains("한참 남은");
        System.out.println("PASS "+paths+" actual rescue routes, later injury/prop continuity, restore and rewind");
    }
}
