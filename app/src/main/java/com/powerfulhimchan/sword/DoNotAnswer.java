package com.powerfulhimchan.sword;

import java.util.ArrayList;
import java.util.List;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;
import static com.powerfulhimchan.sword.OpeningStory.Speaker.*;
import static com.powerfulhimchan.sword.OpeningStory.Expression.*;
import static com.powerfulhimchan.sword.SecondMinu.*;
import static com.powerfulhimchan.sword.BorrowedName.Outcome;
import static com.powerfulhimchan.sword.BorrowedName.Outcome.*;

/** River scene 21. Keep the route, decision and evidence in the actual preceding scenes. */
final class DoNotAnswer {
    enum Task { NONE, FLOOR, DOCUMENT, RECALL, GUARDS }
    enum Finding { NONE, READ, RIGHT, WRONG, LATE }
    enum End {
        NONE, STALL, WARN, RECOGNIZED, SHADOW, SIGNAL, CORNERED, BROTHER, TRUTH, CHECK,
        TRACK, MISSED, BRIDGE, RIVER, BRUSH, HELP, HIDE, BLOCKED,
        SWORD, DENY, SUSPECT, ESCAPE, PROTECT, SEIZED, WAIT, CALL, SILENT, DISCOVERED
    }
    private final List<Card> pages = new ArrayList<>();
    private final Card[] endings = new Card[3];
    private final End[] results = new End[3];
    private final String[] labels = new String[2];
    private int pos, challenge = -1, prompt = -1;
    private String art;
    private Task task = Task.NONE;
    private Finding finding = Finding.NONE;
    private End end = End.NONE;
    private final Beat origin;
    private final Decision prior;
    private final Outcome entry;
    private final boolean together, tied;


    DoNotAnswer(OpeningStory story, SecondMinu previous) {
        origin = story.beat;
        prior = previous.decision();
        entry = previous.scene20().outcome();
        together = origin == LOOP_LAND || origin == LOOP_WAIT || origin == SHED_RESCUE;
        tied = origin == LOOP_SPLIT || origin == LOOP_LOST || origin == SKIFF_LATE;
        switch (previous.route) {
            case FORGE -> forge(previous.scene20().comparison() == BorrowedName.Comparison.FOUND);
            case HUT -> hut();
            case KEY -> shop();
            case DOCK -> dock(previous.result() == Result.CAUGHT && prior == Decision.TIMEOUT);
        }
    }

    static final String[] SHORTCUTS = {
        "21-A  만복의 신호", "21-A  수레를 따라간 두 사람", "21-A  두 민우의 발각",
        "21-B  바위 뒤의 아이", "21-B  젖은 명단", "21-C  동문 인계 기록",
        "21-C  부러진 열쇠", "21-D  하역장의 경비대원", "21-D  샛길의 목소리"
    };
    static SecondMinu preview(OpeningStory story, int n) {
        if (n < 0 || n >= SHORTCUTS.length) throw new IllegalArgumentException();
        SecondMinu s = BorrowedName.preview(story, n < 3 ? 0 : n < 5 ? 2 : n < 7 ? 3 : 4);
        while (!s.choosing()) {
            if (s.comparing()) {
                s.scene20().align(0);
                s.scene20().align(2);
                s.scene20().inspect(3);
            } else s.next();
        }
        s.choose(switch (n) { case 1, 3, 6, 8 -> 1; case 2 -> 2; default -> 0; });
        s.start21(story);
        return s;
    }

    Card card() { return pages.get(pos); }
    Task task() { return pos == challenge ? task : Task.NONE; }
    Finding finding() { return finding; }
    End end() { return end; }
    boolean choosing() { return pos == prompt; }
    boolean finished() { return end != End.NONE; }
    String label(int i) { return labels[i]; }
    int duration() {
        if (choosing()) return 5000;
        return switch (task()) {
            case FLOOR, GUARDS -> 8000;
            case RECALL, DOCUMENT -> 5000;
            default -> 0;
        };
    }
    void next() { if (duration() == 0 && !finished()) pos++; }
    void choose(int i) {
        if (!choosing() || i < 0 || i > 2) return;
        end = results[i];
        pages.add(endings[i]);
        pos++;
    }
    void rewind() {
        if (!finished()) return;
        pages.remove(pos);
        end = End.NONE;
        pos = prompt;
    }
    // Coordinates are normalized against the entire uncropped square, excluding letterboxing.
    static int hit(Task task, float x, float y) {
        if (!(x >= 0 && x < 1 && y >= 0 && y < 1)) return -1;
        if (task == Task.FLOOR) {
            // Threshold at y=305/480. The lower edge of the crate slopes toward the right.
            if (x >= .84f && y >= .48f && y < .67f + .45f * (x - .84f)) return 2;
            if (y >= .63f) return 1;
            if (x >= .20f && x <= .75f) return 0;
        }
        if (task == Task.GUARDS && y >= .03f) {
            // The raised elbow overlaps the left guard at belt height.
            if (y >= .38f && y <= .54f && x >= .30f && x < .35f) return 1;
            if (x < .35f) return 0;
            if (x <= .70f) return 1;
            return 2;
        }
        return -1;
    }

    // A negative answer denotes a deadline. The study page advances only on its own timer.
    void answer(int i) {
        Task active = task();
        if (active == Task.NONE || i < -1 || i > 2) return;
        if (active == Task.DOCUMENT) {
            if (i != -1) return;
            finding = Finding.READ;
            task = Task.RECALL;
            pages.set(pos, line("echo-chest-5", "경비대 복장과 출입용 나무패는 각각 몇 개였나요?"));
            return;
        }
        finding = i == -1 ? Finding.LATE : i == 1 ? Finding.RIGHT : Finding.WRONG;
        switch (active) {
            case FLOOR -> afterFloor();
            case RECALL -> afterRecord();
            case GUARDS -> afterGuards();
            default -> throw new IllegalStateException();
        }
        pos++;
    }

    String save() { return pos + ":" + finding + ":" + end; }
    boolean restore(String state) {
        String[] f = state.split(":", -1);
        if (f.length != 3) return false;
        int index = Integer.parseInt(f[0]);
        Finding recorded = Finding.valueOf(f[1]);
        End choice = End.valueOf(f[2]);
        if (recorded != Finding.NONE) {
            if (challenge < 0) return false;
            pos = challenge;
            if (task == Task.DOCUMENT) answer(-1);
            if (recorded == Finding.READ) {
                if (task != Task.RECALL || index != challenge) return false;
            } else {
                if (index <= challenge) return false;
                answer(recorded == Finding.LATE ? -1 : recorded == Finding.RIGHT ? 1 : 0);
            }
        }
        if (choice != End.NONE) {
            if (prompt < 0 || index != prompt + 1) return false;
            pos = prompt;
            for (int i = 0; i < 3; i++) if (results[i] == choice) choose(i);
            if (end != choice) return false;
        }
        if (index < 0 || index >= pages.size()) return false;
        pos = index;
        return true;
    }

    private void cut(String file) { art = file; }
    private Card line(String image, String words) {
        return new Card(image, NARRATOR, "", NEUTRAL, TextKind.NARRATION, words);
    }
    private void tell(String text) { pages.add(line(art, text)); }
    private void think(String text) { pages.add(new Card(art, MINU, "민우 · 속마음", TENSE, TextKind.THOUGHT, text)); }
    private void say(Speaker who, String words) { say(who, TENSE, words); }
    private void say(Speaker who, Expression face, String words) {
        pages.add(new Card(art, who, who.name, face, TextKind.DIALOGUE, words));
    }
    private void voice(String name, String words) {
        pages.add(new Card(art, UNKNOWN_VOICE, name, TENSE, TextKind.DIALOGUE, words));
    }
    private void test(Task kind, String words) {
        challenge = pages.size();
        task = kind;
        tell(words);
    }
    private void ask(String words) { prompt = pages.size(); tell(words); }
    private void option(End id, String label, String image, String words) {
        int i = labels[0] == null ? 0 : 1;
        labels[i] = label;
        results[i] = id;
        endings[i] = line(image, words);
    }
    private void late(End id, String image, String words) {
        results[2] = id;
        endings[2] = line(image, words);
    }

    private void forge(boolean found) {
        if (prior != Decision.STAIRS) { street(); return; }
        if (entry == TUNNEL) { cart(); return; }
        if (entry == EXPOSED) { twins(); return; }
        cut("loan-cellar-7");
        tell("민우는 등 뒤로 쪽문을 닫았다. 앞서가는 남자를 따라 돌계단을 몇 칸 내려가자 긴 통로가 나타났다.");
        voice("등불을 든 남자", "이번에는 제대로 만들었어?");
        say(MINU, "……네.");
        voice("등불을 든 남자", "어디 한번 보자.");
        cut("echo-arch-1");
        tell("민우가 서진에게 받은 열쇠를 건넸다. 남자가 등불에 비춰 보았다.");
        voice("등불을 든 남자", "겉보기에는 괜찮은데.");
        think(found ? "서진이가 일부러 덜 깎아 놓은 열쇠야. 직접 써 보면 들킬 텐데……."
                    : "서진이가 제대로 만들었다고는 안 했는데…….");
        tell("남자가 열쇠를 민우에게 돌려줬다.");
        voice("등불을 든 남자", "직접 열어 봐. 이번에도 안 열리면 네가 책임져야 할 거야.");
        cut("echo-arch-2");
        tell("통로를 따라가자 넓은 공간이 나타났다. 경비대 깃발이 걸린 큰 문 왼편에 짐꾼이 서 있었다. 그 옆 작업대에 앉아 있는 사람은…….");
        think("만복 아저씨!");
        voice("등불을 든 남자", "데려왔습니다.");
        cut("echo-vault-7");
        say(FAMILIAR_VOICE, "벌써 다 만들었다고?");
        voice("등불을 든 남자", "이번에는 자신 있는 모양입니다.");
        say(FAMILIAR_VOICE, "그래? 그럼 열어 보게 해.");
        think("어디서 들어 본 목소리인데…….");
        cut("echo-vault-3");
        tell("기둥 너머를 살피던 민우가 작업대로 눈을 돌리자 만복과 눈이 마주쳤다. 만복이 망치를 들었다.");
        tell("땅, 땅.");
        tell("잠시 뒤, 한 번 더. 땅.");
        cut("smith-lesson");
        tell("처음 망치를 잡던 날, 만복이 가르쳐 준 신호였다.");
        say(MANBOK, NEUTRAL, "내가 이렇게 두 번 두드리고, 잠깐 쉬었다가 한 번 더 두드리면 어떻게 하라고 했지?");
        say(MINU, NEUTRAL, "하던 일을 멈추고 뒤로 물러나요.");
        cut("echo-vault-4");
        voice("등불을 든 남자", "왜 그래? 빨리 열어 봐.");
        think("또 물러나라는 신호야.");
        tell("문이 어느 쪽으로 열리는지 알 수 있는 흔적을 찾아보세요. 8초 안에 그림에서 직접 누르세요.");
        test(Task.FLOOR, "문이 열리는 방향을 알려 주는 흔적은 어디에 있나요?");
    }

    private void afterFloor() {
        if (finding == Finding.RIGHT) {
            cut("echo-arch-3");
            think("문틈에서 양옆으로 둥글게 긁힌 자국이 있어. 이쪽으로 열리는 문이야.");
            tell("민우는 문짝이 닿지 않는 옆 벽까지 물러났다. 그 순간 안에서 무언가 문을 세게 밀었다.");
        } else {
            cut("echo-vault-5");
            tell("민우가 자물쇠에 열쇠를 가져다 댔다.");
            cut("echo-vault-3");
            say(MANBOK, ANGRY, "이놈아! 거기서 비켜!");
            tell("쿵! 문짝이 요란하게 떨렸다. 민우가 깜짝 놀라 뒤로 물러났다.");
            cut("echo-vault-7");
            say(FAMILIAR_VOICE, "……두 사람이 제법 친한 모양이군.");
        }
        cut("echo-vault-6");
        tell("문 아래로 새어 나오던 가느다란 빛이 끊겼다. 누군가 문 가까이 다가왔다.");
        voice("문 안쪽의 목소리", "밖에…… 누구 없어요?");
        say(MINU, SURPRISED, "……!");
        voice("문 안쪽의 목소리", "저희 좀 꺼내 주세요.");
        think("안에 사람들이 있어?");
        voice("등불을 든 남자", "뭐 하는 거야. 어서 열라니까.");
        say(MINU, "안에 사람들이 있는 것 같은데요.");
        voice("등불을 든 남자", "그러니까 열어야지. 이제 데리고 나갈 시간이거든.");
        say(MINU, "어디로 데려가는데요?");
        cut("echo-vault-7");
        say(FAMILIAR_VOICE, "네가 알 필요는 없을 텐데.");
        tell("남자가 만복 쪽을 가리켰다. “저 애가 못 열면 당신이 해.”");
        ask("열면 안에 있는 사람들이 끌려간다. 시간을 끌면 만복이 대신 나서야 한다.");
        option(End.STALL, "열쇠가 맞지 않는 척한다.", "echo-vault-8",
                "“조금 더 손봐야 할 것 같아요.” 만복이 손을 내밀었다. “이리 줘 보거라.” 손이 맞닿는 순간, 작은 쇳조각이 민우의 손바닥에 남았다.");
        option(End.WARN, "문 안쪽에 도망치라고 외친다.", "echo-arch-4",
                "“문에서 떨어지세요! 열리면 도망치세요!” 남자가 민우의 어깨를 붙잡았다. 만복이 연장을 바닥에 쓸어 떨어뜨렸다. “민우야! 지금이다!”");
        late(End.RECOGNIZED, "echo-vault-7", "남자가 열쇠를 빼앗았다. “저 아이 얼굴 좀 비춰 봐.” 등불이 다가왔다. “……너는 여기 있으면 안 되는 녀석인데.”");
    }

    private void cart() {
        cut("loan-cellar-8");
        tell("뒤에서 쫓아오는 발소리가 가까워졌다. 두 사람은 모퉁이 안쪽, 벽이 움푹 들어간 곳에 몸을 붙였다.");
        cut("echo-paths-1");
        say(SEOJIN, "저기요! 저 아저씨예요!");
        say(MINU, "쉿. 목소리 낮춰.");
        cut("echo-paths-2");
        tell("짐꾼이 앞에서 수레를 끌고 만복이 뒤에서 밀었다. 좁은 길을 돌아서던 수레가 덜컥 기울었다.");
        cut("echo-paths-3");
        tell("한쪽 바퀴가 돌 틈에 빠졌다. 짐꾼이 짐을 좀 내려놓으려고 덮개를 젖혔다.");
        cut("echo-paths-4");
        tell("연장 꾸러미 아래에서 경비대 옷과 검이 드러났다.");
        say(SEOJIN, "저 옷…….");
        say(MINU, "왜? 본 적 있어?");
        say(SEOJIN, "어제 저를 데려온 사람들이 입고 있었어요.");
        say(MINU, "경비대원들이?");
        say(SEOJIN, "아니요. 동문에 도착하기 전에 저 옷으로 갈아입었어요.");
        think("경비대원인 척하고 마을에 들어왔다는 거야?");
        ask("수레가 길을 막고 있다. 만복에게 신호를 보내면 뒤쫓아 오는 남자도 들을 수 있다.");
        option(End.SIGNAL, "돌로 두 번, 쉬었다가 한 번 두드린다.", "echo-paths-3",
                "만복이 밀던 손을 멈추고 수레에서 물러났다. 바퀴를 들던 짐꾼이 소리쳤다. “뒤에서 좀 밀라니까요!”");
        option(End.HIDE, "서진과 함께 벽에 바짝 붙어 숨는다.", "echo-paths-1",
                "등불이 둘을 스쳐 갔다. “둘 다 놓쳤어. 무기 창고 쪽부터 막아!” 남자가 수레 옆으로 비집고 지나갔다.");
        late(End.CORNERED, "echo-paths-7", "등불이 두 사람의 발 앞에서 멎었다. “거기서 나와. 둘 다.”");
    }

    private void twins() {
        cut("loan-cellar-9");
        voice("등불을 든 남자", "둘 중에 누가 민우야?");
        cut("echo-paths-7");
        say(SEOJIN, "저요.");
        voice("등불을 든 남자", "그럼 옆에 있는 녀석은?");
        say(SEOJIN, "……제 동생이에요.");
        think("서진아……?");
        cut("loan-cellar-9");
        voice("등불을 든 남자", "이상하네. 내가 듣기로 민우한테는 동생이 없는데.");
        voice("등불을 든 남자", "사람 좀 불러와! 확인할 게 있어!");
        ask("거짓말을 맞춰 주면 확인하러 온 사람 앞에서 둘 다 들킬 수 있다. 본명을 대면 서진의 거짓말이 드러난다.");
        option(End.BROTHER, "서진을 형이라고 부른다.", "echo-paths-7",
                "“형, 우리 그냥 집에 가자.” 서진이 한 발 더 앞으로 나섰다. “동생은 아무것도 몰라요.”");
        option(End.TRUTH, "내가 대장간에서 일하는 민우라고 밝힌다.", "loan-cellar-9",
                "“대장간에서 일하는 민우는 저예요.” 남자가 고개를 갸웃했다. “그럼 어제 동문을 통과한 건 누구지?”");
        late(End.CHECK, "loan-cellar-9", "쪽문 뒤에서 발소리가 들렸다. “그 대장장이한테 물어봐. 자기 제자 얼굴은 알겠지.”");
    }

    private void street() {
        boolean captain = origin == LANE_REPORT || origin == REPORT_GO || origin == THREAD_BLOCK;
        if (entry == ANSWER || entry == SILENT || entry == TAKEN) {
            cut("loan-detail-7");
            tell("뒷문 안에서 빗장이 풀렸다. 민우의 팔을 잡은 경비대원이 안쪽에 대고 물었다.");
            say(WATCHMAN, "아직 애가 위에 있나?");
            voice("문 안의 남자", "왜?");
            say(WATCHMAN, entry == ANSWER ? "자기가 민우라는 녀석이 하나 더 있어." : "이 녀석 얼굴 좀 봐. 아는 놈인가?");
            if (captain) think("대장님은 앞문 쪽에 계셔. 지금 부르면 들으실지도 몰라.");
            ask("문이 열리고 있다. 소리치면 안에 있는 사람도 눈치챈다. 들어가면 뒷문이 다시 잠긴다.");
            option(End.CALL, captain ? "앞문을 향해 형서를 부른다." : "이웃에게 도움을 청한다.", "loan-detail-7",
                    captain ? "앞문에서 형서의 목소리가 들렸다. “민우야! 거기 있니?” 대원이 급히 문을 닫았다."
                            : "건너편 집에 불이 켜졌다. 대원이 민우를 문 안쪽으로 밀었다. “불부터 꺼!”");
            option(End.SILENT, "가만히 안쪽을 살핀다.", "smith-stairs", "문턱을 넘어선 순간 선반 뒤 계단이 보였다. 아래에서 아이 목소리가 들렸다. “전 여기 있어요.”");
            late(End.SEIZED, "loan-detail-7", "대원이 민우를 안으로 끌고 들어갔다. 등 뒤에서 빗장이 걸렸다.");
            return;
        }
        if (entry == TRACE_CART) {
            cut("echo-gate-cart");
            tell("동문 앞에서 수레가 멈췄다. 덮개가 들리고 경비대 옷을 입은 남자가 발을 내디뎠다.");
            voice("수레에서 내린 남자", "어제 들어올 때처럼 하면 되지?");
            say(WATCHMAN, "그냥 고개만 끄덕여. 이름은 내가 댈 테니.");
            ask("수레는 갈림길로 돌아가고 남자는 동문으로 간다. 둘을 한꺼번에 쫓을 수 없다.");
            option(End.TRACK, "수레에서 내린 남자를 따라간다.", "loan-road-9", "남자가 동문 앞에서 멈췄다. 문지기가 먼저 그를 불렀다. “교대하러 왔나?”");
            option(End.SHADOW, "빈 수레가 돌아가는 곳을 확인한다.", "loan-road-2", "수레가 비탈길 중간에서 멈췄다. 돌담 아래에서 바퀴 구르는 소리가 한 번 더 났다.");
            late(End.MISSED, "loan-road-9", "문지기가 등불을 들고 다가왔다. “거기서 뭘 보고 있지?”");
            return;
        }
        if (entry == ALERT && captain) {
            cut("loan-road-7");
            say(MINU, "네. 경비대원이 다른 아이를 제 이름으로 불렀어요.");
            say(HYEONGSEO, "앞문은 안에서 잠갔어. 뒷문까지 돌아가 보자.");
        } else if (entry == ALERT) {
            cut("echo-arch-8");
            voice("집 안의 주민", "내가 큰길로 가 볼게. 넌 어디 있을 거니?");
            say(MINU, "대장간 뒷문 쪽에 있을게요.");
        }
        cut("loan-detail-7");
        tell(switch (entry) {
            case WAIT_BY_DOOR -> "장작더미 뒤에서 지켜보니 짐꾼이 들어가고 뒷문이 닫혔다.";
            case LOST_CART -> "민우가 담을 따라 뒷문 가까이 돌아왔다. 등불이 문틈에서 어른거렸다.";
            default -> "뒷문 가까이 다가가자 안에서 쇠붙이가 부딪히는 소리가 났다.";
        });
        voice("안쪽의 목소리", "애 이름부터 지워. 진짜가 마을에 남아 있대.");
        if (entry == ALERT && captain) say(HYEONGSEO, "안에 몇 명인지 모르겠어. 네가 신호하면 내가 문을 두드릴게.");
        ask("문이 열리면 안을 볼 수 있다. 창가로 옮겨 가면 말소리는 더 잘 들리지만 뒷문이 보이지 않는다.");
        option(End.WAIT, "뒷문을 지켜본다.", "echo-back-door", "문이 살짝 열렸다. 젖은 종이 뭉치를 품에 넣은 남자가 문밖을 살폈다.");
        option(End.SHADOW, "창가로 옮겨 간다.", "smith-wall", "“이름만 지우면 뭘 해? 대장장이가 얼굴을 아는데.” 선반이 바닥에 끌리는 소리가 났다.");
        late(End.MISSED, "loan-detail-7", "등불이 꺼졌다. 빗소리 사이로 빗장을 거는 소리가 들렸다.");
    }

    private void hut() {
        boolean friend = origin == THREAD_UP || origin == SCRAP_RESCUE;
        boolean boatman = origin == BEACON_HILL || origin == BEACON_TREEWAY;
        if (entry == REFUGE) {
            cut(friend ? "echo-lift" : boatman ? "echo-boarding" : "echo-passerby");
            if (friend) {
                tell("철용이 아이를 안은 채 다리 난간 옆으로 물러섰다. 휘파람에 답하듯 다리 건너에서 짧게 두 번 소리가 났다.");
                say(CHEOLYONG, "저쪽에도 있어. 민우야, 이 아이부터 안전한 곳으로 데려가야 해.");
            } else if (boatman) {
                tell("뱃사공이 아이를 받아 배 안에 앉혔다. 강 건너에서 등불 하나가 이쪽으로 움직였다.");
                say(BOATMAN, "저 배가 물길을 막으면 빠져나갈 수 없네. 지금 떠날 텐가?");
            } else {
                tell("행인이 두 팔을 벌려 길을 막았다. 아이가 민우의 등 뒤로 숨었다.");
                voice("행인", "잠깐만. 저 사람들이 네 가족이니?");
                voice("아이", "아뇨! 저보고 누나도 없다고 한 사람들이에요.");
            }
            ask(boatman ? "배를 띄우면 숲길을 살필 수 없다. 뭍에 남으면 뒤쫓는 사람과 맞닥뜨린다."
                    : "지금 도움을 청하면 아이의 위치가 드러난다. 숲으로 돌아가면 또다시 추격을 견뎌야 한다.");
            option(End.HELP, boatman ? "뱃사공과 함께 배를 띄운다." : "아이를 맡기고 길목을 지킨다.",
                    boatman ? "echo-depart" : friend ? "echo-lift" : "echo-passerby",
                    boatman ? "민우가 올라타 아이 곁에 앉자 뱃사공이 부두를 밀어 배를 띄웠다. 뒤쪽에서 등불 하나가 따라붙었다."
                    : friend ? "철용이 아이를 안고 돌아섰다. 민우가 길목으로 나가 발을 구르자 등불이 민우 쪽으로 향했다."
                    : "민우가 길목을 가로막으며 행인에게 외쳤다. “아이를 데리고 뒤로 물러나 주세요!”");
            option(End.HIDE, "아이와 함께 숲으로 돌아간다.", "echo-woods-9",
                    boatman ? "뱃사공이 아이를 안아 민우에게 건넸다. 둘은 손을 잡고 수풀로 뛰어들었다."
                    : friend ? "철용이 아이를 내려놓고 뒤를 막아 줬다. 민우가 아이의 손을 잡고 수풀로 뛰어들었다."
                    : "민우가 아이를 데리고 수풀 안으로 들어갔다. 길가에서 두 사람이 말다툼을 시작했다.");
            late(End.BLOCKED, "echo-woods-5", "등불을 든 두 사람이 물가와 큰길 사이에 버티고 섰다.");
            return;
        }
        if (entry == RESCUE || entry == LISTEN || entry == PURSUED) {
            if (entry == RESCUE) {
                cut("loan-shack-7");
                tell("민우가 아이의 손을 잡고 숲으로 뛰었다. 뒤에서 등불이 흔들렸다.");
                voice("아이", "형…… 잠깐만요.");
                say(MINU, "조금만 더 가자. 저기까지만.");
                cut("echo-woods-1");
                tell("아이가 젖은 나무뿌리에 걸려 넘어졌다. 민우가 아이를 일으켜 바위 뒤로 데려갔다.");
            } else {
                cut("echo-woods-9");
                tell(entry == LISTEN ? "둘은 발소리가 멀어진 뒤 나무 몇 그루를 지나 바위 뒤에 앉았다."
                        : "양쪽에서 다가오던 불빛이 만날 즈음, 민우가 아이를 안고 길옆 바위 뒤로 숨었다.");
            }
            cut("echo-woods-2");
            say(MINU, "어디 다쳤어?");
            voice("아이", "괜찮아요.");
            cut("echo-woods-3");
            voice("아이", "그런데 형은 왜 제 이름을 안 물어봐요?");
            say(MINU, SURPRISED, "응?");
            voice("아이", "다들 처음 만나면 이름부터 물어봤는데…… 형은 한 번도 안 물어봤잖아요.");
            say(MINU, NEUTRAL, "그러네. 아직 네 이름도 모르네.");
            voice("아이", "제 이름은…….");
            cut("echo-woods-4");
            voice("남자", "얘야! 어디 있니!");
            tell("아이가 반사적으로 고개를 들었다. 민우가 아이의 어깨를 감싸며 몸을 낮췄다.");
            say(MINU, "지금은 대답하지 마.");
            cut("echo-woods-5");
            tell("두 남자가 바위 건너편에서 멈춰 섰다. 한 사람이 젖은 종이를 펴 들었다.");
            voice("등불을 든 남자", "이름은 정했어?");
            say(PARTNER, "아직입니다. 쓸 만한 이름이 별로 남지 않았습니다.");
            voice("등불을 든 남자", "대피소에 없는 사람들은?");
            say(PARTNER, "경비대에서 지금도 찾고 있답니다.");
            voice("등불을 든 남자", "그럼 딱 좋네.");
            say(PARTNER, SURPRISED, "예?");
            voice("등불을 든 남자", "우리가 데리고 가는 애가 그 이름으로 들어가면 어떻게 되겠어?");
            say(PARTNER, "……찾았다고 생각하겠죠.");
            voice("등불을 든 남자", "그래. 그러면 더 이상 찾으러 다니지 않을 거 아냐.");
            think("잠깐만……. 그럼 진짜 그 사람은?");
            cut("echo-woods-6");
            tell("발소리가 멀어졌다. 아이가 손목의 빨간 실팔찌를 만지작거렸다.");
            voice("아이", "형. 저 아저씨들이 저한테도 물어봤어요.");
            say(MINU, "뭘?");
            voice("아이", "엄마랑 아빠가 어디 계시냐고요.");
            say(MINU, "그래서 뭐라고 했어?");
            voice("아이", "모른다고 했어요. 그랬더니 저한테는 이제 누나도 없다고 했어요.");
            say(MINU, SAD, "……누나가 왜 없어.");
            voice("아이", "다른 이름을 쓰면 누나랑 남이 되는 거래요.");
            cut("echo-woods-7");
            say(MINU, NEUTRAL, "그런 말 믿지 마. 네가 무슨 이름을 쓰든 누나는 네 누나야.");
            voice("아이", "……정말요?");
            say(MINU, HAPPY, "그럼.");
            if (origin == THREAD_UP) {
                say(MINU, NEUTRAL, "네 누나가 이 팔찌 좀 느슨하게 해 주고 싶다고 하더라.");
                voice("아이", "누나가요?");
                say(MINU, HAPPY, "응. 널 얼마나 걱정하고 있는데.");
            }
            cut("echo-woods-8");
            tell("둘은 수풀을 따라 바위 뒤를 빠져나왔다. 왼쪽은 강가로 내려가는 길, 오른쪽은 돌다리로 올라가는 길이었다.");
            voice("아이", "형. 저 배예요.");
            say(MINU, "무슨 배?");
            voice("아이", "누나를 데리고 갔을 때 탔던 배랑 똑같아요.");
            voice("뒤쪽의 남자", "발자국이 이쪽으로 이어져 있어!");
            ask("다리 위의 등불이 누구 것인지 알 수 없다. 배를 확인하러 내려가면 아이를 다시 물가로 데려가야 한다.");
            option(End.BRIDGE, "아이를 데리고 돌다리로 올라간다.", friend ? "echo-finish-9" : "echo-finish-7", friend
                    ? "민우가 아이와 함께 다리로 올라서자 등불 곁에 있던 철용이 몸을 돌렸다. “뒤에 몇 명이야?”"
                    : "민우가 아이의 손을 잡고 돌다리를 올라갔다. 다리 너머에서 발소리가 멎었다.");
            option(End.RIVER, "강가로 내려가 배를 확인한다.", boatman ? "echo-boatman" : "echo-finish-8", boatman
                    ? "나무 밑에서 기다리던 뱃사공이 고개를 저었다. “내 배 말고 한 척 더 왔네. 조심해.”"
                    : "아이가 민우를 올려다봤다. “누나가 저기 앉아 있었어요.” 그 자리 옆 뱃전에 빨간 실 한 올이 걸려 있었다.");
            late(End.BRUSH, "echo-woods-9", "남자들이 갈림길에 닿았다. 민우와 아이가 비탈 아래 수풀에 몸을 숨겼다.");
            return;
        }
        if (entry == LIST || entry == LOCKED) {
            if (entry == LIST) {
                cut("loan-shack-5");
                tell("민우가 오두막에서 새어 나오는 불빛에 젖은 명단을 비췄다. 이름 몇 개 옆에 작은 동그라미가 있었다.");
                think("……재이 씨?");
                tell("뒷면에 두 줄이 적혀 있었다. ‘대피가 확인된 사람은 제외할 것. 아직 찾지 못한 사람부터 사용할 것.’");
            } else {
                cut("loan-shack-9");
                voice("남자", "대피소에 있는 이름은 빼. 아직 못 찾은 사람부터 쓰라고 했잖아.");
                tell("잠긴 창 너머로 종이를 접는 소리가 났다.");
            }
            cut("hut-tree");
            voice("아이", "형…… 아직 밖에 있어요?");
            ask("창은 막혔다. 대답하면 아이를 안심시킬 수 있지만 남자들에게 위치가 드러난다.");
            option(End.CALL, "문 쪽으로 돌아가 아이에게 대답한다.", "hut-tree", "“응. 여기 있어.” 아이가 문을 두드렸다. 안쪽에서 무거운 발소리가 다가왔다.");
            option(End.HIDE, "뒷문으로 돌아가 지켜본다.", "loan-shack-1", "민우가 뒷문 옆에 몸을 낮췄다. “다른 명단 올 때까지 애는 여기 둬.”");
            late(End.BLOCKED, "hut-tree", "아이의 목소리가 끊겼다. 등불이 오두막 뒤쪽으로 돌아왔다.");
            return;
        }
        cut(entry == TRAIL ? "loan-shack-8" : "hut-tree");
        tell(switch (entry) {
            case TRAIL -> "남자가 아이를 업은 채 숲 끝에서 멈췄다. 나뭇가지 너머에서 아이 둘이 몸을 일으켰다.";
            case BOAT -> "배 옆에서 새 명단을 받은 남자가 등불을 낮췄다. 다른 한 사람이 숲 쪽을 가리켰다.";
            default -> "아이의 흔적을 놓친 민우가 나무 아래로 돌아왔다. 물가에서 노가 돌에 부딪혔다.";
        });
        voice("남자", "아직 못 찾은 사람 이름으로 해. 대피소에 들어간 사람은 금방 들켜.");
        ask("물가에서 노 젓는 소리가 들린다. 숲길을 더 따라가면 배를 놓친다.");
        option(End.TRACK, "기침 소리를 따라 숲을 살핀다.", "hut-tree", "수풀 너머에서 속삭이는 소리가 들렸다. “누가 불러도 대답하지 마.”");
        option(End.RIVER, "물가에서 배가 가는 쪽을 확인한다.", "river-boat", "배가 굽이 쪽으로 멀어졌다. 건너편에서 등불이 두 번 움직였다.");
        late(End.MISSED, "hut-tree", "노 젓는 소리가 사라지자 숲 쪽에서도 더는 소리가 나지 않았다.");
    }

    private void shop() {
        if (prior == Decision.ESCAPE) {
            cut(entry == TRAIL ? "loan-shop-9" : "loan-pier-4");
            if (entry == CAUGHT) {
                voice("뒤따라온 남자", "둘이 같이 가겠다고 했지? 그럼 나란히 앞장서.");
                say(RIVER_GIRL, "저 아저씨 허리에 제 동생이 차고 있던 나무패가 있어요.");
                ask("남자가 수레 쪽을 가리킨다. 패를 물어보면 아이가 알아본 걸 눈치챌 수도 있다.");
                option(End.CALL, "나무패를 어디서 구했는지 묻는다.", "loan-pier-9", "“그 나무패는 어디서 났어요?” 남자가 허리에서 패를 풀어 소매에 감췄다. “그걸 왜 묻지?”");
                option(End.SILENT, "아이와 함께 수레 쪽으로 간다.", "loan-shop-9", "남자가 둘을 수레 뒤에 세웠다. 덮개 아래에서 아이가 기침했다.");
                late(End.SEIZED, "loan-shop-8", "남자가 경비대원을 불렀다. “여자애는 따로 데려가.”");
                return;
            }
            tell(entry == TRAIL ? "수레가 골목 어귀에 멎었다. 두 사람은 길가의 나무통 뒤에 몸을 숨겼다."
                    : "남자가 나무통 쪽으로 한 걸음 다가섰다. 그때 골목 끝에서 아이들을 부르는 목소리가 났다.");
            cut("loan-pier-4");
            voice("골목 끝의 남자", "이름 받은 애들만 먼저 태워!");
            say(RIVER_GIRL, "오빠, 저기서 동생 목소리가 들린 것 같아요.");
            ask("골목은 좁다. 안으로 뛰어들면 아이를 확인할 수 있지만 수레가 돌아오면 길이 막힌다.");
            option(End.TRACK, "아이와 함께 골목 안으로 들어간다.", "echo-lane-8", "둘이 수레 옆을 지나 골목을 돌았다. 닫힌 문 뒤에서 기침 소리가 들렸다.");
            option(End.HIDE, "숨어서 수레가 움직일 때를 기다린다.", "loan-pier-4", "수레가 움직였다. 검은 갓 아래로 짐꾼의 얼굴이 보였다.");
            late(End.DISCOVERED, "echo-lane-7", "남자가 등불을 낮췄다. “여기 두 명 더 있다!”");
            return;
        }
        if (entry != SOUND_KEY && entry != WEAK_KEY) {
            boolean inside = entry == STAY;
            cut(inside ? "loan-shop-7" : "loan-detail-7");
            switch (entry) {
                case STAY -> tell("남자가 원본을 꺼내려 허리춤을 뒤졌다. 문 뒤의 아이가 조심스레 고개를 들었다.");
                case SEND_GIRL -> tell("아이가 달아난 뒤에도 남자는 한동안 작업대에 등을 보인 채 서 있었다.");
                case DETAINED -> tell("남자가 마지막 열쇠를 챙겨 나갔다. 밖에서 자물쇠가 잠겼다.");
                case SEPARATED -> tell("경비대원이 아이를 데려가자 남자가 문을 닫았다. 곧 문밖에서 말다툼이 들렸다.");
                case CALL -> think("큰 나무라고 했어. 거기서 동생을 찾을 수 있을까?");
                case LISTEN -> think("원본은 동문으로 돌아가고 있어. 그럼 먼저 만든 열쇠는 어디로 간 거지?");
                case TOO_LATE -> think("남자의 손에 있던 꾸러미가 사라졌어. 누구한테 넘긴 거지?");
                default -> throw new IllegalStateException(entry.name());
            }
            voice("문밖의 남자", "교대할 사람들 옷은 다음 배에 실어. 여섯 벌 빠짐없이.");
            cut("echo-loose-board");
            tell("화로 뒤 벽 아래로 빗물이 스며들었다. 널빤지 한쪽이 들썩였다.");
            ask("널빤지를 밀면 소리가 난다. 그대로 두면 문밖의 대화를 더 들을 수 있지만 곧 누군가 들어온다.");
            option(End.ESCAPE, "화로를 돌아가 널빤지를 밀어 본다.", inside ? "loan-detail-9" : "echo-pilings",
                    inside ? "나무가 삐걱거렸다. 남자가 돌아보는 틈에 아이가 문밖으로 빠져나갔다."
                    : "널빤지 너머로 선착장 아래의 말뚝이 보였다. 나무가 삐걱거리자 문밖의 말소리가 뚝 끊겼다.");
            option(End.WAIT, "가만히 다음 말을 듣는다.", "loan-detail-7", "“여섯 명이 들어가면 안에 있던 대원들은?” 대답 대신 문고리가 흔들렸다.");
            late(End.BLOCKED, "loan-detail-7", "문밖에서 누군가 외쳤다. “화로 뒤에 틈이 있어. 거기부터 지켜!”");
            return;
        }
        boolean girlInShop = prior != Decision.TIMEOUT || origin == RUSE_GUARD;
        boolean knows = origin != RUSE_GUARD;
        if (entry == WEAK_KEY) {
            cut("loan-detail-6");
            tell("남자가 들린 뚜껑을 눌러 닫았다. 틈새로 종이 뭉치가 보였지만 글씨는 읽을 수 없었다.");
            cut("echo-chest-5");
            say(RIVER_MAN, ANGRY, "너도 그 녀석이랑 같은 짓을 하는구나.");
            say(MINU, "그 녀석이라뇨?");
            say(RIVER_MAN, "먼저 왔던 놈도 마지막에 꼭 열쇠가 부러지더라고.");
            think(knows ? "서진이가 그래서 같은 자리에 점을 찍어 뒀구나." : "먼저 만든 사람도 일부러 그랬던 거야?");
            tell("문밖에서 동료가 예비 열쇠를 찾았다. 남자가 빗장을 풀고 문을 열어 둔 채 반대편 작업대로 갔다.");
            cut(girlInShop ? "loan-shop-7" : "echo-chest-3");
            ask(girlInShop ? "남자가 곧 돌아온다. 둘이 함께 뛰면 발소리가 크다. 아이만 먼저 보내려면 민우가 남아야 한다."
                    : "문밖에 동료가 있다. 달아나면 눈에 띈다. 남아 있으면 문이 다시 잠긴다.");
            option(End.ESCAPE, girlInShop ? "아이의 손을 잡고 달린다." : "남자가 돌아보기 전에 뛰어나간다.",
                    girlInShop ? "echo-lane-8" : "loan-road-5", "문턱을 넘자마자 뒤에서 고함이 터졌다. “선착장 쪽을 막아!”");
            option(End.PROTECT, girlInShop ? "아이만 내보내고 남자를 부른다." : "예비 열쇠를 찾아 주겠다고 한다.",
                    girlInShop ? "loan-detail-9" : "loan-detail-4", girlInShop ? "“아저씨, 이쪽이에요!” 남자가 민우 쪽을 돌아봤다. 아이가 빗속으로 달려 나갔다."
                    : "남자가 민우에게 길을 내줬다. “어디 있는지 네가 찾아봐.”");
            late(End.SEIZED, "loan-detail-7", "문밖에 있던 동료가 먼저 들어와 문을 잠갔다.");
            return;
        }
        cut("echo-chest-1");
        tell("남자가 상자 뚜껑을 끝까지 열고 끈 달린 나무패들을 꺼냈다. 상자 안에는 접어 둔 문서가 남았다.");
        think("동문……?");
        say(RIVER_MAN, "이제야 한 가지 해결됐군.");
        say(MINU, "약속은 지켜 주시는 거죠?");
        say(RIVER_MAN, "무슨 약속?");
        say(MINU, girlInShop ? "저희를 보내 주시기로 했잖아요." : "일이 끝나면 저도 그 아이한테 보내 주세요.");
        say(RIVER_MAN, "그래. 보내 줘야지. 마침 네가 있어야 할 곳이 있거든.");
        cut("echo-chest-2");
        tell("남자가 그중 하나를 집어 민우에게 앞면을 내보였다.");
        tell("‘민우   동문 대장간 견습생’");
        cut("echo-chest-3");
        say(MINU, SURPRISED, "……이게 왜 여기 있어요?");
        say(RIVER_MAN, "네 거니까.");
        say(MINU, "전 이런 걸 받은 적이 없는데요.");
        say(RIVER_MAN, "그래? 어제까지만 해도 잘 쓰던 물건인데.");
        say(MINU, SURPRISED, "어제요?");
        think(knows ? "서진이라는 아이가 이걸 가지고 있었던 건가?" : "누가 내 이름으로 이걸 쓰고 다녔다는 거야?");
        say(PARTNER, "잠깐 나와 보셔야겠습니다.");
        say(RIVER_MAN, "또 무슨 일이야?");
        cut("echo-chest-4");
        tell("남자가 상자를 열어 둔 채 문으로 갔다. 민우는 몸을 숙여 상자 안의 문서를 펼쳤다.");
        tell("다음 화면에서 5초 동안 인계 기록을 읽고 물품별 수량을 기억하세요.");
        test(Task.DOCUMENT, "인계 기록의 물품과 수량을 기억하세요.");
    }

    private void afterRecord() {
        cut("echo-chest-5");
        tell("민우가 손을 떼자 돌아온 남자가 뚜껑을 닫았다.");
        if (finding == Finding.RIGHT) {
            think("옷도 여섯 벌, 나무패도 여섯 개. 여섯 명이 경비대원으로 위장하려는 건가?");
        } else think("검이랑 경비대 옷이 있었는데…… 정확히 몇 개였지?");
        say(RIVER_MAN, "이제 마지막으로 하나만 더 해 줘.");
        say(MINU, "또 열쇠를 만들라고요?");
        say(RIVER_MAN, "아니.");
        cut("echo-chest-6");
        tell("남자가 벽에 걸린 검 한 자루를 꺼냈다.");
        say(RIVER_MAN, "이 검 좀 고쳐 줘.");
        cut("echo-finish-1");
        tell("남자가 검을 뽑아 작업대에 눕혔다. 민우가 몸을 숙여 칼날을 살폈다.");
        cut("echo-chest-8");
        think("이건…….");
        cut("echo-finish-2");
        tell("어제 낮, 만복이 검을 내주기 전에 민우에게 보여 준 줄 자국 두 개가 떠올랐다.");
        think("어제 만복 아저씨가 수리해서 돌려줬던 검이잖아.");
        cut("echo-chest-3");
        say(MINU, "이 검, 어디서 나셨어요?");
        say(RIVER_MAN, "왜? 아는 검이야?");
        ask("수리한 적이 있다고 밝히면 주인을 물어볼 수 있다. 모른 척하면 의심은 피하겠지만 출처를 직접 찾아야 한다.");
        option(End.SWORD, "어제 대장간에서 수리한 검이라고 한다.", "echo-chest-8",
                "“어제 저희가 고친 건데, 찾아가신 분이 주인 아닌가요?” 남자가 피식 웃었다. “찾아간 사람이 꼭 주인일 필요는 없잖아.”");
        option(End.DENY, "처음 보는 검이라고 한다.", "echo-paper", "“처음 봐요. 칼집도 같이 볼게요.” 남자가 내민 칼집 안쪽에 종이 한 귀퉁이가 끼어 있었다.");
        late(End.SUSPECT, "echo-chest-6", "남자가 검을 칼집에 넣고 다시 벽에 걸었다. “……아무래도 넌 모르는 게 좋겠네.”");
    }

    private void dock(boolean captive) {
        if (captive) {
            cut("echo-lane-9");
            tell("밧줄에 묶인 민우의 두 손이 무릎 위로 떨어졌다. 뱃머리가 물살을 가르며 돌아섰다.");
            if (entry == CALL) voice("강가의 주민", "거기 배에 무슨 일 있소?");
            if (entry == LISTEN) think("나를 대장간으로 데려간다고 했어. 만복 아저씨는 무사하실까?");
            if (together) think("소담이는 짐꾼에게 붙들려 부두에 남았어. 누군가한테 알려야 해.");
            cut("echo-seated");
            say(WATCHMAN, "누가 물으면 혼자 배에 탔다고 해. 알겠어?");
            tell("강가에 불이 켜진 집이 가까워졌다. 집 앞 돌계단에 사람이 한 명 서 있었다.");
            ask("지금 외치면 물가까지 들릴 거리다. 대원이 바로 뒤에 있어 한마디밖에 할 수 없다.");
            option(End.CALL, "손이 묶였다고 소리친다.", "echo-lane-9", "“두 손이 묶였어요!” 돌계단의 사람이 등불을 치켜들었다. 대원이 목소리를 낮췄다. “배 돌려.”");
            option(End.SILENT, "고개를 숙이고 대원의 말을 듣는다.", "echo-seated", "“저 등불 꺼지면 대장간 뒤로 대.” 대원이 뱃사공에게 낮게 말했다.");
            late(End.MISSED, "echo-seated", "배가 돌계단을 지나쳤다. 민우가 고개를 숙이자 등 뒤에서 대원의 목소리가 들렸다. “그대로 있어.”");
            return;
        }
        if (entry != FOLLOW_BOAT) { alley(); return; }
        cut("river-boat");
        tell("강물이 굽는 곳에서 배가 속도를 줄였다. 건너편 등불 두 개가 좌우로 흔들렸다. 배 위에서도 같은 신호가 돌아왔다.");
        think("서로 신호를 주고받고 있어.");
        cut("echo-lane-1");
        tell("배는 맞은편 초소 아래로 향했다. 굽이를 가로지르는 돌다리가 그보다 가까웠다.");
        if (tied) tell("민우는 묶인 손을 몸에 붙인 채 다리를 건넜다. 돌담 끝에 닿았을 때 배는 이미 선착장에 매여 있었다.");
        else if (together) tell("민우와 소담은 다리를 건너 초소 아래 돌담을 따라 내려갔다. 소담이 민우 옆에 몸을 낮췄다.");
        else tell("민우가 돌다리를 건너 초소 아래 돌담 끝에 몸을 숨겼다. 바로 앞에서 뱃줄이 말뚝에 감겼다.");
        cut("echo-landing-1");
        tell("작은 배가 매인 곳에서 조금 더 안쪽에 큰 배가 닿았다. 짐꾼들이 무거운 상자를 내리기 시작했다.");
        cut("echo-porter");
        tell("작은 배에서 내린 짐꾼이 초소 뒤로 사라졌다. 한쪽 손목에 흰 천을 감고 있었다.");
        cut("echo-landing-2");
        think("초소에서 세 명이 내려오네. 경비대에서 직접 물건을 받는다고?");
        tell("짐꾼들이 마지막 상자를 돌담 바로 옆에 내려놓고 뚜껑을 열었다. 그제야 빗소리 사이로 말이 또렷이 들렸다.");
        cut("echo-landing-3");
        say(WATCHMAN, "다 합쳐서 열두 자루 맞나?");
        voice("짐꾼", "예. 이게 마지막 상자입니다.");
        say(WATCHMAN, "옷은?");
        voice("짐꾼", "다음 배에 실어 보낼 겁니다.");
        say(WATCHMAN, "교대하기 전에 도착해야 해.");
        voice("짐꾼", "아이들은 어떻게 할까요?");
        say(WATCHMAN, "일단 초소 뒤에 데려다 놔. 이름 확인이 끝난 애들만 들여보내고.");
        cut(together ? "echo-lane-2" : "echo-lane-3");
        if (origin == DIVE_TAKE) think("품에 있는 명단이랑 저 사람들이 확인한다는 이름이 같을까?");
        if (together) say(SODAM, "오빠. 그럼 제 동생도 저기로 데려오는 걸까요?");
        tell("상자를 확인한 세 사람이 돌담 쪽으로 걸어왔다. 한 사람이 갓을 고쳐 쓰려고 팔을 들자 젖은 소매가 밀려 올라갔다.");
        think("잠깐만. 저 손목에 감은 천…… 아까도 봤는데.");
        tell("세 사람의 손목을 살펴보세요. 8초 안에 아까 본 짐꾼과 같은 특징이 있는 사람을 누르세요.");
        cut("echo-finish-4");
        test(Task.GUARDS, "작은 배에서 내린 짐꾼과 같은 천을 손목에 감은 사람을 누르세요.");
    }

    private void afterGuards() {
        if (finding == Finding.RIGHT) {
            cut("echo-finish-5");
            think("흰 천을 감은 쪽도 같아. 얼굴만 보이면…….");
            tell("비뚤어진 갓을 고쳐 쓰려고 남자가 잠시 갓을 벗었다. 작은 배에서 내려 초소 뒤로 들어갔던 짐꾼이었다.");
            say(MINU, SURPRISED, "저 사람……!");
            think("그새 옷을 갈아입고 초소에서 나온 거야?");
        }
        cut("echo-return");
        tell(finding == Finding.RIGHT
                ? "남자가 갓을 고쳐 쓰고 소매를 내렸다. 세 사람이 함께 초소로 올라갔다."
                : "남자가 소매를 내리고 돌아섰다. 세 사람이 계단을 다 오를 때까지 갓에 가린 얼굴은 보이지 않았다.");
        cut("echo-finish-6");
        tell("그들이 사라진 뒤, 반대편 길에서 철용이 다른 경비대원 두 명과 함께 걸어왔다.");
        think("철용 아저씨!");
        if (tied) tell("민우가 묶인 두 손을 들어 보이려다 멈췄다.");
        else if (together) say(MINU, "소담아, 잠깐만. 내 옆에 있어.");
        else tell("민우가 손을 들려다 멈췄다.");
        think(finding == Finding.RIGHT ? "짐꾼도 경비대 옷을 입고 있었어. 옆에 있는 사람들도 믿을 수 있는 걸까?"
                : "저 사람들이 직접 검을 받았어. 옆에 있는 사람들도 믿을 수 있는 걸까?");
        cut("echo-landing-7");
        say(CHEOLYONG, "……거기 누구냐?");
        ask("지금 나서면 철용과 함께 온 두 사람에게도 얼굴이 드러난다. 숨어 있으면 경고할 기회를 놓칠 수 있다.");
        option(End.CALL, "철용에게 모습을 드러낸다.", tied ? "echo-landing-7" : "echo-landing-9",
                "“철용 아저씨. 저예요.” 철용이 다가왔다. “민우야? 네가 왜 여기 있어?” 뒤에 있던 대원이 멈춰 섰다. “조금 전에 초소 안으로 들어간 아이도 민우라고 했는데요.”");
        option(End.HIDE, "돌담 뒤에서 철용을 지켜본다.", "echo-landing-8",
                "“……고양이였나 보군.” 돌아서는 철용이 등 뒤로 손바닥을 펼쳤다. 가만히 있으라는 신호였다. 민우는 숨을 죽였다.");
        late(End.DISCOVERED, "echo-search", "“여기 누가 있습니다!” 한 대원이 먼저 돌담을 돌았다. 다른 대원이 반대편 길을 막았다.");
    }

    private void alley() {
        if (entry == DEPARTED || entry == TOO_LATE || entry == TRAIL) {
            cut("loan-pier-9");
            if (entry == TRAIL) {
                tell("짐꾼이 명단을 말아 품에 넣었다. 모퉁이를 돌자 누군가 말을 걸었다.");
                voice("남자", "지운 이름은 다시 쓰지 마. 초소에서 대조할 거야.");
            } else {
                tell(entry == DEPARTED ? "떠난 배의 등불은 보이지 않았다. 민우가 잠긴 샛길 문을 따라 모퉁이까지 걸었다."
                        : "문이 잠긴 뒤 민우는 담장 끝에서 발을 멈췄다. 골목 안에서 등불 두 개가 멀어졌다.");
            }
            if (together) say(SODAM, "아직 안에 누가 있어요. 귀를 대 봐요.");
            voice("담 안쪽의 아이", "저 사람들 돌아오면 우리도 배에 타야 돼?");
            ask("등불이 모퉁이를 돈다. 뒤를 밟으면 담 안의 아이들이 어디로 나가는지 볼 수 없다.");
            option(End.TRACK, "등불을 따라간다.", "loan-pier-9", "길 끝에서 남자들이 등불을 흔들었다. 물가에서 같은 신호가 돌아왔다.");
            option(End.WAIT, "문 옆에서 아이들을 기다린다.", "loan-detail-7", "문 안에서 발소리가 모였다. “한 명씩 이름을 말하고 나가.”");
            late(End.BLOCKED, "echo-lane-7", "뒤에서 또 다른 등불이 나타났다. 남자가 문 앞에 멈춰 섰다.");
            return;
        }
        cut("loan-detail-7");
        if (entry == CALL) {
            if (prior == Decision.SEARCH) say(MINU, "아니. 이름을 받으면 어디로 가는지 물어보려고.");
            else say(MINU, "쉿. 발소리가 들려. 문에서 조금 떨어져 있어.");
            voice("아이", "저희 말고도 또 왔어요. 아까 큰 나무에서 한 명 더 데려왔어요.");
        } else {
            tell(entry == RETURN ? "가벼운 발소리가 멎었던 문 너머로 기침 소리가 났다." : "같은 자리에서 다시 짧은 기침이 났다.");
        }
        // A rescue at the shed gave the men time to move the sibling. On other
        // paths a familiar cough alone cannot identify a child behind a door.
        boolean sibling = origin == SHED_RESCUE && entry == ALLEY;
        if (together) {
            cut("echo-lane-4");
            say(SODAM, "오빠. 잠깐만요. 저 기침 소리…….");
            say(SODAM, "……혹시 거기 있어?");
            tell("문 안에서 움직이던 소리가 멈췄다.");
            if (sibling) {
                voice("아이", "누나?");
                say(SODAM, "아까는 큰 나무 밑에 있었어?");
                voice("아이", "응. 아저씨들이 창살이 뜯겼다고 빨리 옮겨야 한댔어.");
                cut("echo-lane-5");
                tell("문이 손가락 몇 마디만큼 벌어지다 걸렸다. 노란 소매 아래로 빨간 실팔찌가 보였다.");
                say(SODAM, SURPRISED, "제가 묶어 준 거예요. 맞아요! 제 동생이에요!");
                voice("또 다른 아이", "대답하면 안 된댔잖아!");
            } else {
                voice("아이", "……전 누나 없는데요.");
                say(SODAM, SAD, "미안해. 내 동생인 줄 알았어.");
                voice("다른 아이", "조용히 해. 저 아저씨가 돌아오잖아!");
            }
        } else {
            voice("아이", "밖에 아저씨가 아직 있어요?");
            voice("다른 아이", "쉿. 대답하지 마!");
        }
        think("안에 아이가 몇 명이나 있는 거야?");
        cut("echo-lane-7");
        tell("샛길 끝에서 등불이 다가왔다. 남자의 허리에서 열쇠 꾸러미가 달그락거렸다.");
        ask("남자를 유인하면 아이들에게 시간을 벌어 줄 수 있다. 숨어서 기다리면 남자가 문을 열지도 모른다.");
        option(End.SIGNAL, "골목 반대편에서 남자를 부른다.", together ? "echo-lane-8" : "loan-pier-9",
                together ? "소담과 민우가 골목을 돌아 목소리를 높였다. 남자가 둘을 따라 달려왔다."
                        : "민우가 모퉁이에서 소리쳤다. “이쪽이에요!” 남자가 문에서 멀어졌다.");
        option(End.WAIT, "몸을 숨기고 문이 열리길 기다린다.", "loan-detail-7",
                "달칵. 문이 열리기 직전 남자가 말했다. “먼저 이름부터 확인하자. 부르면 대답해.”");
        late(End.DISCOVERED, "echo-lane-7", "등불이 민우가 숨은 쪽을 훑었다. “거기 누구야?” 남자가 고개를 돌렸다.");
    }
}
