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

    enum Speaker {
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
        FERRYMAN("돌턱에 앉은 남자", "ferryman.webp"),
        KNOWN_FERRYMAN("나루지기", "ferryman.webp"),
        VILLAGER_MOTHER("아이를 안은 주민", "villager-mother.webp");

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
        DIKE_BRIDGE("dike-bridge.webp", "검을 멘 채 둑 위 다리로 향하는 민우"),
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
        CRATE_TILT("crate-tilt.webp", "창고 안에서 발밑의 나무 상자가 기울어 균형을 잃은 재이"),
        SCRATCH("scratch.webp", "밧줄이 걸린 벽 옆에서 손바닥을 살피는 재이"),
        ROPE_WINDOW("rope-window.webp", "창문으로 밧줄을 내려 주는 재이와 아래에서 받아 드는 민우"),
        WINDOW_EXIT("window-exit.webp", "밧줄을 내려놓고 창턱에 앉은 재이의 발을 받쳐 주는 민우"),
        SORE_HAND("sore-hand.webp", "창고 밖에서 재이의 다친 손을 살피는 민우"),
        DOOR_LIFT("door-lift.webp", "민우가 창고 오른쪽 문을 들어 올리고 재이가 미는 모습"),
        DOOR_OPEN("door-open.webp", "열린 창고 문 안으로 등불을 들고 들어가는 재이와 민우"),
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
        ROPE_DRIFT("rope-drift.webp", "돌턱에 앉은 나루지기가 뻗은 손에서 멀어지는 밧줄"),
        ROPE_FLOOD("rope-flood.webp", "발까지 물에 잠긴 나루지기가 물살에 밀리는 밧줄을 향해 팔을 뻗는 모습"),
        ROPE_LIFT("rope-lift.webp", "물 위로 올라온 밧줄 끝과 돌벽에 등을 기댄 나루지기"),
        ROPE_LIFT_HIGH("rope-lift-high.webp", "물 위로 올라온 밧줄 끝과 발이 물에 잠긴 나루지기"),
        TREE_NEAR("tree-near.webp", "돌턱을 향해 떠내려오는 커다란 나무와 나루지기"),
        TREE_NEAR_HIGH("tree-near-high.webp", "물이 차오른 돌턱을 향해 떠내려오는 커다란 나무와 나루지기"),
        TREE_HIT("tree-hit.webp", "나루지기가 밧줄을 잡는 순간 돌턱에 부딪힌 나무"),
        TREE_HIT_HIGH("tree-hit-high.webp", "물에 잠긴 돌턱에 나무가 부딪혀 고통스러워하는 나루지기"),
        ROPE_PULL("rope-pull.webp", "밧줄을 거둬 든 민우와 물가를 살피는 형서와 재이"),
        LAMP_SWITCH("lamp-switch.webp", "손을 다친 재이에게서 등불을 건네받는 형서"),
        LAMP_RAISED("lamp-raised.webp", "재이가 등불을 높이 들고 민우가 밧줄을 준비하는 모습"),
        CAPTAIN_LAMP("captain-lamp.webp", "손을 다친 재이 대신 형서가 등불로 돌턱을 비춘다"),
        MINU_THROW("minu-throw-normal.webp", "민우가 던진 밧줄이 나루지기의 무릎 위에 떨어진다"),
        MINU_THROW_HIGH("minu-throw-high.webp", "민우가 던진 밧줄이 물에 잠긴 돌턱 위 나루지기의 무릎에 떨어진다"),
        HURT_THROW("hurt-throw-normal.webp", "형서가 등불을 비추고 민우가 나루지기에게 밧줄을 던진다"),
        CATCH_THROW("catch-throw.webp", "무릎 위에 떨어진 밧줄을 붙잡은 나루지기"),
        CATCH_THROW_HIGH("catch-throw-high.webp", "물에 잠긴 돌턱에서 무릎 위에 떨어진 밧줄을 붙잡은 나루지기"),
        CATCH_CURRENT("catch-current.webp", "돌턱 곁으로 흘러온 밧줄을 잡는 나루지기"),
        CATCH_CURRENT_HIGH("catch-current-high.webp", "물이 차오른 돌턱 곁으로 흘러온 밧줄을 잡는 나루지기"),
        CAPTAIN_THROW("captain-throw.webp", "다급하게 난간 너머로 밧줄을 던지는 형서"),
        HAUL("haul.webp", "형서와 민우가 밧줄을 당기고 난간 너머로 보이는 나루지기의 손"),
        OVER_RAIL("over-rail.webp", "형서와 민우가 나루지기를 부축해 다리 위로 올리는 모습"),
        SAFE_DECK("safe-deck.webp", "난간에 등을 대고 앉아 숨을 고르는 나루지기와 세 사람"),
        WRAP_BLANKET("wrap-blanket.webp", "나루지기의 어깨에 붉은 담요를 덮어 주는 재이"),
        WRAP_CLOAK("wrap-cloak.webp", "나루지기에게 자신의 감색 망토를 벗어 주는 형서"),
        POINT_BLANKET("point-blanket.webp", "붉은 담요를 두르고 수문 건물을 가리키는 나루지기와 세 사람"),
        POINT_CLOAK("point-cloak.webp", "형서의 감색 망토를 두르고 수문 건물을 가리키는 나루지기와 세 사람"),
        UPSTREAM("upstream.webp", "밧줄을 들고 상류 쪽으로 이동하는 두 사람과 등불을 든 재이"),
        UPSTREAM_DROP("upstream-drop.webp", "상류 쪽 난간에서 밧줄을 내리는 민우와 형서"),
        GATE_LIT("gate-lit.webp", "수문 건물의 창문에 비친 희미한 불빛과 사람 그림자"),
        GATE_DARK("gate-dark.webp", "불이 꺼진 수문 건물의 창과 굳게 닫힌 문, 처마 밑 등불");

        final String asset;
        final String description;

        Cut(String asset, String description) {
            this.asset = asset;
            this.description = description;
        }
    }

    enum Beat {
        PROLOGUE_RIVER(Cut.VILLAGE,
                "강을 끼고 자리 잡은 마을에는 물길을 조절하는 수문이 있었다. 그날 밤은 저녁부터 비가 그치지 않아, 동문 경비대가 밤새 강물 높이를 살피고 있었다."),
        PROLOGUE_FORGE(Cut.VILLAGE,
                "동문으로 이어지는 골목 끝에는 대장장이 만복의 대장간이 있었다. 만복은 먼저 집으로 돌아갔고, 그에게 일을 배우는 민우가 남아 작업대에 흩어진 연장을 정리하고 있었다."),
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
        DAWN(Cut.DAWN, "문밖이 푸르스름해질 무렵, 만복이 대장간으로 돌아왔다. 민우는 닦고 있던 검을 스승에게 내밀었다."),
        DAWN_RECOGNIZE_SWORD(Cut.WORKBENCH, Speaker.MANBOK, Expression.NEUTRAL,
                "이건 형서 대장님 검이잖아. 밤새 네가 손본 거냐?"),
        DAWN_EXPLAIN_REPAIR(Cut.WORKBENCH, Speaker.MINU, Expression.NEUTRAL,
                "네. 새벽 순찰 전에 필요하다고 하셔서요. 날은 괜찮은지 한번 봐 주세요."),
        INSPECTION(Cut.WORKBENCH, Speaker.MANBOK, Expression.NEUTRAL,
                "날은 잘 살렸네. 손잡이도 쥐어 봐라. 가죽이 닳아서 미끄럽지? 칼집은 입구 장식이 헐거워서 들고 걸으면 달각거리겠구나."),
        LEATHER(Cut.WORKBENCH, Speaker.MINU, Expression.NEUTRAL,
                "마른 가죽끈이 한 줄 남았어요. 이걸로는 한 군데만 손볼 수 있겠네요."),
        CHOICE(Cut.WORKBENCH, Speaker.MINU, Expression.TENSE,
                "손에서 미끄러지는 게 나을까, 걸을 때 소리가 나는 게 나을까?"),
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
                "민우야, 거기 있어! 이쪽 계단은 벌써 잠겼어."),
        DIKE_SUGGEST_BRIDGE(Cut.DIKE_FORK, Speaker.JAEI, Expression.TENSE,
                "대장님, 둑 위에 있는 다리는 아직 건널 수 있어요. 저희가 그쪽으로 갈까요?"),
        DIKE_LOW_HOUSES(Cut.DIKE_FORK, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "다리라면 나도 올라갈 수 있어. 그런데 재이야, 아까 보니 물이 아랫골목 첫집 문턱까지 와 있더라. 아직 집에 불이 꺼져 있었어."),
        DIKE_WAKE_NEIGHBORS(Cut.DIKE_FORK, Speaker.JAEI, Expression.TENSE,
                "거긴 이 시간에 다들 자고 있을 텐데요. 제가 가서 깨울게요."),
        DIKE_PART_WAYS(Cut.DIKE_SPLIT,
                "재이가 등불을 들고 마을 쪽으로 돌아섰다. 건너편에서는 형서가 수문 옆 돌턱을 벗어나 다리로 올라가고 있었다."),
        DIKE_CHOICE(Cut.DIKE_SPLIT, Speaker.MINU, Expression.TENSE,
                "검을 전해 드리려면 다리로 가야 해. 재이는 혼자 아랫골목으로 가려는 것 같은데…"),
        DIKE_TO_BRIDGE(Cut.DIKE_BRIDGE, "민우는 검을 멘 채 둑길을 따라 다리로 향했다."),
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
                "저기요 제 목소리 들리시나요? 어디 문제 있으신가요?"),
        BRIDGE_FERRYMAN_REPLY(Cut.BRIDGE_FERRYMAN, Speaker.FERRYMAN, Expression.TENSE,
                "아이구. 전 나루지기입니다. 돌에 걸려 넘어졌는데 걸을 수가 없네요."),
        BRIDGE_KEEP_LANTERN_ON(Cut.BRIDGE_LANTERN_SEARCH, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "알겠어요. 그쪽으로 갈 길을 찾아볼게요. 민우야, 저분이 우리 위치를 알 수 있게 등불을 계속 비춰 줘."),
        BRIDGE_WATER_RISE(Cut.BRIDGE_FERRYMAN,
                "민우가 불빛을 낮추자 남자가 고개를 들었다. 남자가 딛고 있던 돌 바로 아래로 강물이 넘실거렸다."),
        BRIDGE_FLOODED_STEPS(Cut.BRIDGE_LANTERN_SEARCH,
                "형서가 고개를 돌려 수문 쪽을 살폈다. 수문으로 내려가는 돌계단은 맨 윗칸까지 물에 잠겨 있었다."),
        BRIDGE_NEEDS_ROPE(Cut.BRIDGE_LANTERN_SEARCH, Speaker.HYEONGSEO, Expression.TENSE,
                "계단으로는 안되겠어. 밧줄같은 끌어올릴게 필요해."),
        BRIDGE_ASK_WHERE(Cut.BRIDGE_LANTERN_SEARCH, Speaker.MINU, Expression.TENSE,
                "어디서 구할 수 있을까요?"),
        BRIDGE_SEND_FOR_ROPE(Cut.BRIDGE_LANTERN_SEARCH, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "마을 윗길 끝에 나루 창고가 있어. 재이라면 어디에 둔 건지 알 거야. 내가 여기서 저분을 지켜볼 테니, 재이를 찾아서 가져와줘."),
        BRIDGE_MINU_AGREES(Cut.BRIDGE_LANTERN_SEARCH, Speaker.MINU, Expression.NEUTRAL,
                "네. 빨리 다녀올게요."),
        BRIDGE_LANTERN_HANDOFF(Cut.BRIDGE_RETURN,
                "민우는 형서에게 등불을 건네고 둑길로 돌아섰다. 형서는 나루지기가 불빛을 볼 수 있도록 등불을 난간 밖으로 내밀었다."),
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
                "민우가 두 손으로 재이의 발을 받쳐 올렸다. 재이는 창턱을 짚고 어두운 창고 안으로 조심스레 발을 뻗었다."),
        WINDOW_TILT(Cut.CRATE_TILT,
                "재이는 창문 아래에 놓인 나무 상자에 발을 디뎠다. 상자에서 내려오려던 순간, 낡은 나무판이 기울어졌다."),
        WINDOW_GASP(Cut.CRATE_TILT, Speaker.JAEI, Expression.SURPRISED, "앗!"),
        WINDOW_CHECK(Cut.CRATE_TILT, Speaker.MINU, Expression.SURPRISED,
                "괜찮아요? 무슨 소리예요?"),
        WINDOW_ANSWER(Cut.CRATE_TILT, Speaker.JAEI, Expression.TENSE,
                "괜찮아요. 상자가 좀 흔들렸어요."),
        WINDOW_SCRATCH(Cut.SCRATCH,
                "재이는 넘어지지 않으려고 짚었던 손을 펴 봤다. 손바닥에 가느다란 상처가 나 있었다."),
        WINDOW_FIND(Cut.SCRATCH,
                "재이는 손을 옷자락에 문지르고 벽에 걸린 밧줄을 꺼냈다."),
        WINDOW_OFFER(Cut.SCRATCH, Speaker.JAEI, Expression.NEUTRAL,
                "찾았어요! 창밖으로 내려드릴게요."),
        WINDOW_CATCH(Cut.ROPE_WINDOW, Speaker.MINU, Expression.NEUTRAL, "네. 제가 받을게요."),
        WINDOW_SET_DOWN(Cut.ROPE_WINDOW,
                "민우는 건네받은 밧줄을 바닥에 내려놓고 다시 창문 아래에 섰다."),
        WINDOW_EXIT(Cut.WINDOW_EXIT,
                "재이가 창턱에 걸터앉아 발을 내밀자 민우가 아래에서 받쳐 주었다."),
        WINDOW_INJURY(Cut.SORE_HAND, Speaker.MINU, Expression.SURPRISED,
                "잠깐만요. 손에서 피가 나는데요?"),
        WINDOW_REASSURE(Cut.SORE_HAND, Speaker.JAEI, Expression.NEUTRAL,
                "아까 나무에 조금 긁혔어요. 이 정도는 괜찮아요."),
        WINDOW_CARRY(Cut.SORE_HAND, Speaker.MINU, Expression.TENSE,
                "밧줄은 제가 들게요. 등불만 부탁해요."),
        WINDOW_HURRY(Cut.SORE_HAND, Speaker.JAEI, Expression.NEUTRAL, "네. 서둘러요."),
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
        DOOR_READY(Cut.DOOR_LIFT, Speaker.JAEI, Expression.NEUTRAL, "네. 준비됐어요."),
        DOOR_OPENS(Cut.DOOR_OPEN,
                "몇 번을 더 시도한 끝에 문이 거친 소리를 내며 열렸다."),
        DOOR_LIGHT(Cut.DOOR_OPEN, "재이가 등불을 들고 들어서자 어두웠던 창고 안이 환해졌다."),
        DOOR_FIND(Cut.ROPE_HOOK, Speaker.JAEI, Expression.HAPPY,
                "저기 있어요! 저 벽에 걸린 거예요."),
        DOOR_LENGTH(Cut.ROPE_HOOK, Speaker.MINU, Expression.NEUTRAL,
                "이 정도 길이면 충분하겠죠?"),
        DOOR_STRENGTH(Cut.ROPE_HOOK, Speaker.JAEI, Expression.NEUTRAL,
                "네. 나룻배를 묶을 때 쓰는 거라 튼튼해요."),
        DOOR_EXTRA(Cut.BLANKET, Speaker.JAEI, Expression.NEUTRAL,
                "잠깐만요. 이것도 가져가요."),
        DOOR_BLANKET(Cut.BLANKET, Speaker.MINU, Expression.NEUTRAL, "담요요?"),
        DOOR_COLD(Cut.BLANKET, Speaker.JAEI, Expression.TENSE,
                "아까부터 계속 비를 맞고 계셨잖아요. 많이 추우실 거예요."),
        DOOR_CARRY(Cut.BLANKET, Speaker.MINU, Expression.NEUTRAL,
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
                "주민은 아이를 한 팔로 고쳐 안고 민우의 손을 잡았다. 두 사람은 돌계단을 올라 물이 닿지 않는 윗길에 섰다."),
        VILLAGE_ASK_ABOUT_FERRYMAN(Cut.VILLAGE_MOTHER, Speaker.VILLAGER_MOTHER, Expression.TENSE,
                "고마워요. 혹시 수문 쪽에서 나루지기 못 보셨어요?"),
        VILLAGE_REPEAT_FERRYMAN(Cut.VILLAGE_MOTHER, Speaker.MINU, Expression.NEUTRAL,
                "나루지기요?"),
        VILLAGE_FERRYMAN_FAMILY(Cut.VILLAGE_MOTHER, Speaker.VILLAGER_MOTHER, Expression.TENSE,
                "아이 아버지예요. 물이 불기 시작할 때 나루를 살피러 나갔는데, 아직 안 돌아왔어요."),
        VILLAGE_JAEI_RETURNS(Cut.VILLAGE_FAMILY_JAEI,
                "옆집 앞에 있던 재이의 등불이 윗길 쪽으로 돌아왔다. 민우는 주민과 아이를 처마 밑으로 안내하고 재이에게 손을 흔들었다."),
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
                "저 계단으로는 못 내려가겠어. 밧줄이 필요해. 민우야, 저분이 계속 우리를 볼 수 있게 등불 좀 비춰 줘."),
        VILLAGE_LOOK_DOWN(Cut.BRIDGE_SHOUT,
                "형서는 난간 너머로 몸을 기울여 나루지기를 불렀다."),
        VILLAGE_WHERE_ROPE(Cut.BRIDGE_SHOUT, Speaker.HYEONGSEO, Expression.TENSE,
                "나루지기님! 이 근처에 밧줄을 구할 만한 곳이 있을까요?"),
        VILLAGE_STOREHOUSE(Cut.BRIDGE_FERRYMAN, Speaker.KNOWN_FERRYMAN, Expression.TENSE,
                "마을 윗길 끝에 제 창고가 있어요. 거기에 나룻배를 묶는 밧줄이 있을 겁니다."),
        VILLAGE_OFFER_TRIP(Cut.BRIDGE_BOTH_LIGHTS, Speaker.MINU, Expression.NEUTRAL,
                "윗길이라면 재이가 있는 곳이네요. 제가 다녀올게요."),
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
                "창고에 도착한 민우는 주민이 알려 준 대로 오른쪽 문을 살짝 들어 올렸다."),
        VILLAGE_OPEN(Cut.DOOR_OPEN,
                "재이가 문을 밀자 문짝이 바닥을 스치며 안쪽으로 열렸다."),
        VILLAGE_SUCCESS(Cut.DOOR_OPEN, Speaker.JAEI, Expression.HAPPY, "열렸어요!"),
        VILLAGE_FIND_ROPE(Cut.ROPE_HOOK, Speaker.MINU, Expression.NEUTRAL,
                "미리 알려 주셔서 다행이네요. 밧줄은 어디 있어요?"),
        VILLAGE_POINT_ROPE(Cut.ROPE_HOOK, Speaker.JAEI, Expression.NEUTRAL,
                "이쪽이에요. 창문 바로 옆에 걸려 있어요."),
        VILLAGE_PACK(Cut.BLANKET,
                "민우가 밧줄을 꺼내는 동안 재이는 선반 위에 놓인 담요를 챙겼다."),
        VILLAGE_OFFER_BLANKET(Cut.BLANKET, Speaker.JAEI, Expression.NEUTRAL,
                "이것도 가져가요. 비를 오래 맞으셔서 추우실 거예요."),
        VILLAGE_TAKE_BLANKET(Cut.CARRY_BLANKET, Speaker.MINU, Expression.NEUTRAL,
                "좋아요. 이제 돌아가죠."),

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
        RESCUE_WARNING(Cut.LOWER_ROPE, Speaker.HYEONGSEO, Expression.TENSE,
                "발 다치셨으니까 무리해서 움직이지 마세요!"),
        RESCUE_CURRENT(Cut.ROPE_DRIFT, Speaker.JAEI, Expression.TENSE,
                "이대로는 계속 물살에 밀릴 것 같아요."),
        RESCUE_QUESTION(Cut.LOWER_ROPE, Speaker.MINU, Expression.TENSE,
                "밧줄을 저분 손에 닿게 할 방법이 없을까요?"),

        PULL_SUGGEST(Cut.LOWER_ROPE, Speaker.HYEONGSEO, Expression.TENSE,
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
                "재이가 등불을 앞으로 내밀다 갑자기 얼굴을 찡그렸다. 손바닥에 났던 상처가 다시 벌어졌다."),
        HURT_PAIN(Cut.LAMP_SWITCH, Speaker.JAEI, Expression.SAD,
                "아…."),
        HURT_NOTICE(Cut.LAMP_SWITCH, Speaker.HYEONGSEO, Expression.SURPRISED,
                "재이야, 손 다쳤어?"),
        HURT_ANSWER(Cut.LAMP_SWITCH, Speaker.JAEI, Expression.TENSE,
                "조금 긁혔어요. 괜찮아요."),
        HURT_HANDOFF(Cut.LAMP_SWITCH, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "이리 줘. 등불은 내가 들게."),
        LIGHT_RAISE(Cut.LAMP_RAISED,
                "재이가 두 손으로 등불을 높이 들어 올렸다. 어둠에 가려져 있던 돌턱과 나루지기의 모습이 선명하게 드러났다."),
        LIGHT_CHECK(Cut.LAMP_RAISED, Speaker.JAEI, Expression.NEUTRAL,
                "여기서 잘 보여요?"),
        LIGHT_CONFIRM(Cut.LAMP_RAISED, Speaker.MINU, Expression.NEUTRAL,
                "네. 그대로 있어 주세요."),
        THROW_CALL(Cut.LAMP_RAISED, Speaker.MINU, Expression.TENSE,
                "나루지기님! 밧줄 던질게요!"),
        THROW_REPLY(Cut.ROPE_LIFT, Speaker.KNOWN_FERRYMAN, Expression.TENSE,
                "예! 던지세요!"),
        THROW_ARC(Cut.MINU_THROW,
                "민우가 던진 밧줄이 나루지기의 무릎 위로 떨어졌다."),
        THROW_GRAB(Cut.CATCH_THROW,
                "나루지기는 물살에 휩쓸리기 전에 서둘러 밧줄을 붙잡았다."),
        THROW_CAUGHT(Cut.CATCH_THROW, Speaker.KNOWN_FERRYMAN, Expression.HAPPY,
                "잡았어요!"),
        THROW_REPORT(Cut.CATCH_THROW, Speaker.MINU, Expression.HAPPY,
                "대장님! 잡으셨어요!"),
        THROW_HELP(Cut.HAUL, Speaker.HYEONGSEO, Expression.TENSE,
                "좋아. 민우야, 이쪽으로 와서 같이 당겨 줘!"),

        UPSTREAM_PLAN(Cut.ROPE_PULL, Speaker.MINU, Expression.TENSE,
                "재이 씨 말대로 위쪽에서 내려 볼게요!"),
        UPSTREAM_WATCH(Cut.ROPE_PULL, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "그래. 재이야, 거기서 밧줄이 어디로 가는지 봐 줘."),
        UPSTREAM_REPLY(Cut.UPSTREAM, Speaker.JAEI, Expression.TENSE,
                "네! 제가 알려드릴게요."),
        UPSTREAM_MOVE(Cut.UPSTREAM,
                "민우와 형서는 밧줄을 들고 다리 위쪽으로 이동했다. 민우가 아래를 내려다보자 수문 건너편에 있는 건물의 지붕이 보였다."),
        UPSTREAM_SHADOW(Cut.GATE_LIT,
                "그때 수문 건너편 건물에서 희미한 불빛이 비쳤다. 창문 앞을 검은 그림자가 지나가더니 불빛이 이내 사라졌다."),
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
        UPSTREAM_SIGNAL(Cut.UPSTREAM_DROP, Speaker.JAEI, Expression.HAPPY,
                "네! 나루지기님, 옆에 밧줄이요!"),
        UPSTREAM_REACH(Cut.CATCH_CURRENT, Speaker.KNOWN_FERRYMAN, Expression.SURPRISED,
                "어이쿠!"),
        UPSTREAM_GRAB(Cut.CATCH_CURRENT,
                "나루지기가 돌턱 옆을 스쳐 지나가던 밧줄을 가까스로 붙잡았다."),
        UPSTREAM_CAUGHT(Cut.CATCH_CURRENT, Speaker.KNOWN_FERRYMAN, Expression.HAPPY,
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
                "민우와 형서는 힘을 합쳐 밧줄을 당겼다. 잠시 후 난간 아래로 나루지기의 손이 보였다."),
        HAUL_HAND(Cut.HAUL, Speaker.JAEI, Expression.TENSE,
                "여기요! 손이 보여요!"),
        HAUL_HELP(Cut.OVER_RAIL, Speaker.HYEONGSEO, Expression.TENSE,
                "민우야, 이쪽 좀 잡아 줘!"),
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
        BLANKET_EXPLAIN(Cut.WRAP_BLANKET, Speaker.JAEI, Expression.HAPPY,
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
                "나루지기는 수문 건너편에 있는 작은 건물을 가리켰다."),
        GATE_FALL(Cut.POINT_BLANKET, Speaker.KNOWN_FERRYMAN, Expression.TENSE,
                "누가 다시 닫은 건지 알아보려고 저쪽으로 가다가 넘어졌어요."),
        GATE_SUSPECT(Cut.POINT_BLANKET, Speaker.HYEONGSEO, Expression.SURPRISED,
                "잠깐만요. 누군가 일부러 수문을 닫았다는 말씀이세요?"),
        GATE_HESITATE(Cut.POINT_BLANKET, Speaker.KNOWN_FERRYMAN, Expression.TENSE,
                "그건 저도 모르겠습니다. 그런데…."),
        GATE_END(Cut.GATE_DARK, Speaker.KNOWN_FERRYMAN, Expression.TENSE,
                "분명히 저 안에 누군가 있었습니다.");

        final Cut cut;
        final Speaker speaker;
        final Expression expression;
        final String dialogue;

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

        Beat next(OpeningStory story) {
            return switch (this) {
                case WAIT_GUIDE, STAIRS_RETURN -> DIKE_APPROACH;
                case WINDOW_LEAVE, DOOR_PACK, VILLAGE_TAKE_BLANKET -> RESCUE_RETURN;
                // The village route already brought the family news to the ferryman.
                case RESCUE_RISE -> story.dikeChoice == DikeChoice.VILLAGE ? RESCUE_LOWER : RESCUE_TURN;
                case THROW_LIGHT -> story.jaeiHurt() ? HURT_WINCE : LIGHT_RAISE;
                case HURT_HANDOFF -> THROW_CALL;
                case THROW_HELP, UPSTREAM_CAUGHT, LATE_ANSWER -> HAUL_TOGETHER;
                case HAUL_RELIEF -> story.hasBlanket() ? BLANKET_OFFER : CLOAK_COLD;
                case BLANKET_THANKS -> GATE_ASK;
                default -> isEnding() || hasChoices() ? this : values()[ordinal() + 1];
            };
        }

        boolean hasChoices() {
            return this == CHOICE || this == POST_CHOICE || this == DIKE_CHOICE
                    || this == STOREHOUSE_CHOICE || this == RESCUE_CHOICE;
        }

        boolean isEnding() {
            return this == GATE_END;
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

    Beat beat;
    Repair repair;
    PostChoice postChoice;
    DikeChoice dikeChoice;
    StorehouseChoice storehouseChoice;
    RescueChoice rescueChoice = RescueChoice.UNRECORDED;

    OpeningStory(Beat beat, Repair repair, PostChoice postChoice, DikeChoice dikeChoice,
                 StorehouseChoice storehouseChoice) {
        this.beat = beat;
        this.repair = repair;
        this.postChoice = postChoice;
        this.dikeChoice = dikeChoice;
        this.storehouseChoice = storehouseChoice;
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

    Cut currentCut() {
        return switch (beat.cut) {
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
            case LAMP_RAISED -> jaeiHurt() ? Cut.CAPTAIN_LAMP : beat.cut;
            case MINU_THROW -> {
                if (jaeiHurt()) yield Cut.HURT_THROW;
                yield ledgeFlooded() ? Cut.MINU_THROW_HIGH : beat.cut;
            }
            case WRAP_BLANKET -> lentCloak() ? Cut.WRAP_CLOAK : beat.cut;
            case POINT_BLANKET -> lentCloak() ? Cut.POINT_CLOAK : beat.cut;
            default -> beat.cut;
        };
    }

    String dialogue() {
        return switch (beat) {
            case HAUL_TOGETHER -> rescueChoice == RescueChoice.UPSTREAM
                    ? "두 사람은 밧줄을 잡고 재이가 있는 쪽으로 돌아와 함께 줄을 당겼다. 잠시 후 난간 아래로 나루지기의 손이 보였다."
                    : beat.dialogue;
            case UPSTREAM_REACT -> postChoice == PostChoice.STAIRS
                    ? "저 불빛… 아까 계단에서 봤던 거랑 같은 곳인가?" : beat.dialogue;
            case RESCUE_LOWER -> (dikeChoice == DikeChoice.VILLAGE ? "민우가 담요를 내려놓았다. " : "")
                    + beat.dialogue;
            case REPAIRING -> switch (repair) {
                case GRIP -> "민우는 검 손잡이에 가죽끈을 감았다. 손잡이가 손에 단단히 잡혔다. 칼집 장식은 여전히 달각거렸다.";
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

    void restart() {
        beat = Beat.PROLOGUE_RIVER;
        repair = Repair.NONE;
        postChoice = PostChoice.UNRECORDED;
        dikeChoice = DikeChoice.UNRECORDED;
        storehouseChoice = StorehouseChoice.UNRECORDED;
        rescueChoice = RescueChoice.UNRECORDED;
    }
}
