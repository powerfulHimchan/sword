package com.powerfulhimchan.sword;

import java.util.EnumSet;

import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;

// Run with assertions enabled, alongside SceneActionTest.
public final class OpeningRoutesTest {
    private static final EnumSet<Beat> visited = EnumSet.noneOf(Beat.class);

    static OpeningStory resume(OpeningStory s) {
        OpeningStory copy = new OpeningStory(Beat.restore(s.beat.name()), s.repair, s.postChoice,
                s.dikeChoice, s.storehouseChoice);
        copy.rescueChoice = s.rescueChoice;
        copy.officeChoice = s.officeChoice;
        copy.duty = s.duty;
        copy.gateChoice = s.gateChoice;
        copy.boatChoice = s.boatChoice;
        copy.junctionChoice = s.junctionChoice;
        copy.paperChoice = s.paperChoice;
        copy.ledgerChoice = s.ledgerChoice;
        copy.alarmChoice = s.alarmChoice;
        copy.riverChoice = RiverChoice.valueOf(s.riverChoice.name());
        copy.bankChoice = BankChoice.valueOf(s.bankChoice.name());
        copy.bankOutcome = BankOutcome.valueOf(s.bankOutcome.name());
        copy.whistleOutcome = WhistleOutcome.valueOf(s.whistleOutcome.name());
        copy.whistleChoice = WhistleChoice.valueOf(s.whistleChoice.name());
        copy.landingChoice = LandingChoice.valueOf(s.landingChoice.name());
        copy.landingOutcome = LandingOutcome.valueOf(s.landingOutcome.name());
        copy.fireChoice = s.fireChoice;
        copy.fireOutcome = s.fireOutcome;
        copy.escortChoice = s.escortChoice;
        copy.alleyChoice = s.alleyChoice;
        copy.emberChoice = s.emberChoice;
        copy.cellarChoice = CellarChoice.valueOf(s.cellarChoice.name());
        copy.liftOutcome = LiftOutcome.valueOf(s.liftOutcome.name());
        copy.exitChoice = ExitChoice.valueOf(s.exitChoice.name());
        copy.roadChoice = RoadChoice.valueOf(s.roadChoice.name());
        copy.holdChoice = HoldChoice.valueOf(s.holdChoice.name());
        copy.cargoChoice = CargoChoice.valueOf(s.cargoChoice.name());
        copy.anvilChoice = AnvilChoice.valueOf(s.anvilChoice.name());
        copy.outletChoice = OutletChoice.valueOf(s.outletChoice.name());
        copy.passageChoice = PassageChoice.valueOf(s.passageChoice.name());
        copy.trustChoice = TrustChoice.valueOf(s.trustChoice.name());
        copy.crossChoice = CrossChoice.valueOf(s.crossChoice.name());
        copy.leadChoice = LeadChoice.valueOf(s.leadChoice.name());
        copy.turnChoice = TurnChoice.valueOf(s.turnChoice.name());
        copy.transferChoice = TransferChoice.valueOf(s.transferChoice.name());
        copy.departChoice = DepartChoice.valueOf(s.departChoice.name());
        copy.finaleChoice = FinaleChoice.valueOf(s.finaleChoice.name());
        copy.entranceChoice = EntranceChoice.valueOf(s.entranceChoice.name());
        copy.guardWatchChoice = GuardWatchChoice.valueOf(s.guardWatchChoice.name());
        copy.guardRelayChoice = GuardRelayChoice.valueOf(s.guardRelayChoice.name());
        copy.guardScoutChoice = GuardScoutChoice.valueOf(s.guardScoutChoice.name());
        copy.signalChoice = s.signalChoice;
        copy.struggleOutcome = s.struggleOutcome;
        copy.entryChoice = s.entryChoice;
        copy.emberOutcome = s.emberOutcome;
        copy.crossedUnseen = s.crossedUnseen;
        return copy;
    }

    private static void checkRewind(OpeningStory before, OpeningStory after) {
        OpeningStory back = resume(after);
        assert back.previousChoice() == before.beat : before.beat;
        assert back.rewindChoice();
        assert back.beat == before.beat && back.previousChoice() == before.previousChoice();
        assert back.repair == before.repair && back.postChoice == before.postChoice;
        assert back.dikeChoice == before.dikeChoice && back.storehouseChoice == before.storehouseChoice;
        assert back.rescueChoice == before.rescueChoice && back.officeChoice == before.officeChoice;
        assert back.duty == before.duty && back.gateChoice == before.gateChoice && back.boatChoice == before.boatChoice;
        assert back.junctionChoice == before.junctionChoice && back.paperChoice == before.paperChoice;
        assert back.crossedUnseen == before.crossedUnseen && back.ledgerChoice == before.ledgerChoice;
        assert back.alarmChoice == before.alarmChoice;
        assert back.escortChoice == before.escortChoice;
        assert back.alleyChoice == before.alleyChoice;
        assert back.emberChoice == before.emberChoice && back.emberOutcome == before.emberOutcome;
        assert back.struggleOutcome == before.struggleOutcome && back.signalChoice == before.signalChoice;
        assert back.entryChoice == before.entryChoice && back.entryClue() == before.entryClue();
        assert back.fireChoice == before.fireChoice && back.fireOutcome == before.fireOutcome;
        assert back.currentCut() == before.currentCut() && back.dialogue().equals(before.dialogue());
    }

    private static void checkContinuity(OpeningStory s, EnumSet<Beat> path) {
        Beat b = s.beat;
        boolean carriedBundle = path.contains(FEIGN_LIFT);
        switch (b) {
            case DESK_UNLOCK -> { assert s.currentCut() == Cut.DESK_KEY; }
            case DESK_CONFIRM, DESK_LOCKED -> { assert s.currentCut() == Cut.OPEN_DRAWER; }
            case KEY_STUCK, DESK_KEY_TURN, PEEK_UNLOCK -> {
                assert path.contains(POST_RELOCK) != path.contains(VILLAGE_RELOCK);
            }
            case AID_DOOR, AID_RUN -> { assert (s.currentCut() == Cut.WITNESS_SCORCHED) == path.contains(FLOOR_OUT); }
            case HUSH_GIVE, TAIL_GET -> { assert (s.currentCut() == Cut.WITNESS_PASS) == carriedBundle; }
            case HUSH_LIE -> {
                assert s.dialogue().contains("전하려던") == path.contains(TAKE_OPEN);
                assert s.dialogue().contains("도장이 든 짐") == path.contains(CASE_TEST);
            }
            case LOST_GUARD -> { assert (s.currentCut() == Cut.WITNESS_WAREHOUSE) == path.contains(RELAY_HURRY); }
            case GRIP_TEST -> { assert (s.currentCut() == Cut.WITNESS_WRIST) == path.contains(HIDE_INSIDE); }
            case RECALL_OPEN, DESK_WAIT -> { assert path.contains(WAIT_DRAWER); }
            case RECALL_DOOR, DESK_STAIRS -> { assert !path.contains(WAIT_DRAWER); }
            case RESCUE_RETURN -> {
                assert s.hasBlanket() == (path.contains(DOOR_PACK) || path.contains(VILLAGE_TAKE_BLANKET));
                assert s.currentCut() == (s.hasBlanket() ? Cut.BRIDGE_BLANKET : Cut.BRIDGE_ROPE);
            }
            case RESCUE_TURN -> { assert s.dialogue().contains("담요") == path.contains(DOOR_PACK); }
            case HAUL_TOGETHER -> { assert path.contains(THROW_LIGHT_BACK) == path.contains(HURT_HANDOFF); }
            case CHAIN_JAEI -> { assert path.contains(DIKE_INTRO); }
            case CHAIN_CAPTAIN -> {
                assert path.contains(CHAIN_SHELTER);
                assert path.contains(CHAIN_CLOAK) == path.contains(CLOAK_OFFER);
            }
            case PIER_HEAVY -> { assert s.dialogue().contains("다친 손") == path.contains(WINDOW_SCRATCH); }
            case PATROL_PATH -> {
                assert path.contains(PIER_GATE_RESULT) == path.contains(WARN_REPLY);
                assert s.currentCut() == (path.contains(RETURN_INJURY) ? Cut.DIKE_SUPPORT : Cut.DIKE_PARTY);
            }
            case STORE_SAFE -> { assert path.contains(CHAIN_SHELTER); }
            case BOOK_SHOW -> { assert path.contains(WITNESS_RETURN) == path.contains(WITNESS_SHOW); }
            case TWO_HOW, TWO_REPORT -> {
                assert s.dialogue().contains("명령서") == path.contains(REPORT_EXPLAIN);
            }
            case IMPOSTOR_JAEI -> {
                assert path.contains(RECALL_BRIEF) == path.contains(JUNCTION_VILLAGE);
                assert path.contains(IMPOSTOR_DESTINATION) == path.contains(LETTER_READ);
            }
            case ALARM_BAG -> {
                assert path.contains(ALARM_GUARD);
                assert s.dialogue().contains("보따리") == carriedBundle;
                assert s.currentCut() == (carriedBundle ? Cut.ALARM_PORTER : Cut.ALARM_PORTER_EMPTY);
            }
            case ALARM_FORK, ALARM_CHOICE -> {
                assert s.currentCut() == (carriedBundle ? Cut.ALARM_FORK : Cut.ALARM_FORK_EMPTY);
            }
            case ALARM_PURSUIT -> {
                assert s.currentCut() == (carriedBundle ? Cut.ALARM_PURSUIT : Cut.ALARM_PURSUIT_EMPTY);
            }
            default -> { return; }
        }
        OpeningStory restored = resume(s);
        assert restored.currentCut() == s.currentCut() : b;
        assert restored.dialogue().equals(s.dialogue()) : b;
        assert b.next(restored) == b.next(s) : b;
    }

    private static int walk(OpeningStory s, EnumSet<Beat> path, int actions) {
        while (true) {
            Beat b = s.beat;
            assert path.add(b) : b;
            visited.add(b);
            checkContinuity(s, path);
            assert !s.dialogue().isBlank() : b;
            if (b == TRACK_TEST) assert s.currentCut() == Cut.TRACK_HEEL;
            if (b == CARRY_REST) assert s.currentCut() == (s.lowerStreetFlooded()
                    ? Cut.CARRY_START_HIGH : Cut.CARRY_START);
            if (b == CARRY_RECOVER) assert s.currentCut() == (s.lowerStreetFlooded()
                    ? Cut.CARRY_FLOODED : Cut.CARRY_ELDER);
            if (b == FIX_ASSIST) assert s.currentCut() == (!s.keeperInjured()
                    ? Cut.HOLD_KEEPER : s.jaeiHurt() ? Cut.HOLD_LAMP : Cut.HOLD_JAEI);
            // Enumerate the prefix once. WitnessTest and CellarTest cover every continuation
            // from these saves without multiplying millions of equivalent chapter 1 paths.
            // RiverTest continues from the original 2B checkpoint.
            if (b == ALARM_PURSUIT || b.isEnding() || (b.ordinal() >= ASK_DENY.ordinal() && b.next(s).ordinal() > LOST_FIRST.ordinal())) {
                boolean post = s.junctionChoice == JunctionChoice.POST;
                boolean take = s.paperChoice == PaperChoice.TAKE;
                boolean follow = s.paperChoice == PaperChoice.FOLLOW;
                boolean late = s.paperChoice == PaperChoice.TIMEOUT;
                boolean warehouse = s.alarmChoice != AlarmChoice.PURSUE;
                assert actions == (take ? 3 : 4) + (warehouse ? 1 : 0)
                        + (s.emberOutcome == EmberOutcome.PENDING ? 0 : 1)
                        + (s.struggleOutcome == StruggleOutcome.PENDING ? 0 : 1);
                assert path.contains(STORE_DUCK) && path.contains(PAPER_CHOICE);
                assert path.contains(CHAPTER_ONE) && path.contains(FIRE_TITLE) == warehouse;
                assert path.contains(RIVER_TITLE) == !warehouse && path.contains(FIRE_CHOICE) == warehouse;
                assert path.contains(FIRE_LATE) == (s.alarmChoice == AlarmChoice.TIMEOUT);
                assert path.contains(FIRE_GREET) == (s.alarmChoice == AlarmChoice.WAREHOUSE);
                if (warehouse) {
                    boolean lure = s.fireChoice == FireChoice.LURE;
                    assert path.contains(FIRE_PALM) == path.contains(WINDOW_SCRATCH);
                    assert path.contains(FIRE_HANDOFF) && path.contains(FIRE_THANKS);
                    assert FIRE_AFRAID.speaker == Speaker.VILLAGER_MOTHER && FIRE_THANKS.speaker == Speaker.FERRY_WIFE;
                    assert path.contains(FIRE_LURE_TEST) == lure && path.contains(FIRE_PUSH_TEST) == !lure;
                    assert path.contains(FIRE_SECRET) == (s.fireOutcome == FireOutcome.KEY_CLUE);
                    assert path.contains(FIRE_NARROW) == (s.fireOutcome == FireOutcome.NARROW_ESCAPE);
                    assert path.contains(FIRE_TRUST) == (s.fireOutcome == FireOutcome.TRUST);
                    assert path.contains(FIRE_QUEUE) == (s.fireOutcome == FireOutcome.DELAY);
                    assert path.contains(FIRE_CLUE) == path.contains(FIRE_SECRET);
                    assert (path.contains(FIRE_SECRET) || path.contains(FIRE_NARROW)) == lure;
                    OpeningStory back = resume(s);
                    assert path.contains(GRIP_TEST) == (s.struggleOutcome != StruggleOutcome.PENDING);
                    assert path.contains(HUSH_CHOICE) == (s.signalChoice != SignalChoice.UNRECORDED);
                    if (s.signalChoice != SignalChoice.UNRECORDED) {
                        assert back.rewindChoice() && back.beat == HUSH_CHOICE;
                        assert back.signalChoice == SignalChoice.UNRECORDED;
                    }
                    if (s.entryChoice != EntryChoice.UNRECORDED) {
                        assert back.rewindChoice() && back.beat == s.entryChoice.prompt;
                    }
                    if (s.emberChoice != EmberChoice.UNRECORDED) {
                        assert back.rewindChoice() && back.beat == s.emberChoice.prompt;
                    }
                    assert back.rewindChoice() && back.beat == s.alleyChoice.prompt;
                    assert back.alleyChoice == AlleyChoice.UNRECORDED && back.escortChoice == s.escortChoice;
                    assert back.rewindChoice() && back.beat == ESCORT_CHOICE;
                    assert back.fireOutcome == s.fireOutcome && back.escortChoice == EscortChoice.UNRECORDED;
                    assert back.rewindChoice() && back.beat == FIRE_CHOICE;
                    assert back.fireChoice == FireChoice.UNRECORDED && back.fireOutcome == FireOutcome.PENDING;
                    assert back.alarmChoice == s.alarmChoice && back.rewindChoice() && back.beat == ALARM_CHOICE;
                } else {
                    assert s.fireChoice == FireChoice.UNRECORDED && s.fireOutcome == FireOutcome.PENDING;
                }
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
                assert path.contains(REPORT_RUSH_CAPTAIN) == (take && post);
                assert path.contains(REPORT_RUSH_GUARD) == (take && !post);
                assert path.contains(CASE_COPY) == (late && post);
                assert path.contains(CASE_THEFT) == (late && !post);
                assert path.contains(TICKET_ASK) == late && path.contains(TICKET_READ) == late;
                assert (path.contains(SMITH_NOD) || path.contains(SMITH_CONFUSED)) == follow;
                assert path.contains(SMITH_HUSH) == path.contains(SMITH_NOD);
                assert path.contains(SMITH_GRAB) == path.contains(SMITH_CONFUSED);
                assert path.contains(SEND_MOTHER) == (take && !post);
                assert path.contains(SEND_FIRST) == (take && post);
                assert path.contains(FORGE_READ) == take;
                assert path.contains(SEAL_WHERE) == (late && post);
                assert path.contains(SEAL_GUARD) == (late && !post);
                assert path.contains(TOKEN_REPLY) == late;
                assert path.contains(FEIGN_PICK) == s.crossedUnseen;
                assert s.crossedUnseen == path.contains(SMITH_NOD);
                assert path.contains(BUNDLE_STAMP) == (take || path.contains(SMITH_CONFUSED));
                assert path.contains(TOKEN_NUMBER) && path.contains(BOOK_PAGE);
                assert path.contains(BOOK_MATCH) == (s.officeChoice == OfficeChoice.CHASE);
                assert path.contains(BOOK_SAMPLE) == (s.officeChoice == OfficeChoice.FREE_KEEPER);
                assert path.contains(LEDGER_CHOICE) && LEDGER_CHOICE.timeLimitMs() == 0;
                boolean show = s.ledgerChoice == LedgerChoice.SHOW;
                assert s.ledgerChoice != LedgerChoice.UNRECORDED;
                assert path.contains(LEDGER_SHOW) == show && path.contains(LEDGER_HIDE) == !show;
                assert path.contains(LEDGER_ASK) == show && path.contains(LEDGER_REASON) == !show;
                assert path.contains(TWO_EVENING) == show && path.contains(TWO_DOUBT) == !show;
                assert path.contains(TWO_AGAIN) == (show && path.contains(WITNESS_SHOW));
                assert path.contains(TWO_FOUND) == (show && post && s.hasGuardBadge());
                assert path.contains(TWO_RAN) == (!show && follow && !s.crossedUnseen);
                assert path.contains(TWO_SLIPPED) == (!show && s.crossedUnseen);
                assert path.contains(TWO_ONLY) == (!show && late);
                assert path.contains(TWO_ALONE) == (!show && take);
                assert path.contains(RECALL_REASON) == show;
                assert path.contains(RECALL_CAPTAIN) == post && path.contains(RECALL_CALL);
                assert path.contains(IMPOSTOR_NAME) && path.contains(KEY_ORIGINAL);
                assert path.contains(KEY_REMEMBER) == post && path.contains(KEY_SEAL) == !post;
                assert path.contains(ALARM_CHOICE) && ALARM_CHOICE.timeLimitMs() == 5000;
                assert path.contains(ALARM_MISSED) == (s.alarmChoice == AlarmChoice.TIMEOUT);
                assert path.contains(ALARM_RESCUE) == (s.alarmChoice == AlarmChoice.WAREHOUSE);
                assert (b == ALARM_PURSUIT) == (s.alarmChoice == AlarmChoice.PURSUE);
                assert path.contains(ALARM_LATE) == (s.alarmChoice == AlarmChoice.TIMEOUT);
                assert path.contains(DRAFT_WARNING) == post && path.contains(CROWD_GO) == !post;
                assert path.contains(POST_RELOCK) == post && path.contains(VILLAGE_RELOCK) == !post;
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
                        case HUSH_CHOICE -> next.chooseSignal(first ? SignalChoice.CHASE
                                : i == 1 ? SignalChoice.CATCH : SignalChoice.TIMEOUT);
                        case SLICE_CHOICE -> next.chooseEntry(first ? EntryChoice.KNOCK
                                : i == 1 ? EntryChoice.WATCH : EntryChoice.CUT);
                        case HIDE_CHOICE -> next.chooseEntry(first ? EntryChoice.RUN
                                : i == 1 ? EntryChoice.CLIMB : EntryChoice.CHASED);
                        case FIGHT_CHOICE -> next.chooseEntry(first ? EntryChoice.FOLLOW
                                : i == 1 ? EntryChoice.HELP : EntryChoice.DELAY);
                        case FORK_CHOICE -> next.chooseEmber(first ? EmberChoice.REPORT
                                : i == 1 ? EmberChoice.SCOUT : EmberChoice.SMOKE);
                        case PEEK_CHOICE -> next.chooseEmber(first ? EmberChoice.PEEK : EmberChoice.LEAVE);
                        case BLADE_CHOICE -> next.chooseEmber(first ? EmberChoice.SHOUT
                                : i == 1 ? EmberChoice.OPEN : EmberChoice.LATE);
                        case SEARCH_CHOICE -> next.chooseAlley(first ? AlleyChoice.POUCH : AlleyChoice.WRISTS);
                        case SHADOW_CHOICE -> next.chooseAlley(first ? AlleyChoice.WARN : AlleyChoice.FOLLOW);
                        case APPROACH_CHOICE -> next.chooseAlley(first ? AlleyChoice.DOOR : AlleyChoice.WINDOW);
                        case ESCORT_CHOICE -> next.chooseEscort(first ? EscortChoice.REPORT
                                : i == 1 ? EscortChoice.FOLLOW : EscortChoice.TIMEOUT);
                        case FIRE_CHOICE -> {
                            assert b.timeLimitMs() == 0;
                            next.chooseFire(first ? FireChoice.LURE : FireChoice.EXPOSE);
                            next.chooseFire(first ? FireChoice.EXPOSE : FireChoice.LURE);
                            assert next.fireChoice == (first ? FireChoice.LURE : FireChoice.EXPOSE);
                        }
                        case ALARM_CHOICE -> {
                            AlarmChoice choice = first ? AlarmChoice.WAREHOUSE
                                    : i == 1 ? AlarmChoice.PURSUE : AlarmChoice.TIMEOUT;
                            next.chooseAlarm(choice);
                            next.chooseAlarm(first ? AlarmChoice.PURSUE : AlarmChoice.WAREHOUSE);
                            next = resume(next);
                            assert next.alarmChoice == choice;
                        }
                        case LEDGER_CHOICE -> {
                            LedgerChoice choice = first ? LedgerChoice.SHOW : LedgerChoice.HIDE;
                            next.chooseLedger(choice);
                            next.chooseLedger(first ? LedgerChoice.HIDE : LedgerChoice.SHOW);
                            next = resume(next);
                            assert next.ledgerChoice == choice;
                        }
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
                    if (b.hasChoices()) checkRewind(s, next);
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
        assert visited.equals(EnumSet.range(PROLOGUE_RIVER, LOST_FIRST)) : visited.size();
        assert count == 9_630_720 : count;
        assert TWO_EVENING.dialogue.equals("어제 저녁에 이미 찾아갔네.");
        assert TWO_DOUBT.dialogue.equals("민우야, 혹시 나한테 하려는 말이 있어?");
        assert RECALL_CALL.dialogue.equals("재이가 창문으로 나루지기 아내분을 조용히 불러냈어.");
        assert RECALL_TRUST.dialogue.equals("나도 그분들이 도적은 아닌 것 같아.");
        assert IMPOSTOR_NAME.dialogue.equals("철용이라고 했어요.");
        assert REPORT_CALL.dialogue.equals("대장님! 방금 저쪽으로 뛰어간 사람 보셨어요?");
        assert REPORT_CALL.next(opening) == REPORT_HAT && REPORT_HAT.speaker == Speaker.HYEONGSEO;
        assert REPORT_HAT.next(opening) == REPORT_PASS_NOTE;
        assert REPORT_WHERE.dialogue.equals("만복 아저씨는 지금 어디 계셔?");
        assert REPORT_RUSH_CAPTAIN.dialogue.equals("그 사람이 도망쳤다면 만복 아저씨에게 가고 있을 수도 있어. 서두르자.");
        assert REPORT_WHAT.dialogue.equals("왜 그래? 뭔데?");
        opening.beat = PAPER_CHOICE;
        opening.choosePaper(PaperChoice.TAKE);
        assert SEND_FIRST.dialogue.equals("그럼 제가 먼저 가볼게요.");
        assert SEND_MOTHER.dialogue.contains("창가로") && SEND_JAEI.dialogue.contains("도적");
        assert SEAL_WHERE.dialogue.equals("이건 어디서 났어?");
        assert BOOK_RECORD.dialogue.equals("기억은 나지 않지만 여기 적어 놨단다.");
        opening.beat = SMITH_TEST;
        opening.finishAction(SMITH_TEST, true);
        opening.beat = LEDGER_CHOICE;
        opening.chooseLedger(LedgerChoice.HIDE);
        opening.beat = ALARM_CHOICE;
        opening.chooseAlarm(AlarmChoice.PURSUE);
        OpeningStory back = resume(opening);
        assert back.rewindChoice() && back.beat == ALARM_CHOICE && back.crossedUnseen;
        assert back.rewindChoice() && back.beat == LEDGER_CHOICE && back.crossedUnseen;
        assert back.rewindChoice() && back.beat == PAPER_CHOICE && !back.crossedUnseen;
        back.choosePaper(PaperChoice.TIMEOUT);
        assert back.beat == PAPER_LATE && back.rewindChoice() && back.beat == PAPER_CHOICE;
        opening.restart();
        assert !opening.rewindChoice() && opening.beat == PROLOGUE_RIVER;
        assert opening.alarmChoice == AlarmChoice.UNRECORDED;
        assert !opening.crossedUnseen && opening.ledgerChoice == LedgerChoice.UNRECORDED;
        assert opening.paperChoice == PaperChoice.UNRECORDED;
        System.out.printf("PASS %d routes, %d beats%n", count, visited.size());
    }
}
