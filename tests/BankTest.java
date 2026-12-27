package com.powerfulhimchan.sword;

import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;
import static com.powerfulhimchan.sword.SceneAction.Kind;
import static com.powerfulhimchan.sword.SceneAction.Passenger;
import static com.powerfulhimchan.sword.SceneAction.Result.*;

/** Called by RiverTest from every saved result at the end of scene 15. */
final class BankTest {
    private static final EnumSet<Beat> visited = EnumSet.noneOf(Beat.class);
    private static int routes;

    static void continueSave(OpeningStory start) {
        Beat prompt = switch (start.riverChoice) {
            case FREE -> SODAM_CHOICE;
            case HIDE -> REED_CHOICE;
            case TIMEOUT -> PIER_CHOICE;
            default -> throw new AssertionError();
        };
        for (BankChoice pick : BankChoice.values()) {
            if (pick.prompt != prompt && pick != BankChoice.TIMEOUT) continue;
            route(OpeningRoutesTest.resume(start), prompt, pick, true);
            if (prompt != PIER_CHOICE || pick == BankChoice.ESCAPE) {
                route(OpeningRoutesTest.resume(start), prompt, pick, false);
            }
        }
    }

    private static void route(OpeningStory story, Beat prompt, BankChoice pick, boolean win) {
        EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
        story.beat = story.beat.next(story);
        while (true) {
            Beat b = story.beat;
            assert path.add(b) && b.isRiverChapter() && !b.isWarehouseChapter() : b;
            assert !story.dialogue().isBlank() && story.currentCut() != null : b;
            assert b.hasChoices() == (b == prompt) && b.timeLimitMs() == (b == prompt ? 5000 : 0) : b;
            if (b.speaker == Speaker.SODAM) assert path.contains(SODAM_REPLY);
            if (b == SODAM_REPLY) assert b.speaker == Speaker.RIVER_GIRL;
            if (b == SODAM_MEMORY) {
                // Both initial routes met Jaei at the dike before the sword was delivered.
                assert story.currentCut() == Cut.DIKE_PATH && story.dialogue().contains("둑길");
                assert SwordLeather.isFullRepairArtwork(SwordLeather.artwork(story.currentCut(), story.repair));
            }
            if (b == CART_JAM) assert story.dialogue().contains("기다리고 있었다");
            if (b == LOG_TEST) assert path.contains(LOG_FIELDS) && path.contains(LOG_GUARDS) && path.contains(LOG_REASON);
            if (b == LOG_MINE) assert story.bankOutcome == BankOutcome.READ;
            OpeningStory copy = OpeningRoutesTest.resume(story);
            assert copy.beat == b && copy.bankOutcome == story.bankOutcome && copy.bankChoice == story.bankChoice;
            assert copy.dialogue().equals(story.dialogue()) && b.next(copy) == b.next(story);
            story = copy;
            if (b.next(story).ordinal() > PIER_BOUND.ordinal()) break;
            if (b.action() != null) {
                assert b.next(story) == b;
                story.finishAction(b, win);
                Beat after = story.beat;
                story.finishAction(b, !win);
                assert story.beat == after;
            } else if (b == prompt) {
                assert story.previousChoice() == RIVER_CHOICE;
                story.chooseBank(prompt, prompt == PIER_CHOICE ? BankChoice.BOAT : BankChoice.ACCEPT);
                assert story.beat == prompt && story.bankChoice == BankChoice.UNRECORDED;
                story.chooseBank(prompt, pick);
                story.chooseBank(prompt, BankChoice.TIMEOUT);
                assert story.bankChoice == pick;
            } else {
                story.beat = b.next(story);
            }
        }
        boolean timedOut = pick == BankChoice.TIMEOUT;
        assert story.beat == switch (pick) {
            case WAREHOUSE -> SODAM_TRAIL;
            case BOATMAN -> SODAM_TO_ROAD;
            case DIKE -> REED_CHASE;
            case BOAT -> story.boatChoice == BoatChoice.SECURE ? REED_FOUND : REED_GONE;
            case ACCEPT -> PIER_BOARD;
            case ESCAPE -> win ? PIER_LOOSE : PIER_BOUND;
            case TIMEOUT -> prompt == PIER_CHOICE ? PIER_BOUND : prompt == REED_CHOICE ? REED_TIMEOUT
                    : win ? SODAM_TOGETHER : SODAM_SEPARATED;
            default -> throw new AssertionError();
        } : story.beat;
        if (prompt == REED_CHOICE) {
            assert path.contains(REED_TIED) == (story.boatChoice == BoatChoice.SECURE);
            assert path.contains(REED_UNKNOWN) == (story.duty == Duty.WHEEL);
            assert path.contains(REED_ADRIFT) == (story.duty == Duty.LANDING && !story.canCrossByBoat());
            assert path.contains(LOG_MINE) == win && path.contains(LOG_MISS) != win;
            assert story.bankOutcome == (win ? BankOutcome.READ : BankOutcome.MISSED);
        } else if (prompt == SODAM_CHOICE) {
            assert path.contains(SODAM_NEAR) != win && path.contains(SODAM_FAR) == win;
            assert story.bankOutcome == (win ? BankOutcome.BLOCKED : BankOutcome.JAMMED);
        } else {
            assert path.contains(PIER_LATE) == timedOut;
            assert path.contains(PIER_TEST) == (pick == BankChoice.ESCAPE);
            assert story.bankOutcome == (pick != BankChoice.ESCAPE ? BankOutcome.PENDING
                    : win ? BankOutcome.ESCAPED : BankOutcome.CAUGHT);
        }
        assert !story.beat.isEnding() && story.beat.next(story) != story.beat;
        WhistleTest.continueSave(story);
        OpeningStory undo = OpeningRoutesTest.resume(story);
        assert undo.rewindChoice() && undo.beat == prompt && undo.bankChoice == BankChoice.UNRECORDED;
        assert undo.bankOutcome == (prompt == PIER_CHOICE ? BankOutcome.PENDING : story.bankOutcome);
        assert undo.rewindChoice() && undo.beat == RIVER_CHOICE && undo.bankOutcome == BankOutcome.PENDING;
        assert undo.riverChoice == RiverChoice.UNRECORDED && undo.previousChoice() == ALARM_CHOICE;
        story.restart();
        assert story.bankChoice == BankChoice.UNRECORDED && story.bankOutcome == BankOutcome.PENDING;
        visited.addAll(path);
        routes++;
    }

    private static SceneAction restore(SceneAction action, long pause, long now) {
        action.pause(pause);
        SceneAction copy = new SceneAction(action.kind, action.progress(), action.grace(), action.strokes(),
                action.elapsedMs(), action.wrongRow());
        copy.tick(now);
        return copy;
    }

    static void verify() {
        WhistleTest.verify();
        EnumSet<Beat> missing = EnumSet.range(CART_ALLEY, PIER_BOUND);
        missing.removeAll(visited);
        assert missing.isEmpty() && routes == 320 : missing;
        SceneAction cart = new SceneAction(Kind.CART, 0, 0);
        cart.tick(0);
        cart.pull(100);
        cart.tick(1000);
        assert cart.progress() == 0 && cart.result() == ACTIVE;
        cart = restore(cart, 1500, 6000);
        cart.tick(8499);
        assert cart.result() == ACTIVE;
        cart.pull(8500);
        assert cart.result() == FAILURE;
        cart = new SceneAction(Kind.CART, 0, 0);
        for (int i = 0; i < 9; i++) cart.pull(i * 135);
        assert cart.result() == SUCCESS;
        SceneAction book = new SceneAction(Kind.MANIFEST, 0, 0);
        book.tick(100);
        book.inspectPassenger(Passenger.JAEI, 1100);
        book = restore(book, 2100, 9000);
        assert book.wrongRow() == Passenger.JAEI && book.elapsedMs() == 2000;
        book.inspectPassenger(Passenger.MINU, 11999);
        assert book.result() == SUCCESS;
        book = new SceneAction(Kind.MANIFEST, 0, 0);
        book.tick(0);
        book.inspectPassenger(Passenger.MINU, 5000);
        assert book.result() == FAILURE;
        book = new SceneAction(Kind.MANIFEST, 0, 0);
        book.inspectPassenger(Passenger.GILSU, 0);
        book.inspectPassenger(Passenger.JAEI, 50);
        book.inspectPassenger(Passenger.MINU, 100);
        assert book.result() == FAILURE;
        System.out.println("PASS scene 16: " + routes + " paths, " + visited.size() + " beats, cart and manifest");
    }
}
