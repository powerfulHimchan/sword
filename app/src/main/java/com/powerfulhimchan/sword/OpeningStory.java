package com.powerfulhimchan.sword;

final class OpeningStory {
    enum Repair {
        NONE, GRIP, SCABBARD
    }

    enum Speaker {
        NARRATOR("", null),
        MINU("민우", "minu.webp"),
        HYEONGSEO("형서", "hyeongseo.webp"),
        MANBOK("만복", "manbok.webp"),
        SOL("솔", "sol.webp"),
        DOYUN("도윤", "doyun.webp"),
        CHEOLYONG("철용", "cheolyong.webp"),
        JAEI("재이", "jaei.webp");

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
        LANE("lane.webp", "새벽 골목 끝에 켜진 동문 초소의 등불");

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
                "동문으로 이어지는 골목 끝 대장간에는 아직 불이 켜져 있었다. 견습 대장장이 민우는 문을 닫기 전, 작업대에 흩어진 연장을 정리하고 있었다."),
        ARRIVAL(Cut.ARRIVAL, "빗소리 사이로 대장간 문이 열렸다."),
        REQUEST(Cut.REQUEST, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "민우야, 아까 순찰길에서 나뭇가지를 치우다가 검 끝이 돌에 부딪혀 조금 깨졌어. 날 밝으면 다시 순찰을 나가야 하는데, 그전에 좀 손봐 줄 수 있을까?"),
        SURPRISE(Cut.REQUEST, Speaker.MINU, Expression.SURPRISED,
                "대장님 검을요? 칼집은 고쳐 봤지만, 칼날까지 제가 손봐도 될까요?"),
        PROMISE(Cut.REQUEST, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "네가 지난번에 고쳐 준 칼집, 아직도 잘 쓰고 있어. 이번에도 맡길게. 검은 여기 두고 갈 테니, 해 뜨기 전에 동문 초소로 가져다줘. 거기서 기다릴게."),
        CAPTAIN_LEAVES(Cut.CAPTAIN_LEAVES, "형서는 검을 두고 빗속으로 나섰다."),
        BLADE_REPAIR(Cut.BLADE_REPAIR,
                "형서가 나간 뒤, 민우는 작업대에 숫돌을 올렸다. 빗소리가 잦아들 때까지 칼날의 상한 곳을 천천히 다듬었다."),
        DAWN(Cut.DAWN, "화롯불이 잦아들고 문밖이 푸르스름해졌다. 민우는 수리를 마친 칼날에 묻은 기름을 닦아냈다."),
        INSPECTION(Cut.WORKBENCH, Speaker.MANBOK, Expression.NEUTRAL,
                "날은 잘 살렸네. 손잡이도 쥐어 봐라. 가죽이 닳아서 미끄럽지? 칼집은 입구 장식이 헐거워서 들고 걸으면 달각거리겠구나."),
        LEATHER(Cut.WORKBENCH, Speaker.MINU, Expression.NEUTRAL,
                "마른 가죽끈이 한 줄 남았어요. 이걸로는 한 군데만 손볼 수 있겠네요."),
        CHOICE(Cut.WORKBENCH, Speaker.MINU, Expression.TENSE,
                "손에서 미끄러지는 게 나을까, 걸을 때 소리가 나는 게 나을까?"),
        REPAIRING(Cut.WORKBENCH, ""),
        MINU_LEAVES(Cut.MINU_LEAVES, "민우는 검을 메고 동문 초소로 향했다."),
        LANE(Cut.LANE, Speaker.MINU, Expression.TENSE,
                "초소에 불이 켜져 있네. 아직 해는 안 떴는데… 대장님이 벌써 와 계시려나?");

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

        Beat next() {
            return this == LANE ? LANE : values()[ordinal() + 1];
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

    OpeningStory(Beat beat, Repair repair) {
        this.beat = beat;
        this.repair = repair;
    }

    String dialogue() {
        if (beat != Beat.REPAIRING) {
            return beat.dialogue;
        }
        return switch (repair) {
            case GRIP -> "민우는 검 손잡이에 가죽끈을 감았다. 손잡이가 손에 단단히 잡혔다. 칼집 장식은 여전히 달각거렸다.";
            case SCABBARD -> "민우는 가죽끈으로 칼집 장식을 고정했다. 칼집을 들어 보니 달각거리던 소리가 멎었다.";
            case NONE -> "민우는 검과 칼집을 살폈다.";
        };
    }

    void choose(Repair selection) {
        if (beat == Beat.CHOICE && selection != Repair.NONE) {
            repair = selection;
            beat = Beat.REPAIRING;
        }
    }

    void restart() {
        beat = Beat.PROLOGUE_RIVER;
        repair = Repair.NONE;
    }
}
