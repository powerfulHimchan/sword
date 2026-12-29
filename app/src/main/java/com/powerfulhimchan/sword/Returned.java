package com.powerfulhimchan.sword;

import java.util.ArrayList;
import java.util.List;
import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;
import static com.powerfulhimchan.sword.OpeningStory.Speaker.*;
import static com.powerfulhimchan.sword.OpeningStory.Expression.*;
import static com.powerfulhimchan.sword.SecondMinu.*;
import static com.powerfulhimchan.sword.BorrowedName.Outcome;
import static com.powerfulhimchan.sword.DoNotAnswer.End;
import static com.powerfulhimchan.sword.Returned.Result22.*;

/** River scene 22. The preceding three scenes retain the evidence and the exact entrance. */
final class Returned {
    enum Trial { NONE, FILE, SLIP }
    enum Grade { NONE, LIGHT, HIDDEN, ERASED, FREE, HELD }
    enum Result22 { NONE, BLOCK, ALERT, OPENED, WATCH, RELAY, SEARCHED, RETURN, PURSUE,
        LOST, TRACE, PROTECT, MOVED, BOY, CHEST, LOCKED, SIGNAL, RELEASE, WARNING,
        REPORT, FOLLOW, CAUGHT, CALL, HIDE, MISSED }
    private final List<Card> pages = new ArrayList<>();
    private final List<List<Card>> tails = List.of(new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
    private List<Card> target = pages;
    private final String[] labels = new String[2];
    private final Result22[] outcomes = new Result22[3];
    private final Beat origin;
    private final Outcome entry;
    private final End last;
    private final boolean found, badge, tied, together;
    private int pos, prompt = -1, trial = -1, depth;
    private Trial kind = Trial.NONE;
    private Grade grade = Grade.NONE;
    private Result22 result = NONE;
    private String art;

    Returned(OpeningStory story, SecondMinu previous) {
        origin = story.beat;
        entry = previous.scene20().outcome();
        last = previous.scene21().end();
        found = previous.scene21().finding() == DoNotAnswer.Finding.RIGHT;
        badge = story.hasGuardBadge();
        tied = origin == LOOP_SPLIT || origin == LOOP_LOST || origin == SKIFF_LATE;
        together = origin == LOOP_LAND || origin == LOOP_WAIT || origin == SHED_RESCUE;
        switch (previous.route) {
            case FORGE -> forge(previous.decision());
            case HUT -> hut();
            case KEY -> workshop(previous.decision());
            case DOCK -> dock(previous.decision(), previous.result() == Result.CAUGHT);
        }
    }

    Card card() { return pages.get(pos); }
    String label(int i) { return labels[i]; }
    Result22 result() { return result; }
    Grade grade() { return grade; }
    Trial trial() { return pos == trial ? kind : Trial.NONE; }
    boolean playing() { return trial() != Trial.NONE; }
    boolean choosing() { return pos == prompt; }
    boolean finished() { return result != NONE && pos == pages.size() - 1; }
    int duration() { return playing() ? (kind == Trial.FILE ? 8000 : 5000) : choosing() ? 5000 : 0; }
    void next() { if (duration() == 0 && !finished()) pos++; }
    void choose(int i) {
        if (!choosing() || i < 0 || i > 2) return;
        result = outcomes[i];
        pages.addAll(tails.get(i));
        pos++;
    }
    boolean rewind() {
        if (result == NONE) return false;
        pages.subList(prompt + 1, pages.size()).clear();
        pos = prompt;
        result = NONE;
        return true;
    }

    static final int LOW = 60, HIGH = 80;
    int depth() { return depth; }
    void rub(int amount) {
        if (playing() && amount > 0) depth = Math.min(100, depth + Math.min(amount, 100));
    }
    void stop() {
        if (!playing()) return;
        if (kind == Trial.FILE) {
            grade = depth < LOW ? Grade.LIGHT : depth > HIGH ? Grade.ERASED : Grade.HIDDEN;
            afterFile();
        } else {
            grade = depth == 100 ? Grade.FREE : Grade.HELD;
            if (grade == Grade.FREE) {
                cut("back-alleys-1");
                tell("남자가 망치를 피하느라 손을 놓쳤다. 민우가 기둥 뒤로 빠져나가며 떨어뜨린 열쇠를 만복이 주웠다.");
            } else {
                cut("back-alleys-3");
                tell("남자가 민우의 팔을 등 뒤로 꺾었다. 다른 남자가 민우의 손에서 열쇠를 빼내 만복에게 건넸다.");
                say(MANBOK, "그만하게. 내가 열 테니까.");
            }
            prisoners(grade == Grade.FREE);
        }
        pos++;
    }

    String save() { return pos + ":" + depth + ":" + grade + ":" + result; }
    boolean restore(String save) {
        String[] f = save.split(":", -1);
        if (f.length != 4) return false;
        int index = Integer.parseInt(f[0]), progress = Integer.parseInt(f[1]);
        Grade recorded = Grade.valueOf(f[2]);
        Result22 ending = Result22.valueOf(f[3]);
        if (progress < 0 || progress > 100 || (progress > 0 && (trial < 0 || index < trial))) return false;
        depth = progress;
        if (recorded != Grade.NONE) {
            if (trial < 0 || index <= trial) return false;
            pos = trial;
            stop();
            if (grade != recorded) return false;
        }
        if (ending != NONE) {
            if (prompt < 0 || index <= prompt) return false;
            pos = prompt;
            for (int i = 0; i < 3; i++) if (outcomes[i] == ending) choose(i);
            if (result != ending) return false;
        }
        if (index < 0 || index >= pages.size()) return false;
        pos = index;
        return true;
    }

    private void cut(String name) { art = name; }
    private void tell(String text) { target.add(new Card(art, NARRATOR, "", NEUTRAL, TextKind.NARRATION, text)); }
    private void say(Speaker who, String text) { say(who, TENSE, text); }
    private void say(Speaker who, Expression face, String text) {
        target.add(new Card(art, who, who.name, face, TextKind.DIALOGUE, text));
    }
    private void voice(String label, String text) {
        target.add(new Card(art, UNKNOWN_VOICE, label, TENSE, TextKind.DIALOGUE, text));
    }
    private void think(String text) { target.add(new Card(art, MINU, "민우 · 속마음", TENSE, TextKind.THOUGHT, text)); }
    private void ask(String text, String a, String b) {
        prompt = pages.size();
        tell(text);
        labels[0] = a;
        labels[1] = b;
    }
    private void branch(int pick, Result22 outcome, String image, String text) {
        outcomes[pick] = outcome;
        target = tails.get(pick);
        cut(image);
        tell(text);
    }

    private void forge(Decision decision) {
        if (decision != Decision.STAIRS) {
            street();
            return;
        }
        if (entry == Outcome.TUNNEL || entry == Outcome.EXPOSED) {
            boolean free = last == End.HIDE || last == End.SIGNAL;
            if (entry == Outcome.TUNNEL) {
                cut(free ? "echo-paths-1" : "echo-paths-7");
                if (last == End.CORNERED) {
                    tell("민우와 서진이 두 손을 들었다. 남자가 민우에게서 열쇠를 빼앗고 수레 뒤편을 가리켰다.");
                    voice("등불을 든 남자", "너희 둘, 저쪽에 가서 서.");
                } else {
                    tell(last == End.SIGNAL ? "만복이 수레 뒤에서 고개를 돌렸다. 민우와 눈이 마주쳤지만 모른 척했다."
                            : "남자가 모퉁이를 돌아 사라졌다. 짐꾼이 바퀴 밑에 나무토막을 받쳤다.");
                    say(SEOJIN, "저 수레, 또 그 문으로 가나 봐요.");
                }
                cut("echo-paths-2");
                tell("바퀴가 돌 틈을 빠져나왔다. 수레가 다시 움직이자 두 사람도 그 뒤를 따라갔다.");
            } else {
                cut("echo-paths-7");
                if (last == End.BROTHER) say(SEOJIN, "동생은 여기 두고 저만 데려가세요.");
                else if (last == End.TRUTH) say(MINU, "어제 동문을 지난 사람이 누군지는 만복 아저씨한테 물어보세요.");
                else tell("쪽문이 열렸다. 남자가 등불로 두 사람의 얼굴을 번갈아 비췄다.");
                voice("등불을 든 남자", "둘 다 데려가. 직접 고르시라지.");
                tell("남자가 민우 손에서 열쇠를 빼앗았다. 두 사람은 등불을 따라 통로 끝까지 걸었다.");
            }
            cut("echo-arch-2");
            tell("큰 문 앞에서 짐꾼들이 짐을 내렸다. 작업대 쪽으로 가던 만복이 두 사람을 알아봤다.");
            voice("짐꾼", "이제 안에 있는 사람들 차례야. 수레 돌려 놔.");
            if (!free) say(MANBOK, "애들은 놔두고 그 열쇠를 이리 주게. 내가 마저 손볼 테니.");
            else tell("서진이 기둥 뒤에 숨었다. 민우가 빈 수레 뒤에 몸을 낮추고 서진에게 받은 열쇠를 만복의 발치로 밀었다.");
            prisoners(free);
            return;
        }
        if (last == End.WARN) {
            cut("back-alleys-1");
            tell("망치가 발치로 굴러왔다. 민우가 열쇠를 쥔 채 어깨를 비틀었다.");
            kind = Trial.SLIP;
            trial = pages.size();
            tell("5초 안에 좌우로 번갈아 밀어 손을 뿌리치세요.");
            return;
        }
        if (last == End.RECOGNIZED) {
            cut("back-alleys-3");
            voice("낯익은 목소리", "대장장이 제자는 밖에 있어야지. 누가 데려왔어?");
            voice("등불을 든 남자", "민우를 불렀더니 이 녀석이 나왔습니다.");
            voice("낯익은 목소리", "기둥 옆에 세워 둬. 열쇠는 대장장이한테 주고.");
            tell("남자가 만복에게 열쇠를 넘기고 민우의 팔을 붙잡아 기둥 쪽으로 끌고 갔다.");
            prisoners(false);
            return;
        }
        cut("back-forge-1");
        tell("만복이 민우에게서 건네받은 열쇠를 작업대 위에 놓고 살폈다. 등불을 든 남자가 그 뒤에 버티고 섰다.");
        cut("back-forge-2");
        tell("민우가 손을 살짝 폈다. 작은 쇳조각에 꽃잎 무늬와 글자 한 획이 남아 있었다.");
        think("이게 뭐지? 어디서 본 것 같은데…….");
        if (badge) think("철용 아저씨 장식이랑 똑같은 무늬야. 이것도 경비대원 건가?");
        else think("저기 걸린 깃발이랑 같은 무늬네.");
        say(MANBOK, "민우야. 거기 떨어진 줄 좀 주워다 주겠니?");
        say(MINU, "아, 네!");
        cut("back-forge-3");
        tell("민우가 쇳조각을 주머니에 넣고 작업대 밑에서 줄을 주웠다.");
        cut("back-forge-4");
        tell("만복이 줄을 받으며 민우의 귓가에 속삭였다.");
        say(MANBOK, "내가 여기 왔을 때 저 안에 갇힌 사람이 문 밑으로 밀어 준 거야.");
        say(MINU, SURPRISED, "……네?");
        voice("등불을 든 남자", "무슨 얘기를 그렇게 하십니까?");
        say(MANBOK, "이 녀석이 줄을 잘못 가져왔잖나.");
        prisoners(true);
    }

    private void prisoners(boolean loose) {
        cut("back-forge-5");
        boolean escorted = entry == Outcome.EXPOSED || last == End.CORNERED;
        tell(escorted ? "남자가 만복에게 열쇠를 건네고 민우의 팔을 붙들었다. 만복이 톱니를 다듬기 시작하자 문 밑으로 손끝이 보였다."
                : entry == Outcome.TUNNEL ? "만복이 연장을 줍는 척하며 열쇠를 집어 들었다. 톱니를 다듬는 사이 문 밑으로 손끝이 보였다."
                : "만복이 줄로 열쇠의 톱니를 다듬기 시작했다. 줄질이 잠시 멎은 사이 문 아래로 손끝이 내비쳤다.");
        voice("문 안쪽의 목소리", "……대장님은?");
        think("대장님?");
        voice("문 안쪽의 목소리", "형서 대장님께 알려 줘야 하는데…….");
        voice("문 안쪽의 목소리", "동문에 있는 놈들…… 우리 대원들이 아니야.");
        think("설마 안에 갇힌 사람들이 진짜 경비대원들인가?");
        cut("back-forge-6");
        tell(entry == Outcome.TUNNEL || entry == Outcome.EXPOSED ? "경비대 차림의 남자들이 짐을 내린 수레를 문 앞으로 돌려세웠다."
                : "통로 저편에서 경비대 차림의 남자들이 빈 수레를 끌고 왔다.");
        voice("경비대 차림의 남자", "아직도 못 열었어?");
        voice("등불을 든 남자", "거의 다 됐습니다.");
        voice("경비대 차림의 남자", "서둘러. 날 밝기 전에 저 안에 있는 놈들부터 옮겨야 해.");
        cut("back-forge-7");
        say(MANBOK, "……다 됐네.");
        tell("줄질 소리가 멎었다. 만복과 민우의 눈이 마주쳤다.");
        if (loose) {
            tell("남자들이 열쇠를 받으러 갔다. 빈 수레가 민우 옆에 멈췄다. 한쪽 바퀴가 배수로 턱에 걸쳐 있었다.");
            ask("수레를 밀면 곧바로 붙잡힐 수 있다. 먼저 소리치면 수레를 막을 기회를 놓친다.",
                    "빈 수레를 옆으로 넘어뜨려 길을 막는다.", "문 안쪽에 상황을 알린다.");
            branch(0, BLOCK, "back-forge-8", "민우가 수레 옆틀을 힘껏 밀었다. 바퀴가 턱 아래로 빠지며 수레가 통로를 가로막았다.");
            voice("짐꾼", "이놈 잡아! 수레부터 일으켜!");
            tell("뒤에서 팔이 잡혔다. 그사이 만복이 문 앞까지 다가갔다.");
        } else {
            ask("팔이 붙잡혀 있다. 넘어지는 척하면 감시자를 붙들 수 있지만 안에 경고할 기회를 놓친다.",
                    "몸을 낮춰 감시자의 발을 묶어 둔다.", "문 안쪽에 상황을 알린다.");
            branch(0, BLOCK, "back-alleys-3", "민우가 무릎을 꺾자 남자가 휘청이며 수레 앞을 막았다. 만복이 열쇠를 거뒀다.");
        }
        branch(1, ALERT, "echo-vault-4", "남자가 만복의 손에서 열쇠를 낚아챘다.");
        say(MINU, "밖에 수레가 있어요! 문 열리면 양옆으로 흩어지세요!");
        voice("문 안쪽의 목소리", "들었지? 둘씩 갈라져!");
        branch(2, OPENED, "back-forge-9", "찰칵. 남자가 자물쇠를 벗기고 문을 당겼다. 겉옷을 빼앗긴 대원들이 한 명씩 끌려 나왔다.");
    }

    private void street() {
        boolean captain = origin == LANE_REPORT || origin == REPORT_GO || origin == THREAD_BLOCK;
        if (entry == Outcome.TRACE_CART) {
            cut(last == End.SHADOW ? "loan-road-2" : "loan-road-9");
            if (last == End.MISSED) {
                say(MINU, "대장간에서 왔어요. 방금 그 수레가 어디로 가나 해서요.");
                say(WATCHMAN, "저기 또 한 대 오는군. 네가 본 것도 저런 수레였냐?");
            } else if (last == End.SHADOW) {
                tell("돌담 아래 샛길에서 수레가 한 대 더 올라왔다. 민우는 두 번째 수레를 따라 동문으로 되돌아갔다.");
            } else {
                voice("수레에서 내린 남자", "예. 먼저 온 사람들하고 같이 들어가겠습니다.");
                say(WATCHMAN, "잠깐. 뒤에 오는 수레도 너희 거냐?");
            }
            cut("back-other-8");
            tell("뒤이어 온 수레가 문지기 앞에 멈춰 섰다. 문지기가 덮개 밑으로 등불을 들이밀었다. 수레 안에서 쉰 목소리가 터져 나왔다.");
            voice("수레 안의 남자", "나야! 아까 같이 보초 섰잖아!");
            voice("수레를 끌던 남자", "열이 심해서 헛소리를 합니다. 비켜 주시죠.");
            ask("문지기가 망설인다. 신분을 확인해 달라고 나서면 몰래 수레를 따라갈 기회를 잃는다.",
                    "어디서 교대했는지 물어보라고 한다.", "뒤로 물러나 수레가 향하는 곳을 살핀다.");
            branch(0, REPORT, "back-other-8", "문지기가 수레를 막아섰다. “오늘 낮에 우린 어디서 교대했지?”");
            branch(1, FOLLOW, "loan-road-2", "수레가 동문을 지나 강 쪽으로 꺾였다. 민우는 불이 꺼진 집들을 따라 걸었다.");
            branch(2, MISSED, "loan-road-9", "문 안쪽에서 뿔피리가 울렸다. 문지기가 돌아본 사이 수레가 어둠 속으로 사라졌다.");
            return;
        }
        boolean grabbed = entry == Outcome.ANSWER || entry == Outcome.SILENT || entry == Outcome.TAKEN;
        if (grabbed && last == End.CALL && captain) {
            cut("loan-road-7");
            tell("형서가 뒷문으로 달려왔다. 대원이 민우를 놓고 골목으로 달아났다.");
            say(HYEONGSEO, "괜찮아? 안에 누가 있어?");
            say(MINU, "만복 아저씨를 봤어요. 선반 뒤에 지하로 내려가는 계단이 있어요.");
        } else if (grabbed) {
            cut("smith-stairs");
            tell(last == End.SILENT ? "선반 뒤에서 아이의 목소리가 다시 들렸다." : "남자가 민우를 선반 뒤 계단으로 밀어 넣었다.");
            voice("아래층의 아이", "아저씨, 문 안에 있는 분들이 대장님 좀 불러 달래요.");
            voice("남자", "네가 그걸 어떻게 알아? 누가 가까이 가랬어?");
            ask("남자가 계단 아래를 내려다본다. 아이를 감싸면 함께 끌려가고, 위로 뛰면 아이를 남겨 둬야 한다.",
                    "내가 물어보라고 했다고 말한다.", "남자의 손을 뿌리치고 위층으로 뛴다.");
            branch(0, PROTECT, "loan-cellar-9", "“제가 시켰어요.” 등불이 민우에게 향했다. 아이가 작업대 뒤로 물러났다.");
            branch(1, FOLLOW, "smith-stairs", "민우가 난간을 짚고 한 계단을 뛰어올랐다. 맞은편 창호지 너머에 그림자가 비쳤다.");
            branch(2, CAUGHT, "loan-cellar-7", "남자가 민우를 먼저 내려보냈다. 계단 끝에서 쇠를 두드리는 소리가 났다.");
            return;
        } else {
            cut(last == End.WAIT ? "echo-back-door" : "smith-wall");
            tell(switch (last) {
                case WAIT -> "종이를 품에 넣은 남자가 골목으로 나갔다. 문이 닫히기 직전 안쪽에서 고함이 터졌다.";
                case SHADOW -> "선반이 멎었다. 벌어진 창틈으로 지하에서 올라온 남자의 목소리가 들렸다.";
                default -> "민우가 뒷문 가까이 다가갔다. 빗장 너머에서 누군가 거칠게 숨을 몰아쉬었다.";
            });
        }
        voice("대장간 안의 남자", "안에 가둔 동문 경비대원 하나가 문 밑으로 장식을 빼돌렸어. 대장장이부터 뒤져 봐.");
        think("동문을 지키던 사람을 왜 가둬 둔 거지?");
        boolean near = captain && (grabbed || entry == Outcome.ALERT);
        ask("안에서 다시 선반이 움직인다. 지금 문을 두드리면 안에 있는 사람들도 이쪽을 경계한다.",
                near ? "형서에게 뒷문을 두드리라는 신호를 보낸다." : "문을 두드려 안쪽의 시선을 끈다.", "창틈으로 지하 계단을 지켜본다.");
        branch(0, CALL, "loan-detail-7", near ? "형서가 문을 세게 두드렸다. “경비대장이다. 문 열어!”" : "민우가 문을 두드렸다. 안쪽에서 발소리가 다가왔다.");
        branch(1, WATCH, "smith-stairs", "선반 틈으로 묶인 두 손이 보였다. 한쪽 팔에 경비대원들이 쓰는 팔 보호대가 남아 있었다.");
        branch(2, MISSED, "smith-wall", "선반이 계단을 가리고 창문 안쪽으로 천이 내려왔다.");
    }

    private void hut() {
        boolean friend = origin == THREAD_UP || origin == SCRAP_RESCUE;
        boolean boatman = origin == BEACON_HILL || origin == BEACON_TREEWAY;
        boolean rescued = entry == Outcome.RESCUE || entry == Outcome.LISTEN || entry == Outcome.PURSUED;
        if (rescued && last == End.BRIDGE && friend) {
            cut("back-bridge-1");
            say(MINU, "두 명이요. 조금 전까지 쫓아오고 있었어요.");
            tell("철용이 둘을 등 뒤로 물리고 숲을 살폈다.");
            say(CHEOLYONG, "다친 데는?");
            say(MINU, "저는 괜찮아요. 그런데 이 아이가…….");
            cut("back-bridge-2");
            tell("철용이 아이 앞에 한쪽 무릎을 꿇었다.");
            say(CHEOLYONG, "네가 소담이 동생이니?");
            voice("아이", "네. 아저씨도 우리 누나를 아세요?");
            say(MINU, HAPPY, "이 아저씨랑 같이 널 찾으러 왔어.");
            voice("아이", "누나 어디 있어요?");
            say(CHEOLYONG, NEUTRAL, origin == THREAD_UP ? "재이랑 같이 있어. 널 많이 걱정하더라." : "이웃 어른이 돌봐 주고 있어. 널 많이 걱정하더라.");
            voice("아이", "저…… 누나한테 가도 돼요?");
            say(CHEOLYONG, HAPPY, "그럼. 당연하지.");
            cut("back-bridge-3");
            tell("아이가 철용의 옷자락을 꼭 잡았다.");
            voice("아이", "그런데 누나가 저를 못 알아보면 어떡해요?");
            say(MINU, "왜 그런 생각을 해?");
            voice("아이", "아까 저랑 똑같은 옷을 입은 애가 있었어요.");
            voice("아이", "아저씨들이 그 애한테도 빨간 실을 묶어 줬어요.");
            say(CHEOLYONG, "너를 데려온 사람들이?");
            voice("아이", "네. 그리고 우리 누나 이름도 알려 줬어요.");
            cut("back-bridge-4");
            tell("다리 건너 마을 쪽에서 등불 하나가 다가왔다. 주민이 숨을 헐떡이며 멈춰 섰다.");
            voice("주민", "철용 씨! 여기 계셨군요!");
            say(CHEOLYONG, "무슨 일입니까?");
            voice("주민", "그 여자애 있잖아요. 동생 찾고 있던 애요.");
            say(CHEOLYONG, "소담이요?");
            cut("back-bridge-5");
            voice("주민", "예. 이제 그만 찾으셔도 될 것 같아서요.");
            say(CHEOLYONG, SURPRISED, "……예?");
            voice("주민", "방금 경비대원들이 동생을 데리고 왔습니다.");
            tell("주민이 철용 뒤에 서 있던 아이를 발견하고 말을 멈췄다.");
            voice("주민", "그런데 그 아이는……?");
            cut("back-bridge-6");
            think("그 애를 벌써 소담이한테 데려갔다고?");
            voice("아이", "형…….");
            voice("아이", "그럼 저는 이제 어떡해요?");
            cut("back-bridge-7");
            tell("숲의 등불 두 개가 갈라졌다. 하나는 강가로 내려가고 다른 하나는 숲 안쪽으로 사라졌다.");
            say(CHEOLYONG, "저놈들이 우리한테서 도망치는군.");
            say(MINU, "소담이한테 빨리 알려야 하는 거 아니에요?");
            say(CHEOLYONG, "그래. 그런데 저놈들을 놓치면 다른 아이들을 어디로 데려갔는지 알 수 없어.");
            say(CHEOLYONG, "내가 이 아이를 데리고 돌아갈게. 넌 어떻게 할래?");
            ask("강가의 등불이 나무에 가려지기 시작했다.", "철용과 함께 소담에게 돌아간다.", "철용에게 아이를 맡기고 강가로 내려간 남자를 쫓는다.");
            branch(0, RETURN, "back-other-1", "일행은 주민을 따라 마을로 돌아갔다. 집 앞에서 노란 저고리를 입은 아이가 돌아봤다.");
            cut("back-other-2");
            say(SODAM, "……잠깐만요.");
            say(SODAM, "얘들아, 둘 다 이쪽 좀 봐 줄래?");
            branch(1, PURSUE, "back-bridge-8", "민우가 숲 쪽으로 되짚어 내려갔다. 남자가 물가에서 등불을 세 번 흔들었다.");
            cut("back-alleys-8");
            tell("나뭇가지 너머로 아이들을 태운 배가 물가를 떠났다.");
            branch(2, LOST, "back-other-1", "등불이 완전히 사라졌다. 뒤늦게 마을로 돌아오니 소담이 있던 집 앞에서 고성이 오갔다.");
            return;
        }
        if (rescued && last == End.RIVER && !boatman) {
            cut("echo-finish-8");
            tell("민우가 말뚝에 매인 줄을 당겨 빈 배를 물가에 바짝 붙였다. 앉는 널빤지 밑에 천 꾸러미가 있었다.");
            cut("back-bridge-9");
            tell("매듭을 풀자 작은 노란 저고리 두 벌과 빨간 실팔찌 여러 개가 나왔다.");
            say(MINU, "이 옷…… 네가 입고 있는 거랑 똑같잖아.");
            voice("아이", "저 아저씨들이 똑같은 옷을 나눠 줬어요.");
            say(MINU, "다른 아이들한테도?");
            voice("아이", "네. 우리 누나 이름도 알려 줬어요.");
            cut("back-other-3");
            think("이름만 바꿔서 데려가는 게 아니었어.");
        } else if (entry == Outcome.REFUGE && last == End.HELP && boatman) {
            cut("echo-depart");
            tell("배가 굽이를 돌자 뒤따라오던 등불이 잠깐 가려졌다.");
            say(BOATMAN, "갈대밭으로 붙으면 저 배를 따돌릴 수 있네.");
            voice("아이", "형, 저 배에 저랑 똑같이 입은 애가 있어요.");
            ask("갈대밭으로 들어가면 저 배를 놓친다. 물길에 남으면 따라잡힐 수 있다.", "갈대밭으로 숨는다.", "거리를 두고 저 배를 살핀다.");
            branch(0, HIDE, "echo-depart", "뱃사공이 노를 거뒀다. 갈대 사이로 작은 목소리가 들렸다. “이 팔찌 꼭 차야 돼요?”");
            branch(1, TRACE, "back-alleys-8", "아이들이 앉은 배에서 한 남자가 노란 저고리를 나눠 주고 있었다.");
            branch(2, CAUGHT, "river-boat", "두 배 사이가 좁혀졌다. “거기! 아이를 어디로 데려가나?”");
            return;
        } else if (!rescued && entry != Outcome.REFUGE) {
            boolean hut = entry == Outcome.LIST || entry == Outcome.LOCKED;
            cut(hut ? "loan-shack-1" : last == End.RIVER ? "river-boat" : "hut-tree");
            tell(hut ? "민우가 처마 밑으로 몸을 피했다. 안에서 아이를 다그치는 소리가 났다."
                    : "강둑을 따라 움직이던 민우가 멈춰 섰다. 숲에서 남자 둘이 말다툼을 하고 있었다.");
            voice("남자", "노란 옷 입힌 애는 벌써 보냈잖아. 얘는 왜 남겨 뒀어?");
            voice("다른 남자", "누나가 못 알아보면 이 녀석이 또 필요할 거 아냐.");
            if (entry == Outcome.LIST) think("명단에 적힌 이름도 진짜인지 알 수 없겠어.");
            ask("둘이 흩어지기 시작했다. 남자를 따라가면 아이가 있는 곳을 지킬 수 없다.", "아이의 목소리가 난 쪽에 남는다.", "물가로 가는 남자를 따라간다.");
            branch(0, WATCH, hut ? "loan-shack-1" : "hut-tree", "발소리가 멎자 아이가 작게 누나를 불렀다. “소담이 누나…….”");
            branch(1, TRACE, "back-bridge-8", "남자가 강가로 내려가 작은 나룻배를 향해 손을 흔들었다.");
            branch(2, LOST, "hut-tree", "비가 거세졌다. 발소리도 목소리도 더는 들리지 않았다.");
            return;
        } else {
            if (last == End.HELP) {
                cut(friend ? "echo-lift" : "echo-passerby");
                tell(friend ? "민우가 길을 막자 철용이 아이를 안고 마을 쪽으로 걸음을 재촉했다."
                        : "행인이 아이의 손을 잡고 물러났다. 뒤따라온 남자들이 서로 눈치를 봤다.");
                voice("뒤쫓던 남자", "됐어. 같은 옷 입힌 애가 먼저 도착했을 거야.");
                ask("남자들이 물가로 내려간다. 따라가면 아이를 맡은 일행과 멀어진다.", "아이를 맡은 일행에게 알린다.", "남자들의 뒤를 밟는다.");
                branch(0, RELAY, friend ? "echo-lift" : "echo-passerby", "민우가 일행을 따라잡았다. “잠깐만요! 같은 옷을 입힌 애가 또 있대요.”");
                branch(1, PURSUE, "back-bridge-8", "숲 너머에서 남자가 뱃줄을 푸는 소리가 났다.");
                branch(2, LOST, "hut-tree", "남자들이 갈라졌다. 민우는 아이가 간 쪽으로 돌아섰다.");
                return;
            }
            if (last == End.BRIDGE) {
                cut("echo-finish-7");
                tell("다리 건너에서 사람들이 다가왔다. 민우와 아이는 왔던 길로 물러나 수풀에 숨었다.");
            } else if (last == End.RIVER) {
                cut("echo-boatman");
                say(BOATMAN, "저 배에서 내린 애도 노란 옷을 입었어. 누가 오는군. 나무 뒤로 숨게.");
            } else if (last == End.BLOCKED) {
                cut("echo-woods-5");
                tell(boatman ? "뱃사공이 배에 앉아 있던 아이를 민우에게 안겨 줬다. 두 사람은 강둑 아래 몸을 숨겼다."
                        : friend ? "철용이 아이를 내려놓고 길목을 막아섰다. 민우는 아이와 함께 난간 끝을 지나 수풀에 숨었다."
                        : "행인이 두 남자를 막아선 사이 민우와 아이가 비탈 아래로 몸을 낮췄다.");
            }
            cut("back-other-5");
            voice("아이", "형. 저 아저씨들이 저랑 같은 옷을 다른 애한테 입혔어요. 팔찌도요.");
            say(MINU, "그 애한테도 누나 이름을 알려 줬어?");
            voice("아이", "네. 어떻게 아셨어요?");
        }
        cut("echo-woods-8");
        tell("물가에서 휘파람이 울렸다. 강둑을 따라 마을 쪽으로 이어진 길에 등불이 비쳤다.");
        ask("마을로 가려면 등불을 지나쳐야 한다. 여기 숨으면 아이를 데려다주는 게 늦어진다.",
                "아이와 함께 마을 길로 간다.", "아이와 몸을 숨기고 물가를 지켜본다.");
        branch(0, RETURN, "loan-shack-7", "둘은 나무 사이를 돌아 마을 쪽으로 뛰었다. 앞에서 누군가 외쳤다. “그 애는 이미 찾았다니까!”");
        branch(1, TRACE, "back-alleys-8", "바위 뒤에서 내다보니 아이들을 태운 배가 강 아래로 내려가고 있었다.");
        branch(2, CAUGHT, "back-other-5", "등불이 둘의 발밑을 비췄다. “옷을 갈아입힐 애가 또 있네.”");
    }

    private void workshop(Decision previous) {
        if (previous == Decision.ESCAPE) {
            boolean held = entry == Outcome.CAUGHT || last == End.DISCOVERED;
            boolean separated = last == End.SEIZED;
            cut(separated ? "loan-shop-8" : last == End.TRACK ? "loan-detail-7" : held ? "echo-lane-7" : "loan-pier-4");
            tell(switch (last) {
                case CALL -> "남자가 소매를 움켜쥐고 수레 쪽으로 둘을 몰았다.";
                case SILENT -> "수레 안에서 나무패끼리 부딪치는 소리가 났다.";
                case SEIZED -> "대원이 여자아이를 데려갔다. 민우는 수레 뒤에 혼자 남았다.";
                case TRACK -> "문틈으로 나무패 하나가 미끄러져 나왔다.";
                case DISCOVERED -> "등불을 든 남자가 두 사람을 골목 끝으로 몰았다.";
                default -> "나무통 곁을 지나던 짐꾼이 수레를 세웠다.";
            });
            voice("짐꾼", "나무패부터 걷어. 벌써 쓴 이름은 따로 빼 놓고.");
            if (!separated) say(RIVER_GIRL, "오빠, 저 안에 누가 있는지 봐야겠어요.");
            ask(held ? "짐꾼이 골목 문을 연다. 아이들을 부르면 나무패를 어디로 가져가는지 놓칠 수 있다."
                    : "짐꾼이 골목 문을 연다. 안을 들여다보면 짐꾼에게 얼굴을 보이게 된다.",
                    held ? "문 안쪽 아이들에게 말을 건다." : "열린 문 안을 살핀다.", "나무패를 챙기는 사람을 살핀다.");
            branch(0, BOY, "back-other-6", held ? "“너희도 이름을 받았어?” 줄 맨 앞의 아이가 다급히 고개를 저었다. “오빠, 여기선 이름 말하면 안 돼요.”"
                    : "줄 맨 앞에 선 아이가 민우와 눈이 마주치자 입술에 손가락을 댔다. “오빠, 여기선 이름 말하면 안 돼요.”");
            branch(1, TRACE, "echo-lane-7", "남자가 패를 주머니에 넣었다. “다음엔 동문 대장간 애가 먼저야.”");
            branch(2, MOVED, "loan-detail-7", "문이 닫혔다. 안쪽에서 바퀴가 덜컹거렸다.");
            return;
        }
        if (entry != Outcome.SOUND_KEY) {
            boolean outside = entry == Outcome.WEAK_KEY && last == End.ESCAPE;
            boolean girl = previous != Decision.TIMEOUT || origin == RUSE_GUARD;
            if (outside) {
                cut(girl ? "echo-lane-8" : "loan-road-5");
                tell("민우가 작업장 모퉁이에서 멈췄다. 선착장 쪽 길목에 등불이 늘어섰다.");
                if (girl) say(RIVER_GIRL, "오빠, 뒤쪽으로 돌아가 봐요.");
                cut("back-other-9");
                voice("작업장 안의 남자", "검에 새긴 이름부터 지워. 나머지는 배에 실어.");
                ask("뒷문에서 말소리가 들린다. 발판을 건너면 추격을 피할 수 있지만 작업장 안을 볼 수 없다.",
                        "뒷문 틈으로 들여다본다.", "발판을 따라 선착장으로 간다.");
                branch(0, WATCH, "back-bench-8", "남자가 검을 등불에 비춰 보고 있었다. “아직 보여. 다시 갈아.”");
                branch(1, FOLLOW, "echo-landing-1", "발판 끝에 닿자 짐꾼들이 배에 상자를 하나씩 싣는 모습이 보였다.");
                branch(2, CAUGHT, "echo-lane-7", "등불 하나가 모퉁이를 돌아왔다. “여기 있다!”");
                return;
            }
            cut(last == End.ESCAPE && entry != Outcome.STAY ? "echo-pilings" : "back-alleys-6");
            tell(switch (last) {
                case ESCAPE -> entry == Outcome.STAY ? "아이가 나간 문이 닫혔다. 남자가 민우의 앞을 막아섰다." : "발판 밑에서 사람 그림자가 움직였다. 민우가 널빤지를 제자리에 밀어 넣었다.";
                case PROTECT -> girl ? "문이 닫혔다. 아이의 발소리가 멀어졌다." : "민우가 예비 열쇠를 찾는 척 작업대 쪽으로 돌아섰다.";
                case WAIT -> "문고리가 멎었다. 문밖에 있던 남자가 목소리를 낮췄다.";
                case BLOCKED -> "화로 뒤에서 널빤지를 두드리는 소리가 났다.";
                default -> "안쪽에서 빗장이 걸렸다. 남자가 부러진 열쇠를 작업대 위에 내려놓았다.";
            });
            voice("남자의 동료", "열쇠는 됐고, 검은 어쩔 겁니까?");
            voice("남자", "이름 갈아낸 것부터 배에 실어.");
            think("검에 새겨진 이름을 왜 지우지?");
            ask("발소리가 문 앞에 멎었다. 작업대로 가면 문밖의 이야기는 더 들을 수 없다.",
                    "작업대 위의 쇳가루를 확인한다.", "문 가까이에서 다음 말을 듣는다.");
            branch(0, TRACE, "back-shop-6", "놋쇠 조각 하나에 꽃잎 반쪽이 남아 있었다. 누군가 장식을 갈아냈다.");
            branch(1, WATCH, "back-alleys-6", "“여섯 자루는 교대하러 갈 때 챙겨. 나머진 강 건너로 보내.”");
            branch(2, LOCKED, "back-alleys-6", "문 앞에 선 남자가 말했다. “아무도 못 나가게 해.”");
            return;
        }

        if (last == End.DENY) {
            cut("echo-paper");
            tell("민우가 칼집 안쪽에 끼인 종이를 조심스럽게 꺼냈다. 여러 번 접은 작은 쪽지였다.");
            cut("back-alleys-4");
            tell("‘아버지. 오늘은 꼭 일찍 돌아오세요. 어머니랑 같이 기다릴게요.’");
            think("이 검의 주인은 지금 어디에 있는 거지?");
            say(RIVER_MAN, "종이는 거기 두고, 검을 좀 봐.");
        } else if (last == End.SUSPECT) {
            cut("echo-chest-6");
            voice("남자의 동료", "시간이 없습니다. 직접 다 하시려고요?");
            tell("남자가 한숨을 쉬고 다시 검을 꺼내 작업대에 놓았다.");
            say(RIVER_MAN, "시키는 일만 해. 주인이 누군지는 묻지 말고.");
        } else {
            cut("back-shop-1");
            say(MINU, "그럼 원래 주인은 누구예요?");
            say(RIVER_MAN, "그걸 알아야 고칠 수 있어?");
            say(MINU, "쓰시던 분한테 어디가 불편했는지 여쭤보려고요.");
            say(RIVER_MAN, "경비대 놈이 쓰던 거야.");
        }
        cut("back-alleys-5");
        say(MINU, "그런데 어디가 망가졌어요?");
        say(RIVER_MAN, "손잡이 바로 위쪽에 꽃무늬가 보이지?");
        cut("back-bench-2");
        say(MINU, "네.");
        say(RIVER_MAN, "그거 좀 지워 줘.");
        say(MINU, SURPRISED, "여긴 수리할 필요가 없는데요.");
        say(RIVER_MAN, "그러니까 지워 달라고.");
        say(MINU, "여기 새겨진 이름도요?");
        say(RIVER_MAN, "그래. 그것도.");
        if (badge) think("철용 아저씨 장식도 이름이 지워져 있었어.");
        think("원래 누구 물건이었는지 모르게 하려는 거야?");
        cut("back-shop-3");
        voice("남자의 동료", "나머지도 다 가져왔습니다.");
        say(RIVER_MAN, "이쪽에 내려놔.");
        tell("두 사람이 긴 상자를 작업대 옆에 내려놓았다. 한 사람이 걸쇠를 풀고 뚜껑을 들었다.");
        cut("back-bench-1");
        say(MINU, SURPRISED, "이것들도 전부요?");
        say(RIVER_MAN, "할 수 있지?");
        if (found) {
            think("인계 기록엔 검 열두 자루에 경비대 옷 여섯 벌이라고 적혀 있었어.");
            think("그런데 검은 왜 두 배나 필요한 거지?");
        }
        voice("남자의 동료", "여섯 자루만 먼저 주시면 됩니다. 나머지는 배에 실을 거니까요.");
        say(MINU, "……배에 실어요?");
        cut("back-shop-1");
        say(RIVER_MAN, ANGRY, "쓸데없는 소리는 하지 말고 나가 있어.");
        tell("동료들이 나갔다. 남자가 문가로 가자 민우는 검을 작업대에 고정하고 줄을 집었다.");
        cut("back-bench-4");
        think("겉으로만 지워진 것처럼 보이게 할 수 있을까?");
        tell("좌우로 문질러 깊이를 조절하세요. 초록 구간에서 멈추고 ‘줄질 마치기’를 누르세요. 너무 깊이 갈면 이름이 사라집니다.");
        kind = Trial.FILE;
        trial = pages.size();
        tell("8초 안에 얕은 흔적만 남기세요. 시간이 끝나도 그때의 깊이로 판정합니다.");
    }

    private void afterFile() {
        if (grade == Grade.HIDDEN) {
            cut("back-bench-5");
            think("이 정도면 멀리선 안 보일 거야. 나중에 비스듬히 빛을 비추면 읽을 수 있어.");
        } else if (grade == Grade.ERASED) {
            cut("back-bench-6");
            tell("마지막 획이 쇳가루와 함께 떨어져 나갔다.");
            think("……이제 알아볼 수 없겠어.");
        } else {
            cut("back-bench-8");
            say(RIVER_MAN, ANGRY, "아직 이름이 보이잖아. 비켜 봐. 내가 직접 확인할 테니까.");
            tell("남자가 등불을 가지러 문가로 향했다.");
        }
        cut("back-bench-7");
        tell("뒤편에서 무거운 물건을 끄는 소리가 났다. 뒤이어 아이의 울음소리가 들렸다.");
        voice("아이의 목소리", "저, 이름 다 외웠어요! 진짜예요!");
        voice("문 너머의 남자", "그러면 다시 말해 봐.");
        voice("아이의 목소리", "저는…… 동문 대장간에서 일하는…….");
        tell("민우가 줄을 쥔 손에 힘을 줬다.");
        voice("아이의 목소리", "민우예요.");
        tell("앞문에서 누군가 남자를 불렀다. 남자가 문밖으로 한 걸음 나갔다. 민우는 줄을 내려놓았다.");
        ask("뒷문까지 가면 상자를 뒤질 시간이 없다. 상자를 살피면 그사이 아이를 데려갈지 모른다.",
                "뒷문으로 가서 아이를 확인한다.", "검이 담긴 상자를 조사한다.");
        branch(0, BOY, "back-shop-8", "살짝 열린 뒷문 너머에서 아이와 눈이 마주쳤다.");
        voice("아이", "형도…… 그 이름 쓰라고 했어요?");
        branch(1, CHEST, "back-shop-9", "검을 몇 자루 옆으로 밀자 빗과 주머니, 낡은 편지들이 드러났다. 주머니마다 다른 이름이 수놓여 있었다.");
        if (grade == Grade.HIDDEN) think("비스듬히 비춰 보면 내가 손본 검에 남은 이름이랑 대조해 볼 수 있겠어.");
        branch(2, LOCKED, "back-alleys-6", "남자가 돌아와 뒷문에 빗장을 걸었다. “이제 검에만 신경 써.”");
    }
    private void dock(Decision decision, boolean caught) {
        if (caught && decision == Decision.TIMEOUT) {
            cut(last == End.CALL ? "back-alleys-9" : "echo-seated");
            if (last == End.CALL) {
                voice("강가의 주민", "이봐요! 그 아이 손은 왜 묶었소?");
                say(WATCHMAN, "도둑을 잡아가는 길이오. 어서 들어가시오!");
                tell("주민이 옆집 문을 두드렸다. 담 너머로 등불이 하나 더 켜졌다.");
            } else {
                tell("돌계단의 불이 꺼졌다. 뱃사공이 노를 저어 물가로 다가갔다.");
                voice("뱃사공", "어느 집이오?");
                say(WATCHMAN, "대장간 뒤에 불 켜진 곳 보이지? 거기야.");
            }
            cut("echo-seated");
            tell("물가에서 등불 두 개가 나란히 움직였다. 대원이 민우의 입을 막으려고 손을 뻗었다.");
            ask("대원이 입을 막기 전에 한마디만 외칠 수 있다.", "내 이름과 일하는 곳을 외친다.", "다른 아이들도 잡혀 있다고 외친다.");
            branch(0, CALL, "back-alleys-9", "“동문 대장간 민우예요!” 물가에서 누군가 그 이름을 따라 외쳤다.");
            branch(1, SIGNAL, "echo-seated", "“다른 아이들도 잡혀 있어요!” 뱃사공이 노를 멈췄다. “다른 아이들이라니?”");
            branch(2, MISSED, "echo-lane-9", "대원이 민우의 입을 막았다. 배가 갈대 사이로 들어갔다.");
            return;
        }
        if (entry != Outcome.FOLLOW_BOAT) {
            if (last == End.TRACK) {
                cut("back-alleys-8");
                tell("등불을 흔들던 남자가 물러났다. 배가 돌계단에 닿기도 전에 아이들이 자리에서 일어섰다.");
                voice("남자", "앉아 있어! 이름 부른 애만 내려.");
                voice("배 위의 아이", "어느 이름이요? 아까 받은 거요?");
                ask("남자가 아이들을 데리러 내려간다. 물가로 나서면 뒤따르는 이들에게 모습이 드러난다.",
                        "가까이 가서 아이들이 불리는 이름을 듣는다.", "길목에 숨어 아이들을 어디로 데려가는지 본다.");
                branch(0, TRACE, "back-alleys-8", "남자가 ‘민우’를 두 번 불렀다. 두 번째에야 한 아이가 대답했다.");
                branch(1, FOLLOW, "loan-pier-9", "아이들이 모퉁이를 돌았다. 앞서가던 남자가 초소 쪽을 가리켰다.");
                branch(2, LOST, "river-boat", "아이들을 내린 배가 다시 강 한가운데로 나갔다. 남자들은 이미 골목을 돌아갔다.");
                return;
            }
            cut(together ? "back-alleys-7" : "loan-pier-9");
            if (last == End.SIGNAL) tell("골목을 돌아 뒤쫓던 남자를 따돌렸다. 담을 따라 샛길 문 근처까지 되돌아가자 다른 남자의 목소리가 들렸다.");
            else if (last == End.DISCOVERED || last == End.BLOCKED) tell("등불이 가까워졌다. 안에서 문을 두드리자 남자가 돌아섰다.");
            else tell("문이 손바닥만큼 열렸다. 아이들이 한 줄로 늘어섰다.");
            cut(last == End.SIGNAL ? "loan-pier-9" : "back-other-6");
            voice("남자", "다들 자기 이름 기억하지? 동문 대장간에서 일하는 애부터 나와.");
            voice("아이", "저요. 제가 민우예요.");
            if (together) say(SODAM, "오빠, 방금 오빠 이름을…….");
            if (origin == SHED_RESCUE && entry == Outcome.ALLEY) say(SODAM, "제 동생도 저 안에 있어요. 같이 데려가면 어떡해요?");
            ask("남자가 아이를 데리고 나온다. 지금 불러 세우면 나머지 아이들이 어떤 이름을 받았는지 들을 수 없다.",
                    "내가 민우라고 말한다.", "숨어서 다음 이름을 듣는다.");
            branch(0, CALL, "echo-lane-7", "“제가 민우인데요.” 등불이 돌아섰다. 아이가 다급하게 소리쳤다. “형, 도망가요!”");
            branch(1, WATCH, "loan-detail-7", "다음 아이가 대답하려 하자 남자가 말을 잘랐다. “아니. 어제 외운 이름으로.”");
            branch(2, MOVED, "loan-pier-9", "문이 닫혔다. 먼저 나온 아이의 발소리가 물가로 멀어졌다.");
            return;
        }
        cut("back-post-1");
        if (last == End.HIDE) {
            say(CHEOLYONG, "아까 초소에 데려온 아이는 어디서 왔다고 했지?");
            say(WATCHMAN, "동문 대장간이랍니다. 이름은 민우라고 했습니다.");
        } else if (last == End.DISCOVERED) {
            say(CHEOLYONG, "잠깐. 내가 아는 애야. 민우야, 이리 와.");
            say(WATCHMAN, "민우요? 아까 초소에 온 아이도 민우라고 했는데요.");
        }
        say(CHEOLYONG, SURPRISED, "뭐라고? 그 아이가 직접 그렇게 말했어?");
        say(WATCHMAN, "예. 분명히 그렇게 들었습니다.");
        if (last != End.HIDE) {
            say(MINU, "그 아이가 대장간에서 일한다고 했어요?");
            say(WATCHMAN, "그래. 너도 아는 아이냐?");
            say(MINU, "……아뇨.");
        }
        say(CHEOLYONG, "일단 데려와 봐. 내가 확인할 테니까.");
        cut("back-post-2");
        tell("한 대원이 계단을 올라갔다. 철용은 나머지 한 명에게 선착장 입구를 지키게 했다.");
        if (last == End.HIDE) tell("두 사람이 멀어지자 철용이 돌담 뒤로 손짓했다. 민우가 조심스레 다가갔다.");
        if (tied) tell("철용이 민우의 손목을 보고 눈살을 찌푸렸다. 젖은 매듭을 풀어 주며 목소리를 낮췄다.");
        if (together) tell("소담은 돌담 뒤에서 둘을 지켜봤다.");
        cut("back-post-3");
        say(CHEOLYONG, "여기서 뭘 본 거야?");
        if (found) {
            say(MINU, "손목에 흰 천을 감은 짐꾼이 초소 뒤로 들어갔다가 경비대 옷을 입고 나왔어요.");
            say(CHEOLYONG, "확실해?");
            say(MINU, "네. 갓을 벗었을 때 얼굴도 봤어요.");
        } else say(MINU, "경비대 옷을 입은 사람들이 배에서 내린 상자를 확인했어요. 검이 열두 자루랬어요.");
        cut("back-post-4");
        tell("계단 위에서 대원이 아이 하나를 데리고 내려왔다. 잿빛 저고리 소매에 검댕이 묻어 있었다.");
        say(CHEOLYONG, "이름이 뭐니?");
        voice("소년", "민우요.");
        say(CHEOLYONG, "어디서 일한다고?");
        voice("소년", "동문 대장간에서요.");
        say(CHEOLYONG, "그럼 거기 대장장이 이름도 알겠네?");
        voice("소년", "만복 아저씨요.");
        say(CHEOLYONG, "어제는 뭘 했어?");
        voice("소년", "검을 고쳤어요.");
        cut("back-post-6");
        say(CHEOLYONG, "이번엔 네가 물어봐. 대장간에서 일하는 사람만 알 만한 걸로.");
        cut("back-post-5");
        tell("소년이 제 어깨를 움켜쥔 대원의 손을 흘끗 보더니 작게 고개를 저었다.");
        think("대답하기 싫은 건가? 아니면 대답하면 안 되는 건가?");
        ask("대원이 소년을 재촉한다. 지금 아는 걸 확인할까, 먼저 대원에게서 떼어 놓을까?",
                "만복의 망치질 신호를 물어본다.", "대원에게 아이를 놓아 달라고 한다.");
        branch(0, SIGNAL, "back-post-6", "민우가 소년의 눈을 바라봤다.");
        say(MINU, "만복 아저씨가 망치를 두 번 두드리고, 조금 있다가 한 번 더 두드리면 어떻게 해야 해?");
        cut("back-post-7");
        voice("소년", "하던 일을 멈추고…… 뒤로 물러나야 해요.");
        say(MINU, SURPRISED, "그걸 어떻게 알아?");
        voice("소년", "저도 어제 배웠으니까요.");
        branch(1, RELEASE, "back-post-5", "민우가 소년의 어깨를 가리켰다.");
        say(MINU, "저 아이 어깨 좀 놔주시면 안 돼요?");
        say(WATCHMAN, "뭐?");
        say(CHEOLYONG, ANGRY, "놔줘.");
        cut("back-post-8");
        tell("손이 떨어지자 소년이 철용의 등 뒤로 숨었다.");
        voice("소년", "저 아저씨한테 다시 보내지 마세요!");
        voice("소년", "제가 대답을 잘못하면…… 다른 애를 데려간다고 했어요.");
        branch(2, WARNING, "back-post-9", "대원이 소년을 데리고 돌아섰다. 소년이 어깨 너머로 민우를 향해 소리쳤다.");
        voice("소년", "대장간으로 돌아가지 마요. 거기서 형을 기다리고 있어요!");
    }

    static final String[] SHORTCUTS = {
        "22-A  문 아래의 손", "22-A  붙잡힌 어깨", "22-B  돌다리의 철용", "22-B  빈 배",
        "22-C  검에 새긴 이름", "22-D  초소에서 내려온 소년", "22-D  골목의 아이들"
    };

    static SecondMinu preview(OpeningStory story, int n) {
        if (n < 0 || n >= SHORTCUTS.length) throw new IllegalArgumentException();
        SecondMinu s;
        if (n == 2 || n == 3) {
            story.previewLanding(LandingSample.PAPER);
            while (!SecondMinu.continues(story.beat)) {
                Beat b = story.beat;
                if (b.action() != null) story.finishAction(b, true);
                else if (b == SCRAP_PICK) story.chooseLanding(b, LandingChoice.SCRAP_RESCUE);
                else if ((story.beat = b.next(story)) == b) throw new IllegalStateException(b.name());
            }
            s = new SecondMinu(story);
            while (!s.choosing()) s.next();
            s.choose(1);
            s.start20(story);
            while (!s.choosing()) s.next();
            s.choose(1);
            s.start21(story);
        } else s = DoNotAnswer.preview(story, n < 2 ? 0 : n == 4 ? 5 : n == 5 ? 7 : 8);
        while (!s.choosing()) {
            if (s.playing()) s.scene21().answer(s.scene21().task() == DoNotAnswer.Task.DOCUMENT ? -1 : 1);
            else s.next();
        }
        s.choose(n == 1 || n == 3 ? 1 : 0);
        s.start22(story);
        return s;
    }
}
