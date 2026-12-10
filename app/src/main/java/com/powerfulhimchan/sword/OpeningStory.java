package com.powerfulhimchan.sword;

final class OpeningStory {
    enum Repair {
        NONE, GRIP, SCABBARD
    }

    enum Beat {
        ARRIVAL(2100),
        REQUEST("형서", "민우, 칼날 끝이 조금 이가 나갔어. 날 밝기 전에 손봐 줄 수 있겠니?"),
        SURPRISE("민우", "제가 해도 돼요? 대장님 검이잖아요."),
        PROMISE("형서", "지난번에 내 칼집 고쳐 준 것도 너였잖아. 이번에도 부탁할게. 해 뜨기 전에 동문 초소로 와. 거기서 기다릴게."),
        CAPTAIN_LEAVES(1450),
        DAWN(1650),
        TEST_SWORD(1050),
        INSPECTION("만복", "날은 잘 잡혔네. 밖에 나가기 전에 손잡이랑 칼집도 한번 봐라."),
        TEST_FIT(1600),
        LEATHER("민우", "가죽끈이 하나 남았네요. 한쪽은 손볼 수 있겠어요."),
        ZOOM(450),
        CHOICE(0),
        REPAIRING(2450),
        RETURN_TO_WIDE(460),
        MINU_LEAVES(2050),
        LANE("민우", "골목 끝에 동문 초소의 등불이 보인다. 형서 대장님은 벌써 와 계실까?");

        final String speaker;
        final String dialogue;
        final long durationMs;

        Beat(String speaker, String dialogue) {
            this.speaker = speaker;
            this.dialogue = dialogue;
            this.durationMs = 0;
        }

        Beat(long durationMs) {
            this.speaker = "";
            this.dialogue = "";
            this.durationMs = durationMs;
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

    void choose(Repair selection) {
        if (beat != Beat.CHOICE || selection == Repair.NONE) {
            return;
        }
        repair = selection;
        beat = Beat.REPAIRING;
    }

    void restart() {
        beat = Beat.ARRIVAL;
        repair = Repair.NONE;
    }
}
