package com.powerfulhimchan.sword;

import java.util.EnumSet;

import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

// Run with assertions enabled, alongside SceneActionTest.
public final class OpeningRoutesTest {
    private static final EnumSet<Beat> visited = EnumSet.noneOf(Beat.class);

    private static OpeningStory resume(OpeningStory s) {
        OpeningStory copy = new OpeningStory(Beat.restore(s.beat.name()), s.repair, s.postChoice,
                s.dikeChoice, s.storehouseChoice);
        copy.rescueChoice = s.rescueChoice;
        copy.officeChoice = s.officeChoice;
        copy.duty = s.duty;
        copy.gateChoice = s.gateChoice;
        copy.boatChoice = s.boatChoice;
        copy.junctionChoice = s.junctionChoice;
        copy.paperChoice = s.paperChoice;
        return copy;
    }

    private static int walk(OpeningStory s, EnumSet<Beat> path, int actions) {
        while (true) {
            Beat b = s.beat;
            assert path.add(b) : b;
            visited.add(b);
            assert !s.dialogue().isBlank() : b;
            if (b == TRACK_TEST) assert s.currentCut() == Cut.TRACK_HEEL;
            if (b == CARRY_REST) assert s.currentCut() == (s.lowerStreetFlooded()
                    ? Cut.CARRY_START_HIGH : Cut.CARRY_START);
            if (b == CARRY_RECOVER) assert s.currentCut() == (s.lowerStreetFlooded()
                    ? Cut.CARRY_FLOODED : Cut.CARRY_ELDER);
            if (b == FIX_ASSIST) assert s.currentCut() == (!s.keeperInjured()
                    ? Cut.HOLD_KEEPER : s.jaeiHurt() ? Cut.HOLD_LAMP : Cut.HOLD_JAEI);
            if (b.isEnding()) {
                boolean post = s.junctionChoice == JunctionChoice.POST;
                boolean take = s.paperChoice == PaperChoice.TAKE;
                boolean follow = s.paperChoice == PaperChoice.FOLLOW;
                boolean late = s.paperChoice == PaperChoice.TIMEOUT;
                assert actions == (take ? 3 : 4) && path.contains(STORE_DUCK) && path.contains(PAPER_CHOICE);
                assert path.contains(SIGNAL_HEEL) == post && path.contains(SIGNAL_DOOR) == !post;
                assert path.contains(SIGNAL_NAME) == post && path.contains(SIGNAL_ALONE) == !post;
                assert s.paperChoice != PaperChoice.UNRECORDED;
                assert path.contains(TAKE_RUN) == take && path.contains(TAKE_OPEN) == take;
                assert path.contains(FOLLOW_TRAIL) == follow && path.contains(SMITH_TEST) == follow;
                assert path.contains(LATE_BUNDLE) == late && path.contains(CASE_TEST) == late;
                assert path.contains(LETTER_TREE) == (take && path.contains(BOAT_FOREST));
                assert path.contains(LETTER_RIVER) == (take && !path.contains(BOAT_FOREST));
                assert path.contains(REPORT_CALL) == (take && post);
                assert path.contains(REPORT_GUARD) == (take && !post);
                assert (b == REPORT_RUSH_CAPTAIN) == (take && post);
                assert (b == REPORT_RUSH_GUARD) == (take && !post);
                assert path.contains(CASE_COPY) == (late && post);
                assert path.contains(CASE_THEFT) == (late && !post);
                assert (b == TICKET_ASK) == late && path.contains(TICKET_READ) == late;
                assert (b == SMITH_NOD || b == SMITH_CONFUSED) == follow;
                assert path.contains(SMITH_HUSH) == (b == SMITH_NOD);
                assert path.contains(SMITH_GRAB) == (b == SMITH_CONFUSED);
                assert path.contains(DRAFT_WARNING) == post && path.contains(CROWD_GO) == !post;
                assert path.contains(POST_LEAVE) == post && path.contains(VILLAGE_LEAVE) == !post;
                assert path.contains(STORE_CAPTAIN) == post && path.contains(STORE_GUARD) == !post;
                assert path.contains(STORE_DRAFT) == post && path.contains(STORE_WITNESS) == !post;
                boolean usedWindow = s.storehouseChoice == StorehouseChoice.WINDOW;
                assert path.contains(STORE_TRY_PUSH) == usedWindow;
                assert path.contains(STORE_TRY_LIFT) == !usedWindow;
                assert path.contains(STORE_CLARIFY) && path.contains(STORE_HERE);
                assert path.contains(STORE_BACK) && path.contains(STORE_TURN);
                assert path.contains(HAUL_GRIP) != path.contains(HAUL_READY);
                assert path.contains(FIX_HIT) != path.contains(FIX_AGAIN);
                assert (path.contains(TRACK_FOUND) != path.contains(TRACK_REALIZE)) == post;
                assert (path.contains(CARRY_DONE) != path.contains(CARRY_RECOVER)) == !post;
                return 1;
            }
            if (b.action() != null || b.hasChoices()) {
                assert b.next(s) == b;
                int paths = 0;
                int count = b == CASE_TEST ? 1 : b.timeLimitMs() > 0 ? 3 : 2;
                for (int i = 0; i < count; i++) {
                    OpeningStory next = resume(s);
                    boolean first = i == 0;
                    switch (b) {
                        case CHOICE -> next.choose(first ? Repair.GRIP : Repair.SCABBARD);
                        case POST_CHOICE -> next.chooseAtPost(first);
                        case DIKE_CHOICE -> next.chooseAtDike(first);
                        case STOREHOUSE_CHOICE -> next.chooseAtStorehouse(first ? StorehouseChoice.WINDOW : StorehouseChoice.DOOR);
                        case RESCUE_CHOICE -> next.chooseRescue(first ? RescueChoice.THROW : i == 1 ? RescueChoice.UPSTREAM : RescueChoice.TIMEOUT);
                        case OFFICE_CHOICE -> next.chooseAtOffice(first ? OfficeChoice.CHASE : OfficeChoice.FREE_KEEPER);
                        case DUTY_CHOICE -> next.chooseDuty(first ? Duty.WHEEL : Duty.LANDING);
                        case WIND_CHOICE -> next.chooseGate(first ? GateChoice.LOCK : GateChoice.RAISE);
                        case BOAT_CHOICE -> next.chooseBoat(first ? BoatChoice.SECURE : i == 1 ? BoatChoice.SIGNAL : BoatChoice.TIMEOUT);
                        case PAPER_CHOICE -> {
                            PaperChoice choice = first ? PaperChoice.TAKE : i == 1 ? PaperChoice.FOLLOW : PaperChoice.TIMEOUT;
                            next.choosePaper(choice);
                            next.choosePaper(first ? PaperChoice.TIMEOUT : PaperChoice.TAKE);
                            next = resume(next);
                            assert next.paperChoice == choice;
                        }
                        case JUNCTION_CHOICE -> next.chooseAtJunction(first ? JunctionChoice.POST : JunctionChoice.VILLAGE);
                        default -> {
                            assert b.action() != null;
                            next.finishAction(b, first);
                            Beat result = next.beat;
                            if (b == SMITH_TEST) assert result == (first ? SMITH_CROSS : SMITH_SPOTTED);
                            if (b == CASE_TEST) assert result == CASE_COMPARE;
                            next.finishAction(b, !first);
                            assert result == next.beat && result != b;
                        }
                    }
                    paths += walk(next, path.clone(), actions + (b.action() == null ? 0 : 1));
                }
                return paths;
            }
            if (b == DRAFT_WARNING || b == CROWD_GO || b == STORE_WHERE_REPLY || b == STORE_DUCK
                    || b == TAKE_OPEN || b == FOLLOW_TRAIL || b == LATE_BUNDLE) {
                s = resume(s);
                assert s.beat == b;
            }
            s.beat = b.next(s);
            if (b == STORE_DUCK) assert s.beat == CLOAK_WAIT;
            if (s.beat == TAKE_RUN) {
                assert s.beat.speaker == Speaker.BLACK_CLOAK && s.beat.expression == Expression.ANGRY;
                assert s.dialogue().equals("도망가!");
            }
            if (b == STORE_WHERE_REPLY) {
                assert s.beat == STORE_CLARIFY && s.beat.speaker == Speaker.MINU;
                assert s.beat.expression == Expression.NEUTRAL;
                assert s.dialogue().equals("네. 여기까지 데려다주신 경비대원이 어디로 가셨는지 아시나요?");
                assert s.beat.next(s) == STORE_HERE;
            }
        }
    }

    public static void main(String[] args) {
        if (!OpeningRoutesTest.class.desiredAssertionStatus()) throw new IllegalStateException("Run with -ea");
        OpeningStory opening = new OpeningStory(PROLOGUE_RIVER, Repair.NONE, PostChoice.UNRECORDED,
                DikeChoice.UNRECORDED, StorehouseChoice.UNRECORDED);
        int count = walk(opening, EnumSet.noneOf(Beat.class), 0);
        assert visited.size() == Beat.values().length : EnumSet.complementOf(visited);
        assert count == 23040 : count;
        assert REPORT_CALL.dialogue.equals("대장님! 방금 저쪽으로 뛰어간 사람 보셨어요?");
        assert REPORT_CALL.next(opening) == REPORT_HAT && REPORT_HAT.speaker == Speaker.HYEONGSEO;
        assert REPORT_HAT.next(opening) == REPORT_PASS_NOTE;
        assert REPORT_WHERE.dialogue.equals("만복 아저씨는 지금 어디 계셔?");
        assert REPORT_RUSH_CAPTAIN.dialogue.equals("그 사람이 도망쳤다면 만복 아저씨에게 가고 있을 수도 있어. 서두르자.");
        assert REPORT_WHAT.dialogue.equals("왜 그래? 뭔데?");
        opening.beat = PAPER_CHOICE;
        opening.choosePaper(PaperChoice.TAKE);
        opening.restart();
        assert opening.paperChoice == PaperChoice.UNRECORDED;
        System.out.printf("PASS %d routes, %d beats%n", count, visited.size());
    }
}
