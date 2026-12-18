package com.powerfulhimchan.sword;

import java.util.EnumSet;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;
import static com.powerfulhimchan.sword.OpeningStory.EmberChoice.*;
import static com.powerfulhimchan.sword.OpeningStory.EmberOutcome.*;
import static com.powerfulhimchan.sword.SceneAction.Result.*;

/** Run only scene 19, starting from the six previously saved endpoints. */
public final class EmbersTest {
    private static final EnumSet<Beat> visited = EnumSet.noneOf(Beat.class);
    private static final EnumSet<Beat> endings = EnumSet.noneOf(Beat.class);

    private static OpeningStory load(Beat b, AlleyChoice from, EmberChoice choice, EmberOutcome outcome) {
        OpeningStory s = new OpeningStory(Beat.restore(b.name()), Repair.GRIP, PostChoice.WAIT,
                DikeChoice.VILLAGE, StorehouseChoice.DOOR);
        s.alleyChoice = from;
        s.emberChoice = EmberChoice.valueOf(choice.name());
        s.emberOutcome = EmberOutcome.valueOf(outcome.name());
        return s;
    }

    private static void route(Beat start, AlleyChoice from, EmberChoice choice, EmberOutcome outcome, Beat end) {
        OpeningStory s = load(start, from, UNRECORDED, PENDING);
        assert !start.isEnding();
        s.beat = start.next(s);
        EnumSet<Beat> path = EnumSet.noneOf(Beat.class);
        while (true) {
            Beat b = s.beat;
            assert path.add(b) && b.isWarehouseChapter() : b;
            assert !s.dialogue().isBlank() && s.currentCut() != null;
            assert b.timeLimitMs() == (b == FORK_CHOICE || b == BLADE_CHOICE ? 5000 : 0);
            s = load(b, from, s.emberChoice, s.emberOutcome);
            if (b == end) break;
            assert !b.isEnding();
            if (b.hasChoices()) {
                assert choice.prompt == b && b.next(s) == b;
                s.chooseEmber(choice);
                assert s.beat == choice.result;
            } else if (b.action() != null) {
                assert b.action() == (b == PEEK_TEST ? SceneAction.Kind.SHUTTER : SceneAction.Kind.LEDGER);
                boolean success = outcome == BOOK_SAVED || outcome == NAME_SEEN;
                s.finishAction(b, success);
                s.finishAction(b, !success);
                assert s.emberOutcome == outcome;
            } else s.beat = b.next(s);
        }
        assert s.beat == end && end.next(s) != end && endings.add(end) : s.beat;
        assert s.emberChoice == choice && s.emberOutcome == outcome;
        if (choice != UNRECORDED) {
            assert s.rewindChoice() && s.beat == choice.prompt;
            assert s.emberChoice == UNRECORDED && s.emberOutcome == PENDING && s.alleyChoice == from;
        }
        assert s.rewindChoice() && s.beat == from.prompt && s.emberOutcome == PENDING;
        visited.addAll(path);
    }

    private static void gestures() {
        SceneAction book = new SceneAction(SceneAction.Kind.LEDGER, 0, 0);
        book.tick(0);
        book.pause(1200);
        book = new SceneAction(book.kind, book.progress(), 0);
        book.tick(8000);
        book.drag(.5f, 100, 9799);
        assert book.result() == ACTIVE;
        book.drag(1, 1, 9800);
        assert book.result() == FAILURE;
        book = new SceneAction(book.kind, 0, 0);
        book.tick(0);
        book.drag(1, 100, 2999);
        assert book.result() == SUCCESS;
        book = new SceneAction(book.kind, 0, 0);
        book.tick(0);
        book.tick(3000);
        assert book.result() == FAILURE;
        SceneAction panel = new SceneAction(SceneAction.Kind.SHUTTER, 0, 0);
        panel.drag(1, 2000, 2000);
        assert panel.result() == FAILURE;
        panel = new SceneAction(panel.kind, 0, 0);
        panel.drag(.12f, 100, 100);
        panel.releaseDrag();
        assert panel.position() == 0;
        for (int i = 1; i <= 10; i++) panel.drag(i / 10f, 100, i * 100L);
        assert panel.result() == SUCCESS;
    }

    public static void main(String[] args) {
        if (!EmbersTest.class.desiredAssertionStatus()) throw new IllegalStateException("Run with -ea");
        gestures();
        route(RECORD_CHASE, AlleyChoice.POUCH, UNRECORDED, PENDING, KEY_GLANCE);
        route(RECORD_PURSUE, AlleyChoice.WRISTS, UNRECORDED, BOOK_SAVED, DESK_SAVED);
        route(RECORD_PURSUE, AlleyChoice.WRISTS, UNRECORDED, BOOK_SCORCHED, DESK_BURNT);
        route(CART_LEDGER, AlleyChoice.WARN, REPORT, PENDING, FORK_REPORT);
        route(CART_LEDGER, AlleyChoice.WARN, SCOUT, PENDING, FORK_SCOUT);
        route(CART_LEDGER, AlleyChoice.WARN, SMOKE, PENDING, FORK_MISSED);
        route(WATCH_FEAR, AlleyChoice.FOLLOW, LEAVE, PENDING, PEEK_LEAVE);
        route(WATCH_FEAR, AlleyChoice.FOLLOW, PEEK, NAME_SEEN, PEEK_SEEN);
        route(WATCH_FEAR, AlleyChoice.FOLLOW, PEEK, DETECTED, PEEK_CAUGHT);
        route(LAMP_LATE, AlleyChoice.DOOR, UNRECORDED, BOOK_SAVED, FLOOR_EXIT);
        route(LAMP_LATE, AlleyChoice.DOOR, UNRECORDED, BOOK_SCORCHED, FLOOR_OUT);
        route(PAGE_WITNESS, AlleyChoice.WINDOW, SHOUT, PENDING, BLADE_TURN);
        route(PAGE_WITNESS, AlleyChoice.WINDOW, OPEN, PENDING, BLADE_TARGET);
        route(PAGE_WITNESS, AlleyChoice.WINDOW, LATE, PENDING, BLADE_LATE);
        assert visited.equals(EnumSet.range(KEY_POINT, BLADE_LATE));
        System.out.println("PASS " + endings.size() + " routes, " + visited.size() + " beats, drag, restore and rewind");
    }
}
