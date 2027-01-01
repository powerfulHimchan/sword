package com.powerfulhimchan.sword;

import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

/** Every enumerated 2A cart-ending context continues through scene 26; no 2B/B-only facts imported. */
final class RoadTest {
    private static int starts, endings, restores;
    private static final EnumSet<Beat> all = EnumSet.noneOf(Beat.class);

    static void from(OpeningStory previous) {
        assert previous.beat == ROAD_END && previous.exitChoice == ExitChoice.CART;
        assert previous.roadChoice == RoadChoice.UNRECORDED;
        starts++;
        for (RoadChoice answer : RoadChoice.values()) {
            if (answer == RoadChoice.UNRECORDED) continue;
            OpeningStory s = OpeningRoutesTest.resume(previous);
            EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
            while (true) {
                Beat b = s.beat;
                assert b.isRoadChapter() && !b.isRiverChapter() && path.add(b) : b;
                assert s.currentCut() != null && !s.dialogue().isBlank();
                assert s.exitChoice == ExitChoice.CART && s.cellarChoice == previous.cellarChoice;
                assert s.liftOutcome == previous.liftOutcome && s.struggleOutcome == previous.struggleOutcome;
                assert s.entryClue() == previous.entryClue() && s.repair == previous.repair;
                assert s.entryChoice == previous.entryChoice && s.emberOutcome == previous.emberOutcome;
                assert s.riverChoice == RiverChoice.UNRECORDED && s.landingChoice == LandingChoice.NONE;
                // Names introduced in other routes and clues obtained there cannot be used here.
                for (String other : new String[]{"소담", "연우", "김 대원", "다섯 꽃잎", "나루지기", "도장"})
                    assert !s.dialogue().contains(other) : b + " leaked " + other;
                assert b.hasChoices() == (b == ROAD_PICK);
                assert b.timeLimitMs() == (b == ROAD_PICK ? 5000 : 0);
                assert b.action() == null;
                OpeningStory copy = OpeningRoutesTest.resume(s);
                assert copy.beat == b && copy.roadChoice == s.roadChoice;
                assert copy.currentCut() == s.currentCut() && copy.dialogue().equals(s.dialogue());
                restores++;
                if (b.isScene26End()) break;
                if (b == ROAD_PICK) {
                    s.chooseRoad(answer);
                    s.chooseRoad(RoadChoice.TIMEOUT);
                    assert s.roadChoice == answer && s.beat == answer.result;
                } else s.beat = b.next(s);
                s = OpeningRoutesTest.resume(s);
            }
            assert s.beat == switch (answer) {
                case FOLLOW -> ROAD_FOLLOW_END;
                case LISTEN -> ROAD_LISTEN_END;
                case TIMEOUT -> ROAD_MISSED_END;
                default -> throw new AssertionError();
            };
            assert path.contains(ROAD_KEY_CHECK) == (previous.cellarChoice == CellarChoice.CLOTH);
            assert path.contains(ROAD_TURN_RIGHT) == (answer == RoadChoice.FOLLOW);
            assert path.contains(ROAD_HEARD) == (answer == RoadChoice.LISTEN);
            assert path.contains(ROAD_MISSED_HIDE) == (answer == RoadChoice.TIMEOUT);
            assert !s.beat.isEnding() && s.beat.next(s).isHoldScene();
            HoldTest.from(s);
            OpeningStory back = OpeningRoutesTest.resume(s);
            assert back.previousChoice() == ROAD_PICK && back.rewindChoice();
            assert back.beat == ROAD_PICK && back.roadChoice == RoadChoice.UNRECORDED;
            assert back.exitChoice == ExitChoice.CART && back.cellarChoice == previous.cellarChoice
                    && back.liftOutcome == previous.liftOutcome && back.struggleOutcome == previous.struggleOutcome;
            assert back.rewindChoice() && back.beat == EXIT_CHOICE;
            assert back.exitChoice == ExitChoice.UNRECORDED;
            back.chooseExit(ExitChoice.DISGUISE);
            while (back.beat != MASK_END) {
                assert !back.beat.isRoadChapter();
                back.beat = back.beat.next(back);
            }
            assert back.beat == MASK_END && back.roadChoice == RoadChoice.UNRECORDED;
            s.restart();
            assert s.roadChoice == RoadChoice.UNRECORDED;
            all.addAll(path);
            endings++;
        }
    }

    static void verify() {
        assert starts == 26 * 3 * 2 : starts;
        assert endings == starts * 3 : endings;
        EnumSet<Beat> missing = EnumSet.range(ROAD_HALT, ROAD_MISSED_END);
        missing.removeAll(all);
        assert missing.isEmpty() : missing;
        assert !MASK_END.isEnding() && !SEEN_END.isEnding();
        for (boolean key : new boolean[]{true, false}) {
            OpeningStory preview = new OpeningStory(PROLOGUE_RIVER, Repair.NONE, PostChoice.UNRECORDED,
                    DikeChoice.UNRECORDED, StorehouseChoice.UNRECORDED);
            preview.previewRoad(key);
            assert preview.beat == ROAD_HALT && preview.exitChoice == ExitChoice.CART;
            assert preview.cellarChoice == (key ? CellarChoice.CLOTH : CellarChoice.FOLLOW);
            assert preview.alarmChoice == AlarmChoice.WAREHOUSE && preview.roadChoice == RoadChoice.UNRECORDED;
            assert preview.rewindChoice() && preview.beat == EXIT_CHOICE;
            assert preview.rewindChoice() && preview.beat == CELLAR_CHOICE;
        }
        HoldTest.verify();
        System.out.printf("PASS scene 26: %d 2A cart contexts, %d results, %d restore checks, %d beats; no other-route knowledge, rewind%n", starts,endings,restores,all.size());
    }
}
