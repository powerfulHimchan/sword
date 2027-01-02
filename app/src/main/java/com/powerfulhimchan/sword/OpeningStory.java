package com.powerfulhimchan.sword;

final class OpeningStory {
    enum Repair {
        NONE, GRIP, SCABBARD
    }

    enum PostChoice {
        UNRECORDED, WAIT, STAIRS;

        static PostChoice restore(String saved, Beat beat) {
            if (saved != null) {
                return valueOf(saved);
            }
            if (beat.isBetween(Beat.POST_WAIT, Beat.WAIT_GUIDE)) {
                return WAIT;
            }
            if (beat.isBetween(Beat.POST_DESCEND, Beat.STAIRS_RETURN)) {
                return STAIRS;
            }
            return UNRECORDED;
        }
    }

    enum DikeChoice {
        UNRECORDED, BRIDGE, VILLAGE;

        static DikeChoice restore(String saved, Beat beat) {
            if (saved != null) {
                return valueOf(saved);
            }
            if (beat.isBetween(Beat.DIKE_TO_BRIDGE, Beat.DOOR_PACK)) {
                return BRIDGE;
            }
            if (beat.isBetween(Beat.DIKE_TO_VILLAGE, Beat.VILLAGE_TAKE_BLANKET)) {
                return VILLAGE;
            }
            return UNRECORDED;
        }
    }

    enum StorehouseChoice {
        UNRECORDED, WINDOW, DOOR
    }

    enum RescueChoice {
        UNRECORDED, THROW, UPSTREAM, TIMEOUT
    }

    enum OfficeChoice {
        UNRECORDED, FREE_KEEPER, CHASE
    }

    enum Duty {
        UNRECORDED, WHEEL, LANDING
    }

    enum GateChoice {
        UNRECORDED, RAISE, LOCK
    }

    enum BoatChoice {
        UNRECORDED, SECURE, SIGNAL, TIMEOUT
    }

    enum JunctionChoice {
        UNRECORDED, POST, VILLAGE
    }

    enum PaperChoice {
        UNRECORDED, TAKE, FOLLOW, TIMEOUT
    }

    enum LedgerChoice {
        UNRECORDED, SHOW, HIDE
    }

    enum AlarmChoice {
        UNRECORDED, WAREHOUSE, PURSUE, TIMEOUT
    }

    enum EscortChoice { UNRECORDED, REPORT, FOLLOW, TIMEOUT }
    enum FireChoice { UNRECORDED, LURE, EXPOSE }
    enum FireOutcome { PENDING, KEY_CLUE, NARROW_ESCAPE, TRUST, DELAY }

    enum AlleyChoice {
        UNRECORDED(null, null, null),
        POUCH(Beat.SEARCH_CHOICE, "경비대원의 소지품을 확인한다.", Beat.SEARCH_POUCH),
        WRISTS(Beat.SEARCH_CHOICE, "검은 외투의 남자를 먼저 살핀다.", Beat.SEARCH_WRISTS),
        WARN(Beat.SHADOW_CHOICE, "다른 경비대원에게 위험을 알린다.", Beat.SHADOW_WARN),
        FOLLOW(Beat.SHADOW_CHOICE, "초소까지 계속 몰래 따라간다.", Beat.SHADOW_FOLLOW),
        DOOR(Beat.APPROACH_CHOICE, "형서와 함께 정문으로 향한다.", Beat.APPROACH_DOOR),
        WINDOW(Beat.APPROACH_CHOICE, "초소 뒤쪽으로 돌아가 창문을 살핀다.", Beat.APPROACH_WINDOW);

        final Beat prompt;
        final String label;
        final Beat result;

        AlleyChoice(Beat prompt, String label, Beat result) {
            this.prompt = prompt;
            this.label = label;
            this.result = result;
        }
    }

    enum EmberChoice {
        UNRECORDED(null, null, null),
        REPORT(Beat.FORK_CHOICE, "형서에게 돌아가 도움을 요청한다.", Beat.FORK_REPORT),
        SCOUT(Beat.FORK_CHOICE, "먼저 초소로 가서 상황을 살핀다.", Beat.FORK_SCOUT),
        SMOKE(Beat.FORK_CHOICE, null, Beat.FORK_MISSED),
        PEEK(Beat.PEEK_CHOICE, "창문을 조금 더 열어 장부에 적힌 이름을 확인한다.", Beat.PEEK_TEST),
        LEAVE(Beat.PEEK_CHOICE, "들키기 전에 자리를 벗어나 형서에게 알린다.", Beat.PEEK_LEAVE),
        SHOUT(Beat.BLADE_CHOICE, "“대장님! 뒤에 있는 대원 조심하세요!”", Beat.BLADE_SHOUT),
        OPEN(Beat.BLADE_CHOICE, "창문을 세게 열어 경비대원의 시선을 돌린다.", Beat.BLADE_OPEN),
        LATE(Beat.BLADE_CHOICE, null, Beat.BLADE_LATE);

        final Beat prompt;
        final String label;
        final Beat result;

        EmberChoice(Beat prompt, String label, Beat result) {
            this.prompt = prompt;
            this.label = label;
            this.result = result;
        }
    }

    enum EmberOutcome { PENDING, BOOK_SAVED, BOOK_SCORCHED, NAME_SEEN, DETECTED }

    enum EntryChoice {
        UNRECORDED(null, null, null),
        KNOCK(Beat.SLICE_CHOICE, "창문을 두드려 대원의 행동을 막는다.", Beat.SLICE_KNOCK),
        WATCH(Beat.SLICE_CHOICE, "숨어서 대원이 가져가는 것을 확인한다.", Beat.SLICE_HIDE),
        CUT(Beat.SLICE_CHOICE, null, Beat.SLICE_LATE),
        RUN(Beat.HIDE_CHOICE, "좁은 골목으로 달아난다.", Beat.HIDE_ALLEY),
        CLIMB(Beat.HIDE_CHOICE, "열린 창문으로 초소 안에 들어간다.", Beat.HIDE_INSIDE),
        CHASED(Beat.HIDE_CHOICE, null, Beat.HIDE_LATE),
        FOLLOW(Beat.FIGHT_CHOICE, "장부 한 장을 가지고 달아난 남자를 뒤쫓는다.", Beat.FIGHT_FOLLOW),
        HELP(Beat.FIGHT_CHOICE, "초소 안으로 들어가 형서를 돕는다.", Beat.FIGHT_HELP),
        DELAY(Beat.FIGHT_CHOICE, null, Beat.FIGHT_LATE);

        final Beat prompt;
        final String label;
        final Beat result;

        EntryChoice(Beat prompt, String label, Beat result) {
            this.prompt = prompt;
            this.label = label;
            this.result = result;
        }

        static EntryChoice timeout(Beat beat) {
            return switch (beat) {
                case SLICE_CHOICE -> CUT;
                case HIDE_CHOICE -> CHASED;
                case FIGHT_CHOICE -> DELAY;
                default -> throw new IllegalArgumentException(beat.name());
            };
        }
    }

    enum EntryClue { NONE, NAME_ONLY, JOB_ONLY, FULL, PAGE_MISSING, BOOK_MISSING, DESTROYED }

    enum SignalChoice {
        UNRECORDED(null, null),
        CHASE("형서에게 밀짚모자 남자를 쫓아가라고 한다.", Beat.HUSH_CHASE),
        CATCH("초소로 돌아온 경비대원을 붙잡자고 한다.", Beat.HUSH_CATCH),
        TIMEOUT(null, Beat.HUSH_TIMEOUT);

        final String label;
        final Beat result;

        SignalChoice(String label, Beat result) {
            this.label = label;
            this.result = result;
        }
    }

    enum LandingOutcome { PENDING, SCRAP, WASHED, LIGHT, SPOTTED, HIDDEN, SEEN, FILED, RUINED, OPEN, SEPARATED }

    enum LandingChoice {
        NONE(null, null, null),
        SCRAP_RUN(Beat.SCRAP_PICK, "대장간으로 달려간다.", Beat.SCRAP_RUN),
        SCRAP_RESCUE(Beat.SCRAP_PICK, "철용과 소담의 동생을 찾으러 간다.", Beat.SCRAP_RESCUE),
        SCRAP_LATE(Beat.SCRAP_PICK, null, Beat.SCRAP_LATE),
        BEACON_TREEWAY(Beat.BEACON_PICK, "큰 나무 아래 오두막을 확인한다.", Beat.BEACON_TREEWAY),
        BEACON_REEDS(Beat.BEACON_PICK, "갈대밭 안쪽 선착장으로 향한다.", Beat.BEACON_REEDS),
        BEACON_LATE(Beat.BEACON_PICK, null, Beat.BEACON_LATE),
        DIVE_TREE(Beat.DIVE_PICK, "큰 나무 아래 집으로 향한다.", Beat.DIVE_TREE),
        DIVE_TAKE(Beat.DIVE_PICK, "남자들이 놓고 간 명단을 확보한다.", Beat.DIVE_TAKE),
        DIVE_LATE(Beat.DIVE_PICK, null, Beat.DIVE_LATE),
        SHED_RESCUE(Beat.SHED_PICK, "창살을 뜯고 소담을 먼저 구한다.", Beat.SHED_RESCUE),
        SHED_WAIT(Beat.SHED_PICK, "동생의 위치를 먼저 확인한다.", Beat.SHED_WAIT),
        SHED_LATE(Beat.SHED_PICK, null, Beat.SHED_LATE),
        SKIFF_ROW(Beat.SKIFF_PICK, "숨겨진 배로 강을 건넌다.", Beat.SKIFF_ROW),
        SKIFF_HIDE(Beat.SKIFF_PICK, "짚 아래 숨어서 기다린다.", Beat.SKIFF_HIDE),
        SKIFF_LATE(Beat.SKIFF_PICK, null, Beat.SKIFF_LATE),
        WORK_HAND(Beat.WORK_PICK, "제대로 만든 열쇠를 건넨다.", Beat.WORK_HAND),
        WORK_RUIN(Beat.WORK_PICK, "일부러 열쇠를 더 깎아 망가뜨린다.", Beat.WORK_RUIN),
        WORK_LATE(Beat.WORK_PICK, null, Beat.WORK_LATE),
        LANE_FOLLOW(Beat.LANE_PICK, "두 사람을 몰래 뒤따라간다.", Beat.LANE_FOLLOW),
        LANE_REPORT(Beat.LANE_PICK, "소담을 데리고 형서를 찾는다.", Beat.LANE_REPORT),
        LANE_LATE(Beat.LANE_PICK, null, Beat.LANE_LATE);

        final Beat prompt, result;
        final String label;

        LandingChoice(Beat prompt, String label, Beat result) {
            this.prompt = prompt;
            this.label = label;
            this.result = result;
        }

        static LandingChoice timeout(Beat prompt) {
            for (LandingChoice option : values()) {
                if (option.prompt == prompt && option.label == null) return option;
            }
            throw new IllegalArgumentException(prompt.name());
        }
    }

    enum WhistleOutcome { PENDING, FOUND, LOST, QUIET, ALERT, MEMORIZED, PARTIAL, FREED, TIGHT }

    enum WhistleChoice {
        NONE(null, null, null),
        LIST_PAPER(Beat.LIST_PICK, "사라진 대피 명단을 찾는다.", Beat.LIST_PAPER),
        LIST_RESCUE(Beat.LIST_PICK, "철용에게 동생 구조를 부탁한다.", Beat.LIST_RESCUE),
        LIST_LATE(Beat.LIST_PICK, null, Beat.LIST_LATE),
        FERRY_CROSS(Beat.FERRY_PICK, "뱃사공과 함께 강을 건넌다.", Beat.FERRY_CROSS),
        FERRY_REPORT(Beat.FERRY_PICK, "형서에게 먼저 알린다.", Beat.FERRY_REPORT),
        FERRY_LATE(Beat.FERRY_PICK, null, Beat.FERRY_LATE),
        TRAIL_RUN(Beat.TRAIL_PICK, "짐꾼을 계속 쫓는다.", Beat.TRAIL_RUN),
        TRAIL_HELP(Beat.TRAIL_PICK, "주변 주민에게 도움을 청한다.", Beat.TRAIL_HELP),
        TRAIL_LATE(Beat.TRAIL_PICK, null, Beat.TRAIL_LATE),
        WHISTLE_LISTEN(Beat.WHISTLE_PICK, "대화를 더 엿듣는다.", Beat.WHISTLE_LISTEN),
        WHISTLE_FOLLOW(Beat.WHISTLE_PICK, "아이가 어디로 가는지 지켜본다.", Beat.WHISTLE_FOLLOW),
        WHISTLE_LATE(Beat.WHISTLE_PICK, null, Beat.WHISTLE_LATE),
        TIE_SEARCH(Beat.TIE_PICK, "갈대밭을 더 살핀다.", Beat.TIE_SEARCH),
        TIE_RETURN(Beat.TIE_PICK, "마을로 돌아가 지원을 요청한다.", Beat.TIE_RETURN),
        TIE_LATE(Beat.TIE_PICK, null, Beat.TIE_LATE),
        COPY_YES(Beat.COPY_PICK, "혼자서 만들 수 있다고 한다.", Beat.COPY_YES),
        COPY_LIE(Beat.COPY_PICK, "대장장이가 더 필요하다고 속인다.", Beat.COPY_LIE),
        COPY_LATE(Beat.COPY_PICK, null, Beat.COPY_LATE),
        FREE_BOTH(Beat.FREE_PICK, "소담의 밧줄도 풀어 준다.", Beat.FREE_BOTH),
        FREE_STILL(Beat.FREE_PICK, "들키지 않게 도착할 때까지 기다린다.", Beat.FREE_STILL),
        FREE_LATE(Beat.FREE_PICK, null, Beat.FREE_LATE),
        BOUND_HELP(Beat.BOUND_PICK, "소담에게 탈출을 도와 달라고 한다.", Beat.BOUND_HELP),
        BOUND_DEAL(Beat.BOUND_PICK, "남자들에게 협조하겠다고 한다.", Beat.BOUND_DEAL),
        BOUND_LATE(Beat.BOUND_PICK, null, Beat.BOUND_LATE),
        OTHER_MORE(Beat.OTHER_PICK, "다른 견습생에 대해 더 묻는다.", Beat.OTHER_MORE),
        OTHER_LEAVE(Beat.OTHER_PICK, "쫓아오기 전에 자리를 뜬다.", Beat.OTHER_LEAVE),
        OTHER_LATE(Beat.OTHER_PICK, null, Beat.OTHER_LATE);

        final Beat prompt, result;
        final String label;

        WhistleChoice(Beat prompt, String label, Beat result) {
            this.prompt = prompt;
            this.label = label;
            this.result = result;
        }

        String labelFor(OpeningStory story) {
            return this == FERRY_CROSS && !story.canCrossByBoat() ? "뱃사공과 어부의 배를 구하러 간다." : label;
        }

        static WhistleChoice timeout(Beat prompt) {
            for (WhistleChoice option : values()) {
                if (option.prompt == prompt && option.label == null) return option;
            }
            throw new IllegalArgumentException(prompt.name());
        }
    }

    enum BankChoice {
        UNRECORDED(null, null), TIMEOUT(null, null),
        WAREHOUSE(Beat.SODAM_CHOICE, "소담과 나루 창고로 향한다."),
        BOATMAN(Beat.SODAM_CHOICE, "소담과 뱃사공을 찾으러 간다."),
        DIKE(Beat.REED_CHOICE, "강을 따라 둑길로 달린다."),
        BOAT(Beat.REED_CHOICE, "나루에 남은 배를 확인한다."),
        ACCEPT(Beat.PIER_CHOICE, "열쇠를 만들 수 있다고 말한다."),
        ESCAPE(Beat.PIER_CHOICE, "상자를 넘어뜨리고 도망친다.");

        final Beat prompt;
        final String label;

        BankChoice(Beat prompt, String label) {
            this.prompt = prompt;
            this.label = label;
        }
    }

    // Only one of the three challenges can occur on any one river route.
    enum BankOutcome { PENDING, BLOCKED, JAMMED, READ, MISSED, ESCAPED, CAUGHT }

    enum RiverChoice {
        UNRECORDED(null, null),
        FREE("밧줄을 풀고 아이와 함께 달아난다.", Beat.RIVER_FREE),
        HIDE("상자 뒤에 숨어 지켜본다.", Beat.RIVER_HIDE),
        TIMEOUT(null, Beat.RIVER_LATE);

        final String label;
        final Beat result;

        RiverChoice(String label, Beat result) {
            this.label = label;
            this.result = result;
        }
    }

    enum CellarChoice {
        UNRECORDED(null, null),
        FOLLOW("형서를 따라 곧바로 내려간다.", Beat.CELLAR_FOLLOW),
        CLOTH("작업대 아래의 천 조각을 확인한다.", Beat.CELLAR_CLOTH),
        TIMEOUT(null, Beat.CELLAR_LATE);

        final String label;
        final Beat result;

        CellarChoice(String label, Beat result) {
            this.label = label;
            this.result = result;
        }
    }

    enum ExitChoice {
        UNRECORDED(null, null),
        CART("만복 아저씨가 타고 있을 수레를 뒤쫓는다.", Beat.ROAD_RUN),
        DISGUISE("서진인 척하며 문밖의 남자를 따라간다.", Beat.MASK_OPEN),
        TIMEOUT(null, Beat.SEEN_OPEN);

        final String label;
        final Beat result;

        ExitChoice(String label, Beat result) {
            this.label = label;
            this.result = result;
        }
    }

    // Scene 26: exact placement and knowledge at the next checkpoint.
    enum RoadChoice {
        UNRECORDED(null, null),
        FOLLOW("문이 닫히기 전에 수레를 뒤따라 들어간다.", Beat.ROAD_FOLLOW),
        LISTEN("왼쪽 샛길에 숨어 다른 길을 찾아본다.", Beat.ROAD_SIDE),
        TIMEOUT(null, Beat.ROAD_MISSED);

        final String label;
        final Beat result;
        RoadChoice(String label, Beat result) {
            this.label = label;
            this.result = result;
        }
    }

    // Scene 27 is independent of the scene 26 route; preserve both in saves.
    enum HoldChoice {
        UNRECORDED(null, null),
        RELEASE("막대를 빼내 갇힌 사람을 먼저 구한다.", Beat.HOLD_RELEASE),
        WATCH("숨어서 누가 오는지, 사람을 어디로 옮기는지 확인한다.", Beat.HOLD_WATCH),
        TIMEOUT(null, Beat.HOLD_LATE);

        final String label;
        final Beat result;
        HoldChoice(String label, Beat result) {
            this.label = label;
            this.result = result;
        }
    }

    // Scene 28: the cargo discovery is a third independent 3A decision.
    enum CargoChoice {
        UNRECORDED(null, null),
        FOLLOW("보따리를 든 남자를 뒤쫓는다.", Beat.CARGO_TAIL),
        INSPECT("남자가 떠난 뒤 큰 상자를 열어 본다.", Beat.CARGO_APPROACH),
        TIMEOUT(null, Beat.CARGO_DELAY);

        final String label;
        final Beat result;
        CargoChoice(String label, Beat result) {
            this.label = label;
            this.result = result;
        }
    }

    // Scene 29: Manbok's awareness and the timing clue remain independent of cargo/hold/road.
    enum AnvilChoice {
        UNRECORDED(null, null),
        TALK("만복에게 조용히 말을 건다.", Beat.ANVIL_SIGNAL),
        LISTEN("숨어서 남자가 시키는 일을 확인한다.", Beat.ANVIL_LISTEN),
        TIMEOUT(null, Beat.ANVIL_LATE);

        final String label;
        final Beat result;
        AnvilChoice(String label, Beat result) {
            this.label = label;
            this.result = result;
        }
    }

    // Scene 30: preserve the actual outside/inside split and whether Dosik was sent for help.
    enum OutletChoice {
        UNRECORDED(null, null),
        EXIT("밖으로 나가 도움을 청한다.", Beat.OUTLET_EXIT),
        STAY("안쪽에 남아 갇힌 사람들을 더 찾아본다.", Beat.OUTLET_STAY_PLAN),
        TIMEOUT(null, Beat.OUTLET_LATE);

        final String label;
        final Beat result;
        OutletChoice(String label, Beat result) {
            this.label = label;
            this.result = result;
        }
        String labelFor(OpeningStory story) {
            if (story.holdChoice != HoldChoice.RELEASE) return label;
            return switch (this) {
                case EXIT -> "도식과 함께 밖으로 나가 도움을 청한다.";
                case STAY -> "도식을 먼저 보내고 안쪽에 남는다.";
                default -> label;
            };
        }
    }

    // Scene 31: the exterior and interior remain separate, including timeout companions.
    enum PassageChoice {
        UNRECORDED, TRACE, CHECK, TIMEOUT;

        String labelFor(OpeningStory story) {
            if (this == UNRECORDED || this == TIMEOUT) return null;
            if (story.outletChoice == OutletChoice.EXIT)
                return this == TRACE ? "짐꾼들이 들어가는 곳을 확인한다." : "왼쪽 작은 문으로 나가 도움을 찾는다.";
            return this == TRACE ? "남자를 따라 계단 쪽을 확인한다." : "왼쪽 방 안에 누가 있는지 확인한다.";
        }

        Beat resultFor(OpeningStory story) {
            return switch (this) {
                case TRACE -> story.outletChoice == OutletChoice.EXIT ? Beat.PASSAGE_YARD_TRACE : Beat.PASSAGE_IN_TRACE;
                case CHECK -> story.outletChoice == OutletChoice.EXIT ? Beat.PASSAGE_YARD_ESCAPE : Beat.PASSAGE_IN_CELL;
                case TIMEOUT -> story.outletChoice == OutletChoice.EXIT ? Beat.PASSAGE_YARD_LATE : Beat.PASSAGE_IN_LATE;
                default -> throw new IllegalStateException("Missing passage choice");
            };
        }
    }

    // Scene 32: outside disclosure and inside pass-token decisions have distinct consequences.
    enum TrustChoice {
        UNRECORDED, RISK, CAUTION, TIMEOUT;

        String labelFor(OpeningStory story) {
            if (this == UNRECORDED || this == TIMEOUT) return null;
            if (story.outletChoice == OutletChoice.EXIT)
                return this == RISK ? "만복 아저씨의 일을 이야기하고 도움을 청한다." : "사정을 숨기고 큰길로 가는 길만 묻는다.";
            return this == RISK ? "나무패 하나를 가져온다." : "나무패를 건드리지 않고 가져갈 사람을 확인한다.";
        }

        Beat resultFor(OpeningStory story) {
            return switch (this) {
                case RISK -> story.outletChoice == OutletChoice.EXIT ? Beat.TRUST_OUT_TELL : Beat.TRUST_IN_TAKE;
                case CAUTION -> story.outletChoice == OutletChoice.EXIT ? Beat.TRUST_OUT_ASK : Beat.TRUST_IN_WATCH;
                case TIMEOUT -> story.outletChoice == OutletChoice.EXIT ? Beat.TRUST_OUT_LATE : Beat.TRUST_IN_LATE;
                default -> throw new IllegalStateException("Missing trust choice");
            };
        }
    }

    // Scene 33: a time-limited lead at the junction or the stair.
    enum CrossChoice {
        UNRECORDED, TRACE, SEEK, TIMEOUT;

        String labelFor(OpeningStory story) {
            if (this == UNRECORDED || this == TIMEOUT) return null;
            if (story.outletChoice == OutletChoice.EXIT)
                return this == TRACE ? "등불 든 남자를 따라 오른쪽 골목을 확인한다." : "왼쪽 길로 가서 도움을 찾는다.";
            return this == TRACE ? "짐꾼을 따라 계단 위의 확인 절차를 살핀다." : "사람들이 떠난 사이 왼쪽 방문을 확인한다.";
        }

        Beat resultFor(OpeningStory story) {
            return switch (this) {
                case TRACE -> story.outletChoice == OutletChoice.EXIT ? Beat.CROSS_OUT_TRACE : Beat.CROSS_IN_TRACE;
                case SEEK -> story.outletChoice == OutletChoice.EXIT ? Beat.CROSS_OUT_HELP : Beat.CROSS_IN_ROOM;
                case TIMEOUT -> story.outletChoice == OutletChoice.EXIT ? Beat.CROSS_OUT_LATE : Beat.CROSS_IN_LATE;
                default -> throw new IllegalStateException("Missing cross choice");
            };
        }
    }

    // Scene 34: two different leads at each physical checkpoint, with an explicit lost opportunity.
    enum LeadChoice {
        UNRECORDED, ADVANCE, ALTERNATE, TIMEOUT;

        String labelFor(OpeningStory story) {
            if (this == UNRECORDED || this == TIMEOUT) return null;
            return switch (story.leadPrompt()) {
                case LEAD_CART_PICK -> this == ADVANCE ? "갈색 옷 남자를 따라 뒷문을 확인한다." : "등불 든 남자가 어디로 가는지 확인한다.";
                case LEAD_GUARD_PICK -> this == ADVANCE ? "등불을 든 경비에게 말을 건다." : "경비들을 몰래 따라간다.";
                case LEAD_STAIR_PICK -> this == ADVANCE ? "계단 위로 올라가 오른쪽 방을 확인한다." : "아래 통로로 돌아가 다른 길을 살핀다.";
                case LEAD_CELL_PICK -> this == ADVANCE ? "문이 열린 사이 방 안을 살핀다." : "남자가 나올 때까지 기다렸다가 따라간다.";
                default -> throw new IllegalStateException("Missing lead prompt");
            };
        }

        Beat resultFor(OpeningStory story) {
            return switch (story.leadPrompt()) {
                case LEAD_CART_PICK -> switch (this) {
                    case ADVANCE -> Beat.LEAD_CART_REAR;
                    case ALTERNATE -> Beat.LEAD_CART_YARD;
                    case TIMEOUT -> Beat.LEAD_CART_LATE;
                    default -> throw new IllegalStateException("Missing lead choice");
                };
                case LEAD_GUARD_PICK -> switch (this) {
                    case ADVANCE -> Beat.LEAD_GUARD_ASK;
                    case ALTERNATE -> Beat.LEAD_GUARD_FOLLOW;
                    case TIMEOUT -> Beat.LEAD_GUARD_LATE;
                    default -> throw new IllegalStateException("Missing lead choice");
                };
                case LEAD_STAIR_PICK -> switch (this) {
                    case ADVANCE -> Beat.LEAD_STAIR_PEEK;
                    case ALTERNATE -> Beat.LEAD_STAIR_BACK;
                    case TIMEOUT -> Beat.LEAD_STAIR_LATE;
                    default -> throw new IllegalStateException("Missing lead choice");
                };
                case LEAD_CELL_PICK -> switch (this) {
                    case ADVANCE -> Beat.LEAD_CELL_PEEK;
                    case ALTERNATE -> Beat.LEAD_CELL_FOLLOW;
                    case TIMEOUT -> Beat.LEAD_CELL_LATE;
                    default -> throw new IllegalStateException("Missing lead choice");
                };
                default -> throw new IllegalStateException("Missing lead prompt");
            };
        }
    }

    enum TurnChoice {
        UNRECORDED, ADVANCE, ALTERNATE, TIMEOUT;
        String labelFor(OpeningStory s) {
            if (this == UNRECORDED || this == TIMEOUT) return null;
            return switch (s.turnPrompt()) {
                case TURN_CART_PICK -> this == ADVANCE ? "짐을 실은 수레를 따라간다." : "열린 창고 안을 확인한다.";
                case TURN_GUARD_PICK -> this == ADVANCE ? "경비에게 만복 아저씨의 일을 알린다." : "사복 남자가 오는 것을 지켜본다.";
                case TURN_STAIR_PICK -> this == ADVANCE
                        ? (s.hasWoodPass() ? "나무패를 보여 주고 짐방으로 올라간다." : "계단 위 남자에게 올라갈 수 있는지 묻는다.")
                        : "왼쪽 방문 쪽으로 돌아간다.";
                case TURN_CELL_PICK -> this == ADVANCE ? "끌려가는 두 사람을 따라간다." : "열린 방 안을 확인한다.";
                default -> throw new IllegalStateException("Missing turn prompt");
            };
        }
        Beat resultFor(OpeningStory s) {
            return switch (s.turnPrompt()) {
                case TURN_CART_PICK -> switch(this) {case ADVANCE -> Beat.TURN_CART_FOLLOW; case ALTERNATE -> Beat.TURN_CART_PEEK; case TIMEOUT -> Beat.TURN_CART_LATE_END; default -> throw new IllegalStateException();};
                case TURN_GUARD_PICK -> switch(this) {case ADVANCE -> Beat.TURN_GUARD_REPORT; case ALTERNATE -> Beat.TURN_GUARD_PAPER; case TIMEOUT -> Beat.TURN_GUARD_LATE_END; default -> throw new IllegalStateException();};
                case TURN_STAIR_PICK -> switch(this) {case ADVANCE -> Beat.TURN_STAIR_APPROACH; case ALTERNATE -> Beat.TURN_STAIR_BACK_END; case TIMEOUT -> Beat.TURN_STAIR_LATE_END; default -> throw new IllegalStateException();};
                case TURN_CELL_PICK -> switch(this) {case ADVANCE -> Beat.TURN_CELL_FOLLOW; case ALTERNATE -> Beat.TURN_CELL_INSPECT; case TIMEOUT -> Beat.TURN_CELL_LATE_END; default -> throw new IllegalStateException();};
                default -> throw new IllegalStateException("Missing turn prompt");
            };
        }
    }

    enum TransferChoice {
        UNRECORDED, ADVANCE, ALTERNATE, TIMEOUT;
        String labelFor(OpeningStory s) {
            if (this == UNRECORDED || this == TIMEOUT) return null;
            return switch (s.transferPrompt()) {
                case TRANSFER_CART_PICK -> this == ADVANCE ? "보따리 안을 확인한다." : "등불 든 남자를 따라간다.";
                case TRANSFER_NOTE_PICK -> this == ADVANCE ? "떨어진 종이를 줍는다." : "사복 남자를 따라간다.";
                case TRANSFER_OFFICE_PICK -> this == ADVANCE ? "상자를 든 일꾼을 따라간다." : "작은 방의 기록을 살핀다.";
                case TRANSFER_ESCORT_PICK -> this == ADVANCE ? "노인을 옆 창고로 부축한다." : "모습을 숨기고 행선지를 확인한다.";
                default -> throw new IllegalStateException("Missing transfer prompt");
            };
        }
        Beat resultFor(OpeningStory s) {
            return switch(s.transferPrompt()) {
                case TRANSFER_CART_PICK -> switch(this) {case ADVANCE -> Beat.TRANSFER_CART_CONTENT; case ALTERNATE -> Beat.TRANSFER_CART_GATE; case TIMEOUT -> Beat.TRANSFER_CART_LATE_END; default -> throw new IllegalStateException();};
                case TRANSFER_NOTE_PICK -> switch(this) {case ADVANCE -> Beat.TRANSFER_NOTE_READ; case ALTERNATE -> Beat.TRANSFER_NOTE_DOOR; case TIMEOUT -> Beat.TRANSFER_NOTE_LATE_END; default -> throw new IllegalStateException();};
                case TRANSFER_OFFICE_PICK -> switch(this) {case ADVANCE -> Beat.TRANSFER_OFFICE_FOLLOW; case ALTERNATE -> Beat.TRANSFER_OFFICE_READ; case TIMEOUT -> Beat.TRANSFER_OFFICE_LATE_END; default -> throw new IllegalStateException();};
                case TRANSFER_ESCORT_PICK -> switch(this) {case ADVANCE -> Beat.TRANSFER_ESCORT_AID; case ALTERNATE -> Beat.TRANSFER_ESCORT_GATE; case TIMEOUT -> Beat.TRANSFER_ESCORT_LATE_END; default -> throw new IllegalStateException();};
                default -> throw new IllegalStateException("Missing transfer prompt");
            };
        }
    }

    enum DepartChoice {
        UNRECORDED, ADVANCE, ALTERNATE, TIMEOUT;
        String labelFor(OpeningStory s) {
            if (this == UNRECORDED || this == TIMEOUT) return null;
            return switch (s.departPrompt()) {
                case DEPART_CART_PICK -> this == ADVANCE ? "일꾼을 따라 오른쪽 길로 간다." : "등불 든 남자를 따라 왼쪽 길로 간다.";
                case DEPART_NOTE_PICK -> this == ADVANCE ? "처마 밑 상인에게 길을 묻는다." : "멀어지는 푸른 옷 남자를 따라간다.";
                case DEPART_OFFICE_PICK -> this == ADVANCE ? "계단을 올라 바깥을 확인한다." : "옆 통로에서 들리는 목소리를 확인한다.";
                case DEPART_ELDER_PICK -> this == ADVANCE ? "노인을 부축해 아래 통로로 돌아간다." : "창고에 남아 다른 사람들의 일을 묻는다.";
                case DEPART_GATE_PICK -> this == ADVANCE ? "지금 열린 큰 문을 지나간다." : "왔던 길을 따라 아래 통로로 돌아간다.";
                default -> throw new IllegalStateException("Missing departure prompt");
            };
        }
        Beat resultFor(OpeningStory s) {
            return switch (s.departPrompt()) {
                case DEPART_CART_PICK -> switch(this) { case ADVANCE -> Beat.DEPART_CART_WORKER; case ALTERNATE -> Beat.DEPART_CART_LANTERN; case TIMEOUT -> Beat.DEPART_CART_LATE_END; default -> throw new IllegalStateException(); };
                case DEPART_NOTE_PICK -> switch(this) { case ADVANCE -> Beat.DEPART_NOTE_ASK; case ALTERNATE -> Beat.DEPART_NOTE_FOLLOW; case TIMEOUT -> Beat.DEPART_NOTE_LATE_END; default -> throw new IllegalStateException(); };
                case DEPART_OFFICE_PICK -> switch(this) { case ADVANCE -> Beat.DEPART_OFFICE_UP; case ALTERNATE -> Beat.DEPART_OFFICE_SIDE; case TIMEOUT -> Beat.DEPART_OFFICE_LATE_END; default -> throw new IllegalStateException(); };
                case DEPART_ELDER_PICK -> switch(this) { case ADVANCE -> Beat.DEPART_ELDER_MOVE; case ALTERNATE -> Beat.DEPART_ELDER_LISTEN; case TIMEOUT -> Beat.DEPART_ELDER_LATE_END; default -> throw new IllegalStateException(); };
                case DEPART_GATE_PICK -> switch(this) { case ADVANCE -> Beat.DEPART_GATE_ENTER; case ALTERNATE -> Beat.DEPART_GATE_BACK; case TIMEOUT -> Beat.DEPART_GATE_LATE_END; default -> throw new IllegalStateException(); };
                default -> throw new IllegalStateException("Missing departure prompt");
            };
        }
    }

    enum FinaleChoice {
        UNRECORDED, AID, TRACE, TIMEOUT;
        String labelFor(OpeningStory s) {
            if (this == UNRECORDED || this == TIMEOUT) return null;
            return switch (s.finalePrompt()) {
                case FINALE_CART_PICK -> this == AID ? "초소 경비에게 사람을 구해 달라고 알린다." : "두 사람 뒤를 따라 문 안쪽을 확인한다.";
                case FINALE_NOTE_PICK -> this == AID ? "빠져나온 남자와 함께 도움을 구하러 간다." : "남자를 처마 아래 숨기고 푸른 옷 남자를 따른다.";
                case FINALE_OFFICE_PICK -> this == AID ? "방에 남은 사람과 함께 아래 통로로 돌아간다." : "종이를 들고 나간 사람을 뒤따른다.";
                case FINALE_ELDER_PICK -> this == AID ? "갈색 옷 남자와 노인을 함께 부축한다." : "노인을 남자에게 맡기고 큰 문 쪽을 확인한다.";
                case FINALE_GATE_PICK -> this == AID ? "빠져나온 남자와 왔던 통로로 돌아간다." : "남자를 작은 창고에 숨기고 큰 문 안으로 들어간다.";
                default -> throw new IllegalStateException("Missing finale prompt");
            };
        }
        Beat resultFor(OpeningStory s) {
            return switch (s.finalePrompt()) {
                case FINALE_CART_PICK -> switch(this) { case AID -> Beat.FINALE_CART_AID; case TRACE -> Beat.FINALE_CART_TRACE; case TIMEOUT -> Beat.FINALE_CART_LATE_END; default -> throw new IllegalStateException(); };
                case FINALE_NOTE_PICK -> switch(this) { case AID -> Beat.FINALE_NOTE_AID; case TRACE -> Beat.FINALE_NOTE_TRACE; case TIMEOUT -> Beat.FINALE_NOTE_LATE_END; default -> throw new IllegalStateException(); };
                case FINALE_OFFICE_PICK -> switch(this) { case AID -> Beat.FINALE_OFFICE_AID; case TRACE -> Beat.FINALE_OFFICE_TRACE; case TIMEOUT -> Beat.FINALE_OFFICE_LATE_END; default -> throw new IllegalStateException(); };
                case FINALE_ELDER_PICK -> switch(this) { case AID -> Beat.FINALE_ELDER_AID; case TRACE -> Beat.FINALE_ELDER_TRACE; case TIMEOUT -> Beat.FINALE_ELDER_LATE_END; default -> throw new IllegalStateException(); };
                case FINALE_GATE_PICK -> switch(this) { case AID -> Beat.FINALE_GATE_AID; case TRACE -> Beat.FINALE_GATE_TRACE; case TIMEOUT -> Beat.FINALE_GATE_LATE_END; default -> throw new IllegalStateException(); };
                default -> throw new IllegalStateException("Missing finale prompt");
            };
        }
    }
    enum EntranceChoice {
        UNRECORDED, ADVANCE, CAUTION, TIMEOUT;
        String labelFor(OpeningStory s) {
            if (this == UNRECORDED || this == TIMEOUT) return null;
            return switch (s.entrancePrompt()) {
                case BENTRY_MASK_PICK -> this == ADVANCE ? "남자를 따라 문 안으로 들어간다." : "물 한 모금 부탁하며 문밖에 남는다.";
                case BENTRY_SEEN_PICK -> this == ADVANCE ? "열쇠를 두고 세 사람 모두 물러난다." : "작업대의 복제 열쇠를 챙겨 물러난다.";
                default -> throw new IllegalStateException("Missing chapter 3B entry prompt");
            };
        }
        Beat resultFor(OpeningStory s) {
            return switch (s.entrancePrompt()) {
                case BENTRY_MASK_PICK -> switch(this) {
                    case ADVANCE -> Beat.BENTRY_MASK_ENTER;
                    case CAUTION -> Beat.BENTRY_MASK_WATER;
                    case TIMEOUT -> Beat.BENTRY_MASK_URGE;
                    default -> throw new IllegalStateException();
                };
                case BENTRY_SEEN_PICK -> switch(this) {
                    case ADVANCE -> Beat.BENTRY_SEEN_LEAVE;
                    case CAUTION -> Beat.BENTRY_SEEN_TAKE;
                    case TIMEOUT -> Beat.BENTRY_SEEN_ORDER;
                    default -> throw new IllegalStateException();
                };
                default -> throw new IllegalStateException("Missing chapter 3B entry prompt");
            };
        }
    }

    enum GuardWatchChoice {
        UNRECORDED, ADVANCE, CAUTION, TIMEOUT;
        String labelFor(OpeningStory s) {
            if (this == UNRECORDED || this == TIMEOUT) return null;
            return switch (s.guardWatchPrompt()) {
                case BWATCH_MASK_PICK -> this == ADVANCE ? "등불 든 남자를 몰래 뒤따른다." : "벤치에 남아 대원들의 대화를 듣는다.";
                case BWATCH_SEEN_PICK -> this == ADVANCE ? "서진과 함께 문을 넘어간다." : "서진을 먼저 보내고 형서 곁에 남는다.";
                default -> throw new IllegalStateException("Missing chapter 3B watch prompt");
            };
        }
        Beat resultFor(OpeningStory s) {
            return switch (s.guardWatchPrompt()) {
                case BWATCH_MASK_PICK -> switch(this) {
                    case ADVANCE -> Beat.BWATCH_MASK_TRACE;
                    case CAUTION -> Beat.BWATCH_MASK_STAY;
                    case TIMEOUT -> Beat.BWATCH_MASK_LATE;
                    default -> throw new IllegalStateException();
                };
                case BWATCH_SEEN_PICK -> switch(this) {
                    case ADVANCE -> Beat.BWATCH_SEEN_SEND;
                    case CAUTION -> Beat.BWATCH_SEEN_CHILD_ONLY;
                    case TIMEOUT -> Beat.BWATCH_SEEN_TIMEOUT;
                    default -> throw new IllegalStateException();
                };
                default -> throw new IllegalStateException("Missing chapter 3B watch prompt");
            };
        }
    }

    enum GuardScoutChoice {
        UNRECORDED, ADVANCE, CAUTION, TIMEOUT;
        String labelFor(OpeningStory s) {
            if (this==UNRECORDED || this==TIMEOUT) return null;
            return switch(s.guardScoutPrompt()) {
                case BSCOUT_TRACE_PICK -> this==ADVANCE ? "열린 문틈으로 방 안을 살핀다." : "더 위험해지기 전에 벤치로 돌아간다.";
                case BSCOUT_BENCH_PICK -> this==ADVANCE ? "남자가 여기서 기다리라고 했다고 답한다." : "민우라고 이름을 밝히고 열쇠 만드는 일을 했다고 답한다.";
                case BSCOUT_PAIR_PICK -> this==ADVANCE ? "서진과 함께 계단을 올라간다." : "계단 아래에서 형서를 기다린다.";
                case BSCOUT_REAR_PICK -> this==ADVANCE ? "문을 넘어 서진과 함께 계단을 올라간다." : "서진에게 먼저 계단을 올라가 도움을 청하도록 한다.";
                default -> throw new IllegalStateException("Missing chapter 3B scout prompt");
            };
        }
        Beat resultFor(OpeningStory s) {
            return switch(s.guardScoutPrompt()) {
                case BSCOUT_TRACE_PICK -> switch(this) {
                    case ADVANCE -> Beat.BSCOUT_TRACE_PEEK;
                    case CAUTION -> Beat.BSCOUT_TRACE_RETREAT;
                    case TIMEOUT -> Beat.BSCOUT_TRACE_MISSED;
                    default -> throw new IllegalStateException();
                };
                case BSCOUT_BENCH_PICK -> switch(this) {
                    case ADVANCE -> Beat.BSCOUT_BENCH_DIRECT;
                    case CAUTION -> Beat.BSCOUT_BENCH_NAME;
                    case TIMEOUT -> Beat.BSCOUT_BENCH_SILENT;
                    default -> throw new IllegalStateException();
                };
                case BSCOUT_PAIR_PICK -> switch(this) {
                    case ADVANCE -> Beat.BSCOUT_PAIR_UP;
                    case CAUTION -> Beat.BSCOUT_PAIR_WAIT;
                    case TIMEOUT -> Beat.BSCOUT_PAIR_LATE;
                    default -> throw new IllegalStateException();
                };
                case BSCOUT_REAR_PICK -> switch(this) {
                    case ADVANCE -> Beat.BSCOUT_REAR_CROSS;
                    case CAUTION -> Beat.BSCOUT_REAR_SEND;
                    case TIMEOUT -> Beat.BSCOUT_REAR_LATE;
                    default -> throw new IllegalStateException();
                };
                default -> throw new IllegalStateException("Missing chapter 3B scout prompt");
            };
        }
    }

    enum ChapterFourPath {
        UNDECIDED(""), RESCUE("4장 A · 사람을 구할 길"), TRACE("4장 B · 숨겨진 목적지");
        final String title;
        ChapterFourPath(String title) { this.title=title; }
    }

    enum LiftOutcome { PENDING, OPEN, BROKEN }
    enum StruggleOutcome { PENDING, FREE, HELD }

    enum TextKind { NARRATION, THOUGHT, DIALOGUE }

    enum Speaker {
        FREED_CAPTIVE("풀려난 남자", "dosik.webp"),
        DOSIK("도식", "dosik.webp"),
        CARGO_PORTER("보따리를 든 남자", null),
        CARGO_CONTACT("문 안의 남자", null),
        ANVIL_KEEPER("작업실의 남자", null),
        OUTLET_KEEPER("출입문 앞의 남자", null),
        PASSAGE_RECEIVER("짐을 받는 남자", null),
        PASSAGE_UPPER("계단 위의 남자", null),
        TRUST_NEIGHBOR("골목의 여인", null),
        CROSS_PORTER("등불을 든 남자", null),
        HOLD_KEEPER("낯선 남자", null),
        ROAD_ESCORT("수레를 끄는 남자", null),
        ROAD_KEEPER("문 앞의 남자", null),
        DARK_MAN("검은 옷의 남자", null),
        PARTNER("남자의 동료", null),
        SODAM("소담", "river-girl.webp"),
        SCRIBE("회색 두건의 남자", "river-scribe.webp"),
        RIVER_MAN("낯선 남자", "river-man.webp"),
        RIVER_GIRL("여자아이", "river-girl.webp"),
        APPRENTICE("낯선 아이", "seojin.webp"),
        SEOJIN("서진", "seojin.webp"),
        PORTER("밀짚모자 남자", "outside-villager.webp"),
        MESSENGER("등불을 든 남자", "messenger.webp"),
        FAMILIAR_VOICE("낯익은 목소리", null),
        UNKNOWN_VOICE("낯선 목소리", null),
        LEFT_GUARD("왼쪽 경비대원", "watchman.webp"),
        RIGHT_GUARD("오른쪽 경비대원", "watchman.webp"),
        PRISONER("검은 외투의 남자", "prisoner.webp"),
        WATCHMAN("경비대원", "watchman.webp"),
        FERRY_WIFE("나루지기 아내", "villager-mother.webp"),
        DOOR_VOICE("문밖의 목소리", null),
        GRANDMA("짐을 멘 할머니", "grandma.webp"),
        GRANDPA("할아버지", "grandpa.webp"),
        HIDDEN_BOATMAN("배에 있던 남자", "boatman.webp"),
        BOATMAN("뱃사공", "boatman.webp"),
        NARRATOR("", null),
        MINU("민우", "minu.webp"),
        HYEONGSEO("형서", "hyeongseo.webp"),
        MANBOK("만복", "manbok.webp"),
        SOL("솔", "sol.webp"),
        DOYUN("도윤", "doyun.webp"),
        CHEOLYONG("철용", "cheolyong.webp"),
        JAEI("재이", "jaei.webp"),
        LANTERN_CHILD("등불을 든 아이", "jaei.webp"),
        BRIDGE_VOICE("멀리서 들리는 목소리", null),
        HOUSE_VOICE("집 안의 목소리", null),
        OFFICE_VOICE("문 안쪽의 목소리", null),
        STRANGER("낯선 남자", "keeper.webp"),
        KEEPER("수문 관리인", "keeper.webp"),
        FERRYMAN("돌턱에 앉은 남자", "ferryman.webp"),
        KNOWN_FERRYMAN("나루지기", "ferryman.webp"),
        BLACK_CLOAK("검은 외투의 남자", "black-cloak.webp"),
        OUTSIDE_VILLAGER("창고 앞 주민", "outside-villager.webp"),
        INSIDE_VILLAGER("창고 안 주민", "inside-villager.webp"),
        VILLAGER_MOTHER("아이를 안은 주민", "villager-mother.webp"),
        LEAD_GUARD("등불 든 경비", null), TURN_POST_GUARD("회색 두건 경비", null), TURN_KEEPER("회색 옷 남자", null), TRANSFER_CAPTIVE("갈색 옷 남자", null),
        DEPART_LANTERN("등불 든 남자", null),
        DEPART_SHOPKEEPER("상인", null),
        DEPART_ELDER("노인", null),
        FINALE_CART_CIVILIAN("문 앞 남자", null), FINALE_FORK_GUARD("길목 경비", null), FINALE_ROAD_WITNESS("젊은 남자", null),
        FINALE_CLERK("종이를 든 남자", null), FINALE_OFFICE_WITNESS("베이지색 옷 남자", null), FINALE_GATE_WITNESS("갈색빛 옷 남자", null);

        final String name;
        final String portraitSheet;

        Speaker(String name, String portraitSheet) {
            this.name = name;
            this.portraitSheet = portraitSheet;
        }
    }

    enum Expression {
        NEUTRAL("일반"), SURPRISED("놀람"), ANGRY("화남"),
        HAPPY("기쁨"), SAD("슬픔"), TENSE("긴장됨");

        final String label;

        Expression(String label) {
            this.label = label;
        }
    }

    enum Cut {
        VILLAGE("lane.webp", "비 내리는 밤의 마을과 동문 초소의 등불"),
        ARRIVAL("arrival.webp", "비 내리는 문 앞에서 검을 들고 있는 형서"),
        REQUEST("request.webp", "작업대에 검을 내려놓은 형서와 마주 보는 민우"),
        CAPTAIN_LEAVES("captain-leaves.webp", "검을 작업대에 두고 대장간을 나서는 형서"),
        BLADE_REPAIR("blade-repair.webp", "형서가 나간 뒤 대장간에서 숫돌로 칼날을 다듬는 민우"),
        DAWN("dawn.webp", "새벽 대장간에서 칼날을 닦는 민우와 스승 만복"),
        WORKBENCH("workbench.webp", "검과 가죽끈이 놓인 작업대 앞의 민우와 만복"),
        MINU_LEAVES("minu-leaves.webp", "검을 메고 대장간 문을 나서는 민우"),
        LANE("lane.webp", "새벽 골목 끝에 켜진 동문 초소의 등불"),
        GUARD_POST("guard-post.webp", "동문 초소 앞에 선 민우와 오른쪽 돌계단, 계단 중간에서 왼쪽 돌벽을 따라 이어지는 좁은 길"),
        GUARD_POST_WAIT("guard-post-wait.webp", "초소 처마 아래서 검을 안고 기다리는 민우"),
        GUARD_POST_LIGHT("guard-post-light.webp", "왼쪽 돌벽 아래 좁은 길에 번지는 희미한 불빛"),
        GUARD_POST_PATH("guard-post-path.webp", "좁은 길에서 등불을 들고 초소를 올려다보는 아이"),
        GUARD_POST_CLIMB("guard-post-climb.webp", "등불을 든 아이가 민우가 기다리는 초소로 돌계단을 오르는 모습"),
        GUARD_POST_STAIRS("guard-post-stairs.webp", "초소 아래로 이어지는 돌계단을 내려가는 민우"),
        GUARD_POST_MEET("guard-post-meet.webp", "초소 처마 아래에서 민우와 등불을 든 아이가 눈을 마주치는 모습"),
        FLOODED_STAIR_BEND("flooded-stair-bend.webp", "왼쪽으로 좁은 길이 이어지는 돌계단 굽이에서 강 건너 불빛을 바라보는 민우"),
        FLOODED_STAIRS_MEET("flooded-stairs-meet.webp", "돌계단 굽이에 선 민우와 왼쪽 돌벽 옆 좁은 길에서 등불을 든 아이"),
        GUARD_POST_RETURN("guard-post-return.webp", "재이의 등불을 따라 동문 초소 쪽으로 돌계단을 올라가는 민우"),
        DIKE_PATH("dike-path.webp", "재이의 등불을 따라 초소 뒤 둑길로 들어서는 민우"),
        DIKE_FORK("dike-fork.webp", "둑길 갈림길에 선 민우와 재이, 강 건너 수문 옆의 형서"),
        DIKE_SPLIT("dike-split.webp", "마을 쪽으로 돌아선 재이와 건너편에서 다리로 올라가는 형서"),
        DIKE_BRIDGE("dike-bridge.webp", "둑길을 걷는 민우와 다리 한가운데서 등불을 든 형서"),
        DIKE_VILLAGE("dike-village.webp", "재이와 함께 둑길을 따라 마을로 돌아가는 민우"),
        BRIDGE_HANDOFF("bridge-handoff.webp", "다리 가운데에서 칼집째 검을 형서에게 건네는 민우"),
        BRIDGE_LISTEN("bridge-listen.webp", "다리 아래에서 들리는 소리에 강 쪽을 바라보는 형서와 민우"),
        VILLAGE_FIRST_HOUSE("village-first-house.webp", "아랫골목 첫집의 문을 두드리는 재이와 돌계단 옆에 선 민우"),
        VILLAGE_WINDOW_LIGHT("village-window-light.webp", "등잔불이 켜진 첫집과 옆집으로 향하는 재이, 계단 위에 선 민우"),
        BRIDGE_LANTERN_SEARCH("bridge-lantern-search.webp", "다리에서 민우가 든 등불로 수문 아래 돌턱을 살피는 형서와 민우"),
        BRIDGE_FERRYMAN("bridge-ferryman.webp", "강물 바로 위 돌턱에 등을 기대고 앉은 나루지기"),
        VILLAGE_HOUSE_EVACUATION("village-house-evacuation.webp", "첫집에서 아이를 안고 나온 주민에게 돌계단 위의 민우가 손을 내미는 모습"),
        VILLAGE_FAMILY_JAEI("village-family-jaei.webp", "윗길 처마 아래에 선 주민과 아이, 돌아오는 재이에게 손을 흔드는 민우"),
        VILLAGE_REUNION("village-reunion.webp", "마을 윗길에서 재이와 아이를 안은 주민을 만난 민우"),
        BRIDGE_MINU_ARRIVES("bridge-minu-arrives.webp", "검을 멘 채 재이의 등불을 들고 다리 위의 형서와 마주 선 민우"),
        BRIDGE_RETURN("bridge-return.webp", "등불을 넘겨주고 마을을 향해 돌아서는 민우와 다리에 남은 형서"),
        VILLAGE_DEPART("village-depart.webp", "아이를 안은 주민을 뒤로하고 나루 창고로 향하는 재이와 민우"),
        STOREHOUSE_DOOR("storehouse-door.webp", "창고 문을 어깨로 미는 민우와 등불을 든 재이"),
        STOREHOUSE_WINDOW("storehouse-window.webp", "창고 문 오른쪽의 작은 창을 가리키는 재이"),
        STOREHOUSE_BOOST("storehouse-boost.webp", "창으로 올라가는 재이의 발을 받쳐 주는 민우"),
        STOREHOUSE_PUSH("storehouse-push.webp", "등불을 내려놓고 함께 창고 문을 미는 민우와 재이"),
        VILLAGE_CLIMB("village-climb.webp", "아이를 안은 주민과 민우가 첫집 왼쪽 돌계단을 올라가는 모습"),
        VILLAGE_MOTHER("village-mother.webp", "윗길 처마 밑에서 민우에게 남편의 소식을 묻는 주민"),
        VILLAGE_ASK("village-ask.webp", "주민 곁에서 등불을 든 재이와 이야기하는 민우"),
        VILLAGE_HANDOFF("village-handoff.webp", "재이에게 등불을 받아 들고 어깨끈을 고치는 민우"),
        BRIDGE_SIGNAL("bridge-signal.webp", "돌턱에서 다리를 올려다보며 손을 든 남자"),
        BRIDGE_SECOND_LIGHT("bridge-second-light.webp", "검을 멘 민우가 재이의 등불로 다리 아래를 비추는 모습"),
        BRIDGE_SWORD_TRANSFER("bridge-sword-transfer.webp", "두 등불 사이에서 형서에게 검을 건네는 민우"),
        BRIDGE_BOTH_LIGHTS("bridge-both-lights.webp", "검을 허리에 찬 형서 옆에서 민우가 재이의 등불로 물가를 비추는 모습"),
        CRATE_TILT("crate-tilt.webp", "창고 안에서 나무 상자의 낡은 윗판이 기울어 균형을 잃은 재이"),
        SCRATCH("scratch.webp", "기울어진 상자 윗판 옆에서 손바닥을 살피는 재이"),
        WINDOW_ROPE_FOUND("window-rope-found.webp", "기울어진 상자 옆에서 벽의 갈고리에서 꺼낸 밧줄을 안은 재이"),
        ROPE_WINDOW("rope-window.webp", "창문으로 밧줄을 내려 주는 재이와 아래에서 받아 드는 민우"),
        ROPE_WINDOW_GROUND("rope-window-ground.webp", "창 아래에 밧줄을 내려 놓고 재이를 받을 준비를 하는 민우"),
        WINDOW_EXIT("window-exit.webp", "밧줄을 내려놓고 창턱에 앉은 재이의 발을 받쳐 주는 민우"),
        SORE_HAND("sore-hand.webp", "창고 밖에서 재이의 다친 손을 살피는 민우"),
        SORE_HAND_WRAPPED("sore-hand-wrapped.webp", "민우가 재이의 다친 왼손에 천을 감아 주는 모습"),
        DOOR_LIFT("door-lift.webp", "민우가 창고 오른쪽 문을 들어 올리고 재이가 미는 모습"),
        DOOR_OPEN("door-open.webp", "안으로 열린 창고 문을 지나 등불을 든 재이를 따라가는 민우"),
        ROPE_HOOK("rope-hook.webp", "창문 옆 벽에 걸린 밧줄을 가리키는 재이와 민우"),
        BLANKET("blanket.webp", "밧줄을 어깨에 멘 민우와 선반의 담요를 발견한 재이"),
        BRIDGE_SHOUT("bridge-shout.webp", "민우가 등불을 비추는 동안 나루지기를 부르는 형서"),
        TWO_LANTERNS("two-lanterns.webp", "등불을 하나씩 나눠 들고 마을로 떠나는 민우와 다리에 남은 형서"),
        RETURN_TO_FAMILY("return-to-family.webp", "등불을 들고 돌아온 민우와 처마 아래서 기다리던 재이와 모자"),
        DOOR_ADVICE("door-advice.webp", "창고로 향하려는 두 사람을 불러 세운 주민"),
        CARRY_ROPE("carry-rope.webp", "닫힌 창고 문 앞을 떠나는 민우와 재이, 민우 어깨에 걸린 밧줄"),
        CARRY_BLANKET("carry-blanket.webp", "열린 창고 문을 뒤로하고 밧줄과 담요를 챙겨 가는 민우와 재이"),
        CALL_RAILING("call-railing.webp", "난간 옆에 밧줄을 내려놓고 아래를 향해 외치는 민우"),
        CALL_BLANKET("call-blanket.webp", "난간 옆에 밧줄과 담요를 내려놓고 아래를 향해 외치는 민우"),
        BRIDGE_ROPE("bridge-rope.webp", "밧줄을 메고 돌아온 민우와 다친 손을 감싼 재이, 다리에서 기다리던 형서"),
        BRIDGE_BLANKET("bridge-blanket.webp", "밧줄과 담요를 가지고 다리 위 형서에게 돌아온 민우와 재이"),
        FERRYMAN_RELIEF("ferryman-relief.webp", "가족 소식을 듣고 안도하는 나루지기"),
        FLOOD_RELIEF("flood-relief.webp", "발밑까지 물이 차오른 돌턱에서 가족 소식에 안도하는 나루지기"),
        LEDGE_FLOODED("ledge-flooded.webp", "돌턱을 넘어 나루지기의 발까지 차오른 강물"),
        LOWER_ROPE("lower-rope.webp", "재이가 등불을 비추고 형서와 민우가 다리 아래로 밧줄을 내리는 모습"),
        LOWER_ROPE_HURT("lower-rope-hurt.webp", "다친 왼손을 감싼 재이가 등불을 비추고 형서와 민우가 밧줄을 내리는 모습"),
        ROPE_DRIFT("rope-drift.webp", "돌턱에 앉은 나루지기가 뻗은 손에서 멀어지는 밧줄"),
        ROPE_FLOOD("rope-flood.webp", "발까지 물에 잠긴 나루지기가 물살에 밀리는 밧줄을 향해 팔을 뻗는 모습"),
        ROPE_LIFT("rope-lift.webp", "물 위로 올라온 밧줄 끝과 돌벽에 등을 기댄 나루지기"),
        ROPE_LIFT_HIGH("rope-lift-high.webp", "물 위로 올라온 밧줄 끝과 발이 물에 잠긴 나루지기"),
        TREE_NEAR("tree-near.webp", "돌턱을 향해 떠내려오는 커다란 나무와 나루지기"),
        TREE_NEAR_HIGH("tree-near-high.webp", "물이 차오른 돌턱을 향해 떠내려오는 커다란 나무와 나루지기"),
        TREE_HIT("tree-hit.webp", "나루지기가 밧줄을 잡는 순간 돌턱에 부딪힌 나무"),
        TREE_HIT_HIGH("tree-hit-high.webp", "물에 잠긴 돌턱에 나무가 부딪혀 고통스러워하는 나루지기"),
        ROPE_PULL("rope-pull.webp", "밧줄을 거둬 든 민우와 물가를 살피는 형서와 재이"),
        ROPE_PULL_HURT("rope-pull-hurt.webp", "왼손을 감싼 재이와 밧줄을 거둬 든 민우, 물가를 살피는 형서"),
        LAMP_SWITCH("lamp-switch.webp", "손을 다친 재이에게서 등불을 건네받는 형서"),
        LAMP_RAISED("lamp-raised.webp", "재이가 등불을 높이 들고 민우가 밧줄을 준비하는 모습"),
        CAPTAIN_LAMP("captain-lamp.webp", "손을 다친 재이 대신 형서가 등불로 돌턱을 비춘다"),
        MINU_THROW("minu-throw-normal.webp", "민우가 던진 밧줄이 나루지기가 앉은 돌턱을 향해 날아간다"),
        MINU_THROW_HIGH("minu-throw-high.webp", "민우가 던진 밧줄이 물에 잠긴 돌턱의 나루지기를 향해 날아간다"),
        HURT_THROW("hurt-throw-normal.webp", "형서가 등불을 비추고 민우가 나루지기에게 밧줄을 던진다"),
        CATCH_THROW("catch-throw.webp", "무릎 위에 떨어진 밧줄을 붙잡은 나루지기"),
        CATCH_THROW_HIGH("catch-throw-high.webp", "물에 잠긴 돌턱에서 무릎 위에 떨어진 밧줄을 붙잡은 나루지기"),
        CATCH_CURRENT("catch-current.webp", "돌턱 곁으로 흘러온 밧줄을 잡는 나루지기"),
        CATCH_CURRENT_HIGH("catch-current-high.webp", "물이 차오른 돌턱 곁으로 흘러온 밧줄을 잡는 나루지기"),
        CAPTAIN_THROW("captain-throw.webp", "다급하게 난간 너머로 밧줄을 던지는 형서"),
        HAUL("haul.webp", "형서와 민우가 밧줄을 당기고 난간 밖으로 밧줄이 이어지는 모습"),
        OVER_RAIL("over-rail.webp", "형서와 민우가 나루지기를 부축해 다리 위로 올리는 모습"),
        SAFE_DECK("safe-deck.webp", "난간에 등을 대고 앉아 숨을 고르는 나루지기와 세 사람"),
        WRAP_BLANKET("wrap-blanket.webp", "나루지기의 어깨에 붉은 담요를 덮어 주는 재이"),
        WRAP_CLOAK("wrap-cloak.webp", "나루지기에게 자신의 감색 망토를 벗어 주는 형서"),
        POINT_BLANKET("point-blanket.webp", "붉은 담요를 두르고 수문 관리소을 가리키는 나루지기와 세 사람"),
        POINT_CLOAK("point-cloak.webp", "형서의 감색 망토를 두르고 수문 관리소을 가리키는 나루지기와 세 사람"),
        UPSTREAM("upstream.webp", "밧줄을 들고 상류 쪽으로 이동하는 두 사람과 등불을 든 재이"),
        UPSTREAM_DROP("upstream-drop.webp", "상류 쪽 난간에서 밧줄을 내리는 민우와 형서"),
        GATE_LIT("gate-lit.webp", "수문 관리소의 창문에 비친 희미한 불빛과 사람 그림자"),
        GATE_DARK("gate-dark.webp", "불이 꺼진 수문 관리소의 창과 굳게 닫힌 문, 처마 밑 등불"),
        ESCORT_BLANKET("escort-blanket.webp", "붉은 담요를 두른 나루지기를 부축하는 형서와 재이"),
        ESCORT_CLOAK("escort-cloak.webp", "형서의 망토를 두른 나루지기를 부축하는 두 사람"),
        SUBMERGED("submerged.webp", "나루지기가 앉아 있던 돌턱을 완전히 덮은 강물"),
        PASS_LANTERN("pass-lantern.webp", "다리 위에서 민우에게 등불의 손잡이를 건네는 재이"),
        PASS_LANTERN_HURT("pass-lantern-hurt.webp", "왼손에 천을 감은 재이가 오른손으로 등불을 건네는 모습"),
        OFFICE_FORK("office-fork.webp", "다리 끝에서 왼쪽 윗길과 오른쪽 수문 관리소로 갈라지는 돌길"),
        OFFICE_DOOR("office-door.webp", "등불을 들고 수문 관리소 문 앞에 선 민우"),
        BAR_DETAIL("bar-detail.webp", "관리소 문 바깥쪽에 가로로 걸린 굵은 나무 막대"),
        LIFT_BAR("lift-bar.webp", "등불을 내려놓고 나무 막대를 들어 올리려는 민우"),
        FUGITIVE("fugitive.webp", "관리소 옆길로 달아나는 검은 옷의 사람을 발견한 민우"),
        OFFICE_SPLIT("office-split.webp", "막대로 잠긴 문과 골목으로 달아나는 사람"),
        FREE_PANELS("free-panels.webp", "달아나는 사람을 뒤로하고 문에 걸린 막대를 붙잡는 민우"),
        OFFICE_OPEN("office-open.webp", "열린 문으로 나온 남자를 부축하는 민우"),
        KEEPER_STANDS("keeper-stands.webp", "큰 나무 바퀴 옆에서 민우와 이야기하는 남자"),
        CHASE_PANELS("chase-panels.webp", "문에서 돌아서서 골목으로 뛰어든 민우와 검은 옷의 사람"),
        CHASE_ALLEY("chase-alley.webp", "빗속에서 검은 옷의 사람을 뒤쫓는 민우"),
        CHASE_WALL("chase-wall.webp", "돌담에 걸린 검은 외투 아래 드러난 남색 옷과 떨어진 장식"),
        CHASE_FORK("chase-fork.webp", "낮은 돌담 너머 여러 갈래의 빈 길을 바라보는 민우"),
        BADGE("badge.webp", "빗물에 젖은 손바닥 위에 놓인 경비대 문양 장식"),
        CHASE_BACK("chase-back.webp", "등불을 들고 혼자서 관리소 쪽으로 되돌아가는 민우"),
        OFFICE_FLOOD("office-flood.webp", "물이 문턱까지 차오른 관리소 앞에 돌아온 민우"),
        RETURN_BAR("return-bar.webp", "돌아온 민우가 문에 걸린 나무 막대를 들어 올리는 모습"),
        KEEPER_SEATED("keeper-seated.webp", "관리소 안에서 허리를 감싸고 벽에 기대앉은 남자와 민우"),
        WHEEL_STANDING("wheel-standing.webp", "바퀴 옆에 선 관리인과 무릎을 꿇은 민우"),
        WHEEL_SEATED("wheel-seated.webp", "벽에 기대앉은 관리인과 바퀴 앞에 무릎을 꿇은 민우"),
        CHAIN("chain.webp", "나무 바퀴 아래 끊어진 쇠사슬의 양쪽 끝"),
        OFFICE_ARRIVAL("office-arrival.webp", "관리소의 열린 문 앞에 도착한 형서와 재이"),
        GROUP_STANDING("group-standing.webp", "관리소에서 형서와 재이에게 당시 상황을 설명하는 관리인"),
        GROUP_SEATED("group-seated.webp", "허리를 다친 관리인 옆에 무릎을 꿇고 앉은 재이"),
        PIN_HANDOFF("pin-handoff.webp", "형서에게 경비대 문양 장식을 보여 주는 민우"),
        PIN_REVERSE("pin-reverse.webp", "경비대 문양이 새겨진 앞면과 이름을 지운 흔적이 있는 뒷면"),
        TOOLS_SEARCH("tools-search.webp", "공구함을 열고 물건을 뒤지는 재이"),
        TOOLS_EMPTY("tools-empty.webp", "망치와 집게, 쇠못들 옆으로 텅 비어 있는 공구함 오른쪽 칸"),
        CRATE_HANDLE("crate-handle.webp", "밧줄과 도르래 아래에 놓인 큰 상자의 손잡이를 가리키는 민우"),
        CRATE_RING("crate-ring.webp", "나무 상자에 달린 굵은 쇠고리 손잡이를 들어 보는 민우"),
        HOLD_KEEPER("hold-keeper.webp", "쇠사슬 양쪽을 잡아 주는 관리인과 형서, 가운데에서 작업하는 민우"),
        HOLD_JAEI("hold-jaei.webp", "재이와 형서가 쇠사슬 양쪽을 잡고 민우가 쇠고리를 끼우는 모습"),
        HOLD_LAMP("hold-lamp.webp", "재이가 등불을 비추고 형서와 민우가 함께 쇠사슬을 들어 올리는 모습"),
        FIX_PANELS("fix-panels.webp", "상자 손잡이를 떼어 내고 관리인과 형서의 도움을 받아 쇠사슬을 잇는 민우"),
        FIX_PANELS_JAEI("fix-panels-jaei.webp", "상자 손잡이를 떼어 내고 재이와 형서의 도움을 받아 쇠사슬을 잇는 민우"),
        FIX_PANELS_LAMP("fix-panels-lamp.webp", "재이가 비추는 등불 아래에서 상자 손잡이로 쇠사슬을 잇는 민우와 형서"),
        LINKED("linked.webp", "큰 쇠고리로 다시 연결된 쇠사슬"),
        WHEEL_READY("wheel-ready.webp", "수문을 열려다 뒤를 돌아보는 형서와 재이"),
        OPEN_WINDOW("open-window.webp", "관리소 뒤쪽 창문을 열고 나루를 살펴보는 재이"),
        PIER("pier.webp", "나루 입구의 종과 선착장에 묶인 배 한 척에 켜진 등불"),
        PIER_HIGH("pier-high.webp", "선착장이 물에 잠긴 나루와 배 한 척에 켜진 등불"),
        TOOLS_FLOOD("tools-flood.webp", "관리소 바닥에 밀려든 물에 떠밀리는 공구함"),
        ROLES("roles.webp", "나무 바퀴 앞에서 민우와 재이에게 말을 건네는 형서"),
        BELL("bell.webp", "나루 입구에 걸린 커다란 종과 그 옆의 선착장"),
        BELL_HIGH("bell-high.webp", "나루 입구에 걸린 커다란 종과 물에 잠긴 선착장"),
        STAY("stay.webp", "나루로 향하는 형서를 보며 바퀴 옆에서 기다리는 민우와 재이"),
        STAY_HIGH("stay-high.webp", "창밖으로 물에 잠긴 나루를 보며 종소리를 기다리는 민우와 재이"),
        DESCEND("descend.webp", "등불을 들고 나루를 향해 돌계단을 내려가는 민우"),
        DESCEND_HIGH("descend-high.webp", "물에 잠긴 선착장 쪽으로 등불을 들고 달려가는 민우"),
        SIGNAL_RETURN("signal-return.webp", "등불을 든 남자를 부축해 나루 계단을 오르는 형서"),
        SIGNAL_RETURN_HIGH("signal-return-high.webp", "물에 잠긴 선착장을 헤치고 남자와 함께 올라오는 형서"),
        SIGNAL_BELL("signal-bell.webp", "남자를 대피시키고 나루 입구의 종을 치는 형서"),
        SIGNAL_BELL_HIGH("signal-bell-high.webp", "물에 잠긴 나루 위쪽 종각에서 종을 치는 형서"),
        WIND("wind.webp", "나무 바퀴 양쪽에서 함께 힘을 주는 민우와 재이"),
        WIND_HURT("wind-hurt.webp", "붕대를 감은 손을 가슴에 대고 한 손으로 민우를 돕는 재이"),
        GATE_CRACK("gate-crack.webp", "조금 열린 수문 아래로 새어 나오는 물"),
        LINK_GAP("link-gap.webp", "수문으로 이어지는 팽팽한 쇠사슬과 틈이 벌어진 수리용 고리"),
        GATE_RAISED("gate-raised.webp", "절반쯤 열린 수문 아래로 쏟아지는 물"),
        WHEEL_STOP("wheel-stop.webp", "바퀴가 돌아가지 않도록 나무 막대를 끼우는 민우"),
        DRAIN_PANELS("drain-panels.webp", "열린 수문과 물이 빠지며 드러난 돌계단"),
        DROP_PANELS("drop-panels.webp", "다시 닫힌 수문과 물이 밀려든 아랫골목"),
        LOCK_PANELS("lock-panels.webp", "조금 열린 수문과 물이 문턱을 넘어선 첫집"),
        BOAT_COVER("boat-cover.webp", "등불로 배 안에 덮인 천을 비추는 민우"),
        BOAT_PEEK("boat-peek.webp", "천 밑에서 고개를 내미는 남자와 민우"),
        BOAT_TALK("boat-talk.webp", "배 안에 앉아 민우에게 이야기하는 뱃사공"),
        BOAT_EXIT("boat-exit.webp", "민우의 손을 잡고 배에서 내리는 뱃사공"),
        BOAT_COVER_HIGH("boat-cover-high.webp", "물에 잠긴 선착장에서 배 안에 덮인 천을 비추는 민우"),
        BOAT_PEEK_HIGH("boat-peek-high.webp", "물에 잠긴 선착장 앞 배에서 천을 걷고 고개를 내미는 남자"),
        BOAT_TALK_HIGH("boat-talk-high.webp", "물에 잠긴 선착장에 선 민우와 배 안의 뱃사공"),
        BOAT_EXIT_HIGH("boat-exit-high.webp", "물에 잠긴 선착장에서 뱃사공이 내리는 것을 돕는 민우"),
        BOAT_MEMORY("boat-memory.webp", "나무 선착장 위에서 뱃사공에게 배를 요구하는 검은 외투의 남자"),
        BOAT_THEFT("boat-theft.webp", "넘어진 뱃사공과 배를 타고 멀어지는 검은 외투의 남자"),
        FAR_LIGHT("far-light.webp", "강 건너 나무 옆에 묶인 배와 숲으로 향하는 등불"),
        FAR_DARK("far-dark.webp", "불빛이 사라진 숲과 물가에 묶인 배"),
        BOAT_PLEA("boat-plea.webp", "민우의 팔을 붙잡고 간절히 부탁하는 뱃사공"),
        BOAT_SECURE("boat-secure.webp", "민우와 뱃사공이 함께 말뚝에 배를 묶는 모습"),
        BOAT_BELL("boat-bell.webp", "뱃사공과 함께 종각에 올라 두 줄에 매달린 통나무로 종을 치는 민우"),
        BOAT_ADRIFT("boat-adrift.webp", "밧줄이 끊어져 물살에 떠내려가는 빈 배"),
        TIE_PANELS("tie-panels.webp", "말뚝에 단단히 고정한 배와 물에 잠긴 아랫골목"),
        RING_PANELS("ring-panels.webp", "물이 빠진 아랫골목과 물살에 떠내려가는 나룻배"),
        LATE_PANELS("late-panels.webp", "물에 잠긴 아랫골목과 멀어지는 나룻배"),
        WHEEL_RELIEF("wheel-relief.webp", "창밖으로 물이 빠지는 모습을 보며 기뻐하는 재이와 바퀴 옆에 앉은 민우"),
        WHEEL_LOCKED("wheel-locked.webp", "고정한 바퀴 옆에서 불어난 강물을 바라보는 민우와 재이"),
        WHEEL_RUPTURE("wheel-rupture.webp", "끊어진 쇠사슬 앞에서 벌어진 고리를 든 민우와 놀란 재이"),
        KEEPER_EXIT("keeper-exit.webp", "관리소 문을 나서는 수문 관리인과 양쪽에서 기다리는 민우와 재이"),
        KEEPER_SUPPORT("keeper-support.webp", "다친 수문 관리인을 양쪽에서 부축해 나오는 재이와 민우"),
        CAPTAIN_ASCENT("captain-ascent.webp", "등불을 들고 뱃사공과 함께 돌계단을 올라오는 형서"),
        REUNION("reunion.webp", "관리소 앞에서 민우와 이야기하는 형서와 뱃사공"),
        CAPTAIN_COMFORT("captain-comfort.webp", "고개 숙인 민우의 어깨에 손을 얹는 형서"),
        BOAT_MOORED("boat-moored.webp", "선착장에 서서 말뚝에 묶인 배를 바라보는 민우와 뱃사공"),
        BOAT_FAREWELL("boat-farewell.webp", "멀어지는 배를 바라보는 민우의 어깨를 감싸는 뱃사공"),
        PIER_VOICES("pier-voices.webp", "빈 나루에서 고개를 떨군 뱃사공과 윗길로 향하는 주민들을 바라보는 민우"),
        PIER_ASCENT("pier-ascent.webp", "돌계단을 오르는 민우와 뱃사공을 맞이하는 형서와 재이"),
        REUNION_RIVER("reunion-river.webp", "형서와 일행이 강 건너편을 바라보는 모습"),
        STREET_DRAINED("street-drained.webp", "물이 빠져 문턱과 돌계단이 드러난 아랫골목 첫집"),
        STREET_OVERFLOW("street-overflow.webp", "첫집 문을 두드릴 만큼 물이 불어난 아랫골목"),
        DIKE_PARTY("dike-party.webp", "형서와 민우를 따라 둑길을 걷는 재이와 뱃사공과 관리인"),
        DIKE_SUPPORT("dike-support.webp", "민우와 형서 뒤에서 관리인을 부축해 둑길을 걷는 뱃사공과 재이"),
        GUARD_RUN("guard-run.webp", "비 내리는 둑길에서 등불을 들고 달려오는 경비대원"),
        GUARD_FACE("guard-face.webp", "철용을 다그치는 형서와 놀란 민우"),
        GUARD_PAPER("guard-paper.webp", "품에서 접은 종이를 꺼내는 철용"),
        ORDER_LAMP("order-lamp.webp", "등불에 종이를 비춰 보는 형서와 그 옆의 민우"),
        FALSE_ORDER("false-order.webp", "붉은 도장이 찍힌 명령서. 북문에 도적이 나타났다. 동문을 순찰 중인 대원들은 즉시 북문으로 이동하라. 동문 경비대장 형서"),
        OPEN_DRAWER("open-drawer.webp", "초소 안 책상 아래에 살짝 열린 나무 서랍"),
        EAST_FORK("east-fork.webp", "왼쪽 마을 윗길과 오른쪽 동문 초소로 갈라지는 길에 선 일행"),
        ORDER_HANDOFF("order-handoff.webp", "갈림길에서 민우에게 종이를 건네는 형서"),
        POST_PANELS("post-panels.webp", "초소로 향하는 민우와 형서, 빗길에 남은 발자국"),
        VILLAGE_PANELS("village-panels.webp", "마을로 달려가는 철용과 민우와 재이, 윗길에서 손을 뻗는 할머니"),
        TRACK_SEARCH("track-search.webp", "초소 앞에서 등불을 낮춰 발자국을 살피는 형서와 민우"),
        TRACK_HEEL("track-heel.webp", "빗물이 고인 진흙 위에 뒤꿈치 왼쪽이 비어 있는 왼발 자국"),
        TRACK_DOOR("track-door.webp", "초소 안으로 이어지는 발자국을 따라가는 두 사람"),
        DESK_KEY("desk-key.webp", "작은 열쇠를 든 형서와 민우 앞에 열린 서랍 속 도장과 인주, 종이"),
        SEAL_DRAWER("seal-drawer.webp", "서랍 안에 놓인 나무 도장과 붉은 인주"),
        SEAL_INK("seal-ink.webp", "도장을 살펴보는 형서의 손끝에 묻은 붉은 인주"),
        DESK_PAPER("desk-paper.webp", "서랍 뒤에 끼어 있는 종이를 발견한 민우"),
        DRAFT_ORDER("draft-order.webp", "구겨진 종이에 적힌 글. 아랫골목에 있는 주민들을 모두 나루 창고로 대피시켜라. 대피가 끝나면 창고의 문을…"),
        DRAFT_PAIR("draft-pair.webp", "두 장의 명령서를 나란히 놓고 비교하는 민우와 형서"),
        ELDER_PLEA("elder-plea.webp", "어린아이와 함께 윗길에 선 할머니가 철용에게 도움을 청하는 모습"),
        ELDER_GUIDE("elder-guide.webp", "등불을 든 재이와 철용, 민우"),
        PORCH_HIGH("porch-high.webp", "아래쪽까지 물이 차오른 두 번째 집"),
        PORCH_LOW("porch-low.webp", "물이 빠진 마당과 마루 끝에 앉은 할아버지"),
        PORCH_FLOODED("porch-flooded.webp", "물이 찬 마당과 마루 끝에 앉은 할아버지"),
        CARRY_START("carry-start.webp", "할아버지를 업고 젖은 돌계단 아래에 선 철용과 민우"),
        CARRY_START_HIGH("carry-start-high.webp", "발목까지 물이 찬 돌계단 아래에 선 철용과 민우"),
        CARRY_ELDER("carry-elder.webp", "할아버지를 업고 돌계단을 올라가는 철용과 옆에서 돕는 민우"),
        CARRY_FLOODED("carry-flooded.webp", "물에 잠긴 돌계단에서 할아버지를 업고 오르는 철용과 민우"),
        ELDER_REUNION("elder-reunion.webp", "윗길에서 다시 만나 손을 잡는 할머니와 할아버지"),
        ELDER_TALK("elder-talk.webp", "할머니의 이야기를 듣고 놀란 철용과 민우"),
        CLOAK_MEMORY("cloak-memory.webp", "할머니의 기억 속에서 검은 외투를 입고 주민들을 안내하던 남자"),
        ELDER_BADGE("elder-badge.webp", "할머니에게 경비대 장식을 보여 주는 민우"),
        CROWD_STORE("crowd-store.webp", "나루 창고 앞에 모여든 주민들의 등불을 바라보는 세 사람"),
        POST_DEPARTURE("post-departure.webp", "등불을 든 민우와 형서가 초소를 나서는 모습"),
        POST_APPROACH("post-approach.webp", "창고 앞에 모인 주민들을 향해 가는 민우와 형서"),
        VILLAGE_APPROACH("village-approach.webp", "빗속에서 창고로 서두르는 철용과 민우, 재이"),
        STORE_KNOCK("store-knock.webp", "닫힌 창고 문을 두드리는 주민에게 다가가는 민우"),
        STORE_LIFT("store-lift.webp", "창고 오른쪽 문짝을 들어 올려 보는 민우"),
        STORE_PUSH("store-push.webp", "창고 문을 어깨로 밀어 보는 민우"),
        STORE_LISTEN("store-listen.webp", "창고 문에 귀를 대고 안쪽 소리를 듣는 민우"),
        STORE_BAR("store-bar.webp", "창고 안에서 문을 나무 막대로 잠그고 모여 있는 주민들"),
        CAPTAIN_CALL("captain-call.webp", "문 앞에서 창고 안의 주민들을 부르는 형서와 민우"),
        GUARD_CALL("guard-call.webp", "창고 안의 주민들을 부르는 철용과 그 옆의 민우, 재이"),
        STORE_VOICES("store-voices.webp", "창고 문 오른쪽의 작은 창을 올려다보는 민우"),
        STORE_MOTHER("store-mother.webp", "아이를 안고 높은 창가에 다가온 주민을 아래에서 올려다보는 민우"),
        STORE_GLANCE("store-glance.webp", "민우의 질문에 창고 안쪽을 돌아보는 주민"),
        STORE_PEEK("store-peek.webp", "두 손으로 높은 창턱을 잡고 몸을 끌어올려 창고 안을 들여다보는 민우"),
        CLOAK_BACK("cloak-back.webp", "창고 안쪽에서 주민들 사이에 등을 보이고 선 검은 외투의 남자"),
        CLOAK_TURN("cloak-turn.webp", "얼굴이 그늘에 가려진 채 창 쪽으로 고개를 돌리는 남자"),
        STORE_DUCK("store-duck.webp", "들키지 않도록 창문 아래로 몸을 숙인 민우"),
        CLOAK_SHADOW("cloak-shadow.webp", "창문 불빛을 가린 검은 그림자와 그 아래 숨은 민우"),
        CLOAK_QUESTION("cloak-question.webp", "창고 안에서 아이를 안은 주민에게 말을 거는 검은 외투의 남자"),
        CLOAK_LOOK("cloak-look.webp", "창밖의 주민들을 살피는 남자와 창문 아래 숨죽인 민우"),
        CLOAK_TAP("cloak-tap.webp", "젖은 창턱을 손가락으로 두드리는 검은 소매의 남자"),
        SIGNAL_STEPS("signal-steps.webp", "주민들 사이에서 창고 옆으로 향하는 발걸음"),
        SIGNAL_HIDE("signal-hide.webp", "창고 옆 길 왼쪽 돌 뒤로 몸을 숨기는 민우"),
        SIGNAL_HAT("signal-hat.webp", "높은 창문을 올려다보는 밀짚모자 차림의 주민"),
        SIGNAL_NOTE("signal-note.webp", "창밖으로 내민 검은 소매 아래 접힌 종이를 향해 손을 뻗는 주민"),
        PAPER_FALL("paper-fall.webp", "주민의 손에서 미끄러지는 종이"),
        PAPER_CHOICE("paper-choice.webp", "돌 뒤에 숨은 민우의 발치로 날아온 종이와 다가오는 발"),
        PAPER_PICKUP("paper-pickup.webp", "허리를 굽혀 젖은 바닥에서 종이를 줍는 주민"),
        PAPER_REFLECTION("paper-reflection.webp", "돌 틈에 고인 빗물에 비친 민우의 얼굴"),
        PAPER_TAKEN("paper-taken.webp", "종이를 집어 든 민우를 보고 놀란 주민"),
        PAPER_OPEN("paper-open.webp", "달아나는 주민을 뒤로하고 종이를 펼쳐 보는 민우"),
        PAPER_TRAIL("paper-trail.webp", "돌계단을 내려가는 주민을 멀찍이 따라가는 민우"),
        PAPER_BUNDLE("paper-bundle.webp", "주민의 짐에서 굴러 나와 빗물에 반짝이는 작은 물건"),
        PAPER_FLIGHT("paper-flight.webp", "짐을 던지고 빗속으로 달아나는 밀짚모자 차림의 주민"),
        PAPER_FOUND("paper-found.webp", "종이를 움켜쥔 채 아래를 내려다보는 주민"),
        PAPER_STAIRS("paper-stairs.webp", "짐을 멘 채 창고 옆 돌계단을 내려가는 주민"),
        TAKE_PANELS("take-panels.webp", "돌 뒤에서 종이를 낚아채고 일어선 민우와 놀란 주민"),
        FOLLOW_PANELS("follow-panels.webp", "몸을 숨긴 민우와 종이를 주워 돌계단으로 향하는 주민"),
        PAPER_LATE_PANELS("paper-late-panels.webp", "종이를 주운 주민이 빗물에 비친 민우를 발견하는 순간"),
        LETTER_WIPE("letter-wipe.webp", "처마 아래에서 종이에 묻은 빗물을 닦는 민우"),
        FORGERY("forgery.webp", "대장장이 만복에게. 그대의 제자 민우가 수문에서 크게 다쳤다. 지금 강 건너편에 있는 큰 나무 아래에서 보호하고 있으니 이 글을 전한 자를 따라오도록 하라. 동문 경비대장 형서"),
        LETTER_GATHER("letter-gather.webp", "종이를 든 채 주민이 버린 짐을 챙기는 민우"),
        REPORT_CAPTAIN("report-captain.webp", "민우가 형서에게 주민이 달아난 쪽을 가리킨다"),
        LETTER_CAPTAIN("letter-captain.webp", "민우가 건넨 명령서를 읽는 형서"),
        REPORT_GUARD("report-guard.webp", "나루 창고 앞에서 철용과 재이에게 돌아온 민우"),
        LETTER_GUARD("letter-guard.webp", "민우와 재이가 지켜보는 가운데 명령서를 읽는 철용"),
        SMITH_ALLEY("smith-alley.webp", "골목 담장 뒤에서 대장간으로 향하는 주민을 지켜보는 민우"),
        SMITH_KNOCK("smith-knock.webp", "짐을 내려놓고 종이를 든 채 대장간 문을 두드리는 주민"),
        SMITH_TALK("smith-talk.webp", "문을 열고 밀짚모자를 쓴 주민과 마주한 만복"),
        SMITH_OFFER("smith-offer.webp", "대장간 문 앞에서 만복에게 종이를 건네는 주민"),
        SMITH_READ("smith-read.webp", "명령서를 펼쳐 읽는 만복"),
        LOOK_STREET("look-street.webp", "골목을 살펴보는 밀짚모자를 쓴 주민"),
        LOOK_PLAYER("look-player.webp", "민우 쪽을 바라보는 주민"),
        LOOK_SHOP("look-shop.webp", "문턱 안쪽에서 편지를 읽는 만복과 대장간 밖에서 그를 바라보는 주민"),
        SMITH_CROSS("smith-cross.webp", "주민이 다른 곳을 보는 틈에 창문으로 이동하는 민우"),
        SMITH_TAP("smith-tap.webp", "대장간의 창틀을 두드리는 민우"),
        SMITH_SIGNAL("smith-signal.webp", "창문 너머로 만복에게 조용히 해 달라는 신호를 보내는 민우"),
        SMITH_GRAB("smith-grab.webp", "주민이 민우를 발견하고 만복의 손에서 종이를 낚아채는 모습"),
        SMITH_REUNION("smith-reunion.webp", "주민이 도망치는 사이 대장간 앞에서 마주한 만복과 민우"),
        CASE_OPEN("case-open.webp", "금속 통에서 꺼낸 붉은 인주가 묻은 도장"),
        CASE_PAPER("case-paper.webp", "짐 속의 빈 종이와 붓, 인주"),
        BLANK("blank.webp", "도장을 찍기 위해 돌 위에 펼쳐 둔 빈 종이"),
        TICKET_MARK("ticket-mark.webp", "망치 모양이 새겨진 나무패를 들여다보는 민우"),
        TICKET_MEMORY("ticket-memory.webp", "만복이 대장간에서 손님에게 나무패를 건네던 기억"),
        TICKET_NUMBER("ticket-number.webp", "나무패 뒷면에 새겨진 숫자 17"),
        FORGE_RUSH("forge-rush.webp", "주민이 남긴 짐을 메고 대장간 앞에 도착한 민우"),
        FORGE_STARTLE("forge-startle.webp", "민우가 문을 열고 들어오자 작업대 앞에서 놀란 만복"),
        FORGE_READ("forge-read.webp", "짐을 내려놓은 민우와 종이를 펼쳐 읽는 만복"),
        FORGE_RELIEF("forge-relief.webp", "문을 닫고 작업대 앞에서 만복과 이야기하는 민우"),
        FORGE_FEIGN("forge-feign.webp", "문가에서 이마를 짚으며 주민과 이야기하는 만복"),
        FORGE_BRIM("forge-brim.webp", "밀짚모자를 눌러쓰는 주민"),
        FORGE_DROP("forge-drop.webp", "골목을 바라보며 짐을 드는 주민과 그 뒤로 떨어지는 작은 나무패"),
        FORGE_FLEE("forge-flee.webp", "빗속을 달려가는 주민과 돌바닥에 남은 나무패"),
        SEAL_CAPTAIN("seal-captain.webp", "창고 앞에서 민우가 건넨 도장을 확인하는 형서"),
        SEAL_GUARD("seal-guard.webp", "민우와 재이 앞에서 도장을 확인하는 철용"),
        FORGE_BUNDLE("forge-bundle.webp", "작업대에 풀어 놓은 짐과 붉은 도장, 종이와 붓, 나무패"),
        FORGE_TICKET("forge-ticket.webp", "민우가 한 손에 든 작은 17번 나무패를 살피는 만복"),
        LEDGER_SEARCH("ledger-search.webp", "작업대에 펼친 장부의 기록을 짚는 만복과 옆에서 지켜보는 민우"),
        LEDGER_BADGE("ledger-badge.webp", "민우가 만복에게 보여 주는 둥근 경비대 장식"),
        LEDGER_CLASP("ledger-clasp.webp", "만복의 손가락이 가리키는 장식 뒷면의 흠집"),
        LEDGER_SAMPLE("ledger-sample.webp", "다른 장식의 고리를 가리키며 설명하는 만복"),
        LEDGER_PAGE("ledger-page.webp", "열일곱 번째. 맡긴 물건 경비대 장식. 수리 내용 부러진 고리 교체. 장식에 새겨진 이름 철용. 수리 완료, 전달함."),
        LEDGER_KNOCK("ledger-knock.webp", "장부를 펼쳐 둔 채 닫힌 문 쪽을 바라보는 두 사람"),
        LEDGER_DRAWER("ledger-drawer.webp", "민우와 만복이 장부를 서랍에 넣는 모습"),
        LEDGER_SHOWN("ledger-shown.webp", "장부가 펼쳐진 작업대와 열린 문 앞의 철용"),
        LEDGER_HIDDEN("ledger-hidden.webp", "비어 있는 작업대와 열린 문 앞의 철용"),
        TWO_BOOK("two-book.webp", "문을 닫고 작업대 위 장부를 함께 읽는 철용과 민우, 만복"),
        TWO_EMPTY("two-empty.webp", "빈 작업대 앞에서 철용을 바라보는 민우와 만복"),
        TWO_PIN("two-pin.webp", "민우가 건넨 경비대 장식을 살펴보는 철용"),
        TWO_TALK("two-talk.webp", "대장간에서 민우와 만복에게 창고에서 있었던 일을 설명하는 철용"),
        RECALL_WINDOW("recall-window.webp", "창고의 높은 창문 아래에서 재이가 아이를 안은 주민을 부르는 모습"),
        RECALL_BAR("recall-bar.webp", "주민들이 모인 창고 안에서 문을 막고 선 검은 외투의 남자"),
        RECALL_GUARD("recall-guard.webp", "재이 옆으로 다가와 창가의 주민을 올려다보는 철용"),
        RECALL_SHOCK("recall-shock.webp", "빗속에서 놀란 철용과 그를 돌아보는 재이"),
        KEY_SHELF("key-shelf.webp", "화로 옆 선반에서 작은 나무 상자를 꺼내는 만복"),
        KEY_BOX("key-box.webp", "작업대 위에 천이 든 상자를 열어 보이는 만복"),
        KEY_OLD("key-old.webp", "펼쳐진 천 위에 남은 낡은 열쇠 한 개"),
        KEY_EMPTY("key-empty.webp", "천 아래 빈 상자를 확인하는 만복과 민우, 철용"),
        ALARM_DOOR("alarm-door.webp", "대장간 문을 열자 지붕 너머로 번지는 붉은빛"),
        ALARM_SMOKE("alarm-smoke.webp", "나루 창고 쪽을 바라보는 철용과 민우"),
        ALARM_PORTER_EMPTY("alarm-porter-empty.webp", "두 손에 아무것도 들지 않고 골목으로 달아나는 밀짚모자 남자"),
        ALARM_FORK_EMPTY("alarm-fork-empty.webp", "창고로 향하는 철용과 빈손으로 달아나는 남자 사이에 선 민우"),
        ALARM_PURSUIT_EMPTY("alarm-pursuit-empty.webp", "빈손으로 달아나는 밀짚모자 남자를 뒤쫓는 민우"),
        ALARM_PORTER("alarm-porter.webp", "보따리를 안고 골목으로 달아나는 밀짚모자 남자"),
        ALARM_FORK("alarm-fork.webp", "창고로 향하는 철용과 반대편으로 뛰는 남자 사이에 선 민우"),
        ALARM_RESCUE("alarm-rescue.webp", "철용을 따라 나루 창고로 달려가는 민우"),
        ALARM_PURSUIT("alarm-pursuit.webp", "골목에서 밀짚모자 남자를 뒤쫓는 민우"),
        ALARM_MISSED("alarm-missed.webp", "남자를 놓치고 빈 골목 앞에 남은 민우"),
        FIRE_FRONT("fire-front.webp", "지붕 뒤로 불길이 솟는 나루 창고"),
        FIRE_ARRIVE("fire-arrive.webp", "창고 앞에 모인 민우와 철용, 형서"),
        FIRE_CAPTAIN("fire-captain.webp", "닫힌 양문 앞에서 상황을 설명하는 형서"),
        FIRE_PUSH("fire-push.webp", "이웃들이 안에서 당기는 동안 밖에서 문을 미는 민우와 철용"),
        FIRE_WINDOW("fire-window.webp", "높은 창 너머의 모자와 창 아래에 선 민우와 재이"),
        FIRE_LOWER("fire-lower.webp", "아이를 조심스레 내리는 주민과 양손을 뻗은 민우"),
        FIRE_SAFE("fire-safe.webp", "등불 아래 아이를 품에 안은 민우"),
        FIRE_WHISPER("fire-whisper.webp", "빈손으로 창가에 다가와 목소리를 낮추는 나루지기 아내"),
        FIRE_BAR("fire-bar.webp", "빗장 앞을 막아선 검은 외투의 남자와 항의하는 주민들"),
        FIRE_CRASH("fire-crash.webp", "창고 뒤편에서 무너지는 짐과 번지는 불길"),
        FIRE_DISTRACT("fire-distract.webp", "남자의 시선을 살피며 빗장 쪽으로 손을 뻗으려는 나루지기 아내"),
        FIRE_DISTRACT_SUCCESS("distract-hit.webp", "남자가 창문을 보는 사이 빗장을 들어 올린 나루지기 아내"),
        FIRE_DISTRACT_CAUGHT("distract-miss.webp", "남자가 돌아보자 빗장에서 손을 놓은 나루지기 아내"),
        FIRE_RALLY("fire-rally.webp", "남자를 둘러싼 주민들과 빗장을 함께 들어 올리는 두 사람"),
        FIRE_HANDOFF("fire-handoff.webp", "창문 아래에서 아이를 건네받은 경비대원"),
        FIRE_LOOK("fire-look.webp", "창문 밖을 살피는 검은 외투의 남자와 민우"),
        FIRE_GAP("fire-gap.webp", "철용이 문짝을 붙들고 좁은 문틈으로 나온 나루지기 아내를 돕는 민우"),
        FIRE_OPEN("fire-open.webp", "활짝 열린 문으로 빠져나오는 주민들"),
        ESCORT_FAMILY("escort-family.webp", "돌담 아래에서 아이를 돌려받은 나루지기 아내와 재이, 민우"),
        ESCORT_CROWD("escort-crowd.webp", "주민들 사이로 빠져나가는 검은 외투의 남자를 발견한 민우"),
        ESCORT_SLEEVE("escort-sleeve.webp", "남자의 팔을 붙잡은 창고 안 주민"),
        ESCORT_ALLEY("escort-alley.webp", "창고 옆 골목으로 향하는 남자를 가리키는 재이"),
        ESCORT_GRAB("escort-grab.webp", "검은 외투의 남자의 팔을 붙잡은 철용"),
        ESCORT_REVEAL("escort-reveal.webp", "불빛 아래 처음으로 얼굴이 드러난 검은 외투의 남자와 철용"),
        ESCORT_WALL("escort-wall.webp", "돌담 앞에 붙잡혀 있는 남자를 심문하는 형서"),
        ESCORT_GLARE("escort-glare.webp", "민우를 노려보는 검은 외투의 남자"),
        ESCORT_SPARKS("escort-sparks.webp", "창고 지붕에서 옆집으로 번지는 불씨"),
        ESCORT_WARNING("escort-warning.webp", "형서에게 달려와 보고하는 경비대원"),
        ESCORT_ORDER("escort-order.webp", "붙잡힌 남자를 초소로 데려가라고 두 대원에게 지시하는 형서"),
        ESCORT_STAIRS("escort-stairs.webp", "남자 양옆에 선 대원 두 명이 돌계단을 내려가는 뒷모습"),
        ESCORT_RAIL("escort-rail.webp", "손이 묶인 남자가 손끝으로 나무 난간을 두드리는 모습"),
        ESCORT_SHEATH("escort-sheath.webp", "오른쪽 대원이 손가락으로 허리춤의 칼집을 두드리는 모습"),
        ESCORT_TURN("escort-turn.webp", "소리에 놀라 돌계단을 돌아보는 민우"),
        ESCORT_FORK("escort-fork.webp", "불이 번진 집과 세 명이 내려가는 돌계단 사이에 선 민우"),
        ESCORT_REPORT("escort-report.webp", "불을 끄던 형서에게 급히 신호를 알리는 민우"),
        ESCORT_TRAIL("escort-trail.webp", "돌담에 몸을 숨기고 세 사람을 뒤따르는 민우"),
        ESCORT_EMPTY("escort-empty.webp", "세 사람이 사라진 텅 빈 돌계단을 내려다보는 민우"),
        ESCORT_LATE("escort-late.webp", "뒤늦게 형서에게 알리며 고개를 숙이는 민우"),
        ALLEY_DETAILS("alley-details.webp", "남자의 손목에 감긴 밧줄과 대원의 허리춤에 매달린 주머니"),
        ALLEY_PAIR("alley-pair.webp", "수레 쪽으로 시선을 돌린 대원과 묶인 남자"),
        ALLEY_PUSH("alley-push.webp", "수레를 골목 한쪽으로 밀어 길을 트는 대원"),
        ALLEY_HANDOFF("alley-handoff.webp", "불이 번진 집 앞에서 철용에게 현장을 맡기는 형서"),
        ALLEY_CORNER("alley-corner.webp", "수레 앞에 멈춘 일행을 돌담 뒤에서 지켜보는 민우와 형서"),
        ALLEY_FACE("alley-face.webp", "남자를 사이에 두고 오른쪽 대원에게 따져 묻는 형서"),
        ALLEY_ROPE("alley-rope.webp", "검은 외투의 남자 손목에서 풀려 가는 매듭"),
        ALLEY_CART("alley-cart.webp", "골목을 막은 짐수레 앞에 멈춘 세 사람"),
        ALLEY_HIDE("alley-hide.webp", "돌담에 등을 붙이고 입을 가린 민우"),
        ALLEY_KNOT("alley-knot.webp", "남자의 등 뒤에서 매듭을 만지는 오른쪽 대원"),
        ALLEY_LISTEN("alley-listen.webp", "돌담 너머 대화에 놀란 민우"),
        ALLEY_EMPTY("alley-empty.webp", "수레가 길가로 치워진 골목을 지나는 민우와 형서"),
        ALLEY_RETURN("alley-return.webp", "맞은편에서 혼자 돌아오는 경비대원"),
        ALLEY_SCOLD("alley-scold.webp", "경비대원을 꾸짖는 형서와 곁에 선 민우"),
        ALLEY_RUSH("alley-rush.webp", "초소 정문으로 달려가는 형서와 민우"),
        SEARCH_POUCH("search-pouch.webp", "형서가 지켜보는 가운데 대원의 주머니를 확인하는 민우"),
        SEARCH_WRISTS("search-wrists.webp", "남자의 손목에 감긴 밧줄을 확인하는 민우"),
        SHADOW_WARN("shadow-warn.webp", "수레를 옮기는 대원에게 경고하는 민우"),
        SHADOW_FOLLOW("shadow-follow.webp", "다시 걷기 시작한 세 사람을 몰래 따라가는 민우"),
        APPROACH_DOOR("approach-door.webp", "형서와 민우가 닫힌 초소 정문으로 다가가는 모습"),
        APPROACH_WINDOW("approach-window.webp", "초소 뒤쪽 창문으로 몸을 낮춰 다가가는 민우"),
        RECORD_COINS("record-coins.webp", "민우의 손바닥에 놓인 동전과 작은 열쇠"),
        RECORD_KEYS("record-keys.webp", "민우의 손 위에 나란히 놓인 두 열쇠"),
        RECORD_DEMAND("record-demand.webp", "열쇠를 들어 보이며 출처를 묻는 형서"),
        RECORD_FREE("record-free.webp", "밧줄을 벗고 외투 안으로 손을 넣는 남자"),
        RECORD_BIND("record-bind.webp", "형서가 팔을 붙들고 대원이 손목을 다시 묶는 모습"),
        RECORD_READ("record-read.webp", "지시서를 함께 읽는 형서와 민우"),
        RECORD_TEAR("record-tear.webp", "외투에서 꺼낸 종이를 찢는 남자"),
        RECORD_DRAIN("record-drain.webp", "배수로의 빗물에 휩쓸리는 종잇조각"),
        RECORD_ESCAPE("record-escape.webp", "형서가 남자를 제압하는 사이 달아나는 대원"),
        RECORD_POUCH("record-pouch.webp", "허리춤의 주머니를 감싸 쥐고 달아나는 대원"),
        RECORD_STANDOFF("record-standoff.webp", "짐수레 옆에서 대치하는 두 대원과 그 곁의 민우"),
        RECORD_SHOUT("record-shout.webp", "초소 쪽으로 달아나는 대원에게 소리치는 검은 외투의 남자"),
        RECORD_SPILL("record-spill.webp", "수레가 기울며 쏟아지는 짐을 피하는 민우와 대원"),
        RECORD_ARRIVE("record-arrive.webp", "경비대원 둘이 남자를 데리고 동문 초소 앞에 도착한 모습"),
        RECORD_EXIT("record-exit.webp", "초소 문을 나서는 경비대원"),
        RECORD_PEEK("record-peek.webp", "덧문 틈으로 초소 안을 살피는 민우"),
        RECORD_UNTIE("record-untie.webp", "책상 옆에서 손목에 감긴 밧줄을 풀어내는 남자"),
        RECORD_PLAN("record-plan.webp", "장부를 찾으라고 대원에게 지시하는 남자"),
        RECORD_HIDE("record-hide.webp", "창문 아래 숨은 민우의 놀란 얼굴"),
        RECORD_ENTRY("record-entry.webp", "정문을 열고 들어온 형서와 민우, 책상 옆의 두 사람"),
        RECORD_FALL("record-fall.webp", "대원의 손에서 떨어져 바닥에 펼쳐진 장부"),
        RECORD_LAMP("record-lamp.webp", "장부 위로 등잔을 기울이는 남자"),
        RECORD_DESK("record-desk.webp", "등잔을 든 대원 옆에서 장부를 짚는 남자"),
        RECORD_PAGE("record-page.webp", "장부 한 장의 귀퉁이를 집어 든 손"),
        RECORD_CONCEAL("record-conceal.webp", "형서에게 등을 보인 채 장부 한 장을 품에 감추는 남자"),
        RECORD_NOTE("record-note.webp", "어제 동문을 드나든 사람들의 기록을 없애라는 손글씨 지시서"),
        WITNESS_LOCK("witness-lock.webp", "책상 서랍을 잠그는 형서"),
        WITNESS_BROWSE("witness-browse.webp", "등잔 아래서 장부를 넘기는 대원"),
        WITNESS_ENTRANCE("witness-entrance.webp", "초소 문 앞에 선 형서와 민우"),
        WITNESS_SCORCHED("witness-scorched.webp", "모서리가 탄 장부를 안은 민우 뒤에서 검을 맞댄 형서와 대원"),
        WITNESS_FLAME("witness-flame.webp", "책상 위에서 불타는 장부"),
        WITNESS_BOUND("witness-bound.webp", "어두운 초소 기둥에 묶인 대원"),
        WITNESS_PASS_EMPTY("witness-pass-empty.webp", "빈손으로 왔다가 종이를 건네받는 밀짚모자 남자"),
        WITNESS_READ_EMPTY("witness-read-empty.webp", "종이를 읽는 밀짚모자 남자"),
        WITNESS_FORK_EMPTY("witness-fork-empty.webp", "종이만 들고 떠나는 남자와 초소로 돌아오는 대원"),
        WITNESS_EXCHANGE("witness-exchange.webp", "검은 외투의 남자에게 종이를 받는 짐꾼"),
        WITNESS_WOUND("witness-wound.webp", "팔의 상처를 확인하는 형서와 민우"),
        WITNESS_FLEE("witness-flee.webp", "골목으로 달아나는 경비대원"),
        WITNESS_QUESTION("witness-question.webp", "기둥에 묶인 대원과 형서, 민우"),
        WITNESS_KNEEL("witness-kneel.webp", "형서가 장부를 펼쳐 대원에게 묻는다"),
        WITNESS_SHAME("witness-shame.webp", "고개를 떨군 대원"),
        WITNESS_DUSK("witness-dusk.webp", "해 질 무렵 동문에 들어오는 짐꾼과 아이"),
        WITNESS_HOOD("witness-hood.webp", "얼굴을 가린 아이"),
        WITNESS_HEIGHT("witness-height.webp", "민우 키를 가늠하는 철용"),
        WITNESS_LAMP("witness-lamp.webp", "등잔을 끄는 형서"),
        WITNESS_WATCH("witness-watch.webp", "어두워진 초소에서 밖을 살피는 두 사람"),
        WITNESS_PASS("witness-pass.webp", "종이를 건네는 경비대원"),
        WITNESS_READ("witness-read.webp", "종이를 읽는 밀짚모자 남자"),
        WITNESS_FORK("witness-fork.webp", "서로 갈라지는 두 사람"),
        WITNESS_DOOR("witness-door.webp", "초소 문을 연 경비대원"),
        WITNESS_SHOW("witness-show.webp", "창밖으로 장부를 보여 주는 경비대원"),
        WITNESS_SLEEVE("witness-sleeve.webp", "창문 사이로 소매를 붙잡힌 민우"),
        WITNESS_FREE("witness-free.webp", "창밖에서 팔을 빼낸 민우"),
        WITNESS_OFFER("witness-offer.webp", "책상 너머로 장부를 내미는 남자"),
        WITNESS_WRIST("witness-wrist.webp", "초소 안에서 손목을 붙잡힌 민우"),
        WITNESS_RELEASE("witness-release.webp", "남자에게서 벗어난 민우"),
        WITNESS_TAIL("witness-tail.webp", "대원을 뒤따라간 민우"),
        WITNESS_CLOAK("witness-cloak.webp", "종이를 넘기는 검은 외투의 남자"),
        WITNESS_REST("witness-rest.webp", "돌계단 아래에서 숨을 고르는 민우"),
        WITNESS_MEET("witness-meet.webp", "등불을 든 재이와 만난 민우"),
        WITNESS_NEWS("witness-news.webp", "머뭇거리며 소식을 전하는 재이"),
        WITNESS_CHASE("witness-chase.webp", "민우를 쫓아오는 대원"),
        WITNESS_OUTSIDE("witness-outside.webp", "초소 앞에 도착한 대장간 경비대원"),
        WITNESS_WAREHOUSE("witness-warehouse.webp", "창고 근처에서 마주친 경비대원"),
        WITNESS_POUND("witness-pound.webp", "대장간 문을 두드리는 대원"),
        WITNESS_SHELF("witness-shelf.webp", "부서진 문과 쓰러진 선반"),
        WITNESS_SECRET("witness-secret.webp", "선반 뒤의 계단"),
        WITNESS_STUN("witness-stun.webp", "형서의 질문에 당황한 민우"),
        ENTRY_PIN("entry-pin.webp", "대원의 손목을 붙잡아 등잔을 지킨 형서"),
        ENTRY_ROPE("entry-rope.webp", "벽에서 밧줄을 꺼내는 민우"),
        ENTRY_TIED("entry-tied.webp", "기둥에 묶인 대원"),
        ENTRY_DRAWER("entry-drawer.webp", "서랍 안의 도장과 남색 장부"),
        ENTRY_LIFT("entry-lift.webp", "장부를 꺼낸 형서와 민우"),
        ENTRY_CAPTAIN("entry-captain.webp", "초소에서 함께 장부를 살펴보는 형서와 민우"),
        ENTRY_COVER("entry-cover.webp", "천으로 책상 위의 불길을 덮는 민우"),
        ENTRY_COUGH("entry-cough.webp", "열린 창문 옆에서 기침하는 민우"),
        ENTRY_STUB("entry-stub.webp", "장부에서 한 장이 찢겨 나간 자리"),
        ENTRY_BURNT("entry-burnt.webp", "가장자리가 탄 장부와 찢긴 흔적"),
        ENTRY_RETURN("entry-return.webp", "혼자 초소로 돌아온 형서"),
        ENTRY_EMPTY("entry-empty.webp", "장부가 사라진 서랍과 형서"),
        ENTRY_WATCH("entry-watch.webp", "민우가 창밖에서 혼자 장부를 뒤지는 대원을 지켜본다"),
        ENTRY_KNIFE("entry-knife.webp", "장부의 책장 사이로 향하는 칼끝"),
        ENTRY_KNOCK("entry-knock.webp", "창문을 두드린 민우를 돌아보는 대원"),
        ENTRY_POCKET("entry-pocket.webp", "잘라 낸 종이를 숨기는 대원"),
        ENTRY_FLEE("entry-flee.webp", "연기 나는 초소를 떠나 골목으로 도망치는 대원"),
        ENTRY_ASH("entry-ash.webp", "절반 이상 타 버린 장부"),
        ENTRY_LISTEN("entry-listen.webp", "창가에 숨어 두 사람의 대화를 듣는 민우"),
        ENTRY_HIDE("entry-hide.webp", "대원이 정문으로 향하자 몸을 낮춘 민우"),
        ENTRY_ALLEY("entry-alley.webp", "골목으로 도망치는 민우"),
        ENTRY_CLIMB("entry-climb.webp", "열린 창문을 넘다 남자와 눈이 마주친 민우"),
        ENTRY_FACE("entry-face.webp", "창밖의 민우를 알아본 남자"),
        ENTRY_REACH("entry-reach.webp", "민우를 향해 손을 뻗는 남자"),
        ENTRY_DUEL("entry-duel.webp", "장부를 품에 안고 정문 쪽으로 물러서는 민우"),
        ENTRY_TWIST("entry-twist.webp", "형서가 대원을 제압하는 틈에 빠져나가는 남자"),
        ENTRY_KNEEL("entry-kneel.webp", "붙잡힌 대원을 추궁하는 형서"),
        ENTRY_SPLIT("entry-split.webp", "창고 쪽으로 달아나는 남자와 홀로 싸우는 형서"),
        ENTRY_TRAIL("entry-trail.webp", "종이를 가져간 남자를 뒤쫓는 민우"),
        ENTRY_ENTER("entry-enter.webp", "형서를 돕기 위해 초소 정문에 도착한 민우"),
        ENTRY_ASSIGN("entry-assign.webp", "창고 앞에서 철용에게 지시하는 형서"),
        ENTRY_STEPS("entry-steps.webp", "창고에서 초소로 내려가는 민우와 형서"),
        ENTRY_HELP("entry-help.webp", "초소로 지원을 보내는 철용"),
        ENTRY_PARTNER("entry-partner.webp", "창고 앞에서 온전한 장부를 살펴보는 철용과 민우"),
        ENTRY_SOOT("entry-soot.webp", "타 버린 기록을 확인하는 철용과 민우"),
        ENTRY_PAGE("entry-page.webp", "어제 해 질 무렵 강 건너 마을에서 들어옴. 이름 민우. 직업 대장장이 견습생."),
        EMBER_HANDOVER("ember-handover.webp", "체포한 남자를 맡기고 골목을 가리키는 민우"),
        EMBER_LOCKED("ember-locked.webp", "잠긴 서랍을 잡아당기는 대원"),
        EMBER_PRY("ember-pry.webp", "검으로 서랍을 열려다 돌아보는 대원"),
        EMBER_RAISE_KEY("ember-raise-key.webp", "빼앗은 열쇠를 들어 보이는 형서"),
        EMBER_GLANCE("ember-glance.webp", "등잔으로 향하는 대원의 시선"),
        EMBER_UNLOCK("ember-unlock.webp", "작은 열쇠로 서랍을 여는 대원"),
        EMBER_RIP("ember-rip.webp", "장부에서 한 장을 찢는 대원"),
        EMBER_TIP("ember-tip.webp", "책상 위에 쏟아진 기름에 붙은 불"),
        EMBER_BOLT("ember-bolt.webp", "대원을 뒤쫓는 형서와 책상 옆의 민우"),
        EMBER_CART_HOLD("ember-cart-hold.webp", "남자를 붙잡고 있는 대원과 이야기하는 민우"),
        EMBER_FORK("ember-fork.webp", "왼쪽 초소와 오른쪽 창고 계단이 보이는 갈림길"),
        EMBER_SMOKE("ember-smoke.webp", "초소에서 피어오르는 연기"),
        EMBER_TAKE("ember-take.webp", "서랍에서 장부를 꺼내는 대원"),
        EMBER_PASS("ember-pass.webp", "남자에게 건네는 장부"),
        EMBER_BROWSE("ember-browse.webp", "등불 아래 책장을 넘기는 남자"),
        EMBER_ROW("ember-row.webp", "남자가 가리키는 장부의 기록"),
        EMBER_CAUGHT("ember-caught.webp", "창문을 향해 돌아보는 두 사람"),
        EMBER_LEAVE("ember-leave.webp", "조용히 창문에서 물러나는 민우"),
        EMBER_FLOOR("ember-floor.webp", "바닥의 장부 위에서 기울어지는 등잔"),
        EMBER_TABLE("ember-table.webp", "책상 위의 장부로 번지는 불길"),
        EMBER_SAFE("ember-safe.webp", "장부를 끌어안은 민우"),
        EMBER_CHAR("ember-char.webp", "가장자리가 검게 그을린 장부"),
        EMBER_DAMAGED("ember-damaged.webp", "손상된 장부를 든 민우와 형서"),
        EMBER_BLOCK("ember-block.webp", "대원의 앞을 가로막는 형서"),
        EMBER_HANDS("ember-hands.webp", "양손을 든 검은 외투의 남자"),
        EMBER_BEHIND("ember-behind.webp", "형서의 뒤로 다가가는 대원"),
        EMBER_GRIP("ember-grip.webp", "칼자루를 움켜쥔 손"),
        EMBER_SHOUT("ember-shout.webp", "창문 밖에서 소리치는 민우"),
        EMBER_PARRY("ember-parry.webp", "공격을 막아 내는 형서"),
        EMBER_OPEN("ember-open.webp", "열린 창문으로 시선을 돌린 대원"),
        EMBER_SHUTTER("ember-shutter.webp", "덧문에 손을 올린 민우"),
        EMBER_CALL("ember-call.webp", "형서에게 달려가 보고하는 민우"),
        EMBER_DISTRACT("ember-distract.webp", "창가의 민우와 검을 뽑으려는 대원"),
        ALARM_LATE("alarm-late.webp", "뒤늦게 연기가 피어오르는 창고를 향해 달리는 민우"),
        CELLAR_ARRIVE("cellar-arrive.webp", "부서진 대장간 문과 경비대원들"),
        CELLAR_GREET("cellar-greet.webp", "민우를 맞이하는 형서"),
        CELLAR_ROOM("cellar-room.webp", "선반 뒤에 드러난 작은 문"),
        CELLAR_ASH("cellar-ash.webp", "얇게 깔린 재가 쓸려 나가 드러난 신발 밑창 흔적"),
        CELLAR_CLOTH("cellar-cloth.webp", "작업대 아래에서 천 조각을 집는 민우"),
        CELLAR_BLANK("cellar-blank.webp", "붉은 꽃이 수놓인 손수건과 미완성 열쇠"),
        CELLAR_DESCENT("cellar-descent.webp", "계단 아래로 사라지는 작은 그림자"),
        CELLAR_TURN("cellar-turn.webp", "어두운 통로에서 뒤돌아보는 형서"),
        CELLAR_GATE("cellar-gate.webp", "양옆에 손잡이가 달린 나무문"),
        CELLAR_PULL("cellar-pull.webp", "양쪽 손잡이를 당기는 두 사람"),
        CELLAR_PROP("cellar-prop.webp", "나무를 받쳐 올려 둔 문"),
        CELLAR_BREAK("cellar-break.webp", "썩은 널빤지를 뜯어내는 두 사람"),
        CELLAR_FORGE("cellar-forge.webp", "지하 대장간의 화덕과 모루"),
        CELLAR_TOOLS("cellar-tools.webp", "쇳가루가 흩어진 작업대 위의 줄과 망치"),
        CELLAR_CRATES("cellar-crates.webp", "상자 사이에 드러난 옷자락과 신발"),
        CELLAR_BOY("cellar-boy.webp", "두 손을 들어 보이는 검은 머리의 아이"),
        CELLAR_TWINS("cellar-twins.webp", "비슷한 앞치마를 입고 마주 선 두 아이"),
        CELLAR_CALM("cellar-calm.webp", "아이에게 눈높이를 맞추는 형서"),
        CELLAR_APRON("cellar-apron.webp", "동문 밖에서 앞치마를 건네는 짐꾼"),
        CELLAR_REGISTER("cellar-register.webp", "경비대원에게 대신 이름을 대는 짐꾼"),
        CELLAR_LOCKS("cellar-locks.webp", "열쇠가 든 상자를 열어 보이는 짐꾼"),
        CELLAR_FILE("cellar-file.webp", "열쇠를 다듬는 서진"),
        CELLAR_RAID("cellar-raid.webp", "대장간으로 들이닥친 남자들"),
        CELLAR_HIDE("cellar-hide.webp", "상자 뒤로 서진을 숨겨 주는 만복"),
        CELLAR_KEY("cellar-key.webp", "작업대 위의 두툼한 열쇠"),
        CELLAR_HOLDER("cellar-holder.webp", "열쇠를 살피는 형서"),
        CELLAR_ARMORY("cellar-armory.webp", "동문 무기 창고의 자물쇠"),
        CELLAR_RACK("cellar-rack.webp", "창고 안에 줄지어 놓인 무기들"),
        CELLAR_MATCH("cellar-match.webp", "완성된 열쇠와 손수건 위의 미완성 열쇠"),
        CELLAR_RUTS("cellar-ruts.webp", "돌바닥 통로를 따라 등불을 달고 멀어지는 수레"),
        CELLAR_HANDS("cellar-hands.webp", "두 손을 펴 보이는 서진"),
        CELLAR_POINT("cellar-point.webp", "통로 끝을 가리키는 서진"),
        CELLAR_SIDE("cellar-side.webp", "쪽문 아래로 비치는 발 그림자"),
        CELLAR_SLEEVE("cellar-sleeve.webp", "민우의 소매를 붙잡은 서진"),
        CELLAR_THREE("cellar-three.webp", "몸을 낮추고 문 쪽을 살피는 세 사람"),
        CELLAR_CAUGHT("cellar-caught.webp", "두 아이를 발견한 남자와 검을 뽑는 형서"),
        CELLAR_RUN("cellar-run.webp", "수레 뒤를 쫓아가는 민우"),
        CELLAR_BOUND("cellar-bound.webp", "수레 위에 손이 묶인 채 앉아 있는 만복"),
        CELLAR_WARN("cellar-warn.webp", "민우를 돌아보고 외치는 만복"),
        CELLAR_OPEN("cellar-open.webp", "등불을 든 남자와 마주 선 민우"),
        CELLAR_GIVE("cellar-give.webp", "남자에게 열쇠를 내미는 민우"),
        CELLAR_BANNER("cellar-banner.webp", "경비대 깃발이 걸린 문으로 향하는 두 사람"),
        CELLAR_ALERT("cellar-alert.webp", "비를 맞으며 철용과 민우를 찾아온 재이"),
        CELLAR_BRUISE("cellar-bruise.webp", "손목의 멍을 확인하는 민우"),
        CELLAR_FLEE("cellar-flee.webp", "초소 뒷문으로 빠져나가는 남자"),
        CELLAR_BANDAGE("cellar-bandage.webp", "형서의 팔에 천을 감아 주는 민우"),
        CELLAR_THINK("cellar-think.webp", "쪽문과 통로 사이에서 망설이는 민우"),
        CELLAR_TUNNEL("cellar-tunnel.webp", "어둠으로 이어지는 지하 통로"),
        CELLAR_CHOICE("cellar-choice.webp", "멀어지는 수레와 쪽문 아래의 그림자를 살피는 민우"),
        CELLAR_SHADOW("cellar-shadow.webp", "통로 모퉁이 너머로 달아나는 아이"),
        ROAD_ALCOVE("road-alcove.webp", "돌기둥 뒤에 숨은 민우와 멈춘 수레"),
        ROAD_GATE("road-gate.webp", "지하 통로의 나무 문을 지나가는 수레"),
        ROAD_FORK("road-fork.webp", "열린 나무 문과 왼쪽 네모난 입구의 샛길"),
        ROAD_FOLLOW("road-follow.webp", "문 안으로 들어와 돌기둥 뒤에 몸을 숨긴 민우"),
        ROAD_SIDE("road-side.webp", "닫힌 문 바깥의 왼쪽 샛길 앞 민우"),
        ROAD_PASSAGE("road-passage.webp", "샛길 벽의 환기구에 귀를 기울이는 민우"),
        HOLD_RAMP("hold-ramp.webp", "돌바닥이 아래로 이어지는 완만한 지하 경사로"),
        HOLD_STAIRS("hold-stairs.webp", "샛길 끝에서 아래층으로 이어지는 돌계단"),
        HOLD_HALL("hold-hall.webp", "왼쪽에 나무 막대로 닫힌 문이 있고 오른쪽으로 굽은 돌바닥 통로"),
        HOLD_CELL("hold-cell.webp", "작은 창이 달린 닫힌 문 앞의 민우"),
        HOLD_RELEASE("hold-release.webp", "막대가 빠지고 열린 문 밖으로 나온 갇혀 있던 사람과 민우"),
        HOLD_ESCAPE("hold-escape.webp", "돌기둥 뒤에 숨은 민우와 풀려난 남자"),
        HOLD_GUARD("hold-guard.webp", "닫힌 문 앞에 서서 안쪽을 살피는 낯선 남자"),
        HOLD_ESCORT("hold-escort.webp", "열린 방에서 나온 사람을 통로 안쪽으로 데려가는 남자"),
        HOLD_SUSPECT("hold-suspect.webp", "문 앞에 도착해 발소리가 난 쪽을 살피는 남자"),
        CARGO_REFUGE("cargo-refuge.webp", "짐 상자 뒤의 어두운 공간에 함께 몸을 숨긴 민우와 풀려난 남자"),
        CARGO_WATCH("cargo-watch.webp", "다른 나무문으로 들어가는 갇혀 있던 사람과 감시자를 지켜보는 민우"),
        CARGO_ROOM("cargo-room.webp", "왼쪽 돌기둥에 숨은 민우와 오른쪽 닫힌 상자 곁의 보따리를 든 남자"),
        CARGO_DEPART("cargo-depart.webp", "보따리를 든 남자가 안쪽 통로 입구로 멀어지는 짐 보관 공간"),
        CARGO_FOLLOW("cargo-follow.webp", "다른 통로의 열린 문 앞에서 이야기하는 두 남자와 숨어서 듣는 민우"),
        CARGO_EMPTY("cargo-empty.webp", "짐꾼이 떠난 뒤 왼쪽 기둥과 닫힌 상자가 남은 빈 짐 보관 공간"),
        CARGO_OPEN("cargo-open.webp", "뚜껑을 들어 올려 상자 안의 접힌 경비대 옷을 확인하는 민우"),
        CARGO_LATE("cargo-late.webp", "안쪽 통로 입구에서 다른 짐꾼이 들어와 상자를 향하는 모습"),
        ANVIL_HALL("anvil-hall.webp", "작업실 옆 네모난 입구가 있는 빈방 안쪽에 숨은 민우"),
        ANVIL_PAIR("anvil-pair.webp", "작업실 옆 문 없는 작은 빈방 안쪽에 함께 숨은 민우와 도식"),
        ANVIL_WORK("anvil-work.webp", "열린 작업실 문으로 보이는 모루 앞의 만복과 감시자"),
        ANVIL_ALONE("anvil-alone.webp", "감시자가 안쪽 방으로 잠시 들어가 만복만 남은 작업실"),
        ANVIL_SIGNAL("anvil-signal.webp", "작업실로 들어온 민우와 연장을 내려놓고 속삭이는 만복"),
        ANVIL_LISTEN("anvil-listen.webp", "작업대 앞으로 돌아온 감시자와 손을 멈추고 듣는 만복"),
        ANVIL_CLOSED("anvil-closed.webp", "민우가 작업실 옆 빈방에 숨고 같은 나무문이 닫힌 통로"),
        ANVIL_CLOSED_PAIR("anvil-closed-pair.webp", "민우와 도식이 함께 빈방 안쪽에 숨어 있고 옆 작업실 문이 닫힌 통로"),
        OUTLET_OPEN("outlet-solo.webp", "왼쪽 옆 통로에 숨은 민우와 바깥 마당으로 열린 큰 출입문, 오른쪽 지하 통로"),
        OUTLET_PAIR("outlet-pair.webp", "민우와 도식이 왼쪽 옆 통로에 숨고 문 앞 남자가 바깥을 바라보는 모습"),
        OUTLET_CLEAR("outlet-clear.webp", "민우가 숨어 있는 동안 문 앞의 남자가 바깥 짐꾼에게 다가간 모습"),
        OUTLET_CLEAR_PAIR("outlet-clear-pair.webp", "민우와 도식이 숨어 있고 출입문 앞의 길이 잠시 비어 있는 모습"),
        OUTLET_DOSIK_GO("outlet-dosik-go.webp", "민우만 왼쪽에 남고 도식이 열린 출입문을 지나 마당으로 향하는 모습"),
        OUTLET_STAY("outlet-stay.webp", "닫힌 큰 문과 오른쪽 지하 통로로 걸어가는 남자, 왼쪽에 홀로 숨은 민우"),
        OUTLET_LATE("outlet-late.webp", "큰 출입문은 닫혀 있고 오른쪽 통로 입구의 남자가 왼편을 돌아보는 모습"),
        OUTLET_LATE_PAIR("outlet-late-pair.webp", "닫힌 큰 출입문 앞 남자를 피해 왼쪽 옆 통로에 함께 숨은 민우와 도식"),
        OUTLET_YARD("outlet-yard.webp", "비 내리는 낯선 마당의 낮은 돌담 뒤에 혼자 숨은 민우"),
        OUTLET_YARD_PAIR("outlet-yard-pair.webp", "비 내리는 낯선 마당의 낮은 돌담 뒤에 함께 숨은 민우와 도식"),
        PASSAGE_YARD("passage-yard.webp", "마당 끝 건물 왼쪽의 작은 문과 오른쪽 짐을 받는 문, 두 짐꾼"),
        PASSAGE_DELIVERY("passage-delivery.webp", "오른쪽 배달 문 안에 보따리를 내려놓는 두 짐꾼과 짐을 받는 남자"),
        PASSAGE_STREET("passage-street.webp", "작은 문을 통과해 도착한 비 내리는 조용한 바깥 골목"),
        PASSAGE_YARD_EMPTY("passage-yard-empty.webp", "짐꾼들이 건물 안으로 들어간 뒤 마당 끝의 닫힌 배달 문과 열린 작은 문"),
        PASSAGE_HALL("passage-hall.webp", "오른쪽 통로 안쪽의 왼편 열린 방과 앞으로 올라가는 계단, 멀어지는 회색 옷 남자"),
        PASSAGE_STAIRS("passage-stairs.webp", "계단 위의 회색 옷 남자와 그를 기다리던 또 다른 남자"),
        PASSAGE_CELL("passage-cell.webp", "왼쪽 방 안쪽의 창살 뒤에 앉아 있는 낯선 두 사람"),
        PASSAGE_HALL_EMPTY("passage-hall-empty.webp", "남자가 계단에서 돌아와 방문을 닫고 지나간 뒤의 빈 지하 통로"),
        TRUST_NEIGHBOR("trust-neighbor.webp", "빗속 골목의 오른쪽 집 문을 조금 열고 길을 살피는 중년 여인"),
        TRUST_POINT("trust-point.webp", "같은 문 안에서 골목 끝의 왼쪽 길을 가리키는 여인"),
        TRUST_CLOSED("trust-closed.webp", "여인이 문을 닫은 집과 골목 끝 갈림길"),
        TRUST_TAG_TALK("trust-tag-talk.webp", "닫힌 큰 문 옆 받침에 두 나무패를 놓고 이야기하는 회색 옷 남자와 짐꾼"),
        TRUST_TAG_CLEAR("trust-tag-clear.webp", "닫힌 큰 문 앞 받침 위에 남은 두 나무패의 확대 모습"),
        TRUST_TAG_TAKE("trust-tag-take.webp", "민우가 손에 든 나무패 한 개와 받침 위에 남은 나머지 패"),
        TRUST_TAG_ONE("trust-tag-one.webp", "민우가 한 개를 챙긴 뒤 받침 위에 남은 나무패의 확대 모습"),
        TRUST_TAG_WATCH("trust-tag-watch.webp", "받침의 두 나무패를 챙겨 돌아가려는 갈색 옷 짐꾼"),
        TRUST_TAG_EMPTY("trust-tag-empty.webp", "나무패가 사라진 빈 받침과 닫힌 큰 문"),
        CROSS_LANTERN("cross-lantern.webp", "닫힌 집 앞 골목 끝에서 오른쪽으로 향하는 등불 든 남자"),
        CROSS_RIGHT("cross-right.webp", "오른쪽 골목의 나무 건물 입구에서 대화하는 두 남자"),
        CROSS_MARKET("cross-market.webp", "왼쪽 큰길의 건물들과 멀어지는 경비 복장의 두 남자"),
        CROSS_EMPTY("cross-empty.webp", "등불 든 남자가 사라진 골목의 갈림길"),
        CROSS_LAST_TAG("cross-last-tag.webp", "갈색 옷 짐꾼이 큰 문 옆 받침에 남은 나무패를 집는 모습"),
        CROSS_PORTER("cross-porter.webp", "작은 나무패를 허리끈에 달고 보따리를 든 채 계단 쪽으로 가는 짐꾼"),
        CROSS_CHECK("cross-check.webp", "계단 위에서 회색 옷 남자에게 나무패를 보여 주는 짐꾼"),
        CROSS_CELL_DOOR("cross-cell-door.webp", "지하 왼쪽의 닫힌 나무문과 통로 끝 계단"),
        RIVER_TITLE("river-title.webp", "비 내리는 강 건너 숲에서 새어 나오는 작은 불빛"),
        RIVER_ALLEY("river-alley.webp", "강가로 열린 골목 끝에 멈춰 선 민우"),
        RIVER_HAT("river-hat.webp", "돌계단 위 물웅덩이에 떨어진 밀짚모자"),
        RIVER_HIDE("river-hide.webp", "돌계단 아래 짐 상자 뒤에서 나루를 엿보는 민우"),
        RIVER_MEETING("river-meeting.webp", "등불을 든 낯선 남자와 초록색 옷을 입은 짐꾼"),
        RIVER_MEETING_BUNDLE("river-meeting-bundle.webp", "두 남자가 마주 서 있고 짐꾼의 발치에 보따리가 놓여 있다"),
        RIVER_SHOCK("river-shock.webp", "상자에 몸을 숨긴 채 대화에 귀를 기울이는 민우"),
        RIVER_LAMP("river-lamp.webp", "강 건너편을 향해 등불을 들어 올리는 남자"),
        RIVER_COVER("river-cover.webp", "옷자락으로 등불을 가리는 남자"),
        RIVER_ANSWER("river-answer.webp", "강 건너 큰 나무 아래에 켜진 작은 불빛"),
        RIVER_ORDER("river-order.webp", "짐꾼에게 대장간으로 돌아가라고 하는 낯선 남자"),
        RIVER_BOAT("river-boat.webp", "나루 쪽으로 다가오는 등불을 단 배"),
        RIVER_STEPS("river-steps.webp", "상자 쪽으로 다가오는 발과 젖은 돌바닥에 비친 그림자"),
        RIVER_HAND("river-hand.webp", "상자 뒤 짚자리 밑에서 뻗어 나온 작은 손"),
        RIVER_GIRL("river-girl.webp", "돌벽과 상자 사이에서 손이 묶인 여자아이를 발견한 민우"),
        RIVER_QUIET("river-quiet.webp", "조용히 하라는 손짓을 하는 민우"),
        RIVER_SISTER("river-sister.webp", "동생 이야기를 하는 여자아이"),
        RIVER_KNOT("river-knot.webp", "아이의 두 손목을 묶은 밧줄의 매듭"),
        RIVER_LIGHT("river-light.webp", "다가오는 등불을 피해 몸을 낮춘 두 사람"),
        RIVER_LOOSE("river-loose.webp", "매듭이 풀려 바닥으로 떨어진 밧줄"),
        RIVER_ESCAPE("river-escape.webp", "아이와 손을 잡고 돌계단을 올라가는 민우"),
        RIVER_WATCH("river-watch.webp", "상자 틈으로 선착장을 지켜보는 민우"),
        RIVER_BOARD("river-board.webp", "아이를 배로 데려가는 남자"),
        RIVER_CAUGHT("river-caught.webp", "상자 뒤의 두 사람을 발견한 남자"),
        RIVER_SHIELD("river-shield.webp", "아이 앞을 막아서는 민우"),
        RIVER_CHOICE("river-choice.webp", "아이의 손목에 묶인 밧줄과 선착장에 닿은 배"),
        CART_CHASE("cart-chase.webp", "돌계단 위 수레를 향해 달리는 두 아이와 뒤쫓는 짐꾼"),
        CART_PUSH("cart-push.webp", "수레에 양손을 댄 민우"),
        CART_BARRIER("cart-barrier.webp", "골목을 가로막은 수레 건너편에 멈춘 짐꾼"),
        CART_WHEEL("cart-wheel.webp", "돌에 걸린 수레바퀴"),
        SODAM_COVER("sodam-cover.webp", "가게 처마 아래 나무통 뒤에 숨은 두 아이"),
        SODAM_WRIST("sodam-wrist.webp", "밧줄에 쓸린 아이의 손목을 살피는 민우"),
        SODAM_NAME("sodam-name.webp", "나무통 곁에서 눈물을 흘리는 아이"),
        SODAM_SHOCK("sodam-shock.webp", "아이의 말에 놀라는 민우"),
        SODAM_TREE("sodam-tree.webp", "강 건너 큰 나무를 가리키는 아이"),
        LOG_OPEN("log-open.webp", "배에서 장부를 펼친 회색 두건의 남자"),
        LOG_ASK("log-ask.webp", "아이에게 이름을 묻는 회색 두건의 남자"),
        LOG_BACK("log-back.webp", "선착장의 상자 쪽을 돌아보는 아이"),
        LOG_WRITE("log-write.webp", "짐꾼과 이야기하며 붓으로 장부에 기록하는 남자"),
        LOG_PAGE("log-page.webp", "등불 아래 바람에 들린 나루 승선 장부"),
        LOG_WATCH("log-watch.webp", "상자 틈에서 멀어지는 배를 지켜보는 민우"),
        LOG_ROUTE("log-route.webp", "출발 직전 배에 다가와 행선지를 묻는 남자"),
        LOG_SAIL("log-sail.webp", "큰 나무 쪽으로 출발한 배"),
        LOG_REEDS("log-reeds.webp", "하류 갈대밭으로 뱃머리를 돌리는 배"),
        PIER_PORTER("pier-porter.webp", "돌계단을 막고 민우를 가리키는 짐꾼"),
        PIER_HANDS("pier-hands.webp", "민우의 손을 등불 아래 살펴보는 남자"),
        PIER_KEY("pier-key.webp", "열쇠 이야기에 눈이 커진 민우"),
        PIER_DEAL("pier-deal.webp", "두 남자에게서 아이를 감싸는 민우"),
        PIER_WHISPER("pier-whisper.webp", "민우에게 속삭이는 아이"),
        PIER_WIND("pier-wind.webp", "바람에 흔들리는 등불을 손으로 가리는 남자"),
        PIER_CRATE("pier-crate.webp", "돌계단과 짐꾼 앞에 놓인 나무 상자"),
        PIER_WILLING("pier-willing.webp", "스스로 배에 오르는 민우"),
        PIER_CAPTIVE("pier-captive.webp", "손이 묶인 채 배에 앉은 두 아이"),
        SODAM_FIRE("sodam-fire.webp", "소담의 손을 잡고 불길이 보이는 창고 쪽으로 향하는 민우"),
        SODAM_ROAD("sodam-road.webp", "윗길로 올라가는 민우와 소담"),
        SODAM_APART("sodam-apart.webp", "민우와 소담 사이를 막아선 짐꾼"),
        REED_RUN("reed-run.webp", "멀어지는 뱃불을 쫓아 둑길을 달리는 민우"),
        REED_BOAT("reed-boat.webp", "말뚝에 묶인 나룻배를 발견한 민우"),
        REED_EMPTY("reed-empty.webp", "빈 선착장을 살펴보는 민우"),
        PIER_TOPPLE("pier-topple.webp", "짐꾼 쪽으로 나무 상자를 넘어뜨리는 민우"),
        PIER_UNTIE("pier-untie.webp", "아이의 손목에 묶인 밧줄을 푸는 민우"),
        REED_LOST("reed-lost.webp", "불빛이 사라진 갈대밭을 바라보는 민우"),
        LIST_FIRE("list-fire.webp", "창고 앞에서 철용을 만난 민우와 소담"),
        LIST_PORTER("list-porter.webp", "처마 그늘로 물러서는 짐꾼"),
        LIST_JAEI("list-jaei.webp", "창고 뒤에서 마른 담요를 나눠 주는 재이"),
        LIST_JAEI_HURT("list-jaei-hurt.webp", "왼손에 천을 감은 재이가 오른손으로 소담에게 담요를 건네는 모습"),
        FERRY_SHELTER("ferry-shelter.webp", "윗길 기와집에서 만난 뱃사공"),
        FERRY_MAP("ferry-map.webp", "흙바닥에 옛 나루와 갈대밭을 그리는 뱃사공"),
        FERRY_TAIL("ferry-tail.webp", "윗길 계단에서 두 사람을 지켜보는 짐꾼"),
        TRAIL_FORK("trail-fork.webp", "갈림길에 남은 민우"),
        TRAIL_CART("trail-cart.webp", "수레 아래에 숨은 소담을 찾아낸 민우"),
        TRAIL_TAKEN("trail-taken.webp", "소담을 안고 나루의 돌계단을 내려가는 짐꾼과 뒤따르는 민우"),
        TRAIL_BOAT_BLOCK("trail-boat-block.webp", "선착장 위에서 배로 가는 길목을 막아 선 민우, 내려놓인 소담과 짐꾼"),
        TRAIL_HELP_WAY("trail-help-way.webp", "주민들이 장대로 길을 막자 소담이 민우 쪽 계단으로 달아나는 모습"),
        WHISTLE_RUN("whistle-run.webp", "둑길에서 강 건너의 뱃불을 좇는 민우"),
        WHISTLE_OAR("whistle-oar.webp", "거센 물살 속에서 두 노를 붙잡은 민우"),
        WHISTLE_POST("whistle-post.webp", "말뚝에 부딪혀 물보라가 이는 배"),
        WHISTLE_DOCK("whistle-dock.webp", "갈대밭 안쪽에 숨은 작은 선착장"),
        WHISTLE_TIE("whistle-tie.webp", "물가에서 젖은 붉은 댕기를 주운 민우"),
        WHISTLE_HIDE("whistle-hide.webp", "갈대 사이에 몸을 숨긴 민우"),
        WHISTLE_MEN("whistle-men.webp", "선착장에서 마주 선 회색 두건과 검은 옷의 남자"),
        WHISTLE_HEAR("whistle-hear.webp", "숨죽여 듣던 민우의 놀란 얼굴"),
        WHISTLE_GIRL("whistle-girl.webp", "등불이 켜진 집으로 이어진 선착장 위의 사람들"),
        COPY_PROMISE("copy-promise.webp", "배 안에서 남자에게 항의하는 민우"),
        COPY_IRON("copy-iron.webp", "낯선 남자의 손바닥에 놓인 쇠 열쇠"),
        COPY_EYE("copy-eye.webp", "열쇠의 모양을 눈에 담는 민우"),
        KNOT_TALK("knot-talk.webp", "배 안에서 민우에게 속삭이는 여자아이"),
        KNOT_PLANK("knot-plank.webp", "밧줄과 거칠게 쪼개진 널빤지"),
        KNOT_GUARD("knot-guard.webp", "등불을 들고 내려다보는 남자"),
        KNOT_HIDE("knot-hide.webp", "풀린 밧줄을 소매 아래 감춘 민우"),
        OTHER_CRATE("other-crate.webp", "나루의 나무 상자 뒤에 숨은 두 사람"),
        OTHER_MEMORY("other-memory.webp", "짐꾼을 따라가는 또 다른 견습생에 대한 소담의 기억"),
        PAPER_DESK("paper-desk.webp", "탁자 위에 남은 종잇조각을 살피는 민우와 재이"),
        PAPER_DESK_HURT("paper-desk-hurt.webp", "부상당한 왼손에 천을 감은 재이와 종잇조각을 살피는 민우"),
        PAPER_MUD("paper-mud.webp", "탁자 아래에 떨어진 젖은 나뭇잎과 나뭇가지"),
        PAPER_SCRAP("paper-scrap.webp", "종잇조각을 재이에게 보여 주는 민우"),
        PAPER_NEWS("paper-news.webp", "창고로 돌아온 철용과 민우"),
        THREAD_TALK("thread-talk.webp", "소담과 눈높이를 맞춘 철용"),
        THREAD_RED("thread-red.webp", "노란 저고리 소매와 붉은 실팔찌"),
        THREAD_BRIDGE("thread-bridge.webp", "상류의 오래된 다리로 향하는 두 사람"),
        LANE_PAIR("lane-pair.webp", "짐꾼과 경비대원을 지켜보는 두 사람"),
        LANE_WALL("lane-wall.webp", "돌담에 숨은 민우와 소담"),
        LAMP_SKIFF("lamp-skiff.webp", "뱃머리에 등불을 든 민우와 노를 젓는 뱃사공"),
        LAMP_HUT("lamp-hut.webp", "큰 나무 아래 오두막과 물가의 갈대"),
        LAMP_SHADOW("lamp-shadow.webp", "오두막 창문을 스치는 작은 그림자"),
        DIVE_SHEET("dive-sheet.webp", "종이를 건네는 회색 두건의 남자"),
        DIVE_FIRE("dive-fire.webp", "등불에 가까워진 명단"),
        DIVE_TAKEN("dive-take.webp", "명단을 손에 쥔 민우와 갈대 사이에 묶인 배, 다가오는 남자"),
        DIVE_BURNED("dive-late.webp", "모서리에 불이 붙은 명단과 물가로 향하는 두 남자"),
        DIVE_WATER("dive-water.webp", "갈대 사이 물속에 몸을 낮춘 민우"),
        SHED_OUT("shed-out.webp", "낡은 선착장 끝 건물로 들어가는 여자아이"),
        SHED_WINDOW("shed-window.webp", "창문을 사이에 두고 대화하는 민우와 여자아이"),
        SKIFF_SHOE("skiff-shoe.webp", "짚으로 덮은 배 옆에 신발 한 짝"),
        WORK_PIER("work-pier.webp", "선착장에서 항의하는 민우"),
        WORK_ROOM("work-room.webp", "강 건너 작은 작업장에 들어온 두 사람"),
        WORK_KEYS("work-keys.webp", "작업대에 남겨진 미완성 열쇠들"),
        WORK_TALK("work-talk.webp", "작업대 옆에서 말하는 여자아이"),
        WORK_FILE("work-file.webp", "줄로 쇠를 다듬는 민우"),
        WORK_COPY("work-copy.webp", "완성한 열쇠를 살피는 민우"),
        WORK_ORIGINAL("work-original.webp", "작업대 앞에서 깨진 원본 열쇠를 보여 주는 남자와 민우"),
        WORK_REPORT("work-report.webp", "작업장으로 뛰어 들어온 남자"),
        LOOP_BOAT("loop-boat.webp", "배에서 작은 목소리로 얘기하는 민우와 소담"),
        LOOP_BOAT_BOUND("loop-boat-bound.webp", "배에서 소담의 손목에 놓인 밧줄을 살피는 민우"),
        LOOP_DOCK("loop-dock.webp", "나루에 도착해 손을 내미는 남자"),
        BEAM_ZERO("beam-zero.webp", "강 쪽을 바라보는 남자"),
        BEAM_ONE("beam-one.webp", "인기척에 고개를 돌리는 남자"),
        BEAM_TWO("beam-two.webp", "어깨너머로 살피는 남자"),
        BEAM_THREE("beam-three.webp", "등불을 들어 올리는 남자"),
        BEAM_FOUR("beam-four.webp", "갈대를 비추는 남자"),
        BEAM_FIVE("beam-five.webp", "등불을 가까이 내미는 남자"),
        GUARD_MEET("guard-meet.webp", "골목에서 만난 형서와 민우"),
        GUARD_ASK("guard-ask.webp", "대원 둘을 돌아보는 형서"),
        GUARD_GO("guard-go.webp", "검 손잡이를 잡고 대장간으로 향하는 형서"),
        CELLAR_HATCH_CHOICE("cellar-hatch-choice.webp", "형서가 내려간 뒤 열린 계단 입구에서 손수건을 발견한 민우"),
        LEAD_CART_SPLIT("lead-cart-split.webp", "닫힌 창고 앞에서 서로 다른 방향으로 떠나는 두 남자"),
        LEAD_CART_REAR("lead-cart-rear.webp", "창고 뒷마당의 닫힌 큰 짐문과 갈색 옷 남자"),
        LEAD_CART_YARD("lead-cart-yard.webp", "옆 마당의 빈 손수레와 등불을 든 남자"),
        LEAD_CART_EMPTY("lead-cart-empty.webp", "두 남자가 떠난 뒤 닫힌 창고 앞 골목"),
        LEAD_GUARD_PAUSE("lead-guard-pause.webp", "큰길에서 잠시 걸음을 멈춘 두 경비"),
        LEAD_GUARD_ASK("lead-guard-ask.webp", "큰길 방향을 알려 주는 등불 든 경비"),
        LEAD_GUARD_POST("lead-guard-post.webp", "큰길이 굽는 곳 왼쪽의 작은 초소로 들어가는 경비"),
        LEAD_GUARD_EMPTY("lead-guard-empty.webp", "경비들이 사라진 뒤의 큰길"),
        LEAD_STAIR_CLEAR("lead-stair-clear.webp", "오른쪽 방으로 들어가는 짐꾼과 회색 옷 남자"),
        LEAD_STAIR_STORE("lead-stair-store.webp", "계단 위 오른쪽 방에 보따리를 내려놓는 두 남자"),
        LEAD_STAIR_RETURN("lead-stair-return.webp", "아래 통로의 닫힌 방문으로 다가가는 물동이를 든 남자"),
        LEAD_STAIR_KEEPER("lead-stair-keeper.webp", "계단 위로 다시 돌아온 회색 옷 남자"),
        LEAD_CELL_KEY("lead-cell-key.webp", "왼쪽 방문의 잠금을 풀려는 물동이를 든 남자"),
        LEAD_CELL_PEEK("lead-cell-peek.webp", "열린 방문 안쪽의 쇠창살과 두 사람"),
        LEAD_CELL_FOLLOW("lead-cell-follow.webp", "물동이를 놓고 옆 작업 통로로 돌아가는 남자"),
        LEAD_CELL_EMPTY("lead-cell-empty.webp", "다시 잠긴 왼쪽 방문과 빈 통로"),
        TURN_CART_LOAD("turn-cart-load.webp", "뒷문 앞에 짐을 실은 손수레"),
        TURN_CART_FOLLOW("turn-cart-follow.webp", "짐을 실은 손수레가 골목으로 떠나는 모습"),
        TURN_CART_INSIDE("turn-cart-inside.webp", "열린 뒷문을 통해 보이는 짐터"),
        TURN_CART_CLOSED("turn-cart-closed.webp", "다시 닫힌 창고 뒷문"),
        TURN_GUARD_WAIT("turn-guard-wait.webp", "길가 초소 앞에 선 회색 두건 경비"),
        TURN_GUARD_TALK("turn-guard-talk.webp", "초소 입구에서 말을 듣는 경비"),
        TURN_GUARD_PAPER("turn-guard-paper.webp", "경비가 사복 남자에게 접은 종이를 건네는 모습"),
        TURN_GUARD_FOLLOW("turn-guard-follow.webp", "굽은 큰길을 따라 떠나는 사복 남자"),
        TURN_STAIR_WAIT("turn-stair-wait.webp", "계단 위에 선 회색 옷 남자"),
        TURN_STAIR_ADMIT("turn-stair-admit.webp", "위쪽 짐방의 짐꾼과 회색 옷 남자"),
        TURN_STAIR_BLOCK("turn-stair-block.webp", "계단 위에서 멈추라고 손짓하는 남자"),
        TURN_STAIR_DOWN("turn-stair-down.webp", "왼쪽 방문과 계단이 있는 아래 통로"),
        TURN_CELL_MOVE("turn-cell-move.webp", "열린 방문에서 나오는 두 사람과 열쇠를 가진 남자"),
        TURN_CELL_FOLLOW("turn-cell-follow.webp", "두 사람이 부축하며 통로를 따라 이동하는 모습"),
        TURN_CELL_ROOM("turn-cell-room.webp", "사람들이 떠나고 열린 쇠창살 안쪽"),
        TURN_CELL_LOCK("turn-cell-lock.webp", "방문을 다시 잠근 남자"),
        TRANSFER_CART_YARD("transfer-cart-yard.webp", "보따리를 실은 수레가 멈춘 옆 마당과 옆문"),
        TRANSFER_CART_CLOTHES("transfer-cart-clothes.webp", "수레 위에서 펼친 보따리 안의 옷과 신발"),
        TRANSFER_CART_GATE("transfer-cart-gate.webp", "옆문으로 향하는 등불 든 남자"),
        TRANSFER_CART_EMPTY("transfer-cart-empty.webp", "짐이 사라진 마당과 빈 수레"),
        TRANSFER_NOTE_FALL("transfer-note-fall.webp", "길에 떨어진 접힌 종이와 사복 남자"),
        TRANSFER_NOTE_READ("transfer-note-read.webp", "처마 아래 돌턱에 펼친 종이"),
        TRANSFER_NOTE_DOOR("transfer-note-door.webp", "작은 나무문 안으로 들어가는 남자"),
        TRANSFER_NOTE_EMPTY("transfer-note-empty.webp", "빗물에 젖은 종이와 빈 길"),
        TRANSFER_OFFICE_OPEN("transfer-office-open.webp", "열린 기록방과 상자 든 일꾼"),
        TRANSFER_OFFICE_RECORD("transfer-office-record.webp", "작은 방에 펼쳐진 수량 기록"),
        TRANSFER_OFFICE_STAIR("transfer-office-stair.webp", "옆 통로 끝의 돌계단과 일꾼"),
        TRANSFER_OFFICE_CLOSED("transfer-office-closed.webp", "닫힌 오른쪽 작업방과 빈 통로"),
        TRANSFER_ESCORT_PAUSE("transfer-escort-pause.webp", "큰 문 앞에서 멈춘 두 남자와 옆쪽 작은 창고 입구"),
        TRANSFER_ESCORT_WHISPER("transfer-escort-whisper.webp", "노인을 부축하며 작은 창고 쪽을 보는 갈색 옷 남자"),
        TRANSFER_ESCORT_REST("transfer-escort-rest.webp", "작은 창고 안쪽의 의자에서 쉬는 노인"),
        TRANSFER_ESCORT_GATE("transfer-escort-gate.webp", "문 너머로 이동하는 두 남자와 열쇠 든 남자"),
        TRANSFER_ESCORT_EMPTY("transfer-escort-empty.webp", "닫힌 큰 문과 옆쪽 작은 창고 입구"),
        DEPART_CART_FORK("depart-cart-fork.webp", "마당 입구 밖 넓은 삼거리에서 대화하는 두 일꾼"),
        DEPART_CART_WORKER("depart-cart-worker.webp", "오른쪽 좁은 길을 따라가는 수레꾼"),
        DEPART_CART_LANTERN("depart-cart-lantern.webp", "왼쪽 길로 향하는 등불 든 남자"),
        DEPART_CART_EMPTY("depart-cart-empty.webp", "좌우로 길이 열린 비 내리는 빈 삼거리"),
        DEPART_NOTE_WITNESS("depart-note-witness.webp", "처마 아래 상인과 길을 지나가는 푸른 옷 남자"),
        DEPART_NOTE_ASK("depart-note-ask.webp", "가게 처마 아래에서 이야기하는 상인"),
        DEPART_NOTE_FOLLOW("depart-note-follow.webp", "큰길 끝 마당 입구로 향하는 푸른 옷 남자"),
        DEPART_NOTE_EMPTY("depart-note-empty.webp", "상인도 푸른 옷 남자도 보이지 않는 길"),
        DEPART_OFFICE_FORK("depart-office-fork.webp", "평평한 계단 앞 공간에서 직각으로 갈라지는 왼쪽 통로와 바깥 출구"),
        DEPART_OFFICE_UP("depart-office-up.webp", "계단 위의 열린 바깥 출구와 마당"),
        DEPART_OFFICE_SIDE("depart-office-side.webp", "계단 옆 통로 끝 열려 있는 작은 방"),
        DEPART_OFFICE_SHUT("depart-office-shut.webp", "계단 위 닫힌 문과 왼쪽 통로"),
        DEPART_ESCORT_ELDER("depart-escort-elder.webp", "작은 창고 안에서 쉬며 이야기하는 노인"),
        DEPART_ESCORT_RETREAT("depart-escort-retreat.webp", "창고 밖에 이어지는 통로와 먼 큰 문"),
        DEPART_ESCORT_KEEPER("depart-escort-keeper.webp", "열린 큰 문을 지나 나오는 열쇠 든 남자"),
        DEPART_ESCORT_PASS("depart-escort-pass.webp", "열린 큰 문 안쪽으로 이어지는 긴 통로"),
        FINALE_CART_MEET("finale-cart-meet.webp", "넓은 삼거리 오른쪽 문 앞에서 데려가지는 사람"),
        FINALE_CART_GUARD("finale-cart-guard.webp", "왼쪽 길목 초소에 서 있는 경비"),
        FINALE_CART_TRACE("finale-cart-trace.webp", "오른쪽 열린 문 안으로 향하는 두 남자"),
        FINALE_CART_EMPTY("finale-cart-empty.webp", "오른쪽 문 앞이 비고 초소만 남은 삼거리"),
        FINALE_NOTE_MEET("finale-note-meet.webp", "마당 출입구 곁으로 빠져나온 갈색 옷 남자와 푸른 옷 남자"),
        FINALE_NOTE_TALK("finale-note-talk.webp", "문 가까운 처마 아래에서 숨을 고르는 갈색 옷 남자"),
        FINALE_NOTE_AID("finale-note-aid.webp", "큰길 굽이 쪽으로 되돌아가는 갈색 옷 남자"),
        FINALE_NOTE_TRACE("finale-note-trace.webp", "마당 안쪽으로 향하는 푸른 옷 남자"),
        FINALE_OFFICE_MEET("finale-office-meet.webp", "통로 끝 방의 탁자와 종이를 가진 남자, 의자에 앉은 사람"),
        FINALE_OFFICE_LEAVE("finale-office-leave.webp", "종이를 가지고 안쪽 방문을 나서는 남자"),
        FINALE_OFFICE_AID("finale-office-aid.webp", "계단 앞 갈림길로 되돌아가는 베이지색 옷 남자"),
        FINALE_OFFICE_TRACE("finale-office-trace.webp", "안쪽 통로를 따라 종이를 들고 가는 남자"),
        FINALE_OFFICE_TALK("finale-office-talk.webp", "종이를 든 남자가 떠난 방 안 의자에 앉은 사람"),
        FINALE_ELDER_MEET("finale-elder-meet.webp", "작은 창고로 돌아온 갈색 옷 남자와 의자에 앉은 노인"),
        FINALE_ELDER_AID("finale-elder-aid.webp", "노인을 일으켜 부축하는 갈색 옷 남자"),
        FINALE_ELDER_STAY("finale-elder-stay.webp", "창고 안에 함께 남은 노인과 갈색 옷 남자"),
        FINALE_ELDER_GATE("finale-elder-gate.webp", "닫힌 큰 문과 닫힌 창고 문"),
        FINALE_GATE_MEET("finale-gate-meet.webp", "큰 문을 통해 혼자 나온 갈색빛 옷 남자"),
        FINALE_GATE_TALK("finale-gate-talk.webp", "기둥 옆에서 속삭이는 갈색빛 옷 남자"),
        FINALE_GATE_AID("finale-gate-aid.webp", "아래로 되돌아가는 통로를 걷는 갈색빛 옷 남자"),
        FINALE_GATE_TRACE("finale-gate-trace.webp", "큰 문 안쪽으로 이어지는 지하 통로"),
        SIGNAL_HEEL_STONE("signal-heel-stone.webp", "진행 방향에서 돌길 왼쪽 흙에 남은 뒤꿈치 왼쪽이 비어 있는 왼발 자국"),
        DEPART_ELDER_STANDING("depart-escort-elder-standing.webp", "작은 창고 입구의 문설주를 짚고 일어선 노인"),
        ESCORT_GATE_INSIDE("depart-escort-inside.webp", "큰 문을 지난 뒤 바라본 비어 있는 긴 지하 통로"),
        CELLAR_ARRIVE_PAIR("cellar-arrive-pair.webp", "민우와 형서가 두 경비 사이의 열린 대장간 문으로 들어가는 모습"),
        BENTRY_MASK_DOOR("bentry-mask-door.webp", "경비대 깃발 아래 안으로 열린 오른쪽 문과 민우"),
        BENTRY_MASK_DESK("bentry-mask-desk.webp", "가림막 앞 탁자에 복제 열쇠를 놓은 남자와 민우"),
        BENTRY_MASK_WAIT("bentry-mask-wait.webp", "문밖의 벽 곁에 남아 기다리는 민우"),
        BENTRY_MASK_INSIDE("bentry-mask-inside.webp", "방 안쪽의 탁자와 가림막 앞에 기다리는 두 사람"),
        BENTRY_SEEN_GUARD("bentry-seen-guard.webp", "문을 막고 두 아이를 지키는 형서"),
        BENTRY_SEEN_MOVE("bentry-seen-move.webp", "대장간 뒤쪽 통로로 함께 물러나는 세 사람"),
        BENTRY_SEEN_HALL("bentry-seen-hall.webp", "왔던 지하 통로로 물러나는 민우와 서진, 형서"),
        BWATCH_MASK_POCKET("bwatch-mask-pocket.webp", "가림막 앞에서 열쇠를 품에 넣고 자리를 떠나는 남자"),
        BWATCH_MASK_EXIT("bwatch-mask-exit.webp", "경비대 깃발 아래 계단에서 내려가는 두 사람"),
        BWATCH_MASK_JUNCTION("bwatch-mask-junction.webp", "벤치가 놓인 지하 삼거리와 서로 다른 방향의 사람들"),
        BWATCH_MASK_TRACE("bwatch-mask-trace.webp", "기둥 뒤에서 열린 방 문과 앞서가는 남자를 살피는 민우"),
        BWATCH_MASK_STAY("bwatch-mask-stay.webp", "벤치에 앉아 지나가는 두 경비대원을 살피는 민우"),
        BWATCH_MASK_STOP("bwatch-mask-stop.webp", "삼거리의 벤치 앞에서 민우에게 말을 거는 경비"),
        BWATCH_SEEN_OPEN("bwatch-seen-open.webp", "받쳐 올린 문 앞에 도착한 세 사람"),
        BWATCH_SEEN_OPEN_PASS("bwatch-seen-open-pass.webp", "나무로 받친 문 아래를 몸을 숙여 지나가는 서진"),
        BWATCH_SEEN_OPEN_PAIR("bwatch-seen-open-pair.webp", "문을 넘어 계단 쪽에 먼저 도착한 두 아이"),
        BWATCH_SEEN_OPEN_STAY("bwatch-seen-open-stay.webp", "서진은 문 너머에 있고 민우와 형서가 안쪽 통로에 남은 모습"),
        BWATCH_SEEN_BROKEN("bwatch-seen-broken.webp", "아래쪽 널빤지를 뜯어낸 문 앞의 세 사람"),
        BWATCH_SEEN_BROKEN_PASS("bwatch-seen-broken-pass.webp", "문 아래 틈으로 기어서 지나가는 서진"),
        BWATCH_SEEN_BROKEN_PAIR("bwatch-seen-broken-pair.webp", "문 아래 틈을 지나 계단 쪽에서 숨을 고르는 두 아이"),
        BWATCH_SEEN_BROKEN_STAY("bwatch-seen-broken-stay.webp", "서진을 먼저 보내고 문 아래 틈 곁에 남은 민우와 형서"),
        BSCOUT_TRACE_OPEN("bscout-trace-open.webp", "기둥 뒤에서 지켜보는 민우와 방 안으로 들어가는 경비"),
        BSCOUT_TRACE_PEEK("bscout-trace-peek.webp", "열린 방문 너머 탁자에서 접은 종이를 건네는 남자"),
        BSCOUT_TRACE_RETREAT("bscout-trace-retreat.webp", "두 통로 사이의 벤치로 돌아온 민우"),
        BSCOUT_TRACE_CLOSED("bscout-trace-closed.webp", "닫힌 방문을 지키는 경비와 기둥 뒤에 숨은 민우"),
        BSCOUT_BENCH_TALK("bscout-bench-talk.webp", "삼거리 벤치 앞에서 경비대원 한 명과 마주 선 민우"),
        BSCOUT_BENCH_ESCORT("bscout-bench-escort.webp", "왼쪽 통로로 향하는 경비대원을 따라가는 민우"),
        BSCOUT_BENCH_RIGHT("bscout-bench-right.webp", "경비대원이 가리킨 오른쪽 통로와 민우"),
        BSCOUT_BENCH_WAIT("bscout-bench-wait.webp", "벤치 앞에서 의심하는 경비대원과 민우"),
        BSCOUT_STAIRS_UP("bscout-stairs-up.webp", "돌계단을 함께 올라가는 민우와 서진"),
        BSCOUT_STAIRS_HATCH("bscout-stairs-hatch.webp", "열린 바닥문 아래까지 올라온 두 아이"),
        BSCOUT_PAIR_OPEN_WAIT("bscout-pair-open-wait.webp", "받쳐 올린 문 반대편 벽 곁에서 기다리는 두 아이"),
        BSCOUT_PAIR_BROKEN_WAIT("bscout-pair-broken-wait.webp", "뜯어낸 문 아래 틈에서 떨어져 벽 곁에 기다리는 두 아이"),
        BSCOUT_REAR_OPEN_SEND("bscout-rear-open-send.webp", "서진이 반대편 계단으로 올라가고 민우와 형서는 문 안쪽에 남은 모습"),
        BSCOUT_REAR_BROKEN_SEND("bscout-rear-broken-send.webp", "부서진 문 틈 너머 계단을 올라가는 서진과 그쪽을 살피는 두 사람"),
        BSCOUT_STAIRS_HATCH_COLLECTED("bscout-stairs-hatch-collected.webp", "손수건을 챙겨 빈 작업대 아래와 열린 바닥문 아래의 두 아이");

        final String asset;
        final String description;

        Cut(String asset, String description) {
            this.asset = asset;
            this.description = description;
        }
    }

    private enum ChapterOne {
        PROLOGUE_RIVER(Cut.VILLAGE,
                "강을 끼고 자리 잡은 마을에는 물길을 조절하는 수문이 있었다. 그날은 해가 진 뒤부터 비가 그치지 않아 동문 경비대가 밤새 강물 높이를 살피고 있었다."),
        PROLOGUE_FORGE(Cut.VILLAGE,
                "동문으로 이어지는 골목 끝에는 대장장이 만복의 대장간이 있었다. 해 질 무렵까지 제자 민우와 함께 일한 만복은 집으로 돌아갔다. 민우는 혼자 남아 연장을 정리하고 있었다."),
        CHAPTER_ONE(Cut.GUARD_POST, "빈 초소"),
        ARRIVAL(Cut.ARRIVAL, "빗소리 사이로 대장간 문이 열렸다."),
        REQUEST(Cut.REQUEST, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "민우야, 아까 순찰길에서 나뭇가지를 치우다가 검 끝이 돌에 부딪혀 조금 깨졌어. 날 밝으면 다시 순찰을 나가야 하는데, 그전에 좀 손봐 줄 수 있을까?"),
        SURPRISE(Cut.REQUEST, Speaker.MINU, Expression.SURPRISED,
                "스승님은 먼저 들어가셨어요. 제가 손봐도 괜찮으세요?"),
        PROMISE(Cut.REQUEST, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "그래. 지난번에 네가 고쳐 준 칼집도 아직 잘 쓰고 있어. 이번엔 검 끝에 깨진 데만 다듬어 주면 돼. 해 뜨기 전에 동문 초소로 가져다줘. 거기서 기다릴게."),
        CAPTAIN_LEAVES(Cut.CAPTAIN_LEAVES, "형서는 검을 두고 빗속으로 나섰다."),
        BLADE_REPAIR(Cut.BLADE_REPAIR,
                "형서가 나간 뒤, 민우는 작업대에 숫돌을 올렸다. 빗소리가 잦아들 때까지 칼날의 상한 곳을 천천히 다듬었다."),
        DAWN(Cut.DAWN, "동이 트기까지 아직 한참 남은 새벽, 만복이 대장간으로 돌아왔다. 민우는 닦고 있던 검을 스승에게 내밀었다."),
        DAWN_RECOGNIZE_SWORD(Cut.WORKBENCH, Speaker.MANBOK, Expression.NEUTRAL,
                "이건 형서 대장님 검이잖아. 밤새 네가 손본 거냐?"),
        DAWN_EXPLAIN_REPAIR(Cut.WORKBENCH, Speaker.MINU, Expression.NEUTRAL,
                "네. 새벽 순찰 전에 필요하다고 하셔서요. 날은 괜찮은지 한번 봐 주세요."),
        INSPECTION(Cut.WORKBENCH, Speaker.MANBOK, Expression.NEUTRAL,
                "날은 잘 살렸네. 손잡이도 쥐어 봐라. 가죽이 닳아서 미끄럽지? 칼집은 입구 장식이 헐거워서 들고 걸으면 달각거리겠구나."),
        LEATHER(Cut.WORKBENCH, Speaker.MINU, Expression.NEUTRAL,
                "마른 가죽끈이 한 줄 남았어요. 이걸로는 한 군데만 손볼 수 있겠네요."),
        CHOICE(Cut.WORKBENCH, Speaker.MINU, Expression.TENSE,
                "둘 중 한 군데만 손볼 수 있어. 어디에 쓰지?"),
        REPAIRING(Cut.WORKBENCH, ""),
        MINU_LEAVES(Cut.MINU_LEAVES, "민우는 검을 메고 동문 초소로 향했다."),
        LANE(Cut.LANE, Speaker.MINU, Expression.TENSE,
                "초소에 불이 켜져 있네. 아직 해는 안 떴는데… 대장님이 벌써 와 계시려나?"),
        POST_ARRIVAL(Cut.GUARD_POST,
                "초소 처마 밑에 달린 등불이 반쯤 열린 문을 비췄다. 초소 오른편에는 강 쪽으로 내려가는 돌계단이 있었다."),
        POST_CALL(Cut.GUARD_POST, Speaker.MINU, Expression.NEUTRAL,
                "대장님, 저 왔어요. 검 다 고쳤어요."),
        POST_EMPTY(Cut.GUARD_POST, "민우가 문을 조금 더 밀었다. 초소 안에는 아무도 없었다."),
        POST_WONDER(Cut.GUARD_POST, Speaker.MINU, Expression.TENSE,
                "여기서 기다리신다고 했는데… 잠깐 나가셨나?"),
        POST_NOISE(Cut.GUARD_POST, "그때 돌계단 쪽에서 발소리가 들렸다."),
        POST_FOOTSTEPS(Cut.GUARD_POST, ""),
        POST_REACTION(Cut.GUARD_POST, Speaker.MINU, Expression.TENSE, ""),
        POST_LISTEN(Cut.GUARD_POST,
                "민우는 잠시 귀를 기울였다. 계단 아래에서는 강물 소리만 올라왔다. 초소의 등불은 젖은 돌계단 몇 칸까지만 비췄다."),
        POST_CHOICE(Cut.GUARD_POST, Speaker.MINU, Expression.TENSE,
                "여기서 만나기로 했는데… 방금 그 발소리가 대장님인가?"),
        POST_WAIT(Cut.GUARD_POST_WAIT, "민우는 처마 아래에 앉아 무릎 위에 검을 올려놓았다."),
        WAIT_DRAWER(Cut.OPEN_DRAWER, "민우는 열린 문 안쪽을 흘끗 돌아봤다. 책상 서랍 하나가 손가락 두 마디쯤 열려 있었다."),
        WAIT_LIGHT(Cut.GUARD_POST_LIGHT,
                "잠시 뒤, 돌계단 중간으로 이어지는 좁은 길에 희미한 불빛이 번졌다."),
        WAIT_PATH(Cut.GUARD_POST_PATH,
                "돌벽을 따라 걸어오던 아이가 등불을 들어 초소 쪽을 올려다봤다."),
        WAIT_CLIMB(Cut.GUARD_POST_CLIMB, "아이는 좁은 길 끝에서 방향을 틀어 초소로 올라왔다."),
        WAIT_MEET(Cut.GUARD_POST_MEET,
                "마지막 계단을 오른 아이와 민우의 눈이 마주쳤다. 민우가 먼저 말을 걸었다."),
        WAIT_ASK_CAPTAIN(Cut.GUARD_POST_MEET, Speaker.MINU, Expression.TENSE,
                "혹시 아래에서 형서 대장님 봤어요? 여기서 만나기로 했는데 안 계셔서요."),
        WAIT_SAW_CAPTAIN(Cut.GUARD_POST_MEET, Speaker.LANTERN_CHILD, Expression.NEUTRAL,
                "조금 전에 수문 쪽으로 가시는 걸 봤어요."),
        WAIT_SEES_SWORD(Cut.GUARD_POST_MEET, "아이가 민우의 무릎 위에 놓인 검으로 시선을 옮겼다."),
        WAIT_ASK_SWORD(Cut.GUARD_POST_MEET, Speaker.LANTERN_CHILD, Expression.NEUTRAL,
                "혹시 그 검, 대장님께 돌려드리러 오신 거예요?"),
        WAIT_DELIVERY(Cut.GUARD_POST_MEET, Speaker.MINU, Expression.NEUTRAL,
                "네. 해 뜨기 전에 초소로 가져다 달라고 하셨어요."),
        WAIT_INTRODUCE(Cut.GUARD_POST_MEET, Speaker.LANTERN_CHILD, Expression.NEUTRAL,
                "아, 대장님이 말씀하신 분이네요. 전 재이예요. 아래 수문에서 일을 배우고 있어요."),
        WAIT_WARNING(Cut.GUARD_POST_MEET, Speaker.JAEI, Expression.TENSE,
                "물가 길에 물이 차고 있어요. 대장님이 검 가져오시는 분한테는 그쪽으로 내려가지 말라고 전해 달라셨어요."),
        WAIT_VIEW(Cut.GUARD_POST_MEET, Speaker.MINU, Expression.TENSE,
                "그럼 여기서 대장님이 계신 곳이 보이는 데가 있어요?"),
        WAIT_GUIDE(Cut.GUARD_POST_MEET, Speaker.JAEI, Expression.NEUTRAL,
                "초소 뒤에 둑길이 있어요. 거기선 수문이 보여요. 제가 길을 비춰 드릴게요."),
        POST_DESCEND(Cut.GUARD_POST_STAIRS, "민우는 젖은 돌계단을 조심스레 내려갔다."),
        STAIRS_BEND(Cut.FLOODED_STAIR_BEND,
                "민우가 돌계단이 꺾이는 곳에 다다랐다. 아래쪽 계단은 이미 물에 잠겨 있었지만, 왼쪽 돌벽을 따라 좁은 길이 이어져 있었다."),
        STAIRS_LAMP(Cut.FLOODED_STAIR_BEND,
                "강 건너편에 희미하게 보이던 등불이 한 번 흔들리더니 꺼졌다."),
        STAIRS_MEET(Cut.FLOODED_STAIRS_MEET, "그때 왼쪽 좁은 길에서 등불을 든 아이가 나타났다."),
        STAIRS_STOP(Cut.FLOODED_STAIRS_MEET, Speaker.LANTERN_CHILD, Expression.TENSE,
                "거기서 멈춰요. 한 칸만 더 내려가면 물이에요."),
        STAIRS_ASK_LIGHT(Cut.FLOODED_STAIRS_MEET, Speaker.MINU, Expression.SURPRISED,
                "방금 건너편에 불이 보였는데… 혹시 형서 대장님이 저쪽에 계세요?"),
        STAIRS_SAW_CAPTAIN(Cut.FLOODED_STAIRS_MEET, Speaker.LANTERN_CHILD, Expression.NEUTRAL,
                "대장님이 수문 쪽으로 가시는 건 봤어요. 방금 꺼진 불은 누구 건지 모르겠어요."),
        STAIRS_ASK_ORIGIN(Cut.FLOODED_STAIRS_MEET, Speaker.MINU, Expression.NEUTRAL,
                "지금 저 길을 따라 수문에서 온 거예요?"),
        STAIRS_INTRODUCE(Cut.FLOODED_STAIRS_MEET, Speaker.LANTERN_CHILD, Expression.NEUTRAL,
                "네. 전 수문에서 일을 배우는 재이예요. 수문을 떠날 때만 해도 건너편에 불이 켜져 있었어요."),
        STAIRS_ASK_ROUTE(Cut.FLOODED_STAIRS_MEET, Speaker.MINU, Expression.TENSE,
                "수문까지 다른 길로 갈 수 있어요?"),
        STAIRS_GUIDE(Cut.FLOODED_STAIRS_MEET, Speaker.JAEI, Expression.NEUTRAL,
                "초소 뒤에 둑길이 있어요. 일단 올라가요. 제가 발밑을 비춰 드릴게요."),
        STAIRS_RETURN(Cut.GUARD_POST_RETURN,
                "재이가 등불을 들어 올렸다. 민우는 왔던 돌계단을 따라 초소로 되돌아갔다."),
        DIKE_APPROACH(Cut.DIKE_PATH,
                "재이가 등불을 들고 초소 뒤로 돌아갔다. 민우가 따라가자 초소 벽에 가려 있던 둑길이 나타났다. 두 사람은 돌계단을 지나 높은 둑 위를 따라 걸었다."),
        DIKE_INTRO(Cut.DIKE_PATH, Speaker.MINU, Expression.NEUTRAL, "그러고 보니 제 소개를 안 했네요. 전 대장간에서 일하는 민우예요."),
        DIKE_CROSSROADS(Cut.DIKE_FORK,
                "둑길 끝에서 길이 둘로 갈렸다. 한쪽은 수문 위의 좁은 다리로 이어지고, 다른 쪽은 마을로 돌아갔다. 강 건너 수문 옆에도 등불 하나가 켜져 있었다."),
        DIKE_POINT_OUT(Cut.DIKE_FORK, Speaker.JAEI, Expression.NEUTRAL,
                "여기서 보여요. 저기, 수문 옆에 등불 든 분이요."),
        DIKE_RECOGNIZE(Cut.DIKE_FORK,
                "등불이 움직이자 감색 망토 위로 붉은 머리끈이 보였다. 민우는 검을 고쳐 메고 둑 가장자리로 한 걸음 다가갔다."),
        DIKE_CALL(Cut.DIKE_FORK, Speaker.MINU, Expression.SURPRISED, "대장님!"),
        DIKE_RESPONSE(Cut.DIKE_FORK,
                "형서가 고개를 들었다. 민우를 알아보고는 등불을 높이 쳐들었다."),
        DIKE_WARNING(Cut.DIKE_FORK, Speaker.HYEONGSEO, Expression.TENSE,
                "민우야, 물가로 내려오지 마! 수문 아래로 내려가는 계단은 벌써 잠겼어."),
        DIKE_SUGGEST_BRIDGE(Cut.DIKE_FORK, Speaker.JAEI, Expression.TENSE,
                "대장님, 둑 위에 있는 다리는 아직 건널 수 있어요. 저희가 그쪽으로 갈까요?"),
        DIKE_LOW_HOUSES(Cut.DIKE_FORK, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "다리라면 나도 올라갈 수 있어. 그런데 재이야, 아까 보니 물이 아랫골목 첫집 문턱까지 와 있더라. 아직 집에 불이 꺼져 있었어."),
        DIKE_WAKE_NEIGHBORS(Cut.DIKE_FORK, Speaker.JAEI, Expression.TENSE,
                "거긴 이 시간에 다들 자고 있을 텐데요. 제가 가서 깨울게요."),
        DIKE_PART_WAYS(Cut.DIKE_SPLIT,
                "재이가 등불을 들고 마을 쪽으로 돌아섰다. 건너편에선 형서가 수문 위쪽 길을 따라 다리로 향하고 있었다."),
        DIKE_CHOICE(Cut.DIKE_SPLIT, Speaker.MINU, Expression.TENSE,
                "지금 다리로 가면 재이가 혼자 집집마다 사람들을 깨워야 해. 같이 가면 대장님이 기다리실 텐데…."),
        DIKE_TO_BRIDGE(Cut.DIKE_BRIDGE, "민우는 검을 멘 채 둑길을 따라 다리 쪽으로 걸어갔다."),
        BRIDGE_HANDOFF(Cut.BRIDGE_HANDOFF,
                "민우와 형서는 나무다리 가운데에서 마주 섰다. 형서가 등불을 난간 기둥 위에 내려놓자, 민우는 어깨에 멘 검을 풀어 칼집째 건넸다."),
        BRIDGE_DELIVERY(Cut.BRIDGE_HANDOFF, Speaker.MINU, Expression.NEUTRAL,
                "여기요, 대장님. 날은 새벽에 스승님한테도 보여 드렸어요."),
        BRIDGE_ASK_JAEI(Cut.BRIDGE_HANDOFF, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "고맙다, 민우야. 재이는 아랫골목으로 갔니?"),
        BRIDGE_JAEI_LEFT(Cut.BRIDGE_HANDOFF, Speaker.MINU, Expression.NEUTRAL,
                "네. 사람들 깨우러 먼저 갔어요."),
        BRIDGE_HEAR_SOUND(Cut.BRIDGE_LISTEN,
                "형서가 검을 허리에 차려던 순간, 다리 아래에서 나무가 부딪히는 소리가 났다. 이어서 수문 아래쪽에서 다급한 목소리가 들렸다."),
        BRIDGE_HEAR_VOICE(Cut.BRIDGE_LISTEN, Speaker.BRIDGE_VOICE, Expression.TENSE,
                "여기요! 위에 누구 있어요?"),
        BRIDGE_HOLD_LANTERN(Cut.BRIDGE_LISTEN, Speaker.HYEONGSEO, Expression.TENSE,
                "민우야, 등불 좀 들어 줘. 어디서 부르는지 봐야겠어."),
        BRIDGE_LANTERN_SEARCH(Cut.BRIDGE_LANTERN_SEARCH,
                "민우가 난간 기둥 위의 등불을 들어 물가를 비췄다. 불빛이 수문 옆 돌턱에 닿자, 한 남자가 젖은 돌벽에 등을 붙이고 앉아 있는 게 보였다. 형서는 검을 허리에 고쳐 매고 난간으로 다가갔다."),
        BRIDGE_SPOT_FERRYMAN(Cut.BRIDGE_LANTERN_SEARCH, Speaker.MINU, Expression.TENSE,
                "대장님, 저기 돌벽 아래에 사람이 있어요."),
        BRIDGE_CHECK_FERRYMAN(Cut.BRIDGE_LANTERN_SEARCH, Speaker.HYEONGSEO, Expression.TENSE,
                "저기요! 제 목소리 들리세요? 어디 다치셨어요?"),
        BRIDGE_FERRYMAN_REPLY(Cut.BRIDGE_FERRYMAN, Speaker.FERRYMAN, Expression.TENSE,
                "아이구. 전 나루지기입니다. 돌에 걸려 넘어졌는데 걸을 수가 없네요."),
        BRIDGE_KEEP_LANTERN_ON(Cut.BRIDGE_LANTERN_SEARCH, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "알겠어요. 그쪽으로 갈 길을 찾아볼게요. 민우야, 저분이 우리 위치를 알 수 있게 등불을 계속 비춰 줘."),
        BRIDGE_WATER_RISE(Cut.BRIDGE_FERRYMAN,
                "민우가 불빛을 낮추자 남자가 고개를 들었다. 남자가 앉은 돌턱 바로 아래로 강물이 넘실거렸다."),
        BRIDGE_FLOODED_STEPS(Cut.BRIDGE_LANTERN_SEARCH,
                "형서가 등불 아래를 살폈다. 돌턱으로 내려가는 계단은 맨 윗칸까지 물에 잠겨 있었다."),
        BRIDGE_NEEDS_ROPE(Cut.BRIDGE_LANTERN_SEARCH, Speaker.HYEONGSEO, Expression.TENSE,
                "계단으로는 안 되겠어. 저분을 끌어올릴 밧줄이 필요해."),
        BRIDGE_ASK_WHERE(Cut.BRIDGE_LANTERN_SEARCH, Speaker.MINU, Expression.TENSE,
                "어디서 구할 수 있을까요?"),
        BRIDGE_SEND_FOR_ROPE(Cut.BRIDGE_LANTERN_SEARCH, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "마을 윗길 끝에 나루 창고가 있어. 재이라면 밧줄이 어디 있는지 알 거야. 내가 여기서 저분을 지켜볼 테니 재이와 같이 가져와 줘."),
        BRIDGE_MINU_AGREES(Cut.BRIDGE_LANTERN_SEARCH, Speaker.MINU, Expression.NEUTRAL,
                "네. 빨리 다녀올게요."),
        BRIDGE_LANTERN_HANDOFF(Cut.BRIDGE_RETURN,
                "민우는 형서에게 등불을 건네고 둑길로 돌아섰다. 형서는 나루지기가 불빛을 볼 수 있도록 등불을 난간 밖으로 내밀었다."),
        BRIDGE_FIND_LIGHT(Cut.VILLAGE_REUNION, "둑길을 달려 마을 윗길에 닿자 재이의 등불이 보였다. 처마 밑에는 아이를 안은 주민도 있었다."),
        BRIDGE_MINU_FINDS_JAEI(Cut.VILLAGE_REUNION, Speaker.MINU, Expression.TENSE,
                "재이 씨, 나루 창고에 밧줄이 있다면서요? 수문 옆 돌턱에 나루지기님이 계세요. 발을 다쳐서 걸을 수가 없대요."),
        BRIDGE_MOTHER_STEPS_OUT(Cut.VILLAGE_REUNION,
                "주민이 아이를 안은 채 처마 밖으로 한 걸음 나왔다."),
        BRIDGE_MOTHER_ASKS(Cut.VILLAGE_REUNION, Speaker.VILLAGER_MOTHER, Expression.SURPRISED,
                "나루지기요? 이 아이 아버지예요. 그이를 구할 수 있겠어요?"),
        BRIDGE_MINU_NEEDS_ROPE(Cut.VILLAGE_REUNION, Speaker.MINU, Expression.NEUTRAL,
                "대장님이 다리에서 지켜보고 계세요. 밧줄을 가져가서 구해드려야 해요."),
        BRIDGE_JAEI_GUIDES(Cut.VILLAGE_REUNION, Speaker.JAEI, Expression.TENSE,
                "밧줄은 창고 안쪽에 걸려 있어요. 제가 길을 비출게요. 이쪽이에요."),
        BRIDGE_MOTHER_ADJUSTS_CHILD(Cut.VILLAGE_REUNION,
                "재이가 창고로 안내하겠다고 하자, 주민은 품에 안은 아이를 고쳐 안았다."),
        BRIDGE_MOTHER_SENDS_WORD(Cut.VILLAGE_REUNION, Speaker.VILLAGER_MOTHER, Expression.TENSE,
                "그럼 저희는 여기 있을게요. 그이한테 우리는 무사하다고 좀 전해 주세요."),
        BRIDGE_MINU_PROMISES(Cut.VILLAGE_REUNION, Speaker.MINU, Expression.NEUTRAL,
                "네, 꼭 전할게요."),
        BRIDGE_HEAD_TO_STOREHOUSE(Cut.VILLAGE_DEPART,
                "재이가 등불을 들고 윗길 끝으로 향했다. 민우는 젖은 소매를 걷어 올리며 그 뒤를 따랐다."),
        STOREHOUSE_ARRIVAL(Cut.STOREHOUSE_DOOR,
                "윗길 끝에 낮은 나무 창고가 있었다. 민우가 어깨로 문을 밀었다. 문짝은 조금 움직이다가 문틀에 걸렸다."),
        STOREHOUSE_ASK(Cut.STOREHOUSE_DOOR, Speaker.MINU, Expression.TENSE,
                "문이 걸렸어요. 밧줄은 어디쯤 있어요?"),
        STOREHOUSE_POINT(Cut.STOREHOUSE_WINDOW, Speaker.JAEI, Expression.NEUTRAL,
                "저 창 바로 안쪽 벽에 걸려 있어요. 밑에서 받쳐 주시면 제가 창으로 들어가 볼게요."),
        STOREHOUSE_DARK(Cut.STOREHOUSE_WINDOW,
                "재이가 등불을 창 가까이 들어 올렸다. 창턱 안쪽은 어두워 발을 디딜 곳이 보이지 않았다."),
        STOREHOUSE_SUGGEST_DOOR(Cut.STOREHOUSE_WINDOW, Speaker.MINU, Expression.TENSE,
                "안이 너무 어두워요. 아니면 둘이서 문을 한 번 더 밀어 볼까요?"),
        STOREHOUSE_CHOICE(Cut.STOREHOUSE_WINDOW, Speaker.JAEI, Expression.TENSE,
                "같이 밀면 열릴지도 몰라요. 문이 또 걸리면 그때는 창으로 가야 해요."),
        STOREHOUSE_BOOST(Cut.STOREHOUSE_BOOST,
                "재이가 등불을 내려놓았다. 민우가 두 손으로 발을 받쳐 주자 재이는 창턱을 짚고 안으로 조심스레 발을 뻗었다."),
        WINDOW_TILT(Cut.CRATE_TILT,
                "재이는 창문 아래에 놓인 나무 상자에 발을 디뎠다. 상자에서 내려오려던 순간, 낡은 나무판이 기울어졌다."),
        WINDOW_GASP(Cut.CRATE_TILT, Speaker.JAEI, Expression.SURPRISED, "앗!"),
        WINDOW_CHECK(Cut.CRATE_TILT, Speaker.MINU, Expression.SURPRISED,
                "괜찮아요? 무슨 소리예요?"),
        WINDOW_ANSWER(Cut.CRATE_TILT, Speaker.JAEI, Expression.TENSE,
                "괜찮아요. 상자가 좀 흔들렸어요."),
        WINDOW_SCRATCH(Cut.SCRATCH,
                "재이는 넘어지지 않으려고 짚었던 손을 펴 봤다. 왼손 손바닥에 가느다란 상처가 나 있었다."),
        WINDOW_FIND(Cut.WINDOW_ROPE_FOUND,
                "재이는 손을 옷자락에 문지르고 벽에 걸린 밧줄을 꺼냈다."),
        WINDOW_OFFER(Cut.WINDOW_ROPE_FOUND, Speaker.JAEI, Expression.NEUTRAL,
                "찾았어요! 창밖으로 내려드릴게요."),
        WINDOW_CATCH(Cut.ROPE_WINDOW, Speaker.MINU, Expression.NEUTRAL, "네. 제가 받을게요."),
        WINDOW_SET_DOWN(Cut.ROPE_WINDOW_GROUND,
                "민우는 건네받은 밧줄을 바닥에 내려놓고 다시 창문 아래에 섰다."),
        WINDOW_EXIT(Cut.WINDOW_EXIT,
                "재이가 창턱에 걸터앉아 발을 내밀자 민우가 아래에서 받쳐 주었다."),
        WINDOW_INJURY(Cut.SORE_HAND, Speaker.MINU, Expression.SURPRISED,
                "잠깐만요. 손에서 피가 나는데요?"),
        WINDOW_REASSURE(Cut.SORE_HAND, Speaker.JAEI, Expression.NEUTRAL,
                "아까 나무에 조금 긁혔어요. 이 정도는 괜찮아요."),
        WINDOW_CARRY(Cut.SORE_HAND_WRAPPED, Speaker.MINU, Expression.TENSE,
                "잠깐만요. 손을 천으로 감아 드릴게요. 밧줄은 제가 들 테니 등불만 부탁해요."),
        WINDOW_HURRY(Cut.SORE_HAND_WRAPPED, Speaker.JAEI, Expression.NEUTRAL, "네. 서둘러요."),
        WINDOW_LEAVE(Cut.CARRY_ROPE, "민우가 밧줄을 어깨에 메자 재이는 다치지 않은 손으로 등불을 집어 들었다."),
        STOREHOUSE_PUSH(Cut.STOREHOUSE_PUSH,
                "재이가 등불을 내려놓고 민우 옆에 섰다. 두 사람이 구령에 맞춰 문을 밀자, 문틈이 조금씩 벌어졌다."),
        DOOR_STUCK(Cut.STOREHOUSE_PUSH,
                "두 사람이 힘을 주자 문틈이 조금 더 벌어졌다. 하지만 문 아래쪽이 바닥에 걸려 더는 움직이지 않았다."),
        DOOR_CHECK(Cut.STOREHOUSE_PUSH, Speaker.MINU, Expression.TENSE,
                "잠깐만요. 아래쪽에 뭐가 걸린 것 같아요."),
        DOOR_RAIN(Cut.STOREHOUSE_PUSH, Speaker.JAEI, Expression.NEUTRAL,
                "비가 오면 나무가 물을 먹어서 가끔 이래요."),
        DOOR_LIFT(Cut.DOOR_LIFT, Speaker.MINU, Expression.NEUTRAL,
                "그럼 제가 문을 조금 들어 올려 볼게요. 그때 다시 밀어 주세요."),
        DOOR_READY(Cut.DOOR_LIFT, Speaker.JAEI, Expression.TENSE, "네. 준비됐어요."),
        DOOR_OPENS(Cut.DOOR_OPEN,
                "몇 번을 더 시도한 끝에 문이 거친 소리를 내며 열렸다."),
        DOOR_LIGHT(Cut.DOOR_OPEN, "재이가 내려놓았던 등불을 집어 들고 들어서자 어두웠던 창고 안이 환해졌다."),
        DOOR_FIND(Cut.ROPE_HOOK, Speaker.JAEI, Expression.TENSE,
                "저기 있어요! 저 벽에 걸린 거예요."),
        DOOR_LENGTH(Cut.ROPE_HOOK, Speaker.MINU, Expression.NEUTRAL,
                "이 정도 길이면 충분하겠죠?"),
        DOOR_STRENGTH(Cut.ROPE_HOOK, Speaker.JAEI, Expression.NEUTRAL,
                "네. 나룻배를 묶을 때 쓰는 거라 튼튼해요."),
        DOOR_EXTRA(Cut.BLANKET, Speaker.JAEI, Expression.TENSE,
                "잠깐만요. 이것도 가져가요."),
        DOOR_BLANKET(Cut.BLANKET, Speaker.MINU, Expression.NEUTRAL, "담요요?"),
        DOOR_COLD(Cut.BLANKET, Speaker.JAEI, Expression.TENSE,
                "아까부터 계속 비를 맞고 계셨잖아요. 많이 추우실 거예요."),
        DOOR_CARRY(Cut.BLANKET, Speaker.MINU, Expression.TENSE,
                "그러네요. 그것도 제가 들게요."),
        DOOR_PACK(Cut.CARRY_BLANKET,
                "민우는 밧줄을 어깨에 걸치고 담요를 품에 안았다. 재이는 등불을 들고 창고 밖으로 나섰다."),
        DIKE_TO_VILLAGE(Cut.DIKE_VILLAGE, "민우는 재이를 따라 마을로 돌아가는 둑길에 들어섰다."),
        VILLAGE_ARRIVE(Cut.VILLAGE_FIRST_HOUSE,
                "두 사람은 마을 윗길에서 아랫골목 첫집으로 이어지는 돌계단 앞에 멈췄다. 맨 아래 두 칸은 물에 잠겨 있었다. 바로 옆 첫집은 창호 안이 어두웠다."),
        VILLAGE_KNOCK(Cut.VILLAGE_FIRST_HOUSE, "재이가 아랫골목 첫집의 문을 두드렸다."),
        VILLAGE_WARN(Cut.VILLAGE_FIRST_HOUSE, Speaker.JAEI, Expression.TENSE,
                "안에 계세요? 골목에 물이 차고 있어요."),
        VILLAGE_HEAR_MOVEMENT(Cut.VILLAGE_FIRST_HOUSE,
                "잠시 뒤, 문 안쪽에서 마룻바닥을 밟는 소리가 났다."),
        VILLAGE_HOUSE_REPLY(Cut.VILLAGE_FIRST_HOUSE, Speaker.HOUSE_VOICE, Expression.TENSE,
                "물이요? 잠깐만요. 아이 깨워서 데리고 나갈게요."),
        VILLAGE_DIRECT_TO_STAIRS(Cut.VILLAGE_FIRST_HOUSE, Speaker.MINU, Expression.NEUTRAL,
                "문 여시면 왼쪽 돌계단으로 오세요. 제가 계단 위에서 기다릴게요."),
        VILLAGE_JAEI_TO_NEIGHBOR(Cut.VILLAGE_FIRST_HOUSE, Speaker.JAEI, Expression.TENSE,
                "그럼 저는 옆집에도 알리고 올게요."),
        VILLAGE_LIGHT_ON(Cut.VILLAGE_WINDOW_LIGHT,
                "재이가 등불을 들고 옆집으로 향했다. 민우가 돌계단 위로 올라서자, 첫집 창호 너머로 등잔불이 켜졌다."),
        VILLAGE_MOTHER_OPENS_DOOR(Cut.VILLAGE_HOUSE_EVACUATION,
                "첫집 문이 열리고, 잠이 덜 깬 아이를 안은 주민이 문턱에 섰다. 민우는 왼쪽 돌계단 위에서 몸을 돌려 손을 내밀었다. 옆집 쪽에서는 재이가 문을 두드리는 소리가 들렸다."),
        VILLAGE_OFFER_HAND(Cut.VILLAGE_HOUSE_EVACUATION, Speaker.MINU, Expression.NEUTRAL,
                "여기예요. 제 손 잡으세요."),
        VILLAGE_REACH_HIGH_GROUND(Cut.VILLAGE_CLIMB,
                "민우가 주민의 손을 잡아 물이 찬 계단 두 칸을 오르도록 도왔다. 주민은 아이를 등에 업고 민우를 따라 나머지 계단을 올랐다."),
        VILLAGE_ASK_ABOUT_FERRYMAN(Cut.VILLAGE_MOTHER, Speaker.VILLAGER_MOTHER, Expression.TENSE,
                "고마워요. 혹시 수문 쪽에서 나루지기 못 보셨어요?"),
        VILLAGE_REPEAT_FERRYMAN(Cut.VILLAGE_MOTHER, Speaker.MINU, Expression.NEUTRAL,
                "나루지기요?"),
        VILLAGE_FERRYMAN_FAMILY(Cut.VILLAGE_MOTHER, Speaker.VILLAGER_MOTHER, Expression.TENSE,
                "아이 아버지예요. 물이 불기 시작할 때 나루를 살피러 나갔는데, 아직 안 돌아왔어요."),
        VILLAGE_JAEI_RETURNS(Cut.VILLAGE_FAMILY_JAEI,
                "민우가 두 사람을 처마 밑으로 안내했다. 주민이 아이를 다시 품에 안을 때쯤 옆집에 갔던 재이가 돌아왔다."),
        VILLAGE_JAEI_ASKS(Cut.VILLAGE_ASK, Speaker.JAEI, Expression.TENSE,
                "옆집 분들도 윗길로 올라오라고 전했어요. 그런데 무슨 일 있어요?"),
        VILLAGE_MINU_EXPLAINS(Cut.VILLAGE_ASK, Speaker.MINU, Expression.NEUTRAL,
                "아이 아버지가 나루지기래요. 수문 쪽으로 가셨는데 아직 안 돌아오셨대요."),
        VILLAGE_MOTHER_RECALLS_LEDGE(Cut.VILLAGE_ASK, Speaker.VILLAGER_MOTHER, Expression.TENSE,
                "물이 불면 수문 옆 돌턱에 올라가서 물 높이를 살피곤 했어요. 혹시 아직 거기 있을지 걱정이에요."),
        VILLAGE_JAEI_POINTS_TO_BRIDGE(Cut.VILLAGE_ASK, Speaker.JAEI, Expression.NEUTRAL,
                "아까 대장님이 올라가신 다리에서 그 돌턱이 보여요."),
        VILLAGE_MINU_HEADS_TO_BRIDGE(Cut.VILLAGE_ASK, Speaker.MINU, Expression.NEUTRAL,
                "그럼 제가 다리로 가 볼게요. 두 분은 여기서 기다리세요."),
        VILLAGE_JAEI_OFFERS_LANTERN(Cut.VILLAGE_ASK, Speaker.JAEI, Expression.NEUTRAL,
                "등불 가져가세요. 둑길이 어두워요."),
        VILLAGE_LANTERN_DEPARTURE(Cut.VILLAGE_HANDOFF,
                "민우는 재이에게서 등불을 받아 들고, 검이 어깨에서 미끄러지지 않게 끈을 고쳐 맸다."),
        VILLAGE_BRIDGE_ARRIVAL(Cut.BRIDGE_MINU_ARRIVES, "둑길을 지나 다리로 들어서자 난간에 기대어 아래를 살피던 형서가 돌아봤다."),
        VILLAGE_MINU_REPORTS_TO_CAPTAIN(Cut.BRIDGE_MINU_ARRIVES, Speaker.MINU, Expression.TENSE,
                "대장님, 아랫골목에서 나루지기님 가족을 만났어요. 수문 쪽으로 나가셨는데 아직 안 돌아오셨대요."),
        VILLAGE_CAPTAIN_HEARD_CALL(Cut.BRIDGE_MINU_ARRIVES, Speaker.HYEONGSEO, Expression.TENSE,
                "그래? 조금 전에 다리 아래에서 누가 부르는 소리가 들렸었어. 빗소리 때문에 어느 쪽인지 확인할 수가 없었는데...."),
        VILLAGE_MINU_POINTS_TO_LEDGE(Cut.BRIDGE_MINU_ARRIVES, Speaker.MINU, Expression.NEUTRAL,
                "물이 불면 수문 옆 돌턱에서 물 높이를 살피셨대요. 그쪽을 비춰 볼게요."),
        VILLAGE_LANTERN_REVEALS_FERRYMAN(Cut.BRIDGE_SIGNAL,
                "민우가 재이의 등불을 난간 너머로 내밀었다. 불빛이 돌벽을 따라 내려가자, 돌턱에 등을 붙이고 앉아 있던 남자가 한 손을 들어 올렸다."),
        VILLAGE_MINU_SPOTS_FERRYMAN(Cut.BRIDGE_SIGNAL, Speaker.MINU, Expression.SURPRISED,
                "대장님, 저기요. 돌벽 아래에 사람이 있어요!"),
        VILLAGE_CAPTAIN_ASKS_FOR_LIGHT(Cut.BRIDGE_SECOND_LIGHT, Speaker.HYEONGSEO, Expression.TENSE,
                "보인다. 민우야, 불빛 그대로 잡고 있어. 저분이 우리를 볼 수 있게."),
        VILLAGE_KEEP_LIGHT_LOW(Cut.BRIDGE_SECOND_LIGHT,
                "형서가 난간 앞으로 바짝 다가섰다. 민우는 남자가 올려다보는 쪽으로 등불을 조금 더 낮췄다."),
        VILLAGE_CALL_TO_FERRYMAN(Cut.BRIDGE_SECOND_LIGHT, Speaker.HYEONGSEO, Expression.TENSE,
                "아래 계신 분, 나루지기님이세요? 일어나실 수 있겠어요?"),
        VILLAGE_FERRYMAN_ANSWERS(Cut.BRIDGE_FERRYMAN, Speaker.KNOWN_FERRYMAN, Expression.TENSE,
                "네, 제가 나루지기예요. 돌에 걸려 넘어졌는데 발을 딛기가 힘들어요."),
        VILLAGE_FAMILY_SAFE(Cut.BRIDGE_SECOND_LIGHT, Speaker.MINU, Expression.NEUTRAL,
                "아까 가족분들 만났어요. 두 분 다 무사해요. 마을 윗길에서 기다리고 계세요."),
        VILLAGE_FERRYMAN_RELAXES(Cut.BRIDGE_FERRYMAN,
                "나루지기는 그제야 돌벽을 짚고 있던 손에서 힘을 뺐다."),
        VILLAGE_FERRYMAN_RELIEVED(Cut.BRIDGE_FERRYMAN, Speaker.KNOWN_FERRYMAN, Expression.NEUTRAL,
                "아, 윗길로 올라갔군요. 다행이네요."),
        VILLAGE_SWORD_TRANSFER(Cut.BRIDGE_SWORD_TRANSFER,
                "민우가 등불을 난간에 올려놓고 검을 칼집째 형서에게 건넸다. 형서는 검을 허리에 매고 물에 잠긴 돌계단을 내려다봤다."),
        VILLAGE_NEED_ROPE(Cut.BRIDGE_BOTH_LIGHTS, Speaker.HYEONGSEO, Expression.TENSE,
                "저 계단으로는 못 내려가겠어. 밧줄이 필요해. 민우야, 등불을 다시 들어 줄래?"),
        VILLAGE_LOOK_DOWN(Cut.BRIDGE_SHOUT,
                "민우가 난간에 올려 둔 등불을 다시 들어 돌턱을 비췄다. 형서가 나루지기를 불렀다."),
        VILLAGE_WHERE_ROPE(Cut.BRIDGE_SHOUT, Speaker.HYEONGSEO, Expression.TENSE,
                "나루지기님! 이 근처에 밧줄을 구할 만한 곳이 있을까요?"),
        VILLAGE_STOREHOUSE(Cut.BRIDGE_FERRYMAN, Speaker.KNOWN_FERRYMAN, Expression.TENSE,
                "마을 윗길 끝에 제 창고가 있어요. 거기에 나룻배를 묶는 밧줄이 있을 겁니다."),
        VILLAGE_OFFER_TRIP(Cut.BRIDGE_BOTH_LIGHTS, Speaker.MINU, Expression.NEUTRAL,
                "재이 씨가 윗길에서 기다리고 있어요. 제가 가서 같이 가져올게요."),
        VILLAGE_SHARE_LIGHTS(Cut.BRIDGE_BOTH_LIGHTS, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "그래. 등불은 하나 가져가렴. 남은 건 내가 비추고 있을게."),
        VILLAGE_RUN_BACK(Cut.TWO_LANTERNS,
                "민우는 재이의 등불을 들고 왔던 둑길을 따라 마을로 달려갔다."),
        VILLAGE_REJOIN(Cut.RETURN_TO_FAMILY,
                "마을 윗길에는 재이와 아이를 안은 주민이 여전히 처마 밑에서 기다리고 있었다."),
        VILLAGE_ASK_NEWS(Cut.RETURN_TO_FAMILY, Speaker.VILLAGER_MOTHER, Expression.TENSE,
                "어떻게 됐어요? 아이 아버지는 찾으셨어요?"),
        VILLAGE_CONFIRM(Cut.RETURN_TO_FAMILY, Speaker.MINU, Expression.NEUTRAL,
                "네. 말씀하신 돌턱에 계셨어요."),
        VILLAGE_RELIEF(Cut.RETURN_TO_FAMILY, Speaker.VILLAGER_MOTHER, Expression.HAPPY,
                "아, 다행이다. 거기 있었구나."),
        VILLAGE_FOOT_INJURY(Cut.RETURN_TO_FAMILY, Speaker.MINU, Expression.TENSE,
                "그런데 발을 다치셔서 걸을 수가 없으세요. 밧줄로 끌어올려야 할 것 같아요."),
        VILLAGE_JOIN(Cut.RETURN_TO_FAMILY, Speaker.JAEI, Expression.TENSE,
                "밧줄이요? 나루 창고에 있어요. 제가 같이 갈게요."),
        VILLAGE_CALL_BACK(Cut.DOOR_ADVICE,
                "재이가 민우에게서 등불을 받아 들었다. 두 사람이 창고 쪽으로 돌아서자 주민이 다급하게 불렀다."),
        VILLAGE_STOP(Cut.DOOR_ADVICE, Speaker.VILLAGER_MOTHER, Expression.NEUTRAL,
                "잠깐만요. 창고에 가는 거죠?"),
        VILLAGE_WHY(Cut.DOOR_ADVICE, Speaker.MINU, Expression.NEUTRAL, "네. 왜 그러세요?"),
        VILLAGE_HINT(Cut.DOOR_ADVICE, Speaker.VILLAGER_MOTHER, Expression.NEUTRAL,
                "거기 문이 오래돼서 비가 오면 잘 안 열려요. 오른쪽 문을 살짝 들어 올리면서 밀어 보세요."),
        VILLAGE_UNDERSTAND(Cut.DOOR_ADVICE, Speaker.JAEI, Expression.SURPRISED,
                "아, 그래서 지난번에도 문이 안 열렸구나."),
        VILLAGE_PLEA(Cut.DOOR_ADVICE, Speaker.VILLAGER_MOTHER, Expression.TENSE,
                "부탁할게요. 그이를 꼭 데려와 주세요."),
        VILLAGE_PROMISE(Cut.DOOR_ADVICE, Speaker.MINU, Expression.NEUTRAL,
                "네. 걱정하지 마세요."),
        VILLAGE_LIFT(Cut.DOOR_LIFT,
                "창고에 도착하자 재이가 등불을 내려놓았다. 민우는 주민이 알려 준 대로 오른쪽 문을 살짝 들어 올렸다."),
        VILLAGE_OPEN(Cut.DOOR_OPEN,
                "재이가 밀자 문짝이 바닥을 스치며 열렸다. 재이는 등불을 다시 집어 들고 민우와 함께 안으로 들어갔다."),
        VILLAGE_SUCCESS(Cut.DOOR_OPEN, Speaker.JAEI, Expression.TENSE, "열렸어요!"),
        VILLAGE_FIND_ROPE(Cut.ROPE_HOOK, Speaker.MINU, Expression.NEUTRAL,
                "미리 알려 주셔서 다행이네요. 밧줄은 어디 있어요?"),
        VILLAGE_POINT_ROPE(Cut.ROPE_HOOK, Speaker.JAEI, Expression.TENSE,
                "이쪽이에요. 창문 바로 옆에 걸려 있어요."),
        VILLAGE_PACK(Cut.BLANKET,
                "민우가 밧줄을 어깨에 걸치자 재이가 등불을 든 채 선반 위의 담요를 가리켰다."),
        VILLAGE_OFFER_BLANKET(Cut.BLANKET, Speaker.JAEI, Expression.TENSE,
                "이것도 가져가요. 비를 오래 맞으셔서 추우실 거예요."),
        VILLAGE_TAKE_BLANKET(Cut.CARRY_BLANKET, Speaker.MINU, Expression.TENSE,
                "좋아요. 담요도 제가 들게요. 다시 길 좀 비춰 주세요."),

        RESCUE_RETURN(Cut.BRIDGE_BLANKET,
                "민우는 밧줄을 어깨에 메고 재이와 함께 다리로 돌아왔다. 다리 한가운데서 형서가 두 사람을 맞았다."),
        RESCUE_CALL(Cut.BRIDGE_BLANKET, Speaker.MINU, Expression.TENSE,
                "대장님! 밧줄 가져왔어요!"),
        RESCUE_WELCOME(Cut.BRIDGE_BLANKET, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "잘했어. 이쪽으로 가져와 줘."),
        RESCUE_ASK(Cut.BRIDGE_BLANKET, Speaker.JAEI, Expression.TENSE,
                "나루지기님은요?"),
        RESCUE_RISE(Cut.BRIDGE_FERRYMAN, Speaker.HYEONGSEO, Expression.TENSE,
                "아직 저기 계셔. 그런데 아까보다 물이 많이 불었어."),
        RESCUE_TURN(Cut.CALL_BLANKET, "민우는 밧줄을 내려놓고 난간 아래를 향해 목소리를 높였다."),
        RESCUE_NEWS(Cut.CALL_BLANKET, Speaker.MINU, Expression.NEUTRAL,
                "나루지기님! 아까 마을에서 가족분들을 만났어요!"),
        RESCUE_WORRY(Cut.BRIDGE_FERRYMAN, Speaker.KNOWN_FERRYMAN, Expression.SURPRISED,
                "우리 식구들을요? 집에 물이 들어찼을 텐데…."),
        RESCUE_SAFE(Cut.CALL_BLANKET, Speaker.MINU, Expression.NEUTRAL,
                "두 분 다 무사하세요. 윗길에서 기다리고 계세요!"),
        RESCUE_THANKS(Cut.FERRYMAN_RELIEF, Speaker.KNOWN_FERRYMAN, Expression.HAPPY,
                "아이고, 다행이다. 정말 고맙습니다."),
        RESCUE_LOWER(Cut.LOWER_ROPE,
                "재이가 등불로 물가를 비췄다. 민우가 남은 밧줄을 잡고 형서가 한쪽 끝을 내리자 나루지기가 한 손을 뻗었다."),
        RESCUE_DRIFT(Cut.ROPE_DRIFT,
                "하지만 밧줄 끝이 물살에 휩쓸려 돌턱에서 자꾸 멀어졌다."),
        RESCUE_REACH(Cut.ROPE_DRIFT, Speaker.KNOWN_FERRYMAN, Expression.TENSE,
                "조금만 이쪽으로… 아이고, 손이 안 닿네요."),
        RESCUE_WARNING(Cut.ROPE_DRIFT, Speaker.HYEONGSEO, Expression.TENSE,
                "발 다치셨으니까 무리해서 움직이지 마세요!"),
        RESCUE_CURRENT(Cut.ROPE_DRIFT, Speaker.JAEI, Expression.TENSE,
                "이대로는 계속 물살에 밀릴 것 같아요."),
        RESCUE_QUESTION(Cut.ROPE_DRIFT, Speaker.MINU, Expression.TENSE,
                "밧줄을 저분 손에 닿게 할 방법이 없을까요?"),

        PULL_SUGGEST(Cut.ROPE_DRIFT, Speaker.HYEONGSEO, Expression.TENSE,
                "물살이 너무 세서 그런가 봐. 일단 밧줄을 조금만 당겨 보자."),
        PULL_CLEAR(Cut.ROPE_LIFT,
                "두 사람이 밧줄을 당기자 물에 잠겨 있던 밧줄 끝이 수면 위로 올라왔다. 나루지기가 뻗었던 팔을 거두고 돌벽에 등을 기댔다."),
        PULL_NEAR(Cut.ROPE_LIFT, Speaker.KNOWN_FERRYMAN, Expression.TENSE,
                "아이고, 조금만 더 뻗으면 닿을 것 같은데…."),
        PULL_WAIT(Cut.ROPE_PULL, Speaker.HYEONGSEO, Expression.TENSE,
                "무리하지 마세요! 저희가 다른 방법을 찾아볼게요."),
        PLAN_THROW(Cut.ROPE_PULL, Speaker.MINU, Expression.NEUTRAL,
                "그냥 저분이 앉아 계신 돌턱 위로 밧줄을 던져 보면 어떨까요?"),
        PLAN_DISTANCE(Cut.ROPE_PULL, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "거리가 조금 있긴 한데, 해 볼 만하겠어."),
        PLAN_LOOK(Cut.ROPE_PULL, Speaker.JAEI, Expression.NEUTRAL,
                "대장님, 저기 좀 보세요."),
        PLAN_BRANCH(Cut.ROPE_LIFT,
                "재이가 가리킨 곳에서 작은 나뭇가지 하나가 물살을 타고 내려오더니 나루지기가 앉아 있는 돌턱 바로 옆을 지나갔다."),
        PLAN_CURRENT(Cut.ROPE_PULL, Speaker.JAEI, Expression.NEUTRAL,
                "조금 더 위쪽에서 밧줄을 내리면 물살을 타고 저분 쪽으로 흘러가지 않을까요?"),
        PLAN_AGREE(Cut.ROPE_PULL, Speaker.MINU, Expression.NEUTRAL,
                "그러네요. 저기서 내리면 될 것 같은데…."),
        TREE_SPOT(Cut.ROPE_PULL, Speaker.JAEI, Expression.SURPRISED,
                "어? 저기 뭐가 떠내려오는데요?"),
        TREE_APPROACH(Cut.TREE_NEAR,
                "빗속에서 커다란 나무 한 그루가 모습을 드러냈다. 뿌리째 뽑힌 나무는 나루지기가 앉아 있는 돌턱을 향해 떠내려오고 있었다."),
        TREE_ALARM(Cut.TREE_NEAR, Speaker.HYEONGSEO, Expression.SURPRISED,
                "저 나무, 저분이 계신 쪽으로 가고 있잖아!"),
        TREE_TRAPPED(Cut.TREE_NEAR, Speaker.MINU, Expression.TENSE,
                "발을 다치셔서 피하지도 못하실 텐데…."),
        TREE_HURRY(Cut.TREE_NEAR, Speaker.JAEI, Expression.TENSE,
                "빨리 끌어올려야 해요!"),
        RESCUE_CHOICE(Cut.TREE_NEAR, Speaker.HYEONGSEO, Expression.TENSE,
                "민우야, 서둘러야겠어. 어떻게 할까?"),

        THROW_READY(Cut.ROPE_PULL, Speaker.MINU, Expression.TENSE,
                "여기서 던져 볼게요. 재이 씨, 저분이 계신 곳을 조금만 더 비춰 주세요."),
        THROW_LIGHT(Cut.ROPE_PULL, Speaker.JAEI, Expression.TENSE,
                "네!"),
        HURT_WINCE(Cut.LAMP_SWITCH,
                "등불을 더 높이 들려고 다른 손까지 보태던 재이가 얼굴을 찡그렸다. 손바닥의 상처가 다시 벌어졌다."),
        HURT_PAIN(Cut.LAMP_SWITCH, Speaker.JAEI, Expression.SAD,
                "아…."),
        HURT_NOTICE(Cut.LAMP_SWITCH, Speaker.HYEONGSEO, Expression.SURPRISED,
                "재이야, 손 다쳤어?"),
        HURT_ANSWER(Cut.LAMP_SWITCH, Speaker.JAEI, Expression.TENSE,
                "조금 긁혔어요. 괜찮아요."),
        HURT_HANDOFF(Cut.LAMP_SWITCH, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "이리 줘. 등불은 내가 들게."),
        LIGHT_RAISE(Cut.LAMP_RAISED,
                "재이가 등불을 높이 들어 올렸다. 어둠에 가려져 있던 돌턱과 나루지기의 모습이 선명하게 드러났다."),
        LIGHT_CHECK(Cut.LAMP_RAISED, Speaker.JAEI, Expression.NEUTRAL,
                "여기서 잘 보여요?"),
        LIGHT_CONFIRM(Cut.LAMP_RAISED, Speaker.MINU, Expression.NEUTRAL,
                "네. 그대로 있어 주세요."),
        THROW_CALL(Cut.LAMP_RAISED, Speaker.MINU, Expression.TENSE,
                "나루지기님! 밧줄 던질게요!"),
        THROW_REPLY(Cut.ROPE_LIFT, Speaker.KNOWN_FERRYMAN, Expression.TENSE,
                "예! 던지세요!"),
        THROW_ARC(Cut.MINU_THROW,
                "민우가 던진 밧줄이 나루지기가 앉은 돌턱을 향해 날아갔다."),
        THROW_GRAB(Cut.CATCH_THROW,
                "나루지기는 무릎 위에 떨어진 밧줄이 물살에 휩쓸리기 전에 서둘러 붙잡았다."),
        THROW_CAUGHT(Cut.CATCH_THROW, Speaker.KNOWN_FERRYMAN, Expression.TENSE,
                "잡았어요!"),
        THROW_REPORT(Cut.CATCH_THROW, Speaker.MINU, Expression.TENSE,
                "대장님! 잡으셨어요!"),
        THROW_LIGHT_BACK(Cut.HAUL, "재이가 다치지 않은 손으로 등불을 받아 난간 기둥에 올려놨다. 형서는 두 손으로 밧줄을 잡았다."),
        THROW_HELP(Cut.HAUL, Speaker.HYEONGSEO, Expression.TENSE,
                "좋아. 민우야, 이쪽으로 와서 같이 당겨 줘!"),

        UPSTREAM_PLAN(Cut.ROPE_PULL, Speaker.MINU, Expression.TENSE,
                "재이 씨 말대로 위쪽에서 내려 볼게요!"),
        UPSTREAM_WATCH(Cut.ROPE_PULL, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "그래. 재이야, 거기서 밧줄이 어디로 가는지 봐 줘."),
        UPSTREAM_REPLY(Cut.UPSTREAM, Speaker.JAEI, Expression.TENSE,
                "네! 제가 알려드릴게요."),
        UPSTREAM_MOVE(Cut.UPSTREAM,
                "민우와 형서는 밧줄을 들고 다리 위쪽으로 이동했다. 민우가 아래를 내려다보자 수문 건너편에 있는 관리소 지붕이 보였다."),
        UPSTREAM_SHADOW(Cut.GATE_LIT,
                "그때 수문 관리소 창문에서 희미한 불빛이 비쳤다. 창문 앞을 검은 그림자가 지나가더니 불빛이 이내 사라졌다."),
        UPSTREAM_REACT(Cut.GATE_DARK, Speaker.MINU, Expression.SURPRISED,
                "저기에도 사람이 있나?"),
        UPSTREAM_HURRY(Cut.UPSTREAM, Speaker.JAEI, Expression.TENSE,
                "민우 씨! 나무가 가까이 오고 있어요!"),
        UPSTREAM_START(Cut.UPSTREAM_DROP, Speaker.MINU, Expression.SURPRISED,
                "아, 네!"),
        UPSTREAM_FLOAT(Cut.UPSTREAM_DROP,
                "밧줄 끝이 강물에 닿자 빠르게 아래쪽으로 흘러갔다."),
        UPSTREAM_MORE(Cut.UPSTREAM_DROP, Speaker.JAEI, Expression.TENSE,
                "조금만 더요! 조금만 더 내려 주세요!"),
        UPSTREAM_ASK(Cut.UPSTREAM_DROP, Speaker.HYEONGSEO, Expression.TENSE,
                "이 정도면 되겠니?"),
        UPSTREAM_SIGNAL(Cut.UPSTREAM_DROP, Speaker.JAEI, Expression.TENSE,
                "네! 나루지기님, 옆에 밧줄이요!"),
        UPSTREAM_REACH(Cut.CATCH_CURRENT, Speaker.KNOWN_FERRYMAN, Expression.SURPRISED,
                "어이쿠!"),
        UPSTREAM_GRAB(Cut.CATCH_CURRENT,
                "나루지기가 돌턱 옆을 스쳐 지나가던 밧줄을 가까스로 붙잡았다."),
        UPSTREAM_CAUGHT(Cut.CATCH_CURRENT, Speaker.KNOWN_FERRYMAN, Expression.TENSE,
                "잡았습니다! 이제 됐어요!"),

        LATE_CALL(Cut.CAPTAIN_THROW, Speaker.HYEONGSEO, Expression.TENSE,
                "시간이 없어! 내가 던질게!"),
        LATE_THROW(Cut.CAPTAIN_THROW,
                "형서가 민우에게서 밧줄을 받아 다급히 돌턱 쪽으로 던졌다."),
        LATE_SHOUT(Cut.CAPTAIN_THROW, Speaker.JAEI, Expression.SURPRISED,
                "대장님!"),
        LATE_HIT(Cut.TREE_HIT,
                "나루지기가 밧줄을 붙잡는 순간, 떠내려온 나무가 돌턱에 부딪혔다. 몸이 옆으로 쏠리면서 다친 발이 돌벽에 세게 부딪혔다."),
        LATE_PAIN(Cut.TREE_HIT, Speaker.KNOWN_FERRYMAN, Expression.SAD,
                "으윽…!"),
        LATE_CHECK(Cut.TREE_HIT, Speaker.HYEONGSEO, Expression.TENSE,
                "괜찮으세요?"),
        LATE_ANSWER(Cut.TREE_HIT, Speaker.KNOWN_FERRYMAN, Expression.TENSE,
                "다친 발을 또 부딪쳤네요. 아이고…."),

        HAUL_TOGETHER(Cut.HAUL,
                "민우와 형서는 나란히 서서 밧줄을 당겼다. 잠시 후 난간 아래에서 나루지기의 다급한 목소리가 들렸다."),
        HAUL_HAND(Cut.HAUL, Speaker.JAEI, Expression.TENSE,
                "조금만 더 당겨 주세요! 이제 거의 올라오셨어요!"),
        HAUL_HELP(Cut.HAUL, Speaker.HYEONGSEO, Expression.TENSE,
                "민우야, 이쪽 좀 잡아 줘!"),
        HAUL_TEST(Cut.HAUL, "밧줄을 당기세요"),
        HAUL_GRIP(Cut.HAUL,
                "민우가 젖은 밧줄을 힘껏 당기자 팽팽했던 밧줄에 걸린 무게가 조금 가벼워졌다."),
        HAUL_ASSIST(Cut.HAUL,
                "젖은 밧줄이 민우의 손에서 쭉 미끄러졌다. 형서가 몸을 뒤로 젖혀 버텼다."),
        HAUL_SLIP(Cut.HAUL, Speaker.MINU, Expression.SURPRISED,
                "대장님! 줄이 자꾸 미끄러져요!"),
        HAUL_COUNT(Cut.HAUL, Speaker.HYEONGSEO, Expression.TENSE,
                "내가 잡고 있어. 다시 잡고, 셋에 같이 당기자!"),
        HAUL_READY(Cut.HAUL, Speaker.MINU, Expression.TENSE,
                "잡았어요. 하나, 둘… 셋!"),
        HAUL_LIFT(Cut.OVER_RAIL,
                "두 사람은 마지막으로 힘을 모아 나루지기를 다리 위로 끌어올렸다."),
        HAUL_REST(Cut.SAFE_DECK,
                "나루지기는 젖은 나무 바닥에 주저앉아 가쁜 숨을 몰아쉬었다."),
        HAUL_THANKS(Cut.SAFE_DECK, Speaker.KNOWN_FERRYMAN, Expression.NEUTRAL,
                "허억… 정말 고맙습니다. 조금만 늦었으면 큰일 날 뻔했어요."),
        HAUL_RELIEF(Cut.SAFE_DECK, Speaker.MINU, Expression.HAPPY,
                "다행이에요. 정말 다행이에요."),

        BLANKET_OFFER(Cut.WRAP_BLANKET, Speaker.JAEI, Expression.NEUTRAL,
                "많이 추우시죠? 이거 덮으세요."),
        BLANKET_NOTICE(Cut.WRAP_BLANKET, Speaker.KNOWN_FERRYMAN, Expression.SURPRISED,
                "이거 우리 창고에 있던 담요 아니냐?"),
        BLANKET_EXPLAIN(Cut.WRAP_BLANKET, Speaker.JAEI, Expression.NEUTRAL,
                "네. 밧줄 가지러 갔다가 같이 가져왔어요."),
        BLANKET_THANKS(Cut.WRAP_BLANKET, Speaker.KNOWN_FERRYMAN, Expression.HAPPY,
                "잘했다. 고맙구나, 재이야."),
        CLOAK_COLD(Cut.SAFE_DECK, Speaker.JAEI, Expression.TENSE,
                "많이 추우신가 봐요. 계속 떨고 계세요."),
        CLOAK_OFFER(Cut.WRAP_CLOAK, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "잠깐만요. 이거라도 걸치세요."),
        CLOAK_WORRY(Cut.WRAP_CLOAK, Speaker.KNOWN_FERRYMAN, Expression.NEUTRAL,
                "아이고, 그러면 대장님이 추우실 텐데…."),
        CLOAK_ANSWER(Cut.WRAP_CLOAK, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "전 괜찮아요. 일단 몸부터 녹이세요."),

        GATE_ASK(Cut.WRAP_BLANKET, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "그런데 이런 날씨에 어쩌다 거기까지 내려가신 거예요?"),
        GATE_REASON(Cut.WRAP_BLANKET, Speaker.KNOWN_FERRYMAN, Expression.NEUTRAL,
                "처음에는 물이 얼마나 불었나 확인하러 갔어요. 그런데 이상한 게 하나 있어서요."),
        GATE_WHAT(Cut.WRAP_BLANKET, Speaker.MINU, Expression.NEUTRAL,
                "이상한 거요?"),
        GATE_CLOSED(Cut.WRAP_BLANKET, Speaker.KNOWN_FERRYMAN, Expression.TENSE,
                "수문이 닫혀 있었어요."),
        GATE_SURPRISE(Cut.WRAP_BLANKET, Speaker.JAEI, Expression.SURPRISED,
                "수문이요? 그럴 리가 없는데요?"),
        GATE_QUESTION(Cut.WRAP_BLANKET, Speaker.HYEONGSEO, Expression.TENSE,
                "재이야, 무슨 말이니?"),
        GATE_OPENED(Cut.WRAP_BLANKET, Speaker.JAEI, Expression.TENSE,
                "어젯밤에 비가 많이 오기 시작해서 수문을 열어 뒀거든요. 저도 옆에서 같이 도왔어요."),
        GATE_PUZZLE(Cut.WRAP_BLANKET, Speaker.KNOWN_FERRYMAN, Expression.NEUTRAL,
                "나도 알고 있지. 그래서 이상하다는 거야."),
        GATE_POINT(Cut.POINT_BLANKET,
                "나루지기는 건너편에 있는 수문 관리소를 가리켰다."),
        GATE_FALL(Cut.POINT_BLANKET, Speaker.KNOWN_FERRYMAN, Expression.TENSE,
                "누가 다시 닫은 건지 알아보려고 저쪽으로 가다가 넘어졌어요."),
        GATE_SUSPECT(Cut.POINT_BLANKET, Speaker.HYEONGSEO, Expression.SURPRISED,
                "잠깐만요. 누군가 일부러 수문을 닫았다는 말씀이세요?"),
        GATE_HESITATE(Cut.POINT_BLANKET, Speaker.KNOWN_FERRYMAN, Expression.TENSE,
                "그건 저도 모르겠습니다. 그런데…."),
        GATE_END(Cut.GATE_DARK, Speaker.KNOWN_FERRYMAN, Expression.TENSE,
                "분명히 저 안에 누군가 있었습니다."),

        OFFICE_FACE(Cut.POINT_BLANKET, Speaker.HYEONGSEO, Expression.TENSE,
                "혹시 누구였는지 보셨어요?"),
        OFFICE_RAIN(Cut.POINT_BLANKET, Speaker.KNOWN_FERRYMAN, Expression.NEUTRAL,
                "그게… 멀리서 본 데다 비까지 내려서 얼굴은 못 봤습니다."),
        OFFICE_LATE(Cut.POINT_BLANKET, Speaker.JAEI, Expression.SURPRISED,
                "이 시간에요? 이상하다…."),
        OFFICE_EMPTY(Cut.POINT_BLANKET, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "왜? 원래 저기엔 아무도 없어?"),
        OFFICE_EXPLAIN(Cut.GATE_DARK, Speaker.JAEI, Expression.NEUTRAL,
                "네. 저긴 수문 관리소예요. 수문을 열거나 닫을 때만 들어가는 곳이에요. 어젯밤에도 일을 마치고 다 같이 나왔는데…."),

        MEMORY_RECALL(Cut.POINT_BLANKET, Speaker.MINU, Expression.SURPRISED,
                "잠깐만요. 저도 봤어요!"),
        MEMORY_ASK(Cut.POINT_BLANKET, Speaker.HYEONGSEO, Expression.SURPRISED,
                "너도?"),
        MEMORY_LIGHT(Cut.GATE_LIT, Speaker.MINU, Expression.NEUTRAL,
                "아까 밧줄을 내리려고 다리 위쪽으로 갔을 때요. 관리소에 불이 켜져 있었어요."),
        MEMORY_SHADOW(Cut.GATE_LIT, Speaker.MINU, Expression.TENSE,
                "창문 앞으로 누군가 지나가더니 바로 불이 꺼졌어요."),
        MEMORY_STILL(Cut.GATE_DARK, Speaker.HYEONGSEO, Expression.TENSE,
                "그럼 아직 저 안에 있을 수도 있겠네."),
        MEMORY_STAIRS(Cut.FLOODED_STAIR_BEND, Speaker.MINU, Expression.TENSE,
                "그러고 보니 초소에서 내려왔을 때도 저쪽에서 불빛을 봤는데…."),
        MEMORY_SINCE(Cut.POINT_BLANKET, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "그때부터 누군가 저기에 있었던 걸까?"),

        OFFICE_UNLIT(Cut.GATE_DARK, Speaker.MINU, Expression.NEUTRAL,
                "지금은 불도 꺼져 있는데요?"),
        OFFICE_WITNESS(Cut.GATE_DARK, Speaker.KNOWN_FERRYMAN, Expression.NEUTRAL,
                "제가 봤을 때만 해도 안에 불이 켜져 있었어요."),
        OFFICE_CHECK(Cut.POINT_BLANKET, Speaker.HYEONGSEO, Expression.TENSE,
                "한번 확인해 봐야겠어."),

        RIVER_RISE(Cut.SUBMERGED,
                "재이가 등불을 난간 아래로 비췄다. 조금 전까지 나루지기가 앉아 있던 돌턱이 물속으로 사라져 있었다."),
        RIVER_ALERT(Cut.SUBMERGED, Speaker.JAEI, Expression.SURPRISED,
                "대장님! 벌써 여기까지 물이 찼어요!"),
        RIVER_FAST(Cut.SUBMERGED, Speaker.HYEONGSEO, Expression.TENSE,
                "이렇게 빨리…?"),
        RIVER_CAUSE(Cut.POINT_BLANKET, Speaker.MINU, Expression.TENSE,
                "수문이 닫혀 있어서 그런 건가요?"),
        RIVER_FLOW(Cut.POINT_BLANKET, Speaker.JAEI, Expression.TENSE,
                "네. 위에서 계속 물이 내려오는데 빠져나갈 곳이 없으니까요."),
        RIVER_VILLAGE(Cut.POINT_BLANKET, Speaker.KNOWN_FERRYMAN, Expression.TENSE,
                "서둘러야 합니다. 이대로면 아랫골목뿐만 아니라 마을 전체가 물에 잠길 거예요."),
        RIVER_ASK(Cut.POINT_BLANKET, Speaker.HYEONGSEO, Expression.TENSE,
                "재이야, 너 수문을 열 수 있니?"),
        RIVER_OPEN(Cut.POINT_BLANKET, Speaker.JAEI, Expression.NEUTRAL,
                "여는 방법은 알아요. 그런데 관리소 안에 들어가야 해요."),

        ESCORT_PLAN(Cut.POINT_BLANKET, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "일단 이분부터 안전한 곳으로 모시자."),
        ESCORT_PROTEST(Cut.POINT_BLANKET, Speaker.KNOWN_FERRYMAN, Expression.NEUTRAL,
                "저는 괜찮으니 수문부터…."),
        ESCORT_RISE(Cut.ESCORT_BLANKET,
                "형서의 어깨를 잡고 일어서던 나루지기가 다친 발을 딛자마자 얼굴을 찡그렸다."),
        ESCORT_HURT(Cut.ESCORT_BLANKET, Speaker.KNOWN_FERRYMAN, Expression.SAD,
                "아이고… 아까 나무가 돌턱에 부딪혔을 때 발을 더 다쳤나 봅니다."),
        ESCORT_LEAN(Cut.ESCORT_BLANKET, Speaker.HYEONGSEO, Expression.TENSE,
                "다친 발은 딛지 마세요. 저희한테 기대세요."),
        ESCORT_LIMP(Cut.ESCORT_BLANKET, Speaker.KNOWN_FERRYMAN, Expression.TENSE,
                "아직 혼자 걷기는 힘들겠네요."),
        ESCORT_HELP(Cut.ESCORT_BLANKET, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "천천히 가셔도 돼요. 제가 부축해 드릴게요."),
        GO_FIRST(Cut.ESCORT_BLANKET, Speaker.MINU, Expression.NEUTRAL,
                "대장님, 그럼 제가 먼저 가 볼게요."),
        GO_WHERE(Cut.ESCORT_BLANKET, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "수문 쪽으로?"),
        GO_REASON(Cut.ESCORT_BLANKET, Speaker.MINU, Expression.NEUTRAL,
                "네. 관리소 안에 사람이 있으면 수문을 열어 달라고 할게요."),
        GO_CAREFUL(Cut.ESCORT_BLANKET, Speaker.HYEONGSEO, Expression.TENSE,
                "그래. 혹시 모르니까 조심하고. 우리도 이분을 윗길까지 모셔다 드리고 바로 갈게."),
        GO_DIRECTIONS(Cut.PASS_LANTERN, Speaker.JAEI, Expression.NEUTRAL,
                "다리를 건너서 오른쪽 길로 가시면 돼요. 이거 가져가세요."),
        GO_LAMP(Cut.PASS_LANTERN,
                "재이가 민우에게 등불 손잡이를 건넸다."),
        GO_AHEAD(Cut.PASS_LANTERN, Speaker.MINU, Expression.NEUTRAL,
                "네. 먼저 가 있을게요."),

        OFFICE_TURN(Cut.OFFICE_FORK,
                "민우는 다리를 건너 오른쪽 돌길로 접어들었다. 강물을 따라 이어진 좁은 길 끝에 수문 관리소가 보였다."),
        OFFICE_SOUND(Cut.OFFICE_FORK,
                "관리소에 가까워질수록 빗소리 사이로 무언가 부딪히는 소리가 들려왔다."),
        OFFICE_KNOCK(Cut.OFFICE_FORK,
                "쿵… 쿵…."),
        OFFICE_LISTEN(Cut.OFFICE_FORK, Speaker.MINU, Expression.TENSE,
                "무슨 소리지?"),
        OFFICE_PAUSE(Cut.OFFICE_DOOR,
                "민우가 걸음을 멈추자 소리도 멎었다."),
        OFFICE_CALL(Cut.OFFICE_DOOR, Speaker.MINU, Expression.NEUTRAL,
                "안에 누구 계세요?"),
        OFFICE_SILENCE(Cut.OFFICE_DOOR,
                "대답이 없었다. 민우가 문을 밀어 봤지만 문은 꼼짝도 하지 않았다."),
        OFFICE_BAR(Cut.BAR_DETAIL,
                "등불을 가까이 가져가자 문 바깥쪽에 굵은 나무 막대가 걸려 있는 것이 보였다."),
        OFFICE_LOCKED(Cut.BAR_DETAIL, Speaker.MINU, Expression.SURPRISED,
                "밖에서 잠가 놓은 거잖아?"),
        OFFICE_BANG(Cut.BAR_DETAIL,
                "쿵! 쿵! 쿵!"),
        OFFICE_INSIDE(Cut.OFFICE_DOOR,
                "이번에는 분명히 문 안쪽에서 나는 소리였다."),
        OFFICE_VOICE(Cut.OFFICE_DOOR, Speaker.OFFICE_VOICE, Expression.TENSE,
                "거기 누구 있어요?"),
        OFFICE_REPLY(Cut.OFFICE_DOOR, Speaker.MINU, Expression.SURPRISED,
                "네! 안에 계세요?"),
        OFFICE_PLEA(Cut.OFFICE_DOOR, Speaker.OFFICE_VOICE, Expression.TENSE,
                "제발 문 좀 열어 주세요! 안에서 나갈 수가 없어요!"),

        OFFICE_STEPS(Cut.LIFT_BAR,
                "민우가 등불을 내려놓고 나무 막대를 들어 올리려는 순간, 관리소 뒤편에서 급한 발소리가 들렸다."),
        OFFICE_FIGURE(Cut.FUGITIVE,
                "고개를 돌리자 검은 옷을 입은 사람이 관리소 모퉁이를 돌아 달아나고 있었다."),
        OFFICE_STOP(Cut.FUGITIVE, Speaker.MINU, Expression.SURPRISED,
                "저기요! 잠깐만요!"),
        OFFICE_HOOD(Cut.FUGITIVE,
                "민우의 목소리를 들은 사람이 잠시 뒤를 돌아봤다. 하지만 깊게 눌러쓴 모자 때문에 얼굴은 보이지 않았다."),
        OFFICE_OUTSIDE(Cut.FUGITIVE, Speaker.OFFICE_VOICE, Expression.TENSE,
                "밖에 누가 있나요?"),
        OFFICE_REPORT(Cut.FUGITIVE, Speaker.MINU, Expression.TENSE,
                "검은 옷을 입은 사람이 관리소 뒤에서 도망가고 있어요!"),
        OFFICE_IDENTIFY(Cut.FUGITIVE, Speaker.OFFICE_VOICE, Expression.TENSE,
                "그 사람이에요! 절 여기 가둔 사람이에요!"),
        OFFICE_STUCK(Cut.LIFT_BAR,
                "민우가 힘을 줘 봤지만 빗물에 젖어 불어난 나무 막대는 쉽게 빠지지 않았다. 그 사이 검은 옷의 사람은 골목 입구까지 달아났다."),
        OFFICE_WATER(Cut.BAR_DETAIL, Speaker.OFFICE_VOICE, Expression.TENSE,
                "여기 바닥까지 물이 들어오고 있어요! 빨리 좀 열어 주세요!"),
        OFFICE_CHOICE(Cut.OFFICE_SPLIT, Speaker.MINU, Expression.TENSE,
                "어떡하지…. 지금 안 따라가면 저 사람을 놓칠 텐데."),

        FREE_TURN(Cut.FREE_PANELS,
                "민우는 달아나는 사람을 잠시 바라보다 다시 문 앞으로 돌아섰다."),
        FREE_PROMISE(Cut.LIFT_BAR, Speaker.MINU, Expression.TENSE,
                "조금만 기다리세요! 지금 열어 드릴게요!"),
        FREE_HEAVE(Cut.LIFT_BAR,
                "민우는 양손으로 나무 막대를 붙잡고 힘껏 들어 올렸다. 몇 번이나 힘을 준 끝에 나무 막대가 빠지면서 바닥으로 떨어졌다."),
        FREE_OPEN(Cut.OFFICE_OPEN,
                "쿵! 문이 열리자 안에서 한 남자가 비틀거리며 걸어 나왔다."),
        FREE_THANKS(Cut.OFFICE_OPEN, Speaker.STRANGER, Expression.NEUTRAL,
                "하아… 살았네요. 정말 감사합니다."),
        FREE_SAFE(Cut.OFFICE_OPEN, Speaker.MINU, Expression.NEUTRAL,
                "괜찮으세요? 다치신 곳은 없으세요?"),
        FREE_ANSWER(Cut.OFFICE_OPEN, Speaker.STRANGER, Expression.NEUTRAL,
                "네. 다행히 다친 곳은 없어요."),
        FREE_ENTER(Cut.KEEPER_STANDS,
                "민우는 문 앞에 내려놨던 등불을 집어 들고 남자를 따라 안으로 들어갔다. 커다란 나무 바퀴 아래로 물이 스며들고 있었다."),
        FREE_JOB(Cut.KEEPER_STANDS, Speaker.MINU, Expression.NEUTRAL,
                "혹시 여기서 일하시는 분이세요?"),
        FREE_INTRO(Cut.KEEPER_STANDS, Speaker.STRANGER, Expression.NEUTRAL,
                "네. 이곳 수문을 관리하는 사람입니다."),
        FREE_GATE(Cut.KEEPER_STANDS, Speaker.MINU, Expression.SURPRISED,
                "그럼 수문이 닫혀 있는 것도 알고 계세요?"),
        FREE_BLAME(Cut.KEEPER_STANDS, Speaker.KEEPER, Expression.TENSE,
                "네. 그 사람 때문에 이렇게 된 겁니다."),
        FREE_WHO(Cut.KEEPER_STANDS, Speaker.MINU, Expression.TENSE,
                "방금 도망간 사람이요?"),
        FREE_WITNESS(Cut.KEEPER_STANDS, Speaker.KEEPER, Expression.NEUTRAL,
                "물이 제대로 빠지고 있는지 확인하러 왔는데, 누군가 수문을 닫고 있더군요."),
        FREE_LOCKED(Cut.KEEPER_STANDS, Speaker.KEEPER, Expression.TENSE,
                "급히 들어와서 말리려고 했는데, 저를 밀치고는 밖에서 문을 잠가 버렸어요."),
        FREE_FACE(Cut.KEEPER_STANDS, Speaker.MINU, Expression.NEUTRAL,
                "그 사람이 누군지는 모르세요?"),
        FREE_OUTFIT(Cut.KEEPER_STANDS, Speaker.KEEPER, Expression.NEUTRAL,
                "얼굴은 못 봤어요. 그런데 옷차림이 좀 이상했어요."),
        FREE_ASK(Cut.KEEPER_STANDS, Speaker.MINU, Expression.NEUTRAL,
                "옷차림이요?"),
        FREE_UNIFORM(Cut.KEEPER_STANDS, Speaker.KEEPER, Expression.TENSE,
                "검은 외투 안에 경비대 옷을 입고 있었어요."),
        FREE_SHOCK(Cut.KEEPER_STANDS, Speaker.MINU, Expression.SURPRISED,
                "경비대요…?"),
        FREE_URGENT(Cut.KEEPER_STANDS, Speaker.MINU, Expression.TENSE,
                "일단 수문부터 열어야 해요. 마을에 물이 차오르고 있어요."),
        FREE_WHEEL(Cut.KEEPER_STANDS, Speaker.KEEPER, Expression.NEUTRAL,
                "맞아요. 지금 바로…."),
        FREE_STOP(Cut.WHEEL_STANDING,
                "수문 관리인이 바퀴를 돌리려다 갑자기 손을 멈췄다."),
        FREE_SURPRISE(Cut.WHEEL_STANDING, Speaker.KEEPER, Expression.SURPRISED,
                "이럴 수가…."),
        FREE_WRONG(Cut.WHEEL_STANDING, Speaker.MINU, Expression.TENSE,
                "왜 그러세요?"),
        FREE_CHAIN(Cut.CHAIN, Speaker.KEEPER, Expression.TENSE,
                "수문을 끌어올리는 쇠사슬이 끊어져 있어요."),
        FREE_LOOK(Cut.CHAIN,
                "등불을 낮추자 끊어진 곳이 보였다. 한쪽은 바퀴에 매달려 있었고, 다른 쪽은 바닥 구멍을 지나 수문으로 이어져 있었다."),
        FREE_CHECK(Cut.WHEEL_STANDING, Speaker.MINU, Expression.TENSE,
                "잠깐만요. 제가 한번 볼게요."),

        CHASE_PROMISE(Cut.FUGITIVE, Speaker.MINU, Expression.TENSE,
                "조금만 기다려 주세요! 금방 돌아올게요!"),
        CHASE_START(Cut.CHASE_PANELS,
                "민우는 등불을 집어 들고 검은 옷을 입은 사람을 뒤쫓았다."),
        CHASE_STOP(Cut.CHASE_ALLEY, Speaker.MINU, Expression.TENSE,
                "거기 서세요!"),
        CHASE_RUN(Cut.CHASE_ALLEY,
                "좁은 골목을 따라 달리던 사람이 뒤를 돌아봤다. 민우와 눈이 마주치자 그 사람은 더욱 빠르게 달리기 시작했다."),
        CHASE_TEAR(Cut.CHASE_WALL,
                "찌이익! 돌담을 넘던 남자가 돌담에 걸린 외투를 거칠게 잡아당겼다."),
        CHASE_UNIFORM(Cut.CHASE_WALL,
                "그 순간 외투 안쪽에 입고 있던 짙은 남색 옷이 민우의 눈에 들어왔다."),
        CHASE_REACT(Cut.CHASE_WALL, Speaker.MINU, Expression.SURPRISED,
                "저 옷은…?"),
        CHASE_LOST(Cut.CHASE_FORK,
                "남자는 그대로 돌담을 넘어 어둠 속으로 사라졌다. 뒤늦게 돌담에 도착한 민우는 담 너머를 살펴봤다."),
        CHASE_EMPTY(Cut.CHASE_FORK,
                "여러 갈래로 나뉜 길 어디에도 사람의 모습은 보이지 않았다."),
        CHASE_MISS(Cut.CHASE_FORK, Speaker.MINU, Expression.TENSE,
                "놓쳤다…."),
        CHASE_GLINT(Cut.CHASE_FORK,
                "돌아서려던 민우의 발밑에서 무언가 반짝였다."),
        CHASE_FIND(Cut.BADGE,
                "민우는 바닥에 떨어진 작은 금속 장식을 주워 들었다. 표면에 묻은 흙을 닦아 내자 익숙한 문양이 나타났다."),
        CHASE_PIN(Cut.BADGE, Speaker.MINU, Expression.SURPRISED,
                "이거… 형서 대장님 옷에도 달려 있던 건데?"),
        CHASE_RECALL(Cut.BADGE,
                "민우는 조금 전 찢어진 외투 사이로 보였던 남색 옷을 떠올렸다."),
        CHASE_GUARD(Cut.BADGE, Speaker.MINU, Expression.TENSE,
                "설마 경비대 사람이었던 건가?"),
        CHASE_KEEP(Cut.BADGE,
                "민우는 금속 장식을 주머니에 넣었다. 그때 관리소 안에 갇혀 있던 사람이 떠올랐다."),
        CHASE_ITEM(Cut.BADGE,
                "획득한 물건 — 경비대 문양 장식"),
        CHASE_REMEMBER(Cut.CHASE_FORK, Speaker.MINU, Expression.SURPRISED,
                "아, 맞다! 안에 계신 분!"),
        CHASE_BACK(Cut.CHASE_BACK,
                "민우는 서둘러 왔던 길을 되돌아갔다."),
        RETURN_FLOOD(Cut.OFFICE_FLOOD,
                "관리소 문은 여전히 잠겨 있었다. 아까보다 물이 더 차올라 문틈으로 흘러들고 있었다."),
        RETURN_CALL(Cut.OFFICE_FLOOD, Speaker.MINU, Expression.TENSE,
                "저 왔어요! 괜찮으세요?"),
        RETURN_SILENCE(Cut.OFFICE_FLOOD,
                "대답이 없었다."),
        RETURN_ASK(Cut.OFFICE_FLOOD, Speaker.MINU, Expression.SURPRISED,
                "저기요! 제 목소리 들리세요?"),
        RETURN_REPLY(Cut.OFFICE_FLOOD, Speaker.OFFICE_VOICE, Expression.TENSE,
                "네… 여기 있어요."),
        RETURN_OPEN(Cut.RETURN_BAR,
                "민우는 몇 번이나 힘을 줘 나무 막대를 들어 올리고 문을 열었다."),
        RETURN_INSIDE(Cut.KEEPER_SEATED,
                "관리소 안에는 한 남자가 벽에 기대앉아 있었다."),
        RETURN_SORRY(Cut.KEEPER_SEATED, Speaker.MINU, Expression.TENSE,
                "죄송해요. 제가 너무 늦었죠?"),
        RETURN_INJURY(Cut.KEEPER_SEATED, Speaker.STRANGER, Expression.SAD,
                "안에서 어떻게든 문을 열어 보려고 했는데… 그만 미끄러져서 허리를 다쳤네요."),
        RETURN_OFFER(Cut.KEEPER_SEATED, Speaker.MINU, Expression.NEUTRAL,
                "제가 부축해 드릴게요."),
        RETURN_WHEEL(Cut.KEEPER_SEATED, Speaker.STRANGER, Expression.TENSE,
                "저는 괜찮으니까 저쪽 바퀴부터 좀 확인해 주세요."),
        RETURN_WHAT(Cut.KEEPER_SEATED, Speaker.MINU, Expression.NEUTRAL,
                "바퀴요?"),
        RETURN_INTRO(Cut.KEEPER_SEATED, Speaker.STRANGER, Expression.NEUTRAL,
                "제가 이곳 수문 관리인입니다. 저 바퀴를 돌려야 수문을 열 수 있어요."),
        RETURN_EXAMINE(Cut.WHEEL_STANDING,
                "민우가 바퀴 앞으로 다가갔다."),
        RETURN_BROKEN(Cut.CHAIN, Speaker.MINU, Expression.SURPRISED,
                "그런데 여기 쇠사슬이 끊어져 있는데요?"),
        RETURN_SHOCK(Cut.WHEEL_STANDING, Speaker.KEEPER, Expression.SURPRISED,
                "뭐라고요?"),

        CHAIN_STUDY(Cut.WHEEL_STANDING,
                "민우는 바퀴 앞에 쪼그려 앉아 끊어진 곳을 살폈다. 대장간에서 만복을 도우며 수없이 다뤄 본 쇠사슬이었다."),
        CHAIN_AGE(Cut.CHAIN, Speaker.MINU, Expression.TENSE,
                "이거… 오래돼서 끊어진 게 아닌 것 같아요."),
        CHAIN_ASK(Cut.WHEEL_STANDING, Speaker.KEEPER, Expression.SURPRISED,
                "그럼요?"),
        CHAIN_BROKEN(Cut.CHAIN, Speaker.MINU, Expression.TENSE,
                "누군가 일부러 끊어 놓은 것 같아요."),
        CHAIN_VOICE(Cut.WHEEL_STANDING,
                "그때 열린 문 너머에서 익숙한 목소리가 들려왔다."),
        CHAIN_JAEI(Cut.OFFICE_ARRIVAL, Speaker.JAEI, Expression.TENSE,
                "민우 씨! 여기 계세요?"),
        CHAIN_FAMILY(Cut.OFFICE_ARRIVAL, Speaker.MINU, Expression.TENSE, "네! 나루지기님은 가족분들 만나셨어요?"),
        CHAIN_SHELTER(Cut.OFFICE_ARRIVAL, Speaker.JAEI, Expression.NEUTRAL, "아뇨. 두 분 다 벌써 자리를 옮기셨더라고요. 나루지기님은 윗길에 사는 이웃분께 부탁드렸어요."),
        CHAIN_CLOAK(Cut.OFFICE_ARRIVAL, "이웃이 나루지기에게 마른 이불을 내준 덕에 형서도 망토를 돌려받을 수 있었다."),
        CHAIN_CAPTAIN(Cut.OFFICE_ARRIVAL, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "민우야, 어떻게 됐어?"),
        CHAIN_TURN(Cut.WHEEL_STANDING,
                "민우가 두 사람을 돌아봤다."),
        CHAIN_END(Cut.WHEEL_STANDING, Speaker.MINU, Expression.TENSE,
                "대장님. 아무래도 누군가 수문을 다시 열지 못하게 해 놓은 것 같아요."),

        MARKS_ASK(Cut.OFFICE_ARRIVAL, Speaker.HYEONGSEO, Expression.SURPRISED,
                "일부러 그랬다는 거야?"),
        MARKS_SHOW(Cut.CHAIN, Speaker.MINU, Expression.NEUTRAL,
                "네. 여기를 한번 보세요."),
        MARKS_LIFT(Cut.CHAIN,
                "민우가 끊어진 쇠사슬 끝을 가리켰다."),
        MARKS_WEAR(Cut.CHAIN, Speaker.MINU, Expression.NEUTRAL,
                "낡아서 끊어진 거라면 이 주변도 많이 닳아 있어야 하는데, 다른 곳은 멀쩡해요."),
        MARKS_DENTS(Cut.CHAIN, Speaker.MINU, Expression.TENSE,
                "그리고 끊어진 부분에 뭔가로 여러 번 내리친 흔적도 남아 있어요."),
        MARKS_STARE(Cut.CHAIN,
                "형서는 민우가 가리킨 부분을 한참 들여다봤다."),
        MARKS_INTENT(Cut.GROUP_STANDING, Speaker.HYEONGSEO, Expression.TENSE,
                "수문을 닫아 놓은 것도 모자라서 다시 열지도 못하게 했다니…."),
        MARKS_LOOK(Cut.GROUP_STANDING,
                "그때 재이가 관리인을 발견했다."),
        MARKS_RECOGNIZE(Cut.GROUP_STANDING, Speaker.JAEI, Expression.SURPRISED,
                "아저씨? 여기 계셨어요?"),

        TESTIMONY_GREETING(Cut.GROUP_STANDING, Speaker.KEEPER, Expression.NEUTRAL,
                "재이가 대장님을 모셔 왔군요."),
        TESTIMONY_ASK(Cut.GROUP_STANDING, Speaker.JAEI, Expression.NEUTRAL,
                "그런데 아저씨는 왜 여기 계세요?"),
        TESTIMONY_LOCK(Cut.GROUP_STANDING, Speaker.KEEPER, Expression.TENSE,
                "수문을 닫는 사람을 말리려다가 오히려 여기 갇히고 말았어요."),
        TESTIMONY_FACE(Cut.GROUP_STANDING, Speaker.HYEONGSEO, Expression.TENSE,
                "혹시 그 사람의 얼굴을 보셨나요?"),
        TESTIMONY_NEWS(Cut.GROUP_STANDING, Speaker.KEEPER, Expression.NEUTRAL,
                "얼굴은 못 봤습니다. 그런데 대장님께 꼭 말씀드려야 할 게 있습니다."),
        TESTIMONY_GO(Cut.GROUP_STANDING, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "말씀하세요."),
        TESTIMONY_UNIFORM(Cut.GROUP_STANDING, Speaker.KEEPER, Expression.TENSE,
                "그 사람이 입고 있던 옷이 경비대 옷이었습니다."),
        TESTIMONY_SHOCK(Cut.GROUP_STANDING, Speaker.HYEONGSEO, Expression.SURPRISED,
                "경비대요?"),
        TESTIMONY_CONFIRM(Cut.GROUP_STANDING, Speaker.KEEPER, Expression.NEUTRAL,
                "네. 검은 외투 안에 입고 있던 걸 분명히 봤습니다."),
        TESTIMONY_PAUSE(Cut.GROUP_STANDING,
                "형서는 잠시 아무 말도 하지 않았다."),
        TESTIMONY_VERIFY(Cut.GROUP_STANDING, Speaker.HYEONGSEO, Expression.TENSE,
                "알겠습니다. 그건 제가 따로 확인해 볼게요."),

        PIN_WORRY(Cut.GROUP_SEATED, Speaker.JAEI, Expression.SURPRISED,
                "아저씨! 어디 다치셨어요?"),
        PIN_FALL(Cut.GROUP_SEATED, Speaker.KEEPER, Expression.SAD,
                "문을 열어 보려다가 넘어져서 허리를 좀 다쳤어요."),
        PIN_REGRET(Cut.GROUP_SEATED, Speaker.MINU, Expression.SAD,
                "제가 조금만 더 빨리 돌아왔어도…."),
        PIN_CAUGHT(Cut.GROUP_SEATED, Speaker.KEEPER, Expression.NEUTRAL,
                "괜찮아요. 그나저나 그 사람은 잡았어요?"),
        PIN_LOST(Cut.GROUP_SEATED, Speaker.MINU, Expression.SAD,
                "아뇨. 골목에서 놓쳤어요."),
        PIN_TAKE(Cut.BADGE,
                "민우는 주머니에서 금속 장식을 꺼냈다."),
        PIN_FOUND(Cut.PIN_HANDOFF, Speaker.MINU, Expression.NEUTRAL,
                "대신 그 사람이 떨어뜨린 것 같은 물건을 주웠어요."),
        PIN_LOOK(Cut.PIN_HANDOFF, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "어디 보자."),
        PIN_PAUSE(Cut.PIN_HANDOFF,
                "장식을 받아 든 형서의 표정이 굳어졌다."),
        PIN_SHOCK(Cut.PIN_HANDOFF, Speaker.HYEONGSEO, Expression.SURPRISED,
                "이게 왜 거기서…."),
        PIN_ASK(Cut.PIN_HANDOFF, Speaker.MINU, Expression.TENSE,
                "경비대에서 쓰는 거 맞죠?"),
        PIN_CONFIRM(Cut.PIN_HANDOFF, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "맞아. 경비대원들한테 하나씩 나눠 주는 거야."),
        PIN_TURN(Cut.PIN_REVERSE,
                "형서는 장식을 뒤집어 뒷면을 살펴봤다."),
        PIN_ERASED(Cut.PIN_REVERSE, Speaker.HYEONGSEO, Expression.TENSE,
                "뒤에 이름이 새겨져 있어야 하는데… 누가 지워 놨네."),
        PIN_PURPOSE(Cut.PIN_REVERSE, Speaker.MINU, Expression.SURPRISED,
                "일부러 지운 걸까요?"),
        PIN_UNKNOWN(Cut.PIN_HANDOFF, Speaker.HYEONGSEO, Expression.TENSE,
                "글쎄. 아직은 모르겠어."),
        PIN_GIVE_BACK(Cut.PIN_HANDOFF,
                "형서는 장식을 민우에게 돌려주었다."),
        PIN_KEEP(Cut.PIN_HANDOFF, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "일단 네가 가지고 있어 줘. 나중에 확인해 볼 게 있어."),

        FIX_FIRST(Cut.GROUP_STANDING, Speaker.HYEONGSEO, Expression.TENSE,
                "그보다 지금은 수문을 여는 게 먼저야."),
        FIX_ASK(Cut.GROUP_STANDING, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "민우야, 이거 고칠 수 있겠어?"),
        FIX_FORGE(Cut.CHAIN, Speaker.MINU, Expression.TENSE,
                "제대로 고치려면 대장간으로 가져가야 하는데…."),
        FIX_IDEA(Cut.CHAIN,
                "민우가 쇠사슬을 내려다보며 잠시 생각에 잠겼다."),
        FIX_SPARE(Cut.GROUP_STANDING, Speaker.MINU, Expression.NEUTRAL,
                "잠깐만요. 혹시 여분의 쇠고리가 있나요?"),
        FIX_WHAT(Cut.GROUP_STANDING, Speaker.KEEPER, Expression.NEUTRAL,
                "쇠고리요?"),
        FIX_LINK(Cut.GROUP_STANDING, Speaker.MINU, Expression.NEUTRAL,
                "네. 쇠사슬이 끊어졌을 때 양쪽을 다시 이어 주는 고리요."),
        FIX_REMEMBER(Cut.GROUP_STANDING, Speaker.JAEI, Expression.SURPRISED,
                "아! 저 그거 본 적 있어요!"),
        FIX_WHERE(Cut.GROUP_STANDING, Speaker.MINU, Expression.NEUTRAL,
                "어디서요?"),
        FIX_TOOLS(Cut.GROUP_STANDING, Speaker.JAEI, Expression.NEUTRAL,
                "저기 공구함 안에 있었어요. 제가 가져올게요!"),

        TOOLS_OPEN(Cut.TOOLS_SEARCH,
                "재이가 공구함을 열고 안에 든 물건들을 하나씩 꺼냈다."),
        TOOLS_LOOK(Cut.TOOLS_SEARCH, Speaker.JAEI, Expression.NEUTRAL,
                "분명 여기 있었는데…."),
        TOOLS_POUCH(Cut.TOOLS_EMPTY, Speaker.KEEPER, Expression.NEUTRAL,
                "오른쪽 구석에 작은 주머니가 하나 있을 거예요."),
        TOOLS_MISSING(Cut.TOOLS_EMPTY, Speaker.JAEI, Expression.TENSE,
                "없어요. 주머니도 안 보이는데요?"),
        TOOLS_YESTERDAY(Cut.TOOLS_SEARCH, Speaker.KEEPER, Expression.SURPRISED,
                "없다고요? 어제저녁에 제가 직접 확인했는데요."),
        TOOLS_LIFT(Cut.TOOLS_EMPTY,
                "재이가 공구함을 들어 안쪽까지 살펴봤지만 쇠고리는 어디에도 없었다."),
        TOOLS_SUSPECT(Cut.TOOLS_EMPTY, Speaker.HYEONGSEO, Expression.TENSE,
                "설마 그것까지 가져간 건가?"),
        TOOLS_OTHER(Cut.TOOLS_SEARCH, Speaker.MINU, Expression.TENSE,
                "그럼 다른 걸 찾아봐야겠네요."),
        TOOLS_SCAN(Cut.TOOLS_SEARCH,
                "민우는 관리소 안을 천천히 둘러봤다."),

        CRATE_NOTICE(Cut.CRATE_HANDLE, Speaker.MINU, Expression.SURPRISED,
                "어? 저거…."),
        CRATE_NEAR(Cut.CRATE_HANDLE,
                "민우가 구석에 놓인 나무 상자 앞으로 다가갔다."),
        CRATE_FIND(Cut.CRATE_HANDLE, Speaker.JAEI, Expression.NEUTRAL,
                "뭐 찾았어요?"),
        CRATE_ANSWER(Cut.CRATE_RING, Speaker.MINU, Expression.NEUTRAL,
                "이 상자 손잡이요."),
        CRATE_USE(Cut.CRATE_HANDLE, Speaker.KEEPER, Expression.NEUTRAL,
                "그거라면 예전에 수문 부품을 옮길 때 쓰던 상자인데요."),
        CRATE_RECOGNIZE(Cut.CRATE_HANDLE, Speaker.MINU, Expression.SURPRISED,
                "역시! 어쩐지 어디서 많이 봤다 했어요."),
        CRATE_KNOW(Cut.CRATE_HANDLE, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "아는 물건이야?"),
        CRATE_MANBOK(Cut.CRATE_HANDLE, Speaker.MINU, Expression.NEUTRAL,
                "네. 저희 대장간에서 만든 거예요. 전에 만복 아저씨랑 같이 작업했거든요."),
        CRATE_SIZE(Cut.CRATE_RING, Speaker.MINU, Expression.NEUTRAL,
                "이 정도 크기면 쇠사슬을 다시 연결할 수 있을 것 같아요."),
        CRATE_HELP(Cut.CRATE_HANDLE, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "그럼 해 보자. 내가 뭘 도와주면 될까?"),
        CRATE_REMOVE(Cut.CRATE_RING,
                "민우가 상자에서 쇠고리 손잡이를 떼어 냈다."),

        HELP_KEEPER(Cut.GROUP_STANDING, Speaker.KEEPER, Expression.NEUTRAL,
                "제가 쇠사슬을 잡고 있을게요. 대장님은 반대쪽을 좀 들어 주시겠어요?"),
        HELP_YES(Cut.GROUP_STANDING, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "네. 알겠습니다."),
        HELP_NEAR(Cut.HOLD_KEEPER, Speaker.MINU, Expression.NEUTRAL,
                "조금만 더 가까이요. 네, 그대로 잡고 계세요."),
        HELP_FAST(Cut.HOLD_KEEPER,
                "두 사람이 쇠사슬을 잡아 주는 동안 민우는 작업에 집중했다."),

        HELP_SORRY(Cut.GROUP_SEATED, Speaker.KEEPER, Expression.TENSE,
                "제가 도와드려야 하는데, 이래서야…."),
        HELP_REST(Cut.GROUP_SEATED, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "괜찮습니다. 무리하지 마세요."),
        HELP_OFFER(Cut.GROUP_SEATED, Speaker.JAEI, Expression.NEUTRAL,
                "제가 반대쪽을 잡을게요!"),
        HELP_JAEI(Cut.HOLD_JAEI,
                "재이와 형서가 양쪽에서 쇠사슬을 잡아 주자 민우가 사이에 쇠고리를 끼웠다."),

        HELP_PALM(Cut.GROUP_SEATED, Speaker.HYEONGSEO, Expression.TENSE,
                "재이야, 잠깐. 너 손 다쳤잖아."),
        HELP_OK(Cut.GROUP_SEATED, Speaker.JAEI, Expression.NEUTRAL,
                "이 정도는 괜찮아요."),
        HELP_LAMP(Cut.GROUP_SEATED, Speaker.MINU, Expression.NEUTRAL,
                "아뇨. 손이 더 다칠 수도 있어요. 대신 등불 좀 가까이 비춰 주세요."),
        HELP_LIGHT(Cut.HOLD_LAMP, Speaker.JAEI, Expression.NEUTRAL,
                "네. 그럴게요."),
        HELP_SLOW(Cut.HOLD_LAMP,
                "형서와 민우는 몇 차례 숨을 고르며 힘겹게 쇠사슬을 옮겼다."),

        FIX_TEST(Cut.FIX_PANELS, "금빛 구간에 맞춰 망치질하세요"),
        FIX_HIT(Cut.FIX_PANELS,
                "민우가 망치를 내리치자 벌어져 있던 쇠고리의 틈이 좁아졌다."),
        FIX_ASSIST(Cut.HOLD_KEEPER,
                "망치가 쇠고리 옆을 비껴갔다. 덜컹 소리와 함께 고리가 옆으로 기울었다."),
        FIX_PAUSE(Cut.HOLD_KEEPER, Speaker.HYEONGSEO, Expression.SURPRISED,
                "민우야, 손은 괜찮아?"),
        FIX_SHIFT(Cut.HOLD_KEEPER, Speaker.MINU, Expression.TENSE,
                "네. 그런데 망치를 들 때마다 고리가 돌아가요."),
        FIX_HOLD(Cut.HOLD_KEEPER, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "그럼 내가 이쪽을 더 당겨 볼게. 지금은 어때?"),
        FIX_AGAIN(Cut.HOLD_KEEPER, Speaker.MINU, Expression.NEUTRAL,
                "이제 안 움직여요. 잠깐만 그대로 계세요."),
        FIX_SOUND(Cut.FIX_PANELS,
                "깡! 깡! 깡!"),
        FIX_WORK(Cut.FIX_PANELS,
                "한동안 관리소 안에 망치 소리가 울려 퍼졌다."),
        FIX_CHECK(Cut.LINKED,
                "민우가 마지막으로 연결된 부분을 살펴본 뒤 이마에 흐르는 땀을 닦았다."),
        FIX_DONE(Cut.LINKED, Speaker.MINU, Expression.HAPPY,
                "됐어요!"),
        FIX_READY(Cut.WHEEL_READY, Speaker.JAEI, Expression.SURPRISED,
                "이제 수문을 열 수 있는 거예요?"),
        FIX_SLOW(Cut.WHEEL_READY, Speaker.MINU, Expression.NEUTRAL,
                "네. 그래도 임시로 고친 거니까 천천히 움직여야 해요."),
        FIX_THANKS(Cut.WHEEL_READY, Speaker.HYEONGSEO, Expression.HAPPY,
                "잘했어, 민우야. 네가 있어서 정말 다행이다."),

        TURN_ASK(Cut.WHEEL_READY, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "그럼 열어 볼까?"),
        TURN_STOP(Cut.WHEEL_READY, Speaker.KEEPER, Expression.SURPRISED,
                "잠깐만요!"),
        TURN_WHY(Cut.WHEEL_READY, Speaker.HYEONGSEO, Expression.SURPRISED,
                "왜 그러세요?"),
        TURN_FERRY(Cut.WHEEL_READY, Speaker.KEEPER, Expression.TENSE,
                "아래 나루에 사람들이 남아 있는지 확인하셨습니까?"),
        TURN_NO(Cut.WHEEL_READY, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "아뇨. 그쪽까지는 아직 확인하지 못했습니다."),
        TURN_RUSH(Cut.WHEEL_READY, Speaker.KEEPER, Expression.TENSE,
                "지금 수문을 열면 여기 고여 있던 물이 한꺼번에 나루 쪽으로 쏟아질 겁니다."),
        TURN_PEOPLE(Cut.WHEEL_READY, Speaker.JAEI, Expression.SURPRISED,
                "아래 나루에 배를 지키는 분들이 계실 수도 있어요!"),
        TURN_WARN(Cut.WHEEL_READY, Speaker.MINU, Expression.TENSE,
                "그럼 먼저 가서 대피하라고 알려야겠네요."),

        PIER_WINDOW(Cut.OPEN_WINDOW,
                "재이가 창문을 열고 나루 쪽을 살펴봤다."),
        PIER_LIGHT(Cut.PIER, Speaker.JAEI, Expression.SURPRISED,
                "저기요! 배에 불이 켜져 있어요!"),
        PIER_WATCH(Cut.PIER, Speaker.HYEONGSEO, Expression.TENSE,
                "아직 사람이 남아 있을 수도 있겠네."),
        PIER_RISE(Cut.TOOLS_FLOOD,
                "그때 관리소 문턱을 넘어온 물이 바닥에 놓인 공구함을 밀어냈다."),
        PIER_HURRY(Cut.TOOLS_FLOOD, Speaker.KEEPER, Expression.TENSE,
                "서둘러야 합니다. 이대로 더 늦어지면 마을 쪽 둑이 버티지 못할 거예요."),
        PIER_ASK(Cut.ROLES, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "재이야, 수문 여는 방법은 알고 있다고 했지?"),
        PIER_HEAVY(Cut.ROLES, Speaker.JAEI, Expression.NEUTRAL,
                "네. 그런데 바퀴가 무거워서 혼자서는 못 돌려요."),
        PIER_SPLIT(Cut.ROLES, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "민우야, 우리 둘 중 한 명은 남아서 재이를 돕고 한 명은 나루로 내려가자."),
        PIER_SIGNAL(Cut.ROLES, Speaker.MINU, Expression.NEUTRAL,
                "나루에 있는 분들이 다 대피했다는 건 어떻게 알려요?"),
        PIER_BELL(Cut.BELL, Speaker.JAEI, Expression.NEUTRAL,
                "나루 입구에 큰 종이 있어요. 그걸 세 번 울려 주세요. 여기까지 들릴 거예요."),
        PIER_AGREE(Cut.BELL, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "좋아. 종이 세 번 울리면 수문을 여는 거야."),
        PIER_LOOK(Cut.ROLES,
                "형서가 민우를 바라봤다."),
        DUTY_CHOICE(Cut.ROLES, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "민우야, 넌 어느 쪽을 맡을래?"),

        STAY_REPLY(Cut.ROLES, Speaker.MINU, Expression.NEUTRAL,
                "제가 여기 남아서 재이 씨랑 수문을 열게요."),
        STAY_CAPTAIN(Cut.ROLES, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "그래. 나루는 내가 다녀올게."),
        STAY_WAIT(Cut.STAY,
                "형서가 나루로 향했다. 민우와 재이는 바퀴 앞에서 종소리를 기다렸다."),

        WATCH_WINDOW(Cut.STAY,
                "민우는 창가에 서서 나루로 내려가는 형서의 뒷모습을 지켜봤다."),
        WATCH_LINK(Cut.STAY, Speaker.JAEI, Expression.TENSE,
                "민우 씨, 아까 고친 쇠사슬은 괜찮을까요?"),
        WATCH_SLOW(Cut.STAY, Speaker.MINU, Expression.NEUTRAL,
                "천천히 돌리면 괜찮을 거예요. 혹시라도 이상한 소리가 나면 바로 멈춰야 해요."),
        WATCH_OK(Cut.STAY, Speaker.JAEI, Expression.NEUTRAL,
                "네. 알겠어요."),
        WATCH_JOB(Cut.STAY, Speaker.MINU, Expression.NEUTRAL,
                "그런데 재이 씨는 언제부터 여기서 일했어요?"),
        WATCH_SPRING(Cut.STAY, Speaker.JAEI, Expression.NEUTRAL,
                "지난봄부터요. 아저씨한테 하나씩 배우고 있어요."),
        WATCH_DOUBT(Cut.STAY, Speaker.JAEI, Expression.SAD,
                "아직 혼자서 할 수 있는 건 별로 없지만요."),
        WATCH_THANK(Cut.STAY, Speaker.MINU, Expression.HAPPY,
                "무슨 소리예요. 재이 씨가 없었으면 나루지기님도 못 구했을걸요?"),
        WATCH_SMILE(Cut.STAY, Speaker.JAEI, Expression.HAPPY,
                "정말요?"),
        SIGNAL_MOVES(Cut.SIGNAL_RETURN,
                "그때 나루에 있던 등불이 움직이기 시작했다."),
        SIGNAL_CALL(Cut.SIGNAL_RETURN, Speaker.MINU, Expression.SURPRISED,
                "재이 씨, 저기 봐요!"),
        SIGNAL_SEE(Cut.SIGNAL_RETURN, Speaker.JAEI, Expression.SURPRISED,
                "대장님이 누구랑 같이 올라오고 계세요!"),
        SIGNAL_ARRIVE(Cut.SIGNAL_BELL,
                "두 사람이 나루 입구에 있는 종 옆에 도착했다."),
        SIGNAL_ONE(Cut.SIGNAL_BELL,
                "댕……."),
        SIGNAL_TWO(Cut.SIGNAL_BELL,
                "댕……."),
        SIGNAL_THREE(Cut.SIGNAL_BELL,
                "댕……."),
        SIGNAL_COUNT(Cut.SIGNAL_BELL, Speaker.JAEI, Expression.TENSE,
                "세 번이에요!"),
        SIGNAL_START(Cut.WIND, Speaker.MINU, Expression.TENSE,
                "좋아요. 시작해요!"),
        WIND_TOGETHER(Cut.WIND,
                "두 사람이 힘을 주자 나무 바퀴가 천천히 돌아가기 시작했다."),
        WIND_SOUND(Cut.WIND,
                "끼이이익……."),
        WIND_MORE(Cut.WIND, Speaker.JAEI, Expression.TENSE,
                "조금만 더요!"),
        WIND_CHAIN(Cut.WIND,
                "바퀴가 돌아가자 바닥 구멍을 지나 수문으로 이어진 쇠사슬이 팽팽해졌다. 관리소 아래에서 거센 물소리가 들려왔다."),
        WIND_OPEN(Cut.GATE_CRACK, Speaker.JAEI, Expression.TENSE,
                "열리고 있어요!"),
        WIND_PAUSE(Cut.GATE_CRACK,
                "그 순간이었다."),
        WIND_SNAP(Cut.LINK_GAP,
                "뚝!"),
        WIND_STOP(Cut.WIND, Speaker.MINU, Expression.SURPRISED,
                "잠깐! 멈춰요!"),
        WIND_WORRY(Cut.LINK_GAP, Speaker.JAEI, Expression.SURPRISED,
                "왜요? 또 끊어진 거예요?"),
        WIND_SPREAD(Cut.LINK_GAP, Speaker.MINU, Expression.TENSE,
                "아직요. 그런데 아까 끼운 고리가 조금씩 벌어지고 있어요."),
        WIND_HEIGHT(Cut.GATE_CRACK, Speaker.KEEPER, Expression.TENSE,
                "지금 수문이 얼마나 열렸어요?"),
        WIND_HALF(Cut.GATE_CRACK, Speaker.JAEI, Expression.TENSE,
                "아직 반도 안 열렸어요!"),
        WIND_FLOW(Cut.GATE_CRACK, Speaker.KEEPER, Expression.TENSE,
                "그 정도로는 들어오는 물을 다 빼낼 수 없을 텐데요…."),
        WIND_RISK(Cut.LINK_GAP, Speaker.MINU, Expression.TENSE,
                "더 열면 고리가 끊어질지도 몰라요."),
        WIND_LOOK(Cut.WIND,
                "민우는 벌어진 쇠고리와 나무 바퀴를 번갈아 바라봤다."),
        WIND_CHOICE(Cut.LINK_GAP,
                "바퀴를 고정하면 물이 더디게 빠진다. 더 돌리면 쇠사슬이 끊어질 수도 있다."),
        WIND_PUSH(Cut.WIND, Speaker.MINU, Expression.TENSE,
                "재이 씨, 조금만 더 돌려요. 제가 멈추라고 하면 바로 멈춰요!"),
        WIND_RAISED(Cut.GATE_RAISED,
                "수문이 절반쯤 올라가자 고여 있던 물이 한꺼번에 쏟아져 나갔다."),
        WIND_DRAIN(Cut.DRAIN_PANELS,
                "민우가 바퀴를 고정했다. 물에 잠겼던 아랫골목의 돌계단이 한 칸씩 모습을 드러냈다."),
        WIND_FAIL(Cut.CHAIN,
                "쨍그랑! 벌어지던 고리에서 쇠사슬이 빠져나갔다."),
        WIND_DROP(Cut.DROP_PANELS,
                "수문이 굉음과 함께 내려앉았다. 잠시 주춤하던 물이 다시 아랫골목으로 밀려들었다."),
        WIND_LOCK(Cut.WHEEL_STOP, Speaker.MINU, Expression.TENSE,
                "여기서 멈춰요. 제가 바퀴를 고정할게요!"),
        WIND_PIN(Cut.WHEEL_STOP,
                "민우가 바퀴에 나무 막대를 끼워 넣었다. 바퀴가 멈추자 쇠고리도 더는 벌어지지 않았다."),
        WIND_SPILL(Cut.LOCK_PANELS,
                "수문 밑으로 물이 빠져나갔다. 하지만 아랫골목에선 불어난 물이 첫집 문턱을 넘어섰다."),

        WARN_REPLY(Cut.ROLES, Speaker.MINU, Expression.NEUTRAL,
                "제가 나루로 갈게요. 다들 대피하면 종을 세 번 울릴게요."),
        WARN_CAPTAIN(Cut.ROLES, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "알았어. 재이랑 여기서 기다릴게. 조심해서 다녀와."),
        WARN_PATH(Cut.DESCEND,
                "민우는 등불을 들고 나루로 이어진 돌계단을 내려갔다."),
        BOAT_ARRIVE(Cut.DESCEND,
                "민우가 나루에 도착했다. 배에 걸린 등불이 거센 바람에 흔들리고 있었다."),
        BOAT_CALL(Cut.BOAT_COVER, Speaker.MINU, Expression.TENSE,
                "계세요? 누구 안 계세요?"),
        BOAT_QUIET(Cut.BOAT_COVER,
                "대답이 없었다."),
        BOAT_LIGHT(Cut.BOAT_COVER,
                "민우는 등불을 높이 들고 나룻배 안을 비춰 봤다."),
        BOAT_WARNING(Cut.BOAT_COVER, Speaker.MINU, Expression.TENSE,
                "곧 수문을 열 거예요! 여기 계시면 위험해요!"),
        BOAT_MOVEMENT(Cut.BOAT_COVER,
                "그때 배 안에 덮여 있던 천이 들썩였다."),
        BOAT_STARTLE(Cut.BOAT_PEEK, Speaker.MINU, Expression.SURPRISED,
                "어?"),
        BOAT_REVEAL(Cut.BOAT_PEEK,
                "낡은 천이 들리더니 한 남자가 조심스럽게 고개를 내밀었다."),
        BOAT_GUARD(Cut.BOAT_PEEK, Speaker.HIDDEN_BOATMAN, Expression.TENSE,
                "자네… 경비대 사람인가?"),
        BOAT_WORK(Cut.BOAT_PEEK, Speaker.MINU, Expression.SURPRISED,
                "아뇨. 저는 대장간에서 일하는데요."),
        BOAT_ALONE(Cut.BOAT_PEEK, Speaker.HIDDEN_BOATMAN, Expression.TENSE,
                "그럼 혼자 온 건가?"),
        BOAT_ASK(Cut.BOAT_PEEK, Speaker.MINU, Expression.NEUTRAL,
                "네. 그런데 왜 거기 숨어 계세요?"),
        BOAT_LOOK(Cut.BOAT_TALK,
                "남자는 주변을 한 번 더 살펴본 뒤에야 몸을 일으켰다."),
        BOAT_NAME(Cut.BOAT_TALK, Speaker.HIDDEN_BOATMAN, Expression.NEUTRAL,
                "난 여기서 배를 모는 사람이야."),
        BOAT_DEMAND(Cut.BOAT_TALK, Speaker.BOATMAN, Expression.TENSE,
                "조금 전에 경비대원 하나가 나한테 배를 내놓으라고 하더군."),
        BOAT_SHOCK(Cut.BOAT_TALK, Speaker.MINU, Expression.SURPRISED,
                "경비대원이요?"),
        BOAT_WEATHER(Cut.BOAT_MEMORY, Speaker.BOATMAN, Expression.NEUTRAL,
                "이런 날씨에 배를 띄우는 건 위험하다고 했지."),
        BOAT_ATTACK(Cut.BOAT_THEFT, Speaker.BOATMAN, Expression.TENSE,
                "그랬더니 날 밀쳐 넘어뜨리고는 저 옆에 묶어 둔 배를 타고 가 버렸어. 난 남은 배에 몸을 숨겼지."),
        BOAT_COAT(Cut.BOAT_TALK, Speaker.MINU, Expression.TENSE,
                "혹시 그 사람이 검은 외투를 입고 있었나요?"),
        BOAT_RECOGNIZE(Cut.BOAT_TALK, Speaker.BOATMAN, Expression.SURPRISED,
                "그래. 자네도 그 사람을 봤나?"),
        BOAT_WHERE(Cut.BOAT_TALK, Speaker.MINU, Expression.TENSE,
                "관리소에서도 그런 옷을 입은 사람이 달아났어요. 배는 어느 쪽으로 갔나요?"),
        BOAT_RIVER(Cut.BOAT_TALK, Speaker.BOATMAN, Expression.NEUTRAL,
                "강 건너편으로 가는 건 봤어. 그 뒤로는 비가 너무 많이 내려서…."),
        BOAT_HIDE(Cut.BOAT_TALK, Speaker.BOATMAN, Expression.TENSE,
                "그놈이 다시 돌아올까 봐 자네가 불러도 선뜻 나설 수가 없었네."),
        BOAT_TURN(Cut.BOAT_TALK,
                "민우가 강 건너편으로 시선을 돌렸다."),
        BOAT_FOREST(Cut.FAR_LIGHT,
                "멀리 나무 사이로 희미한 불빛이 보였다."),
        BOAT_SPOT(Cut.FAR_LIGHT, Speaker.BOATMAN, Expression.SURPRISED,
                "잠깐… 저기 배가 보이지?"),
        BOAT_TREE(Cut.FAR_LIGHT, Speaker.MINU, Expression.NEUTRAL,
                "네. 저 나무 옆에 있는 거요?"),
        BOAT_MINE(Cut.FAR_LIGHT, Speaker.BOATMAN, Expression.TENSE,
                "저거 내 배 같은데…."),
        BOAT_THINK(Cut.FAR_LIGHT, Speaker.MINU, Expression.SURPRISED,
                "그럼 저 불빛도…."),
        BOAT_DARK(Cut.FAR_DARK,
                "불빛은 잠시 뒤 숲속으로 사라졌다."),
        BOAT_HELP(Cut.BOAT_EXIT,
                "민우가 손을 내밀어 뱃사공이 배에서 내리는 걸 도왔다."),
        BOAT_OTHERS(Cut.BOAT_EXIT, Speaker.MINU, Expression.TENSE,
                "다른 분들은 어디 계세요? 아직 나루에 남아 있는 분이 계신가요?"),
        BOAT_LAST(Cut.BOAT_EXIT, Speaker.BOATMAN, Expression.NEUTRAL,
                "다들 비가 심해지기 전에 돌아갔어. 나만 배를 묶어 두느라 남아 있었지."),
        BOAT_HURRY(Cut.BOAT_EXIT, Speaker.MINU, Expression.TENSE,
                "그럼 얼른 올라가세요. 곧 수문이 열릴 거예요."),
        BOAT_GATE(Cut.BOAT_PLEA, Speaker.BOATMAN, Expression.SURPRISED,
                "수문을 연다고?"),
        BOAT_SLEEVE(Cut.BOAT_PLEA,
                "뱃사공이 다급하게 민우의 팔을 붙잡았다."),
        BOAT_TIE(Cut.BOAT_PLEA, Speaker.BOATMAN, Expression.TENSE,
                "잠깐만! 저 배라도 단단히 묶어 놔야 해!"),
        BOAT_TIME(Cut.BOAT_PLEA, Speaker.MINU, Expression.TENSE,
                "지금은 그럴 시간이 없어요!"),
        BOAT_LOSS(Cut.BOAT_PLEA, Speaker.BOATMAN, Expression.SAD,
                "저것까지 잃으면… 난 이제 뭘로 먹고살란 말인가."),
        BOAT_WAIT(Cut.BELL,
                "민우가 나루 입구의 종을 바라봤다. 관리소에서 재이와 형서가 종소리를 기다리고 있을 것이다."),
        BOAT_CHOICE(Cut.BOAT_PLEA,
                "배를 다시 묶는 동안 수문을 여는 신호가 늦어진다."),
        TIE_AGREE(Cut.BOAT_SECURE, Speaker.MINU, Expression.TENSE,
                "제가 도울게요. 저 말뚝에 한 번 더 감아요!"),
        TIE_READY(Cut.BOAT_SECURE,
                "두 사람은 밧줄을 돌계단 옆 말뚝에 단단히 묶고 종이 있는 곳까지 올라갔다."),
        TIE_SIGNAL(Cut.BOAT_BELL,
                "민우가 종을 세 번 울렸다. 뒤늦게 수문이 열리고, 밧줄이 팽팽하게 당겨졌다."),
        TIE_SAFE(Cut.TIE_PANELS,
                "배는 물살을 견뎌 냈다. 그사이 아랫골목에는 첫집 문턱을 넘을 만큼 물이 차올랐다."),
        TIE_THANKS(Cut.TIE_PANELS, Speaker.BOATMAN, Expression.NEUTRAL,
                "고맙네. 강을 건널 일이 있으면 날 찾아오게. 내가 태워다 줄 테니."),
        RING_HURRY(Cut.BOAT_PLEA, Speaker.MINU, Expression.TENSE,
                "아저씨, 지금은 사람부터 살려야 해요. 제 손 잡으세요!"),
        RING_SAFE(Cut.BOAT_BELL,
                "민우는 뱃사공을 부축해 돌계단 위로 올라갔다. 두 사람이 물가에서 벗어나자마자 민우가 종을 세 번 울렸다."),
        RING_LOSS(Cut.RING_PANELS,
                "수문이 열리고 아랫골목의 물이 빠지기 시작했다. 나루에선 밧줄이 끊어지고 마지막 배가 떠내려갔다."),
        LATE_WAVE(Cut.BOAT_ADRIFT,
                "민우가 망설이는 사이, 거센 물살에 밧줄이 끊어졌다. 뱃사공이 배를 향해 손을 뻗었다."),
        LATE_STOP(Cut.BOAT_ADRIFT, Speaker.MINU, Expression.TENSE,
                "아저씨, 안 돼요! 그러다 같이 휩쓸려 가요!"),
        LATE_BELL(Cut.BOAT_BELL,
                "민우는 뱃사공을 붙잡고 돌계단 위로 올라갔다. 두 사람이 물가를 벗어난 뒤에야 민우가 종을 세 번 울렸다."),
        LATE_LOSS(Cut.LATE_PANELS,
                "수문이 열렸을 땐 이미 아랫골목에 물이 차올랐다. 떠내려간 배도 더는 보이지 않았다."),

        DRAIN_ROAR(Cut.WHEEL_RELIEF,
                "한동안 거센 물소리가 관리소 안을 가득 채웠다."),
        DRAIN_NOTICE(Cut.WHEEL_RELIEF, Speaker.JAEI, Expression.HAPPY,
                "민우 씨! 물이 빠지고 있어요!"),
        DRAIN_RELIEF(Cut.WHEEL_RELIEF, Speaker.MINU, Expression.HAPPY,
                "다행이다…."),
        DRAIN_THANKS(Cut.WHEEL_RELIEF, Speaker.KEEPER, Expression.NEUTRAL,
                "이 정도면 한숨 돌려도 되겠네요. 두 분 다 정말 고생하셨습니다."),
        DRAIN_REMIND(Cut.WHEEL_RELIEF, Speaker.MINU, Expression.NEUTRAL,
                "그래도 저 고리는 나중에 꼭 새 걸로 바꾸셔야 해요."),
        DRAIN_FORGE(Cut.WHEEL_RELIEF, Speaker.KEEPER, Expression.HAPPY,
                "그럼요. 날이 밝으면 대장간에 들르겠습니다."),

        SPILL_RIVER(Cut.WHEEL_LOCKED,
                "수문 아래로 물이 빠져나가고 있었지만, 불어난 강물의 높이는 좀처럼 낮아지지 않았다."),
        SPILL_RISE(Cut.WHEEL_LOCKED, Speaker.JAEI, Expression.TENSE,
                "이상해요. 수문을 열었는데도 물이 계속 차고 있어요."),
        SPILL_FLOW(Cut.WHEEL_LOCKED, Speaker.KEEPER, Expression.TENSE,
                "아무래도 물이 빠지는 양보다 위에서 내려오는 양이 더 많은가 봐요."),
        SPILL_STREET(Cut.LOCK_PANELS, Speaker.MINU, Expression.TENSE,
                "그럼 아랫골목은 어떻게 되는 거예요?"),
        SPILL_CHECK(Cut.LOCK_PANELS, Speaker.KEEPER, Expression.TENSE,
                "이미 몇 집은 물에 잠겼을 겁니다. 혹시라도 남아 있는 사람이 없는지 확인해야 해요."),
        SPILL_OFFER(Cut.WHEEL_LOCKED, Speaker.JAEI, Expression.NEUTRAL,
                "제가 마을로 가 볼게요!"),
        SPILL_WAIT(Cut.WHEEL_LOCKED, Speaker.MINU, Expression.NEUTRAL,
                "혼자 가지 말아요. 대장님이 돌아오시면 같이 가요."),

        DROP_SHOCK(Cut.WHEEL_RUPTURE, Speaker.MINU, Expression.SURPRISED,
                "아…."),
        DROP_RING(Cut.WHEEL_RUPTURE,
                "민우는 바닥에 떨어진 쇠고리를 집어 들었다. 양쪽 끝이 완전히 벌어져 있었다."),
        DROP_REGRET(Cut.WHEEL_RUPTURE, Speaker.MINU, Expression.SAD,
                "제가 욕심을 부려서…."),
        DROP_LEAVE(Cut.WHEEL_RUPTURE, Speaker.KEEPER, Expression.TENSE,
                "지금은 그럴 때가 아닙니다. 어서 여기서 나가야 해요!"),
        DROP_ASK(Cut.WHEEL_RUPTURE, Speaker.JAEI, Expression.SURPRISED,
                "수문은요?"),
        DROP_EVACUATE(Cut.WHEEL_RUPTURE, Speaker.KEEPER, Expression.TENSE,
                "지금 있는 도구로는 다시 열기 어려울 것 같아요. 우선 사람들부터 대피시켜야 해요."),
        DROP_HELP(Cut.WHEEL_RUPTURE, Speaker.MINU, Expression.TENSE,
                "재이 씨, 관리인 아저씨 좀 같이 부축해 줘요!"),

        OFFICE_DEPART(Cut.KEEPER_EXIT,
                "민우와 재이는 관리인과 함께 관리소 밖으로 나왔다."),
        CAPTAIN_CALL(Cut.CAPTAIN_ASCENT, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "민우야! 재이야!"),
        CAPTAIN_INQUIRE(Cut.CAPTAIN_ASCENT, Speaker.MINU, Expression.NEUTRAL,
                "대장님! 나루에 계시던 분은요?"),
        CAPTAIN_INTRO(Cut.REUNION, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "이분이야. 나루에서 배를 모는 분이래."),
        CAPTAIN_RESCUED(Cut.REUNION, Speaker.BOATMAN, Expression.NEUTRAL,
                "덕분에 살았네. 고맙네."),
        CAPTAIN_RESULT(Cut.REUNION, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "그래서 수문은 어떻게 됐어?"),
        REPORT_DRAIN(Cut.REUNION, Speaker.MINU, Expression.NEUTRAL,
                "반쯤 열어 놨어요. 물도 조금씩 빠지고 있어요."),
        REPORT_RELIEF(Cut.REUNION, Speaker.HYEONGSEO, Expression.HAPPY,
                "잘했어. 정말 다행이다."),
        REPORT_SPILL(Cut.REUNION, Speaker.MINU, Expression.TENSE,
                "고리가 벌어져서 조금밖에 못 열었어요. 아랫골목에 물이 들어간 것 같아요."),
        REPORT_HURRY(Cut.REUNION, Speaker.HYEONGSEO, Expression.TENSE,
                "그럼 서둘러 마을로 돌아가야겠네."),
        REPORT_DROP(Cut.REUNION, Speaker.MINU, Expression.SAD,
                "죄송해요. 수문을 조금 더 열려고 했는데 쇠사슬이 다시 끊어졌어요."),
        REPORT_SHOCK(Cut.REUNION, Speaker.HYEONGSEO, Expression.SURPRISED,
                "뭐?"),
        REPORT_HAND(Cut.CAPTAIN_COMFORT,
                "형서는 잠시 수문을 바라보다 민우의 어깨에 손을 얹었다."),
        REPORT_SAFE(Cut.CAPTAIN_COMFORT, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "더 다친 사람은 없지?"),
        REPORT_NOD(Cut.CAPTAIN_COMFORT, Speaker.MINU, Expression.SAD,
                "네…."),
        REPORT_FIRST(Cut.CAPTAIN_COMFORT, Speaker.HYEONGSEO, Expression.TENSE,
                "그럼 됐어. 지금은 마을 사람들부터 챙기자."),

        MOORED_WATCH(Cut.BOAT_MOORED,
                "물살이 잦아들자 두 사람은 선착장으로 내려갔다. 뱃사공은 한동안 흔들리는 배를 바라봤다."),
        MOORED_SAFE(Cut.BOAT_MOORED, Speaker.BOATMAN, Expression.NEUTRAL,
                "저 정도면 괜찮겠어."),
        MOORED_LATE(Cut.BOAT_MOORED, Speaker.MINU, Expression.TENSE,
                "그런데 저희가 너무 늦은 건 아니겠죠?"),
        MOORED_WORRY(Cut.BOAT_MOORED, Speaker.BOATMAN, Expression.NEUTRAL,
                "마을이 걱정되는 모양이구먼."),
        MOORED_HOUSE(Cut.BOAT_MOORED, Speaker.MINU, Expression.TENSE,
                "네. 아까도 집 앞까지 물이 차 있었거든요."),
        MOORED_JOIN(Cut.BOAT_MOORED, Speaker.BOATMAN, Expression.NEUTRAL,
                "그럼 나도 같이 가지. 뭔가 도울 일이 있을 게야."),

        LOST_SORRY(Cut.BOAT_FAREWELL, Speaker.MINU, Expression.SAD,
                "죄송해요. 제가 조금만 더 도와드렸으면…."),
        LOST_AGREE(Cut.BOAT_FAREWELL, Speaker.BOATMAN, Expression.SAD,
                "됐네. 자네 말이 맞았어."),
        LOST_SIGH(Cut.BOAT_FAREWELL,
                "뱃사공은 길게 한숨을 내쉬었다."),
        LOST_LIFE(Cut.BOAT_FAREWELL, Speaker.BOATMAN, Expression.NEUTRAL,
                "배야 어떻게든 다시 구하면 되지. 사람 목숨이야 그럴 수 없잖나."),
        LOST_QUIET(Cut.BOAT_FAREWELL, Speaker.MINU, Expression.SAD,
                "……."),
        LOST_CLIMB(Cut.BOAT_FAREWELL, Speaker.BOATMAN, Expression.NEUTRAL,
                "그런 얼굴 하지 말고 어서 올라가세. 기다리는 사람이 있다면서?"),

        EMPTY_PIER(Cut.PIER_VOICES,
                "배는 이미 보이지 않았다. 뱃사공은 아무 말 없이 고개를 숙였다."),
        EMPTY_REGRET(Cut.PIER_VOICES, Speaker.MINU, Expression.SAD,
                "제가 좀 더 빨리 결정했어야 했는데…."),
        EMPTY_HEAR(Cut.PIER_VOICES,
                "그때 마을 쪽에서 다급한 외침이 들려왔다."),
        EMPTY_CRY(Cut.PIER_VOICES, Speaker.BRIDGE_VOICE, Expression.TENSE,
                "물이 들어온다! 다들 위로 올라가!"),
        EMPTY_WHERE(Cut.PIER_VOICES, Speaker.MINU, Expression.SURPRISED,
                "아랫골목 쪽이에요!"),
        EMPTY_GO(Cut.PIER_VOICES, Speaker.BOATMAN, Expression.TENSE,
                "어서 가 보세!"),

        PIER_ASCENT(Cut.PIER_ASCENT,
                "민우와 뱃사공이 나루에서 관리소로 이어지는 돌계단을 올라왔다. 관리소 앞에서 기다리던 형서와 재이가 두 사람을 맞았다."),
        PIER_WELCOME(Cut.PIER_ASCENT, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "민우야! 무사했구나."),
        PIER_LAST(Cut.PIER_ASCENT, Speaker.MINU, Expression.NEUTRAL,
                "네. 나루엔 이분만 계셨어요. 수문은 잘 열렸어요?"),
        PIER_GATE_RESULT(Cut.PIER_ASCENT, Speaker.HYEONGSEO, Expression.NEUTRAL, "응. 고리가 조금 벌어져서 더 열지 않고 바퀴를 고정해 뒀어."),
        PIER_FAMILIAR(Cut.PIER_ASCENT, Speaker.JAEI, Expression.SURPRISED,
                "아저씨! 아직도 나루에 계셨어요?"),
        PIER_GREETING(Cut.PIER_ASCENT, Speaker.BOATMAN, Expression.NEUTRAL,
                "재이도 여기 있었구나."),
        PIER_KNOW(Cut.PIER_ASCENT, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "두 사람 아는 사이야?"),
        PIER_ERRAND(Cut.PIER_ASCENT, Speaker.JAEI, Expression.NEUTRAL,
                "네. 나루에 심부름 갈 때마다 뵙는 분이에요."),
        TRAIL_NEWS(Cut.REUNION, Speaker.MINU, Expression.TENSE,
                "대장님, 그런데 말씀드릴 게 있어요."),
        TRAIL_ASK(Cut.REUNION, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "뭔데?"),
        TRAIL_ACROSS(Cut.REUNION, Speaker.MINU, Expression.TENSE,
                "관리소에서 달아난 사람처럼 검은 외투를 입은 사람이 배를 타고 강을 건넜대요."),
        TRAIL_REACT(Cut.REUNION, Speaker.HYEONGSEO, Expression.SURPRISED,
                "강 건너편으로?"),
        TRAIL_THEFT(Cut.BOAT_THEFT, Speaker.BOATMAN, Expression.NEUTRAL,
                "외투 안에 경비대 옷을 입고 있었습니다. 절 밀치고 제 배를 빼앗아 갔습니다."),
        TRAIL_LIGHT(Cut.FAR_LIGHT, Speaker.MINU, Expression.NEUTRAL,
                "강 건너편에 있는 나무 옆에 배가 묶여 있었어요. 숲으로 들어가는 불빛도 봤고요."),
        TRAIL_LOOK(Cut.REUNION_RIVER,
                "형서는 강 건너편을 바라봤다."),
        TRAIL_THINK(Cut.REUNION_RIVER, Speaker.HYEONGSEO, Expression.TENSE,
                "그쪽이라면…."),
        TRAIL_WHERE(Cut.REUNION_RIVER, Speaker.MINU, Expression.NEUTRAL,
                "어딘지 아세요?"),
        TRAIL_OLD(Cut.REUNION_RIVER, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "산 너머로 이어지는 옛길이 있어. 지금은 거의 다니는 사람이 없는 길인데…."),

        PATROL_PATH(Cut.DIKE_PARTY,
                "관리소 앞에 모인 다섯 사람은 마을로 이어지는 둑길에 들어섰다."),
        PATROL_STREET(Cut.STREET_DRAINED,
                "둑길 아래로 아랫골목 첫집이 보였다. 물이 빠지면서 문 앞의 돌계단이 다시 드러나고 있었다."),
        PATROL_ASK(Cut.DIKE_PARTY, Speaker.MINU, Expression.NEUTRAL,
                "대장님, 그런데 다른 경비대원들은 어디 계세요?"),
        PATROL_STRANGE(Cut.DIKE_PARTY, Speaker.HYEONGSEO, Expression.TENSE,
                "나도 그게 이상해."),
        PATROL_WHAT(Cut.DIKE_PARTY, Speaker.MINU, Expression.SURPRISED,
                "네?"),
        PATROL_MORE(Cut.DIKE_PARTY, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "오늘 밤에는 비가 많이 올 거라고 해서 평소보다 순찰 인원도 늘렸거든."),
        PATROL_POSTS(Cut.DIKE_PARTY, Speaker.HYEONGSEO, Expression.TENSE,
                "둘은 나루에, 셋은 아랫골목에 있어야 해."),
        PATROL_MISSING(Cut.DIKE_PARTY, Speaker.MINU, Expression.TENSE,
                "그런데 정작 순찰 중인 대원은 한 명도 못 봤잖아요."),
        PATROL_LAST(Cut.DIKE_PARTY, Speaker.HYEONGSEO, Expression.TENSE,
                "그래. 초소를 나설 때까지만 해도 다들 제자리에 있었는데…."),
        PATROL_PACE(Cut.DIKE_PARTY,
                "형서의 걸음이 조금씩 빨라졌다."),

        GUARD_CRY(Cut.DIKE_PARTY, Speaker.BRIDGE_VOICE, Expression.TENSE,
                "대장님!"),
        GUARD_RUN(Cut.GUARD_RUN,
                "둑길 저편에서 경비대원 한 명이 등불을 들고 달려왔다."),
        GUARD_RECOGNIZE(Cut.GUARD_RUN, Speaker.HYEONGSEO, Expression.SURPRISED,
                "철용아?"),
        GUARD_INTRO(Cut.GUARD_RUN,
                "동문 경비대원 철용이었다. 형서가 평소에도 순찰을 자주 맡기던 대원이었다."),
        GUARD_FOUND(Cut.GUARD_RUN, Speaker.CHEOLYONG, Expression.TENSE,
                "여기 계셨습니까? 한참 찾았습니다!"),
        GUARD_REBUKE(Cut.GUARD_FACE, Speaker.HYEONGSEO, Expression.ANGRY,
                "너야말로 어디 갔다가 이제 오는 거야? 나루를 지키라고 했잖아!"),
        GUARD_NORTH(Cut.GUARD_FACE, Speaker.CHEOLYONG, Expression.SURPRISED,
                "예? 저희는 북문에 있었습니다만…."),
        GUARD_GATE(Cut.GUARD_FACE, Speaker.HYEONGSEO, Expression.SURPRISED,
                "북문?"),
        GUARD_ALL(Cut.GUARD_FACE, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "예. 다른 대원들도 전부 거기로 갔습니다. 북문엔 아무 일도 없어서 저부터 대장님을 찾으러 돌아왔습니다."),
        GUARD_WHO(Cut.GUARD_FACE, Speaker.HYEONGSEO, Expression.ANGRY,
                "누가 마음대로 자리를 비우라고 했어!"),
        GUARD_ORDER(Cut.GUARD_FACE, Speaker.CHEOLYONG, Expression.SURPRISED,
                "아니, 대장님께서 가라고 하시지 않았습니까?"),

        ORDER_ME(Cut.GUARD_FACE, Speaker.HYEONGSEO, Expression.SURPRISED,
                "내가?"),
        ORDER_REASON(Cut.GUARD_FACE, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "예. 북문 쪽에 도적이 나타났으니 동문에 있는 인원은 전부 지원을 나오라고…."),
        ORDER_SOURCE(Cut.GUARD_FACE, Speaker.HYEONGSEO, Expression.TENSE,
                "잠깐. 그 얘기 누구한테 들었어?"),
        ORDER_POST(Cut.GUARD_PAPER, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "초소에 등불을 가지러 들렀다가 책상 위에 놓인 명령서를 봤습니다. 제가 다른 대원들한테도 알렸고요."),
        ORDER_WHAT(Cut.GUARD_PAPER, Speaker.HYEONGSEO, Expression.SURPRISED,
                "명령서라고? 그거 지금 가지고 있어?"),
        ORDER_GIVE(Cut.GUARD_PAPER,
                "철용이 품 안에서 종이 한 장을 꺼내 형서에게 건넸다."),
        ORDER_READ(Cut.FALSE_ORDER,
                "형서는 종이에 적힌 글을 천천히 읽어 내려갔다. 마지막에 적힌 자신의 이름에서 시선이 멈췄다."),
        ORDER_AUTHOR(Cut.FALSE_ORDER, Speaker.MINU, Expression.NEUTRAL,
                "대장님이 쓰신 게 아니에요?"),
        ORDER_DENY(Cut.ORDER_LAMP, Speaker.HYEONGSEO, Expression.TENSE,
                "난 이런 걸 쓴 적이 없어."),
        ORDER_SEAL(Cut.FALSE_ORDER, Speaker.CHEOLYONG, Expression.SURPRISED,
                "그럴 리가요. 여기 대장님 도장까지 찍혀 있지 않습니까?"),
        ORDER_CHECK(Cut.ORDER_LAMP,
                "형서가 종이를 등불 가까이 가져갔다."),
        ORDER_CONFIRM(Cut.ORDER_LAMP, Speaker.HYEONGSEO, Expression.TENSE,
                "……찍힌 모양은 내 도장이랑 똑같아."),
        ORDER_THEFT(Cut.ORDER_LAMP, Speaker.MINU, Expression.SURPRISED,
                "누가 대장님 도장을 몰래 쓴 걸까요?"),
        ORDER_DRAWER(Cut.ORDER_LAMP, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "도장은 초소 안에 있는 서랍에 보관해."),
        ORDER_LOCKED(Cut.ORDER_LAMP, Speaker.HYEONGSEO, Expression.TENSE,
                "그런데 그 서랍은 항상 잠가 두는데…."),

        RECALL_BENCH(Cut.GUARD_POST_WAIT,
                "민우는 초소에서 형서를 기다리던 때를 떠올렸다."),
        RECALL_DESK(Cut.GUARD_POST_WAIT, Speaker.MINU, Expression.SURPRISED,
                "잠깐만요. 혹시 초소 안쪽에 있는 책상 말씀하시는 거예요?"),
        RECALL_WHY(Cut.ORDER_LAMP, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "응. 왜?"),
        RECALL_OPEN(Cut.OPEN_DRAWER, Speaker.MINU, Expression.TENSE,
                "아까 처마 밑에서 기다릴 때 문 안쪽을 봤는데, 서랍 하나가 조금 열려 있었어요."),
        RECALL_SURPRISE(Cut.OPEN_DRAWER, Speaker.HYEONGSEO, Expression.SURPRISED,
                "열려 있었다고?"),
        RECALL_ASSUMED(Cut.OPEN_DRAWER, Speaker.MINU, Expression.NEUTRAL,
                "네. 그때는 대장님이 열어 두신 줄 알았어요."),

        RECALL_DOOR(Cut.GUARD_POST, Speaker.MINU, Expression.NEUTRAL,
                "제가 초소에 갔을 때도 문이 열려 있긴 했어요."),
        RECALL_INSIDE(Cut.ORDER_LAMP, Speaker.HYEONGSEO, Expression.TENSE,
                "안쪽은 어땠어?"),
        RECALL_FOOTSTEPS(Cut.GUARD_POST_STAIRS, Speaker.MINU, Expression.NEUTRAL,
                "안에 누가 있나 잠깐 봤을 뿐이에요. 발소리가 나서 바로 계단으로 내려갔거든요."),
        RECALL_REPLY(Cut.ORDER_LAMP, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "그랬구나."),

        JUNCTION_ARRIVE(Cut.EAST_FORK,
                "마을 윗길과 동문 초소로 이어지는 갈림길에 도착했다. 뱃사공과 관리인은 먼저 윗길로 올라갔다."),
        JUNCTION_DIVERSION(Cut.EAST_FORK, Speaker.CHEOLYONG, Expression.TENSE,
                "대장님. 그럼 누군가 일부러 저희를 북문으로 보냈다는 말씀입니까?"),
        JUNCTION_GATE(Cut.EAST_FORK, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "그래야 아무도 모르게 수문을 닫을 수 있었을 테니까."),
        JUNCTION_PLAN(Cut.EAST_FORK, Speaker.MINU, Expression.TENSE,
                "처음부터 계획하고 있었던 거네요."),
        JUNCTION_SEND(Cut.EAST_FORK, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "철용아, 넌 마을로 가서 사람들을 챙겨. 북문에서 돌아오는 대원들도 마을로 보내고."),
        JUNCTION_ACK(Cut.EAST_FORK, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "알겠습니다!"),
        JUNCTION_HELP(Cut.EAST_FORK, Speaker.JAEI, Expression.NEUTRAL,
                "저도 같이 갈게요. 어느 집에 누가 사는지 알아요."),
        JUNCTION_THANKS(Cut.EAST_FORK, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "그래. 부탁할게."),
        JUNCTION_LETTER(Cut.ORDER_HANDOFF,
                "형서가 민우에게 종이를 건넸다."),
        JUNCTION_CHECK(Cut.ORDER_HANDOFF, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "민우야, 난 초소에 가서 확인해 볼 게 있어."),
        JUNCTION_OFFER(Cut.ORDER_HANDOFF, Speaker.MINU, Expression.NEUTRAL,
                "저도 같이 갈까요?"),
        JUNCTION_NEED(Cut.ORDER_HANDOFF, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "그러면 좋겠지만 마을에도 일손이 부족할 거야."),
        JUNCTION_CHOICE(Cut.EAST_FORK,
                "마을에선 지금도 주민들이 대피 중이다. 마을에 먼저 다녀오면 초소에 남은 흔적이 빗물에 씻겨 나갈지도 모른다."),
        JUNCTION_POST(Cut.POST_PANELS,
                "민우는 형서와 함께 초소로 향했다. 길가의 젖은 흙에 아직 발자국이 남아 있었다."),
        JUNCTION_VILLAGE(Cut.VILLAGE_PANELS,
                "민우는 철용과 재이를 따라 마을로 달려갔다. 윗길로 짐을 옮기던 할머니가 일행을 향해 다급히 손을 뻗었다."),

        TRACK_STOP(Cut.TRACK_SEARCH,
                "민우는 초소 앞 흙길에서 걸음을 멈췄다. 빗물에 조금씩 흐려지는 발자국 사이로 비교적 선명한 자국 하나가 보였다."),
        TRACK_CALL(Cut.TRACK_SEARCH, Speaker.MINU, Expression.NEUTRAL,
                "대장님, 여기 좀 보세요."),
        TRACK_NOTICE(Cut.TRACK_SEARCH, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "발자국이네."),
        TRACK_SHAPE(Cut.TRACK_SEARCH, Speaker.MINU, Expression.NEUTRAL,
                "그런데 이쪽만 모양이 좀 이상하지 않아요?"),
        TRACK_TEST(Cut.TRACK_HEEL, "같은 발자국 찾기"),
        TRACK_FOUND(Cut.TRACK_HEEL,
                "형서가 등불을 낮추자 민우는 왼발 자국의 뒤꿈치 왼쪽이 삼각형 모양으로 비어 있는 것을 발견했다."),
        TRACK_HINT(Cut.TRACK_SEARCH,
                "민우가 옆으로 이어진 자국을 따라가려 하자 형서가 걸음을 멈췄다."),
        TRACK_WRONG(Cut.TRACK_SEARCH, Speaker.HYEONGSEO, Expression.TENSE,
                "잠깐, 민우야. 우리가 올 때 밟은 자국도 여기 섞여 있어."),
        TRACK_LIGHT(Cut.TRACK_HEEL,
                "형서가 등불을 낮췄다. 빗물에 가려졌던 발뒤꿈치 모양이 또렷하게 드러났다."),
        TRACK_REALIZE(Cut.TRACK_HEEL, Speaker.MINU, Expression.SURPRISED,
                "아, 제가 잘못 봤네요. 왼발 뒤꿈치 왼쪽이 비어 있어요."),
        TRACK_SOLE(Cut.TRACK_HEEL, Speaker.HYEONGSEO, Expression.TENSE,
                "신발 밑창이 뜯어졌나 보네."),
        TRACK_MORE(Cut.TRACK_DOOR, Speaker.MINU, Expression.NEUTRAL,
                "저기에도 똑같은 게 있어요."),
        TRACK_FOLLOW(Cut.TRACK_DOOR,
                "형서는 등불로 바닥을 비추며 발자국을 따라갔다."),
        TRACK_INSIDE(Cut.TRACK_DOOR, Speaker.HYEONGSEO, Expression.TENSE,
                "초소 안으로 들어갔어."),

        DESK_WAIT(Cut.OPEN_DRAWER, Speaker.MINU, Expression.NEUTRAL,
                "저거예요. 제가 말씀드렸던 서랍이요."),
        DESK_SINCE(Cut.OPEN_DRAWER, Speaker.HYEONGSEO, Expression.TENSE,
                "아까부터 저렇게 열려 있었다는 거지?"),
        DESK_CONFIRM(Cut.OPEN_DRAWER, Speaker.MINU, Expression.NEUTRAL,
                "네. 그때도 딱 저만큼 열려 있었어요."),
        DESK_STAIRS(Cut.OPEN_DRAWER, Speaker.HYEONGSEO, Expression.SURPRISED,
                "열려 있네…."),
        DESK_ASK(Cut.OPEN_DRAWER, Speaker.MINU, Expression.NEUTRAL,
                "저기가 도장을 보관하시는 곳이에요?"),
        DESK_LOCKED(Cut.OPEN_DRAWER, Speaker.HYEONGSEO, Expression.TENSE,
                "응. 분명히 잠그고 나갔는데…."),
        DESK_UNLOCK(Cut.DESK_KEY,
                "형서는 허리춤에서 작은 열쇠를 꺼냈다. 살짝 당겨 보니 열쇠를 꽂기도 전에 서랍이 쑥 열렸다."),
        DESK_ODD(Cut.DESK_KEY, Speaker.HYEONGSEO, Expression.TENSE,
                "이상하네."),
        DESK_WHY(Cut.DESK_KEY, Speaker.MINU, Expression.NEUTRAL,
                "뭐가요?"),
        DESK_LOCK(Cut.DESK_KEY, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "자물쇠가 멀쩡해. 억지로 연 흔적도 없고."),
        DESK_HOW(Cut.DESK_KEY, Speaker.MINU, Expression.SURPRISED,
                "그럼 열쇠로 열었다는 거예요?"),
        DESK_MAYBE(Cut.DESK_KEY, Speaker.HYEONGSEO, Expression.TENSE,
                "그런 것 같아."),
        DESK_SPARE(Cut.DESK_KEY, Speaker.MINU, Expression.NEUTRAL,
                "저기 벽에 걸린 열쇠로도 열 수 있나요?"),
        DESK_ONLY(Cut.DESK_KEY, Speaker.HYEONGSEO, Expression.TENSE,
                "아니. 저건 초소 문이랑 보관함 열쇠야. 이 서랍은 어제 새로 맞춘 열쇠로 잠갔어. 그건 나만 갖고 있고."),

        SEAL_THERE(Cut.SEAL_DRAWER, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "도장은 그대로 있네."),
        SEAL_USED(Cut.SEAL_DRAWER, Speaker.MINU, Expression.TENSE,
                "사용하고 다시 넣어 둔 걸까요?"),
        SEAL_TOUCH(Cut.SEAL_INK,
                "형서는 손가락으로 도장 밑면을 살짝 만졌다. 붉은 인주가 손끝에 묻어났다."),
        SEAL_TODAY(Cut.SEAL_INK, Speaker.HYEONGSEO, Expression.TENSE,
                "오늘은 이걸 한 번도 쓴 적이 없는데…."),
        SEAL_ENTER(Cut.SEAL_INK, Speaker.MINU, Expression.SURPRISED,
                "그럼 정말 누군가 여기 들어왔던 거네요."),
        SEAL_CLOSE(Cut.SEAL_DRAWER,
                "형서는 도장을 다시 서랍에 넣고 서랍을 밀었다."),
        SEAL_STUCK(Cut.OPEN_DRAWER,
                "덜컥. 서랍이 끝까지 닫히지 않았다."),
        SEAL_HUH(Cut.OPEN_DRAWER, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "응?"),
        SEAL_CATCH(Cut.OPEN_DRAWER, Speaker.MINU, Expression.NEUTRAL,
                "뭐가 걸린 것 같은데요?"),

        DRAFT_CORNER(Cut.DESK_PAPER,
                "민우가 서랍 아래로 몸을 숙였다. 서랍 뒤편의 좁은 틈으로 구겨진 종이 한쪽이 삐져나와 있었다."),
        DRAFT_FIND(Cut.DESK_PAPER, Speaker.MINU, Expression.NEUTRAL,
                "여기 종이가 하나 끼어 있었어요."),
        DRAFT_SEE(Cut.DESK_PAPER, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "어디 보자."),
        DRAFT_READ(Cut.DRAFT_ORDER,
                "민우가 구겨진 종이를 펴자, 쓰다 만 명령이 드러났다."),
        DRAFT_WHERE(Cut.DRAFT_ORDER, Speaker.MINU, Expression.TENSE,
                "나루 창고…?"),
        DRAFT_WAIT(Cut.DRAFT_ORDER, Speaker.HYEONGSEO, Expression.SURPRISED,
                "잠깐만."),
        DRAFT_COMPARE(Cut.DRAFT_PAIR,
                "형서는 민우에게 건넸던 명령서를 다시 받아 두 종이를 나란히 놓았다."),
        DRAFT_MATCH(Cut.DRAFT_PAIR, Speaker.HYEONGSEO, Expression.TENSE,
                "같은 사람이 쓴 글씨야."),
        DRAFT_ASK(Cut.DRAFT_PAIR, Speaker.MINU, Expression.SURPRISED,
                "그럼 이것도 대장님이 쓰신 게 아니에요?"),
        DRAFT_DENY(Cut.DRAFT_PAIR, Speaker.HYEONGSEO, Expression.TENSE,
                "난 주민들을 나루 창고로 보내라고 한 적이 없어."),
        DRAFT_DOOR(Cut.DRAFT_ORDER, Speaker.MINU, Expression.TENSE,
                "그런데 마지막에 창고 문을 어쩌겠다는 거죠?"),
        DRAFT_PAUSE(Cut.DRAFT_PAIR,
                "형서는 대답하지 않고 구겨진 종이를 한동안 바라봤다."),
        DRAFT_GO(Cut.DRAFT_PAIR, Speaker.HYEONGSEO, Expression.TENSE,
                "민우야. 마을로 가자."),
        DRAFT_NOW(Cut.DRAFT_PAIR, Speaker.MINU, Expression.SURPRISED,
                "지금요?"),
        DRAFT_WARNING(Cut.DRAFT_PAIR, Speaker.HYEONGSEO, Expression.TENSE,
                "이미 누군가 이 명령을 전달했을지도 몰라."),

        ELDER_CALL(Cut.ELDER_PLEA, Speaker.GRANDMA, Expression.TENSE,
                "저기요! 경비대 나리!"),
        ELDER_STOP(Cut.ELDER_PLEA,
                "철용이 걸음을 멈추고 할머니에게 다가갔다. 어린아이가 할머니의 옷자락을 꼭 붙잡고 있었다."),
        ELDER_ASK(Cut.ELDER_PLEA, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "무슨 일이십니까?"),
        ELDER_PLEAD(Cut.ELDER_PLEA, Speaker.GRANDMA, Expression.TENSE,
                "우리 영감이 아직 아랫골목에 있어요. 다리가 불편해서 혼자서는 올라올 수가 없는데…."),
        ELDER_WHERE(Cut.ELDER_PLEA, Speaker.CHEOLYONG, Expression.TENSE,
                "어느 집입니까?"),
        ELDER_KNOW(Cut.ELDER_GUIDE, Speaker.JAEI, Expression.SURPRISED,
                "저 알아요! 돌계단 내려가서 두 번째 집이에요!"),
        ELDER_LEAD(Cut.ELDER_GUIDE, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "그럼 길 좀 안내해 줘."),
        ELDER_JOIN(Cut.ELDER_GUIDE, Speaker.MINU, Expression.NEUTRAL,
                "저도 같이 갈게요."),

        ALLEY_CLEAR(Cut.STREET_DRAINED,
                "돌계단 아래로 물이 빠지면서 아랫골목으로 들어가는 길이 드러났다."),
        ALLEY_DRAIN(Cut.STREET_DRAINED, Speaker.JAEI, Expression.HAPPY,
                "물이 많이 빠졌어요!"),
        ALLEY_WALK(Cut.STREET_DRAINED, Speaker.MINU, Expression.NEUTRAL,
                "다행이네요. 이 정도면 걸어서 들어갈 수 있겠어요."),
        ALLEY_SLIP(Cut.STREET_DRAINED, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "바닥이 미끄러우니까 조심해."),
        ALLEY_WATER(Cut.STREET_OVERFLOW,
                "돌계단 아래쪽은 물에 잠겨 있었다. 첫집 문 앞까지 차오른 물이 골목으로 밀려들었다."),
        ALLEY_HIGH(Cut.STREET_OVERFLOW, Speaker.JAEI, Expression.SURPRISED,
                "아까보다 물이 훨씬 많이 찼어요!"),
        ALLEY_DOOR(Cut.PORCH_HIGH, Speaker.CHEOLYONG, Expression.TENSE,
                "저기 문 열려 있는 집이야?"),
        ALLEY_POINT(Cut.PORCH_HIGH, Speaker.JAEI, Expression.TENSE,
                "네! 저 집이에요!"),
        ALLEY_LIGHT(Cut.PORCH_HIGH, Speaker.CHEOLYONG, Expression.TENSE,
                "재이야, 여기서 등불 좀 비춰 줘. 민우야, 나랑 같이 가자."),
        ALLEY_YES(Cut.PORCH_HIGH, Speaker.MINU, Expression.TENSE,
                "네!"),

        PORCH_ARRIVE(Cut.PORCH_LOW,
                "두 번째 집 마루 끝에 할아버지가 나무 기둥을 붙잡고 앉아 있었다. 민우와 철용이 마루로 다가갔다."),
        PORCH_CHECK(Cut.PORCH_LOW, Speaker.CHEOLYONG, Expression.TENSE,
                "어르신! 괜찮으십니까?"),
        PORCH_WHO(Cut.PORCH_LOW, Speaker.GRANDPA, Expression.SURPRISED,
                "아이고, 누가 왔나 했더니…."),
        PORCH_GO(Cut.PORCH_LOW, Speaker.MINU, Expression.NEUTRAL,
                "할머니가 걱정하고 계세요. 저희랑 같이 올라가세요."),
        PORCH_WIFE(Cut.PORCH_LOW, Speaker.GRANDPA, Expression.NEUTRAL,
                "우리 집사람은 잘 올라갔나?"),
        PORCH_SAFE(Cut.PORCH_LOW, Speaker.MINU, Expression.NEUTRAL,
                "네. 아이랑 같이 윗길에서 기다리고 계세요."),
        PORCH_RELIEF(Cut.PORCH_LOW, Speaker.GRANDPA, Expression.HAPPY,
                "그래? 다행이구먼."),
        PORCH_OFFER(Cut.PORCH_LOW, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "제가 업어 드리겠습니다. 이쪽으로 조금만 움직여 주시겠어요?"),
        PORCH_LIFT(Cut.CARRY_START,
                "철용이 할아버지를 업고 돌계단에 발을 디뎠다. 재이가 등불을 높이 들었다."),
        CARRY_TEST(Cut.CARRY_START, "부축하기"),
        CARRY_DONE(Cut.CARRY_ELDER,
                "민우가 옆에서 할아버지를 단단히 받쳤다. 철용은 한 걸음씩 힘차게 계단을 올랐다."),
        CARRY_REST(Cut.CARRY_START,
                "민우가 젖은 돌을 밟고 휘청거렸다. 철용은 얼른 걸음을 멈추고 할아버지를 고쳐 업었다."),
        CARRY_SORRY(Cut.CARRY_START, Speaker.GRANDPA, Expression.SAD,
                "나 때문에 자네들까지 다치겠어. 잠깐 내려 주게."),
        CARRY_REASSURE(Cut.CARRY_START, Speaker.MINU, Expression.TENSE,
                "괜찮아요, 어르신. 제가 발을 잘못 디뎠어요."),
        CARRY_BEACON(Cut.CARRY_START, Speaker.JAEI, Expression.TENSE,
                "왼쪽으로 오세요! 거긴 돌이 넓어요. 제가 비춰 드릴게요!"),
        CARRY_RECOVER(Cut.CARRY_ELDER,
                "재이가 비춘 곳에 발을 디딘 민우가 다시 할아버지를 받쳤다. 두 사람은 보폭을 맞춰 남은 계단을 올랐다."),

        FAMILY_MEET(Cut.ELDER_REUNION,
                "윗길 처마 밑에서 기다리던 할머니가 할아버지의 손을 꼭 잡았다."),
        FAMILY_CHECK(Cut.ELDER_REUNION, Speaker.GRANDMA, Expression.HAPPY,
                "영감! 어디 다친 데는 없어요?"),
        FAMILY_SAFE(Cut.ELDER_REUNION, Speaker.GRANDPA, Expression.NEUTRAL,
                "괜찮아. 이분들이 잘 데려다줬어."),
        FAMILY_THANKS(Cut.ELDER_REUNION, Speaker.GRANDMA, Expression.HAPPY,
                "정말 감사합니다. 이제 저희도 얼른 창고로 가야겠네요."),
        FAMILY_WAIT(Cut.ELDER_TALK, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "창고요?"),
        FAMILY_WHERE(Cut.ELDER_TALK, Speaker.GRANDMA, Expression.NEUTRAL,
                "네. 나루 창고로 모이라고 하셨잖아요."),
        FAMILY_WHO(Cut.ELDER_TALK, Speaker.CHEOLYONG, Expression.SURPRISED,
                "누가 그런 말을 했습니까?"),
        FAMILY_GUARD(Cut.ELDER_TALK, Speaker.GRANDMA, Expression.NEUTRAL,
                "조금 전에 경비대 나리 한 분이 집집마다 다니면서 알려 주시던데요?"),
        FAMILY_SHOCK(Cut.ELDER_TALK, Speaker.CHEOLYONG, Expression.TENSE,
                "경비대원이요?"),

        WITNESS_FACE(Cut.ELDER_TALK, Speaker.CHEOLYONG, Expression.TENSE,
                "혹시 그 사람의 생김새가 기억나십니까?"),
        WITNESS_COAT(Cut.CLOAK_MEMORY, Speaker.GRANDMA, Expression.NEUTRAL,
                "글쎄요. 얼굴은 잘 못 봤는데… 검은 외투를 입고 있었어요."),
        WITNESS_REACT(Cut.ELDER_TALK, Speaker.MINU, Expression.SURPRISED,
                "검은 외투요?"),
        WITNESS_UNIFORM(Cut.CLOAK_MEMORY, Speaker.GRANDMA, Expression.NEUTRAL,
                "네. 안에는 나리랑 똑같은 옷을 입고 있었고요."),
        WITNESS_WHEN(Cut.ELDER_TALK, Speaker.CHEOLYONG, Expression.TENSE,
                "혹시 언제쯤이었습니까?"),
        WITNESS_BELL(Cut.ELDER_TALK, Speaker.GRANDMA, Expression.NEUTRAL,
                "나루 쪽에서 종소리가 들리기 전이었어요."),
        WITNESS_SHOW(Cut.BADGE,
                "민우가 주머니에서 이름이 지워진 경비대 장식을 꺼냈다."),
        WITNESS_PIN(Cut.ELDER_BADGE, Speaker.MINU, Expression.TENSE,
                "혹시 이런 장식도 달고 있었나요?"),
        WITNESS_YES(Cut.ELDER_BADGE, Speaker.GRANDMA, Expression.SURPRISED,
                "아, 맞아요! 저런 걸 가슴에 달고 있었어요."),
        WITNESS_SOURCE(Cut.ELDER_BADGE, Speaker.CHEOLYONG, Expression.SURPRISED,
                "민우야, 그걸 어디서 났어?"),
        WITNESS_PICKUP(Cut.ELDER_BADGE, Speaker.MINU, Expression.NEUTRAL,
                "관리소에서 도망치던 사람이 떨어뜨린 거예요."),
        WITNESS_LOOK(Cut.PIN_REVERSE,
                "철용은 장식의 뒷면을 확인하더니 미간을 찌푸렸다."),
        WITNESS_ERASED(Cut.PIN_REVERSE, Speaker.CHEOLYONG, Expression.TENSE,
                "이름이 지워져 있네…. 앞만 봐선 다 똑같은데."),
        WITNESS_RETURN(Cut.BADGE, "철용이 장식을 돌려주자 민우는 다시 주머니에 넣었다."),
        WITNESS_KEEPER(Cut.ELDER_TALK, Speaker.MINU, Expression.TENSE,
                "관리인 아저씨도 검은 외투 안에 경비대 옷을 입은 사람을 봤다고 하셨어요."),
        WITNESS_OFFICE(Cut.ELDER_TALK, Speaker.CHEOLYONG, Expression.SURPRISED,
                "관리소에서도?"),
        WITNESS_LOCK(Cut.ELDER_TALK, Speaker.MINU, Expression.NEUTRAL,
                "네. 그 사람이 수문을 닫고 관리인 아저씨를 가둬 버렸대요."),

        CROWD_LIGHTS(Cut.CROWD_STORE,
                "재이가 윗길 끝을 바라봤다. 나루 창고의 지붕 아래로 여러 개의 등불이 모여 있었다."),
        CROWD_WHY(Cut.ELDER_GUIDE, Speaker.JAEI, Expression.TENSE,
                "그런데 왜 하필 나루 창고로 모이라고 했을까요?"),
        CROWD_WIDE(Cut.ELDER_GUIDE, Speaker.MINU, Expression.NEUTRAL,
                "거기가 넓어서 그런 거 아니에요?"),
        CROWD_DOOR(Cut.ELDER_GUIDE, Speaker.JAEI, Expression.TENSE,
                "넓긴 한데… 거긴 문이 하나밖에 없어요."),
        CROWD_SHOCK(Cut.ELDER_GUIDE, Speaker.CHEOLYONG, Expression.SURPRISED,
                "문이 하나뿐이라고?"),
        CROWD_WINDOW(Cut.ELDER_GUIDE, Speaker.JAEI, Expression.NEUTRAL,
                "네. 문 옆에 작은 창문이 하나 있긴 한데, 어른이 드나들기는 어려워요."),
        CROWD_WATCH(Cut.CROWD_STORE,
                "철용은 주민들이 향하는 창고 쪽을 바라봤다."),
        CROWD_ODD(Cut.CROWD_STORE, Speaker.CHEOLYONG, Expression.TENSE,
                "민우야. 아무래도 이상하다."),
        CROWD_AGREE(Cut.CROWD_STORE, Speaker.MINU, Expression.TENSE,
                "네. 저도 같은 생각이에요."),
        CROWD_GO(Cut.CROWD_STORE, Speaker.CHEOLYONG, Expression.TENSE,
                "일단 창고부터 확인하자."),

        POST_RELOCK(Cut.WITNESS_LOCK,
                "구겨진 종이를 빼내자 서랍이 끝까지 닫혔다. 형서는 열쇠를 돌린 뒤 손잡이를 당겨 잠긴 걸 확인했다."),
        POST_LEAVE(Cut.POST_DEPARTURE,
                "형서는 두 장의 종이를 접어 품에 넣었다. 민우가 등불을 들고 앞장서서 초소를 나섰다."),
        POST_QUESTION(Cut.POST_DEPARTURE, Speaker.MINU, Expression.TENSE,
                "대장님, 아까 그 종이에 창고 문을 어떻게 하겠다는 걸까요?"),
        POST_WORRY(Cut.POST_DEPARTURE, Speaker.HYEONGSEO, Expression.TENSE,
                "나도 그게 마음에 걸려."),
        POST_SHELTER(Cut.POST_APPROACH, Speaker.MINU, Expression.NEUTRAL,
                "그런데 거긴 사람들이 대피하기에 나쁘지 않은 곳 아닌가요? 윗길에 있어서 물도 안 들어오고요."),
        POST_EXITS(Cut.POST_APPROACH, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "민우야, 아까 밧줄을 가지러 갔을 때 창고에 문이 몇 개 있었어?"),
        POST_ONE(Cut.POST_APPROACH, Speaker.MINU, Expression.NEUTRAL,
                "앞에 있는 문 하나뿐이었어요."),
        POST_TRAP(Cut.POST_APPROACH, Speaker.MINU, Expression.SURPRISED,
                "설마… 사람들을 안에 가두려는 걸까요?"),
        POST_HURRY(Cut.POST_APPROACH, Speaker.HYEONGSEO, Expression.TENSE,
                "그러기 전에 도착해야지. 서두르자."),

        VILLAGE_RELOCK(Cut.WITNESS_LOCK,
                "그 무렵, 혼자 초소에 들른 형서는 열려 있던 서랍을 다시 잠갔다. 밖에서 창고로 대피하라는 외침이 들리자 형서도 길을 나섰다."),
        VILLAGE_LEAVE(Cut.VILLAGE_APPROACH,
                "철용은 할머니와 할아버지에게 처마 밑에서 기다려 달라고 부탁한 뒤 창고로 향했다."),
        VILLAGE_QUEUE(Cut.VILLAGE_APPROACH, Speaker.JAEI, Expression.TENSE,
                "이상해요. 창고 앞에 사람들이 계속 서 있어요."),
        VILLAGE_SPACE(Cut.VILLAGE_APPROACH, Speaker.MINU, Expression.NEUTRAL,
                "안에 자리가 부족한 걸까요?"),
        VILLAGE_ROOM(Cut.VILLAGE_APPROACH, Speaker.JAEI, Expression.NEUTRAL,
                "아니요. 저 창고는 마을 사람들이 다 들어가도 자리가 남아요."),
        VILLAGE_RAIN(Cut.VILLAGE_APPROACH, Speaker.CHEOLYONG, Expression.TENSE,
                "그런데 왜 저렇게 비를 맞고 있는 거지?"),
        VILLAGE_PACE(Cut.VILLAGE_APPROACH, "세 사람은 걸음을 재촉했다."),

        STORE_ARRIVE(Cut.STORE_KNOCK,
                "창고 앞에 도착하자 나무문을 두드리는 소리가 빗소리 사이로 들려왔다."),
        STORE_KNOCK(Cut.STORE_KNOCK, Speaker.OUTSIDE_VILLAGER, Expression.TENSE,
                "이보세요! 우리도 좀 들여보내 주세요!"),
        STORE_ASK(Cut.STORE_KNOCK, Speaker.MINU, Expression.NEUTRAL,
                "무슨 일이세요?"),
        STORE_CLOSED(Cut.STORE_KNOCK, Speaker.OUTSIDE_VILLAGER, Expression.TENSE,
                "여기로 대피하라고 해서 왔는데, 안에서 문을 열어 주질 않아요."),
        STORE_PEOPLE(Cut.STORE_KNOCK, Speaker.MINU, Expression.SURPRISED,
                "안에 사람들이 있는 거예요?"),
        STORE_REPLY(Cut.STORE_KNOCK, Speaker.OUTSIDE_VILLAGER, Expression.NEUTRAL,
                "그럼요. 조금 전까지는 계속 사람들이 들어갔는데 갑자기 문을 닫아 버렸어요."),
        STORE_MAKE_ROOM(Cut.STORE_KNOCK, "주민들이 양옆으로 비켜서자 민우가 문 앞으로 다가갔다."),

        STORE_RECALL_DOOR(Cut.STORE_LIFT, Speaker.MINU, Expression.NEUTRAL,
                "아까도 문짝이 바닥에 걸려서 들어 올려야 했어요. 잠깐만요."),
        STORE_TRY_LIFT(Cut.STORE_LIFT, "민우는 오른쪽 문짝을 살짝 들어 올리며 밀었다."),
        STORE_CATCH(Cut.STORE_LIFT, "덜컥! 문은 조금 움직였지만, 안쪽에서 무언가에 걸리는 소리가 났다."),
        STORE_ODD(Cut.STORE_LIFT, Speaker.MINU, Expression.TENSE,
                "이상하네…. 아까는 이렇게 하면 열렸는데."),
        STORE_RECALL_WINDOW(Cut.STORE_PUSH, Speaker.MINU, Expression.NEUTRAL,
                "아까도 문이 안 열려서 재이 씨가 창문으로 들어갔었어요. 또 문짝이 걸린 걸까요?"),
        STORE_TRY_PUSH(Cut.STORE_PUSH, "민우가 어깨로 문을 밀었다."),
        STORE_THUD(Cut.STORE_PUSH, "덜컥! 문 안쪽에서 무거운 나무가 부딪히는 소리가 들렸다."),
        STORE_SOUND(Cut.STORE_PUSH, Speaker.MINU, Expression.TENSE,
                "아까랑은 소리가 다른데…."),

        STORE_LISTEN(Cut.STORE_LISTEN, "민우가 문틈 가까이 귀를 기울였다."),
        STORE_WHISPER(Cut.STORE_LISTEN, "안쪽에서 사람들이 작은 목소리로 이야기를 나누고 있었다."),
        STORE_HELLO(Cut.STORE_LISTEN, Speaker.MINU, Expression.TENSE,
                "저기요! 안에 계신 분들, 제 목소리 들리세요?"),
        STORE_VOICE(Cut.STORE_LISTEN, "잠시 후, 문 너머에서 남자의 목소리가 들려왔다."),
        STORE_REFUSE(Cut.STORE_BAR, Speaker.INSIDE_VILLAGER, Expression.TENSE,
                "돌아가세요! 문 안 열어 줄 겁니다!"),
        STORE_CAPTAIN(Cut.CAPTAIN_CALL, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "동문 경비대장 형서입니다. 밖에 아직 대피하지 못한 분들이 계십니다. 문 좀 열어 주시겠어요?"),
        STORE_GUARD(Cut.GUARD_CALL, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "동문 경비대원입니다. 밖에 주민들이 기다리고 있습니다. 문을 열어 주십시오."),
        STORE_STIR(Cut.STORE_BAR, "경비대라는 말에 창고 안이 술렁이기 시작했다."),
        STORE_SURPRISE(Cut.STORE_BAR, Speaker.INSIDE_VILLAGER, Expression.SURPRISED,
                "경비대라고요?"),
        STORE_LIE(Cut.STORE_BAR, Speaker.INSIDE_VILLAGER, Expression.ANGRY,
                "거짓말하지 마시오! 우리도 다 들었으니까!"),
        STORE_HEARD(Cut.STORE_LISTEN, Speaker.MINU, Expression.SURPRISED,
                "뭘 들으셨다는 거예요?"),
        STORE_THIEVES(Cut.STORE_BAR, Speaker.INSIDE_VILLAGER, Expression.TENSE,
                "도적들이 경비대 옷을 훔쳐 입고 마을을 돌아다닌다면서요!"),
        STORE_SHOCK(Cut.STORE_LISTEN, Speaker.MINU, Expression.SURPRISED, "네?"),
        STORE_WARNING(Cut.STORE_BAR, Speaker.INSIDE_VILLAGER, Expression.TENSE,
                "당신들이 아무리 경비대라고 해도 문을 열어 주지 말라고 했어요!"),

        STORE_DRAFT(Cut.DRAFT_ORDER, Speaker.MINU, Expression.TENSE,
                "대장님, 아까 그 종이에 적혀 있던 내용이…."),
        STORE_BARRED(Cut.CAPTAIN_CALL, Speaker.HYEONGSEO, Expression.TENSE,
                "그래. 주민들이 직접 문을 잠그게 한 거야."),
        STORE_WITNESS(Cut.CLOAK_MEMORY, Speaker.MINU, Expression.TENSE,
                "할머니가 말씀하셨던 그 사람일까요?"),
        STORE_EXPECTED(Cut.GUARD_CALL, Speaker.CHEOLYONG, Expression.TENSE,
                "아마도. 우리가 올 걸 미리 알고 있었던 모양이야."),

        STORE_CRY(Cut.STORE_VOICES, "그때 창고 안에서 아이의 울음소리가 들려왔다."),
        STORE_SOOTHE(Cut.STORE_VOICES, Speaker.VILLAGER_MOTHER, Expression.NEUTRAL,
                "괜찮아. 엄마 여기 있어. 조금만 참자."),
        STORE_FAMILIAR(Cut.STORE_VOICES, "아이를 달래는 목소리에 민우가 귀를 기울였다. 아까 윗길에서 만난 주민의 목소리와 닮아 있었다."),
        STORE_RECOGNIZE(Cut.STORE_VOICES, Speaker.MINU, Expression.SURPRISED,
                "잠깐만요. 저 목소리…."),
        STORE_STEP(Cut.STORE_VOICES, "민우가 창문 가까이 다가갔다."),
        STORE_FAMILY(Cut.STORE_VOICES, Speaker.MINU, Expression.TENSE,
                "혹시 나루지기님 가족분도 안에 계세요?"),
        STORE_APPEAR(Cut.STORE_MOTHER, "잠시 후, 아이를 안은 주민이 창문 가까이 모습을 드러냈다."),
        STORE_GREET(Cut.STORE_MOTHER, Speaker.VILLAGER_MOTHER, Expression.SURPRISED,
                "어머! 아까 그분이잖아요!"),
        STORE_YES(Cut.STORE_MOTHER, Speaker.MINU, Expression.TENSE, "맞아요. 저예요!"),
        STORE_FATHER(Cut.STORE_MOTHER, Speaker.VILLAGER_MOTHER, Expression.TENSE,
                "우리 아이 아버지는요? 어떻게 됐어요?"),
        STORE_SAFE(Cut.STORE_MOTHER, Speaker.MINU, Expression.NEUTRAL,
                "무사히 구해 드렸어요. 발을 다치셔서 지금은 윗길에 있는 이웃집에서 쉬고 계세요."),
        STORE_RELIEF(Cut.STORE_MOTHER, Speaker.VILLAGER_MOTHER, Expression.HAPPY,
                "정말요? 아이고… 정말 다행이다."),
        STORE_WHO(Cut.STORE_MOTHER, Speaker.MINU, Expression.TENSE,
                "그런데 여기 계신 분들한테 문을 잠그라고 한 사람이 누구예요?"),
        STORE_ESCORT(Cut.STORE_MOTHER, Speaker.VILLAGER_MOTHER, Expression.NEUTRAL,
                "저희를 여기까지 데려다주신 경비대 나리요."),
        STORE_COAT(Cut.STORE_MOTHER, Speaker.MINU, Expression.TENSE,
                "혹시 검은 외투를 입고 있었나요?"),
        STORE_CONFIRM(Cut.STORE_MOTHER, Speaker.VILLAGER_MOTHER, Expression.NEUTRAL, "네. 맞아요."),
        STORE_WHERE(Cut.STORE_MOTHER, Speaker.MINU, Expression.NEUTRAL,
                "그분은 다들 들어오고 나서 어디로 가셨어요?"),
        STORE_PUZZLED(Cut.STORE_MOTHER, "주민은 의아한 표정으로 민우를 바라봤다."),
        STORE_WHERE_REPLY(Cut.STORE_MOTHER, Speaker.VILLAGER_MOTHER, Expression.NEUTRAL,
                "어디로 가다니요?"),
        STORE_CLARIFY(Cut.STORE_MOTHER, Speaker.MINU, Expression.NEUTRAL,
                "네. 여기까지 데려다주신 경비대원이 어디로 가셨는지 아시나요?"),
        STORE_HERE(Cut.STORE_GLANCE, Speaker.VILLAGER_MOTHER, Expression.NEUTRAL,
                "아직 여기 계시는데요?"),

        STORE_LOOK(Cut.STORE_PEEK, "주민이 아이를 안고 옆으로 비켜섰다. 민우는 창턱을 짚고 몸을 끌어올려 주민이 바라본 쪽을 살폈다."),
        STORE_BACK(Cut.CLOAK_BACK, "사람들 사이에 검은 외투를 입은 남자가 서 있었다."),
        STORE_STARTLE(Cut.CLOAK_BACK, Speaker.MINU, Expression.TENSE, "……!"),
        STORE_TURN(Cut.CLOAK_TURN, "그 순간, 남자가 창문 쪽으로 고개를 돌렸다."),
        STORE_DUCK(Cut.STORE_DUCK, "민우는 얼른 창문 아래로 몸을 숙였다."),

        CLOAK_WAIT(Cut.STORE_DUCK, "민우는 입을 다물고 숨을 죽였다. 창고 안쪽에서 발소리가 점점 가까워졌다."),
        CLOAK_SEEN(Cut.STORE_DUCK, Speaker.MINU, Expression.TENSE, "설마… 나를 본 건가?"),
        CLOAK_SHADOW(Cut.CLOAK_SHADOW, "창문을 통해 새어 나오던 불빛이 사람의 그림자에 가려졌다."),
        CLOAK_ASK(Cut.CLOAK_QUESTION, Speaker.BLACK_CLOAK, Expression.NEUTRAL, "방금 누구랑 이야기하고 있었소?"),
        CLOAK_HELP(Cut.CLOAK_QUESTION, Speaker.VILLAGER_MOTHER, Expression.TENSE,
                "아, 아까 저희를 도와주셨던 분인데요."),
        CLOAK_WHO(Cut.CLOAK_QUESTION, Speaker.BLACK_CLOAK, Expression.NEUTRAL, "어떤 분 말이오?"),
        CLOAK_FATHER(Cut.CLOAK_QUESTION, Speaker.VILLAGER_MOTHER, Expression.NEUTRAL,
                "저희 아이 아버지를 구하러 가셨던 분이에요."),
        CLOAK_PAUSE(Cut.CLOAK_QUESTION, "잠시 침묵이 흘렀다."),
        CLOAK_WHERE(Cut.CLOAK_QUESTION, Speaker.BLACK_CLOAK, Expression.NEUTRAL, "그분은 어디로 갔소?"),
        CLOAK_UNSURE(Cut.CLOAK_QUESTION, Speaker.VILLAGER_MOTHER, Expression.NEUTRAL,
                "글쎄요. 방금까지 여기 계셨는데…."),

        CLOAK_LEAN(Cut.CLOAK_LOOK, "남자가 창밖으로 고개를 내밀었다. 민우는 한쪽 무릎을 꿇은 채 벽에 몸을 바짝 붙였다."),
        CLOAK_STILL(Cut.CLOAK_LOOK, Speaker.MINU, Expression.TENSE, "……."),
        CLOAK_SCAN(Cut.CLOAK_LOOK, "남자는 창고 앞에 모여 있는 주민들을 한동안 살펴봤다."),
        CLOAK_WARN(Cut.CLOAK_LOOK, Speaker.BLACK_CLOAK, Expression.NEUTRAL,
                "밖에 있는 사람들과는 더 이상 이야기하지 마시오."),
        CLOAK_BUT(Cut.CLOAK_LOOK, Speaker.VILLAGER_MOTHER, Expression.NEUTRAL, "하지만 그분은…."),
        CLOAK_THIEVES(Cut.CLOAK_LOOK, Speaker.BLACK_CLOAK, Expression.TENSE,
                "도적이 어떤 모습으로 나타날지 모르잖소. 아이도 있으니 조심하는 게 좋을 거요."),
        CLOAK_YES(Cut.CLOAK_LOOK, Speaker.VILLAGER_MOTHER, Expression.TENSE, "……네."),
        CLOAK_RETREAT(Cut.STORE_DUCK, "남자가 창문 안쪽으로 고개를 거둬들였다."),

        SIGNAL_RISE(Cut.STORE_DUCK, "남자가 물러난 것을 확인한 민우는 천천히 자리에서 일어나려 했다. 그때였다."),
        KNOCK_THREE(Cut.CLOAK_TAP, "똑. 똑. 똑."),
        SIGNAL_SOUND(Cut.CLOAK_TAP, Speaker.MINU, Expression.SURPRISED, "무슨 소리지?"),
        SIGNAL_ANSWER(Cut.SIGNAL_STEPS, "잠시 후, 창고 앞에 모여 있던 주민들 사이에서 비슷한 소리가 들려왔다."),
        KNOCK_TWO(Cut.SIGNAL_STEPS, "똑. 똑."),
        SIGNAL_DOUBT(Cut.STORE_DUCK, Speaker.MINU, Expression.TENSE, "누가 대답한 건가?"),
        SIGNAL_WALK(Cut.SIGNAL_STEPS, "주민들 사이에 서 있던 누군가가 천천히 창고 옆으로 걸어오기 시작했다."),
        SIGNAL_HIDE(Cut.SIGNAL_HIDE, "민우는 몸을 낮춘 채 창고 옆 길 가장자리의 쌓인 돌 뒤로 조심스럽게 이동했다."),
        SIGNAL_NEAR(Cut.SIGNAL_HIDE, Speaker.MINU, Expression.TENSE, "이쪽으로 오잖아…."),

        SIGNAL_HEEL(Cut.SIGNAL_HEEL_STONE, "남자는 창고로 향하는 돌길의 왼쪽 가장자리를 밟고 지나갔다. 돌길 왼쪽의 젖은 흙에 방금 남긴 왼발 자국이 보였다. 뒤꿈치 왼쪽이 삼각형 모양으로 비어 있었다."),
        SIGNAL_PRINT(Cut.SIGNAL_HEEL_STONE, Speaker.MINU, Expression.SURPRISED, "저 발자국…!"),
        SIGNAL_RECALL(Cut.TRACK_HEEL, "초소 앞에서 발견했던 발자국이 민우의 머릿속을 스쳤다."),
        SIGNAL_POST(Cut.SIGNAL_HIDE, Speaker.MINU, Expression.TENSE, "초소에 들어갔던 사람이 여기 있었어?"),
        SIGNAL_COAT(Cut.SIGNAL_STEPS, Speaker.MINU, Expression.NEUTRAL, "저 옷은 아까…."),
        SIGNAL_DOOR(Cut.STORE_KNOCK, "민우는 창고 앞에 도착했을 때 문을 두드리며 열어 달라고 외치던 사람을 떠올렸다."),
        SIGNAL_VILLAGE(Cut.STORE_KNOCK, Speaker.MINU, Expression.SURPRISED, "아까 나랑 이야기했던 분이잖아?"),

        SIGNAL_HAT(Cut.SIGNAL_HAT, "밀짚모자를 쓴 주민이 주변을 살피더니 창문 아래에 멈춰 섰다."),
        SIGNAL_ME(Cut.SIGNAL_HAT, Speaker.OUTSIDE_VILLAGER, Expression.NEUTRAL, "저입니다."),
        SIGNAL_VOICE(Cut.SIGNAL_HAT, "창문 안쪽에서 낮은 목소리가 들려왔다."),
        SIGNAL_OUTSIDE(Cut.SIGNAL_HAT, Speaker.BLACK_CLOAK, Expression.NEUTRAL, "밖은 어떻지?"),
        SIGNAL_GUARD(Cut.SIGNAL_HAT, Speaker.OUTSIDE_VILLAGER, Expression.TENSE, "경비대가 와 있습니다."),
        SIGNAL_CAPTAIN(Cut.SIGNAL_HAT, Speaker.OUTSIDE_VILLAGER, Expression.TENSE, "대장까지 직접 왔습니다."),
        SIGNAL_NAME(Cut.SIGNAL_HAT, Speaker.BLACK_CLOAK, Expression.SURPRISED, "형서가?"),
        SIGNAL_ALONE(Cut.SIGNAL_HAT, Speaker.OUTSIDE_VILLAGER, Expression.NEUTRAL,
                "철용이라는 대원 한 명입니다. 대장은 아직 보이지 않습니다."),
        SIGNAL_REPLY(Cut.SIGNAL_HAT, Speaker.BLACK_CLOAK, Expression.NEUTRAL, "그래?"),
        SIGNAL_EARLY(Cut.SIGNAL_HAT, Speaker.BLACK_CLOAK, Expression.NEUTRAL, "생각보다 일찍 왔군."),
        SIGNAL_ASK(Cut.SIGNAL_HAT, Speaker.OUTSIDE_VILLAGER, Expression.TENSE, "어떻게 할까요?"),
        SIGNAL_GIVE(Cut.SIGNAL_HAT, Speaker.BLACK_CLOAK, Expression.NEUTRAL, "우선 이걸 가져가."),
        SIGNAL_HAND(Cut.SIGNAL_NOTE, "창문 밖으로 검은 소매가 나타났다. 남자의 손에는 작게 접힌 종이 한 장이 들려 있었다."),
        SIGNAL_PAIR(Cut.SIGNAL_NOTE, Speaker.MINU, Expression.SURPRISED, "두 사람이 한패였어…?"),

        PAPER_SLIP(Cut.PAPER_FALL, "주민이 종이를 받아 들려는 순간, 젖은 손에서 종이가 미끄러졌다."),
        PAPER_OOPS(Cut.PAPER_FALL, Speaker.OUTSIDE_VILLAGER, Expression.SURPRISED, "앗!"),
        PAPER_WIND(Cut.PAPER_FALL, "바람에 날린 종이가 젖은 돌바닥을 따라 민우가 숨어 있는 쪽으로 밀려왔다."),
        PAPER_FEET(Cut.PAPER_CHOICE, "민우의 발치에 종이가 멈췄다."),
        PAPER_ORDER(Cut.PAPER_CHOICE, Speaker.BLACK_CLOAK, Expression.TENSE, "뭐 하는 거야! 얼른 주워!"),
        PAPER_APPROACH(Cut.PAPER_CHOICE, "주민이 몸을 돌려 종이를 향해 다가왔다."),
        PAPER_THINK(Cut.PAPER_CHOICE, Speaker.MINU, Expression.TENSE,
                "지금이라면 종이를 가져갈 수 있어. 하지만 들키면 저 사람이 어디로 가는지는 알아낼 수 없을 텐데…."),
        PAPER_CHOICE(Cut.PAPER_CHOICE, "주민이 손을 뻗기 전에 결정해야 한다."),

        TAKE_FIRST(Cut.TAKE_PANELS, "민우는 주민보다 한발 먼저 종이를 집어 들었다."),
        TAKE_SHOCK(Cut.PAPER_TAKEN, Speaker.OUTSIDE_VILLAGER, Expression.SURPRISED, "너…!"),
        TAKE_ASK(Cut.PAPER_TAKEN, Speaker.MINU, Expression.TENSE, "이게 뭐예요?"),
        TAKE_LOOK(Cut.PAPER_TAKEN, "주민은 민우와 창문을 번갈아 바라봤다."),
        TAKE_RUN(Cut.PAPER_TAKEN, Speaker.BLACK_CLOAK, Expression.ANGRY, "도망가!"),
        TAKE_DROP(Cut.PAPER_FLIGHT, "주민은 등에 메고 있던 짐을 내던지고 빗속으로 달아났다."),
        TAKE_WAIT(Cut.PAPER_FLIGHT, Speaker.MINU, Expression.SURPRISED, "잠깐만요!"),
        TAKE_OPEN(Cut.PAPER_OPEN, "민우는 달아나는 주민을 바라보다가 손에 쥔 종이를 펼쳤다."),

        FOLLOW_HIDE(Cut.FOLLOW_PANELS, "민우는 종이에서 손을 거두고 숨을 죽였다."),
        FOLLOW_PICK(Cut.PAPER_PICKUP, "주민은 떨어진 종이를 집어 품에 넣었다."),
        FOLLOW_GO(Cut.PAPER_PICKUP, Speaker.OUTSIDE_VILLAGER, Expression.NEUTRAL, "다녀오겠습니다."),
        FOLLOW_HURRY(Cut.PAPER_PICKUP, Speaker.BLACK_CLOAK, Expression.NEUTRAL, "서둘러. 날이 밝기 전에 끝내야 해."),
        FOLLOW_STEPS(Cut.PAPER_STAIRS, "주민이 창고 오른쪽 돌계단을 내려가기 시작했다."),
        FOLLOW_WAIT(Cut.PAPER_STAIRS, "민우는 주민과 충분히 거리가 벌어질 때까지 기다렸다."),
        FOLLOW_WHERE(Cut.PAPER_TRAIL, Speaker.MINU, Expression.TENSE, "대체 어디로 가는 거지?"),
        FOLLOW_TRAIL(Cut.PAPER_TRAIL, "민우는 발소리를 죽이며 주민의 뒤를 따랐다."),

        PAPER_LATE(Cut.PAPER_PICKUP, "민우가 망설이는 사이 주민이 종이를 집어 들었다."),
        LATE_STILL(Cut.PAPER_FOUND, "그러나 주민은 곧바로 자리를 떠나지 않았다."),
        LATE_WHO(Cut.PAPER_FOUND, Speaker.OUTSIDE_VILLAGER, Expression.TENSE, "……거기 누구야?"),
        LATE_STARTLE(Cut.PAPER_FOUND, "민우는 흠칫 놀랐다."),
        LATE_GAZE(Cut.PAPER_FOUND, "주민의 시선은 돌 아래 고여 있는 빗물을 향해 있었다."),
        LATE_IMAGE(Cut.PAPER_REFLECTION, "물 위에 민우의 모습이 어렴풋이 비치고 있었다."),
        LATE_FOUND(Cut.PAPER_LATE_PANELS, Speaker.OUTSIDE_VILLAGER, Expression.SURPRISED, "아까 그 녀석이잖아!"),
        LATE_FLEE(Cut.PAPER_FLIGHT, "주민은 종이를 움켜쥐고 달아났다."),
        LATE_LOST(Cut.PAPER_FLIGHT, Speaker.MINU, Expression.TENSE, "이런…!"),
        LATE_BUNDLE(Cut.PAPER_BUNDLE, "그때 주민이 급하게 떨어뜨리고 간 짐 사이에서 작은 물건 하나가 굴러 나왔다."),

        LETTER_WIPE(Cut.LETTER_WIPE, "민우는 처마 아래로 들어가 종이에 묻은 빗물을 소매로 조심스럽게 닦아 냈다."),
        LETTER_WHAT(Cut.LETTER_WIPE, Speaker.MINU, Expression.NEUTRAL, "뭐라고 적혀 있는 거지?"),
        LETTER_FIRST(Cut.LETTER_WIPE, "첫 줄을 읽던 민우의 눈이 커졌다."),
        LETTER_NAME(Cut.LETTER_WIPE, Speaker.MINU, Expression.SURPRISED, "만복 아저씨…?"),
        LETTER_READ(Cut.FORGERY, "민우는 종이에 적힌 글을 끝까지 읽어 내려갔다."),
        LETTER_HURT(Cut.FORGERY, Speaker.MINU, Expression.SURPRISED, "내가 다쳤다고?"),
        LETTER_AGAIN(Cut.FORGERY, "민우는 자신의 이름이 적힌 부분을 다시 한번 읽었다."),
        LETTER_LURE(Cut.FORGERY, Speaker.MINU, Expression.TENSE, "이걸 만복 아저씨한테 전하려고 했던 거야?"),

        LETTER_TREE(Cut.FAR_LIGHT, Speaker.MINU, Expression.SURPRISED, "잠깐만. 강 건너편에 있는 큰 나무라면…."),
        LETTER_RECALL(Cut.FAR_LIGHT, "민우는 나루에서 봤던 배와 숲속으로 사라지던 등불을 떠올렸다."),
        LETTER_BOAT(Cut.FAR_LIGHT, Speaker.MINU, Expression.TENSE, "그때 봤던 배가 거기에 있었잖아."),
        LETTER_SUSPECT(Cut.FAR_DARK, Speaker.MINU, Expression.TENSE, "설마 만복 아저씨를 데려가려고 준비해 둔 건가?"),
        LETTER_RIVER(Cut.LETTER_WIPE, Speaker.MINU, Expression.TENSE, "그런데 왜 하필 강 건너편으로 데려가려는 거지?"),
        LETTER_GATHER(Cut.LETTER_GATHER, "민우는 주민이 버리고 간 짐을 챙겨 창고 정문으로 돌아갔다."),

        REPORT_CALL(Cut.REPORT_CAPTAIN, Speaker.MINU, Expression.TENSE, "대장님! 방금 저쪽으로 뛰어간 사람 보셨어요?"),
        REPORT_HAT(Cut.REPORT_CAPTAIN, Speaker.HYEONGSEO, Expression.SURPRISED,
                "밀짚모자 쓴 사람 말이야? 봤어. 왜 그래?"),
        REPORT_PASS_NOTE(Cut.REPORT_CAPTAIN, Speaker.MINU, Expression.TENSE,
                "창고 안에 있는 검은 외투의 남자가 그 사람한테 이걸 건네줬어요."),
        REPORT_READ(Cut.LETTER_CAPTAIN, "형서는 민우가 건넨 종이를 펼쳤다."),
        REPORT_NAME(Cut.LETTER_CAPTAIN, Speaker.HYEONGSEO, Expression.TENSE, "……또 내 이름이네."),
        REPORT_TRICK(Cut.LETTER_CAPTAIN, Speaker.MINU, Expression.TENSE,
                "저를 핑계로 만복 아저씨를 데려가려고 했던 것 같아요."),
        REPORT_WHERE(Cut.LETTER_CAPTAIN, Speaker.HYEONGSEO, Expression.NEUTRAL, "만복 아저씨는 지금 어디 계셔?"),
        REPORT_SHOP(Cut.LETTER_CAPTAIN, Speaker.MINU, Expression.NEUTRAL, "제가 나올 때는 대장간에 계셨어요."),
        REPORT_RUSH_CAPTAIN(Cut.LETTER_CAPTAIN, Speaker.HYEONGSEO, Expression.TENSE,
                "그 사람이 도망쳤다면 만복 아저씨에게 가고 있을 수도 있어. 서두르자."),

        REPORT_GUARD(Cut.REPORT_GUARD, Speaker.MINU, Expression.TENSE, "철용 아저씨! 이것 좀 봐 주세요!"),
        REPORT_WHAT(Cut.REPORT_GUARD, Speaker.CHEOLYONG, Expression.SURPRISED, "왜 그래? 뭔데?"),
        REPORT_EXPLAIN(Cut.REPORT_GUARD, Speaker.MINU, Expression.TENSE,
                "창고 안에 있는 검은 외투의 남자가 다른 사람한테 이걸 건네줬어요."),
        REPORT_TURN(Cut.LETTER_GUARD, "철용이 종이를 읽더니 민우를 바라봤다."),
        REPORT_WELL(Cut.LETTER_GUARD, Speaker.CHEOLYONG, Expression.SURPRISED, "네가 다쳤다고? 멀쩡히 여기 있는데?"),
        REPORT_LIE(Cut.LETTER_GUARD, Speaker.MINU, Expression.TENSE, "만복 아저씨를 속여서 데려가려는 것 같아요."),
        REPORT_WARN(Cut.LETTER_GUARD, Speaker.JAEI, Expression.SURPRISED, "그럼 빨리 알려 드려야 하는 거 아니에요?"),
        REPORT_RUSH_GUARD(Cut.LETTER_GUARD, Speaker.CHEOLYONG, Expression.TENSE,
                "그래. 그 사람이 우리보다 먼저 도착할지도 몰라."),

        SMITH_STEPS(Cut.PAPER_TRAIL, "밀짚모자를 쓴 주민은 돌계단을 내려간 뒤 마을 안쪽으로 향했다."),
        SMITH_HIDE(Cut.SMITH_ALLEY, "민우는 주민이 뒤를 돌아볼 때마다 담벼락에 몸을 숨겼다."),
        SMITH_LANE(Cut.SMITH_ALLEY, Speaker.MINU, Expression.TENSE, "이쪽 길은…."),
        SMITH_CORNER(Cut.SMITH_ALLEY, "모퉁이를 돌자 익숙한 건물이 눈에 들어왔다."),
        SMITH_HOME(Cut.SMITH_ALLEY, Speaker.MINU, Expression.SURPRISED, "우리 대장간이잖아?"),
        SMITH_STOP(Cut.SMITH_ALLEY, "주민은 대장간 앞에서 걸음을 멈추더니 등에 멘 짐을 내려놓았다."),
        SMITH_NOTE(Cut.SMITH_KNOCK, "품에서 조금 전 건네받은 종이를 꺼냈다."),
        SMITH_WHY(Cut.SMITH_KNOCK, Speaker.MINU, Expression.TENSE, "저걸 왜 우리 대장간에…?"),
        SMITH_KNOCK(Cut.SMITH_KNOCK, "주민이 대장간 문을 두드렸다."),
        SMITH_CALL(Cut.SMITH_KNOCK, Speaker.OUTSIDE_VILLAGER, Expression.NEUTRAL, "계십니까? 만복 어르신 계십니까?"),
        SMITH_VOICE(Cut.SMITH_KNOCK, "잠시 후, 대장간 안에서 익숙한 목소리가 들려왔다."),
        SMITH_WHO(Cut.SMITH_KNOCK, Speaker.MANBOK, Expression.NEUTRAL, "이 아침부터 누구시오?"),
        SMITH_OPEN(Cut.SMITH_TALK, "대장간 문이 열리고 만복이 모습을 드러냈다."),
        SMITH_ASK(Cut.SMITH_TALK, Speaker.OUTSIDE_VILLAGER, Expression.TENSE,
                "혹시 민우라는 아이가 여기서 일하고 있습니까?"),
        SMITH_BOY(Cut.SMITH_TALK, Speaker.MANBOK, Expression.NEUTRAL, "그렇소만. 우리 민우가 왜 그러시오?"),
        SMITH_ACCIDENT(Cut.SMITH_TALK, Speaker.OUTSIDE_VILLAGER, Expression.SAD, "수문에서 사고가 났습니다."),
        SMITH_SHOCK(Cut.SMITH_TALK, Speaker.MANBOK, Expression.SURPRISED, "사고라니?"),
        SMITH_INJURY(Cut.SMITH_TALK, Speaker.OUTSIDE_VILLAGER, Expression.TENSE,
                "그 아이가 많이 다쳤습니다. 형서 대장님께서 어르신을 모셔 오라고 하셨습니다."),
        SMITH_HURT(Cut.SMITH_TALK, Speaker.MANBOK, Expression.SURPRISED, "뭐라고? 민우가 다쳤다고?"),
        SMITH_OFFER(Cut.SMITH_OFFER, "주민이 만복에게 종이를 건넸다."),
        SMITH_ORDER(Cut.SMITH_OFFER, Speaker.OUTSIDE_VILLAGER, Expression.NEUTRAL,
                "대장님께서 직접 써 주신 글입니다. 확인해 보십시오."),
        SMITH_READ(Cut.SMITH_READ, "만복은 서둘러 종이를 펼쳤다."),
        SMITH_LIE(Cut.SMITH_READ, Speaker.MINU, Expression.SURPRISED, "저 사람이 지금 무슨 소리를 하는 거야?"),

        SMITH_WATCH(Cut.LOOK_STREET, "만복이 글을 읽는 동안 주민은 골목 이쪽저쪽을 살폈다."),
        SMITH_RISK(Cut.LOOK_STREET, Speaker.MINU, Expression.TENSE, "지금 뛰어나가면 저 사람은 날 보자마자 도망치겠지."),
        SMITH_WINDOW(Cut.LOOK_STREET, "민우는 대장간 문 옆에 있는 작은 창문을 바라봤다. 창문까지 가려면 골목을 가로질러야 했다."),
        SMITH_PLAN(Cut.LOOK_STREET, Speaker.MINU, Expression.NEUTRAL, "저쪽으로 가면 아저씨한테 몰래 알릴 수 있겠어."),
        SMITH_TEST(Cut.LOOK_STREET, "주민이 등을 돌리면 이동하세요"),
        SMITH_CROSS(Cut.SMITH_CROSS, "민우는 주민이 고개를 돌린 틈을 타 골목을 가로질렀다."),
        SMITH_TAP(Cut.SMITH_TAP, "대장간 옆 창문에 다가간 민우가 손가락으로 창틀을 가볍게 두드렸다."),
        SMITH_WHISPER(Cut.SMITH_TAP, Speaker.MINU, Expression.TENSE, "아저씨. 저예요, 민우."),
        SMITH_EYES(Cut.SMITH_TAP, "창문 쪽을 바라본 만복의 눈이 커졌다."),
        SMITH_STARTLE(Cut.SMITH_TAP, Speaker.MANBOK, Expression.SURPRISED, "……!"),
        SMITH_HUSH(Cut.SMITH_SIGNAL, "민우가 입술에 손가락을 가져다 댔다."),
        SMITH_SECRET(Cut.SMITH_SIGNAL, Speaker.MINU, Expression.TENSE, "저 사람한테는 제가 여기 있다고 말하지 마세요."),
        SMITH_NOD(Cut.SMITH_SIGNAL, "만복은 잠시 민우를 바라보다가 작게 고개를 끄덕였다."),

        SMITH_SPOTTED(Cut.LOOK_PLAYER, "민우가 골목을 건너는 순간, 주민이 고개를 돌렸다."),
        SMITH_YOU(Cut.LOOK_PLAYER, Speaker.OUTSIDE_VILLAGER, Expression.SURPRISED, "너…!"),
        SMITH_MINU(Cut.SMITH_READ, Speaker.MANBOK, Expression.SURPRISED, "민우야?"),
        SMITH_GRAB(Cut.SMITH_GRAB, "주민은 만복의 손에 들린 종이를 낚아채더니 골목 아래로 달아났다."),
        SMITH_MISSED(Cut.SMITH_REUNION, Speaker.MINU, Expression.TENSE, "아, 이런!"),
        SMITH_CONFUSED(Cut.SMITH_REUNION, Speaker.MANBOK, Expression.SURPRISED,
                "너 많이 다쳤다더니… 이게 대체 어떻게 된 일이냐?"),

        CASE_PICK(Cut.PAPER_BUNDLE, "민우는 바닥에 떨어진 작은 금속 통을 집어 들었다."),
        CASE_WHAT(Cut.PAPER_BUNDLE, Speaker.MINU, Expression.NEUTRAL, "이건 뭐지?"),
        CASE_OPEN(Cut.CASE_OPEN, "통의 뚜껑을 열자 안에서 붉은 인주가 묻은 작은 도장이 나왔다."),
        CASE_SEAL(Cut.CASE_OPEN, Speaker.MINU, Expression.SURPRISED, "도장이잖아?"),
        CASE_CHECK(Cut.CASE_OPEN, "민우가 도장을 뒤집어 밑면을 살펴봤다."),
        CASE_REVERSE(Cut.CASE_OPEN, Speaker.MINU, Expression.NEUTRAL, "글자가 거꾸로 돼 있어서 잘 모르겠네."),
        CASE_SEARCH(Cut.CASE_PAPER, "민우가 주민이 버리고 간 짐을 살펴보자 안에서 빈 종이 몇 장이 나왔다."),
        CASE_SHEET(Cut.BLANK, "민우는 짐에서 꺼낸 종이를 돌 위에 펼쳤다."),
        CASE_TRY(Cut.BLANK, Speaker.MINU, Expression.NEUTRAL, "찍어 보면 알겠지?"),
        CASE_TEST(Cut.BLANK, "도장을 종이 위로 끌어 놓으세요"),
        CASE_COMPARE(Cut.BLANK, "민우는 종이에 찍힌 붉은 문양을 보자 아까 본 명령서를 떠올렸다."),
        CASE_MATCH(Cut.BLANK, Speaker.MINU, Expression.SURPRISED, "이거… 아까 그 명령서에 있던 도장인데?"),
        CASE_DRAWER(Cut.SEAL_DRAWER, Speaker.MINU, Expression.TENSE, "그런데 대장님 도장은 분명히 초소에 있었잖아."),
        CASE_RECALL(Cut.SEAL_DRAWER, "초소에서 형서가 서랍을 열어 도장을 확인하던 모습이 떠올랐다."),
        CASE_COPY(Cut.CASE_OPEN, Speaker.MINU, Expression.SURPRISED, "설마 똑같은 걸 하나 더 만든 거야?"),
        CASE_POST(Cut.CASE_OPEN, Speaker.MINU, Expression.TENSE, "대장님은 도장을 초소에 보관한다고 하셨는데…."),
        CASE_THEFT(Cut.CASE_OPEN, Speaker.MINU, Expression.SURPRISED, "저 사람이 훔쳐 온 건가?"),

        TICKET_SEARCH(Cut.CASE_PAPER, "민우가 짐을 조금 더 풀어 보니 빈 종이와 붓, 인주 아래에 작은 나무패가 하나 있었다."),
        TICKET_NOTICE(Cut.CASE_PAPER, Speaker.MINU, Expression.NEUTRAL, "어?"),
        TICKET_WIPE(Cut.TICKET_MARK, "민우는 나무패에 묻은 흙을 손가락으로 닦아 냈다."),
        TICKET_WHY(Cut.TICKET_MARK, Speaker.MINU, Expression.SURPRISED, "이게 왜 여기 있지?"),
        TICKET_RECALL(Cut.TICKET_MEMORY, "대장간에서 만복이 손님에게 나무패를 건네던 모습이 떠올랐다."),
        TICKET_USE(Cut.TICKET_MEMORY, "물건을 맡긴 손님이 나중에 자기 물건을 찾아갈 수 있도록 나눠 주는 표시였다."),
        TICKET_SHOP(Cut.TICKET_MARK, Speaker.MINU, Expression.TENSE, "우리 대장간에서 쓰는 건데…."),
        TICKET_TURN(Cut.TICKET_NUMBER, "민우가 나무패를 뒤집자 뒷면에 숫자 하나가 새겨져 있었다."),
        TICKET_READ(Cut.TICKET_NUMBER, Speaker.MINU, Expression.NEUTRAL, "열일곱 번…."),
        TICKET_ASK(Cut.TICKET_NUMBER, Speaker.MINU, Expression.TENSE, "만복 아저씨한테 물어봐야겠어. 누가 뭘 맡겼던 건지."),

        SEND_TOGETHER(Cut.LETTER_CAPTAIN, Speaker.MINU, Expression.TENSE, "대장님도 같이 가시는 거예요?"),
        SEND_STAY(Cut.LETTER_CAPTAIN, Speaker.HYEONGSEO, Expression.TENSE,
                "아니. 창고 안에 저 사람을 그대로 두고 갈 수는 없어."),
        SEND_FIRST(Cut.LETTER_CAPTAIN, Speaker.MINU, Expression.NEUTRAL, "그럼 제가 먼저 가볼게요."),
        SEND_EXPLAIN(Cut.LETTER_CAPTAIN, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "그래. 만복 아저씨한테 무슨 일이 있었는지 설명해 드리고, 당분간 대장간에서 나오지 말라고 전해 줘."),
        SEND_YES(Cut.LETTER_CAPTAIN, Speaker.MINU, Expression.NEUTRAL, "네. 알겠어요."),
        SEND_CALL(Cut.LETTER_CAPTAIN, Speaker.HYEONGSEO, Expression.TENSE, "그리고 민우야."),
        SEND_REPLY(Cut.LETTER_CAPTAIN, Speaker.MINU, Expression.NEUTRAL, "네?"),
        SEND_CAUTION(Cut.LETTER_CAPTAIN, Speaker.HYEONGSEO, Expression.TENSE,
                "그 사람을 다시 만나더라도 혼자 쫓아가지는 마."),

        SEND_GO(Cut.LETTER_GUARD, Speaker.CHEOLYONG, Expression.NEUTRAL, "민우야. 너는 먼저 대장간으로 가 봐."),
        SEND_GUARD(Cut.LETTER_GUARD, Speaker.MINU, Expression.NEUTRAL, "철용 아저씨는요?"),
        SEND_WORRY(Cut.LETTER_GUARD, Speaker.CHEOLYONG, Expression.TENSE,
                "난 여기 남아 있어야겠어. 안에 있는 사람들이 걱정돼서."),
        SEND_OFFER(Cut.LETTER_GUARD, Speaker.JAEI, Expression.NEUTRAL, "그럼 제가 같이 갈게요!"),
        SEND_JAEI(Cut.LETTER_GUARD, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "재이야, 넌 나랑 여기 남아 줘. 내가 경비대 옷을 입고 있으니 안에선 날 도적으로 의심하잖아."),
        SEND_MOTHER(Cut.LETTER_GUARD, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "아까 네가 도와드린 나루지기 아내분이 안에 계셔. 그분을 창가로 불러서 문을 열어 달라고 부탁해 줄래?"),
        SEND_WINDOW(Cut.LETTER_GUARD, Speaker.JAEI, Expression.NEUTRAL, "네. 제가 창문 쪽에서 불러 볼게요."),
        SEND_LEAVE(Cut.LETTER_GUARD, Speaker.MINU, Expression.NEUTRAL, "그럼 제가 먼저 가볼게요."),

        FORGE_RETURN(Cut.FORGE_RUSH, "민우는 명령서를 돌려받아 품에 넣고 대장간으로 달려갔다."),
        FORGE_LIGHT(Cut.FORGE_RUSH, "문틈과 창문으로 따뜻한 불빛이 새어 나오고 있었다. 대장간 앞에는 아무도 없었다."),
        FORGE_ENTER(Cut.FORGE_STARTLE, "민우가 급하게 문을 열어젖혔다."),
        FORGE_CALL(Cut.FORGE_STARTLE, Speaker.MINU, Expression.TENSE, "아저씨!"),
        FORGE_TURN(Cut.FORGE_STARTLE, "작업대 앞에 앉아 있던 만복이 깜짝 놀라 고개를 들었다."),
        FORGE_SHOCK(Cut.FORGE_STARTLE, Speaker.MANBOK, Expression.SURPRISED, "아이고, 깜짝이야! 무슨 일이냐?"),
        FORGE_VISITOR(Cut.FORGE_STARTLE, Speaker.MINU, Expression.TENSE, "혹시 방금 누가 찾아오지 않았어요?"),
        FORGE_WHO(Cut.FORGE_STARTLE, Speaker.MANBOK, Expression.NEUTRAL, "누가?"),
        FORGE_GREEN(Cut.FORGE_STARTLE, Speaker.MINU, Expression.TENSE, "밀짚모자를 쓰고 초록색 옷을 입은 사람이요."),
        FORGE_NOBODY(Cut.FORGE_STARTLE, Speaker.MANBOK, Expression.NEUTRAL, "아니. 네가 나간 뒤로 아무도 안 왔는데?"),
        FORGE_CLOSE(Cut.FORGE_RELIEF, "민우는 그제야 안도의 한숨을 내쉬며 문을 닫았다."),
        FORGE_RELIEF(Cut.FORGE_RELIEF, Speaker.MINU, Expression.NEUTRAL, "다행이다…."),
        FORGE_SACK(Cut.FORGE_RELIEF, "민우가 작업대로 다가가며 품에서 명령서를 꺼냈다."),
        FORGE_REASON(Cut.FORGE_RELIEF, Speaker.MANBOK, Expression.NEUTRAL, "그래서 무슨 일인데 그렇게 뛰어온 거냐?"),
        FORGE_SHOW(Cut.FORGE_RELIEF, Speaker.MINU, Expression.NEUTRAL, "이것 좀 보세요."),
        FORGE_READ(Cut.FORGE_READ, "민우가 짐을 내려놓았다. 종이를 읽던 만복이 고개를 들어 민우를 바라봤다."),
        FORGE_INJURY(Cut.FORGE_READ, Speaker.MANBOK, Expression.SURPRISED, "네가 수문에서 다쳤다고?"),
        FORGE_FINE(Cut.FORGE_READ, Speaker.MINU, Expression.NEUTRAL, "보시다시피 멀쩡해요."),
        FORGE_SIGN(Cut.FORGE_READ, Speaker.MANBOK, Expression.TENSE, "그런데 이게 왜 형서 대장님 이름으로…."),
        FORGE_FAKE(Cut.FORGE_READ, Speaker.MINU, Expression.TENSE, "누군가 대장님 이름을 써서 가짜 명령서를 만들고 있어요."),
        FORGE_REPORT(Cut.FORGE_READ, "민우는 수문에서 있었던 일과 나루 창고에서 목격한 일을 차례로 설명했다."),
        FORGE_LURE(Cut.FORGE_READ, Speaker.MANBOK, Expression.TENSE, "그래서 그놈들이 너를 핑계로 나를 데려가려고 했다는 거냐?"),
        FORGE_UNKNOWN(Cut.FORGE_READ, Speaker.MINU, Expression.NEUTRAL,
                "네. 그런데 아저씨를 왜 데려가려고 하는지 모르겠어요."),
        FORGE_PAUSE(Cut.FORGE_READ, "만복은 한동안 말없이 종이를 바라봤다."),

        FEIGN_HIDE(Cut.LOOK_SHOP, "민우는 창문 아래로 몸을 숙였다. 만복은 창문에서 시선을 거두고 다시 문 앞으로 돌아갔다."),
        FEIGN_HURRY(Cut.SMITH_TALK, Speaker.OUTSIDE_VILLAGER, Expression.TENSE, "어르신, 서두르셔야 합니다."),
        FEIGN_ASK(Cut.SMITH_TALK, Speaker.MANBOK, Expression.TENSE, "그래, 그래. 그런데 우리 민우가 얼마나 다친 거요?"),
        FEIGN_LEG(Cut.SMITH_TALK, Speaker.OUTSIDE_VILLAGER, Expression.NEUTRAL,
                "다리를 다쳐서 혼자서는 움직이지 못합니다."),
        FEIGN_GRIEF(Cut.FORGE_FEIGN, Speaker.MANBOK, Expression.SAD, "아이고… 그 녀석이 어쩌다가…."),
        FEIGN_SIGH(Cut.FORGE_FEIGN, "만복은 이마를 짚으며 한숨을 내쉬었다."),
        FEIGN_MEDICINE(Cut.FORGE_FEIGN, Speaker.MANBOK, Expression.NEUTRAL,
                "잠깐만 기다려 주시오. 약이랑 갈아입을 옷이라도 좀 챙겨야겠소."),
        FEIGN_WAIT(Cut.FORGE_FEIGN, Speaker.OUTSIDE_VILLAGER, Expression.TENSE, "오래 걸리시면 안 됩니다."),
        FEIGN_SOON(Cut.FORGE_FEIGN, Speaker.MANBOK, Expression.NEUTRAL, "금방 나오겠소."),
        FEIGN_STOP(Cut.SMITH_TALK, "대장간 안쪽으로 돌아서던 만복이 걸음을 멈췄다."),
        FEIGN_CALL(Cut.SMITH_TALK, Speaker.MANBOK, Expression.NEUTRAL, "그런데 말이오."),
        FEIGN_YES(Cut.SMITH_TALK, Speaker.OUTSIDE_VILLAGER, Expression.NEUTRAL, "예?"),
        FEIGN_MET(Cut.SMITH_TALK, Speaker.MANBOK, Expression.NEUTRAL, "우리 전에 어디서 본 적 있지 않소?"),
        FEIGN_STIFF(Cut.FORGE_BRIM, "주민의 표정이 순간적으로 굳어졌다."),
        FEIGN_WRONG(Cut.FORGE_BRIM, Speaker.OUTSIDE_VILLAGER, Expression.TENSE, "사람을 잘못 보신 것 같습니다."),
        FEIGN_REPAIR(Cut.FORGE_BRIM, Speaker.MANBOK, Expression.NEUTRAL,
                "그런가? 며칠 전에 여기 와서 물건을 맡기고 간 사람하고 참 많이 닮았는데."),
        FEIGN_SILENT(Cut.FORGE_BRIM, Speaker.OUTSIDE_VILLAGER, Expression.TENSE, "……."),
        FEIGN_HAT(Cut.FORGE_BRIM, "주민은 밀짚모자를 깊게 눌러썼다."),
        FEIGN_OUT(Cut.FORGE_BRIM, Speaker.OUTSIDE_VILLAGER, Expression.TENSE, "밖에서 기다리겠습니다."),
        FEIGN_LIFT(Cut.FORGE_DROP, "주민이 대장간 앞에 내려놓았던 짐을 급하게 들어 올렸다."),
        FEIGN_DROP(Cut.FORGE_DROP, "짐을 묶고 있던 끈이 풀리며 작은 나무패 하나가 돌바닥에 떨어졌다."),
        FEIGN_GO(Cut.FORGE_FLEE, "주민은 그것을 알아차리지 못한 채 골목으로 빠르게 걸어갔다."),
        FEIGN_WHERE(Cut.FORGE_FLEE, Speaker.MINU, Expression.SURPRISED, "어? 어디 가는 거지?"),
        FEIGN_FLEE(Cut.FORGE_FLEE, "골목 모퉁이에 다다른 주민은 뒤를 한번 돌아보더니 빗속으로 달아났다."),
        FEIGN_KNEW(Cut.FORGE_FLEE, Speaker.MANBOK, Expression.TENSE, "역시 그놈이었구나."),
        FEIGN_KNOW(Cut.FORGE_FLEE, Speaker.MINU, Expression.SURPRISED, "아저씨, 저 사람을 아세요?"),
        FEIGN_INSIDE(Cut.FORGE_FLEE, Speaker.MANBOK, Expression.NEUTRAL, "일단 안으로 들어와라."),
        FEIGN_SEE(Cut.FORGE_FLEE, "대장간으로 들어가려던 민우가 바닥에 떨어진 나무패를 발견했다."),
        FEIGN_PICK(Cut.TICKET_MARK, Speaker.MINU, Expression.NEUTRAL, "잠깐만요. 저 사람이 뭘 떨어뜨리고 갔어요."),
        FEIGN_ENTER(Cut.FORGE_RELIEF, "민우는 나무패를 챙겨 안으로 들어가 문을 닫았다."),

        CHASE_FINE(Cut.SMITH_REUNION, Speaker.MINU, Expression.NEUTRAL, "저 안 다쳤어요. 아무 데도요."),
        CHASE_ANGRY(Cut.SMITH_REUNION, Speaker.MANBOK, Expression.ANGRY, "그럼 저놈이 나한테 거짓말을 했단 말이냐?"),
        CHASE_FOLLOW(Cut.SMITH_REUNION, Speaker.MINU, Expression.TENSE, "네. 저 사람을 나루 창고에서부터 따라왔어요."),
        CHASE_STORE(Cut.SMITH_REUNION, Speaker.MANBOK, Expression.NEUTRAL, "나루 창고에서?"),
        CHASE_TELL(Cut.SMITH_REUNION, "민우는 창고에서 검은 외투의 남자와 주민이 종이를 주고받던 일을 설명했다."),
        CHASE_MOMENT(Cut.SMITH_REUNION, Speaker.MANBOK, Expression.TENSE, "가만있어 봐라…."),
        CHASE_LOOK(Cut.SMITH_REUNION, "만복은 주민이 사라진 골목을 바라봤다."),
        CHASE_FAMILIAR(Cut.SMITH_REUNION, Speaker.MANBOK, Expression.TENSE, "어쩐지 낯이 익더라니."),
        CHASE_KNOW(Cut.SMITH_REUNION, Speaker.MINU, Expression.SURPRISED, "아는 사람이에요?"),
        CHASE_CUSTOMER(Cut.SMITH_REUNION, Speaker.MANBOK, Expression.NEUTRAL,
                "며칠 전에 여기 물건을 맡기러 왔던 사람 같구나."),
        CHASE_BUNDLE(Cut.SMITH_REUNION, "그때 민우의 눈에 남자가 대장간 문 옆에 내려놓고 간 짐이 들어왔다."),
        CHASE_LEFT(Cut.SMITH_REUNION, Speaker.MINU, Expression.NEUTRAL, "아저씨. 저 사람이 짐을 두고 갔어요."),
        CHASE_BRING(Cut.FORGE_RELIEF, "민우가 짐을 들고 안으로 들어오자 만복이 문을 닫았다."),

        BUNDLE_OPEN(Cut.FORGE_BUNDLE, "민우가 작업대 위에서 짐을 풀자 종이와 붓 사이로 작은 금속 통이 굴러 나왔다."),
        BUNDLE_CASE(Cut.FORGE_BUNDLE, "뚜껑을 열자 붉은 인주가 묻은 도장이 나왔다."),
        BUNDLE_STAMP(Cut.FORGE_BUNDLE, Speaker.MINU, Expression.SURPRISED,
                "이 도장… 아까 본 명령서에 찍혀 있던 거랑 비슷한데요?"),
        BUNDLE_WOOD(Cut.FORGE_BUNDLE, "민우는 종이 옆에 놓인 나무패를 집어 들었다. 뒷면에는 낯익은 망치 모양이 새겨져 있었다."),

        SEAL_RETURN(Cut.TICKET_NUMBER, "민우는 도장과 나무패를 챙겨 창고 정문으로 돌아갔다."),
        SEAL_CHECK(Cut.SEAL_CAPTAIN, Speaker.MINU, Expression.TENSE, "대장님, 이 도장 좀 확인해 주실래요?"),
        SEAL_WHERE(Cut.SEAL_CAPTAIN, Speaker.HYEONGSEO, Expression.SURPRISED, "이건 어디서 났어?"),
        SEAL_FOUND(Cut.SEAL_CAPTAIN, Speaker.MINU, Expression.NEUTRAL, "방금 도망친 사람이 떨어뜨리고 간 짐에서 찾았어요."),
        SEAL_LIGHT(Cut.SEAL_CAPTAIN, "형서는 도장을 받아 들고 등불 가까이 가져갔다."),
        SEAL_SHOCK(Cut.SEAL_CAPTAIN, Speaker.HYEONGSEO, Expression.TENSE, "이럴 수가…."),
        SEAL_SAME(Cut.SEAL_CAPTAIN, Speaker.MINU, Expression.NEUTRAL, "대장님 도장이랑 똑같죠?"),
        SEAL_ALIKE(Cut.SEAL_CAPTAIN, Speaker.HYEONGSEO, Expression.TENSE,
                "거의 똑같아. 자세히 보지 않으면 구분하기 힘들겠는데."),
        SEAL_MORE(Cut.SEAL_CAPTAIN, Speaker.MINU, Expression.NEUTRAL, "그리고 이것도 같이 있었어요."),
        SEAL_SHOW(Cut.TICKET_NUMBER, "민우가 나무패를 내밀었다."),
        SEAL_SHOP(Cut.TICKET_NUMBER, Speaker.MINU, Expression.NEUTRAL,
                "저희 대장간에서 쓰는 거예요. 만복 아저씨한테 물어보면 저 사람이 누구인지 알아낼 수 있을지도 몰라요."),
        SEAL_KEEP(Cut.SEAL_CAPTAIN, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "그래. 도장은 내가 가지고 있을게. 넌 대장간에 다녀와."),

        SEAL_GUARD(Cut.SEAL_GUARD, Speaker.MINU, Expression.NEUTRAL, "철용 아저씨, 이거 좀 보세요."),
        SEAL_LEADER(Cut.SEAL_GUARD, Speaker.CHEOLYONG, Expression.SURPRISED, "이거 대장님 도장이잖아?"),
        SEAL_OWNER(Cut.SEAL_GUARD, Speaker.MINU, Expression.TENSE, "방금 도망친 사람이 가지고 있던 거예요."),
        SEAL_HOW(Cut.SEAL_GUARD, Speaker.CHEOLYONG, Expression.TENSE, "대체 어떻게 이걸…."),
        SEAL_TOKEN(Cut.TICKET_NUMBER, Speaker.MINU, Expression.NEUTRAL,
                "그런데 이 도장이랑 같이 저희 대장간에서 쓰는 나무패가 있었어요."),
        SEAL_VISIT(Cut.SEAL_GUARD, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "그럼 그 사람이 대장간에 다녀간 적이 있다는 거네?"),
        SEAL_RECALL(Cut.SEAL_GUARD, Speaker.MINU, Expression.NEUTRAL, "네. 만복 아저씨라면 기억하실지도 몰라요."),
        SEAL_TRUST(Cut.SEAL_GUARD, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "그럼 다녀와 봐. 도장은 내가 맡아 뒀다가 대장님께 보여 드릴게."),
        SEAL_RUN(Cut.TICKET_MARK, "민우는 나무패를 들고 대장간으로 달려갔다."),
        TOKEN_ENTER(Cut.FORGE_RELIEF, "민우가 대장간에 들어서자 만복이 작업대에서 고개를 들었다. 민우는 문을 닫고 만복에게 다가갔다."),

        TOKEN_TABLE(Cut.FORGE_TICKET, "민우가 작업대 앞에서 만복에게 나무패를 보여 줬다."),
        TOKEN_ASK(Cut.FORGE_TICKET, Speaker.MINU, Expression.TENSE, "아저씨, 혹시 이거 기억하세요?"),
        TOKEN_SHOP(Cut.FORGE_TICKET, Speaker.MANBOK, Expression.NEUTRAL, "우리 대장간에서 쓰는 거구나."),
        TOKEN_TURN(Cut.FORGE_TICKET, "만복이 나무패에 새겨진 번호를 확인했다."),
        TOKEN_NUMBER(Cut.FORGE_TICKET, Speaker.MANBOK, Expression.SURPRISED, "열일곱 번?"),
        TOKEN_OWNER(Cut.FORGE_TICKET, Speaker.MINU, Expression.TENSE, "네. 누가 맡긴 건지 기억나세요?"),
        TOKEN_SOURCE(Cut.FORGE_TICKET, Speaker.MANBOK, Expression.TENSE, "이게 왜 너한테 있는 거냐?"),
        TOKEN_REPLY(Cut.FORGE_TICKET, Speaker.MINU, Expression.TENSE, "나루 창고에서 도망친 사람이 두고 갔어요."),

        BOOK_OPEN(Cut.LEDGER_SEARCH, "만복이 작업대 아래 서랍을 열어 낡은 장부를 꺼냈다."),
        BOOK_LOOK(Cut.LEDGER_SEARCH, Speaker.MANBOK, Expression.NEUTRAL, "어디 보자. 열일곱 번이면…."),
        BOOK_STOP(Cut.LEDGER_SEARCH, "만복의 손가락이 장부 한가운데에서 멈췄다."),
        BOOK_KNEW(Cut.LEDGER_SEARCH, Speaker.MANBOK, Expression.TENSE, "역시나."),
        BOOK_ASK(Cut.LEDGER_SEARCH, Speaker.MINU, Expression.TENSE, "뭘 맡겼던 건데요?"),
        BOOK_BADGE(Cut.LEDGER_SEARCH, Speaker.MANBOK, Expression.NEUTRAL, "경비대원들이 가슴에 달고 다니는 장식이다."),
        BOOK_GUARD(Cut.LEDGER_SEARCH, Speaker.MINU, Expression.SURPRISED, "경비대 장식이요?"),
        BOOK_HOOK(Cut.LEDGER_SEARCH, Speaker.MANBOK, Expression.NEUTRAL, "그래. 뒤에 달린 고리가 부러졌다고 가져왔더구나."),
        BOOK_HERE(Cut.LEDGER_SEARCH, Speaker.MINU, Expression.NEUTRAL, "그럼 지금도 여기 있어요?"),
        BOOK_GONE(Cut.LEDGER_SEARCH, Speaker.MANBOK, Expression.NEUTRAL, "아니. 어제저녁에 찾아갔다."),
        BOOK_WHY(Cut.LEDGER_SEARCH, Speaker.MINU, Expression.SURPRISED, "그런데 나무패가 왜 아직 저 사람한테 있어요?"),
        BOOK_LOST(Cut.LEDGER_SEARCH, Speaker.MANBOK, Expression.NEUTRAL,
                "잃어버렸다고 하더구나. 물건을 맡겼던 사람이 직접 찾아왔으니 그냥 돌려줬지."),

        BOOK_SHOW(Cut.LEDGER_BADGE, "민우가 주머니에서 이름이 지워진 경비대 장식을 꺼냈다."),
        BOOK_THIS(Cut.LEDGER_BADGE, Speaker.MINU, Expression.TENSE, "아저씨, 혹시 이거였어요?"),
        BOOK_TURN(Cut.LEDGER_CLASP, "만복은 장식을 뒤집어 뒷면의 고리를 살펴봤다."),
        BOOK_MATCH(Cut.LEDGER_CLASP, Speaker.MANBOK, Expression.SURPRISED, "맞다. 이거야."),
        BOOK_SURE(Cut.LEDGER_CLASP, Speaker.MINU, Expression.SURPRISED, "확실해요?"),
        BOOK_FIXED(Cut.LEDGER_CLASP, Speaker.MANBOK, Expression.NEUTRAL, "내가 직접 고친 건데 그걸 몰라보겠냐?"),
        BOOK_MARK(Cut.LEDGER_CLASP, "만복이 손가락으로 고리 옆의 작은 자국을 가리켰다."),
        BOOK_SCRATCH(Cut.LEDGER_CLASP, Speaker.MANBOK, Expression.NEUTRAL,
                "여기 봐라. 고리를 붙이면서 옆에 흠집이 조금 났었거든."),
        BOOK_FROWN(Cut.LEDGER_BADGE, "장식을 살펴보던 만복의 표정이 굳어졌다."),
        BOOK_ODD(Cut.LEDGER_BADGE, Speaker.MANBOK, Expression.TENSE, "그런데 이상하구나."),
        BOOK_WHAT(Cut.LEDGER_BADGE, Speaker.MINU, Expression.NEUTRAL, "뭐가요?"),
        BOOK_ERASED(Cut.LEDGER_CLASP, Speaker.MANBOK, Expression.TENSE,
                "어제 돌려줄 때만 해도 여기 이름이 멀쩡히 새겨져 있었는데."),
        BOOK_POCKET(Cut.LEDGER_SEARCH, "민우는 장식을 다시 주머니에 넣었다."),

        BOOK_SAMPLE(Cut.LEDGER_SAMPLE, "만복이 작업대 옆에 있던 다른 장식을 꺼내 고리가 달리는 위치를 가리켰다."),
        BOOK_REAL(Cut.LEDGER_SAMPLE, Speaker.MINU, Expression.NEUTRAL, "그 사람이 정말 경비대원이었을까요?"),
        BOOK_CLOTHES(Cut.LEDGER_SAMPLE, Speaker.MANBOK, Expression.NEUTRAL, "글쎄다. 경비대 옷은 입고 있지 않았어."),
        BOOK_CHECK(Cut.LEDGER_SAMPLE, Speaker.MINU, Expression.TENSE, "그럼 누구 건지 확인할 방법은 없어요?"),
        BOOK_OWNER(Cut.LEDGER_SAMPLE, Speaker.MANBOK, Expression.NEUTRAL,
                "왜 없어? 경비대 장식에는 주인의 이름이 새겨져 있잖니."),
        BOOK_NAME(Cut.LEDGER_SAMPLE, Speaker.MINU, Expression.SURPRISED, "이름이요?"),

        BOOK_REMEMBER(Cut.LEDGER_SEARCH, Speaker.MINU, Expression.TENSE, "아저씨, 혹시 그 이름도 기억하세요?"),
        BOOK_RECORD(Cut.LEDGER_SEARCH, Speaker.MANBOK, Expression.NEUTRAL, "기억은 나지 않지만 여기 적어 놨단다."),
        BOOK_WHERE(Cut.LEDGER_SEARCH, Speaker.MINU, Expression.NEUTRAL, "어디요?"),
        BOOK_ROTATE(Cut.LEDGER_SEARCH, "만복이 장부를 민우 쪽으로 돌려놓았다."),
        BOOK_PAGE(Cut.LEDGER_PAGE, "민우는 장부에 적힌 이름을 한참 동안 바라봤다."),
        BOOK_REVEAL(Cut.LEDGER_PAGE, Speaker.MINU, Expression.SURPRISED, "……철용?"),
        BOOK_FRIEND(Cut.LEDGER_PAGE, Speaker.MANBOK, Expression.NEUTRAL, "그래. 너도 아는 사람이냐?"),
        BOOK_FACE(Cut.GUARD_FACE, "민우의 머릿속에 철용의 얼굴이 떠올랐다."),
        BOOK_WAS_IT(Cut.LEDGER_SEARCH, Speaker.MINU, Expression.TENSE,
                "잠깐만요. 그럼 이 장식을 맡기러 온 사람이 철용 아저씨였어요?"),
        BOOK_NO(Cut.LEDGER_SEARCH, Speaker.MANBOK, Expression.NEUTRAL, "아니."),
        BOOK_SURPRISE(Cut.LEDGER_SEARCH, Speaker.MINU, Expression.SURPRISED, "네?"),
        BOOK_KNOW(Cut.LEDGER_SEARCH, Speaker.MANBOK, Expression.TENSE, "철용이라면 나도 몇 번 봐서 얼굴을 알아."),
        BOOK_OTHER(Cut.LEDGER_SEARCH, Speaker.MANBOK, Expression.TENSE, "그날 장식을 맡기러 온 건 전혀 다른 사람이었다."),

        VISITOR_STEPS(Cut.LEDGER_KNOCK, "빗소리 사이로 여러 사람의 발소리가 들렸다. 그중 한 사람만 대장간 문 앞으로 다가왔다."),
        VISITOR_KNOCK(Cut.LEDGER_KNOCK, "쿵. 쿵. 쿵."),
        VISITOR_CALL(Cut.LEDGER_KNOCK, Speaker.DOOR_VOICE, Expression.NEUTRAL, "만복 어르신! 안에 계십니까?"),
        VISITOR_FAMILIAR(Cut.LEDGER_KNOCK, "민우에게 익숙한 목소리였다."),
        VISITOR_NAME(Cut.LEDGER_KNOCK, Speaker.CHEOLYONG, Expression.TENSE, "접니다. 철용입니다!"),
        VISITOR_GLANCE(Cut.LEDGER_KNOCK, "민우는 장부에 적힌 이름과 대장간 문을 번갈아 바라봤다."),
        VISITOR_WHY(Cut.LEDGER_KNOCK, Speaker.MINU, Expression.TENSE, "철용 아저씨가 여긴 왜…?"),
        LEDGER_CHOICE(Cut.LEDGER_KNOCK, "장부를 보여 주면 철용에게 바로 물어볼 수 있다. 하지만 그가 한패라면 우리가 알아낸 사실까지 드러난다."),
        LEDGER_SHOW(Cut.LEDGER_SHOWN, "민우는 철용의 이름이 적힌 쪽을 펼쳐 둔 채 문을 열었다."),
        LEDGER_ASK(Cut.LEDGER_SHOWN, Speaker.MINU, Expression.TENSE,
                "철용 아저씨, 여기 아저씨 이름이 적혀 있는데 잠깐 보시겠어요?"),
        LEDGER_HIDE(Cut.LEDGER_DRAWER, "민우는 만복과 함께 장부를 덮어 작업대 아래 서랍에 넣었다."),
        LEDGER_OPEN(Cut.LEDGER_HIDDEN, "민우가 문을 열자 비에 젖은 철용이 서 있었다."),
        LEDGER_REASON(Cut.LEDGER_HIDDEN, Speaker.MINU, Expression.NEUTRAL, "철용 아저씨, 무슨 일로 오셨어요?"),

        TWO_NAME(Cut.LEDGER_SHOWN, Speaker.CHEOLYONG, Expression.NEUTRAL, "내 이름이?"),
        TWO_ENTER(Cut.TWO_BOOK, "철용은 문을 닫고 작업대로 다가왔다. 민우가 장부에 적힌 이름을 가리켰다."),
        TWO_BADGE(Cut.TWO_BOOK, Speaker.CHEOLYONG, Expression.SURPRISED, "부러진 고리를 고쳤다고? 그럼 내 장식이 여기 왔었구나."),
        TWO_ASK(Cut.TWO_BOOK, Speaker.MINU, Expression.TENSE, "아저씨가 직접 수리를 맡기셨어요?"),
        TWO_FAVOR(Cut.TWO_BOOK, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "아니. 며칠 전에 고리가 부러져서 다른 사람한테 부탁했어."),
        TWO_WHO(Cut.TWO_BOOK, Speaker.MINU, Expression.TENSE, "누구한테요?"),
        TWO_PORTER(Cut.TWO_BOOK, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "나루에서 짐을 나르는 사람이야. 마침 대장간에 들를 일이 있다고 하길래 부탁했지."),
        TWO_GREEN(Cut.TWO_BOOK, Speaker.MANBOK, Expression.NEUTRAL, "혹시 밀짚모자를 쓰고 초록색 옷을 입은 사람인가?"),
        TWO_YES(Cut.TWO_BOOK, Speaker.CHEOLYONG, Expression.SURPRISED, "예. 맞습니다!"),
        TWO_SAME(Cut.TWO_BOOK, Speaker.MINU, Expression.SURPRISED, "그 사람이요?"),
        TWO_KNOW(Cut.TWO_BOOK, Speaker.CHEOLYONG, Expression.NEUTRAL, "왜? 본 적 있는 사람이야?"),
        TWO_REPORT(Cut.TWO_BOOK, Speaker.MINU, Expression.TENSE,
                "창고에서 봤어요. 검은 외투의 남자가 그 사람한테 창문으로 종이를 건넸어요."),
        TWO_FACE(Cut.TWO_BOOK, "철용의 표정이 굳어졌다."),
        TWO_PARTNERS(Cut.TWO_BOOK, Speaker.CHEOLYONG, Expression.TENSE, "내 장식을 맡아 간 사람이 그놈과 한패였다니…."),
        TWO_RETURNED(Cut.TWO_BOOK, Speaker.MANBOK, Expression.NEUTRAL, "그런데 자네는 장식을 돌려받았나?"),
        TWO_WAIT(Cut.TWO_BOOK, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "아직 못 받았습니다. 수리가 끝나면 가져다준다고 했는데…."),
        TWO_EVENING(Cut.TWO_BOOK, Speaker.MANBOK, Expression.TENSE, "어제 저녁에 이미 찾아갔네."),
        TWO_WHAT(Cut.TWO_BOOK, Speaker.CHEOLYONG, Expression.SURPRISED, "예?"),

        TWO_HAND(Cut.TWO_PIN, "민우가 주머니에서 장식을 꺼내 철용에게 건넸다."),
        TWO_CHECK(Cut.TWO_PIN, Speaker.MINU, Expression.TENSE, "이게 아저씨 장식 맞죠?"),
        TWO_FOUND(Cut.TWO_PIN, Speaker.CHEOLYONG, Expression.SURPRISED, "이게 왜 너한테 있어?"),
        TWO_PICKUP(Cut.TWO_PIN, Speaker.MINU, Expression.NEUTRAL, "수문 관리소에서 도망치던 사람이 떨어뜨렸어요."),
        TWO_AGAIN(Cut.TWO_PIN, Speaker.CHEOLYONG, Expression.SURPRISED, "아까 네가 보여 준 그거잖아. 이름이 지워졌는데 어떻게 내 건지 알았어?"),
        TWO_CONFIRM(Cut.TWO_PIN, Speaker.MINU, Expression.NEUTRAL, "고리 옆에 난 흠집을 보고 만복 아저씨가 알아보셨어요."),
        TWO_REPAIR(Cut.LEDGER_CLASP, Speaker.MANBOK, Expression.NEUTRAL,
                "내가 고친 게 맞네. 그런데 분명히 어제까지만 해도 자네 이름이 새겨져 있었어."),
        TWO_RUB(Cut.LEDGER_CLASP, "철용은 손가락으로 이름이 지워진 부분을 천천히 문질렀다."),
        TWO_ANGER(Cut.TWO_PIN, Speaker.CHEOLYONG, Expression.ANGRY, "이놈이…."),
        TWO_ERASE(Cut.TWO_PIN, Speaker.MINU, Expression.TENSE, "왜 굳이 이름까지 지웠을까요?"),
        TWO_GUESS(Cut.TWO_PIN, Speaker.CHEOLYONG, Expression.TENSE, "누가 주웠을 때 나한테까지 찾아오지 못하게 하려고 그랬겠지."),
        TWO_BACK(Cut.TWO_PIN, "철용이 장식을 돌려주자 민우는 다시 주머니에 넣었다."),

        TWO_SAFE(Cut.LEDGER_HIDDEN, Speaker.CHEOLYONG, Expression.TENSE, "어르신, 다행입니다. 민우도 여기 있었구나."),
        TWO_CLOSE(Cut.TWO_EMPTY, "철용이 문을 닫고 대장간 안쪽을 둘러봤다. 민우는 장부를 넣어 둔 서랍 앞에 섰다."),
        TWO_EARLY(Cut.TWO_EMPTY, Speaker.MANBOK, Expression.NEUTRAL, "무슨 일인가? 이른 아침부터."),
        TWO_VISIT(Cut.TWO_EMPTY, Speaker.CHEOLYONG, Expression.TENSE, "혹시 조금 전에 누가 어르신을 찾아오지 않았습니까?"),
        TWO_GLANCE(Cut.TWO_EMPTY, "민우가 대답하기 전에 만복을 바라봤다. 만복도 잠시 민우와 눈을 마주쳤다."),
        TWO_ALONE(Cut.TWO_EMPTY, Speaker.MANBOK, Expression.NEUTRAL, "아니. 민우가 온 뒤로는 아무도 안 왔네."),
        TWO_ARRIVED(Cut.TWO_EMPTY, Speaker.MANBOK, Expression.NEUTRAL, "조금 전에 한 사람이 찾아오긴 했네."),
        TWO_ALREADY(Cut.TWO_EMPTY, Speaker.CHEOLYONG, Expression.SURPRISED, "벌써 다녀갔습니까?"),
        TWO_RAN(Cut.TWO_EMPTY, Speaker.MANBOK, Expression.NEUTRAL, "그래. 그런데 민우가 나타나자 달아나더군."),
        TWO_SLIPPED(Cut.TWO_EMPTY, Speaker.MANBOK, Expression.NEUTRAL,
                "그래. 내가 전에 만난 적이 있지 않냐고 물었더니 서둘러 가 버리더군."),
        TWO_ONLY(Cut.TWO_EMPTY, Speaker.MANBOK, Expression.NEUTRAL, "아니. 민우 말고는 찾아온 사람이 없었네."),
        TWO_HOW(Cut.TWO_EMPTY, Speaker.MINU, Expression.TENSE, "그런데 아저씨는 누가 여기 올 거라는 걸 어떻게 아셨어요?"),
        TWO_HEARD(Cut.TWO_EMPTY, Speaker.CHEOLYONG, Expression.TENSE, "창고 안에 계신 분한테 들었어."),
        TWO_COAT(Cut.TWO_EMPTY, "철용이 외투에 묻은 빗물을 털어냈다. 그때 민우의 시선이 철용의 가슴 쪽으로 향했다."),
        TWO_MISSING(Cut.TWO_EMPTY, "외투에 매달린 작은 열쇠 옆, 둥근 경비대 장식이 있어야 할 자리가 비어 있었다."),
        TWO_WHERE(Cut.TWO_EMPTY, Speaker.MINU, Expression.NEUTRAL, "철용 아저씨. 그런데 경비대 장식은 어디 있어요?"),
        TWO_BROKEN(Cut.TWO_EMPTY, Speaker.CHEOLYONG, Expression.NEUTRAL, "장식? 고리가 부러져서 수리를 맡겼는데."),
        TWO_SHOP(Cut.TWO_EMPTY, Speaker.MINU, Expression.NEUTRAL, "여기 대장간에 맡기셨어요?"),
        TWO_MAYBE(Cut.TWO_EMPTY, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "아마 그럴 거야. 다른 사람한테 대신 맡겨 달라고 했거든."),
        TWO_HAT(Cut.TWO_EMPTY, Speaker.MINU, Expression.NEUTRAL, "혹시 초록색 옷에 밀짚모자를 쓴 분이에요?"),
        TWO_SURPRISE(Cut.TWO_EMPTY, Speaker.CHEOLYONG, Expression.SURPRISED, "어떻게 알았어?"),
        TWO_EXCUSE(Cut.TWO_EMPTY, Speaker.MINU, Expression.NEUTRAL, "그냥… 며칠 전에 그런 사람이 왔던 것 같아서요."),
        TWO_LOOK(Cut.TWO_EMPTY, "민우가 서랍 쪽으로 눈길을 주다 얼른 시선을 피했다. 철용은 잠시 민우를 바라봤다."),
        TWO_DOUBT(Cut.TWO_EMPTY, Speaker.CHEOLYONG, Expression.TENSE, "민우야, 혹시 나한테 하려는 말이 있어?"),
        TWO_CHANGE(Cut.TWO_EMPTY, Speaker.MINU, Expression.NEUTRAL, "아니에요. 그런데 창고에서는 무슨 일이 있었어요?"),

        RECALL_SEAT(Cut.TWO_TALK, "철용이 작업대 옆 의자에 앉았다. 창밖이 조금씩 밝아지고 있었지만 비는 여전히 내리고 있었다."),
        RECALL_REASON(Cut.TWO_TALK, Speaker.MINU, Expression.NEUTRAL, "그런데 아저씨, 창고 쪽은 어떻게 됐어요?"),
        RECALL_CAPTAIN(Cut.TWO_TALK, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "마을 사람들을 윗길로 대피시키고 재이랑 창고에 가 보니 대장님이 문 앞에 계시더라고."),
        RECALL_JOIN(Cut.TWO_TALK, Speaker.CHEOLYONG, Expression.TENSE, "대장님이 정문을 지키시는 동안 우린 창문 쪽으로 갔어."),
        RECALL_BRIEF(Cut.TWO_TALK, Speaker.CHEOLYONG, Expression.NEUTRAL, "네가 대장간에 간 사이, 우린 안에 있는 분들한테 다시 말을 걸어 봤어."),
        RECALL_CALL(Cut.TWO_TALK, Speaker.CHEOLYONG, Expression.TENSE, "재이가 창문으로 나루지기 아내분을 조용히 불러냈어."),
        RECALL_STORE_OPEN(Cut.TWO_TALK, Speaker.MINU, Expression.NEUTRAL, "그래서 문은 열어 주셨어요?"),
        RECALL_CANT(Cut.TWO_TALK, Speaker.CHEOLYONG, Expression.TENSE, "아니. 열어 주고 싶어도 그럴 수가 없대."),
        RECALL_STORE_WHY(Cut.TWO_TALK, Speaker.MINU, Expression.SURPRISED, "왜요?"),
        RECALL_BLOCK(Cut.TWO_TALK, Speaker.CHEOLYONG, Expression.TENSE,
                "검은 외투를 입은 놈이 문 앞을 지키고 있대. 누가 문에 가까이 가기만 해도 소리를 지른다는 거야."),

        RECALL_WINDOW(Cut.RECALL_WINDOW, "조금 전, 나루 창고. 철용이 한발 물러서자 재이가 창문 아래에서 목소리를 낮췄다."),
        RECALL_HELLO(Cut.RECALL_WINDOW, Speaker.JAEI, Expression.TENSE, "저예요. 재이요. 제 목소리 들리세요?"),
        RECALL_CHILD(Cut.RECALL_WINDOW, Speaker.VILLAGER_MOTHER, Expression.SURPRISED, "재이야?"),
        RECALL_HELP(Cut.RECALL_WINDOW, Speaker.JAEI, Expression.NEUTRAL,
                "네. 밖에 계신 분들은 도적이 아니에요. 저랑 같이 마을 사람들을 구해 주신 분들이에요."),
        RECALL_TRUST(Cut.RECALL_WINDOW, Speaker.VILLAGER_MOTHER, Expression.TENSE,
                "나도 그분들이 도적은 아닌 것 같아."),
        RECALL_REQUEST(Cut.RECALL_WINDOW, Speaker.JAEI, Expression.NEUTRAL, "그럼 저희가 밖에서 도와드릴게요. 안쪽 빗장을 좀 풀어 주실 수 있어요?"),
        RECALL_TURN(Cut.RECALL_BAR, "주민이 창고 안쪽을 돌아봤다. 창가를 떠난 검은 외투의 남자가 이번엔 문 앞을 막고 서 있었다."),
        RECALL_STORE_DOOR(Cut.RECALL_BAR, Speaker.VILLAGER_MOTHER, Expression.TENSE,
                "안 돼. 저 사람이 문 앞에서 비키질 않아."),
        RECALL_OTHERS(Cut.RECALL_WINDOW, Speaker.JAEI, Expression.TENSE, "그럼 다른 분들한테도 말씀 좀 해 주세요."),
        RECALL_WAIT(Cut.RECALL_WINDOW, Speaker.VILLAGER_MOTHER, Expression.TENSE, "잠깐만. 그런데 재이야."),
        RECALL_YES(Cut.RECALL_WINDOW, Speaker.JAEI, Expression.NEUTRAL, "네?"),
        RECALL_FATHER(Cut.RECALL_WINDOW, Speaker.VILLAGER_MOTHER, Expression.TENSE,
                "혹시 아까 우리 아이 아버지를 구하러 가셨던 분도 아직 밖에 계시니?"),
        RECALL_MINU(Cut.RECALL_WINDOW, Speaker.JAEI, Expression.NEUTRAL, "민우 씨요?"),
        RECALL_WORK(Cut.RECALL_WINDOW, Speaker.VILLAGER_MOTHER, Expression.NEUTRAL,
                "그래. 그분이 대장간에서 일하시는 분 맞지?"),
        RECALL_HOW(Cut.RECALL_WINDOW, Speaker.JAEI, Expression.SURPRISED, "네. 그런데 그건 어떻게 아세요?"),
        RECALL_SEARCH(Cut.RECALL_BAR, Speaker.VILLAGER_MOTHER, Expression.TENSE,
                "아까 저 사람이 사람들한테 물어봤어. 대장간에서 일하는 민우라는 아이를 아는 사람이 있냐고."),
        RECALL_WHO(Cut.RECALL_WINDOW, Speaker.JAEI, Expression.SURPRISED, "민우 씨를요?"),
        RECALL_MET(Cut.RECALL_WINDOW, Speaker.VILLAGER_MOTHER, Expression.NEUTRAL,
                "그래. 그래서 내가 아까 그분을 만났다고 했지."),
        RECALL_THEN(Cut.RECALL_WINDOW, Speaker.JAEI, Expression.TENSE, "그랬더니요?"),
        RECALL_CAPTURE(Cut.RECALL_WINDOW, Speaker.VILLAGER_MOTHER, Expression.TENSE,
                "그 아이가 도적들한테 붙잡혔을지도 모른다고 하더라고."),
        RECALL_FINE(Cut.RECALL_WINDOW, Speaker.JAEI, Expression.SURPRISED, "네? 민우 씨는 멀쩡한데요?"),
        RECALL_QUESTION(Cut.RECALL_WINDOW, Speaker.VILLAGER_MOTHER, Expression.TENSE,
                "나도 이상해서 물어봤어. 조금 전까지 나랑 이야기를 나눴는데 그게 무슨 말이냐고."),
        RECALL_STORE_REPLY(Cut.RECALL_WINDOW, Speaker.JAEI, Expression.TENSE, "뭐라고 했어요?"),
        RECALL_MANBOK(Cut.RECALL_WINDOW, Speaker.VILLAGER_MOTHER, Expression.TENSE,
                "대장간에 사람을 보냈대. 만복 어르신이 여기로 오시면 알게 될 거라고 하던데…."),

        IMPOSTOR_STEP(Cut.RECALL_GUARD, "이야기를 듣고 있던 철용이 주민에게 얼굴이 보이도록 창가로 다가갔다."),
        IMPOSTOR_ASK(Cut.RECALL_GUARD, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "실례하겠습니다. 저도 한 가지만 여쭤봐도 되겠습니까?"),
        IMPOSTOR_YES(Cut.RECALL_GUARD, Speaker.VILLAGER_MOTHER, Expression.NEUTRAL, "네. 말씀하세요."),
        IMPOSTOR_INTRO(Cut.RECALL_GUARD, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "안에 있는 경비대원이 혹시 자기 이름을 알려 줬습니까?"),
        IMPOSTOR_FIRST(Cut.RECALL_GUARD, Speaker.VILLAGER_MOTHER, Expression.NEUTRAL,
                "네. 처음에 저희를 여기로 데려오면서 알려 주셨어요."),
        IMPOSTOR_WHO(Cut.RECALL_GUARD, Speaker.CHEOLYONG, Expression.NEUTRAL, "이름이 뭡니까?"),
        IMPOSTOR_NAME(Cut.RECALL_GUARD, Speaker.VILLAGER_MOTHER, Expression.NEUTRAL, "철용이라고 했어요."),
        IMPOSTOR_SHOCK(Cut.RECALL_SHOCK, "철용의 눈이 커졌다. 재이도 놀란 표정으로 철용을 바라봤다."),
        IMPOSTOR_WHAT(Cut.RECALL_SHOCK, Speaker.CHEOLYONG, Expression.SURPRISED, "……뭐라고요?"),
        IMPOSTOR_REPEAT(Cut.RECALL_GUARD, Speaker.VILLAGER_MOTHER, Expression.NEUTRAL,
                "동문 경비대에서 일하는 철용이라고 하셨는데요."),
        IMPOSTOR_REAL(Cut.RECALL_SHOCK, Speaker.JAEI, Expression.SURPRISED, "철용 아저씨는 여기 계시잖아요!"),
        IMPOSTOR_STEPS(Cut.CLOAK_QUESTION, "그때야 창고 깊숙한 곳에서 누군가 창가를 향해 다가오는 발소리가 들렸다."),
        IMPOSTOR_WARN(Cut.CLOAK_QUESTION, Speaker.BLACK_CLOAK, Expression.ANGRY, "거기서 뭐 하는 거요!"),
        IMPOSTOR_RETREAT(Cut.CLOAK_QUESTION, "주민은 황급히 창문에서 물러났다."),

        IMPOSTOR_BACK(Cut.TWO_TALK, "철용이 이야기를 마치자 민우가 눈을 크게 떴다."),
        IMPOSTOR_LIE(Cut.TWO_TALK, Speaker.MINU, Expression.SURPRISED, "그 사람이 철용 아저씨 행세를 하고 있다고요?"),
        IMPOSTOR_RUSH(Cut.TWO_TALK, Speaker.CHEOLYONG, Expression.TENSE,
                "그래. 내 이름을 팔아서 어르신을 데려오겠다는데 가만있을 수가 있어야지."),
        IMPOSTOR_DESTINATION(Cut.TWO_TALK, Speaker.MINU, Expression.TENSE, "그런데 그 남자, 주민들한텐 아저씨가 창고로 오신다고 했잖아요. 명령서엔 강 건너로 오라고 썼던데…."),
        IMPOSTOR_DECOY(Cut.TWO_TALK, Speaker.CHEOLYONG, Expression.TENSE, "주민들이 어르신을 기다리는 사이에 강 건너로 데려갈 생각이었나 봐."),
        IMPOSTOR_JAEI(Cut.TWO_TALK, Speaker.MINU, Expression.NEUTRAL, "재이 씨는요?"),
        IMPOSTOR_RELIEF(Cut.TWO_TALK, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "창고 밖에서 주민들을 돕고 있어. 북문에서 돌아온 대원들이 곁에 있으니 걱정 마."),
        IMPOSTOR_REASON(Cut.TWO_TALK, Speaker.MANBOK, Expression.TENSE, "그런데 그놈들이 대체 나를 데려다가 뭘 하려는 거지?"),
        IMPOSTOR_FIRE(Cut.TWO_TALK, "잠시 대장간 안에는 장작이 타닥거리는 소리만 들렸다."),
        IMPOSTOR_ITEM(Cut.TWO_TALK, Speaker.CHEOLYONG, Expression.NEUTRAL,
                "어르신. 혹시 최근에 경비대와 관련된 다른 물건을 맡으신 적은 없습니까?"),
        IMPOSTOR_THINK(Cut.TWO_TALK, Speaker.MANBOK, Expression.NEUTRAL, "경비대 물건이라…."),
        IMPOSTOR_BOX(Cut.KEY_SHELF, "만복은 무언가 생각난 듯 화로 옆에 있는 작은 나무 상자를 바라봤다."),
        IMPOSTOR_MAYBE(Cut.KEY_SHELF, Speaker.MANBOK, Expression.SURPRISED, "설마… 그것 때문인가?"),
        IMPOSTOR_ASK_BOX(Cut.KEY_SHELF, Speaker.MINU, Expression.NEUTRAL, "뭐가요?"),

        KEY_PUT(Cut.KEY_BOX, "만복이 화로 옆 선반에 있던 작은 나무 상자를 작업대 위에 올려놓았다."),
        KEY_CLOTH(Cut.KEY_BOX, "상자를 열자 천에 싸인 물건이 나타났다."),
        KEY_UNWRAP(Cut.KEY_OLD, "만복이 천을 펼치자 낡은 열쇠 하나가 모습을 드러냈다."),
        KEY_NOTICE(Cut.KEY_OLD, Speaker.MINU, Expression.NEUTRAL, "열쇠잖아요?"),
        KEY_OWNER(Cut.KEY_OLD, Speaker.MANBOK, Expression.NEUTRAL, "그래. 사흘 전에 형서 대장님이 나한테 맡기고 가신 거다."),
        KEY_SURPRISE(Cut.KEY_OLD, Speaker.CHEOLYONG, Expression.SURPRISED, "대장님께서요?"),
        KEY_COPY(Cut.KEY_OLD, Speaker.MANBOK, Expression.NEUTRAL,
                "열쇠가 오래돼서 잘 돌아가지 않는다고 하시더구나. 똑같은 걸 하나 더 만들어 달라고 하셨어."),
        KEY_WHERE(Cut.KEY_OLD, Speaker.MINU, Expression.TENSE, "어디에 쓰는 열쇠인데요?"),
        KEY_DRAWER(Cut.KEY_OLD, Speaker.MANBOK, Expression.NEUTRAL, "동문 초소에 있는 책상 서랍 열쇠다."),
        KEY_REMEMBER(Cut.SEAL_DRAWER, Speaker.MINU, Expression.SURPRISED, "대장님 도장이 들어 있는 서랍이요?"),
        KEY_KNOW(Cut.SEAL_DRAWER, Speaker.MANBOK, Expression.NEUTRAL, "그래. 알고 있었냐?"),
        KEY_ONLY(Cut.SEAL_DRAWER, Speaker.MINU, Expression.TENSE, "그런데 대장님은 그 서랍 열쇠를 혼자만 갖고 계신다고 하셨는데…."),
        KEY_SEAL(Cut.KEY_OLD, Speaker.CHEOLYONG, Expression.SURPRISED, "거기에는 대장님 도장이 보관돼 있습니다."),
        KEY_UNLOCK(Cut.KEY_OLD, Speaker.MINU, Expression.TENSE, "그럼 그 열쇠만 있으면 대장님 도장을 꺼낼 수 있는 거예요?"),
        KEY_AGREE(Cut.KEY_OLD, Speaker.MANBOK, Expression.NEUTRAL, "그렇겠지."),
        KEY_ORIGINAL(Cut.KEY_OLD, Speaker.MANBOK, Expression.NEUTRAL,
                "새로 만든 건 어제 드렸고, 이건 원래 쓰시던 거야. 버려 달라고 하셨는데 아직 처리를 못 했지."),

        KEY_SEARCH(Cut.KEY_EMPTY, "만복이 상자 안쪽을 다시 살펴봤다. 천을 들어내고 상자를 뒤집어 봤지만 아무것도 나오지 않았다."),
        KEY_PAUSE(Cut.KEY_EMPTY, Speaker.MANBOK, Expression.TENSE, "잠깐만…."),
        KEY_WHY(Cut.KEY_EMPTY, Speaker.MINU, Expression.NEUTRAL, "왜요?"),
        KEY_ANOTHER(Cut.KEY_EMPTY, Speaker.MANBOK, Expression.TENSE, "여기 하나가 더 있었는데."),
        KEY_MORE(Cut.KEY_EMPTY, Speaker.CHEOLYONG, Expression.SURPRISED, "열쇠가 또 있었습니까?"),
        KEY_FIRST(Cut.KEY_EMPTY, Speaker.MANBOK, Expression.NEUTRAL,
                "그래. 처음 만든 게 원래 열쇠랑 조금 달라서 하나 더 만들었지. 처음 걸로도 서랍이 열릴지는 모르겠구나."),
        KEY_LOST(Cut.KEY_EMPTY, Speaker.MINU, Expression.TENSE, "그럼 처음 만든 열쇠가 없어졌다는 거예요?"),
        KEY_YESTERDAY(Cut.KEY_EMPTY, Speaker.MANBOK, Expression.TENSE, "분명히 어제까지만 해도 여기 같이 있었어."),
        KEY_LOOK(Cut.KEY_EMPTY, "만복은 작업대와 출입문을 번갈아 바라봤다."),
        KEY_CUSTOMER(Cut.KEY_EMPTY, Speaker.MANBOK, Expression.SURPRISED,
                "그러고 보니 어제 그 밀짚모자 쓴 사람이 왔을 때…."),
        KEY_WHAT(Cut.KEY_EMPTY, Speaker.MINU, Expression.TENSE, "무슨 일이 있었어요?"),
        KEY_ALONE(Cut.KEY_EMPTY, Speaker.MANBOK, Expression.TENSE, "잠깐 안쪽에 다녀오느라 그 사람만 여기 남겨 뒀어. 상자도 이 작업대에 있었고."),

        ALARM_SOUND(Cut.KEY_EMPTY, "그때 마을 쪽에서 다급한 종소리가 잇달아 울렸다. 땡땡땡땡땡!"),
        ALARM_BELL(Cut.KEY_EMPTY, Speaker.CHEOLYONG, Expression.SURPRISED, "마을에서 불이 났을 때 치는 종이야!"),
        ALARM_GUARD(Cut.KEY_EMPTY, Speaker.CHEOLYONG, Expression.TENSE, "어르신, 같이 온 대원이 대장간 앞을 지키고 있습니다. 저희가 나가면 문을 잠가 주십시오."),
        ALARM_OPEN(Cut.ALARM_DOOR, "민우가 대장간 문을 열었다. 지붕 너머로 불길이 솟고 있었다."),
        ALARM_RED(Cut.ALARM_SMOKE, "철용과 민우가 밖으로 나서자 등 뒤로 빗장 거는 소리가 났다. 두 사람은 연기가 피어오르는 쪽을 바라봤다."),
        ALARM_WHERE(Cut.ALARM_SMOKE, Speaker.MINU, Expression.SURPRISED, "저쪽은… 나루 창고 쪽 아니에요?"),
        ALARM_JAEI(Cut.ALARM_SMOKE, Speaker.CHEOLYONG, Expression.TENSE, "재이가 아직 거기 있어!"),
        ALARM_RUN(Cut.ALARM_SMOKE, Speaker.CHEOLYONG, Expression.TENSE, "민우야, 난 창고로 갈게!"),
        ALARM_HAT(Cut.ALARM_PORTER, "그때 대장간 옆 골목에 숨어 있던 남자가 등을 돌려 달아났다."),
        ALARM_BAG(Cut.ALARM_PORTER, "밀짚모자에 초록색 옷. 짐을 버리고 달아났던 그 남자가 빈손으로 창고 반대쪽을 향해 뛰고 있었다."),
        ALARM_RECOGNIZE(Cut.ALARM_PORTER, Speaker.MINU, Expression.SURPRISED, "설마 여기 숨어서 우릴 지켜보고 있었던 거야?"),
        ALARM_FORK(Cut.ALARM_FORK, "왼쪽 길로는 철용이 창고를 향해 달려갔다. 오른쪽 골목에선 밀짚모자 남자가 모퉁이를 돌기 직전이었다."),
        ALARM_CHOICE(Cut.ALARM_FORK, "지금 남자를 쫓으면 창고에 늦는다. 창고로 달려가면 남자를 놓치게 된다."),
        ALARM_RESCUE(Cut.ALARM_RESCUE, "민우는 골목에서 눈을 떼고 철용의 뒤를 쫓아 창고로 달렸다."),
        RIVER_TITLE(Cut.RIVER_TITLE, "강 건너편의 불빛"),
        ALARM_PURSUIT(Cut.ALARM_PURSUIT, "민우는 남자가 달아난 골목으로 뛰어들었다. 모퉁이 너머로 밀짚모자가 보였다."),
        ALARM_MISSED(Cut.ALARM_MISSED, "민우가 망설이는 사이 남자는 골목 너머로 사라졌다. 철용의 모습도 보이지 않았다."),
        ALARM_LATE(Cut.ALARM_LATE, "붉은 연기가 지붕 위로 번졌다. 민우는 뒤늦게 나루 창고를 향해 달렸다.");

        final Cut cut;
        final Speaker speaker;
        final Expression expression;
        final String dialogue;

        ChapterOne(Cut cut, String dialogue) {
            this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue);
        }

        ChapterOne(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut = cut;
            this.speaker = speaker;
            this.expression = expression;
            this.dialogue = dialogue;
        }
    }

    // Keep dialogue in separate enums so this initializer stays below the JVM method limit.
    enum Beat {
        PROLOGUE_RIVER,
        PROLOGUE_FORGE,
        CHAPTER_ONE,
        ARRIVAL,
        REQUEST,
        SURPRISE,
        PROMISE,
        CAPTAIN_LEAVES,
        BLADE_REPAIR,
        DAWN,
        DAWN_RECOGNIZE_SWORD,
        DAWN_EXPLAIN_REPAIR,
        INSPECTION,
        LEATHER,
        CHOICE,
        REPAIRING,
        MINU_LEAVES,
        LANE,
        POST_ARRIVAL,
        POST_CALL,
        POST_EMPTY,
        POST_WONDER,
        POST_NOISE,
        POST_FOOTSTEPS,
        POST_REACTION,
        POST_LISTEN,
        POST_CHOICE,
        POST_WAIT,
        WAIT_DRAWER,
        WAIT_LIGHT,
        WAIT_PATH,
        WAIT_CLIMB,
        WAIT_MEET,
        WAIT_ASK_CAPTAIN,
        WAIT_SAW_CAPTAIN,
        WAIT_SEES_SWORD,
        WAIT_ASK_SWORD,
        WAIT_DELIVERY,
        WAIT_INTRODUCE,
        WAIT_WARNING,
        WAIT_VIEW,
        WAIT_GUIDE,
        POST_DESCEND,
        STAIRS_BEND,
        STAIRS_LAMP,
        STAIRS_MEET,
        STAIRS_STOP,
        STAIRS_ASK_LIGHT,
        STAIRS_SAW_CAPTAIN,
        STAIRS_ASK_ORIGIN,
        STAIRS_INTRODUCE,
        STAIRS_ASK_ROUTE,
        STAIRS_GUIDE,
        STAIRS_RETURN,
        DIKE_APPROACH,
        DIKE_INTRO,
        DIKE_CROSSROADS,
        DIKE_POINT_OUT,
        DIKE_RECOGNIZE,
        DIKE_CALL,
        DIKE_RESPONSE,
        DIKE_WARNING,
        DIKE_SUGGEST_BRIDGE,
        DIKE_LOW_HOUSES,
        DIKE_WAKE_NEIGHBORS,
        DIKE_PART_WAYS,
        DIKE_CHOICE,
        DIKE_TO_BRIDGE,
        BRIDGE_HANDOFF,
        BRIDGE_DELIVERY,
        BRIDGE_ASK_JAEI,
        BRIDGE_JAEI_LEFT,
        BRIDGE_HEAR_SOUND,
        BRIDGE_HEAR_VOICE,
        BRIDGE_HOLD_LANTERN,
        BRIDGE_LANTERN_SEARCH,
        BRIDGE_SPOT_FERRYMAN,
        BRIDGE_CHECK_FERRYMAN,
        BRIDGE_FERRYMAN_REPLY,
        BRIDGE_KEEP_LANTERN_ON,
        BRIDGE_WATER_RISE,
        BRIDGE_FLOODED_STEPS,
        BRIDGE_NEEDS_ROPE,
        BRIDGE_ASK_WHERE,
        BRIDGE_SEND_FOR_ROPE,
        BRIDGE_MINU_AGREES,
        BRIDGE_LANTERN_HANDOFF,
        BRIDGE_FIND_LIGHT,
        BRIDGE_MINU_FINDS_JAEI,
        BRIDGE_MOTHER_STEPS_OUT,
        BRIDGE_MOTHER_ASKS,
        BRIDGE_MINU_NEEDS_ROPE,
        BRIDGE_JAEI_GUIDES,
        BRIDGE_MOTHER_ADJUSTS_CHILD,
        BRIDGE_MOTHER_SENDS_WORD,
        BRIDGE_MINU_PROMISES,
        BRIDGE_HEAD_TO_STOREHOUSE,
        STOREHOUSE_ARRIVAL,
        STOREHOUSE_ASK,
        STOREHOUSE_POINT,
        STOREHOUSE_DARK,
        STOREHOUSE_SUGGEST_DOOR,
        STOREHOUSE_CHOICE,
        STOREHOUSE_BOOST,
        WINDOW_TILT,
        WINDOW_GASP,
        WINDOW_CHECK,
        WINDOW_ANSWER,
        WINDOW_SCRATCH,
        WINDOW_FIND,
        WINDOW_OFFER,
        WINDOW_CATCH,
        WINDOW_SET_DOWN,
        WINDOW_EXIT,
        WINDOW_INJURY,
        WINDOW_REASSURE,
        WINDOW_CARRY,
        WINDOW_HURRY,
        WINDOW_LEAVE,
        STOREHOUSE_PUSH,
        DOOR_STUCK,
        DOOR_CHECK,
        DOOR_RAIN,
        DOOR_LIFT,
        DOOR_READY,
        DOOR_OPENS,
        DOOR_LIGHT,
        DOOR_FIND,
        DOOR_LENGTH,
        DOOR_STRENGTH,
        DOOR_EXTRA,
        DOOR_BLANKET,
        DOOR_COLD,
        DOOR_CARRY,
        DOOR_PACK,
        DIKE_TO_VILLAGE,
        VILLAGE_ARRIVE,
        VILLAGE_KNOCK,
        VILLAGE_WARN,
        VILLAGE_HEAR_MOVEMENT,
        VILLAGE_HOUSE_REPLY,
        VILLAGE_DIRECT_TO_STAIRS,
        VILLAGE_JAEI_TO_NEIGHBOR,
        VILLAGE_LIGHT_ON,
        VILLAGE_MOTHER_OPENS_DOOR,
        VILLAGE_OFFER_HAND,
        VILLAGE_REACH_HIGH_GROUND,
        VILLAGE_ASK_ABOUT_FERRYMAN,
        VILLAGE_REPEAT_FERRYMAN,
        VILLAGE_FERRYMAN_FAMILY,
        VILLAGE_JAEI_RETURNS,
        VILLAGE_JAEI_ASKS,
        VILLAGE_MINU_EXPLAINS,
        VILLAGE_MOTHER_RECALLS_LEDGE,
        VILLAGE_JAEI_POINTS_TO_BRIDGE,
        VILLAGE_MINU_HEADS_TO_BRIDGE,
        VILLAGE_JAEI_OFFERS_LANTERN,
        VILLAGE_LANTERN_DEPARTURE,
        VILLAGE_BRIDGE_ARRIVAL,
        VILLAGE_MINU_REPORTS_TO_CAPTAIN,
        VILLAGE_CAPTAIN_HEARD_CALL,
        VILLAGE_MINU_POINTS_TO_LEDGE,
        VILLAGE_LANTERN_REVEALS_FERRYMAN,
        VILLAGE_MINU_SPOTS_FERRYMAN,
        VILLAGE_CAPTAIN_ASKS_FOR_LIGHT,
        VILLAGE_KEEP_LIGHT_LOW,
        VILLAGE_CALL_TO_FERRYMAN,
        VILLAGE_FERRYMAN_ANSWERS,
        VILLAGE_FAMILY_SAFE,
        VILLAGE_FERRYMAN_RELAXES,
        VILLAGE_FERRYMAN_RELIEVED,
        VILLAGE_SWORD_TRANSFER,
        VILLAGE_NEED_ROPE,
        VILLAGE_LOOK_DOWN,
        VILLAGE_WHERE_ROPE,
        VILLAGE_STOREHOUSE,
        VILLAGE_OFFER_TRIP,
        VILLAGE_SHARE_LIGHTS,
        VILLAGE_RUN_BACK,
        VILLAGE_REJOIN,
        VILLAGE_ASK_NEWS,
        VILLAGE_CONFIRM,
        VILLAGE_RELIEF,
        VILLAGE_FOOT_INJURY,
        VILLAGE_JOIN,
        VILLAGE_CALL_BACK,
        VILLAGE_STOP,
        VILLAGE_WHY,
        VILLAGE_HINT,
        VILLAGE_UNDERSTAND,
        VILLAGE_PLEA,
        VILLAGE_PROMISE,
        VILLAGE_LIFT,
        VILLAGE_OPEN,
        VILLAGE_SUCCESS,
        VILLAGE_FIND_ROPE,
        VILLAGE_POINT_ROPE,
        VILLAGE_PACK,
        VILLAGE_OFFER_BLANKET,
        VILLAGE_TAKE_BLANKET,
        RESCUE_RETURN,
        RESCUE_CALL,
        RESCUE_WELCOME,
        RESCUE_ASK,
        RESCUE_RISE,
        RESCUE_TURN,
        RESCUE_NEWS,
        RESCUE_WORRY,
        RESCUE_SAFE,
        RESCUE_THANKS,
        RESCUE_LOWER,
        RESCUE_DRIFT,
        RESCUE_REACH,
        RESCUE_WARNING,
        RESCUE_CURRENT,
        RESCUE_QUESTION,
        PULL_SUGGEST,
        PULL_CLEAR,
        PULL_NEAR,
        PULL_WAIT,
        PLAN_THROW,
        PLAN_DISTANCE,
        PLAN_LOOK,
        PLAN_BRANCH,
        PLAN_CURRENT,
        PLAN_AGREE,
        TREE_SPOT,
        TREE_APPROACH,
        TREE_ALARM,
        TREE_TRAPPED,
        TREE_HURRY,
        RESCUE_CHOICE,
        THROW_READY,
        THROW_LIGHT,
        HURT_WINCE,
        HURT_PAIN,
        HURT_NOTICE,
        HURT_ANSWER,
        HURT_HANDOFF,
        LIGHT_RAISE,
        LIGHT_CHECK,
        LIGHT_CONFIRM,
        THROW_CALL,
        THROW_REPLY,
        THROW_ARC,
        THROW_GRAB,
        THROW_CAUGHT,
        THROW_REPORT,
        THROW_LIGHT_BACK,
        THROW_HELP,
        UPSTREAM_PLAN,
        UPSTREAM_WATCH,
        UPSTREAM_REPLY,
        UPSTREAM_MOVE,
        UPSTREAM_SHADOW,
        UPSTREAM_REACT,
        UPSTREAM_HURRY,
        UPSTREAM_START,
        UPSTREAM_FLOAT,
        UPSTREAM_MORE,
        UPSTREAM_ASK,
        UPSTREAM_SIGNAL,
        UPSTREAM_REACH,
        UPSTREAM_GRAB,
        UPSTREAM_CAUGHT,
        LATE_CALL,
        LATE_THROW,
        LATE_SHOUT,
        LATE_HIT,
        LATE_PAIN,
        LATE_CHECK,
        LATE_ANSWER,
        HAUL_TOGETHER,
        HAUL_HAND,
        HAUL_HELP,
        HAUL_TEST,
        HAUL_GRIP,
        HAUL_ASSIST,
        HAUL_SLIP,
        HAUL_COUNT,
        HAUL_READY,
        HAUL_LIFT,
        HAUL_REST,
        HAUL_THANKS,
        HAUL_RELIEF,
        BLANKET_OFFER,
        BLANKET_NOTICE,
        BLANKET_EXPLAIN,
        BLANKET_THANKS,
        CLOAK_COLD,
        CLOAK_OFFER,
        CLOAK_WORRY,
        CLOAK_ANSWER,
        GATE_ASK,
        GATE_REASON,
        GATE_WHAT,
        GATE_CLOSED,
        GATE_SURPRISE,
        GATE_QUESTION,
        GATE_OPENED,
        GATE_PUZZLE,
        GATE_POINT,
        GATE_FALL,
        GATE_SUSPECT,
        GATE_HESITATE,
        GATE_END,
        OFFICE_FACE,
        OFFICE_RAIN,
        OFFICE_LATE,
        OFFICE_EMPTY,
        OFFICE_EXPLAIN,
        MEMORY_RECALL,
        MEMORY_ASK,
        MEMORY_LIGHT,
        MEMORY_SHADOW,
        MEMORY_STILL,
        MEMORY_STAIRS,
        MEMORY_SINCE,
        OFFICE_UNLIT,
        OFFICE_WITNESS,
        OFFICE_CHECK,
        RIVER_RISE,
        RIVER_ALERT,
        RIVER_FAST,
        RIVER_CAUSE,
        RIVER_FLOW,
        RIVER_VILLAGE,
        RIVER_ASK,
        RIVER_OPEN,
        ESCORT_PLAN,
        ESCORT_PROTEST,
        ESCORT_RISE,
        ESCORT_HURT,
        ESCORT_LEAN,
        ESCORT_LIMP,
        ESCORT_HELP,
        GO_FIRST,
        GO_WHERE,
        GO_REASON,
        GO_CAREFUL,
        GO_DIRECTIONS,
        GO_LAMP,
        GO_AHEAD,
        OFFICE_TURN,
        OFFICE_SOUND,
        OFFICE_KNOCK,
        OFFICE_LISTEN,
        OFFICE_PAUSE,
        OFFICE_CALL,
        OFFICE_SILENCE,
        OFFICE_BAR,
        OFFICE_LOCKED,
        OFFICE_BANG,
        OFFICE_INSIDE,
        OFFICE_VOICE,
        OFFICE_REPLY,
        OFFICE_PLEA,
        OFFICE_STEPS,
        OFFICE_FIGURE,
        OFFICE_STOP,
        OFFICE_HOOD,
        OFFICE_OUTSIDE,
        OFFICE_REPORT,
        OFFICE_IDENTIFY,
        OFFICE_STUCK,
        OFFICE_WATER,
        OFFICE_CHOICE,
        FREE_TURN,
        FREE_PROMISE,
        FREE_HEAVE,
        FREE_OPEN,
        FREE_THANKS,
        FREE_SAFE,
        FREE_ANSWER,
        FREE_ENTER,
        FREE_JOB,
        FREE_INTRO,
        FREE_GATE,
        FREE_BLAME,
        FREE_WHO,
        FREE_WITNESS,
        FREE_LOCKED,
        FREE_FACE,
        FREE_OUTFIT,
        FREE_ASK,
        FREE_UNIFORM,
        FREE_SHOCK,
        FREE_URGENT,
        FREE_WHEEL,
        FREE_STOP,
        FREE_SURPRISE,
        FREE_WRONG,
        FREE_CHAIN,
        FREE_LOOK,
        FREE_CHECK,
        CHASE_PROMISE,
        CHASE_START,
        CHASE_STOP,
        CHASE_RUN,
        CHASE_TEAR,
        CHASE_UNIFORM,
        CHASE_REACT,
        CHASE_LOST,
        CHASE_EMPTY,
        CHASE_MISS,
        CHASE_GLINT,
        CHASE_FIND,
        CHASE_PIN,
        CHASE_RECALL,
        CHASE_GUARD,
        CHASE_KEEP,
        CHASE_ITEM,
        CHASE_REMEMBER,
        CHASE_BACK,
        RETURN_FLOOD,
        RETURN_CALL,
        RETURN_SILENCE,
        RETURN_ASK,
        RETURN_REPLY,
        RETURN_OPEN,
        RETURN_INSIDE,
        RETURN_SORRY,
        RETURN_INJURY,
        RETURN_OFFER,
        RETURN_WHEEL,
        RETURN_WHAT,
        RETURN_INTRO,
        RETURN_EXAMINE,
        RETURN_BROKEN,
        RETURN_SHOCK,
        CHAIN_STUDY,
        CHAIN_AGE,
        CHAIN_ASK,
        CHAIN_BROKEN,
        CHAIN_VOICE,
        CHAIN_JAEI,
        CHAIN_FAMILY,
        CHAIN_SHELTER,
        CHAIN_CLOAK,
        CHAIN_CAPTAIN,
        CHAIN_TURN,
        CHAIN_END,
        MARKS_ASK,
        MARKS_SHOW,
        MARKS_LIFT,
        MARKS_WEAR,
        MARKS_DENTS,
        MARKS_STARE,
        MARKS_INTENT,
        MARKS_LOOK,
        MARKS_RECOGNIZE,
        TESTIMONY_GREETING,
        TESTIMONY_ASK,
        TESTIMONY_LOCK,
        TESTIMONY_FACE,
        TESTIMONY_NEWS,
        TESTIMONY_GO,
        TESTIMONY_UNIFORM,
        TESTIMONY_SHOCK,
        TESTIMONY_CONFIRM,
        TESTIMONY_PAUSE,
        TESTIMONY_VERIFY,
        PIN_WORRY,
        PIN_FALL,
        PIN_REGRET,
        PIN_CAUGHT,
        PIN_LOST,
        PIN_TAKE,
        PIN_FOUND,
        PIN_LOOK,
        PIN_PAUSE,
        PIN_SHOCK,
        PIN_ASK,
        PIN_CONFIRM,
        PIN_TURN,
        PIN_ERASED,
        PIN_PURPOSE,
        PIN_UNKNOWN,
        PIN_GIVE_BACK,
        PIN_KEEP,
        FIX_FIRST,
        FIX_ASK,
        FIX_FORGE,
        FIX_IDEA,
        FIX_SPARE,
        FIX_WHAT,
        FIX_LINK,
        FIX_REMEMBER,
        FIX_WHERE,
        FIX_TOOLS,
        TOOLS_OPEN,
        TOOLS_LOOK,
        TOOLS_POUCH,
        TOOLS_MISSING,
        TOOLS_YESTERDAY,
        TOOLS_LIFT,
        TOOLS_SUSPECT,
        TOOLS_OTHER,
        TOOLS_SCAN,
        CRATE_NOTICE,
        CRATE_NEAR,
        CRATE_FIND,
        CRATE_ANSWER,
        CRATE_USE,
        CRATE_RECOGNIZE,
        CRATE_KNOW,
        CRATE_MANBOK,
        CRATE_SIZE,
        CRATE_HELP,
        CRATE_REMOVE,
        HELP_KEEPER,
        HELP_YES,
        HELP_NEAR,
        HELP_FAST,
        HELP_SORRY,
        HELP_REST,
        HELP_OFFER,
        HELP_JAEI,
        HELP_PALM,
        HELP_OK,
        HELP_LAMP,
        HELP_LIGHT,
        HELP_SLOW,
        FIX_TEST,
        FIX_HIT,
        FIX_ASSIST,
        FIX_PAUSE,
        FIX_SHIFT,
        FIX_HOLD,
        FIX_AGAIN,
        FIX_SOUND,
        FIX_WORK,
        FIX_CHECK,
        FIX_DONE,
        FIX_READY,
        FIX_SLOW,
        FIX_THANKS,
        TURN_ASK,
        TURN_STOP,
        TURN_WHY,
        TURN_FERRY,
        TURN_NO,
        TURN_RUSH,
        TURN_PEOPLE,
        TURN_WARN,
        PIER_WINDOW,
        PIER_LIGHT,
        PIER_WATCH,
        PIER_RISE,
        PIER_HURRY,
        PIER_ASK,
        PIER_HEAVY,
        PIER_SPLIT,
        PIER_SIGNAL,
        PIER_BELL,
        PIER_AGREE,
        PIER_LOOK,
        DUTY_CHOICE,
        STAY_REPLY,
        STAY_CAPTAIN,
        STAY_WAIT,
        WATCH_WINDOW,
        WATCH_LINK,
        WATCH_SLOW,
        WATCH_OK,
        WATCH_JOB,
        WATCH_SPRING,
        WATCH_DOUBT,
        WATCH_THANK,
        WATCH_SMILE,
        SIGNAL_MOVES,
        SIGNAL_CALL,
        SIGNAL_SEE,
        SIGNAL_ARRIVE,
        SIGNAL_ONE,
        SIGNAL_TWO,
        SIGNAL_THREE,
        SIGNAL_COUNT,
        SIGNAL_START,
        WIND_TOGETHER,
        WIND_SOUND,
        WIND_MORE,
        WIND_CHAIN,
        WIND_OPEN,
        WIND_PAUSE,
        WIND_SNAP,
        WIND_STOP,
        WIND_WORRY,
        WIND_SPREAD,
        WIND_HEIGHT,
        WIND_HALF,
        WIND_FLOW,
        WIND_RISK,
        WIND_LOOK,
        WIND_CHOICE,
        WIND_PUSH,
        WIND_RAISED,
        WIND_DRAIN,
        WIND_FAIL,
        WIND_DROP,
        WIND_LOCK,
        WIND_PIN,
        WIND_SPILL,
        WARN_REPLY,
        WARN_CAPTAIN,
        WARN_PATH,
        BOAT_ARRIVE,
        BOAT_CALL,
        BOAT_QUIET,
        BOAT_LIGHT,
        BOAT_WARNING,
        BOAT_MOVEMENT,
        BOAT_STARTLE,
        BOAT_REVEAL,
        BOAT_GUARD,
        BOAT_WORK,
        BOAT_ALONE,
        BOAT_ASK,
        BOAT_LOOK,
        BOAT_NAME,
        BOAT_DEMAND,
        BOAT_SHOCK,
        BOAT_WEATHER,
        BOAT_ATTACK,
        BOAT_COAT,
        BOAT_RECOGNIZE,
        BOAT_WHERE,
        BOAT_RIVER,
        BOAT_HIDE,
        BOAT_TURN,
        BOAT_FOREST,
        BOAT_SPOT,
        BOAT_TREE,
        BOAT_MINE,
        BOAT_THINK,
        BOAT_DARK,
        BOAT_HELP,
        BOAT_OTHERS,
        BOAT_LAST,
        BOAT_HURRY,
        BOAT_GATE,
        BOAT_SLEEVE,
        BOAT_TIE,
        BOAT_TIME,
        BOAT_LOSS,
        BOAT_WAIT,
        BOAT_CHOICE,
        TIE_AGREE,
        TIE_READY,
        TIE_SIGNAL,
        TIE_SAFE,
        TIE_THANKS,
        RING_HURRY,
        RING_SAFE,
        RING_LOSS,
        LATE_WAVE,
        LATE_STOP,
        LATE_BELL,
        LATE_LOSS,
        DRAIN_ROAR,
        DRAIN_NOTICE,
        DRAIN_RELIEF,
        DRAIN_THANKS,
        DRAIN_REMIND,
        DRAIN_FORGE,
        SPILL_RIVER,
        SPILL_RISE,
        SPILL_FLOW,
        SPILL_STREET,
        SPILL_CHECK,
        SPILL_OFFER,
        SPILL_WAIT,
        DROP_SHOCK,
        DROP_RING,
        DROP_REGRET,
        DROP_LEAVE,
        DROP_ASK,
        DROP_EVACUATE,
        DROP_HELP,
        OFFICE_DEPART,
        CAPTAIN_CALL,
        CAPTAIN_INQUIRE,
        CAPTAIN_INTRO,
        CAPTAIN_RESCUED,
        CAPTAIN_RESULT,
        REPORT_DRAIN,
        REPORT_RELIEF,
        REPORT_SPILL,
        REPORT_HURRY,
        REPORT_DROP,
        REPORT_SHOCK,
        REPORT_HAND,
        REPORT_SAFE,
        REPORT_NOD,
        REPORT_FIRST,
        MOORED_WATCH,
        MOORED_SAFE,
        MOORED_LATE,
        MOORED_WORRY,
        MOORED_HOUSE,
        MOORED_JOIN,
        LOST_SORRY,
        LOST_AGREE,
        LOST_SIGH,
        LOST_LIFE,
        LOST_QUIET,
        LOST_CLIMB,
        EMPTY_PIER,
        EMPTY_REGRET,
        EMPTY_HEAR,
        EMPTY_CRY,
        EMPTY_WHERE,
        EMPTY_GO,
        PIER_ASCENT,
        PIER_WELCOME,
        PIER_LAST,
        PIER_GATE_RESULT,
        PIER_FAMILIAR,
        PIER_GREETING,
        PIER_KNOW,
        PIER_ERRAND,
        TRAIL_NEWS,
        TRAIL_ASK,
        TRAIL_ACROSS,
        TRAIL_REACT,
        TRAIL_THEFT,
        TRAIL_LIGHT,
        TRAIL_LOOK,
        TRAIL_THINK,
        TRAIL_WHERE,
        TRAIL_OLD,
        PATROL_PATH,
        PATROL_STREET,
        PATROL_ASK,
        PATROL_STRANGE,
        PATROL_WHAT,
        PATROL_MORE,
        PATROL_POSTS,
        PATROL_MISSING,
        PATROL_LAST,
        PATROL_PACE,
        GUARD_CRY,
        GUARD_RUN,
        GUARD_RECOGNIZE,
        GUARD_INTRO,
        GUARD_FOUND,
        GUARD_REBUKE,
        GUARD_NORTH,
        GUARD_GATE,
        GUARD_ALL,
        GUARD_WHO,
        GUARD_ORDER,
        ORDER_ME,
        ORDER_REASON,
        ORDER_SOURCE,
        ORDER_POST,
        ORDER_WHAT,
        ORDER_GIVE,
        ORDER_READ,
        ORDER_AUTHOR,
        ORDER_DENY,
        ORDER_SEAL,
        ORDER_CHECK,
        ORDER_CONFIRM,
        ORDER_THEFT,
        ORDER_DRAWER,
        ORDER_LOCKED,
        RECALL_BENCH,
        RECALL_DESK,
        RECALL_WHY,
        RECALL_OPEN,
        RECALL_SURPRISE,
        RECALL_ASSUMED,
        RECALL_DOOR,
        RECALL_INSIDE,
        RECALL_FOOTSTEPS,
        RECALL_REPLY,
        JUNCTION_ARRIVE,
        JUNCTION_DIVERSION,
        JUNCTION_GATE,
        JUNCTION_PLAN,
        JUNCTION_SEND,
        JUNCTION_ACK,
        JUNCTION_HELP,
        JUNCTION_THANKS,
        JUNCTION_LETTER,
        JUNCTION_CHECK,
        JUNCTION_OFFER,
        JUNCTION_NEED,
        JUNCTION_CHOICE,
        JUNCTION_POST,
        JUNCTION_VILLAGE,
        TRACK_STOP,
        TRACK_CALL,
        TRACK_NOTICE,
        TRACK_SHAPE,
        TRACK_TEST,
        TRACK_FOUND,
        TRACK_HINT,
        TRACK_WRONG,
        TRACK_LIGHT,
        TRACK_REALIZE,
        TRACK_SOLE,
        TRACK_MORE,
        TRACK_FOLLOW,
        TRACK_INSIDE,
        DESK_WAIT,
        DESK_SINCE,
        DESK_CONFIRM,
        DESK_STAIRS,
        DESK_ASK,
        DESK_LOCKED,
        DESK_UNLOCK,
        DESK_ODD,
        DESK_WHY,
        DESK_LOCK,
        DESK_HOW,
        DESK_MAYBE,
        DESK_SPARE,
        DESK_ONLY,
        SEAL_THERE,
        SEAL_USED,
        SEAL_TOUCH,
        SEAL_TODAY,
        SEAL_ENTER,
        SEAL_CLOSE,
        SEAL_STUCK,
        SEAL_HUH,
        SEAL_CATCH,
        DRAFT_CORNER,
        DRAFT_FIND,
        DRAFT_SEE,
        DRAFT_READ,
        DRAFT_WHERE,
        DRAFT_WAIT,
        DRAFT_COMPARE,
        DRAFT_MATCH,
        DRAFT_ASK,
        DRAFT_DENY,
        DRAFT_DOOR,
        DRAFT_PAUSE,
        DRAFT_GO,
        DRAFT_NOW,
        DRAFT_WARNING,
        ELDER_CALL,
        ELDER_STOP,
        ELDER_ASK,
        ELDER_PLEAD,
        ELDER_WHERE,
        ELDER_KNOW,
        ELDER_LEAD,
        ELDER_JOIN,
        ALLEY_CLEAR,
        ALLEY_DRAIN,
        ALLEY_WALK,
        ALLEY_SLIP,
        ALLEY_WATER,
        ALLEY_HIGH,
        ALLEY_DOOR,
        ALLEY_POINT,
        ALLEY_LIGHT,
        ALLEY_YES,
        PORCH_ARRIVE,
        PORCH_CHECK,
        PORCH_WHO,
        PORCH_GO,
        PORCH_WIFE,
        PORCH_SAFE,
        PORCH_RELIEF,
        PORCH_OFFER,
        PORCH_LIFT,
        CARRY_TEST,
        CARRY_DONE,
        CARRY_REST,
        CARRY_SORRY,
        CARRY_REASSURE,
        CARRY_BEACON,
        CARRY_RECOVER,
        FAMILY_MEET,
        FAMILY_CHECK,
        FAMILY_SAFE,
        FAMILY_THANKS,
        FAMILY_WAIT,
        FAMILY_WHERE,
        FAMILY_WHO,
        FAMILY_GUARD,
        FAMILY_SHOCK,
        WITNESS_FACE,
        WITNESS_COAT,
        WITNESS_REACT,
        WITNESS_UNIFORM,
        WITNESS_WHEN,
        WITNESS_BELL,
        WITNESS_SHOW,
        WITNESS_PIN,
        WITNESS_YES,
        WITNESS_SOURCE,
        WITNESS_PICKUP,
        WITNESS_LOOK,
        WITNESS_ERASED,
        WITNESS_RETURN,
        WITNESS_KEEPER,
        WITNESS_OFFICE,
        WITNESS_LOCK,
        CROWD_LIGHTS,
        CROWD_WHY,
        CROWD_WIDE,
        CROWD_DOOR,
        CROWD_SHOCK,
        CROWD_WINDOW,
        CROWD_WATCH,
        CROWD_ODD,
        CROWD_AGREE,
        CROWD_GO,
        POST_RELOCK,
        POST_LEAVE,
        POST_QUESTION,
        POST_WORRY,
        POST_SHELTER,
        POST_EXITS,
        POST_ONE,
        POST_TRAP,
        POST_HURRY,
        VILLAGE_RELOCK,
        VILLAGE_LEAVE,
        VILLAGE_QUEUE,
        VILLAGE_SPACE,
        VILLAGE_ROOM,
        VILLAGE_RAIN,
        VILLAGE_PACE,
        STORE_ARRIVE,
        STORE_KNOCK,
        STORE_ASK,
        STORE_CLOSED,
        STORE_PEOPLE,
        STORE_REPLY,
        STORE_MAKE_ROOM,
        STORE_RECALL_DOOR,
        STORE_TRY_LIFT,
        STORE_CATCH,
        STORE_ODD,
        STORE_RECALL_WINDOW,
        STORE_TRY_PUSH,
        STORE_THUD,
        STORE_SOUND,
        STORE_LISTEN,
        STORE_WHISPER,
        STORE_HELLO,
        STORE_VOICE,
        STORE_REFUSE,
        STORE_CAPTAIN,
        STORE_GUARD,
        STORE_STIR,
        STORE_SURPRISE,
        STORE_LIE,
        STORE_HEARD,
        STORE_THIEVES,
        STORE_SHOCK,
        STORE_WARNING,
        STORE_DRAFT,
        STORE_BARRED,
        STORE_WITNESS,
        STORE_EXPECTED,
        STORE_CRY,
        STORE_SOOTHE,
        STORE_FAMILIAR,
        STORE_RECOGNIZE,
        STORE_STEP,
        STORE_FAMILY,
        STORE_APPEAR,
        STORE_GREET,
        STORE_YES,
        STORE_FATHER,
        STORE_SAFE,
        STORE_RELIEF,
        STORE_WHO,
        STORE_ESCORT,
        STORE_COAT,
        STORE_CONFIRM,
        STORE_WHERE,
        STORE_PUZZLED,
        STORE_WHERE_REPLY,
        STORE_CLARIFY,
        STORE_HERE,
        STORE_LOOK,
        STORE_BACK,
        STORE_STARTLE,
        STORE_TURN,
        STORE_DUCK,
        CLOAK_WAIT,
        CLOAK_SEEN,
        CLOAK_SHADOW,
        CLOAK_ASK,
        CLOAK_HELP,
        CLOAK_WHO,
        CLOAK_FATHER,
        CLOAK_PAUSE,
        CLOAK_WHERE,
        CLOAK_UNSURE,
        CLOAK_LEAN,
        CLOAK_STILL,
        CLOAK_SCAN,
        CLOAK_WARN,
        CLOAK_BUT,
        CLOAK_THIEVES,
        CLOAK_YES,
        CLOAK_RETREAT,
        SIGNAL_RISE,
        KNOCK_THREE,
        SIGNAL_SOUND,
        SIGNAL_ANSWER,
        KNOCK_TWO,
        SIGNAL_DOUBT,
        SIGNAL_WALK,
        SIGNAL_HIDE,
        SIGNAL_NEAR,
        SIGNAL_HEEL,
        SIGNAL_PRINT,
        SIGNAL_RECALL,
        SIGNAL_POST,
        SIGNAL_COAT,
        SIGNAL_DOOR,
        SIGNAL_VILLAGE,
        SIGNAL_HAT,
        SIGNAL_ME,
        SIGNAL_VOICE,
        SIGNAL_OUTSIDE,
        SIGNAL_GUARD,
        SIGNAL_CAPTAIN,
        SIGNAL_NAME,
        SIGNAL_ALONE,
        SIGNAL_REPLY,
        SIGNAL_EARLY,
        SIGNAL_ASK,
        SIGNAL_GIVE,
        SIGNAL_HAND,
        SIGNAL_PAIR,
        PAPER_SLIP,
        PAPER_OOPS,
        PAPER_WIND,
        PAPER_FEET,
        PAPER_ORDER,
        PAPER_APPROACH,
        PAPER_THINK,
        PAPER_CHOICE,
        TAKE_FIRST,
        TAKE_SHOCK,
        TAKE_ASK,
        TAKE_LOOK,
        TAKE_RUN,
        TAKE_DROP,
        TAKE_WAIT,
        TAKE_OPEN,
        FOLLOW_HIDE,
        FOLLOW_PICK,
        FOLLOW_GO,
        FOLLOW_HURRY,
        FOLLOW_STEPS,
        FOLLOW_WAIT,
        FOLLOW_WHERE,
        FOLLOW_TRAIL,
        PAPER_LATE,
        LATE_STILL,
        LATE_WHO,
        LATE_STARTLE,
        LATE_GAZE,
        LATE_IMAGE,
        LATE_FOUND,
        LATE_FLEE,
        LATE_LOST,
        LATE_BUNDLE,
        LETTER_WIPE,
        LETTER_WHAT,
        LETTER_FIRST,
        LETTER_NAME,
        LETTER_READ,
        LETTER_HURT,
        LETTER_AGAIN,
        LETTER_LURE,
        LETTER_TREE,
        LETTER_RECALL,
        LETTER_BOAT,
        LETTER_SUSPECT,
        LETTER_RIVER,
        LETTER_GATHER,
        REPORT_CALL,
        REPORT_HAT,
        REPORT_PASS_NOTE,
        REPORT_READ,
        REPORT_NAME,
        REPORT_TRICK,
        REPORT_WHERE,
        REPORT_SHOP,
        REPORT_RUSH_CAPTAIN,
        REPORT_GUARD,
        REPORT_WHAT,
        REPORT_EXPLAIN,
        REPORT_TURN,
        REPORT_WELL,
        REPORT_LIE,
        REPORT_WARN,
        REPORT_RUSH_GUARD,
        SMITH_STEPS,
        SMITH_HIDE,
        SMITH_LANE,
        SMITH_CORNER,
        SMITH_HOME,
        SMITH_STOP,
        SMITH_NOTE,
        SMITH_WHY,
        SMITH_KNOCK,
        SMITH_CALL,
        SMITH_VOICE,
        SMITH_WHO,
        SMITH_OPEN,
        SMITH_ASK,
        SMITH_BOY,
        SMITH_ACCIDENT,
        SMITH_SHOCK,
        SMITH_INJURY,
        SMITH_HURT,
        SMITH_OFFER,
        SMITH_ORDER,
        SMITH_READ,
        SMITH_LIE,
        SMITH_WATCH,
        SMITH_RISK,
        SMITH_WINDOW,
        SMITH_PLAN,
        SMITH_TEST,
        SMITH_CROSS,
        SMITH_TAP,
        SMITH_WHISPER,
        SMITH_EYES,
        SMITH_STARTLE,
        SMITH_HUSH,
        SMITH_SECRET,
        SMITH_NOD,
        SMITH_SPOTTED,
        SMITH_YOU,
        SMITH_MINU,
        SMITH_GRAB,
        SMITH_MISSED,
        SMITH_CONFUSED,
        CASE_PICK,
        CASE_WHAT,
        CASE_OPEN,
        CASE_SEAL,
        CASE_CHECK,
        CASE_REVERSE,
        CASE_SEARCH,
        CASE_SHEET,
        CASE_TRY,
        CASE_TEST,
        CASE_COMPARE,
        CASE_MATCH,
        CASE_DRAWER,
        CASE_RECALL,
        CASE_COPY,
        CASE_POST,
        CASE_THEFT,
        TICKET_SEARCH,
        TICKET_NOTICE,
        TICKET_WIPE,
        TICKET_WHY,
        TICKET_RECALL,
        TICKET_USE,
        TICKET_SHOP,
        TICKET_TURN,
        TICKET_READ,
        TICKET_ASK,
        SEND_TOGETHER,
        SEND_STAY,
        SEND_FIRST,
        SEND_EXPLAIN,
        SEND_YES,
        SEND_CALL,
        SEND_REPLY,
        SEND_CAUTION,
        SEND_GO,
        SEND_GUARD,
        SEND_WORRY,
        SEND_OFFER,
        SEND_JAEI,
        SEND_MOTHER,
        SEND_WINDOW,
        SEND_LEAVE,
        FORGE_RETURN,
        FORGE_LIGHT,
        FORGE_ENTER,
        FORGE_CALL,
        FORGE_TURN,
        FORGE_SHOCK,
        FORGE_VISITOR,
        FORGE_WHO,
        FORGE_GREEN,
        FORGE_NOBODY,
        FORGE_CLOSE,
        FORGE_RELIEF,
        FORGE_SACK,
        FORGE_REASON,
        FORGE_SHOW,
        FORGE_READ,
        FORGE_INJURY,
        FORGE_FINE,
        FORGE_SIGN,
        FORGE_FAKE,
        FORGE_REPORT,
        FORGE_LURE,
        FORGE_UNKNOWN,
        FORGE_PAUSE,
        FEIGN_HIDE,
        FEIGN_HURRY,
        FEIGN_ASK,
        FEIGN_LEG,
        FEIGN_GRIEF,
        FEIGN_SIGH,
        FEIGN_MEDICINE,
        FEIGN_WAIT,
        FEIGN_SOON,
        FEIGN_STOP,
        FEIGN_CALL,
        FEIGN_YES,
        FEIGN_MET,
        FEIGN_STIFF,
        FEIGN_WRONG,
        FEIGN_REPAIR,
        FEIGN_SILENT,
        FEIGN_HAT,
        FEIGN_OUT,
        FEIGN_LIFT,
        FEIGN_DROP,
        FEIGN_GO,
        FEIGN_WHERE,
        FEIGN_FLEE,
        FEIGN_KNEW,
        FEIGN_KNOW,
        FEIGN_INSIDE,
        FEIGN_SEE,
        FEIGN_PICK,
        FEIGN_ENTER,
        CHASE_FINE,
        CHASE_ANGRY,
        CHASE_FOLLOW,
        CHASE_STORE,
        CHASE_TELL,
        CHASE_MOMENT,
        CHASE_LOOK,
        CHASE_FAMILIAR,
        CHASE_KNOW,
        CHASE_CUSTOMER,
        CHASE_BUNDLE,
        CHASE_LEFT,
        CHASE_BRING,
        BUNDLE_OPEN,
        BUNDLE_CASE,
        BUNDLE_STAMP,
        BUNDLE_WOOD,
        SEAL_RETURN,
        SEAL_CHECK,
        SEAL_WHERE,
        SEAL_FOUND,
        SEAL_LIGHT,
        SEAL_SHOCK,
        SEAL_SAME,
        SEAL_ALIKE,
        SEAL_MORE,
        SEAL_SHOW,
        SEAL_SHOP,
        SEAL_KEEP,
        SEAL_GUARD,
        SEAL_LEADER,
        SEAL_OWNER,
        SEAL_HOW,
        SEAL_TOKEN,
        SEAL_VISIT,
        SEAL_RECALL,
        SEAL_TRUST,
        SEAL_RUN,
        TOKEN_ENTER,
        TOKEN_TABLE,
        TOKEN_ASK,
        TOKEN_SHOP,
        TOKEN_TURN,
        TOKEN_NUMBER,
        TOKEN_OWNER,
        TOKEN_SOURCE,
        TOKEN_REPLY,
        BOOK_OPEN,
        BOOK_LOOK,
        BOOK_STOP,
        BOOK_KNEW,
        BOOK_ASK,
        BOOK_BADGE,
        BOOK_GUARD,
        BOOK_HOOK,
        BOOK_HERE,
        BOOK_GONE,
        BOOK_WHY,
        BOOK_LOST,
        BOOK_SHOW,
        BOOK_THIS,
        BOOK_TURN,
        BOOK_MATCH,
        BOOK_SURE,
        BOOK_FIXED,
        BOOK_MARK,
        BOOK_SCRATCH,
        BOOK_FROWN,
        BOOK_ODD,
        BOOK_WHAT,
        BOOK_ERASED,
        BOOK_POCKET,
        BOOK_SAMPLE,
        BOOK_REAL,
        BOOK_CLOTHES,
        BOOK_CHECK,
        BOOK_OWNER,
        BOOK_NAME,
        BOOK_REMEMBER,
        BOOK_RECORD,
        BOOK_WHERE,
        BOOK_ROTATE,
        BOOK_PAGE,
        BOOK_REVEAL,
        BOOK_FRIEND,
        BOOK_FACE,
        BOOK_WAS_IT,
        BOOK_NO,
        BOOK_SURPRISE,
        BOOK_KNOW,
        BOOK_OTHER,
        VISITOR_STEPS,
        VISITOR_KNOCK,
        VISITOR_CALL,
        VISITOR_FAMILIAR,
        VISITOR_NAME,
        VISITOR_GLANCE,
        VISITOR_WHY,
        LEDGER_CHOICE,
        LEDGER_SHOW,
        LEDGER_ASK,
        LEDGER_HIDE,
        LEDGER_OPEN,
        LEDGER_REASON,
        TWO_NAME,
        TWO_ENTER,
        TWO_BADGE,
        TWO_ASK,
        TWO_FAVOR,
        TWO_WHO,
        TWO_PORTER,
        TWO_GREEN,
        TWO_YES,
        TWO_SAME,
        TWO_KNOW,
        TWO_REPORT,
        TWO_FACE,
        TWO_PARTNERS,
        TWO_RETURNED,
        TWO_WAIT,
        TWO_EVENING,
        TWO_WHAT,
        TWO_HAND,
        TWO_CHECK,
        TWO_FOUND,
        TWO_PICKUP,
        TWO_AGAIN,
        TWO_CONFIRM,
        TWO_REPAIR,
        TWO_RUB,
        TWO_ANGER,
        TWO_ERASE,
        TWO_GUESS,
        TWO_BACK,
        TWO_SAFE,
        TWO_CLOSE,
        TWO_EARLY,
        TWO_VISIT,
        TWO_GLANCE,
        TWO_ALONE,
        TWO_ARRIVED,
        TWO_ALREADY,
        TWO_RAN,
        TWO_SLIPPED,
        TWO_ONLY,
        TWO_HOW,
        TWO_HEARD,
        TWO_COAT,
        TWO_MISSING,
        TWO_WHERE,
        TWO_BROKEN,
        TWO_SHOP,
        TWO_MAYBE,
        TWO_HAT,
        TWO_SURPRISE,
        TWO_EXCUSE,
        TWO_LOOK,
        TWO_DOUBT,
        TWO_CHANGE,
        RECALL_SEAT,
        RECALL_REASON,
        RECALL_CAPTAIN,
        RECALL_JOIN,
        RECALL_BRIEF,
        RECALL_CALL,
        RECALL_STORE_OPEN,
        RECALL_CANT,
        RECALL_STORE_WHY,
        RECALL_BLOCK,
        RECALL_WINDOW,
        RECALL_HELLO,
        RECALL_CHILD,
        RECALL_HELP,
        RECALL_TRUST,
        RECALL_REQUEST,
        RECALL_TURN,
        RECALL_STORE_DOOR,
        RECALL_OTHERS,
        RECALL_WAIT,
        RECALL_YES,
        RECALL_FATHER,
        RECALL_MINU,
        RECALL_WORK,
        RECALL_HOW,
        RECALL_SEARCH,
        RECALL_WHO,
        RECALL_MET,
        RECALL_THEN,
        RECALL_CAPTURE,
        RECALL_FINE,
        RECALL_QUESTION,
        RECALL_STORE_REPLY,
        RECALL_MANBOK,
        IMPOSTOR_STEP,
        IMPOSTOR_ASK,
        IMPOSTOR_YES,
        IMPOSTOR_INTRO,
        IMPOSTOR_FIRST,
        IMPOSTOR_WHO,
        IMPOSTOR_NAME,
        IMPOSTOR_SHOCK,
        IMPOSTOR_WHAT,
        IMPOSTOR_REPEAT,
        IMPOSTOR_REAL,
        IMPOSTOR_STEPS,
        IMPOSTOR_WARN,
        IMPOSTOR_RETREAT,
        IMPOSTOR_BACK,
        IMPOSTOR_LIE,
        IMPOSTOR_RUSH,
        IMPOSTOR_DESTINATION,
        IMPOSTOR_DECOY,
        IMPOSTOR_JAEI,
        IMPOSTOR_RELIEF,
        IMPOSTOR_REASON,
        IMPOSTOR_FIRE,
        IMPOSTOR_ITEM,
        IMPOSTOR_THINK,
        IMPOSTOR_BOX,
        IMPOSTOR_MAYBE,
        IMPOSTOR_ASK_BOX,
        KEY_PUT,
        KEY_CLOTH,
        KEY_UNWRAP,
        KEY_NOTICE,
        KEY_OWNER,
        KEY_SURPRISE,
        KEY_COPY,
        KEY_WHERE,
        KEY_DRAWER,
        KEY_REMEMBER,
        KEY_KNOW,
        KEY_ONLY,
        KEY_SEAL,
        KEY_UNLOCK,
        KEY_AGREE,
        KEY_ORIGINAL,
        KEY_SEARCH,
        KEY_PAUSE,
        KEY_WHY,
        KEY_ANOTHER,
        KEY_MORE,
        KEY_FIRST,
        KEY_LOST,
        KEY_YESTERDAY,
        KEY_LOOK,
        KEY_CUSTOMER,
        KEY_WHAT,
        KEY_ALONE,
        ALARM_SOUND,
        ALARM_BELL,
        ALARM_GUARD,
        ALARM_OPEN,
        ALARM_RED,
        ALARM_WHERE,
        ALARM_JAEI,
        ALARM_RUN,
        ALARM_HAT,
        ALARM_BAG,
        ALARM_RECOGNIZE,
        ALARM_FORK,
        ALARM_CHOICE,
        ALARM_RESCUE,
        RIVER_TITLE,
        ALARM_PURSUIT,
        ALARM_MISSED,
        ALARM_LATE,

        FIRE_TITLE(ChapterTwo.FIRE_TITLE),
        FIRE_ARRIVE(ChapterTwo.FIRE_ARRIVE),
        FIRE_CALL(ChapterTwo.FIRE_CALL),
        FIRE_GREET(ChapterTwo.FIRE_GREET),
        FIRE_LATE(ChapterTwo.FIRE_LATE),
        FIRE_LATE_CALL(ChapterTwo.FIRE_LATE_CALL),
        FIRE_LATE_REPLY(ChapterTwo.FIRE_LATE_REPLY),
        FIRE_ASK(ChapterTwo.FIRE_ASK),
        FIRE_NONE(ChapterTwo.FIRE_NONE),
        FIRE_LOCK(ChapterTwo.FIRE_LOCK),
        FIRE_BLOCK(ChapterTwo.FIRE_BLOCK),
        FIRE_WHERE(ChapterTwo.FIRE_WHERE),
        FIRE_THERE(ChapterTwo.FIRE_THERE),
        FIRE_STEP(ChapterTwo.FIRE_STEP),
        FIRE_JAEI(ChapterTwo.FIRE_JAEI),
        FIRE_BACK(ChapterTwo.FIRE_BACK),
        FIRE_HURT(ChapterTwo.FIRE_HURT),
        FIRE_SMOKE(ChapterTwo.FIRE_SMOKE),
        FIRE_COUGH(ChapterTwo.FIRE_COUGH),
        FIRE_SOOTHE(ChapterTwo.FIRE_SOOTHE),
        FIRE_HEAR(ChapterTwo.FIRE_HEAR),
        FIRE_NAME(ChapterTwo.FIRE_NAME),
        FIRE_BABY(ChapterTwo.FIRE_BABY),
        FIRE_AFRAID(ChapterTwo.FIRE_AFRAID),
        FIRE_PROMISE(ChapterTwo.FIRE_PROMISE),
        FIRE_OFFER(ChapterTwo.FIRE_OFFER),
        FIRE_PALM(ChapterTwo.FIRE_PALM),
        FIRE_LIGHT(ChapterTwo.FIRE_LIGHT),
        FIRE_LOWER(ChapterTwo.FIRE_LOWER),
        FIRE_CATCH(ChapterTwo.FIRE_CATCH),
        FIRE_CHECK(ChapterTwo.FIRE_CHECK),
        FIRE_OK(ChapterTwo.FIRE_OK),
        FIRE_GUARD(ChapterTwo.FIRE_GUARD),
        FIRE_PLEASE(ChapterTwo.FIRE_PLEASE),
        FIRE_HANDOFF(ChapterTwo.FIRE_HANDOFF),
        FIRE_THANKS(ChapterTwo.FIRE_THANKS),
        FIRE_OTHERS(ChapterTwo.FIRE_OTHERS),
        FIRE_ARGUE(ChapterTwo.FIRE_ARGUE),
        FIRE_SHOUT(ChapterTwo.FIRE_SHOUT),
        FIRE_BANDITS(ChapterTwo.FIRE_BANDITS),
        FIRE_ANGRY(ChapterTwo.FIRE_ANGRY),
        FIRE_RISE(ChapterTwo.FIRE_RISE),
        FIRE_WAIT(ChapterTwo.FIRE_WAIT),
        FIRE_WHEN(ChapterTwo.FIRE_WHEN),
        FIRE_SILENT(ChapterTwo.FIRE_SILENT),
        FIRE_WHISPER(ChapterTwo.FIRE_WHISPER),
        FIRE_MANBOK(ChapterTwo.FIRE_MANBOK),
        FIRE_WHY(ChapterTwo.FIRE_WHY),
        FIRE_SEARCH(ChapterTwo.FIRE_SEARCH),
        FIRE_STILL(ChapterTwo.FIRE_STILL),
        FIRE_OUTSIDE(ChapterTwo.FIRE_OUTSIDE),
        FIRE_PAUSE(ChapterTwo.FIRE_PAUSE),
        FIRE_KEY(ChapterTwo.FIRE_KEY),
        FIRE_WANT(ChapterTwo.FIRE_WANT),
        FIRE_PLAN(ChapterTwo.FIRE_PLAN),
        FIRE_CRASH(ChapterTwo.FIRE_CRASH),
        FIRE_FLAMES(ChapterTwo.FIRE_FLAMES),
        FIRE_HURRY(ChapterTwo.FIRE_HURRY),
        FIRE_THINK(ChapterTwo.FIRE_THINK),
        FIRE_IDEA(ChapterTwo.FIRE_IDEA),
        FIRE_TRUTH(ChapterTwo.FIRE_TRUTH),
        FIRE_CHOICE(ChapterTwo.FIRE_CHOICE),
        FIRE_LURE(ChapterTwo.FIRE_LURE),
        FIRE_BAIT(ChapterTwo.FIRE_BAIT),
        FIRE_TURN(ChapterTwo.FIRE_TURN),
        FIRE_DOUBT(ChapterTwo.FIRE_DOUBT),
        FIRE_GLANCE(ChapterTwo.FIRE_GLANCE),
        FIRE_LURE_TEST(ChapterTwo.FIRE_LURE_TEST),
        FIRE_POINT(ChapterTwo.FIRE_POINT),
        FIRE_CLUE(ChapterTwo.FIRE_CLUE),
        FIRE_UNBAR(ChapterTwo.FIRE_UNBAR),
        FIRE_RELEASE(ChapterTwo.FIRE_RELEASE),
        FIRE_SECRET(ChapterTwo.FIRE_SECRET),
        FIRE_CAUGHT(ChapterTwo.FIRE_CAUGHT),
        FIRE_STOP(ChapterTwo.FIRE_STOP),
        FIRE_SLIP(ChapterTwo.FIRE_SLIP),
        FIRE_NARROW(ChapterTwo.FIRE_NARROW),
        FIRE_EXPOSE(ChapterTwo.FIRE_EXPOSE),
        FIRE_PROOF(ChapterTwo.FIRE_PROOF),
        FIRE_DENY(ChapterTwo.FIRE_DENY),
        FIRE_STAND(ChapterTwo.FIRE_STAND),
        FIRE_LIFT(ChapterTwo.FIRE_LIFT),
        FIRE_STUCK(ChapterTwo.FIRE_STUCK),
        FIRE_RUN(ChapterTwo.FIRE_RUN),
        FIRE_TOGETHER(ChapterTwo.FIRE_TOGETHER),
        FIRE_PUSH_TEST(ChapterTwo.FIRE_PUSH_TEST),
        FIRE_WIDE(ChapterTwo.FIRE_WIDE),
        FIRE_TRUST(ChapterTwo.FIRE_TRUST),
        FIRE_CATCH_DOOR(ChapterTwo.FIRE_CATCH_DOOR),
        FIRE_BRACE(ChapterTwo.FIRE_BRACE),
        FIRE_QUEUE(ChapterTwo.FIRE_QUEUE),
        ESCORT_FAMILY(ChapterTwo.ESCORT_FAMILY),
        ESCORT_BABY(ChapterTwo.ESCORT_BABY),
        ESCORT_CHECK(ChapterTwo.ESCORT_CHECK),
        ESCORT_SAFE(ChapterTwo.ESCORT_SAFE),
        ESCORT_FATHER(ChapterTwo.ESCORT_FATHER),
        ESCORT_THANK(ChapterTwo.ESCORT_THANK),
        ESCORT_LOOK(ChapterTwo.ESCORT_LOOK),
        ESCORT_ASK(ChapterTwo.ESCORT_ASK),
        ESCORT_WHO(ChapterTwo.ESCORT_WHO),
        ESCORT_REMIND(ChapterTwo.ESCORT_REMIND),
        ESCORT_SPOT(ChapterTwo.ESCORT_SPOT),
        ESCORT_SEE(ChapterTwo.ESCORT_SEE),
        ESCORT_CALL(ChapterTwo.ESCORT_CALL),
        ESCORT_INTERCEPT(ChapterTwo.ESCORT_INTERCEPT),
        ESCORT_SLIP(ChapterTwo.ESCORT_SLIP),
        ESCORT_LET_GO(ChapterTwo.ESCORT_LET_GO),
        ESCORT_ACCUSE(ChapterTwo.ESCORT_ACCUSE),
        ESCORT_RUN(ChapterTwo.ESCORT_RUN),
        ESCORT_POINT(ChapterTwo.ESCORT_POINT),
        ESCORT_RECOGNIZE(ChapterTwo.ESCORT_RECOGNIZE),
        ESCORT_SHOUT(ChapterTwo.ESCORT_SHOUT),
        ESCORT_GRAB(ChapterTwo.ESCORT_GRAB),
        ESCORT_STILL(ChapterTwo.ESCORT_STILL),
        ESCORT_FACE(ChapterTwo.ESCORT_FACE),
        ESCORT_CLAIM(ChapterTwo.ESCORT_CLAIM),
        ESCORT_NAME(ChapterTwo.ESCORT_NAME),
        ESCORT_LIE(ChapterTwo.ESCORT_LIE),
        ESCORT_PAUSE(ChapterTwo.ESCORT_PAUSE),
        ESCORT_JOKE(ChapterTwo.ESCORT_JOKE),
        ESCORT_WHAT(ChapterTwo.ESCORT_WHAT),
        ESCORT_REAL(ChapterTwo.ESCORT_REAL),
        ESCORT_SHOCK(ChapterTwo.ESCORT_SHOCK),
        ESCORT_WALL(ChapterTwo.ESCORT_WALL),
        ESCORT_CAPTAIN(ChapterTwo.ESCORT_CAPTAIN),
        ESCORT_QUIET(ChapterTwo.ESCORT_QUIET),
        ESCORT_CHARGE(ChapterTwo.ESCORT_CHARGE),
        ESCORT_DENY(ChapterTwo.ESCORT_DENY),
        ESCORT_ASK_FIRE(ChapterTwo.ESCORT_ASK_FIRE),
        ESCORT_UNKNOWN(ChapterTwo.ESCORT_UNKNOWN),
        ESCORT_BLOCK(ChapterTwo.ESCORT_BLOCK),
        ESCORT_NO_REPLY(ChapterTwo.ESCORT_NO_REPLY),
        ESCORT_PRESS(ChapterTwo.ESCORT_PRESS),
        ESCORT_SILENCE(ChapterTwo.ESCORT_SILENCE),
        ESCORT_KEY(ChapterTwo.ESCORT_KEY),
        ESCORT_IGNORE(ChapterTwo.ESCORT_IGNORE),
        ESCORT_DRAWER(ChapterTwo.ESCORT_DRAWER),
        ESCORT_SURPRISE(ChapterTwo.ESCORT_SURPRISE),
        ESCORT_MANBOK(ChapterTwo.ESCORT_MANBOK),
        ESCORT_GLARE(ChapterTwo.ESCORT_GLARE),
        ESCORT_HUSH(ChapterTwo.ESCORT_HUSH),
        ESCORT_NOTICE(ChapterTwo.ESCORT_NOTICE),
        ESCORT_CRASH(ChapterTwo.ESCORT_CRASH),
        ESCORT_SPARKS(ChapterTwo.ESCORT_SPARKS),
        ESCORT_WARNING(ChapterTwo.ESCORT_WARNING),
        ESCORT_STARTLE(ChapterTwo.ESCORT_STARTLE),
        ESCORT_SPREAD(ChapterTwo.ESCORT_SPREAD),
        ESCORT_GATHER(ChapterTwo.ESCORT_GATHER),
        ESCORT_PRISONER(ChapterTwo.ESCORT_PRISONER),
        ESCORT_POST(ChapterTwo.ESCORT_POST),
        ESCORT_TWO(ChapterTwo.ESCORT_TWO),
        ESCORT_ORDER(ChapterTwo.ESCORT_ORDER),
        ESCORT_YES(ChapterTwo.ESCORT_YES),
        ESCORT_LEAVE(ChapterTwo.ESCORT_LEAVE),
        ESCORT_THREE(ChapterTwo.ESCORT_THREE),
        ESCORT_ALERT(ChapterTwo.ESCORT_ALERT),
        ESCORT_LISTEN(ChapterTwo.ESCORT_LISTEN),
        ESCORT_HAND(ChapterTwo.ESCORT_HAND),
        ESCORT_RECALL(ChapterTwo.ESCORT_RECALL),
        ESCORT_ECHO(ChapterTwo.ESCORT_ECHO),
        ESCORT_MEMORY(ChapterTwo.ESCORT_MEMORY),
        ESCORT_NOW(ChapterTwo.ESCORT_NOW),
        ESCORT_TWO_TAPS(ChapterTwo.ESCORT_TWO_TAPS),
        ESCORT_DOUBT(ChapterTwo.ESCORT_DOUBT),
        ESCORT_REPLY(ChapterTwo.ESCORT_REPLY),
        ESCORT_COUNT(ChapterTwo.ESCORT_COUNT),
        ESCORT_ALLY(ChapterTwo.ESCORT_ALLY),
        ESCORT_AROUND(ChapterTwo.ESCORT_AROUND),
        ESCORT_ALONE(ChapterTwo.ESCORT_ALONE),
        ESCORT_WORRY(ChapterTwo.ESCORT_WORRY),
        ESCORT_WARN(ChapterTwo.ESCORT_WARN),
        ESCORT_FOLLOW(ChapterTwo.ESCORT_FOLLOW),
        ESCORT_CHOICE(ChapterTwo.ESCORT_CHOICE),
        ESCORT_REPORT(ChapterTwo.ESCORT_REPORT),
        ESCORT_REPORT_WHICH(ChapterTwo.ESCORT_REPORT_WHICH),
        ESCORT_REPORT_RIGHT(ChapterTwo.ESCORT_REPORT_RIGHT),
        ESCORT_REPORT_END(ChapterTwo.ESCORT_REPORT_END),
        ESCORT_TRAIL(ChapterTwo.ESCORT_TRAIL),
        ESCORT_TRAIL_END(ChapterTwo.ESCORT_TRAIL_END),
        ESCORT_MISSED(ChapterTwo.ESCORT_MISSED),
        ESCORT_LATE(ChapterTwo.ESCORT_LATE),
        ESCORT_LATE_ASK(ChapterTwo.ESCORT_LATE_ASK),
        ESCORT_LATE_END(ChapterTwo.ESCORT_LATE_END),
        ALLEY_HANDOFF(ChapterTwo.ALLEY_HANDOFF),
        ALLEY_ASK(ChapterTwo.ALLEY_ASK),
        ALLEY_SUSPECT(ChapterTwo.ALLEY_SUSPECT),
        ALLEY_ACCEPT(ChapterTwo.ALLEY_ACCEPT),
        ALLEY_DESCEND(ChapterTwo.ALLEY_DESCEND),
        ALLEY_BLOCKED(ChapterTwo.ALLEY_BLOCKED),
        ALLEY_FOUND(ChapterTwo.ALLEY_FOUND),
        ALLEY_WHICH(ChapterTwo.ALLEY_WHICH),
        ALLEY_IDENTIFY(ChapterTwo.ALLEY_IDENTIFY),
        ALLEY_REACH(ChapterTwo.ALLEY_REACH),
        ALLEY_UNTIE(ChapterTwo.ALLEY_UNTIE),
        ALLEY_INTERRUPT(ChapterTwo.ALLEY_INTERRUPT),
        ALLEY_HALT(ChapterTwo.ALLEY_HALT),
        ALLEY_ALARM(ChapterTwo.ALLEY_ALARM),
        ALLEY_QUESTION(ChapterTwo.ALLEY_QUESTION),
        ALLEY_EXCUSE(ChapterTwo.ALLEY_EXCUSE),
        ALLEY_CHECK(ChapterTwo.ALLEY_CHECK),
        ALLEY_LOOSE(ChapterTwo.ALLEY_LOOSE),
        ALLEY_DISARM(ChapterTwo.ALLEY_DISARM),
        ALLEY_DISTRACT(ChapterTwo.ALLEY_DISTRACT),
        SEARCH_CHOICE(ChapterTwo.SEARCH_CHOICE),
        ALLEY_HIDE(ChapterTwo.ALLEY_HIDE),
        ALLEY_TURN(ChapterTwo.ALLEY_TURN),
        ALLEY_COMPLAIN(ChapterTwo.ALLEY_COMPLAIN),
        ALLEY_MOVE_CART(ChapterTwo.ALLEY_MOVE_CART),
        ALLEY_WAIT(ChapterTwo.ALLEY_WAIT),
        ALLEY_NOISE(ChapterTwo.ALLEY_NOISE),
        ALLEY_WHISPER(ChapterTwo.ALLEY_WHISPER),
        ALLEY_ESCAPE(ChapterTwo.ALLEY_ESCAPE),
        ALLEY_LEAVE(ChapterTwo.ALLEY_LEAVE),
        ALLEY_WHAT(ChapterTwo.ALLEY_WHAT),
        ALLEY_INSIDE(ChapterTwo.ALLEY_INSIDE),
        ALLEY_STILL(ChapterTwo.ALLEY_STILL),
        ALLEY_SEND(ChapterTwo.ALLEY_SEND),
        ALLEY_SHOCK(ChapterTwo.ALLEY_SHOCK),
        ALLEY_GOAL(ChapterTwo.ALLEY_GOAL),
        ALLEY_DRAWER(ChapterTwo.ALLEY_DRAWER),
        ALLEY_MEMORY(ChapterTwo.ALLEY_MEMORY),
        ALLEY_KEY(ChapterTwo.ALLEY_KEY),
        ALLEY_MANBOK(ChapterTwo.ALLEY_MANBOK),
        ALLEY_READY(ChapterTwo.ALLEY_READY),
        SHADOW_CHOICE(ChapterTwo.SHADOW_CHOICE),
        ALLEY_REASSURE(ChapterTwo.ALLEY_REASSURE),
        ALLEY_EMPTY(ChapterTwo.ALLEY_EMPTY),
        ALLEY_TOO_LATE(ChapterTwo.ALLEY_TOO_LATE),
        ALLEY_HURRY(ChapterTwo.ALLEY_HURRY),
        ALLEY_RETURN(ChapterTwo.ALLEY_RETURN),
        ALLEY_CAPTAIN(ChapterTwo.ALLEY_CAPTAIN),
        ALLEY_ALONE(ChapterTwo.ALLEY_ALONE),
        ALLEY_RELAY(ChapterTwo.ALLEY_RELAY),
        ALLEY_SCOLD(ChapterTwo.ALLEY_SCOLD),
        ALLEY_SORRY(ChapterTwo.ALLEY_SORRY),
        ALLEY_NOW(ChapterTwo.ALLEY_NOW),
        ALLEY_TWO(ChapterTwo.ALLEY_TWO),
        ALLEY_RUSH(ChapterTwo.ALLEY_RUSH),
        APPROACH_CHOICE(ChapterTwo.APPROACH_CHOICE),
        SEARCH_POUCH(ChapterTwo.SEARCH_POUCH),
        SEARCH_WRISTS(ChapterTwo.SEARCH_WRISTS),
        SHADOW_WARN(ChapterTwo.SHADOW_WARN),
        SHADOW_FOLLOW(ChapterTwo.SHADOW_FOLLOW),
        APPROACH_DOOR(ChapterTwo.APPROACH_DOOR),
        APPROACH_WINDOW(ChapterTwo.APPROACH_WINDOW),
        RECORD_COINS(ChapterTwo.RECORD_COINS),
        RECORD_SHOW(ChapterTwo.RECORD_SHOW),
        RECORD_KEY(ChapterTwo.RECORD_KEY),
        RECORD_FILED(ChapterTwo.RECORD_FILED),
        RECORD_COMPARE(ChapterTwo.RECORD_COMPARE),
        RECORD_SIMILAR(ChapterTwo.RECORD_SIMILAR),
        RECORD_LOST(ChapterTwo.RECORD_LOST),
        RECORD_DEMAND(ChapterTwo.RECORD_DEMAND),
        RECORD_HESITATE(ChapterTwo.RECORD_HESITATE),
        RECORD_DROP(ChapterTwo.RECORD_DROP),
        RECORD_FREE(ChapterTwo.RECORD_FREE),
        RECORD_WARN(ChapterTwo.RECORD_WARN),
        RECORD_CATCH(ChapterTwo.RECORD_CATCH),
        RECORD_WRIST(ChapterTwo.RECORD_WRIST),
        RECORD_STOP(ChapterTwo.RECORD_STOP),
        RECORD_HELP(ChapterTwo.RECORD_HELP),
        RECORD_ORDER(ChapterTwo.RECORD_ORDER),
        RECORD_YES(ChapterTwo.RECORD_YES),
        RECORD_PAPER(ChapterTwo.RECORD_PAPER),
        RECORD_WHAT(ChapterTwo.RECORD_WHAT),
        RECORD_UNFOLD(ChapterTwo.RECORD_UNFOLD),
        RECORD_NOTE(ChapterTwo.RECORD_NOTE),
        RECORD_NAMES(ChapterTwo.RECORD_NAMES),
        RECORD_BOOK(ChapterTwo.RECORD_BOOK),
        RECORD_ASK(ChapterTwo.RECORD_ASK),
        RECORD_EXPLAIN(ChapterTwo.RECORD_EXPLAIN),
        RECORD_BACK(ChapterTwo.RECORD_BACK),
        RECORD_TEAR(ChapterTwo.RECORD_TEAR),
        RECORD_DRAIN(ChapterTwo.RECORD_DRAIN),
        RECORD_ESCAPE(ChapterTwo.RECORD_ESCAPE),
        RECORD_CHASE(ChapterTwo.RECORD_CHASE),
        RECORD_POUCH(ChapterTwo.RECORD_POUCH),
        RECORD_CALL(ChapterTwo.RECORD_CALL),
        RECORD_PURSUE(ChapterTwo.RECORD_PURSUE),
        CART_SHOCK(ChapterTwo.CART_SHOCK),
        CART_REPORT(ChapterTwo.CART_REPORT),
        CART_ASK(ChapterTwo.CART_ASK),
        CART_TURN(ChapterTwo.CART_TURN),
        CART_DOUBT(ChapterTwo.CART_DOUBT),
        CART_CHALLENGE(ChapterTwo.CART_CHALLENGE),
        CART_SILENCE(ChapterTwo.CART_SILENCE),
        CART_RUN(ChapterTwo.CART_RUN),
        CART_TIP(ChapterTwo.CART_TIP),
        CART_DODGE(ChapterTwo.CART_DODGE),
        CART_BLOCK(ChapterTwo.CART_BLOCK),
        CART_DESTROY(ChapterTwo.CART_DESTROY),
        CART_LEDGER(ChapterTwo.CART_LEDGER),
        WATCH_ARRIVE(ChapterTwo.WATCH_ARRIVE),
        WATCH_EXIT(ChapterTwo.WATCH_EXIT),
        WATCH_RETURN(ChapterTwo.WATCH_RETURN),
        WATCH_REPLY(ChapterTwo.WATCH_REPLY),
        WATCH_SHUT(ChapterTwo.WATCH_SHUT),
        WATCH_LOOSE(ChapterTwo.WATCH_LOOSE),
        WATCH_PROMISE(ChapterTwo.WATCH_PROMISE),
        WATCH_FIND(ChapterTwo.WATCH_FIND),
        WATCH_YESTERDAY(ChapterTwo.WATCH_YESTERDAY),
        WATCH_PAGE(ChapterTwo.WATCH_PAGE),
        WATCH_BURN(ChapterTwo.WATCH_BURN),
        WATCH_FIRE(ChapterTwo.WATCH_FIRE),
        WATCH_FEAR(ChapterTwo.WATCH_FEAR),
        LAMP_ENTRY(ChapterTwo.LAMP_ENTRY),
        LAMP_STOP(ChapterTwo.LAMP_STOP),
        LAMP_CAPTAIN(ChapterTwo.LAMP_CAPTAIN),
        LAMP_DROP(ChapterTwo.LAMP_DROP),
        LAMP_TILT(ChapterTwo.LAMP_TILT),
        LAMP_ALERT(ChapterTwo.LAMP_ALERT),
        LAMP_DOWN(ChapterTwo.LAMP_DOWN),
        LAMP_LATE(ChapterTwo.LAMP_LATE),
        PAGE_PEEK(ChapterTwo.PAGE_PEEK),
        PAGE_POINT(ChapterTwo.PAGE_POINT),
        PAGE_FOUND(ChapterTwo.PAGE_FOUND),
        PAGE_SURE(ChapterTwo.PAGE_SURE),
        PAGE_TIME(ChapterTwo.PAGE_TIME),
        PAGE_NAME(ChapterTwo.PAGE_NAME),
        PAGE_ORIGIN(ChapterTwo.PAGE_ORIGIN),
        PAGE_CORNER(ChapterTwo.PAGE_CORNER),
        PAGE_WHO(ChapterTwo.PAGE_WHO),
        PAGE_OPEN(ChapterTwo.PAGE_OPEN),
        PAGE_SHOUT(ChapterTwo.PAGE_SHOUT),
        PAGE_HIDE(ChapterTwo.PAGE_HIDE),
        PAGE_WITNESS(ChapterTwo.PAGE_WITNESS),
        KEY_POINT(ChapterTwo.KEY_POINT),
        KEY_GUARD(ChapterTwo.KEY_GUARD),
        KEY_ANSWER(ChapterTwo.KEY_ANSWER),
        KEY_RUN(ChapterTwo.KEY_RUN),
        KEY_STUCK(ChapterTwo.KEY_STUCK),
        KEY_CURSE(ChapterTwo.KEY_CURSE),
        KEY_PRY(ChapterTwo.KEY_PRY),
        KEY_HALT(ChapterTwo.KEY_HALT),
        KEY_FLINCH(ChapterTwo.KEY_FLINCH),
        KEY_OFFER(ChapterTwo.KEY_OFFER),
        KEY_LOOKING(ChapterTwo.KEY_LOOKING),
        KEY_DEMAND(ChapterTwo.KEY_DEMAND),
        KEY_GLANCE(ChapterTwo.KEY_GLANCE),
        DESK_CHASE(ChapterTwo.DESK_CHASE),
        DESK_KEY_TURN(ChapterTwo.DESK_KEY_TURN),
        DESK_CLICK(ChapterTwo.DESK_CLICK),
        DESK_FIND(ChapterTwo.DESK_FIND),
        DESK_DATE(ChapterTwo.DESK_DATE),
        DESK_VOICE(ChapterTwo.DESK_VOICE),
        DESK_TEAR(ChapterTwo.DESK_TEAR),
        DESK_TIP(ChapterTwo.DESK_TIP),
        DESK_FIRE(ChapterTwo.DESK_FIRE),
        DESK_ESCAPE(ChapterTwo.DESK_ESCAPE),
        DESK_OUT(ChapterTwo.DESK_OUT),
        DESK_REQUEST(ChapterTwo.DESK_REQUEST),
        DESK_YES(ChapterTwo.DESK_YES),
        DESK_TEST(ChapterTwo.DESK_TEST),
        DESK_SAVED(ChapterTwo.DESK_SAVED),
        DESK_BURNT(ChapterTwo.DESK_BURNT),
        FORK_RISE(ChapterTwo.FORK_RISE),
        FORK_ASK(ChapterTwo.FORK_ASK),
        FORK_LOG(ChapterTwo.FORK_LOG),
        FORK_WHAT(ChapterTwo.FORK_WHAT),
        FORK_NAMES(ChapterTwo.FORK_NAMES),
        FORK_ALARM(ChapterTwo.FORK_ALARM),
        FORK_LOOK(ChapterTwo.FORK_LOOK),
        FORK_HELP(ChapterTwo.FORK_HELP),
        FORK_PATH(ChapterTwo.FORK_PATH),
        FORK_WORRY(ChapterTwo.FORK_WORRY),
        FORK_CHOICE(ChapterTwo.FORK_CHOICE),
        FORK_REPORT(ChapterTwo.FORK_REPORT),
        FORK_SCOUT(ChapterTwo.FORK_SCOUT),
        FORK_MISSED(ChapterTwo.FORK_MISSED),
        PEEK_UNLOCK(ChapterTwo.PEEK_UNLOCK),
        PEEK_FOUND(ChapterTwo.PEEK_FOUND),
        PEEK_GIVE(ChapterTwo.PEEK_GIVE),
        PEEK_WAIT(ChapterTwo.PEEK_WAIT),
        PEEK_HURRY(ChapterTwo.PEEK_HURRY),
        PEEK_CHECK(ChapterTwo.PEEK_CHECK),
        PEEK_TURN(ChapterTwo.PEEK_TURN),
        PEEK_HERE(ChapterTwo.PEEK_HERE),
        PEEK_SURE(ChapterTwo.PEEK_SURE),
        PEEK_TIME(ChapterTwo.PEEK_TIME),
        PEEK_WHO(ChapterTwo.PEEK_WHO),
        PEEK_CLOSE(ChapterTwo.PEEK_CLOSE),
        PEEK_CHOICE(ChapterTwo.PEEK_CHOICE),
        PEEK_LEAVE(ChapterTwo.PEEK_LEAVE),
        PEEK_TEST(ChapterTwo.PEEK_TEST),
        PEEK_SEEN(ChapterTwo.PEEK_SEEN),
        PEEK_NOISE(ChapterTwo.PEEK_NOISE),
        PEEK_CAUGHT(ChapterTwo.PEEK_CAUGHT),
        FLOOR_BLOCK(ChapterTwo.FLOOR_BLOCK),
        FLOOR_CALL(ChapterTwo.FLOOR_CALL),
        FLOOR_OIL(ChapterTwo.FLOOR_OIL),
        FLOOR_TEST(ChapterTwo.FLOOR_TEST),
        FLOOR_SAVE(ChapterTwo.FLOOR_SAVE),
        FLOOR_YES(ChapterTwo.FLOOR_YES),
        FLOOR_RAGE(ChapterTwo.FLOOR_RAGE),
        FLOOR_EXIT(ChapterTwo.FLOOR_EXIT),
        FLOOR_BURN(ChapterTwo.FLOOR_BURN),
        FLOOR_NO(ChapterTwo.FLOOR_NO),
        FLOOR_LOSS(ChapterTwo.FLOOR_LOSS),
        FLOOR_HURT(ChapterTwo.FLOOR_HURT),
        FLOOR_REPLY(ChapterTwo.FLOOR_REPLY),
        FLOOR_OUT(ChapterTwo.FLOOR_OUT),
        BLADE_STOP(ChapterTwo.BLADE_STOP),
        BLADE_RAISE(ChapterTwo.BLADE_RAISE),
        BLADE_CALM(ChapterTwo.BLADE_CALM),
        BLADE_ROPE(ChapterTwo.BLADE_ROPE),
        BLADE_STALL(ChapterTwo.BLADE_STALL),
        BLADE_STEP(ChapterTwo.BLADE_STEP),
        BLADE_THINK(ChapterTwo.BLADE_THINK),
        BLADE_GRIP(ChapterTwo.BLADE_GRIP),
        BLADE_ALERT(ChapterTwo.BLADE_ALERT),
        BLADE_CHOICE(ChapterTwo.BLADE_CHOICE),
        BLADE_SHOUT(ChapterTwo.BLADE_SHOUT),
        BLADE_TURN(ChapterTwo.BLADE_TURN),
        BLADE_OPEN(ChapterTwo.BLADE_OPEN),
        BLADE_TARGET(ChapterTwo.BLADE_TARGET),
        BLADE_LATE(ChapterTwo.BLADE_LATE),
        WRIST_WARN(ChapterTwo.WRIST_WARN),
        WRIST_PIN(ChapterTwo.WRIST_PIN),
        WRIST_GRUNT(ChapterTwo.WRIST_GRUNT),
        WRIST_ORDER(ChapterTwo.WRIST_ORDER),
        WRIST_DROP(ChapterTwo.WRIST_DROP),
        WRIST_ROPE(ChapterTwo.WRIST_ROPE),
        WRIST_REPLY(ChapterTwo.WRIST_REPLY),
        WRIST_TIED(ChapterTwo.WRIST_TIED),
        WRIST_DRAWER(ChapterTwo.WRIST_DRAWER),
        WRIST_ASK(ChapterTwo.WRIST_ASK),
        WRIST_SEAL(ChapterTwo.WRIST_SEAL),
        WRIST_LIFT(ChapterTwo.WRIST_LIFT),
        WRIST_LOOK(ChapterTwo.WRIST_LOOK),
        WRIST_CALL(ChapterTwo.WRIST_CALL),
        WRIST_WHY(ChapterTwo.WRIST_WHY),
        WRIST_THREAT(ChapterTwo.WRIST_THREAT),
        WRIST_REBUKE(ChapterTwo.WRIST_REBUKE),
        WRIST_OPEN(ChapterTwo.WRIST_OPEN),
        STUB_COVER(ChapterTwo.STUB_COVER),
        STUB_SMOKE(ChapterTwo.STUB_SMOKE),
        STUB_COUGH(ChapterTwo.STUB_COUGH),
        STUB_OPEN(ChapterTwo.STUB_OPEN),
        STUB_EDGE(ChapterTwo.STUB_EDGE),
        STUB_DAY(ChapterTwo.STUB_DAY),
        STUB_LOOK(ChapterTwo.STUB_LOOK),
        STUB_INK(ChapterTwo.STUB_INK),
        STUB_NAME(ChapterTwo.STUB_NAME),
        STUB_DOUBT(ChapterTwo.STUB_DOUBT),
        STUB_ASH(ChapterTwo.STUB_ASH),
        STUB_GONE(ChapterTwo.STUB_GONE),
        STUB_TEAR(ChapterTwo.STUB_TEAR),
        STUB_WHO(ChapterTwo.STUB_WHO),
        STUB_RETURN(ChapterTwo.STUB_RETURN),
        STUB_CHASE(ChapterTwo.STUB_CHASE),
        STUB_MISS(ChapterTwo.STUB_MISS),
        STUB_CHECK(ChapterTwo.STUB_CHECK),
        STUB_REPLY(ChapterTwo.STUB_REPLY),
        STUB_TARGET(ChapterTwo.STUB_TARGET),
        STUB_KNOCK(ChapterTwo.STUB_KNOCK),
        STUB_ECHO(ChapterTwo.STUB_ECHO),
        STUB_SIGNAL(ChapterTwo.STUB_SIGNAL),
        BACK_BOOK(ChapterTwo.BACK_BOOK),
        BACK_HEARD(ChapterTwo.BACK_HEARD),
        BACK_WHERE(ChapterTwo.BACK_WHERE),
        BACK_GUARD(ChapterTwo.BACK_GUARD),
        BACK_ASSIGN(ChapterTwo.BACK_ASSIGN),
        BACK_ACCEPT(ChapterTwo.BACK_ACCEPT),
        BACK_STEPS(ChapterTwo.BACK_STEPS),
        BACK_DOOR(ChapterTwo.BACK_DOOR),
        BACK_STAY(ChapterTwo.BACK_STAY),
        BACK_ENTER(ChapterTwo.BACK_ENTER),
        BACK_SHOCK(ChapterTwo.BACK_SHOCK),
        BACK_EMPTY(ChapterTwo.BACK_EMPTY),
        SLICE_BROWSE(ChapterTwo.SLICE_BROWSE),
        SLICE_FIND(ChapterTwo.SLICE_FIND),
        SLICE_STOP(ChapterTwo.SLICE_STOP),
        SLICE_FOUND(ChapterTwo.SLICE_FOUND),
        SLICE_KNIFE(ChapterTwo.SLICE_KNIFE),
        SLICE_THINK(ChapterTwo.SLICE_THINK),
        SLICE_CHOICE(ChapterTwo.SLICE_CHOICE),
        SLICE_KNOCK(ChapterTwo.SLICE_KNOCK),
        SLICE_SPOTTED(ChapterTwo.SLICE_SPOTTED),
        SLICE_HIDE(ChapterTwo.SLICE_HIDE),
        SLICE_TRAIL(ChapterTwo.SLICE_TRAIL),
        SLICE_LATE(ChapterTwo.SLICE_LATE),
        SLICE_LOST(ChapterTwo.SLICE_LOST),
        SMOKE_RUN(ChapterTwo.SMOKE_RUN),
        SMOKE_CRY(ChapterTwo.SMOKE_CRY),
        SMOKE_OPEN(ChapterTwo.SMOKE_OPEN),
        SMOKE_NO(ChapterTwo.SMOKE_NO),
        SMOKE_COVER(ChapterTwo.SMOKE_COVER),
        SMOKE_LOSS(ChapterTwo.SMOKE_LOSS),
        SILL_LINE(ChapterTwo.SILL_LINE),
        SILL_NAME(ChapterTwo.SILL_NAME),
        SILL_AGAIN(ChapterTwo.SILL_AGAIN),
        SILL_JOB(ChapterTwo.SILL_JOB),
        SILL_BURN(ChapterTwo.SILL_BURN),
        SILL_WITNESS(ChapterTwo.SILL_WITNESS),
        SILL_SMITH(ChapterTwo.SILL_SMITH),
        SILL_HAND(ChapterTwo.SILL_HAND),
        SILL_FEAR(ChapterTwo.SILL_FEAR),
        HIDE_GUARD(ChapterTwo.HIDE_GUARD),
        HIDE_CHAIR(ChapterTwo.HIDE_CHAIR),
        HIDE_THINK(ChapterTwo.HIDE_THINK),
        HIDE_CHOICE(ChapterTwo.HIDE_CHOICE),
        HIDE_ALLEY(ChapterTwo.HIDE_ALLEY),
        HIDE_INSIDE(ChapterTwo.HIDE_INSIDE),
        HIDE_SURPRISE(ChapterTwo.HIDE_SURPRISE),
        HIDE_LATE(ChapterTwo.HIDE_LATE),
        HIDE_HALT(ChapterTwo.HIDE_HALT),
        RELAY_TELL(ChapterTwo.RELAY_TELL),
        RELAY_PAIR(ChapterTwo.RELAY_PAIR),
        RELAY_PLAN(ChapterTwo.RELAY_PLAN),
        RELAY_ASK(ChapterTwo.RELAY_ASK),
        RELAY_TIME(ChapterTwo.RELAY_TIME),
        RELAY_ENTRY(ChapterTwo.RELAY_ENTRY),
        RELAY_HURRY(ChapterTwo.RELAY_HURRY),
        AID_DOOR(ChapterTwo.AID_DOOR),
        AID_CAPTAIN(ChapterTwo.AID_CAPTAIN),
        AID_SWORD(ChapterTwo.AID_SWORD),
        AID_GO(ChapterTwo.AID_GO),
        AID_WORRY(ChapterTwo.AID_WORRY),
        AID_HELP(ChapterTwo.AID_HELP),
        AID_YES(ChapterTwo.AID_YES),
        AID_RUN(ChapterTwo.AID_RUN),
        AID_GUARDS(ChapterTwo.AID_GUARDS),
        AID_ASK(ChapterTwo.AID_ASK),
        AID_UNKNOWN(ChapterTwo.AID_UNKNOWN),
        AID_OPEN(ChapterTwo.AID_OPEN),
        AID_BURNT(ChapterTwo.AID_BURNT),
        AID_DAMAGE(ChapterTwo.AID_DAMAGE),
        AID_SORRY(ChapterTwo.AID_SORRY),
        AID_COMFORT(ChapterTwo.AID_COMFORT),
        AID_INK(ChapterTwo.AID_INK),
        AID_JOB(ChapterTwo.AID_JOB),
        AID_WHAT(ChapterTwo.AID_WHAT),
        AID_CROSS(ChapterTwo.AID_CROSS),
        AID_LOST(ChapterTwo.AID_LOST),
        REACH_FACE(ChapterTwo.REACH_FACE),
        REACH_CLOSE(ChapterTwo.REACH_CLOSE),
        REACH_NAME(ChapterTwo.REACH_NAME),
        REACH_HOW(ChapterTwo.REACH_HOW),
        REACH_INVITE(ChapterTwo.REACH_INVITE),
        REACH_ARM(ChapterTwo.REACH_ARM),
        TWIST_WRIST(ChapterTwo.TWIST_WRIST),
        TWIST_CRY(ChapterTwo.TWIST_CRY),
        TWIST_DROP(ChapterTwo.TWIST_DROP),
        TWIST_STOP(ChapterTwo.TWIST_STOP),
        TWIST_WARN(ChapterTwo.TWIST_WARN),
        TWIST_LOOK(ChapterTwo.TWIST_LOOK),
        TWIST_SAFE(ChapterTwo.TWIST_SAFE),
        TWIST_LEAF(ChapterTwo.TWIST_LEAF),
        TWIST_WHAT(ChapterTwo.TWIST_WHAT),
        TWIST_DOWN(ChapterTwo.TWIST_DOWN),
        TWIST_DEMAND(ChapterTwo.TWIST_DEMAND),
        FIGHT_OUT(ChapterTwo.FIGHT_OUT),
        FIGHT_PAPER(ChapterTwo.FIGHT_PAPER),
        FIGHT_CRASH(ChapterTwo.FIGHT_CRASH),
        FIGHT_CALL(ChapterTwo.FIGHT_CALL),
        FIGHT_CHOICE(ChapterTwo.FIGHT_CHOICE),
        FIGHT_FOLLOW(ChapterTwo.FIGHT_FOLLOW),
        FIGHT_HELP(ChapterTwo.FIGHT_HELP),
        FIGHT_SHOUT(ChapterTwo.FIGHT_SHOUT),
        FIGHT_LATE(ChapterTwo.FIGHT_LATE),
        ENTRY_DATE(ChapterTwo.ENTRY_DATE),
        ENTRY_WHO(ChapterTwo.ENTRY_WHO),
        ENTRY_PAUSE(ChapterTwo.ENTRY_PAUSE),
        ENTRY_REPLY(ChapterTwo.ENTRY_REPLY),
        ENTRY_YOURS(ChapterTwo.ENTRY_YOURS),
        ENTRY_START(ChapterTwo.ENTRY_START),
        ENTRY_COMPARE(ChapterTwo.ENTRY_COMPARE),
        ENTRY_WHY(ChapterTwo.ENTRY_WHY),
        ENTRY_TRIP(ChapterTwo.ENTRY_TRIP),
        ENTRY_DENY(ChapterTwo.ENTRY_DENY),
        ENTRY_HERE(ChapterTwo.ENTRY_HERE),
        ENTRY_MINE(ChapterTwo.ENTRY_MINE),
        ENTRY_READ(ChapterTwo.ENTRY_READ),
        ENTRY_FORGE(ChapterTwo.ENTRY_FORGE),
        ENTRY_FINGER(ChapterTwo.ENTRY_FINGER),
        ENTRY_JOB(ChapterTwo.ENTRY_JOB),
        ENTRY_REALIZE(ChapterTwo.ENTRY_REALIZE),
        ASK_DENY(ChapterTwo.ASK_DENY),
        ASK_KNOW(ChapterTwo.ASK_KNOW),
        ASK_HUH(ChapterTwo.ASK_HUH),
        ASK_BLADE(ChapterTwo.ASK_BLADE),
        ASK_YES(ChapterTwo.ASK_YES),
        ASK_WHY(ChapterTwo.ASK_WHY),
        ASK_TIED(ChapterTwo.ASK_TIED),
        ASK_WATCH(ChapterTwo.ASK_WATCH),
        ASK_SILENT(ChapterTwo.ASK_SILENT),
        ASK_ANSWER(ChapterTwo.ASK_ANSWER),
        ASK_GUARD(ChapterTwo.ASK_GUARD),
        ASK_WRITE(ChapterTwo.ASK_WRITE),
        ASK_ADMIT(ChapterTwo.ASK_ADMIT),
        ASK_FACE(ChapterTwo.ASK_FACE),
        ASK_LIFT(ChapterTwo.ASK_LIFT),
        ASK_NO(ChapterTwo.ASK_NO),
        ASK_WHO(ChapterTwo.ASK_WHO),
        ASK_UNSURE(ChapterTwo.ASK_UNSURE),
        ASK_DOUBT(ChapterTwo.ASK_DOUBT),
        ASK_PROXY(ChapterTwo.ASK_PROXY),
        ASK_COMPANY(ChapterTwo.ASK_COMPANY),
        ASK_PORTER(ChapterTwo.ASK_PORTER),
        ASK_HAT(ChapterTwo.ASK_HAT),
        ASK_FLINCH(ChapterTwo.ASK_FLINCH),
        ASK_CONFIRM(ChapterTwo.ASK_CONFIRM),
        CART_NAME(ChapterTwo.CART_NAME),
        CART_FAKE(ChapterTwo.CART_FAKE),
        CART_KNOW(ChapterTwo.CART_KNOW),
        CART_MAYBE(ChapterTwo.CART_MAYBE),
        CART_JOB(ChapterTwo.CART_JOB),
        CART_ONLY(ChapterTwo.CART_ONLY),
        CART_NEW(ChapterTwo.CART_NEW),
        CART_PAUSE(ChapterTwo.CART_PAUSE),
        CART_RECALL(ChapterTwo.CART_RECALL),
        CART_WHAT(ChapterTwo.CART_WHAT),
        CART_DUSK(ChapterTwo.CART_DUSK),
        CART_PAIR(ChapterTwo.CART_PAIR),
        CART_PORTER(ChapterTwo.CART_PORTER),
        CART_PIN(ChapterTwo.CART_PIN),
        CART_HAT(ChapterTwo.CART_HAT),
        CART_RIGHT(ChapterTwo.CART_RIGHT),
        CART_CHILD(ChapterTwo.CART_CHILD),
        CART_SHADOW(ChapterTwo.CART_SHADOW),
        CART_HEIGHT(ChapterTwo.CART_HEIGHT),
        CART_MATCH(ChapterTwo.CART_MATCH),
        HUSH_LAMP(ChapterTwo.HUSH_LAMP),
        HUSH_SAME(ChapterTwo.HUSH_SAME),
        HUSH_REPLY(ChapterTwo.HUSH_REPLY),
        HUSH_TWO(ChapterTwo.HUSH_TWO),
        HUSH_STEPS(ChapterTwo.HUSH_STEPS),
        HUSH_ASK(ChapterTwo.HUSH_ASK),
        HUSH_GIVE(ChapterTwo.HUSH_GIVE),
        HUSH_OPEN(ChapterTwo.HUSH_OPEN),
        HUSH_ONLY(ChapterTwo.HUSH_ONLY),
        HUSH_CAPTAIN(ChapterTwo.HUSH_CAPTAIN),
        HUSH_REST(ChapterTwo.HUSH_REST),
        HUSH_BURN(ChapterTwo.HUSH_BURN),
        HUSH_FAIL(ChapterTwo.HUSH_FAIL),
        HUSH_SCORCH(ChapterTwo.HUSH_SCORCH),
        HUSH_GOOD(ChapterTwo.HUSH_GOOD),
        HUSH_HAT(ChapterTwo.HUSH_HAT),
        HUSH_GASP(ChapterTwo.HUSH_GASP),
        HUSH_KNOW(ChapterTwo.HUSH_KNOW),
        HUSH_LIE(ChapterTwo.HUSH_LIE),
        HUSH_RETURN(ChapterTwo.HUSH_RETURN),
        HUSH_SPLIT(ChapterTwo.HUSH_SPLIT),
        HUSH_CHOICE(ChapterTwo.HUSH_CHOICE),
        HUSH_CHASE(ChapterTwo.HUSH_CHASE),
        HUSH_MOVE(ChapterTwo.HUSH_MOVE),
        HUSH_SLIP(ChapterTwo.HUSH_SLIP),
        HUSH_CATCH(ChapterTwo.HUSH_CATCH),
        HUSH_ENTER(ChapterTwo.HUSH_ENTER),
        HUSH_POINT(ChapterTwo.HUSH_POINT),
        HUSH_HOLD(ChapterTwo.HUSH_HOLD),
        HUSH_TIMEOUT(ChapterTwo.HUSH_TIMEOUT),
        HUSH_CRY(ChapterTwo.HUSH_CRY),
        HUSH_GONE(ChapterTwo.HUSH_GONE),
        SHOW_ASK(ChapterTwo.SHOW_ASK),
        SHOW_WARN(ChapterTwo.SHOW_WARN),
        SHOW_TELL(ChapterTwo.SHOW_TELL),
        SHOW_STOP(ChapterTwo.SHOW_STOP),
        SHOW_SURE(ChapterTwo.SHOW_SURE),
        SHOW_WHAT(ChapterTwo.SHOW_WHAT),
        SHOW_NAME(ChapterTwo.SHOW_NAME),
        SHOW_LINE(ChapterTwo.SHOW_LINE),
        SHOW_MINE(ChapterTwo.SHOW_MINE),
        TAIL_STEPS(ChapterTwo.TAIL_STEPS),
        TAIL_SORRY(ChapterTwo.TAIL_SORRY),
        TAIL_ASK(ChapterTwo.TAIL_ASK),
        TAIL_NO(ChapterTwo.TAIL_NO),
        TAIL_GET(ChapterTwo.TAIL_GET),
        TAIL_AGAIN(ChapterTwo.TAIL_AGAIN),
        RUN_DODGE(ChapterTwo.RUN_DODGE),
        RUN_WAIT(ChapterTwo.RUN_WAIT),
        RUN_FORGE(ChapterTwo.RUN_FORGE),
        RUN_SWIFT(ChapterTwo.RUN_SWIFT),
        RUN_BREATH(ChapterTwo.RUN_BREATH),
        RUN_SAFE(ChapterTwo.RUN_SAFE),
        RUN_CALL(ChapterTwo.RUN_CALL),
        RUN_JAEI(ChapterTwo.RUN_JAEI),
        RUN_SEARCH(ChapterTwo.RUN_SEARCH),
        RUN_WHY(ChapterTwo.RUN_WHY),
        RUN_NEWS(ChapterTwo.RUN_NEWS),
        RUN_PAUSE(ChapterTwo.RUN_PAUSE),
        RUN_MISSING(ChapterTwo.RUN_MISSING),
        LURE_ORDER(ChapterTwo.LURE_ORDER),
        LURE_LAUGH(ChapterTwo.LURE_LAUGH),
        LURE_SMITH(ChapterTwo.LURE_SMITH),
        LURE_WHY(ChapterTwo.LURE_WHY),
        LURE_ME(ChapterTwo.LURE_ME),
        LURE_BOOK(ChapterTwo.LURE_BOOK),
        LURE_READ(ChapterTwo.LURE_READ),
        LURE_NAME(ChapterTwo.LURE_NAME),
        LURE_CATCH(ChapterTwo.LURE_CATCH),
        GRIP_CATCH(ChapterTwo.GRIP_CATCH),
        GRIP_NO(ChapterTwo.GRIP_NO),
        GRIP_STILL(ChapterTwo.GRIP_STILL),
        GRIP_CRY(ChapterTwo.GRIP_CRY),
        GRIP_TEST(ChapterTwo.GRIP_TEST),
        GRIP_FREE(ChapterTwo.GRIP_FREE),
        GRIP_GASP(ChapterTwo.GRIP_GASP),
        GRIP_BACK(ChapterTwo.GRIP_BACK),
        GRIP_WHY(ChapterTwo.GRIP_WHY),
        GRIP_REPLY(ChapterTwo.GRIP_REPLY),
        GRIP_FAIL(ChapterTwo.GRIP_FAIL),
        GRIP_WHERE(ChapterTwo.GRIP_WHERE),
        GRIP_KNOW(ChapterTwo.GRIP_KNOW),
        GRIP_WHO(ChapterTwo.GRIP_WHO),
        GRIP_SMITH(ChapterTwo.GRIP_SMITH),
        LOST_BOOK(ChapterTwo.LOST_BOOK),
        LOST_WATCH(ChapterTwo.LOST_WATCH),
        LOST_CALL(ChapterTwo.LOST_CALL),
        LOST_FIRE(ChapterTwo.LOST_FIRE),
        LOST_SILENCE(ChapterTwo.LOST_SILENCE),
        LOST_HELP(ChapterTwo.LOST_HELP),
        LOST_PIN(ChapterTwo.LOST_PIN),
        LOST_SAFE(ChapterTwo.LOST_SAFE),
        LOST_WOUND(ChapterTwo.LOST_WOUND),
        LOST_WRIST(ChapterTwo.LOST_WRIST),
        LOST_ARM(ChapterTwo.LOST_ARM),
        LOST_LATER(ChapterTwo.LOST_LATER),
        LOST_BIND(ChapterTwo.LOST_BIND),
        LOST_TRAIL(ChapterTwo.LOST_TRAIL),
        LOST_PASS(ChapterTwo.LOST_PASS),
        LOST_PAIR(ChapterTwo.LOST_PAIR),
        LOST_GUARD(ChapterTwo.LOST_GUARD),
        LOST_CAPTAIN(ChapterTwo.LOST_CAPTAIN),
        LOST_ASK(ChapterTwo.LOST_ASK),
        LOST_GLANCE(ChapterTwo.LOST_GLANCE),
        LOST_MISSING(ChapterTwo.LOST_MISSING),
        LOST_SHOCK(ChapterTwo.LOST_SHOCK),
        LOST_ORDER(ChapterTwo.LOST_ORDER),
        LOST_STAY(ChapterTwo.LOST_STAY),
        LOST_HOW(ChapterTwo.LOST_HOW),
        LOST_NOISE(ChapterTwo.LOST_NOISE),
        LOST_BREAK(ChapterTwo.LOST_BREAK),
        LOST_FALL(ChapterTwo.LOST_FALL),
        LOST_HIDDEN(ChapterTwo.LOST_HIDDEN),
        LOST_DOOR(ChapterTwo.LOST_DOOR),
        LOST_OPEN(ChapterTwo.LOST_OPEN),
        LOST_WHERE(ChapterTwo.LOST_WHERE),
        LOST_PAUSE(ChapterTwo.LOST_PAUSE),
        LOST_AGAIN(ChapterTwo.LOST_AGAIN),
        LOST_FIRST(ChapterTwo.LOST_FIRST),
        HOMECOMING_CHILD(ChapterTwo.HOMECOMING_CHILD),
        HOMECOMING_UNKNOWN(ChapterTwo.HOMECOMING_UNKNOWN),
        HOMECOMING_BURN(ChapterTwo.HOMECOMING_BURN),
        HOMECOMING_MUTE(ChapterTwo.HOMECOMING_MUTE),
        HOMECOMING_KNOCK(ChapterTwo.HOMECOMING_KNOCK),
        HOMECOMING_REPORT(ChapterTwo.HOMECOMING_REPORT),
        HOMECOMING_GONE(ChapterTwo.HOMECOMING_GONE),
        HOMECOMING_DEPART(ChapterTwo.HOMECOMING_DEPART),
        HOMECOMING_BOTH(ChapterTwo.HOMECOMING_BOTH),
        HOMECOMING_LIKE(ChapterTwo.HOMECOMING_LIKE),
        HOMECOMING_SAME(ChapterTwo.HOMECOMING_SAME),
        HOMECOMING_JAEI(ChapterTwo.HOMECOMING_JAEI),
        HOMECOMING_WHY(ChapterTwo.HOMECOMING_WHY),
        HOMECOMING_HURRY(ChapterTwo.HOMECOMING_HURRY),
        HOMECOMING_WHERE(ChapterTwo.HOMECOMING_WHERE),
        HOMECOMING_JNEWS(ChapterTwo.HOMECOMING_JNEWS),
        HOMECOMING_STAY(ChapterTwo.HOMECOMING_STAY),
        HOMECOMING_EAVESDROP(ChapterTwo.HOMECOMING_EAVESDROP),
        HOMECOMING_TAKEN(ChapterTwo.HOMECOMING_TAKEN),
        HOMECOMING_FIND(ChapterTwo.HOMECOMING_FIND),
        HOMECOMING_ESCAPE(ChapterTwo.HOMECOMING_ESCAPE),
        HOMECOMING_SEARCH(ChapterTwo.HOMECOMING_SEARCH),
        CLOAK_REPLY_EAVESDROP(ChapterTwo.CLOAK_REPLY_EAVESDROP),
        CLOAK_REPLY_TAKEN(ChapterTwo.CLOAK_REPLY_TAKEN),
        CLOAK_REPLY_FIND(ChapterTwo.CLOAK_REPLY_FIND),
        CLOAK_REPLY_ESCAPE(ChapterTwo.CLOAK_REPLY_ESCAPE),
        CLOAK_REPLY_SEARCH(ChapterTwo.CLOAK_REPLY_SEARCH),
        HOMECOMING_DASH(ChapterTwo.HOMECOMING_DASH),
        HOMECOMING_LURE(ChapterTwo.HOMECOMING_LURE),
        HOMECOMING_RAGE(ChapterTwo.HOMECOMING_RAGE),
        HOMECOMING_THREAT(ChapterTwo.HOMECOMING_THREAT),
        HOMECOMING_SOUND(ChapterTwo.HOMECOMING_SOUND),
        HOMECOMING_LUCK(ChapterTwo.HOMECOMING_LUCK),
        HOMECOMING_VANISH(ChapterTwo.HOMECOMING_VANISH),
        HOMECOMING_SORE(ChapterTwo.HOMECOMING_SORE),
        HOMECOMING_INSIDE(ChapterTwo.HOMECOMING_INSIDE),
        HOMECOMING_OUTSIDE(ChapterTwo.HOMECOMING_OUTSIDE),
        HOMECOMING_TOGETHER(ChapterTwo.HOMECOMING_TOGETHER),
        HOMECOMING_CLOSE(ChapterTwo.HOMECOMING_CLOSE),
        HOMECOMING_ALONE(ChapterTwo.HOMECOMING_ALONE),
        HOMECOMING_RELAY(ChapterTwo.HOMECOMING_RELAY),
        HOMECOMING_LEAVE(ChapterTwo.HOMECOMING_LEAVE),
        HOMECOMING_BANDAGE(ChapterTwo.HOMECOMING_BANDAGE),
        HOMECOMING_ARRIVE(ChapterTwo.HOMECOMING_ARRIVE),
        HOMECOMING_MEET(ChapterTwo.HOMECOMING_MEET),
        HOMECOMING_ASK(ChapterTwo.HOMECOMING_ASK),
        HOMECOMING_NOT_YET(ChapterTwo.HOMECOMING_NOT_YET),
        HOMECOMING_POST(ChapterTwo.HOMECOMING_POST),
        HOMECOMING_ODD(ChapterTwo.HOMECOMING_ODD),
        HOMECOMING_LOOK(ChapterTwo.HOMECOMING_LOOK),
        HOMECOMING_DIRECT(ChapterTwo.HOMECOMING_DIRECT),
        HOMECOMING_KNOWN(ChapterTwo.HOMECOMING_KNOWN),
        CELLAR_ROOM(ChapterTwo.CELLAR_ROOM),
        CELLAR_DOOR(ChapterTwo.CELLAR_DOOR),
        CELLAR_SURPRISE(ChapterTwo.CELLAR_SURPRISE),
        CELLAR_SHELF(ChapterTwo.CELLAR_SHELF),
        CELLAR_HIDDEN(ChapterTwo.CELLAR_HIDDEN),
        CELLAR_ASH(ChapterTwo.CELLAR_ASH),
        CELLAR_LOOK(ChapterTwo.CELLAR_LOOK),
        CELLAR_PRINT(ChapterTwo.CELLAR_PRINT),
        CELLAR_HEEL(ChapterTwo.CELLAR_HEEL),
        CELLAR_NEXT(ChapterTwo.CELLAR_NEXT),
        CELLAR_NEW(ChapterTwo.CELLAR_NEW),
        CELLAR_ENTER(ChapterTwo.CELLAR_ENTER),
        CELLAR_NOISE(ChapterTwo.CELLAR_NOISE),
        CELLAR_LISTEN(ChapterTwo.CELLAR_LISTEN),
        CELLAR_SOUND(ChapterTwo.CELLAR_SOUND),
        CELLAR_STAY(ChapterTwo.CELLAR_STAY),
        CELLAR_RED(ChapterTwo.CELLAR_RED),
        CELLAR_CHOICE(ChapterTwo.CELLAR_CHOICE),
        CELLAR_FOLLOW(ChapterTwo.CELLAR_FOLLOW),
        CELLAR_STOP(ChapterTwo.CELLAR_STOP),
        CELLAR_CHASE(ChapterTwo.CELLAR_CHASE),
        CELLAR_FAMILIAR(ChapterTwo.CELLAR_FAMILIAR),
        CELLAR_SMALL(ChapterTwo.CELLAR_SMALL),
        CELLAR_CLOTH(ChapterTwo.CELLAR_CLOTH),
        CELLAR_FLOWER(ChapterTwo.CELLAR_FLOWER),
        CELLAR_METAL(ChapterTwo.CELLAR_METAL),
        CELLAR_UNFINISHED(ChapterTwo.CELLAR_UNFINISHED),
        CELLAR_CALL(ChapterTwo.CELLAR_CALL),
        CELLAR_POCKET(ChapterTwo.CELLAR_POCKET),
        CELLAR_LATE(ChapterTwo.CELLAR_LATE),
        LIFT_CLOSE(ChapterTwo.LIFT_CLOSE),
        LIFT_SHUT(ChapterTwo.LIFT_SHUT),
        LIFT_HANDLES(ChapterTwo.LIFT_HANDLES),
        LIFT_STUCK(ChapterTwo.LIFT_STUCK),
        LIFT_PAIR(ChapterTwo.LIFT_PAIR),
        LIFT_WRIST(ChapterTwo.LIFT_WRIST),
        LIFT_TEST(ChapterTwo.LIFT_TEST),
        LIFT_SORE(ChapterTwo.LIFT_SORE),
        LIFT_BLOCK(ChapterTwo.LIFT_BLOCK),
        LIFT_CLEAR(ChapterTwo.LIFT_CLEAR),
        LIFT_DROP(ChapterTwo.LIFT_DROP),
        LIFT_SORRY(ChapterTwo.LIFT_SORRY),
        LIFT_HURT(ChapterTwo.LIFT_HURT),
        LIFT_BOARD(ChapterTwo.LIFT_BOARD),
        LIFT_CRAWL(ChapterTwo.LIFT_CRAWL),
        HIDDEN_ROOM(ChapterTwo.HIDDEN_ROOM),
        HIDDEN_FORGE(ChapterTwo.HIDDEN_FORGE),
        HIDDEN_VILLAGE(ChapterTwo.HIDDEN_VILLAGE),
        HIDDEN_ODD(ChapterTwo.HIDDEN_ODD),
        HIDDEN_WHAT(ChapterTwo.HIDDEN_WHAT),
        HIDDEN_CLEAN(ChapterTwo.HIDDEN_CLEAN),
        HIDDEN_WORK(ChapterTwo.HIDDEN_WORK),
        HIDDEN_CLINK(ChapterTwo.HIDDEN_CLINK),
        HIDDEN_WHO(ChapterTwo.HIDDEN_WHO),
        HIDDEN_QUIET(ChapterTwo.HIDDEN_QUIET),
        HIDDEN_SEARCH(ChapterTwo.HIDDEN_SEARCH),
        HIDDEN_SHOE(ChapterTwo.HIDDEN_SHOE),
        HIDDEN_SHOW(ChapterTwo.HIDDEN_SHOW),
        HIDDEN_BOY(ChapterTwo.HIDDEN_BOY),
        HIDDEN_PLEA(ChapterTwo.HIDDEN_PLEA),
        HIDDEN_APRON(ChapterTwo.HIDDEN_APRON),
        HIDDEN_GIFT(ChapterTwo.HIDDEN_GIFT),
        HIDDEN_PERSON(ChapterTwo.HIDDEN_PERSON),
        HIDDEN_STRAW(ChapterTwo.HIDDEN_STRAW),
        HIDDEN_NAME(ChapterTwo.HIDDEN_NAME),
        HIDDEN_MINU(ChapterTwo.HIDDEN_MINU),
        HIDDEN_SHOCK(ChapterTwo.HIDDEN_SHOCK),
        HIDDEN_KNEEL(ChapterTwo.HIDDEN_KNEEL),
        HIDDEN_TOO(ChapterTwo.HIDDEN_TOO),
        HIDDEN_HIM(ChapterTwo.HIDDEN_HIM),
        HIDDEN_ME(ChapterTwo.HIDDEN_ME),
        HIDDEN_LIE(ChapterTwo.HIDDEN_LIE),
        HIDDEN_LEDGER(ChapterTwo.HIDDEN_LEDGER),
        HIDDEN_PORTER(ChapterTwo.HIDDEN_PORTER),
        HIDDEN_TRUTH(ChapterTwo.HIDDEN_TRUTH),
        HIDDEN_REAL(ChapterTwo.HIDDEN_REAL),
        HIDDEN_HOW(ChapterTwo.HIDDEN_HOW),
        HIDDEN_JOB(ChapterTwo.HIDDEN_JOB),
        HIDDEN_SMITH(ChapterTwo.HIDDEN_SMITH),
        HIDDEN_START(ChapterTwo.HIDDEN_START),
        HIDDEN_EVENING(ChapterTwo.HIDDEN_EVENING),
        HIDDEN_CHEST(ChapterTwo.HIDDEN_CHEST),
        HIDDEN_LEARN(ChapterTwo.HIDDEN_LEARN),
        HIDDEN_DAD(ChapterTwo.HIDDEN_DAD),
        HIDDEN_TRY(ChapterTwo.HIDDEN_TRY),
        HIDDEN_EXPERT(ChapterTwo.HIDDEN_EXPERT),
        HIDDEN_MANBOK(ChapterTwo.HIDDEN_MANBOK),
        HIDDEN_BEARD(ChapterTwo.HIDDEN_BEARD),
        HIDDEN_NOW(ChapterTwo.HIDDEN_NOW),
        HIDDEN_POINT(ChapterTwo.HIDDEN_POINT),
        HIDDEN_ESCAPE(ChapterTwo.HIDDEN_ESCAPE),
        HIDDEN_HIDE(ChapterTwo.HIDDEN_HIDE),
        HIDDEN_CRATE(ChapterTwo.HIDDEN_CRATE),
        HIDDEN_RETURN(ChapterTwo.HIDDEN_RETURN),
        HIDDEN_KEY(ChapterTwo.HIDDEN_KEY),
        HIDDEN_DRAWER(ChapterTwo.HIDDEN_DRAWER),
        HIDDEN_WHERE(ChapterTwo.HIDDEN_WHERE),
        HIDDEN_USE(ChapterTwo.HIDDEN_USE),
        HIDDEN_ARMORY(ChapterTwo.HIDDEN_ARMORY),
        EXIT_ARMORY(ChapterTwo.EXIT_ARMORY),
        EXIT_DUTY(ChapterTwo.EXIT_DUTY),
        EXIT_USE(ChapterTwo.EXIT_USE),
        EXIT_MAYBE(ChapterTwo.EXIT_MAYBE),
        EXIT_ORIGINAL(ChapterTwo.EXIT_ORIGINAL),
        EXIT_COPY(ChapterTwo.EXIT_COPY),
        EXIT_CLOTH(ChapterTwo.EXIT_CLOTH),
        EXIT_SIMILAR(ChapterTwo.EXIT_SIMILAR),
        EXIT_WHERE(ChapterTwo.EXIT_WHERE),
        EXIT_TABLE(ChapterTwo.EXIT_TABLE),
        EXIT_LEFT(ChapterTwo.EXIT_LEFT),
        EXIT_MAYBE_LEFT(ChapterTwo.EXIT_MAYBE_LEFT),
        EXIT_KEEP(ChapterTwo.EXIT_KEEP),
        EXIT_CLATTER(ChapterTwo.EXIT_CLATTER),
        EXIT_NOISE(ChapterTwo.EXIT_NOISE),
        EXIT_CART(ChapterTwo.EXIT_CART),
        EXIT_WAGON(ChapterTwo.EXIT_WAGON),
        EXIT_RIDE(ChapterTwo.EXIT_RIDE),
        EXIT_RUTS(ChapterTwo.EXIT_RUTS),
        EXIT_MANBOK(ChapterTwo.EXIT_MANBOK),
        EXIT_KNOCK(ChapterTwo.EXIT_KNOCK),
        EXIT_CALL(ChapterTwo.EXIT_CALL),
        EXIT_GRAB(ChapterTwo.EXIT_GRAB),
        EXIT_WAIT(ChapterTwo.EXIT_WAIT),
        EXIT_WHY(ChapterTwo.EXIT_WHY),
        EXIT_ME(ChapterTwo.EXIT_ME),
        EXIT_YOU(ChapterTwo.EXIT_YOU),
        EXIT_NAME(ChapterTwo.EXIT_NAME),
        EXIT_ORDER(ChapterTwo.EXIT_ORDER),
        EXIT_BOSS(ChapterTwo.EXIT_BOSS),
        EXIT_LEAD(ChapterTwo.EXIT_LEAD),
        EXIT_FACE(ChapterTwo.EXIT_FACE),
        EXIT_OFFER(ChapterTwo.EXIT_OFFER),
        EXIT_GUESS(ChapterTwo.EXIT_GUESS),
        EXIT_PLAN(ChapterTwo.EXIT_PLAN),
        EXIT_REFUSE(ChapterTwo.EXIT_REFUSE),
        EXIT_BOY(ChapterTwo.EXIT_BOY),
        EXIT_SAFE(ChapterTwo.EXIT_SAFE),
        EXIT_FADING(ChapterTwo.EXIT_FADING),
        EXIT_SHOUT(ChapterTwo.EXIT_SHOUT),
        EXIT_CHOICE(ChapterTwo.EXIT_CHOICE),
        ROAD_RUN(ChapterTwo.ROAD_RUN),
        ROAD_ROPE(ChapterTwo.ROAD_ROPE),
        ROAD_CALL(ChapterTwo.ROAD_CALL),
        ROAD_TURN(ChapterTwo.ROAD_TURN),
        ROAD_WARN(ChapterTwo.ROAD_WARN),
        ROAD_TITLE(ChapterTwo.ROAD_TITLE),
        ROAD_END(ChapterTwo.ROAD_END),
        MASK_OPEN(ChapterTwo.MASK_OPEN),
        MASK_LATE(ChapterTwo.MASK_LATE),
        MASK_FILE(ChapterTwo.MASK_FILE),
        MASK_GIVE(ChapterTwo.MASK_GIVE),
        MASK_KEY(ChapterTwo.MASK_KEY),
        MASK_GO(ChapterTwo.MASK_GO),
        MASK_DOOR(ChapterTwo.MASK_DOOR),
        MASK_VOICE(ChapterTwo.MASK_VOICE),
        MASK_KNOW(ChapterTwo.MASK_KNOW),
        MASK_TITLE(ChapterTwo.MASK_TITLE),
        MASK_END(ChapterTwo.MASK_END),
        SEEN_OPEN(ChapterTwo.SEEN_OPEN),
        SEEN_TWO(ChapterTwo.SEEN_TWO),
        SEEN_BLADE(ChapterTwo.SEEN_BLADE),
        SEEN_SHOUT(ChapterTwo.SEEN_SHOUT),
        SEEN_STEPS(ChapterTwo.SEEN_STEPS),
        SEEN_TITLE(ChapterTwo.SEEN_TITLE),
        SEEN_END(ChapterTwo.SEEN_END),
        PURSUIT_CALL(ChapterTwo.PURSUIT_CALL),
        PURSUIT_DASH(ChapterTwo.PURSUIT_DASH),
        PURSUIT_KNOW(ChapterTwo.PURSUIT_KNOW),
        PURSUIT_CORNER(ChapterTwo.PURSUIT_CORNER),
        PURSUIT_LOST(ChapterTwo.PURSUIT_LOST),
        PURSUIT_HAT(ChapterTwo.PURSUIT_HAT),
        PURSUIT_RECOGNIZE(ChapterTwo.PURSUIT_RECOGNIZE),
        PURSUIT_VOICE(ChapterTwo.PURSUIT_VOICE),
        PURSUIT_DOWN(ChapterTwo.PURSUIT_DOWN),
        PURSUIT_PAIR(ChapterTwo.PURSUIT_PAIR),
        PURSUIT_LATE(ChapterTwo.PURSUIT_LATE),
        PURSUIT_SMITH(ChapterTwo.PURSUIT_SMITH),
        PURSUIT_ALONE(ChapterTwo.PURSUIT_ALONE),
        PURSUIT_FAILED(ChapterTwo.PURSUIT_FAILED),
        PURSUIT_DEADLINE(ChapterTwo.PURSUIT_DEADLINE),
        PURSUIT_MANBOK(ChapterTwo.PURSUIT_MANBOK),
        BANK_RAISE(ChapterTwo.BANK_RAISE),
        BANK_COVER(ChapterTwo.BANK_COVER),
        BANK_REPLY(ChapterTwo.BANK_REPLY),
        BANK_BOAT(ChapterTwo.BANK_BOAT),
        BANK_ORDER(ChapterTwo.BANK_ORDER),
        BANK_AGAIN(ChapterTwo.BANK_AGAIN),
        BANK_BLAME(ChapterTwo.BANK_BLAME),
        BANK_RECALL(ChapterTwo.BANK_RECALL),
        BANK_TREE(ChapterTwo.BANK_TREE),
        BANK_FOREST(ChapterTwo.BANK_FOREST),
        BANK_SAVED(ChapterTwo.BANK_SAVED),
        BANK_ADRIFT(ChapterTwo.BANK_ADRIFT),
        BANK_WHEEL(ChapterTwo.BANK_WHEEL),
        MAT_WHISPER(ChapterTwo.MAT_WHISPER),
        MAT_PAUSE(ChapterTwo.MAT_PAUSE),
        MAT_HELP(ChapterTwo.MAT_HELP),
        MAT_HAND(ChapterTwo.MAT_HAND),
        MAT_LIFT(ChapterTwo.MAT_LIFT),
        MAT_BROTHER(ChapterTwo.MAT_BROTHER),
        MAT_HUSH(ChapterTwo.MAT_HUSH),
        MAT_BOUND(ChapterTwo.MAT_BOUND),
        MAT_WHY(ChapterTwo.MAT_WHY),
        MAT_TAKEN(ChapterTwo.MAT_TAKEN),
        MAT_FROM(ChapterTwo.MAT_FROM),
        MAT_HOME(ChapterTwo.MAT_HOME),
        MAT_SIBLING(ChapterTwo.MAT_SIBLING),
        MAT_GONE(ChapterTwo.MAT_GONE),
        MAT_LAND(ChapterTwo.MAT_LAND),
        MAT_ORDER(ChapterTwo.MAT_ORDER),
        MAT_FEET(ChapterTwo.MAT_FEET),
        MAT_FEAR(ChapterTwo.MAT_FEAR),
        MAT_UNSURE(ChapterTwo.MAT_UNSURE),
        RIVER_CHOICE(ChapterTwo.RIVER_CHOICE),
        RIVER_FREE(ChapterTwo.RIVER_FREE),
        RIVER_RUN(ChapterTwo.RIVER_RUN),
        RIVER_SAFE(ChapterTwo.RIVER_SAFE),
        RIVER_HIDE(ChapterTwo.RIVER_HIDE),
        RIVER_LISTEN(ChapterTwo.RIVER_LISTEN),
        RIVER_TRACK(ChapterTwo.RIVER_TRACK),
        RIVER_LATE(ChapterTwo.RIVER_LATE),
        RIVER_FOUND(ChapterTwo.RIVER_FOUND),
        RIVER_BLOCK(ChapterTwo.RIVER_BLOCK),
        CART_ALLEY(ChapterTwo.CART_ALLEY),
        CART_AFRAID(ChapterTwo.CART_AFRAID),
        CART_HURRY(ChapterTwo.CART_HURRY),
        CART_YELL(ChapterTwo.CART_YELL),
        CART_GRAB(ChapterTwo.CART_GRAB),
        CART_TEST(ChapterTwo.CART_TEST),
        CART_CLEAR(ChapterTwo.CART_CLEAR),
        CART_JAM(ChapterTwo.CART_JAM),
        SODAM_HIDE(ChapterTwo.SODAM_HIDE),
        SODAM_FAR(ChapterTwo.SODAM_FAR),
        SODAM_NEAR(ChapterTwo.SODAM_NEAR),
        SODAM_CALL(ChapterTwo.SODAM_CALL),
        SODAM_HURT(ChapterTwo.SODAM_HURT),
        SODAM_NO(ChapterTwo.SODAM_NO),
        SODAM_MARK(ChapterTwo.SODAM_MARK),
        SODAM_ASK(ChapterTwo.SODAM_ASK),
        SODAM_PAUSE(ChapterTwo.SODAM_PAUSE),
        SODAM_EASY(ChapterTwo.SODAM_EASY),
        SODAM_FALSE(ChapterTwo.SODAM_FALSE),
        SODAM_SURPRISE(ChapterTwo.SODAM_SURPRISE),
        SODAM_MEMORY(ChapterTwo.SODAM_MEMORY),
        SODAM_SAME(ChapterTwo.SODAM_SAME),
        SODAM_TEAR(ChapterTwo.SODAM_TEAR),
        SODAM_WHY(ChapterTwo.SODAM_WHY),
        SODAM_LIE(ChapterTwo.SODAM_LIE),
        SODAM_WHAT(ChapterTwo.SODAM_WHAT),
        SODAM_TOLD(ChapterTwo.SODAM_TOLD),
        SODAM_REAL(ChapterTwo.SODAM_REAL),
        SODAM_REPLY(ChapterTwo.SODAM_REPLY),
        SODAM_MORE(ChapterTwo.SODAM_MORE),
        SODAM_STORE(ChapterTwo.SODAM_STORE),
        SODAM_STORE_AGAIN(ChapterTwo.SODAM_STORE_AGAIN),
        SODAM_REASON(ChapterTwo.SODAM_REASON),
        SODAM_WHEN(ChapterTwo.SODAM_WHEN),
        SODAM_DAY(ChapterTwo.SODAM_DAY),
        SODAM_EARLY(ChapterTwo.SODAM_EARLY),
        SODAM_RECALL(ChapterTwo.SODAM_RECALL),
        SODAM_LATE(ChapterTwo.SODAM_LATE),
        SODAM_PLANNED(ChapterTwo.SODAM_PLANNED),
        SODAM_SIBLING(ChapterTwo.SODAM_SIBLING),
        SODAM_ALIAS(ChapterTwo.SODAM_ALIAS),
        SODAM_FIRST(ChapterTwo.SODAM_FIRST),
        SODAM_LAST(ChapterTwo.SODAM_LAST),
        SODAM_POINT(ChapterTwo.SODAM_POINT),
        SODAM_YES(ChapterTwo.SODAM_YES),
        SODAM_TO_TREE(ChapterTwo.SODAM_TO_TREE),
        SODAM_STEP(ChapterTwo.SODAM_STEP),
        SODAM_SEARCH(ChapterTwo.SODAM_SEARCH),
        SODAM_FORK(ChapterTwo.SODAM_FORK),
        SODAM_CHOICE(ChapterTwo.SODAM_CHOICE),
        SODAM_TO_FIRE(ChapterTwo.SODAM_TO_FIRE),
        SODAM_TRAIL(ChapterTwo.SODAM_TRAIL),
        SODAM_TO_ROAD(ChapterTwo.SODAM_TO_ROAD),
        SODAM_SEEN(ChapterTwo.SODAM_SEEN),
        SODAM_TOGETHER(ChapterTwo.SODAM_TOGETHER),
        SODAM_SEPARATED(ChapterTwo.SODAM_SEPARATED),
        LOG_LOOK(ChapterTwo.LOG_LOOK),
        LOG_SORRY(ChapterTwo.LOG_SORRY),
        LOG_BOOK(ChapterTwo.LOG_BOOK),
        LOG_NAME(ChapterTwo.LOG_NAME),
        LOG_QUIET(ChapterTwo.LOG_QUIET),
        LOG_COACH(ChapterTwo.LOG_COACH),
        LOG_ALIAS(ChapterTwo.LOG_ALIAS),
        LOG_JAEI(ChapterTwo.LOG_JAEI),
        LOG_FROM(ChapterTwo.LOG_FROM),
        LOG_STORE(ChapterTwo.LOG_STORE),
        LOG_WHY(ChapterTwo.LOG_WHY),
        LOG_FIRE(ChapterTwo.LOG_FIRE),
        LOG_DONE(ChapterTwo.LOG_DONE),
        LOG_INK(ChapterTwo.LOG_INK),
        LOG_QUESTION(ChapterTwo.LOG_QUESTION),
        LOG_ALL(ChapterTwo.LOG_ALL),
        LOG_RAIN(ChapterTwo.LOG_RAIN),
        LOG_GUARDS(ChapterTwo.LOG_GUARDS),
        LOG_TRUE(ChapterTwo.LOG_TRUE),
        LOG_FIELDS(ChapterTwo.LOG_FIELDS),
        LOG_REASON(ChapterTwo.LOG_REASON),
        LOG_MOTIVE(ChapterTwo.LOG_MOTIVE),
        LOG_WIND(ChapterTwo.LOG_WIND),
        LOG_LEAN(ChapterTwo.LOG_LEAN),
        LOG_OTHER(ChapterTwo.LOG_OTHER),
        LOG_TEST(ChapterTwo.LOG_TEST),
        LOG_MINE(ChapterTwo.LOG_MINE),
        LOG_NEVER(ChapterTwo.LOG_NEVER),
        LOG_CLOSED(ChapterTwo.LOG_CLOSED),
        LOG_MISS(ChapterTwo.LOG_MISS),
        LOG_FIRST(ChapterTwo.LOG_FIRST),
        LOG_THERE(ChapterTwo.LOG_THERE),
        LOG_BIG_TREE(ChapterTwo.LOG_BIG_TREE),
        LOG_CHANGED(ChapterTwo.LOG_CHANGED),
        LOG_ASK_WHY(ChapterTwo.LOG_ASK_WHY),
        LOG_NEW(ChapterTwo.LOG_NEW),
        LOG_START(ChapterTwo.LOG_START),
        LOG_TURN(ChapterTwo.LOG_TURN),
        LOG_FOLLOW(ChapterTwo.LOG_FOLLOW),
        REED_TIED(ChapterTwo.REED_TIED),
        REED_ADRIFT(ChapterTwo.REED_ADRIFT),
        REED_UNKNOWN(ChapterTwo.REED_UNKNOWN),
        REED_PATH(ChapterTwo.REED_PATH),
        REED_CHOICE(ChapterTwo.REED_CHOICE),
        REED_CHASE(ChapterTwo.REED_CHASE),
        REED_FOUND(ChapterTwo.REED_FOUND),
        REED_GONE(ChapterTwo.REED_GONE),
        REED_TIMEOUT(ChapterTwo.REED_TIMEOUT),
        PIER_TRAP(ChapterTwo.PIER_TRAP),
        PIER_WHO(ChapterTwo.PIER_WHO),
        PIER_REPLY(ChapterTwo.PIER_REPLY),
        PIER_RECOGNIZE(ChapterTwo.PIER_RECOGNIZE),
        PIER_NEAR(ChapterTwo.PIER_NEAR),
        PIER_SMITH(ChapterTwo.PIER_SMITH),
        PIER_FORGE(ChapterTwo.PIER_FORGE),
        PIER_APPRENTICE(ChapterTwo.PIER_APPRENTICE),
        PIER_PALM(ChapterTwo.PIER_PALM),
        PIER_ASK_HANDS(ChapterTwo.PIER_ASK_HANDS),
        PIER_YEARS(ChapterTwo.PIER_YEARS),
        PIER_CARE(ChapterTwo.PIER_CARE),
        PIER_SKILL(ChapterTwo.PIER_SKILL),
        PIER_SURPRISE(ChapterTwo.PIER_SURPRISE),
        PIER_GLANCE(ChapterTwo.PIER_GLANCE),
        PIER_INSTEAD(ChapterTwo.PIER_INSTEAD),
        PIER_ABLE(ChapterTwo.PIER_ABLE),
        PIER_TRY(ChapterTwo.PIER_TRY),
        PIER_OFFER(ChapterTwo.PIER_OFFER),
        PIER_BARGAIN(ChapterTwo.PIER_BARGAIN),
        PIER_DONT(ChapterTwo.PIER_DONT),
        PIER_GUST(ChapterTwo.PIER_GUST),
        PIER_GAP(ChapterTwo.PIER_GAP),
        PIER_RISK(ChapterTwo.PIER_RISK),
        PIER_CHOICE(ChapterTwo.PIER_CHOICE),
        PIER_ACCEPT(ChapterTwo.PIER_ACCEPT),
        PIER_CHEAT(ChapterTwo.PIER_CHEAT),
        PIER_BOARD(ChapterTwo.PIER_BOARD),
        PIER_READY(ChapterTwo.PIER_READY),
        PIER_TEST(ChapterTwo.PIER_TEST),
        PIER_FALL(ChapterTwo.PIER_FALL),
        PIER_LOOSE(ChapterTwo.PIER_LOOSE),
        PIER_FAIL(ChapterTwo.PIER_FAIL),
        PIER_LATE(ChapterTwo.PIER_LATE),
        PIER_BOUND(ChapterTwo.PIER_BOUND),
        LIST_ARRIVE(Whistle.LIST_ARRIVE),
        LIST_CALL(Whistle.LIST_CALL),
        LIST_WHERE(Whistle.LIST_WHERE),
        LIST_HELP(Whistle.LIST_HELP),
        LIST_HAT(Whistle.LIST_HAT),
        LIST_SHOUT(Whistle.LIST_SHOUT),
        LIST_SLIP(Whistle.LIST_SLIP),
        LIST_MISS(Whistle.LIST_MISS),
        LIST_SAFE(Whistle.LIST_SAFE),
        LIST_TOWEL(Whistle.LIST_TOWEL),
        LIST_BACK(Whistle.LIST_BACK),
        LIST_WORRY(Whistle.LIST_WORRY),
        LIST_NAME(Whistle.LIST_NAME),
        LIST_KNOW(Whistle.LIST_KNOW),
        LIST_ALSO(Whistle.LIST_ALSO),
        LIST_ME(Whistle.LIST_ME),
        LIST_ORDER(Whistle.LIST_ORDER),
        LIST_ONLY(Whistle.LIST_ONLY),
        LIST_WHAT(Whistle.LIST_WHAT),
        LIST_STILL(Whistle.LIST_STILL),
        LIST_WHY(Whistle.LIST_WHY),
        LIST_SHEET(Whistle.LIST_SHEET),
        LIST_COUNT(Whistle.LIST_COUNT),
        LIST_GONE(Whistle.LIST_GONE),
        LIST_THINK(Whistle.LIST_THINK),
        LIST_SIBLING(Whistle.LIST_SIBLING),
        LIST_ONE(Whistle.LIST_ONE),
        LIST_PICK(Whistle.LIST_PICK),
        FERRY_STEPS(Whistle.FERRY_STEPS),
        TAIL_WATCH(Whistle.TAIL_WATCH),
        TAIL_SAFE(Whistle.TAIL_SAFE),
        TRAIL_CALL(Whistle.TRAIL_CALL),
        TRAIL_SPLIT(Whistle.TRAIL_SPLIT),
        TRAIL_SOLE(Whistle.TRAIL_SOLE),
        TRAIL_TEST(Whistle.TRAIL_TEST),
        TRAIL_UNDER(Whistle.TRAIL_UNDER),
        TRAIL_CRY(Whistle.TRAIL_CRY),
        TRAIL_SORRY(Whistle.TRAIL_SORRY),
        TRAIL_LOST(Whistle.TRAIL_LOST),
        TRAIL_SCREAM(Whistle.TRAIL_SCREAM),
        TRAIL_PICK(Whistle.TRAIL_PICK),
        FERRY_MEET(Whistle.FERRY_MEET),
        FERRY_FRIEND(Whistle.FERRY_FRIEND),
        FERRY_REUNION(Whistle.FERRY_REUNION),
        FERRY_ASK(Whistle.FERRY_ASK),
        FERRY_FIRST(Whistle.FERRY_FIRST),
        FERRY_RIVER(Whistle.FERRY_RIVER),
        FERRY_CURRENT(Whistle.FERRY_CURRENT),
        FERRY_CHILD(Whistle.FERRY_CHILD),
        FERRY_WRIST(Whistle.FERRY_WRIST),
        FERRY_TREE(Whistle.FERRY_TREE),
        FERRY_SHALLOW(Whistle.FERRY_SHALLOW),
        FERRY_RISE(Whistle.FERRY_RISE),
        FERRY_DRAW(Whistle.FERRY_DRAW),
        FERRY_REEDS(Whistle.FERRY_REEDS),
        FERRY_HIDDEN(Whistle.FERRY_HIDDEN),
        FERRY_HIDE(Whistle.FERRY_HIDE),
        FERRY_SECURE(Whistle.FERRY_SECURE),
        FERRY_ROW(Whistle.FERRY_ROW),
        FERRY_EMPTY(Whistle.FERRY_EMPTY),
        FERRY_ELSE(Whistle.FERRY_ELSE),
        FERRY_FISH(Whistle.FERRY_FISH),
        FERRY_SEEN(Whistle.FERRY_SEEN),
        FERRY_WATCH(Whistle.FERRY_WATCH),
        FERRY_PICK(Whistle.FERRY_PICK),
        WHISTLE_ANSWER(Whistle.WHISTLE_ANSWER),
        WHISTLE_SIGNAL(Whistle.WHISTLE_SIGNAL),
        WHISTLE_ROCK(Whistle.WHISTLE_ROCK),
        OAR_CAST(Whistle.OAR_CAST),
        OAR_START(Whistle.OAR_START),
        OAR_GUIDE(Whistle.OAR_GUIDE),
        OAR_TEST(Whistle.OAR_TEST),
        OAR_SAFE(Whistle.OAR_SAFE),
        OAR_CRASH(Whistle.OAR_CRASH),
        OAR_SOUND(Whistle.OAR_SOUND),
        OAR_DUCK(Whistle.OAR_DUCK),
        WHISTLE_OPEN(Whistle.WHISTLE_OPEN),
        WHISTLE_WIND(Whistle.WHISTLE_WIND),
        WHISTLE_COUNT(Whistle.WHISTLE_COUNT),
        WHISTLE_ONE(Whistle.WHISTLE_ONE),
        WHISTLE_SMITH(Whistle.WHISTLE_SMITH),
        WHISTLE_GUARD(Whistle.WHISTLE_GUARD),
        WHISTLE_EXCUSE(Whistle.WHISTLE_EXCUSE),
        WHISTLE_MORE(Whistle.WHISTLE_MORE),
        WHISTLE_MANBOK(Whistle.WHISTLE_MANBOK),
        WHISTLE_BOY(Whistle.WHISTLE_BOY),
        WHISTLE_EAST(Whistle.WHISTLE_EAST),
        WHISTLE_NAME(Whistle.WHISTLE_NAME),
        WHISTLE_MINU(Whistle.WHISTLE_MINU),
        WHISTLE_WHY(Whistle.WHISTLE_WHY),
        WHISTLE_MISS(Whistle.WHISTLE_MISS),
        WHISTLE_WATCH(Whistle.WHISTLE_WATCH),
        WHISTLE_PICK(Whistle.WHISTLE_PICK),
        TIE_GLINT(Whistle.TIE_GLINT),
        TIE_FIND(Whistle.TIE_FIND),
        TIE_THINK(Whistle.TIE_THINK),
        TIE_PICK(Whistle.TIE_PICK),
        COPY_DEMAND(Whistle.COPY_DEMAND),
        COPY_AFTER(Whistle.COPY_AFTER),
        COPY_GIVE(Whistle.COPY_GIVE),
        COPY_SAME(Whistle.COPY_SAME),
        COPY_CAN(Whistle.COPY_CAN),
        COPY_SIZE(Whistle.COPY_SIZE),
        COPY_LOCK(Whistle.COPY_LOCK),
        COPY_STOP(Whistle.COPY_STOP),
        COPY_TURN(Whistle.COPY_TURN),
        COPY_TEST(Whistle.COPY_TEST),
        COPY_FULL(Whistle.COPY_FULL),
        COPY_PART(Whistle.COPY_PART),
        COPY_PRESS(Whistle.COPY_PRESS),
        COPY_PICK(Whistle.COPY_PICK),
        KNOT_SORRY(Whistle.KNOT_SORRY),
        KNOT_ASK(Whistle.KNOT_ASK),
        KNOT_FALSE(Whistle.KNOT_FALSE),
        KNOT_WHAT(Whistle.KNOT_WHAT),
        KNOT_REAL(Whistle.KNOT_REAL),
        KNOT_WHY(Whistle.KNOT_WHY),
        KNOT_REASON(Whistle.KNOT_REASON),
        KNOT_EDGE(Whistle.KNOT_EDGE),
        KNOT_IDEA(Whistle.KNOT_IDEA),
        KNOT_EYES(Whistle.KNOT_EYES),
        KNOT_WAIT(Whistle.KNOT_WAIT),
        KNOT_TEST(Whistle.KNOT_TEST),
        KNOT_FREE(Whistle.KNOT_FREE),
        KNOT_SIGN(Whistle.KNOT_SIGN),
        FREE_PICK(Whistle.FREE_PICK),
        KNOT_CAUGHT(Whistle.KNOT_CAUGHT),
        KNOT_AGAIN(Whistle.KNOT_AGAIN),
        BOUND_PICK(Whistle.BOUND_PICK),
        OTHER_SAFE(Whistle.OTHER_SAFE),
        OTHER_YES(Whistle.OTHER_YES),
        OTHER_GO(Whistle.OTHER_GO),
        OTHER_KEY(Whistle.OTHER_KEY),
        OTHER_WHY(Whistle.OTHER_WHY),
        OTHER_BEFORE(Whistle.OTHER_BEFORE),
        OTHER_BOY(Whistle.OTHER_BOY),
        OTHER_FORGE(Whistle.OTHER_FORGE),
        OTHER_WHERE(Whistle.OTHER_WHERE),
        OTHER_HAT(Whistle.OTHER_HAT),
        OTHER_THINK(Whistle.OTHER_THINK),
        OTHER_ASK(Whistle.OTHER_ASK),
        OTHER_NAME(Whistle.OTHER_NAME),
        OTHER_UP(Whistle.OTHER_UP),
        OTHER_PICK(Whistle.OTHER_PICK),
        LIST_PAPER(Whistle.LIST_PAPER),
        LIST_RESCUE(Whistle.LIST_RESCUE),
        LIST_LATE(Whistle.LIST_LATE),
        FERRY_CROSS(Whistle.FERRY_CROSS),
        FERRY_BORROW(Whistle.FERRY_BORROW),
        FERRY_REPORT(Whistle.FERRY_REPORT),
        FERRY_LATE(Whistle.FERRY_LATE),
        TRAIL_RUN(Whistle.TRAIL_RUN),
        TRAIL_HELP(Whistle.TRAIL_HELP),
        TRAIL_LATE(Whistle.TRAIL_LATE),
        WHISTLE_LISTEN(Whistle.WHISTLE_LISTEN),
        WHISTLE_FOLLOW(Whistle.WHISTLE_FOLLOW),
        WHISTLE_LATE(Whistle.WHISTLE_LATE),
        TIE_SEARCH(Whistle.TIE_SEARCH),
        TIE_RETURN(Whistle.TIE_RETURN),
        TIE_LATE(Whistle.TIE_LATE),
        COPY_YES(Whistle.COPY_YES),
        COPY_LIE(Whistle.COPY_LIE),
        COPY_LATE(Whistle.COPY_LATE),
        FREE_BOTH(Whistle.FREE_BOTH),
        FREE_STILL(Whistle.FREE_STILL),
        FREE_LATE(Whistle.FREE_LATE),
        BOUND_HELP(Whistle.BOUND_HELP),
        BOUND_DEAL(Whistle.BOUND_DEAL),
        BOUND_LATE(Whistle.BOUND_LATE),
        OTHER_MORE(Whistle.OTHER_MORE),
        OTHER_LEAVE(Whistle.OTHER_LEAVE),
        OTHER_LATE(Whistle.OTHER_LATE),
        SCRAP_DESK(Landing.SCRAP_DESK),
        SCRAP_HERE(Landing.SCRAP_HERE),
        SCRAP_WHEN(Landing.SCRAP_WHEN),
        SCRAP_TIME(Landing.SCRAP_TIME),
        SCRAP_WHO(Landing.SCRAP_WHO),
        SCRAP_ONE(Landing.SCRAP_ONE),
        SCRAP_WHICH(Landing.SCRAP_WHICH),
        SCRAP_PORTER(Landing.SCRAP_PORTER),
        SCRAP_HAT(Landing.SCRAP_HAT),
        SCRAP_KNOW(Landing.SCRAP_KNOW),
        SCRAP_THINK(Landing.SCRAP_THINK),
        SCRAP_TUG(Landing.SCRAP_TUG),
        SCRAP_SOIL(Landing.SCRAP_SOIL),
        SCRAP_TEST(Landing.SCRAP_TEST),
        SCRAP_FOUND(Landing.SCRAP_FOUND),
        SCRAP_HAND(Landing.SCRAP_HAND),
        SCRAP_CIRCLES(Landing.SCRAP_CIRCLES),
        SCRAP_MARK(Landing.SCRAP_MARK),
        SCRAP_NO(Landing.SCRAP_NO),
        SCRAP_JAEI(Landing.SCRAP_JAEI),
        SCRAP_ME(Landing.SCRAP_ME),
        SCRAP_MORE(Landing.SCRAP_MORE),
        SCRAP_RAIN(Landing.SCRAP_RAIN),
        SCRAP_OH(Landing.SCRAP_OH),
        SCRAP_LOST(Landing.SCRAP_LOST),
        SCRAP_DUNNO(Landing.SCRAP_DUNNO),
        SCRAP_BACK(Landing.SCRAP_BACK),
        SCRAP_CAUGHT(Landing.SCRAP_CAUGHT),
        SCRAP_WITNESS(Landing.SCRAP_WITNESS),
        SCRAP_WHERE(Landing.SCRAP_WHERE),
        SCRAP_SHOP(Landing.SCRAP_SHOP),
        SCRAP_FORGE(Landing.SCRAP_FORGE),
        SCRAP_RISK(Landing.SCRAP_RISK),
        SCRAP_STAY(Landing.SCRAP_STAY),
        SCRAP_PICK(Landing.SCRAP_PICK),
        THREAD_KNEEL(Landing.THREAD_KNEEL),
        THREAD_AGE(Landing.THREAD_AGE),
        THREAD_SEVEN(Landing.THREAD_SEVEN),
        THREAD_CLOTH(Landing.THREAD_CLOTH),
        THREAD_YELLOW(Landing.THREAD_YELLOW),
        THREAD_ELSE(Landing.THREAD_ELSE),
        THREAD_WRIST(Landing.THREAD_WRIST),
        THREAD_BAND(Landing.THREAD_BAND),
        THREAD_ASK(Landing.THREAD_ASK),
        THREAD_TIGHT(Landing.THREAD_TIGHT),
        THREAD_HURT(Landing.THREAD_HURT),
        THREAD_AGAIN(Landing.THREAD_AGAIN),
        THREAD_SOFT(Landing.THREAD_SOFT),
        THREAD_TREE(Landing.THREAD_TREE),
        THREAD_POINT(Landing.THREAD_POINT),
        THREAD_WAY(Landing.THREAD_WAY),
        THREAD_REALLY(Landing.THREAD_REALLY),
        THREAD_WATER(Landing.THREAD_WATER),
        THREAD_UP(Landing.THREAD_UP),
        THREAD_LATE(Landing.THREAD_LATE),
        THREAD_BLOCK(Landing.THREAD_BLOCK),
        BEACON_ROPE(Landing.BEACON_ROPE),
        BEACON_RENT(Landing.BEACON_RENT),
        BEACON_SPY(Landing.BEACON_SPY),
        BEACON_OUT(Landing.BEACON_OUT),
        BEACON_TREE(Landing.BEACON_TREE),
        BEACON_YES(Landing.BEACON_YES),
        BEACON_NONE(Landing.BEACON_NONE),
        BEACON_MOVED(Landing.BEACON_MOVED),
        BEACON_COVER(Landing.BEACON_COVER),
        BEACON_HINT(Landing.BEACON_HINT),
        BEACON_TEST(Landing.BEACON_TEST),
        BEACON_HIT(Landing.BEACON_HIT),
        BEACON_RIGHT(Landing.BEACON_RIGHT),
        BEACON_CHILD(Landing.BEACON_CHILD),
        BEACON_STOP(Landing.BEACON_STOP),
        BEACON_EMPTY(Landing.BEACON_EMPTY),
        BEACON_PICK(Landing.BEACON_PICK),
        BEACON_DRIFT(Landing.BEACON_DRIFT),
        BEACON_SEEN(Landing.BEACON_SEEN),
        BEACON_EXPOSED(Landing.BEACON_EXPOSED),
        BEACON_DETOUR(Landing.BEACON_DETOUR),
        BEACON_HILL(Landing.BEACON_HILL),
        REPORT_RUN(Landing.REPORT_RUN),
        REPORT_TIE(Landing.REPORT_TIE),
        REPORT_SHIFT(Landing.REPORT_SHIFT),
        REPORT_MISSING(Landing.REPORT_MISSING),
        REPORT_MAT(Landing.REPORT_MAT),
        REPORT_LOST(Landing.REPORT_LOST),
        REPORT_BY(Landing.REPORT_BY),
        REPORT_PORTER(Landing.REPORT_PORTER),
        REPORT_QUESTION18(Landing.REPORT_QUESTION18),
        REPORT_GREEN(Landing.REPORT_GREEN),
        REPORT_MATCH(Landing.REPORT_MATCH),
        REPORT_ENTER(Landing.REPORT_ENTER),
        REPORT_INSIDE(Landing.REPORT_INSIDE),
        REPORT_GO(Landing.REPORT_GO),
        CHASE_NEAR(Landing.CHASE_NEAR),
        CHASE_SHOUT(Landing.CHASE_SHOUT),
        CHASE_HELP(Landing.CHASE_HELP),
        CHASE_REJOIN(Landing.CHASE_REJOIN),
        CHASE_GONE(Landing.CHASE_GONE),
        CHASE_SIGNAL(Landing.CHASE_SIGNAL),
        DIVE_HAND(Landing.DIVE_HAND),
        DIVE_ALL(Landing.DIVE_ALL),
        DIVE_NAMES(Landing.DIVE_NAMES),
        DIVE_CIRCLE(Landing.DIVE_CIRCLE),
        DIVE_USED(Landing.DIVE_USED),
        DIVE_WHY(Landing.DIVE_WHY),
        DIVE_ONCE(Landing.DIVE_ONCE),
        DIVE_OK(Landing.DIVE_OK),
        DIVE_NEAR(Landing.DIVE_NEAR),
        DIVE_HARD(Landing.DIVE_HARD),
        DIVE_FIRST(Landing.DIVE_FIRST),
        DIVE_FAIL(Landing.DIVE_FAIL),
        DIVE_SORRY(Landing.DIVE_SORRY),
        DIVE_TIME(Landing.DIVE_TIME),
        DIVE_BORROW(Landing.DIVE_BORROW),
        DIVE_MINU(Landing.DIVE_MINU),
        DIVE_REASON(Landing.DIVE_REASON),
        DIVE_REAL(Landing.DIVE_REAL),
        DIVE_BAD(Landing.DIVE_BAD),
        DIVE_ORDER(Landing.DIVE_ORDER),
        DIVE_FEAR(Landing.DIVE_FEAR),
        DIVE_BANK(Landing.DIVE_BANK),
        DIVE_BOAT(Landing.DIVE_BOAT),
        DIVE_ALERT(Landing.DIVE_ALERT),
        DIVE_GUIDE(Landing.DIVE_GUIDE),
        DIVE_TEST(Landing.DIVE_TEST),
        DIVE_WIND(Landing.DIVE_WIND),
        DIVE_LEAVE(Landing.DIVE_LEAVE),
        DIVE_HUT(Landing.DIVE_HUT),
        DIVE_SIBLING(Landing.DIVE_SIBLING),
        DIVE_PICK(Landing.DIVE_PICK),
        DIVE_FAR(Landing.DIVE_FAR),
        DIVE_GASP(Landing.DIVE_GASP),
        DIVE_SPOT(Landing.DIVE_SPOT),
        DIVE_CHASE(Landing.DIVE_CHASE),
        SHED_DOOR(Landing.SHED_DOOR),
        SHED_ASK(Landing.SHED_ASK),
        SHED_REPLY(Landing.SHED_REPLY),
        SHED_SMALL(Landing.SHED_SMALL),
        SHED_ONCE(Landing.SHED_ONCE),
        SHED_SPLIT(Landing.SHED_SPLIT),
        SHED_WATCH(Landing.SHED_WATCH),
        SHED_EXTRA(Landing.SHED_EXTRA),
        SHED_REACH(Landing.SHED_REACH),
        SHED_HEAR(Landing.SHED_HEAR),
        SHED_WHO(Landing.SHED_WHO),
        SHED_RETURN(Landing.SHED_RETURN),
        SHED_BROTHER(Landing.SHED_BROTHER),
        SHED_HURT(Landing.SHED_HURT),
        SHED_ALONE(Landing.SHED_ALONE),
        SHED_KNOW(Landing.SHED_KNOW),
        SHED_PAUSE(Landing.SHED_PAUSE),
        SHED_ABANDON(Landing.SHED_ABANDON),
        SHED_SORRY(Landing.SHED_SORRY),
        SHED_AGAIN(Landing.SHED_AGAIN),
        SHED_ASK_NAME(Landing.SHED_ASK_NAME),
        SHED_NAME(Landing.SHED_NAME),
        SHED_NAIL(Landing.SHED_NAIL),
        SHED_PICK(Landing.SHED_PICK),
        SHED_DARK(Landing.SHED_DARK),
        SHED_LOST(Landing.SHED_LOST),
        SKIFF_DEEP(Landing.SKIFF_DEEP),
        SKIFF_DRAG(Landing.SKIFF_DRAG),
        SKIFF_STRAW(Landing.SKIFF_STRAW),
        SKIFF_CHILD(Landing.SKIFF_CHILD),
        SKIFF_ASK(Landing.SKIFF_ASK),
        SKIFF_ANSWER(Landing.SKIFF_ANSWER),
        SKIFF_PICK(Landing.SKIFF_PICK),
        SKIFF_FLOOD(Landing.SKIFF_FLOOD),
        WORK_ARRIVE(Landing.WORK_ARRIVE),
        WORK_STOP(Landing.WORK_STOP),
        WORK_WHY(Landing.WORK_WHY),
        WORK_STAY(Landing.WORK_STAY),
        WORK_LATER(Landing.WORK_LATER),
        WORK_REFUSE(Landing.WORK_REFUSE),
        WORK_WHAT(Landing.WORK_WHAT),
        WORK_TRUST(Landing.WORK_TRUST),
        WORK_SMILE(Landing.WORK_SMILE),
        WORK_TAKE(Landing.WORK_TAKE),
        WORK_IN(Landing.WORK_IN),
        WORK_HERE(Landing.WORK_HERE),
        WORK_READY(Landing.WORK_READY),
        WORK_PILE(Landing.WORK_PILE),
        WORK_BAD(Landing.WORK_BAD),
        WORK_BOY(Landing.WORK_BOY),
        WORK_WHO(Landing.WORK_WHO),
        WORK_WITH(Landing.WORK_WITH),
        WORK_WHERE(Landing.WORK_WHERE),
        WORK_AWAY(Landing.WORK_AWAY),
        WORK_NAME(Landing.WORK_NAME),
        WORK_SEOJIN(Landing.WORK_SEOJIN),
        WORK_ECHO(Landing.WORK_ECHO),
        WORK_MEM(Landing.WORK_MEM),
        WORK_GLANCE(Landing.WORK_GLANCE),
        WORK_GUIDE(Landing.WORK_GUIDE),
        WORK_TEST(Landing.WORK_TEST),
        WORK_LIFT(Landing.WORK_LIFT),
        WORK_GIVE(Landing.WORK_GIVE),
        WORK_PICK(Landing.WORK_PICK),
        WORK_SLIP(Landing.WORK_SLIP),
        WORK_PROBLEM(Landing.WORK_PROBLEM),
        WORK_RETRY(Landing.WORK_RETRY),
        WORK_ANGRY(Landing.WORK_ANGRY),
        RUSE_ALONE(Landing.RUSE_ALONE),
        RUSE_BEFORE(Landing.RUSE_BEFORE),
        RUSE_FIRST(Landing.RUSE_FIRST),
        RUSE_LAND(Landing.RUSE_LAND),
        RUSE_CONTACT(Landing.RUSE_CONTACT),
        RUSE_SENT(Landing.RUSE_SENT),
        RUSE_WAIT(Landing.RUSE_WAIT),
        RUSE_THINK(Landing.RUSE_THINK),
        RUSE_INTERRUPTED(Landing.RUSE_INTERRUPTED),
        RUSE_NEWS(Landing.RUSE_NEWS),
        RUSE_BAD(Landing.RUSE_BAD),
        RUSE_WHAT(Landing.RUSE_WHAT),
        RUSE_GUARD(Landing.RUSE_GUARD),
        RUSE_LATE(Landing.RUSE_LATE),
        LOOP_NEAR(Landing.LOOP_NEAR),
        LOOP_SOON(Landing.LOOP_SOON),
        LOOP_WARN(Landing.LOOP_WARN),
        LOOP_GUIDE(Landing.LOOP_GUIDE),
        LOOP_TEST(Landing.LOOP_TEST),
        LOOP_DONE(Landing.LOOP_DONE),
        LOOP_QUIET(Landing.LOOP_QUIET),
        LOOP_NOD(Landing.LOOP_NOD),
        LOOP_LAND(Landing.LOOP_LAND),
        LOOP_GRAB(Landing.LOOP_GRAB),
        LOOP_SPLIT(Landing.LOOP_SPLIT),
        LOOP_STILL(Landing.LOOP_STILL),
        LOOP_WAIT(Landing.LOOP_WAIT),
        LOOP_BLOCK(Landing.LOOP_BLOCK),
        LOOP_TIP(Landing.LOOP_TIP),
        LOOP_LOCATION(Landing.LOOP_LOCATION),
        LOOP_DEAL(Landing.LOOP_DEAL),
        LOOP_TAKEN(Landing.LOOP_TAKEN),
        LOOP_LOST(Landing.LOOP_LOST),
        LANE_HIDE(Landing.LANE_HIDE),
        LANE_MINU(Landing.LANE_MINU),
        LANE_YES(Landing.LANE_YES),
        LANE_WHY(Landing.LANE_WHY),
        LANE_NAME(Landing.LANE_NAME),
        LANE_ALIAS(Landing.LANE_ALIAS),
        LANE_SAME(Landing.LANE_SAME),
        LANE_NAMES(Landing.LANE_NAMES),
        LANE_REAL(Landing.LANE_REAL),
        LANE_SEOJIN(Landing.LANE_SEOJIN),
        LANE_REPEAT(Landing.LANE_REPEAT),
        LANE_FAST(Landing.LANE_FAST),
        LANE_LIGHT(Landing.LANE_LIGHT),
        LANE_LOOK(Landing.LANE_LOOK),
        LANE_WALK(Landing.LANE_WALK),
        LANE_GUARD(Landing.LANE_GUARD),
        LANE_SEEN(Landing.LANE_SEEN),
        LANE_WHERE(Landing.LANE_WHERE),
        LANE_DAY(Landing.LANE_DAY),
        LANE_OTHER(Landing.LANE_OTHER),
        LANE_SURE(Landing.LANE_SURE),
        LANE_NOD(Landing.LANE_NOD),
        LANE_THINK(Landing.LANE_THINK),
        LANE_PICK(Landing.LANE_PICK),
        SCRAP_RUN(Landing.SCRAP_RUN),
        SCRAP_RESCUE(Landing.SCRAP_RESCUE),
        SCRAP_LATE(Landing.SCRAP_LATE),
        BEACON_TREEWAY(Landing.BEACON_TREEWAY),
        BEACON_REEDS(Landing.BEACON_REEDS),
        BEACON_LATE(Landing.BEACON_LATE),
        DIVE_TREE(Landing.DIVE_TREE),
        DIVE_TAKE(Landing.DIVE_TAKE),
        DIVE_LATE(Landing.DIVE_LATE),
        SHED_RESCUE(Landing.SHED_RESCUE),
        SHED_WAIT(Landing.SHED_WAIT),
        SHED_LATE(Landing.SHED_LATE),
        SKIFF_ROW(Landing.SKIFF_ROW),
        SKIFF_HIDE(Landing.SKIFF_HIDE),
        SKIFF_LATE(Landing.SKIFF_LATE),
        WORK_HAND(Landing.WORK_HAND),
        WORK_RUIN(Landing.WORK_RUIN),
        WORK_LATE(Landing.WORK_LATE),
        LANE_FOLLOW(Landing.LANE_FOLLOW),
        LANE_REPORT(Landing.LANE_REPORT),
        LANE_LATE(Landing.LANE_LATE),

        // 3장 A · 26. 닫히는 문 (append to preserve existing enum ranges and saves)
        ROAD_HALT(ChapterThreeA.ROAD_HALT),
        ROAD_HIDE(ChapterThreeA.ROAD_HIDE),
        ROAD_WORRY(ChapterThreeA.ROAD_WORRY),
        ROAD_CAPTAIN(ChapterThreeA.ROAD_CAPTAIN),
        ROAD_OPEN_GATE(ChapterThreeA.ROAD_OPEN_GATE),
        ROAD_ORDER(ChapterThreeA.ROAD_ORDER),
        ROAD_LOCK(ChapterThreeA.ROAD_LOCK),
        ROAD_MOVING(ChapterThreeA.ROAD_MOVING),
        ROAD_BRANCH(ChapterThreeA.ROAD_BRANCH),
        ROAD_KEY_CHECK(ChapterThreeA.ROAD_KEY_CHECK),
        ROAD_PICK(ChapterThreeA.ROAD_PICK),
        ROAD_FOLLOW(ChapterThreeA.ROAD_FOLLOW),
        ROAD_CLOSED(ChapterThreeA.ROAD_CLOSED),
        ROAD_TURN_RIGHT(ChapterThreeA.ROAD_TURN_RIGHT),
        ROAD_FOLLOW_END(ChapterThreeA.ROAD_FOLLOW_END),
        ROAD_SIDE(ChapterThreeA.ROAD_SIDE),
        ROAD_SIDE_LOCK(ChapterThreeA.ROAD_SIDE_LOCK),
        ROAD_SIDE_PASS(ChapterThreeA.ROAD_SIDE_PASS),
        ROAD_VENT(ChapterThreeA.ROAD_VENT),
        ROAD_HEARD(ChapterThreeA.ROAD_HEARD),
        ROAD_LISTEN_END(ChapterThreeA.ROAD_LISTEN_END),
        ROAD_MISSED(ChapterThreeA.ROAD_MISSED),
        ROAD_MISSED_HIDE(ChapterThreeA.ROAD_MISSED_HIDE),
        ROAD_MISSED_END(ChapterThreeA.ROAD_MISSED_END),

        // 3장 A · 27. 닫힌 방의 목소리
        HOLD_RAMP(ChapterThreeHold.HOLD_RAMP),
        HOLD_RAMP_DOWN(ChapterThreeHold.HOLD_RAMP_DOWN),
        HOLD_LISTEN(ChapterThreeHold.HOLD_LISTEN),
        HOLD_LISTEN_STEPS(ChapterThreeHold.HOLD_LISTEN_STEPS),
        HOLD_MISSED(ChapterThreeHold.HOLD_MISSED),
        HOLD_MISSED_STEPS(ChapterThreeHold.HOLD_MISSED_STEPS),
        HOLD_STAIRS_DOWN(ChapterThreeHold.HOLD_STAIRS_DOWN),
        HOLD_HALL(ChapterThreeHold.HOLD_HALL),
        HOLD_TRACK(ChapterThreeHold.HOLD_TRACK),
        HOLD_CALL(ChapterThreeHold.HOLD_CALL),
        HOLD_STOP(ChapterThreeHold.HOLD_STOP),
        HOLD_PLEA(ChapterThreeHold.HOLD_PLEA),
        HOLD_WHO(ChapterThreeHold.HOLD_WHO),
        HOLD_BAR(ChapterThreeHold.HOLD_BAR),
        HOLD_STEPS(ChapterThreeHold.HOLD_STEPS),
        HOLD_PICK(ChapterThreeHold.HOLD_PICK),
        HOLD_RELEASE(ChapterThreeHold.HOLD_RELEASE),
        HOLD_QUIET(ChapterThreeHold.HOLD_QUIET),
        HOLD_HIDE_PAIR(ChapterThreeHold.HOLD_HIDE_PAIR),
        HOLD_ALARM(ChapterThreeHold.HOLD_ALARM),
        HOLD_RELEASE_END(ChapterThreeHold.HOLD_RELEASE_END),
        HOLD_WATCH(ChapterThreeHold.HOLD_WATCH),
        HOLD_ORDER(ChapterThreeHold.HOLD_ORDER),
        HOLD_TRANSFER(ChapterThreeHold.HOLD_TRANSFER),
        HOLD_WATCH_END(ChapterThreeHold.HOLD_WATCH_END),
        HOLD_LATE(ChapterThreeHold.HOLD_LATE),
        HOLD_SUSPECT(ChapterThreeHold.HOLD_SUSPECT),
        HOLD_TIMEOUT_END(ChapterThreeHold.HOLD_TIMEOUT_END),

        // 3장 A · 28. 감춰 둔 짐
        CARGO_RELEASE_MOVE(ChapterThreeCargo.CARGO_RELEASE_MOVE),
        CARGO_REFUGE(ChapterThreeCargo.CARGO_REFUGE),
        CARGO_NAME(ChapterThreeCargo.CARGO_NAME),
        CARGO_INTRO(ChapterThreeCargo.CARGO_INTRO),
        CARGO_BLIND(ChapterThreeCargo.CARGO_BLIND),
        CARGO_HELP(ChapterThreeCargo.CARGO_HELP),
        CARGO_WAIT_PLAN(ChapterThreeCargo.CARGO_WAIT_PLAN),
        CARGO_WAIT(ChapterThreeCargo.CARGO_WAIT),
        CARGO_RELEASE_READY(ChapterThreeCargo.CARGO_RELEASE_READY),
        CARGO_WATCH_MOVE(ChapterThreeCargo.CARGO_WATCH_MOVE),
        CARGO_WATCH_ROOM(ChapterThreeCargo.CARGO_WATCH_ROOM),
        CARGO_WATCH_THINK(ChapterThreeCargo.CARGO_WATCH_THINK),
        CARGO_WATCH_READY(ChapterThreeCargo.CARGO_WATCH_READY),
        CARGO_LATE_CALL(ChapterThreeCargo.CARGO_LATE_CALL),
        CARGO_LATE_CLEAR(ChapterThreeCargo.CARGO_LATE_CLEAR),
        CARGO_LATE_THINK(ChapterThreeCargo.CARGO_LATE_THINK),
        CARGO_LATE_READY(ChapterThreeCargo.CARGO_LATE_READY),
        CARGO_ARRIVE(ChapterThreeCargo.CARGO_ARRIVE),
        CARGO_LID(ChapterThreeCargo.CARGO_LID),
        CARGO_DEPART(ChapterThreeCargo.CARGO_DEPART),
        CARGO_PICK(ChapterThreeCargo.CARGO_PICK),
        CARGO_TAIL(ChapterThreeCargo.CARGO_TAIL),
        CARGO_DEST(ChapterThreeCargo.CARGO_DEST),
        CARGO_ASK(ChapterThreeCargo.CARGO_ASK),
        CARGO_ORDER(ChapterThreeCargo.CARGO_ORDER),
        CARGO_FOLLOW_END(ChapterThreeCargo.CARGO_FOLLOW_END),
        CARGO_APPROACH(ChapterThreeCargo.CARGO_APPROACH),
        CARGO_OPEN(ChapterThreeCargo.CARGO_OPEN),
        CARGO_UNIFORM(ChapterThreeCargo.CARGO_UNIFORM),
        CARGO_KEEP(ChapterThreeCargo.CARGO_KEEP),
        CARGO_INSPECT_END(ChapterThreeCargo.CARGO_INSPECT_END),
        CARGO_DELAY(ChapterThreeCargo.CARGO_DELAY),
        CARGO_OTHER(ChapterThreeCargo.CARGO_OTHER),
        CARGO_TIMEOUT_END(ChapterThreeCargo.CARGO_TIMEOUT_END),

        // 3장 A · 29. 다시 만난 스승
        ANVIL_FROM_FOLLOW(ChapterThreeAnvil.ANVIL_FROM_FOLLOW),
        ANVIL_FROM_INSPECT(ChapterThreeAnvil.ANVIL_FROM_INSPECT),
        ANVIL_FROM_TIMEOUT(ChapterThreeAnvil.ANVIL_FROM_TIMEOUT),
        ANVIL_BAY(ChapterThreeAnvil.ANVIL_BAY),
        ANVIL_REJOIN(ChapterThreeAnvil.ANVIL_REJOIN),
        ANVIL_ASK(ChapterThreeAnvil.ANVIL_ASK),
        ANVIL_TELL_FOLLOW(ChapterThreeAnvil.ANVIL_TELL_FOLLOW),
        ANVIL_TELL_INSPECT(ChapterThreeAnvil.ANVIL_TELL_INSPECT),
        ANVIL_TELL_LATE(ChapterThreeAnvil.ANVIL_TELL_LATE),
        ANVIL_TOGETHER(ChapterThreeAnvil.ANVIL_TOGETHER),
        ANVIL_AGREE(ChapterThreeAnvil.ANVIL_AGREE),
        ANVIL_HAMMER(ChapterThreeAnvil.ANVIL_HAMMER),
        ANVIL_HINT_FOLLOW(ChapterThreeAnvil.ANVIL_HINT_FOLLOW),
        ANVIL_HINT_OTHER(ChapterThreeAnvil.ANVIL_HINT_OTHER),
        ANVIL_APPROACH(ChapterThreeAnvil.ANVIL_APPROACH),
        ANVIL_PEER(ChapterThreeAnvil.ANVIL_PEER),
        ANVIL_RECOGNIZE(ChapterThreeAnvil.ANVIL_RECOGNIZE),
        ANVIL_HANDS(ChapterThreeAnvil.ANVIL_HANDS),
        ANVIL_GUARD(ChapterThreeAnvil.ANVIL_GUARD),
        ANVIL_ALONE(ChapterThreeAnvil.ANVIL_ALONE),
        ANVIL_PICK(ChapterThreeAnvil.ANVIL_PICK),
        ANVIL_SIGNAL(ChapterThreeAnvil.ANVIL_SIGNAL),
        ANVIL_GREETING(ChapterThreeAnvil.ANVIL_GREETING),
        ANVIL_MANBOK(ChapterThreeAnvil.ANVIL_MANBOK),
        ANVIL_RESCUE(ChapterThreeAnvil.ANVIL_RESCUE),
        ANVIL_WARN(ChapterThreeAnvil.ANVIL_WARN),
        ANVIL_DELAY(ChapterThreeAnvil.ANVIL_DELAY),
        ANVIL_PROMISE(ChapterThreeAnvil.ANVIL_PROMISE),
        ANVIL_RETURN(ChapterThreeAnvil.ANVIL_RETURN),
        ANVIL_TALK_END(ChapterThreeAnvil.ANVIL_TALK_END),
        ANVIL_LISTEN(ChapterThreeAnvil.ANVIL_LISTEN),
        ANVIL_DEADLINE(ChapterThreeAnvil.ANVIL_DEADLINE),
        ANVIL_PEOPLE(ChapterThreeAnvil.ANVIL_PEOPLE),
        ANVIL_REPLY(ChapterThreeAnvil.ANVIL_REPLY),
        ANVIL_LISTEN_END(ChapterThreeAnvil.ANVIL_LISTEN_END),
        ANVIL_LATE(ChapterThreeAnvil.ANVIL_LATE),
        ANVIL_TIMEOUT_END(ChapterThreeAnvil.ANVIL_TIMEOUT_END),

        // 3장 A · 30. 열려 있는 출구
        OUTLET_AFTER_TALK(ChapterThreeOutlet.OUTLET_AFTER_TALK),
        OUTLET_AFTER_LISTEN(ChapterThreeOutlet.OUTLET_AFTER_LISTEN),
        OUTLET_AFTER_TIMEOUT(ChapterThreeOutlet.OUTLET_AFTER_TIMEOUT),
        OUTLET_TELL_TALK(ChapterThreeOutlet.OUTLET_TELL_TALK),
        OUTLET_TELL_LISTEN(ChapterThreeOutlet.OUTLET_TELL_LISTEN),
        OUTLET_TELL_TIMEOUT(ChapterThreeOutlet.OUTLET_TELL_TIMEOUT),
        OUTLET_LEAVE(ChapterThreeOutlet.OUTLET_LEAVE),
        OUTLET_SEE(ChapterThreeOutlet.OUTLET_SEE),
        OUTLET_RECOGNIZE(ChapterThreeOutlet.OUTLET_RECOGNIZE),
        OUTLET_PARCELS(ChapterThreeOutlet.OUTLET_PARCELS),
        OUTLET_ORDER(ChapterThreeOutlet.OUTLET_ORDER),
        OUTLET_CLEAR(ChapterThreeOutlet.OUTLET_CLEAR),
        OUTLET_PICK(ChapterThreeOutlet.OUTLET_PICK),
        OUTLET_EXIT(ChapterThreeOutlet.OUTLET_EXIT),
        OUTLET_SHUT_SOUND(ChapterThreeOutlet.OUTLET_SHUT_SOUND),
        OUTLET_DOSIK_YARD(ChapterThreeOutlet.OUTLET_DOSIK_YARD),
        OUTLET_EXIT_END(ChapterThreeOutlet.OUTLET_EXIT_END),
        OUTLET_STAY_PLAN(ChapterThreeOutlet.OUTLET_STAY_PLAN),
        OUTLET_SEND(ChapterThreeOutlet.OUTLET_SEND),
        OUTLET_AGREE(ChapterThreeOutlet.OUTLET_AGREE),
        OUTLET_DOSIK_PASS(ChapterThreeOutlet.OUTLET_DOSIK_PASS),
        OUTLET_GATE_SHUT(ChapterThreeOutlet.OUTLET_GATE_SHUT),
        OUTLET_STAY_END(ChapterThreeOutlet.OUTLET_STAY_END),
        OUTLET_LATE(ChapterThreeOutlet.OUTLET_LATE),
        OUTLET_ALERT(ChapterThreeOutlet.OUTLET_ALERT),
        OUTLET_TIMEOUT_END(ChapterThreeOutlet.OUTLET_TIMEOUT_END),
        PASSAGE_YARD_FROM(ChapterThreePassage.PASSAGE_YARD_FROM),
        PASSAGE_YARD_SEE(ChapterThreePassage.PASSAGE_YARD_SEE),
        PASSAGE_YARD_PICK(ChapterThreePassage.PASSAGE_YARD_PICK),
        PASSAGE_YARD_TRACE(ChapterThreePassage.PASSAGE_YARD_TRACE),
        PASSAGE_YARD_ORDER(ChapterThreePassage.PASSAGE_YARD_ORDER),
        PASSAGE_YARD_TRACE_END(ChapterThreePassage.PASSAGE_YARD_TRACE_END),
        PASSAGE_YARD_ESCAPE(ChapterThreePassage.PASSAGE_YARD_ESCAPE),
        PASSAGE_YARD_ESCAPE_END(ChapterThreePassage.PASSAGE_YARD_ESCAPE_END),
        PASSAGE_YARD_LATE(ChapterThreePassage.PASSAGE_YARD_LATE),
        PASSAGE_YARD_LATE_END(ChapterThreePassage.PASSAGE_YARD_LATE_END),
        PASSAGE_IN_FROM_STAY(ChapterThreePassage.PASSAGE_IN_FROM_STAY),
        PASSAGE_IN_FROM_LATE(ChapterThreePassage.PASSAGE_IN_FROM_LATE),
        PASSAGE_IN_LATE_CALL(ChapterThreePassage.PASSAGE_IN_LATE_CALL),
        PASSAGE_IN_LATE_MOVE(ChapterThreePassage.PASSAGE_IN_LATE_MOVE),
        PASSAGE_IN_SEE(ChapterThreePassage.PASSAGE_IN_SEE),
        PASSAGE_IN_PICK(ChapterThreePassage.PASSAGE_IN_PICK),
        PASSAGE_IN_TRACE(ChapterThreePassage.PASSAGE_IN_TRACE),
        PASSAGE_IN_REPORT(ChapterThreePassage.PASSAGE_IN_REPORT),
        PASSAGE_IN_ORDER(ChapterThreePassage.PASSAGE_IN_ORDER),
        PASSAGE_IN_TRACE_END(ChapterThreePassage.PASSAGE_IN_TRACE_END),
        PASSAGE_IN_CELL(ChapterThreePassage.PASSAGE_IN_CELL),
        PASSAGE_IN_CELL_END(ChapterThreePassage.PASSAGE_IN_CELL_END),
        PASSAGE_IN_LATE(ChapterThreePassage.PASSAGE_IN_LATE),
        PASSAGE_IN_LATE_END(ChapterThreePassage.PASSAGE_IN_LATE_END),
        TRUST_OUT_FROM_TRACE(ChapterThreeTrust.TRUST_OUT_FROM_TRACE),
        TRUST_OUT_FROM_CHECK(ChapterThreeTrust.TRUST_OUT_FROM_CHECK),
        TRUST_OUT_FROM_LATE(ChapterThreeTrust.TRUST_OUT_FROM_LATE),
        TRUST_OUT_GATE(ChapterThreeTrust.TRUST_OUT_GATE),
        TRUST_OUT_SEE(ChapterThreeTrust.TRUST_OUT_SEE),
        TRUST_OUT_GREETING(ChapterThreeTrust.TRUST_OUT_GREETING),
        TRUST_OUT_PICK(ChapterThreeTrust.TRUST_OUT_PICK),
        TRUST_OUT_TELL(ChapterThreeTrust.TRUST_OUT_TELL),
        TRUST_OUT_MORE(ChapterThreeTrust.TRUST_OUT_MORE),
        TRUST_OUT_CLUE(ChapterThreeTrust.TRUST_OUT_CLUE),
        TRUST_OUT_DIRECTION(ChapterThreeTrust.TRUST_OUT_DIRECTION),
        TRUST_OUT_RISK_END(ChapterThreeTrust.TRUST_OUT_RISK_END),
        TRUST_OUT_ASK(ChapterThreeTrust.TRUST_OUT_ASK),
        TRUST_OUT_ASK_DIRECTION(ChapterThreeTrust.TRUST_OUT_ASK_DIRECTION),
        TRUST_OUT_CAUTION_END(ChapterThreeTrust.TRUST_OUT_CAUTION_END),
        TRUST_OUT_LATE(ChapterThreeTrust.TRUST_OUT_LATE),
        TRUST_OUT_LATE_END(ChapterThreeTrust.TRUST_OUT_LATE_END),
        TRUST_IN_FROM_TRACE(ChapterThreeTrust.TRUST_IN_FROM_TRACE),
        TRUST_IN_FROM_CHECK(ChapterThreeTrust.TRUST_IN_FROM_CHECK),
        TRUST_IN_FROM_LATE(ChapterThreeTrust.TRUST_IN_FROM_LATE),
        TRUST_IN_SEE(ChapterThreeTrust.TRUST_IN_SEE),
        TRUST_IN_ORDER(ChapterThreeTrust.TRUST_IN_ORDER),
        TRUST_IN_CLEAR(ChapterThreeTrust.TRUST_IN_CLEAR),
        TRUST_IN_PICK(ChapterThreeTrust.TRUST_IN_PICK),
        TRUST_IN_TAKE(ChapterThreeTrust.TRUST_IN_TAKE),
        TRUST_IN_POCKET(ChapterThreeTrust.TRUST_IN_POCKET),
        TRUST_IN_RISK_END(ChapterThreeTrust.TRUST_IN_RISK_END),
        TRUST_IN_WATCH(ChapterThreeTrust.TRUST_IN_WATCH),
        TRUST_IN_WATCH_MOVE(ChapterThreeTrust.TRUST_IN_WATCH_MOVE),
        TRUST_IN_CAUTION_END(ChapterThreeTrust.TRUST_IN_CAUTION_END),
        TRUST_IN_LATE(ChapterThreeTrust.TRUST_IN_LATE),
        TRUST_IN_LATE_END(ChapterThreeTrust.TRUST_IN_LATE_END),
        CROSS_OUT_FROM_RISK(ChapterThreeCross.CROSS_OUT_FROM_RISK),
        CROSS_OUT_FROM_CAUTION(ChapterThreeCross.CROSS_OUT_FROM_CAUTION),
        CROSS_OUT_FROM_LATE(ChapterThreeCross.CROSS_OUT_FROM_LATE),
        CROSS_OUT_SEE(ChapterThreeCross.CROSS_OUT_SEE),
        CROSS_OUT_PICK(ChapterThreeCross.CROSS_OUT_PICK),
        CROSS_OUT_TRACE(ChapterThreeCross.CROSS_OUT_TRACE),
        CROSS_OUT_ORDER(ChapterThreeCross.CROSS_OUT_ORDER),
        CROSS_OUT_TRACE_END(ChapterThreeCross.CROSS_OUT_TRACE_END),
        CROSS_OUT_HELP(ChapterThreeCross.CROSS_OUT_HELP),
        CROSS_OUT_HELP_END(ChapterThreeCross.CROSS_OUT_HELP_END),
        CROSS_OUT_LATE(ChapterThreeCross.CROSS_OUT_LATE),
        CROSS_OUT_LATE_END(ChapterThreeCross.CROSS_OUT_LATE_END),
        CROSS_IN_KEEPER(ChapterThreeCross.CROSS_IN_KEEPER),
        CROSS_IN_FROM_RISK(ChapterThreeCross.CROSS_IN_FROM_RISK),
        CROSS_IN_FROM_CAUTION(ChapterThreeCross.CROSS_IN_FROM_CAUTION),
        CROSS_IN_FROM_LATE(ChapterThreeCross.CROSS_IN_FROM_LATE),
        CROSS_IN_PORTER(ChapterThreeCross.CROSS_IN_PORTER),
        CROSS_IN_PICK(ChapterThreeCross.CROSS_IN_PICK),
        CROSS_IN_TRACE(ChapterThreeCross.CROSS_IN_TRACE),
        CROSS_IN_ORDER(ChapterThreeCross.CROSS_IN_ORDER),
        CROSS_IN_TRACE_END(ChapterThreeCross.CROSS_IN_TRACE_END),
        CROSS_IN_ROOM(ChapterThreeCross.CROSS_IN_ROOM),
        CROSS_IN_VOICE(ChapterThreeCross.CROSS_IN_VOICE),
        CROSS_IN_ROOM_END(ChapterThreeCross.CROSS_IN_ROOM_END),
        CROSS_IN_LATE(ChapterThreeCross.CROSS_IN_LATE),
        CROSS_IN_LATE_END(ChapterThreeCross.CROSS_IN_LATE_END),
        LEAD_CART_START(ChapterThreeLead.LEAD_CART_START),
        LEAD_CART_PICK(ChapterThreeLead.LEAD_CART_PICK),
        LEAD_CART_REAR(ChapterThreeLead.LEAD_CART_REAR),
        LEAD_CART_REAR_SEE(ChapterThreeLead.LEAD_CART_REAR_SEE),
        LEAD_CART_REAR_END(ChapterThreeLead.LEAD_CART_REAR_END),
        LEAD_CART_YARD(ChapterThreeLead.LEAD_CART_YARD),
        LEAD_CART_YARD_ORDER(ChapterThreeLead.LEAD_CART_YARD_ORDER),
        LEAD_CART_YARD_END(ChapterThreeLead.LEAD_CART_YARD_END),
        LEAD_CART_LATE(ChapterThreeLead.LEAD_CART_LATE),
        LEAD_CART_LATE_END(ChapterThreeLead.LEAD_CART_LATE_END),
        LEAD_GUARD_START(ChapterThreeLead.LEAD_GUARD_START),
        LEAD_GUARD_LATE_START(ChapterThreeLead.LEAD_GUARD_LATE_START),
        LEAD_GUARD_SEE(ChapterThreeLead.LEAD_GUARD_SEE),
        LEAD_GUARD_PICK(ChapterThreeLead.LEAD_GUARD_PICK),
        LEAD_GUARD_ASK(ChapterThreeLead.LEAD_GUARD_ASK),
        LEAD_GUARD_QUESTION(ChapterThreeLead.LEAD_GUARD_QUESTION),
        LEAD_GUARD_REPLY(ChapterThreeLead.LEAD_GUARD_REPLY),
        LEAD_GUARD_ASK_END(ChapterThreeLead.LEAD_GUARD_ASK_END),
        LEAD_GUARD_FOLLOW(ChapterThreeLead.LEAD_GUARD_FOLLOW),
        LEAD_GUARD_FOLLOW_END(ChapterThreeLead.LEAD_GUARD_FOLLOW_END),
        LEAD_GUARD_LATE(ChapterThreeLead.LEAD_GUARD_LATE),
        LEAD_GUARD_LATE_END(ChapterThreeLead.LEAD_GUARD_LATE_END),
        LEAD_STAIR_START(ChapterThreeLead.LEAD_STAIR_START),
        LEAD_STAIR_PICK(ChapterThreeLead.LEAD_STAIR_PICK),
        LEAD_STAIR_PEEK(ChapterThreeLead.LEAD_STAIR_PEEK),
        LEAD_STAIR_ORDER(ChapterThreeLead.LEAD_STAIR_ORDER),
        LEAD_STAIR_PEEK_END(ChapterThreeLead.LEAD_STAIR_PEEK_END),
        LEAD_STAIR_BACK(ChapterThreeLead.LEAD_STAIR_BACK),
        LEAD_STAIR_BACK_END(ChapterThreeLead.LEAD_STAIR_BACK_END),
        LEAD_STAIR_LATE(ChapterThreeLead.LEAD_STAIR_LATE),
        LEAD_STAIR_LATE_END(ChapterThreeLead.LEAD_STAIR_LATE_END),
        LEAD_CELL_START(ChapterThreeLead.LEAD_CELL_START),
        LEAD_CELL_LATE_START(ChapterThreeLead.LEAD_CELL_LATE_START),
        LEAD_CELL_KEY(ChapterThreeLead.LEAD_CELL_KEY),
        LEAD_CELL_PICK(ChapterThreeLead.LEAD_CELL_PICK),
        LEAD_CELL_PEEK(ChapterThreeLead.LEAD_CELL_PEEK),
        LEAD_CELL_VOICE(ChapterThreeLead.LEAD_CELL_VOICE),
        LEAD_CELL_PEEK_END(ChapterThreeLead.LEAD_CELL_PEEK_END),
        LEAD_CELL_FOLLOW(ChapterThreeLead.LEAD_CELL_FOLLOW),
        LEAD_CELL_FOLLOW_END(ChapterThreeLead.LEAD_CELL_FOLLOW_END),
        LEAD_CELL_LATE(ChapterThreeLead.LEAD_CELL_LATE),
        LEAD_CELL_LATE_END(ChapterThreeLead.LEAD_CELL_LATE_END),
        TURN_CART_REAR(ChapterThreeTurn.TURN_CART_REAR),
        TURN_CART_YARD(ChapterThreeTurn.TURN_CART_YARD),
        TURN_CART_LATE(ChapterThreeTurn.TURN_CART_LATE),
        TURN_CART_LOAD(ChapterThreeTurn.TURN_CART_LOAD),
        TURN_CART_PICK(ChapterThreeTurn.TURN_CART_PICK),
        TURN_CART_FOLLOW(ChapterThreeTurn.TURN_CART_FOLLOW),
        TURN_CART_FOLLOW_END(ChapterThreeTurn.TURN_CART_FOLLOW_END),
        TURN_CART_PEEK(ChapterThreeTurn.TURN_CART_PEEK),
        TURN_CART_PEEK_END(ChapterThreeTurn.TURN_CART_PEEK_END),
        TURN_CART_LATE_END(ChapterThreeTurn.TURN_CART_LATE_END),
        TURN_GUARD_ASK(ChapterThreeTurn.TURN_GUARD_ASK),
        TURN_GUARD_FOLLOW(ChapterThreeTurn.TURN_GUARD_FOLLOW),
        TURN_GUARD_LATE(ChapterThreeTurn.TURN_GUARD_LATE),
        TURN_GUARD_WAIT(ChapterThreeTurn.TURN_GUARD_WAIT),
        TURN_GUARD_PICK(ChapterThreeTurn.TURN_GUARD_PICK),
        TURN_GUARD_REPORT(ChapterThreeTurn.TURN_GUARD_REPORT),
        TURN_GUARD_REPLY(ChapterThreeTurn.TURN_GUARD_REPLY),
        TURN_GUARD_REPORT_END(ChapterThreeTurn.TURN_GUARD_REPORT_END),
        TURN_GUARD_PAPER(ChapterThreeTurn.TURN_GUARD_PAPER),
        TURN_GUARD_PAPER_END(ChapterThreeTurn.TURN_GUARD_PAPER_END),
        TURN_GUARD_LATE_END(ChapterThreeTurn.TURN_GUARD_LATE_END),
        TURN_STAIR_PEEK(ChapterThreeTurn.TURN_STAIR_PEEK),
        TURN_STAIR_BACK(ChapterThreeTurn.TURN_STAIR_BACK),
        TURN_STAIR_LATE(ChapterThreeTurn.TURN_STAIR_LATE),
        TURN_STAIR_WAIT(ChapterThreeTurn.TURN_STAIR_WAIT),
        TURN_STAIR_PICK(ChapterThreeTurn.TURN_STAIR_PICK),
        TURN_STAIR_APPROACH(ChapterThreeTurn.TURN_STAIR_APPROACH),
        TURN_STAIR_ADMIT(ChapterThreeTurn.TURN_STAIR_ADMIT),
        TURN_STAIR_ORDER(ChapterThreeTurn.TURN_STAIR_ORDER),
        TURN_STAIR_ADMIT_END(ChapterThreeTurn.TURN_STAIR_ADMIT_END),
        TURN_STAIR_DENY(ChapterThreeTurn.TURN_STAIR_DENY),
        TURN_STAIR_DENY_END(ChapterThreeTurn.TURN_STAIR_DENY_END),
        TURN_STAIR_BACK_END(ChapterThreeTurn.TURN_STAIR_BACK_END),
        TURN_STAIR_LATE_END(ChapterThreeTurn.TURN_STAIR_LATE_END),
        TURN_CELL_PEEK(ChapterThreeTurn.TURN_CELL_PEEK),
        TURN_CELL_BACK(ChapterThreeTurn.TURN_CELL_BACK),
        TURN_CELL_LATE(ChapterThreeTurn.TURN_CELL_LATE),
        TURN_CELL_MOVE(ChapterThreeTurn.TURN_CELL_MOVE),
        TURN_CELL_PICK(ChapterThreeTurn.TURN_CELL_PICK),
        TURN_CELL_FOLLOW(ChapterThreeTurn.TURN_CELL_FOLLOW),
        TURN_CELL_FOLLOW_END(ChapterThreeTurn.TURN_CELL_FOLLOW_END),
        TURN_CELL_INSPECT(ChapterThreeTurn.TURN_CELL_INSPECT),
        TURN_CELL_INSPECT_END(ChapterThreeTurn.TURN_CELL_INSPECT_END),
        TURN_CELL_LATE_END(ChapterThreeTurn.TURN_CELL_LATE_END),
        TRANSFER_CART_FOLLOW(ChapterThreeTransfer.TRANSFER_CART_FOLLOW),
        TRANSFER_CART_PEEK(ChapterThreeTransfer.TRANSFER_CART_PEEK),
        TRANSFER_CART_LATE(ChapterThreeTransfer.TRANSFER_CART_LATE),
        TRANSFER_CART_YARD(ChapterThreeTransfer.TRANSFER_CART_YARD),
        TRANSFER_CART_PICK(ChapterThreeTransfer.TRANSFER_CART_PICK),
        TRANSFER_CART_CONTENT(ChapterThreeTransfer.TRANSFER_CART_CONTENT),
        TRANSFER_CART_CONTENT_END(ChapterThreeTransfer.TRANSFER_CART_CONTENT_END),
        TRANSFER_CART_GATE(ChapterThreeTransfer.TRANSFER_CART_GATE),
        TRANSFER_CART_GATE_END(ChapterThreeTransfer.TRANSFER_CART_GATE_END),
        TRANSFER_CART_LATE_END(ChapterThreeTransfer.TRANSFER_CART_LATE_END),
        TRANSFER_NOTE_REPORT(ChapterThreeTransfer.TRANSFER_NOTE_REPORT),
        TRANSFER_NOTE_FOLLOW(ChapterThreeTransfer.TRANSFER_NOTE_FOLLOW),
        TRANSFER_NOTE_LATE(ChapterThreeTransfer.TRANSFER_NOTE_LATE),
        TRANSFER_NOTE_FALL(ChapterThreeTransfer.TRANSFER_NOTE_FALL),
        TRANSFER_NOTE_PICK(ChapterThreeTransfer.TRANSFER_NOTE_PICK),
        TRANSFER_NOTE_READ(ChapterThreeTransfer.TRANSFER_NOTE_READ),
        TRANSFER_NOTE_READ_END(ChapterThreeTransfer.TRANSFER_NOTE_READ_END),
        TRANSFER_NOTE_DOOR(ChapterThreeTransfer.TRANSFER_NOTE_DOOR),
        TRANSFER_NOTE_DOOR_END(ChapterThreeTransfer.TRANSFER_NOTE_DOOR_END),
        TRANSFER_NOTE_LATE_END(ChapterThreeTransfer.TRANSFER_NOTE_LATE_END),
        TRANSFER_STAIR_ADMITTED(ChapterThreeTransfer.TRANSFER_STAIR_ADMITTED),
        TRANSFER_STAIR_REJOIN(ChapterThreeTransfer.TRANSFER_STAIR_REJOIN),
        TRANSFER_STAIR_DENIED(ChapterThreeTransfer.TRANSFER_STAIR_DENIED),
        TRANSFER_STAIR_BACK(ChapterThreeTransfer.TRANSFER_STAIR_BACK),
        TRANSFER_STAIR_LATE(ChapterThreeTransfer.TRANSFER_STAIR_LATE),
        TRANSFER_OFFICE_OPEN(ChapterThreeTransfer.TRANSFER_OFFICE_OPEN),
        TRANSFER_OFFICE_PICK(ChapterThreeTransfer.TRANSFER_OFFICE_PICK),
        TRANSFER_OFFICE_FOLLOW(ChapterThreeTransfer.TRANSFER_OFFICE_FOLLOW),
        TRANSFER_OFFICE_FOLLOW_END(ChapterThreeTransfer.TRANSFER_OFFICE_FOLLOW_END),
        TRANSFER_OFFICE_READ(ChapterThreeTransfer.TRANSFER_OFFICE_READ),
        TRANSFER_OFFICE_READ_END(ChapterThreeTransfer.TRANSFER_OFFICE_READ_END),
        TRANSFER_OFFICE_LATE_END(ChapterThreeTransfer.TRANSFER_OFFICE_LATE_END),
        TRANSFER_ESCORT_FOLLOW(ChapterThreeTransfer.TRANSFER_ESCORT_FOLLOW),
        TRANSFER_ESCORT_INSPECT(ChapterThreeTransfer.TRANSFER_ESCORT_INSPECT),
        TRANSFER_ESCORT_LATE(ChapterThreeTransfer.TRANSFER_ESCORT_LATE),
        TRANSFER_ESCORT_PAUSE(ChapterThreeTransfer.TRANSFER_ESCORT_PAUSE),
        TRANSFER_ESCORT_WHISPER(ChapterThreeTransfer.TRANSFER_ESCORT_WHISPER),
        TRANSFER_ESCORT_REQUEST(ChapterThreeTransfer.TRANSFER_ESCORT_REQUEST),
        TRANSFER_ESCORT_PICK(ChapterThreeTransfer.TRANSFER_ESCORT_PICK),
        TRANSFER_ESCORT_AID(ChapterThreeTransfer.TRANSFER_ESCORT_AID),
        TRANSFER_ESCORT_AID_END(ChapterThreeTransfer.TRANSFER_ESCORT_AID_END),
        TRANSFER_ESCORT_GATE(ChapterThreeTransfer.TRANSFER_ESCORT_GATE),
        TRANSFER_ESCORT_GATE_END(ChapterThreeTransfer.TRANSFER_ESCORT_GATE_END),
        TRANSFER_ESCORT_LATE_END(ChapterThreeTransfer.TRANSFER_ESCORT_LATE_END),
        DEPART_CART_CONTENT(ChapterThreeDepart.DEPART_CART_CONTENT),
        DEPART_CART_GATE(ChapterThreeDepart.DEPART_CART_GATE),
        DEPART_CART_LATE(ChapterThreeDepart.DEPART_CART_LATE),
        DEPART_CART_MEET(ChapterThreeDepart.DEPART_CART_MEET),
        DEPART_CART_ORDER(ChapterThreeDepart.DEPART_CART_ORDER),
        DEPART_CART_PICK(ChapterThreeDepart.DEPART_CART_PICK),
        DEPART_CART_WORKER(ChapterThreeDepart.DEPART_CART_WORKER),
        DEPART_CART_WORKER_END(ChapterThreeDepart.DEPART_CART_WORKER_END),
        DEPART_CART_LANTERN(ChapterThreeDepart.DEPART_CART_LANTERN),
        DEPART_CART_LANTERN_END(ChapterThreeDepart.DEPART_CART_LANTERN_END),
        DEPART_CART_LATE_END(ChapterThreeDepart.DEPART_CART_LATE_END),
        DEPART_NOTE_READ(ChapterThreeDepart.DEPART_NOTE_READ),
        DEPART_NOTE_DOOR(ChapterThreeDepart.DEPART_NOTE_DOOR),
        DEPART_NOTE_LATE(ChapterThreeDepart.DEPART_NOTE_LATE),
        DEPART_NOTE_MEET(ChapterThreeDepart.DEPART_NOTE_MEET),
        DEPART_NOTE_PICK(ChapterThreeDepart.DEPART_NOTE_PICK),
        DEPART_NOTE_ASK(ChapterThreeDepart.DEPART_NOTE_ASK),
        DEPART_NOTE_QUESTION(ChapterThreeDepart.DEPART_NOTE_QUESTION),
        DEPART_NOTE_REPLY(ChapterThreeDepart.DEPART_NOTE_REPLY),
        DEPART_NOTE_ASK_END(ChapterThreeDepart.DEPART_NOTE_ASK_END),
        DEPART_NOTE_FOLLOW(ChapterThreeDepart.DEPART_NOTE_FOLLOW),
        DEPART_NOTE_FOLLOW_END(ChapterThreeDepart.DEPART_NOTE_FOLLOW_END),
        DEPART_NOTE_LATE_END(ChapterThreeDepart.DEPART_NOTE_LATE_END),
        DEPART_OFFICE_FOLLOW(ChapterThreeDepart.DEPART_OFFICE_FOLLOW),
        DEPART_OFFICE_READ(ChapterThreeDepart.DEPART_OFFICE_READ),
        DEPART_OFFICE_LATE(ChapterThreeDepart.DEPART_OFFICE_LATE),
        DEPART_OFFICE_MEET(ChapterThreeDepart.DEPART_OFFICE_MEET),
        DEPART_OFFICE_PICK(ChapterThreeDepart.DEPART_OFFICE_PICK),
        DEPART_OFFICE_UP(ChapterThreeDepart.DEPART_OFFICE_UP),
        DEPART_OFFICE_UP_END(ChapterThreeDepart.DEPART_OFFICE_UP_END),
        DEPART_OFFICE_SIDE(ChapterThreeDepart.DEPART_OFFICE_SIDE),
        DEPART_OFFICE_SIDE_END(ChapterThreeDepart.DEPART_OFFICE_SIDE_END),
        DEPART_OFFICE_LATE_END(ChapterThreeDepart.DEPART_OFFICE_LATE_END),
        DEPART_ELDER_START(ChapterThreeDepart.DEPART_ELDER_START),
        DEPART_ELDER_TELL(ChapterThreeDepart.DEPART_ELDER_TELL),
        DEPART_ELDER_PICK(ChapterThreeDepart.DEPART_ELDER_PICK),
        DEPART_ELDER_MOVE(ChapterThreeDepart.DEPART_ELDER_MOVE),
        DEPART_ELDER_MOVE_END(ChapterThreeDepart.DEPART_ELDER_MOVE_END),
        DEPART_ELDER_LISTEN(ChapterThreeDepart.DEPART_ELDER_LISTEN),
        DEPART_ELDER_REPLY(ChapterThreeDepart.DEPART_ELDER_REPLY),
        DEPART_ELDER_LISTEN_END(ChapterThreeDepart.DEPART_ELDER_LISTEN_END),
        DEPART_ELDER_LATE_END(ChapterThreeDepart.DEPART_ELDER_LATE_END),
        DEPART_GATE_WAIT(ChapterThreeDepart.DEPART_GATE_WAIT),
        DEPART_GATE_LATE(ChapterThreeDepart.DEPART_GATE_LATE),
        DEPART_GATE_KEEPER(ChapterThreeDepart.DEPART_GATE_KEEPER),
        DEPART_GATE_PICK(ChapterThreeDepart.DEPART_GATE_PICK),
        DEPART_GATE_ENTER(ChapterThreeDepart.DEPART_GATE_ENTER),
        DEPART_GATE_ENTER_END(ChapterThreeDepart.DEPART_GATE_ENTER_END),
        DEPART_GATE_BACK(ChapterThreeDepart.DEPART_GATE_BACK),
        DEPART_GATE_BACK_END(ChapterThreeDepart.DEPART_GATE_BACK_END),
        DEPART_GATE_LATE_END(ChapterThreeDepart.DEPART_GATE_LATE_END),
        FINALE_CART_WORKER,
        FINALE_CART_LANTERN,
        FINALE_CART_LATE,
        FINALE_CART_MEET,
        FINALE_CART_PLEA,
        FINALE_CART_PICK,
        FINALE_CART_AID,
        FINALE_CART_GUARD,
        FINALE_CART_AID_END,
        FINALE_CART_TRACE,
        FINALE_CART_TRACE_END,
        FINALE_CART_LATE_END,
        FINALE_NOTE_ASK,
        FINALE_NOTE_FOLLOW,
        FINALE_NOTE_LATE,
        FINALE_NOTE_MEET,
        FINALE_NOTE_TELL,
        FINALE_NOTE_PICK,
        FINALE_NOTE_AID,
        FINALE_NOTE_AID_END,
        FINALE_NOTE_TRACE,
        FINALE_NOTE_TRACE_FOLLOW,
        FINALE_NOTE_TRACE_END,
        FINALE_NOTE_LATE_END,
        FINALE_OFFICE_UP,
        FINALE_OFFICE_SIDE,
        FINALE_OFFICE_LATE,
        FINALE_OFFICE_MEET,
        FINALE_OFFICE_ORDER,
        FINALE_OFFICE_REPLY,
        FINALE_OFFICE_LEAVE,
        FINALE_OFFICE_PICK,
        FINALE_OFFICE_AID,
        FINALE_OFFICE_AID_REPLY,
        FINALE_OFFICE_AID_WALK,
        FINALE_OFFICE_AID_END,
        FINALE_OFFICE_TRACE,
        FINALE_OFFICE_TRACE_END,
        FINALE_OFFICE_LATE_END,
        FINALE_ELDER_MOVE,
        FINALE_ELDER_LISTEN,
        FINALE_ELDER_LATE,
        FINALE_ELDER_MEET,
        FINALE_ELDER_TELL,
        FINALE_ELDER_OFFER,
        FINALE_ELDER_PICK,
        FINALE_ELDER_AID,
        FINALE_ELDER_AID_END,
        FINALE_ELDER_TRACE,
        FINALE_ELDER_TRACE_GATE,
        FINALE_ELDER_TRACE_END,
        FINALE_ELDER_LATE_END,
        FINALE_GATE_ENTER,
        FINALE_GATE_BACK,
        FINALE_GATE_LATE,
        FINALE_GATE_MEET,
        FINALE_GATE_TELL,
        FINALE_GATE_PICK,
        FINALE_GATE_AID,
        FINALE_GATE_AID_END,
        FINALE_GATE_TRACE,
        FINALE_GATE_TRACE_ENTER,
        FINALE_GATE_TRACE_END,
        FINALE_GATE_LATE_END,
        BENTRY_MASK_OPEN,
        BENTRY_MASK_CALL,
        BENTRY_MASK_THINK,
        BENTRY_MASK_PICK,
        BENTRY_MASK_ENTER,
        BENTRY_MASK_ORDER,
        BENTRY_MASK_REPLY,
        BENTRY_MASK_END,
        BENTRY_MASK_WATER,
        BENTRY_MASK_WAIT,
        BENTRY_MASK_FRAGMENT,
        BENTRY_MASK_WAIT_END,
        BENTRY_MASK_URGE,
        BENTRY_MASK_LATE,
        BENTRY_MASK_LATE_END,
        BENTRY_SEEN_STAND,
        BENTRY_SEEN_BACK,
        BENTRY_SEEN_KEY,
        BENTRY_SEEN_PICK,
        BENTRY_SEEN_LEAVE,
        BENTRY_SEEN_LEAVE_END,
        BENTRY_SEEN_TAKE,
        BENTRY_SEEN_HURRY,
        BENTRY_SEEN_CARRY,
        BENTRY_SEEN_TAKE_END,
        BENTRY_SEEN_ORDER,
        BENTRY_SEEN_LATE,
        BENTRY_SEEN_LATE_END,
        BWATCH_MASK_POCKET,
        BWATCH_MASK_OUTSIDE,
        BWATCH_MASK_DOWN,
        BWATCH_MASK_JUNCTION,
        BWATCH_MASK_INSTRUCT,
        BWATCH_MASK_PICK,
        BWATCH_MASK_TRACE,
        BWATCH_MASK_TRACE_DOOR,
        BWATCH_MASK_TRACE_END,
        BWATCH_MASK_STAY,
        BWATCH_MASK_GUARDS_INFO,
        BWATCH_MASK_GUARDS_REPLY,
        BWATCH_MASK_STAY_END,
        BWATCH_MASK_LATE,
        BWATCH_MASK_LATE_ASK,
        BWATCH_MASK_LATE_END,
        BWATCH_SEEN_ARRIVE,
        BWATCH_SEEN_GATE,
        BWATCH_SEEN_COMMAND,
        BWATCH_SEEN_PICK,
        BWATCH_SEEN_SEND,
        BWATCH_SEEN_SEND_REPLY,
        BWATCH_SEEN_JOIN,
        BWATCH_SEEN_JOIN_END,
        BWATCH_SEEN_CHILD_ONLY,
        BWATCH_SEEN_STAY,
        BWATCH_SEEN_STAY_END,
        BWATCH_SEEN_TIMEOUT,
        BWATCH_SEEN_LATE_PASS,
        BWATCH_SEEN_LATE_END,
        BSCOUT_TRACE_FROM,
        BSCOUT_TRACE_OPEN,
        BSCOUT_TRACE_PICK,
        BSCOUT_TRACE_PEEK,
        BSCOUT_TRACE_PAPER,
        BSCOUT_TRACE_PAPER_REPLY,
        BSCOUT_TRACE_PEEK_END,
        BSCOUT_TRACE_RETREAT,
        BSCOUT_TRACE_RETREAT_END,
        BSCOUT_TRACE_MISSED,
        BSCOUT_TRACE_MISSED_END,
        BSCOUT_BENCH_FROM_STAY,
        BSCOUT_BENCH_FROM_STOP,
        BSCOUT_BENCH_QUESTION,
        BSCOUT_BENCH_PICK,
        BSCOUT_BENCH_DIRECT,
        BSCOUT_BENCH_ESCORT,
        BSCOUT_BENCH_ESCORT_END,
        BSCOUT_BENCH_NAME,
        BSCOUT_BENCH_NAME_REPLY,
        BSCOUT_BENCH_RIGHT_END,
        BSCOUT_BENCH_SILENT,
        BSCOUT_BENCH_WAIT_END,
        BSCOUT_PAIR_START,
        BSCOUT_PAIR_HELP,
        BSCOUT_PAIR_PICK,
        BSCOUT_PAIR_UP,
        BSCOUT_PAIR_UP_END,
        BSCOUT_PAIR_WAIT,
        BSCOUT_PAIR_WAIT_END,
        BSCOUT_PAIR_LATE,
        BSCOUT_PAIR_LATE_UP,
        BSCOUT_PAIR_LATE_END,
        BSCOUT_REAR_START,
        BSCOUT_REAR_HELP,
        BSCOUT_REAR_PICK,
        BSCOUT_REAR_CROSS,
        BSCOUT_REAR_UP,
        BSCOUT_REAR_UP_END,
        BSCOUT_REAR_SEND,
        BSCOUT_REAR_SEND_REPLY,
        BSCOUT_REAR_SEND_END,
        BSCOUT_REAR_LATE,
        BSCOUT_REAR_LATE_CROSS,
        BSCOUT_REAR_LATE_UP,
        BSCOUT_REAR_LATE_END;

        final Cut cut;
        final Speaker speaker;
        final Expression expression;
        final String dialogue;

        // Chapter-one Beat names have always matched their data enum. Resolve that
        // data by name to remove 1,508 GETSTATIC instructions from Beat.<clinit>,
        // keeping the Java/Dex class initializer below the JVM 64 KiB method limit.
        // Names, ordinals, and data remain identical, including old saved games.
        Beat() {
            if (name().startsWith("FINALE_")) {
                ChapterThreeFinale line = ChapterThreeFinale.valueOf(name());
                this.cut=line.cut; this.speaker=line.speaker; this.expression=line.expression; this.dialogue=line.dialogue;
            } else if (name().startsWith("BENTRY_")) {
                ChapterThreeBEntry line = ChapterThreeBEntry.valueOf(name());
                this.cut=line.cut; this.speaker=line.speaker; this.expression=line.expression; this.dialogue=line.dialogue;
            } else if (name().startsWith("BWATCH_")) {
                ChapterThreeBWatch line = ChapterThreeBWatch.valueOf(name());
                this.cut=line.cut; this.speaker=line.speaker; this.expression=line.expression; this.dialogue=line.dialogue;
            } else if (name().startsWith("BSCOUT_")) {
                ChapterThreeBScout line = ChapterThreeBScout.valueOf(name());
                this.cut=line.cut; this.speaker=line.speaker; this.expression=line.expression; this.dialogue=line.dialogue;
            } else {
                ChapterOne line = ChapterOne.valueOf(name());
                this.cut = line.cut;
                this.speaker = line.speaker;
                this.expression = line.expression;
                this.dialogue = line.dialogue;
            }
        }

        Beat(Landing line) {
            this(line.cut, line.speaker, line.expression, line.dialogue);
        }

        Beat(Whistle line) {
            this(line.cut, line.speaker, line.expression, line.dialogue);
        }

        Beat(ChapterThreeDepart line) { this(line.cut, line.speaker, line.expression, line.dialogue); }

        Beat(ChapterThreeTransfer line) { this(line.cut, line.speaker, line.expression, line.dialogue); }

        Beat(ChapterThreeTurn line) { this(line.cut, line.speaker, line.expression, line.dialogue); }

        Beat(ChapterThreeLead line) {
            this(line.cut, line.speaker, line.expression, line.dialogue);
        }

        Beat(ChapterThreeCross line) {
            this(line.cut, line.speaker, line.expression, line.dialogue);
        }

        Beat(ChapterThreeTrust line) {
            this(line.cut, line.speaker, line.expression, line.dialogue);
        }

        Beat(ChapterThreePassage line) {
            this(line.cut, line.speaker, line.expression, line.dialogue);
        }

        Beat(ChapterThreeOutlet line) {
            this(line.cut, line.speaker, line.expression, line.dialogue);
        }

        Beat(ChapterThreeAnvil line) {
            this(line.cut, line.speaker, line.expression, line.dialogue);
        }

        Beat(ChapterThreeCargo line) {
            this(line.cut, line.speaker, line.expression, line.dialogue);
        }

        Beat(ChapterThreeHold line) {
            this(line.cut, line.speaker, line.expression, line.dialogue);
        }

        Beat(ChapterThreeA line) {
            this(line.cut, line.speaker, line.expression, line.dialogue);
        }

        Beat(ChapterTwo line) {
            this(line.cut, line.speaker, line.expression, line.dialogue);
        }

        Beat(Cut cut, String dialogue) {
            this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue);
        }

        Beat(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut = cut;
            this.speaker = speaker;
            this.expression = expression;
            this.dialogue = dialogue;
        }

        static Beat restore(String saved) {
            return switch (saved) {
                case "TEST_SWORD" -> DAWN;
                case "TEST_FIT" -> LEATHER;
                case "ZOOM" -> CHOICE;
                case "RETURN_TO_WIDE" -> REPAIRING;
                default -> Beat.valueOf(saved);
            };
        }

        // Avoid cloning the entire story for each ordinary step.
        private static final Beat[] ORDER = values();

        Beat next(OpeningStory story) {
            return switch (this) {
                case WAIT_GUIDE, STAIRS_RETURN -> DIKE_APPROACH;
                case WINDOW_LEAVE, DOOR_PACK, VILLAGE_TAKE_BLANKET -> RESCUE_RETURN;
                // The village route already brought the family news to the ferryman.
                case RESCUE_RISE -> story.dikeChoice == DikeChoice.VILLAGE ? RESCUE_LOWER : RESCUE_TURN;
                case THROW_LIGHT -> story.jaeiHurt() ? HURT_WINCE : LIGHT_RAISE;
                case HURT_HANDOFF -> THROW_CALL;
                case THROW_REPORT -> story.jaeiHurt() ? THROW_LIGHT_BACK : THROW_HELP;
                case THROW_HELP, UPSTREAM_CAUGHT, LATE_ANSWER -> HAUL_TOGETHER;
                case HAUL_GRIP -> HAUL_LIFT;
                case HAUL_RELIEF -> story.hasBlanket() ? BLANKET_OFFER : CLOAK_COLD;
                case BLANKET_THANKS -> GATE_ASK;
                case OFFICE_EXPLAIN -> story.rescueChoice == RescueChoice.UPSTREAM
                        ? MEMORY_RECALL : OFFICE_UNLIT;
                case MEMORY_STILL -> story.postChoice == PostChoice.STAIRS ? MEMORY_STAIRS : RIVER_RISE;
                case MEMORY_SINCE -> RIVER_RISE;
                case ESCORT_RISE -> story.rescueChoice == RescueChoice.TIMEOUT ? ESCORT_HURT : ESCORT_LIMP;
                case ESCORT_LEAN -> GO_FIRST;
                case FREE_CHECK -> CHAIN_STUDY;
                case CHAIN_SHELTER -> story.lentCloak() ? CHAIN_CLOAK : CHAIN_CAPTAIN;
                case CHASE_KEEP -> story.hasGuardBadge() ? CHASE_ITEM : CHASE_REMEMBER;
                case MARKS_RECOGNIZE -> story.hasGuardBadge() ? PIN_WORRY : TESTIMONY_GREETING;
                case TESTIMONY_VERIFY -> FIX_FIRST;
                case CRATE_REMOVE -> story.keeperInjured() ? HELP_SORRY : HELP_KEEPER;
                case HELP_OFFER -> story.jaeiHurt() ? HELP_PALM : HELP_JAEI;
                case HELP_FAST, HELP_JAEI -> FIX_TEST;
                case FIX_HIT -> FIX_SOUND;
                case WIND_PUSH -> story.gateDropped() ? WIND_FAIL : WIND_RAISED;
                case WIND_DRAIN -> DRAIN_ROAR;
                case WIND_SPILL -> SPILL_RIVER;
                case WIND_DROP -> DROP_SHOCK;
                case DRAIN_FORGE, SPILL_WAIT -> OFFICE_DEPART;
                case DROP_EVACUATE -> story.keeperInjured() ? DROP_HELP : OFFICE_DEPART;
                case CAPTAIN_RESULT -> {
                    if (story.gateDropped()) yield REPORT_DROP;
                    yield story.gateChoice == GateChoice.LOCK ? REPORT_SPILL : REPORT_DRAIN;
                }
                case REPORT_RELIEF, REPORT_HURRY, REPORT_FIRST -> PATROL_PATH;
                case TIE_THANKS -> MOORED_WATCH;
                case RING_LOSS -> LOST_SORRY;
                case LATE_LOSS -> EMPTY_PIER;
                case MOORED_JOIN, LOST_CLIMB -> PIER_ASCENT;
                case ORDER_LOCKED -> story.postChoice == PostChoice.WAIT ? RECALL_BENCH : RECALL_DOOR;
                case RECALL_ASSUMED -> JUNCTION_ARRIVE;
                case JUNCTION_POST -> TRACK_STOP;
                case JUNCTION_VILLAGE -> ELDER_CALL;
                case TRACK_FOUND -> TRACK_SOLE;
                case TRACK_INSIDE -> story.postChoice == PostChoice.WAIT ? DESK_WAIT : DESK_STAIRS;
                case DESK_CONFIRM -> DESK_UNLOCK;
                case ELDER_JOIN -> story.lowerStreetFlooded() ? ALLEY_WATER : ALLEY_CLEAR;
                case ALLEY_SLIP -> PORCH_ARRIVE;
                case CARRY_DONE -> FAMILY_MEET;
                case WITNESS_BELL -> story.hasGuardBadge() ? WITNESS_SHOW : WITNESS_KEEPER;
                case WITNESS_RETURN -> CROWD_LIGHTS;
                case DRAFT_WARNING -> POST_RELOCK;
                case CROWD_GO -> VILLAGE_RELOCK;
                case POST_HURRY -> STORE_ARRIVE;
                case STORE_MAKE_ROOM -> story.storehouseChoice == StorehouseChoice.WINDOW
                        ? STORE_RECALL_WINDOW : STORE_RECALL_DOOR;
                case STORE_ODD -> STORE_LISTEN;
                case STORE_REFUSE -> story.junctionChoice == JunctionChoice.POST ? STORE_CAPTAIN : STORE_GUARD;
                case STORE_CAPTAIN -> STORE_STIR;
                case STORE_WARNING -> story.junctionChoice == JunctionChoice.POST ? STORE_DRAFT : STORE_WITNESS;
                case STORE_BARRED -> STORE_CRY;
                case SIGNAL_NEAR -> story.junctionChoice == JunctionChoice.POST ? SIGNAL_HEEL : SIGNAL_COAT;
                case SIGNAL_POST -> SIGNAL_HAT;
                case SIGNAL_GUARD -> story.junctionChoice == JunctionChoice.POST ? SIGNAL_CAPTAIN : SIGNAL_ALONE;
                case SIGNAL_NAME -> SIGNAL_EARLY;
                case TAKE_OPEN -> LETTER_WIPE;
                case FOLLOW_TRAIL -> SMITH_STEPS;
                case LATE_BUNDLE -> CASE_PICK;
                case LETTER_LURE -> story.knowsForestTrail() ? LETTER_TREE : LETTER_RIVER;
                case LETTER_SUSPECT -> LETTER_GATHER;
                case LETTER_GATHER -> story.junctionChoice == JunctionChoice.POST ? REPORT_CALL : REPORT_GUARD;
                case CASE_MATCH -> story.junctionChoice == JunctionChoice.POST ? CASE_DRAWER : CASE_POST;
                case CASE_COPY -> TICKET_SEARCH;
                case REPORT_RUSH_CAPTAIN -> SEND_TOGETHER;
                case REPORT_RUSH_GUARD -> SEND_GO;
                case SMITH_NOD -> FEIGN_HIDE;
                case SMITH_CONFUSED -> CHASE_FINE;
                case TICKET_ASK -> SEAL_RETURN;
                case SEND_CAUTION -> FORGE_RETURN;
                case FORGE_PAUSE -> BUNDLE_OPEN;
                case FEIGN_ENTER, BUNDLE_WOOD -> TOKEN_TABLE;
                case SEAL_RETURN -> story.junctionChoice == JunctionChoice.POST ? SEAL_CHECK : SEAL_GUARD;
                case SEAL_KEEP -> SEAL_RUN;
                case TOKEN_OWNER -> story.paperChoice == PaperChoice.TIMEOUT ? TOKEN_SOURCE : BOOK_OPEN;
                case BOOK_LOST -> story.hasGuardBadge() ? BOOK_SHOW : BOOK_SAMPLE;
                case BOOK_POCKET -> BOOK_REMEMBER;
                case LEDGER_ASK -> TWO_NAME;
                case LEDGER_REASON -> TWO_SAFE;
                case TWO_WHAT -> story.hasGuardBadge() ? TWO_HAND : RECALL_SEAT;
                case TWO_CHECK -> story.junctionChoice == JunctionChoice.VILLAGE ? TWO_AGAIN : TWO_FOUND;
                case TWO_PICKUP -> TWO_CONFIRM;
                case TWO_BACK -> RECALL_SEAT;
                case TWO_GLANCE -> switch (story.paperChoice) {
                    case FOLLOW -> TWO_ARRIVED;
                    case TIMEOUT -> TWO_ONLY;
                    default -> TWO_ALONE;
                };
                case TWO_ALREADY -> story.crossedUnseen ? TWO_SLIPPED : TWO_RAN;
                case TWO_ALONE, TWO_RAN, TWO_SLIPPED -> TWO_HOW;
                case RECALL_SEAT -> story.ledgerChoice == LedgerChoice.SHOW ? RECALL_REASON
                        : story.junctionChoice == JunctionChoice.POST ? RECALL_CAPTAIN : RECALL_BRIEF;
                case RECALL_REASON -> story.junctionChoice == JunctionChoice.POST ? RECALL_CAPTAIN : RECALL_BRIEF;
                case RECALL_JOIN -> RECALL_CALL;
                case IMPOSTOR_RUSH -> story.paperChoice == PaperChoice.TAKE ? IMPOSTOR_DESTINATION : IMPOSTOR_JAEI;
                case KEY_DRAWER -> story.junctionChoice == JunctionChoice.POST ? KEY_REMEMBER : KEY_SEAL;
                case KEY_ONLY -> KEY_ORIGINAL;
                case ALARM_RESCUE, ALARM_LATE -> FIRE_TITLE;
                case ALARM_PURSUIT -> PURSUIT_CALL;
                case RIVER_SAFE -> CART_ALLEY;
                case RIVER_TRACK -> LOG_LOOK;
                case RIVER_BLOCK -> PIER_TRAP;
                case CART_CLEAR -> SODAM_HIDE;
                case SODAM_HIDE -> story.bankOutcome == BankOutcome.BLOCKED ? SODAM_FAR : SODAM_NEAR;
                case SODAM_FAR -> SODAM_CALL;
                case SODAM_SEEN -> story.bankOutcome == BankOutcome.BLOCKED ? SODAM_TOGETHER : SODAM_SEPARATED;
                case LOG_NEVER -> LOG_FIRST;
                case LOG_FOLLOW -> !story.knowsForestTrail() ? REED_UNKNOWN
                        : story.canCrossByBoat() ? REED_TIED : REED_ADRIFT;
                case REED_TIED, REED_ADRIFT -> REED_PATH;
                case PIER_FAIL -> PIER_BOUND;
                case LIST_PAPER -> SCRAP_DESK;
                case LIST_RESCUE -> THREAD_KNEEL;
                case LIST_LATE -> THREAD_LATE;
                case SCRAP_MORE -> SCRAP_BACK;
                case FERRY_CROSS -> BEACON_ROPE;
                case FERRY_BORROW -> BEACON_RENT;
                case BEACON_ROPE, BEACON_RENT -> story.bankChoice == BankChoice.TIMEOUT
                        && story.bankOutcome == BankOutcome.BLOCKED ? BEACON_SPY : BEACON_OUT;
                case FERRY_LATE -> BEACON_DETOUR;
                case FERRY_REPORT -> REPORT_RUN;
                case REPORT_RUN -> REPORT_SHIFT;
                case REPORT_MISSING -> story.whistleChoice == WhistleChoice.TIE_RETURN ? REPORT_LOST : REPORT_MAT;
                case REPORT_MAT -> REPORT_BY;
                case TRAIL_RUN -> CHASE_NEAR;
                case TRAIL_HELP -> CHASE_HELP;
                case TRAIL_LATE -> CHASE_GONE;
                case CHASE_SHOUT -> CHASE_REJOIN;
                case CHASE_REJOIN -> LANE_FAST;
                case WHISTLE_LISTEN -> DIVE_HAND;
                case DIVE_BORROW -> story.bankOutcome == BankOutcome.READ ? DIVE_MINU : story.diveApproach();
                case DIVE_FEAR -> story.diveApproach();
                case DIVE_BANK, DIVE_BOAT -> DIVE_GUIDE;
                case DIVE_SIBLING -> story.bankChoice == BankChoice.DIKE ? DIVE_FAR : DIVE_PICK;
                case WHISTLE_FOLLOW -> SHED_DOOR;
                case SHED_SPLIT -> story.bankChoice == BankChoice.DIKE ? SHED_WATCH
                        : story.whistleOutcome == WhistleOutcome.ALERT ? SHED_EXTRA : SHED_REACH;
                case WHISTLE_LATE -> SHED_DARK;
                case TIE_SEARCH -> SKIFF_DEEP;
                case TIE_RETURN -> REPORT_TIE;
                case TIE_LATE -> SKIFF_FLOOD;
                case COPY_YES -> WORK_ARRIVE;
                case WORK_ECHO -> story.whistleOutcome == WhistleOutcome.MEMORIZED ? WORK_MEM : WORK_GLANCE;
                case WORK_MEM -> WORK_GUIDE;
                case COPY_LIE -> RUSE_ALONE;
                case COPY_LATE -> RUSE_LATE;
                case RUSE_LATE -> RUSE_CONTACT;
                case FREE_BOTH -> LOOP_NEAR;
                case FREE_STILL -> LOOP_STILL;
                case FREE_LATE -> LOOP_BLOCK;
                case BOUND_HELP -> LOOP_TIP;
                case BOUND_DEAL -> LOOP_DEAL;
                case BOUND_LATE -> LOOP_LOST;
                case OTHER_MORE -> LANE_HIDE;
                case OTHER_LEAVE -> LANE_FAST;
                case OTHER_LATE -> LANE_LIGHT;
                case LANE_REPEAT, LANE_FAST -> LANE_LOOK;
                case LANE_WHERE -> story.whistleChoice == WhistleChoice.OTHER_MORE ? LANE_DAY : LANE_OTHER;
                case LANE_DAY -> LANE_SURE;
                case SODAM_TRAIL -> LIST_ARRIVE;
                case SODAM_TO_ROAD, TAIL_SAFE, TRAIL_SORRY -> FERRY_MEET;
                case SODAM_TOGETHER -> FERRY_STEPS;
                case SODAM_SEPARATED -> TRAIL_CALL;
                case FERRY_MEET -> story.knowsForestTrail() ? FERRY_FRIEND : FERRY_ASK;
                case FERRY_REUNION -> FERRY_RIVER;
                case FERRY_HIDE -> story.canCrossByBoat() ? FERRY_SECURE : FERRY_EMPTY;
                case FERRY_ROW, FERRY_FISH -> story.bankChoice == BankChoice.TIMEOUT
                        && story.bankOutcome == BankOutcome.BLOCKED ? FERRY_SEEN : FERRY_WATCH;
                case REED_CHASE -> WHISTLE_ANSWER;
                case REED_FOUND -> OAR_CAST;
                case REED_GONE, REED_TIMEOUT -> TIE_GLINT;
                case WHISTLE_ROCK, OAR_SAFE -> WHISTLE_OPEN;
                case WHISTLE_MANBOK -> story.bankOutcome == BankOutcome.READ ? WHISTLE_BOY : WHISTLE_MISS;
                case WHISTLE_WHY, WHISTLE_MISS -> story.whistleOutcome == WhistleOutcome.ALERT
                        ? WHISTLE_WATCH : WHISTLE_PICK;
                case PIER_BOARD -> COPY_DEMAND;
                case COPY_FULL -> COPY_PRESS;
                case PIER_BOUND -> KNOT_SORRY;
                case PIER_LOOSE -> OTHER_SAFE;
                case BANK_BLAME -> story.knowsForestTrail() ? BANK_RECALL : BANK_WHEEL;
                case BANK_FOREST -> story.canCrossByBoat() ? BANK_SAVED : BANK_ADRIFT;
                case BANK_SAVED, BANK_ADRIFT -> MAT_WHISPER;
                case FIRE_TITLE -> story.alarmChoice == AlarmChoice.TIMEOUT ? FIRE_LATE : FIRE_ARRIVE;
                case FIRE_GREET -> FIRE_ASK;
                case FIRE_PROMISE -> story.jaeiHurt() ? FIRE_OFFER : FIRE_LOWER;
                case FIRE_SECRET, FIRE_NARROW, FIRE_TRUST, FIRE_QUEUE -> ESCORT_FAMILY;
                case ESCORT_REMIND -> switch (story.fireOutcome) {
                    case KEY_CLUE -> ESCORT_SPOT;
                    case TRUST -> ESCORT_INTERCEPT;
                    case NARROW_ESCAPE, DELAY, PENDING -> ESCORT_RUN;
                };
                case ESCORT_CALL, ESCORT_ACCUSE -> ESCORT_GRAB;
                case ESCORT_SILENCE -> story.fireOutcome == FireOutcome.KEY_CLUE ? ESCORT_KEY : ESCORT_CRASH;
                case ESCORT_REPORT_END -> ALLEY_HANDOFF;
                case ESCORT_TRAIL_END -> ALLEY_HIDE;
                case ESCORT_LATE_END -> ALLEY_REASSURE;
                case ALLEY_GOAL, ALLEY_DRAWER -> {
                    if (this == ALLEY_GOAL && story.junctionChoice == JunctionChoice.POST) yield ALLEY_DRAWER;
                    yield story.fireOutcome == FireOutcome.KEY_CLUE ? ALLEY_MEMORY : ALLEY_READY;
                }
                case SEARCH_POUCH -> RECORD_COINS;
                case SEARCH_WRISTS -> RECORD_CATCH;
                case RECORD_WARN -> RECORD_TEAR;
                case RECORD_BACK -> RECORD_POUCH;
                case SHADOW_WARN -> CART_SHOCK;
                case SHADOW_FOLLOW -> WATCH_ARRIVE;
                case APPROACH_DOOR -> LAMP_ENTRY;
                case APPROACH_WINDOW -> PAGE_PEEK;
                case RECORD_CHASE -> KEY_POINT;
                case RECORD_PURSUE -> DESK_CHASE;
                case CART_LEDGER -> FORK_RISE;
                case WATCH_FEAR -> PEEK_UNLOCK;
                case LAMP_LATE -> FLOOR_BLOCK;
                case PAGE_WITNESS -> BLADE_STOP;
                case KEY_GLANCE -> WRIST_WARN;
                case DESK_SAVED, DESK_BURNT -> STUB_COVER;
                case FORK_REPORT -> BACK_BOOK;
                case FORK_SCOUT -> SLICE_BROWSE;
                case FORK_MISSED -> SMOKE_RUN;
                case PEEK_SEEN -> SILL_LINE;
                case PEEK_CAUGHT -> HIDE_GUARD;
                case PEEK_LEAVE -> RELAY_TELL;
                case FLOOR_EXIT, FLOOR_OUT -> AID_DOOR;
                case BLADE_TURN -> REACH_FACE;
                case BLADE_TARGET -> TWIST_WRIST;
                case BLADE_LATE -> FIGHT_OUT;
                case WRIST_OPEN -> ENTRY_DATE;
                case STUB_OPEN -> story.emberOutcome == EmberOutcome.BOOK_SAVED ? STUB_EDGE : STUB_ASH;
                case STUB_DOUBT -> STUB_RETURN;
                case AID_GUARDS -> story.emberOutcome == EmberOutcome.BOOK_SAVED ? AID_ASK : AID_BURNT;
                case AID_OPEN -> ENTRY_START;
                case ENTRY_YOURS -> ENTRY_MINE;
                case ENTRY_REALIZE -> story.alleyChoice == AlleyChoice.POUCH ? ASK_DENY : CART_NAME;
                case AID_LOST -> CART_JOB;
                case CART_MAYBE -> CART_RECALL;
                case STUB_SIGNAL -> HUSH_LAMP;
                case HUSH_REST -> story.emberOutcome == EmberOutcome.BOOK_SAVED ? HUSH_BURN : HUSH_SCORCH;
                case HUSH_FAIL -> HUSH_HAT;
                case SLICE_SPOTTED -> SHOW_ASK;
                case SLICE_TRAIL -> TAIL_STEPS;
                case HIDE_HALT -> RUN_DODGE;
                case HIDE_ALLEY -> RUN_SWIFT;
                case SILL_FEAR -> RUN_FORGE;
                case RUN_WAIT, RUN_FORGE -> RUN_BREATH;
                case RUN_BREATH -> story.emberOutcome == EmberOutcome.NAME_SEEN ? RUN_CALL : RUN_SAFE;
                case HIDE_SURPRISE -> LURE_ORDER;
                case LURE_CATCH -> GRIP_NO;
                case REACH_ARM -> GRIP_CATCH;
                case BACK_EMPTY -> LOST_BOOK;
                case SLICE_LOST -> LOST_WATCH;
                case SMOKE_LOSS -> LOST_FIRE;
                case TWIST_DEMAND -> LOST_SILENCE;
                case FIGHT_SHOUT -> LOST_HELP;
                case FIGHT_LATE -> LOST_WOUND;
                case LOST_SAFE -> LOST_BIND;
                case FIGHT_FOLLOW -> LOST_TRAIL;
                case RELAY_HURRY, LOST_BOOK, LOST_CALL, LOST_FIRE, LOST_SILENCE, LOST_BIND -> LOST_GUARD;
                // 22. 초소, 창고, 골목에서 확인한 사실과 동행자가 다르다.
                case ASK_CONFIRM -> HOMECOMING_CHILD;
                case CART_MATCH -> HOMECOMING_LIKE;
                case HUSH_HOLD -> HOMECOMING_BURN;
                case HUSH_GONE -> HOMECOMING_REPORT;
                case HUSH_SLIP -> HOMECOMING_ALONE;
                case SHOW_MINE -> HOMECOMING_CLOSE;
                case TAIL_AGAIN -> HOMECOMING_EAVESDROP;
                case LOST_PAIR -> CLOAK_REPLY_EAVESDROP;
                case HOMECOMING_SEARCH -> HOMECOMING_DASH;
                case RUN_MISSING -> HOMECOMING_LEAVE;
                case GRIP_REPLY -> HOMECOMING_LURE;
                case GRIP_SMITH -> HOMECOMING_RAGE;
                case LOST_FIRST -> story.entryChoice == EntryChoice.DELAY ? HOMECOMING_BANDAGE : HOMECOMING_DIRECT;
                case HOMECOMING_BANDAGE -> HOMECOMING_DIRECT;
                case HOMECOMING_KNOWN -> CELLAR_SHELF;
                case HOMECOMING_STAY, HOMECOMING_DASH, HOMECOMING_INSIDE,
                        HOMECOMING_LEAVE -> HOMECOMING_ARRIVE;
                case HOMECOMING_TOGETHER -> HOMECOMING_BOTH;
                case HOMECOMING_BOTH, HOMECOMING_LOOK -> CELLAR_ROOM;
                case HOMECOMING_VANISH -> story.struggleOutcome == StruggleOutcome.HELD
                        ? HOMECOMING_SORE : story.returnFromGuardPost();
                case HOMECOMING_SORE -> story.returnFromGuardPost();
                case CELLAR_SMALL, CELLAR_POCKET -> LIFT_CLOSE;
                case LIFT_PAIR -> story.struggleOutcome == StruggleOutcome.HELD ? LIFT_WRIST : LIFT_TEST;
                case LIFT_WRIST -> LIFT_SORE;
                case LIFT_CLEAR -> HIDDEN_ROOM;
                case HIDDEN_WORK -> story.liftOutcome == LiftOutcome.BROKEN ? HIDDEN_QUIET : HIDDEN_CLINK;
                case HIDDEN_WHO -> HIDDEN_SHOW;
                case HIDDEN_LIE -> switch (story.entryClue()) {
                    case FULL, NAME_ONLY -> HIDDEN_LEDGER;
                    default -> HIDDEN_TRUTH;
                };
                case EXIT_COPY -> story.cellarChoice == CellarChoice.CLOTH ? EXIT_CLOTH : EXIT_CLATTER;
                case ROAD_END -> ROAD_HALT;
                case MASK_END -> BENTRY_MASK_OPEN;
                case SEEN_END -> BENTRY_SEEN_STAND;
                case BENTRY_MASK_END, BENTRY_MASK_LATE_END -> BWATCH_MASK_POCKET;
                case BENTRY_MASK_WAIT_END -> BWATCH_MASK_OUTSIDE;
                case BENTRY_SEEN_LEAVE_END, BENTRY_SEEN_TAKE_END, BENTRY_SEEN_LATE_END -> BWATCH_SEEN_ARRIVE;
                case BWATCH_MASK_POCKET -> BWATCH_MASK_DOWN;
                case BWATCH_MASK_TRACE_END -> BSCOUT_TRACE_FROM;
                case BWATCH_MASK_STAY_END -> BSCOUT_BENCH_FROM_STAY;
                case BWATCH_MASK_LATE_END -> BSCOUT_BENCH_FROM_STOP;
                case BWATCH_SEEN_JOIN_END, BWATCH_SEEN_LATE_END -> BSCOUT_PAIR_START;
                case BWATCH_SEEN_STAY_END -> BSCOUT_REAR_START;
                case BSCOUT_BENCH_FROM_STAY -> BSCOUT_BENCH_QUESTION;
                case ROAD_BRANCH -> story.cellarChoice == CellarChoice.CLOTH ? ROAD_KEY_CHECK : ROAD_PICK;
                // Old scene-26 checkpoint saves now continue at the correct physical entrance.
                case ROAD_FOLLOW_END -> HOLD_RAMP;
                case ROAD_LISTEN_END -> HOLD_LISTEN;
                case ROAD_MISSED_END -> HOLD_MISSED;
                case HOLD_RAMP_DOWN -> HOLD_HALL;
                case HOLD_LISTEN_STEPS -> HOLD_STAIRS_DOWN;
                case HOLD_RELEASE_END -> CARGO_RELEASE_MOVE;
                case HOLD_WATCH_END -> CARGO_WATCH_MOVE;
                case HOLD_TIMEOUT_END -> CARGO_LATE_CALL;
                case CARGO_RELEASE_READY, CARGO_WATCH_READY, CARGO_LATE_READY -> CARGO_ARRIVE;
                case CARGO_FOLLOW_END -> ANVIL_FROM_FOLLOW;
                case CARGO_INSPECT_END -> ANVIL_FROM_INSPECT;
                case CARGO_TIMEOUT_END -> ANVIL_FROM_TIMEOUT;
                case ANVIL_FROM_FOLLOW, ANVIL_FROM_INSPECT, ANVIL_FROM_TIMEOUT -> ANVIL_BAY;
                case ANVIL_BAY -> story.holdChoice == HoldChoice.RELEASE ? ANVIL_REJOIN : ANVIL_HAMMER;
                case ANVIL_ASK -> switch (story.cargoChoice) {
                    case FOLLOW -> ANVIL_TELL_FOLLOW;
                    case INSPECT -> ANVIL_TELL_INSPECT;
                    case TIMEOUT -> ANVIL_TELL_LATE;
                    default -> throw new IllegalStateException("Missing cargo decision");
                };
                case ANVIL_TELL_FOLLOW, ANVIL_TELL_INSPECT, ANVIL_TELL_LATE -> ANVIL_TOGETHER;
                case ANVIL_HAMMER -> story.cargoChoice == CargoChoice.FOLLOW ? ANVIL_HINT_FOLLOW : ANVIL_HINT_OTHER;
                case ANVIL_HINT_FOLLOW, ANVIL_HINT_OTHER -> ANVIL_APPROACH;
                case ANVIL_TALK_END -> OUTLET_AFTER_TALK;
                case ANVIL_LISTEN_END -> OUTLET_AFTER_LISTEN;
                case ANVIL_TIMEOUT_END -> OUTLET_AFTER_TIMEOUT;
                case OUTLET_AFTER_TALK -> story.holdChoice == HoldChoice.RELEASE ? OUTLET_TELL_TALK : OUTLET_LEAVE;
                case OUTLET_AFTER_LISTEN -> story.holdChoice == HoldChoice.RELEASE ? OUTLET_TELL_LISTEN : OUTLET_LEAVE;
                case OUTLET_AFTER_TIMEOUT -> story.holdChoice == HoldChoice.RELEASE ? OUTLET_TELL_TIMEOUT : OUTLET_LEAVE;
                case OUTLET_TELL_TALK, OUTLET_TELL_LISTEN, OUTLET_TELL_TIMEOUT -> OUTLET_LEAVE;
                case OUTLET_SHUT_SOUND -> story.holdChoice == HoldChoice.RELEASE ? OUTLET_DOSIK_YARD : OUTLET_EXIT_END;
                case OUTLET_STAY_PLAN -> story.holdChoice == HoldChoice.RELEASE ? OUTLET_SEND : OUTLET_GATE_SHUT;
                case OUTLET_EXIT_END -> PASSAGE_YARD_FROM;
                case OUTLET_STAY_END -> PASSAGE_IN_FROM_STAY;
                case OUTLET_TIMEOUT_END -> PASSAGE_IN_FROM_LATE;
                case PASSAGE_IN_FROM_STAY -> PASSAGE_IN_SEE;
                case PASSAGE_YARD_TRACE_END -> TRUST_OUT_FROM_TRACE;
                case PASSAGE_YARD_ESCAPE_END -> TRUST_OUT_FROM_CHECK;
                case PASSAGE_YARD_LATE_END -> TRUST_OUT_FROM_LATE;
                case PASSAGE_IN_TRACE_END -> TRUST_IN_FROM_TRACE;
                case PASSAGE_IN_CELL_END -> TRUST_IN_FROM_CHECK;
                case PASSAGE_IN_LATE_END -> TRUST_IN_FROM_LATE;
                case TRUST_OUT_FROM_TRACE, TRUST_OUT_FROM_LATE -> TRUST_OUT_GATE;
                case TRUST_OUT_FROM_CHECK -> TRUST_OUT_SEE;
                case TRUST_OUT_TELL -> story.passageChoice == PassageChoice.TRACE ? TRUST_OUT_MORE : TRUST_OUT_CLUE;
                case TRUST_IN_FROM_TRACE, TRUST_IN_FROM_CHECK, TRUST_IN_FROM_LATE -> TRUST_IN_SEE;
                case TRUST_OUT_RISK_END -> CROSS_OUT_FROM_RISK;
                case TRUST_OUT_CAUTION_END -> CROSS_OUT_FROM_CAUTION;
                case TRUST_OUT_LATE_END -> CROSS_OUT_FROM_LATE;
                case TRUST_IN_RISK_END, TRUST_IN_CAUTION_END, TRUST_IN_LATE_END -> CROSS_IN_KEEPER;
                case CROSS_OUT_FROM_RISK, CROSS_OUT_FROM_CAUTION, CROSS_OUT_FROM_LATE -> CROSS_OUT_SEE;
                case CROSS_IN_KEEPER -> switch (story.trustChoice) {
                    case RISK -> CROSS_IN_FROM_RISK;
                    case CAUTION -> CROSS_IN_FROM_CAUTION;
                    case TIMEOUT -> CROSS_IN_FROM_LATE;
                    default -> throw new IllegalStateException("Missing trust choice");
                };
                case CROSS_IN_FROM_RISK, CROSS_IN_FROM_CAUTION, CROSS_IN_FROM_LATE -> CROSS_IN_PORTER;
                case CROSS_OUT_TRACE_END -> LEAD_CART_START;
                case CROSS_OUT_HELP_END -> LEAD_GUARD_START;
                case CROSS_OUT_LATE_END -> LEAD_GUARD_LATE_START;
                case CROSS_IN_TRACE_END -> LEAD_STAIR_START;
                case CROSS_IN_ROOM_END -> LEAD_CELL_START;
                case CROSS_IN_LATE_END -> LEAD_CELL_LATE_START;
                case LEAD_GUARD_START -> LEAD_GUARD_PICK;
                case LEAD_CELL_START -> LEAD_CELL_KEY;
                case LEAD_CART_REAR_END -> TURN_CART_REAR;
                case LEAD_CART_YARD_END -> TURN_CART_YARD;
                case LEAD_CART_LATE_END -> TURN_CART_LATE;
                case LEAD_GUARD_ASK_END -> TURN_GUARD_ASK;
                case LEAD_GUARD_FOLLOW_END -> TURN_GUARD_FOLLOW;
                case LEAD_GUARD_LATE_END -> TURN_GUARD_LATE;
                case LEAD_STAIR_PEEK_END -> TURN_STAIR_PEEK;
                case LEAD_STAIR_BACK_END -> TURN_STAIR_BACK;
                case LEAD_STAIR_LATE_END -> TURN_STAIR_LATE;
                case LEAD_CELL_PEEK_END -> TURN_CELL_PEEK;
                case LEAD_CELL_FOLLOW_END -> TURN_CELL_BACK;
                case LEAD_CELL_LATE_END -> TURN_CELL_LATE;
                case TURN_CART_REAR, TURN_CART_YARD -> TURN_CART_LOAD;
                case TURN_GUARD_ASK, TURN_GUARD_FOLLOW -> TURN_GUARD_WAIT;
                case TURN_STAIR_PEEK, TURN_STAIR_BACK -> TURN_STAIR_WAIT;
                case TURN_CELL_PEEK, TURN_CELL_BACK -> TURN_CELL_MOVE;
                case TURN_STAIR_APPROACH -> story.hasWoodPass() ? TURN_STAIR_ADMIT : TURN_STAIR_DENY;
                case TURN_CART_FOLLOW_END -> TRANSFER_CART_FOLLOW;
                case TURN_CART_PEEK_END -> TRANSFER_CART_PEEK;
                case TURN_CART_LATE_END -> TRANSFER_CART_LATE;
                case TURN_GUARD_REPORT_END -> TRANSFER_NOTE_REPORT;
                case TURN_GUARD_PAPER_END -> TRANSFER_NOTE_FOLLOW;
                case TURN_GUARD_LATE_END -> TRANSFER_NOTE_LATE;
                case TURN_STAIR_ADMIT_END -> TRANSFER_STAIR_ADMITTED;
                case TURN_STAIR_DENY_END -> TRANSFER_STAIR_DENIED;
                case TURN_STAIR_BACK_END -> TRANSFER_STAIR_BACK;
                case TURN_STAIR_LATE_END -> TRANSFER_STAIR_LATE;
                case TURN_CELL_FOLLOW_END -> TRANSFER_ESCORT_FOLLOW;
                case TURN_CELL_INSPECT_END -> TRANSFER_ESCORT_INSPECT;
                case TURN_CELL_LATE_END -> TRANSFER_ESCORT_LATE;
                case TRANSFER_CART_CONTENT_END -> DEPART_CART_CONTENT;
                case TRANSFER_CART_GATE_END -> DEPART_CART_GATE;
                case TRANSFER_CART_LATE_END -> DEPART_CART_LATE;
                case TRANSFER_NOTE_READ_END -> DEPART_NOTE_READ;
                case TRANSFER_NOTE_DOOR_END -> DEPART_NOTE_DOOR;
                case TRANSFER_NOTE_LATE_END -> DEPART_NOTE_LATE;
                case TRANSFER_OFFICE_FOLLOW_END -> DEPART_OFFICE_FOLLOW;
                case TRANSFER_OFFICE_READ_END -> DEPART_OFFICE_READ;
                case TRANSFER_OFFICE_LATE_END -> DEPART_OFFICE_LATE;
                case TRANSFER_ESCORT_AID_END -> DEPART_ELDER_START;
                case TRANSFER_ESCORT_GATE_END -> DEPART_GATE_WAIT;
                case TRANSFER_ESCORT_LATE_END -> DEPART_GATE_LATE;
                case DEPART_CART_WORKER_END -> FINALE_CART_WORKER;
                case DEPART_CART_LANTERN_END -> FINALE_CART_LANTERN;
                case DEPART_CART_LATE_END -> FINALE_CART_LATE;
                case DEPART_NOTE_ASK_END -> FINALE_NOTE_ASK;
                case DEPART_NOTE_FOLLOW_END -> FINALE_NOTE_FOLLOW;
                case DEPART_NOTE_LATE_END -> FINALE_NOTE_LATE;
                case DEPART_OFFICE_UP_END -> FINALE_OFFICE_UP;
                case DEPART_OFFICE_SIDE_END -> FINALE_OFFICE_SIDE;
                case DEPART_OFFICE_LATE_END -> FINALE_OFFICE_LATE;
                case DEPART_ELDER_MOVE_END -> FINALE_ELDER_MOVE;
                case DEPART_ELDER_LISTEN_END -> FINALE_ELDER_LISTEN;
                case DEPART_ELDER_LATE_END -> FINALE_ELDER_LATE;
                case DEPART_GATE_ENTER_END -> FINALE_GATE_ENTER;
                case DEPART_GATE_BACK_END -> FINALE_GATE_BACK;
                case DEPART_GATE_LATE_END -> FINALE_GATE_LATE;
                case FINALE_CART_WORKER, FINALE_CART_LANTERN, FINALE_CART_LATE -> FINALE_CART_MEET;
                case FINALE_NOTE_ASK, FINALE_NOTE_FOLLOW, FINALE_NOTE_LATE -> FINALE_NOTE_MEET;
                case FINALE_OFFICE_UP, FINALE_OFFICE_SIDE, FINALE_OFFICE_LATE -> FINALE_OFFICE_MEET;
                case FINALE_ELDER_MOVE, FINALE_ELDER_LISTEN, FINALE_ELDER_LATE -> FINALE_ELDER_MEET;
                case FINALE_GATE_ENTER, FINALE_GATE_BACK, FINALE_GATE_LATE -> FINALE_GATE_MEET;
                case DEPART_CART_CONTENT, DEPART_CART_GATE, DEPART_CART_LATE -> DEPART_CART_MEET;
                case DEPART_NOTE_READ, DEPART_NOTE_DOOR, DEPART_NOTE_LATE -> DEPART_NOTE_MEET;
                case DEPART_OFFICE_FOLLOW, DEPART_OFFICE_READ, DEPART_OFFICE_LATE -> DEPART_OFFICE_MEET;
                case DEPART_GATE_WAIT, DEPART_GATE_LATE -> DEPART_GATE_KEEPER;
                case TRANSFER_CART_FOLLOW, TRANSFER_CART_PEEK -> TRANSFER_CART_YARD;
                case TRANSFER_NOTE_REPORT, TRANSFER_NOTE_FOLLOW -> TRANSFER_NOTE_FALL;
                case TRANSFER_STAIR_REJOIN, TRANSFER_STAIR_DENIED, TRANSFER_STAIR_BACK -> TRANSFER_OFFICE_OPEN;
                case TRANSFER_ESCORT_FOLLOW, TRANSFER_ESCORT_INSPECT -> TRANSFER_ESCORT_PAUSE;
                default -> isEnding() || hasChoices() || action() != null ? this : ORDER[ordinal() + 1];
            };
        }

        SceneAction.Kind action() {
            return switch (this) {
                case SCRAP_TEST -> SceneAction.Kind.LEAVES;
                case BEACON_TEST -> SceneAction.Kind.LIGHTS;
                case DIVE_TEST -> SceneAction.Kind.DIVE;
                case WORK_TEST -> SceneAction.Kind.FILING;
                case LOOP_TEST -> SceneAction.Kind.KNOT;
                case TRAIL_TEST -> SceneAction.Kind.TRAIL;
                case COPY_TEST -> SceneAction.Kind.KEY;
                case OAR_TEST -> SceneAction.Kind.ROW;
                case KNOT_TEST -> SceneAction.Kind.UNTIE;
                case CART_TEST -> SceneAction.Kind.CART;
                case LOG_TEST -> SceneAction.Kind.MANIFEST;
                case PIER_TEST -> SceneAction.Kind.PUSH;
                case LIFT_TEST -> SceneAction.Kind.LEVERS;
                case LIFT_SORE -> SceneAction.Kind.SORE_LEVERS;
                case HIDDEN_SEARCH -> SceneAction.Kind.SEARCH;
                case GRIP_TEST -> SceneAction.Kind.ESCAPE;
                case DESK_TEST, FLOOR_TEST -> SceneAction.Kind.LEDGER;
                case PEEK_TEST -> SceneAction.Kind.SHUTTER;
                case FIRE_LURE_TEST -> SceneAction.Kind.DISTRACT;
                case FIRE_PUSH_TEST -> SceneAction.Kind.PUSH;
                case HAUL_TEST -> SceneAction.Kind.PULL;
                case FIX_TEST -> SceneAction.Kind.STRIKE;
                case TRACK_TEST -> SceneAction.Kind.TRACK;
                case CARRY_TEST -> SceneAction.Kind.SUPPORT;
                case SMITH_TEST -> SceneAction.Kind.CROSS;
                case CASE_TEST -> SceneAction.Kind.STAMP;
                default -> null;
            };
        }

        boolean isAlleyChoice() {
            return this == SEARCH_CHOICE || this == SHADOW_CHOICE || this == APPROACH_CHOICE;
        }

        boolean isEmberChoice() {
            return this == FORK_CHOICE || this == PEEK_CHOICE || this == BLADE_CHOICE;
        }

        boolean isEntryChoice() {
            return this == SLICE_CHOICE || this == HIDE_CHOICE || this == FIGHT_CHOICE;
        }

        boolean isLandingChoice() {
            return switch (this) {
                case SCRAP_PICK, BEACON_PICK, DIVE_PICK, SHED_PICK, SKIFF_PICK, WORK_PICK, LANE_PICK -> true;
                default -> false;
            };
        }

        boolean isWhistleChoice() {
            return switch (this) {
                case LIST_PICK, FERRY_PICK, TRAIL_PICK, WHISTLE_PICK, TIE_PICK,
                        COPY_PICK, FREE_PICK, BOUND_PICK, OTHER_PICK -> true;
                default -> false;
            };
        }

        boolean isBankChoice() {
            return this == SODAM_CHOICE || this == REED_CHOICE || this == PIER_CHOICE;
        }

        boolean hasChoices() {
            return this == CHOICE || this == POST_CHOICE || this == DIKE_CHOICE
                    || this == STOREHOUSE_CHOICE || this == RESCUE_CHOICE || this == OFFICE_CHOICE
                    || this == DUTY_CHOICE || this == WIND_CHOICE || this == BOAT_CHOICE
                    || this == JUNCTION_CHOICE || this == PAPER_CHOICE || this == LEDGER_CHOICE
                    || this == ALARM_CHOICE || this == FIRE_CHOICE || this == ESCORT_CHOICE
                    || isAlleyChoice() || isEmberChoice() || isEntryChoice() || this == HUSH_CHOICE
                    || this == CELLAR_CHOICE || this == EXIT_CHOICE || this == ROAD_PICK || this == HOLD_PICK || this == CARGO_PICK || this == ANVIL_PICK || this == OUTLET_PICK || this == PASSAGE_YARD_PICK || this == PASSAGE_IN_PICK || isTrustChoice() || isCrossChoice() || isLeadChoice() || isTurnChoice() || isTransferChoice() || isDepartChoice() || isFinaleChoice() || isEntranceChoice() || isGuardWatchChoice() || isGuardScoutChoice() || this == RIVER_CHOICE || isBankChoice() || isWhistleChoice() || isLandingChoice();
        }

        int timeLimitMs() {
            if (isLandingChoice() || isWhistleChoice() || isEntranceChoice() || isGuardWatchChoice() || isGuardScoutChoice()) return 5_000;
            return switch (this) {
                case RESCUE_CHOICE, BOAT_CHOICE, PAPER_CHOICE, ALARM_CHOICE, ESCORT_CHOICE,
                        FORK_CHOICE, BLADE_CHOICE, SLICE_CHOICE, HIDE_CHOICE, FIGHT_CHOICE,
                        HUSH_CHOICE, CELLAR_CHOICE, EXIT_CHOICE, ROAD_PICK, HOLD_PICK, CARGO_PICK, ANVIL_PICK, OUTLET_PICK, PASSAGE_YARD_PICK, PASSAGE_IN_PICK, TRUST_OUT_PICK, TRUST_IN_PICK, CROSS_OUT_PICK, CROSS_IN_PICK, LEAD_CART_PICK, LEAD_GUARD_PICK, LEAD_STAIR_PICK, LEAD_CELL_PICK, TURN_CART_PICK, TURN_GUARD_PICK, TURN_STAIR_PICK, TURN_CELL_PICK, TRANSFER_CART_PICK, TRANSFER_NOTE_PICK, TRANSFER_OFFICE_PICK, TRANSFER_ESCORT_PICK, DEPART_CART_PICK, DEPART_NOTE_PICK, DEPART_OFFICE_PICK, DEPART_ELDER_PICK, DEPART_GATE_PICK, FINALE_CART_PICK, FINALE_NOTE_PICK, FINALE_OFFICE_PICK, FINALE_ELDER_PICK, FINALE_GATE_PICK, RIVER_CHOICE,
                        SODAM_CHOICE, REED_CHOICE, PIER_CHOICE -> 5_000;
                default -> 0;
            };
        }

        boolean isEnding() {
            return switch (this) {
                case BSCOUT_TRACE_PEEK_END, BSCOUT_TRACE_RETREAT_END, BSCOUT_TRACE_MISSED_END, BSCOUT_BENCH_ESCORT_END, BSCOUT_BENCH_RIGHT_END, BSCOUT_BENCH_WAIT_END, BSCOUT_PAIR_UP_END, BSCOUT_PAIR_WAIT_END, BSCOUT_PAIR_LATE_END, BSCOUT_REAR_UP_END, BSCOUT_REAR_SEND_END, BSCOUT_REAR_LATE_END, FINALE_CART_AID_END, FINALE_CART_TRACE_END, FINALE_CART_LATE_END, FINALE_NOTE_AID_END, FINALE_NOTE_TRACE_END, FINALE_NOTE_LATE_END, FINALE_OFFICE_AID_END, FINALE_OFFICE_TRACE_END, FINALE_OFFICE_LATE_END, FINALE_ELDER_AID_END, FINALE_ELDER_TRACE_END, FINALE_ELDER_LATE_END, FINALE_GATE_AID_END, FINALE_GATE_TRACE_END, FINALE_GATE_LATE_END -> true;
                case THREAD_UP, THREAD_BLOCK, BEACON_EXPOSED, BEACON_HILL, REPORT_GO, CHASE_SIGNAL,
                        DIVE_FAR, DIVE_CHASE, SHED_WATCH, SHED_LOST, SKIFF_FLOOD, WORK_ANGRY,
                        RUSE_GUARD, LOOP_LAND, LOOP_SPLIT, LOOP_WAIT, LOOP_BLOCK, LOOP_LOCATION,
                        LOOP_TAKEN, LOOP_LOST -> true;
                default -> isBetween(SCRAP_RUN, LANE_LATE);
            };
        }

        boolean isTitle() {
            return this == CHAPTER_ONE || this == RIVER_TITLE || this == FIRE_TITLE
                    || this == ROAD_TITLE || this == MASK_TITLE || this == SEEN_TITLE;
        }

        boolean isRiverChapter() {
            return this == RIVER_TITLE || this == ALARM_PURSUIT || isBetween(PURSUIT_CALL, LANE_LATE);
        }

        boolean isRoadChapter() {
            return this == ROAD_END || isBetween(ROAD_HALT, FINALE_GATE_LATE_END);
        }

        boolean isGuardChapter() {
            return this == MASK_END || this == SEEN_END || isBetween(BENTRY_MASK_OPEN, BSCOUT_REAR_LATE_END);
        }
        boolean isEntranceScene() { return isBetween(BENTRY_MASK_OPEN, BENTRY_SEEN_LATE_END); }
        boolean isEntranceChoice() { return this == BENTRY_MASK_PICK || this == BENTRY_SEEN_PICK; }
        boolean isGuardEntranceEnd() { return switch(this) {
            case BENTRY_MASK_END, BENTRY_MASK_WAIT_END, BENTRY_MASK_LATE_END,
                    BENTRY_SEEN_LEAVE_END, BENTRY_SEEN_TAKE_END, BENTRY_SEEN_LATE_END -> true;
            default -> false;
        }; }
        boolean isGuardWatchScene() { return isBetween(BWATCH_MASK_POCKET, BWATCH_SEEN_LATE_END); }
        boolean isGuardWatchChoice() { return this == BWATCH_MASK_PICK || this == BWATCH_SEEN_PICK; }
        boolean isGuardWatchEnd() { return switch(this) {
            case BWATCH_MASK_TRACE_END, BWATCH_MASK_STAY_END, BWATCH_MASK_LATE_END,
                    BWATCH_SEEN_JOIN_END, BWATCH_SEEN_STAY_END, BWATCH_SEEN_LATE_END -> true;
            default -> false;
        }; }
        boolean isGuardScoutScene() { return isBetween(BSCOUT_TRACE_FROM, BSCOUT_REAR_LATE_END); }
        boolean isGuardScoutChoice() { return switch(this) {
            case BSCOUT_TRACE_PICK,BSCOUT_BENCH_PICK,BSCOUT_PAIR_PICK,BSCOUT_REAR_PICK -> true;
            default -> false;
        }; }

        boolean isScene26End() {
            return this == ROAD_FOLLOW_END || this == ROAD_LISTEN_END || this == ROAD_MISSED_END;
        }

        boolean isScene27End() {
            return this == HOLD_RELEASE_END || this == HOLD_WATCH_END || this == HOLD_TIMEOUT_END;
        }

        boolean isScene28End() {
            return this == CARGO_FOLLOW_END || this == CARGO_INSPECT_END || this == CARGO_TIMEOUT_END;
        }

        boolean isScene29End() {
            return this == ANVIL_TALK_END || this == ANVIL_LISTEN_END || this == ANVIL_TIMEOUT_END;
        }

        boolean isScene30End() {
            return this == OUTLET_EXIT_END || this == OUTLET_STAY_END || this == OUTLET_TIMEOUT_END;
        }

        boolean isScene31End() {
            return this == PASSAGE_YARD_TRACE_END || this == PASSAGE_YARD_ESCAPE_END || this == PASSAGE_YARD_LATE_END
                    || this == PASSAGE_IN_TRACE_END || this == PASSAGE_IN_CELL_END || this == PASSAGE_IN_LATE_END;
        }

        boolean isScene32End() {
            return this == TRUST_OUT_RISK_END || this == TRUST_OUT_CAUTION_END || this == TRUST_OUT_LATE_END
                    || this == TRUST_IN_RISK_END || this == TRUST_IN_CAUTION_END || this == TRUST_IN_LATE_END;
        }

        boolean isScene33End() {
            return this == CROSS_OUT_TRACE_END || this == CROSS_OUT_HELP_END || this == CROSS_OUT_LATE_END
                    || this == CROSS_IN_TRACE_END || this == CROSS_IN_ROOM_END || this == CROSS_IN_LATE_END;
        }

        boolean isScene34End() { return switch (this) { case LEAD_CART_REAR_END, LEAD_CART_YARD_END, LEAD_CART_LATE_END, LEAD_GUARD_ASK_END, LEAD_GUARD_FOLLOW_END, LEAD_GUARD_LATE_END, LEAD_STAIR_PEEK_END, LEAD_STAIR_BACK_END, LEAD_STAIR_LATE_END, LEAD_CELL_PEEK_END, LEAD_CELL_FOLLOW_END, LEAD_CELL_LATE_END -> true; default -> false; }; }
        boolean isScene35End() { return switch (this) { case TURN_CART_FOLLOW_END, TURN_CART_PEEK_END, TURN_CART_LATE_END, TURN_GUARD_REPORT_END, TURN_GUARD_PAPER_END, TURN_GUARD_LATE_END, TURN_STAIR_ADMIT_END, TURN_STAIR_DENY_END, TURN_STAIR_BACK_END, TURN_STAIR_LATE_END, TURN_CELL_FOLLOW_END, TURN_CELL_INSPECT_END, TURN_CELL_LATE_END -> true; default -> false; }; }
        boolean isScene36End() { return switch(this) { case TRANSFER_CART_CONTENT_END, TRANSFER_CART_GATE_END, TRANSFER_CART_LATE_END, TRANSFER_NOTE_READ_END, TRANSFER_NOTE_DOOR_END, TRANSFER_NOTE_LATE_END, TRANSFER_OFFICE_FOLLOW_END, TRANSFER_OFFICE_READ_END, TRANSFER_OFFICE_LATE_END, TRANSFER_ESCORT_AID_END, TRANSFER_ESCORT_GATE_END, TRANSFER_ESCORT_LATE_END -> true; default -> false; }; }
        boolean isScene37End() { return switch(this) { case DEPART_CART_WORKER_END, DEPART_CART_LANTERN_END, DEPART_CART_LATE_END, DEPART_NOTE_ASK_END, DEPART_NOTE_FOLLOW_END, DEPART_NOTE_LATE_END, DEPART_OFFICE_UP_END, DEPART_OFFICE_SIDE_END, DEPART_OFFICE_LATE_END, DEPART_ELDER_MOVE_END, DEPART_ELDER_LISTEN_END, DEPART_ELDER_LATE_END, DEPART_GATE_ENTER_END, DEPART_GATE_BACK_END, DEPART_GATE_LATE_END -> true; default -> false; }; }
        boolean isFinaleScene() { return isBetween(FINALE_CART_WORKER, FINALE_GATE_LATE_END); }
        boolean isFinaleChoice() { return switch(this) { case FINALE_CART_PICK, FINALE_NOTE_PICK, FINALE_OFFICE_PICK, FINALE_ELDER_PICK, FINALE_GATE_PICK -> true; default -> false; }; }
        boolean isDepartScene() { return isBetween(DEPART_CART_CONTENT, DEPART_GATE_LATE_END); }
        boolean isDepartChoice() { return switch(this) { case DEPART_CART_PICK, DEPART_NOTE_PICK, DEPART_OFFICE_PICK, DEPART_ELDER_PICK, DEPART_GATE_PICK -> true; default -> false; }; }
        boolean isTransferScene() { return isBetween(TRANSFER_CART_FOLLOW, TRANSFER_ESCORT_LATE_END); }
        boolean isTransferChoice() { return this == TRANSFER_CART_PICK || this == TRANSFER_NOTE_PICK || this == TRANSFER_OFFICE_PICK || this == TRANSFER_ESCORT_PICK; }
        boolean isTurnScene() { return isBetween(TURN_CART_REAR, TURN_CELL_LATE_END); }
        boolean isTurnChoice() { return this == TURN_CART_PICK || this == TURN_GUARD_PICK || this == TURN_STAIR_PICK || this == TURN_CELL_PICK; }
        boolean isLeadScene() { return isBetween(LEAD_CART_START, LEAD_CELL_LATE_END); }
        boolean isLeadChoice() { return this == LEAD_CART_PICK || this == LEAD_GUARD_PICK
                || this == LEAD_STAIR_PICK || this == LEAD_CELL_PICK; }

        boolean isCrossScene() { return isBetween(CROSS_OUT_FROM_RISK, CROSS_IN_LATE_END); }
        boolean isCrossChoice() { return this == CROSS_OUT_PICK || this == CROSS_IN_PICK; }

        boolean isTrustScene() { return isBetween(TRUST_OUT_FROM_TRACE, TRUST_IN_LATE_END); }

        boolean isTrustChoice() { return this == TRUST_OUT_PICK || this == TRUST_IN_PICK; }

        boolean isPassageScene() {
            return isBetween(PASSAGE_YARD_FROM, PASSAGE_IN_LATE_END);
        }

        boolean isPassageChoice() {
            return this == PASSAGE_YARD_PICK || this == PASSAGE_IN_PICK;
        }

        boolean isOutletScene() {
            return isBetween(OUTLET_AFTER_TALK, OUTLET_TIMEOUT_END);
        }

        boolean isAnvilScene() {
            return isBetween(ANVIL_FROM_FOLLOW, ANVIL_TIMEOUT_END);
        }

        boolean isCargoScene() {
            return isBetween(CARGO_RELEASE_MOVE, CARGO_TIMEOUT_END);
        }

        boolean isHoldScene() {
            return isBetween(HOLD_RAMP, HOLD_TIMEOUT_END);
        }

        boolean isWarehouseChapter() {
            return isBetween(FIRE_TITLE, SEEN_END);
        }

        private boolean isBetween(Beat first, Beat last) {
            return ordinal() >= first.ordinal() && ordinal() <= last.ordinal();
        }

        boolean isPrologue() {
            return ordinal() < ARRIVAL.ordinal();
        }

        boolean isBeforeDawn() {
            return ordinal() < DAWN.ordinal();
        }
    }

    // Keep dialogue construction out of the large Beat initializer (64 KiB per JVM method).
    // Beat remains the single ordered timeline and the persisted identifier.
    private enum ChapterTwo {
        FIRE_TITLE(Cut.FIRE_FRONT, "불길 속의 창고"),
        FIRE_ARRIVE(Cut.FIRE_ARRIVE, "민우와 철용이 나루 창고에 도착했을 때는 이미 불길이 지붕을 타고 번지고 있었다."),
        FIRE_CALL(Cut.FIRE_ARRIVE, Speaker.CHEOLYONG, Expression.TENSE, "대장님!"),
        FIRE_GREET(Cut.FIRE_ARRIVE, Speaker.HYEONGSEO, Expression.SURPRISED, "철용아! 민우도 같이 왔구나."),
        FIRE_LATE(Cut.FIRE_ARRIVE, "민우가 뒤늦게 창고에 도착했다. 지붕 위로 불길이 번지는 사이, 먼저 도착한 철용이 형서 곁에서 민우를 불렀다."),
        FIRE_LATE_CALL(Cut.FIRE_ARRIVE, Speaker.CHEOLYONG, Expression.TENSE, "민우야! 이제 오는 거야?"),
        FIRE_LATE_REPLY(Cut.FIRE_ARRIVE, Speaker.MINU, Expression.TENSE, "네. 죄송해요. 골목 쪽을 보다가 그만…."),
        FIRE_ASK(Cut.FIRE_CAPTAIN, Speaker.MINU, Expression.TENSE, "대장님! 안에 계신 분들은요?"),
        FIRE_NONE(Cut.FIRE_CAPTAIN, Speaker.HYEONGSEO, Expression.TENSE, "아직 아무도 못 나왔어."),
        FIRE_LOCK(Cut.FIRE_CAPTAIN, Speaker.CHEOLYONG, Expression.SURPRISED, "아직도 문을 안 열어 준다는 겁니까?"),
        FIRE_BLOCK(Cut.FIRE_CAPTAIN, Speaker.HYEONGSEO, Expression.ANGRY, "안에 있는 저놈이 사람들을 문 근처에도 못 오게 하고 있어."),
        FIRE_WHERE(Cut.FIRE_CAPTAIN, Speaker.MINU, Expression.TENSE, "그런데 재이 씨는 어디 있어요?"),
        FIRE_THERE(Cut.FIRE_CAPTAIN, Speaker.HYEONGSEO, Expression.NEUTRAL, "창문 쪽에 있어. 안에 있는 사람들과 계속 이야기를 나누고 있어."),
        FIRE_STEP(Cut.FIRE_WINDOW, "민우가 창고 옆으로 돌아가자 높은 창문 아래에서 등불을 들고 있는 재이가 보였다."),
        FIRE_JAEI(Cut.FIRE_WINDOW, Speaker.MINU, Expression.TENSE, "재이 씨!"),
        FIRE_BACK(Cut.FIRE_WINDOW, Speaker.JAEI, Expression.SURPRISED, "민우 씨! 돌아오셨네요!"),
        FIRE_HURT(Cut.FIRE_WINDOW, Speaker.MINU, Expression.TENSE, "괜찮아요? 다친 데는 없어요?"),
        FIRE_SMOKE(Cut.FIRE_WINDOW, Speaker.JAEI, Expression.TENSE, "저는 괜찮아요. 그런데 안에 연기가 점점 많아지고 있어요."),
        FIRE_COUGH(Cut.FIRE_WINDOW, "창문 안쪽에서 아이가 콜록거리며 기침을 했다."),
        FIRE_SOOTHE(Cut.FIRE_WINDOW, Speaker.VILLAGER_MOTHER, Expression.TENSE, "괜찮아. 조금만 참자. 응?"),
        FIRE_HEAR(Cut.FIRE_WINDOW, Speaker.MINU, Expression.TENSE, "저기요! 제 목소리 들리세요?"),
        FIRE_NAME(Cut.FIRE_WINDOW, Speaker.VILLAGER_MOTHER, Expression.SURPRISED, "어머, 민우 씨!"),
        FIRE_BABY(Cut.FIRE_WINDOW, Speaker.MINU, Expression.TENSE, "아이를 먼저 창문으로 내보내 주세요. 제가 받을게요."),
        FIRE_AFRAID(Cut.FIRE_WINDOW, Speaker.VILLAGER_MOTHER, Expression.TENSE, "그래도 될까요?"),
        FIRE_PROMISE(Cut.FIRE_WINDOW, Speaker.MINU, Expression.NEUTRAL, "네. 걱정하지 마세요."),
        FIRE_OFFER(Cut.FIRE_WINDOW, Speaker.JAEI, Expression.TENSE, "제가 같이 받을게요."),
        FIRE_PALM(Cut.FIRE_WINDOW, Speaker.MINU, Expression.NEUTRAL, "재이 씨는 손을 다쳤잖아요. 제가 받을 테니까 등불 좀 비춰 주세요."),
        FIRE_LIGHT(Cut.FIRE_WINDOW, Speaker.JAEI, Expression.NEUTRAL, "네. 조심하세요."),
        FIRE_LOWER(Cut.FIRE_LOWER, "주민이 아이를 창턱 너머로 조심스럽게 내렸다. 민우는 두 팔을 뻗었다."),
        FIRE_CATCH(Cut.FIRE_SAFE, "작은 몸이 품에 쏙 들어왔다. 민우는 아이를 가슴에 꼭 안았다."),
        FIRE_CHECK(Cut.FIRE_SAFE, Speaker.FERRY_WIFE, Expression.TENSE, "우리 아이… 괜찮아요?"),
        FIRE_OK(Cut.FIRE_SAFE, Speaker.MINU, Expression.NEUTRAL, "네. 괜찮아요."),
        FIRE_GUARD(Cut.FIRE_SAFE, Speaker.JAEI, Expression.TENSE, "저쪽에 계신 경비대원 아저씨를 불러올게요."),
        FIRE_PLEASE(Cut.FIRE_SAFE, Speaker.MINU, Expression.TENSE, "네. 부탁해요."),
        FIRE_HANDOFF(Cut.FIRE_HANDOFF, "재이가 근처에 있던 경비대원을 불렀다. 경비대원은 민우에게서 아이를 건네받고 창고에서 멀리 떨어진 곳으로 이동했다."),
        FIRE_THANKS(Cut.FIRE_WHISPER, Speaker.FERRY_WIFE, Expression.TENSE, "정말 고마워요. 우리 아이까지 구해 주시고…."),
        FIRE_OTHERS(Cut.FIRE_WHISPER, Speaker.MINU, Expression.TENSE, "아직 안에 계신 분들도 나오셔야죠. 어떻게든 문을 열어야 하는데…."),
        FIRE_ARGUE(Cut.FIRE_BAR, "창고 안에서는 한 주민이 연기를 피해 몸을 낮추고 있다가 참다못해 문 앞으로 나섰다."),
        FIRE_SHOUT(Cut.FIRE_BAR, Speaker.INSIDE_VILLAGER, Expression.ANGRY, "이러다 우리 다 죽겠소! 당장 문을 여시오!"),
        FIRE_BANDITS(Cut.FIRE_BAR, Speaker.BLACK_CLOAK, Expression.ANGRY, "밖에 도적들이 기다리고 있다고 몇 번을 말해야 알아듣겠소!"),
        FIRE_ANGRY(Cut.FIRE_BAR, Speaker.INSIDE_VILLAGER, Expression.ANGRY, "도적이고 뭐고 여기 있다간 불에 타 죽게 생겼잖소!"),
        FIRE_RISE(Cut.FIRE_BAR, "다른 주민들도 하나둘 자리에서 일어나기 시작했다."),
        FIRE_WAIT(Cut.FIRE_BAR, Speaker.BLACK_CLOAK, Expression.TENSE, "조금만 기다리시오! 곧 우리 경비대가 도착할 거요!"),
        FIRE_WHEN(Cut.FIRE_BAR, Speaker.INSIDE_VILLAGER, Expression.ANGRY, "도대체 언제 온다는 거요!"),
        FIRE_SILENT(Cut.FIRE_BAR, "남자는 대답하지 못한 채 창문 쪽을 바라봤다."),
        FIRE_WHISPER(Cut.FIRE_WHISPER, "남자가 다시 주민들과 실랑이를 벌이는 사이, 나루지기 아내가 창문 가까이 다가와 목소리를 낮췄다."),
        FIRE_MANBOK(Cut.FIRE_WHISPER, Speaker.FERRY_WIFE, Expression.TENSE, "민우 씨. 그런데 만복 어르신은 무사하신가요?"),
        FIRE_WHY(Cut.FIRE_WHISPER, Speaker.MINU, Expression.NEUTRAL, "제가 나오기 전에는 대장간에 계셨어요. 그런데 그건 왜요?"),
        FIRE_SEARCH(Cut.FIRE_WHISPER, Speaker.FERRY_WIFE, Expression.TENSE, "아까부터 저 사람이 계속 만복 어르신을 찾고 있어요."),
        FIRE_STILL(Cut.FIRE_WHISPER, Speaker.MINU, Expression.SURPRISED, "아직도요?"),
        FIRE_OUTSIDE(Cut.FIRE_WHISPER, Speaker.FERRY_WIFE, Expression.TENSE, "불이 난 뒤에도 몇 번이나 창밖을 확인하더라고요."),
        FIRE_PAUSE(Cut.FIRE_WHISPER, Speaker.MINU, Expression.TENSE, "……."),
        FIRE_KEY(Cut.KEY_OLD, "민우는 대장간에서 만복이 보여 줬던 낡은 열쇠를 떠올렸다."),
        FIRE_WANT(Cut.FIRE_WHISPER, Speaker.MINU, Expression.TENSE, "도대체 만복 아저씨한테 뭘 원하는 거지?"),
        FIRE_PLAN(Cut.FIRE_WHISPER, Speaker.FERRY_WIFE, Expression.TENSE, "저 사람이 문 앞에서 잠깐만 비켜 줘도 제가 빗장을 풀 수 있을 텐데…."),
        FIRE_CRASH(Cut.FIRE_CRASH, "쿵!"),
        FIRE_FLAMES(Cut.FIRE_CRASH, "창고 안쪽에 쌓여 있던 짐이 무너졌다. 불길이 조금씩 주민들이 있는 곳으로 번지고 있었다."),
        FIRE_HURRY(Cut.FIRE_WHISPER, Speaker.JAEI, Expression.TENSE, "민우 씨, 더는 기다리기 어려울 것 같아요."),
        FIRE_THINK(Cut.FIRE_WHISPER, Speaker.MINU, Expression.TENSE, "저 사람만 문 앞에서 떨어뜨려 놓으면 되는데…."),
        FIRE_IDEA(Cut.FIRE_WHISPER, "민우에게 두 가지 생각이 떠올랐다. 만복이 도착했다고 속이면 남자가 창문으로 다가올지도 모른다."),
        FIRE_TRUTH(Cut.FIRE_WHISPER, "아니면 남자가 경비대원을 사칭하고 있다는 사실을 주민들에게 직접 알릴 수도 있다."),
        FIRE_CHOICE(Cut.FIRE_WHISPER, "한 번 입을 열면 남자는 민우가 창밖에 있다는 걸 알게 된다. 놈을 속일 기회는 한 번뿐이다."),
        FIRE_LURE(Cut.FIRE_WHISPER, Speaker.MINU, Expression.TENSE, "제가 저 사람을 불러낼게요. 문 앞에서 비키면 바로 빗장을 풀어 주세요."),
        FIRE_BAIT(Cut.FIRE_WHISPER, Speaker.MINU, Expression.TENSE, "만복 아저씨를 모셔 왔어요! 창가로 와 보세요!"),
        FIRE_TURN(Cut.FIRE_LOOK, "검은 외투의 남자가 창문으로 다가와 고개를 내밀었다."),
        FIRE_DOUBT(Cut.FIRE_LOOK, Speaker.BLACK_CLOAK, Expression.TENSE, "어르신은 어디 계시지? 왜 너만 보이는 거냐?"),
        FIRE_GLANCE(Cut.FIRE_DISTRACT, "남자가 문 쪽으로 고개를 돌리려 했다. 그 뒤로 나루지기 아내가 빗장에 손을 뻗었다."),
        FIRE_LURE_TEST(Cut.FIRE_DISTRACT, "눈금이 금빛에 닿을 때 불러 세우세요"),
        FIRE_POINT(Cut.FIRE_LOOK, Speaker.MINU, Expression.TENSE, "저기요! 저 처마 밑에 계시잖아요!"),
        FIRE_CLUE(Cut.FIRE_LOOK, Speaker.BLACK_CLOAK, Expression.TENSE, "어르신한테 물어봐라. 그 열쇠로 서랍이 안 열리면 어디를 손봐야 하는지!"),
        FIRE_UNBAR(Cut.FIRE_DISTRACT_SUCCESS, "남자가 빗속을 내다보는 사이, 나루지기 아내가 두 손으로 빗장을 들어 올렸다."),
        FIRE_RELEASE(Cut.FIRE_PUSH, "빗장이 바닥에 떨어지는 소리가 났다. 민우가 문 앞으로 달려가 철용과 함께 문짝을 들어 올리며 밀었다."),
        FIRE_SECRET(Cut.FIRE_OPEN, "문이 활짝 열렸다. 쏟아져 나오는 사람들 사이에서 민우는 남자의 말을 곱씹었다. 아직 서랍을 열지 못한 걸까?"),
        FIRE_CAUGHT(Cut.FIRE_DISTRACT_CAUGHT, "민우가 미처 남자의 시선을 붙잡기도 전에 남자가 뒤를 돌아봤다."),
        FIRE_STOP(Cut.FIRE_DISTRACT_CAUGHT, Speaker.BLACK_CLOAK, Expression.ANGRY, "거기! 그 손 놓으시오!"),
        FIRE_SLIP(Cut.FIRE_GAP, "놀란 나루지기 아내가 손을 놓쳤다. 빗장이 바닥에 떨어졌다. 밖에서 철용이 문을 밀었지만 한쪽 문짝만 겨우 열렸다."),
        FIRE_NARROW(Cut.FIRE_GAP, "민우가 나루지기 아내의 손을 잡아끌었다. 한 사람씩 겨우 빠져나올 틈이었다."),
        FIRE_EXPOSE(Cut.FIRE_WHISPER, Speaker.MINU, Expression.TENSE, "안에 계신 분들, 제 말 좀 들어 보세요! 저 사람, 경비대원 철용 아저씨가 아니에요!"),
        FIRE_PROOF(Cut.FIRE_WHISPER, Speaker.FERRY_WIFE, Expression.TENSE, "맞아요! 재이가 진짜 철용 씨를 데려왔어요. 제가 이 창문으로 직접 봤어요!"),
        FIRE_DENY(Cut.FIRE_BAR, Speaker.BLACK_CLOAK, Expression.ANGRY, "저 여자도 한패요! 속지 마시오!"),
        FIRE_STAND(Cut.FIRE_RALLY, Speaker.INSIDE_VILLAGER, Expression.ANGRY, "그럼 당신은 왜 불이 나도 우릴 못 나가게 하는 거요? 이봐요, 다들 이리 와서 좀 도와주시오!"),
        FIRE_LIFT(Cut.FIRE_RALLY, "주민들이 남자를 에워쌌다. 그 틈에 나루지기 아내와 한 주민이 빗장을 들어 올렸다."),
        FIRE_STUCK(Cut.FIRE_RALLY, Speaker.INSIDE_VILLAGER, Expression.TENSE, "빗장은 뺐는데 문이 바닥에 걸렸소! 우린 안에서 당길 테니 밖에서 밀어 주시오!"),
        FIRE_RUN(Cut.FIRE_PUSH, "민우가 창가에서 문 앞으로 달려갔다. 철용이 오른쪽 문짝을 살짝 들어 올렸다."),
        FIRE_TOGETHER(Cut.FIRE_PUSH, Speaker.CHEOLYONG, Expression.TENSE, "민우야, 지금이야! 같이 밀어!"),
        FIRE_PUSH_TEST(Cut.FIRE_PUSH, "연달아 눌러 문을 미세요"),
        FIRE_WIDE(Cut.FIRE_OPEN, "덜컥! 문짝이 문턱을 넘어가며 활짝 열렸다. 주민들이 서로를 부축하며 밖으로 뛰어나왔다."),
        FIRE_TRUST(Cut.FIRE_OPEN, Speaker.INSIDE_VILLAGER, Expression.NEUTRAL, "아까는 내가 자네 말을 안 믿었지. 미안하네. 이제부턴 우리도 돕겠네."),
        FIRE_CATCH_DOOR(Cut.FIRE_GAP, "문이 열리려는 순간 미끄러진 민우가 가까스로 균형을 잡았다. 철용이 문짝을 받쳐 좁은 틈을 유지했다."),
        FIRE_BRACE(Cut.FIRE_GAP, Speaker.CHEOLYONG, Expression.TENSE, "내가 문을 붙들고 있을게! 열린 쪽으로 한 분씩 나오세요!"),
        FIRE_QUEUE(Cut.FIRE_GAP, "철용이 한쪽 문을 붙드는 동안 민우는 좁은 틈으로 나오는 주민들을 한 명씩 부축했다."),

        ESCORT_FAMILY(Cut.ESCORT_FAMILY, "창고를 빠져나온 주민들이 돌담 아래로 모였다. 나루지기 아내는 경비대원에게서 아이를 돌려받아 품에 꼭 안았다."),
        ESCORT_BABY(Cut.ESCORT_FAMILY, Speaker.FERRY_WIFE, Expression.SAD, "아이고, 우리 아가…. 많이 놀랐지?"),
        ESCORT_CHECK(Cut.ESCORT_FAMILY, Speaker.JAEI, Expression.TENSE, "아주머니, 어디 다치신 데는 없으세요?"),
        ESCORT_SAFE(Cut.ESCORT_FAMILY, Speaker.FERRY_WIFE, Expression.NEUTRAL, "그래. 난 괜찮아. 너희 덕분에 우리 둘 다 살았구나."),
        ESCORT_FATHER(Cut.ESCORT_FAMILY, Speaker.MINU, Expression.NEUTRAL, "아이 아버지께서도 걱정하고 계실 거예요. 얼른 가 보세요."),
        ESCORT_THANK(Cut.ESCORT_FAMILY, Speaker.FERRY_WIFE, Expression.NEUTRAL, "그래야겠어요. 정말 고마워요."),
        ESCORT_LOOK(Cut.ESCORT_FAMILY, "아이를 안고 일어서려던 나루지기 아내가 문득 창고 쪽을 돌아봤다."),
        ESCORT_ASK(Cut.ESCORT_FAMILY, Speaker.FERRY_WIFE, Expression.SURPRISED, "그런데 그 사람은요?"),
        ESCORT_WHO(Cut.ESCORT_FAMILY, Speaker.MINU, Expression.NEUTRAL, "누구요?"),
        ESCORT_REMIND(Cut.ESCORT_FAMILY, Speaker.FERRY_WIFE, Expression.TENSE, "우리한테 문을 열지 못하게 했던 그 사람이요."),
        ESCORT_SPOT(Cut.ESCORT_CROWD, "민우는 창문에서 자신을 내려다보던 남자를 떠올렸다. 주민들 사이로 익숙한 검은 외투가 보였다."),
        ESCORT_SEE(Cut.ESCORT_CROWD, Speaker.MINU, Expression.SURPRISED, "저기 있다!"),
        ESCORT_CALL(Cut.ESCORT_CROWD, Speaker.MINU, Expression.TENSE, "아저씨! 저 사람이에요!"),
        ESCORT_INTERCEPT(Cut.ESCORT_SLEEVE, "아까 민우에게 도움을 약속했던 주민이 사람들 틈에서 빠져나가던 남자의 검은 외투를 붙잡았다."),
        ESCORT_SLIP(Cut.ESCORT_SLEEVE, Speaker.INSIDE_VILLAGER, Expression.ANGRY, "어딜 그렇게 슬그머니 빠져나가려고 하시오?"),
        ESCORT_LET_GO(Cut.ESCORT_SLEEVE, Speaker.BLACK_CLOAK, Expression.SURPRISED, "이거 놓으시오!"),
        ESCORT_ACCUSE(Cut.ESCORT_SLEEVE, Speaker.INSIDE_VILLAGER, Expression.ANGRY, "여기요! 이자가 우리를 가둬 둔 놈이오!"),
        ESCORT_RUN(Cut.ESCORT_ALLEY, "좁은 문틈으로 주민들을 부축해 나오느라 정신이 없던 사이, 검은 외투의 남자는 이미 창고 옆 골목으로 향하고 있었다."),
        ESCORT_POINT(Cut.ESCORT_ALLEY, Speaker.JAEI, Expression.SURPRISED, "민우 씨! 저기요!"),
        ESCORT_RECOGNIZE(Cut.ESCORT_ALLEY, Speaker.MINU, Expression.SURPRISED, "저 사람……!"),
        ESCORT_SHOUT(Cut.ESCORT_ALLEY, Speaker.JAEI, Expression.TENSE, "아저씨! 저 사람이 도망가요!"),
        ESCORT_GRAB(Cut.ESCORT_GRAB, "철용이 달려가 남자의 어깨를 붙잡았다. 남자가 몸을 비틀자 철용이 팔을 등 뒤로 꺾었다."),
        ESCORT_STILL(Cut.ESCORT_GRAB, Speaker.CHEOLYONG, Expression.ANGRY, "가만히 있어!"),
        ESCORT_FACE(Cut.ESCORT_REVEAL, "몸부림치던 남자가 고개를 들었다. 불빛 아래로 그동안 그늘에 가려져 있던 얼굴이 드러났다."),
        ESCORT_CLAIM(Cut.ESCORT_REVEAL, Speaker.PRISONER, Expression.ANGRY, "이거 놔! 난 동문 경비대 소속이야!"),
        ESCORT_NAME(Cut.ESCORT_REVEAL, Speaker.CHEOLYONG, Expression.NEUTRAL, "그래? 이름이 뭔데?"),
        ESCORT_LIE(Cut.ESCORT_REVEAL, Speaker.PRISONER, Expression.ANGRY, "철용이다! 당장 놓지 못해?"),
        ESCORT_PAUSE(Cut.ESCORT_REVEAL, "철용은 잠시 어이가 없다는 듯 남자를 바라봤다."),
        ESCORT_JOKE(Cut.ESCORT_REVEAL, Speaker.CHEOLYONG, Expression.NEUTRAL, "거참, 이름 한번 잘 골랐네."),
        ESCORT_WHAT(Cut.ESCORT_REVEAL, Speaker.PRISONER, Expression.TENSE, "……뭐?"),
        ESCORT_REAL(Cut.ESCORT_REVEAL, Speaker.CHEOLYONG, Expression.ANGRY, "내가 철용이다. 이 자식아."),
        ESCORT_SHOCK(Cut.ESCORT_REVEAL, "남자의 얼굴이 굳어졌다."),
        ESCORT_WALL(Cut.ESCORT_WALL, "철용이 남자를 돌담 앞으로 데려가 두 손을 등 뒤로 묶었다. 형서가 남자 앞으로 다가섰다."),
        ESCORT_CAPTAIN(Cut.ESCORT_WALL, Speaker.HYEONGSEO, Expression.NEUTRAL, "내가 동문 경비대장 형서다."),
        ESCORT_QUIET(Cut.ESCORT_WALL, Speaker.PRISONER, Expression.TENSE, "……."),
        ESCORT_CHARGE(Cut.ESCORT_WALL, Speaker.HYEONGSEO, Expression.ANGRY, "경비대원을 사칭한 것도 모자라 주민들을 불타는 창고에 가둬 둬?"),
        ESCORT_DENY(Cut.ESCORT_WALL, Speaker.PRISONER, Expression.TENSE, "불은 내가 지른 게 아니오!"),
        ESCORT_ASK_FIRE(Cut.ESCORT_WALL, Speaker.HYEONGSEO, Expression.NEUTRAL, "그럼 누가 질렀지?"),
        ESCORT_UNKNOWN(Cut.ESCORT_WALL, Speaker.PRISONER, Expression.TENSE, "그건 나도 모르오."),
        ESCORT_BLOCK(Cut.ESCORT_WALL, Speaker.HYEONGSEO, Expression.ANGRY, "불이 난 걸 알면서도 문을 못 열게 한 이유는 뭐야?"),
        ESCORT_NO_REPLY(Cut.ESCORT_WALL, Speaker.PRISONER, Expression.TENSE, "……."),
        ESCORT_PRESS(Cut.ESCORT_WALL, Speaker.CHEOLYONG, Expression.ANGRY, "대장님이 물어보시잖아!"),
        ESCORT_SILENCE(Cut.ESCORT_WALL, "남자는 입을 굳게 다문 채 고개를 숙였다."),
        ESCORT_KEY(Cut.ESCORT_WALL, Speaker.MINU, Expression.TENSE, "아까 저한테 물어보셨잖아요."),
        ESCORT_IGNORE(Cut.ESCORT_WALL, Speaker.PRISONER, Expression.TENSE, "……."),
        ESCORT_DRAWER(Cut.ESCORT_WALL, Speaker.MINU, Expression.NEUTRAL, "열쇠로 서랍이 안 열리면 어디를 손봐야 하냐고요."),
        ESCORT_SURPRISE(Cut.ESCORT_WALL, Speaker.HYEONGSEO, Expression.SURPRISED, "열쇠?"),
        ESCORT_MANBOK(Cut.ESCORT_WALL, Speaker.MINU, Expression.TENSE, "네. 만복 아저씨가 만드신 열쇠를 말하는 것 같았어요."),
        ESCORT_GLARE(Cut.ESCORT_GLARE, "남자가 고개를 들어 민우를 노려봤다."),
        ESCORT_HUSH(Cut.ESCORT_GLARE, Speaker.PRISONER, Expression.ANGRY, "쓸데없는 소리 하지 마라."),
        ESCORT_NOTICE(Cut.ESCORT_GLARE, Speaker.HYEONGSEO, Expression.TENSE, "……열쇠 얘기가 나오니까 말을 하는군."),
        ESCORT_CRASH(Cut.ESCORT_SPARKS, "그때였다. 우지끈!"),
        ESCORT_SPARKS(Cut.ESCORT_SPARKS, "창고 지붕 한쪽이 무너졌다. 안에서 타던 마른 짐의 불씨가 강바람을 타고 옆집 처마 밑으로 날아갔다."),
        ESCORT_WARNING(Cut.ESCORT_WARNING, Speaker.WATCHMAN, Expression.TENSE, "대장님! 옆집 처마 안쪽에도 불이 옮겨붙었습니다!"),
        ESCORT_STARTLE(Cut.ESCORT_WARNING, Speaker.HYEONGSEO, Expression.SURPRISED, "뭐?"),
        ESCORT_SPREAD(Cut.ESCORT_WARNING, Speaker.WATCHMAN, Expression.TENSE, "이대로 두면 다른 집들까지 번질 것 같습니다!"),
        ESCORT_GATHER(Cut.ESCORT_WARNING, Speaker.HYEONGSEO, Expression.TENSE, "철용아, 남은 대원들 데리고 와. 주민들부터 더 멀리 대피시켜야겠어."),
        ESCORT_PRISONER(Cut.ESCORT_WARNING, Speaker.CHEOLYONG, Expression.NEUTRAL, "알겠습니다. 그런데 이놈은 어떻게 할까요?"),
        ESCORT_POST(Cut.ESCORT_WARNING, Speaker.HYEONGSEO, Expression.NEUTRAL, "일단 초소로 데려가서 묶어 둬. 불부터 끄고 심문하겠다."),
        ESCORT_TWO(Cut.ESCORT_ORDER, "형서는 근처에 있던 경비대원 두 명을 불렀다."),
        ESCORT_ORDER(Cut.ESCORT_ORDER, Speaker.HYEONGSEO, Expression.NEUTRAL, "두 사람은 이자를 동문 초소로 데려가. 절대 눈을 떼지 말고."),
        ESCORT_YES(Cut.ESCORT_ORDER, Speaker.WATCHMAN, Expression.NEUTRAL, "알겠습니다!"),
        ESCORT_LEAVE(Cut.ESCORT_STAIRS, "두 대원이 남자를 일으켜 세워 창고 옆 돌계단으로 데려갔다. 민우가 형서를 따라가려고 몸을 돌리던 순간이었다."),
        ESCORT_THREE(Cut.ESCORT_RAIL, "똑. 똑. 똑."),
        ESCORT_ALERT(Cut.ESCORT_TURN, Speaker.MINU, Expression.SURPRISED, "……!"),
        ESCORT_LISTEN(Cut.ESCORT_TURN, "어디선가 들어 본 소리였다. 민우는 걸음을 멈추고 뒤를 돌아봤다."),
        ESCORT_HAND(Cut.ESCORT_RAIL, "남자의 등 뒤로 묶인 두 손이 보였다. 손가락 끝이 나무 난간에서 막 떨어지고 있었다."),
        ESCORT_RECALL(Cut.CLOAK_TAP, Speaker.MINU, Expression.TENSE, "아까도 저 사람이 창고 창턱을 세 번 두드렸어. 그때는 분명…."),
        ESCORT_ECHO(Cut.SIGNAL_STEPS, "똑. 똑."),
        ESCORT_MEMORY(Cut.SIGNAL_HAT, Speaker.MINU, Expression.TENSE, "누군가 대답했었어."),
        ESCORT_NOW(Cut.ESCORT_STAIRS, "민우는 다시 돌계단 쪽으로 귀를 기울였다."),
        ESCORT_TWO_TAPS(Cut.ESCORT_SHEATH, "똑. 똑."),
        ESCORT_DOUBT(Cut.ESCORT_TURN, Speaker.MINU, Expression.SURPRISED, "……설마."),
        ESCORT_REPLY(Cut.ESCORT_SHEATH, "잘못 들은 게 아니었다. 오른쪽에 선 경비대원이 허리춤에 찬 칼집을 손가락으로 두드렸다."),
        ESCORT_COUNT(Cut.ESCORT_STAIRS, "검은 외투의 남자가 세 번. 그를 데려가던 경비대원이 두 번."),
        ESCORT_ALLY(Cut.ESCORT_TURN, Speaker.MINU, Expression.TENSE, "저 사람도 한패인 거야?"),
        ESCORT_AROUND(Cut.ESCORT_FORK, "민우는 급히 주변을 둘러봤다. 형서와 철용은 불이 옮겨붙은 집으로 달려가고 있었다."),
        ESCORT_ALONE(Cut.ESCORT_FORK, "재이도 주민들을 따라 골목 안쪽으로 들어간 뒤였다. 두 대원과 검은 외투의 남자는 벌써 계단 중간까지 내려갔다."),
        ESCORT_WORRY(Cut.ESCORT_TURN, Speaker.MINU, Expression.TENSE, "어떡하지……."),
        ESCORT_WARN(Cut.ESCORT_FORK, "지금 형서에게 알리면 수상한 대원을 붙잡을 수 있을지도 모른다. 하지만 형서를 데리러 다녀오는 사이 세 사람은 골목 너머로 사라질 것이다."),
        ESCORT_FOLLOW(Cut.ESCORT_FORK, "몰래 뒤따라가면 저들이 무슨 일을 꾸미는지 알아낼 수 있다. 다만 들키더라도 도와줄 사람은 없다."),
        ESCORT_CHOICE(Cut.ESCORT_FORK, "세 사람이 곧 골목으로 들어간다. 지금 결정해야 한다."),
        ESCORT_REPORT(Cut.ESCORT_REPORT, Speaker.MINU, Expression.TENSE, "대장님! 방금 그 남자가 난간을 세 번 두드렸는데, 옆에 있던 대원이 칼집을 두 번 두드렸어요!"),
        ESCORT_REPORT_WHICH(Cut.ESCORT_REPORT, Speaker.HYEONGSEO, Expression.SURPRISED, "어느 쪽에 있던 대원이야?"),
        ESCORT_REPORT_RIGHT(Cut.ESCORT_REPORT, Speaker.MINU, Expression.TENSE, "오른쪽이요. 아까 창고에서도 저 남자가 밀짚모자 쓴 사람하고 똑같은 신호를 주고받았어요."),
        ESCORT_REPORT_END(Cut.ESCORT_REPORT, Speaker.HYEONGSEO, Expression.TENSE, "목소리 낮춰. 그 대원이 누구였는지 나랑 같이 확인하자."),
        ESCORT_TRAIL(Cut.ESCORT_TRAIL, "민우는 세 사람이 모퉁이를 돌자마자 계단을 내려갔다. 골목 어귀에서 걸음을 늦추고 돌담 뒤로 몸을 숨겼다."),
        ESCORT_TRAIL_END(Cut.ESCORT_TRAIL, "앞서가던 대원들이 멈춰 섰다. 오른쪽 대원이 고개를 돌리자 민우는 숨을 죽였다."),
        ESCORT_MISSED(Cut.ESCORT_EMPTY, "민우가 망설이는 사이 마지막 한 사람마저 모퉁이 너머로 사라졌다. 계단 아래엔 아무도 없었다."),
        ESCORT_LATE(Cut.ESCORT_LATE, "민우는 뒤늦게 형서에게 달려가 난간과 칼집을 두드리던 소리를 이야기했다."),
        ESCORT_LATE_ASK(Cut.ESCORT_LATE, Speaker.HYEONGSEO, Expression.TENSE, "칼집을 두드린 대원, 얼굴은 봤어?"),
        ESCORT_LATE_END(Cut.ESCORT_LATE, Speaker.MINU, Expression.TENSE, "오른쪽에 있었다는 건 기억나는데… 뒷모습만 봐서 얼굴은 모르겠어요."),

        // 16-1~3. 형서에게 바로 알렸다.
        ALLEY_HANDOFF(Cut.ALLEY_HANDOFF, Speaker.HYEONGSEO, Expression.TENSE, "철용아, 여기 좀 맡아 줘. 난 잠깐 동문 초소에 다녀와야겠어."),
        ALLEY_ASK(Cut.ALLEY_HANDOFF, Speaker.CHEOLYONG, Expression.SURPRISED, "지금요? 무슨 일이라도 생겼습니까?"),
        ALLEY_SUSPECT(Cut.ALLEY_HANDOFF, Speaker.HYEONGSEO, Expression.TENSE, "아까 그 남자를 데려간 대원 중에 수상한 녀석이 있어."),
        ALLEY_ACCEPT(Cut.ALLEY_HANDOFF, Speaker.CHEOLYONG, Expression.TENSE, "알겠습니다. 여긴 제가 맡겠습니다."),
        ALLEY_DESCEND(Cut.ALLEY_CORNER, "돌계단을 내려간 형서와 민우는 골목 모퉁이에서 걸음을 멈췄다."),
        ALLEY_BLOCKED(Cut.ALLEY_CORNER, "골목 끝에 짐수레가 비스듬히 길을 막고 있었다. 대원 한 명이 수레를 옮기려고 애쓰고 있었다."),
        ALLEY_FOUND(Cut.ALLEY_CORNER, Speaker.MINU, Expression.SURPRISED, "대장님, 저기 있어요!"),
        ALLEY_WHICH(Cut.ALLEY_CORNER, Speaker.HYEONGSEO, Expression.TENSE, "어느 쪽이었어?"),
        ALLEY_IDENTIFY(Cut.ALLEY_CORNER, Speaker.MINU, Expression.TENSE, "지금 저 남자 옆에 서 있는 사람이요."),
        ALLEY_REACH(Cut.ALLEY_KNOT, "형서가 대원의 얼굴을 확인하려고 몸을 조금 내밀었다. 그때 대원이 검은 외투의 남자 등 뒤로 손을 뻗었다."),
        ALLEY_UNTIE(Cut.ALLEY_KNOT, Speaker.MINU, Expression.SURPRISED, "저 사람… 밧줄을 풀어 주려는 거 아니에요?"),
        ALLEY_INTERRUPT(Cut.ALLEY_FACE, "형서가 골목 모퉁이에서 걸어 나오자 대원이 황급히 손을 거뒀다."),
        ALLEY_HALT(Cut.ALLEY_FACE, Speaker.HYEONGSEO, Expression.ANGRY, "거기서 뭐 하는 거야?"),
        ALLEY_ALARM(Cut.ALLEY_FACE, Speaker.RIGHT_GUARD, Expression.SURPRISED, "대, 대장님?"),
        ALLEY_QUESTION(Cut.ALLEY_FACE, Speaker.HYEONGSEO, Expression.TENSE, "방금 그 손으로 뭘 하려고 했냐고."),
        ALLEY_EXCUSE(Cut.ALLEY_FACE, Speaker.RIGHT_GUARD, Expression.TENSE, "밧줄이 느슨해진 것 같아서 다시 묶으려고 했습니다."),
        ALLEY_CHECK(Cut.ALLEY_FACE, Speaker.HYEONGSEO, Expression.NEUTRAL, "그래? 그럼 어디 한번 보자."),
        ALLEY_LOOSE(Cut.ALLEY_ROPE, "형서가 남자의 손목을 살펴봤다. 단단히 묶어 두었던 매듭이 절반쯤 풀려 있었다."),
        ALLEY_DISARM(Cut.ALLEY_FACE, Speaker.HYEONGSEO, Expression.ANGRY, "칼 내려놔."),
        ALLEY_DISTRACT(Cut.ALLEY_DETAILS, "대원이 칼을 내려놓으려 몸을 숙였다. 그 순간 대원의 허리춤에서 작은 주머니가 흔들리고, 남자의 등 뒤에서 밧줄이 스르르 미끄러졌다."),
        SEARCH_CHOICE(Cut.ALLEY_DETAILS, "두 사람이 동시에 움직였다. 민우가 먼저 확인할 수 있는 건 한쪽뿐이다."),

        // 16-4~6. 민우 혼자 뒤따라갔다.
        ALLEY_HIDE(Cut.ALLEY_HIDE, "민우는 돌담에 등을 바짝 붙이고 손으로 입을 막았다."),
        ALLEY_TURN(Cut.ALLEY_CART, "오른쪽 대원이 한동안 뒤를 살폈다. 그사이 왼쪽 대원은 골목을 막고 있는 짐수레를 붙잡았다."),
        ALLEY_COMPLAIN(Cut.ALLEY_PAIR, Speaker.LEFT_GUARD, Expression.TENSE, "이거 누가 길 한가운데다 이렇게 놔둔 거야?"),
        ALLEY_MOVE_CART(Cut.ALLEY_PAIR, Speaker.RIGHT_GUARD, Expression.NEUTRAL, "내가 이자를 보고 있을 테니 수레 좀 치워 줘."),
        ALLEY_WAIT(Cut.ALLEY_PAIR, Speaker.LEFT_GUARD, Expression.NEUTRAL, "그래. 잠깐만 기다려."),
        ALLEY_NOISE(Cut.ALLEY_PAIR, "왼쪽 대원이 수레 앞쪽으로 돌아갔다. 나무 바퀴가 바닥에 끌리는 소리가 골목에 울렸다."),
        ALLEY_WHISPER(Cut.ALLEY_KNOT, "오른쪽 대원이 남자의 손목을 묶은 밧줄에 손을 대며 속삭였다."),
        ALLEY_ESCAPE(Cut.ALLEY_KNOT, Speaker.RIGHT_GUARD, Expression.TENSE, "지금 풀어 줄 테니까 뒤쪽 골목으로 빠져나가."),
        ALLEY_LEAVE(Cut.ALLEY_KNOT, Speaker.PRISONER, Expression.NEUTRAL, "놔둬."),
        ALLEY_WHAT(Cut.ALLEY_KNOT, Speaker.RIGHT_GUARD, Expression.SURPRISED, "뭐?"),
        ALLEY_INSIDE(Cut.ALLEY_KNOT, Speaker.PRISONER, Expression.TENSE, "여기서 도망치면 내가 무슨 수로 초소 안에 들어가?"),
        ALLEY_STILL(Cut.ALLEY_KNOT, Speaker.RIGHT_GUARD, Expression.TENSE, "설마 아직도 그걸 찾을 생각이야?"),
        ALLEY_SEND(Cut.ALLEY_KNOT, Speaker.PRISONER, Expression.NEUTRAL, "초소에 도착하면 저 녀석부터 내보내."),
        ALLEY_SHOCK(Cut.ALLEY_LISTEN, Speaker.MINU, Expression.SURPRISED, "도망치려는 게 아니었어?"),
        ALLEY_GOAL(Cut.ALLEY_LISTEN, Speaker.MINU, Expression.TENSE, "초소에 뭐가 있길래……."),
        ALLEY_DRAWER(Cut.SEAL_DRAWER, Speaker.MINU, Expression.TENSE, "혹시 대장님 도장이 들어 있던 그 서랍을 말하는 건가?"),
        ALLEY_MEMORY(Cut.FIRE_LOOK, "불길이 번지던 창고에서 남자가 외친 말이 떠올랐다."),
        ALLEY_KEY(Cut.FIRE_LOOK, Speaker.BLACK_CLOAK, Expression.TENSE, "그 열쇠로 서랍이 안 열리면 어디를 손봐야 하는지!"),
        ALLEY_MANBOK(Cut.ALLEY_LISTEN, Speaker.MINU, Expression.SURPRISED, "그래서 만복 아저씨한테 열쇠 얘기를 물어보려고 했던 거구나."),
        ALLEY_READY(Cut.ALLEY_PUSH, "수레 바퀴가 삐걱거리며 길가로 밀려났다. 곧 세 사람이 다시 출발할 것 같았다."),
        SHADOW_CHOICE(Cut.ALLEY_PUSH, "다른 대원에게 경고하려면 숨어 있던 곳에서 나가야 한다. 그러면 몰래 뒤를 밟을 수 없다."),

        // 16-7~8. 신호를 뒤늦게 알렸다.
        ALLEY_REASSURE(Cut.ESCORT_LATE, Speaker.HYEONGSEO, Expression.NEUTRAL, "괜찮아. 누굴 보냈는지는 내가 아니까."),
        ALLEY_EMPTY(Cut.ALLEY_EMPTY, "둘이 골목에 들어섰을 때는 아무도 보이지 않았다. 길가에 짐수레 한 대만 덩그러니 서 있었다."),
        ALLEY_TOO_LATE(Cut.ALLEY_EMPTY, Speaker.MINU, Expression.TENSE, "벌써 초소에 도착했을까요?"),
        ALLEY_HURRY(Cut.ALLEY_EMPTY, Speaker.HYEONGSEO, Expression.TENSE, "서두르자."),
        ALLEY_RETURN(Cut.ALLEY_RETURN, "동문 초소로 가는 길에 경비대원 한 명이 혼자 걸어오고 있었다. 형서를 발견한 대원이 걸음을 멈췄다."),
        ALLEY_CAPTAIN(Cut.ALLEY_RETURN, Speaker.WATCHMAN, Expression.SURPRISED, "대장님?"),
        ALLEY_ALONE(Cut.ALLEY_RETURN, Speaker.HYEONGSEO, Expression.TENSE, "왜 혼자 돌아오는 거야? 그 남자는?"),
        ALLEY_RELAY(Cut.ALLEY_RETURN, Speaker.WATCHMAN, Expression.TENSE, "초소에 데려다 놨습니다. 같이 간 녀석이 불난 곳에 일손이 부족할 테니 먼저 돌아가라고 해서요."),
        ALLEY_SCOLD(Cut.ALLEY_SCOLD, Speaker.HYEONGSEO, Expression.ANGRY, "내가 둘이서 함께 지키라고 했잖아!"),
        ALLEY_SORRY(Cut.ALLEY_SCOLD, Speaker.WATCHMAN, Expression.SURPRISED, "죄, 죄송합니다!"),
        ALLEY_NOW(Cut.ALLEY_SCOLD, Speaker.MINU, Expression.TENSE, "대장님, 그럼 지금 초소에는……."),
        ALLEY_TWO(Cut.ALLEY_SCOLD, Speaker.HYEONGSEO, Expression.TENSE, "둘만 남아 있겠네."),
        ALLEY_RUSH(Cut.ALLEY_RUSH, "형서가 검 손잡이를 움켜쥐고 초소를 향해 달리기 시작했다."),
        APPROACH_CHOICE(Cut.ALLEY_RUSH, "형서가 곧 정문을 열 것이다. 안에 있는 두 사람이 눈치채기 전에 뒤쪽 창문을 살피려면 지금 갈라져야 한다."),

        // 17. 각 선택 직후의 장면
        SEARCH_POUCH(Cut.SEARCH_POUCH, "형서가 대원을 지켜보는 사이, 민우는 대원의 허리춤에 달린 작은 주머니의 끈을 풀었다."),
        SEARCH_WRISTS(Cut.SEARCH_WRISTS, "민우는 남자의 등 뒤로 돌아갔다. 느슨해진 밧줄 사이로 남자가 한쪽 손을 빼내려 하고 있었다."),
        SHADOW_WARN(Cut.SHADOW_WARN, Speaker.MINU, Expression.TENSE, "잠깐만요! 저 두 사람, 한패예요!"),
        SHADOW_FOLLOW(Cut.SHADOW_FOLLOW, "세 사람이 다시 걷기 시작했다. 민우는 발소리가 빗소리에 묻힐 만큼 거리를 두고 뒤따랐다."),
        APPROACH_DOOR(Cut.APPROACH_DOOR, "민우가 형서의 등 뒤에 바짝 붙었다. 형서가 소리를 죽여 정문의 고리를 잡았다."),
        APPROACH_WINDOW(Cut.APPROACH_WINDOW, "민우는 형서에게 뒤쪽을 살피겠다고 귀띔하고 초소 옆으로 돌아갔다. 창문 아래에 다다르자 몸을 낮췄다."),

        // 18-1. 주머니를 살피는 동안 남자가 손을 뺀다.
        RECORD_COINS(Cut.RECORD_COINS, "민우의 손바닥 위로 동전 몇 개와 작은 열쇠 하나가 떨어졌다."),
        RECORD_SHOW(Cut.RECORD_COINS, Speaker.MINU, Expression.SURPRISED, "대장님, 이것 좀 보세요."),
        RECORD_KEY(Cut.RECORD_COINS, Speaker.HYEONGSEO, Expression.NEUTRAL, "열쇠잖아?"),
        RECORD_FILED(Cut.RECORD_COINS, Speaker.MINU, Expression.TENSE, "네. 그런데 여기 보시면 누가 최근에 갈아낸 흔적이 있어요."),
        RECORD_COMPARE(Cut.RECORD_KEYS, "형서가 허리춤에서 자신의 열쇠를 꺼내 민우의 손바닥 위에 나란히 올려놓았다. 한쪽 열쇠에만 톱니를 갈아낸 자국이 선명했다."),
        RECORD_SIMILAR(Cut.RECORD_KEYS, Speaker.HYEONGSEO, Expression.SURPRISED, "내 서랍 열쇠랑 닮았는데?"),
        RECORD_LOST(Cut.RECORD_KEYS, Speaker.MINU, Expression.TENSE, "혹시 만복 아저씨가 처음 만드셨다가 잃어버린 열쇠 아닐까요?"),
        RECORD_DEMAND(Cut.RECORD_DEMAND, Speaker.HYEONGSEO, Expression.ANGRY, "이걸 어디서 구했어?"),
        RECORD_HESITATE(Cut.RECORD_DEMAND, Speaker.RIGHT_GUARD, Expression.TENSE, "그게……."),
        RECORD_DROP(Cut.RECORD_DEMAND, "대원이 대답을 망설이던 순간, 등 뒤에서 무언가 바닥에 떨어지는 소리가 났다.\n\n툭."),
        RECORD_FREE(Cut.RECORD_FREE, "젖은 돌바닥에 밧줄이 떨어져 있었다. 검은 외투의 남자가 풀려난 손으로 외투 안쪽을 뒤지고 있었다."),
        RECORD_WARN(Cut.RECORD_FREE, Speaker.MINU, Expression.SURPRISED, "대장님! 저 사람 손이 풀렸어요!"),

        // 18-2. 먼저 손목을 확인하면 지시서를 확보한다.
        RECORD_CATCH(Cut.SEARCH_WRISTS, "밧줄 사이로 남자의 한쪽 손이 거의 빠져나와 있었다. 민우가 재빨리 늘어진 밧줄을 붙잡았다."),
        RECORD_WRIST(Cut.SEARCH_WRISTS, Speaker.MINU, Expression.SURPRISED, "대장님! 이 사람 손이 거의 다 빠졌어요!"),
        RECORD_STOP(Cut.ALLEY_FACE, Speaker.HYEONGSEO, Expression.ANGRY, "움직이지 마!"),
        RECORD_HELP(Cut.RECORD_BIND, "형서가 남자의 팔을 붙잡았다. 수레를 옮기던 대원도 소리를 듣고 달려왔다."),
        RECORD_ORDER(Cut.RECORD_BIND, Speaker.HYEONGSEO, Expression.TENSE, "이자 손목부터 다시 묶어."),
        RECORD_YES(Cut.RECORD_BIND, Speaker.LEFT_GUARD, Expression.TENSE, "알겠습니다!"),
        RECORD_PAPER(Cut.RECORD_BIND, "형서의 눈에 남자의 외투 안쪽에서 삐져나온 종이 한 귀퉁이가 들어왔다."),
        RECORD_WHAT(Cut.RECORD_BIND, Speaker.HYEONGSEO, Expression.NEUTRAL, "잠깐만. 이건 뭐지?"),
        RECORD_UNFOLD(Cut.RECORD_READ, "형서가 종이를 꺼내 펼쳤다."),
        RECORD_NOTE(Cut.RECORD_NOTE, "어제 동문을 드나든 사람들의 기록을 없애라.\n날이 밝기 전에 끝내야 한다."),
        RECORD_NAMES(Cut.RECORD_READ, Speaker.MINU, Expression.TENSE, "동문을 드나든 사람들의 기록이요?"),
        RECORD_BOOK(Cut.RECORD_READ, Speaker.HYEONGSEO, Expression.TENSE, "동문 초소에 있는 장부를 말하는 것 같아."),
        RECORD_ASK(Cut.RECORD_READ, Speaker.MINU, Expression.SURPRISED, "장부요?"),
        RECORD_EXPLAIN(Cut.RECORD_READ, Speaker.HYEONGSEO, Expression.NEUTRAL, "성문을 통과한 사람들의 이름과 시간을 적어 두는 장부야."),
        RECORD_BACK(Cut.RECORD_READ, "그때 오른쪽 경비대원이 뒷걸음질 치기 시작했다."),

        // 18-3. 대원은 달아나지만 어느 증거를 지켰는지는 달라진다.
        RECORD_TEAR(Cut.RECORD_TEAR, "남자가 품에서 꺼낸 종이를 반으로 찢었다."),
        RECORD_DRAIN(Cut.RECORD_DRAIN, "남자가 찢어진 종잇조각을 배수로에 던졌다. 빗물이 순식간에 조각들을 휩쓸어 갔다."),
        RECORD_ESCAPE(Cut.RECORD_ESCAPE, "형서가 남자를 제압하는 사이 오른쪽 경비대원이 골목으로 달아났다."),
        RECORD_CHASE(Cut.RECORD_ESCAPE, Speaker.HYEONGSEO, Expression.ANGRY, "저 녀석 잡아!"),
        RECORD_POUCH(Cut.RECORD_POUCH, "오른쪽 경비대원이 허리춤에 달린 주머니를 손으로 감싸 쥔 채 골목으로 달아났다."),
        RECORD_CALL(Cut.RECORD_POUCH, Speaker.LEFT_GUARD, Expression.SURPRISED, "야! 어디 가!"),
        RECORD_PURSUE(Cut.RECORD_POUCH, Speaker.HYEONGSEO, Expression.ANGRY, "저 녀석 잡아!"),

        // 18-4. 수레를 옮기는 대원에게 경고했다.
        CART_SHOCK(Cut.SHADOW_WARN, Speaker.LEFT_GUARD, Expression.SURPRISED, "뭐? 한패라니?"),
        CART_REPORT(Cut.SHADOW_WARN, Speaker.MINU, Expression.TENSE, "저 사람이 방금 밧줄을 풀어 주려고 했어요. 초소에 도착하면 아저씨를 먼저 내보내라고 하는 것도 들었고요!"),
        CART_ASK(Cut.SHADOW_WARN, Speaker.LEFT_GUARD, Expression.TENSE, "그게 무슨 소리야?"),
        CART_TURN(Cut.RECORD_STANDOFF, "수레를 옮기던 대원이 뒤를 돌아봤다. 오른쪽 대원이 밧줄에서 손을 거두고 천천히 일어섰다."),
        CART_DOUBT(Cut.RECORD_STANDOFF, Speaker.RIGHT_GUARD, Expression.TENSE, "그 애 말을 믿는 거야?"),
        CART_CHALLENGE(Cut.RECORD_STANDOFF, Speaker.LEFT_GUARD, Expression.NEUTRAL, "그럼 네가 설명해 봐. 멀쩡히 묶어 놓은 밧줄이 왜 저렇게 풀려 있어?"),
        CART_SILENCE(Cut.RECORD_STANDOFF, "잠시 동안 아무도 대답하지 않았다. 그때 검은 외투의 남자가 입을 열었다."),
        CART_RUN(Cut.RECORD_STANDOFF, Speaker.PRISONER, Expression.ANGRY, "뭐 해! 얼른 가!"),
        CART_TIP(Cut.RECORD_SPILL, "오른쪽 대원이 갑자기 수레를 힘껏 밀어 넘어뜨렸다. 자루들이 골목을 가로막으며 쏟아졌다."),
        CART_DODGE(Cut.RECORD_SPILL, Speaker.MINU, Expression.SURPRISED, "으악!"),
        CART_BLOCK(Cut.RECORD_SPILL, "민우와 대원이 쏟아지는 짐을 피해 옆으로 몸을 던졌다. 그 사이 오른쪽 대원은 초소 방향으로 달아났다."),
        CART_DESTROY(Cut.RECORD_SHOUT, Speaker.PRISONER, Expression.ANGRY, "장부부터 없애!"),
        CART_LEDGER(Cut.RECORD_SHOUT, Speaker.MINU, Expression.SURPRISED, "장부……?"),

        // 18-5. 초소까지 발각되지 않고 따라왔다.
        WATCH_ARRIVE(Cut.RECORD_ARRIVE, "두 대원이 검은 외투의 남자를 데리고 초소 앞에 도착했다. 민우는 세 사람이 안으로 들어갈 때까지 돌담 뒤에 숨어 있었다."),
        WATCH_EXIT(Cut.RECORD_EXIT, "얼마 지나지 않아 경비대원 한 명이 초소에서 나왔다. 문을 닫은 대원이 안쪽을 향해 소리쳤다."),
        WATCH_RETURN(Cut.RECORD_EXIT, Speaker.LEFT_GUARD, Expression.NEUTRAL, "그럼 난 창고 쪽으로 돌아갈게. 무슨 일 있으면 바로 알려."),
        WATCH_REPLY(Cut.RECORD_EXIT, Speaker.RIGHT_GUARD, Expression.NEUTRAL, "그래. 걱정하지 마."),
        WATCH_SHUT(Cut.RECORD_PEEK, "대원이 계단 아래로 사라지자 민우는 발소리를 죽이고 창문 옆으로 다가갔다."),
        WATCH_LOOSE(Cut.RECORD_UNTIE, "창문 틈으로 초소 안이 보였다. 남자는 이미 밧줄을 풀어 손에 들고 있었고 대원은 책상 앞에 서 있었다."),
        WATCH_PROMISE(Cut.RECORD_UNTIE, Speaker.RIGHT_GUARD, Expression.TENSE, "여기까지 데려왔으니까 이제 약속은 지키는 거지?"),
        WATCH_FIND(Cut.RECORD_PLAN, Speaker.PRISONER, Expression.NEUTRAL, "장부부터 찾아."),
        WATCH_YESTERDAY(Cut.RECORD_PLAN, Speaker.RIGHT_GUARD, Expression.TENSE, "어제 기록만 없애면 되는 거 아니었어?"),
        WATCH_PAGE(Cut.RECORD_PLAN, Speaker.PRISONER, Expression.NEUTRAL, "한 장만 찢어 놓으면 누가 봐도 이상하잖아."),
        WATCH_BURN(Cut.RECORD_PLAN, Speaker.RIGHT_GUARD, Expression.SURPRISED, "그럼 전부 태우겠다고?"),
        WATCH_FIRE(Cut.RECORD_PLAN, Speaker.PRISONER, Expression.NEUTRAL, "그래. 어차피 창고에도 불이 났잖아."),
        WATCH_FEAR(Cut.RECORD_HIDE, Speaker.MINU, Expression.TENSE, "설마… 여기도 불을 지르려고?"),

        // 18-6. 정문으로 들어가 불을 붙이기 전에 발견한다.
        LAMP_ENTRY(Cut.RECORD_ENTRY, "형서가 문을 밀어 열었다. 책상 서랍을 뒤지던 대원이 고개를 들었다. 검은 외투의 남자 손에는 불이 붙은 등잔이 들려 있었다."),
        LAMP_STOP(Cut.RECORD_ENTRY, Speaker.HYEONGSEO, Expression.ANGRY, "지금 뭐 하는 짓이야!"),
        LAMP_CAPTAIN(Cut.RECORD_ENTRY, Speaker.RIGHT_GUARD, Expression.SURPRISED, "대장님!"),
        LAMP_DROP(Cut.RECORD_FALL, "대원이 놀라 뒤로 물러서면서 손에 들고 있던 두꺼운 장부를 떨어뜨렸다."),
        LAMP_TILT(Cut.RECORD_LAMP, "바닥에 떨어진 장부가 펼쳐졌다. 검은 외투의 남자가 장부를 향해 등잔을 기울이려 했다."),
        LAMP_ALERT(Cut.RECORD_LAMP, Speaker.MINU, Expression.SURPRISED, "대장님! 불이요!"),
        LAMP_DOWN(Cut.RECORD_LAMP, Speaker.HYEONGSEO, Expression.ANGRY, "그거 내려놔!"),
        LAMP_LATE(Cut.RECORD_LAMP, Speaker.PRISONER, Expression.NEUTRAL, "조금만 늦게 오지 그랬어."),

        // 18-7. 창문에서만 보이는 한 장.
        PAGE_PEEK(Cut.RECORD_PEEK, "나무 덧문 아래 틈으로 희미한 등불이 새어 나왔다. 민우가 창문 틈으로 안쪽을 들여다봤다."),
        PAGE_POINT(Cut.RECORD_DESK, "검은 외투의 남자가 책상 위에 펼쳐진 장부를 손가락으로 짚었다. 옆에 선 대원이 등잔을 가까이 가져갔다."),
        PAGE_FOUND(Cut.RECORD_DESK, Speaker.PRISONER, Expression.NEUTRAL, "여기 있네."),
        PAGE_SURE(Cut.RECORD_DESK, Speaker.RIGHT_GUARD, Expression.TENSE, "확실해?"),
        PAGE_TIME(Cut.RECORD_DESK, Speaker.PRISONER, Expression.NEUTRAL, "그래. 어제 해 질 무렵에 들어왔군."),
        PAGE_NAME(Cut.RECORD_DESK, Speaker.RIGHT_GUARD, Expression.TENSE, "이름까지 적혀 있어?"),
        PAGE_ORIGIN(Cut.RECORD_DESK, Speaker.PRISONER, Expression.NEUTRAL, "이름도, 어디서 왔는지도."),
        PAGE_CORNER(Cut.RECORD_PAGE, "남자가 장부의 한쪽 모서리를 잡았다."),
        PAGE_WHO(Cut.RECORD_PEEK, Speaker.MINU, Expression.TENSE, "누구 얘기를 하는 거지?"),
        PAGE_OPEN(Cut.RECORD_PAGE, "그 순간 초소 정문이 열리며 형서의 목소리가 들렸다."),
        PAGE_SHOUT(Cut.RECORD_PAGE, Speaker.HYEONGSEO, Expression.ANGRY, "지금 뭐 하는 짓이야!"),
        PAGE_HIDE(Cut.RECORD_CONCEAL, "남자가 다급하게 장부 한 장을 찢어 품에 넣었다. 형서에게는 남자의 등만 보였지만, 창문 밖의 민우는 그 모습을 똑똑히 봤다."),
        PAGE_WITNESS(Cut.RECORD_CONCEAL, Speaker.MINU, Expression.SURPRISED, "저 사람이 장부를……!"),

        // 19-1~2. 열쇠를 빼앗은 경로
        KEY_POINT(Cut.EMBER_HANDOVER, Speaker.MINU, Expression.TENSE, "대장님! 저 사람 초소 쪽으로 가고 있어요!"),
        KEY_GUARD(Cut.EMBER_HANDOVER, Speaker.HYEONGSEO, Expression.TENSE, "이자는 네가 맡아. 이번엔 절대 혼자 두지 마."),
        KEY_ANSWER(Cut.EMBER_HANDOVER, Speaker.LEFT_GUARD, Expression.TENSE, "알겠습니다!"),
        KEY_RUN(Cut.EMBER_HANDOVER, "수레를 옮기던 대원이 남자의 손목을 다시 묶었다. 형서와 민우는 달아난 대원을 뒤쫓았다."),
        KEY_STUCK(Cut.EMBER_LOCKED, "열린 초소 문 너머로 대원이 보였다. 몇 번을 잡아당겨도 서랍은 열리지 않았다."),
        KEY_CURSE(Cut.EMBER_LOCKED, Speaker.RIGHT_GUARD, Expression.ANGRY, "제기랄……!"),
        KEY_PRY(Cut.EMBER_PRY, "대원이 허리춤에서 검을 빼내 서랍 틈에 밀어 넣으려 했다."),
        KEY_HALT(Cut.EMBER_PRY, Speaker.HYEONGSEO, Expression.ANGRY, "검 내려놔!"),
        KEY_FLINCH(Cut.EMBER_PRY, Speaker.RIGHT_GUARD, Expression.SURPRISED, "……!"),
        KEY_OFFER(Cut.EMBER_RAISE_KEY, "형서가 조금 전 빼앗은 열쇠를 들어 보였다. 대원의 얼굴에서 핏기가 가셨다."),
        KEY_LOOKING(Cut.EMBER_RAISE_KEY, Speaker.HYEONGSEO, Expression.NEUTRAL, "이걸 찾고 있었어?"),
        KEY_DEMAND(Cut.EMBER_RAISE_KEY, Speaker.HYEONGSEO, Expression.TENSE, "내 서랍에서 뭘 가져가려고 했지?"),
        KEY_GLANCE(Cut.EMBER_GLANCE, "대원은 대답하지 않았다. 대신 책상 위에 놓인 등잔으로 시선을 옮겼다."),

        // 19-3~4. 지시서를 확보했지만 열쇠는 대원에게 있다.
        DESK_CHASE(Cut.RECORD_POUCH, "형서가 수레를 옮기던 대원에게 남자를 맡기고 달아난 대원을 뒤쫓았다. 민우도 뒤따라 달렸다."),
        DESK_KEY_TURN(Cut.EMBER_UNLOCK, "먼저 초소에 도착한 대원이 주머니에서 작은 열쇠를 꺼내 서랍에 꽂았다. 열쇠가 한 번에 돌아가지 않자 조금씩 앞뒤로 움직였다."),
        DESK_CLICK(Cut.EMBER_UNLOCK, "철컥. 서랍이 열렸다."),
        DESK_FIND(Cut.WITNESS_BROWSE, "대원은 서랍 안쪽에서 두꺼운 장부를 꺼내 급하게 책장을 넘겼다."),
        DESK_DATE(Cut.WITNESS_BROWSE, Speaker.RIGHT_GUARD, Expression.TENSE, "어제 기록이……."),
        DESK_VOICE(Cut.WITNESS_BROWSE, Speaker.HYEONGSEO, Expression.ANGRY, "거기서 멈춰!"),
        DESK_TEAR(Cut.EMBER_RIP, "대원이 장부에서 한 장을 거칠게 찢어 품에 넣었다."),
        DESK_TIP(Cut.EMBER_TIP, "형서가 초소 안으로 들어서자 대원이 책상 위의 등잔을 밀어 넘어뜨렸다."),
        DESK_FIRE(Cut.EMBER_TIP, Speaker.MINU, Expression.SURPRISED, "대장님! 불이요!"),
        DESK_ESCAPE(Cut.EMBER_BOLT, "흘러나온 기름에 불이 붙었다. 불길이 책상 위의 종이를 타고 장부를 향해 번졌다."),
        DESK_OUT(Cut.EMBER_BOLT, "대원은 형서가 불길을 피해 물러선 틈을 타 정문 밖으로 뛰쳐나갔다."),
        DESK_REQUEST(Cut.EMBER_BOLT, Speaker.HYEONGSEO, Expression.TENSE, "민우야! 장부 좀 부탁할게!"),
        DESK_YES(Cut.EMBER_BOLT, Speaker.MINU, Expression.TENSE, "네!"),
        DESK_TEST(Cut.EMBER_TABLE, "장부를 빼내세요."),
        DESK_SAVED(Cut.EMBER_SAFE, "민우는 불길이 닿기 직전에 장부를 끌어당겼다. 대원이 찢어 간 한 장을 빼고는 모두 무사했다."),
        DESK_BURNT(Cut.EMBER_CHAR, "민우가 장부를 끌어당겼을 때는 이미 불이 옮겨붙은 뒤였다. 한 장이 뜯겨 나간 자리에 남은 종이들까지 가장자리가 검게 탔다."),

        // 19-5~6. 수레 옆의 대원은 남자를 지켜야 한다.
        FORK_RISE(Cut.EMBER_CART_HOLD, "민우가 쏟아진 자루들 사이에서 몸을 일으켰다. 대원은 검은 외투의 남자가 도망가지 못하도록 팔을 붙잡고 있었다."),
        FORK_ASK(Cut.EMBER_CART_HOLD, Speaker.MINU, Expression.TENSE, "방금 장부를 없애라고 했죠? 무슨 장부를 말하는 거예요?"),
        FORK_LOG(Cut.EMBER_CART_HOLD, Speaker.LEFT_GUARD, Expression.SURPRISED, "설마 동문 출입 장부를 말하는 건가?"),
        FORK_WHAT(Cut.EMBER_CART_HOLD, Speaker.MINU, Expression.NEUTRAL, "그게 뭔데요?"),
        FORK_NAMES(Cut.EMBER_CART_HOLD, Speaker.LEFT_GUARD, Expression.TENSE, "동문을 드나든 사람들의 이름을 적어 둔 장부야. 초소에 보관하고 있어."),
        FORK_ALARM(Cut.EMBER_CART_HOLD, Speaker.MINU, Expression.SURPRISED, "그럼 저 사람이 지금 그걸 없애러 간 거예요?"),
        FORK_LOOK(Cut.EMBER_CART_HOLD, "대원은 붙잡고 있는 남자와 골목 끝을 번갈아 바라봤다."),
        FORK_HELP(Cut.EMBER_CART_HOLD, Speaker.LEFT_GUARD, Expression.TENSE, "내가 이자를 두고 갈 수는 없으니, 네가 대장님께 알려 줄래?"),
        FORK_PATH(Cut.EMBER_FORK, "왼쪽 길 끝에는 동문 초소가, 오른쪽 돌계단 위로는 불이 번진 나루 창고가 보였다."),
        FORK_WORRY(Cut.EMBER_FORK, Speaker.MINU, Expression.TENSE, "대장님을 모셔 오는 동안 장부를 없애 버리면 어떡하지?"),
        FORK_CHOICE(Cut.EMBER_FORK, "형서를 데려오려면 시간이 걸린다. 혼자 초소로 가면 검을 찬 대원과 마주칠지도 모른다."),
        FORK_REPORT(Cut.EMBER_CALL, Speaker.MINU, Expression.TENSE, "대장님! 도망친 대원이 초소에 있는 출입 장부를 없애려고 해요!"),
        FORK_SCOUT(Cut.APPROACH_WINDOW, "민우는 왼쪽 길로 달렸다. 초소에 다다르자 걸음을 늦추고 창문 아래에 몸을 숨겼다."),
        FORK_MISSED(Cut.EMBER_SMOKE, "민우가 망설이는 사이, 초소 처마 밑에서 검은 연기가 피어오르기 시작했다."),

        // 19-7~8. 창문 너머로 기록을 살핀다.
        PEEK_UNLOCK(Cut.EMBER_TAKE, "민우가 조심스럽게 고개를 들었다. 창문 틈 너머로 대원이 열쇠를 꺼내 서랍을 여는 모습이 보였다."),
        PEEK_FOUND(Cut.EMBER_TAKE, Speaker.RIGHT_GUARD, Expression.NEUTRAL, "찾았다."),
        PEEK_GIVE(Cut.EMBER_PASS, "대원은 두꺼운 장부를 꺼내 검은 외투의 남자에게 건넸다."),
        PEEK_WAIT(Cut.EMBER_PASS, Speaker.PRISONER, Expression.NEUTRAL, "잠깐만."),
        PEEK_HURRY(Cut.EMBER_PASS, Speaker.RIGHT_GUARD, Expression.TENSE, "왜? 빨리 태우고 나가야지."),
        PEEK_CHECK(Cut.EMBER_PASS, Speaker.PRISONER, Expression.NEUTRAL, "그 전에 확인할 게 있어."),
        PEEK_TURN(Cut.EMBER_BROWSE, "남자가 장부를 한 장씩 넘겼다. 대원이 등잔을 가까이 가져갔다."),
        PEEK_HERE(Cut.RECORD_DESK, Speaker.PRISONER, Expression.NEUTRAL, "여기 있군."),
        PEEK_SURE(Cut.RECORD_DESK, Speaker.RIGHT_GUARD, Expression.TENSE, "그 사람이 맞아?"),
        PEEK_TIME(Cut.RECORD_DESK, Speaker.PRISONER, Expression.NEUTRAL, "그래. 어제 해 질 무렵에 들어왔어."),
        PEEK_WHO(Cut.RECORD_PEEK, Speaker.MINU, Expression.TENSE, "누구 얘기를 하는 거지?"),
        PEEK_CLOSE(Cut.EMBER_SHUTTER, "남자가 장부를 덮으려 했다. 창틀에 가린 이름까지 보려면 덧문을 조금 더 열어야 했다."),
        PEEK_CHOICE(Cut.EMBER_SHUTTER, "덧문을 열다 소리가 나면 두 사람이 눈치챌 것이다. 지금 자리를 뜨면 이름을 확인할 기회가 사라진다."),
        PEEK_LEAVE(Cut.EMBER_LEAVE, "민우는 발소리를 죽여 창문에서 물러났다. 골목을 벗어나자마자 형서가 있는 창고로 달렸다."),
        PEEK_TEST(Cut.EMBER_ROW, "덧문을 천천히 위로 밀어 올리세요."),
        PEEK_SEEN(Cut.EMBER_ROW, "등잔불 아래로 남자가 짚은 줄이 드러났다. 민우는 장부가 덮이기 전에 그 이름을 눈에 새겼다."),
        PEEK_NOISE(Cut.EMBER_CAUGHT, "끼익. 낡은 덧문이 울렸다. 두 사람이 동시에 창문 쪽으로 고개를 돌렸다."),
        PEEK_CAUGHT(Cut.EMBER_CAUGHT, Speaker.PRISONER, Expression.ANGRY, "거기 누구야!"),

        // 19-9. 정문에서 장부를 지킨다.
        FLOOR_BLOCK(Cut.EMBER_BLOCK, "경비대원이 검을 뽑으려 하자 형서가 앞을 막아섰다. 장부에 가장 가까이 있는 건 민우였다."),
        FLOOR_CALL(Cut.EMBER_BLOCK, Speaker.HYEONGSEO, Expression.ANGRY, "민우야! 장부!"),
        FLOOR_OIL(Cut.RECORD_LAMP, "등잔 끝에서 기름 한 방울이 떨어졌다. 민우는 바닥에 펼쳐진 장부를 향해 손을 뻗었다."),
        FLOOR_TEST(Cut.EMBER_FLOOR, "장부를 빼내세요."),
        FLOOR_SAVE(Cut.EMBER_SAFE, "민우가 장부를 품에 안고 뒤로 물러났다. 장부가 있던 자리에 작은 불꽃이 피어올랐다."),
        FLOOR_YES(Cut.EMBER_SAFE, Speaker.MINU, Expression.TENSE, "대장님! 장부는 챙겼어요!"),
        FLOOR_RAGE(Cut.EMBER_SAFE, Speaker.PRISONER, Expression.ANGRY, "이 꼬맹이가!"),
        FLOOR_EXIT(Cut.EMBER_SAFE, Speaker.HYEONGSEO, Expression.TENSE, "민우야, 밖으로 나가!"),
        FLOOR_BURN(Cut.EMBER_CHAR, "장부의 모서리에 불이 붙었다. 민우는 급히 장부를 끌어당겨 덮었다."),
        FLOOR_NO(Cut.EMBER_CHAR, Speaker.MINU, Expression.SURPRISED, "안 돼!"),
        FLOOR_LOSS(Cut.EMBER_CHAR, "민우가 장부를 펼쳐 보았다. 종이의 가장자리가 타들어 가면서 몇몇 이름을 알아볼 수 없게 되었다."),
        FLOOR_HURT(Cut.EMBER_DAMAGED, Speaker.HYEONGSEO, Expression.TENSE, "민우야! 다친 데 없어?"),
        FLOOR_REPLY(Cut.EMBER_DAMAGED, Speaker.MINU, Expression.TENSE, "전 괜찮아요. 그런데 장부가 조금 탔어요."),
        FLOOR_OUT(Cut.EMBER_DAMAGED, Speaker.HYEONGSEO, Expression.TENSE, "괜찮아. 일단 밖으로 나가!"),

        // 19-10~11. 창문 밖의 민우만 볼 수 있는 위험
        BLADE_STOP(Cut.RECORD_CONCEAL, Speaker.HYEONGSEO, Expression.ANGRY, "두 사람 다 거기서 손 떼!"),
        BLADE_RAISE(Cut.EMBER_HANDS, "남자는 아무 일도 없었다는 듯 천천히 양손을 들어 올렸다."),
        BLADE_CALM(Cut.EMBER_HANDS, Speaker.PRISONER, Expression.NEUTRAL, "진정하시죠, 대장님."),
        BLADE_ROPE(Cut.EMBER_HANDS, Speaker.HYEONGSEO, Expression.ANGRY, "누가 저자 밧줄을 풀어 줬어?"),
        BLADE_STALL(Cut.EMBER_BEHIND, Speaker.RIGHT_GUARD, Expression.TENSE, "그게……."),
        BLADE_STEP(Cut.EMBER_BEHIND, "형서가 검은 외투의 남자에게 다가갔다. 그 사이 대원은 조금씩 형서의 뒤쪽으로 움직였다."),
        BLADE_THINK(Cut.RECORD_HIDE, Speaker.MINU, Expression.TENSE, "대장님은 저 사람이 종이를 숨기는 걸 못 보신 것 같은데……."),
        BLADE_GRIP(Cut.EMBER_GRIP, "그때 경비대원이 허리춤에 찬 검의 손잡이를 움켜쥐었다."),
        BLADE_ALERT(Cut.EMBER_GRIP, Speaker.MINU, Expression.SURPRISED, "……!"),
        BLADE_CHOICE(Cut.EMBER_BEHIND, "외치면 남자도 민우의 목소리를 알아들을 것이다. 덧문을 열어 시선을 끌면 대원이 민우에게 달려들지도 모른다."),
        BLADE_SHOUT(Cut.EMBER_SHOUT, Speaker.MINU, Expression.ANGRY, "대장님! 뒤에 있는 대원 조심하세요!"),
        BLADE_TURN(Cut.EMBER_PARRY, "형서가 몸을 돌려 대원의 검을 막았다. 검은 외투의 남자가 민우의 목소리를 알아듣고 창문을 노려봤다."),
        BLADE_OPEN(Cut.EMBER_OPEN, "민우가 덧문을 힘껏 열었다. 쾅! 대원이 깜짝 놀라 창문 쪽으로 돌아섰다."),
        BLADE_TARGET(Cut.EMBER_DISTRACT, "대원이 민우 쪽으로 한 발 다가섰다. 그 틈에 형서가 대원의 등 뒤로 다가갔다."),
        BLADE_LATE(Cut.EMBER_PARRY, "칼이 뽑히는 소리에 형서가 몸을 돌려 간신히 검을 막았다. 그 틈에 검은 외투의 남자가 문 쪽으로 한 걸음 물러섰다."),

        // 20-1. 열쇠를 빼앗아 서랍을 지킨 경우
        WRIST_WARN(Cut.EMBER_GLANCE, Speaker.MINU, Expression.TENSE, "대장님! 저 사람 손이요!"),
        WRIST_PIN(Cut.ENTRY_PIN, "대원이 등잔을 향해 손을 뻗었다. 형서가 재빨리 대원의 손목을 붙잡아 책상 위로 눌렀다."),
        WRIST_GRUNT(Cut.ENTRY_PIN, Speaker.WATCHMAN, Expression.ANGRY, "으윽!"),
        WRIST_ORDER(Cut.ENTRY_PIN, Speaker.HYEONGSEO, Expression.ANGRY, "내가 검 내려놓으라고 했지."),
        WRIST_DROP(Cut.ENTRY_ROPE, "대원의 손에서 검이 떨어졌다."),
        WRIST_ROPE(Cut.ENTRY_ROPE, Speaker.HYEONGSEO, Expression.TENSE, "민우야. 저기 벽에 걸려 있는 밧줄 좀 가져다줄래?"),
        WRIST_REPLY(Cut.ENTRY_ROPE, Speaker.MINU, Expression.NEUTRAL, "네!"),
        WRIST_TIED(Cut.ENTRY_TIED, "두 사람은 대원을 기둥에 묶었다. 민우가 등잔을 들어 책상 위를 비췄다."),
        WRIST_DRAWER(Cut.ENTRY_DRAWER, "형서가 자신의 열쇠로 서랍을 열었다. 도장과 문서들 사이에 남색 표지의 장부가 놓여 있었다."),
        WRIST_ASK(Cut.ENTRY_DRAWER, Speaker.MINU, Expression.NEUTRAL, "뭘 찾으려고 했던 걸까요?"),
        WRIST_SEAL(Cut.ENTRY_DRAWER, Speaker.HYEONGSEO, Expression.NEUTRAL, "글쎄. 도장은 그대로 있는데…."),
        WRIST_LIFT(Cut.ENTRY_LIFT, "형서가 서랍 안에서 두꺼운 장부를 꺼냈다."),
        WRIST_LOOK(Cut.ENTRY_TIED, "그 순간, 묶여 있던 대원이 고개를 들었다."),
        WRIST_CALL(Cut.ENTRY_TIED, Speaker.WATCHMAN, Expression.TENSE, "대장님."),
        WRIST_WHY(Cut.ENTRY_LIFT, Speaker.HYEONGSEO, Expression.NEUTRAL, "왜?"),
        WRIST_THREAT(Cut.ENTRY_TIED, Speaker.WATCHMAN, Expression.TENSE, "그 장부는 보지 않으시는 게 좋을 겁니다."),
        WRIST_REBUKE(Cut.ENTRY_LIFT, Speaker.HYEONGSEO, Expression.ANGRY, "이제 와서 나한테 명령까지 하는 거야?"),
        WRIST_OPEN(Cut.ENTRY_CAPTAIN, "형서가 장부를 펼쳤다."),

        // 20-2. 대원이 한 장을 찢어 달아난 경우
        STUB_COVER(Cut.ENTRY_COVER, "형서가 대원을 뒤쫓아 나간 사이, 민우는 바닥에 떨어진 두꺼운 천으로 책상 위의 불길을 덮었다."),
        STUB_SMOKE(Cut.ENTRY_COUGH, "불이 꺼지자 민우는 창문을 열었다. 초소 안을 가득 채운 연기가 조금씩 빠져나갔다."),
        STUB_COUGH(Cut.ENTRY_COUGH, Speaker.MINU, Expression.TENSE, "콜록, 콜록…."),
        STUB_OPEN(Cut.ENTRY_STUB, "민우가 장부를 펼쳤다."),
        STUB_EDGE(Cut.ENTRY_STUB, "책장을 넘기던 민우의 손이 멈췄다. 어제 기록이 시작되는 부분에 종이를 찢어 낸 흔적이 남아 있었다."),
        STUB_DAY(Cut.ENTRY_STUB, Speaker.MINU, Expression.NEUTRAL, "어제 기록만 가져간 건가?"),
        STUB_LOOK(Cut.ENTRY_STUB, "민우가 찢어진 부분을 자세히 살펴봤다."),
        STUB_INK(Cut.ENTRY_STUB, Speaker.MINU, Expression.SURPRISED, "어? 여기 글씨가 남아 있잖아?"),
        STUB_NAME(Cut.ENTRY_STUB, "책을 꿰맨 실 옆에 종이 한 조각이 붙어 있었다. 거기엔 ‘민우’ 두 글자가 남아 있었다."),
        STUB_DOUBT(Cut.ENTRY_STUB, Speaker.MINU, Expression.TENSE, "민우? 나랑 이름이 같네…."),
        STUB_ASH(Cut.ENTRY_BURNT, "민우가 조심스럽게 책장을 넘겼다. 검게 탄 종이의 가장자리가 손끝에 닿자 부스러져 떨어졌다."),
        STUB_GONE(Cut.ENTRY_BURNT, Speaker.MINU, Expression.TENSE, "이쪽은 글씨가 거의 안 보이네…."),
        STUB_TEAR(Cut.ENTRY_BURNT, "장부 가운데에는 한 장을 찢어 낸 흔적이 남아 있었다."),
        STUB_WHO(Cut.ENTRY_BURNT, Speaker.MINU, Expression.NEUTRAL, "대체 누구 이름을 없애려고 한 거지?"),
        STUB_RETURN(Cut.ENTRY_RETURN, "초소 문이 열리고 형서가 돌아왔다. 비에 젖은 형서는 거친 숨을 몰아쉬고 있었다."),
        STUB_CHASE(Cut.ENTRY_RETURN, Speaker.MINU, Expression.SURPRISED, "대장님! 그 사람은요?"),
        STUB_MISS(Cut.ENTRY_RETURN, Speaker.HYEONGSEO, Expression.TENSE, "놓쳤어. 골목으로 들어가더니 어디로 갔는지 안 보이더라."),
        STUB_CHECK(Cut.ENTRY_RETURN, Speaker.HYEONGSEO, Expression.NEUTRAL, "넌 괜찮아?"),
        STUB_REPLY(Cut.ENTRY_RETURN, Speaker.MINU, Expression.NEUTRAL, "네. 그런데 장부에서 한 장을 찢어 갔어요."),
        STUB_TARGET(Cut.ENTRY_RETURN, Speaker.HYEONGSEO, Expression.TENSE, "역시 그걸 노리고 있었구나."),
        STUB_KNOCK(Cut.ENTRY_RETURN, "똑. 똑. 똑. 초소 뒤쪽에서 나무를 두드리는 소리가 났다."),
        STUB_ECHO(Cut.ENTRY_RETURN, "똑. 똑. 이번엔 정문 건너편 골목에서 답이 돌아왔다."),
        STUB_SIGNAL(Cut.ENTRY_RETURN, Speaker.MINU, Expression.TENSE, "대장님, 이 소리… 아까 그 사람들이 주고받던 신호예요."),

        // 20-3A. 형서에게 보고했다.
        BACK_BOOK(Cut.EMBER_CALL, Speaker.HYEONGSEO, Expression.SURPRISED, "출입 장부를 없애려고 한다고?"),
        BACK_HEARD(Cut.EMBER_CALL, Speaker.MINU, Expression.TENSE, "네! 검은 외투를 입은 남자가 직접 그렇게 말했어요!"),
        BACK_WHERE(Cut.EMBER_CALL, Speaker.HYEONGSEO, Expression.TENSE, "그 남자는 지금 어디 있어?"),
        BACK_GUARD(Cut.EMBER_CALL, Speaker.MINU, Expression.NEUTRAL, "같이 가던 다른 대원분이 붙잡고 계세요."),
        BACK_ASSIGN(Cut.ENTRY_ASSIGN, Speaker.HYEONGSEO, Expression.TENSE, "철용아! 여기 좀 맡아 줘!"),
        BACK_ACCEPT(Cut.ENTRY_ASSIGN, Speaker.CHEOLYONG, Expression.NEUTRAL, "알겠습니다!"),
        BACK_STEPS(Cut.ENTRY_STEPS, "형서와 민우가 돌계단을 내려가 동문 초소로 향했다."),
        BACK_DOOR(Cut.WITNESS_ENTRANCE, "두 사람이 초소에 도착했을 때는 이미 문이 활짝 열려 있었다."),
        BACK_STAY(Cut.WITNESS_ENTRANCE, Speaker.HYEONGSEO, Expression.TENSE, "민우야. 잠깐 여기 있어."),
        BACK_ENTER(Cut.ENTRY_EMPTY, "형서가 검 손잡이에 손을 얹고 안으로 들어갔다."),
        BACK_SHOCK(Cut.ENTRY_EMPTY, Speaker.HYEONGSEO, Expression.SURPRISED, "……이런."),
        BACK_EMPTY(Cut.ENTRY_EMPTY, "책상 서랍은 열려 있었고, 장부가 있어야 할 자리는 비어 있었다."),

        // 20-3B. 혼자 창문 아래에 도착했다.
        SLICE_BROWSE(Cut.ENTRY_WATCH, "창문 너머로 경비대원이 장부를 펼쳐 책장을 빠르게 넘기는 모습이 보였다."),
        SLICE_FIND(Cut.ENTRY_WATCH, Speaker.WATCHMAN, Expression.TENSE, "어디 있는 거야…."),
        SLICE_STOP(Cut.ENTRY_WATCH, "대원이 책장을 넘기던 손을 멈췄다."),
        SLICE_FOUND(Cut.ENTRY_WATCH, Speaker.WATCHMAN, Expression.NEUTRAL, "찾았다."),
        SLICE_KNIFE(Cut.ENTRY_KNIFE, "대원이 허리춤에서 작은 칼을 꺼냈다."),
        SLICE_THINK(Cut.ENTRY_KNIFE, Speaker.MINU, Expression.SURPRISED, "저걸로 잘라 내려는 건가?"),
        SLICE_CHOICE(Cut.ENTRY_KNIFE, "대원이 장부 가운데에 칼끝을 가져다 댔다. 지금 막으려면 숨어 있는 곳을 들킬 수밖에 없다."),
        SLICE_KNOCK(Cut.ENTRY_KNOCK, "민우가 창틀을 힘껏 두드렸다. 대원이 화들짝 놀라 칼을 거뒀다."),
        SLICE_SPOTTED(Cut.ENTRY_KNOCK, Speaker.WATCHMAN, Expression.SURPRISED, "너, 여기까지 어떻게 따라왔어?"),
        SLICE_HIDE(Cut.ENTRY_POCKET, "민우는 창 아래로 몸을 낮췄다. 대원이 한 장을 잘라 접더니 품에 넣었다."),
        SLICE_TRAIL(Cut.ENTRY_POCKET, Speaker.MINU, Expression.TENSE, "어디로 가져가는지 따라가 보자."),
        SLICE_LATE(Cut.ENTRY_KNIFE, "사각. 종이가 잘리는 소리가 났다. 민우가 창문 아래로 몸을 숨긴 사이, 장부가 탁 닫혔다."),
        SLICE_LOST(Cut.RECORD_HIDE, Speaker.MINU, Expression.TENSE, "잘라 낸 건 어디에 뒀지?"),

        // 20-3C. 초소에서 연기가 났다.
        SMOKE_RUN(Cut.ENTRY_FLEE, "민우가 초소로 달려가는데 반대편 골목으로 사라지는 대원의 뒷모습이 보였다."),
        SMOKE_CRY(Cut.ENTRY_FLEE, Speaker.MINU, Expression.SURPRISED, "불이야!"),
        SMOKE_OPEN(Cut.WITNESS_FLAME, "열린 문 너머로 불길이 보였다. 책상 위에서 장부가 불타고 있었다."),
        SMOKE_NO(Cut.WITNESS_FLAME, Speaker.MINU, Expression.TENSE, "안 돼!"),
        SMOKE_COVER(Cut.ENTRY_COVER, "민우가 벽에 걸려 있던 두꺼운 천을 끌어내려 불길을 덮었다."),
        SMOKE_LOSS(Cut.ENTRY_ASH, "불은 꺼졌지만 장부의 절반 이상이 이미 타 버렸다. 남은 쪽을 넘겨 날짜를 확인해 봐도 어제 기록은 찾을 수 없었다."),

        // 20-4A. 덧문을 조용히 열었다.
        SILL_LINE(Cut.ENTRY_PAGE, "남자가 짚은 줄에 적힌 글씨가 등잔불 아래 선명하게 드러났다."),
        SILL_NAME(Cut.ENTRY_PAGE, Speaker.MINU, Expression.SURPRISED, "……민우?"),
        SILL_AGAIN(Cut.ENTRY_PAGE, "민우가 눈을 가늘게 뜨고 다시 장부를 살펴봤다."),
        SILL_JOB(Cut.ENTRY_PAGE, Speaker.MINU, Expression.TENSE, "대장장이 견습생……?"),
        SILL_BURN(Cut.ENTRY_LISTEN, Speaker.PRISONER, Expression.NEUTRAL, "이제 됐어. 태워."),
        SILL_WITNESS(Cut.ENTRY_LISTEN, Speaker.WATCHMAN, Expression.TENSE, "그런데 그 애가 이 마을에 계속 있었다는 걸 아는 사람도 있을 텐데?"),
        SILL_SMITH(Cut.ENTRY_LISTEN, Speaker.PRISONER, Expression.NEUTRAL, "그래서 만복을 데려오라고 한 거잖아."),
        SILL_HAND(Cut.ENTRY_LISTEN, "민우가 입을 틀어막았다."),
        SILL_FEAR(Cut.ENTRY_LISTEN, Speaker.MINU, Expression.SURPRISED, "만복 아저씨까지……?"),

        // 20-4B. 덧문 소리에 이미 들켰다.
        HIDE_GUARD(Cut.EMBER_CAUGHT, Speaker.WATCHMAN, Expression.TENSE, "제가 확인해 보겠습니다."),
        HIDE_CHAIR(Cut.RECORD_HIDE, "의자가 바닥에 끌리는 소리가 들렸다. 이어서 정문 쪽으로 발소리가 가까워졌다."),
        HIDE_THINK(Cut.RECORD_HIDE, Speaker.MINU, Expression.TENSE, "어떡하지? 곧 나올 텐데…."),
        HIDE_CHOICE(Cut.ENTRY_HIDE, "골목으로 빠지면 장부를 두고 가야 한다. 창문으로 들어가면 검은 외투의 남자와 단둘이 남는다."),
        HIDE_ALLEY(Cut.ENTRY_ALLEY, "대원이 문을 열고 고개를 돌리기 전에 민우는 좁은 골목으로 몸을 날렸다. 등 뒤로 대원의 발소리가 멀어졌다."),
        HIDE_INSIDE(Cut.ENTRY_CLIMB, "대원이 정문에서 멀어지자 민우가 창턱을 넘었다. 장부 앞에 있던 남자와 눈이 마주쳤다."),
        HIDE_SURPRISE(Cut.ENTRY_CLIMB, Speaker.PRISONER, Expression.SURPRISED, "네가 왜 여기 있어?"),
        HIDE_LATE(Cut.ENTRY_ALLEY, "민우가 망설이는 사이 대원이 모퉁이까지 나왔다. 민우가 골목으로 뛰어들자 뒤에서 발소리가 따라붙었다."),
        HIDE_HALT(Cut.ENTRY_ALLEY, Speaker.WATCHMAN, Expression.ANGRY, "거기 서!"),

        // 20-4C. 이름을 보지 않고 돌아왔다.
        RELAY_TELL(Cut.EMBER_CALL, Speaker.MINU, Expression.TENSE, "대장님! 아까 그 남자랑 경비대원이 한패예요!"),
        RELAY_PAIR(Cut.EMBER_CALL, Speaker.HYEONGSEO, Expression.SURPRISED, "뭐라고?"),
        RELAY_PLAN(Cut.EMBER_CALL, Speaker.MINU, Expression.TENSE, "다른 대원분을 돌려보내고 둘이서 장부를 태우려고 해요!"),
        RELAY_ASK(Cut.EMBER_CALL, Speaker.HYEONGSEO, Expression.TENSE, "무슨 장부?"),
        RELAY_TIME(Cut.EMBER_CALL, Speaker.MINU, Expression.NEUTRAL, "어제 해 질 무렵에 마을로 들어온 사람을 찾고 있었어요."),
        RELAY_ENTRY(Cut.EMBER_CALL, Speaker.HYEONGSEO, Expression.TENSE, "동문 출입 장부……."),
        RELAY_HURRY(Cut.EMBER_CALL, Speaker.HYEONGSEO, Expression.TENSE, "서두르자. 아직 늦지 않았을지도 몰라."),

        // 20-5. 형서를 도울 대원들을 부른다.
        AID_DOOR(Cut.ENTRY_DUEL, "민우가 장부를 품에 안고 정문 쪽으로 물러섰다. 등 뒤에서 형서가 검을 든 대원과 맞서고 있었다."),
        AID_CAPTAIN(Cut.ENTRY_DUEL, Speaker.MINU, Expression.TENSE, "대장님……."),
        AID_SWORD(Cut.ENTRY_DUEL, "초소 안에서 칼날이 부딪히는 소리가 들렸다."),
        AID_GO(Cut.ENTRY_DUEL, Speaker.HYEONGSEO, Expression.ANGRY, "민우야! 장부 가지고 창고로 가!"),
        AID_WORRY(Cut.ENTRY_DUEL, Speaker.MINU, Expression.TENSE, "그런데 대장님은요?"),
        AID_HELP(Cut.ENTRY_DUEL, Speaker.HYEONGSEO, Expression.TENSE, "난 괜찮아! 철용이한테 지원을 보내 달라고 해!"),
        AID_YES(Cut.ENTRY_DUEL, Speaker.MINU, Expression.TENSE, "네!"),
        AID_RUN(Cut.ENTRY_DUEL, "민우는 장부를 꼭 끌어안고 초소를 빠져나와 창고로 향했다."),
        AID_GUARDS(Cut.ENTRY_HELP, "창고에 도착한 민우가 철용에게 상황을 설명했다. 철용은 곧바로 경비대원 두 명을 초소로 보냈다."),
        AID_ASK(Cut.ENTRY_HELP, Speaker.CHEOLYONG, Expression.NEUTRAL, "그런데 무슨 장부길래 그놈들이 그렇게까지 하는 거냐?"),
        AID_UNKNOWN(Cut.ENTRY_HELP, Speaker.MINU, Expression.NEUTRAL, "저도 아직 안 봤어요."),
        AID_OPEN(Cut.ENTRY_PARTNER, Speaker.CHEOLYONG, Expression.NEUTRAL, "어디 한번 보자."),
        AID_BURNT(Cut.ENTRY_SOOT, "철용이 검게 그을린 장부를 조심스럽게 펼쳤다."),
        AID_DAMAGE(Cut.ENTRY_SOOT, Speaker.CHEOLYONG, Expression.TENSE, "많이 탔구나."),
        AID_SORRY(Cut.ENTRY_SOOT, Speaker.MINU, Expression.SAD, "조금만 더 빨리 가져왔으면 됐는데…."),
        AID_COMFORT(Cut.ENTRY_SOOT, Speaker.CHEOLYONG, Expression.NEUTRAL, "그래도 이만큼이나 건져 왔잖아. 잘했다."),
        AID_INK(Cut.ENTRY_SOOT, "철용이 남아 있는 글씨를 살펴보다가 손을 멈췄다."),
        AID_JOB(Cut.ENTRY_SOOT, Speaker.CHEOLYONG, Expression.NEUTRAL, "대장장이 견습생?"),
        AID_WHAT(Cut.ENTRY_SOOT, Speaker.MINU, Expression.SURPRISED, "네?"),
        AID_CROSS(Cut.ENTRY_SOOT, Speaker.CHEOLYONG, Expression.NEUTRAL, "어제 강 건너에서 대장장이 견습생이 한 명 들어왔다는데?"),
        AID_LOST(Cut.ENTRY_SOOT, "이름이 적혀 있어야 할 부분은 불에 타 사라져 있었다."),

        // 20-6A. 목소리를 들은 남자
        REACH_FACE(Cut.ENTRY_FACE, Speaker.PRISONER, Expression.SURPRISED, "너……."),
        REACH_CLOSE(Cut.ENTRY_FACE, "남자가 창문 쪽으로 성큼성큼 다가왔다."),
        REACH_NAME(Cut.ENTRY_FACE, Speaker.PRISONER, Expression.NEUTRAL, "네가 민우구나."),
        REACH_HOW(Cut.ENTRY_FACE, Speaker.MINU, Expression.SURPRISED, "제 이름을 어떻게……?"),
        REACH_INVITE(Cut.ENTRY_FACE, Speaker.PRISONER, Expression.NEUTRAL, "마침 잘됐네. 너도 같이 가자."),
        REACH_ARM(Cut.ENTRY_REACH, "남자가 창문 밖으로 손을 뻗었다."),

        // 20-6B. 덧문으로 대원의 시선을 끌었다.
        TWIST_WRIST(Cut.ENTRY_TWIST, "형서가 뒤에서 대원의 손목을 비틀어 제압했다."),
        TWIST_CRY(Cut.ENTRY_TWIST, Speaker.WATCHMAN, Expression.ANGRY, "으악!"),
        TWIST_DROP(Cut.ENTRY_TWIST, "바닥에 검이 떨어졌다."),
        TWIST_STOP(Cut.ENTRY_TWIST, Speaker.HYEONGSEO, Expression.ANGRY, "움직이지 마!"),
        TWIST_WARN(Cut.ENTRY_TWIST, Speaker.MINU, Expression.SURPRISED, "대장님! 저 사람 도망가요!"),
        TWIST_LOOK(Cut.ENTRY_KNEEL, "형서가 정문 쪽을 돌아봤다. 이미 남자의 모습은 보이지 않았다."),
        TWIST_SAFE(Cut.ENTRY_KNEEL, Speaker.HYEONGSEO, Expression.TENSE, "민우야, 다친 데 없어?"),
        TWIST_LEAF(Cut.ENTRY_KNEEL, Speaker.MINU, Expression.NEUTRAL, "네. 그런데 저 사람이 장부에서 한 장을 찢어 갔어요!"),
        TWIST_WHAT(Cut.ENTRY_KNEEL, Speaker.HYEONGSEO, Expression.SURPRISED, "뭐?"),
        TWIST_DOWN(Cut.ENTRY_KNEEL, "형서가 붙잡은 대원을 내려다봤다."),
        TWIST_DEMAND(Cut.ENTRY_KNEEL, Speaker.HYEONGSEO, Expression.ANGRY, "거기에 뭐가 적혀 있었지?"),

        // 20-6C. 창고 쪽으로 도망치는 남자
        FIGHT_OUT(Cut.ENTRY_SPLIT, "형서가 대원의 검을 막아 내는 사이, 검은 외투의 남자가 정문을 빠져나와 창고 쪽으로 달아났다."),
        FIGHT_PAPER(Cut.ENTRY_SPLIT, Speaker.MINU, Expression.TENSE, "저 사람이 가져간 종이를 찾아야 하는데…."),
        FIGHT_CRASH(Cut.ENTRY_SPLIT, "초소 안에서 무언가 넘어지는 소리가 들렸다."),
        FIGHT_CALL(Cut.ENTRY_SPLIT, Speaker.MINU, Expression.SURPRISED, "대장님!"),
        FIGHT_CHOICE(Cut.ENTRY_SPLIT, "남자가 골목을 벗어나기 직전이다. 지금 뒤쫓으면 형서는 혼자 대원을 상대해야 한다."),
        FIGHT_FOLLOW(Cut.ENTRY_TRAIL, "민우가 남자를 뒤쫓아 골목으로 뛰어들었다. 빗소리에 칼 부딪히는 소리가 묻혔다."),
        FIGHT_HELP(Cut.ENTRY_ENTER, "민우는 창문에서 몸을 돌려 정문으로 뛰어들었다. 발밑에 넘어진 의자가 걸렸다."),
        FIGHT_SHOUT(Cut.ENTRY_ENTER, Speaker.MINU, Expression.TENSE, "대장님, 저 왔어요!"),
        FIGHT_LATE(Cut.ENTRY_ENTER, "남자는 골목 너머로 사라졌다. 민우가 뒤늦게 문간에 다다랐을 때, 대원은 형서를 향해 다시 검을 내리치고 있었다."),

        // 20-7. 형서와 확인하는 경로
        ENTRY_DATE(Cut.ENTRY_CAPTAIN, Speaker.HYEONGSEO, Expression.NEUTRAL, "어제 해 질 무렵에 강 건너에서 한 사람이 들어왔네."),
        ENTRY_WHO(Cut.ENTRY_CAPTAIN, Speaker.MINU, Expression.NEUTRAL, "누군데요?"),
        ENTRY_PAUSE(Cut.ENTRY_CAPTAIN, Speaker.HYEONGSEO, Expression.SURPRISED, "……민우?"),
        ENTRY_REPLY(Cut.ENTRY_CAPTAIN, Speaker.MINU, Expression.NEUTRAL, "네?"),
        ENTRY_YOURS(Cut.ENTRY_CAPTAIN, Speaker.HYEONGSEO, Expression.TENSE, "여기 네 이름이 적혀 있어."),

        // 철용과 확인하는 경로
        ENTRY_START(Cut.ENTRY_PARTNER, Speaker.CHEOLYONG, Expression.NEUTRAL, "어디 보자. 어제 해 질 무렵이면……."),
        ENTRY_COMPARE(Cut.ENTRY_PARTNER, "철용이 장부와 민우의 얼굴을 번갈아 바라봤다."),
        ENTRY_WHY(Cut.ENTRY_PARTNER, Speaker.MINU, Expression.NEUTRAL, "왜 그러세요?"),
        ENTRY_TRIP(Cut.ENTRY_PARTNER, Speaker.CHEOLYONG, Expression.TENSE, "민우야. 너 어제 강 건너에 다녀왔냐?"),
        ENTRY_DENY(Cut.ENTRY_PARTNER, Speaker.MINU, Expression.SURPRISED, "아뇨. 갑자기 왜요?"),
        ENTRY_HERE(Cut.ENTRY_PARTNER, Speaker.CHEOLYONG, Expression.TENSE, "여기 네 이름이 적혀 있는데?"),

        // 어느 쪽이든 원본이 남아 있을 때만 보여 준다.
        ENTRY_MINE(Cut.ENTRY_PAGE, Speaker.MINU, Expression.SURPRISED, "제 이름이요?"),
        ENTRY_READ(Cut.ENTRY_PAGE, "민우가 장부를 가까이 들여다봤다."),
        ENTRY_FORGE(Cut.ENTRY_PAGE, Speaker.MINU, Expression.TENSE, "전 어제 하루 종일 대장간에 있었어요. 해 질 때까지 만복 아저씨랑 같이 일했고요."),
        ENTRY_FINGER(Cut.ENTRY_PAGE, "민우의 시선이 이름 옆에 적힌 글씨로 옮겨갔다."),
        ENTRY_JOB(Cut.ENTRY_PAGE, "대장장이 견습생."),
        ENTRY_REALIZE(Cut.ENTRY_PAGE, Speaker.MINU, Expression.TENSE, "이름만 같은 사람이 아니네요……."),

        // 21-1. 초소에서 원본을 확보했다.
        ASK_DENY(Cut.ENTRY_CAPTAIN, Speaker.MINU, Expression.TENSE, "대장님, 정말 저 아니에요."),
        ASK_KNOW(Cut.ENTRY_CAPTAIN, Speaker.HYEONGSEO, Expression.NEUTRAL, "널 의심하는 건 아니야."),
        ASK_HUH(Cut.ENTRY_CAPTAIN, Speaker.MINU, Expression.SURPRISED, "네?"),
        ASK_BLADE(Cut.ENTRY_CAPTAIN, Speaker.HYEONGSEO, Expression.NEUTRAL, "어젯밤에 내가 직접 너한테 검을 맡겼지. 해 질 무렵에도 대장간에 있었다면 만복 아저씨가 확인해 주실 수 있겠네."),
        ASK_YES(Cut.ENTRY_CAPTAIN, Speaker.MINU, Expression.NEUTRAL, "네. 아저씨께 여쭤보세요."),
        ASK_WHY(Cut.ENTRY_CAPTAIN, Speaker.HYEONGSEO, Expression.TENSE, "우선 기록을 쓴 대원에게 누가 들어왔는지 직접 확인해 보자."),
        ASK_TIED(Cut.WITNESS_QUESTION, "형서가 장부를 들고 기둥에 묶인 대원에게 다가갔다."),
        ASK_WATCH(Cut.WITNESS_QUESTION, Speaker.HYEONGSEO, Expression.NEUTRAL, "어제 해 질 무렵에 동문을 지킨 게 너희 둘이었지?"),
        ASK_SILENT(Cut.WITNESS_QUESTION, "대원은 대답하지 않았다."),
        ASK_ANSWER(Cut.WITNESS_QUESTION, Speaker.HYEONGSEO, Expression.ANGRY, "대답해."),
        ASK_GUARD(Cut.WITNESS_SHAME, Speaker.WATCHMAN, Expression.TENSE, "……예."),
        ASK_WRITE(Cut.WITNESS_KNEEL, Speaker.HYEONGSEO, Expression.NEUTRAL, "그럼 이 기록도 네가 썼어?"),
        ASK_ADMIT(Cut.WITNESS_KNEEL, Speaker.WATCHMAN, Expression.TENSE, "제가 쓴 건 맞습니다."),
        ASK_FACE(Cut.WITNESS_KNEEL, Speaker.HYEONGSEO, Expression.TENSE, "잘 봐. 어제 들어온 사람이 이 아이야?"),
        ASK_LIFT(Cut.WITNESS_QUESTION, "대원이 천천히 고개를 들어 민우를 바라봤다."),
        ASK_NO(Cut.WITNESS_QUESTION, Speaker.WATCHMAN, Expression.NEUTRAL, "아닙니다."),
        ASK_WHO(Cut.WITNESS_KNEEL, Speaker.HYEONGSEO, Expression.NEUTRAL, "그럼 누구였지?"),
        ASK_UNSURE(Cut.WITNESS_SHAME, Speaker.WATCHMAN, Expression.TENSE, "그건 저도 모릅니다."),
        ASK_DOUBT(Cut.WITNESS_KNEEL, Speaker.HYEONGSEO, Expression.TENSE, "네가 직접 적었다며?"),
        ASK_PROXY(Cut.WITNESS_SHAME, Speaker.WATCHMAN, Expression.TENSE, "같이 온 사람이 대신 대답했습니다. 전 들은 대로 적었을 뿐입니다."),
        ASK_COMPANY(Cut.WITNESS_SHAME, Speaker.MINU, Expression.NEUTRAL, "같이 온 사람이요?"),
        ASK_PORTER(Cut.WITNESS_SHAME, Speaker.WATCHMAN, Expression.NEUTRAL, "나루에서 짐을 나르는 사람입니다."),
        ASK_HAT(Cut.WITNESS_QUESTION, Speaker.MINU, Expression.SURPRISED, "혹시 밀짚모자를 쓰고 있었어요?"),
        ASK_FLINCH(Cut.WITNESS_SHAME, "대원의 눈동자가 흔들렸다."),
        ASK_CONFIRM(Cut.WITNESS_SHAME, Speaker.WATCHMAN, Expression.TENSE, "……예."),

        // 21-2. 창고 앞에서 남은 기록에 따라 대화를 달리한다.
        CART_NAME(Cut.ENTRY_PARTNER, Speaker.MINU, Expression.TENSE, "아저씨, 누가 제 이름을 쓰고 다니는 걸까요?"),
        CART_FAKE(Cut.ENTRY_PARTNER, Speaker.CHEOLYONG, Expression.TENSE, "글쎄다. 내 이름을 댄 놈도 있었는데 네 이름까지……."),
        CART_KNOW(Cut.ENTRY_PARTNER, Speaker.MINU, Expression.NEUTRAL, "두 사람이 서로 아는 사이일까요?"),
        CART_MAYBE(Cut.ENTRY_PARTNER, Speaker.CHEOLYONG, Expression.NEUTRAL, "그럴 수도 있겠구나."),
        CART_JOB(Cut.ENTRY_SOOT, Speaker.MINU, Expression.NEUTRAL, "그런데 이 마을에 다른 대장간이 또 있나요?"),
        CART_ONLY(Cut.ENTRY_SOOT, Speaker.CHEOLYONG, Expression.NEUTRAL, "아니. 만복 어르신 대장간이 유일하지."),
        CART_NEW(Cut.ENTRY_SOOT, Speaker.MINU, Expression.TENSE, "만복 아저씨한테 새로 일을 배우러 온 사람도 없었는데……."),
        CART_PAUSE(Cut.ENTRY_SOOT, Speaker.CHEOLYONG, Expression.SURPRISED, "잠깐만. 대장장이 견습생이라고?"),
        CART_RECALL(Cut.ENTRY_PARTNER, Speaker.CHEOLYONG, Expression.NEUTRAL, "그러고 보니 어제 저녁에 이상한 일이 하나 있었어."),
        CART_WHAT(Cut.ENTRY_PARTNER, Speaker.MINU, Expression.NEUTRAL, "무슨 일이요?"),
        CART_DUSK(Cut.WITNESS_DUSK, Speaker.CHEOLYONG, Expression.NEUTRAL, "동문 근처를 순찰하다가 낯선 아이를 한 명 봤거든."),
        CART_PAIR(Cut.WITNESS_DUSK, Speaker.CHEOLYONG, Expression.NEUTRAL, "나루에서 일하는 짐꾼이랑 같이 들어오던 아이였어."),
        CART_PORTER(Cut.WITNESS_DUSK, Speaker.MINU, Expression.SURPRISED, "짐꾼이요?"),
        CART_PIN(Cut.WITNESS_DUSK, Speaker.CHEOLYONG, Expression.NEUTRAL, "그래. 내 장식을 대장간에 맡겨 달라고 부탁했던 그 사람이야."),
        CART_HAT(Cut.WITNESS_DUSK, Speaker.MINU, Expression.SURPRISED, "밀짚모자를 쓴 그 사람이요?"),
        CART_RIGHT(Cut.WITNESS_DUSK, Speaker.CHEOLYONG, Expression.NEUTRAL, "그래."),
        CART_CHILD(Cut.WITNESS_HOOD, Speaker.MINU, Expression.NEUTRAL, "그 아이는 어떻게 생겼어요?"),
        CART_SHADOW(Cut.WITNESS_HOOD, Speaker.CHEOLYONG, Expression.TENSE, "얼굴은 제대로 못 봤어. 그런데……."),
        CART_HEIGHT(Cut.WITNESS_HEIGHT, "철용은 장부를 덮고 민우의 머리 위에 손을 들어 키를 가늠해 봤다."),
        CART_MATCH(Cut.WITNESS_HEIGHT, Speaker.CHEOLYONG, Expression.TENSE, "키도 그렇고, 체격도 딱 너만 했어."),

        // 21-3. 장부를 찢고 도주한 대원이 신호를 보냈다.
        HUSH_LAMP(Cut.WITNESS_LAMP, "형서는 입술에 검지를 대고 창가에 남은 등잔불을 껐다."),
        HUSH_SAME(Cut.WITNESS_LAMP, Speaker.HYEONGSEO, Expression.TENSE, "아까도 똑같은 소리가 났다고?"),
        HUSH_REPLY(Cut.WITNESS_LAMP, Speaker.MINU, Expression.TENSE, "네. 한 사람이 세 번 두드리면 다른 사람이 두 번 두드렸어요."),
        HUSH_TWO(Cut.WITNESS_WATCH, Speaker.HYEONGSEO, Expression.TENSE, "……밖에 적어도 두 명은 있겠네."),
        HUSH_STEPS(Cut.WITNESS_WATCH, "형서는 정문 옆에 바짝 붙었다. 민우가 덧문 틈으로 밖을 내다보자 두 사람이 처마 밑에서 만났다."),
        HUSH_ASK(Cut.WITNESS_WATCH, Speaker.UNKNOWN_VOICE, Expression.NEUTRAL, "가져왔어?"),
        HUSH_GIVE(Cut.WITNESS_PASS, Speaker.WATCHMAN, Expression.TENSE, "여기 있습니다."),
        HUSH_OPEN(Cut.WITNESS_READ, "종이를 펼치는 소리가 들렸다."),
        HUSH_ONLY(Cut.WITNESS_READ, Speaker.UNKNOWN_VOICE, Expression.NEUTRAL, "이것밖에 없어?"),
        HUSH_CAPTAIN(Cut.WITNESS_READ, Speaker.WATCHMAN, Expression.TENSE, "대장님이 갑자기 들이닥치는 바람에……."),
        HUSH_REST(Cut.WITNESS_READ, Speaker.UNKNOWN_VOICE, Expression.NEUTRAL, "나머지는?"),
        HUSH_BURN(Cut.WITNESS_READ, Speaker.WATCHMAN, Expression.TENSE, "불을 붙이고 나오긴 했는데, 다 탔는지는 모르겠습니다."),
        HUSH_FAIL(Cut.WITNESS_READ, Speaker.UNKNOWN_VOICE, Expression.ANGRY, "쓸모없는 놈."),
        HUSH_SCORCH(Cut.WITNESS_READ, Speaker.WATCHMAN, Expression.TENSE, "장부에 불이 옮겨붙는 것까지 확인했습니다."),
        HUSH_GOOD(Cut.WITNESS_READ, Speaker.UNKNOWN_VOICE, Expression.NEUTRAL, "그래. 그럼 됐어."),
        HUSH_HAT(Cut.WITNESS_READ, "남자가 종이를 접어 품에 넣었다. 고개를 들자 밀짚모자 아래로 낯익은 얼굴이 드러났다."),
        HUSH_GASP(Cut.WITNESS_WATCH, Speaker.MINU, Expression.SURPRISED, "……!"),
        HUSH_KNOW(Cut.WITNESS_WATCH, Speaker.HYEONGSEO, Expression.TENSE, "누군지 알겠어?"),
        HUSH_LIE(Cut.WITNESS_WATCH, Speaker.MINU, Expression.TENSE, "그 사람이에요. 가짜 명령서를 들고 만복 아저씨를 찾아갔던 사람."),
        HUSH_RETURN(Cut.WITNESS_FORK, "밀짚모자 남자가 골목으로 향했다. 대원은 불이 꺼진 초소 쪽으로 되돌아왔다."),
        HUSH_SPLIT(Cut.WITNESS_WATCH, Speaker.HYEONGSEO, Expression.TENSE, "저 대원을 붙잡는 사이에 종이를 들고 간 놈은 놓칠 텐데……."),
        HUSH_CHOICE(Cut.WITNESS_FORK, "형서가 남자를 쫓아가면 민우 혼자 대원을 막아야 한다. 둘이 대원을 붙잡는 동안엔 남자가 달아날 것이다."),
        HUSH_CHASE(Cut.WITNESS_WATCH, Speaker.MINU, Expression.TENSE, "대장님, 종이를 가져간 사람을 쫓아가세요!"),
        HUSH_MOVE(Cut.WITNESS_DOOR, "대원이 문을 여는 순간 형서가 어깨로 대원을 밀치고 밀짚모자 남자를 뒤쫓았다."),
        HUSH_SLIP(Cut.WITNESS_FLEE, "민우가 문간에 다다랐을 때 대원은 벌써 반대편 골목으로 달아나고 있었다."),
        HUSH_CATCH(Cut.WITNESS_WATCH, Speaker.MINU, Expression.TENSE, "저 대원부터 붙잡아요. 두 사람이 어디서 만나기로 했는지 알지도 몰라요."),
        HUSH_ENTER(Cut.WITNESS_DOOR, "문을 열고 들어온 대원이 형서와 눈이 마주쳤다."),
        HUSH_POINT(Cut.WITNESS_DOOR, Speaker.HYEONGSEO, Expression.ANGRY, "손 보여. 천천히."),
        HUSH_HOLD(Cut.WITNESS_BOUND, "형서가 대원을 제압하자 민우가 벽에 걸린 밧줄을 가져왔다. 둘은 대원을 기둥에 묶었다. 밖에선 발소리가 멀어졌다."),
        HUSH_TIMEOUT(Cut.WITNESS_DOOR, "두 사람이 망설이는 사이 문이 열렸다. 대원이 안을 들여다보다가 다급히 뒤를 돌아봤다."),
        HUSH_CRY(Cut.WITNESS_DOOR, Speaker.WATCHMAN, Expression.ANGRY, "들켰습니다! 뛰세요!"),
        HUSH_GONE(Cut.WITNESS_WATCH, "대원이 문을 힘껏 닫았다. 형서가 다시 문을 열었을 때는 두 사람 모두 골목 너머로 사라진 뒤였다."),

        // 21-4. 창문을 두드린 경우와 지켜본 경우
        SHOW_ASK(Cut.ENTRY_KNOCK, Speaker.MINU, Expression.TENSE, "그 장부에 뭐가 적혀 있는데요?"),
        SHOW_WARN(Cut.ENTRY_KNOCK, Speaker.WATCHMAN, Expression.ANGRY, "네가 알 것 없어. 당장 돌아가!"),
        SHOW_TELL(Cut.ENTRY_KNOCK, Speaker.MINU, Expression.TENSE, "대장님한테 다 말씀드릴 거예요."),
        SHOW_STOP(Cut.ENTRY_KNOCK, "장부를 덮으려던 대원의 손이 멈췄다."),
        SHOW_SURE(Cut.WITNESS_SHOW, Speaker.WATCHMAN, Expression.NEUTRAL, "……정말 그래도 괜찮겠어?"),
        SHOW_WHAT(Cut.WITNESS_SHOW, Speaker.MINU, Expression.SURPRISED, "뭐가요?"),
        SHOW_NAME(Cut.WITNESS_SHOW, Speaker.WATCHMAN, Expression.NEUTRAL, "여기 적힌 이름을 대장님이 보셔도 괜찮겠냐고."),
        SHOW_LINE(Cut.WITNESS_SHOW, "대원이 장부를 창가로 가져왔다. 손가락 사이로 이름 하나가 보였다."),
        SHOW_MINE(Cut.WITNESS_SHOW, Speaker.MINU, Expression.SURPRISED, "……제 이름이 왜 거기에 있어요?"),
        TAIL_STEPS(Cut.WITNESS_TAIL, "대원이 초소를 나섰다. 민우는 대원이 모퉁이를 돌 때까지 기다렸다가 뒤를 밟았다."),
        TAIL_SORRY(Cut.WITNESS_TAIL, Speaker.WATCHMAN, Expression.TENSE, "늦어서 죄송합니다."),
        TAIL_ASK(Cut.WITNESS_TAIL, Speaker.UNKNOWN_VOICE, Expression.NEUTRAL, "아무도 따라오지 않았겠지?"),
        TAIL_NO(Cut.WITNESS_TAIL, Speaker.WATCHMAN, Expression.NEUTRAL, "예."),
        TAIL_GET(Cut.WITNESS_PASS, "밀짚모자를 쓴 남자가 손을 내밀었다. 대원이 품에서 접어 둔 종이를 꺼내 그 손에 올려놓았다."),
        TAIL_AGAIN(Cut.WITNESS_READ, Speaker.MINU, Expression.TENSE, "또 저 사람이야……?"),

        // 재이에게 소식을 들은 세 경로
        RUN_DODGE(Cut.WITNESS_CHASE, "민우는 모퉁이를 돌자마자 나무 상자 뒤로 몸을 숨겼다. 대원의 발소리가 바로 앞을 지나쳤다."),
        RUN_WAIT(Cut.WITNESS_REST, "발소리가 멀어진 뒤에야 민우는 돌계단 아래로 빠져나왔다."),
        RUN_FORGE(Cut.WITNESS_REST, "민우는 창문에서 조용히 물러났다. 대장간으로 가려고 돌계단 아래까지 단숨에 달렸다."),
        RUN_SWIFT(Cut.WITNESS_REST, "민우는 돌계단 아래에 다다라서야 걸음을 멈췄다."),
        RUN_BREATH(Cut.WITNESS_REST, Speaker.MINU, Expression.TENSE, "하아…… 하아……."),
        RUN_SAFE(Cut.WITNESS_REST, Speaker.MINU, Expression.TENSE, "따라오지는 않았나 봐."),
        RUN_CALL(Cut.WITNESS_MEET, Speaker.JAEI, Expression.SURPRISED, "민우 씨?"),
        RUN_JAEI(Cut.WITNESS_MEET, Speaker.MINU, Expression.SURPRISED, "재이 씨!"),
        RUN_SEARCH(Cut.WITNESS_MEET, Speaker.JAEI, Expression.TENSE, "마침 잘 만났어요. 다들 민우 씨를 찾고 있어요!"),
        RUN_WHY(Cut.WITNESS_MEET, Speaker.MINU, Expression.SURPRISED, "저를요? 무슨 일인데요?"),
        RUN_NEWS(Cut.WITNESS_NEWS, Speaker.JAEI, Expression.TENSE, "대장간 앞을 지키던 경비대원분이 오셨는데……."),
        RUN_PAUSE(Cut.WITNESS_NEWS, "재이는 잠시 말을 멈췄다."),
        RUN_MISSING(Cut.WITNESS_NEWS, Speaker.JAEI, Expression.TENSE, "만복 어르신이 사라지셨대요."),

        // 21-5. 창턱을 넘은 경우와 밖에서 붙잡힌 경우
        LURE_ORDER(Cut.ENTRY_CLIMB, Speaker.MINU, Expression.TENSE, "그 장부 내려놔요."),
        LURE_LAUGH(Cut.WITNESS_OFFER, Speaker.PRISONER, Expression.NEUTRAL, "허, 제 발로 들어올 줄은 몰랐는데."),
        LURE_SMITH(Cut.WITNESS_OFFER, Speaker.MINU, Expression.TENSE, "왜 자꾸 만복 아저씨를 찾는 거예요?"),
        LURE_WHY(Cut.WITNESS_OFFER, Speaker.PRISONER, Expression.NEUTRAL, "그 영감한테 물어볼 게 있었거든. 너한테도 그렇고."),
        LURE_ME(Cut.WITNESS_OFFER, Speaker.MINU, Expression.SURPRISED, "저한테도요?"),
        LURE_BOOK(Cut.WITNESS_OFFER, "남자가 책상 너머로 장부를 밀었다. 민우가 한 걸음 다가섰다."),
        LURE_READ(Cut.WITNESS_OFFER, Speaker.PRISONER, Expression.NEUTRAL, "이게 누구 이름인지 읽어 보겠어?"),
        LURE_NAME(Cut.WITNESS_OFFER, Speaker.MINU, Expression.SURPRISED, "……민우?"),
        LURE_CATCH(Cut.WITNESS_WRIST, "민우가 장부에 손을 뻗는 순간 남자가 손목을 낚아챘다."),
        GRIP_CATCH(Cut.WITNESS_SLEEVE, "형서가 대원의 검을 막는 사이, 창밖으로 뻗어 나온 손이 민우의 소매를 움켜쥐었다."),
        GRIP_NO(Cut.WITNESS_SLEEVE, Speaker.MINU, Expression.TENSE, "이거 놔요!"),
        GRIP_STILL(Cut.WITNESS_SLEEVE, Speaker.PRISONER, Expression.NEUTRAL, "가만히 있어. 다치게 할 생각은 없으니까."),
        GRIP_CRY(Cut.WITNESS_SLEEVE, Speaker.MINU, Expression.ANGRY, "놓으라고요!"),
        GRIP_TEST(Cut.WITNESS_SLEEVE, "손을 뿌리치세요."),
        GRIP_FREE(Cut.WITNESS_FREE, "민우가 몸을 틀어 남자의 손을 뿌리쳤다."),
        GRIP_GASP(Cut.WITNESS_FREE, Speaker.PRISONER, Expression.SURPRISED, "이런……!"),
        GRIP_BACK(Cut.WITNESS_FREE, "민우는 남자의 손이 닿지 않는 곳까지 물러섰다."),
        GRIP_WHY(Cut.WITNESS_FREE, Speaker.MINU, Expression.TENSE, "저한테 대체 왜 이러는 거예요?"),
        GRIP_REPLY(Cut.WITNESS_FREE, Speaker.PRISONER, Expression.NEUTRAL, "네가 아직 여기 있으면 곤란하거든."),
        GRIP_FAIL(Cut.WITNESS_SLEEVE, "남자가 민우의 팔을 더 단단히 붙잡았다."),
        GRIP_WHERE(Cut.WITNESS_SLEEVE, Speaker.MINU, Expression.TENSE, "왜…… 왜 저를 데려가려고 하는 거예요?"),
        GRIP_KNOW(Cut.WITNESS_SLEEVE, Speaker.PRISONER, Expression.NEUTRAL, "걱정하지 마. 네가 아는 사람도 거기 있으니까."),
        GRIP_WHO(Cut.WITNESS_SLEEVE, Speaker.MINU, Expression.SURPRISED, "제가 아는 사람이요?"),
        GRIP_SMITH(Cut.WITNESS_SLEEVE, Speaker.PRISONER, Expression.NEUTRAL, "만복이라고 했던가?"),

        // 21-6. 합류 위치와 전투 결과
        LOST_BOOK(Cut.WITNESS_ENTRANCE, Speaker.HYEONGSEO, Expression.TENSE, "민우야, 장부를 통째로 가져갔어."),
        LOST_WATCH(Cut.WITNESS_FLEE, "민우가 다시 고개를 들었을 때는 대원이 이미 달아난 뒤였다. 골목 쪽에서 형서의 목소리가 들렸다."),
        LOST_CALL(Cut.WITNESS_OUTSIDE, Speaker.HYEONGSEO, Expression.TENSE, "민우야! 수레 옆에 있던 대원이 네가 이쪽으로 갔다더구나. 괜찮아?"),
        LOST_FIRE(Cut.WITNESS_OUTSIDE, "불이 났다는 외침을 듣고 달려온 형서가 민우를 초소 밖으로 데리고 나왔다."),
        LOST_SILENCE(Cut.ENTRY_KNEEL, "대원은 이를 악문 채 대답하지 않았다. 형서는 대원을 기둥에 묶은 뒤 밖으로 나가 민우와 합류했다."),
        LOST_HELP(Cut.ENTRY_ENTER, "민우가 발밑의 의자를 대원 쪽으로 힘껏 밀었다. 대원이 발을 헛디뎠다."),
        LOST_PIN(Cut.ENTRY_KNEEL, "형서가 그 틈에 대원의 팔을 꺾어 검을 떨어뜨렸다."),
        LOST_SAFE(Cut.ENTRY_KNEEL, Speaker.HYEONGSEO, Expression.TENSE, "고마워, 민우야. 다친 데 없지?"),
        LOST_WOUND(Cut.ENTRY_ENTER, "대원의 칼끝이 형서의 팔을 스쳤다. 형서는 벽을 박차고 대원의 품으로 파고들었다."),
        LOST_WRIST(Cut.ENTRY_KNEEL, "형서가 대원의 손목을 비틀자 검이 바닥에 떨어졌다."),
        LOST_ARM(Cut.WITNESS_WOUND, Speaker.MINU, Expression.SURPRISED, "대장님, 팔에서 피가……!"),
        LOST_LATER(Cut.WITNESS_WOUND, Speaker.HYEONGSEO, Expression.TENSE, "얕게 베였어. 이 녀석부터 묶자."),
        LOST_BIND(Cut.ENTRY_TIED, "둘은 대원을 기둥에 묶은 뒤 달아난 남자를 찾으러 문밖으로 나섰다."),
        LOST_TRAIL(Cut.ENTRY_TRAIL, "민우는 골목 끝에서 속도를 늦췄다. 앞서가던 남자가 누군가에게 다가가고 있었다."),
        LOST_PASS(Cut.WITNESS_CLOAK, "검은 외투의 남자가 품에서 종이를 꺼냈다. 밀짚모자를 쓴 남자가 그것을 받아 들었다."),
        LOST_PAIR(Cut.WITNESS_EXCHANGE, Speaker.MINU, Expression.TENSE, "저 두 사람, 처음부터 저 종이를 노렸던 거야?"),
        LOST_GUARD(Cut.WITNESS_OUTSIDE, "초소 앞에 다급한 발소리가 울렸다. 대장간을 지키던 경비대원이 형서와 민우를 향해 달려왔다."),
        LOST_CAPTAIN(Cut.WITNESS_OUTSIDE, Speaker.WATCHMAN, Expression.TENSE, "대장님!"),
        LOST_ASK(Cut.WITNESS_OUTSIDE, Speaker.HYEONGSEO, Expression.TENSE, "무슨 일이야?"),
        LOST_GLANCE(Cut.WITNESS_OUTSIDE, "대원이 민우를 보고 잠시 말을 망설였다."),
        LOST_MISSING(Cut.WITNESS_OUTSIDE, Speaker.WATCHMAN, Expression.TENSE, "만복 어르신이 사라지셨습니다."),
        LOST_SHOCK(Cut.WITNESS_OUTSIDE, Speaker.MINU, Expression.SURPRISED, "네?"),
        LOST_ORDER(Cut.WITNESS_OUTSIDE, Speaker.HYEONGSEO, Expression.TENSE, "네가 대장간 앞을 지키고 있던 거 아니야?"),
        LOST_STAY(Cut.WITNESS_OUTSIDE, Speaker.WATCHMAN, Expression.TENSE, "계속 지키고 있었습니다! 문 앞을 떠난 적이 없습니다!"),
        LOST_HOW(Cut.WITNESS_OUTSIDE, Speaker.HYEONGSEO, Expression.TENSE, "그런데 어떻게 사라져?"),
        LOST_NOISE(Cut.WITNESS_POUND, Speaker.WATCHMAN, Expression.TENSE, "안에서 뭐가 떨어지는 소리가 났습니다. 문을 두드렸는데 아무 대답도 없으셨습니다."),
        LOST_BREAK(Cut.WITNESS_SHELF, Speaker.WATCHMAN, Expression.TENSE, "그래서 문을 부수고 들어갔더니……."),
        LOST_FALL(Cut.WITNESS_SHELF, "대장간 바닥에 연장이 흩어져 있었다. 벽에 기대 세워 둔 선반도 쓰러져 있었다."),
        LOST_HIDDEN(Cut.WITNESS_SECRET, Speaker.WATCHMAN, Expression.TENSE, "쓰러진 선반 뒤 바닥에 작은 문이 하나 있었습니다."),
        LOST_DOOR(Cut.WITNESS_SECRET, Speaker.HYEONGSEO, Expression.SURPRISED, "문?"),
        LOST_OPEN(Cut.WITNESS_SECRET, Speaker.WATCHMAN, Expression.TENSE, "예. 문이 열려 있었는데, 안쪽에 계단이 보였습니다."),
        LOST_WHERE(Cut.WITNESS_STUN, Speaker.HYEONGSEO, Expression.TENSE, "민우야. 그 문이 어디로 이어지는지 알아?"),
        LOST_PAUSE(Cut.WITNESS_STUN, Speaker.MINU, Expression.TENSE, "……."),
        LOST_AGAIN(Cut.WITNESS_STUN, Speaker.HYEONGSEO, Expression.TENSE, "민우야?"),
        LOST_FIRST(Cut.WITNESS_STUN, Speaker.MINU, Expression.SURPRISED, "저도 그런 문이 있는 건 처음 들어요."),

        // 22. 사라진 대장장이
        HOMECOMING_CHILD(Cut.WITNESS_BOUND, Speaker.HYEONGSEO, Expression.TENSE, "그 아이는 지금 어디 있지?"),
        HOMECOMING_UNKNOWN(Cut.WITNESS_BOUND, Speaker.WATCHMAN, Expression.TENSE, "모릅니다. 동문을 지나간 뒤로는 본 적이 없습니다."),
        HOMECOMING_BURN(Cut.WITNESS_BOUND, Speaker.HYEONGSEO, Expression.ANGRY, "그럼 장부는 왜 없애려고 했어?"),
        HOMECOMING_MUTE(Cut.WITNESS_BOUND, "대원은 고개를 숙인 채 입을 다물었다. 그때 밖에서 다급히 문을 두드리는 소리가 났다."),
        HOMECOMING_KNOCK(Cut.WITNESS_BOUND, Speaker.DOOR_VOICE, Expression.TENSE, "대장님! 안에 계십니까?"),
        HOMECOMING_REPORT(Cut.WITNESS_OUTSIDE, "대장간을 지키던 대원이 숨을 헐떡이며 초소 앞에 섰다."),
        HOMECOMING_GONE(Cut.WITNESS_OUTSIDE, Speaker.WATCHMAN, Expression.TENSE, "만복 어르신이 사라지셨습니다!"),
        HOMECOMING_DEPART(Cut.WITNESS_OUTSIDE, Speaker.HYEONGSEO, Expression.TENSE, "근처에 있는 대원들을 불러 모아. 민우야, 우린 대장간으로 가자."),
        HOMECOMING_BOTH(Cut.CELLAR_ARRIVE_PAIR, "두 사람은 대장간으로 달려가 부서진 문 안으로 들어갔다."),
        HOMECOMING_LIKE(Cut.WITNESS_HEIGHT, Speaker.MINU, Expression.SURPRISED, "그 아이가 저랑 그렇게 비슷했다고요?"),
        HOMECOMING_SAME(Cut.WITNESS_HEIGHT, Speaker.CHEOLYONG, Expression.TENSE, "그래. 처음엔 나도 너인 줄 알았으니까."),
        HOMECOMING_JAEI(Cut.CELLAR_ALERT, Speaker.JAEI, Expression.TENSE, "철용 아저씨! 민우 씨!"),
        HOMECOMING_WHY(Cut.CELLAR_ALERT, Speaker.CHEOLYONG, Expression.SURPRISED, "왜 그래? 또 무슨 일이야?"),
        HOMECOMING_HURRY(Cut.CELLAR_ALERT, Speaker.JAEI, Expression.TENSE, "대장간에 좀 가 보셔야 할 것 같아요."),
        HOMECOMING_WHERE(Cut.CELLAR_ALERT, Speaker.MINU, Expression.SURPRISED, "대장간이요?"),
        HOMECOMING_JNEWS(Cut.CELLAR_ALERT, Speaker.JAEI, Expression.TENSE, "만복 어르신이 사라지셨대요."),
        HOMECOMING_STAY(Cut.CELLAR_ALERT, Speaker.CHEOLYONG, Expression.TENSE, "민우야, 먼저 가 봐. 난 재이랑 주민들을 안전한 곳으로 옮기고 갈게."),
        HOMECOMING_EAVESDROP(Cut.WITNESS_PASS, Speaker.PORTER, Expression.TENSE, "대장장이는?"),
        HOMECOMING_TAKEN(Cut.WITNESS_PASS, Speaker.WATCHMAN, Expression.TENSE, "이미 데려갔습니다."),
        HOMECOMING_FIND(Cut.WITNESS_PASS, Speaker.PORTER, Expression.TENSE, "그럼 이제 그 꼬마만 찾으면 되겠군."),
        HOMECOMING_ESCAPE(Cut.WITNESS_PASS, Speaker.WATCHMAN, Expression.TENSE, "어디로 도망갔는지 아직……."),
        HOMECOMING_SEARCH(Cut.WITNESS_PASS, Speaker.PORTER, Expression.TENSE, "멀리 못 갔을 거야. 대장간 주변부터 다시 찾아봐."),
        CLOAK_REPLY_EAVESDROP(Cut.WITNESS_EXCHANGE, Speaker.PORTER, Expression.TENSE, "대장장이는?"),
        CLOAK_REPLY_TAKEN(Cut.WITNESS_EXCHANGE, Speaker.PRISONER, Expression.TENSE, "이미 데려갔습니다."),
        CLOAK_REPLY_FIND(Cut.WITNESS_EXCHANGE, Speaker.PORTER, Expression.TENSE, "그럼 이제 그 꼬마만 찾으면 되겠군."),
        CLOAK_REPLY_ESCAPE(Cut.WITNESS_EXCHANGE, Speaker.PRISONER, Expression.TENSE, "어디로 도망갔는지 아직……."),
        CLOAK_REPLY_SEARCH(Cut.WITNESS_EXCHANGE, Speaker.PORTER, Expression.TENSE, "멀리 못 갔을 거야. 대장간 주변부터 다시 찾아봐."),
        HOMECOMING_DASH(Cut.WITNESS_REST, "두 사람이 갈라서자 민우는 뒷골목으로 빠져나와 대장간으로 내달렸다."),
        HOMECOMING_LURE(Cut.WITNESS_FREE, Speaker.PRISONER, Expression.NEUTRAL, "만복 영감도 널 기다리고 있을 텐데."),
        HOMECOMING_RAGE(Cut.WITNESS_FREE, Speaker.MINU, Expression.ANGRY, "만복 아저씨한테 무슨 짓을 한 거예요!"),
        HOMECOMING_THREAT(Cut.WITNESS_FREE, Speaker.PRISONER, Expression.TENSE, "그 영감이 시키는 대로만 했다면 이런 일도 없었을 텐데."),
        HOMECOMING_SOUND(Cut.WITNESS_FREE, Speaker.DOOR_VOICE, Expression.TENSE, "초소 안을 확인해!"),
        HOMECOMING_LUCK(Cut.WITNESS_FREE, Speaker.PRISONER, Expression.NEUTRAL, "운이 좋구나."),
        HOMECOMING_VANISH(Cut.CELLAR_FLEE, "남자는 발소리가 가까워지자 몸을 돌려 초소 뒷문으로 빠져나갔다."),
        HOMECOMING_SORE(Cut.CELLAR_BRUISE, "민우는 소매를 걷어 시퍼렇게 멍든 손목을 확인했다. 아까 남자가 움켜쥐었던 자리였다. 손목이 욱신거려 소매를 다시 내렸다."),
        HOMECOMING_INSIDE(Cut.WITNESS_ENTRANCE, "초소로 들어온 대원에게 사정을 설명한 민우는 곧장 대장간으로 향했다."),
        HOMECOMING_OUTSIDE(Cut.WITNESS_OUTSIDE, "지원하러 온 대원들이 형서를 도와 검을 든 대원을 붙잡았다. 민우는 형서에게 남자가 한 말을 전했다."),
        HOMECOMING_TOGETHER(Cut.WITNESS_OUTSIDE, Speaker.HYEONGSEO, Expression.TENSE, "만복 아저씨가 위험해. 어서 가자!"),
        HOMECOMING_CLOSE(Cut.WITNESS_SHOW, "대답 대신 대원이 덧문을 닫았다. 곧 초소 반대편에서 문이 열리고 발소리가 멀어졌다."),
        HOMECOMING_ALONE(Cut.WITNESS_REST, "민우는 형서를 찾으러 돌계단을 내려갔다. 아래에서 재이가 달려왔다."),
        HOMECOMING_RELAY(Cut.WITNESS_NEWS, Speaker.JAEI, Expression.TENSE, "민우 씨! 대장간에 좀 가 보세요. 만복 어르신이 사라지셨대요."),
        HOMECOMING_LEAVE(Cut.WITNESS_NEWS, Speaker.MINU, Expression.TENSE, "제가 대장간에 가 볼게요. 재이 씨는 여기 계세요."),
        HOMECOMING_BANDAGE(Cut.CELLAR_BANDAGE, "대장간에 도착하자 민우는 형서의 팔에 깨끗한 천을 감아 주었다. 형서는 그 위로 소매를 내려 덮었다."),
        HOMECOMING_ARRIVE(Cut.CELLAR_ARRIVE, "대장간 문짝 하나가 부서져 있었다. 문 양옆을 경비대원들이 지키고 있었다."),
        HOMECOMING_MEET(Cut.CELLAR_GREET, "안에서 나온 형서가 민우를 불렀다."),
        HOMECOMING_ASK(Cut.CELLAR_GREET, Speaker.MINU, Expression.TENSE, "만복 아저씨는요? 아직 못 찾았어요?"),
        HOMECOMING_NOT_YET(Cut.CELLAR_GREET, Speaker.HYEONGSEO, Expression.TENSE, "응. 근처를 찾아보고 있는데 아직이야."),
        HOMECOMING_POST(Cut.CELLAR_GREET, Speaker.MINU, Expression.TENSE, "문 앞에 경비대원이 있었잖아요."),
        HOMECOMING_ODD(Cut.CELLAR_GREET, Speaker.HYEONGSEO, Expression.TENSE, "그래서 나도 그게 이상했는데……."),
        HOMECOMING_LOOK(Cut.CELLAR_GREET, Speaker.HYEONGSEO, Expression.TENSE, "일단 들어와 봐. 네가 확인해 줘야 할 게 있어."),
        HOMECOMING_DIRECT(Cut.CELLAR_ARRIVE_PAIR, "형서와 민우는 부서진 문을 지나 대장간 안으로 들어갔다."),
        HOMECOMING_KNOWN(Cut.CELLAR_ROOM, "대원의 말대로 쓰러진 선반 뒤 바닥에는 문이 열려 있었다. 민우와 형서는 열린 덮개 옆으로 돌아가 계단 입구에서 아래를 살폈다."),

        // 23. 선반 뒤의 계단
        CELLAR_ROOM(Cut.CELLAR_ROOM, "쓰러진 선반 뒤 바닥에 작은 문이 열려 있었다. 두 사람은 덮개를 피해 계단 입구 쪽으로 다가갔다. 문 아래로 돌계단이 이어졌다."),
        CELLAR_DOOR(Cut.CELLAR_ROOM, Speaker.MINU, Expression.SURPRISED, "여기에 문이 있었다고요?"),
        CELLAR_SURPRISE(Cut.CELLAR_ROOM, Speaker.HYEONGSEO, Expression.SURPRISED, "너도 몰랐어?"),
        CELLAR_SHELF(Cut.CELLAR_ROOM, Speaker.MINU, Expression.NEUTRAL, "제가 여기서 일하기 시작했을 때부터 저 자리에 선반이 있었거든요."),
        CELLAR_HIDDEN(Cut.CELLAR_ROOM, Speaker.HYEONGSEO, Expression.TENSE, "만복 아저씨는 이 문이 있는 걸 알고 계셨을까?"),
        CELLAR_ASH(Cut.CELLAR_ASH, "화덕에서 흩어진 재가 바닥에 얇게 깔려 있었다. 재가 발에 쓸려 나간 곳에 신발 밑창 모양이 겹쳐 드러났다."),
        CELLAR_LOOK(Cut.CELLAR_ASH, Speaker.MINU, Expression.TENSE, "대장님, 여기 좀 보세요."),
        CELLAR_PRINT(Cut.CELLAR_ASH, Speaker.HYEONGSEO, Expression.NEUTRAL, "발자국이네."),
        CELLAR_HEEL(Cut.CELLAR_ASH, Speaker.MINU, Expression.NEUTRAL, "만복 아저씨 신발 자국 같아요. 며칠 전에 제가 닳은 뒤꿈치에 가죽을 덧대 드렸는데, 바느질한 모양이 비슷해요."),
        CELLAR_NEXT(Cut.CELLAR_ASH, Speaker.HYEONGSEO, Expression.TENSE, "그 옆에 있는 건?"),
        CELLAR_NEW(Cut.CELLAR_ASH, Speaker.MINU, Expression.TENSE, "누구 건지는 모르겠어요. 저 문 앞에서부터 화덕 쪽으로 이어져요."),
        CELLAR_ENTER(Cut.CELLAR_ASH, Speaker.HYEONGSEO, Expression.TENSE, "누군가 저 문을 통해서 들어온 것 같아."),
        CELLAR_NOISE(Cut.CELLAR_ROOM, "계단 아래에서 무언가를 끄는 소리가 났다."),
        CELLAR_LISTEN(Cut.CELLAR_ROOM, Speaker.HYEONGSEO, Expression.TENSE, "잠깐. 들었어?"),
        CELLAR_SOUND(Cut.CELLAR_ROOM, Speaker.MINU, Expression.TENSE, "네. 아래에 누가 있는 것 같아요."),
        CELLAR_STAY(Cut.CELLAR_ROOM, Speaker.HYEONGSEO, Expression.TENSE, "내가 먼저 내려갈게. 내 뒤에 바짝 붙어."),
        CELLAR_RED(Cut.CELLAR_HATCH_CHOICE, "형서가 먼저 계단을 내려갔다. 민우가 계단 입구에서 따라가려던 순간, 옆 작업대 아래로 붉은 꽃무늬가 있는 천 조각이 삐져나온 것이 보였다."),
        CELLAR_CHOICE(Cut.CELLAR_HATCH_CHOICE, "형서의 발소리가 멀어진다. 천을 꺼내 보려면 형서를 먼저 보내야 한다."),
        CELLAR_FOLLOW(Cut.CELLAR_DESCENT, "민우가 두 계단씩 뛰어 내려갔다. 등불이 닿는 끝에서 작은 그림자가 모퉁이를 돌았다."),
        CELLAR_STOP(Cut.CELLAR_SHADOW, Speaker.HYEONGSEO, Expression.ANGRY, "거기 서!"),
        CELLAR_CHASE(Cut.CELLAR_SHADOW, Speaker.MINU, Expression.TENSE, "대장님, 저 사람……."),
        CELLAR_FAMILIAR(Cut.CELLAR_TURN, Speaker.HYEONGSEO, Expression.TENSE, "아는 사람이야?"),
        CELLAR_SMALL(Cut.CELLAR_TURN, Speaker.MINU, Expression.TENSE, "아뇨. 그런데 어른은 아닌 것 같아요."),
        CELLAR_CLOTH(Cut.CELLAR_CLOTH, "민우는 무릎을 꿇고 작업대 아래로 손을 뻗었다."),
        CELLAR_FLOWER(Cut.CELLAR_CLOTH, Speaker.MINU, Expression.SURPRISED, "이거 아저씨가 쓰시던 손수건인데……."),
        CELLAR_METAL(Cut.CELLAR_BLANK, "손수건을 펼치자 안에 싸여 있던 작은 쇳조각이 손바닥에 떨어졌다."),
        CELLAR_UNFINISHED(Cut.CELLAR_BLANK, Speaker.MINU, Expression.TENSE, "이건 뭐지? 열쇠를 만들다가 만 건가?"),
        CELLAR_CALL(Cut.CELLAR_BLANK, Speaker.HYEONGSEO, Expression.TENSE, "민우야! 이리 와 봐!"),
        CELLAR_POCKET(Cut.CELLAR_BLANK, "민우는 쇳조각을 손수건에 싸서 품에 넣고 서둘러 내려갔다."),
        CELLAR_LATE(Cut.CELLAR_HATCH_CHOICE, "아래에서 쿵 소리가 울렸다. 민우는 천 조각을 그대로 두고 어둠 속으로 뛰어들었다."),
        LIFT_CLOSE(Cut.CELLAR_GATE, "돌계단 끝, 통로를 가로막은 문 앞에 형서가 서 있었다."),
        LIFT_SHUT(Cut.CELLAR_GATE, Speaker.HYEONGSEO, Expression.TENSE, "방금 이 문이 내려왔어."),
        LIFT_HANDLES(Cut.CELLAR_GATE, Speaker.MINU, Expression.NEUTRAL, "옆에 있는 손잡이로 여는 것 같은데요."),
        LIFT_STUCK(Cut.CELLAR_GATE, Speaker.HYEONGSEO, Expression.TENSE, "오래돼서 그런가 봐. 혼자서는 안 되겠어."),
        LIFT_PAIR(Cut.CELLAR_GATE, Speaker.MINU, Expression.TENSE, "같이 해 봐요. 한쪽을 당기면 반대쪽 손잡이가 올라와요."),
        LIFT_WRIST(Cut.CELLAR_BRUISE, "손잡이를 쥐자 아까 붙잡혔던 손목이 욱신거렸다. 조금씩 여러 번 당겨야 할 것 같았다."),
        LIFT_TEST(Cut.CELLAR_PULL, "번갈아 당기세요."),
        LIFT_SORE(Cut.CELLAR_PULL, "번갈아 당기세요."),
        LIFT_BLOCK(Cut.CELLAR_PROP, "문이 올라가자 형서가 두꺼운 나무토막으로 문을 받쳤다."),
        LIFT_CLEAR(Cut.CELLAR_PROP, Speaker.HYEONGSEO, Expression.NEUTRAL, "됐다. 이제 들어갈 수 있겠어."),
        LIFT_DROP(Cut.CELLAR_GATE, "민우의 손이 미끄러졌다. 쿵! 문이 다시 바닥을 내리쳤다."),
        LIFT_SORRY(Cut.CELLAR_GATE, Speaker.MINU, Expression.TENSE, "죄송해요!"),
        LIFT_HURT(Cut.CELLAR_GATE, Speaker.HYEONGSEO, Expression.TENSE, "괜찮아. 손 다친 데는 없어?"),
        LIFT_BOARD(Cut.CELLAR_GATE, Speaker.MINU, Expression.NEUTRAL, "더 다친 곳은 없어요. 그런데 문 아래쪽 널빤지가 썩어서 철띠 고정 못까지 헐거워졌어요."),
        LIFT_CRAWL(Cut.CELLAR_BREAK, "둘은 헐거운 아래 철띠를 비켜 놓고 썩은 널빤지 몇 장을 뜯어냈다. 아래쪽에 한 사람이 겨우 엎드려 지나갈 만한 틈이 생겼다."),

        // 24. 또 다른 민우
        HIDDEN_ROOM(Cut.CELLAR_FORGE, "통로 끝에는 오래된 모루와 화덕이 있었다. 화덕에는 불씨가 남아 있었고 작업대 위의 등불도 아직 켜져 있었다."),
        HIDDEN_FORGE(Cut.CELLAR_FORGE, Speaker.MINU, Expression.SURPRISED, "여기에도 대장간이 있었네요?"),
        HIDDEN_VILLAGE(Cut.CELLAR_FORGE, Speaker.HYEONGSEO, Expression.SURPRISED, "이런 곳이 마을 아래에 있었다니……."),
        HIDDEN_ODD(Cut.CELLAR_TOOLS, Speaker.MINU, Expression.TENSE, "이상한데요."),
        HIDDEN_WHAT(Cut.CELLAR_TOOLS, Speaker.HYEONGSEO, Expression.NEUTRAL, "뭐가?"),
        HIDDEN_CLEAN(Cut.CELLAR_TOOLS, Speaker.MINU, Expression.NEUTRAL, "다른 건 먼지가 잔뜩 쌓여 있는데, 이 줄하고 망치만 깨끗해요."),
        HIDDEN_WORK(Cut.CELLAR_TOOLS, Speaker.HYEONGSEO, Expression.TENSE, "최근까지 누군가 여기서 작업했다는 거네."),
        HIDDEN_CLINK(Cut.CELLAR_CRATES, "달그락. 상자 뒤에서 쇠붙이가 구르는 소리가 났다."),
        HIDDEN_WHO(Cut.CELLAR_CRATES, Speaker.HYEONGSEO, Expression.TENSE, "거기 누구야?"),
        HIDDEN_QUIET(Cut.CELLAR_FORGE, "문이 떨어지는 소리를 들었는지 안은 쥐 죽은 듯 고요했다. 형서가 등불을 높이 들었다."),
        HIDDEN_SEARCH(Cut.CELLAR_CRATES, "숨어 있는 사람의 흔적을 누르세요."),
        HIDDEN_SHOE(Cut.CELLAR_CRATES, "상자 틈에 보이는 신발 끝이 살짝 움직였다."),
        HIDDEN_SHOW(Cut.CELLAR_CRATES, Speaker.HYEONGSEO, Expression.TENSE, "나와. 다 보이니까."),
        HIDDEN_BOY(Cut.CELLAR_BOY, "한 아이가 두 손을 들어 보이며 상자 뒤에서 일어섰다."),
        HIDDEN_PLEA(Cut.CELLAR_BOY, Speaker.APPRENTICE, Expression.TENSE, "저…… 저 아무것도 안 했어요."),
        HIDDEN_APRON(Cut.CELLAR_TWINS, Speaker.MINU, Expression.SURPRISED, "잠깐만. 그 앞치마…… 어디서 났어?"),
        HIDDEN_GIFT(Cut.CELLAR_TWINS, Speaker.APPRENTICE, Expression.TENSE, "아저씨가 입으라고 줬어요."),
        HIDDEN_PERSON(Cut.CELLAR_TWINS, Speaker.MINU, Expression.TENSE, "어떤 아저씨?"),
        HIDDEN_STRAW(Cut.CELLAR_TWINS, Speaker.APPRENTICE, Expression.TENSE, "밀짚모자 쓰고 다니는 아저씨요."),
        HIDDEN_NAME(Cut.CELLAR_TWINS, Speaker.MINU, Expression.NEUTRAL, "너 이름이 뭐야?"),
        HIDDEN_MINU(Cut.CELLAR_TWINS, Speaker.APPRENTICE, Expression.TENSE, "……민우요."),
        HIDDEN_SHOCK(Cut.CELLAR_TWINS, Speaker.MINU, Expression.SURPRISED, "뭐?"),
        HIDDEN_KNEEL(Cut.CELLAR_CALM, "형서가 아이와 눈높이를 맞추고 민우를 가리켰다."),
        HIDDEN_TOO(Cut.CELLAR_CALM, Speaker.HYEONGSEO, Expression.NEUTRAL, "얘야. 여기 있는 이 아이 이름도 민우야."),
        HIDDEN_HIM(Cut.CELLAR_CALM, Speaker.APPRENTICE, Expression.SURPRISED, "저 사람이……?"),
        HIDDEN_ME(Cut.CELLAR_TWINS, Speaker.MINU, Expression.NEUTRAL, "응. 내가 민우야."),
        HIDDEN_LIE(Cut.CELLAR_TWINS, Speaker.APPRENTICE, Expression.TENSE, "죄송해요. 그렇게 말하라고 했어요."),
        HIDDEN_LEDGER(Cut.CELLAR_TWINS, Speaker.MINU, Expression.TENSE, "그럼 어제 동문에서 내 이름을 댄 것도 너야?"),
        HIDDEN_PORTER(Cut.CELLAR_TWINS, Speaker.APPRENTICE, Expression.TENSE, "아뇨. 저는 아무 말도 안 했어요. 그 아저씨가 대신 얘기했어요."),
        HIDDEN_TRUTH(Cut.CELLAR_CALM, Speaker.HYEONGSEO, Expression.NEUTRAL, "괜찮으니까 이번엔 진짜 이름을 알려 줄래?"),
        HIDDEN_REAL(Cut.CELLAR_CALM, Speaker.APPRENTICE, Expression.TENSE, "……서진이요."),
        HIDDEN_HOW(Cut.CELLAR_CALM, Speaker.HYEONGSEO, Expression.NEUTRAL, "그래, 서진아. 여기엔 어떻게 오게 된 거야?"),
        HIDDEN_JOB(Cut.CELLAR_APRON, Speaker.SEOJIN, Expression.NEUTRAL, "어제 짐꾼 아저씨가 일자리를 구해 주겠다고 했어요."),
        HIDDEN_SMITH(Cut.CELLAR_APRON, Speaker.MINU, Expression.NEUTRAL, "대장간에서 일하는 거?"),
        HIDDEN_START(Cut.CELLAR_APRON, Speaker.SEOJIN, Expression.NEUTRAL, "네. 처음엔 그렇게 얘기했어요."),
        HIDDEN_EVENING(Cut.CELLAR_REGISTER, Speaker.SEOJIN, Expression.TENSE, "해가 지면 마을 사람만 동문을 지날 수 있대요. 그래서 잠깐 이름만 빌리자고……."),
        HIDDEN_CHEST(Cut.CELLAR_LOCKS, Speaker.SEOJIN, Expression.TENSE, "그런데 여기로 데려와서는 열쇠를 똑같이 하나 더 만들라는 거예요."),
        HIDDEN_LEARN(Cut.CELLAR_HANDS, Speaker.MINU, Expression.NEUTRAL, "열쇠도 만들 줄 알아?"),
        HIDDEN_DAD(Cut.CELLAR_HANDS, Speaker.SEOJIN, Expression.NEUTRAL, "아버지가 대장장이셨어요. 옆에서 조금씩 배웠어요."),
        HIDDEN_TRY(Cut.CELLAR_FILE, Speaker.SEOJIN, Expression.TENSE, "몇 번이나 만들어 봤는데 원래 열쇠랑 조금씩 달랐어요."),
        HIDDEN_EXPERT(Cut.CELLAR_FILE, Speaker.SEOJIN, Expression.TENSE, "그러니까 이제 진짜 대장장이를 데려와야겠다고 했어요."),
        HIDDEN_MANBOK(Cut.CELLAR_RAID, Speaker.MINU, Expression.TENSE, "그 대장장이가 만복 아저씨야?"),
        HIDDEN_BEARD(Cut.CELLAR_RAID, Speaker.SEOJIN, Expression.NEUTRAL, "이름은 잘 모르겠어요. 수염이 있고 덩치가 큰 분이었어요."),
        HIDDEN_NOW(Cut.CELLAR_CALM, Speaker.HYEONGSEO, Expression.TENSE, "그분 지금 어디 계셔?"),
        HIDDEN_POINT(Cut.CELLAR_POINT, Speaker.SEOJIN, Expression.TENSE, "조금 전에 저쪽으로 데려갔어요."),
        HIDDEN_ESCAPE(Cut.CELLAR_POINT, Speaker.MINU, Expression.TENSE, "넌 어떻게 빠져나온 거야?"),
        HIDDEN_HIDE(Cut.CELLAR_HIDE, Speaker.SEOJIN, Expression.TENSE, "그 아저씨가 저를 숨겨 주셨어요."),
        HIDDEN_CRATE(Cut.CELLAR_HIDE, Speaker.SEOJIN, Expression.NEUTRAL, "사람들이 다른 데를 보는 사이에 저한테 상자 뒤로 들어가라고 하셨어요."),
        HIDDEN_RETURN(Cut.CELLAR_CALM, Speaker.SEOJIN, Expression.TENSE, "다들 간 줄 알고 나왔다가 발소리가 들려서 다시 숨었어요."),
        HIDDEN_KEY(Cut.CELLAR_KEY, "민우가 작업대 위에 널린 연장을 치우자 두툼한 열쇠가 드러났다."),
        HIDDEN_DRAWER(Cut.CELLAR_KEY, Speaker.MINU, Expression.NEUTRAL, "초소 서랍에 쓰는 열쇠랑은 전혀 다른데요?"),
        HIDDEN_WHERE(Cut.CELLAR_HOLDER, Speaker.HYEONGSEO, Expression.SURPRISED, "이게 왜 여기 있어?"),
        HIDDEN_USE(Cut.CELLAR_HOLDER, Speaker.MINU, Expression.SURPRISED, "어디에 쓰는 열쇠인지 아세요?"),
        HIDDEN_ARMORY(Cut.CELLAR_ARMORY, Speaker.HYEONGSEO, Expression.TENSE, "동문 옆에 경비대 무기 창고가 있어. 거기 자물쇠를 여는 열쇠야."),

        // 25. 누구를 따라갈 것인가
        EXIT_ARMORY(Cut.CELLAR_ARMORY, Speaker.MINU, Expression.SURPRISED, "무기 창고요?"),
        EXIT_DUTY(Cut.CELLAR_RACK, Speaker.HYEONGSEO, Expression.NEUTRAL, "그래. 평소엔 당직이 바뀔 때마다 다음 대원에게 열쇠를 넘겨줘."),
        EXIT_USE(Cut.CELLAR_RACK, Speaker.MINU, Expression.TENSE, "그럼 저 사람들이 무기 창고를 열려고 하는 거예요?"),
        EXIT_MAYBE(Cut.CELLAR_HOLDER, Speaker.HYEONGSEO, Expression.TENSE, "아직은 몰라. 그런데……."),
        EXIT_ORIGINAL(Cut.CELLAR_KEY, Speaker.HYEONGSEO, Expression.TENSE, "이건 원래 쓰던 열쇠가 아니야. 우리 건 손잡이 한쪽이 깨져 있거든."),
        EXIT_COPY(Cut.CELLAR_KEY, Speaker.MINU, Expression.SURPRISED, "그럼 이건 새로 만든 거네요."),
        EXIT_CLOTH(Cut.CELLAR_MATCH, "민우가 품속에서 손수건을 꺼냈다. 두 열쇠를 나란히 놓자 톱니가 난 자리가 맞아떨어졌다."),
        EXIT_SIMILAR(Cut.CELLAR_MATCH, Speaker.MINU, Expression.TENSE, "잠깐만요. 이거랑 비슷한데요?"),
        EXIT_WHERE(Cut.CELLAR_MATCH, Speaker.HYEONGSEO, Expression.SURPRISED, "그건 어디서 났어?"),
        EXIT_TABLE(Cut.CELLAR_MATCH, Speaker.MINU, Expression.NEUTRAL, "아까 대장간 작업대 아래에 떨어져 있었어요."),
        EXIT_LEFT(Cut.CELLAR_MATCH, Speaker.MINU, Expression.TENSE, "만복 아저씨가 일부러 남겨 두신 걸까요?"),
        EXIT_MAYBE_LEFT(Cut.CELLAR_MATCH, Speaker.HYEONGSEO, Expression.TENSE, "그럴지도 모르겠네."),
        EXIT_KEEP(Cut.CELLAR_BLANK, "민우는 만들다 만 열쇠를 다시 싸서 품 안 깊숙이 넣었다."),
        EXIT_CLATTER(Cut.CELLAR_POINT, "덜컹, 덜컹. 서진이 가리킨 통로 쪽에서 바퀴가 돌바닥에 부딪히는 소리가 들려왔다."),
        EXIT_NOISE(Cut.CELLAR_POINT, Speaker.MINU, Expression.SURPRISED, "무슨 소리죠?"),
        EXIT_CART(Cut.CELLAR_POINT, Speaker.SEOJIN, Expression.TENSE, "수레예요!"),
        EXIT_WAGON(Cut.CELLAR_POINT, Speaker.HYEONGSEO, Expression.SURPRISED, "수레?"),
        EXIT_RIDE(Cut.CELLAR_POINT, Speaker.SEOJIN, Expression.TENSE, "저도 처음에 수레를 타고 이쪽으로 들어왔어요."),
        EXIT_RUTS(Cut.CELLAR_RUTS, "형서가 모퉁이 너머를 살폈다. 멀어지는 수레 뒤에 달린 작은 등불이 보였다."),
        EXIT_MANBOK(Cut.CELLAR_RUTS, Speaker.HYEONGSEO, Expression.TENSE, "그럼 저기에 만복 아저씨가 계실 수도 있겠네."),
        EXIT_KNOCK(Cut.CELLAR_SIDE, "똑, 똑, 똑. 등 뒤에 있던 쪽문에서 소리가 났다."),
        EXIT_CALL(Cut.CELLAR_SIDE, Speaker.DOOR_VOICE, Expression.NEUTRAL, "민우야. 안에 있지? 문 좀 열어 봐."),
        EXIT_GRAB(Cut.CELLAR_SLEEVE, "민우가 대답하려는 순간 서진이 소매를 잡아당겼다."),
        EXIT_WAIT(Cut.CELLAR_SLEEVE, Speaker.SEOJIN, Expression.TENSE, "잠깐만요."),
        EXIT_WHY(Cut.CELLAR_SLEEVE, Speaker.MINU, Expression.TENSE, "왜?"),
        EXIT_ME(Cut.CELLAR_SLEEVE, Speaker.SEOJIN, Expression.TENSE, "저 사람…… 저를 부르는 거예요."),
        EXIT_YOU(Cut.CELLAR_SLEEVE, Speaker.MINU, Expression.SURPRISED, "너를?"),
        EXIT_NAME(Cut.CELLAR_SLEEVE, Speaker.SEOJIN, Expression.TENSE, "네. 여기 있는 사람들은 저를 다 민우라고 불렀어요."),
        EXIT_ORDER(Cut.CELLAR_SIDE, Speaker.DOOR_VOICE, Expression.TENSE, "열쇠 다 만들었으면 가지고 나와. 윗분이 직접 보시겠단다."),
        EXIT_BOSS(Cut.CELLAR_THREE, Speaker.HYEONGSEO, Expression.TENSE, "윗분……?"),
        EXIT_LEAD(Cut.CELLAR_THREE, Speaker.MINU, Expression.TENSE, "저 사람을 따라가면 누가 이런 일을 시킨 건지 알아낼 수 있겠네요."),
        EXIT_FACE(Cut.CELLAR_THREE, Speaker.SEOJIN, Expression.TENSE, "저 사람은 제 얼굴을 몰라요. 항상 문밖에서만 얘기했거든요."),
        EXIT_OFFER(Cut.CELLAR_THINK, Speaker.MINU, Expression.TENSE, "그럼 제가 대신 나가면……."),
        EXIT_GUESS(Cut.CELLAR_THREE, Speaker.HYEONGSEO, Expression.SURPRISED, "너 설마……."),
        EXIT_PLAN(Cut.CELLAR_THREE, Speaker.MINU, Expression.TENSE, "대장님이 만복 아저씨를 쫓아가시면 제가 저 사람을 따라갈게요."),
        EXIT_REFUSE(Cut.CELLAR_THREE, Speaker.HYEONGSEO, Expression.TENSE, "안 돼. 혼자 보낼 순 없어."),
        EXIT_BOY(Cut.CELLAR_THREE, Speaker.MINU, Expression.TENSE, "그럼 서진이는요?"),
        EXIT_SAFE(Cut.CELLAR_THREE, Speaker.HYEONGSEO, Expression.TENSE, "이 아이부터 안전한 곳으로 보내야지. 위에 있는 대원들을 불러올게."),
        EXIT_FADING(Cut.CELLAR_RUTS, "형서가 계단 쪽으로 몸을 돌렸다. 수레 소리는 점점 작아졌다."),
        EXIT_SHOUT(Cut.CELLAR_SIDE, Speaker.DOOR_VOICE, Expression.ANGRY, "민우야! 안 들려? 문 연다!"),
        EXIT_CHOICE(Cut.CELLAR_CHOICE, "서진이 대신 나가려면 지금 문을 열어야 한다. 그사이 수레는 시야에서 사라질 것이다."),
        ROAD_RUN(Cut.CELLAR_RUN, "민우는 형서가 말릴 틈도 없이 통로로 뛰어들었다. 모퉁이를 돌아서자 수레가 보였다."),
        ROAD_ROPE(Cut.CELLAR_BOUND, "흔들리는 등불 아래, 두 손이 뒤로 묶인 사람이 앉아 있었다."),
        ROAD_CALL(Cut.CELLAR_BOUND, Speaker.MINU, Expression.SURPRISED, "아저씨……!"),
        ROAD_TURN(Cut.CELLAR_WARN, "만복이 뒤를 돌아봤다. 민우를 알아본 순간 만복의 눈이 커졌다."),
        ROAD_WARN(Cut.CELLAR_WARN, Speaker.MANBOK, Expression.ANGRY, "오지 마!"),
        ROAD_TITLE(Cut.CELLAR_TUNNEL, "땅속에 숨겨진 길"),
        ROAD_END(Cut.CELLAR_WARN, "만복의 외침이 어두운 통로에 길게 울렸다."),
        MASK_OPEN(Cut.CELLAR_OPEN, "민우는 작업대에서 열쇠를 집어 들고 쪽문 밖으로 나섰다. 두 사람이 보이지 않도록 등 뒤로 문을 닫았다."),
        MASK_LATE(Cut.CELLAR_OPEN, Speaker.MESSENGER, Expression.TENSE, "왜 이렇게 오래 걸렸어?"),
        MASK_FILE(Cut.CELLAR_OPEN, Speaker.MINU, Expression.TENSE, "열쇠를 조금 더 손보느라고요."),
        MASK_GIVE(Cut.CELLAR_OPEN, Speaker.MESSENGER, Expression.NEUTRAL, "줘 봐."),
        MASK_KEY(Cut.CELLAR_GIVE, "민우가 건넨 열쇠를 등불에 비춰 본 남자가 고개를 끄덕였다."),
        MASK_GO(Cut.CELLAR_GIVE, Speaker.MESSENGER, Expression.NEUTRAL, "따라와."),
        MASK_DOOR(Cut.CELLAR_BANNER, "남자가 멈춰 선 곳에는 경비대 깃발이 걸려 있었다. 닫힌 문 너머에서 낯익은 목소리가 들렸다."),
        MASK_VOICE(Cut.CELLAR_BANNER, Speaker.FAMILIAR_VOICE, Expression.NEUTRAL, "데려왔나?"),
        MASK_KNOW(Cut.CELLAR_BANNER, Speaker.MINU, Expression.SURPRISED, "이 목소리는……."),
        MASK_TITLE(Cut.CELLAR_BANNER, "경비대의 또 다른 얼굴"),
        MASK_END(Cut.CELLAR_BANNER, "민우는 고개를 숙인 채 문이 열리기를 기다렸다."),
        SEEN_OPEN(Cut.CELLAR_CAUGHT, "민우가 망설이는 사이 쪽문이 활짝 열렸다. 등불이 앞치마를 입은 두 아이의 얼굴을 차례로 비췄다."),
        SEEN_TWO(Cut.CELLAR_CAUGHT, Speaker.MESSENGER, Expression.SURPRISED, "뭐야. 왜 두 명이야?"),
        SEEN_BLADE(Cut.CELLAR_CAUGHT, "형서가 검을 뽑아 두 아이 앞을 막았다. 남자가 뒷걸음질 치며 소리쳤다."),
        SEEN_SHOUT(Cut.CELLAR_CAUGHT, Speaker.MESSENGER, Expression.ANGRY, "들켰다! 전부 이쪽으로 와!"),
        SEEN_STEPS(Cut.CELLAR_CAUGHT, "쪽문 너머와 수레가 사라진 통로 양쪽에서 발소리가 몰려왔다."),
        SEEN_TITLE(Cut.CELLAR_SIDE, "경비대의 또 다른 얼굴"),
        SEEN_END(Cut.CELLAR_CAUGHT, Speaker.HYEONGSEO, Expression.TENSE, "둘 다 내 뒤로 와. 절대 떨어지지 마!"),

        // 2장 B · 15. 사라진 밀짚모자
        PURSUIT_CALL(Cut.ALARM_PURSUIT, Speaker.MINU, Expression.TENSE, "거기 잠깐만요!"),
        PURSUIT_DASH(Cut.ALARM_PURSUIT, "대답은 없었다. 남자는 모자를 눌러쓰고 골목 안으로 더 깊이 뛰어들었다."),
        PURSUIT_KNOW(Cut.ALARM_PURSUIT, Speaker.MINU, Expression.TENSE, "저렇게 도망가는 걸 보면 분명 뭔가 알고 있어."),
        PURSUIT_CORNER(Cut.RIVER_ALLEY, "골목을 빠져나오자 강바람이 얼굴을 때렸다. 나루로 내려가는 돌계단 앞에서 민우가 걸음을 멈췄다."),
        PURSUIT_LOST(Cut.RIVER_ALLEY, Speaker.MINU, Expression.SURPRISED, "어? 어디 갔지?"),
        PURSUIT_HAT(Cut.RIVER_HAT, "발밑에서 무언가가 바람에 들썩였다. 젖은 밀짚모자였다."),
        PURSUIT_RECOGNIZE(Cut.RIVER_HAT, Speaker.MINU, Expression.TENSE, "이건 그 사람이 쓰고 있던 건데…."),
        PURSUIT_VOICE(Cut.RIVER_HAT, Speaker.UNKNOWN_VOICE, Expression.NEUTRAL, "왜 이렇게 늦었어?"),
        PURSUIT_DOWN(Cut.RIVER_HIDE, "계단 아래에서 목소리가 들렸다. 민우는 발소리를 죽여 계단을 내려간 뒤, 돌벽 옆에 쌓인 상자 뒤로 몸을 숨겼다."),
        PURSUIT_PAIR(Cut.RIVER_MEETING, "등불을 든 남자 앞에 초록색 옷을 입은 짐꾼이 서 있었다. 방금까지 민우가 뒤쫓던 남자였다."),
        PURSUIT_LATE(Cut.RIVER_MEETING, Speaker.PORTER, Expression.TENSE, "일이 좀 꼬였어."),
        PURSUIT_SMITH(Cut.RIVER_MEETING, Speaker.PORTER, Expression.TENSE, "대장장이가 눈치를 챈 것 같아. 경비대까지 와 있더라고."),
        PURSUIT_ALONE(Cut.RIVER_MEETING, Speaker.RIVER_MAN, Expression.SURPRISED, "그럼 못 데려왔어?"),
        PURSUIT_FAILED(Cut.RIVER_MEETING, Speaker.PORTER, Expression.NEUTRAL, "그래. 이대로는 어렵겠어."),
        PURSUIT_DEADLINE(Cut.RIVER_MEETING, Speaker.RIVER_MAN, Expression.ANGRY, "날 밝기 전까지 데려오라고 했잖아."),
        PURSUIT_MANBOK(Cut.RIVER_SHOCK, Speaker.MINU, Expression.TENSE, "역시 만복 아저씨를 데려가려던 거였어."),
        // 강 건너편에서 돌아온 신호
        BANK_RAISE(Cut.RIVER_LAMP, "낯선 남자가 강 쪽으로 돌아서더니 등불을 높이 들었다."),
        BANK_COVER(Cut.RIVER_COVER, "남자는 옷자락으로 불빛을 가렸다가 다시 드러냈다. 잠시 뜸을 들이고 한 번 더."),
        BANK_REPLY(Cut.RIVER_ANSWER, "얼마 뒤, 강 건너 큰 나무 아래에서도 불빛이 두 번 깜빡였다."),
        BANK_BOAT(Cut.RIVER_LAMP, Speaker.RIVER_MAN, Expression.NEUTRAL, "배가 오는 모양이군."),
        BANK_ORDER(Cut.RIVER_ORDER, Speaker.RIVER_MAN, Expression.NEUTRAL, "애를 배에 태우면 계단 위의 여분 모자를 챙겨 써. 마을로 돌아가 대장장이를 계속 지켜봐."),
        BANK_AGAIN(Cut.RIVER_ORDER, Speaker.PORTER, Expression.TENSE, "또 대장간으로 가라고?"),
        BANK_BLAME(Cut.RIVER_ORDER, Speaker.RIVER_MAN, Expression.ANGRY, "놓치면 자네가 책임질 건가?"),
        BANK_RECALL(Cut.FAR_LIGHT, "민우는 아까 뱃사공과 함께 바라봤던 강 건너편을 떠올렸다."),
        BANK_TREE(Cut.FAR_LIGHT, Speaker.MINU, Expression.TENSE, "저긴 아까 뱃사공 아저씨랑 배를 봤던 곳이잖아."),
        BANK_FOREST(Cut.RIVER_ANSWER, Speaker.MINU, Expression.TENSE, "그때 숲으로 들어간 사람이 신호를 보낸 건가?"),
        BANK_SAVED(Cut.RIVER_SHOCK, Speaker.MINU, Expression.TENSE, "아까 묶어 둔 배가 아직 있다면 나도 건너갈 수 있을 텐데…."),
        BANK_ADRIFT(Cut.RIVER_SHOCK, Speaker.MINU, Expression.TENSE, "아까 마지막 배까지 떠내려갔는데…. 저 배를 놓치면 어떻게 건너지?"),
        BANK_WHEEL(Cut.RIVER_ANSWER, Speaker.MINU, Expression.TENSE, "저쪽에서도 똑같이 두 번…. 서로 신호를 주고받는 거구나."),
        // 짚자리 아래
        MAT_WHISPER(Cut.RIVER_HIDE, Speaker.UNKNOWN_VOICE, Expression.TENSE, "저기요…."),
        MAT_PAUSE(Cut.RIVER_SHOCK, "민우가 숨을 죽였다. 이번엔 바로 등 뒤에서 소리가 났다."),
        MAT_HELP(Cut.RIVER_HAND, Speaker.UNKNOWN_VOICE, Expression.TENSE, "누구 없어요?"),
        MAT_HAND(Cut.RIVER_HAND, "상자 뒤에 덮여 있던 짚자리 아래로 작은 손이 비죽 나왔다."),
        MAT_LIFT(Cut.RIVER_GIRL, "민우가 짚자리를 조심스럽게 들췄다. 상자와 돌벽 사이에 열 살쯤 되어 보이는 여자아이가 웅크리고 있었다."),
        MAT_BROTHER(Cut.RIVER_GIRL, Speaker.RIVER_GIRL, Expression.SURPRISED, "오빠…."),
        MAT_HUSH(Cut.RIVER_QUIET, Speaker.MINU, Expression.TENSE, "쉿. 작은 소리로 얘기해."),
        MAT_BOUND(Cut.RIVER_KNOT, "아이가 팔을 들자 두 손목을 묶은 밧줄이 보였다."),
        MAT_WHY(Cut.RIVER_QUIET, Speaker.MINU, Expression.TENSE, "왜 여기 묶여 있어?"),
        MAT_TAKEN(Cut.RIVER_SISTER, Speaker.RIVER_GIRL, Expression.TENSE, "저 사람들이 나를 데려왔어요."),
        MAT_FROM(Cut.RIVER_QUIET, Speaker.MINU, Expression.NEUTRAL, "어디서?"),
        MAT_HOME(Cut.RIVER_SISTER, Speaker.RIVER_GIRL, Expression.SAD, "우리 집에서요. 동생도 같이 있었는데…."),
        MAT_SIBLING(Cut.RIVER_QUIET, Speaker.MINU, Expression.SURPRISED, "동생은 지금 어디 있어?"),
        MAT_GONE(Cut.RIVER_SISTER, Speaker.RIVER_GIRL, Expression.SAD, "먼저 배에 태워서 데려갔어요."),
        // 5초 안에 구조와 잠복 중 하나를 택한다.
        MAT_LAND(Cut.RIVER_BOAT, "물을 가르던 노가 멈췄다. 배 한 척이 천천히 선착장에 다가붙었다."),
        MAT_ORDER(Cut.RIVER_BOAT, Speaker.RIVER_MAN, Expression.NEUTRAL, "배가 왔어. 애 데리고 나와."),
        MAT_FEET(Cut.RIVER_STEPS, "상자 쪽으로 발소리가 다가왔다. 민우가 밧줄의 매듭에 손을 댔다."),
        MAT_FEAR(Cut.RIVER_LIGHT, Speaker.RIVER_GIRL, Expression.TENSE, "오빠, 또 저를 데려가려고 해요."),
        MAT_UNSURE(Cut.RIVER_LIGHT, Speaker.MINU, Expression.TENSE, "어떡하지…."),
        RIVER_CHOICE(Cut.RIVER_CHOICE, "지금 도망치면 배가 어디로 가는지 놓친다. 숨어서 지켜보려면 아이를 남겨 둬야 한다."),
        RIVER_FREE(Cut.RIVER_LOOSE, "민우가 매듭 사이로 손가락을 밀어 넣고 잡아당겼다. 밧줄이 바닥으로 툭 떨어졌다."),
        RIVER_RUN(Cut.RIVER_ESCAPE, Speaker.MINU, Expression.TENSE, "내 손 꼭 잡아!"),
        RIVER_SAFE(Cut.RIVER_ESCAPE, "민우는 아이의 손을 잡고 돌계단을 뛰어올랐다. 등 뒤에서 다급한 발소리가 따라붙었다."),
        RIVER_HIDE(Cut.RIVER_WATCH, "민우는 매듭에서 손을 뗐다. 짐꾼이 상자 뒤를 들여다보기 직전, 옆에 쌓인 짐 사이로 몸을 숨겼다."),
        RIVER_LISTEN(Cut.RIVER_WATCH, "민우는 배가 어디로 가는지 끝까지 지켜보기로 했다. 아이의 동생도 그곳에 있을지 몰랐다."),
        RIVER_TRACK(Cut.RIVER_BOARD, "짐꾼이 아이를 배에 태웠다. 민우는 상자 틈으로 뱃머리가 향하는 쪽을 살폈다."),
        RIVER_LATE(Cut.RIVER_CAUGHT, "매듭을 붙잡은 채 망설이는 사이, 두 사람 위로 등불이 비쳤다."),
        RIVER_FOUND(Cut.RIVER_CAUGHT, Speaker.RIVER_MAN, Expression.SURPRISED, "넌 누구야?"),
        RIVER_BLOCK(Cut.RIVER_SHIELD, "민우는 아이를 등 뒤로 숨겼다. 돌계단으로 올라가는 길은 이미 짐꾼이 막고 있었다."),

        // 16-A. 아이가 숨긴 이야기
        CART_ALLEY(Cut.CART_CHASE, "돌계단 끝에 짐수레 한 대가 서 있었다. 그 옆으로 두 사람이 겨우 지날 만한 골목이 보였다."),
        CART_AFRAID(Cut.CART_CHASE, Speaker.RIVER_GIRL, Expression.TENSE, "오빠, 저 사람이 따라와요!"),
        CART_HURRY(Cut.CART_CHASE, Speaker.MINU, Expression.TENSE, "조금만 더! 저 모퉁이만 돌면 돼!"),
        CART_YELL(Cut.CART_CHASE, Speaker.PORTER, Expression.ANGRY, "거기 서!"),
        CART_GRAB(Cut.CART_PUSH, "민우가 아이에게 골목 안쪽으로 먼저 뛰라고 손짓한 뒤 수레에 어깨를 댔다."),
        CART_TEST(Cut.CART_PUSH, "수레를 밀어 길을 막으세요"),
        CART_CLEAR(Cut.CART_BARRIER, "수레가 골목을 가로막았다. 짐꾼이 수레를 치우는 사이 두 사람은 모퉁이를 하나 더 돌았다."),
        CART_JAM(Cut.CART_WHEEL, "덜컥! 바퀴가 돌에 걸렸다. 민우는 수레를 놓고 아이가 먼저 달아난 골목으로 뛰어들었다. 아이가 모퉁이에서 그를 기다리고 있었다."),
        SODAM_HIDE(Cut.SODAM_COVER, "불이 꺼진 가게 처마 밑. 민우와 아이는 나무통 뒤에 쪼그려 앉아 숨을 죽였다."),
        SODAM_FAR(Cut.SODAM_COVER, Speaker.MINU, Expression.TENSE, "……간 것 같아."),
        SODAM_NEAR(Cut.SODAM_COVER, Speaker.MINU, Expression.TENSE, "쉿. 아직 가까이 있어. 언제 돌아올지 모르니까 작게 말해."),
        SODAM_CALL(Cut.SODAM_WRIST, Speaker.RIVER_GIRL, Expression.TENSE, "오빠…."),
        SODAM_HURT(Cut.SODAM_WRIST, Speaker.MINU, Expression.TENSE, "어디 다친 데는 없어?"),
        SODAM_NO(Cut.SODAM_WRIST, Speaker.RIVER_GIRL, Expression.TENSE, "손목만 조금 아파요."),
        SODAM_MARK(Cut.SODAM_WRIST, "아이가 소매를 내리려다 손목을 움켜쥐었다. 밧줄이 닿았던 자리가 빨갛게 쓸려 있었다."),
        SODAM_ASK(Cut.SODAM_WRIST, Speaker.MINU, Expression.NEUTRAL, "많이 아팠겠다. 이름이 뭐야?"),
        SODAM_PAUSE(Cut.SODAM_NAME, "아이는 대답 대신 골목 어귀를 살폈다."),
        SODAM_EASY(Cut.SODAM_NAME, Speaker.MINU, Expression.NEUTRAL, "괜찮아. 나한테만 살짝 말해 줄래?"),
        SODAM_FALSE(Cut.SODAM_NAME, Speaker.RIVER_GIRL, Expression.SAD, "……재이요."),
        SODAM_SURPRISE(Cut.SODAM_SHOCK, Speaker.MINU, Expression.SURPRISED, "재이?"),
        SODAM_MEMORY(Cut.DIKE_PATH, "초소 뒤 둑길에서 등불로 길을 비춰 주던 재이의 모습이 떠올랐다."),
        SODAM_SAME(Cut.SODAM_SHOCK, Speaker.MINU, Expression.NEUTRAL, "내가 아는 사람이랑 이름이 똑같네."),
        SODAM_TEAR(Cut.SODAM_NAME, "아이의 눈에서 눈물이 뚝 떨어졌다."),
        SODAM_WHY(Cut.SODAM_NAME, Speaker.MINU, Expression.TENSE, "왜 그래?"),
        SODAM_LIE(Cut.SODAM_NAME, Speaker.RIVER_GIRL, Expression.SAD, "사실…… 제 이름 아니에요."),
        SODAM_WHAT(Cut.SODAM_SHOCK, Speaker.MINU, Expression.SURPRISED, "뭐?"),
        SODAM_TOLD(Cut.SODAM_NAME, Speaker.RIVER_GIRL, Expression.TENSE, "저 아저씨들이 누가 물어보면 그렇게 대답하라고 했어요."),
        SODAM_REAL(Cut.SODAM_NAME, Speaker.MINU, Expression.NEUTRAL, "그럼 진짜 이름은 뭔데?"),
        SODAM_REPLY(Cut.SODAM_NAME, Speaker.RIVER_GIRL, Expression.SAD, "소담이요."),
        SODAM_MORE(Cut.SODAM_WRIST, Speaker.MINU, Expression.TENSE, "소담아. 이름 말고 또 뭐라고 하랬어?"),
        SODAM_STORE(Cut.SODAM_NAME, Speaker.SODAM, Expression.TENSE, "나루 창고에서 지냈다고요."),
        SODAM_STORE_AGAIN(Cut.SODAM_SHOCK, Speaker.MINU, Expression.SURPRISED, "나루 창고에서?"),
        SODAM_REASON(Cut.SODAM_NAME, Speaker.SODAM, Expression.SAD, "네. 거기에 불이 나서 강 건너로 도망가는 거라고…."),
        SODAM_WHEN(Cut.SODAM_SHOCK, Speaker.MINU, Expression.TENSE, "잠깐만. 그 얘기를 언제 들었어?"),
        SODAM_DAY(Cut.SODAM_NAME, Speaker.SODAM, Expression.TENSE, "어제 해 지기 전이요."),
        SODAM_EARLY(Cut.SODAM_SHOCK, Speaker.MINU, Expression.SURPRISED, "해 지기 전이라고?"),
        SODAM_RECALL(Cut.ALARM_SMOKE, "대장간 앞에서 철용과 함께 창고 쪽 불길을 처음 봤던 순간이 떠올랐다."),
        SODAM_LATE(Cut.SODAM_SHOCK, Speaker.MINU, Expression.TENSE, "창고에 불이 난 건 조금 전이잖아."),
        SODAM_PLANNED(Cut.SODAM_SHOCK, Speaker.MINU, Expression.TENSE, "그럼 저 사람들은 불이 날 걸 미리 알고 있었다는 거야?"),
        SODAM_SIBLING(Cut.SODAM_NAME, Speaker.SODAM, Expression.SAD, "오빠. 제 동생은 어떻게 해요?"),
        SODAM_ALIAS(Cut.SODAM_WRIST, Speaker.MINU, Expression.TENSE, "동생도 다른 이름을 쓰라고 했어?"),
        SODAM_FIRST(Cut.SODAM_NAME, Speaker.SODAM, Expression.TENSE, "모르겠어요. 저보다 먼저 데려가서…."),
        SODAM_LAST(Cut.SODAM_WRIST, Speaker.MINU, Expression.TENSE, "어디로 가는지는 들었어?"),
        SODAM_POINT(Cut.SODAM_TREE, Speaker.SODAM, Expression.TENSE, "강 건너에 커다란 나무가 있죠?"),
        SODAM_YES(Cut.SODAM_TREE, Speaker.MINU, Expression.NEUTRAL, "응."),
        SODAM_TO_TREE(Cut.SODAM_TREE, Speaker.SODAM, Expression.TENSE, "거기로 데려간다고 했어요."),
        SODAM_STEP(Cut.SODAM_COVER, "다시 발소리가 들렸다. 가게 앞 빗물 위로 등불이 어른거렸다."),
        SODAM_SEARCH(Cut.SODAM_COVER, Speaker.PORTER, Expression.ANGRY, "이 근처에 있을 거야. 집 뒤쪽도 찾아봐!"),
        SODAM_FORK(Cut.SODAM_COVER, Speaker.MINU, Expression.TENSE, "뱃사공 아저씨를 찾으려면 윗길로 가야 해. 창고는 반대쪽인데…."),
        SODAM_CHOICE(Cut.SODAM_COVER, "창고로 가면 재이와 철용에게 도움을 청할 수 있지만 추격자가 대피처를 알아낼 수 있다. 윗길로 바로 가면 경비대의 도움 없이 배를 찾아야 한다."),
        SODAM_TO_FIRE(Cut.SODAM_FIRE, "민우는 소담의 손을 잡고 창고 쪽으로 달렸다. 등 뒤에서 짐꾼이 외쳤다."),
        SODAM_TRAIL(Cut.SODAM_FIRE, Speaker.PORTER, Expression.ANGRY, "저기다! 창고 쪽으로 간다!"),
        SODAM_TO_ROAD(Cut.SODAM_ROAD, "민우는 소담을 데리고 윗길로 올라갔다. 창고 쪽에서 들려오던 고함이 점점 멀어졌다."),
        SODAM_SEEN(Cut.SODAM_COVER, Speaker.PORTER, Expression.ANGRY, "거기 숨어 있었구나!"),
        SODAM_TOGETHER(Cut.SODAM_ROAD, "수레를 치우느라 뒤처진 짐꾼이 골목을 돌아왔다. 민우는 소담의 손을 잡고 눈앞의 계단으로 뛰었다."),
        SODAM_SEPARATED(Cut.SODAM_APART, "짐꾼이 둘 사이로 뛰어들었다. 소담이 민우의 손을 놓치고 모퉁이로 달아났다. 발을 뗄 때마다 진흙에 또렷한 자국이 찍혔다."),

        // 16-B. 수상한 승선 기록
        LOG_LOOK(Cut.LOG_BACK, "배에 오른 아이가 상자 쪽을 한 번 돌아봤다. 민우는 눈이 마주치자 고개를 살짝 끄덕였다."),
        LOG_SORRY(Cut.RIVER_WATCH, Speaker.MINU, Expression.TENSE, "미안해. 조금만 참아 줘. 네 동생이 어디 있는지 꼭 알아낼게."),
        LOG_BOOK(Cut.LOG_OPEN, "회색 두건을 쓴 남자가 등불 아래에서 작은 장부를 펼쳤다. 사람들의 이름이 빼곡했다."),
        LOG_NAME(Cut.LOG_ASK, Speaker.SCRIBE, Expression.NEUTRAL, "이름이 뭐지?"),
        LOG_QUIET(Cut.LOG_ASK, Speaker.RIVER_GIRL, Expression.TENSE, "……."),
        LOG_COACH(Cut.LOG_ASK, Speaker.PORTER, Expression.ANGRY, "아까 가르쳐 줬잖아. 대답해."),
        LOG_ALIAS(Cut.LOG_ASK, Speaker.RIVER_GIRL, Expression.SAD, "……재이요."),
        LOG_JAEI(Cut.RIVER_SHOCK, Speaker.MINU, Expression.TENSE, "재이 씨 이름을 왜 저 아이가…?"),
        LOG_FROM(Cut.LOG_ASK, Speaker.SCRIBE, Expression.NEUTRAL, "어디서 왔고?"),
        LOG_STORE(Cut.LOG_ASK, Speaker.RIVER_GIRL, Expression.TENSE, "나루 창고에서요."),
        LOG_WHY(Cut.LOG_ASK, Speaker.SCRIBE, Expression.NEUTRAL, "강은 왜 건너는 거지?"),
        LOG_FIRE(Cut.LOG_ASK, Speaker.RIVER_GIRL, Expression.SAD, "창고에 불이 나서요…."),
        LOG_DONE(Cut.LOG_OPEN, Speaker.SCRIBE, Expression.NEUTRAL, "됐어. 저 안쪽에 앉혀."),
        LOG_INK(Cut.LOG_WRITE, "회색 두건의 남자가 장부에 아이의 이름을 적었다. 짐꾼이 뱃전에 몸을 기댔다."),
        LOG_QUESTION(Cut.LOG_WRITE, Speaker.PORTER, Expression.TENSE, "그런데 그건 일일이 왜 적는 거야?"),
        LOG_ALL(Cut.LOG_WRITE, Speaker.SCRIBE, Expression.NEUTRAL, "강을 건너는 사람은 전부 기록해 둬야 해."),
        LOG_RAIN(Cut.LOG_WRITE, Speaker.PORTER, Expression.TENSE, "이런 날에도?"),
        LOG_GUARDS(Cut.LOG_WRITE, Speaker.SCRIBE, Expression.TENSE, "경비대에서 나중에 확인하러 오면 뭐라고 할 건데?"),
        LOG_TRUE(Cut.LOG_WRITE, Speaker.PORTER, Expression.TENSE, "하긴. 괜히 의심을 살 필요는 없지."),
        LOG_FIELDS(Cut.LOG_WRITE, Speaker.SCRIBE, Expression.NEUTRAL, "이름이랑 어디서 왔는지, 무슨 일로 강을 건너는지까지 다 맞춰 놔야 해."),
        LOG_REASON(Cut.RIVER_WATCH, Speaker.MINU, Expression.TENSE, "저건 배를 타고 강을 건너는 사람들을 기록하는 장부구나."),
        LOG_MOTIVE(Cut.RIVER_WATCH, Speaker.MINU, Expression.TENSE, "그런데 왜 저 아이를 재이 씨 이름으로 기록하는 거지?"),
        LOG_WIND(Cut.LOG_PAGE, "강바람에 종이가 들렸다. 남자가 손으로 장부를 누르는 순간 등불이 펼쳐진 두 쪽을 환히 비췄다."),
        LOG_LEAN(Cut.RIVER_WATCH, "민우가 선착장 끝에 쌓인 상자 틈으로 몸을 조금 더 내밀었다."),
        LOG_OTHER(Cut.LOG_PAGE, Speaker.MINU, Expression.TENSE, "다른 사람들도 이름을 바꿔 적은 건 아닐까?"),
        LOG_TEST(Cut.LOG_PAGE, "재이 외에 잘못 적힌 기록을 찾으세요."),
        LOG_MINE(Cut.RIVER_SHOCK, Speaker.MINU, Expression.TENSE, "내 이름이 왜 저기 있어?"),
        LOG_NEVER(Cut.RIVER_SHOCK, Speaker.MINU, Expression.TENSE, "오늘 밤 난 배에 탄 적도 없는데…."),
        LOG_CLOSED(Cut.RIVER_WATCH, "남자가 장부를 덮었다. 다른 이름은 미처 읽지 못했다."),
        LOG_MISS(Cut.RIVER_WATCH, Speaker.MINU, Expression.TENSE, "조금만 더 볼 수 있었으면 좋았을 텐데…."),
        LOG_FIRST(Cut.LOG_ROUTE, Speaker.RIVER_MAN, Expression.TENSE, "먼저 데려간 애는?"),
        LOG_THERE(Cut.LOG_ROUTE, Speaker.SCRIBE, Expression.NEUTRAL, "이미 도착했어."),
        LOG_BIG_TREE(Cut.LOG_ROUTE, Speaker.RIVER_MAN, Expression.TENSE, "이번에도 큰 나무 쪽인가?"),
        LOG_CHANGED(Cut.LOG_ROUTE, Speaker.SCRIBE, Expression.NEUTRAL, "아니. 거긴 이제 못 써."),
        LOG_ASK_WHY(Cut.LOG_ROUTE, Speaker.RIVER_MAN, Expression.TENSE, "무슨 일이라도 생겼어?"),
        LOG_NEW(Cut.LOG_ROUTE, Speaker.SCRIBE, Expression.TENSE, "누가 보고 있었던 모양이야. 이번엔 갈대밭 안쪽으로 들어갈 거야."),
        LOG_START(Cut.LOG_SAIL, "배가 선착장을 떠나 강 건너 큰 나무 아래 불빛을 향해 멀어졌다."),
        LOG_TURN(Cut.LOG_REEDS, "나무에 닿기 전, 뱃머리가 하류 쪽으로 돌아갔다."),
        LOG_FOLLOW(Cut.LOG_WATCH, Speaker.MINU, Expression.TENSE, "큰 나무가 아니라 갈대밭이라…."),
        REED_TIED(Cut.LOG_WATCH, Speaker.MINU, Expression.TENSE, "아까 뱃사공 아저씨랑 묶어 둔 배가 있어. 그 배라면 따라갈 수 있을지도 몰라."),
        REED_ADRIFT(Cut.LOG_WATCH, Speaker.MINU, Expression.TENSE, "마지막 배까지 떠내려갔는데…. 강을 건너지 않고 따라갈 방법이 없을까?"),
        REED_UNKNOWN(Cut.LOG_WATCH, Speaker.MINU, Expression.TENSE, "이 근처에 다른 배가 남아 있을까?"),
        REED_PATH(Cut.LOG_REEDS, "갈대 사이로 뱃불이 깜빡였다. 강을 따라 달리면 나루를 지나 배가 향하는 물길까지 쫓아갈 수 있었다."),
        REED_CHOICE(Cut.LOG_REEDS, "둑길에선 배를 볼 수 있지만 강을 건널 수 없다. 나루를 살피는 사이엔 뱃불을 놓칠 수 있다."),
        REED_CHASE(Cut.REED_RUN, "민우는 갈대 사이로 보이는 등불을 따라 둑길을 달렸다. 강 건너편에서 짧은 휘파람이 들렸다."),
        REED_FOUND(Cut.REED_BOAT, "아까 배를 묶어 둔 나루로 돌아오니 매듭은 그대로였다. 민우는 노가 배 안에 있는 걸 확인하고 밧줄을 풀기 시작했다."),
        REED_GONE(Cut.REED_EMPTY, "끊어진 밧줄만 물살에 흔들렸다. 선착장 끝까지 살피고 돌아오니 뱃불마저 보이지 않았다."),
        REED_TIMEOUT(Cut.REED_LOST, "어디로 갈지 망설이는 사이, 갈대밭 너머로 배의 등불이 사라졌다."),

        // 16-C. 들켜 버린 민우
        PIER_TRAP(Cut.RIVER_SHIELD, "앞에는 등불을 든 남자, 돌계단에는 짐꾼이 버티고 있었다. 한 발만 더 물러서면 강이었다."),
        PIER_WHO(Cut.RIVER_SHIELD, Speaker.RIVER_MAN, Expression.TENSE, "다시 묻겠다. 넌 누구야?"),
        PIER_REPLY(Cut.RIVER_SHIELD, Speaker.MINU, Expression.TENSE, "그건 제가 묻고 싶은데요."),
        PIER_RECOGNIZE(Cut.PIER_PORTER, Speaker.PORTER, Expression.TENSE, "잠깐. 너…."),
        PIER_NEAR(Cut.PIER_PORTER, "짐꾼이 등불 가까이 다가와 민우의 얼굴을 확인했다."),
        PIER_SMITH(Cut.PIER_PORTER, Speaker.PORTER, Expression.TENSE, "대장간에 있던 녀석이잖아."),
        PIER_FORGE(Cut.PIER_DEAL, Speaker.RIVER_MAN, Expression.TENSE, "대장간?"),
        PIER_APPRENTICE(Cut.PIER_DEAL, Speaker.PORTER, Expression.TENSE, "만복이 데리고 있는 견습생이야."),
        PIER_PALM(Cut.PIER_DEAL, Speaker.RIVER_MAN, Expression.TENSE, "그래? 손 좀 펴 봐."),
        PIER_ASK_HANDS(Cut.PIER_HANDS, Speaker.MINU, Expression.TENSE, "왜요?"),
        PIER_YEARS(Cut.PIER_HANDS, Speaker.RIVER_MAN, Expression.TENSE, "쇠를 다룬 지 얼마나 됐지?"),
        PIER_CARE(Cut.PIER_HANDS, Speaker.MINU, Expression.TENSE, "……그게 왜 궁금한데요?"),
        PIER_SKILL(Cut.PIER_HANDS, Speaker.RIVER_MAN, Expression.TENSE, "열쇠도 만들 줄 아나?"),
        PIER_SURPRISE(Cut.PIER_KEY, Speaker.MINU, Expression.SURPRISED, "열쇠요?"),
        PIER_GLANCE(Cut.PIER_DEAL, "낯선 남자가 민우의 손에서 시선을 떼고 짐꾼을 돌아봤다."),
        PIER_INSTEAD(Cut.PIER_DEAL, Speaker.RIVER_MAN, Expression.TENSE, "굳이 대장장이를 데려올 필요가 없을지도 모르겠군."),
        PIER_ABLE(Cut.PIER_DEAL, Speaker.PORTER, Expression.TENSE, "저 녀석이 할 수 있겠어?"),
        PIER_TRY(Cut.PIER_DEAL, Speaker.RIVER_MAN, Expression.TENSE, "직접 시켜 보면 알겠지."),
        PIER_OFFER(Cut.PIER_KEY, Speaker.MINU, Expression.TENSE, "제가 도와드리면 이 아이는 보내 주실 건가요?"),
        PIER_BARGAIN(Cut.PIER_DEAL, Speaker.RIVER_MAN, Expression.TENSE, "그래. 네가 협조한다면야."),
        PIER_DONT(Cut.PIER_WHISPER, Speaker.RIVER_GIRL, Expression.SAD, "오빠…. 믿으면 안 돼요."),
        PIER_GUST(Cut.PIER_WIND, "강한 바람에 등불이 크게 흔들렸다. 남자가 한 손으로 불빛을 가렸다."),
        PIER_GAP(Cut.PIER_CRATE, "배를 묶어 둔 말뚝 너머로 나무 상자가 보였다. 짐꾼이 막고 선 돌계단까지는 세 걸음이었다."),
        PIER_RISK(Cut.PIER_CRATE, Speaker.MINU, Expression.TENSE, "이대로 따라가면 저 사람들이 뭘 하려는지 알 수 있어. 하지만 저 애를 정말 보내 줄까?"),
        PIER_CHOICE(Cut.PIER_CRATE, "배에 오르면 아이를 남자에게 맡겨야 한다. 상자를 밀어 길을 트면 협상할 기회는 사라진다."),
        PIER_ACCEPT(Cut.PIER_KEY, Speaker.MINU, Expression.TENSE, "만들 수 있어요. 대신 아이부터 풀어 주세요."),
        PIER_CHEAT(Cut.PIER_DEAL, Speaker.RIVER_MAN, Expression.TENSE, "솜씨를 확인하면 풀어 주마. 둘 다 태워."),
        PIER_BOARD(Cut.PIER_WILLING, "민우는 제 발로 배에 올랐다. 두 손은 자유로웠지만 아이는 벌써 배 안에 앉아 있었다."),
        PIER_READY(Cut.PIER_CRATE, Speaker.MINU, Expression.TENSE, "내가 밀면 계단으로 뛰어!"),
        PIER_TEST(Cut.PIER_CRATE, "상자를 힘껏 밀어 넘어뜨리세요"),
        PIER_FALL(Cut.PIER_TOPPLE, "상자가 넘어지자 짐꾼이 옆으로 비켜섰다. 민우가 아이를 앞세워 계단을 뛰어올랐다."),
        PIER_LOOSE(Cut.PIER_UNTIE, "돌계단 위 모퉁이에 몸을 숨긴 민우가 아이의 손목에서 밧줄을 풀었다."),
        PIER_FAIL(Cut.PIER_PORTER, "상자가 기우뚱하다 멈췄다. 짐꾼이 민우를 가리켰다. 등불을 든 남자가 뒤에서 민우의 팔을 붙잡았다."),
        PIER_LATE(Cut.PIER_DEAL, "등불이 다시 민우의 얼굴을 비췄다. 뒤로 다가온 짐꾼이 민우의 두 팔을 붙들었다."),
        PIER_BOUND(Cut.PIER_CAPTIVE, "두 손이 묶인 민우가 아이 옆에 앉혀졌다. 배가 선착장에서 멀어지기 시작했다.");

        final Cut cut;
        final Speaker speaker;
        final Expression expression;
        final String dialogue;

        ChapterTwo(Cut cut, String dialogue) {
            this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue);
        }

        ChapterTwo(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut = cut;
            this.speaker = speaker;
            this.expression = expression;
            this.dialogue = dialogue;
        }
    }

    private enum Whistle {

        // 17-A · 갈대밭에서 들려온 소리
        LIST_ARRIVE(Cut.LIST_FIRE, "나루 창고 지붕에서 아직 연기가 피어올랐다. 철용이 경비대원들과 함께 사람들을 뒷마당으로 이끌고 있었다."),
        LIST_CALL(Cut.LIST_FIRE, Speaker.MINU, Expression.TENSE, "철용 아저씨!"),
        LIST_WHERE(Cut.LIST_FIRE, Speaker.CHEOLYONG, Expression.TENSE, "민우야! 어디 갔다 오는 거야? 그런데 이 아이는 누구냐?"),
        LIST_HELP(Cut.LIST_FIRE, Speaker.MINU, Expression.TENSE, "설명은 이따가 할게요. 저희를 쫓아오는 사람이 있어요!"),
        LIST_HAT(Cut.LIST_PORTER, "새 밀짚모자를 쓰고 따라온 짐꾼이 경비대원들을 보자 처마 그늘로 한 걸음 물러섰다."),
        LIST_SHOUT(Cut.LIST_PORTER, Speaker.CHEOLYONG, Expression.TENSE, "거기 누구야!"),
        LIST_SLIP(Cut.LIST_PORTER, "철용이 골목으로 뛰어들었다. 잠시 뒤, 빈손으로 돌아온 철용이 가쁜 숨을 몰아쉬었다."),
        LIST_MISS(Cut.LIST_FIRE, Speaker.CHEOLYONG, Expression.TENSE, "놓쳤네…. 너희 둘은 괜찮아?"),
        LIST_SAFE(Cut.LIST_FIRE, Speaker.MINU, Expression.TENSE, "네. 재이 씨는요? 다친 데는 없어요?"),
        LIST_TOWEL(Cut.LIST_FIRE, Speaker.CHEOLYONG, Expression.TENSE, "응. 다행히 다친 곳은 없어. 지금은 창고 뒤쪽에서 주민들을 돌보고 있을 거야."),
        LIST_BACK(Cut.LIST_JAEI, "뒷마당 처마 밑에서 재이가 마른 담요를 나눠 주고 있었다."),
        LIST_WORRY(Cut.LIST_JAEI, Speaker.JAEI, Expression.TENSE, "민우 씨! 어디 계셨어요? 다들 걱정했잖아요."),
        LIST_NAME(Cut.LIST_JAEI, Speaker.SODAM, Expression.TENSE, "언니 이름이…… 재이예요?"),
        LIST_KNOW(Cut.LIST_JAEI, Speaker.JAEI, Expression.SURPRISED, "응? 그런데 내 이름을 어떻게 알아?"),
        LIST_ALSO(Cut.LIST_JAEI, Speaker.SODAM, Expression.SAD, "저한테도 그 이름을 쓰라고 했어요."),
        LIST_ME(Cut.LIST_JAEI, Speaker.JAEI, Expression.TENSE, "내 이름을?"),
        LIST_ORDER(Cut.LIST_JAEI, Speaker.MINU, Expression.TENSE, "나루에서 이 아이를 배에 태우려던 사람들이 시켰대요."),
        LIST_ONLY(Cut.LIST_JAEI, Speaker.JAEI, Expression.TENSE, "잠깐만요. 혹시 그 사람들이 제 이름만 알고 있었나요?"),
        LIST_WHAT(Cut.LIST_JAEI, Speaker.MINU, Expression.TENSE, "나루 창고에 있었다고 말하라고도 했대요."),
        LIST_STILL(Cut.LIST_JAEI, Speaker.JAEI, Expression.TENSE, "그럼 설마…."),
        LIST_WHY(Cut.LIST_JAEI, Speaker.MINU, Expression.NEUTRAL, "왜요?"),
        LIST_SHEET(Cut.LIST_JAEI, Speaker.JAEI, Expression.TENSE, "주민들이 이곳으로 대피할 때 제가 이름을 적어 뒀거든요."),
        LIST_COUNT(Cut.LIST_JAEI, Speaker.CHEOLYONG, Expression.TENSE, "누가 들어왔는지 확인하려고?"),
        LIST_GONE(Cut.LIST_JAEI, Speaker.JAEI, Expression.TENSE, "네. 미처 대피하지 못한 분들이 있는지 확인하려고요. 그런데 불이 나기 직전에 그 명단이 없어졌어요."),
        LIST_THINK(Cut.LIST_JAEI, Speaker.MINU, Expression.TENSE, "대피한 사람들의 이름을 알아내려고 명단을 가져간 건가?"),
        LIST_SIBLING(Cut.LIST_JAEI, Speaker.SODAM, Expression.SAD, "오빠, 제 동생은요? 지금쯤 강 건너에 있을 텐데…."),
        LIST_ONE(Cut.LIST_JAEI, Speaker.CHEOLYONG, Expression.TENSE, "대원들은 아직 불을 끄고 있어. 내가 같이 가 줄 테니 어디부터 갈지 정해 봐."),
        LIST_PICK(Cut.LIST_JAEI, "비가 더 오면 창고 뒤에 남은 흔적이 지워진다. 명단을 찾는 사이엔 소담의 동생을 태운 배가 더 멀어질 수 있다."),
        FERRY_STEPS(Cut.FERRY_TAIL, "둘은 피란 행렬에 섞여 윗길 돌계단을 올랐다. 사람들 너머로 새 모자를 쓴 짐꾼이 보였다."),
        TAIL_WATCH(Cut.FERRY_TAIL, Speaker.SODAM, Expression.TENSE, "오빠…. 저기, 저 아저씨가 계속 보고 있어요."),
        TAIL_SAFE(Cut.FERRY_TAIL, Speaker.MINU, Expression.TENSE, "괜찮아. 여기서는 우리한테 함부로 못 할 거야. 내 손 꼭 잡아."),
        TRAIL_CALL(Cut.TRAIL_FORK, Speaker.MINU, Expression.TENSE, "소담아! 어디 있어!"),
        TRAIL_SPLIT(Cut.TRAIL_FORK, "앞으로 이어진 길과 양옆으로 갈라지는 골목이 만나는 네거리에 도착했다. 빗물이 고인 흙길 위에 작은 발자국들이 어지럽게 찍혀 있었다."),
        TRAIL_SOLE(Cut.TRAIL_FORK, Speaker.MINU, Expression.TENSE, "소담이가 모퉁이를 돌 때 남긴 발자국…… 무늬가 어땠더라?"),
        TRAIL_TEST(Cut.TRAIL_FORK, "소담의 발자국을 찾으세요"),
        TRAIL_UNDER(Cut.TRAIL_CART, "발자국은 윗길 어귀의 수레 밑에서 끊겼다. 민우가 무릎을 굽히자 소담이 기어 나와 울다 웃었다."),
        TRAIL_CRY(Cut.TRAIL_CART, Speaker.SODAM, Expression.SAD, "오빠가 저를 두고 간 줄 알았어요…."),
        TRAIL_SORRY(Cut.TRAIL_CART, Speaker.MINU, Expression.NEUTRAL, "미안해. 많이 무서웠지? 이젠 같이 가자."),
        TRAIL_LOST(Cut.TRAIL_FORK, "빗물에 발자국이 뭉개졌다. 달려온 골목 뒤편에서 소담의 비명이 들렸다."),
        TRAIL_SCREAM(Cut.TRAIL_TAKEN, Speaker.SODAM, Expression.TENSE, "놔주세요!"),
        TRAIL_PICK(Cut.TRAIL_TAKEN, "짐꾼이 소담을 안고 나루로 내달렸다. 혼자 쫓아가면 맞서기 어렵고, 주민들을 부르러 가면 짐꾼이 시야에서 사라진다."),
        FERRY_MEET(Cut.FERRY_SHELTER, "윗길 끝 큰 기와집에 주민들이 모여 있었다. 처마 밑에서 한 남자가 젖은 옷자락을 짜고 있었다."),
        FERRY_FRIEND(Cut.FERRY_SHELTER, Speaker.MINU, Expression.TENSE, "뱃사공 아저씨!"),
        FERRY_REUNION(Cut.FERRY_SHELTER, Speaker.BOATMAN, Expression.NEUTRAL, "자네잖아! 여긴 어쩐 일인가?"),
        FERRY_ASK(Cut.FERRY_SHELTER, Speaker.MINU, Expression.NEUTRAL, "혹시 나루에서 배를 모시는 분이세요?"),
        FERRY_FIRST(Cut.FERRY_SHELTER, Speaker.BOATMAN, Expression.NEUTRAL, "그렇네. 아까 수문 관리소 앞에서 봤던 젊은이로군. 대장님 덕분에 여기까지 왔지."),
        FERRY_RIVER(Cut.FERRY_SHELTER, Speaker.MINU, Expression.TENSE, "지금 강을 건널 방법이 있을까요?"),
        FERRY_CURRENT(Cut.FERRY_SHELTER, Speaker.BOATMAN, Expression.NEUTRAL, "이 물살에? 대체 무슨 일인데 그러나?"),
        FERRY_CHILD(Cut.FERRY_SHELTER, Speaker.SODAM, Expression.SAD, "제 동생이 저쪽에 있어요…."),
        FERRY_WRIST(Cut.FERRY_SHELTER, "소담이 강 건너를 가리키자 소매 아래로 밧줄 자국이 드러났다. 민우는 나루에서 있었던 일을 털어놨다."),
        FERRY_TREE(Cut.FERRY_SHELTER, Speaker.BOATMAN, Expression.NEUTRAL, "강 건너 큰 나무라고 했나? 거긴 예전에 나루로 쓰던 곳이야. 지금은 물이 얕아져서 배를 대기가 어려워."),
        FERRY_SHALLOW(Cut.FERRY_SHELTER, Speaker.MINU, Expression.NEUTRAL, "그런데도 거기로 갔다고요?"),
        FERRY_RISE(Cut.FERRY_SHELTER, Speaker.BOATMAN, Expression.NEUTRAL, "오늘처럼 강물이 불었다면 가능하겠지."),
        FERRY_DRAW(Cut.FERRY_MAP, "뱃사공이 나뭇가지로 젖은 흙바닥에 강줄기를 그렸다. 큰 나무 아래로 짧은 금이 여럿 그어졌다."),
        FERRY_REEDS(Cut.FERRY_MAP, Speaker.BOATMAN, Expression.NEUTRAL, "여기가 큰 나무고 그 아래가 갈대밭일세. 갈대밭 안쪽에 예전에 쓰던 작은 선착장이 하나 더 있어."),
        FERRY_HIDDEN(Cut.FERRY_MAP, Speaker.MINU, Expression.NEUTRAL, "밖에서는 잘 안 보이는 곳인가요?"),
        FERRY_HIDE(Cut.FERRY_MAP, Speaker.BOATMAN, Expression.NEUTRAL, "그래. 배를 숨기기에는 그만한 곳이 없지."),
        FERRY_SECURE(Cut.FERRY_MAP, Speaker.MINU, Expression.TENSE, "아까 저희가 묶어 둔 배가 있잖아요!"),
        FERRY_ROW(Cut.FERRY_MAP, Speaker.BOATMAN, Expression.NEUTRAL, "그래. 그 배라면 건너갈 수 있겠어. 다만 자네 혼자 노를 젓기는 어려울 걸세."),
        FERRY_EMPTY(Cut.FERRY_MAP, Speaker.BOATMAN, Expression.NEUTRAL, "아쉽지만 내 배는 한 척도 남지 않았네."),
        FERRY_ELSE(Cut.FERRY_MAP, Speaker.MINU, Expression.TENSE, "그럼 다른 방법은 없을까요?"),
        FERRY_FISH(Cut.FERRY_MAP, Speaker.BOATMAN, Expression.NEUTRAL, "하류에 어부들이 배를 보관하는 곳이 있긴 한데…. 거기까지 가려면 시간이 좀 걸릴 거야."),
        FERRY_SEEN(Cut.FERRY_TAIL, "민우가 대문 너머를 살폈다. 밀짚모자가 아직도 돌계단 곁을 서성이고 있었다."),
        FERRY_WATCH(Cut.FERRY_SHELTER, Speaker.MINU, Expression.TENSE, "소담아, 넌 여기 아주머니들 곁에 있어. 저 아저씨가 다시 보이면 바로 소리쳐."),
        FERRY_PICK(Cut.FERRY_SHELTER, "지금 떠나면 경비대의 도움 없이 움직여야 한다. 형서를 찾으러 가면 그사이 물이 더 불어 배를 띄우기 어려워진다."),

        // 17-B · 강 건너 신호
        WHISTLE_ANSWER(Cut.WHISTLE_RUN, "삐익, 삑. 이번엔 아이를 태운 배에서 두 번, 짧게 답이 돌아왔다."),
        WHISTLE_SIGNAL(Cut.WHISTLE_RUN, Speaker.MINU, Expression.TENSE, "이번에는 휘파람으로 신호를 주고받는 건가?"),
        WHISTLE_ROCK(Cut.WHISTLE_RUN, "둑길 끝에서 강폭이 좁아졌다. 민우가 물가의 바위 위로 오르자 건너편 갈대가 양옆으로 벌어졌다."),
        OAR_CAST(Cut.WHISTLE_OAR, "민우가 마지막 매듭을 풀고 배에 올랐다. 노를 물에 담그기도 전에 뱃머리가 하류로 휙 돌아갔다."),
        OAR_START(Cut.WHISTLE_OAR, Speaker.MINU, Expression.SURPRISED, "어? 잠깐만!"),
        OAR_GUIDE(Cut.WHISTLE_OAR, "6초 동안 표시가 양 끝에 닿지 않게 버티세요. 왼쪽으로 쏠리면 왼쪽 노를, 오른쪽으로 쏠리면 오른쪽 노를 누르세요."),
        OAR_TEST(Cut.WHISTLE_OAR, "기운 쪽 노를 눌러 중심을 잡으세요"),
        OAR_SAFE(Cut.WHISTLE_DOCK, "물살을 가로지른 배가 갈대 사이로 미끄러졌다. 민우는 노를 거두고 갈대 줄기를 움켜잡았다."),
        OAR_CRASH(Cut.WHISTLE_POST, "쿵! 뱃머리가 갈대 뒤에 숨은 말뚝에 부딪혔다."),
        OAR_SOUND(Cut.WHISTLE_POST, Speaker.UNKNOWN_VOICE, Expression.TENSE, "방금 무슨 소리야?"),
        OAR_DUCK(Cut.WHISTLE_HIDE, "민우가 납작 엎드렸다. 등불 하나가 물가를 훑고 지나갔다. 남자 하나가 말뚝 옆에 남았다."),
        WHISTLE_OPEN(Cut.WHISTLE_DOCK, "갈대 사이로 난 좁은 물길 끝에 작은 선착장이 있었다. 남자들이 배에서 짐을 내리고 있었다."),
        WHISTLE_WIND(Cut.WHISTLE_HIDE, "회색 두건을 쓴 남자가 등불 아래로 다가섰다. 강바람이 두 사람의 목소리를 실어 왔다."),
        WHISTLE_COUNT(Cut.WHISTLE_MEN, Speaker.UNKNOWN_VOICE, Expression.TENSE, "이번엔 몇 명이지?"),
        WHISTLE_ONE(Cut.WHISTLE_MEN, Speaker.SCRIBE, Expression.NEUTRAL, "한 명입니다."),
        WHISTLE_SMITH(Cut.WHISTLE_MEN, Speaker.UNKNOWN_VOICE, Expression.TENSE, "대장장이는?"),
        WHISTLE_GUARD(Cut.WHISTLE_MEN, Speaker.SCRIBE, Expression.TENSE, "아직입니다. 경비대가 움직이는 바람에…."),
        WHISTLE_EXCUSE(Cut.WHISTLE_MEN, Speaker.UNKNOWN_VOICE, Expression.TENSE, "이제 와서 그런 소리를 하면 어쩌자는 거야."),
        WHISTLE_MORE(Cut.WHISTLE_MEN, Speaker.SCRIBE, Expression.TENSE, "다른 쪽에서도 사람을 보냈으니 곧 소식이 올 겁니다."),
        WHISTLE_MANBOK(Cut.WHISTLE_HEAR, Speaker.MINU, Expression.TENSE, "다른 쪽에서도 사람을 보냈다고? 그럼 만복 아저씨가 위험한 거잖아!"),
        WHISTLE_BOY(Cut.WHISTLE_MEN, Speaker.UNKNOWN_VOICE, Expression.TENSE, "그 견습생은 어떻게 됐어?"),
        WHISTLE_EAST(Cut.WHISTLE_MEN, Speaker.SCRIBE, Expression.NEUTRAL, "어제 동문을 통과했다는 연락을 받았습니다."),
        WHISTLE_NAME(Cut.WHISTLE_MEN, Speaker.UNKNOWN_VOICE, Expression.TENSE, "이름은 제대로 댔겠지?"),
        WHISTLE_MINU(Cut.WHISTLE_MEN, Speaker.SCRIBE, Expression.NEUTRAL, "네. 말씀하신 대로 민우라는 이름으로 들어갔습니다."),
        WHISTLE_WHY(Cut.WHISTLE_HEAR, Speaker.MINU, Expression.TENSE, "누군가 내 이름으로 동문을 통과했다고? 그래서 장부에 내 이름이 있었던 거야?"),
        WHISTLE_MISS(Cut.WHISTLE_HIDE, "더 잘 들리는 곳을 찾으려 몸을 옮기는 사이, 거센 빗소리에 뒷말이 묻혔다."),
        WHISTLE_WATCH(Cut.WHISTLE_HIDE, "말뚝을 지키던 남자가 다시 등불을 들어 올렸다. 불빛이 민우의 배에 한층 가까워졌다."),
        WHISTLE_PICK(Cut.WHISTLE_GIRL, "아이가 모퉁이 너머로 끌려간다. 계속 지켜보려면 자리를 옮겨야 한다. 그러면 두 사람의 대화는 들리지 않는다."),
        TIE_GLINT(Cut.WHISTLE_TIE, Speaker.MINU, Expression.TENSE, "저건 뭐지?"),
        TIE_FIND(Cut.WHISTLE_TIE, "갈대 뿌리에 붉은 댕기가 걸려 있었다. 민우가 손을 뻗어 건져 올렸다."),
        TIE_THINK(Cut.WHISTLE_TIE, Speaker.MINU, Expression.TENSE, "아까 그 아이가 하고 있던 거랑 똑같아. 이쪽으로 지나간 건 맞는 것 같은데…."),
        TIE_PICK(Cut.WHISTLE_TIE, "갈대 사이 물길은 금세 어두워진다. 혼자 더 들어가면 길을 잃을 수 있고, 지원을 청하러 돌아가면 흔적이 떠내려간다."),

        // 17-C · 열쇠와 밧줄
        COPY_DEMAND(Cut.COPY_PROMISE, Speaker.MINU, Expression.TENSE, "제가 따라오면 이 아이는 보내 준다고 했잖아요!"),
        COPY_AFTER(Cut.COPY_PROMISE, Speaker.RIVER_MAN, Expression.TENSE, "일을 마치면 보내 준다고 했지. 네가 할 일만 잘해 주면 둘 다 무사히 돌아갈 수 있으니까."),
        COPY_GIVE(Cut.COPY_IRON, "남자가 품에서 묵직한 쇠 열쇠를 꺼냈다. 오래 써서 닳은 자리에 비해 손잡이의 깨진 면은 유난히 밝았다."),
        COPY_SAME(Cut.COPY_IRON, Speaker.MINU, Expression.NEUTRAL, "이걸 똑같이 만들면 되는 건가요?"),
        COPY_CAN(Cut.COPY_IRON, Speaker.RIVER_MAN, Expression.TENSE, "그래. 할 수 있겠어?"),
        COPY_SIZE(Cut.COPY_EYE, Speaker.MINU, Expression.TENSE, "손잡이가 깨져 있네…. 이 정도 크기면 작은 서랍에 쓰는 열쇠는 아닌 것 같은데."),
        COPY_LOCK(Cut.COPY_EYE, Speaker.MINU, Expression.TENSE, "어디에 쓰는 열쇠예요?"),
        COPY_STOP(Cut.COPY_PROMISE, Speaker.RIVER_MAN, Expression.TENSE, "그건 네가 알 필요 없어."),
        COPY_TURN(Cut.COPY_EYE, "뱃머리 쪽에서 휘파람이 울렸다. 남자가 고개를 돌린 틈에 민우는 열쇠를 등불 가까이 들었다."),
        COPY_TEST(Cut.COPY_EYE, "열쇠의 손잡이와 톱니를 기억하세요"),
        COPY_FULL(Cut.COPY_EYE, Speaker.MINU, Expression.TENSE, "손잡이가 깨진 자리도, 톱니 세 개의 높이도 기억해 뒀어. 다시 보면 알아볼 수 있겠어."),
        COPY_PART(Cut.COPY_EYE, Speaker.MINU, Expression.TENSE, "손잡이가 깨진 건 기억나는데…. 끝에 달린 톱니가 어떻게 생겼더라?"),
        COPY_PRESS(Cut.COPY_PROMISE, Speaker.RIVER_MAN, Expression.TENSE, "자, 이제 대답해 봐. 혼자서 만들 수 있나?"),
        COPY_PICK(Cut.COPY_PROMISE, "할 수 있다고 하면 직접 솜씨를 보여 줘야 한다. 스승이 필요하다고 둘러대면 만복에게 사람을 보낼지도 모른다."),
        KNOT_SORRY(Cut.KNOT_TALK, Speaker.RIVER_GIRL, Expression.SAD, "오빠도 저 때문에 잡혔어요…."),
        KNOT_ASK(Cut.KNOT_TALK, Speaker.MINU, Expression.NEUTRAL, "네 잘못 아니야. 너 이름이 뭐야?"),
        KNOT_FALSE(Cut.KNOT_TALK, Speaker.RIVER_GIRL, Expression.SAD, "……재이요."),
        KNOT_WHAT(Cut.KNOT_TALK, Speaker.MINU, Expression.SURPRISED, "재이?"),
        KNOT_REAL(Cut.KNOT_TALK, Speaker.RIVER_GIRL, Expression.SAD, "아니요…. 소담이요."),
        KNOT_WHY(Cut.KNOT_TALK, Speaker.MINU, Expression.NEUTRAL, "그런데 처음엔 왜 재이라고 대답했어?"),
        KNOT_REASON(Cut.KNOT_TALK, Speaker.SODAM, Expression.SAD, "그렇게 대답하지 않으면 동생을 못 만나게 하겠다고 했어요…."),
        KNOT_EDGE(Cut.KNOT_PLANK, "배가 흔들릴 때마다 손등에 까슬한 게 닿았다. 널빤지 한쪽이 쪼개져 날카롭게 들떠 있었다."),
        KNOT_IDEA(Cut.KNOT_PLANK, Speaker.MINU, Expression.TENSE, "저기에 밧줄을 문지르면 풀 수 있을지도 몰라."),
        KNOT_EYES(Cut.KNOT_TALK, Speaker.SODAM, Expression.TENSE, "오빠, 저 아저씨가 이쪽을 보고 있어요."),
        KNOT_WAIT(Cut.KNOT_GUARD, "남자는 번갈아 뱃머리와 두 사람을 살폈다. 이쪽을 돌아보기 직전에는 꼭 한쪽 어깨가 먼저 움직였다."),
        KNOT_TEST(Cut.KNOT_GUARD, "등을 보일 때 누르고 돌아보면 떼세요"),
        KNOT_FREE(Cut.KNOT_HIDE, "마지막 한 올이 끊겼다. 민우는 두 손을 붙인 채 소매로 밧줄 끝을 가렸다."),
        KNOT_SIGN(Cut.KNOT_HIDE, Speaker.MINU, Expression.TENSE, "소담아. 놀라지 말고, 내 손 좀 봐."),
        FREE_PICK(Cut.KNOT_HIDE, "소담에게 다가가면 풀린 밧줄을 들킬 수 있다. 배가 닿을 때까지 기다리면 둘이 따로 끌려갈지도 모른다."),
        KNOT_CAUGHT(Cut.KNOT_GUARD, Speaker.RIVER_MAN, Expression.TENSE, "얌전히 있으라고 했을 텐데."),
        KNOT_AGAIN(Cut.KNOT_PLANK, "남자가 해진 밧줄을 걷어 내고 더 짧은 줄로 두 손을 단단히 묶었다."),
        BOUND_PICK(Cut.KNOT_TALK, "매듭은 소담 쪽에 있다. 도움을 청하면 소담까지 위험해지고, 남자에게 협조하면 탈출할 기회를 놓친다."),
        OTHER_SAFE(Cut.OTHER_CRATE, Speaker.MINU, Expression.TENSE, "괜찮아? 걸을 수 있겠어?"),
        OTHER_YES(Cut.OTHER_CRATE, Speaker.RIVER_GIRL, Expression.SAD, "네…."),
        OTHER_GO(Cut.OTHER_CRATE, Speaker.MINU, Expression.TENSE, "우선 여기서 벗어나자."),
        OTHER_KEY(Cut.OTHER_CRATE, Speaker.RIVER_GIRL, Expression.TENSE, "잠깐만요. 저 사람들한테 열쇠를 만들어 주면 안 돼요."),
        OTHER_WHY(Cut.OTHER_CRATE, Speaker.MINU, Expression.NEUTRAL, "왜?"),
        OTHER_BEFORE(Cut.OTHER_CRATE, Speaker.RIVER_GIRL, Expression.TENSE, "저번에도 다른 오빠한테 똑같은 말을 했거든요."),
        OTHER_BOY(Cut.OTHER_CRATE, Speaker.MINU, Expression.SURPRISED, "다른 오빠?"),
        OTHER_FORGE(Cut.OTHER_MEMORY, Speaker.RIVER_GIRL, Expression.TENSE, "저랑 동생이 잡혀 있던 곳에 있던 오빠요. 대장간에서 일할 거라고 했어요."),
        OTHER_WHERE(Cut.OTHER_CRATE, Speaker.MINU, Expression.TENSE, "그 사람이 지금 어디 있는지 알아?"),
        OTHER_HAT(Cut.OTHER_MEMORY, Speaker.RIVER_GIRL, Expression.TENSE, "어제 저녁에 밀짚모자를 쓴 아저씨가 데려갔어요."),
        OTHER_THINK(Cut.OTHER_CRATE, Speaker.MINU, Expression.TENSE, "그 짐꾼이 다른 대장장이 견습생도 데려갔다고?"),
        OTHER_ASK(Cut.OTHER_CRATE, Speaker.MINU, Expression.NEUTRAL, "난 민우야. 넌 이름이 뭐야?"),
        OTHER_NAME(Cut.OTHER_CRATE, Speaker.RIVER_GIRL, Expression.SAD, "소담이요. 누가 물으면 재이라는 이름을 대랬는데…. 오빠한테는 진짜 이름을 알려 드릴래요."),
        OTHER_UP(Cut.SODAM_ROAD, "둘은 상자 뒤를 빠져나와 윗길로 향했다. 돌계단 아래에서 여러 사람의 발소리가 들렸다."),
        OTHER_PICK(Cut.SODAM_ROAD, "계단 위를 지나면 몸을 숨길 곳이 없다. 지금 멈춰 더 물어보면 뒤따라오는 사람들에게 들킬 수 있다."),

        // 17 · 선택과 시간 초과
        LIST_PAPER(Cut.LIST_JAEI, Speaker.MINU, Expression.TENSE, "재이 씨, 명단을 마지막으로 본 곳이 어디예요? 거기부터 찾아봐요."),
        LIST_RESCUE(Cut.LIST_FIRE, Speaker.MINU, Expression.TENSE, "철용 아저씨, 소담이 동생을 구하러 가야 해요. 저랑 같이 가 주세요."),
        LIST_LATE(Cut.LIST_JAEI, "대답하기도 전에 지붕 일부가 내려앉았다. 철용이 사람들을 마당 밖으로 내보내기 시작했다."),
        FERRY_CROSS(Cut.FERRY_SHELTER, Speaker.BOATMAN, Expression.NEUTRAL, "노는 내가 젓지. 자네는 뱃머리에서 물길을 살펴 주게."),
        FERRY_BORROW(Cut.FERRY_SHELTER, "뱃사공과 민우는 소담을 주민들에게 맡기고 어부들의 배를 구하러 하류로 서둘렀다."),
        FERRY_REPORT(Cut.FERRY_SHELTER, Speaker.MINU, Expression.TENSE, "제가 대장님을 모셔 올게요. 그동안 소담이를 부탁드려요."),
        FERRY_LATE(Cut.FERRY_MAP, "처마에서 쏟아진 물이 흙바닥의 그림을 지웠다. 하류에서 길이 잠겼다는 외침이 들렸다."),
        TRAIL_RUN(Cut.TRAIL_TAKEN, "민우는 멀어지는 밀짚모자에서 눈을 떼지 않고 돌계단을 두 칸씩 뛰어 내려갔다."),
        TRAIL_HELP(Cut.TRAIL_FORK, Speaker.MINU, Expression.TENSE, "도와주세요! 저 사람이 아이를 데려가고 있어요! 나루로 가는 길을 막아 주세요!"),
        TRAIL_LATE(Cut.TRAIL_FORK, "빗소리에 소담의 목소리가 묻혔다. 민우가 나루에 닿았을 땐 배 한 척이 이미 떠나고 있었다."),
        WHISTLE_LISTEN(Cut.WHISTLE_MEN, Speaker.UNKNOWN_VOICE, Expression.TENSE, "대장간에 보낸 놈이 돌아오면 곧장 내게 데려와."),
        WHISTLE_FOLLOW(Cut.WHISTLE_GIRL, "민우는 아이의 분홍 저고리를 눈으로 좇았다. 아이를 데려가던 남자들이 작은 문 앞에 멈췄다."),
        WHISTLE_LATE(Cut.WHISTLE_DOCK, "문이 닫히고 선착장의 등불이 꺼졌다. 갈대 너머에서 휘파람이 한 번 더 울렸다."),
        TIE_SEARCH(Cut.WHISTLE_TIE, "민우는 댕기가 걸려 있던 갈대 줄기를 들췄다. 줄기 여러 개가 물살과 반대쪽으로 꺾여 있었다."),
        TIE_RETURN(Cut.WHISTLE_RUN, "민우는 젖은 댕기를 품에 넣고 경비대가 있는 마을 쪽으로 되달렸다."),
        TIE_LATE(Cut.REED_LOST, "물이 둑 위로 넘쳤다. 민우는 무너지는 흙을 피해 높은 곳까지 물러났다."),
        COPY_YES(Cut.COPY_PROMISE, Speaker.MINU, Expression.TENSE, "할 수 있어요. 그 대신 제가 일하는 동안 이 아이를 제 곁에 있게 해 주세요."),
        COPY_LIE(Cut.COPY_PROMISE, Speaker.MINU, Expression.TENSE, "이건 혼자서는 무리예요. 대장장이 한 분이 더 있어야 해요."),
        COPY_LATE(Cut.COPY_PROMISE, Speaker.RIVER_MAN, Expression.TENSE, "대답이 늦군. 네 스승에게 직접 묻는 편이 빠르겠어."),
        FREE_BOTH(Cut.KNOT_HIDE, "민우는 배가 기우는 순간 소담에게 몸을 기댔다. 소매 아래로 손을 뻗어 소담의 매듭을 더듬었다."),
        FREE_STILL(Cut.KNOT_HIDE, Speaker.MINU, Expression.TENSE, "눈 감고 자는 척해. 배가 멈추면 내가 알려 줄게."),
        FREE_LATE(Cut.KNOT_GUARD, "남자가 두 사람 사이로 다가와 앉았다. 민우는 풀린 밧줄을 다시 손에 감았다."),
        BOUND_HELP(Cut.KNOT_TALK, Speaker.MINU, Expression.TENSE, "소담아. 내 손 뒤쪽에 매듭이 보이니? 줄 끝이 어디 있는지만 알려 줘."),
        BOUND_DEAL(Cut.KNOT_GUARD, Speaker.MINU, Expression.TENSE, "저기요. 그 열쇠, 제가 한번 볼게요. 이대로는 손가락이 굳어서 일을 못 해요."),
        BOUND_LATE(Cut.KNOT_GUARD, "배 밑에 자갈이 긁혔다. 남자가 먼저 민우의 팔을 붙잡아 일으켰다."),
        OTHER_MORE(Cut.SODAM_ROAD, Speaker.SODAM, Expression.TENSE, "그 오빠가 마지막으로 저한테 물어봤어요. 혹시 민우라는 사람을 아느냐고요."),
        OTHER_LEAVE(Cut.SODAM_ROAD, "민우는 소담의 손을 꼭 잡았다. 발소리가 계단 끝에 닿기 전에 둘은 윗길을 가로질렀다."),
        OTHER_LATE(Cut.SODAM_ROAD, "돌계단 위로 등불이 솟았다. 두 사람의 긴 그림자가 맞은편 담에 드리웠다.");

        final Cut cut;
        final Speaker speaker;
        final Expression expression;
        final String dialogue;

        Whistle(Cut cut, String dialogue) {
            this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue);
        }

        Whistle(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut = cut;
            this.speaker = speaker;
            this.expression = expression;
            this.dialogue = dialogue;
        }
    }

    private enum Landing {

        // 18-A. 먼저 도착한 아이
        SCRAP_DESK(Cut.PAPER_DESK, "철용이 소담을 곁에 두고 주민들을 살피는 사이, 재이는 민우를 창고 뒤편 처마 밑 탁자로 안내했다. 벼루 옆엔 젖은 종잇조각만 몇 장 남아 있었다."),
        SCRAP_HERE(Cut.PAPER_DESK, Speaker.JAEI, Expression.TENSE, "여기예요. 분명히 이 위에 올려놨는데……."),
        SCRAP_WHEN(Cut.PAPER_DESK, Speaker.MINU, Expression.NEUTRAL, "마지막으로 명단을 봤을 때가 언제예요?"),
        SCRAP_TIME(Cut.PAPER_DESK, Speaker.JAEI, Expression.TENSE, "불이 나기 조금 전이었어요. 할머니 한 분이 가족을 찾고 계셔서 명단을 확인해 드렸거든요."),
        SCRAP_WHO(Cut.PAPER_DESK, Speaker.MINU, Expression.NEUTRAL, "그때 주변에 다른 사람은 없었어요?"),
        SCRAP_ONE(Cut.PAPER_DESK, Speaker.JAEI, Expression.SURPRISED, "아! 한 분 계셨어요."),
        SCRAP_WHICH(Cut.PAPER_DESK, Speaker.MINU, Expression.TENSE, "어떤 분이셨는데요?"),
        SCRAP_PORTER(Cut.PAPER_DESK, Speaker.JAEI, Expression.TENSE, "짐을 나르는 일을 하시는 분 같았어요. 창고에 들어온 사람이 몇 명이나 되는지 물어보셨어요."),
        SCRAP_HAT(Cut.PAPER_DESK, Speaker.MINU, Expression.TENSE, "혹시 밀짚모자를 쓰고 계셨나요?"),
        SCRAP_KNOW(Cut.PAPER_DESK, Speaker.JAEI, Expression.SURPRISED, "네! 어떻게 아셨어요?"),
        SCRAP_THINK(Cut.PAPER_DESK, Speaker.MINU, Expression.TENSE, "역시 그 사람이었어."),
        SCRAP_TUG(Cut.PAPER_MUD, Speaker.SODAM, Expression.TENSE, "오빠. 저기 뭐가 있어요."),
        SCRAP_SOIL(Cut.PAPER_MUD, "탁자 아래 진흙 위로 젖은 잎과 나뭇가지가 겹겹이 쌓여 있었다. 처마에서 쏟아진 물이 잎사귀를 들썩였다."),
        SCRAP_TEST(Cut.PAPER_MUD, "잎을 옆으로 밀고 명단 조각을 누르세요"),
        SCRAP_FOUND(Cut.PAPER_SCRAP, Speaker.MINU, Expression.NEUTRAL, "재이 씨. 혹시 이거예요?"),
        SCRAP_HAND(Cut.PAPER_SCRAP, Speaker.JAEI, Expression.SURPRISED, "맞아요! 제가 쓴 글씨예요."),
        SCRAP_CIRCLES(Cut.PAPER_SCRAP, "남은 이름 몇 개 옆에 먹으로 작은 동그라미가 그려져 있었다."),
        SCRAP_MARK(Cut.PAPER_SCRAP, Speaker.MINU, Expression.TENSE, "이 동그라미도 재이 씨가 그린 거예요?"),
        SCRAP_NO(Cut.PAPER_SCRAP, Speaker.JAEI, Expression.TENSE, "아니요. 전 이름만 적었는데요."),
        SCRAP_JAEI(Cut.PAPER_SCRAP, Speaker.MINU, Expression.TENSE, "그런데…… 재이 씨 이름 옆에도 표시가 있어요."),
        SCRAP_ME(Cut.PAPER_SCRAP, Speaker.JAEI, Expression.SURPRISED, "제 이름에도요?"),
        SCRAP_MORE(Cut.PAPER_SCRAP, Speaker.MINU, Expression.TENSE, "소담이한테 재이 씨 이름을 쓰라고 했었지. 그럼 동그라미가 그려진 다른 사람들의 이름도……."),
        SCRAP_RAIN(Cut.PAPER_MUD, "탁자 밑을 쓸고 간 빗물에 종잇조각 하나가 떠내려갔다. 손을 뻗었을 땐 이미 돌 틈으로 사라진 뒤였다."),
        SCRAP_OH(Cut.PAPER_MUD, Speaker.MINU, Expression.SURPRISED, "아……!"),
        SCRAP_LOST(Cut.PAPER_DESK, Speaker.JAEI, Expression.TENSE, "혹시 명단이었을까요?"),
        SCRAP_DUNNO(Cut.PAPER_DESK, Speaker.MINU, Expression.TENSE, "잘 모르겠어요. 글씨가 적혀 있긴 했는데……."),
        SCRAP_BACK(Cut.PAPER_NEWS, Speaker.CHEOLYONG, Expression.TENSE, "민우야. 그 밀짚모자를 쓴 사람 말이야."),
        SCRAP_CAUGHT(Cut.PAPER_NEWS, Speaker.MINU, Expression.TENSE, "찾으셨어요?"),
        SCRAP_WITNESS(Cut.PAPER_NEWS, Speaker.CHEOLYONG, Expression.TENSE, "아니. 그런데 그 사람이 어디로 갔는지 본 사람이 있어."),
        SCRAP_WHERE(Cut.PAPER_NEWS, Speaker.MINU, Expression.TENSE, "어디로요?"),
        SCRAP_SHOP(Cut.PAPER_NEWS, Speaker.CHEOLYONG, Expression.TENSE, "대장간 쪽으로 갔다는데?"),
        SCRAP_FORGE(Cut.PAPER_NEWS, Speaker.MINU, Expression.SURPRISED, "대장간이요?"),
        SCRAP_RISK(Cut.PAPER_NEWS, Speaker.MINU, Expression.TENSE, "만복 아저씨가 아직 거기 계실 텐데……."),
        SCRAP_STAY(Cut.PAPER_NEWS, Speaker.CHEOLYONG, Expression.TENSE, "재이 혼자선 부상자들을 다 못 돌봐. 널 따라가려면 소담이를 맡아 줄 사람부터 찾아야 해."),
        SCRAP_PICK(Cut.PAPER_NEWS, "지금 혼자 뛰면 짐꾼보다 먼저 대장간에 닿을지 모른다. 철용과 동생을 찾으러 가면 만복에게 경고할 사람이 없다."),
        THREAD_KNEEL(Cut.THREAD_TALK, "철용이 담요를 두른 소담 앞에 한쪽 무릎을 꿇었다."),
        THREAD_AGE(Cut.THREAD_TALK, Speaker.CHEOLYONG, Expression.TENSE, "소담이라고 했지? 동생은 몇 살이니?"),
        THREAD_SEVEN(Cut.THREAD_TALK, Speaker.SODAM, Expression.SAD, "일곱 살이요."),
        THREAD_CLOTH(Cut.THREAD_TALK, Speaker.CHEOLYONG, Expression.TENSE, "어떤 옷을 입고 있었는지 기억나?"),
        THREAD_YELLOW(Cut.THREAD_TALK, Speaker.SODAM, Expression.TENSE, "노란색 저고리요. 제가 어제 입혀 줬어요."),
        THREAD_ELSE(Cut.THREAD_TALK, Speaker.CHEOLYONG, Expression.TENSE, "또 알아볼 만한 게 있을까?"),
        THREAD_WRIST(Cut.THREAD_TALK, "소담이 제 손목을 동그랗게 감싸 쥐었다."),
        THREAD_BAND(Cut.THREAD_RED, Speaker.SODAM, Expression.TENSE, "여기에 빨간 실로 만든 팔찌가 있어요."),
        THREAD_ASK(Cut.THREAD_TALK, Speaker.MINU, Expression.NEUTRAL, "팔찌?"),
        THREAD_TIGHT(Cut.THREAD_RED, Speaker.SODAM, Expression.SAD, "제가 만들어 줬어요. 자꾸 잃어버려서 이번에는 꽉 묶어 줬는데……."),
        THREAD_HURT(Cut.THREAD_TALK, Speaker.SODAM, Expression.SAD, "그거 때문에 손목이 아프다고 했거든요."),
        THREAD_AGAIN(Cut.THREAD_TALK, Speaker.SODAM, Expression.SAD, "다시 만나면 조금 느슨하게 해 주려고 했는데……."),
        THREAD_SOFT(Cut.THREAD_TALK, Speaker.CHEOLYONG, Expression.HAPPY, "그럼 얼른 찾아서 다시 묶어 줘야겠네."),
        THREAD_TREE(Cut.PAPER_NEWS, Speaker.CHEOLYONG, Expression.TENSE, "민우야. 강 건너 어디라고 했지?"),
        THREAD_POINT(Cut.PAPER_NEWS, Speaker.MINU, Expression.NEUTRAL, "커다란 나무가 있는 곳이래요."),
        THREAD_WAY(Cut.PAPER_NEWS, Speaker.CHEOLYONG, Expression.TENSE, "큰 나무……. 거기라면 배를 타지 않고도 가까이 갈 수 있는 길이 있어."),
        THREAD_REALLY(Cut.PAPER_NEWS, Speaker.MINU, Expression.SURPRISED, "정말요?"),
        THREAD_WATER(Cut.PAPER_NEWS, Speaker.CHEOLYONG, Expression.TENSE, "다만 지금도 지나갈 수 있을지는 모르겠어."),
        THREAD_UP(Cut.THREAD_BRIDGE, "재이에게 소담을 맡긴 두 사람은 강을 거슬러 올라갔다. 빗줄기 사이로 오래된 돌다리의 둥근 아치가 보였다."),
        THREAD_LATE(Cut.LIST_FIRE, "철용이 마지막 주민을 부축하고 나오자 뒷마당으로 기왓장이 쏟아졌다. 탁자가 깔린 자리로 물이 흘러들었다."),
        THREAD_BLOCK(Cut.PAPER_NEWS, Speaker.CHEOLYONG, Expression.TENSE, "난 여기 남아야겠어. 소담이는 내가 지킬 테니 넌 경비대에 알려 줘."),
        BEACON_ROPE(Cut.REED_BOAT, "주민들에게 소담을 맡긴 두 사람은 나루로 내려왔다. 뱃사공이 민우와 묶어 둔 배의 매듭을 풀었다."),
        BEACON_RENT(Cut.LAMP_SKIFF, "하류에서 어부의 허락을 받아 배를 빌렸다. 강을 거슬러 오르는 사이 큰 나무 아래에서 불빛 하나가 사라졌다."),
        BEACON_SPY(Cut.LIST_PORTER, "두 사람의 배가 물살을 타기 시작하자 밀짚모자를 쓴 짐꾼이 나무 뒤에서 나왔다. 그는 배가 향한 쪽을 보고 골목으로 뛰어갔다."),
        BEACON_OUT(Cut.LAMP_SKIFF, "뱃사공이 노를 젓는 동안 민우는 뱃머리에 앉아 등불을 들었다. 강 한가운데선 빗소리도 물살에 묻혔다."),
        BEACON_TREE(Cut.LAMP_SKIFF, Speaker.BOATMAN, Expression.NEUTRAL, "저기 보이나? 저게 아까 말한 큰 나무일세."),
        BEACON_YES(Cut.LAMP_HUT, Speaker.MINU, Expression.NEUTRAL, "네. 보여요."),
        BEACON_NONE(Cut.LAMP_HUT, Speaker.BOATMAN, Expression.NEUTRAL, "그런데 이상하군. 나무 아래에 배가 한 척도 없어."),
        BEACON_MOVED(Cut.LAMP_SKIFF, Speaker.MINU, Expression.TENSE, "이미 다른 곳으로 이동한 걸까요?"),
        BEACON_COVER(Cut.LAMP_SKIFF, Speaker.BOATMAN, Expression.NEUTRAL, "그럴 수도 있지. 그런데…… 잠깐 등불 좀 가려 보게."),
        BEACON_HINT(Cut.LAMP_HUT, "불빛을 가리자 건너편에 작은 빛들이 보이기 시작했다. 반딧불이와 물결 사이로 일정한 간격으로 깜빡이는 빛이 있었다."),
        BEACON_TEST(Cut.LAMP_HUT, "좌우로 살펴보고 규칙적으로 깜빡이는 빛을 누르세요"),
        BEACON_HIT(Cut.LAMP_HUT, Speaker.MINU, Expression.TENSE, "아저씨! 갈대밭 안쪽에 불빛이 있어요."),
        BEACON_RIGHT(Cut.LAMP_SKIFF, Speaker.BOATMAN, Expression.NEUTRAL, "역시 저쪽이었군."),
        BEACON_CHILD(Cut.LAMP_SHADOW, "그 순간 큰 나무 아래 오두막 창문으로 작은 그림자가 지나갔다."),
        BEACON_STOP(Cut.LAMP_SHADOW, Speaker.MINU, Expression.TENSE, "잠깐만요. 저 집에도 누가 있는 것 같아요. 방금 창문 앞을 지나갔어요."),
        BEACON_EMPTY(Cut.LAMP_SKIFF, Speaker.BOATMAN, Expression.NEUTRAL, "저 집에? 이상하네. 저긴 몇 년 전부터 아무도 살지 않는데."),
        BEACON_PICK(Cut.LAMP_HUT, "오두막으로 이어지는 샛물과 갈대밭 물길이 갈라진다. 물살이 거세 한쪽으로 들어서면 거슬러 돌아올 수 없다."),
        BEACON_DRIFT(Cut.LAMP_HUT, "불빛을 찾는 사이 배가 오두막 가까이 밀려갔다. 문 앞에 서 있던 남자가 이쪽으로 등불을 비췄다."),
        BEACON_SEEN(Cut.LAMP_HUT, Speaker.UNKNOWN_VOICE, Expression.TENSE, "거기 누구요!"),
        BEACON_EXPOSED(Cut.LAMP_SKIFF, "뱃사공이 황급히 노를 틀었다. 오두막 쪽에서 날카로운 휘파람이 울렸다."),
        BEACON_DETOUR(Cut.FERRY_MAP, "하류로 내려가는 길이 잠겼다. 뱃사공이 그림에서 나뭇가지를 떼고 언덕 쪽을 가리켰다."),
        BEACON_HILL(Cut.FERRY_SHELTER, Speaker.BOATMAN, Expression.NEUTRAL, "어부들 집에 가려면 산등성이를 돌아야겠어. 물이 더 차기 전에 서두르게."),
        REPORT_RUN(Cut.GUARD_MEET, "기와집에 소담을 맡기고 돌아온 민우는 대원 둘과 함께 골목을 살피던 형서를 발견했다."),
        REPORT_TIE(Cut.WHISTLE_TIE, "민우는 젖은 댕기를 들고 둑길을 달려 마을 어귀에서 형서와 대원들을 만났다."),
        REPORT_SHIFT(Cut.GUARD_MEET, Speaker.MINU, Expression.TENSE, "대장님!"),
        REPORT_MISSING(Cut.GUARD_MEET, Speaker.HYEONGSEO, Expression.TENSE, "민우야! 널 찾고 있었어. 어디 갔다 온 거야?"),
        REPORT_MAT(Cut.GUARD_MEET, Speaker.MINU, Expression.TENSE, "나루에서 아이 한 명을 구했어요. 그런데 그 아이 동생은 이미 배에 태워서 데려갔대요."),
        REPORT_LOST(Cut.GUARD_MEET, Speaker.MINU, Expression.TENSE, "나루에서 아이를 태운 배를 쫓다 놓쳤어요. 동생도 먼저 끌려갔대요. 갈대밭 근처에서 이 댕기를 주웠어요."),
        REPORT_BY(Cut.GUARD_MEET, Speaker.HYEONGSEO, Expression.TENSE, "누가?"),
        REPORT_PORTER(Cut.GUARD_MEET, Speaker.MINU, Expression.TENSE, "밀짚모자를 쓴 짐꾼하고, 배에 있던 남자들이요."),
        REPORT_QUESTION18(Cut.GUARD_ASK, Speaker.HYEONGSEO, Expression.TENSE, "밀짚모자를 쓴 짐꾼……. 아까 네가 봤다는 사람이 어떻게 생겼다고 했지?"),
        REPORT_GREEN(Cut.GUARD_ASK, Speaker.WATCHMAN, Expression.NEUTRAL, "밀짚모자를 쓰고 짙은 녹색 옷을 입고 있었습니다."),
        REPORT_MATCH(Cut.GUARD_ASK, Speaker.MINU, Expression.TENSE, "맞아요! 그 사람이에요."),
        REPORT_ENTER(Cut.GUARD_MEET, Speaker.HYEONGSEO, Expression.TENSE, "그 사람이라면 조금 전에 대장간 뒷골목으로 향했다는데. 민우야, 만복 아저씨는 지금 어디 계셔?"),
        REPORT_INSIDE(Cut.GUARD_MEET, Speaker.MINU, Expression.SURPRISED, "대장간에 계실 거예요."),
        REPORT_GO(Cut.GUARD_GO, Speaker.HYEONGSEO, Expression.TENSE, "두 사람은 나루를 조사해. 민우야, 우린 대장간으로 가자. 서두르자."),
        CHASE_NEAR(Cut.TRAIL_BOAT_BLOCK, "돌계단을 다 내려온 민우가 배로 통하는 길목을 가로막았다. 짐꾼은 소담을 내려놓고 배 쪽으로 몸을 돌렸다."),
        CHASE_SHOUT(Cut.TRAIL_BOAT_BLOCK, Speaker.MINU, Expression.TENSE, "소담아, 내 쪽으로 뛰어!"),
        CHASE_HELP(Cut.TRAIL_HELP_WAY, "외침을 들은 주민 둘이 계단 아래에서 긴 장대를 가로질러 길을 막았다. 짐꾼이 소담을 내려놓고 좁은 샛길로 달아났다."),
        CHASE_REJOIN(Cut.LANE_WALL, "민우는 뛰어온 소담의 손을 꼭 잡았다. 둘은 나루에서 멀어지려고 돌담을 따라 윗길로 올랐다."),
        CHASE_GONE(Cut.WHISTLE_RUN, "민우가 둑길로 뛰어오르자 멀어지는 배 뒤로 분홍빛 소매가 보였다. 소담이 있는 힘껏 팔을 흔들었다."),
        CHASE_SIGNAL(Cut.WHISTLE_RUN, Speaker.MINU, Expression.TENSE, "저쪽을 가리키는 건가? 큰 나무가 아니라 그 아래쪽 갈대밭인데……."),

        // 18-B. 엿들은 거래
        DIVE_HAND(Cut.DIVE_SHEET, "갈대 너머로 회색 두건을 쓴 남자가 접힌 종이를 건넸다. 민우가 바람 소리에 맞춰 자세를 낮췄다."),
        DIVE_ALL(Cut.DIVE_SHEET, Speaker.DARK_MAN, Expression.TENSE, "이게 전부야?"),
        DIVE_NAMES(Cut.DIVE_SHEET, Speaker.SCRIBE, Expression.NEUTRAL, "네. 창고에 있던 사람들의 명단입니다."),
        DIVE_CIRCLE(Cut.DIVE_SHEET, Speaker.DARK_MAN, Expression.TENSE, "여기 표시해 둔 사람들은?"),
        DIVE_USED(Cut.DIVE_SHEET, Speaker.SCRIBE, Expression.NEUTRAL, "이미 사용한 이름들입니다."),
        DIVE_WHY(Cut.DIVE_WATER, Speaker.MINU, Expression.TENSE, "사용한 이름이라고?"),
        DIVE_ONCE(Cut.DIVE_SHEET, Speaker.DARK_MAN, Expression.TENSE, "한 번 다른 사람에게 맡긴 이름은 새로 데려온 사람에게 다시 쓰지 마."),
        DIVE_OK(Cut.DIVE_SHEET, Speaker.SCRIBE, Expression.NEUTRAL, "알겠습니다."),
        DIVE_NEAR(Cut.DIVE_FIRE, "검은 옷의 남자가 명단을 접어 등불 가까이 가져갔다."),
        DIVE_HARD(Cut.DIVE_FIRE, Speaker.DARK_MAN, Expression.TENSE, "그런데 대장장이 하나 데려오는 게 그렇게 어려워?"),
        DIVE_FIRST(Cut.DIVE_SHEET, Speaker.SCRIBE, Expression.TENSE, "먼저 데려간 녀석이 할 수 있다고 해서……."),
        DIVE_FAIL(Cut.DIVE_SHEET, Speaker.DARK_MAN, Expression.TENSE, "결국 못 만들었잖아."),
        DIVE_SORRY(Cut.DIVE_SHEET, Speaker.SCRIBE, Expression.TENSE, "죄송합니다."),
        DIVE_TIME(Cut.DIVE_FIRE, Speaker.DARK_MAN, Expression.TENSE, "날이 밝으면 열쇠를 돌려줘야 해. 그 전에 끝내."),
        DIVE_BORROW(Cut.DIVE_WATER, Speaker.MINU, Expression.TENSE, "열쇠를 돌려줘야 한다고? 누군가에게 빌려 온 건가?"),
        DIVE_MINU(Cut.DIVE_SHEET, Speaker.SCRIBE, Expression.TENSE, "그런데 민우라는 이름은 어떻게 할까요?"),
        DIVE_REASON(Cut.DIVE_SHEET, Speaker.DARK_MAN, Expression.TENSE, "그게 왜?"),
        DIVE_REAL(Cut.DIVE_SHEET, Speaker.SCRIBE, Expression.TENSE, "진짜 민우가 아직 마을에 남아 있다고 합니다."),
        DIVE_BAD(Cut.DIVE_FIRE, Speaker.DARK_MAN, Expression.TENSE, "……그건 곤란한데."),
        DIVE_ORDER(Cut.DIVE_SHEET, Speaker.DARK_MAN, Expression.TENSE, "찾아. 아직 마을에 있을 거야."),
        DIVE_FEAR(Cut.WHISTLE_HEAR, Speaker.MINU, Expression.TENSE, "저 사람들이 나까지 찾고 있다고?"),
        DIVE_BANK(Cut.WHISTLE_RUN, "맞은편 선착장에서 등불이 이쪽 둑을 훑었다. 민우는 바위 아래로 내려가 물가의 갈대 사이에 숨었다."),
        DIVE_BOAT(Cut.WHISTLE_HIDE, "민우는 배가 떠내려가지 않게 갈대 사이 말뚝에 묶고 얕은 물로 내려섰다. 나무판이 삐걱이며 발소리가 다가왔다."),
        DIVE_ALERT(Cut.WHISTLE_HIDE, "아까 부딪힌 말뚝 옆에 남아 있던 남자가 다가왔다. 민우는 먼저 배의 줄을 갈대 옆 말뚝에 감아 두고 뱃전 너머 얕은 물로 몸을 숨겼다."),
        DIVE_GUIDE(Cut.DIVE_WATER, "등불이 이쪽을 비출 때만 몸을 낮추세요. 계속 숨을 참을 수는 없습니다. 남자가 돌아서면 손을 떼고 숨을 고르세요."),
        DIVE_TEST(Cut.BEAM_ZERO, "등불을 피해 몸을 낮추세요"),
        DIVE_WIND(Cut.BEAM_ONE, Speaker.RIVER_MAN, Expression.TENSE, "……바람 때문인가."),
        DIVE_LEAVE(Cut.DIVE_SHEET, Speaker.SCRIBE, Expression.TENSE, "먼저 데려온 아이는 어떻게 할까요?"),
        DIVE_HUT(Cut.DIVE_FIRE, Speaker.DARK_MAN, Expression.TENSE, "그 아이는 나무 아래 집에 그대로 둬. 아직 쓸 일이 있으니까."),
        DIVE_SIBLING(Cut.DIVE_WATER, Speaker.MINU, Expression.TENSE, "먼저 데려온 아이라면…… 저 아이의 동생일지도 몰라."),
        DIVE_PICK(Cut.DIVE_FIRE, "남자가 명단의 모서리에 불을 붙여 등불 아래 턱에 내려놓고 돌아섰다. 종이를 챙기러 올라가면 오두막 쪽으로 배를 뺄 기회를 놓친다."),
        DIVE_FAR(Cut.WHISTLE_RUN, "강 건너까지 헤엄칠 수는 없다. 민우는 큰 나무와 오두막의 위치를 눈에 담고 마을 쪽으로 달렸다."),
        DIVE_GASP(Cut.DIVE_WATER, "숨이 턱 막혀 고개를 들자 갈대가 크게 흔들리며 물소리가 났다."),
        DIVE_SPOT(Cut.BEAM_FIVE, Speaker.RIVER_MAN, Expression.TENSE, "거기 누구야!"),
        DIVE_CHASE(Cut.DIVE_FIRE, Speaker.DARK_MAN, Expression.TENSE, "뭐 해! 당장 확인해!"),
        SHED_DOOR(Cut.SHED_OUT, "남자들이 아이를 선착장 끝 목조 건물로 데려갔다. 민우는 문 오른쪽에 난 창문의 위치를 눈에 담았다."),
        SHED_ASK(Cut.SHED_OUT, Speaker.RIVER_MAN, Expression.TENSE, "먼저 온 애랑 같이 두는 게 낫지 않겠어?"),
        SHED_REPLY(Cut.DIVE_SHEET, Speaker.SCRIBE, Expression.NEUTRAL, "그랬다가 둘이 같이 도망치면 네가 책임질 거야?"),
        SHED_SMALL(Cut.SHED_OUT, Speaker.RIVER_MAN, Expression.TENSE, "아직 어린애들이잖아."),
        SHED_ONCE(Cut.DIVE_SHEET, Speaker.SCRIBE, Expression.TENSE, "그래서 아까 하나 놓칠 뻔했잖아."),
        SHED_SPLIT(Cut.WHISTLE_HIDE, Speaker.MINU, Expression.TENSE, "둘을 따로 가둬 뒀구나."),
        SHED_WATCH(Cut.WHISTLE_RUN, "이쪽 둑에선 강을 건널 수 없었다. 민우는 남자들이 선착장을 오가는 방향과 창문이 보이는 지점을 기억해 뒀다."),
        SHED_EXTRA(Cut.WHISTLE_HIDE, "말뚝 옆에 선 남자가 길을 막고 있었다. 그가 반대편을 살피러 간 뒤에야 민우는 배를 움직일 수 있었다."),
        SHED_REACH(Cut.SHED_OUT, "민우는 배를 건물 뒤편에 대고 선착장으로 올라섰다. 창문 아래까지 몸을 낮춰 다가갔다."),
        SHED_HEAR(Cut.SHED_OUT, Speaker.MINU, Expression.TENSE, "저기…… 들려?"),
        SHED_WHO(Cut.SHED_WINDOW, Speaker.RIVER_GIRL, Expression.SAD, "……누구세요?"),
        SHED_RETURN(Cut.SHED_WINDOW, Speaker.MINU, Expression.NEUTRAL, "아까 나루에서 만났던 사람이야."),
        SHED_BROTHER(Cut.SHED_WINDOW, Speaker.RIVER_GIRL, Expression.TENSE, "오빠?"),
        SHED_HURT(Cut.SHED_WINDOW, Speaker.MINU, Expression.TENSE, "응. 다친 데는 없어?"),
        SHED_ALONE(Cut.SHED_WINDOW, Speaker.RIVER_GIRL, Expression.SAD, "저는 괜찮아요. 그런데 동생이 여기 없어요."),
        SHED_KNOW(Cut.SHED_WINDOW, Speaker.MINU, Expression.TENSE, "알아. 다른 곳에 데려다 놓은 것 같아."),
        SHED_PAUSE(Cut.SHED_WINDOW, Speaker.RIVER_GIRL, Expression.SAD, "오빠……."),
        SHED_ABANDON(Cut.SHED_WINDOW, Speaker.RIVER_GIRL, Expression.SAD, "아까 저를 두고 가신 줄 알았어요."),
        SHED_SORRY(Cut.SHED_WINDOW, Speaker.MINU, Expression.SAD, "……미안해."),
        SHED_AGAIN(Cut.SHED_WINDOW, Speaker.RIVER_GIRL, Expression.TENSE, "그래도 다시 와 주셨잖아요."),
        SHED_ASK_NAME(Cut.SHED_WINDOW, Speaker.MINU, Expression.NEUTRAL, "이번에는 꼭 같이 나가자. 참, 네 이름이 뭐야?"),
        SHED_NAME(Cut.SHED_WINDOW, Speaker.RIVER_GIRL, Expression.TENSE, "소담이요."),
        SHED_NAIL(Cut.SHED_WINDOW, Speaker.SODAM, Expression.TENSE, "오빠, 이 창문은 안에서 밀어도 안 열려요."),
        SHED_PICK(Cut.SHED_OUT, "못으로 고정된 창살을 뜯으면 소리가 난다. 소담을 먼저 구하면 남자들이 동생을 옮길 수 있다. 동생을 찾으러 가면 소담은 혼자 남는다."),
        SHED_DARK(Cut.WHISTLE_DOCK, "불 꺼진 집에서 뒷문이 열리는 소리가 났다. 남자 두 명이 서로 다른 방향으로 등불을 들고 나왔다."),
        SHED_LOST(Cut.WHISTLE_HIDE, Speaker.MINU, Expression.TENSE, "둘 중 누가 아이를 데리고 나왔지? 여기서는 안 보여."),
        SKIFF_DEEP(Cut.WHISTLE_TIE, "꺾인 갈대 사이로 진흙에 깊게 찍힌 발자국과 무언가를 끌고 간 자국이 이어졌다."),
        SKIFF_DRAG(Cut.WHISTLE_TIE, Speaker.MINU, Expression.TENSE, "배를 끌어올린 흔적인가?"),
        SKIFF_STRAW(Cut.SKIFF_SHOE, "짚으로 덮인 작은 배가 나타났다. 안에는 젖은 밧줄이, 배 옆 진흙에는 작은 신발 한 짝이 놓여 있었다."),
        SKIFF_CHILD(Cut.SKIFF_SHOE, Speaker.MINU, Expression.TENSE, "아이 신발이잖아."),
        SKIFF_ASK(Cut.SKIFF_SHOE, Speaker.UNKNOWN_VOICE, Expression.TENSE, "배는 제대로 숨겨 놨어?"),
        SKIFF_ANSWER(Cut.SKIFF_SHOE, Speaker.PARTNER, Expression.TENSE, "걱정 마. 갈대 안쪽까지 들어가지 않으면 안 보여."),
        SKIFF_PICK(Cut.SKIFF_SHOE, "남자들의 발소리가 가까워진다. 지금 배를 밀어내면 물소리가 날 수 있다. 짚 아래 숨으면 어디까지 끌려갈지 모른다."),
        SKIFF_FLOOD(Cut.REED_LOST, "무너진 둑 아래로 갈대가 한꺼번에 떠내려갔다. 민우는 젖은 댕기를 꼭 쥐고 마을 쪽 높은 길로 올라섰다."),

        // 18-C. 강 건너 작업장
        WORK_ARRIVE(Cut.WORK_PIER, "갈대밭 안쪽에 배가 닿았다. 민우가 내리려는데 다른 남자가 아이의 팔을 잡고 반대편으로 향했다."),
        WORK_STOP(Cut.WORK_PIER, Speaker.MINU, Expression.TENSE, "잠깐만요!"),
        WORK_WHY(Cut.WORK_PIER, Speaker.RIVER_MAN, Expression.TENSE, "왜?"),
        WORK_STAY(Cut.WORK_PIER, Speaker.MINU, Expression.TENSE, "이 아이는 제 옆에 있게 해 달라고 했잖아요."),
        WORK_LATER(Cut.WORK_PIER, Speaker.RIVER_MAN, Expression.TENSE, "그건 네가 일을 시작하면 생각해 보지."),
        WORK_REFUSE(Cut.WORK_PIER, Speaker.MINU, Expression.TENSE, "그럼 저도 안 할 거예요."),
        WORK_WHAT(Cut.WORK_PIER, Speaker.RIVER_MAN, Expression.TENSE, "뭐라고?"),
        WORK_TRUST(Cut.WORK_PIER, Speaker.MINU, Expression.TENSE, "제가 열쇠를 만들어도 이 아이를 보내 주실지 모르잖아요."),
        WORK_SMILE(Cut.WORK_PIER, "남자가 민우를 한참 바라보다가 피식 웃었다."),
        WORK_TAKE(Cut.WORK_PIER, Speaker.RIVER_MAN, Expression.TENSE, "……제법이네. 알았어. 같이 데려가."),
        WORK_IN(Cut.WORK_ROOM, "선착장을 지나 작은 작업장으로 들어갔다. 화로 옆 작업대에 망치와 줄, 집게가 놓여 있었다."),
        WORK_HERE(Cut.WORK_ROOM, Speaker.MINU, Expression.NEUTRAL, "여기서 만들라고요?"),
        WORK_READY(Cut.WORK_ROOM, Speaker.RIVER_MAN, Expression.TENSE, "필요한 건 다 있을 거야."),
        WORK_PILE(Cut.WORK_KEYS, "작업대 구석에 미완성 열쇠가 여러 개 쌓여 있었다. 민우가 하나를 집어 들었다."),
        WORK_BAD(Cut.WORK_KEYS, Speaker.MINU, Expression.TENSE, "누군가 이미 몇 번이나 만들어 봤네. 그런데 전부 같은 부분에서 잘못됐어."),
        WORK_BOY(Cut.WORK_TALK, Speaker.RIVER_GIRL, Expression.TENSE, "그 오빠도 저런 걸 만들었어요."),
        WORK_WHO(Cut.WORK_TALK, Speaker.MINU, Expression.NEUTRAL, "그 오빠?"),
        WORK_WITH(Cut.WORK_TALK, Speaker.RIVER_GIRL, Expression.TENSE, "저희랑 같이 있었던 오빠요."),
        WORK_WHERE(Cut.WORK_TALK, Speaker.MINU, Expression.TENSE, "그 사람은 지금 어디 있어?"),
        WORK_AWAY(Cut.WORK_TALK, Speaker.RIVER_GIRL, Expression.SAD, "어제 다른 곳으로 데려갔어요."),
        WORK_NAME(Cut.WORK_TALK, Speaker.MINU, Expression.NEUTRAL, "혹시 이름을 알아?"),
        WORK_SEOJIN(Cut.WORK_TALK, Speaker.RIVER_GIRL, Expression.TENSE, "네. 서진 오빠요."),
        WORK_ECHO(Cut.WORK_TALK, Speaker.MINU, Expression.TENSE, "서진……."),
        WORK_MEM(Cut.WORK_FILE, Speaker.MINU, Expression.TENSE, "원래 열쇠의 톱니 높이가 선명하게 떠올라. 눈금까지만 깎으면 돼."),
        WORK_GLANCE(Cut.WORK_ORIGINAL, "남자가 작업대 앞에서 원본을 잠깐 보여 주고 거둬 갔다. 민우는 손잡이부터 차례대로 톱니 세 개의 높이를 되뇌었다."),
        WORK_GUIDE(Cut.WORK_FILE, "줄을 좌우로 문질러 열쇠의 톱니 세 개를 다듬으세요. 눈금에 닿으면 손을 떼고 다음 톱니로 넘어가세요. 너무 깊이 깎으면 되돌릴 수 없습니다."),
        WORK_TEST(Cut.WORK_FILE, "톱니 세 개를 차례로 다듬으세요"),
        WORK_LIFT(Cut.WORK_COPY, "민우가 완성된 열쇠를 등불 아래에서 살펴봤다."),
        WORK_GIVE(Cut.WORK_COPY, Speaker.MINU, Expression.TENSE, "이 정도면 제대로 돌아갈 거야. 그런데…… 이걸 정말 저 사람들한테 줘도 되는 걸까?"),
        WORK_PICK(Cut.WORK_COPY, "열쇠를 건네면 남자들의 계획이 진행된다. 망가뜨리면 만복을 데려오려 할지도 모른다. 남자가 손을 내밀었다."),
        WORK_SLIP(Cut.WORK_FILE, Speaker.MINU, Expression.TENSE, "아……."),
        WORK_PROBLEM(Cut.WORK_REPORT, Speaker.RIVER_MAN, Expression.TENSE, "왜. 무슨 문제 있어?"),
        WORK_RETRY(Cut.WORK_FILE, Speaker.MINU, Expression.TENSE, "쇠가 조금 더 필요해요. 하나 더 만들어 봐야 할 것 같아요."),
        WORK_ANGRY(Cut.WORK_REPORT, Speaker.RIVER_MAN, Expression.TENSE, "너까지 이러면 곤란한데."),
        RUSE_ALONE(Cut.COPY_PROMISE, Speaker.MINU, Expression.TENSE, "이건 제가 혼자 만들기 어려워요."),
        RUSE_BEFORE(Cut.COPY_PROMISE, Speaker.RIVER_MAN, Expression.TENSE, "아까는 할 수 있다고 했잖아."),
        RUSE_FIRST(Cut.COPY_PROMISE, Speaker.MINU, Expression.TENSE, "그때는 열쇠를 보기 전이었잖아요. 이 정도 열쇠라면 만복 아저씨가 계셔야 해요."),
        RUSE_LAND(Cut.LOOP_DOCK, "배가 선착장에 닿았다. 남자는 기다리던 동료에게 다가가 목소리를 낮췄다."),
        RUSE_CONTACT(Cut.LOOP_DOCK, Speaker.RIVER_MAN, Expression.TENSE, "대장간 쪽에서는 아직 연락이 없나?"),
        RUSE_SENT(Cut.LOOP_DOCK, Speaker.PARTNER, Expression.TENSE, "조금 전에 사람을 보냈습니다."),
        RUSE_WAIT(Cut.LOOP_DOCK, Speaker.RIVER_MAN, Expression.TENSE, "그럼 기다려 보지."),
        RUSE_THINK(Cut.WORK_ROOM, Speaker.MINU, Expression.TENSE, "이미 사람을 보냈다고? 나한테 열쇠를 맡기면서도 만복 아저씨를 노리고 있었던 거야."),
        RUSE_INTERRUPTED(Cut.WORK_REPORT, "민우와 아이가 작업장 안으로 들어서자 선착장 쪽에서 한 남자가 뛰어 들어왔다."),
        RUSE_NEWS(Cut.WORK_REPORT, Speaker.RIVER_MAN, Expression.TENSE, "어떻게 됐어?"),
        RUSE_BAD(Cut.WORK_REPORT, Speaker.PARTNER, Expression.TENSE, "문제가 생겼습니다."),
        RUSE_WHAT(Cut.WORK_REPORT, Speaker.RIVER_MAN, Expression.TENSE, "무슨 문제?"),
        RUSE_GUARD(Cut.WORK_REPORT, Speaker.PARTNER, Expression.TENSE, "대장간에 경비대가 나타났습니다."),
        RUSE_LATE(Cut.LOOP_DOCK, "남자는 민우의 대답을 기다리지 않고 배에서 내렸다. 뒤따라 내린 민우에게 짐꾼의 동료가 작업장 쪽을 가리켰다."),
        LOOP_NEAR(Cut.LOOP_BOAT_BOUND, "민우가 소담의 손목에 묶인 매듭을 손끝으로 더듬었다. 배가 흔들릴 때마다 남자의 등불도 함께 움직였다."),
        LOOP_SOON(Cut.LOOP_BOAT_BOUND, Speaker.MINU, Expression.TENSE, "조금만 참아. 거의 다 풀렸어."),
        LOOP_WARN(Cut.LOOP_BOAT_BOUND, Speaker.SODAM, Expression.TENSE, "오빠……. 저 아저씨가 보고 있어요."),
        LOOP_GUIDE(Cut.KNOT_GUARD, "남자가 등을 보이면 느슨한 줄 끝을 고리 밖으로 당기세요. 돌아보면 손을 떼세요. 팽팽한 줄을 당기면 매듭이 조여집니다."),
        LOOP_TEST(Cut.KNOT_PLANK, "들키지 않게 매듭을 푸세요"),
        LOOP_DONE(Cut.LOOP_BOAT, Speaker.SODAM, Expression.TENSE, "풀렸어요!"),
        LOOP_QUIET(Cut.LOOP_BOAT, Speaker.MINU, Expression.TENSE, "쉿. 배가 멈추면 내 뒤에 붙어 있어. 알겠지?"),
        LOOP_NOD(Cut.LOOP_BOAT, "소담이 조용히 고개를 끄덕였다. 등불이 배 안을 환하게 비췄다."),
        LOOP_LAND(Cut.LOOP_DOCK, Speaker.RIVER_MAN, Expression.TENSE, "도착했다. 내려."),
        LOOP_GRAB(Cut.KNOT_GUARD, Speaker.RIVER_MAN, Expression.TENSE, "내가 얌전히 있으라고 했지?"),
        LOOP_SPLIT(Cut.LOOP_DOCK, "남자가 민우의 풀린 손목을 붙잡아 다시 묶었다. 두 사람은 배에서 내린 뒤 서로 다른 길로 끌려갔다."),
        LOOP_STILL(Cut.KNOT_HIDE, "민우는 손목에 줄을 얹어 둔 채 눈을 가늘게 떴다. 배가 닿은 곳에서 작업장 뒤로 이어지는 샛길이 보였다."),
        LOOP_WAIT(Cut.LOOP_DOCK, Speaker.MINU, Expression.TENSE, "묶인 척 조금만 더 버티자. 저 샛길에 들어서면 소담이랑 둘만 남을 때가 있을 거야."),
        LOOP_BLOCK(Cut.KNOT_GUARD, "두 사람 사이에 앉은 남자가 소담을 먼저 일으켰다. 민우는 소매에 감춰 둔 밧줄을 놓지 못했다."),
        LOOP_TIP(Cut.KNOT_TALK, Speaker.SODAM, Expression.TENSE, "왼쪽 손목 밑에 짧은 줄이 있어요. 손가락을 조금만 더 구부려 보세요."),
        LOOP_LOCATION(Cut.KNOT_PLANK, Speaker.MINU, Expression.TENSE, "닿았다. 배가 멈추면 이쪽부터 당겨 봐야겠어."),
        LOOP_DEAL(Cut.KNOT_GUARD, Speaker.RIVER_MAN, Expression.TENSE, "손은 풀어 주지. 대신 저 아이는 여기 두고 간다."),
        LOOP_TAKEN(Cut.LOOP_DOCK, "선착장에 오른 민우가 뒤돌아봤다. 남자가 등불을 가리자 소담이 탄 배가 어둠 속으로 사라졌다."),
        LOOP_LOST(Cut.LOOP_DOCK, "민우를 먼저 내리게 한 남자가 등 뒤에서 팔을 붙들었다. 다시 돌아봤을 때 소담은 배에도 선착장에도 보이지 않았다."),

        // 18-D. 두 사람의 그림자
        LANE_HIDE(Cut.LANE_WALL, "윗길의 좁은 돌담 사이로 들어선 둘은 담벼락에 등을 기대고 숨을 골랐다."),
        LANE_MINU(Cut.LANE_WALL, Speaker.MINU, Expression.SURPRISED, "잠깐만. 그 오빠가 내 이름을 물어봤다고?"),
        LANE_YES(Cut.LANE_WALL, Speaker.SODAM, Expression.TENSE, "네."),
        LANE_WHY(Cut.LANE_WALL, Speaker.MINU, Expression.TENSE, "왜?"),
        LANE_NAME(Cut.LANE_WALL, Speaker.SODAM, Expression.TENSE, "잘 모르겠어요. 그런데 그 오빠도 이름을 바꿔서 말해야 한다고 했어요."),
        LANE_ALIAS(Cut.LANE_WALL, Speaker.MINU, Expression.TENSE, "그 이름이…… 민우였어?"),
        LANE_SAME(Cut.LANE_WALL, Speaker.SODAM, Expression.TENSE, "네. 오빠랑 똑같은 이름이요."),
        LANE_NAMES(Cut.LANE_WALL, Speaker.MINU, Expression.TENSE, "소담이는 재이 씨의 이름을 쓰라고 했고, 다른 견습생한테는 내 이름을 쓰라고 했다고?"),
        LANE_REAL(Cut.LANE_WALL, Speaker.MINU, Expression.NEUTRAL, "그 오빠의 진짜 이름은 알아?"),
        LANE_SEOJIN(Cut.LANE_WALL, Speaker.SODAM, Expression.TENSE, "서진이요."),
        LANE_REPEAT(Cut.LANE_WALL, Speaker.MINU, Expression.TENSE, "서진……."),
        LANE_FAST(Cut.LANE_WALL, "발소리가 멀어졌다. 이제야 민우가 숨을 돌리려는데 소담이 소매를 잡아당겼다."),
        LANE_LIGHT(Cut.LANE_WALL, "등불이 돌담을 훑었다. 민우가 소담을 끌어당겨 손수레 뒤에 엎드렸다. 바퀴 너머로 짚신 두 켤레가 지나갔다."),
        LANE_LOOK(Cut.LANE_WALL, Speaker.SODAM, Expression.TENSE, "오빠, 저기요."),
        LANE_WALK(Cut.LANE_PAIR, "새 밀짚모자를 쓴 짐꾼 옆에 경비대 복장을 한 남자가 있었다. 둘은 주변을 살핀 뒤 나란히 대장간 쪽으로 향했다."),
        LANE_GUARD(Cut.LANE_PAIR, Speaker.MINU, Expression.SURPRISED, "경비대……?"),
        LANE_SEEN(Cut.LANE_WALL, Speaker.SODAM, Expression.TENSE, "저 아저씨도 봤어요."),
        LANE_WHERE(Cut.LANE_WALL, Speaker.MINU, Expression.TENSE, "어디서?"),
        LANE_DAY(Cut.LANE_WALL, Speaker.SODAM, Expression.TENSE, "서진 오빠를 데려가던 날이요."),
        LANE_OTHER(Cut.LANE_WALL, Speaker.SODAM, Expression.TENSE, "어제요. 저랑 같이 갇혀 있던 오빠가 대장간에서 일할 거라고 했는데, 저 아저씨가 데려갔어요."),
        LANE_SURE(Cut.LANE_WALL, Speaker.MINU, Expression.TENSE, "……확실해?"),
        LANE_NOD(Cut.LANE_WALL, "소담이 고개를 끄덕였다."),
        LANE_THINK(Cut.LANE_PAIR, Speaker.MINU, Expression.TENSE, "경비대가 저 사람들과 한패라고? 그럼 대장님은 이 사실을 알고 계실까?"),
        LANE_PICK(Cut.LANE_PAIR, "모퉁이를 돌면 둘을 놓친다. 소담과 뒤따라가면 다시 붙잡힐 수 있다. 형서를 찾으러 가도 어느 대원을 믿어야 할지 모른다."),

        // 장면 18의 선택 결과
        SCRAP_RUN(Cut.PAPER_NEWS, "철용이 소담의 어깨를 감쌌다. 민우는 대장간으로 이어진 지름길을 향해 달렸다."),
        SCRAP_RESCUE(Cut.THREAD_BRIDGE, "이웃이 소담을 맡겠다고 나섰다. 철용은 민우를 데리고 큰 나무 쪽으로 건널 수 있는 상류의 돌다리로 향했다."),
        SCRAP_LATE(Cut.LIST_FIRE, "창고 안쪽에서 살려 달라는 외침이 들렸다. 철용은 민우의 대답을 듣지 못한 채 연기 속으로 뛰어들었다."),
        BEACON_TREEWAY(Cut.LAMP_SHADOW, "뱃사공이 오두막 아래로 배를 붙였다. 안에서 작은 손이 창호지를 톡톡 두드렸다."),
        BEACON_REEDS(Cut.WHISTLE_DOCK, "뱃사공이 노를 짧게 끊어 저었다. 갈대 줄기가 갈라지며 등불이 걸린 선착장이 드러났다."),
        BEACON_LATE(Cut.LOG_REEDS, "배가 물살에 떠밀려 갈대밭 바깥에 걸렸다. 선착장으로 향하던 불빛이 멈췄다."),
        DIVE_TREE(Cut.LAMP_HUT, "민우는 갈대 옆 말뚝에 묶어 둔 줄을 풀고 배를 저어 큰 나무 아래로 향했다. 등 뒤로 종이 타는 냄새가 번졌다."),
        DIVE_TAKE(Cut.DIVE_TAKEN, "민우는 선착장으로 올라 접힌 명단을 낚아채 불을 껐다. 묶어 둔 배로 돌아가려 했지만 남자 하나가 그쪽으로 달려왔다."),
        DIVE_LATE(Cut.DIVE_BURNED, "명단 모서리의 불길이 번지기 시작했다. 검은 옷의 남자가 손짓하자 두 사람이 물가로 자리를 옮겼다."),
        SHED_RESCUE(Cut.SHED_WINDOW, Speaker.MINU, Expression.TENSE, "소담아. 창문에서 조금만 떨어져 있어. 소리가 나면 내가 손을 내밀게."),
        SHED_WAIT(Cut.SHED_WINDOW, Speaker.MINU, Expression.TENSE, "소담아, 동생이 있는 곳부터 알아보고 올게. 내가 다시 올 때까지 창문 밑에 숨어 있어."),
        SHED_LATE(Cut.SHED_OUT, "문 앞에서 열쇠 부딪히는 소리가 났다. 민우가 몸을 낮추자 창문 너머로 남자의 그림자가 길게 드리웠다."),
        SKIFF_ROW(Cut.WHISTLE_OAR, "민우는 짚을 걷고 배를 힘껏 밀었다. 물소리를 들은 남자들이 뒤늦게 강가로 달려왔다."),
        SKIFF_HIDE(Cut.SKIFF_SHOE, "짚 아래 몸을 숨기자 머리맡에 묵직한 짐이 실렸다. 누군가 배를 물 쪽으로 밀기 시작했다."),
        SKIFF_LATE(Cut.SKIFF_SHOE, "갈대가 양쪽으로 갈라졌다. 등불 두 개가 민우와 배를 번갈아 비췄다."),
        WORK_HAND(Cut.WORK_COPY, "민우는 열쇠를 건넸다. 남자는 흡족한 얼굴로 문밖을 향해 손짓했다. 아이 옆을 지키던 남자가 한 걸음 물러났다."),
        WORK_RUIN(Cut.WORK_FILE, "민우는 줄을 한 번 더 밀었다. 가장 얇은 이가 쇳가루와 함께 바닥에 떨어졌다."),
        WORK_LATE(Cut.WORK_COPY, "남자가 민우의 손에서 열쇠를 빼앗아 문밖으로 던졌다. 기다리던 사람이 열쇠를 받아 달려갔다."),
        LANE_FOLLOW(Cut.LANE_PAIR, "민우가 소담과 함께 담을 따라 움직였다. 대장간 뒷문 앞에서 경비대원이 주위를 살폈다."),
        LANE_REPORT(Cut.LANE_WALL, Speaker.MINU, Expression.TENSE, "소담아. 대장님을 찾을 때까지 다른 사람한테는 아무 말도 하지 마. 내 손 꼭 잡아."),
        LANE_LATE(Cut.LANE_PAIR, "경비대원이 갑자기 걸음을 멈췄다. 등불이 두 사람의 발끝을 비췄다.");

        final Cut cut;
        final Speaker speaker;
        final Expression expression;
        final String dialogue;

        Landing(Cut cut, String dialogue) {
            this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue);
        }

        Landing(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut = cut;
            this.speaker = speaker;
            this.expression = expression;
            this.dialogue = dialogue;
        }
    }

    private enum ChapterThreeA {
        ROAD_HALT(Cut.ROAD_ALCOVE, "만복의 외침을 듣자 수레를 끌던 남자가 걸음을 멈췄다. 민우는 얼른 돌기둥 뒤로 숨었다."),
        ROAD_HIDE(Cut.ROAD_ALCOVE, "남자가 어둠 속을 한동안 살피다가 수레를 돌려세우지 않고 앞쪽으로 고개를 돌렸다."),
        ROAD_WORRY(Cut.ROAD_ALCOVE, Speaker.MINU, Expression.TENSE, "아저씨는 나를 걱정해서 소리치신 거야. 저 사람한테 들키면 구해 드리기는커녕 나도 잡히겠지."),
        ROAD_CAPTAIN(Cut.ROAD_ALCOVE, Speaker.MINU, Expression.TENSE, "대장님은 서진이와 뒤에 계셨는데……. 여기까지 오시기를 기다리면 수레를 놓치겠어."),
        ROAD_OPEN_GATE(Cut.ROAD_GATE, "통로 끝의 나무 문이 열렸다. 문을 지키던 남자가 손짓했고 수레가 안으로 들어갔다."),
        ROAD_ORDER(Cut.ROAD_GATE, Speaker.ROAD_ESCORT, Expression.NEUTRAL, "안쪽에서 이 사람을 기다리고 있어."),
        ROAD_LOCK(Cut.ROAD_GATE, Speaker.ROAD_KEEPER, Expression.NEUTRAL, "가 봐. 이 문은 바로 잠글 테니까."),
        ROAD_MOVING(Cut.ROAD_FORK, "수레의 등불이 멀어졌다. 문지기는 잠시 문 옆 벽 뒤로 돌아 자물쇠를 가지러 갔다."),
        ROAD_BRANCH(Cut.ROAD_FORK, "민우는 문 가까이 다가갔다. 문 왼쪽에는 수레가 들어간 통로와 다른 좁은 샛길이 있었다."),
        ROAD_KEY_CHECK(Cut.ROAD_FORK, Speaker.MINU, Expression.TENSE, "품에 있는 건 만들다 만 무기 창고 열쇠야. 저 문까지 열 수 있을지는 알 수 없어."),
        ROAD_PICK(Cut.ROAD_FORK, "수레를 따라가려면 지금 문을 지나야 한다. 샛길로 가면 당장 들킬 위험은 줄지만 만복의 행방을 놓칠 수 있다."),
        ROAD_FOLLOW(Cut.ROAD_FOLLOW, "문지기가 돌아오기 전에 민우는 재빨리 문 안으로 들어갔다. 가까운 돌기둥 뒤에 몸을 숨겼다."),
        ROAD_CLOSED(Cut.ROAD_FOLLOW, "등 뒤에서 문이 닫히는 소리와 쇠걸쇠 소리가 났다. 이제 그대로 돌아가기는 어려울 것 같았다."),
        ROAD_TURN_RIGHT(Cut.ROAD_FOLLOW, "수레 뒤쪽의 작은 등불이 오른쪽으로 굽은 통로를 향하고 있었다."),
        ROAD_FOLLOW_END(Cut.ROAD_FOLLOW, Speaker.MINU, Expression.TENSE, "저쪽이야. 아저씨를 놓치지 않으려면 저 길로 가야 해."),
        ROAD_SIDE(Cut.ROAD_SIDE, "민우는 왼쪽 샛길 입구로 물러났다. 곧 두꺼운 나무 문이 닫혔다."),
        ROAD_SIDE_LOCK(Cut.ROAD_SIDE, "문지기가 쇠걸쇠를 채우고 멀어지는 발소리가 들렸다. 민우는 닫힌 문 앞에 다시 나왔다."),
        ROAD_SIDE_PASS(Cut.ROAD_PASSAGE, "샛길로 조금 걸어 들어가자 옆 통로의 불빛이 가느다랗게 새어 나오는 벽 구멍이 보였다."),
        ROAD_VENT(Cut.ROAD_PASSAGE, "바퀴 소리와 함께 벽 너머에서 남자의 목소리가 희미하게 들려왔다."),
        ROAD_HEARD(Cut.ROAD_PASSAGE, Speaker.UNKNOWN_VOICE, Expression.NEUTRAL, "아래층으로 데려가. 다른 방은 아직 준비가 안 됐어."),
        ROAD_LISTEN_END(Cut.ROAD_PASSAGE, Speaker.MINU, Expression.TENSE, "아래층? 아저씨를 말하는 걸까? 여기서 내려가는 길을 찾아봐야겠어."),
        ROAD_MISSED(Cut.ROAD_SIDE, "민우가 망설이는 동안 문이 닫혀 버렸다. 수레를 끄는 소리도 멀어졌다."),
        ROAD_MISSED_HIDE(Cut.ROAD_SIDE, "문지기의 발소리가 가까워지자 민우는 왼쪽 샛길 안으로 물러나 숨을 죽였다. 발소리가 멀어진 뒤 샛길 안쪽으로 조금 더 들어갔다."),
        ROAD_MISSED_END(Cut.ROAD_PASSAGE, Speaker.MINU, Expression.TENSE, "놓쳐 버렸어. 이쪽으로 가면 어딘가 이어지는 길이 있을까?");

        final Cut cut;
        final Speaker speaker;
        final Expression expression;
        final String dialogue;
        ChapterThreeA(Cut cut, String dialogue) {
            this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue);
        }
        ChapterThreeA(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut = cut;
            this.speaker = speaker;
            this.expression = expression;
            this.dialogue = dialogue;
        }
    }

    /** Scene 27. Route-specific entrance knowledge, then a new independent choice. */
    private enum ChapterThreeHold {
        HOLD_RAMP(Cut.HOLD_RAMP, "민우가 수레를 따라 오른쪽 모퉁이를 돌았다. 통로가 완만하게 아래로 기울어져 있었다. 앞서가던 수레의 등불은 굽은 길 너머로 사라졌다."),
        HOLD_RAMP_DOWN(Cut.HOLD_RAMP, "민우는 등불이 사라진 쪽으로 경사로를 내려갔다. 아래쪽에서 다시 넓은 통로가 나타났다."),
        HOLD_LISTEN(Cut.ROAD_PASSAGE, "벽 너머에서 아래층으로 데려가라는 말을 들었다. 만복 아저씨를 말하는지는 알 수 없지만 다른 길로 내려갈 수 있는지 살펴보기로 했다."),
        HOLD_LISTEN_STEPS(Cut.HOLD_STAIRS, "샛길을 조금 더 걸어가자 아래로 이어지는 좁은 돌계단이 나타났다."),
        HOLD_MISSED(Cut.ROAD_PASSAGE, "수레를 놓친 민우는 혹시 샛길이 다른 통로로 이어지는지 확인하려고 조심스레 걸음을 옮겼다."),
        HOLD_MISSED_STEPS(Cut.HOLD_STAIRS, "샛길 끝에서 희미한 불빛이 올라왔다. 가까이 다가가니 아래로 이어지는 돌계단이 보였다."),
        HOLD_STAIRS_DOWN(Cut.HOLD_STAIRS, "민우가 계단을 내려가자 나무 들보를 얹은 문 없는 입구가 보였다. 그 너머로 넓은 통로가 이어졌다."),
        HOLD_HALL(Cut.HOLD_HALL, "민우는 아래쪽의 넓은 지하 통로를 살폈다. 돌바닥은 군데군데 닳아 있었고 통로는 오른쪽으로 굽어 있었다."),
        HOLD_TRACK(Cut.HOLD_HALL, "왼쪽 벽에는 작은 창이 달린 나무문이 있었다. 그 안에서 낮은 목소리가 들려왔다."),
        HOLD_CALL(Cut.HOLD_HALL, Speaker.UNKNOWN_VOICE, Expression.TENSE, "거기…… 밖에 누구 있나요?"),
        HOLD_STOP(Cut.HOLD_CELL, "민우는 소리를 죽이고 문 가까이 다가갔다. 작은 창 안쪽은 어두워 얼굴을 제대로 볼 수 없었다."),
        HOLD_PLEA(Cut.HOLD_CELL, Speaker.UNKNOWN_VOICE, Expression.TENSE, "문 좀 열어 줘요. 제발요."),
        HOLD_WHO(Cut.HOLD_CELL, Speaker.MINU, Expression.TENSE, "만복 아저씨 목소리가 아니야. 다른 사람도 갇혀 있는 건가?"),
        HOLD_BAR(Cut.HOLD_CELL, "문 바깥에 긴 나무 막대가 걸쳐 있었다. 양쪽의 쇠 고정쇠에서 옆으로 빼면 문을 열 수 있을 것 같았다."),
        HOLD_STEPS(Cut.HOLD_CELL, "저쪽 굽은 통로에서 발소리가 가까워졌다. 문을 열기 전에 숨어야 할지도 몰랐다."),
        HOLD_PICK(Cut.HOLD_CELL, "지금 막대를 빼면 안에 있는 사람을 구할 수 있지만 곧 누군가 들이닥칠 수 있다. 숨으면 그 사람이 어떻게 되는지 살필 수 있는 대신 지금 구해 줄 기회를 놓친다."),
        HOLD_RELEASE(Cut.HOLD_RELEASE, "민우가 막대를 옆으로 밀어 빼내고 벽 쪽에 내려놓았다. 문 안에서 누군가 문을 밀고 밖으로 나왔다."),
        HOLD_QUIET(Cut.HOLD_RELEASE, Speaker.MINU, Expression.TENSE, "쉿. 누가 오는 것 같아요. 이쪽으로 오세요."),
        HOLD_HIDE_PAIR(Cut.HOLD_ESCAPE, "민우와 남자는 방 앞 돌기둥 뒤의 움푹 팬 자리에 몸을 숨겼다."),
        HOLD_ALARM(Cut.HOLD_ESCAPE, Speaker.UNKNOWN_VOICE, Expression.ANGRY, "뭐야? 누가 문을 열어 놨어!"),
        HOLD_RELEASE_END(Cut.HOLD_ESCAPE, "민우는 남자와 함께 숨을 죽였다. 수레를 계속 뒤쫓지는 못했지만 갇혀 있던 사람 한 명을 꺼내는 데는 성공했다."),
        HOLD_WATCH(Cut.HOLD_GUARD, "민우는 돌기둥 뒤로 물러났다. 낯선 남자 하나가 굽은 통로에서 나타나 문 앞에 멈췄다."),
        HOLD_ORDER(Cut.HOLD_GUARD, Speaker.HOLD_KEEPER, Expression.NEUTRAL, "나와. 저쪽 끝 방으로 가야 해."),
        HOLD_TRANSFER(Cut.HOLD_ESCORT, "남자가 막대를 빼내 벽 쪽에 내려놓았다. 방에서 나온 사람을 앞세우고 오른쪽 통로 쪽으로 걸어갔다."),
        HOLD_WATCH_END(Cut.HOLD_ESCORT, "민우는 두 사람이 오른쪽 통로 쪽으로 향하는 것을 확인했다. 그 사람은 여전히 남자의 감시를 받고 있었다."),
        HOLD_LATE(Cut.HOLD_SUSPECT, "민우가 망설이는 사이 낯선 남자가 굽은 통로에서 나타났다. 민우는 뒤늦게 돌기둥 뒤로 물러났다."),
        HOLD_SUSPECT(Cut.HOLD_SUSPECT, Speaker.HOLD_KEEPER, Expression.TENSE, "거기 누구 있나?"),
        HOLD_TIMEOUT_END(Cut.HOLD_SUSPECT, Speaker.MINU, Expression.TENSE, "아까 그 사람은 어떻게 됐을까? 지금은 나부터 들키지 않게 숨어 있어야 해.");

        final Cut cut;
        final Speaker speaker;
        final Expression expression;
        final String dialogue;
        ChapterThreeHold(Cut cut, String dialogue) {
            this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue);
        }
        ChapterThreeHold(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut = cut;
            this.speaker = speaker;
            this.expression = expression;
            this.dialogue = dialogue;
        }
    }

    Beat beat;
    Repair repair;
    PostChoice postChoice;
    DikeChoice dikeChoice;
    StorehouseChoice storehouseChoice;
    RescueChoice rescueChoice = RescueChoice.UNRECORDED;
    OfficeChoice officeChoice = OfficeChoice.UNRECORDED;
    Duty duty = Duty.UNRECORDED;
    GateChoice gateChoice = GateChoice.UNRECORDED;
    BoatChoice boatChoice = BoatChoice.UNRECORDED;
    JunctionChoice junctionChoice = JunctionChoice.UNRECORDED;
    PaperChoice paperChoice = PaperChoice.UNRECORDED;
    LedgerChoice ledgerChoice = LedgerChoice.UNRECORDED;
    AlarmChoice alarmChoice = AlarmChoice.UNRECORDED;
    RiverChoice riverChoice = RiverChoice.UNRECORDED;
    LandingOutcome landingOutcome = LandingOutcome.PENDING;
    LandingChoice landingChoice = LandingChoice.NONE;
    WhistleOutcome whistleOutcome = WhistleOutcome.PENDING;
    WhistleChoice whistleChoice = WhistleChoice.NONE;
    BankChoice bankChoice = BankChoice.UNRECORDED;
    BankOutcome bankOutcome = BankOutcome.PENDING;
    CellarChoice cellarChoice = CellarChoice.UNRECORDED;
    LiftOutcome liftOutcome = LiftOutcome.PENDING;
    ExitChoice exitChoice = ExitChoice.UNRECORDED;
    RoadChoice roadChoice = RoadChoice.UNRECORDED;
    /** Scene 28: three entrance outcomes retain different people and clues. */
    private enum ChapterThreeCargo {
        CARGO_RELEASE_MOVE(Cut.HOLD_ESCAPE, "문 쪽에서 누군가를 부르는 소리와 함께 발소리가 방금 지나온 방향으로 멀어졌다. 두 사람은 그제야 기둥 뒤에서 나와 오른쪽 통로로 향했다."),
        CARGO_REFUGE(Cut.CARGO_REFUGE, "굽은 길을 지나자 짐을 쌓아 둔 공간이 나타났다. 낮은 목소리로 이야기할 수 있도록 민우는 입구 곁의 상자 뒤로 남자를 이끌었다."),
        CARGO_NAME(Cut.CARGO_REFUGE, Speaker.FREED_CAPTIVE, Expression.TENSE, "고맙습니다. 저는 도식이라고 해요. 어제 장터에서 짐을 나르다가 끌려왔어요."),
        CARGO_INTRO(Cut.CARGO_REFUGE, Speaker.MINU, Expression.NEUTRAL, "저는 민우예요. 이곳에 갇힌 대장장이를 찾고 있어요. 혹시 큰 수레에 타고 있던 분을 보셨어요?"),
        CARGO_BLIND(Cut.CARGO_REFUGE, Speaker.DOSIK, Expression.SAD, "제 눈을 가려서 데려왔어요. 다른 사람 목소리는 들었지만 누구였는지는 모르겠어요."),
        CARGO_HELP(Cut.CARGO_REFUGE, Speaker.DOSIK, Expression.TENSE, "아까 그 남자가 다시 오면 어쩌죠? 밖으로 나가는 길을 아세요?"),
        CARGO_WAIT_PLAN(Cut.CARGO_REFUGE, Speaker.MINU, Expression.TENSE, "방금 뒤쪽에서 사람들이 움직였어요. 지금 돌아가는 건 위험해요. 잠시 여기 숨어 계세요. 제가 길을 알아볼게요."),
        CARGO_WAIT(Cut.CARGO_REFUGE, Speaker.DOSIK, Expression.TENSE, "알겠어요. 여기서 기다릴게요. 들키지 않게 조심하세요."),
        CARGO_RELEASE_READY(Cut.CARGO_ROOM, "도식은 상자 뒤의 어두운 자리에서 기다리기로 했다. 민우만 입구 돌기둥 가장자리로 몸을 옮겼다."),
        CARGO_WATCH_MOVE(Cut.HOLD_ESCORT, "두 사람이 오른쪽 통로를 지나자 민우는 거리를 두고 조용히 뒤따랐다."),
        CARGO_WATCH_ROOM(Cut.CARGO_WATCH, "남자는 굽은 길 너머 왼편에 있는 다른 나무문으로 갇혀 있던 사람을 데리고 들어갔다."),
        CARGO_WATCH_THINK(Cut.CARGO_WATCH, Speaker.MINU, Expression.TENSE, "저 방으로 옮겨졌구나. 하지만 만복 아저씨가 저 안에 계시는지는 아직 알 수 없어."),
        CARGO_WATCH_READY(Cut.CARGO_ROOM, "두 사람이 문 안으로 사라진 뒤 민우는 통로를 더 걸었다. 곧 짐을 쌓아 둔 공간의 돌기둥 뒤에 숨었다."),
        CARGO_LATE_CALL(Cut.HOLD_SUSPECT, Speaker.UNKNOWN_VOICE, Expression.NEUTRAL, "이리 잠깐 와 봐!"),
        CARGO_LATE_CLEAR(Cut.HOLD_HALL, "지나온 쪽에서 들린 부름에 남자가 발길을 돌렸다. 문은 여전히 막대에 걸려 닫혀 있었다."),
        CARGO_LATE_THINK(Cut.HOLD_HALL, Speaker.MINU, Expression.TENSE, "지금 문을 열면 또 누군가 돌아올 수 있어. 다른 길을 먼저 살펴봐야겠어."),
        CARGO_LATE_READY(Cut.CARGO_ROOM, "민우는 발소리가 멀어진 뒤 오른쪽 통로를 지나갔다. 굽은 길 끝의 짐 보관 공간에서 돌기둥 뒤에 몸을 붙였다."),
        CARGO_ARRIVE(Cut.CARGO_ROOM, "왼쪽 벽에는 짐 상자가 쌓여 있었고 오른쪽에는 큰 나무 상자 하나가 놓여 있었다. 상자 곁의 남자가 작은 보따리를 들어 올렸다."),
        CARGO_LID(Cut.CARGO_ROOM, "큰 상자의 뚜껑은 닫혀 있었지만 자물쇠는 보이지 않았다. 남자가 보따리를 쥐고 있어 곧 떠날 것 같았다."),
        CARGO_DEPART(Cut.CARGO_DEPART, "남자는 민우가 있는 줄도 모르고 안쪽 통로 입구 너머로 걸어갔다."),
        CARGO_PICK(Cut.CARGO_DEPART, "지금 뒤따르면 보따리가 어디로 가는지 알 수 있다. 상자를 열려면 남자의 발소리가 멀어질 때까지 기다려야 하므로 뒤쫓을 기회를 놓친다."),
        CARGO_TAIL(Cut.CARGO_FOLLOW, "민우는 남자의 뒤를 따라 안쪽 통로 입구를 지났다. 다음 통로 오른쪽의 열린 문 앞에서 남자가 멈췄다."),
        CARGO_DEST(Cut.CARGO_FOLLOW, Speaker.CARGO_CONTACT, Expression.NEUTRAL, "그 보따리는 동문 쪽으로 먼저 올려 보내. 대장장이는 작업실에 남겨 두고."),
        CARGO_ASK(Cut.CARGO_FOLLOW, Speaker.CARGO_PORTER, Expression.NEUTRAL, "아직 작업이 안 끝났습니까?"),
        CARGO_ORDER(Cut.CARGO_FOLLOW, Speaker.CARGO_CONTACT, Expression.NEUTRAL, "그래. 다 끝날 때까지 옮기지 마."),
        CARGO_FOLLOW_END(Cut.CARGO_FOLLOW, Speaker.MINU, Expression.TENSE, "대장장이라면 만복 아저씨일 수도 있겠어. 하지만 작업실이 어디인지, 정말 아저씨를 말하는 건지는 더 확인해야 해."),
        CARGO_APPROACH(Cut.CARGO_EMPTY, "보따리를 든 남자의 발소리가 완전히 사라졌다. 민우는 오른쪽 상자 앞으로 갈 기회를 살폈다."),
        CARGO_OPEN(Cut.CARGO_OPEN, "민우가 오른쪽 상자로 다가가 뚜껑을 조심스레 들어 올렸다. 접힌 자주색 옷과 모자가 가지런히 들어 있었다. 옷에는 익숙한 꽃무늬가 수놓여 있었다."),
        CARGO_UNIFORM(Cut.CARGO_OPEN, Speaker.MINU, Expression.SURPRISED, "경비대에서 입는 옷과 같은 무늬야. 여기서 왜 이런 옷을 챙기고 있지?"),
        CARGO_KEEP(Cut.CARGO_OPEN, "민우는 상자 안의 물건을 꺼내지 않았다. 들키지 않도록 뚜껑을 도로 닫기로 했다."),
        CARGO_INSPECT_END(Cut.CARGO_EMPTY, "뚜껑을 다시 닫은 민우는 처음 숨었던 돌기둥 뒤로 돌아왔다. 보따리는 어디로 향했는지 알 수 없었지만 상자 속 경비대 옷은 확인했다."),
        CARGO_DELAY(Cut.CARGO_EMPTY, "민우가 망설이는 동안 보따리를 든 남자는 굽은 길 너머로 사라졌다."),
        CARGO_OTHER(Cut.CARGO_LATE, "멀어지던 소리와 달리 새 발소리가 가까워졌다. 안쪽 통로 입구를 지나 다른 남자가 들어와 큰 상자 쪽으로 다가갔다."),
        CARGO_TIMEOUT_END(Cut.CARGO_LATE, Speaker.MINU, Expression.TENSE, "이젠 상자를 열 수도, 보따리를 뒤쫓을 수도 없겠어. 들키지 않게 기회를 기다려야 해.");

        final Cut cut;
        final Speaker speaker;
        final Expression expression;
        final String dialogue;
        ChapterThreeCargo(Cut cut, String dialogue) {
            this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue);
        }
        ChapterThreeCargo(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut = cut;
            this.speaker = speaker;
            this.expression = expression;
            this.dialogue = dialogue;
        }
    }

    /** Scene 29: an earned reunion and two distinct outcomes, or a missed chance. */
    private enum ChapterThreeAnvil {
        ANVIL_FROM_FOLLOW(Cut.CARGO_FOLLOW, "문 안쪽에서 다른 발소리가 들렸다. 민우는 더 다가가다간 남자들에게 들킬 것 같아 왔던 길로 돌아섰다."),
        ANVIL_FROM_INSPECT(Cut.CARGO_EMPTY, "민우는 닫아 둔 상자와 보따리가 사라진 안쪽 통로 입구를 번갈아 바라봤다. 다른 곳을 살피려면 저 길로 가야 할 것 같았다."),
        ANVIL_FROM_TIMEOUT(Cut.CARGO_LATE, "민우는 새로 나타난 남자가 상자 곁을 살피고 안쪽 통로 입구 너머로 돌아갈 때까지 숨을 죽였다."),
        ANVIL_BAY(Cut.CARGO_EMPTY, "짐 보관 공간이 다시 조용해졌다. 민우는 입구 돌기둥 뒤에서 주변을 살폈다."),
        ANVIL_REJOIN(Cut.CARGO_REFUGE, "민우는 약속한 대로 왼쪽 상자 뒤의 어두운 자리로 돌아왔다. 도식은 여전히 그곳에 숨어 있었다."),
        ANVIL_ASK(Cut.CARGO_REFUGE, Speaker.DOSIK, Expression.TENSE, "어떻게 됐어요? 밖으로 나갈 길을 찾았나요?"),
        ANVIL_TELL_FOLLOW(Cut.CARGO_REFUGE, Speaker.MINU, Expression.TENSE, "동문 쪽으로 짐을 보내고 대장장이는 작업실에 남겨 둔다는 말을 들었어요. 밖으로 나가는 길은 아직 모르겠어요."),
        ANVIL_TELL_INSPECT(Cut.CARGO_REFUGE, Speaker.MINU, Expression.TENSE, "저 상자에 경비대 옷이 들어 있었어요. 그런데 여기서 어디로 나가야 할지는 모르겠어요."),
        ANVIL_TELL_LATE(Cut.CARGO_REFUGE, Speaker.MINU, Expression.TENSE, "다른 남자가 돌아와서 아무것도 확인하지 못했어요. 밖으로 나가는 길도 아직 몰라요."),
        ANVIL_TOGETHER(Cut.CARGO_REFUGE, Speaker.MINU, Expression.TENSE, "계속 여기 혼자 계시면 위험할 것 같아요. 이제 저와 함께 움직여요. 발소리 나지 않게 조심하세요."),
        ANVIL_AGREE(Cut.CARGO_REFUGE, Speaker.DOSIK, Expression.NEUTRAL, "알겠어요. 바로 뒤에서 따라갈게요."),
        ANVIL_HAMMER(Cut.CARGO_EMPTY, "안쪽 통로 입구 너머에서 쇠를 두드리는 듯한 소리가 일정한 간격으로 들려왔다."),
        ANVIL_HINT_FOLLOW(Cut.CARGO_EMPTY, Speaker.MINU, Expression.TENSE, "아까 대장장이를 작업실에 남겨 둔다고 했지. 소리가 나는 곳이 그 작업실일까?"),
        ANVIL_HINT_OTHER(Cut.CARGO_EMPTY, Speaker.MINU, Expression.TENSE, "망치질 소리 같은데. 혹시 만복 아저씨가 저쪽에 계실까?"),
        ANVIL_APPROACH(Cut.ANVIL_HALL, "민우는 안쪽 통로 입구를 지나 굽은 길을 따라갔다. 왼쪽의 열린 나무문에서 망치 소리가 들렸다. 민우는 바로 옆에 문 없는 작은 빈방을 발견해 안쪽으로 몸을 숨겼다."),
        ANVIL_PEER(Cut.ANVIL_WORK, "민우는 빈방을 나와 벽을 끼고 옆 작업실 문으로 살금살금 다가갔다. 열린 문짝 뒤에서 안을 엿보니 한 사람이 모루 앞에 서 있었다."),
        ANVIL_RECOGNIZE(Cut.ANVIL_WORK, Speaker.MINU, Expression.SURPRISED, "만복 아저씨!"),
        ANVIL_HANDS(Cut.ANVIL_WORK, "만복의 두 손은 풀려 있었지만, 작업대 곁에 서 있는 남자가 그를 지켜보고 있었다."),
        ANVIL_GUARD(Cut.ANVIL_WORK, Speaker.ANVIL_KEEPER, Expression.NEUTRAL, "잠깐 가져올 게 있어. 계속 해. 자리 뜨지 말고."),
        ANVIL_ALONE(Cut.ANVIL_ALONE, "남자가 안쪽 문으로 들어갔다. 작업실 안에는 잠시 만복만 남았다."),
        ANVIL_PICK(Cut.ANVIL_ALONE, "남자가 돌아오기 전 만복과 이야기할 틈이 생겼다. 말을 걸면 바로 물러나야 한다. 숨어 기다리면 남자의 지시를 들을 수 있지만 대화할 기회를 놓친다."),
        ANVIL_SIGNAL(Cut.ANVIL_SIGNAL, "민우가 문 안으로 들어서며 만복을 작게 불렀다. 만복은 쇠붙이를 화덕에 넣고 연장을 내려놓았다."),
        ANVIL_GREETING(Cut.ANVIL_SIGNAL, Speaker.MINU, Expression.TENSE, "아저씨, 저예요. 민우요!"),
        ANVIL_MANBOK(Cut.ANVIL_SIGNAL, Speaker.MANBOK, Expression.SURPRISED, "민우야! 너까지 여기서 잡히면 안 된다. 어서 나가거라."),
        ANVIL_RESCUE(Cut.ANVIL_SIGNAL, Speaker.MINU, Expression.TENSE, "같이 나가요. 제가 앞장설게요."),
        ANVIL_WARN(Cut.ANVIL_SIGNAL, Speaker.MANBOK, Expression.TENSE, "저 사람들이 수시로 드나든다. 내가 사라지면 이곳에 갇힌 다른 사람들도 위험해질 거야."),
        ANVIL_DELAY(Cut.ANVIL_SIGNAL, Speaker.MANBOK, Expression.TENSE, "내가 일을 늦춰 시간을 벌어 볼게. 너는 밖으로 나가서 대장님께 이곳을 알려 다오."),
        ANVIL_PROMISE(Cut.ANVIL_SIGNAL, Speaker.MINU, Expression.TENSE, "네. 꼭 돌아올게요."),
        ANVIL_RETURN(Cut.ANVIL_HALL, "안쪽 방에서 발소리가 들렸다. 민우는 얼른 문 밖으로 나와 옆 빈방 안쪽에 다시 숨었다."),
        ANVIL_TALK_END(Cut.ANVIL_HALL, Speaker.MINU, Expression.TENSE, "아저씨는 내가 찾아온 걸 아셔. 당장 모시고 나오지는 못했지만 약속대로 도움을 불러야 해."),
        ANVIL_LISTEN(Cut.ANVIL_LISTEN, "민우가 문짝 뒤에 숨어 기다리자 남자가 안쪽 방에서 돌아왔다. 작은 나무 상자를 작업대에 놓고 만복을 향했다."),
        ANVIL_DEADLINE(Cut.ANVIL_LISTEN, Speaker.ANVIL_KEEPER, Expression.NEUTRAL, "새벽 종이 울리기 전까지 맡긴 일을 끝내. 짐부터 올려 보내야 하니까."),
        ANVIL_PEOPLE(Cut.ANVIL_LISTEN, Speaker.MANBOK, Expression.TENSE, "나와 여기 갇힌 다른 사람들은 어떻게 되는 거요?"),
        ANVIL_REPLY(Cut.ANVIL_LISTEN, Speaker.ANVIL_KEEPER, Expression.NEUTRAL, "너희는 위에서 다시 부를 때까지 여기 있어."),
        ANVIL_LISTEN_END(Cut.ANVIL_HALL, "민우는 다시 옆 빈방으로 물러났다. 새벽 종이 울리기 전에 짐이 먼저 나간다는 사실을 확인했다. 만복은 민우가 왔다는 것을 아직 몰랐다."),
        ANVIL_LATE(Cut.ANVIL_CLOSED, "민우가 망설이는 사이 남자가 안쪽 방에서 돌아왔다. 민우는 옆 빈방으로 물러났고 남자는 열린 문을 닫아 버렸다."),
        ANVIL_TIMEOUT_END(Cut.ANVIL_CLOSED, Speaker.MINU, Expression.TENSE, "만복 아저씨가 여기 계신 건 확인했지만 말을 걸지 못했어. 다시 기회를 찾아야 해.");

        final Cut cut;
        final Speaker speaker;
        final Expression expression;
        final String dialogue;
        ChapterThreeAnvil(Cut cut, String dialogue) {
            this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue);
        }
        ChapterThreeAnvil(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut = cut;
            this.speaker = speaker;
            this.expression = expression;
            this.dialogue = dialogue;
        }
    }

    /** Scene 30. The first confirmed outside exit; previous knowledge and people stay distinct. */
    private enum ChapterThreeOutlet {
        OUTLET_AFTER_TALK(Cut.ANVIL_HALL, "만복은 민우가 찾아왔다는 사실을 알게 됐다. 민우는 약속한 대로 밖으로 나갈 길을 찾기로 했다."),
        OUTLET_AFTER_LISTEN(Cut.ANVIL_HALL, "민우는 새벽 종이 울리기 전에 짐이 먼저 나간다는 말을 떠올렸다. 짐이 나가는 길을 찾으면 밖으로 나갈 방법이 있을지도 몰랐다."),
        OUTLET_AFTER_TIMEOUT(Cut.ANVIL_CLOSED, "작업실 문이 닫혀 다시 만복에게 다가가기 어려워졌다. 민우는 다른 곳을 먼저 살펴보기로 했다."),
        OUTLET_TELL_TALK(Cut.ANVIL_HALL, Speaker.MINU, Expression.TENSE, "저 안에 만복 아저씨가 계세요. 시간을 벌어 주실 테니 밖에 나가 도움을 불러 달라고 하셨어요."),
        OUTLET_TELL_LISTEN(Cut.ANVIL_HALL, Speaker.MINU, Expression.TENSE, "만복 아저씨가 저 안에 계세요. 새벽 종이 울리기 전에 짐부터 나간다고 했어요. 그 길을 찾아봐요."),
        OUTLET_TELL_TIMEOUT(Cut.ANVIL_CLOSED, Speaker.MINU, Expression.TENSE, "만복 아저씨가 저 안에 계신 건 봤어요. 하지만 문이 닫혀서 말을 걸지 못했어요."),
        OUTLET_LEAVE(Cut.OUTLET_OPEN, "민우는 빈방에서 나와 작업실 앞을 지나 통로를 더 걸어갔다. 빗소리가 가까워지자 왼쪽 옆 통로의 어두운 곳으로 몸을 숨겼다."),
        OUTLET_SEE(Cut.OUTLET_OPEN, "넓은 길 끝에 두 짝짜리 큰 나무문이 열려 있었다. 문 너머로 빗속의 마당이 보였다. 오른쪽에도 어두운 지하 통로가 이어져 있었다."),
        OUTLET_RECOGNIZE(Cut.OUTLET_OPEN, Speaker.MINU, Expression.TENSE, "드디어 밖으로 나가는 길이야. 여기서 나가면 도움을 청할 수 있겠어."),
        OUTLET_PARCELS(Cut.OUTLET_OPEN, "큰 문 바깥에서 두 사람이 작은 보따리를 하나씩 들고 걸어갔다. 문 앞에는 회색 옷의 남자가 그들을 바라보고 있었다."),
        OUTLET_ORDER(Cut.OUTLET_OPEN, Speaker.OUTLET_KEEPER, Expression.NEUTRAL, "먼저 가. 나는 이 문을 닫고 아래쪽을 확인하고 올게."),
        OUTLET_CLEAR(Cut.OUTLET_CLEAR, "남자가 마당 쪽으로 걸어 나가 짐꾼들을 불렀다. 그 순간 열린 문 앞의 길이 잠시 비었다."),
        OUTLET_PICK(Cut.OUTLET_CLEAR, "지금 나가면 밖에서 도움을 청할 수 있다. 안쪽에 남으면 갇힌 사람들을 더 찾아볼 수 있지만 문이 닫혀 지금 나갈 기회를 놓친다."),
        OUTLET_EXIT(Cut.OUTLET_YARD, "남자가 짐꾼들 쪽을 바라보는 동안 민우는 열린 문을 지나 빗속 마당으로 나왔다. 가까운 낮은 돌담 뒤에 몸을 숨겼다."),
        OUTLET_SHUT_SOUND(Cut.OUTLET_YARD, "뒤에서 무거운 나무문이 닫히는 소리가 들렸다. 앞쪽의 짐꾼들은 건물 사이의 골목으로 멀어져 갔다."),
        OUTLET_DOSIK_YARD(Cut.OUTLET_YARD, Speaker.DOSIK, Expression.TENSE, "밖에 나오긴 했네요. 그런데 여기가 어디인지 모르겠어요."),
        OUTLET_EXIT_END(Cut.OUTLET_YARD, Speaker.MINU, Expression.TENSE, "이 마당이 마을 어디쯤인지는 아직 모르겠어. 먼저 바깥 길을 찾아 대장님께 알려야 해."),
        OUTLET_STAY_PLAN(Cut.OUTLET_CLEAR, Speaker.MINU, Expression.TENSE, "문이 닫히면 다시 돌아오기 어려울 수도 있어. 남아 있는 사람들의 위치를 조금이라도 더 알아둬야 해."),
        OUTLET_SEND(Cut.OUTLET_CLEAR, Speaker.MINU, Expression.TENSE, "도식 씨는 밖으로 나가 붉은 끈으로 머리를 묶은 형서 대장님을 찾아 주세요. 다른 대원들에게는 함부로 말하지 말고, 대장님께 지하 작업실에 만복 아저씨가 계신다고 전해 주세요."),
        OUTLET_AGREE(Cut.OUTLET_CLEAR, Speaker.DOSIK, Expression.TENSE, "알겠어요. 대장님을 찾아볼게요. 꼭 조심하세요."),
        OUTLET_DOSIK_PASS(Cut.OUTLET_DOSIK_GO, "민우가 문 앞이 빈 것을 확인하고 손짓했다. 도식은 왼쪽 문짝을 따라 마당으로 빠져나갔다. 민우는 옆 통로에 남았다."),
        OUTLET_GATE_SHUT(Cut.OUTLET_STAY, "문 앞의 남자가 돌아와 양쪽 나무문을 닫았다. 그는 오른쪽 지하 통로로 발길을 돌렸다."),
        OUTLET_STAY_END(Cut.OUTLET_STAY, Speaker.MINU, Expression.TENSE, "이쪽 출구는 닫혔어. 이제 오른쪽으로 간 남자가 어디로 향하는지 확인해 봐야 해."),
        OUTLET_LATE(Cut.OUTLET_LATE, "민우가 망설이는 사이 남자가 돌아와 큰 문을 닫았다. 오른쪽으로 몇 걸음 옮기던 남자가 멈춰 서서 왼쪽 통로 쪽을 돌아봤다."),
        OUTLET_ALERT(Cut.OUTLET_LATE, Speaker.OUTLET_KEEPER, Expression.TENSE, "거기 뭐가 있나?"),
        OUTLET_TIMEOUT_END(Cut.OUTLET_LATE, Speaker.MINU, Expression.TENSE, "문이 닫혔고 남자도 안에 남았어. 지금 움직이면 들킬 것 같아. 기회를 다시 기다려야 해.");

        final Cut cut;
        final Speaker speaker;
        final Expression expression;
        final String dialogue;
        ChapterThreeOutlet(Cut cut, String dialogue) {
            this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue);
        }
        ChapterThreeOutlet(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut = cut;
            this.speaker = speaker;
            this.expression = expression;
            this.dialogue = dialogue;
        }
    }

    private enum ChapterThreePassage {
        PASSAGE_YARD_FROM(Cut.OUTLET_YARD, "민우는 낮은 돌담 뒤에서 짐꾼들이 건물 사이로 멀어지는 것을 지켜봤다. 두 사람이 앞쪽 건물에 닿기 전에 왼쪽 건물 벽을 따라 조심스럽게 다가갔다."),
        PASSAGE_YARD_SEE(Cut.PASSAGE_YARD, "골목 끝 건물의 왼쪽에는 다른 길로 이어지는 작은 문이 열려 있었다. 오른쪽 배달 문으로는 아까 본 두 짐꾼이 다가가고 있었다."),
        PASSAGE_YARD_PICK(Cut.PASSAGE_YARD, "지금 왼쪽 문으로 빠져나가면 도움을 찾을 수 있지만 짐의 행방을 놓친다. 오른쪽 문으로 다가가면 짐을 어디에 쓰는지 알아낼 수도 있지만 문을 닫은 남자가 돌아올 수도 있는 마당에 더 오래 머물러야 한다."),
        PASSAGE_YARD_TRACE(Cut.PASSAGE_DELIVERY, "민우는 건물 앞을 가로질러 오른쪽 문 옆 벽에 몸을 붙였다. 짐꾼들은 문 안의 바닥에 작은 보따리를 하나씩 내려놓았다."),
        PASSAGE_YARD_ORDER(Cut.PASSAGE_DELIVERY, Speaker.PASSAGE_RECEIVER, Expression.NEUTRAL, "나머지 짐도 이리 가져와. 날이 밝으면 이곳을 비울 거야."),
        PASSAGE_YARD_TRACE_END(Cut.PASSAGE_DELIVERY, Speaker.MINU, Expression.TENSE, "날이 밝으면 이곳을 비운다고 했어. 만복 아저씨도 옮겨질지 몰라. 지금 알아낸 것을 대장님께 전해야 해."),
        PASSAGE_YARD_ESCAPE(Cut.PASSAGE_STREET, "민우는 왼쪽 작은 문을 지나 바깥 골목으로 들어섰다. 뒤편의 짐꾼들이 어디로 들어갔는지는 더 살필 수 없었다."),
        PASSAGE_YARD_ESCAPE_END(Cut.PASSAGE_STREET, Speaker.MINU, Expression.TENSE, "이제 마당 밖으로 나왔어. 이 길이 어디로 이어지는지 살피면서 도움을 청할 사람을 찾아야 해."),
        PASSAGE_YARD_LATE(Cut.PASSAGE_YARD_EMPTY, "민우가 망설이는 사이 짐꾼들이 오른쪽 문 안으로 들어갔고 문이 닫혔다. 왼쪽 작은 문은 아직 열려 있었다."),
        PASSAGE_YARD_LATE_END(Cut.PASSAGE_YARD_EMPTY, Speaker.MINU, Expression.TENSE, "짐을 어디에 쓰는지는 알아내지 못했어. 아직 저 작은 문으로 나갈 수 있겠어."),
        PASSAGE_IN_FROM_STAY(Cut.OUTLET_STAY, "남자의 발소리가 오른쪽 통로 안쪽으로 멀어지자 민우는 왼쪽에 숨었던 곳에서 나와 닫힌 큰 문 앞을 가로질렀다."),
        PASSAGE_IN_FROM_LATE(Cut.OUTLET_LATE, "민우는 숨을 죽였다. 남자가 왼쪽을 확인하려던 순간 오른쪽 통로 안에서 누군가 그를 불렀다."),
        PASSAGE_IN_LATE_CALL(Cut.OUTLET_LATE, "민우는 오른쪽에서 들려온 목소리에 남자의 주의가 쏠리기를 기다렸다."),
        PASSAGE_IN_LATE_MOVE(Cut.PASSAGE_HALL, "남자가 오른쪽으로 들어가 시야에서 사라진 뒤 민우는 왼쪽 통로에서 나와 큰 문 앞을 지나 오른쪽 통로 안으로 들어갔다."),
        PASSAGE_IN_SEE(Cut.PASSAGE_HALL, "짧은 통로를 지나자 왼쪽에 조금 열린 방문이 보였다. 앞쪽 계단 아래에는 회색 옷의 남자가 있었다. 그는 곧 계단을 올라갈 듯했다."),
        PASSAGE_IN_PICK(Cut.PASSAGE_HALL, "왼쪽 방 안을 엿보면 그곳에 누가 있는지 알 수 있다. 남자를 따라 계단을 오르면 위쪽 길을 알 수 있지만 방을 확인할 틈을 놓친다."),
        PASSAGE_IN_TRACE(Cut.PASSAGE_STAIRS, "민우는 남자가 계단을 올라가기를 기다렸다가 아래쪽 벽을 끼고 뒤따랐다. 계단 아래 벽 가까이 몸을 낮추니 위쪽에서 다른 남자와 이야기하는 모습이 보였다."),
        PASSAGE_IN_REPORT(Cut.PASSAGE_STAIRS, Speaker.OUTLET_KEEPER, Expression.NEUTRAL, "아래 문은 닫았어. 안쪽 방들은 아직 확인하지 못했어."),
        PASSAGE_IN_ORDER(Cut.PASSAGE_STAIRS, Speaker.PASSAGE_UPPER, Expression.NEUTRAL, "그럼 확인하고 와. 위쪽은 지금부터 내가 지킬 테니까."),
        PASSAGE_IN_TRACE_END(Cut.PASSAGE_STAIRS, Speaker.MINU, Expression.TENSE, "위쪽에도 지키는 사람이 있군. 저 남자가 다시 내려오기 전에 통로 입구로 물러나야 해."),
        PASSAGE_IN_CELL(Cut.PASSAGE_CELL, "민우는 남자가 계단으로 멀어지는 사이 왼쪽 문에 가까이 다가가 틈으로 안을 살폈다. 방 안쪽에는 창살 너머로 처음 보는 두 사람이 앉아 있었다."),
        PASSAGE_IN_CELL_END(Cut.PASSAGE_CELL, Speaker.MINU, Expression.TENSE, "만복 아저씨 말고도 갇혀 있는 사람들이 있어. 이 방의 위치를 기억해야 해. 지금 문을 열 수 있을지는 모르겠어."),
        PASSAGE_IN_LATE(Cut.PASSAGE_HALL_EMPTY, "민우가 망설이는 사이 남자는 계단 위로 사라졌다. 잠시 뒤 다시 내려와 왼쪽 방문을 닫고 지나갔다. 민우는 통로 입구의 벽 뒤에서 남자가 멀어지기까지 기다렸다."),
        PASSAGE_IN_LATE_END(Cut.PASSAGE_HALL_EMPTY, Speaker.MINU, Expression.TENSE, "방 안에 누가 있는지, 계단 위에 무엇이 있는지 알아내지 못했어. 아직 여기서 움직일 길은 있지만 조심해야 해.");

        final Cut cut;
        final Speaker speaker;
        final Expression expression;
        final String dialogue;
        ChapterThreePassage(Cut cut, String dialogue) {
            this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue);
        }
        ChapterThreePassage(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut = cut;
            this.speaker = speaker;
            this.expression = expression;
            this.dialogue = dialogue;
        }
    }

    private enum ChapterThreeTrust {
        TRUST_OUT_FROM_TRACE(Cut.PASSAGE_DELIVERY, "짐꾼들과 문 안 남자의 이야기가 이어지는 동안 민우는 조용히 벽을 따라 물러났다. 마당 건너편의 작은 문으로 돌아가기로 했다."),
        TRUST_OUT_FROM_CHECK(Cut.PASSAGE_STREET, "민우는 작은 문을 나온 뒤 낯선 골목을 따라 앞으로 걸어갔다. 앞쪽에 나무 담이 보였다. 담 앞에서 길은 왼쪽과 오른쪽으로 이어지는 듯했다."),
        TRUST_OUT_FROM_LATE(Cut.PASSAGE_YARD_EMPTY, "오른쪽 배달 문이 닫힌 것을 확인한 민우는 마당 왼쪽의 작은 문으로 향했다."),
        TRUST_OUT_GATE(Cut.PASSAGE_STREET, "작은 문을 통과해 나무 건물 사이의 바깥 골목으로 들어섰다. 골목 끝까지 조심스레 걸어갔다."),
        TRUST_OUT_SEE(Cut.TRUST_NEIGHBOR, "골목 끝은 양옆으로 갈리는 길이었다. 바로 앞 오른쪽 집에서 한 여인이 문을 닫으려다 빗속의 민우를 발견했다."),
        TRUST_OUT_GREETING(Cut.TRUST_NEIGHBOR, Speaker.TRUST_NEIGHBOR, Expression.NEUTRAL, "이 밤중에 길을 잃었니? 저쪽에 등불이 보이는구나. 순찰하는 사람들이 지나가기 전에 문을 닫으려던 참이란다."),
        TRUST_OUT_PICK(Cut.TRUST_NEIGHBOR, "사정을 설명하면 새로운 단서를 얻을 수도 있지만, 이 여인이 누구를 믿는지는 알 수 없다. 사정을 숨기고 길만 묻는다면 이름과 목적을 드러내지 않을 수 있다. 여인은 곧 문을 닫으려 하고 있다."),
        TRUST_OUT_TELL(Cut.TRUST_NEIGHBOR, Speaker.MINU, Expression.TENSE, "저는 민우예요. 저쪽 작은 문 너머 마당과 이어진 지하에서 대장장이 만복 아저씨를 봤어요. 나오질 못하고 계셔서 도움을 찾고 있어요."),
        TRUST_OUT_MORE(Cut.TRUST_NEIGHBOR, Speaker.MINU, Expression.TENSE, "짐을 받던 남자가 날이 밝으면 그곳을 비운다고 하는 말도 들었어요. 서둘러야 할 것 같아요."),
        TRUST_OUT_CLUE(Cut.TRUST_NEIGHBOR, Speaker.TRUST_NEIGHBOR, Expression.TENSE, "저 작은 문 너머 건물이라면 예전엔 비어 있었단다. 며칠 전부터 밤마다 사람들이 짐을 나르더구나. 지하까지 있는 줄은 몰랐어."),
        TRUST_OUT_DIRECTION(Cut.TRUST_POINT, Speaker.TRUST_NEIGHBOR, Expression.NEUTRAL, "저 끝에서 왼쪽으로 돌면 장터로 이어지는 큰길이 나와. 그쪽으로 가서 도움을 찾아 보렴."),
        TRUST_OUT_RISK_END(Cut.TRUST_CLOSED, "여인은 다가오는 등불을 힐끗 보고 문을 닫았다. 민우는 장터 방향과 여인이 알려 준 짐꾼 이야기를 기억했다. 이제 여인도 민우와 만복의 이름을 알게 됐다."),
        TRUST_OUT_ASK(Cut.TRUST_NEIGHBOR, Speaker.MINU, Expression.TENSE, "죄송한데, 이 근처 큰길은 어느 쪽으로 가야 나오나요?"),
        TRUST_OUT_ASK_DIRECTION(Cut.TRUST_POINT, Speaker.TRUST_NEIGHBOR, Expression.NEUTRAL, "저 골목 끝에서 왼쪽으로 돌면 장터로 이어지는 큰길이 나와. 빗길 조심하렴."),
        TRUST_OUT_CAUTION_END(Cut.TRUST_CLOSED, "여인이 문을 닫았다. 민우는 장터로 가는 방향만 알아냈다. 자신의 이름과 지하에서 본 일은 이야기하지 않았다."),
        TRUST_OUT_LATE(Cut.TRUST_CLOSED, "민우가 머뭇거리자 여인은 다가오는 등불을 보고 얼른 문을 닫았다. 말을 걸 기회를 놓쳤다."),
        TRUST_OUT_LATE_END(Cut.TRUST_CLOSED, Speaker.MINU, Expression.TENSE, "어느 길이 큰길인지 아직 모르겠어. 여기서 오래 서 있으면 곧 저 등불을 든 사람과 마주치겠어."),
        TRUST_IN_FROM_TRACE(Cut.PASSAGE_STAIRS, "계단 위에서 이야기가 이어지는 사이 민우는 몸을 낮춘 채 왼쪽 방문 앞을 지나 통로 입구로 되돌아갔다. 잠시 뒤 남자가 내려와 문을 닫는 소리가 들렸다."),
        TRUST_IN_FROM_CHECK(Cut.PASSAGE_CELL, "계단에서 발소리가 들렸다. 민우는 방에 들어가지 않고 왼쪽 문가에서 물러나 통로 입구의 벽 뒤로 돌아갔다. 남자가 내려와 방문을 닫는 소리가 났다."),
        TRUST_IN_FROM_LATE(Cut.PASSAGE_HALL_EMPTY, "민우는 통로 입구의 벽 뒤에서 귀를 기울였다. 회색 옷 남자가 지나간 쪽, 닫힌 큰 출입문 앞에서 새로운 말소리가 들렸다."),
        TRUST_IN_SEE(Cut.TRUST_TAG_TALK, "민우는 오른쪽 통로 입구의 나무기둥 뒤에서 큰 출입문 쪽을 엿봤다. 회색 옷 남자 옆에 짐꾼이 작은 받침 의자를 벽에 놓고 나무패 두 개를 올려 두었다."),
        TRUST_IN_ORDER(Cut.TRUST_TAG_TALK, Speaker.OUTLET_KEEPER, Expression.NEUTRAL, "짐을 위로 올릴 사람 둘을 불러와. 나무패는 여기 둬. 위쪽에서 패를 하나씩 확인할 거야."),
        TRUST_IN_CLEAR(Cut.TRUST_TAG_CLEAR, "남자와 짐꾼은 작업실에서 왔던 큰 통로 쪽으로 멀어졌다. 잠시 동안 출입문 앞에는 받침과 나무패 두 개만 남았다."),
        TRUST_IN_PICK(Cut.TRUST_TAG_CLEAR, "패를 하나 가져가면 위쪽에서 써 볼 수도 있다. 다만 없어진 걸 들킬 위험이 생긴다. 대신 숨어서 기다리면 누가 패를 받는지 확인할 수 있지만 직접 사용할 기회는 놓친다."),
        TRUST_IN_TAKE(Cut.TRUST_TAG_TAKE, "민우는 큰 통로 쪽을 살핀 뒤 벽을 따라 받침에 다가갔다. 왼손으로 나무패 하나의 끈을 들어 올렸다. 두 줄이 새겨진 작은 나무패였다."),
        TRUST_IN_POCKET(Cut.TRUST_TAG_ONE, "나무패를 품에 넣은 민우는 곧바로 오른쪽 통로 입구의 나무기둥 뒤로 돌아왔다. 받침 위에는 한 개만 남았다."),
        TRUST_IN_RISK_END(Cut.TRUST_TAG_ONE, Speaker.MINU, Expression.TENSE, "패가 있어도 저들이 나를 믿어 줄지는 모르겠어. 일단 가져왔으니 어디에 쓰는지 더 확인해야 해."),
        TRUST_IN_WATCH(Cut.TRUST_TAG_WATCH, "민우는 움직이지 않고 기다렸다. 잠시 뒤 갈색 옷의 낯선 짐꾼이 나타나 받침에서 나무패 두 개를 집어 들었다."),
        TRUST_IN_WATCH_MOVE(Cut.TRUST_TAG_EMPTY, "짐꾼은 두 패를 챙기고 왔던 큰 통로를 따라 작업실 방향으로 돌아갔다. 민우는 나무기둥 뒤에서 그가 사라지는 방향을 확인했다."),
        TRUST_IN_CAUTION_END(Cut.TRUST_TAG_EMPTY, Speaker.MINU, Expression.TENSE, "패는 없지만 그 남자가 돌아간 방향은 알아. 그곳에서 누구에게 패를 건네는지 살펴볼 수 있겠어."),
        TRUST_IN_LATE(Cut.TRUST_TAG_EMPTY, "민우가 망설이며 멀리 들리는 발소리에 신경 쓰는 사이 누군가 잠깐 들렀다가 떠났다. 다시 살펴보니 받침 위의 나무패가 모두 사라져 있었다."),
        TRUST_IN_LATE_END(Cut.TRUST_TAG_EMPTY, Speaker.MINU, Expression.TENSE, "패를 놓쳤고 누가 가져갔는지도 모르겠어. 여기 다시 사람이 오기 전에 다음에 갈 곳을 정해야 해.");

        final Cut cut;
        final Speaker speaker;
        final Expression expression;
        final String dialogue;
        ChapterThreeTrust(Cut cut, String dialogue) {
            this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue);
        }
        ChapterThreeTrust(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut = cut;
            this.speaker = speaker;
            this.expression = expression;
            this.dialogue = dialogue;
        }
    }

    private enum ChapterThreeCross {
        CROSS_OUT_FROM_RISK(Cut.TRUST_CLOSED, "닫힌 문 앞에서 민우는 여인의 말을 되새겼다. 밤마다 짐이 옮겨졌다면 만복 아저씨가 있던 곳과 관련이 있을지도 모른다. 민우는 갈림길 쪽으로 조금 다가갔다."),
        CROSS_OUT_FROM_CAUTION(Cut.TRUST_CLOSED, "민우는 여인이 알려 준 왼쪽 큰길 방향을 기억하며 골목 끝으로 조금 다가갔다."),
        CROSS_OUT_FROM_LATE(Cut.TRUST_CLOSED, "민우는 문 앞에서 물러나 갈림길을 살폈다. 왼쪽과 오른쪽으로 길이 갈라져 있었다. 어디로 이어지는지는 아직 몰랐다."),
        CROSS_OUT_SEE(Cut.CROSS_LANTERN, "갈림길에서 등불을 든 남자의 모습이 드러났다. 경비복은 입지 않았다. 그는 민우 쪽으로 오지 않고 오른쪽 골목으로 방향을 틀었다."),
        CROSS_OUT_PICK(Cut.CROSS_LANTERN, "남자가 골목 모퉁이를 돌아가기 전에 따라갈 수 있다. 하지만 그를 쫓으면 큰길에서 도움을 찾을 기회가 늦어진다. 왼쪽으로 가면 그 남자가 어디로 향하는지 알 수 없다."),
        CROSS_OUT_TRACE(Cut.CROSS_RIGHT, "민우는 갈림길에서 오른쪽으로 돌아, 거리를 두고 등불을 쫓았다. 남자는 골목 안쪽 나무 건물 앞에서 멈추고 열린 문 안의 사람에게 말을 걸었다."),
        CROSS_OUT_ORDER(Cut.CROSS_RIGHT, Speaker.CROSS_PORTER, Expression.NEUTRAL, "해 뜨기 전에 뒷문 앞에 수레를 대 놔. 여기 있는 짐부터 싣기로 했으니까."),
        CROSS_OUT_TRACE_END(Cut.CROSS_RIGHT, "민우는 맞은편 처마 기둥 뒤에서 숨죽였다. 해가 뜨기 전에 수레를 뒷문에 대라는 지시와 이 건물의 위치를 기억했다. 짐의 내용은 아직 알 수 없었다."),
        CROSS_OUT_HELP(Cut.CROSS_MARKET, "민우는 갈림길에서 왼쪽으로 돌았다. 문이 닫힌 건물들이 늘어선 큰길에 이르자 경비복을 입은 남자 둘이 앞쪽으로 걸어가는 모습이 보였다."),
        CROSS_OUT_HELP_END(Cut.CROSS_MARKET, "민우는 가까운 건물 처마 밑에 멈추었다. 두 사람 중에 믿을 만한 경비가 있을지는 아직 모른다. 다가가기 전에 그들이 어디로 가는지 살펴보기로 했다."),
        CROSS_OUT_LATE(Cut.CROSS_EMPTY, "민우가 어느 길로 갈지 고민하는 사이 남자의 등불이 오른쪽 모퉁이 너머로 사라졌다."),
        CROSS_OUT_LATE_END(Cut.CROSS_EMPTY, Speaker.MINU, Expression.TENSE, "어느 건물로 들어갔는지 놓쳤어. 일단 갈림길까지 가서 다시 길을 살펴봐야겠어."),
        CROSS_IN_KEEPER(Cut.TRUST_TAG_EMPTY, "큰 통로 쪽에서 발소리가 들렸다. 회색 옷 남자가 되돌아와 오른쪽 통로로 들어갔다. 민우는 기둥 뒤에서 남자가 멀어지기를 기다렸다."),
        CROSS_IN_FROM_RISK(Cut.CROSS_LAST_TAG, "뒤이어 갈색 옷 짐꾼이 보따리를 들고 나타났다. 바닥에 보따리를 내려놓고 받침에 남은 나무패 한 개의 끈을 집었다."),
        CROSS_IN_FROM_CAUTION(Cut.TRUST_TAG_EMPTY, "아까 나무패 두 개를 챙겨 갔던 갈색 옷 짐꾼이 보따리를 들고 되돌아오는 것이 보였다."),
        CROSS_IN_FROM_LATE(Cut.TRUST_TAG_EMPTY, "얼마 지나지 않아 갈색 옷의 짐꾼이 큰 통로 쪽에서 보따리를 들고 나타났다."),
        CROSS_IN_PORTER(Cut.CROSS_PORTER, "짐꾼은 작은 나무패 하나를 허리끈에 단 채 오른쪽 통로로 들어섰다. 닫힌 왼쪽 방문을 지나 앞쪽 계단을 향했다."),
        CROSS_IN_PICK(Cut.CROSS_PORTER, "짐꾼을 따라가면 나무패를 어떻게 확인하는지 볼 수 있다. 하지만 계단 위의 사람이 돌아오기 전에 왼쪽 방을 살필 수 있는 시간은 줄어든다. 왼쪽 방부터 확인하면 짐꾼이 위로 올라가는 모습을 놓치게 된다."),
        CROSS_IN_TRACE(Cut.CROSS_CHECK, "민우는 짐꾼과 간격을 두고 따라가 계단 아래 벽 가까이에서 멈췄다. 짐꾼은 계단 위 평평한 바닥에 보따리를 내려놓고 회색 옷 남자에게 나무패를 보여 주었다."),
        CROSS_IN_ORDER(Cut.CROSS_CHECK, Speaker.OUTLET_KEEPER, Expression.NEUTRAL, "됐어. 패는 계속 갖고 있어. 내려올 때도 확인할 거야. 짐은 오른쪽 방에 놓고 바로 돌아와."),
        CROSS_IN_TRACE_END(Cut.CROSS_CHECK, Speaker.MINU, Expression.TENSE, "올라가는 사람은 패를 보여 주고 오른쪽 방으로 짐을 나르는구나. 돌아올 때도 확인한다니, 서두르다 들키면 안 되겠어."),
        CROSS_IN_ROOM(Cut.CROSS_CELL_DOOR, "민우는 짐꾼이 계단으로 올라가자 왼쪽 방문 앞으로 조용히 다가갔다. 문고리를 살짝 당겨 보았지만 문이 잠겨 있었다."),
        CROSS_IN_VOICE(Cut.CROSS_CELL_DOOR, "문 너머에서 낮은 목소리가 들렸다. “발목이 아파서 혼자 일어서질 못하겠어.” 다른 목소리가 대답했다. “조금만 더 버텨.”"),
        CROSS_IN_ROOM_END(Cut.CROSS_CELL_DOOR, Speaker.MINU, Expression.TENSE, "안에 적어도 두 사람이 있어. 한 사람은 걷기 힘든 모양이야. 문을 열 방법을 찾아야 해. 지금은 소리를 내면 안 되겠어."),
        CROSS_IN_LATE(Cut.PASSAGE_HALL_EMPTY, "민우가 움직이지 못하는 사이 짐꾼의 발소리가 계단 위로 멀어졌다. 큰 통로 쪽에서도 새로운 발소리가 들려 기둥 뒤에 그대로 숨었다."),
        CROSS_IN_LATE_END(Cut.PASSAGE_HALL_EMPTY, Speaker.MINU, Expression.TENSE, "확인할 기회를 놓쳤어. 아직 여기 숨어 있지만, 사람이 늘어나기 전에 다음에 갈 곳을 정해야겠어.");

        final Cut cut;
        final Speaker speaker;
        final Expression expression;
        final String dialogue;
        ChapterThreeCross(Cut cut, String dialogue) {
            this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue);
        }
        ChapterThreeCross(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut = cut;
            this.speaker = speaker;
            this.expression = expression;
            this.dialogue = dialogue;
        }
    }

    private enum ChapterThreeLead {
        LEAD_CART_START(Cut.LEAD_CART_SPLIT, "남자가 말을 마치자 갈색 옷 남자는 창고에서 나와 문을 닫았다. 등불을 든 남자는 골목 저편으로, 갈색 옷 남자는 반대 방향으로 창고 벽을 따라 걸어갔다."),
        LEAD_CART_PICK(Cut.LEAD_CART_SPLIT, "두 남자가 서로 다른 방향으로 멀어진다. 갈색 옷 남자를 따라가면 뒷문을 찾을 수 있겠지만 수레를 어디서 가져오는지는 놓친다. 등불 든 남자를 따라가면 건물 뒤쪽을 바로 확인할 수 없다."),
        LEAD_CART_REAR(Cut.LEAD_CART_REAR, "민우는 갈색 옷 남자가 돌아간 모퉁이를 조심히 돌아 창고 뒷마당이 보이는 벽 가까이에 멈췄다. 남자는 물건을 들일 만한 큰 나무문 앞에서 잠시 멈췄다."),
        LEAD_CART_REAR_SEE(Cut.LEAD_CART_REAR, "남자는 문에 걸린 막대를 확인했다. 문은 아직 열리지 않았다. 이곳이 아까 수레를 대라고 했던 뒷문일지 모른다."),
        LEAD_CART_REAR_END(Cut.LEAD_CART_REAR, "민우는 뒷마당 입구 쪽에 몸을 숨겼다. 앞으로 수레가 오면 여기서 확인할 수 있겠지만 아직 짐이나 사람을 본 것은 아니었다."),
        LEAD_CART_YARD(Cut.LEAD_CART_YARD, "민우는 등불을 따라 골목 저편의 옆 마당에 이르렀다. 비어 있는 손수레 옆에서 등불 든 남자가 다른 남자에게 말을 걸었다."),
        LEAD_CART_YARD_ORDER(Cut.LEAD_CART_YARD, Speaker.CROSS_PORTER, Expression.NEUTRAL, "수레를 준비해. 저 골목 안쪽 창고에 먼저 들를 거야."),
        LEAD_CART_YARD_END(Cut.LEAD_CART_YARD, "민우는 마당 밖에서 수레가 출발할 때를 기다렸다. 수레에 무엇을 실을지는 아직 몰랐다."),
        LEAD_CART_LATE(Cut.LEAD_CART_EMPTY, "어느 쪽을 쫓을지 망설이는 사이 두 남자가 모두 골목 너머로 사라졌다."),
        LEAD_CART_LATE_END(Cut.LEAD_CART_EMPTY, "창고 앞은 조용해졌다. 뒷문이 어디인지는 확인하지 못했지만 아까 들은 수레 지시는 기억하고 있다."),
        LEAD_GUARD_START(Cut.LEAD_GUARD_PAUSE, "민우는 처마 밑에서 두 경비를 살폈다. 앞서가던 두 사람은 큰길 굽은 곳에 다다라 잠깐 멈춰 서로 말을 나눴다."),
        LEAD_GUARD_LATE_START(Cut.CROSS_EMPTY, "민우는 갈림길까지 가서 오른쪽을 살폈지만 등불은 보이지 않았다. 결국 왼쪽 큰길 쪽으로 걸음을 옮겼다."),
        LEAD_GUARD_SEE(Cut.LEAD_GUARD_PAUSE, "큰길을 살피니 경비복을 입은 남자 둘이 앞쪽에서 잠시 걸음을 멈추고 있었다. 그중 한 명은 등불을 들고 있었다."),
        LEAD_GUARD_PICK(Cut.LEAD_GUARD_PAUSE, "두 사람이 곧 다시 걸어갈 모양이다. 직접 말을 걸면 도움을 얻을 수도 있지만 민우가 이 근처에 왔다는 것이 알려진다. 몰래 따라가면 당장 도움을 청할 기회를 놓친다."),
        LEAD_GUARD_ASK(Cut.LEAD_GUARD_ASK, "민우는 숨었던 처마 아래에서 나와 등불 든 경비 쪽으로 다가갔다. 다른 경비는 먼저 큰길을 따라 걸어갔다."),
        LEAD_GUARD_QUESTION(Cut.LEAD_GUARD_ASK, Speaker.MINU, Expression.TENSE, "저기요. 혹시 경비대장님을 어디서 뵐 수 있을까요?"),
        LEAD_GUARD_REPLY(Cut.LEAD_GUARD_ASK, Speaker.LEAD_GUARD, Expression.NEUTRAL, "대장님이 어디 계신지는 나도 모르겠다. 큰길이 오른쪽으로 굽는 곳 왼쪽 초소에 오늘 책임자가 있거든. 거기서 물어 봐."),
        LEAD_GUARD_ASK_END(Cut.LEAD_GUARD_ASK, "민우는 고개를 끄덕이고 물러났다. 경비가 가리킨 방향은 알았지만, 만복의 일은 말하지 않았다. 그곳의 책임자가 믿을 만한 사람인지는 아직 모른다."),
        LEAD_GUARD_FOLLOW(Cut.LEAD_GUARD_POST, "민우는 처마 밑을 따라 거리를 두고 두 경비를 뒤따랐다. 큰길이 오른쪽으로 굽기 직전, 등불 든 경비가 왼쪽의 작은 초소로 들어갔다. 다른 경비는 굽은 길을 따라 더 멀어졌다."),
        LEAD_GUARD_FOLLOW_END(Cut.LEAD_GUARD_POST, "민우는 맞은편 처마 밑에 멈춰 초소의 위치를 기억했다. 안에 누가 있는지, 도움을 받을 수 있는지는 확인하지 못했다."),
        LEAD_GUARD_LATE(Cut.LEAD_GUARD_EMPTY, "잠깐 망설인 사이 두 경비는 큰길이 오른쪽으로 굽는 모퉁이 너머로 사라졌다."),
        LEAD_GUARD_LATE_END(Cut.LEAD_GUARD_EMPTY, "민우는 큰길 굽은 곳에 머물렀다. 누구에게 말을 걸어야 할지는 찾지 못했다."),
        LEAD_STAIR_START(Cut.LEAD_STAIR_CLEAR, "회색 옷 남자가 오른쪽 방을 가리켰다. 짐꾼이 보따리를 다시 들고 들어가자 그도 뒤따라 들어갔다. 잠깐 계단 위에 아무도 보이지 않았다."),
        LEAD_STAIR_PICK(Cut.LEAD_STAIR_CLEAR, "두 사람이 방 안에 있는 동안 계단을 오를 수 있겠다. 하지만 돌아오기 전에 숨을 곳을 찾지 못하면 들킬 위험이 있다. 지금 아래 통로로 물러나면 오른쪽 방에서 무슨 일이 일어나는지 놓친다."),
        LEAD_STAIR_PEEK(Cut.LEAD_STAIR_STORE, "민우는 발소리를 죽이고 계단을 올라갔다. 오른쪽 방 입구 모서리에서 안쪽을 보자 두 남자가 보따리를 나무 상자 위에 내려놓고 있었다."),
        LEAD_STAIR_ORDER(Cut.LEAD_STAIR_STORE, Speaker.OUTLET_KEEPER, Expression.NEUTRAL, "이건 여기 둬. 대장장이는 짐을 다 실은 뒤에 데려오랬으니까 아직 아래에 있게 해."),
        LEAD_STAIR_PEEK_END(Cut.LEAD_STAIR_CLEAR, "민우는 남자들이 몸을 돌리기 전에 계단 아래까지 내려와 통로 쪽 벽 가까이로 물러났다. 대장장이를 나중에 옮긴다는 말은 들었지만, 만복 아저씨인지 아직 확인하지 못했다."),
        LEAD_STAIR_BACK(Cut.LEAD_STAIR_RETURN, "민우는 계단을 오르지 않고 아래 통로의 왼쪽 방문 근처까지 되돌아왔다. 물동이를 든 낯선 남자가 큰 통로 쪽에서 다가왔다."),
        LEAD_STAIR_BACK_END(Cut.LEAD_STAIR_RETURN, "민우는 문 앞에서 떨어져 가까운 통로 기둥 뒤에 숨었다. 남자가 왼쪽 문 앞을 향하는 것은 보았지만 무엇을 하려는지는 아직 몰랐다."),
        LEAD_STAIR_LATE(Cut.LEAD_STAIR_KEEPER, "민우가 결정을 늦추는 사이 회색 옷 남자가 다시 계단 위로 나와 아래를 살폈다."),
        LEAD_STAIR_LATE_END(Cut.LEAD_STAIR_KEEPER, "민우는 급히 계단 밑에서 통로 쪽으로 물러나 계단 위에서 보이지 않는 벽 모서리 뒤에 숨었다. 지금은 올라가기 어렵다."),
        LEAD_CELL_START(Cut.CROSS_CELL_DOOR, "민우는 문 너머 목소리가 잦아들자 발소리가 가까워지는 쪽을 살폈다. 방문 앞에서 물러나 통로 기둥 뒤로 몸을 숨겼다."),
        LEAD_CELL_LATE_START(Cut.PASSAGE_HALL_EMPTY, "큰 통로 쪽 발소리가 가까워졌다. 민우는 기둥 뒤에서 움직이지 않고 오른쪽 통로의 왼쪽 방문 쪽을 살폈다."),
        LEAD_CELL_KEY(Cut.LEAD_CELL_KEY, "물동이를 든 낯선 남자가 왼쪽 방문 앞에서 멈췄다. 허리춤에서 열쇠를 꺼내 잠금을 풀기 시작했다."),
        LEAD_CELL_PICK(Cut.LEAD_CELL_KEY, "남자가 문을 열고 들어가는 동안 방 안을 몰래 확인할 수 있다. 하지만 들킬 위험 때문에 그가 나올 때까지 계속 문 앞에 있을 수는 없다. 기다렸다가 그를 따라가면 열쇠를 가진 사람이 어디로 가는지는 알 수 있지만 방 안은 보지 못한다."),
        LEAD_CELL_PEEK(Cut.LEAD_CELL_PEEK, "남자가 문을 열고 방 안의 탁자에 물동이를 내려놓는 사이, 민우는 열린 문 가장자리로 다가가 안쪽을 보았다. 쇠창살 뒤에 두 사람이 앉아 있었다."),
        LEAD_CELL_VOICE(Cut.LEAD_CELL_PEEK, Speaker.UNKNOWN_VOICE, Expression.NEUTRAL, "마실 물이야. 이따 데리러 올 테니까 조용히 있어."),
        LEAD_CELL_PEEK_END(Cut.LEAD_CELL_EMPTY, "민우는 남자가 돌아보기 전에 원래 숨었던 기둥 뒤로 돌아왔다. 잠시 뒤 방문이 닫혔다. 쇠창살 뒤의 두 사람을 확인했지만 아직 구하지는 못했다."),
        LEAD_CELL_FOLLOW(Cut.LEAD_CELL_FOLLOW, "남자가 방에서 나와 문을 잠그고 열쇠를 챙겼다. 민우는 거리를 두고 따라갔다. 남자는 큰 통로 쪽으로 돌아가 선반이 보이는 옆방으로 들어갔다."),
        LEAD_CELL_FOLLOW_END(Cut.LEAD_CELL_FOLLOW, "민우는 통로 모서리에 멈췄다. 남자가 들어간 방의 위치는 알았다. 열쇠를 가져온 것은 아니므로 문을 열 방법은 아직 없다."),
        LEAD_CELL_LATE(Cut.LEAD_CELL_EMPTY, "민우가 망설이는 사이 남자는 물동이를 두고 나와 문을 잠근 뒤 큰 통로 쪽으로 사라졌다."),
        LEAD_CELL_LATE_END(Cut.LEAD_CELL_EMPTY, "민우는 문이 다시 잠긴 것을 확인했다. 열쇠가 어디로 갔는지 이번에는 확인하지 못했다.");

        final Cut cut;
        final Speaker speaker;
        final Expression expression;
        final String dialogue;
        ChapterThreeLead(Cut cut, String dialogue) {
            this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue);
        }
        ChapterThreeLead(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut = cut;
            this.speaker = speaker;
            this.expression = expression;
            this.dialogue = dialogue;
        }
    }

    private enum ChapterThreeTurn {
        TURN_CART_REAR(Cut.LEAD_CART_REAR, "뒷마당 입구에서 기다리던 민우는 바퀴 소리를 들었다. 바퀴 소리가 가까워지자 갈색 옷 남자가 문에 걸린 막대 쪽으로 손을 뻗었다."),
        TURN_CART_YARD(Cut.LEAD_CART_YARD, "민우는 마당 밖에서 수레꾼이 움직이기를 기다렸다. 수레가 아까의 창고 쪽으로 출발하면 벽을 따라 뒤쫓기로 했다."),
        TURN_CART_LATE(Cut.LEAD_CART_EMPTY, "창고 앞에 머물던 민우는 빈 수레가 골목을 지나가는 것을 보았다. 수레를 따라 모퉁이를 돌아가자 창고 뒤쪽 큰 문이 보였다."),
        TURN_CART_LOAD(Cut.TURN_CART_LOAD, "수레가 창고 뒤쪽 큰 문 앞에 도착했다. 갈색 옷 남자가 문을 열어 주고 안에서 꺼낸 보따리 두 개를 수레에 실었다. 등불 든 남자가 앞장서고 수레꾼이 수레를 끌기 시작했다. 갈색 옷 남자는 아직 뒷문을 닫지 않았다."),
        TURN_CART_PICK(Cut.TURN_CART_LOAD, "수레는 곧 골목 너머로 사라진다. 뒤따라가면 짐의 행선지를 확인할 수 있지만 열린 창고는 놓친다. 남으면 잠시 열린 문 안쪽을 살필 수 있다."),
        TURN_CART_FOLLOW(Cut.TURN_CART_FOLLOW, "민우는 수레를 뒤따랐다. 두 보따리를 실은 수레와 등불이 창고를 떠나 골목 안쪽으로 움직였다."),
        TURN_CART_FOLLOW_END(Cut.TURN_CART_FOLLOW, "민우는 수레와 거리를 유지했다. 이제 이동 중인 짐을 계속 추적할 수 있지만 창고 안에 무엇이 남았는지는 모른다."),
        TURN_CART_PEEK(Cut.TURN_CART_INSIDE, "수레가 떠난 뒤 갈색 옷 남자가 창고 안쪽으로 깊숙이 들어가 보이지 않게 되었다. 민우는 문 밖에서 안을 들여다보았다. 짐을 놓던 받침과 다른 상자들이 남아 있었다."),
        TURN_CART_PEEK_END(Cut.TURN_CART_CLOSED, "남자가 돌아와 문을 닫기 전에 민우는 벽 뒤로 물러났다. 짐을 임시로 모으는 창고라는 점은 확인했지만 수레가 어디로 갔는지는 놓쳤다."),
        TURN_CART_LATE_END(Cut.TURN_CART_CLOSED, "망설이는 사이 수레는 떠났고 갈색 옷 남자가 뒷문에 막대를 다시 걸었다. 민우는 뒷마당 입구에 남았다."),
        TURN_GUARD_ASK(Cut.LEAD_GUARD_EMPTY, "민우는 경비가 알려 준 대로 큰길의 오른쪽 굽이 직전 왼쪽 초소로 걸어갔다."),
        TURN_GUARD_FOLLOW(Cut.LEAD_GUARD_POST, "민우는 맞은편 처마에서 경비가 들어갔던 초소를 계속 지켜보았다."),
        TURN_GUARD_LATE(Cut.LEAD_GUARD_EMPTY, "민우는 큰길을 조금 더 걷다가 왼쪽 건물 문 위의 등불 아래에서 인기척이 들리는 것을 알아차렸다."),
        TURN_GUARD_WAIT(Cut.TURN_GUARD_WAIT, "회색 두건을 쓴 경비가 문밖에 나와 길을 살폈다. 멀리서 사복 차림 남자가 초소 쪽으로 오고 있었다."),
        TURN_GUARD_PICK(Cut.TURN_GUARD_WAIT, "지금 경비에게 만복 아저씨의 일을 말하면 도움을 요청할 수 있지만 얼굴과 찾는 사람의 이름을 알리게 된다. 처마 아래에 남아 사복 남자가 왜 오는지 지켜볼 수도 있다."),
        TURN_GUARD_REPORT(Cut.TURN_GUARD_TALK, "민우는 문 앞까지 다가가 대장장이 만복 아저씨가 사라졌다고 알리고 도움을 요청했다. 경비는 이야기를 듣고 잠깐 생각했다."),
        TURN_GUARD_REPLY(Cut.TURN_GUARD_TALK, Speaker.TURN_POST_GUARD, Expression.NEUTRAL, "지금은 초소를 비울 수 없네. 교대가 오면 알리겠으니 잠시 여기서 기다려 주게."),
        TURN_GUARD_REPORT_END(Cut.TURN_GUARD_WAIT, "민우는 초소 앞 처마 쪽으로 물러났다. 경비에게 만복의 이름을 알렸지만 아직 도움을 받거나 형서의 위치를 확인한 것은 아니다."),
        TURN_GUARD_PAPER(Cut.TURN_GUARD_PAPER, "민우는 맞은편에 남았다. 사복 남자가 도착하자 경비는 접힌 종이를 건넸다. 남자는 종이를 챙기고 큰길 굽은 쪽으로 걸어갔다."),
        TURN_GUARD_PAPER_END(Cut.TURN_GUARD_FOLLOW, "민우는 사복 남자가 걷는 방향으로 조금 움직였다. 종이의 내용은 보지 못했지만 초소에서 종이가 전달됐다는 사실과 남자의 이동 방향은 확인했다."),
        TURN_GUARD_LATE_END(Cut.LEAD_GUARD_EMPTY, "민우가 결정을 내리지 못하는 사이 경비는 초소 안으로 들어갔고 사복 남자는 굽은 길을 지나 사라졌다. 민우는 초소 맞은편에 남았다."),
        TURN_STAIR_PEEK(Cut.LEAD_STAIR_KEEPER, "아래 통로에 물러난 민우는 계단 위를 다시 살폈다. 짐방에서 회색 옷 남자가 나와 계단 쪽에 섰다."),
        TURN_STAIR_BACK(Cut.LEAD_STAIR_RETURN, "민우는 물동이 든 남자가 왼쪽 문으로 향하는 것을 보고 그를 피하려 계단 아래쪽 벽으로 되돌아갔다."),
        TURN_STAIR_LATE(Cut.LEAD_STAIR_KEEPER, "통로 모서리에서 잠시 기다리던 민우는 계단 위를 살폈다. 회색 옷 남자가 아직 그 자리에 있었다."),
        TURN_STAIR_WAIT(Cut.TURN_STAIR_WAIT, Speaker.TURN_KEEPER, Expression.NEUTRAL, "아래에 있나? 짐방에 일손이 필요하다. 나무패 있는 사람만 올라와."),
        TURN_STAIR_PICK(Cut.TURN_STAIR_WAIT, "계단 위로 가면 짐이 어디로 옮겨지는지 확인할 기회가 있지만 검문을 받아야 한다. 아래 통로로 물러나면 얼굴을 드러내지 않고 왼쪽 방 쪽을 확인할 수 있다."),
        TURN_STAIR_APPROACH(Cut.TURN_STAIR_WAIT, "민우는 계단 아래에서 남자에게 말을 걸었다."),
        TURN_STAIR_ADMIT(Cut.TURN_STAIR_ADMIT, "남자는 민우가 계단을 오르자 나무패를 확인하고 돌려주었다. 민우는 계단을 올라 오른쪽 짐방으로 들어갔다. 짐꾼이 상자 위 보따리 곁에 서 있었다."),
        TURN_STAIR_ORDER(Cut.TURN_STAIR_ADMIT, Speaker.TURN_KEEPER, Expression.NEUTRAL, "이것도 아침 전에 위쪽 마당으로 옮겨. 수레에 실어야 하니까."),
        TURN_STAIR_ADMIT_END(Cut.TURN_STAIR_ADMIT, "민우는 지시를 듣고 보따리 곁에 멈췄다. 위쪽 마당에서 짐을 수레에 싣는다는 사실을 확인했다. 아직 마당으로 나가거나 사람을 구한 것은 아니다."),
        TURN_STAIR_DENY(Cut.TURN_STAIR_BLOCK, "민우에게 나무패가 없다는 것을 확인한 남자는 고개를 저었다. 나무패 없이 올라오지 말라고 했다."),
        TURN_STAIR_DENY_END(Cut.TURN_STAIR_DOWN, "민우는 계단 아래로 물러나 왼쪽 방문 쪽 통로로 돌아갔다. 남자가 민우의 얼굴을 보았으니 다시 올라갈 때는 조심해야 한다."),
        TURN_STAIR_BACK_END(Cut.TURN_STAIR_DOWN, "민우는 계단 쪽에 모습을 드러내지 않고 기둥을 끼고 왼쪽 방문이 있는 통로로 돌아갔다. 위쪽 짐방에 들어갈 기회는 놓쳤다."),
        TURN_STAIR_LATE_END(Cut.TURN_STAIR_DOWN, "남자가 짐방으로 돌아간 뒤 민우는 계단 아래 벽에서 왼쪽 방문 쪽으로 조심히 물러났다. 이번에는 검문을 받지 않았다."),
        TURN_CELL_PEEK(Cut.LEAD_CELL_EMPTY, "민우는 기둥 뒤에서 닫힌 방문을 다시 지켜보았다. 잠시 뒤 물동이를 갖다 주었던 남자의 발소리가 가까워졌다."),
        TURN_CELL_BACK(Cut.LEAD_CELL_FOLLOW, "옆방에 들어갔던 남자가 다시 나왔다. 민우는 그를 따라 왼쪽 방문이 있는 통로의 기둥 뒤까지 되돌아왔다."),
        TURN_CELL_LATE(Cut.LEAD_CELL_EMPTY, "민우는 기둥 뒤에서 기다렸다. 큰 통로 쪽 발소리가 들리더니 남자가 다시 방문 쪽으로 오는 소리가 들렸다."),
        TURN_CELL_MOVE(Cut.TURN_CELL_MOVE, "남자가 방문과 안쪽 쇠창살 문을 열었다. 두 남자가 걸어 나왔는데, 갈색 옷 남자가 회색빛 옷 남자의 팔을 부축하고 있었다. 열쇠를 가진 남자는 두 남자가 나오기를 기다렸다."),
        TURN_CELL_PICK(Cut.TURN_CELL_MOVE, "두 사람이 어디로 끌려가는지 따라가면 열린 방을 놓친다. 반대로 비어 있는 방에 들어가면 안쪽 구조를 확인할 수 있지만 두 사람은 멀어진다."),
        TURN_CELL_FOLLOW(Cut.TURN_CELL_FOLLOW, "민우는 셋이 통로를 따라 움직이는 것을 보고 거리를 두고 뒤따랐다. 부축받는 남자는 걸음이 느렸다."),
        TURN_CELL_FOLLOW_END(Cut.TURN_CELL_FOLLOW, "세 사람이 통로 안쪽을 향해 갔다. 민우는 두 남자를 놓치지 않으려고 걸음을 옮겼다. 아직 신원이나 최종 목적지는 확인하지 못했다."),
        TURN_CELL_INSPECT(Cut.TURN_CELL_ROOM, "셋이 멀어지자 민우는 열린 방문으로 들어갔다. 안쪽에는 쇠창살 문 하나와 벽을 따라 놓인 긴 의자, 탁자 위 물동이가 있었다. 쇠창살 안쪽에는 남은 사람이 보이지 않았다."),
        TURN_CELL_INSPECT_END(Cut.TURN_CELL_ROOM, "민우는 방 안의 구조를 기억했다. 남자가 돌아오기 전에 문 밖으로 물러나야 한다. 두 사람이 향한 방향은 알지만 뒤따라가지는 못했다."),
        TURN_CELL_LATE_END(Cut.TURN_CELL_LOCK, "민우가 망설이는 사이 끌려가던 두 남자는 통로 너머로 멀어졌다. 열쇠를 가진 남자가 홀로 돌아와 방문을 다시 잠갔다. 민우는 기둥 뒤에 남았다.");
        final Cut cut; final Speaker speaker; final Expression expression; final String dialogue;
        ChapterThreeTurn(Cut cut, String dialogue) {
            this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue);
        }
        ChapterThreeTurn(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut = cut; this.speaker = speaker; this.expression = expression; this.dialogue = dialogue;
        }
    }

    private enum ChapterThreeTransfer {
        TRANSFER_CART_FOLLOW(Cut.TURN_CART_FOLLOW, "민우는 보따리 두 개를 실은 수레와 등불을 따라 골목 굽이를 돌았다. 앞쪽에 담으로 둘러싸인 마당이 나타났다."),
        TRANSFER_CART_PEEK(Cut.TURN_CART_CLOSED, "민우는 닫힌 창고 뒷문에서 물러났다. 수레가 향한 곳은 놓쳤지만, 골목 너머에서 바퀴가 덜컹거리는 소리가 들렸다. 소리가 난 쪽으로 걸음을 옮겼다."),
        TRANSFER_CART_LATE(Cut.TURN_CART_CLOSED, "민우는 뒷마당 입구를 떠나 바퀴 소리가 나는 골목으로 걸어갔다. 어떤 수레인지 확인하려고 모퉁이를 돌았다."),
        TRANSFER_CART_YARD(Cut.TRANSFER_CART_YARD, "골목 굽이 너머 마당에 아까 본 수레와 보따리 두 개가 있었다. 회색 옷 수레꾼은 수레를 멈춰 보따리 두 개를 그대로 실어 둔 채, 가까운 보따리의 매듭을 풀기 시작했다. 등불 든 남자는 오른쪽 문으로 향했다."),
        TRANSFER_CART_PICK(Cut.TRANSFER_CART_YARD, "지금 남으면 보따리 안을 볼 수 있지만 등불 든 남자를 놓친다. 반대로 남자를 따라가면 마당에서 어디로 이어지는지 확인할 수 있지만 보따리를 풀 때 볼 수 없다."),
        TRANSFER_CART_CONTENT(Cut.TRANSFER_CART_CLOTHES, "민우는 마당 입구에 남았다. 수레꾼이 수레 위에서 펼친 보따리 안에는 접힌 겉옷 여러 벌과 신발 두 켤레가 있었다. 옷과 신발이 누구 것인지는 알 수 없었다."),
        TRANSFER_CART_CONTENT_END(Cut.TRANSFER_CART_CLOTHES, "민우는 수레꾼이 천을 여미기 전에 담 뒤로 물러날 준비를 했다. 짐의 일부가 옷과 신발이라는 사실을 기억했다. 등불 든 남자가 간 곳은 확인하지 못했다."),
        TRANSFER_CART_GATE(Cut.TRANSFER_CART_GATE, "민우는 담을 따라 걸어 등불 든 남자를 쫓았다. 남자가 오른쪽 나무문을 지나자 뒤로 좁은 골목이 이어져 있는 것이 보였다."),
        TRANSFER_CART_GATE_END(Cut.TRANSFER_CART_GATE, "민우는 문 밖에 멈췄다. 마당의 옆문에서 이어지는 길을 확인했지만 안쪽 짐의 정체는 확인하지 못했다. 아직 남자의 목적지에 도착하지 않았다."),
        TRANSFER_CART_LATE_END(Cut.TRANSFER_CART_EMPTY, "망설이는 사이 일꾼들이 짐을 창고로 들이고 문을 닫았다. 등불도 옆문 너머로 사라졌다. 민우는 비어 있는 수레가 남은 마당 입구에 머물렀다."),
        TRANSFER_NOTE_REPORT(Cut.LEAD_GUARD_EMPTY, "기다리는 동안 초소 앞에 교대 경비가 오는 기색은 없었다. 민우는 사복 남자가 큰길을 따라 지나가는 것을 보고 굽이 쪽까지 걸어갔다."),
        TRANSFER_NOTE_FOLLOW(Cut.TURN_GUARD_FOLLOW, "민우는 접힌 종이를 받았던 사복 남자의 뒤를 따라 큰길 굽이를 돌았다. 남자는 외투자락을 정리하느라 잠깐 멈췄다."),
        TRANSFER_NOTE_LATE(Cut.LEAD_GUARD_EMPTY, "민우는 초소 맞은편을 떠나 큰길을 따라 굽이를 돌았다. 길 앞쪽에서 사복 남자가 옷자락을 정리하며 멈춰 있는 모습이 보였다."),
        TRANSFER_NOTE_FALL(Cut.TRANSFER_NOTE_FALL, "사복 남자가 다시 걷자 옷자락에서 작은 접힌 종이가 떨어졌다. 남자는 알아차리지 못하고 걸어갔고 빗물은 종이 쪽으로 흘러들고 있었다."),
        TRANSFER_NOTE_PICK(Cut.TRANSFER_NOTE_FALL, "종이를 지금 줍고 처마 아래에서 펼치면 내용을 확인할 수 있다. 그동안 남자는 멀어진다. 남자를 따라가면 종이는 빗물에 젖어 글씨를 읽기 어려워진다."),
        TRANSFER_NOTE_READ(Cut.TRANSFER_NOTE_READ, "민우는 종이를 주워 가까운 처마 밑의 돌턱에 펼쳤다. 먹이 번지기 전에 짧은 문구를 읽었다. 새벽 종 전, 윗마당에서 인수. 무엇을 인수하는지는 적혀 있지 않았다."),
        TRANSFER_NOTE_READ_END(Cut.TRANSFER_NOTE_READ, "종이 가장자리가 젖어 먹이 번지기 시작했다. 민우는 읽은 문구를 기억하고 종이는 돌턱에 두었다. 사복 남자가 들어간 곳은 보지 못했다."),
        TRANSFER_NOTE_DOOR(Cut.TRANSFER_NOTE_DOOR, "민우는 종이를 두고 남자를 따라갔다. 남자는 큰길 왼쪽에 있는 작은 나무문을 지나 안쪽 통로로 들어갔다. 문은 잠시 열린 채였다."),
        TRANSFER_NOTE_DOOR_END(Cut.TRANSFER_NOTE_DOOR, "민우는 문 밖에서 위치를 기억했다. 종이 내용을 읽지는 못했다. 남자가 만나는 사람이 누구인지도 아직 모른다."),
        TRANSFER_NOTE_LATE_END(Cut.TRANSFER_NOTE_EMPTY, "망설이는 사이 남자가 큰길 너머로 사라졌다. 종이는 빗물에 완전히 젖어 먹이 번져 있었다. 민우는 굽이 근처에 남았다."),
        TRANSFER_STAIR_ADMITTED(Cut.TURN_STAIR_ADMIT, "짐꾼에게 지시한 남자가 방 안쪽으로 고개를 돌렸다. 민우는 보따리를 건드리지 않고 들어왔던 문으로 조용히 나와 계단을 내려갔다."),
        TRANSFER_STAIR_REJOIN(Cut.TURN_STAIR_DOWN, "민우는 계단 아래 기둥 쪽에 돌아왔다. 왼쪽 방문 쪽 통로까지 걸어갔다."),
        TRANSFER_STAIR_DENIED(Cut.TURN_STAIR_DOWN, "계단 위 남자에게 얼굴을 보인 민우는 다시 계단 쪽으로 가지 않았다. 왼쪽 방문을 지나 옆 작업 통로가 있는 모서리까지 조심스럽게 움직였다."),
        TRANSFER_STAIR_BACK(Cut.TURN_STAIR_DOWN, "민우는 왼쪽 방문이 있는 통로에서 그 문을 지나 옆 작업 통로가 있는 모서리로 갔다."),
        TRANSFER_STAIR_LATE(Cut.TURN_STAIR_DOWN, "민우는 짐방으로 올라가지 않고 아래 통로를 따라 왼쪽 방문을 지나쳤다. 옆으로 이어지는 작업 통로에 인기척이 들렸다."),
        TRANSFER_OFFICE_OPEN(Cut.TRANSFER_OFFICE_OPEN, "민우는 모서리를 돌아 옆 작업 통로를 살폈다. 오른쪽 작은 방에서 나무 상자를 든 일꾼이 나왔다. 방 안에 종이가 펼쳐진 책상이 보였고 일꾼은 문을 열어 둔 채 통로 안쪽으로 걸었다."),
        TRANSFER_OFFICE_PICK(Cut.TRANSFER_OFFICE_OPEN, "일꾼을 쫓으면 이 작업 통로가 어디로 이어지는지 볼 수 있다. 지금 열린 방에 들어가면 기록을 살필 수 있지만 일꾼과 멀어지고, 누군가 돌아올 수도 있다."),
        TRANSFER_OFFICE_FOLLOW(Cut.TRANSFER_OFFICE_STAIR, "민우는 일꾼을 따라 작업 통로 안쪽으로 움직였다. 옆 통로 끝에는 위로 올라가는 짧은 돌계단이 있었고, 계단 위 열린 네모난 입구로 희미한 바깥 빛이 들어왔다."),
        TRANSFER_OFFICE_FOLLOW_END(Cut.TRANSFER_OFFICE_STAIR, "민우는 계단 아래에 멈췄다. 이 옆 통로에도 지상 쪽으로 이어질 만한 길이 있다는 것을 알았다. 아직 밖으로 나가거나 마당을 본 것은 아니다."),
        TRANSFER_OFFICE_READ(Cut.TRANSFER_OFFICE_RECORD, "일꾼이 멀어지자 민우는 열린 작은 방으로 들어갔다. 책상 위 펼쳐진 장부에는 여러 줄의 수량 표시가 있었고, 묶음마다 빗금이 그어져 있었다. 사람의 이름은 보이지 않았다."),
        TRANSFER_OFFICE_READ_END(Cut.TRANSFER_OFFICE_RECORD, "민우는 표시를 기억했다. 무엇의 수량인지, 빗금은 무엇을 뜻하는지 아직 알 수 없다. 일꾼은 이미 멀어졌고 민우는 방 입구로 물러날 준비를 했다."),
        TRANSFER_OFFICE_LATE_END(Cut.TRANSFER_OFFICE_CLOSED, "망설이는 사이 일꾼이 통로 너머로 사라졌다. 다른 일꾼이 작은 방의 문을 닫고 떠났다. 민우는 기둥 뒤에 남았다."),
        TRANSFER_ESCORT_FOLLOW(Cut.TURN_CELL_FOLLOW, "민우는 두 남자를 데리고 가는 열쇠 든 남자의 뒤를 따랐다. 세 사람은 계단에 이르기 전에 오른쪽 옆 통로로 꺾었다."),
        TRANSFER_ESCORT_INSPECT(Cut.TURN_CELL_ROOM, "민우는 방 밖으로 물러나 기둥 뒤에 숨었다. 잠시 뒤 열쇠 든 남자가 돌아와 방문을 잠근 뒤 옆 통로로 걸어갔다. 민우는 그쪽으로 따라갔다."),
        TRANSFER_ESCORT_LATE(Cut.TURN_CELL_LOCK, "방을 잠근 남자가 기둥을 지나 계단 가까운 오른쪽 옆 통로로 걸어갔다. 민우는 거리를 두고 다시 뒤를 따랐다."),
        TRANSFER_ESCORT_PAUSE(Cut.TRANSFER_ESCORT_PAUSE, "옆 통로 끝 넓어진 곳에서 아까 나온 두 남자가 걸음을 멈추고 있었다. 열쇠 든 남자는 앞쪽의 큰 나무문을 두드리러 먼저 갔다. 오른쪽에는 문이 열려 있는 작은 창고 입구가 있었다. 입구 너머로 방이 안쪽 깊이 이어져 있었지만 복도에서는 그 안쪽이 가려져 보이지 않았다."),
        TRANSFER_ESCORT_WHISPER(Cut.TRANSFER_ESCORT_WHISPER, "갈색 옷 남자가 노인을 오른쪽 작은 창고 입구 쪽으로 돌려 세웠다. 민우가 모서리 가까이 다가가자 남자는 민우를 발견하고 뒤돌아 아주 작게 속삭였다."),
        TRANSFER_ESCORT_REQUEST(Cut.TRANSFER_ESCORT_WHISPER, Speaker.TRANSFER_CAPTIVE, Expression.TENSE, "이분은 더 걸으면 쓰러질 겁니다. 저 작은 창고 안에 좀 숨겨 주시겠습니까? 저는 앞쪽으로 가서 시간을 벌겠습니다."),
        TRANSFER_ESCORT_PICK(Cut.TRANSFER_ESCORT_WHISPER, "지금 노인을 작은 창고 안쪽으로 부축하면 잠시 숨어 쉴 수 있지만 열쇠 든 남자가 데려가려던 곳은 놓친다. 계속 지켜보면 행선지를 확인할 기회는 남지만 노인을 돕지는 못한다."),
        TRANSFER_ESCORT_AID(Cut.TRANSFER_ESCORT_REST, "열쇠 든 남자가 나무문 쪽을 보는 사이 민우는 노인의 팔을 부축해 옆 창고로 들어갔다. 안쪽 벽을 따라 놓인 긴 나무 의자에 노인을 앉혔다. 문을 조금 당겨 복도에서 안쪽이 보이지 않게 했다. 갈색 옷 남자는 혼자 문 쪽으로 걸어가 주의를 끌었다."),
        TRANSFER_ESCORT_AID_END(Cut.TRANSFER_ESCORT_REST, "노인은 숨을 고르고 있다. 민우는 창고 안쪽에 남았다. 아직 밖으로 나간 것도, 노인이 안전해진 것도 아니다. 갈색 옷 남자가 어떻게 되었는지는 보이지 않는다."),
        TRANSFER_ESCORT_GATE(Cut.TRANSFER_ESCORT_GATE, "민우는 지금은 모습을 드러내지 않기로 했다. 갈색 옷 남자가 다시 노인을 부축했고, 문이 열리자 열쇠 든 남자가 둘을 안쪽으로 데려갔다."),
        TRANSFER_ESCORT_GATE_END(Cut.TRANSFER_ESCORT_GATE, "민우는 세 사람이 들어간 문의 위치를 기억하며 문 바깥쪽 벽으로 움직였다. 두 사람을 구한 것은 아니다. 문 안쪽이 어디로 이어지는지도 아직 알 수 없다."),
        TRANSFER_ESCORT_LATE_END(Cut.TRANSFER_ESCORT_EMPTY, "민우가 망설이는 사이 세 사람이 문 너머로 사라지고 문이 닫혔다. 민우는 멀리 모서리 뒤에 남았다. 노인을 돕지 못했고 뒤따라갈 기회도 놓쳤다.");
        final Cut cut; final Speaker speaker; final Expression expression; final String dialogue;
        ChapterThreeTransfer(Cut cut, String dialogue) {
            this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue);
        }
        ChapterThreeTransfer(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut = cut; this.speaker = speaker; this.expression = expression; this.dialogue = dialogue;
        }
    }

    private enum ChapterThreeDepart {
        DEPART_CART_CONTENT(Cut.TRANSFER_CART_CLOTHES, "민우는 천을 여미는 수레꾼에게 들키지 않도록 마당 입구에서 담 바깥으로 물러났다. 입구 가까운 골목 모퉁이까지 걸었다."),
        DEPART_CART_GATE(Cut.TRANSFER_CART_GATE, "민우는 옆문 안으로 무리하게 들어가지 않았다. 등불 든 남자가 문 너머를 확인하고 돌아오는 것을 보자 담을 따라 왔던 마당 입구로 되돌아갔다."),
        DEPART_CART_LATE(Cut.TRANSFER_CART_EMPTY, "등불이 사라지고 수레만 남은 마당에서 민우는 입구 밖 골목 모퉁이로 물러났다. 잠시 기다리자 안쪽에서 말소리가 들렸다."),
        DEPART_CART_MEET(Cut.DEPART_CART_FORK, "마당 입구에서 수레꾼과 등불 든 남자가 함께 나왔다. 두 사람은 민우가 있는 모퉁이를 지나 넓은 삼거리에 멈췄다. 빗소리 사이로 등불 든 남자의 말이 들렸다."),
        DEPART_CART_ORDER(Cut.DEPART_CART_FORK, Speaker.DEPART_LANTERN, Expression.NEUTRAL, "짐은 나중에 옮겨. 오늘 올라올 사람들을 먼저 준비해야 하니까."),
        DEPART_CART_PICK(Cut.DEPART_CART_FORK, "수레꾼은 삼거리 건너 오른쪽 문 쪽을, 등불 든 남자는 왼쪽 초소 쪽을 바라보았다. 민우는 둘 가운데 하나만 따라갈 수 있다. 누구를 준비한다는 말인지는 아직 알 수 없다."),
        DEPART_CART_WORKER(Cut.DEPART_CART_WORKER, "수레를 두고 삼거리를 건너 오른쪽 열린 문 쪽으로 가는 수레꾼을 민우가 뒤따랐다."),
        DEPART_CART_WORKER_END(Cut.DEPART_CART_WORKER, "오른쪽 길의 나무문이 열려 있었다. 민우는 수레꾼이 그쪽으로 가는 것을 보고 길가에 멈췄다. 아직 문 안에 누가 있는지는 확인하지 못했다."),
        DEPART_CART_LANTERN(Cut.DEPART_CART_LANTERN, "민우는 삼거리 건너 왼쪽의 작은 길목 초소로 향하는 등불 든 남자를 따라갔다."),
        DEPART_CART_LANTERN_END(Cut.DEPART_CART_LANTERN, "남자는 초소가 보이는 쪽으로 멀어졌다. 민우는 아직 경비에게 다가가거나 남자의 목적을 확인하지 않았다."),
        DEPART_CART_LATE_END(Cut.DEPART_CART_EMPTY, "망설이는 사이 두 사람이 서로 다른 골목으로 사라졌다. 민우는 갈림길에 남았다. 사람을 먼저 준비한다는 말은 들었지만 어디에 있는 사람인지 모른다."),
        DEPART_NOTE_READ(Cut.TRANSFER_NOTE_READ, "민우는 젖은 종이를 처마 밑에 그대로 두고 큰길 굽이를 따라 걸었다. 종이에 적힌 장소를 찾을 방법이 필요했다."),
        DEPART_NOTE_DOOR(Cut.TRANSFER_NOTE_DOOR, "민우는 사복 남자가 들어간 작은 문 밖에서 물러났다. 안쪽이 보이지 않아 일단 큰길을 따라 굽이 너머로 향했다."),
        DEPART_NOTE_LATE(Cut.TRANSFER_NOTE_EMPTY, "민우는 글씨가 번져 버린 종이를 두고 비어 있는 큰길을 따라 굽이 너머로 걸어갔다."),
        DEPART_NOTE_MEET(Cut.DEPART_NOTE_WITNESS, "굽이를 돌자 짙은 푸른 옷의 남자가 상인 앞을 지나며 연신 뒤를 살폈다. 이 밤에 누군가를 피하는 듯한 모습에 민우는 발걸음을 늦췄다. 상인은 가게 안으로 들어갈 채비를 하고 있었다."),
        DEPART_NOTE_PICK(Cut.DEPART_NOTE_WITNESS, "상인에게 길을 물으면 주변 상황을 알아볼 수 있지만 그 사이 푸른 옷 남자를 놓친다. 푸른 옷 남자를 따라가면 어디로 향하는지 확인할 수 있지만 상인은 가게 안으로 들어가려 한다."),
        DEPART_NOTE_ASK(Cut.DEPART_NOTE_ASK, "민우는 처마 밑으로 다가가 상인에게 물었다."),
        DEPART_NOTE_QUESTION(Cut.DEPART_NOTE_ASK, Speaker.MINU, Expression.NEUTRAL, "밤중에 이쪽 길을 지나는 사람이 많았습니까?"),
        DEPART_NOTE_REPLY(Cut.DEPART_NOTE_ASK, Speaker.DEPART_SHOPKEEPER, Expression.NEUTRAL, "밤새 사람들이 큰길 끝 마당 쪽으로 갔소. 무슨 일인지는 나도 모르겠소. 경비에게 알릴 거라면 반대편 큰길로 가 보시오."),
        DEPART_NOTE_ASK_END(Cut.DEPART_NOTE_ASK, "민우는 상인이 알려 준 두 방향을 기억했다. 마당을 향한 사람들이 누구인지, 경비를 믿어도 되는지는 아직 알 수 없다."),
        DEPART_NOTE_FOLLOW(Cut.DEPART_NOTE_FOLLOW, "민우는 말을 걸지 않고 푸른 옷 남자를 따라 큰길을 걸었다. 앞쪽에 열린 나무문과 그 너머 마당이 보였다."),
        DEPART_NOTE_FOLLOW_END(Cut.DEPART_NOTE_FOLLOW, "푸른 옷 남자가 문 가까이 다가가자 민우는 거리를 두고 멈췄다. 새로 확인한 마당 입구의 위치를 기억했다. 안에서 어떤 일이 벌어지는지는 모른다."),
        DEPART_NOTE_LATE_END(Cut.DEPART_NOTE_EMPTY, "상인이 가게 안쪽으로 들어가고 푸른 옷 남자도 멀어졌다. 민우는 굽이를 지난 빈 큰길에 남았다. 어느 쪽으로 가야 할지 새 단서는 얻지 못했다."),
        DEPART_OFFICE_FOLLOW(Cut.TRANSFER_OFFICE_STAIR, "민우는 계단 아래에서 상자를 든 일꾼이 올라가는 모습을 지켜보았다. 계단 위로 바깥의 푸른 빛이 보였다."),
        DEPART_OFFICE_READ(Cut.TRANSFER_OFFICE_RECORD, "민우는 기록방 밖으로 물러나 오른쪽 작업 통로를 따라 조심히 걸었다. 앞쪽에서 상자를 든 일꾼이 계단을 오르는 모습이 새로 보였다."),
        DEPART_OFFICE_LATE(Cut.TRANSFER_OFFICE_CLOSED, "문이 닫힌 기록방 앞을 피해 민우는 기둥 뒤에서 통로 안쪽으로 걸었다. 상자를 든 일꾼이 앞쪽 계단을 오르는 모습이 다시 눈에 들어왔다."),
        DEPART_OFFICE_MEET(Cut.DEPART_OFFICE_FORK, "민우는 계단 앞의 넓고 평평한 공간까지 몇 걸음 물러섰다. 정면은 바깥으로 올라가는 돌계단이었고, 계단에 이르기 전 왼쪽 벽에는 직각으로 꺾이는 별도의 통로가 있었다. 그쪽에서 누군가 낮게 말하는 소리가 났다. “여기서 기다리십시오. 곧 부르러 옵니다.”"),
        DEPART_OFFICE_PICK(Cut.DEPART_OFFICE_FORK, "계단 위가 닫히기 전에 올라가면 새로운 출구를 확인할 수 있다. 옆 통로로 가면 목소리의 주인을 확인할 기회가 있지만 바깥으로 나가는 문이 닫힐 수 있다."),
        DEPART_OFFICE_UP(Cut.DEPART_OFFICE_UP, "민우는 일꾼이 사라진 뒤 돌계단을 조심스럽게 올라갔다. 위쪽 열린 문 너머로 빗속 마당이 보였다."),
        DEPART_OFFICE_UP_END(Cut.DEPART_OFFICE_UP, "민우는 문턱까지 몇 계단을 남겨 두고 멈췄다. 밖으로 나갈 수 있는 길과 마당을 확인했다. 아직 마당으로 들어가거나 목소리의 주인을 알아낸 것은 아니다."),
        DEPART_OFFICE_SIDE(Cut.DEPART_OFFICE_SIDE, "민우는 계단을 오르지 않고 평평한 공간에서 왼쪽으로 돌았다. 통로를 따라 걸으니 끝쪽의 열린 방과 탁자가 보였다. 목소리는 그 너머에서 들린 듯했다."),
        DEPART_OFFICE_SIDE_END(Cut.DEPART_OFFICE_SIDE, "민우는 방 안쪽을 살피기 위해 입구 가까이에서 멈췄다. 목소리의 주인은 아직 보이지 않았다. 계단 위 마당이 어떤 곳인지는 직접 확인하지 못했다."),
        DEPART_OFFICE_LATE_END(Cut.DEPART_OFFICE_SHUT, "일꾼이 올라간 뒤 계단 위 문이 닫혔다. 옆 통로의 말소리도 사라졌다. 민우는 아래에 남았다."),
        DEPART_ELDER_START(Cut.DEPART_ESCORT_ELDER, "창고 안에서 노인의 숨이 조금 고르게 돌아왔다. 멀리 큰 문 쪽에서 문이 닫히는 소리가 들렸다. 민우는 낮은 목소리로 어떻게 여기 오게 됐는지 물었다."),
        DEPART_ELDER_TELL(Cut.DEPART_ESCORT_ELDER, Speaker.DEPART_ELDER, Expression.SAD, "잡혀 온 뒤 내 이름을 물었소. 그 뒤로 자꾸 다른 이름으로 부르더군. 난 그런 사람이 아니오."),
        DEPART_ELDER_PICK(Cut.DEPART_ESCORT_ELDER, "노인은 잠깐 쉬었지만 아직 혼자 걷기 힘들어 보였다. 지금 부축해 왔던 통로 쪽으로 물러날 수도 있고, 이곳에 조금 더 숨으며 다른 사람들에 대해 물을 수도 있다. 시간이 지나면 복도에 사람이 돌아올 수 있다."),
        DEPART_ELDER_MOVE(Cut.DEPART_ELDER_STANDING, "민우는 문 틈으로 복도가 비어 있는 것을 확인하고 노인의 팔을 받쳐 일으켰다. 노인은 입구까지 천천히 걸어와 문설주를 짚었다."),
        DEPART_ELDER_MOVE_END(Cut.DEPART_ELDER_STANDING, "노인은 문설주를 짚은 채 숨을 골랐다. 민우는 곁에서 노인의 팔을 받쳐 왔던 옆 통로로 돌아갈 준비를 했다."),
        DEPART_ELDER_LISTEN(Cut.DEPART_ESCORT_ELDER, "민우는 노인 곁에 남아 아까 큰 문 너머에서 다른 사람을 본 적이 있는지 물었다."),
        DEPART_ELDER_REPLY(Cut.DEPART_ESCORT_ELDER, Speaker.DEPART_ELDER, Expression.TENSE, "문 앞에서 여러 사람의 말소리를 들었소. 안으로 들어가진 못했으니 누군지는 모르겠소."),
        DEPART_ELDER_LISTEN_END(Cut.DEPART_ESCORT_ELDER, "민우는 노인의 말을 기억했다. 창고 안에 노인과 함께 머문다. 갈색 옷 남자의 행방은 아직 확인하지 못했다."),
        DEPART_ELDER_LATE_END(Cut.DEPART_ESCORT_ELDER, "복도에서 발소리가 들리자 민우는 노인 곁에 몸을 낮춘 채 기다렸다. 창고 문은 조금 닫혀 있다. 아직 옮길 기회가 없다."),
        DEPART_GATE_WAIT(Cut.TRANSFER_ESCORT_GATE, "민우는 큰 문 가까운 벽에서 기다렸다. 문 안쪽 발소리가 멀어지고 잠시 뒤 열쇠 든 남자가 혼자 돌아왔다."),
        DEPART_GATE_LATE(Cut.TRANSFER_ESCORT_EMPTY, "민우는 모서리 뒤에서 닫힌 큰 문을 살폈다. 잠시 뒤 문이 다시 열리고 열쇠 든 남자가 혼자 모습을 드러냈다."),
        DEPART_GATE_KEEPER(Cut.DEPART_ESCORT_KEEPER, "민우는 기둥 뒤로 물러나 몸을 숨겼다. 열쇠 든 남자는 열린 문을 등지고 아까 왔던 통로 쪽으로 걸어갔다. 그가 지나가자 발소리가 차츰 멀어졌다."),
        DEPART_GATE_PICK(Cut.DEPART_ESCORT_PASS, "큰 문이 잠시 열린 채 남았다. 지금 들어가면 두 남자가 향했던 통로를 확인할 수 있지만 안에서 다른 사람과 마주칠 수 있다. 왔던 길로 되돌아가면 위험을 줄일 수 있지만 문이 닫히기 전에 안쪽을 확인할 기회는 놓친다."),
        DEPART_GATE_ENTER(Cut.DEPART_ESCORT_PASS, "민우는 먼 쪽 발소리가 사라지기를 기다렸다가 열린 문으로 다가갔다. 문턱에 들어서자 나무 기둥이 이어지는 긴 통로가 나타났다."),
        DEPART_GATE_ENTER_END(Cut.ESCORT_GATE_INSIDE, "민우는 문턱을 막 넘어선 곳에서 통로를 살폈다. 등불 너머로 길이 이어졌지만 두 남자의 모습은 보이지 않았다."),
        DEPART_GATE_BACK(Cut.DEPART_ESCORT_RETREAT, "민우는 안으로 들어가지 않고 열쇠 든 남자의 발소리가 멀어지기를 기다렸다. 뒤쪽에서 큰 문이 닫히는 소리가 났다. 모서리로 물러나 왔던 옆 통로로 되돌아갈 준비를 했다."),
        DEPART_GATE_BACK_END(Cut.DEPART_ESCORT_RETREAT, "민우는 아직 큰 문 바깥쪽에 있다. 두 남자가 어디로 갔는지는 확인하지 못했지만 경비와 마주치지 않고 물러날 기회가 남았다."),
        DEPART_GATE_LATE_END(Cut.TRANSFER_ESCORT_EMPTY, "잠시 뒤 안쪽에서 누군가 큰 문을 닫았다. 민우는 기둥 뒤에 남았다. 이번에도 안쪽 통로는 확인할 수 없었다.");
        final Cut cut; final Speaker speaker; final Expression expression; final String dialogue;
        ChapterThreeDepart(Cut cut, String dialogue) { this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue); }
        ChapterThreeDepart(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut=cut; this.speaker=speaker; this.expression=expression; this.dialogue=dialogue;
        }
    }

    private enum ChapterThreeFinale {
        FINALE_CART_WORKER(Cut.DEPART_CART_WORKER, "민우는 수레꾼이 오른쪽 문 안으로 사라지는 것을 보고 길가에 멈췄다. 잠시 뒤 문 앞에서 큰 목소리가 들렸다."),
        FINALE_CART_LANTERN(Cut.DEPART_CART_LANTERN, "민우는 왼쪽 초소 근처에서 등불 든 남자를 놓치지 않으려 지켜보고 있었다. 삼거리 건너 오른쪽 문 앞에서 큰 목소리가 들리자 몸을 돌렸다."),
        FINALE_CART_LATE(Cut.DEPART_CART_EMPTY, "민우는 비어 있는 삼거리에서 잠시 주변을 살폈다. 오른쪽 문 가까이에서 큰 목소리가 들리자 그쪽으로 몇 걸음 다가갔다."),
        FINALE_CART_MEET(Cut.FINALE_CART_MEET, "회갈색 옷 남자가 오른쪽 문 밖으로 나오려 하자 아까 본 수레꾼이 뒤따라 나와 그의 팔을 붙잡았다. 수레꾼은 남자를 다시 문 안으로 데려가려 했다. 왼쪽 초소의 경비는 아직 자리에 있었다."),
        FINALE_CART_PLEA(Cut.FINALE_CART_MEET, Speaker.FINALE_CART_CIVILIAN, Expression.TENSE, "제발 집에 보내 주시오. 이러려고 따라온 게 아니란 말이오."),
        FINALE_CART_PICK(Cut.FINALE_CART_MEET, "두 사람이 문 안으로 들어가려 한다. 왼쪽 초소의 경비에게 알리면 당장 도움을 구할 수 있지만 두 사람을 따라갈 기회를 놓친다. 직접 쫓아가면 행선지를 확인할 수 있지만 경비의 도움 없이 막기는 어렵다."),
        FINALE_CART_AID(Cut.FINALE_CART_GUARD, "민우는 왼쪽 초소로 가서 오른쪽 문 앞에서 본 일을 경비에게 알렸다. 남자가 집에 보내 달라고 했다는 말도 전했다."),
        FINALE_CART_GUARD(Cut.FINALE_CART_GUARD, Speaker.FINALE_FORK_GUARD, Expression.NEUTRAL, "그 문 안에 무슨 일이 있는지 나도 모르네. 다른 대원에게 알려야겠어. 내가 지금 자리를 비우긴 어려우니 잠깐 기다리게."),
        FINALE_CART_AID_END(Cut.FINALE_CART_GUARD, "민우는 도움을 청했지만 경비가 실제로 움직이는 것은 아직 보지 못했다. 두 사람이 문 안으로 사라졌으니 먼저 사람을 구할 방법을 찾기로 한다."),
        FINALE_CART_TRACE(Cut.FINALE_CART_TRACE, "민우는 오른쪽 문으로 향하는 두 남자를 놓치지 않으려 거리를 두고 따라갔다. 붙잡힌 듯한 남자는 여전히 걸음을 망설이고 있었다."),
        FINALE_CART_TRACE_END(Cut.FINALE_CART_TRACE, "민우는 문턱 앞에 멈췄다. 경비에게 알리는 대신 수레꾼이 그 남자를 어디로 데려가는지 알아보기로 했다."),
        FINALE_CART_LATE_END(Cut.FINALE_CART_EMPTY, "망설이는 사이 두 사람이 열린 문 너머로 멀어졌다. 민우는 삼거리에 남았다. 직접 쫓을 기회를 놓쳤으니 이제 사람을 구할 도움부터 찾아야 한다."),
        FINALE_NOTE_ASK(Cut.DEPART_NOTE_ASK, "민우는 상인이 알려 준 큰길 끝의 마당 쪽으로 걸었다. 굽이 너머에 열린 나무 출입구가 나타났다."),
        FINALE_NOTE_FOLLOW(Cut.DEPART_NOTE_FOLLOW, "민우는 푸른 옷 남자가 마당 출입구로 다가가는 것을 보며 조금 더 걸었다. 그때 문 옆에 다른 사람이 나타났다."),
        FINALE_NOTE_LATE(Cut.DEPART_NOTE_EMPTY, "민우는 비어 있는 큰길을 계속 걸었다. 앞쪽에 열린 나무 출입구가 나타났고 그쪽으로 걷는 푸른 옷 남자가 다시 눈에 들어왔다."),
        FINALE_NOTE_MEET(Cut.FINALE_NOTE_MEET, "푸른 옷 남자가 출입구 쪽으로 걸어가던 때, 가까운 처마 기둥 뒤에서 연갈색 옷의 젊은 남자가 모습을 드러냈다. 그는 민우를 보고 작은 목소리로 말을 걸었다."),
        FINALE_NOTE_TELL(Cut.FINALE_NOTE_TALK, Speaker.FINALE_ROAD_WITNESS, Expression.TENSE, "저 안에서 제 이름을 말했는데도 다른 이름을 외우라고 했어요. 문이 열린 틈에 빠져나왔습니다. 더 안으로 들어가면 위험해요."),
        FINALE_NOTE_PICK(Cut.FINALE_NOTE_TALK, "남자는 겁에 질려 있지만 스스로 걸을 수 있다. 함께 경비를 찾으면 방금 들은 이야기를 직접 전할 수 있지만 푸른 옷 남자를 놓친다. 남자는 가까운 처마 안쪽에 잠시 머물 수도 있다. 푸른 옷 남자를 따라가면 마당 안쪽을 확인할 기회가 있지만 그를 혼자 두게 된다."),
        FINALE_NOTE_AID(Cut.FINALE_NOTE_AID, "민우는 젊은 남자에게 함께 왔던 큰길로 돌아가 도움을 구하자고 했다. 남자는 고개를 끄덕이고 길을 따라 걷기 시작했다."),
        FINALE_NOTE_AID_END(Cut.FINALE_NOTE_AID, "민우는 남자와 함께 큰길 굽이 쪽으로 되돌아간다. 마당 안의 사람을 구할 도움을 먼저 찾기로 했다. 아직 경비를 만나거나 그를 안전한 곳에 데려간 것은 아니다."),
        FINALE_NOTE_TRACE(Cut.FINALE_NOTE_TALK, "민우는 남자에게 처마 깊은 쪽에 잠시 몸을 숨기고, 위험하면 큰길을 따라 물러나라고 말했다. 남자는 알겠다며 처마 안쪽으로 들어갔다."),
        FINALE_NOTE_TRACE_FOLLOW(Cut.FINALE_NOTE_TRACE, "민우는 마당 입구로 향하는 푸른 옷 남자의 뒤로 움직였다. 아직 그가 누구를 만나려는지는 알 수 없다."),
        FINALE_NOTE_TRACE_END(Cut.FINALE_NOTE_TRACE, "민우는 열린 출입구 가까이에서 멈췄다. 푸른 옷 남자가 향하는 곳을 계속 확인하기로 했다. 처마의 남자가 안전해졌는지는 아직 모른다."),
        FINALE_NOTE_LATE_END(Cut.FINALE_NOTE_AID, "민우가 망설이자 젊은 남자는 혼자 큰길 굽이 쪽으로 걸음을 옮겼다. 푸른 옷 남자는 이미 안쪽으로 사라졌다. 민우는 젊은 남자에게 도움을 줄 방법을 찾기 위해 뒤따랐다."),
        FINALE_OFFICE_UP(Cut.DEPART_OFFICE_UP, "민우는 계단 위 마당을 살피던 중 아래쪽에서 다급한 목소리를 들었다. 계단을 다시 내려가 넓은 공간에서 왼쪽으로 꺾인 통로를 따라 걸었다."),
        FINALE_OFFICE_SIDE(Cut.DEPART_OFFICE_SIDE, "민우는 통로 끝 열린 방 입구까지 다가갔다. 안쪽에서 사람이 말을 하는 소리가 들렸다."),
        FINALE_OFFICE_LATE(Cut.DEPART_OFFICE_SHUT, "민우는 닫힌 계단 위 문을 보며 아래쪽에 남아 있었다. 잠시 뒤 왼쪽 통로에서 다급한 목소리가 다시 들리자 넓은 공간을 가로질러 통로 끝 방까지 걸었다."),
        FINALE_OFFICE_MEET(Cut.FINALE_OFFICE_MEET, "열린 방 안에는 탁자 곁에 선 회갈색 옷 남자와 벽 쪽 의자에 앉은 베이지색 옷 남자가 있었다. 회갈색 옷 남자는 접은 종이를 들고 말했다."),
        FINALE_OFFICE_ORDER(Cut.FINALE_OFFICE_MEET, Speaker.FINALE_CLERK, Expression.NEUTRAL, "부르는 이름에 그대로 대답하십시오. 다시 묻지 않겠습니다."),
        FINALE_OFFICE_REPLY(Cut.FINALE_OFFICE_MEET, Speaker.FINALE_OFFICE_WITNESS, Expression.TENSE, "그건 제 이름이 아닙니다. 도대체 저를 어디로 데려가려는 겁니까?"),
        FINALE_OFFICE_LEAVE(Cut.FINALE_OFFICE_LEAVE, "종이를 든 남자는 대답하지 않고 방 뒤편 왼쪽 방문을 열었다. 그 문 너머로 다른 통로가 이어져 있었다. 그는 그쪽으로 나가기 시작했다."),
        FINALE_OFFICE_PICK(Cut.FINALE_OFFICE_LEAVE, "앉아 있는 사람에게 말을 걸어 왔던 통로로 데려갈 기회다. 하지만 그러면 종이를 가지고 나가는 남자를 놓친다. 남자를 따라가면 무슨 일이 벌어지는지 더 알아볼 수 있지만 여기 남은 사람을 돕지 못한다."),
        FINALE_OFFICE_AID(Cut.FINALE_OFFICE_TALK, "민우는 종이를 든 남자가 사라진 뒤 방으로 들어가 앉아 있던 사람에게 떠날 수 있겠느냐고 물었다."),
        FINALE_OFFICE_AID_REPLY(Cut.FINALE_OFFICE_TALK, Speaker.FINALE_OFFICE_WITNESS, Expression.NEUTRAL, "걸을 수 있습니다. 여기서 나갈 수 있다면 함께 가겠습니다."),
        FINALE_OFFICE_AID_WALK(Cut.FINALE_OFFICE_AID, "베이지색 옷 남자는 자리에서 일어나 민우와 함께 들어왔던 방문 밖으로 걸어 나왔다. 계단 앞의 넓은 공간 쪽으로 되돌아간다."),
        FINALE_OFFICE_AID_END(Cut.FINALE_OFFICE_AID, "민우는 이 사람과 함께 다른 사람을 구할 길을 찾기로 했다. 아직 지하를 벗어나지 않았고 종이의 내용도 확인하지 못했다."),
        FINALE_OFFICE_TRACE(Cut.FINALE_OFFICE_TRACE, "민우는 방에 남은 사람에게 다가가지 않고 뒤편 열린 방문 쪽으로 조심히 움직였다. 종이를 든 남자는 그 너머 통로를 걷고 있었다."),
        FINALE_OFFICE_TRACE_END(Cut.FINALE_OFFICE_TRACE, "민우는 뒤편 문턱 가까이에서 멈췄다. 종이를 든 남자를 계속 따라가기로 했다. 종이 내용은 아직 읽지 못했으며 방 안의 남자도 구하지 못했다."),
        FINALE_OFFICE_LATE_END(Cut.FINALE_OFFICE_AID, "망설이는 사이 종이를 든 남자가 멀어졌다. 앉아 있던 사람도 일어나 왼쪽 통로로 향했다. 민우는 그에게 도움을 줄 기회를 찾기 위해 뒤를 따라갔다. 아직 말을 걸거나 구해 낸 것은 아니다."),
        FINALE_ELDER_MOVE(Cut.DEPART_ESCORT_ELDER, "노인을 부축해 창고 입구에 닿았을 때 큰 문 쪽에서 가벼운 발소리가 들렸다. 민우는 노인을 데리고 안으로 물러나 다시 의자에 앉혔다."),
        FINALE_ELDER_LISTEN(Cut.DEPART_ESCORT_ELDER, "민우는 노인 곁에 머물렀다. 창고 밖 큰 문 쪽에서 가까워지는 발소리가 들렸다."),
        FINALE_ELDER_LATE(Cut.DEPART_ESCORT_ELDER, "창고 안에 몸을 숨긴 민우는 가까워지는 발소리에 귀를 기울였다. 발소리는 작은 창고 앞에서 멈췄다."),
        FINALE_ELDER_MEET(Cut.FINALE_ELDER_MEET, "문 밖에서 낮은 목소리가 들렸다. “저입니다. 아까 부탁드렸던 사람입니다.” 민우가 조심히 문 틈을 살피자 갈색 옷 남자가 혼자 있었다. 문을 조금 열어 남자를 안으로 들였다."),
        FINALE_ELDER_TELL(Cut.FINALE_ELDER_MEET, Speaker.TRANSFER_CAPTIVE, Expression.TENSE, "큰 문 안에 다른 사람들이 앉아 있었습니다. 열쇠를 든 남자가 다른 일꾼을 부르러 가기에 그 틈에 돌아왔어요. 그들을 어디로 데려가는지는 모르겠습니다."),
        FINALE_ELDER_OFFER(Cut.FINALE_ELDER_MEET, Speaker.TRANSFER_CAPTIVE, Expression.NEUTRAL, "이분을 혼자 두고 갈 수는 없어요. 함께 부축해 주시겠습니까? 안쪽의 다른 사람들을 살피러 가신다면 제가 이분 곁에 남겠습니다."),
        FINALE_ELDER_PICK(Cut.FINALE_ELDER_MEET, "노인을 먼저 옮기려면 함께 힘을 합쳐야 한다. 그러면 큰 문 안쪽을 확인할 시간은 줄어든다. 갈색 옷 남자에게 노인을 잠시 맡기고 문 쪽으로 가면 다른 사람들을 구할 단서를 찾을 수도 있다."),
        FINALE_ELDER_AID(Cut.FINALE_ELDER_AID, "민우는 갈색 옷 남자와 함께 노인을 일으켰다. 남자가 노인의 팔을 받치고 민우도 곁에서 부축할 준비를 했다."),
        FINALE_ELDER_AID_END(Cut.FINALE_ELDER_AID, "노인이 쓰러지지 않도록 천천히 왔던 통로로 돌아갈 준비를 했다. 민우는 사람을 안전하게 옮길 길부터 찾기로 했다. 아직 창고 밖이나 지상으로 탈출하지는 않았다."),
        FINALE_ELDER_TRACE(Cut.FINALE_ELDER_STAY, "민우는 갈색 옷 남자에게 노인을 부탁하고 위험하면 문을 닫고 가까운 곳에 몸을 숨기라고 했다. 남자는 고개를 끄덕이며 노인 곁에 남았다."),
        FINALE_ELDER_TRACE_GATE(Cut.FINALE_ELDER_GATE, "민우는 두 사람이 창고 안에 남아 있는 것을 확인하고 잠그지 않은 채 조용히 문을 닫았다. 빈 복도를 따라 큰 문이 있는 쪽으로 다가갔다."),
        FINALE_ELDER_TRACE_END(Cut.FINALE_ELDER_GATE, "큰 문은 닫혀 있었다. 민우는 문 안의 다른 사람들과 이들이 향할 곳을 확인할 방법을 찾기로 했다. 창고의 두 사람이 안전한지는 아직 확인할 수 없다."),
        FINALE_ELDER_LATE_END(Cut.FINALE_ELDER_STAY, "복도에서 다시 발소리가 들려 세 사람은 창고 안에서 움직이지 않기로 했다. 민우는 우선 노인과 갈색 옷 남자를 옮길 기회를 기다리기로 했다."),
        FINALE_GATE_ENTER(Cut.DEPART_ESCORT_PASS, "민우는 큰 문 안쪽 통로에 막 들어섰을 때 먼 곳에서 발소리를 들었다. 아직 열린 문턱을 다시 넘어 바깥쪽 기둥 뒤로 돌아와 숨었다."),
        FINALE_GATE_BACK(Cut.DEPART_ESCORT_RETREAT, "민우는 큰 문 바깥쪽 모서리에서 왔던 통로로 돌아가려던 참이었다. 큰 문이 다시 열리는 소리가 나자 기둥 뒤에 몸을 숨겼다."),
        FINALE_GATE_LATE(Cut.TRANSFER_ESCORT_EMPTY, "민우는 닫힌 큰 문이 보이는 모서리 뒤에서 기다렸다. 잠시 뒤 문이 다시 열리는 소리가 들렸다."),
        FINALE_GATE_MEET(Cut.FINALE_GATE_MEET, "큰 문 안에서 갈색빛 옷을 입은 처음 보는 남자가 혼자 나왔다. 지금 복도에는 열쇠 든 남자가 보이지 않았다. 그는 기둥 곁의 민우를 발견하고 다가왔다."),
        FINALE_GATE_TELL(Cut.FINALE_GATE_TALK, Speaker.FINALE_GATE_WITNESS, Expression.TENSE, "안쪽에 저와 함께 잡혀 온 사람들이 있어요. 저는 문이 열린 틈에 빠져나왔습니다. 다시 들어가기는 무섭습니다."),
        FINALE_GATE_PICK(Cut.FINALE_GATE_TALK, "남자는 스스로 걸을 수 있어 왔던 통로를 따라 함께 물러날 수 있다. 그러면 열린 큰 문 안을 확인할 기회를 놓친다. 남자를 비어 있는 작은 창고에 잠시 숨기고 문 안으로 들어가면 다른 사람들의 행선지를 확인할 기회가 있다."),
        FINALE_GATE_AID(Cut.FINALE_GATE_AID, "민우는 남자에게 함께 왔던 옆 통로로 돌아가자고 했다. 남자는 고개를 끄덕이고 조심스럽게 걸음을 옮겼다."),
        FINALE_GATE_AID_END(Cut.FINALE_GATE_AID, "민우는 남자와 함께 아래쪽 통로로 움직인다. 먼저 밖으로 나갈 길과 다른 사람을 데려올 방법을 찾기로 했다. 아직 실제 탈출에는 이르지 못했다."),
        FINALE_GATE_TRACE(Cut.FINALE_GATE_TALK, "민우는 남자에게 비어 있는 오른쪽 작은 창고 안에서 잠시 몸을 숨기라고 했다. 남자는 알겠다며 창고 쪽으로 조용히 들어갔다."),
        FINALE_GATE_TRACE_ENTER(Cut.FINALE_GATE_TRACE, "민우는 남자가 작은 창고 안으로 들어간 뒤 문을 조금 당겨 두었다. 큰 문으로 다가가 열린 문턱을 조심히 넘었다."),
        FINALE_GATE_TRACE_END(Cut.ESCORT_GATE_INSIDE, "민우는 큰 문을 지나 잠시 걸음을 멈췄다. 창고에 남겨 둔 남자가 걱정됐지만, 앞쪽 통로에서 다른 사람들이 어디로 끌려가는지 알아보기로 했다."),
        FINALE_GATE_LATE_END(Cut.DEPART_ESCORT_RETREAT, "망설이는 사이 안쪽에서 큰 문을 닫는 소리가 들렸다. 민우는 남자와 함께 모서리 뒤로 물러났다. 열린 문을 이용할 기회를 놓쳤으니 먼저 사람을 데리고 나갈 방법을 찾아야 한다.");
        final Cut cut; final Speaker speaker; final Expression expression; final String dialogue;
        ChapterThreeFinale(Cut cut, String dialogue) { this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue); }
        ChapterThreeFinale(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut=cut; this.speaker=speaker; this.expression=expression; this.dialogue=dialogue;
        }
    }

    private enum ChapterThreeBEntry {
        BENTRY_MASK_OPEN(Cut.BENTRY_MASK_DOOR, "닫혀 있던 문 가운데 오른쪽 문짝이 안으로 열렸다. 문 안쪽으로 짧은 통로가 이어졌고 등불 불빛이 새어 나왔다."),
        BENTRY_MASK_CALL(Cut.BENTRY_MASK_DOOR, Speaker.FAMILIAR_VOICE, Expression.TENSE, "열쇠부터 가져와. 아이도 들어오라고 하고."),
        BENTRY_MASK_THINK(Cut.BENTRY_MASK_DOOR, Speaker.MINU, Expression.TENSE, "어디서 들어 본 목소리 같은데… 얼굴을 보면 알 수 있을까?"),
        BENTRY_MASK_PICK(Cut.BENTRY_MASK_DOOR, "남자가 민우를 돌아보았다. 가까이 들어가면 열쇠가 어디로 넘어가는지 직접 볼 수 있지만 정체를 들킬 수도 있다. 목이 마르다며 문밖에서 기다리면 모습을 숨길 수 있는 대신 방 안의 대화는 자세히 듣기 어렵다."),
        BENTRY_MASK_ENTER(Cut.BENTRY_MASK_DESK, "민우는 남자를 따라 문턱을 넘고 짧은 통로를 지났다. 안쪽 방에 들어서자 남자가 복제 열쇠를 가림막 앞 탁자 위에 놓았다."),
        BENTRY_MASK_ORDER(Cut.BENTRY_MASK_DESK, Speaker.FAMILIAR_VOICE, Expression.NEUTRAL, "교대 전에 창고 쪽에서 맞는지 확인해. 열쇠는 확인할 때까지 네가 맡아."),
        BENTRY_MASK_REPLY(Cut.BENTRY_MASK_DESK, Speaker.MESSENGER, Expression.NEUTRAL, "예. 교대하기 전에는 확인하겠습니다."),
        BENTRY_MASK_END(Cut.BENTRY_MASK_INSIDE, "가림막에 가려 목소리의 주인은 보이지 않았다. 민우는 열쇠 검사와 교대 시간이 관련되어 있다는 사실만 확인한 채 다음 말을 기다렸다."),
        BENTRY_MASK_WATER(Cut.BENTRY_MASK_DOOR, Speaker.MINU, Expression.TENSE, "죄송한데… 물을 좀 마시고 들어가도 될까요?"),
        BENTRY_MASK_WAIT(Cut.BENTRY_MASK_WAIT, "남자가 잠시 여기 있으라고 말하고 방 안으로 들어갔다. 민우는 계단 위쪽, 문 오른편 벽 곁에서 고개를 낮췄다."),
        BENTRY_MASK_FRAGMENT(Cut.BENTRY_MASK_WAIT, Speaker.FAMILIAR_VOICE, Expression.NEUTRAL, "…교대 전에…"),
        BENTRY_MASK_WAIT_END(Cut.BENTRY_MASK_WAIT, "방 안의 말소리가 잘 들리지 않았다. 민우는 교대 전이라는 말밖에 알아듣지 못했다. 남자가 나오기를 기다리며 정체를 숨겼다."),
        BENTRY_MASK_URGE(Cut.BENTRY_MASK_DOOR, Speaker.MESSENGER, Expression.ANGRY, "뭘 그렇게 멍하니 있어? 빨리 들어가!"),
        BENTRY_MASK_LATE(Cut.BENTRY_MASK_INSIDE, "민우는 재촉을 받고 뒤늦게 문턱을 넘어 짧은 통로를 지났다. 안쪽 방의 탁자 위에는 남자가 방금 놓은 열쇠가 있었다."),
        BENTRY_MASK_LATE_END(Cut.BENTRY_MASK_INSIDE, "가림막 너머의 목소리가 뚝 끊겼다. 민우가 들어오는 것이 늦어 두 사람이 하던 말은 듣지 못했다. 남자의 시선이 민우에게 머물렀다."),
        BENTRY_SEEN_STAND(Cut.BENTRY_SEEN_GUARD, "민우와 서진은 몸을 일으켰다. 형서는 두 아이와 쪽문 사이를 막아선 채 대장간으로 들어왔던 통로를 돌아보았다."),
        BENTRY_SEEN_BACK(Cut.BENTRY_SEEN_GUARD, Speaker.HYEONGSEO, Expression.TENSE, "우리가 들어온 길로 돌아가자. 서진아, 민우 옆에서 떨어지지 마."),
        BENTRY_SEEN_KEY(Cut.CELLAR_KEY, "작업대 위에는 조금 전에 확인한 복제 열쇠가 아직 남아 있었다."),
        BENTRY_SEEN_PICK(Cut.BENTRY_SEEN_GUARD, "형서가 쪽문 쪽을 막고 있는 지금이 물러날 기회다. 열쇠를 두고 바로 가면 시간을 벌 수 있지만 적이 열쇠를 가져갈 수 있다. 열쇠를 챙기면 증거를 확보할 수 있지만 발소리가 더 가까워질 것이다."),
        BENTRY_SEEN_LEAVE(Cut.BENTRY_SEEN_MOVE, "민우는 열쇠를 두고 서진과 함께 왔던 통로로 먼저 향했다. 두 아이가 통로에 들어서자 형서도 검을 쥔 채 뒤따라 물러났다."),
        BENTRY_SEEN_LEAVE_END(Cut.BENTRY_SEEN_HALL, "세 사람은 왔던 지하 통로로 들어섰다. 복제 열쇠는 작업대에 남아 있다. 등 뒤에서 사람들의 고함이 들리지만 아직 거리를 두고 움직일 수 있다."),
        BENTRY_SEEN_TAKE(Cut.CELLAR_KEY, "민우는 작업대 위에 놓인 복제 열쇠부터 챙기기로 했다."),
        BENTRY_SEEN_HURRY(Cut.BENTRY_SEEN_GUARD, Speaker.HYEONGSEO, Expression.TENSE, "민우야, 서둘러!"),
        BENTRY_SEEN_CARRY(Cut.BENTRY_SEEN_MOVE, "민우는 복제 열쇠를 품에 넣고 서진과 함께 통로로 향했다. 형서가 뒤따랐다. 열쇠를 챙기는 사이 쪽문에서 들리던 소리가 한층 가까워졌다."),
        BENTRY_SEEN_TAKE_END(Cut.BENTRY_SEEN_HALL, "민우는 복제 열쇠를 가지고 있다. 세 사람은 왔던 통로로 들어섰지만 추격자의 발소리도 가까워졌다."),
        BENTRY_SEEN_ORDER(Cut.BENTRY_SEEN_GUARD, Speaker.HYEONGSEO, Expression.ANGRY, "지금이야! 둘 다 뛰어!"),
        BENTRY_SEEN_LATE(Cut.BENTRY_SEEN_MOVE, "형서의 재촉에 두 아이가 황급히 왔던 통로로 향했다. 복제 열쇠를 챙길 틈은 없었다. 형서가 뒤따랐다."),
        BENTRY_SEEN_LATE_END(Cut.BENTRY_SEEN_HALL, "세 사람은 왔던 통로에 들어섰다. 열쇠는 남겨 두었고, 망설인 탓에 쪽문 쪽 사람들과의 거리는 줄어들었다.");
        final Cut cut; final Speaker speaker; final Expression expression; final String dialogue;
        ChapterThreeBEntry(Cut cut, String dialogue) { this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue); }
        ChapterThreeBEntry(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut=cut; this.speaker=speaker; this.expression=expression; this.dialogue=dialogue;
        }
    }

    private enum ChapterThreeBWatch {
        BWATCH_MASK_POCKET(Cut.BWATCH_MASK_POCKET, "남자가 작은 복제 열쇠를 품 안에 넣었다. 가림막 너머에서는 더 이상 말소리가 들리지 않았다. 남자가 탁자 위 등불을 챙기자 민우도 그를 따라 들어왔던 문 쪽으로 향했다."),
        BWATCH_MASK_OUTSIDE(Cut.BWATCH_MASK_EXIT, "문밖에서 기다리던 민우 앞에 등불 든 남자가 다시 나타났다. 남자는 문을 닫은 뒤 계단 아래를 가리켰다. 방 안에서 열쇠를 어떻게 했는지는 확인하지 못했다."),
        BWATCH_MASK_DOWN(Cut.BWATCH_MASK_EXIT, "남자는 민우를 데리고 닫힌 문 앞의 돌계단을 내려갔다."),
        BWATCH_MASK_JUNCTION(Cut.BWATCH_MASK_JUNCTION, "계단을 내려가 통로를 조금 더 걸으니 벽을 사이에 두고 왼쪽과 오른쪽으로 길이 갈렸다. 맞은편 벽에는 나무 벤치 하나가 놓여 있었다."),
        BWATCH_MASK_INSTRUCT(Cut.BWATCH_MASK_JUNCTION, Speaker.MESSENGER, Expression.NEUTRAL, "여기서 기다려. 내가 돌아오기 전까지 딴 데 가지 말고."),
        BWATCH_MASK_PICK(Cut.BWATCH_MASK_JUNCTION, "남자가 왼쪽 통로로 향했다. 오른쪽에서는 경비대원 두 명이 다가오고 있었다. 남자를 몰래 따라가면 어느 방에 들어가는지 확인할 수 있지만 자리를 비웠다는 사실이 들킬 수 있다. 벤치에 남으면 대원들의 말을 들을 기회는 있지만 남자의 행방은 놓치게 된다."),
        BWATCH_MASK_TRACE(Cut.BWATCH_MASK_TRACE, "민우는 남자가 모퉁이를 돌아갈 때까지 기다렸다가 왼쪽 통로로 들어섰다. 기둥 뒤에서 몸을 숨기고 남자의 앞쪽을 살폈다."),
        BWATCH_MASK_TRACE_DOOR(Cut.BWATCH_MASK_TRACE, "남자가 복도 끝 오른편 방문 앞에서 멈췄다. 문을 지키던 경비대원 한 명이 그를 보고 문을 열어 주었다."),
        BWATCH_MASK_TRACE_END(Cut.BWATCH_MASK_TRACE, "민우는 남자가 그 방문으로 들어가는 것을 확인했다. 방 안에 무엇이 있는지는 아직 보지 못했다. 경비가 문밖에 남아 있어 기둥 뒤에서 기다렸다."),
        BWATCH_MASK_STAY(Cut.BWATCH_MASK_STAY, "민우는 나무 벤치에 앉아 고개를 숙였다. 오른쪽 통로에서 나온 두 경비대원이 계단 쪽으로 걸어오며 이야기를 나눴다."),
        BWATCH_MASK_GUARDS_INFO(Cut.BWATCH_MASK_STAY, Speaker.LEFT_GUARD, Expression.NEUTRAL, "새 교대 명단은 어디서 받아?"),
        BWATCH_MASK_GUARDS_REPLY(Cut.BWATCH_MASK_STAY, Speaker.RIGHT_GUARD, Expression.NEUTRAL, "아래쪽 방에서 받으면 돼. 올라가기 전에 들러."),
        BWATCH_MASK_STAY_END(Cut.BWATCH_MASK_STAY, "두 대원은 벤치 앞을 지나 계단 쪽으로 걸어갔다. 민우는 교대 명단을 받는 방이 아래쪽에 있다는 것을 알았다. 등불 든 남자는 이미 시야에서 사라졌다."),
        BWATCH_MASK_LATE(Cut.BWATCH_MASK_STOP, "민우가 망설이는 사이 왼쪽 통로의 남자는 사라졌다. 오른쪽에서 온 대원 한 명이 벤치 앞에 멈춰 섰다."),
        BWATCH_MASK_LATE_ASK(Cut.BWATCH_MASK_STOP, Speaker.WATCHMAN, Expression.TENSE, "너, 여기서 뭐 하는 거지?"),
        BWATCH_MASK_LATE_END(Cut.BWATCH_MASK_STOP, "민우는 대원이 자신을 빤히 보고 있는 것을 느꼈다. 아직 정체가 드러난 것은 아니지만 대답을 해야 한다."),
        BWATCH_SEEN_ARRIVE(Cut.BWATCH_SEEN_OPEN, "세 사람은 왔던 통로를 되짚어 계단 아래의 큰 문에 이르렀다. 뒤쪽에서는 여전히 발소리가 들렸다."),
        BWATCH_SEEN_GATE(Cut.BWATCH_SEEN_OPEN, "조금 전 형서가 문을 받쳐 둔 나무토막이 그대로 있었다. 문 아래로 몸을 숙이면 계단 쪽으로 되돌아갈 수 있었다."),
        BWATCH_SEEN_COMMAND(Cut.BWATCH_SEEN_OPEN, Speaker.HYEONGSEO, Expression.TENSE, "서진아, 너부터 건너. 민우야, 아이를 데리고 먼저 가도 돼. 나는 뒤에서 따라갈게."),
        BWATCH_SEEN_PICK(Cut.BWATCH_SEEN_OPEN, "서진은 먼저 문을 지나야 한다. 민우도 곧바로 따라가면 아이와 함께 계단 쪽으로 움직일 수 있지만 형서 혼자 뒤에 남는다. 서진만 보내고 형서 곁에 남으면 대장을 혼자 두지 않아도 되지만 아이는 저쪽에서 기다려야 하고 추격자와의 거리도 줄어든다."),
        BWATCH_SEEN_SEND(Cut.BWATCH_SEEN_OPEN_PASS, "민우는 서진에게 먼저 문 아래를 지나가라고 했다. 서진은 몸을 깊이 숙여 반대편으로 넘어가기 시작했다."),
        BWATCH_SEEN_SEND_REPLY(Cut.BWATCH_SEEN_OPEN_PASS, Speaker.HYEONGSEO, Expression.TENSE, "그래, 민우도 어서 따라가!"),
        BWATCH_SEEN_JOIN(Cut.BWATCH_SEEN_OPEN_PAIR, "서진이 문을 완전히 지난 뒤 민우도 몸을 숙여 문 아래를 통과했다. 두 아이가 계단 쪽 바닥에서 형서를 향해 돌아봤다."),
        BWATCH_SEEN_JOIN_END(Cut.BWATCH_SEEN_OPEN_PAIR, "형서는 아직 문 건너 대장간 쪽 통로에 남아 있었다. 두 아이는 계단 아래에서 그녀가 따라오기를 기다렸다. 아직 지상에 도착하지 않았다."),
        BWATCH_SEEN_CHILD_ONLY(Cut.BWATCH_SEEN_OPEN_PASS, "서진이 먼저 몸을 숙여 문 아래를 통과하기 시작했다. 민우는 바로 뒤따르지 않고 문 곁에서 기다렸다."),
        BWATCH_SEEN_STAY(Cut.BWATCH_SEEN_OPEN_STAY, Speaker.MINU, Expression.TENSE, "서진아, 계단 아래에서 잠깐만 기다려. 대장님, 저도 남을게요."),
        BWATCH_SEEN_STAY_END(Cut.BWATCH_SEEN_OPEN_STAY, "형서와 민우는 문을 넘지 않았다. 서진은 반대편 계단 아래에서 기다렸다. 대장간 쪽 통로의 발소리가 가까워졌다."),
        BWATCH_SEEN_TIMEOUT(Cut.BWATCH_SEEN_OPEN, Speaker.HYEONGSEO, Expression.ANGRY, "민우야, 서둘러! 아이부터 데리고 건너!"),
        BWATCH_SEEN_LATE_PASS(Cut.BWATCH_SEEN_OPEN_PASS, "민우가 뒤늦게 서진을 문 아래로 보냈다. 아이가 먼저 몸을 숙여 지나가는 동안 민우는 길이 비기를 기다렸다."),
        BWATCH_SEEN_LATE_END(Cut.BWATCH_SEEN_OPEN_PAIR, "민우도 문을 완전히 통과했다. 두 아이는 계단 아래에서 멈췄고 형서는 아직 반대편에 있다. 망설인 사이 뒤에서 들리던 발소리가 더 가까워졌다.");
        final Cut cut; final Speaker speaker; final Expression expression; final String dialogue;
        ChapterThreeBWatch(Cut cut, String dialogue) { this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue); }
        ChapterThreeBWatch(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut=cut; this.speaker=speaker; this.expression=expression; this.dialogue=dialogue;
        }
    }

    private enum ChapterThreeBScout {
        BSCOUT_TRACE_FROM(Cut.BWATCH_MASK_TRACE, "민우가 기둥 뒤에서 기다리던 때였다. 방문 안에서 경비를 부르는 소리가 들렸다."),
        BSCOUT_TRACE_OPEN(Cut.BSCOUT_TRACE_OPEN, "문을 지키던 대원이 열린 문턱을 넘어 방 안으로 들어갔다. 문은 아직 열린 채였다."),
        BSCOUT_TRACE_PICK(Cut.BSCOUT_TRACE_OPEN, "방 앞이 비었다. 기둥에서 몸을 조금 더 내밀면 방 안을 확인할 수 있지만 대원이 곧 돌아올 수 있다. 지금 벤치로 돌아가면 남자가 시킨 자리를 비웠다는 사실을 숨기기 쉽지만 방 안에서 하는 일은 알 수 없다."),
        BSCOUT_TRACE_PEEK(Cut.BSCOUT_TRACE_PEEK, "민우는 기둥 가장자리에서 조용히 고개를 내밀었다. 열린 방문 너머로 탁자가 보였다."),
        BSCOUT_TRACE_PAPER(Cut.BSCOUT_TRACE_PEEK, "등불을 들고 들어갔던 남자가 접은 종이 한 장을 경비대원에게 건넸다. 대원이 종이를 받아 들었다."),
        BSCOUT_TRACE_PAPER_REPLY(Cut.BSCOUT_TRACE_PEEK, Speaker.WATCHMAN, Expression.NEUTRAL, "이건 제가 전달하겠습니다."),
        BSCOUT_TRACE_PEEK_END(Cut.BSCOUT_TRACE_PEEK, "민우는 남자가 경비대원에게 종이를 건네는 것을 확인했다. 아직 종이에 적힌 내용이나 받을 사람은 알 수 없다. 더 내밀면 들킬 것 같아 다시 기둥 뒤로 몸을 숨겼다."),
        BSCOUT_TRACE_RETREAT(Cut.BSCOUT_TRACE_RETREAT, "민우는 왼쪽 통로를 왔던 방향으로 되돌아가 갈림길의 벤치에 앉았다. 두 통로는 비어 있었다."),
        BSCOUT_TRACE_RETREAT_END(Cut.BSCOUT_TRACE_RETREAT, "남자가 여기로 돌아올 때까지 기다리기로 했다. 어느 방에 들어갔는지는 알고 있지만 방 안에서 한 일은 보지 못했다."),
        BSCOUT_TRACE_MISSED(Cut.BSCOUT_TRACE_CLOSED, "망설이는 사이 경비대원이 다시 나왔다. 대원이 문을 닫고 그 앞에 섰다."),
        BSCOUT_TRACE_MISSED_END(Cut.BSCOUT_TRACE_CLOSED, "민우는 기둥 뒤에 몸을 숨긴 채 기다렸다. 방문 안을 확인할 기회를 놓쳤고 지금 다가가면 경비에게 보일 것이다."),
        BSCOUT_BENCH_FROM_STAY(Cut.BWATCH_MASK_STAY, "계단 쪽으로 지나가던 대원 한 명이 문득 발걸음을 멈추고 벤치 쪽으로 돌아섰다. 다른 대원은 계단 쪽으로 먼저 걸어갔다."),
        BSCOUT_BENCH_FROM_STOP(Cut.BWATCH_MASK_STOP, "민우에게 물었던 대원은 대답을 기다렸다. 뒤에 있던 다른 대원은 계단 쪽으로 먼저 걸어갔다."),
        BSCOUT_BENCH_QUESTION(Cut.BSCOUT_BENCH_TALK, Speaker.WATCHMAN, Expression.TENSE, "이곳에서 기다리는 애가 있었나? 누가 여기 있으라고 했지?"),
        BSCOUT_BENCH_PICK(Cut.BSCOUT_BENCH_TALK, "남자가 기다리라고 했다는 사실만 말하면 대원이 그 말을 확인하려 들 수 있다. 열쇠를 만드는 일을 했다고 이름까지 밝히면 이곳에서 일하는 아이로 받아들일 수도 있지만 누군가 실제 서진의 얼굴을 알고 있다면 위험하다."),
        BSCOUT_BENCH_DIRECT(Cut.BSCOUT_BENCH_TALK, Speaker.MINU, Expression.TENSE, "아까 등불을 들고 계시던 분이 여기서 기다리라고 하셨어요."),
        BSCOUT_BENCH_ESCORT(Cut.BSCOUT_BENCH_TALK, Speaker.WATCHMAN, Expression.TENSE, "그래? 그럼 나랑 가 보자. 정말 기다리라고 한 건지 물어봐야겠군."),
        BSCOUT_BENCH_ESCORT_END(Cut.BSCOUT_BENCH_ESCORT, "대원이 왼쪽 통로로 걸음을 옮겼다. 민우는 그 뒤를 따라갔다. 아직 등불 든 남자를 다시 만나지는 못했다."),
        BSCOUT_BENCH_NAME(Cut.BSCOUT_BENCH_TALK, Speaker.MINU, Expression.TENSE, "민우라고 합니다. 여기서 열쇠 만드는 일을 했어요."),
        BSCOUT_BENCH_NAME_REPLY(Cut.BSCOUT_BENCH_RIGHT, Speaker.WATCHMAN, Expression.NEUTRAL, "민우? 그 이름은 들었어. 오른쪽 통로 대기실에서 기다려. 담당자가 확인할 거야."),
        BSCOUT_BENCH_RIGHT_END(Cut.BSCOUT_BENCH_RIGHT, "대원은 오른쪽 통로를 가리켰다. 민우는 대기실이 어느 쪽에 있는지 알게 됐다. 아직 담당자를 만나거나 그 방으로 들어가지는 않았다."),
        BSCOUT_BENCH_SILENT(Cut.BSCOUT_BENCH_WAIT, Speaker.WATCHMAN, Expression.ANGRY, "왜 대답을 안 해? 움직이지 마."),
        BSCOUT_BENCH_WAIT_END(Cut.BSCOUT_BENCH_WAIT, "대원은 벤치 옆에 남아 민우를 지켜봤다. 민우는 더 이상 혼자 움직일 수 없어 대답할 기회를 찾아야 했다."),
        BSCOUT_PAIR_START(Cut.BWATCH_SEEN_OPEN_PAIR, "문을 넘어온 민우와 서진은 계단 아래에서 뒤쪽 통로를 살폈다. 형서는 문 건너편에 남아 있었다."),
        BSCOUT_PAIR_HELP(Cut.BWATCH_SEEN_OPEN_PAIR, Speaker.HYEONGSEO, Expression.TENSE, "민우야, 서진이 데리고 위로 올라가. 대장간에 대원들이 있는지 확인해 줘. 이 아이는 모르는 사람한테 맡기지 말고."),
        BSCOUT_PAIR_PICK(Cut.BWATCH_SEEN_OPEN_PAIR, "함께 계단을 올라가면 서진을 혼자 두지 않고 도움을 구할 수 있다. 하지만 형서는 문 건너에 남는다. 아이와 계단 아래 벽 곁에 머물러 형서를 기다리면 위에 도움을 청할 시간은 줄어든다."),
        BSCOUT_PAIR_UP(Cut.BSCOUT_STAIRS_UP, "계단 입구에서 민우가 먼저 앞에 섰고 서진은 한 계단 뒤에서 따라 올라갔다. 형서는 아직 문 반대편에 있었다."),
        BSCOUT_PAIR_UP_END(Cut.BSCOUT_STAIRS_HATCH, "앞서 올라간 민우는 열린 바닥문 가까이에서 위쪽을 살폈다. 서진은 바로 아래 계단에 멈췄다. 두 아이는 바닥문 바로 아래에서 멈췄다. 아직 대장간 안으로 올라서지는 않았다."),
        BSCOUT_PAIR_WAIT(Cut.BSCOUT_PAIR_OPEN_WAIT, "민우는 서진과 문 앞에서 조금 떨어진 계단 아래 벽 곁으로 물러나 형서를 기다렸다. 문 아래의 통과할 자리는 비워 두었다."),
        BSCOUT_PAIR_WAIT_END(Cut.BSCOUT_PAIR_OPEN_WAIT, "형서가 이쪽을 향해 몇 걸음 다가왔지만 아직 문을 넘어오지 않았다. 두 아이는 벽 곁에서 기다렸다. 도움을 청하러 위로 올라가지는 못했다."),
        BSCOUT_PAIR_LATE(Cut.BWATCH_SEEN_OPEN_PAIR, Speaker.HYEONGSEO, Expression.ANGRY, "지금이라도 올라가! 여기서 기다리면 더 위험해!"),
        BSCOUT_PAIR_LATE_UP(Cut.BSCOUT_STAIRS_UP, "민우가 계단 입구에서 먼저 앞에 섰다. 서진은 한 계단 뒤에서 따라 올라갔다. 망설이는 사이 형서와 떨어진 시간은 더 길어졌다."),
        BSCOUT_PAIR_LATE_END(Cut.BSCOUT_STAIRS_HATCH, "앞서 올라간 민우는 열린 바닥문 가까이에서 위를 살폈다. 서진은 바로 아래 계단에 멈췄다. 두 아이는 문 바로 아래서 멈췄다. 형서가 문을 넘어왔는지는 아직 확인하지 못했다."),
        BSCOUT_REAR_START(Cut.BWATCH_SEEN_OPEN_STAY, "민우와 형서는 대장간 쪽 통로에 남아 있었고 서진은 문 너머 계단 아래에서 두 사람을 기다렸다."),
        BSCOUT_REAR_HELP(Cut.BWATCH_SEEN_OPEN_STAY, Speaker.HYEONGSEO, Expression.TENSE, "민우야, 서진이 혼자 있어. 먼저 건너가서 같이 위로 올라가."),
        BSCOUT_REAR_PICK(Cut.BWATCH_SEEN_OPEN_STAY, "민우까지 건너가면 서진을 데리고 함께 도움을 구할 수 있지만 형서는 혼자 남는다. 서진에게 계단 위까지만 먼저 가서 도움을 청하도록 하면 민우는 형서 곁에 남을 수 있지만 아이가 혼자 움직여야 한다."),
        BSCOUT_REAR_CROSS(Cut.BWATCH_SEEN_OPEN_PAIR, "민우는 몸을 숙여 문 아래를 완전히 통과했다. 반대편에서 기다리던 서진에게 다가갔다. 형서는 아직 통로에 남았다."),
        BSCOUT_REAR_UP(Cut.BSCOUT_STAIRS_UP, "민우가 계단 입구에서 앞에 섰다. 서진은 좁은 돌계단을 한 계단 뒤에서 따라 올랐다."),
        BSCOUT_REAR_UP_END(Cut.BSCOUT_STAIRS_HATCH, "앞서 올라간 민우는 열린 바닥문 가까이에서 위를 살폈다. 서진은 바로 아래 계단에 멈췄다. 두 아이는 문 바로 아래에 이르렀지만 위쪽에 누가 있는지 아직 보이지 않았다."),
        BSCOUT_REAR_SEND(Cut.BWATCH_SEEN_OPEN_STAY, Speaker.MINU, Expression.TENSE, "서진아, 계단 위에 열린 바닥문이 있을 거야. 거기까지만 가서 대원을 불러 줄래? 아무나 따라가면 안 돼."),
        BSCOUT_REAR_SEND_REPLY(Cut.BWATCH_SEEN_OPEN_STAY, Speaker.SEOJIN, Expression.TENSE, "네. 위까지 올라가 볼게요."),
        BSCOUT_REAR_SEND_END(Cut.BSCOUT_REAR_OPEN_SEND, "서진이 혼자 계단을 올라가기 시작했다. 민우와 형서는 여전히 대장간 쪽 통로에 남아 있다. 서진이 위에 도착했는지는 아직 알 수 없다."),
        BSCOUT_REAR_LATE(Cut.BWATCH_SEEN_OPEN_STAY, Speaker.HYEONGSEO, Expression.ANGRY, "민우야, 지금이라도 건너! 아이를 혼자 두지 마!"),
        BSCOUT_REAR_LATE_CROSS(Cut.BWATCH_SEEN_OPEN_PAIR, "민우가 뒤늦게 몸을 숙여 문 아래를 완전히 통과하고 기다리던 서진에게 다가갔다. 형서는 아직 넘어오지 못했다."),
        BSCOUT_REAR_LATE_UP(Cut.BSCOUT_STAIRS_UP, "민우가 계단 입구에서 앞에 서고 서진은 뒤따랐다. 머뭇거리는 동안 뒤쪽 상황은 더 급해졌다."),
        BSCOUT_REAR_LATE_END(Cut.BSCOUT_STAIRS_HATCH, "앞서 올라간 민우는 열린 바닥문 가까이에서 위를 살폈다. 서진은 바로 아래 계단에 멈췄다. 두 아이는 문 바로 아래에서 숨을 골랐다. 위에 누가 있는지, 형서가 뒤따라왔는지는 아직 알 수 없다.");
        final Cut cut; final Speaker speaker; final Expression expression; final String dialogue;
        ChapterThreeBScout(Cut cut, String dialogue) { this(cut, Speaker.NARRATOR, Expression.NEUTRAL, dialogue); }
        ChapterThreeBScout(Cut cut, Speaker speaker, Expression expression, String dialogue) {
            this.cut=cut; this.speaker=speaker; this.expression=expression; this.dialogue=dialogue;
        }
    }

    GuardScoutChoice guardScoutChoice = GuardScoutChoice.UNRECORDED;
    GuardWatchChoice guardWatchChoice = GuardWatchChoice.UNRECORDED;
    EntranceChoice entranceChoice = EntranceChoice.UNRECORDED;
    HoldChoice holdChoice = HoldChoice.UNRECORDED;
    CargoChoice cargoChoice = CargoChoice.UNRECORDED;
    AnvilChoice anvilChoice = AnvilChoice.UNRECORDED;
    OutletChoice outletChoice = OutletChoice.UNRECORDED;
    PassageChoice passageChoice = PassageChoice.UNRECORDED;
    TrustChoice trustChoice = TrustChoice.UNRECORDED;
    CrossChoice crossChoice = CrossChoice.UNRECORDED;
    LeadChoice leadChoice = LeadChoice.UNRECORDED;
    TurnChoice turnChoice = TurnChoice.UNRECORDED;
    TransferChoice transferChoice = TransferChoice.UNRECORDED;
    DepartChoice departChoice = DepartChoice.UNRECORDED;
    FinaleChoice finaleChoice = FinaleChoice.UNRECORDED;
    SignalChoice signalChoice = SignalChoice.UNRECORDED;
    StruggleOutcome struggleOutcome = StruggleOutcome.PENDING;
    EntryChoice entryChoice = EntryChoice.UNRECORDED;
    EmberChoice emberChoice = EmberChoice.UNRECORDED;
    EmberOutcome emberOutcome = EmberOutcome.PENDING;
    AlleyChoice alleyChoice = AlleyChoice.UNRECORDED;
    EscortChoice escortChoice = EscortChoice.UNRECORDED;
    FireChoice fireChoice = FireChoice.UNRECORDED;
    FireOutcome fireOutcome = FireOutcome.PENDING;
    boolean crossedUnseen;

    OpeningStory(Beat beat, Repair repair, PostChoice postChoice, DikeChoice dikeChoice,
                 StorehouseChoice storehouseChoice) {
        this.beat = beat;
        this.repair = repair;
        this.postChoice = postChoice;
        this.dikeChoice = dikeChoice;
        this.storehouseChoice = storehouseChoice;
        // Older saves only identify the crossing outcome by the current scene.
        crossedUnseen = beat.isBetween(Beat.SMITH_CROSS, Beat.SMITH_NOD);
    }

    // Derive the lasting consequences from the saved choices, including older saves.
    boolean jaeiHurt() {
        return storehouseChoice == StorehouseChoice.WINDOW
                && beat.ordinal() >= Beat.WINDOW_TILT.ordinal();
    }

    boolean hasBlanket() {
        return (storehouseChoice == StorehouseChoice.DOOR && beat.ordinal() >= Beat.DOOR_PACK.ordinal())
                || (dikeChoice == DikeChoice.VILLAGE && beat.ordinal() >= Beat.VILLAGE_PACK.ordinal());
    }

    boolean ledgeFlooded() {
        return storehouseChoice == StorehouseChoice.DOOR && beat.ordinal() >= Beat.RESCUE_RETURN.ordinal();
    }

    boolean lentCloak() {
        return !hasBlanket() && beat.ordinal() >= Beat.CLOAK_OFFER.ordinal();
    }

    void chooseRescue(RescueChoice choice) {
        if (beat != Beat.RESCUE_CHOICE || choice == RescueChoice.UNRECORDED) {
            return;
        }
        rescueChoice = choice;
        beat = switch (choice) {
            case THROW -> Beat.THROW_READY;
            case UPSTREAM -> Beat.UPSTREAM_PLAN;
            case TIMEOUT -> Beat.LATE_CALL;
            case UNRECORDED -> throw new IllegalArgumentException();
        };
    }

    void chooseAtOffice(OfficeChoice choice) {
        if (beat != Beat.OFFICE_CHOICE || choice == OfficeChoice.UNRECORDED) {
            return;
        }
        officeChoice = choice;
        beat = choice == OfficeChoice.FREE_KEEPER ? Beat.FREE_TURN : Beat.CHASE_PROMISE;
    }

    boolean hasGuardBadge() {
        return officeChoice == OfficeChoice.CHASE && beat.ordinal() >= Beat.CHASE_KEEP.ordinal();
    }

    boolean keeperInjured() {
        return officeChoice == OfficeChoice.CHASE && beat.ordinal() >= Beat.RETURN_INSIDE.ordinal();
    }

    // When neither helper can carry the chain, the pier floods before the repair ends.
    boolean pierFlooded() {
        return keeperInjured() && jaeiHurt() && beat.ordinal() >= Beat.FIX_DONE.ordinal();
    }

    void chooseDuty(Duty choice) {
        if (beat != Beat.DUTY_CHOICE || choice == Duty.UNRECORDED) {
            return;
        }
        duty = choice;
        beat = choice == Duty.WHEEL ? Beat.STAY_REPLY : Beat.WARN_REPLY;
    }

    void chooseGate(GateChoice choice) {
        if (beat != Beat.WIND_CHOICE || choice == GateChoice.UNRECORDED) return;
        gateChoice = choice;
        beat = choice == GateChoice.RAISE ? Beat.WIND_PUSH : Beat.WIND_LOCK;
    }

    void chooseBoat(BoatChoice choice) {
        if (beat != Beat.BOAT_CHOICE || choice == BoatChoice.UNRECORDED) return;
        boatChoice = choice;
        beat = switch (choice) {
            case SECURE -> Beat.TIE_AGREE;
            case SIGNAL -> Beat.RING_HURRY;
            case TIMEOUT -> Beat.LATE_WAVE;
            case UNRECORDED -> throw new IllegalArgumentException();
        };
    }

    // Keep consequences deterministic across reloads. Late repairs leave more
    // pressure on the makeshift link when the wheel is turned a second time.
    boolean gateDropped() {
        return gateChoice == GateChoice.RAISE && pierFlooded();
    }

    boolean lowerStreetFlooded() {
        return gateDropped() || gateChoice == GateChoice.LOCK
                || boatChoice == BoatChoice.SECURE || boatChoice == BoatChoice.TIMEOUT;
    }

    boolean knowsForestTrail() {
        return duty == Duty.LANDING && beat.ordinal() >= Beat.BOAT_DARK.ordinal();
    }

    boolean canCrossByBoat() {
        return boatChoice == BoatChoice.SECURE && beat.ordinal() >= Beat.TIE_SAFE.ordinal();
    }

    void choosePaper(PaperChoice choice) {
        if (beat != Beat.PAPER_CHOICE || choice == PaperChoice.UNRECORDED) return;
        paperChoice = choice;
        beat = switch (choice) {
            case TAKE -> Beat.TAKE_FIRST;
            case FOLLOW -> Beat.FOLLOW_HIDE;
            case TIMEOUT -> Beat.PAPER_LATE;
            case UNRECORDED -> throw new IllegalArgumentException();
        };
    }

    void chooseAlarm(AlarmChoice choice) {
        if (beat != Beat.ALARM_CHOICE || choice == AlarmChoice.UNRECORDED) return;
        alarmChoice = choice;
        beat = switch (choice) {
            case WAREHOUSE -> Beat.ALARM_RESCUE;
            case PURSUE -> Beat.RIVER_TITLE;
            case TIMEOUT -> Beat.ALARM_MISSED;
            case UNRECORDED -> throw new IllegalArgumentException();
        };
    }

    private Beat returnFromGuardPost() {
        return entryChoice == EntryChoice.CLIMB ? Beat.HOMECOMING_INSIDE : Beat.HOMECOMING_OUTSIDE;
    }

    private Beat diveApproach() {
        if (bankChoice == BankChoice.DIKE) return Beat.DIVE_BANK;
        return whistleOutcome == WhistleOutcome.ALERT ? Beat.DIVE_ALERT : Beat.DIVE_BOAT;
    }

    // Playtest shortcuts enter through the same scene 17 decision as a normal save.
    enum LandingSample {
        PAPER("창고에서 명단 조각 찾기", WhistleChoice.LIST_PAPER),
        FIRE("강 건너 등불 신호 찾기", WhistleChoice.FERRY_CROSS),
        WATER("등불을 피해 잠수하기", WhistleChoice.WHISTLE_LISTEN),
        FILE("작업장에서 열쇠 다듬기", WhistleChoice.COPY_YES),
        ROPE("소담의 매듭 풀기", WhistleChoice.FREE_BOTH),
        WINDOW("오두막 창문으로 다가가기", WhistleChoice.WHISTLE_FOLLOW),
        STREET("골목에서 두 사람 지켜보기", WhistleChoice.OTHER_MORE);

        final String label;
        final WhistleChoice choice;

        LandingSample(String label, WhistleChoice choice) {
            this.label = label;
            this.choice = choice;
        }
    }

    // Playtest shortcut replays an actual 2A route instead of fabricating a save.
    void previewRoad(boolean collectKey) { previewRoad(collectKey,true); }
    private void previewRoad(boolean collectKey, boolean liftOpen) {
        restart();
        for (int i = 0; i < 5000 && beat != Beat.ROAD_HALT; i++) {
            Beat current = beat;
            switch (current) {
                case CHOICE -> choose(Repair.GRIP);
                case POST_CHOICE -> chooseAtPost(true);
                case DIKE_CHOICE -> chooseAtDike(true);
                case STOREHOUSE_CHOICE -> chooseAtStorehouse(StorehouseChoice.WINDOW);
                case RESCUE_CHOICE -> chooseRescue(RescueChoice.THROW);
                case OFFICE_CHOICE -> chooseAtOffice(OfficeChoice.CHASE);
                case DUTY_CHOICE -> chooseDuty(Duty.WHEEL);
                case WIND_CHOICE -> chooseGate(GateChoice.LOCK);
                case BOAT_CHOICE -> chooseBoat(BoatChoice.SECURE);
                case JUNCTION_CHOICE -> chooseAtJunction(JunctionChoice.POST);
                case PAPER_CHOICE -> choosePaper(PaperChoice.TAKE);
                case LEDGER_CHOICE -> chooseLedger(LedgerChoice.SHOW);
                case ALARM_CHOICE -> chooseAlarm(AlarmChoice.WAREHOUSE);
                case FIRE_CHOICE -> chooseFire(FireChoice.LURE);
                case ESCORT_CHOICE -> chooseEscort(EscortChoice.REPORT);
                case SEARCH_CHOICE -> chooseAlley(AlleyChoice.POUCH);
                case SHADOW_CHOICE -> chooseAlley(AlleyChoice.WARN);
                case APPROACH_CHOICE -> chooseAlley(AlleyChoice.DOOR);
                case FORK_CHOICE -> chooseEmber(EmberChoice.REPORT);
                case PEEK_CHOICE -> chooseEmber(EmberChoice.PEEK);
                case BLADE_CHOICE -> chooseEmber(EmberChoice.SHOUT);
                case SLICE_CHOICE -> chooseEntry(EntryChoice.KNOCK);
                case HIDE_CHOICE -> chooseEntry(EntryChoice.RUN);
                case FIGHT_CHOICE -> chooseEntry(EntryChoice.FOLLOW);
                case HUSH_CHOICE -> chooseSignal(SignalChoice.CHASE);
                case CELLAR_CHOICE -> chooseCellar(collectKey ? CellarChoice.CLOTH : CellarChoice.FOLLOW);
                case EXIT_CHOICE -> chooseExit(ExitChoice.CART);
                default -> {
                    if (current.action() != null) finishAction(current, (current != Beat.LIFT_TEST && current != Beat.LIFT_SORE) || liftOpen);
                    else beat = current.next(this);
                }
            }
            if (beat == current) throw new IllegalStateException("Road preview stuck: " + current);
        }
        if (beat != Beat.ROAD_HALT) throw new IllegalStateException("Road preview missed the chapter");
    }

    // Replay the same actual 2A story, then choose the alternative 3B route.
    void previewEntrance(boolean collectKey, ExitChoice route) { previewEntrance(collectKey,route,true); }
    private void previewEntrance(boolean collectKey, ExitChoice route, boolean liftOpen) {
        if (route != ExitChoice.DISGUISE && route != ExitChoice.TIMEOUT) throw new IllegalArgumentException();
        previewRoad(collectKey,liftOpen);
        if (!rewindChoice() || beat != Beat.EXIT_CHOICE) throw new IllegalStateException("Missing 2A choice");
        chooseExit(route);
        for (int i=0; i<100 && !beat.isEntranceScene(); i++) {
            Beat prior=beat; beat=beat.next(this);
            if (beat==prior) throw new IllegalStateException("3B preview stuck "+beat);
        }
        if (!beat.isEntranceScene()) throw new IllegalStateException("3B preview missed route");
    }

    // Replay from a real 2A start and apply the entrance decision.
    void previewGuardWatch(boolean collectKey, ExitChoice route, EntranceChoice entry, boolean liftOpen) {
        previewEntrance(collectKey,route,liftOpen);
        for (int i=0; i<100 && !beat.isGuardWatchScene(); i++) {
            Beat prior=beat;
            if (beat.isEntranceChoice()) chooseEntrance(entry); else beat=beat.next(this);
            if (beat==prior) throw new IllegalStateException("3B watch preview stuck "+beat);
        }
        if (!beat.isGuardWatchScene() || entranceChoice!=entry) throw new IllegalStateException("3B watch preview missed route");
    }

    void previewGuardScout(boolean collectKey, ExitChoice route, EntranceChoice entry,
            boolean liftOpen, GuardWatchChoice watch) {
        previewGuardWatch(collectKey,route,entry,liftOpen);
        for (int i=0; i<100 && !beat.isGuardScoutScene(); i++) {
            Beat prior=beat;
            if (beat.isGuardWatchChoice()) chooseGuardWatch(watch); else beat=beat.next(this);
            if (prior==beat) throw new IllegalStateException("3B scout preview stuck "+beat);
        }
        if (!beat.isGuardScoutScene() || guardWatchChoice!=watch)
            throw new IllegalStateException("3B scout preview missed route");
    }

    // Replay the actual scene 26 track for each 27 shortcut; no invented knowledge.
    void previewHold(RoadChoice route) {
        if (route == RoadChoice.UNRECORDED) throw new IllegalArgumentException();
        previewRoad(true);
        for (int i = 0; i < 100 && !beat.isHoldScene(); i++) {
            Beat prior = beat;
            if (beat == Beat.ROAD_PICK) chooseRoad(route);
            else beat = beat.next(this);
            if (beat == prior) throw new IllegalStateException("Hold preview stuck: " + prior);
        }
        if (!beat.isHoldScene() || roadChoice != route) throw new IllegalStateException("Hold preview missed route");
    }

    // Replay actual scene 27 outcomes for the test-app checkpoint shortcuts.
    void previewCargo(RoadChoice route, HoldChoice decision) {
        if (decision == HoldChoice.UNRECORDED) throw new IllegalArgumentException();
        previewHold(route);
        for (int i = 0; i < 100 && !beat.isCargoScene(); i++) {
            Beat prior = beat;
            if (beat == Beat.HOLD_PICK) chooseHold(decision);
            else beat = beat.next(this);
            if (beat == prior) throw new IllegalStateException("Cargo preview stuck: " + prior);
        }
        if (!beat.isCargoScene() || holdChoice != decision || roadChoice != route)
            throw new IllegalStateException("Cargo preview missed route");
    }

    void previewAnvil(RoadChoice route, HoldChoice hold, CargoChoice cargo) {
        if (cargo == CargoChoice.UNRECORDED) throw new IllegalArgumentException();
        previewCargo(route, hold);
        for (int i = 0; i < 100 && !beat.isAnvilScene(); i++) {
            Beat prior = beat;
            if (beat == Beat.CARGO_PICK) chooseCargo(cargo);
            else beat = beat.next(this);
            if (beat == prior) throw new IllegalStateException("Anvil preview stuck: " + prior);
        }
        if (!beat.isAnvilScene() || cargoChoice != cargo || holdChoice != hold || roadChoice != route)
            throw new IllegalStateException("Anvil preview missed route");
    }

    void previewOutlet(RoadChoice road, HoldChoice hold, CargoChoice cargo, AnvilChoice anvil) {
        if (anvil == AnvilChoice.UNRECORDED) throw new IllegalArgumentException();
        previewAnvil(road, hold, cargo);
        for (int i = 0; i < 100 && !beat.isOutletScene(); i++) {
            Beat prior = beat;
            if (beat == Beat.ANVIL_PICK) chooseAnvil(anvil);
            else beat = beat.next(this);
            if (beat == prior) throw new IllegalStateException("Outlet preview stuck: " + prior);
        }
        if (!beat.isOutletScene() || anvilChoice != anvil || cargoChoice != cargo
                || holdChoice != hold || roadChoice != road) throw new IllegalStateException("Outlet preview missed route");
    }

    void previewPassage(RoadChoice road, HoldChoice hold, CargoChoice cargo, AnvilChoice anvil, OutletChoice outlet) {
        if (outlet == OutletChoice.UNRECORDED) throw new IllegalArgumentException();
        previewOutlet(road, hold, cargo, anvil);
        for (int i = 0; i < 100 && !beat.isPassageScene(); i++) {
            Beat prior = beat;
            if (beat == Beat.OUTLET_PICK) chooseOutlet(outlet);
            else beat = beat.next(this);
            if (beat == prior) throw new IllegalStateException("Passage preview stuck: " + prior);
        }
        if (!beat.isPassageScene() || outletChoice != outlet || anvilChoice != anvil || cargoChoice != cargo
                || holdChoice != hold || roadChoice != road) throw new IllegalStateException("Passage preview missed route");
    }

    void previewTrust(RoadChoice road, HoldChoice hold, CargoChoice cargo, AnvilChoice anvil,
                      OutletChoice outlet, PassageChoice passage) {
        if (passage == PassageChoice.UNRECORDED) throw new IllegalArgumentException();
        previewPassage(road, hold, cargo, anvil, outlet);
        for (int i = 0; i < 100 && !beat.isTrustScene(); i++) {
            Beat prior = beat;
            if (beat.isPassageChoice()) choosePassage(passage);
            else beat = beat.next(this);
            if (beat == prior) throw new IllegalStateException("Trust preview stuck: " + prior);
        }
        if (!beat.isTrustScene() || passageChoice != passage || outletChoice != outlet || anvilChoice != anvil
                || cargoChoice != cargo || holdChoice != hold || roadChoice != road)
            throw new IllegalStateException("Trust preview missed route");
    }

    void previewCross(RoadChoice road, HoldChoice hold, CargoChoice cargo, AnvilChoice anvil,
                      OutletChoice outlet, PassageChoice passage, TrustChoice trust) {
        if (trust == TrustChoice.UNRECORDED) throw new IllegalArgumentException();
        previewTrust(road, hold, cargo, anvil, outlet, passage);
        for (int i = 0; i < 100 && !beat.isCrossScene(); i++) {
            Beat prior = beat;
            if (beat.isTrustChoice()) chooseTrust(trust);
            else beat = beat.next(this);
            if (beat == prior) throw new IllegalStateException("Cross preview stuck: " + prior);
        }
        if (!beat.isCrossScene() || trustChoice != trust || passageChoice != passage || outletChoice != outlet
                || anvilChoice != anvil || cargoChoice != cargo || holdChoice != hold || roadChoice != road)
            throw new IllegalStateException("Cross preview missed route");
    }

    void previewLead(RoadChoice road, HoldChoice hold, CargoChoice cargo, AnvilChoice anvil,
                     OutletChoice outlet, PassageChoice passage, TrustChoice trust, CrossChoice cross) {
        if (cross == CrossChoice.UNRECORDED) throw new IllegalArgumentException();
        previewCross(road, hold, cargo, anvil, outlet, passage, trust);
        for (int i = 0; i < 100 && !beat.isLeadScene(); i++) {
            Beat prior = beat;
            if (beat.isCrossChoice()) chooseCross(cross);
            else beat = beat.next(this);
            if (beat == prior) throw new IllegalStateException("Lead preview stuck: " + prior);
        }
        if (!beat.isLeadScene() || crossChoice != cross || trustChoice != trust || passageChoice != passage
                || outletChoice != outlet || anvilChoice != anvil || cargoChoice != cargo
                || holdChoice != hold || roadChoice != road)
            throw new IllegalStateException("Lead preview missed route");
    }

    void previewTurn(RoadChoice road, HoldChoice hold, CargoChoice cargo, AnvilChoice anvil,
            OutletChoice outlet, PassageChoice passage, TrustChoice trust, CrossChoice cross, LeadChoice lead) {
        previewLead(road, hold, cargo, anvil, outlet, passage, trust, cross);
        for (int i=0; i<100 && !beat.isTurnScene(); i++) {
            Beat prior = beat;
            if (beat.isLeadChoice()) chooseLead(lead); else beat = beat.next(this);
            if (prior == beat) throw new IllegalStateException("Turn preview stuck " + beat);
        }
        if (!beat.isTurnScene() || leadChoice != lead || turnChoice != TurnChoice.UNRECORDED) throw new IllegalStateException("Turn preview missed");
    }

    void previewTransfer(RoadChoice road, HoldChoice hold, CargoChoice cargo, AnvilChoice anvil,
            OutletChoice outlet, PassageChoice passage, TrustChoice trust, CrossChoice cross, LeadChoice lead, TurnChoice turn) {
        previewTurn(road,hold,cargo,anvil,outlet,passage,trust,cross,lead);
        for (int i=0; i<100 && !beat.isTransferScene(); i++) {
            Beat prior = beat;
            if (beat.isTurnChoice()) chooseTurn(turn); else beat = beat.next(this);
            if (prior == beat) throw new IllegalStateException("Transfer preview stuck " + beat);
        }
        if (!beat.isTransferScene() || turnChoice != turn || transferChoice != TransferChoice.UNRECORDED)
            throw new IllegalStateException("Transfer preview missed");
    }

    void previewDepart(RoadChoice road, HoldChoice hold, CargoChoice cargo, AnvilChoice anvil,
            OutletChoice outlet, PassageChoice passage, TrustChoice trust, CrossChoice cross, LeadChoice lead,
            TurnChoice turn, TransferChoice transfer) {
        previewTransfer(road,hold,cargo,anvil,outlet,passage,trust,cross,lead,turn);
        for (int i=0; i<100 && !beat.isDepartScene(); i++) {
            Beat prior=beat;
            if (beat.isTransferChoice()) chooseTransfer(transfer); else beat=beat.next(this);
            if (prior==beat) throw new IllegalStateException("Departure preview stuck " + beat);
        }
        if (!beat.isDepartScene() || transferChoice!=transfer || departChoice!=DepartChoice.UNRECORDED)
            throw new IllegalStateException("Departure preview missed");
    }

    void previewFinale(RoadChoice road, HoldChoice hold, CargoChoice cargo, AnvilChoice anvil,
            OutletChoice outlet, PassageChoice passage, TrustChoice trust, CrossChoice cross, LeadChoice lead,
            TurnChoice turn, TransferChoice transfer, DepartChoice depart) {
        previewDepart(road,hold,cargo,anvil,outlet,passage,trust,cross,lead,turn,transfer);
        for (int i=0; i<100 && !beat.isFinaleScene(); i++) {
            Beat prior=beat;
            if (beat.isDepartChoice()) chooseDepart(depart); else beat=beat.next(this);
            if (prior==beat) throw new IllegalStateException("Finale preview stuck " + beat);
        }
        if (!beat.isFinaleScene() || departChoice!=depart || finaleChoice!=FinaleChoice.UNRECORDED)
            throw new IllegalStateException("Finale preview missed");
    }

    void previewLanding(LandingSample sample) {
        restart();
        repair = Repair.GRIP;
        postChoice = PostChoice.WAIT;
        dikeChoice = DikeChoice.BRIDGE;
        storehouseChoice = StorehouseChoice.DOOR;
        rescueChoice = RescueChoice.THROW;
        officeChoice = OfficeChoice.FREE_KEEPER;
        duty = Duty.LANDING;
        boatChoice = BoatChoice.SECURE;
        junctionChoice = JunctionChoice.POST;
        paperChoice = PaperChoice.TAKE;
        ledgerChoice = LedgerChoice.SHOW;
        alarmChoice = AlarmChoice.PURSUE;
        switch (sample) {
            case PAPER, FIRE -> {
                riverChoice = RiverChoice.FREE;
                bankChoice = sample == LandingSample.PAPER ? BankChoice.WAREHOUSE : BankChoice.BOATMAN;
                bankOutcome = BankOutcome.BLOCKED;
            }
            case WATER, WINDOW -> {
                riverChoice = RiverChoice.HIDE;
                bankChoice = BankChoice.BOAT;
                bankOutcome = BankOutcome.READ;
                whistleOutcome = WhistleOutcome.QUIET;
            }
            case FILE -> {
                riverChoice = RiverChoice.TIMEOUT;
                bankChoice = BankChoice.ACCEPT;
                whistleOutcome = WhistleOutcome.MEMORIZED;
            }
            case ROPE -> {
                riverChoice = RiverChoice.TIMEOUT;
                bankChoice = BankChoice.TIMEOUT;
                whistleOutcome = WhistleOutcome.FREED;
            }
            case STREET -> {
                riverChoice = RiverChoice.TIMEOUT;
                bankChoice = BankChoice.ESCAPE;
                bankOutcome = BankOutcome.ESCAPED;
            }
        }
        beat = sample.choice.prompt;
        chooseWhistle(beat, sample.choice);
        beat = beat.next(this);
    }

    void chooseLanding(Beat expected, LandingChoice choice) {
        if (beat != expected || !beat.isLandingChoice() || choice.prompt != expected) return;
        landingChoice = choice;
        beat = choice.result;
    }

    void chooseWhistle(Beat expected, WhistleChoice choice) {
        if (beat != expected || !beat.isWhistleChoice() || choice.prompt != expected) return;
        whistleChoice = choice;
        beat = choice == WhistleChoice.FERRY_CROSS && !canCrossByBoat() ? Beat.FERRY_BORROW : choice.result;
    }

    void chooseBank(Beat expected, BankChoice choice) {
        if (beat != expected || !beat.isBankChoice()) return;
        if (choice != BankChoice.TIMEOUT && choice.prompt != beat) return;
        bankChoice = choice;
        beat = switch (choice) {
            case WAREHOUSE -> Beat.SODAM_TO_FIRE;
            case BOATMAN -> Beat.SODAM_TO_ROAD;
            case DIKE -> Beat.REED_CHASE;
            case BOAT -> canCrossByBoat() ? Beat.REED_FOUND : Beat.REED_GONE;
            case ACCEPT -> Beat.PIER_ACCEPT;
            case ESCAPE -> Beat.PIER_READY;
            case TIMEOUT -> switch (beat) {
                case SODAM_CHOICE -> Beat.SODAM_SEEN;
                case REED_CHOICE -> Beat.REED_TIMEOUT;
                default -> Beat.PIER_LATE;
            };
            default -> throw new IllegalStateException();
        };
    }

    void chooseRiver(RiverChoice choice) {
        if (beat != Beat.RIVER_CHOICE || choice == RiverChoice.UNRECORDED) return;
        riverChoice = choice;
        beat = choice.result;
    }

    void chooseCellar(CellarChoice choice) {
        if (beat != Beat.CELLAR_CHOICE || choice == CellarChoice.UNRECORDED) return;
        cellarChoice = choice;
        beat = choice.result;
    }

    void chooseExit(ExitChoice choice) {
        if (beat != Beat.EXIT_CHOICE || choice == ExitChoice.UNRECORDED) return;
        exitChoice = choice;
        beat = choice.result;
    }

    void chooseRoad(RoadChoice choice) {
        if (beat != Beat.ROAD_PICK || exitChoice != ExitChoice.CART || choice == RoadChoice.UNRECORDED) return;
        roadChoice = choice;
        beat = choice.result;
    }

    void chooseHold(HoldChoice choice) {
        if (beat != Beat.HOLD_PICK || exitChoice != ExitChoice.CART
                || roadChoice == RoadChoice.UNRECORDED || choice == HoldChoice.UNRECORDED) return;
        holdChoice = choice;
        beat = choice.result;
    }

    void chooseCargo(CargoChoice choice) {
        if (beat != Beat.CARGO_PICK || exitChoice != ExitChoice.CART
                || roadChoice == RoadChoice.UNRECORDED || holdChoice == HoldChoice.UNRECORDED
                || choice == CargoChoice.UNRECORDED) return;
        cargoChoice = choice;
        beat = choice.result;
    }

    void chooseAnvil(AnvilChoice choice) {
        if (beat != Beat.ANVIL_PICK || exitChoice != ExitChoice.CART
                || roadChoice == RoadChoice.UNRECORDED || holdChoice == HoldChoice.UNRECORDED
                || cargoChoice == CargoChoice.UNRECORDED || choice == AnvilChoice.UNRECORDED) return;
        anvilChoice = choice;
        beat = choice.result;
    }

    void chooseOutlet(OutletChoice choice) {
        if (beat != Beat.OUTLET_PICK || exitChoice != ExitChoice.CART
                || roadChoice == RoadChoice.UNRECORDED || holdChoice == HoldChoice.UNRECORDED
                || cargoChoice == CargoChoice.UNRECORDED || anvilChoice == AnvilChoice.UNRECORDED
                || choice == OutletChoice.UNRECORDED) return;
        outletChoice = choice;
        beat = choice.result;
    }

    void choosePassage(PassageChoice choice) {
        if (!beat.isPassageChoice() || exitChoice != ExitChoice.CART || outletChoice == OutletChoice.UNRECORDED
                || choice == PassageChoice.UNRECORDED
                || (beat == Beat.PASSAGE_YARD_PICK) != (outletChoice == OutletChoice.EXIT)) return;
        passageChoice = choice;
        beat = choice.resultFor(this);
    }

    void chooseTrust(TrustChoice choice) {
        if (!beat.isTrustChoice() || exitChoice != ExitChoice.CART || outletChoice == OutletChoice.UNRECORDED
                || passageChoice == PassageChoice.UNRECORDED || choice == TrustChoice.UNRECORDED
                || (beat == Beat.TRUST_OUT_PICK) != (outletChoice == OutletChoice.EXIT)) return;
        trustChoice = choice;
        beat = choice.resultFor(this);
    }

    void chooseCross(CrossChoice choice) {
        if (!beat.isCrossChoice() || exitChoice != ExitChoice.CART || outletChoice == OutletChoice.UNRECORDED
                || passageChoice == PassageChoice.UNRECORDED || trustChoice == TrustChoice.UNRECORDED
                || choice == CrossChoice.UNRECORDED || (beat == Beat.CROSS_OUT_PICK) != (outletChoice == OutletChoice.EXIT)) return;
        crossChoice = choice;
        beat = choice.resultFor(this);
    }

    Beat leadPrompt() {
        if (crossChoice == CrossChoice.UNRECORDED || outletChoice == OutletChoice.UNRECORDED)
            throw new IllegalStateException("Missing scene 33 choice");
        if (outletChoice == OutletChoice.EXIT)
            return crossChoice == CrossChoice.TRACE ? Beat.LEAD_CART_PICK : Beat.LEAD_GUARD_PICK;
        return crossChoice == CrossChoice.TRACE ? Beat.LEAD_STAIR_PICK : Beat.LEAD_CELL_PICK;
    }

    void chooseLead(LeadChoice choice) {
        if (!beat.isLeadChoice() || exitChoice != ExitChoice.CART || outletChoice == OutletChoice.UNRECORDED
                || passageChoice == PassageChoice.UNRECORDED || trustChoice == TrustChoice.UNRECORDED
                || crossChoice == CrossChoice.UNRECORDED || leadChoice != LeadChoice.UNRECORDED
                || choice == LeadChoice.UNRECORDED || beat != leadPrompt()) return;
        leadChoice = choice;
        beat = choice.resultFor(this);
    }

    Beat turnPrompt() {
        return switch (leadPrompt()) {
            case LEAD_CART_PICK -> Beat.TURN_CART_PICK;
            case LEAD_GUARD_PICK -> Beat.TURN_GUARD_PICK;
            case LEAD_STAIR_PICK -> Beat.TURN_STAIR_PICK;
            case LEAD_CELL_PICK -> Beat.TURN_CELL_PICK;
            default -> throw new IllegalStateException();
        };
    }
    void chooseTurn(TurnChoice choice) {
        if (!beat.isTurnChoice() || leadChoice == LeadChoice.UNRECORDED || turnChoice != TurnChoice.UNRECORDED
                || choice == TurnChoice.UNRECORDED || beat != turnPrompt()) return;
        turnChoice = choice; beat = choice.resultFor(this);
    }
    Beat entrancePrompt() {
        return switch(exitChoice) {
            case DISGUISE -> Beat.BENTRY_MASK_PICK;
            case TIMEOUT -> Beat.BENTRY_SEEN_PICK;
            default -> throw new IllegalStateException("Not on chapter 3B");
        };
    }
    void chooseEntrance(EntranceChoice choice) {
        if (!beat.isEntranceChoice() || entranceChoice != EntranceChoice.UNRECORDED
                || choice == EntranceChoice.UNRECORDED || beat != entrancePrompt()) return;
        entranceChoice=choice; beat=choice.resultFor(this);
    }
    boolean receivedArmoryOrder() {
        return exitChoice==ExitChoice.DISGUISE && entranceChoice==EntranceChoice.ADVANCE
                && (beat.isBetween(Beat.BENTRY_MASK_ORDER, Beat.BENTRY_MASK_END) || beat.isGuardWatchScene() || beat.isGuardScoutScene());
    }
    boolean overheardShiftFragment() {
        return exitChoice==ExitChoice.DISGUISE && entranceChoice==EntranceChoice.CAUTION
                && (beat.isBetween(Beat.BENTRY_MASK_FRAGMENT, Beat.BENTRY_MASK_WAIT_END) || beat.isGuardWatchScene() || beat.isGuardScoutScene());
    }
    boolean recoveredArmoryCopy() {
        return exitChoice==ExitChoice.TIMEOUT && entranceChoice==EntranceChoice.CAUTION
                && (beat.isBetween(Beat.BENTRY_SEEN_CARRY, Beat.BENTRY_SEEN_TAKE_END) || beat.isGuardWatchScene() || beat.isGuardScoutScene());
    }
    boolean entryDelayed() {
        return entranceChoice==EntranceChoice.TIMEOUT
                || (exitChoice==ExitChoice.TIMEOUT && entranceChoice==EntranceChoice.CAUTION);
    }

    Beat guardWatchPrompt() {
        return switch(exitChoice) {
            case DISGUISE -> Beat.BWATCH_MASK_PICK;
            case TIMEOUT -> Beat.BWATCH_SEEN_PICK;
            default -> throw new IllegalStateException("Not on chapter 3B");
        };
    }
    void chooseGuardWatch(GuardWatchChoice choice) {
        if (!beat.isGuardWatchChoice() || entranceChoice==EntranceChoice.UNRECORDED
                || guardWatchChoice!=GuardWatchChoice.UNRECORDED || choice==GuardWatchChoice.UNRECORDED
                || beat!=guardWatchPrompt()) return;
        guardWatchChoice=choice; beat=choice.resultFor(this);
    }
    boolean knowsMessengerRoom() {
        return exitChoice==ExitChoice.DISGUISE && guardWatchChoice==GuardWatchChoice.ADVANCE
                && (beat.isBetween(Beat.BWATCH_MASK_TRACE_DOOR,Beat.BWATCH_MASK_TRACE_END) || beat.isGuardScoutScene());
    }
    boolean heardShiftRoster() {
        return exitChoice==ExitChoice.DISGUISE && guardWatchChoice==GuardWatchChoice.CAUTION
                && (beat.isBetween(Beat.BWATCH_MASK_GUARDS_REPLY,Beat.BWATCH_MASK_STAY_END) || beat.isGuardScoutScene());
    }
    boolean stoppedByGuard() {
        return exitChoice==ExitChoice.DISGUISE && guardWatchChoice==GuardWatchChoice.TIMEOUT
                && (beat.isBetween(Beat.BWATCH_MASK_LATE,Beat.BWATCH_MASK_LATE_END) || beat.isGuardScoutScene());
    }
    boolean seojinBeyondGate() {
        if (exitChoice==ExitChoice.TIMEOUT && beat.isGuardScoutScene()) return true;
        return exitChoice==ExitChoice.TIMEOUT && switch(guardWatchChoice) {
            case ADVANCE -> beat.isBetween(Beat.BWATCH_SEEN_JOIN,Beat.BWATCH_SEEN_JOIN_END);
            case CAUTION -> beat.isBetween(Beat.BWATCH_SEEN_STAY,Beat.BWATCH_SEEN_STAY_END);
            case TIMEOUT -> beat==Beat.BWATCH_SEEN_LATE_END;
            default -> false;
        };
    }
    boolean minuBeyondGate() {
        if (exitChoice==ExitChoice.TIMEOUT && beat.isGuardScoutScene()) {
            if (guardWatchChoice!=GuardWatchChoice.CAUTION) return true;
            return guardScoutChoice==GuardScoutChoice.ADVANCE && beat.isBetween(Beat.BSCOUT_REAR_CROSS,Beat.BSCOUT_REAR_UP_END)
                    || guardScoutChoice==GuardScoutChoice.TIMEOUT && beat.isBetween(Beat.BSCOUT_REAR_LATE_CROSS,Beat.BSCOUT_REAR_LATE_END);
        }
        return exitChoice==ExitChoice.TIMEOUT && switch(guardWatchChoice) {
            case ADVANCE -> beat.isBetween(Beat.BWATCH_SEEN_JOIN,Beat.BWATCH_SEEN_JOIN_END);
            case TIMEOUT -> beat==Beat.BWATCH_SEEN_LATE_END;
            default -> false;
        };
    }

    Beat guardScoutPrompt() {
        if (exitChoice==ExitChoice.DISGUISE)
            return guardWatchChoice==GuardWatchChoice.ADVANCE ? Beat.BSCOUT_TRACE_PICK : Beat.BSCOUT_BENCH_PICK;
        if (exitChoice==ExitChoice.TIMEOUT)
            return guardWatchChoice==GuardWatchChoice.CAUTION ? Beat.BSCOUT_REAR_PICK : Beat.BSCOUT_PAIR_PICK;
        throw new IllegalStateException("Not on chapter 3B");
    }
    void chooseGuardScout(GuardScoutChoice choice) {
        if (!beat.isGuardScoutChoice() || guardWatchChoice==GuardWatchChoice.UNRECORDED
                || guardScoutChoice!=GuardScoutChoice.UNRECORDED || choice==GuardScoutChoice.UNRECORDED
                || beat!=guardScoutPrompt()) return;
        guardScoutChoice=choice; beat=choice.resultFor(this);
    }
    boolean sawPaperHandoff() {
        return exitChoice==ExitChoice.DISGUISE && guardWatchChoice==GuardWatchChoice.ADVANCE
                && guardScoutChoice==GuardScoutChoice.ADVANCE
                && beat.isBetween(Beat.BSCOUT_TRACE_PAPER,Beat.BSCOUT_TRACE_PEEK_END);
    }
    boolean guardCheckingMessenger() {
        return exitChoice==ExitChoice.DISGUISE && guardWatchChoice!=GuardWatchChoice.ADVANCE
                && guardScoutChoice==GuardScoutChoice.ADVANCE && beat==Beat.BSCOUT_BENCH_ESCORT_END;
    }
    boolean knowsWaitingRoomDirection() {
        return exitChoice==ExitChoice.DISGUISE && guardWatchChoice!=GuardWatchChoice.ADVANCE
                && guardScoutChoice==GuardScoutChoice.CAUTION && beat.isBetween(Beat.BSCOUT_BENCH_NAME_REPLY,Beat.BSCOUT_BENCH_RIGHT_END);
    }
    boolean guardWatchingMinu() {
        return exitChoice==ExitChoice.DISGUISE && guardWatchChoice!=GuardWatchChoice.ADVANCE
                && guardScoutChoice==GuardScoutChoice.TIMEOUT && beat==Beat.BSCOUT_BENCH_WAIT_END;
    }
    boolean bothAtHatch() {
        return beat==Beat.BSCOUT_PAIR_UP_END || beat==Beat.BSCOUT_PAIR_LATE_END
                || beat==Beat.BSCOUT_REAR_UP_END || beat==Beat.BSCOUT_REAR_LATE_END;
    }
    boolean seojinClimbingAlone() { return beat==Beat.BSCOUT_REAR_SEND_END; }
    boolean waitingAtGate() { return beat==Beat.BSCOUT_PAIR_WAIT_END; }

    Beat finalePrompt() {
        return switch(departPrompt()) {
            case DEPART_CART_PICK -> Beat.FINALE_CART_PICK;
            case DEPART_NOTE_PICK -> Beat.FINALE_NOTE_PICK;
            case DEPART_OFFICE_PICK -> Beat.FINALE_OFFICE_PICK;
            case DEPART_ELDER_PICK -> Beat.FINALE_ELDER_PICK;
            case DEPART_GATE_PICK -> Beat.FINALE_GATE_PICK;
            default -> throw new IllegalStateException("Missing finale prompt");
        };
    }
    void chooseFinale(FinaleChoice choice) {
        if (!beat.isFinaleChoice() || departChoice == DepartChoice.UNRECORDED || finaleChoice != FinaleChoice.UNRECORDED
                || choice == FinaleChoice.UNRECORDED || beat != finalePrompt()) return;
        finaleChoice=choice; beat=choice.resultFor(this);
    }
    ChapterFourPath chapterFourPath() {
        return finaleChoice==FinaleChoice.UNRECORDED ? ChapterFourPath.UNDECIDED
            : finaleChoice==FinaleChoice.TRACE ? ChapterFourPath.TRACE : ChapterFourPath.RESCUE;
    }
    private boolean finaleSeen(Beat prompt, Beat first) {
        return departChoice!=DepartChoice.UNRECORDED && beat.ordinal()>=Beat.FINALE_CART_WORKER.ordinal()
            && finalePrompt()==prompt && beat.ordinal()>=first.ordinal();
    }
    private boolean finaleObserved(Beat prompt, FinaleChoice choice, Beat first) {
        return finaleChoice==choice && finaleSeen(prompt,first);
    }
    boolean heardCartCivilianPlea() { return finaleSeen(Beat.FINALE_CART_PICK, Beat.FINALE_CART_PLEA); }
    boolean reportedForkGuard() { return finaleObserved(Beat.FINALE_CART_PICK, FinaleChoice.AID, Beat.FINALE_CART_AID); }
    boolean followedCartEscort() { return finaleObserved(Beat.FINALE_CART_PICK, FinaleChoice.TRACE, Beat.FINALE_CART_TRACE); }
    boolean heardRoadWitness() { return finaleSeen(Beat.FINALE_NOTE_PICK, Beat.FINALE_NOTE_TELL); }
    boolean roadWitnessAgreedToWalk() { return finaleObserved(Beat.FINALE_NOTE_PICK, FinaleChoice.AID, Beat.FINALE_NOTE_AID); }
    boolean roadWitnessLeftAtEave() { return finaleObserved(Beat.FINALE_NOTE_PICK, FinaleChoice.TRACE, Beat.FINALE_NOTE_TRACE); }
    boolean followedBlueManAtGate() { return finaleObserved(Beat.FINALE_NOTE_PICK, FinaleChoice.TRACE, Beat.FINALE_NOTE_TRACE_FOLLOW); }
    boolean heardOfficeNameMismatch() { return finaleSeen(Beat.FINALE_OFFICE_PICK, Beat.FINALE_OFFICE_REPLY); }
    boolean officeWitnessAgreedToWalk() { return finaleObserved(Beat.FINALE_OFFICE_PICK, FinaleChoice.AID, Beat.FINALE_OFFICE_AID_REPLY); }
    boolean followedPaperCarrier() { return finaleObserved(Beat.FINALE_OFFICE_PICK, FinaleChoice.TRACE, Beat.FINALE_OFFICE_TRACE); }
    boolean tanReturnedToElder() { return finaleSeen(Beat.FINALE_ELDER_PICK, Beat.FINALE_ELDER_MEET); }
    boolean heardTanReport() { return finaleSeen(Beat.FINALE_ELDER_PICK, Beat.FINALE_ELDER_TELL); }
    boolean elderWithTanInShelter() { return finaleObserved(Beat.FINALE_ELDER_PICK, FinaleChoice.TRACE, Beat.FINALE_ELDER_TRACE); }
    boolean elderReadyToMoveWithTan() { return finaleObserved(Beat.FINALE_ELDER_PICK, FinaleChoice.AID, Beat.FINALE_ELDER_AID); }
    boolean heardGateWitness() { return finaleSeen(Beat.FINALE_GATE_PICK, Beat.FINALE_GATE_TELL); }
    boolean gateWitnessAgreedToWalk() { return finaleObserved(Beat.FINALE_GATE_PICK, FinaleChoice.AID, Beat.FINALE_GATE_AID); }
    boolean gateWitnessSheltered() { return finaleObserved(Beat.FINALE_GATE_PICK, FinaleChoice.TRACE, Beat.FINALE_GATE_TRACE); }
    boolean enteredFinaleGate() { return finaleObserved(Beat.FINALE_GATE_PICK, FinaleChoice.TRACE, Beat.FINALE_GATE_TRACE_ENTER); }

    Beat departPrompt() {
        return switch(transferPrompt()) {
            case TRANSFER_CART_PICK -> Beat.DEPART_CART_PICK;
            case TRANSFER_NOTE_PICK -> Beat.DEPART_NOTE_PICK;
            case TRANSFER_OFFICE_PICK -> Beat.DEPART_OFFICE_PICK;
            case TRANSFER_ESCORT_PICK -> transferChoice == TransferChoice.ADVANCE ? Beat.DEPART_ELDER_PICK : Beat.DEPART_GATE_PICK;
            default -> throw new IllegalStateException("Missing depart prompt");
        };
    }
    void chooseDepart(DepartChoice choice) {
        if (!beat.isDepartChoice() || transferChoice == TransferChoice.UNRECORDED || departChoice != DepartChoice.UNRECORDED
                || choice == DepartChoice.UNRECORDED || beat != departPrompt()) return;
        departChoice = choice; beat = choice.resultFor(this);
    }
    private boolean departObserved(Beat prompt, DepartChoice answer, Beat first) {
        return transferChoice != TransferChoice.UNRECORDED && beat.ordinal() >= Beat.DEPART_CART_CONTENT.ordinal()
            && departPrompt()==prompt && departChoice==answer && beat.ordinal()>=first.ordinal();
    }
    boolean heardCartPeopleOrder() { return transferChoice != TransferChoice.UNRECORDED && departPrompt()==Beat.DEPART_CART_PICK && beat.ordinal()>=Beat.DEPART_CART_ORDER.ordinal(); }
    boolean knowsWorkerRoad() { return departObserved(Beat.DEPART_CART_PICK, DepartChoice.ADVANCE, Beat.DEPART_CART_WORKER_END); }
    boolean knowsLanternRoad() { return departObserved(Beat.DEPART_CART_PICK, DepartChoice.ALTERNATE, Beat.DEPART_CART_LANTERN_END); }
    boolean heardShopDirections() { return departObserved(Beat.DEPART_NOTE_PICK, DepartChoice.ADVANCE, Beat.DEPART_NOTE_REPLY); }
    boolean sawMessengerYard() { return departObserved(Beat.DEPART_NOTE_PICK, DepartChoice.ALTERNATE, Beat.DEPART_NOTE_FOLLOW); }
    boolean sawDepartSideStairs() { return transferChoice != TransferChoice.UNRECORDED && departPrompt()==Beat.DEPART_OFFICE_PICK && beat.ordinal()>=Beat.DEPART_OFFICE_MEET.ordinal(); }
    boolean sawReopenedEscortGate() { return transferChoice != TransferChoice.UNRECORDED && departPrompt()==Beat.DEPART_GATE_PICK && beat.ordinal()>=Beat.DEPART_GATE_KEEPER.ordinal(); }
    boolean sawUpperCourtyard() { return departObserved(Beat.DEPART_OFFICE_PICK, DepartChoice.ADVANCE, Beat.DEPART_OFFICE_UP); }
    boolean reachedSideRoom() { return departObserved(Beat.DEPART_OFFICE_PICK, DepartChoice.ALTERNATE, Beat.DEPART_OFFICE_SIDE_END); }
    boolean heardElderNameMismatch() { return transferChoice == TransferChoice.ADVANCE && departPrompt()==Beat.DEPART_ELDER_PICK && beat.ordinal()>=Beat.DEPART_ELDER_TELL.ordinal(); }
    boolean movingElder() { return departObserved(Beat.DEPART_ELDER_PICK, DepartChoice.ADVANCE, Beat.DEPART_ELDER_MOVE); }
    boolean heardElderOtherVoices() { return departObserved(Beat.DEPART_ELDER_PICK, DepartChoice.ALTERNATE, Beat.DEPART_ELDER_REPLY); }
    boolean enteredEscortPassage() { return departObserved(Beat.DEPART_GATE_PICK, DepartChoice.ADVANCE, Beat.DEPART_GATE_ENTER); }

    Beat transferPrompt() {
        return switch(turnPrompt()) {
            case TURN_CART_PICK -> Beat.TRANSFER_CART_PICK;
            case TURN_GUARD_PICK -> Beat.TRANSFER_NOTE_PICK;
            case TURN_STAIR_PICK -> Beat.TRANSFER_OFFICE_PICK;
            case TURN_CELL_PICK -> Beat.TRANSFER_ESCORT_PICK;
            default -> throw new IllegalStateException("Missing transfer prompt");
        };
    }
    void chooseTransfer(TransferChoice choice) {
        if (!beat.isTransferChoice() || turnChoice == TurnChoice.UNRECORDED || transferChoice != TransferChoice.UNRECORDED
                || choice == TransferChoice.UNRECORDED || beat != transferPrompt()) return;
        transferChoice = choice; beat = choice.resultFor(this);
    }
    // Observations are gated by route, recorded choice and reached beat, not copied between branches.
    private boolean transferObserved(Beat prompt, TransferChoice answer, Beat first) {
        return turnChoice != TurnChoice.UNRECORDED && beat.ordinal() >= Beat.TRANSFER_CART_FOLLOW.ordinal() && transferPrompt() == prompt
            && transferChoice == answer && beat.ordinal() >= first.ordinal();
    }
    boolean sawCartClothes() { return transferObserved(Beat.TRANSFER_CART_PICK, TransferChoice.ADVANCE, Beat.TRANSFER_CART_CONTENT); }
    boolean knowsCartSideGate() { return transferObserved(Beat.TRANSFER_CART_PICK, TransferChoice.ALTERNATE, Beat.TRANSFER_CART_GATE); }
    boolean readPickupNote() { return transferObserved(Beat.TRANSFER_NOTE_PICK, TransferChoice.ADVANCE, Beat.TRANSFER_NOTE_READ); }
    boolean knowsCivilianEntrance() { return transferObserved(Beat.TRANSFER_NOTE_PICK, TransferChoice.ALTERNATE, Beat.TRANSFER_NOTE_DOOR); }
    boolean sawSideExitStairs() { return transferObserved(Beat.TRANSFER_OFFICE_PICK, TransferChoice.ADVANCE, Beat.TRANSFER_OFFICE_FOLLOW); }
    boolean sawWorkTallies() { return transferObserved(Beat.TRANSFER_OFFICE_PICK, TransferChoice.ALTERNATE, Beat.TRANSFER_OFFICE_READ); }
    boolean shelteredOlderMan() { return transferObserved(Beat.TRANSFER_ESCORT_PICK, TransferChoice.ADVANCE, Beat.TRANSFER_ESCORT_AID); }
    boolean knowsEscortGate() { return transferObserved(Beat.TRANSFER_ESCORT_PICK, TransferChoice.ALTERNATE, Beat.TRANSFER_ESCORT_GATE); }

    boolean sawLoadedCart() { return outletChoice == OutletChoice.EXIT && crossChoice == CrossChoice.TRACE && beat.ordinal() >= Beat.TURN_CART_LOAD.ordinal(); }
    boolean sawEscortedMen() { return outletChoice != OutletChoice.EXIT && outletChoice != OutletChoice.UNRECORDED && crossChoice != CrossChoice.TRACE && beat.ordinal() >= Beat.TURN_CELL_MOVE.ordinal(); }
    boolean companionWaitingBelow() { return passageCompanion() && enteredUpperStore() && beat.ordinal() < Beat.TRANSFER_STAIR_REJOIN.ordinal(); }
    boolean followsLoadedCart() { return turnChoice == TurnChoice.ADVANCE && outletChoice == OutletChoice.EXIT && crossChoice == CrossChoice.TRACE && beat.ordinal() >= Beat.TURN_CART_FOLLOW.ordinal(); }
    boolean sawCargoStaging() { return turnChoice == TurnChoice.ALTERNATE && outletChoice == OutletChoice.EXIT && crossChoice == CrossChoice.TRACE && beat.ordinal() >= Beat.TURN_CART_PEEK.ordinal(); }
    boolean reportedManbokToPost() { return turnChoice == TurnChoice.ADVANCE && outletChoice == OutletChoice.EXIT && crossChoice != CrossChoice.TRACE && beat.ordinal() >= Beat.TURN_GUARD_REPORT.ordinal(); }
    boolean sawPostPaperHandoff() { return turnChoice == TurnChoice.ALTERNATE && outletChoice == OutletChoice.EXIT && crossChoice != CrossChoice.TRACE && beat.ordinal() >= Beat.TURN_GUARD_PAPER.ordinal(); }
    boolean enteredUpperStore() { return turnChoice == TurnChoice.ADVANCE && outletChoice != OutletChoice.EXIT && crossChoice == CrossChoice.TRACE && hasWoodPass() && beat.ordinal() >= Beat.TURN_STAIR_ADMIT.ordinal(); }
    boolean knowsUpperYardLoading() { return enteredUpperStore() && beat.ordinal() >= Beat.TURN_STAIR_ORDER.ordinal(); }
    boolean keeperSawMinu() { return turnChoice == TurnChoice.ADVANCE && outletChoice != OutletChoice.EXIT && crossChoice == CrossChoice.TRACE && beat.ordinal() >= Beat.TURN_STAIR_APPROACH.ordinal(); }
    boolean followsEscortedMen() { return turnChoice == TurnChoice.ADVANCE && outletChoice != OutletChoice.EXIT && crossChoice != CrossChoice.TRACE && beat.ordinal() >= Beat.TURN_CELL_FOLLOW.ordinal(); }
    boolean checkedEmptyCell() { return turnChoice == TurnChoice.ALTERNATE && outletChoice != OutletChoice.EXIT && crossChoice != CrossChoice.TRACE && beat.ordinal() >= Beat.TURN_CELL_INSPECT.ordinal(); }

    // New evidence only exists after the relevant observation, not at the prompt.
    boolean knowsRearDoorLocation() {
        return outletChoice == OutletChoice.EXIT && crossChoice == CrossChoice.TRACE && leadChoice == LeadChoice.ADVANCE
                && beat.ordinal() >= Beat.LEAD_CART_REAR_SEE.ordinal();
    }

    boolean knowsEmptyCartLocation() {
        return outletChoice == OutletChoice.EXIT && crossChoice == CrossChoice.TRACE && leadChoice == LeadChoice.ALTERNATE
                && beat.ordinal() >= Beat.LEAD_CART_YARD.ordinal();
    }

    boolean knowsPatrolDirections() {
        return outletChoice == OutletChoice.EXIT && crossChoice != CrossChoice.TRACE && crossChoice != CrossChoice.UNRECORDED
                && leadChoice == LeadChoice.ADVANCE && beat.ordinal() >= Beat.LEAD_GUARD_REPLY.ordinal();
    }

    boolean sawPatrolPost() {
        return outletChoice == OutletChoice.EXIT && crossChoice != CrossChoice.TRACE && crossChoice != CrossChoice.UNRECORDED
                && leadChoice == LeadChoice.ALTERNATE && beat.ordinal() >= Beat.LEAD_GUARD_FOLLOW.ordinal();
    }

    boolean knowsBlacksmithMovesLast() {
        return outletChoice != OutletChoice.EXIT && outletChoice != OutletChoice.UNRECORDED && crossChoice == CrossChoice.TRACE
                && leadChoice == LeadChoice.ADVANCE && beat.ordinal() >= Beat.LEAD_STAIR_ORDER.ordinal();
    }

    boolean sawCellOccupantsNow() {
        return outletChoice != OutletChoice.EXIT && outletChoice != OutletChoice.UNRECORDED
                && crossChoice != CrossChoice.TRACE && crossChoice != CrossChoice.UNRECORDED
                && leadChoice == LeadChoice.ADVANCE && beat.ordinal() >= Beat.LEAD_CELL_PEEK.ordinal();
    }

    boolean knowsKeyHolderLocation() {
        return outletChoice != OutletChoice.EXIT && outletChoice != OutletChoice.UNRECORDED
                && crossChoice != CrossChoice.TRACE && crossChoice != CrossChoice.UNRECORDED
                && leadChoice == LeadChoice.ALTERNATE && beat.ordinal() >= Beat.LEAD_CELL_FOLLOW.ordinal();
    }

    boolean knowsUpperPassCheck() {
        return outletChoice != OutletChoice.EXIT && outletChoice != OutletChoice.UNRECORDED && crossChoice == CrossChoice.TRACE
                && beat.ordinal() >= Beat.CROSS_IN_ORDER.ordinal();
    }

    boolean knowsInjuredCaptive() {
        return outletChoice != OutletChoice.EXIT && outletChoice != OutletChoice.UNRECORDED && crossChoice == CrossChoice.SEEK
                && beat.ordinal() >= Beat.CROSS_IN_VOICE.ordinal();
    }

    boolean knowsRearCartOrder() {
        return outletChoice == OutletChoice.EXIT && crossChoice == CrossChoice.TRACE
                && beat.ordinal() >= Beat.CROSS_OUT_ORDER.ordinal();
    }

    // Only an actual interior risk choice gives Minu the physical wooden pass.
    boolean hasWoodPass() {
        return outletChoice != OutletChoice.EXIT && outletChoice != OutletChoice.UNRECORDED
                && trustChoice == TrustChoice.RISK;
    }

    boolean passageCompanion() {
        return holdChoice == HoldChoice.RELEASE && outletChoice != OutletChoice.STAY;
    }

    void chooseSignal(SignalChoice choice) {
        if (beat != Beat.HUSH_CHOICE || choice == SignalChoice.UNRECORDED) return;
        signalChoice = choice;
        beat = choice.result;
    }

    void chooseEntry(EntryChoice choice) {
        if (beat != choice.prompt) return;
        entryChoice = choice;
        beat = choice.result;
    }

    // Derive knowledge from saved decisions and the point the player has reached.
    // Seeing a stolen page does not mean knowing the name written on it.
    EntryClue entryClue() {
        if (beat.ordinal() < Beat.WRIST_WARN.ordinal()) return EntryClue.NONE;
        if ((entryChoice == EntryChoice.KNOCK && beat.ordinal() >= Beat.SHOW_MINE.ordinal())
                || (entryChoice == EntryChoice.CLIMB && beat.ordinal() >= Beat.LURE_NAME.ordinal())) {
            return EntryClue.NAME_ONLY;
        }
        return switch (alleyChoice) {
            case POUCH -> beat.ordinal() >= Beat.ENTRY_MINE.ordinal() ? EntryClue.FULL : EntryClue.NONE;
            case WRISTS -> {
                if (emberOutcome == EmberOutcome.BOOK_SAVED && beat.ordinal() >= Beat.STUB_NAME.ordinal()) {
                    yield EntryClue.NAME_ONLY;
                }
                yield EntryClue.PAGE_MISSING;
            }
            case WARN -> switch (emberChoice) {
                case REPORT -> beat.ordinal() >= Beat.BACK_EMPTY.ordinal() ? EntryClue.BOOK_MISSING : EntryClue.NONE;
                case SMOKE -> beat.ordinal() >= Beat.SMOKE_LOSS.ordinal() ? EntryClue.DESTROYED : EntryClue.NONE;
                case SCOUT -> entryChoice == EntryChoice.WATCH || entryChoice == EntryChoice.CUT
                        ? EntryClue.PAGE_MISSING : EntryClue.NONE;
                default -> EntryClue.NONE;
            };
            case FOLLOW -> emberOutcome == EmberOutcome.NAME_SEEN ? EntryClue.FULL : EntryClue.NONE;
            case DOOR -> {
                if (emberOutcome == EmberOutcome.BOOK_SAVED && beat.ordinal() >= Beat.ENTRY_MINE.ordinal()) {
                    yield EntryClue.FULL;
                }
                if (emberOutcome == EmberOutcome.BOOK_SCORCHED && beat.ordinal() >= Beat.AID_JOB.ordinal()) {
                    yield EntryClue.JOB_ONLY;
                }
                yield EntryClue.NONE;
            }
            case WINDOW -> EntryClue.PAGE_MISSING;
            default -> EntryClue.NONE;
        };
    }

    void chooseEmber(EmberChoice choice) {
        if (beat != choice.prompt) return;
        emberChoice = choice;
        beat = choice.result;
    }

    void chooseAlley(AlleyChoice choice) {
        if (beat != choice.prompt) return;
        alleyChoice = choice;
        beat = choice.result;
    }

    void chooseEscort(EscortChoice choice) {
        if (beat != Beat.ESCORT_CHOICE || choice == EscortChoice.UNRECORDED) return;
        escortChoice = choice;
        beat = switch (choice) {
            case REPORT -> Beat.ESCORT_REPORT;
            case FOLLOW -> Beat.ESCORT_TRAIL;
            case TIMEOUT -> Beat.ESCORT_MISSED;
            case UNRECORDED -> throw new IllegalArgumentException();
        };
    }

    void chooseFire(FireChoice choice) {
        if (beat != Beat.FIRE_CHOICE || choice == FireChoice.UNRECORDED) return;
        fireChoice = choice;
        beat = choice == FireChoice.LURE ? Beat.FIRE_LURE : Beat.FIRE_EXPOSE;
    }

    void chooseLedger(LedgerChoice choice) {
        if (beat != Beat.LEDGER_CHOICE || choice == LedgerChoice.UNRECORDED) return;
        ledgerChoice = choice;
        beat = choice == LedgerChoice.SHOW ? Beat.LEDGER_SHOW : Beat.LEDGER_HIDE;
    }

    void chooseAtJunction(JunctionChoice choice) {
        if (beat != Beat.JUNCTION_CHOICE || choice == JunctionChoice.UNRECORDED) return;
        junctionChoice = choice;
        beat = choice == JunctionChoice.POST ? Beat.JUNCTION_POST : Beat.JUNCTION_VILLAGE;
    }

    void finishAction(Beat expected, boolean success) {
        if (beat != expected) return;
        beat = switch (beat) {
            case SCRAP_TEST -> {
                landingOutcome = success ? LandingOutcome.SCRAP : LandingOutcome.WASHED;
                yield success ? Beat.SCRAP_FOUND : Beat.SCRAP_RAIN;
            }
            case BEACON_TEST -> {
                landingOutcome = success ? LandingOutcome.LIGHT : LandingOutcome.SPOTTED;
                yield success ? Beat.BEACON_HIT : Beat.BEACON_DRIFT;
            }
            case DIVE_TEST -> {
                landingOutcome = success ? LandingOutcome.HIDDEN : LandingOutcome.SEEN;
                yield success ? Beat.DIVE_WIND : Beat.DIVE_GASP;
            }
            case WORK_TEST -> {
                landingOutcome = success ? LandingOutcome.FILED : LandingOutcome.RUINED;
                yield success ? Beat.WORK_LIFT : Beat.WORK_SLIP;
            }
            case LOOP_TEST -> {
                landingOutcome = success ? LandingOutcome.OPEN : LandingOutcome.SEPARATED;
                yield success ? Beat.LOOP_DONE : Beat.LOOP_GRAB;
            }
            case TRAIL_TEST -> {
                whistleOutcome = success ? WhistleOutcome.FOUND : WhistleOutcome.LOST;
                yield success ? Beat.TRAIL_UNDER : Beat.TRAIL_LOST;
            }
            case COPY_TEST -> {
                whistleOutcome = success ? WhistleOutcome.MEMORIZED : WhistleOutcome.PARTIAL;
                yield success ? Beat.COPY_FULL : Beat.COPY_PART;
            }
            case OAR_TEST -> {
                whistleOutcome = success ? WhistleOutcome.QUIET : WhistleOutcome.ALERT;
                yield success ? Beat.OAR_SAFE : Beat.OAR_CRASH;
            }
            case KNOT_TEST -> {
                whistleOutcome = success ? WhistleOutcome.FREED : WhistleOutcome.TIGHT;
                yield success ? Beat.KNOT_FREE : Beat.KNOT_CAUGHT;
            }
            case CART_TEST -> {
                bankOutcome = success ? BankOutcome.BLOCKED : BankOutcome.JAMMED;
                yield success ? Beat.CART_CLEAR : Beat.CART_JAM;
            }
            case LOG_TEST -> {
                bankOutcome = success ? BankOutcome.READ : BankOutcome.MISSED;
                yield success ? Beat.LOG_MINE : Beat.LOG_CLOSED;
            }
            case PIER_TEST -> {
                bankOutcome = success ? BankOutcome.ESCAPED : BankOutcome.CAUGHT;
                yield success ? Beat.PIER_FALL : Beat.PIER_FAIL;
            }
            case LIFT_TEST, LIFT_SORE -> {
                liftOutcome = success ? LiftOutcome.OPEN : LiftOutcome.BROKEN;
                yield success ? Beat.LIFT_BLOCK : Beat.LIFT_DROP;
            }
            case HIDDEN_SEARCH -> success ? Beat.HIDDEN_SHOE : Beat.HIDDEN_SEARCH;
            case GRIP_TEST -> {
                struggleOutcome = success ? StruggleOutcome.FREE : StruggleOutcome.HELD;
                yield success ? Beat.GRIP_FREE : Beat.GRIP_FAIL;
            }
            case DESK_TEST, FLOOR_TEST -> {
                emberOutcome = success ? EmberOutcome.BOOK_SAVED : EmberOutcome.BOOK_SCORCHED;
                if (expected == Beat.DESK_TEST) yield success ? Beat.DESK_SAVED : Beat.DESK_BURNT;
                yield success ? Beat.FLOOR_SAVE : Beat.FLOOR_BURN;
            }
            case PEEK_TEST -> {
                emberOutcome = success ? EmberOutcome.NAME_SEEN : EmberOutcome.DETECTED;
                yield success ? Beat.PEEK_SEEN : Beat.PEEK_NOISE;
            }
            case FIRE_LURE_TEST -> {
                fireOutcome = success ? FireOutcome.KEY_CLUE : FireOutcome.NARROW_ESCAPE;
                yield success ? Beat.FIRE_POINT : Beat.FIRE_CAUGHT;
            }
            case FIRE_PUSH_TEST -> {
                fireOutcome = success ? FireOutcome.TRUST : FireOutcome.DELAY;
                yield success ? Beat.FIRE_WIDE : Beat.FIRE_CATCH_DOOR;
            }
            case HAUL_TEST -> success ? Beat.HAUL_GRIP : Beat.HAUL_ASSIST;
            case FIX_TEST -> success ? Beat.FIX_HIT : Beat.FIX_ASSIST;
            case TRACK_TEST -> success ? Beat.TRACK_FOUND : Beat.TRACK_HINT;
            case CARRY_TEST -> success ? Beat.CARRY_DONE : Beat.CARRY_REST;
            case SMITH_TEST -> {
                crossedUnseen = success;
                yield success ? Beat.SMITH_CROSS : Beat.SMITH_SPOTTED;
            }
            case CASE_TEST -> success ? Beat.CASE_COMPARE : beat;
            default -> beat;
        };
    }

    // Only an undetected crossing lets the porter pick his bundle back up.
    private boolean porterKeptBundle() {
        return paperChoice == PaperChoice.FOLLOW && crossedUnseen;
    }

    Cut currentCut() {
        if (beat.cut==Cut.BSCOUT_STAIRS_HATCH && cellarChoice==CellarChoice.CLOTH)
            return Cut.BSCOUT_STAIRS_HATCH_COLLECTED;
        if ((beat.isGuardWatchScene() || beat.isGuardScoutScene()) && exitChoice==ExitChoice.TIMEOUT && liftOutcome==LiftOutcome.BROKEN)
            return switch(beat.cut) {
                case BWATCH_SEEN_OPEN -> Cut.BWATCH_SEEN_BROKEN;
                case BWATCH_SEEN_OPEN_PASS -> Cut.BWATCH_SEEN_BROKEN_PASS;
                case BWATCH_SEEN_OPEN_PAIR -> Cut.BWATCH_SEEN_BROKEN_PAIR;
                case BWATCH_SEEN_OPEN_STAY -> Cut.BWATCH_SEEN_BROKEN_STAY;
                case BSCOUT_PAIR_OPEN_WAIT -> Cut.BSCOUT_PAIR_BROKEN_WAIT;
                case BSCOUT_REAR_OPEN_SEND -> Cut.BSCOUT_REAR_BROKEN_SEND;
                default -> beat.cut;
            };
        if (beat == Beat.CROSS_IN_KEEPER) return hasWoodPass() ? Cut.TRUST_TAG_ONE : Cut.TRUST_TAG_EMPTY;
        if (beat.isBetween(Beat.HOMECOMING_RAGE, Beat.HOMECOMING_LUCK)
                && struggleOutcome == StruggleOutcome.HELD) {
            return entryChoice == EntryChoice.CLIMB ? Cut.WITNESS_WRIST : Cut.WITNESS_SLEEVE;
        }
        // The rescued man is only free and present after scene-27 RELEASE.
        if (holdChoice == HoldChoice.RELEASE && (beat == Beat.ANVIL_HAMMER
                || beat == Beat.ANVIL_HINT_FOLLOW || beat == Beat.ANVIL_HINT_OTHER)) return Cut.CARGO_REFUGE;
        if (holdChoice == HoldChoice.RELEASE && beat.cut == Cut.ANVIL_HALL) return Cut.ANVIL_PAIR;
        if (holdChoice == HoldChoice.RELEASE && beat.cut == Cut.ANVIL_CLOSED) return Cut.ANVIL_CLOSED_PAIR;
        if (holdChoice == HoldChoice.RELEASE) {
            // Dosik is in the side passage until he leaves, or accompanies Minu outside.
            // OUTLET_DOSIK_GO and OUTLET_STAY explicitly show the separation; no pair replacement.
            if (beat.cut == Cut.OUTLET_OPEN) return Cut.OUTLET_PAIR;
            if (beat.cut == Cut.OUTLET_CLEAR) return Cut.OUTLET_CLEAR_PAIR;
            if (beat.cut == Cut.OUTLET_LATE) return Cut.OUTLET_LATE_PAIR;
            if (beat.cut == Cut.OUTLET_YARD) return Cut.OUTLET_YARD_PAIR;
        }
        // Preserve damage, location and possessions when different paths share a beat.
        return switch (beat.cut) {
            case WITNESS_PASS -> porterKeptBundle() ? beat.cut : Cut.WITNESS_PASS_EMPTY;
            case WITNESS_READ -> porterKeptBundle() ? beat.cut : Cut.WITNESS_READ_EMPTY;
            case WITNESS_FORK -> porterKeptBundle() ? beat.cut : Cut.WITNESS_FORK_EMPTY;
            case ENTRY_DUEL -> emberOutcome == EmberOutcome.BOOK_SCORCHED ? Cut.WITNESS_SCORCHED : beat.cut;
            case WITNESS_SLEEVE -> entryChoice == EntryChoice.CLIMB ? Cut.WITNESS_WRIST : beat.cut;
            case WITNESS_FREE -> entryChoice == EntryChoice.CLIMB ? Cut.WITNESS_RELEASE : beat.cut;
            case WITNESS_OUTSIDE -> emberChoice == EmberChoice.LEAVE ? Cut.WITNESS_WAREHOUSE : beat.cut;
            case ENTRY_PARTNER -> emberOutcome == EmberOutcome.BOOK_SCORCHED ? Cut.ENTRY_SOOT : beat.cut;
            case ENTRY_STUB -> emberOutcome == EmberOutcome.BOOK_SCORCHED ? Cut.ENTRY_BURNT : beat.cut;
            case ALARM_PORTER -> porterKeptBundle() ? beat.cut : Cut.ALARM_PORTER_EMPTY;
            case ALARM_FORK -> porterKeptBundle() ? beat.cut : Cut.ALARM_FORK_EMPTY;
            case ALARM_PURSUIT -> porterKeptBundle() ? beat.cut : Cut.ALARM_PURSUIT_EMPTY;
            case RIVER_MEETING -> porterKeptBundle() ? Cut.RIVER_MEETING_BUNDLE : beat.cut;
            case PASS_LANTERN -> jaeiHurt() ? Cut.PASS_LANTERN_HURT : beat.cut;
            case LIST_JAEI -> jaeiHurt() ? Cut.LIST_JAEI_HURT : beat.cut;
            case PAPER_DESK -> jaeiHurt() ? Cut.PAPER_DESK_HURT : beat.cut;
            case CALL_BLANKET -> hasBlanket() ? Cut.CALL_BLANKET : Cut.CALL_RAILING;
            case BRIDGE_BLANKET -> hasBlanket() ? Cut.BRIDGE_BLANKET : Cut.BRIDGE_ROPE;
            case BRIDGE_FERRYMAN -> ledgeFlooded() ? Cut.LEDGE_FLOODED : beat.cut;
            case FERRYMAN_RELIEF -> ledgeFlooded() ? Cut.FLOOD_RELIEF : beat.cut;
            case ROPE_DRIFT -> ledgeFlooded() ? Cut.ROPE_FLOOD : beat.cut;
            case ROPE_LIFT -> ledgeFlooded() ? Cut.ROPE_LIFT_HIGH : beat.cut;
            case TREE_NEAR -> ledgeFlooded() ? Cut.TREE_NEAR_HIGH : beat.cut;
            case TREE_HIT -> ledgeFlooded() ? Cut.TREE_HIT_HIGH : beat.cut;
            case CATCH_THROW -> ledgeFlooded() ? Cut.CATCH_THROW_HIGH : beat.cut;
            case CATCH_CURRENT -> ledgeFlooded() ? Cut.CATCH_CURRENT_HIGH : beat.cut;
            case LOWER_ROPE -> jaeiHurt() ? Cut.LOWER_ROPE_HURT : beat.cut;
            case ROPE_PULL -> jaeiHurt() ? Cut.ROPE_PULL_HURT : beat.cut;
            case LAMP_RAISED -> jaeiHurt() ? Cut.CAPTAIN_LAMP : beat.cut;
            case MINU_THROW -> {
                if (jaeiHurt()) yield Cut.HURT_THROW;
                yield ledgeFlooded() ? Cut.MINU_THROW_HIGH : beat.cut;
            }
            case WRAP_BLANKET -> lentCloak() ? Cut.WRAP_CLOAK : beat.cut;
            case ESCORT_BLANKET -> lentCloak() ? Cut.ESCORT_CLOAK : beat.cut;
            case WHEEL_STANDING -> keeperInjured() ? Cut.WHEEL_SEATED : beat.cut;
            case GROUP_STANDING -> keeperInjured() ? Cut.GROUP_SEATED : beat.cut;
            case HOLD_KEEPER -> {
                if (!keeperInjured()) yield beat.cut;
                yield jaeiHurt() ? Cut.HOLD_LAMP : Cut.HOLD_JAEI;
            }
            case FIX_PANELS -> {
                if (!keeperInjured()) yield beat.cut;
                yield jaeiHurt() ? Cut.FIX_PANELS_LAMP : Cut.FIX_PANELS_JAEI;
            }
            case PIER -> pierFlooded() ? Cut.PIER_HIGH : beat.cut;
            case BELL -> pierFlooded() ? Cut.BELL_HIGH : beat.cut;
            case SIGNAL_RETURN -> pierFlooded() ? Cut.SIGNAL_RETURN_HIGH : beat.cut;
            case SIGNAL_BELL -> pierFlooded() ? Cut.SIGNAL_BELL_HIGH : beat.cut;
            case PORCH_LOW -> lowerStreetFlooded() ? Cut.PORCH_FLOODED : beat.cut;
            case CARRY_START -> lowerStreetFlooded() ? Cut.CARRY_START_HIGH : beat.cut;
            case CARRY_ELDER -> lowerStreetFlooded() ? Cut.CARRY_FLOODED : beat.cut;
            case KEEPER_EXIT -> keeperInjured() ? Cut.KEEPER_SUPPORT : beat.cut;
            case STREET_DRAINED -> lowerStreetFlooded() ? Cut.STREET_OVERFLOW : beat.cut;
            case DIKE_PARTY -> keeperInjured() ? Cut.DIKE_SUPPORT : beat.cut;
            case WIND -> jaeiHurt() ? Cut.WIND_HURT : beat.cut;
            case BOAT_COVER -> pierFlooded() ? Cut.BOAT_COVER_HIGH : beat.cut;
            case BOAT_PEEK -> pierFlooded() ? Cut.BOAT_PEEK_HIGH : beat.cut;
            case BOAT_TALK -> pierFlooded() ? Cut.BOAT_TALK_HIGH : beat.cut;
            case BOAT_EXIT -> pierFlooded() ? Cut.BOAT_EXIT_HIGH : beat.cut;
            case STAY -> pierFlooded() ? Cut.STAY_HIGH : beat.cut;
            case DESCEND -> pierFlooded() ? Cut.DESCEND_HIGH : beat.cut;
            case POINT_BLANKET -> lentCloak() ? Cut.POINT_CLOAK : beat.cut;
            default -> beat.cut;
        };
    }

    private boolean toldCheolyongAboutOrder() {
        return junctionChoice == JunctionChoice.VILLAGE && paperChoice == PaperChoice.TAKE;
    }

    // Mark thoughts by scene, not by punctuation. A whispered question can still be spoken.
    TextKind textKind() {
        if (beat.speaker == Speaker.NARRATOR) return TextKind.NARRATION;
        return switch (beat) {
            case BENTRY_MASK_THINK, SODAM_LATE, SODAM_PLANNED, LOG_SORRY, LOG_JAEI, LOG_REASON,
                    LOG_MOTIVE, LOG_OTHER, LOG_MINE, LOG_NEVER, LOG_MISS,
                    LOG_FOLLOW, REED_TIED, REED_ADRIFT, REED_UNKNOWN, PIER_RISK -> TextKind.THOUGHT;
            case LIST_THINK, TRAIL_SOLE, WHISTLE_SIGNAL, WHISTLE_MANBOK, WHISTLE_WHY,
                    TIE_THINK, COPY_SIZE, COPY_FULL, COPY_PART, KNOT_IDEA,
                    OTHER_THINK -> TextKind.THOUGHT;
            case SCRAP_THINK, SCRAP_MORE, SCRAP_RISK, CHASE_SIGNAL, DIVE_WHY,
                    DIVE_BORROW, DIVE_FEAR, DIVE_SIBLING, SHED_SPLIT, SHED_LOST,
                    SKIFF_DRAG, WORK_BAD, WORK_MEM, WORK_GIVE, RUSE_THINK,
                    LOOP_WAIT, LOOP_LOCATION, LANE_NAMES, LANE_THINK -> TextKind.THOUGHT;
            case POST_REACTION -> repair == Repair.SCABBARD ? TextKind.THOUGHT : TextKind.DIALOGUE;
            case CHOICE, LANE, POST_WONDER, POST_CHOICE, DIKE_CHOICE, UPSTREAM_REACT,
                    OFFICE_LISTEN, OFFICE_LOCKED, OFFICE_CHOICE, CHASE_REACT, CHASE_MISS,
                    CHASE_PIN, CHASE_GUARD, CHASE_REMEMBER, BOAT_THINK, STORE_ODD, STORE_SOUND,
                    CLOAK_SEEN, SIGNAL_SOUND, SIGNAL_DOUBT, SIGNAL_NEAR, SIGNAL_PRINT,
                    SIGNAL_POST, SIGNAL_COAT, SIGNAL_VILLAGE, SIGNAL_PAIR, PAPER_THINK,
                    FOLLOW_WHERE, LETTER_WHAT, LETTER_NAME, LETTER_HURT, LETTER_LURE,
                    LETTER_TREE, LETTER_BOAT, LETTER_SUSPECT, LETTER_RIVER, SMITH_LANE,
                    SMITH_HOME, SMITH_WHY, SMITH_LIE, SMITH_RISK, SMITH_PLAN, CASE_WHAT,
                    CASE_SEAL, CASE_REVERSE, CASE_TRY, CASE_MATCH, CASE_DRAWER, CASE_COPY,
                    CASE_POST, CASE_THEFT, TICKET_NOTICE, TICKET_WHY, TICKET_SHOP, TICKET_READ,
                    TICKET_ASK, FEIGN_WHERE, VISITOR_WHY, ALARM_RECOGNIZE -> TextKind.THOUGHT;
            case FIRE_WANT, FIRE_THINK, ESCORT_RECALL, ESCORT_MEMORY, ESCORT_DOUBT,
                    ESCORT_ALLY, ESCORT_WORRY, ALLEY_SHOCK, ALLEY_GOAL, ALLEY_DRAWER,
                    ALLEY_MANBOK, CART_LEDGER, WATCH_FEAR, PAGE_WHO, PAGE_WITNESS, FORK_WORRY,
                    PEEK_WHO, BLADE_THINK, STUB_DAY, STUB_INK, STUB_DOUBT, STUB_GONE, STUB_WHO,
                    SLICE_THINK, SLICE_TRAIL, SLICE_LOST, SILL_NAME, SILL_JOB, SILL_FEAR,
                    HIDE_THINK, FIGHT_PAPER, TAIL_AGAIN, RUN_SAFE, LOST_PAIR, CELLAR_FLOWER,
                    CELLAR_UNFINISHED, ROAD_WORRY, ROAD_CAPTAIN, ROAD_KEY_CHECK, ROAD_FOLLOW_END, ROAD_LISTEN_END, ROAD_MISSED_END, HOLD_WHO, HOLD_TIMEOUT_END, CARGO_WATCH_THINK, CARGO_LATE_THINK, CARGO_FOLLOW_END, CARGO_UNIFORM, CARGO_TIMEOUT_END, ANVIL_HINT_FOLLOW, ANVIL_HINT_OTHER, ANVIL_RECOGNIZE, ANVIL_TALK_END, ANVIL_TIMEOUT_END, OUTLET_RECOGNIZE, OUTLET_EXIT_END, OUTLET_STAY_PLAN, OUTLET_STAY_END, OUTLET_TIMEOUT_END, PASSAGE_YARD_TRACE_END, PASSAGE_YARD_ESCAPE_END, PASSAGE_YARD_LATE_END, PASSAGE_IN_TRACE_END, PASSAGE_IN_CELL_END, PASSAGE_IN_LATE_END, TRUST_OUT_LATE_END, TRUST_IN_RISK_END, TRUST_IN_CAUTION_END, TRUST_IN_LATE_END, CROSS_OUT_LATE_END, CROSS_IN_TRACE_END, CROSS_IN_ROOM_END, CROSS_IN_LATE_END, MASK_KNOW, PURSUIT_KNOW, PURSUIT_LOST, PURSUIT_RECOGNIZE,
                    PURSUIT_MANBOK, BANK_TREE, BANK_FOREST, BANK_SAVED, BANK_ADRIFT, BANK_WHEEL,
                    MAT_UNSURE -> TextKind.THOUGHT;
            default -> TextKind.DIALOGUE;
        };
    }

    String speakerLabel() {
        return textKind() == TextKind.THOUGHT ? beat.speaker.name + " · 속마음" : beat.speaker.name;
    }

    String dialogue() {
        return switch (beat) {
            case BSCOUT_PAIR_START -> guardWatchChoice==GuardWatchChoice.TIMEOUT
                    ? "먼저 문을 넘어온 민우와 서진은 계단 아래에서 뒤를 살폈다. 망설인 탓에 추격자의 발소리가 더 가까웠고 형서는 아직 문 건너에 있었다."
                    : beat.dialogue;
            case BSCOUT_REAR_CROSS, BSCOUT_REAR_LATE_CROSS -> liftOutcome==LiftOutcome.BROKEN
                    ? (beat==Beat.BSCOUT_REAR_LATE_CROSS
                        ? "민우가 뒤늦게 엎드려 뜯어낸 문 아래 틈을 완전히 통과했다. 기다리던 서진 곁으로 갔다. 형서는 아직 넘어오지 못했다."
                        : "민우는 엎드려 뜯어낸 문 아래 틈을 완전히 통과했다. 기다리던 서진에게 다가갔다. 형서는 아직 통로에 남았다.")
                    : beat.dialogue;
            case BWATCH_SEEN_ARRIVE -> entryDelayed()
                    ? "세 사람은 왔던 통로를 되짚어 계단 아래의 큰 문에 이르렀다. 이미 멀지 않은 곳에서 추격자의 발소리가 들렸다."
                    : beat.dialogue;
            case BWATCH_SEEN_GATE -> liftOutcome==LiftOutcome.BROKEN
                    ? "아까 문 아래의 썩은 널빤지를 뜯어낸 틈이 그대로 남아 있었다. 한 사람씩 엎드려 기어가야 계단 쪽으로 돌아갈 수 있다."
                    : beat.dialogue;
            case BWATCH_SEEN_SEND -> liftOutcome==LiftOutcome.BROKEN
                    ? "민우는 서진에게 먼저 문 아래 틈으로 기어가라고 했다. 서진이 엎드려 좁은 틈을 통과하기 시작했다."
                    : beat.dialogue;
            case BWATCH_SEEN_CHILD_ONLY -> liftOutcome==LiftOutcome.BROKEN
                    ? "서진이 먼저 엎드려 문 아래 틈을 통과하기 시작했다. 민우는 바로 뒤따르지 않고 문 곁에서 기다렸다."
                    : beat.dialogue;
            case BWATCH_SEEN_JOIN -> liftOutcome==LiftOutcome.BROKEN
                    ? "서진이 틈을 완전히 통과한 뒤 민우도 엎드려 기어 나갔다. 두 아이는 계단 쪽 바닥에서 형서를 향해 돌아봤다."
                    : beat.dialogue;
            case BWATCH_SEEN_LATE_PASS -> liftOutcome==LiftOutcome.BROKEN
                    ? "민우가 뒤늦게 서진을 문 아래 틈으로 보냈다. 서진이 먼저 기어가는 동안 민우는 길이 비기를 기다렸다."
                    : beat.dialogue;
            case BWATCH_MASK_INSTRUCT -> entranceChoice==EntranceChoice.CAUTION
                    ? "물은 나중에. 여기서 기다려. 내가 돌아오기 전까지 딴 데 가지 말고."
                    : beat.dialogue;
            case LIFT_HURT -> struggleOutcome == StruggleOutcome.HELD ? "괜찮아? 아까 다친 손목이 더 아프진 않아?" : beat.dialogue;
            case DEPART_CART_PICK -> passageCompanion() ? "수레꾼은 오른쪽 문으로, 등불 든 남자는 왼쪽 초소로 향한다. 도식은 이곳에서 붙잡혀 있었으니 따로 움직이다 들키면 위험하다. 두 사람은 한쪽만 함께 따라가기로 했다." : beat.dialogue;
            case FINALE_CART_PICK -> passageCompanion() ? "두 사람이 문 안으로 들어가려 한다. 도식까지 혼자 경비에게 보내기는 위험하다. 함께 왼쪽 초소에 알리면 추적할 기회를 놓치고, 직접 쫓으면 경비의 도움을 기대하기 어렵다." : beat.dialogue;
            case FINALE_NOTE_PICK -> passageCompanion() ? "젊은 남자는 겁에 질렸지만 걸을 수 있다. 도식도 이곳에서 잡혀 있었으니 따로 움직이기는 위험하다. 함께 도움을 구하러 가면 푸른 옷 남자를 놓치고, 젊은 남자를 처마 안에 숨겨 두고 따라가면 안쪽을 살필 기회가 있다." : beat.dialogue;
            case TRANSFER_CART_PICK -> passageCompanion() ? "도식과 떨어졌다가 붙잡히면 다시 찾기 어렵다. 두 사람은 함께 움직이기로 했다. 남아서 보따리를 확인하면 등불 든 남자를 놓치고, 반대로 따라가면 보따리 안을 볼 기회를 놓친다." : beat.dialogue;
            case FINALE_CART_WORKER -> passageCompanion() ? "민우와 도식은 수레꾼이 오른쪽 문 안으로 사라지는 것을 보았다. 잠시 뒤 문 앞에서 큰 목소리가 들리자 그쪽을 살폈다." : beat.dialogue;
            case FINALE_CART_LANTERN -> passageCompanion() ? "민우와 도식은 왼쪽 초소 가까이에서 기다렸다. 삼거리 건너 오른쪽 문 앞의 큰 목소리에 몸을 돌렸다." : beat.dialogue;
            case FINALE_CART_LATE -> passageCompanion() ? "민우와 도식은 삼거리에서 주변을 살폈다. 오른쪽 문 쪽의 목소리에 그쪽으로 몇 걸음 다가갔다." : beat.dialogue;
            case FINALE_CART_AID -> passageCompanion() ? "민우와 도식은 왼쪽 초소로 가서 오른쪽 문 앞에서 본 일을 경비에게 알렸다." : beat.dialogue;
            case FINALE_CART_TRACE -> passageCompanion() ? "민우와 도식은 오른쪽 문으로 향하는 두 남자를 거리를 두고 뒤따랐다." : beat.dialogue;
            case FINALE_CART_LATE_END -> passageCompanion() ? "두 사람이 문 너머로 멀어졌다. 민우와 도식은 삼거리에 남았다. 사람을 구할 도움부터 찾기로 한다." : beat.dialogue;
            case FINALE_NOTE_ASK -> passageCompanion() ? "민우와 도식은 상인이 알려 준 큰길 끝으로 걸었다. 굽이 너머에 열린 나무 출입구가 나타났다." : beat.dialogue;
            case FINALE_NOTE_FOLLOW -> passageCompanion() ? "민우와 도식은 푸른 옷 남자가 마당 출입구에 다가가는 모습을 지켜보며 조금 더 걸었다." : beat.dialogue;
            case FINALE_NOTE_LATE -> passageCompanion() ? "민우와 도식은 비어 있는 큰길을 따라 걸었다. 앞쪽의 열린 출입구로 향하는 푸른 옷 남자가 다시 보였다." : beat.dialogue;
            case FINALE_NOTE_AID -> passageCompanion() ? "민우와 도식은 남자에게 함께 왔던 큰길로 돌아가자고 했다. 그는 고개를 끄덕였다." : beat.dialogue;
            case FINALE_NOTE_TRACE_FOLLOW -> passageCompanion() ? "민우와 도식은 마당 입구로 향하는 푸른 옷 남자를 거리를 두고 따라갔다." : beat.dialogue;
            case FINALE_NOTE_LATE_END -> passageCompanion() ? "젊은 남자가 큰길 쪽으로 먼저 걸어갔다. 푸른 옷 남자는 놓쳤다. 민우와 도식은 젊은 남자의 뒤를 따랐다." : beat.dialogue;
            case FINALE_OFFICE_UP -> passageCompanion() ? "민우와 도식은 아래에서 들려오는 목소리를 듣고 계단을 다시 내려갔다. 왼쪽 통로를 따라 걸었다." : beat.dialogue;
            case FINALE_OFFICE_SIDE -> passageCompanion() ? "민우와 도식은 통로 끝 열린 방 입구까지 다가갔다. 방 안에서 말소리가 들렸다." : beat.dialogue;
            case FINALE_OFFICE_LATE -> passageCompanion() ? "민우와 도식은 닫힌 출구 아래에서 기다리던 중 왼쪽 통로에서 다시 목소리가 들리자 통로 끝 방까지 걸었다." : beat.dialogue;
            case FINALE_OFFICE_AID_WALK -> passageCompanion() ? "베이지색 옷 남자는 자리에서 일어나 민우와 도식의 안내를 받아 왔던 통로로 걸었다." : beat.dialogue;
            case FINALE_OFFICE_TRACE -> passageCompanion() ? "민우와 도식은 방에 남은 사람에게 다가가지 않고 뒤편 문으로 움직였다. 종이를 든 남자가 너머 통로를 걸어갔다." : beat.dialogue;
            case FINALE_OFFICE_LATE_END -> passageCompanion() ? "종이를 든 남자가 멀어졌다. 앉아 있던 사람도 일어나 왼쪽 통로로 향했다. 민우와 도식은 그를 돕기 위해 뒤따랐다." : beat.dialogue;
            case FINALE_ELDER_MOVE -> passageCompanion() ? "노인을 부축해 입구까지 갔을 때 큰 문 쪽에서 발소리가 들렸다. 민우와 도식은 노인을 다시 안쪽 의자에 앉혔다." : beat.dialogue;
            case FINALE_ELDER_LATE -> passageCompanion() ? "민우와 도식은 노인 곁에서 발소리가 창고 앞에 멈추는 소리를 들었다." : beat.dialogue;
            case FINALE_ELDER_AID -> passageCompanion() ? "갈색 옷 남자가 노인의 팔을 받쳤다. 민우와 도식은 곁에서 함께 부축할 준비를 했다." : beat.dialogue;
            case FINALE_ELDER_TRACE_GATE -> passageCompanion() ? "민우와 도식은 두 사람을 창고 안에 남겨 두고 문을 잠그지 않은 채 닫은 뒤 큰 문 쪽으로 다가갔다." : beat.dialogue;
            case FINALE_ELDER_LATE_END -> passageCompanion() ? "복도에서 다시 발소리가 들려 민우와 도식, 두 남자는 창고 안에 남았다. 노인을 옮길 기회를 기다리기로 했다." : beat.dialogue;
            case FINALE_GATE_ENTER -> passageCompanion() ? "민우와 도식은 먼 발소리를 듣자 아직 열린 문턱을 다시 넘어 바깥쪽 기둥 뒤로 돌아와 숨었다." : beat.dialogue;
            case FINALE_GATE_BACK -> passageCompanion() ? "민우와 도식은 돌아가려던 참에 큰 문이 다시 열리는 소리를 듣고 기둥 뒤로 들어갔다." : beat.dialogue;
            case FINALE_GATE_LATE -> passageCompanion() ? "민우와 도식은 모서리 뒤에서 기다리다 큰 문이 다시 열리는 소리를 들었다." : beat.dialogue;
            case FINALE_GATE_AID -> passageCompanion() ? "민우와 도식은 남자에게 함께 옆 통로로 돌아가자고 했다. 그는 고개를 끄덕이고 걸었다." : beat.dialogue;
            case FINALE_GATE_TRACE_ENTER -> passageCompanion() ? "민우와 도식은 남자가 창고 안으로 들어간 뒤 문을 조금 당겨 두고 열린 큰 문턱을 넘었다." : beat.dialogue;
            case FINALE_GATE_LATE_END -> passageCompanion() ? "큰 문이 닫혔다. 민우와 도식은 남자와 함께 모서리 뒤로 물러나 다른 탈출 방법을 찾기로 했다." : beat.dialogue;
            case FINALE_NOTE_AID_END -> heardShopDirections() ? (passageCompanion() ? "민우와 도식은 젊은 남자와 함께 상인이 알려 준 반대편 큰길로 향한다. 아직 경비를 만나거나 안전한 곳에 도착한 것은 아니다." : "민우는 젊은 남자와 함께 상인이 알려 준 반대편 큰길로 향한다. 아직 경비를 만나거나 안전한 곳에 도착한 것은 아니다.") : beat.dialogue;
            case DEPART_CART_CONTENT -> passageCompanion() ? "민우와 도식은 천을 여미는 수레꾼에게 들키지 않도록 마당 입구에서 담 바깥으로 물러나 골목 모퉁이까지 걸었다." : beat.dialogue;
            case DEPART_CART_GATE -> passageCompanion() ? "민우와 도식은 옆문 너머를 확인한 남자가 돌아오자 담을 따라 왔던 마당 입구로 되돌아갔다." : beat.dialogue;
            case DEPART_CART_LATE -> passageCompanion() ? "민우와 도식은 입구 밖 골목 모퉁이로 물러나 잠시 기다렸다. 안쪽에서 말소리가 들렸다." : beat.dialogue;
            case DEPART_CART_WORKER -> passageCompanion() ? "민우와 도식은 수레를 두고 삼거리를 건너 오른쪽 열린 문으로 향하는 수레꾼을 뒤따랐다." : beat.dialogue;
            case DEPART_CART_LANTERN -> passageCompanion() ? "민우와 도식은 삼거리 건너 왼쪽의 작은 길목 초소로 향하는 등불 든 남자를 따라갔다." : beat.dialogue;
            case DEPART_CART_LATE_END -> passageCompanion() ? "민우와 도식은 비어 있는 갈림길에 남았다. 사람을 먼저 준비한다는 말만 들었을 뿐이다." : beat.dialogue;
            case DEPART_NOTE_READ -> passageCompanion() ? "민우와 도식은 젖은 종이를 두고 큰길 굽이를 따라 걸었다. 종이에 적힌 장소를 찾을 방법을 생각했다." : beat.dialogue;
            case DEPART_NOTE_DOOR -> passageCompanion() ? "민우와 도식은 작은 문에서 물러나 큰길을 따라 굽이 너머로 향했다." : beat.dialogue;
            case DEPART_NOTE_LATE -> passageCompanion() ? "민우와 도식은 글씨가 번진 종이를 두고 큰길 굽이 너머로 걸었다." : beat.dialogue;
            case DEPART_NOTE_FOLLOW -> passageCompanion() ? "민우와 도식은 푸른 옷 남자를 따라 큰길을 걸었다. 앞쪽의 열린 나무문 너머 마당이 보였다." : beat.dialogue;
            case DEPART_NOTE_LATE_END -> passageCompanion() ? "상인이 가게 안쪽으로 들어가고 푸른 옷 남자도 멀어졌다. 민우와 도식은 굽이를 지난 빈 큰길에 남았다." : beat.dialogue;
            case DEPART_OFFICE_FOLLOW -> passageCompanion() ? "민우와 도식은 계단 아래에서 일꾼이 올라가는 모습을 지켜보았다." : beat.dialogue;
            case DEPART_OFFICE_READ -> passageCompanion() ? "민우와 도식은 기록방 밖으로 물러나 통로를 따라 걸었다. 앞쪽에 상자를 든 일꾼과 계단이 보였다." : beat.dialogue;
            case DEPART_OFFICE_LATE -> passageCompanion() ? "민우와 도식은 닫힌 방을 피해 기둥 뒤에서 통로 안쪽으로 걸었다. 앞쪽에 상자를 든 일꾼과 계단이 보였다." : beat.dialogue;
            case DEPART_OFFICE_UP -> passageCompanion() ? "민우와 도식은 일꾼이 사라진 뒤 계단을 올라갔다. 열린 문 너머로 빗속 마당이 보였다." : beat.dialogue;
            case DEPART_OFFICE_SIDE -> passageCompanion() ? "민우와 도식은 계단 앞 평평한 공간에서 왼쪽으로 돌아 통로를 따라 걸었다. 끝쪽의 열린 방과 탁자가 보였다." : beat.dialogue;
            case DEPART_OFFICE_LATE_END -> passageCompanion() ? "일꾼이 올라간 뒤 계단 위 문이 닫혔다. 옆 통로의 말소리도 사라졌다. 민우와 도식은 아래에 남았다." : beat.dialogue;
            case DEPART_ELDER_MOVE -> passageCompanion() ? "민우와 도식은 복도가 비어 있는 것을 확인하고 노인의 팔을 양쪽에서 받쳤다. 노인은 입구까지 가까스로 걸어와 문설주를 짚었다." : beat.dialogue;
            case DEPART_ELDER_LATE_END -> passageCompanion() ? "복도에서 발소리가 들렸다. 민우와 도식은 노인 곁에 몸을 낮춘 채 기다렸다." : beat.dialogue;
            case DEPART_GATE_WAIT -> passageCompanion() ? "민우와 도식은 큰 문 옆 벽에서 기다렸다. 잠시 뒤 열쇠 든 남자가 혼자 돌아왔다." : beat.dialogue;
            case DEPART_GATE_LATE -> passageCompanion() ? "민우와 도식은 모서리 뒤에서 기다렸다. 잠시 뒤 큰 문이 다시 열리고 열쇠 든 남자가 혼자 나왔다." : beat.dialogue;
            case DEPART_GATE_ENTER -> passageCompanion() ? "민우와 도식은 발소리가 사라진 뒤 열린 문턱을 넘어 긴 통로 입구로 들어섰다." : beat.dialogue;
            case DEPART_GATE_BACK -> passageCompanion() ? "민우와 도식은 남자의 발소리가 멀어진 뒤 큰 문이 닫히는 소리를 들었다. 모서리로 물러나 옆 통로로 되돌아갈 준비를 했다." : beat.dialogue;
            case DEPART_GATE_LATE_END -> passageCompanion() ? "잠시 뒤 큰 문이 닫혔다. 민우와 도식은 기둥 뒤에 남았다." : beat.dialogue;
            case DEPART_NOTE_QUESTION -> readPickupNote() ? "윗마당이라는 곳을 찾고 있습니다. 어디로 가야 합니까?" : beat.dialogue;
            case DEPART_NOTE_REPLY -> readPickupNote() ? "이 큰길 끝 마당을 말하는 거라면 밤새 사람들이 그쪽으로 갔소. 경비를 찾으면 반대편 큰길로 가시오." : beat.dialogue;
            case TRANSFER_CART_FOLLOW -> passageCompanion() ? "민우와 도식은 보따리 두 개를 실은 수레와 등불을 따라 골목 굽이를 돌았다. 앞쪽에 담으로 둘러싸인 마당이 나타났다." : beat.dialogue;
            case TRANSFER_CART_PEEK -> passageCompanion() ? "민우와 도식은 닫힌 창고 뒷문에서 물러났다. 골목 너머에서 바퀴가 덜컹거리는 소리가 들리자 소리가 난 쪽으로 걸었다." : beat.dialogue;
            case TRANSFER_CART_LATE -> passageCompanion() ? "민우와 도식은 뒷마당 입구를 떠나 바퀴 소리가 나는 골목으로 걸어갔다. 어떤 수레인지 확인하려고 모퉁이를 돌았다." : beat.dialogue;
            case TRANSFER_CART_CONTENT -> passageCompanion() ? "민우와 도식은 마당 입구에 남았다. 수레꾼이 수레 위에서 펼친 보따리 안에는 접힌 겉옷 여러 벌과 신발 두 켤레가 있었다. 누구 것인지는 알 수 없었다." : beat.dialogue;
            case TRANSFER_CART_CONTENT_END -> passageCompanion() ? "민우와 도식은 수레꾼이 천을 여미기 전에 담 뒤로 물러날 준비를 했다. 짐의 일부가 옷과 신발이라는 사실을 기억했다. 등불 든 남자가 간 곳은 확인하지 못했다." : beat.dialogue;
            case TRANSFER_CART_GATE -> passageCompanion() ? "민우와 도식은 담을 따라 걸어 등불 든 남자를 쫓았다. 남자가 오른쪽 나무문을 지나자 뒤로 좁은 골목이 이어져 있었다." : beat.dialogue;
            case TRANSFER_CART_GATE_END -> passageCompanion() ? "민우와 도식은 문 밖에 멈췄다. 마당의 옆문에서 이어지는 길은 확인했지만 안쪽 짐의 정체는 알 수 없었다." : beat.dialogue;
            case TRANSFER_CART_LATE_END -> passageCompanion() ? "망설이는 사이 일꾼들이 짐을 창고로 들이고 문을 닫았다. 등불도 옆문 너머로 사라졌다. 민우와 도식은 마당 입구에 머물렀다." : beat.dialogue;
            case TRANSFER_NOTE_REPORT -> passageCompanion() ? "초소 앞에 교대 경비가 오는 기색은 없었다. 민우와 도식은 사복 남자가 지나가는 것을 보고 큰길 굽이 쪽까지 걸어갔다." : beat.dialogue;
            case TRANSFER_NOTE_FOLLOW -> passageCompanion() ? "민우와 도식은 접힌 종이를 받았던 사복 남자의 뒤를 따라 큰길 굽이를 돌았다. 남자는 옷자락을 정리하느라 잠깐 멈췄다." : beat.dialogue;
            case TRANSFER_NOTE_LATE -> passageCompanion() ? "민우와 도식은 초소 맞은편을 떠나 큰길 굽이를 돌았다. 길 앞쪽에서 사복 남자가 옷자락을 정리하며 멈춰 있었다." : beat.dialogue;
            case TRANSFER_NOTE_READ -> passageCompanion() ? "민우와 도식은 종이를 주워 가까운 처마 밑으로 옮겼다. 민우가 먹이 번지기 전에 읽었다. 새벽 종 전, 윗마당에서 인수. 무엇을 인수하는지는 적혀 있지 않았다." : beat.dialogue;
            case TRANSFER_NOTE_READ_END -> passageCompanion() ? "종이는 더 젖어 글씨가 번졌다. 민우는 읽은 문구를 도식에게 말해 주고 종이는 돌턱에 두었다. 사복 남자가 들어간 곳은 보지 못했다." : beat.dialogue;
            case TRANSFER_NOTE_DOOR -> passageCompanion() ? "민우와 도식은 종이를 두고 남자를 따라갔다. 남자는 큰길 왼쪽에 있는 작은 나무문을 지나 안쪽 통로로 들어갔다." : beat.dialogue;
            case TRANSFER_NOTE_DOOR_END -> passageCompanion() ? "민우와 도식은 문 밖에서 위치를 기억했다. 종이 내용도 남자가 만나는 사람도 알 수 없었다." : beat.dialogue;
            case TRANSFER_NOTE_LATE_END -> passageCompanion() ? "망설이는 사이 남자가 사라졌다. 종이는 빗물에 완전히 젖어 먹이 번졌다. 민우와 도식은 길 굽이 근처에 남았다." : beat.dialogue;
            case TRANSFER_STAIR_ADMITTED -> passageCompanion() ? "짐꾼에게 지시한 남자가 방 안쪽으로 고개를 돌렸다. 민우는 보따리를 건드리지 않고 들어왔던 문으로 조용히 나와 계단을 내려갔다." : beat.dialogue;
            case TRANSFER_STAIR_REJOIN -> passageCompanion() ? "민우는 계단 아래 기둥 뒤에서 기다리던 도식과 다시 만났다. 두 사람은 왼쪽 방문 쪽 통로까지 함께 걸었다." : beat.dialogue;
            case TRANSFER_STAIR_DENIED -> passageCompanion() ? "민우와 도식은 계단 쪽으로 가지 않았다. 왼쪽 방문을 지나 옆 작업 통로가 있는 모서리까지 조심스럽게 움직였다." : beat.dialogue;
            case TRANSFER_STAIR_BACK -> passageCompanion() ? "민우와 도식은 왼쪽 방문이 있는 통로에서 그 문을 지나 옆 작업 통로가 있는 모서리로 갔다." : beat.dialogue;
            case TRANSFER_STAIR_LATE -> passageCompanion() ? "민우와 도식은 짐방으로 올라가지 않고 아래 통로를 따라 왼쪽 방문을 지나쳤다. 옆 작업 통로에 인기척이 들렸다." : beat.dialogue;
            case TRANSFER_OFFICE_OPEN -> passageCompanion() ? "민우와 도식은 모서리를 돌아 옆 작업 통로를 살폈다. 오른쪽 작은 방에서 나무 상자를 든 일꾼이 나왔다. 방 안에는 종이가 펼쳐진 책상이 있었다." : beat.dialogue;
            case TRANSFER_OFFICE_FOLLOW -> passageCompanion() ? "민우와 도식은 일꾼을 따라 작업 통로 안쪽으로 움직였다. 옆 통로 끝의 짧은 돌계단 위 열린 입구로 희미한 바깥 빛이 들어왔다." : beat.dialogue;
            case TRANSFER_OFFICE_FOLLOW_END -> passageCompanion() ? "민우와 도식은 계단 아래에 멈췄다. 지상 쪽으로 이어질 만한 길을 확인했지만 아직 밖으로 나가지는 않았다." : beat.dialogue;
            case TRANSFER_OFFICE_READ -> passageCompanion() ? "일꾼이 멀어지자 민우와 도식은 열린 작은 방으로 들어갔다. 책상의 장부에는 여러 줄의 수량 표시와 묶음마다 빗금이 있었다. 이름은 보이지 않았다." : beat.dialogue;
            case TRANSFER_OFFICE_READ_END -> passageCompanion() ? "민우와 도식은 표시를 기억했다. 무엇의 수량인지는 아직 알 수 없다. 두 사람은 방 입구로 물러날 준비를 했다." : beat.dialogue;
            case TRANSFER_OFFICE_LATE_END -> passageCompanion() ? "망설이는 사이 일꾼이 사라지고 다른 일꾼이 작은 방의 문을 닫고 떠났다. 민우와 도식은 기둥 뒤에 남았다." : beat.dialogue;
            case TRANSFER_ESCORT_FOLLOW -> passageCompanion() ? "민우와 도식은 세 사람의 뒤를 따랐다. 그들은 계단에 이르기 전에 오른쪽 옆 통로로 꺾었다." : beat.dialogue;
            case TRANSFER_ESCORT_INSPECT -> passageCompanion() ? "민우와 도식은 방 밖으로 물러나 기둥 뒤에 숨었다. 열쇠 든 남자가 돌아와 방문을 잠그고 옆 통로로 걸어가자 그 뒤를 따랐다." : beat.dialogue;
            case TRANSFER_ESCORT_LATE -> passageCompanion() ? "방을 잠근 남자가 계단 가까운 오른쪽 옆 통로로 걸어갔다. 민우와 도식은 거리를 두고 그 뒤를 따랐다." : beat.dialogue;
            case TRANSFER_ESCORT_AID -> passageCompanion() ? "열쇠 든 남자가 나무문 쪽을 보는 사이 민우와 도식은 노인을 부축해 옆 창고로 들어가 안쪽 벽의 긴 나무 의자에 앉혔다. 민우는 문을 조금 당겨 복도에서 안쪽이 보이지 않게 했다. 갈색 옷 남자는 혼자 문 쪽으로 걸어가 주의를 끌었다." : beat.dialogue;
            case TRANSFER_ESCORT_AID_END -> passageCompanion() ? "노인은 숨을 고르고 있다. 민우와 도식은 창고 안쪽에 남았다. 아직 안전한 탈출이 아니다. 갈색 옷 남자의 상황은 보이지 않는다." : beat.dialogue;
            case TRANSFER_ESCORT_GATE -> passageCompanion() ? "민우와 도식은 모습을 드러내지 않았다. 갈색 옷 남자가 다시 노인을 부축했고, 문이 열리자 열쇠 든 남자가 둘을 안쪽으로 데려갔다." : beat.dialogue;
            case TRANSFER_ESCORT_GATE_END -> passageCompanion() ? "민우와 도식은 세 사람이 들어간 문의 위치를 기억하며 바깥쪽 벽으로 움직였다. 두 사람을 구하지는 못했다." : beat.dialogue;
            case TRANSFER_ESCORT_LATE_END -> passageCompanion() ? "망설이는 사이 세 사람이 사라지고 문이 닫혔다. 민우와 도식은 모서리 뒤에 남았다. 노인을 돕거나 뒤따라가지 못했다." : beat.dialogue;
            case TURN_CART_REAR -> passageCompanion() ? "뒷마당 입구에서 기다리던 민우와 도식은 바퀴 소리를 들었다. 바퀴 소리가 가까워지자 갈색 옷 남자가 문에 걸린 막대 쪽으로 손을 뻗었다." : beat.dialogue;
            case TURN_CART_YARD -> passageCompanion() ? "민우와 도식은 마당 밖에서 수레꾼이 움직이기를 기다렸다. 수레가 아까의 창고 쪽으로 출발하면 벽을 따라 뒤쫓기로 했다." : beat.dialogue;
            case TURN_CART_LATE -> passageCompanion() ? "창고 앞에 머물던 민우와 도식은 빈 수레가 골목을 지나가는 것을 보았다. 수레를 따라 모퉁이를 돌아가자 창고 뒤쪽 큰 문이 보였다." : beat.dialogue;
            case TURN_CART_FOLLOW -> passageCompanion() ? "민우와 도식은 수레를 뒤따랐다. 두 보따리를 실은 수레와 등불이 창고를 떠나 골목 안쪽으로 움직였다." : beat.dialogue;
            case TURN_CART_FOLLOW_END -> passageCompanion() ? "민우와 도식은 수레와 거리를 유지했다. 이제 이동 중인 짐을 계속 추적할 수 있지만 창고 안에 무엇이 남았는지는 모른다." : beat.dialogue;
            case TURN_CART_PEEK -> passageCompanion() ? "수레가 떠난 뒤 갈색 옷 남자가 창고 안쪽으로 깊숙이 들어가 보이지 않게 되었다. 민우와 도식은 문 밖에서 안을 들여다보았다. 짐을 놓던 받침과 다른 상자들이 남아 있었다." : beat.dialogue;
            case TURN_CART_PEEK_END -> passageCompanion() ? "남자가 돌아와 문을 닫기 전에 민우와 도식은 벽 뒤로 물러났다. 짐을 임시로 모으는 창고라는 점은 확인했지만 수레가 어디로 갔는지는 놓쳤다." : beat.dialogue;
            case TURN_CART_LATE_END -> passageCompanion() ? "망설이는 사이 수레는 떠났고 갈색 옷 남자가 뒷문에 막대를 다시 걸었다. 민우와 도식은 뒷마당 입구에 남았다." : beat.dialogue;
            case TURN_GUARD_ASK -> passageCompanion() ? "민우와 도식은 경비가 알려 준 대로 큰길의 오른쪽 굽이 직전 왼쪽 초소로 걸어갔다." : beat.dialogue;
            case TURN_GUARD_FOLLOW -> passageCompanion() ? "민우와 도식은 맞은편 처마에서 경비가 들어갔던 초소를 계속 지켜보았다." : beat.dialogue;
            case TURN_GUARD_LATE -> passageCompanion() ? "민우와 도식은 큰길을 조금 더 걷다가 왼쪽 건물 문 위의 등불 아래에서 인기척이 들리는 것을 알아차렸다." : beat.dialogue;
            case TURN_GUARD_REPORT -> passageCompanion() ? "민우는 도식을 처마 밑에 남겨 두고 경비에게 다가가 대장장이 만복 아저씨가 사라졌다고 알렸다." : beat.dialogue;
            case TURN_GUARD_REPORT_END -> passageCompanion() ? "민우는 도식이 기다리는 초소 앞 처마 쪽으로 물러났다. 경비에게 만복의 이름을 알렸지만 아직 도움을 받지 못했다." : beat.dialogue;
            case TURN_GUARD_PAPER -> passageCompanion() ? "민우와 도식은 맞은편에 남았다. 사복 남자가 도착하자 경비는 접힌 종이를 건넸다. 남자는 종이를 챙기고 큰길 굽은 쪽으로 걸어갔다." : beat.dialogue;
            case TURN_GUARD_PAPER_END -> passageCompanion() ? "민우와 도식은 사복 남자가 걷는 방향으로 조금 움직였다. 종이의 내용은 보지 못했지만 초소에서 종이가 전달됐다는 사실과 남자의 이동 방향은 확인했다." : beat.dialogue;
            case TURN_GUARD_LATE_END -> passageCompanion() ? "민우가 결정을 내리지 못하는 사이 경비는 초소 안으로 들어갔고 사복 남자는 굽은 길을 지나 사라졌다. 민우와 도식은 초소 맞은편에 남았다." : beat.dialogue;
            case TURN_STAIR_PEEK -> passageCompanion() ? "아래 통로에 물러난 민우와 도식은 계단 위를 다시 살폈다. 짐방에서 회색 옷 남자가 나와 계단 쪽에 섰다." : beat.dialogue;
            case TURN_STAIR_BACK -> passageCompanion() ? "민우와 도식은 물동이 든 남자가 왼쪽 문으로 향하는 것을 보고 그를 피하려 계단 아래쪽 벽으로 되돌아갔다." : beat.dialogue;
            case TURN_STAIR_LATE -> passageCompanion() ? "통로 모서리에서 잠시 기다리던 민우와 도식은 계단 위를 살폈다. 회색 옷 남자가 아직 그 자리에 있었다." : beat.dialogue;
            case TURN_STAIR_APPROACH -> passageCompanion() ? "민우는 도식에게 아래 기둥 뒤에서 기다리라고 손짓하고 계단 아래에서 남자에게 말을 걸었다." : beat.dialogue;
            case TURN_STAIR_ADMIT -> passageCompanion() ? "남자는 민우가 계단을 오르자 나무패를 확인하고 돌려주었다. 민우만 계단을 올라 오른쪽 짐방으로 들어갔다. 도식은 아래 기둥 뒤에서 기다리고 있다." : beat.dialogue;
            case TURN_STAIR_ADMIT_END -> passageCompanion() ? "민우는 지시를 듣고 보따리 곁에 멈췄다. 위쪽 마당에서 짐을 수레에 싣는다는 사실을 확인했다. 도식은 아래에 있어 민우 곁에는 없다." : beat.dialogue;
            case TURN_STAIR_DENY_END -> passageCompanion() ? "민우는 계단 아래의 도식에게 돌아와 함께 왼쪽 방문 쪽 통로로 물러났다. 남자가 민우의 얼굴을 보았으니 다시 올라갈 때는 조심해야 한다." : beat.dialogue;
            case TURN_STAIR_BACK_END -> passageCompanion() ? "민우와 도식은 계단 쪽에 모습을 드러내지 않고 기둥을 끼고 왼쪽 방문이 있는 통로로 돌아갔다. 위쪽 짐방에 들어갈 기회는 놓쳤다." : beat.dialogue;
            case TURN_STAIR_LATE_END -> passageCompanion() ? "남자가 짐방으로 돌아간 뒤 민우와 도식은 계단 아래 벽에서 왼쪽 방문 쪽으로 조심히 물러났다. 이번에는 검문을 받지 않았다." : beat.dialogue;
            case TURN_CELL_PEEK -> passageCompanion() ? "민우와 도식은 기둥 뒤에서 닫힌 방문을 다시 지켜보았다. 잠시 뒤 물동이를 갖다 주었던 남자의 발소리가 가까워졌다." : beat.dialogue;
            case TURN_CELL_BACK -> passageCompanion() ? "옆방에 들어갔던 남자가 다시 나왔다. 민우와 도식은 그를 따라 왼쪽 방문이 있는 통로의 기둥 뒤까지 되돌아왔다." : beat.dialogue;
            case TURN_CELL_LATE -> passageCompanion() ? "민우와 도식은 기둥 뒤에서 기다렸다. 큰 통로 쪽 발소리가 들리더니 남자가 다시 방문 쪽으로 오는 소리가 들렸다." : beat.dialogue;
            case TURN_CELL_FOLLOW -> passageCompanion() ? "민우와 도식은 셋이 통로를 따라 움직이는 것을 보고 거리를 두고 뒤따랐다. 부축받는 남자는 걸음이 느렸다." : beat.dialogue;
            case TURN_CELL_FOLLOW_END -> passageCompanion() ? "세 사람이 통로 안쪽을 향해 갔다. 민우와 도식은 두 남자를 놓치지 않으려고 걸음을 옮겼다. 아직 신원이나 최종 목적지는 확인하지 못했다." : beat.dialogue;
            case TURN_CELL_INSPECT -> passageCompanion() ? "셋이 멀어지자 민우와 도식은 열린 방문으로 들어갔다. 안쪽에는 쇠창살 문 하나와 벽을 따라 놓인 긴 의자, 탁자 위 물동이가 있었다. 쇠창살 안쪽에는 남은 사람이 보이지 않았다." : beat.dialogue;
            case TURN_CELL_INSPECT_END -> passageCompanion() ? "민우와 도식은 방 안의 구조를 기억했다. 남자가 돌아오기 전에 문 밖으로 물러나야 한다. 두 사람이 향한 방향은 알지만 뒤따라가지는 못했다." : beat.dialogue;
            case TURN_CELL_LATE_END -> passageCompanion() ? "민우가 망설이는 사이 끌려가던 두 남자는 통로 너머로 멀어졌다. 열쇠를 가진 남자가 홀로 돌아와 방문을 다시 잠갔다. 민우와 도식은 기둥 뒤에 남았다." : beat.dialogue;
            case LEAD_CART_REAR -> passageCompanion()
                    ? "민우와 도식은 갈색 옷 남자가 돌아간 모퉁이를 조심히 돌아 창고 뒷마당이 보이는 벽 가까이에 멈췄다. 남자는 물건을 들일 만한 큰 나무문 앞에서 잠시 멈췄다." : beat.dialogue;
            case LEAD_CART_REAR_END -> passageCompanion()
                    ? "민우와 도식은 뒷마당 입구 쪽에 몸을 숨겼다. 앞으로 수레가 오면 여기서 확인할 수 있겠지만 아직 짐이나 사람을 본 것은 아니었다." : beat.dialogue;
            case LEAD_CART_YARD -> passageCompanion()
                    ? "민우와 도식은 등불을 따라 골목 저편의 옆 마당에 이르렀다. 비어 있는 손수레 옆에서 등불 든 남자가 다른 남자에게 말을 걸었다." : beat.dialogue;
            case LEAD_CART_YARD_END -> passageCompanion()
                    ? "민우와 도식은 마당 밖에서 수레가 출발할 때를 기다렸다. 수레에 무엇을 실을지는 아직 몰랐다." : beat.dialogue;
            case LEAD_CART_LATE -> passageCompanion()
                    ? "민우와 도식이 어느 쪽을 쫓을지 망설이는 사이 두 남자가 모두 골목 너머로 사라졌다." : beat.dialogue;
            case LEAD_GUARD_START -> passageCompanion()
                    ? "민우와 도식은 처마 밑에서 두 경비를 살폈다. 앞서가던 두 사람은 큰길 굽은 곳에 다다라 잠깐 멈춰 서로 말을 나눴다." : beat.dialogue;
            case LEAD_GUARD_LATE_START -> passageCompanion()
                    ? "민우와 도식은 갈림길까지 가서 오른쪽을 살폈지만 등불은 보이지 않았다. 결국 둘은 왼쪽 큰길 쪽으로 걸음을 옮겼다." : beat.dialogue;
            case LEAD_GUARD_ASK -> passageCompanion()
                    ? "민우와 도식은 숨었던 처마 아래에서 나왔다. 민우가 등불 든 경비에게 다가가자 도식은 한 걸음 뒤에서 기다렸다. 다른 경비는 먼저 큰길을 따라 걸어갔다." : beat.dialogue;
            case LEAD_GUARD_ASK_END -> passageCompanion()
                    ? "민우는 고개를 끄덕이고 도식과 함께 물러났다. 경비가 가리킨 방향은 알았지만, 만복의 일은 말하지 않았다. 그곳의 책임자가 믿을 만한 사람인지는 아직 모른다." : beat.dialogue;
            case LEAD_GUARD_FOLLOW -> passageCompanion()
                    ? "민우와 도식은 처마 밑을 따라 거리를 두고 두 경비를 뒤따랐다. 큰길이 오른쪽으로 굽기 직전, 등불 든 경비가 왼쪽의 작은 초소로 들어갔다. 다른 경비는 굽은 길을 따라 더 멀어졌다." : beat.dialogue;
            case LEAD_GUARD_FOLLOW_END -> passageCompanion()
                    ? "민우와 도식은 맞은편 처마 밑에 멈춰 초소의 위치를 기억했다. 안에 누가 있는지, 도움을 받을 수 있는지는 확인하지 못했다." : beat.dialogue;
            case LEAD_GUARD_LATE_END -> passageCompanion()
                    ? "민우와 도식은 큰길 굽은 곳에 머물렀다. 누구에게 말을 걸어야 할지는 찾지 못했다." : beat.dialogue;
            case LEAD_STAIR_PEEK -> passageCompanion()
                    ? "민우와 도식은 발소리를 죽이고 계단을 올라갔다. 오른쪽 방 입구 모서리에서 안쪽을 보자 두 남자가 보따리를 나무 상자 위에 내려놓고 있었다." : beat.dialogue;
            case LEAD_STAIR_PEEK_END -> passageCompanion()
                    ? "민우와 도식은 남자들이 몸을 돌리기 전에 계단 아래까지 내려와 통로 쪽 벽 가까이로 물러났다. 대장장이를 나중에 옮긴다는 말은 들었지만, 만복 아저씨인지 아직 확인하지 못했다." : beat.dialogue;
            case LEAD_STAIR_BACK -> passageCompanion()
                    ? "민우와 도식은 계단을 오르지 않고 아래 통로의 왼쪽 방문 근처까지 되돌아왔다. 물동이를 든 낯선 남자가 큰 통로 쪽에서 다가왔다." : beat.dialogue;
            case LEAD_STAIR_BACK_END -> passageCompanion()
                    ? "민우와 도식은 문 앞에서 떨어져 가까운 통로 기둥 뒤에 숨었다. 남자가 왼쪽 문 앞을 향하는 것은 보았지만 무엇을 하려는지는 아직 몰랐다." : beat.dialogue;
            case LEAD_STAIR_LATE_END -> passageCompanion()
                    ? "민우와 도식은 급히 계단 밑에서 통로 쪽으로 물러나 계단 위에서 보이지 않는 벽 모서리 뒤에 숨었다. 지금은 올라가기 어렵다." : beat.dialogue;
            case LEAD_CELL_START -> passageCompanion()
                    ? "민우와 도식은 문 너머 목소리가 잦아들자 발소리가 가까워지는 쪽을 살폈다. 둘은 방문 앞에서 물러나 통로 기둥 뒤로 몸을 숨겼다." : beat.dialogue;
            case LEAD_CELL_LATE_START -> passageCompanion()
                    ? "큰 통로 쪽 발소리가 가까워졌다. 민우와 도식은 기둥 뒤에서 움직이지 않고 오른쪽 통로의 왼쪽 방문 쪽을 살폈다." : beat.dialogue;
            case LEAD_CELL_PEEK -> passageCompanion()
                    ? "남자가 문을 열고 방 안의 탁자에 물동이를 내려놓는 사이, 민우와 도식은 열린 문 가장자리로 다가가 안쪽을 보았다. 쇠창살 뒤에 두 사람이 앉아 있었다." : beat.dialogue;
            case LEAD_CELL_PEEK_END -> passageCompanion()
                    ? "민우와 도식은 남자가 돌아보기 전에 원래 숨었던 기둥 뒤로 돌아왔다. 잠시 뒤 방문이 닫혔다. 쇠창살 뒤의 두 사람을 확인했지만 아직 구하지는 못했다." : beat.dialogue;
            case LEAD_CELL_FOLLOW -> passageCompanion()
                    ? "남자가 방에서 나와 문을 잠그고 열쇠를 챙겼다. 민우와 도식은 거리를 두고 따라갔다. 남자는 큰 통로 쪽으로 돌아가 선반이 보이는 옆방으로 들어갔다." : beat.dialogue;
            case LEAD_CELL_FOLLOW_END -> passageCompanion()
                    ? "민우와 도식은 통로 모서리에 멈췄다. 남자가 들어간 방의 위치는 알았다. 열쇠를 가져온 것은 아니므로 문을 열 방법은 아직 없다." : beat.dialogue;
            case LEAD_CELL_LATE_END -> passageCompanion()
                    ? "민우와 도식은 문이 다시 잠긴 것을 확인했다. 열쇠가 어디로 갔는지 이번에는 확인하지 못했다." : beat.dialogue;
            case CROSS_OUT_FROM_RISK -> passageCompanion()
                    ? "민우와 도식은 닫힌 문 앞에서 여인의 말을 되새겼다. 밤마다 짐이 옮겨졌다면 만복 아저씨가 있던 곳과 관련이 있을지도 모른다. 둘은 갈림길 쪽으로 조금 다가갔다." : beat.dialogue;
            case CROSS_OUT_FROM_CAUTION -> passageCompanion()
                    ? "민우와 도식은 여인이 알려 준 왼쪽 큰길 방향을 기억하며 골목 끝으로 조금 다가갔다." : beat.dialogue;
            case CROSS_OUT_FROM_LATE -> passageCompanion()
                    ? "민우와 도식은 문 앞에서 물러나 갈림길을 살폈다. 왼쪽과 오른쪽으로 길이 갈라져 있었다. 어디로 이어지는지는 아직 몰랐다." : beat.dialogue;
            case CROSS_OUT_TRACE -> passageCompanion()
                    ? "민우와 도식은 갈림길에서 오른쪽으로 돌아, 거리를 두고 등불을 쫓았다. 남자는 골목 안쪽 나무 건물 앞에 멈추고 열린 문 안의 사람에게 말을 걸었다." : beat.dialogue;
            case CROSS_OUT_TRACE_END -> passageCompanion()
                    ? "민우와 도식은 맞은편 처마 기둥 뒤에서 숨죽였다. 해가 뜨기 전에 수레를 뒷문에 대라는 지시와 이 건물의 위치를 기억했다. 짐의 내용은 아직 알 수 없었다." : beat.dialogue;
            case CROSS_OUT_HELP -> passageCompanion()
                    ? "민우와 도식은 갈림길에서 왼쪽으로 돌았다. 문이 닫힌 건물들이 늘어선 큰길에 이르자 경비복을 입은 남자 둘이 앞쪽으로 걸어가는 모습이 보였다." : beat.dialogue;
            case CROSS_OUT_HELP_END -> passageCompanion()
                    ? "민우와 도식은 가까운 건물 처마 밑에 멈추었다. 두 사람 중에 믿을 만한 경비가 있을지는 아직 모른다. 다가가기 전에 그들이 어디로 가는지 살펴보기로 했다." : beat.dialogue;
            case CROSS_OUT_LATE -> passageCompanion()
                    ? "민우와 도식이 어느 길로 갈지 고민하는 사이 남자의 등불이 오른쪽 모퉁이 너머로 사라졌다." : beat.dialogue;
            case CROSS_IN_KEEPER -> passageCompanion()
                    ? "큰 통로 쪽에서 발소리가 들렸다. 회색 옷 남자가 되돌아와 오른쪽 통로로 들어갔다. 민우와 도식은 기둥 뒤에서 남자가 멀어지기를 기다렸다." : beat.dialogue;
            case CROSS_IN_TRACE -> passageCompanion()
                    ? "민우와 도식은 짐꾼과 간격을 두고 따라가 계단 아래 벽 가까이에서 멈췄다. 짐꾼은 계단 위 평평한 바닥에 보따리를 내려놓고 회색 옷 남자에게 나무패를 보여 주었다." : beat.dialogue;
            case CROSS_IN_TRACE_END -> hasWoodPass()
                    ? "올라가는 사람은 패를 보여 주고 오른쪽 방으로 짐을 나르는구나. 나도 나무패가 하나 있지만, 돌아올 때도 확인한다니 조심해야겠어." : beat.dialogue;
            case CROSS_IN_ROOM -> passageCompanion()
                    ? "민우와 도식은 짐꾼이 계단으로 올라가자 왼쪽 방문 앞으로 다가갔다. 도식이 계단 쪽을 살피는 동안 민우가 문고리를 조심스럽게 당겨 보았지만 문은 잠겨 있었다." : beat.dialogue;
            case CROSS_IN_LATE -> passageCompanion()
                    ? "민우와 도식이 움직이지 못하는 사이 짐꾼의 발소리가 계단 위로 멀어졌다. 큰 통로 쪽에서도 새로운 발소리가 들려 둘은 기둥 뒤에 그대로 숨었다." : beat.dialogue;
            case ANVIL_APPROACH -> holdChoice == HoldChoice.RELEASE
                    ? "민우와 도식은 안쪽 통로 입구를 지나 굽은 길을 따라갔다. 왼쪽의 열린 나무문에서 망치 소리가 들렸다. 둘은 바로 옆에 문 없는 작은 빈방을 발견해 안쪽으로 몸을 숨겼다."
                    : beat.dialogue;
            case ANVIL_PEER -> holdChoice == HoldChoice.RELEASE
                    ? "도식에게 빈방 안쪽에서 기다리라고 손짓한 민우는 벽을 끼고 옆 작업실 문으로 다가갔다. 열린 문짝 뒤에서 안을 엿보니 한 사람이 모루 앞에 서 있었다."
                    : beat.dialogue;
            case ANVIL_RETURN -> holdChoice == HoldChoice.RELEASE
                    ? "안쪽 방에서 발소리가 들렸다. 민우는 얼른 문 밖으로 나와 도식이 기다리는 옆 빈방 안쪽에 다시 숨었다."
                    : beat.dialogue;
            case ANVIL_LISTEN_END -> holdChoice == HoldChoice.RELEASE
                    ? "민우는 도식이 기다리는 옆 빈방으로 물러났다. 새벽 종이 울리기 전에 짐이 먼저 나간다는 사실을 확인했다. 만복은 민우가 왔다는 것을 아직 몰랐다."
                    : beat.dialogue;
            case ANVIL_LATE -> holdChoice == HoldChoice.RELEASE
                    ? "민우가 망설이는 사이 남자가 안쪽 방에서 돌아왔다. 민우는 도식이 기다리는 옆 빈방으로 물러났고 남자는 문을 닫아 버렸다."
                    : beat.dialogue;
            case OUTLET_LEAVE -> holdChoice == HoldChoice.RELEASE
                    ? "민우와 도식은 빈방에서 나와 작업실 앞을 지나 통로를 더 걸어갔다. 빗소리가 가까워지자 왼쪽 옆 통로 안쪽에 함께 숨었다."
                    : beat.dialogue;
            case OUTLET_PICK -> holdChoice == HoldChoice.RELEASE
                    ? "지금 도식과 함께 나가 도움을 청할 수도 있다. 도식만 먼저 보내면 민우는 안에 남은 사람들을 더 살펴볼 수 있지만 지금 함께 나갈 기회를 놓친다."
                    : beat.dialogue;
            case OUTLET_EXIT -> holdChoice == HoldChoice.RELEASE
                    ? "남자가 짐꾼들 쪽을 바라보는 동안 민우와 도식은 열린 문을 지나 빗속 마당으로 나왔다. 가까운 낮은 돌담 뒤에 함께 숨었다."
                    : beat.dialogue;
            case OUTLET_STAY_PLAN -> {
                if (holdChoice == HoldChoice.RELEASE)
                    yield "도식 씨가 밖으로 나가 도움을 청하면 나는 안에 남은 사람들을 더 찾아볼 수 있어. 문이 닫히기 전에 도식 씨를 먼저 보내야 해.";
                if (anvilChoice == AnvilChoice.TALK)
                    yield "아저씨는 도움을 불러 달라고 하셨지만 다시 들어오지 못할 수도 있어. 남은 사람들의 위치를 조금이라도 더 알아둬야 해.";
                if (holdChoice == HoldChoice.WATCH)
                    yield "아까 다른 방으로 끌려간 사람도 구하지 못했어. 이 문이 닫히면 돌아오기 어려울 테니 먼저 더 살펴봐야겠어.";
                yield beat.dialogue;
            }
            case OUTLET_GATE_SHUT -> holdChoice == HoldChoice.RELEASE
                    ? "도식이 마당으로 나가는 것을 확인했다. 남자가 돌아와 양쪽 나무문을 닫고 오른쪽 지하 통로로 걸어갔다."
                    : beat.dialogue;
            case OUTLET_STAY_END -> holdChoice == HoldChoice.RELEASE
                    ? "도식 씨는 밖으로 나갔어. 도움을 찾아 주면 좋겠어. 나는 오른쪽으로 간 남자가 어디로 향하는지 확인해야 해."
                    : beat.dialogue;
            case OUTLET_LATE -> holdChoice == HoldChoice.RELEASE
                    ? "두 사람이 움직일 틈을 놓친 사이 남자가 돌아와 큰 문을 닫았다. 오른쪽으로 몇 걸음 옮기던 남자가 왼편을 돌아봤다."
                    : beat.dialogue;
            case OUTLET_TIMEOUT_END -> holdChoice == HoldChoice.RELEASE
                    ? "도식 씨도 나도 아직 안에 있어. 남자가 멀어질 때까지 움직이지 말고 기다려야 해."
                    : beat.dialogue;
            case PASSAGE_YARD_FROM -> passageCompanion()
                    ? "민우와 도식은 낮은 돌담 뒤에서 짐꾼들이 멀어지는 것을 지켜봤다. 두 사람이 앞쪽 건물에 닿기 전에 왼쪽 건물 벽을 따라 함께 조심스럽게 다가갔다."
                    : beat.dialogue;
            case PASSAGE_YARD_TRACE -> passageCompanion()
                    ? "민우와 도식은 건물 앞을 가로질러 오른쪽 문 옆 벽에 함께 몸을 붙였다. 짐꾼들은 문 안의 바닥에 작은 보따리를 하나씩 내려놓았다."
                    : beat.dialogue;
            case PASSAGE_YARD_ESCAPE -> passageCompanion()
                    ? "민우와 도식은 왼쪽 작은 문을 지나 함께 바깥 골목으로 들어섰다. 뒤편의 짐꾼들이 어디로 들어갔는지는 더 살필 수 없었다."
                    : beat.dialogue;
            case PASSAGE_IN_FROM_LATE -> passageCompanion()
                    ? "민우와 도식은 숨을 죽였다. 남자가 왼쪽을 확인하려던 순간 오른쪽 통로 안에서 누군가 그를 불렀다."
                    : beat.dialogue;
            case PASSAGE_IN_LATE_MOVE -> passageCompanion()
                    ? "남자가 오른쪽으로 들어가 시야에서 사라진 뒤 민우와 도식은 왼쪽 통로에서 나와 큰 문 앞을 지나 함께 오른쪽 통로 안으로 들어갔다."
                    : beat.dialogue;
            case PASSAGE_IN_TRACE -> passageCompanion()
                    ? "민우와 도식은 남자가 계단을 올라가기를 기다렸다가 아래쪽 벽을 끼고 함께 뒤따랐다. 계단 아래 벽 가까이 몸을 낮추니 위쪽에서 다른 남자와 이야기하는 모습이 보였다."
                    : beat.dialogue;
            case PASSAGE_IN_CELL -> passageCompanion()
                    ? "민우와 도식은 남자가 계단으로 멀어지는 사이 왼쪽 문에 가까이 다가가 틈으로 안을 살폈다. 방 안쪽에는 창살 너머로 처음 보는 두 사람이 앉아 있었다."
                    : beat.dialogue;
            case PASSAGE_IN_LATE -> passageCompanion()
                    ? "두 사람이 망설이는 사이 남자는 계단 위로 사라졌다. 잠시 뒤 다시 내려와 왼쪽 방문을 닫고 지나갔다. 민우와 도식은 통로 입구의 벽 뒤에서 남자가 멀어지기까지 기다렸다."
                    : beat.dialogue;
            case TRUST_OUT_FROM_TRACE -> passageCompanion()
                    ? "남자들의 이야기가 이어지는 동안 민우와 도식은 벽을 따라 조용히 물러났다. 마당 건너편의 작은 문으로 돌아가기로 했다." : beat.dialogue;
            case TRUST_OUT_FROM_CHECK -> passageCompanion()
                    ? "민우와 도식은 작은 문을 나온 뒤 낯선 골목을 따라 앞으로 걸어갔다. 앞쪽에 나무 담이 보였다. 담 앞에서 길은 왼쪽과 오른쪽으로 이어지는 듯했다." : beat.dialogue;
            case TRUST_OUT_FROM_LATE -> passageCompanion()
                    ? "오른쪽 배달 문이 닫힌 것을 확인한 민우와 도식은 마당 왼쪽의 작은 문으로 향했다." : beat.dialogue;
            case TRUST_OUT_GATE -> passageCompanion()
                    ? "민우와 도식은 작은 문을 통과해 나무 건물 사이의 바깥 골목으로 들어섰다. 골목 끝까지 조심스레 걸어갔다." : beat.dialogue;
            case TRUST_OUT_SEE -> passageCompanion()
                    ? "골목 끝은 양옆으로 갈리는 길이었다. 바로 앞 오른쪽 집에서 한 여인이 문을 닫으려다 빗속의 민우와 도식을 발견했다." : beat.dialogue;
            case TRUST_OUT_GREETING -> passageCompanion()
                    ? "두 분, 이 밤중에 무슨 일이세요? 저쪽에 등불이 보이네요. 순찰하는 사람들이 지나가기 전에 문을 닫으려던 참이에요." : beat.dialogue;
            case TRUST_OUT_TELL -> passageCompanion()
                    ? "저는 민우예요. 도식 씨와 함께 저쪽 작은 문 너머 마당으로 나왔어요. 그 아래 지하에서 대장장이 만복 아저씨를 봤는데, 나오질 못하고 계세요." : beat.dialogue;
            case TRUST_OUT_RISK_END -> passageCompanion()
                    ? "여인은 다가오는 등불을 보고 문을 닫았다. 민우와 도식은 장터 방향과 여인의 짐꾼 이야기를 기억했다. 이제 여인도 민우, 도식과 만복의 이름을 알게 됐다." : beat.dialogue;
            case TRUST_IN_FROM_TRACE -> passageCompanion()
                    ? "계단 위에서 이야기가 이어지는 사이 민우와 도식은 몸을 낮춘 채 왼쪽 방문 앞을 지나 통로 입구로 함께 되돌아갔다. 잠시 뒤 남자가 내려와 문을 닫는 소리가 들렸다." : beat.dialogue;
            case TRUST_IN_FROM_CHECK -> passageCompanion()
                    ? "계단에서 발소리가 들렸다. 민우와 도식은 방에 들어가지 않고 왼쪽 문가에서 물러나 통로 입구의 벽 뒤로 돌아갔다. 남자가 내려와 방문을 닫는 소리가 났다." : beat.dialogue;
            case TRUST_IN_FROM_LATE -> passageCompanion()
                    ? "민우와 도식은 통로 입구의 벽 뒤에서 귀를 기울였다. 회색 옷 남자가 지나간 쪽, 닫힌 큰 출입문 앞에서 새로운 말소리가 들렸다." : beat.dialogue;
            case TRUST_IN_SEE -> passageCompanion()
                    ? "민우와 도식은 오른쪽 통로 입구의 나무기둥 뒤에서 큰 출입문 쪽을 엿봤다. 회색 옷 남자 옆에 짐꾼이 작은 받침 의자를 벽에 놓고 나무패 두 개를 올려 두었다." : beat.dialogue;
            case TRUST_IN_TAKE -> passageCompanion()
                    ? "민우는 도식에게 나무기둥 뒤에서 기다리라고 손짓했다. 그는 큰 통로 쪽을 살핀 뒤 받침에 다가가 왼손으로 나무패 한 개의 끈을 들어 올렸다. 나무패에는 두 줄이 새겨져 있었다." : beat.dialogue;
            case TRUST_IN_POCKET -> passageCompanion()
                    ? "나무패를 품에 넣은 민우는 곧바로 오른쪽 통로 입구에서 기다리던 도식에게 돌아왔다. 받침 위에는 한 개만 남았다." : beat.dialogue;
            case TRUST_IN_RISK_END -> switch (passageChoice) {
                case TRACE -> "계단 위에도 지키는 사람이 있었지. 패가 있어도 나를 믿어 줄지는 몰라. 어떻게 쓰는지 더 확인해야 해.";
                case CHECK -> "아까 본 방의 두 사람도 구할 방법을 찾아야 해. 이 패가 어디에 쓰이는지 먼저 확인하자.";
                default -> beat.dialogue;
            };
            case TRUST_IN_WATCH -> passageCompanion()
                    ? "민우와 도식은 움직이지 않고 기다렸다. 잠시 뒤 갈색 옷의 낯선 짐꾼이 나타나 받침에서 나무패 두 개를 집어 들었다." : beat.dialogue;
            case TRUST_IN_LATE -> passageCompanion()
                    ? "민우와 도식이 망설이며 멀리 들리는 발소리에 신경 쓰는 사이 누군가 잠깐 들렀다가 떠났다. 다시 살펴보니 받침 위의 나무패가 모두 사라져 있었다." : beat.dialogue;
            // A saved boat is still at the original pier, not at the fishermen's landing.
            case FERRY_LATE -> canCrossByBoat()
                    ? "처마에서 쏟아진 물이 흙바닥의 그림을 지웠다. 나루로 내려가는 돌계단이 잠겼다는 외침이 들렸다."
                    : beat.dialogue;
            case BEACON_DETOUR -> canCrossByBoat()
                    ? "나루로 곧장 내려가는 계단이 물에 잠겼다. 뱃사공이 그림에서 나뭇가지를 떼고 언덕 뒤쪽 길을 가리켰다."
                    : beat.dialogue;
            case BEACON_HILL -> canCrossByBoat()
                    ? "묶어 둔 배까지 가려면 산등성이를 돌아야겠어. 물이 더 차기 전에 서두르게."
                    : beat.dialogue;
            case HOMECOMING_BURN -> signalChoice == SignalChoice.CATCH
                    ? "방금 그 남자한테 넘긴 종이, 어디서 났지?" : beat.dialogue;
            case HUSH_LIE -> switch (paperChoice) {
                case TAKE -> "그 사람이에요. 만복 아저씨한테 가짜 명령서를 전하려던 사람.";
                case TIMEOUT -> "그 사람이에요. 창고 앞에 도장이 든 짐을 버리고 간 사람.";
                default -> beat.dialogue;
            };
            case LOST_GUARD -> emberChoice == EmberChoice.LEAVE
                    ? "두 사람이 창고 옆 계단에 막 발을 디딜 때였다. 대장간을 지키던 경비대원이 계단을 뛰어 올라왔다."
                    : beat.dialogue;
            case RUN_SAFE -> entryChoice == EntryChoice.CHASED
                    ? "휴…… 따돌렸다." : beat.dialogue;
            case RUN_WHY -> emberOutcome == EmberOutcome.NAME_SEEN
                    ? "재이 씨, 혹시 만복 아저씨한테 무슨 일 생겼어요?" : beat.dialogue;
            case GO_LAMP -> jaeiHurt()
                    ? "재이가 다치지 않은 오른손으로 민우에게 등불의 손잡이를 건넸다." : beat.dialogue;
            case LIST_TOWEL -> jaeiHurt()
                    ? "응. 불 때문에 새로 다친 곳은 없어. 아까 다친 왼손은 천으로 감고 있더구나. 지금은 창고 뒤에서 주민들을 돌보고 있을 거야." : beat.dialogue;
            case BANK_ORDER -> porterKeptBundle()
                    ? "보따리는 여기에 둬. 애를 태우면 계단 위의 여분 모자를 챙겨 써. 돌아가서 대장장이를 계속 지켜봐." : beat.dialogue;
            case RESCUE_TURN -> hasBlanket()
                    ? "민우는 담요와 밧줄을 난간 옆에 내려놓고 아래를 향해 목소리를 높였다." : beat.dialogue;
            case HELP_PALM -> rescueChoice == RescueChoice.THROW
                    ? beat.dialogue : "재이야, 잠깐. 손바닥에 피가 나잖아. 언제 다친 거야?";
            case HELP_OK -> rescueChoice == RescueChoice.THROW
                    ? beat.dialogue : "창고에서 조금 긁혔어요. 이 정도는 괜찮아요.";
            case PATROL_PATH -> keeperInjured()
                    ? "뱃사공이 허리를 다친 관리인을 부축했다. 일행은 마을로 이어지는 둑길을 서둘러 걸었다."
                    : beat.dialogue;
            case TWO_REPORT -> toldCheolyongAboutOrder()
                    ? "아까 보여 드린 명령서 있잖아요. 그걸 받아 가려던 사람이 바로 그 짐꾼이에요."
                    : beat.dialogue;
            case TWO_HOW -> toldCheolyongAboutOrder()
                    ? "아까 그 명령서 때문에 오신 거예요?" : beat.dialogue;
            case TWO_HEARD -> toldCheolyongAboutOrder()
                    ? "응. 그런데 너랑 헤어진 뒤에 창고 안에서도 어르신 얘기가 나왔어." : beat.dialogue;
            case RECALL_BRIEF -> paperChoice == PaperChoice.FOLLOW
                    ? "네가 안 보여서 재이랑 창문 쪽으로 가 봤어." : beat.dialogue;
            case VISITOR_WHY -> toldCheolyongAboutOrder()
                    ? "창고에 남는다더니… 무슨 일이 생겼나?" : beat.dialogue;
            case PURSUIT_PAIR -> porterKeptBundle()
                    ? "짐꾼이 보따리를 발치에 내려놓았다. 등불을 든 남자가 그 앞에 서 있었다."
                    : beat.dialogue;
            case ALARM_BAG -> porterKeptBundle()
                    ? "밀짚모자에 초록색 옷. 아까 대장간 앞에서 챙겨 간 보따리를 그대로 들고 있었다."
                    : beat.dialogue;
            case CARRY_REST -> lowerStreetFlooded()
                    ? "물에 잠긴 계단 끝을 잘못 디딘 민우가 휘청거렸다. 철용은 얼른 걸음을 멈추고 할아버지를 고쳐 업었다."
                    : beat.dialogue;
            case ALLEY_WATER -> gateDropped()
                    ? "수문이 다시 닫힌 뒤로도 물은 계속 불어났다. 눈앞에서 돌계단 한 칸이 더 물에 잠겼다."
                    : beat.dialogue;
            case CROWD_WINDOW -> storehouseChoice == StorehouseChoice.WINDOW
                    ? "네. 아까 제가 들어갔던 그 작은 창문으로는 어른들이 빠져나오기 힘들어요."
                    : beat.dialogue;
            case OFFICE_DEPART -> keeperInjured()
                    ? "민우와 재이는 관리인을 부축해 관리소 밖으로 나왔다." : beat.dialogue;
            case MOORED_HOUSE -> dikeChoice == DikeChoice.BRIDGE
                    ? "네. 아까 대장님이 첫집 문턱까지 물이 찼다고 하셨거든요." : beat.dialogue;
            case PATROL_STREET -> lowerStreetFlooded()
                    ? "둑길 아래로 아랫골목 첫집이 보였다. 불어난 물이 문턱을 넘어 문을 세차게 두드렸다." : beat.dialogue;
            case WIND_CHAIN -> jaeiHurt()
                    ? "재이가 다치지 않은 손으로 바퀴를 밀었다. 쇠사슬이 팽팽해지더니 관리소 아래에서 거센 물소리가 들려왔다."
                    : beat.dialogue;
            case WIND_CHOICE -> pierFlooded()
                    ? "선착장까지 잠길 만큼 물이 불었다. 여기서 더 돌리면 벌어진 고리가 빠질 것 같다."
                    : beat.dialogue;
            case BOAT_ARRIVE -> pierFlooded()
                    ? "선착장은 이미 물에 잠겨 있었다. 민우가 물을 헤치고 불이 켜진 배로 다가갔다."
                    : beat.dialogue;
            case PIER_WATCH -> pierFlooded()
                    ? "벌써 선착장까지 물에 잠겼어. 저 배에 사람이 남아 있으면 위험해." : beat.dialogue;
            case PIER_SPLIT -> keeperInjured() ? beat.dialogue
                    : "관리인님은 쇠사슬이 잘 올라가는지 봐 주세요. 민우야, 우리 둘 중 한 명은 재이를 돕고 한 명은 나루로 가자.";
            case PIER_HEAVY -> jaeiHurt()
                    ? "네. 다친 손은 천으로 감아 뒀어요. 다른 손으로 밀 수는 있는데, 누가 같이 돌려 줘야 해요." : beat.dialogue;
            case HAUL_TOGETHER -> rescueChoice == RescueChoice.UPSTREAM
                    ? "두 사람은 밧줄을 잡고 재이가 있는 쪽으로 돌아와 함께 줄을 당겼다. 잠시 후 난간 아래에서 나루지기의 다급한 목소리가 들렸다."
                    : beat.dialogue;
            case UPSTREAM_REACT -> postChoice == PostChoice.STAIRS
                    ? "저 불빛… 아까 계단에서 봤던 거랑 같은 곳인가?" : beat.dialogue;
            case RESCUE_LOWER -> (dikeChoice == DikeChoice.VILLAGE ? "민우가 담요를 내려놓았다. " : "")
                    + beat.dialogue;
            case REPAIRING -> switch (repair) {
                case GRIP -> "민우는 검 손잡이에 적갈색 가죽끈을 교차해 감았다. 손잡이가 손에 단단히 잡혔다. 칼집 장식은 여전히 달각거렸다.";
                case SCABBARD -> "민우는 가죽끈으로 칼집 장식을 고정했다. 칼집을 들어 보니 달각거리던 소리가 멎었다.";
                case NONE -> "민우는 검과 칼집을 살폈다.";
            };
            case POST_FOOTSTEPS -> repair == Repair.SCABBARD
                    ? "민우가 계단 쪽으로 몸을 돌렸다. 돌벽 아래에서 젖은 돌을 밟는 소리가 두어 번 더 들리더니 잠잠해졌다."
                    : "민우가 계단 쪽으로 몸을 돌리자 칼집 장식이 달각거렸다. 돌벽 아래에서 들리던 발소리가 뚝 끊겼다.";
            case POST_REACTION -> repair == Repair.SCABBARD
                    ? "누가 이쪽으로 오고 있었는데…"
                    : "대장님이세요?";
            default -> beat.dialogue;
        };
    }

    void choose(Repair selection) {
        if (beat == Beat.CHOICE && selection != Repair.NONE) {
            repair = selection;
            beat = Beat.REPAIRING;
        }
    }

    void chooseAtPost(boolean descend) {
        if (beat == Beat.POST_CHOICE) {
            postChoice = descend ? PostChoice.STAIRS : PostChoice.WAIT;
            beat = descend ? Beat.POST_DESCEND : Beat.POST_WAIT;
        }
    }

    void chooseAtDike(boolean followJaei) {
        if (beat == Beat.DIKE_CHOICE) {
            dikeChoice = followJaei ? DikeChoice.VILLAGE : DikeChoice.BRIDGE;
            beat = followJaei ? Beat.DIKE_TO_VILLAGE : Beat.DIKE_TO_BRIDGE;
        }
    }

    void chooseAtStorehouse(StorehouseChoice selection) {
        if (beat == Beat.STOREHOUSE_CHOICE && selection != StorehouseChoice.UNRECORDED) {
            storehouseChoice = selection;
            beat = selection == StorehouseChoice.WINDOW ? Beat.STOREHOUSE_BOOST : Beat.STOREHOUSE_PUSH;
        }
    }

    // Each choice occurs at most once, in order. The recorded answers also work
    // as a history for existing saves and omit choices on paths we never took.
    Beat previousChoice() {
        if (landingChoice != LandingChoice.NONE) return landingChoice.prompt;
        if (whistleChoice != WhistleChoice.NONE) return whistleChoice.prompt;
        if (bankChoice != BankChoice.UNRECORDED) {
            return switch (riverChoice) {
                case FREE -> Beat.SODAM_CHOICE;
                case HIDE -> Beat.REED_CHOICE;
                case TIMEOUT -> Beat.PIER_CHOICE;
                default -> throw new IllegalStateException();
            };
        }
        if (riverChoice != RiverChoice.UNRECORDED) return Beat.RIVER_CHOICE;
        if (guardScoutChoice != GuardScoutChoice.UNRECORDED) return guardScoutPrompt();
        if (guardWatchChoice != GuardWatchChoice.UNRECORDED) return guardWatchPrompt();
        if (entranceChoice != EntranceChoice.UNRECORDED) return entrancePrompt();
        if (finaleChoice != FinaleChoice.UNRECORDED) return finalePrompt();
        if (departChoice != DepartChoice.UNRECORDED) return departPrompt();
        if (transferChoice != TransferChoice.UNRECORDED) return transferPrompt();
        if (turnChoice != TurnChoice.UNRECORDED) return turnPrompt();
        if (leadChoice != LeadChoice.UNRECORDED) return leadPrompt();
        if (crossChoice != CrossChoice.UNRECORDED)
            return outletChoice == OutletChoice.EXIT ? Beat.CROSS_OUT_PICK : Beat.CROSS_IN_PICK;
        if (trustChoice != TrustChoice.UNRECORDED)
            return outletChoice == OutletChoice.EXIT ? Beat.TRUST_OUT_PICK : Beat.TRUST_IN_PICK;
        if (passageChoice != PassageChoice.UNRECORDED)
            return outletChoice == OutletChoice.EXIT ? Beat.PASSAGE_YARD_PICK : Beat.PASSAGE_IN_PICK;
        if (outletChoice != OutletChoice.UNRECORDED) return Beat.OUTLET_PICK;
        if (anvilChoice != AnvilChoice.UNRECORDED) return Beat.ANVIL_PICK;
        if (cargoChoice != CargoChoice.UNRECORDED) return Beat.CARGO_PICK;
        if (holdChoice != HoldChoice.UNRECORDED) return Beat.HOLD_PICK;
        if (roadChoice != RoadChoice.UNRECORDED) return Beat.ROAD_PICK;
        if (exitChoice != ExitChoice.UNRECORDED) return Beat.EXIT_CHOICE;
        if (cellarChoice != CellarChoice.UNRECORDED) return Beat.CELLAR_CHOICE;
        if (signalChoice != SignalChoice.UNRECORDED) return Beat.HUSH_CHOICE;
        if (entryChoice != EntryChoice.UNRECORDED) return entryChoice.prompt;
        if (emberChoice != EmberChoice.UNRECORDED) return emberChoice.prompt;
        if (alleyChoice != AlleyChoice.UNRECORDED) return alleyChoice.prompt;
        if (escortChoice != EscortChoice.UNRECORDED) return Beat.ESCORT_CHOICE;
        if (fireChoice != FireChoice.UNRECORDED) return Beat.FIRE_CHOICE;
        if (alarmChoice != AlarmChoice.UNRECORDED) return Beat.ALARM_CHOICE;
        if (ledgerChoice != LedgerChoice.UNRECORDED) return Beat.LEDGER_CHOICE;
        if (paperChoice != PaperChoice.UNRECORDED) return Beat.PAPER_CHOICE;
        if (junctionChoice != JunctionChoice.UNRECORDED) return Beat.JUNCTION_CHOICE;
        if (boatChoice != BoatChoice.UNRECORDED) return Beat.BOAT_CHOICE;
        if (gateChoice != GateChoice.UNRECORDED) return Beat.WIND_CHOICE;
        if (duty != Duty.UNRECORDED) return Beat.DUTY_CHOICE;
        if (officeChoice != OfficeChoice.UNRECORDED) return Beat.OFFICE_CHOICE;
        if (rescueChoice != RescueChoice.UNRECORDED) return Beat.RESCUE_CHOICE;
        if (storehouseChoice != StorehouseChoice.UNRECORDED) return Beat.STOREHOUSE_CHOICE;
        if (dikeChoice != DikeChoice.UNRECORDED) return Beat.DIKE_CHOICE;
        if (postChoice != PostChoice.UNRECORDED) return Beat.POST_CHOICE;
        return repair != Repair.NONE ? Beat.CHOICE : null;
    }

    boolean rewindChoice() {
        Beat target = previousChoice();
        if (target == null) return false;
        if (target.isGuardScoutChoice()) { guardScoutChoice = GuardScoutChoice.UNRECORDED; beat = target; return true; }
        if (target.isGuardWatchChoice()) { guardWatchChoice = GuardWatchChoice.UNRECORDED; beat = target; return true; }
        if (target.isEntranceChoice()) { entranceChoice = EntranceChoice.UNRECORDED; beat = target; return true; }
        if (target.isFinaleChoice()) { finaleChoice = FinaleChoice.UNRECORDED; beat = target; return true; }
        if (target.isDepartChoice()) { departChoice = DepartChoice.UNRECORDED; beat = target; return true; }
        if (target.isTransferChoice()) { transferChoice = TransferChoice.UNRECORDED; beat = target; return true; }
        if (target.isTurnChoice()) { turnChoice = TurnChoice.UNRECORDED; beat = target; return true; }
        if (target.isLeadChoice()) {
            leadChoice = LeadChoice.UNRECORDED;
            beat = target;
            return true;
        }
        if (target.isCrossChoice()) {
            crossChoice = CrossChoice.UNRECORDED;
            beat = target;
            return true;
        }
        if (target.isTrustChoice()) {
            trustChoice = TrustChoice.UNRECORDED;
            beat = target;
            return true;
        }
        if (target.isPassageChoice()) {
            passageChoice = PassageChoice.UNRECORDED;
            beat = target;
            return true;
        }
        if (target == Beat.OUTLET_PICK) {
            outletChoice = OutletChoice.UNRECORDED;
            beat = target;
            return true;
        }
        if (target == Beat.ANVIL_PICK) {
            anvilChoice = AnvilChoice.UNRECORDED;
            beat = target;
            return true;
        }
        if (target == Beat.CARGO_PICK) {
            cargoChoice = CargoChoice.UNRECORDED;
            beat = target;
            return true;
        }
        if (target == Beat.HOLD_PICK) {
            holdChoice = HoldChoice.UNRECORDED;
            beat = target;
            return true;
        }
        if (target == Beat.ROAD_PICK) {
            roadChoice = RoadChoice.UNRECORDED;
            beat = target;
            return true;
        }
        if (target != Beat.EXIT_CHOICE && target != Beat.CELLAR_CHOICE) {
            struggleOutcome = StruggleOutcome.PENDING;
        }
        if (target.isLandingChoice()) {
            landingChoice = LandingChoice.NONE;
            beat = target;
            return true;
        }
        landingOutcome = LandingOutcome.PENDING;
        if (!target.isWhistleChoice()) whistleOutcome = WhistleOutcome.PENDING;
        switch (target) {
            case LIST_PICK, FERRY_PICK, TRAIL_PICK, WHISTLE_PICK, TIE_PICK,
                        COPY_PICK, FREE_PICK, BOUND_PICK, OTHER_PICK -> whistleChoice = WhistleChoice.NONE;
            case SODAM_CHOICE, REED_CHOICE -> bankChoice = BankChoice.UNRECORDED;
            case PIER_CHOICE -> {
                bankChoice = BankChoice.UNRECORDED;
                bankOutcome = BankOutcome.PENDING;
            }
            case RIVER_CHOICE -> {
                riverChoice = RiverChoice.UNRECORDED;
                bankOutcome = BankOutcome.PENDING;
            }
            case EXIT_CHOICE -> exitChoice = ExitChoice.UNRECORDED;
            case CELLAR_CHOICE -> {
                cellarChoice = CellarChoice.UNRECORDED;
                liftOutcome = LiftOutcome.PENDING;
            }
            case HUSH_CHOICE -> signalChoice = SignalChoice.UNRECORDED;
            case SLICE_CHOICE, HIDE_CHOICE, FIGHT_CHOICE -> entryChoice = EntryChoice.UNRECORDED;
            case FORK_CHOICE, PEEK_CHOICE, BLADE_CHOICE -> {
                emberChoice = EmberChoice.UNRECORDED;
                emberOutcome = EmberOutcome.PENDING;
            }
            case SEARCH_CHOICE, SHADOW_CHOICE, APPROACH_CHOICE -> {
                alleyChoice = AlleyChoice.UNRECORDED;
                emberOutcome = EmberOutcome.PENDING;
            }
            case ESCORT_CHOICE -> escortChoice = EscortChoice.UNRECORDED;
            case FIRE_CHOICE -> {
                fireChoice = FireChoice.UNRECORDED;
                fireOutcome = FireOutcome.PENDING;
            }
            case ALARM_CHOICE -> alarmChoice = AlarmChoice.UNRECORDED;
            case LEDGER_CHOICE -> ledgerChoice = LedgerChoice.UNRECORDED;
            case PAPER_CHOICE -> {
                paperChoice = PaperChoice.UNRECORDED;
                crossedUnseen = false;
            }
            case JUNCTION_CHOICE -> junctionChoice = JunctionChoice.UNRECORDED;
            case BOAT_CHOICE -> boatChoice = BoatChoice.UNRECORDED;
            case WIND_CHOICE -> gateChoice = GateChoice.UNRECORDED;
            case DUTY_CHOICE -> duty = Duty.UNRECORDED;
            case OFFICE_CHOICE -> officeChoice = OfficeChoice.UNRECORDED;
            case RESCUE_CHOICE -> rescueChoice = RescueChoice.UNRECORDED;
            case STOREHOUSE_CHOICE -> storehouseChoice = StorehouseChoice.UNRECORDED;
            case DIKE_CHOICE -> dikeChoice = DikeChoice.UNRECORDED;
            case POST_CHOICE -> postChoice = PostChoice.UNRECORDED;
            case CHOICE -> repair = Repair.NONE;
            default -> throw new IllegalStateException(target.name());
        }
        beat = target;
        return true;
    }

    void restart() {
        beat = Beat.PROLOGUE_RIVER;
        repair = Repair.NONE;
        postChoice = PostChoice.UNRECORDED;
        dikeChoice = DikeChoice.UNRECORDED;
        storehouseChoice = StorehouseChoice.UNRECORDED;
        rescueChoice = RescueChoice.UNRECORDED;
        officeChoice = OfficeChoice.UNRECORDED;
        duty = Duty.UNRECORDED;
        gateChoice = GateChoice.UNRECORDED;
        boatChoice = BoatChoice.UNRECORDED;
        junctionChoice = JunctionChoice.UNRECORDED;
        paperChoice = PaperChoice.UNRECORDED;
        ledgerChoice = LedgerChoice.UNRECORDED;
        alarmChoice = AlarmChoice.UNRECORDED;
        riverChoice = RiverChoice.UNRECORDED;
        landingChoice = LandingChoice.NONE;
        landingOutcome = LandingOutcome.PENDING;
        whistleChoice = WhistleChoice.NONE;
        whistleOutcome = WhistleOutcome.PENDING;
        bankChoice = BankChoice.UNRECORDED;
        bankOutcome = BankOutcome.PENDING;
        fireChoice = FireChoice.UNRECORDED;
        fireOutcome = FireOutcome.PENDING;
        escortChoice = EscortChoice.UNRECORDED;
        alleyChoice = AlleyChoice.UNRECORDED;
        emberChoice = EmberChoice.UNRECORDED;
        emberOutcome = EmberOutcome.PENDING;
        entryChoice = EntryChoice.UNRECORDED;
        signalChoice = SignalChoice.UNRECORDED;
        struggleOutcome = StruggleOutcome.PENDING;
        cellarChoice = CellarChoice.UNRECORDED;
        liftOutcome = LiftOutcome.PENDING;
        exitChoice = ExitChoice.UNRECORDED;
        roadChoice = RoadChoice.UNRECORDED;
        holdChoice = HoldChoice.UNRECORDED;
        cargoChoice = CargoChoice.UNRECORDED;
        anvilChoice = AnvilChoice.UNRECORDED;
        outletChoice = OutletChoice.UNRECORDED;
        passageChoice = PassageChoice.UNRECORDED;
        trustChoice = TrustChoice.UNRECORDED;
        crossChoice = CrossChoice.UNRECORDED;
        leadChoice = LeadChoice.UNRECORDED;
        turnChoice = TurnChoice.UNRECORDED;
        transferChoice = TransferChoice.UNRECORDED;
        departChoice = DepartChoice.UNRECORDED;
        finaleChoice = FinaleChoice.UNRECORDED;
        entranceChoice = EntranceChoice.UNRECORDED;
        guardWatchChoice = GuardWatchChoice.UNRECORDED;
        guardScoutChoice = GuardScoutChoice.UNRECORDED;
        crossedUnseen = false;
    }
}
