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
        ARRIVAL(Cut.ARRIVAL, "빗소리 사이로 대장간 문이 열렸다."),
        REQUEST(Cut.REQUEST, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "민우, 칼날 끝에 이가 조금 나갔어. 날 밝기 전에 손봐 줄 수 있겠니?"),
        SURPRISE(Cut.REQUEST, Speaker.MINU, Expression.SURPRISED,
                "제가 해도 돼요? 대장님 검이잖아요."),
        PROMISE(Cut.REQUEST, Speaker.HYEONGSEO, Expression.NEUTRAL,
                "지난번에 내 칼집 고쳐 준 것도 너였잖아. 이번에도 부탁할게. 해 뜨기 전에 동문 초소로 와. 거기서 기다릴게."),
        CAPTAIN_LEAVES(Cut.CAPTAIN_LEAVES, "형서는 검을 두고 빗속으로 나섰다."),
        BLADE_REPAIR(Cut.BLADE_REPAIR,
                "형서가 나간 뒤, 민우는 작업대에 숫돌을 올렸다. 빗소리가 잦아들 때까지 칼날의 상한 곳을 천천히 다듬었다."),
        DAWN(Cut.DAWN, "화롯불이 잦아들고 문밖이 푸르스름해졌다. 민우는 수리를 마친 칼날에 묻은 기름을 닦아냈다."),
        INSPECTION(Cut.WORKBENCH, Speaker.MANBOK, Expression.NEUTRAL,
                "날은 잘 잡혔네. 밖에 나가기 전에 손잡이랑 칼집도 한번 봐라."),
        LEATHER(Cut.WORKBENCH, Speaker.MINU, Expression.NEUTRAL,
                "가죽끈이 하나 남았네요. 한쪽은 손볼 수 있겠어요."),
        CHOICE(Cut.WORKBENCH, Speaker.MINU, Expression.TENSE, "어디를 손볼까?"),
        REPAIRING(Cut.WORKBENCH, ""),
        MINU_LEAVES(Cut.MINU_LEAVES, "민우는 검을 메고 동문 초소로 향했다."),
        LANE(Cut.LANE, Speaker.MINU, Expression.TENSE,
                "골목 끝에 동문 초소의 등불이 보인다. 형서 대장님은 벌써 와 계실까?");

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
        beat = Beat.ARRIVAL;
        repair = Repair.NONE;
    }
}
