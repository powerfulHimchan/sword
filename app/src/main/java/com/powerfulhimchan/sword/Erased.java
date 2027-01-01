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
import static com.powerfulhimchan.sword.Returned.Grade;

/** Scene 23. Rebuild only the continuation selected by the saved trial outcome. */
final class Erased {
    enum Task { NONE, WALL, ESCAPE }
    enum Mark { NONE, FOUND, MISSED, SAFE, SEEN }
    enum Path { NONE, SMITH, PASSAGE, TAKEN, CHASE, MOTHER, SILENCE, CHILDREN, SWORDS, LOCKDOWN,
        HOME, CAPTAIN, CORNERED, RIVER, WITNESS, LATE, COVER, TRAIL, LOST }
    private final List<Card> pages = new ArrayList<>();
    private final List<List<Card>> tails = List.of(new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
    private List<Card> target = pages;
    private final String[] labels = new String[2];
    private final Path[] outcomes = new Path[3];
    private final Beat origin;
    private final Outcome entry;
    private final End last;
    private final Returned.Result22 arrival;
    private final Grade grade;
    private final boolean together, found;
    private int pos, prompt = -1, trial = -1, step;
    private Task kind = Task.NONE;
    private Mark mark = Mark.NONE;
    private Path result = Path.NONE;
    private String art;

    Erased(OpeningStory story, SecondMinu previous) {
        origin = story.beat;
        entry = previous.scene20().outcome();
        last = previous.scene21().end();
        arrival = previous.scene22().result();
        grade = previous.scene22().grade();
        found = previous.scene21().finding() == DoNotAnswer.Finding.RIGHT;
        together = origin == LOOP_LAND || origin == LOOP_WAIT || origin == SHED_RESCUE;
        art = previous.card().image.replace(".webp", "");
        switch (previous.route) {
            case FORGE -> forge(previous.decision());
            case HUT -> uphill();
            case KEY -> workshop(previous.decision());
            case DOCK -> dock(previous.decision() == Decision.TIMEOUT && previous.result() == Result.CAUGHT);
        }
    }

    Card card() {
        if (task() != Task.ESCAPE) return pages.get(pos);
        return new Card(coverArt(), NARRATOR, "", NEUTRAL, TextKind.NARRATION,
                (step + 1) + " / 3   등불이 비치지 않는 쪽을 누르세요.");
    }
    String label(int i) { return labels[i]; }
    Path result() { return result; }
    Mark mark() { return mark; }
    Task task() { return pos == trial ? kind : Task.NONE; }
    int step() { return step; }
    boolean playing() { return pos == trial; }
    boolean choosing() { return pos == prompt; }
    boolean finished() { return result != Path.NONE && pos == pages.size() - 1; }
    int duration() { return playing() ? (kind == Task.WALL ? 8000 : 10000) : choosing() ? 5000 : 0; }
    void next() { if (duration() == 0 && !finished()) pos++; }
    void choose(int i) {
        if (!choosing() || i < 0 || i > 2) return;
        result = outcomes[i];
        pages.addAll(tails.get(i));
        pos++;
    }
    boolean rewind() {
        if (result == Path.NONE) return false;
        pages.subList(prompt + 1, pages.size()).clear();
        pos = prompt;
        result = Path.NONE;
        return true;
    }

    void answer(int pick) {
        if (!playing()) return;
        if (kind == Task.WALL) {
            mark = pick == 2 ? Mark.FOUND : Mark.MISSED;
            afterWall();
        } else {
            if (pick == darkSide()) {
                step++;
                if (step < 3) return;
            }
            mark = step == 3 ? Mark.SAFE : Mark.SEEN;
            afterEscape();
        }
        pos++;
    }

    String save() { return pos + ":" + step + ":" + mark + ":" + result; }
    boolean restore(String state) {
        String[] f = state.split(":", -1);
        if (f.length != 4) return false;
        int index = Integer.parseInt(f[0]), count = Integer.parseInt(f[1]);
        Mark recorded = Mark.valueOf(f[2]);
        Path ending = Path.valueOf(f[3]);
        if (count < 0 || count > 3 || (count > 0 && (kind != Task.ESCAPE || index < trial))) return false;
        if (count > 0 || recorded != Mark.NONE) {
            if (trial < 0 || (recorded != Mark.NONE && index <= trial)) return false;
            pos = trial;
            for (int i = 0; i < count; i++) answer(darkSide());
            if (recorded != Mark.NONE && playing()) answer(recorded == Mark.FOUND ? 2 : -1);
            if (mark != recorded) return false;
        }
        if (ending != Path.NONE) {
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
    private void branch(int pick, Path outcome, String image, String text) {
        outcomes[pick] = outcome;
        target = tails.get(pick);
        cut(image);
        tell(text);
    }

    private void forge(Decision decision) {
        if (decision != Decision.STAIRS) {
            outsideForge();
            return;
        }
        boolean held = grade == Grade.HELD || entry == Outcome.EXPOSED || last == End.CORNERED;
        if (arrival == BLOCK) {
            tell(held ? "남자가 민우를 일으켜 벽 쪽으로 밀었다. 수레가 옆으로 비켜섰다."
                    : "두 사람이 수레를 일으키는 사이, 민우를 붙잡은 남자가 만복을 재촉했다.");
        }
        if (arrival != OPENED) {
            say(MANBOK, "잠깐만 기다리게.");
            say(MANBOK, "열쇠가 아직 뻑뻑해. 억지로 돌리면 안에서 부러질 걸세.");
            voice("경비대 차림의 남자", "그럼 직접 열어.");
            if (arrival == ALERT) tell("남자가 만복에게 열쇠를 돌려줬다. 짐꾼들이 문 양옆에 붙었다.");
            cut("gone-cell-1");
            tell("만복이 열쇠를 살짝 빼서 다시 돌렸다. 딸깍. 자물쇠가 풀렸다.");
            cut("gone-redo-1");
            tell("만복이 자물쇠를 벗기고 물러서자 남자들이 두 문짝을 바깥으로 당겼다.");
            tell(arrival == ALERT ? "대원들이 양옆으로 갈라졌다. 짐꾼 둘이 달라붙었지만 한 사람이 그 사이를 비집고 나왔다."
                    : "짐꾼들이 일어선 대원들을 한 명씩 끌어냈다.");
        }
        cut("gone-cell-3");
        tell("겉옷을 빼앗긴 대원 하나가 민우 앞에서 걸음을 멈췄다.");
        voice("갇혀 있던 대원", "……민우야?");
        say(MINU, SURPRISED, "저를 아세요?");
        voice("갇혀 있던 대원", "대장님 검을 맡아 고치는 아이잖아.");
        say(MINU, "어떻게 된 거예요? 왜 여기 갇혀 계세요?");
        voice("갇혀 있던 대원", "어제 교대하러 왔다가…….");
        cut("gone-cell-4");
        voice("경비대 차림의 남자", "입 다물어!");
        tell("남자가 벽을 따라 늘어선 대원들을 다시 세었다.");
        voice("경비대 차림의 남자", "……다섯?");
        voice("경비대 차림의 남자", "여섯 명이었잖아. 한 명 어디 갔어?");
        voice("짐꾼", "분명히 여섯 명 다 여기 넣어 뒀는데…….");
        voice("경비대 차림의 남자", "문은 계속 잠겨 있었고?");
        voice("짐꾼", "예. 열쇠도 없었잖습니까.");
        think("잠긴 방에서 어떻게 나간 거지?");
        cut("gone-redo-3");
        tell("만복이 민우와 눈을 맞추더니 방 안쪽으로 시선을 내렸다.");
        cut("gone-cell-6");
        tell("민우가 문 너머를 살폈다. 누군가 빠져나간 흔적을 찾아야 한다.");
        cut("gone-room");
        trial = pages.size();
        kind = Task.WALL;
        tell("8초 안에 사람이 빠져나간 흔적을 찾아 누르세요.");
    }

    private void afterWall() {
        boolean seen = mark == Mark.FOUND;
        if (seen) {
            cut("gone-cell-7");
            tell("벽 맨 아래 돌 하나만 틈에 바른 흙이 떨어져 있었다. 바닥에는 돌을 끌어낸 자국이 선명했다.");
            think("틈새에서 먼지가 날리잖아. 저 뒤에서 바람이 들어와.");
        } else {
            cut("gone-cell-4");
            voice("짐꾼", "넌 뭘 그렇게 두리번거려?");
            tell("민우가 얼른 눈을 내리깔았다.");
        }
        cut("gone-cell-4");
        voice("경비대 차림의 남자", "한 명이 빠져나갔으면 이미 밖에 알렸을 수도 있어. 서둘러.");
        voice("짐꾼", "대장장이는 어떻게 합니까?");
        voice("경비대 차림의 남자", "같이 데려가. 아직 만들 게 남았으니까.");
        cut("gone-cell-8");
        tell("남자들이 만복의 두 손을 등 뒤로 묶고 통로 쪽으로 끌고 갔다.");
        say(MINU, "잠깐만요! 어디로 데려가려고요?");
        say(MANBOK, "민우야. 넌 여기 남아 있어라.");
        if (entry == Outcome.EXPOSED || last == End.CORNERED)
            tell("남자가 서진을 문 옆에 앉혔다. “너도 여기서 기다려.”");
        else if (entry == Outcome.TUNNEL) tell("기둥 뒤에서 서진이 고개를 살짝 내밀었다.");
        tell("짐꾼들이 대원들을 수레에 태우기 시작했다. “너, 거기서 꼼짝 마.” 남자가 민우를 문가에 세워 두고 수레를 받쳤다.");
        ask("만복이 통로 끝에 다다랐다. 수레가 떠나면 짐꾼이 돌아온다.",
                "일을 돕겠다며 만복을 따라간다.", seen ? "벽 아래의 돌을 당겨 본다." : "빈방에 들어가 벽을 다시 살핀다.");
        branch(0, Path.SMITH, "gone-cell-8", "민우가 통로로 뛰어들었다. “저도 데려가세요! 풀무는 늘 제가 맡았어요.”");
        voice("경비대 차림의 남자", "……따라와. 눈에 보이는 데 있어.");
        branch(1, Path.PASSAGE, "gone-cell-7", seen ? "민우가 돌 틈에 손을 걸었다." : "벽을 짚고 몸을 낮추자 손등에 찬 바람이 닿았다. 돌 하나가 튀어나와 있었다.");
        cut("gone-redo-2");
        tell("두 손으로 당기자 돌이 조금씩 밀려 나왔다. 까만 구멍 너머에서 누가 낮게 속삭였다.");
        voice("벽 너머의 목소리", "쉿. 밖에 아직 몇 명이나 있어?");
        branch(2, Path.TAKEN, "gone-cell-8", "수레가 움직였다. 돌아온 짐꾼이 민우의 팔을 잡았다.");
        voice("짐꾼", "이 녀석도 데려가자. 대장장이가 허튼짓을 못 하게.");
    }

    private void outsideForge() {
        if (entry == Outcome.TRACE_CART) {
            if (arrival == REPORT) {
                cut("back-other-8");
                voice("수레를 끌던 남자", "……그걸 왜 묻습니까?");
                voice("문지기", "너, 우리 조가 아니구나.");
                tell("남자가 수레를 버리고 강 쪽으로 달렸다. 덮개 아래에서 신음이 새어 나왔다.");
            } else if (arrival == FOLLOW) {
                tell("강가에 닿자 수레가 섰다. 덮개 밑에서 누가 기침을 했다.");
            } else {
                voice("문지기", "못 봤어. 저 수레, 어느 쪽으로 갔지?");
                cut("cart-trace-wet");
                tell("민우가 문밖을 살피자 돌바닥 위로 바퀴에서 떨어진 듯한 흙 자국 두 줄이 보였다. 빗물에 조금씩 씻겨 나가고 있었다.");
                ask("바퀴 자국이 흐려진다. 여기서 설명하다간 길을 놓친다.", "바퀴 자국을 따라간다.", "문지기에게 수레 이야기를 한다.");
                branch(0, Path.TRAIL, "cart-trace-shore", "흙 자국은 계단이 없는 강 쪽 길로 이어졌다.");
                branch(1, Path.WITNESS, "loan-road-9", "문지기가 문 안쪽으로 달려갔다. “교대하러 온 사람들부터 확인해!”");
                branch(2, Path.LATE, "loan-road-9", "빗물이 길 위의 흐릿한 바퀴 흙 자국마저 씻어 내렸다.");
                return;
            }
            voice("수레 안의 목소리", "대장님한테 전해 줘. 무기 창고에 우리 애들이 갇혀 있다고…….");
            ask("강 쪽에서 호각이 울렸다. 수레 곁에 남으면 누가 오는지 살필 수 없다.", "덮개 밑의 사람을 돕는다.", "호각이 울린 쪽으로 간다.");
            branch(0, Path.COVER, arrival == REPORT ? "back-other-8" : "loan-road-2", "민우가 덮개 한쪽을 들었다. “조금만 참으세요. 묶인 곳부터 풀어 드릴게요.”");
            branch(1, Path.RIVER, "gone-shore-8", "강가에서 짐꾼들이 빈 배를 불러 세웠다.");
            branch(2, Path.LATE, "gone-hide-9", "경비대 차림의 두 남자가 수레 앞을 가로막았다.");
            return;
        }
        if (arrival == PROTECT || arrival == CAUGHT || arrival == FOLLOW) {
            tell(arrival == FOLLOW ? "위에서 선반이 다시 움직였다. 민우가 계단에 멈춰 섰다." : "남자가 민우를 계단 아래에 세웠다. 위에서 선반이 움직였다.");
            voice("아래층의 아이", "형, 위에 사람 있어요!");
            voice("남자", "선반 닫아! 한 놈이 없어졌어!");
            ask("선반이 닫히고 있다. 위에 소리치면 아이에게 다가갈 기회를 잃는다.", "계단 위에 살려 달라고 외친다.", "아이에게 누가 사라졌는지 묻는다.");
            branch(0, Path.WITNESS, "smith-stairs", "민우의 외침에 선반이 멎었다. 위에서 문을 두드리는 소리가 났다.");
            branch(1, Path.COVER, "loan-cellar-9", "아이가 속삭였다. “갇혀 있던 아저씨요. 벽 뒤로 들어갔어요.”");
            branch(2, Path.LATE, "smith-stairs", "선반이 닫히며 위층에서 비치던 빛이 끊겼다.");
            return;
        }
        boolean captain = (origin == LANE_REPORT || origin == REPORT_GO || origin == THREAD_BLOCK)
                && (entry == Outcome.ALERT || entry == Outcome.ANSWER || entry == Outcome.SILENT || entry == Outcome.TAKEN);
        cut("gone-shore-9");
        tell(arrival == CALL ? "문 앞에서 발소리가 뚝 멎었다." : "뒷문 안쪽에서 두 사람이 실랑이를 벌였다.");
        voice("안쪽의 남자", "한 놈이 없어졌다니까! 뒷문으로 나갔나 봐.");
        voice("다른 남자", "문은 안에서 잠겨 있는데 어떻게 나가?");
        if (captain) say(HYEONGSEO, "민우야, 저쪽 골목 좀 봐. 누가 벽을 짚고 가고 있어.");
        else tell("골목 끝에서 누군가 벽을 짚고 비틀거리며 걸어갔다.");
        ask("빗장이 움직인다. 물러서면 문을 여는 사람의 얼굴을 볼 수 없다.", "문 옆에 붙어 안쪽을 살핀다.", "골목 끝의 사람을 따라간다.");
        branch(0, Path.COVER, "smith-stairs", "문이 열렸다. 선반 뒤 계단에서 다급한 목소리가 들렸다. “벽에 구멍이 있어!”");
        branch(1, Path.TRAIL, "gone-shore-4", "골목을 돌자 강 쪽에서 서두르는 발소리가 들렸다. 민우는 그 소리를 따라갔다.");
        branch(2, Path.LATE, "gone-shore-9", "문이 벌어졌다. “거기 누구야!”");
    }

    private void uphill() {
        boolean friend = origin == THREAD_UP || origin == SCRAP_RESCUE;
        boolean rescued = entry == Outcome.RESCUE || entry == Outcome.LISTEN || entry == Outcome.PURSUED;
        boolean bridge = friend && last == End.BRIDGE && rescued;
        boolean relay = last == End.HELP && (rescued || entry == Outcome.REFUGE);
        boolean afloat = entry == Outcome.REFUGE && last == End.HELP && (origin == BEACON_HILL || origin == BEACON_TREEWAY);
        if (arrival == RETURN || arrival == RELAY || (arrival == LOST && (bridge || relay))) {
            if (!bridge) {
                if (arrival == LOST) tell("민우가 비탈길을 뛰어올라 아이를 데려가던 일행을 따라잡았다.");
                if (arrival != RETURN) tell("일행은 아이를 가운데 두고 마을 윗길까지 올라갔다.");
                cut("gone-shore-4");
                if (relay && friend) tell("철용이 아이를 내려놓았다. 불이 켜진 집 앞에 경비대 차림의 남자가 서 있었다. 그 옆에도 노란 옷을 입은 아이가 있었다.");
                else {
                    tell("집 앞에서 경비대 차림의 남자가 노란 저고리를 입은 아이를 내세웠다. 옆에 있던 사내가 민우를 알아봤다.");
                    say(CHEOLYONG, "민우야! 네 옆에 그 애는…….");
                    if (origin == SHED_WAIT) {
                        say(MINU, "소담이는요? 창문 밑에서 저를 기다리고 있어요.");
                        say(CHEOLYONG, "내가 창살을 뜯고 데려왔어. 안에 있어.");
                    } else if (!friend) {
                        say(CHEOLYONG, "여기 동생을 찾는 애가 있어. 소담이라고. 저 사람도 동생을 찾았다며 왔는데…….");
                    }
                }
            }
            if (!bridge || arrival != RETURN) {
                tell("문간에 있던 여자아이가 두 아이를 번갈아 바라봤다.");
                say(SODAM, "……잠깐만요.");
            }
            reunion(arrival == LOST);
        } else if (arrival == PURSUE || arrival == TRACE || arrival == HIDE) {
            if (arrival == HIDE) voice("배 위의 남자", "그래. 내릴 때까지 풀면 안 된다.");
            if (afloat) say(BOATMAN, "저기 배 대는 곳이 있군. 소리 내지 말게.");
            else if (arrival == PURSUE || (!rescued && entry != Outcome.REFUGE))
                tell("민우가 물가로 내려갔다. 배를 한 척 더 대려는지 짐꾼들이 손짓을 주고받았다.");
            else tell("민우가 아이와 함께 바위 뒤에 바짝 붙었다. 바로 아래에서 짐꾼들의 말소리가 들렸다.");
            cut("gone-shore-3");
            voice("짐꾼", "이번엔 몇 명이야?");
            voice("다른 짐꾼", "아이 셋에 어른 둘.");
            voice("짐꾼", "어른들은 어디로 보내는데?");
            voice("다른 짐꾼", "아이들하고 같은 배에 태우지 마. 서로 알아보면 곤란해.");
            cut("gone-shore-1");
            tell("물가에 나란히 댄 배 두 척이 보였다. 한쪽엔 아이들만 타고 있었다.");
            cut("gone-shore-2");
            tell("여자 하나가 옆 배를 돌아봤다. 짐꾼이 그 앞을 가로막았다.");
            think("가족들을 일부러 떨어뜨려 놓는 거야?");
            ask("두 배가 서로 반대쪽으로 뱃머리를 돌린다.", "아이들이 탄 배의 행선지를 살핀다.", "어른들이 탄 배에서 들리는 말에 귀를 기울인다.");
            branch(0, Path.TRAIL, "back-alleys-8", "아이들 배가 다리 아래로 들어갔다. 다리 건너에서 등불 하나가 세 번 흔들렸다.");
            branch(1, Path.WITNESS, "gone-shore-2", "여자가 소매로 입을 가리고 옆 사람에게 속삭였다. “우리 애가 내 이름을 듣고도 모른 척했어요.”");
            branch(2, Path.LATE, "river-boat", "두 배가 멀어졌다. 물가에는 짐꾼 하나가 남았다.");
        } else if (arrival == CAUGHT) {
            if (afloat) {
                say(BOATMAN, "물에 빠질 뻔한 애를 건졌소. 왜 그러시오?");
                voice("옆 배의 남자", "그 애 손목 좀 봅시다.");
            } else {
                voice("남자", "너, 손목 좀 내놔 봐.");
                tell("민우가 아이를 등 뒤로 감췄다.");
            }
            voice("아이", "형, 저 아저씨가 다른 애한테도 빨간 실을 묶어 줬어요.");
            ask("남자가 등불을 들어 올렸다. 팔찌를 보이면 아이를 알아볼 수 있다.", "팔찌를 누가 묶어 줬는지 따진다.", "아이에게 소매로 손목을 가리라고 한다.");
            branch(0, Path.WITNESS, "gone-family-3", "“이 아이 누나가 만든 건데, 아저씨가 똑같은 걸 어떻게 갖고 계세요?” 남자의 낯빛이 변했다.");
            branch(1, Path.COVER, afloat ? "echo-depart" : "back-other-5", "아이가 손을 소매에 감췄다. “팔찌요? 전 그런 거 없는데요.”");
            branch(2, Path.TAKEN, "gone-family-3", "등불이 붉은 매듭을 비췄다. “찾았다. 여기 있어!”");
        } else {
            tell(arrival == WATCH ? "민우가 목소리가 들린 쪽으로 바짝 다가갔다." : "민우가 큰 나무까지 되돌아갔다. 빗소리 사이로 아이가 훌쩍였다.");
            voice("아이", "누나가 진짜로 저 애를 데려가면 어떡해요?");
            voice("남자", "그럼 넌 다른 이름을 받으면 돼.");
            ask("발소리가 아이에게 다가간다. 말을 걸면 숨어 있는 곳이 드러난다.", "아이에게 팔찌를 풀지 말라고 외친다.", "남자가 아이를 어디로 데려가는지 본다.");
            branch(0, Path.COVER, "hut-tree", "“형!” 아이의 목소리가 커졌다. 발소리가 민우 쪽으로 향했다.");
            branch(1, Path.TRAIL, "back-bridge-8", "나무 사이로 등불이 비쳤다. 작은 그림자가 그 뒤를 따라 강가로 내려갔다.");
            branch(2, Path.LATE, "hut-tree", "발소리가 멀어졌다. 숲 양쪽에서 휘파람이 울렸다.");
        }
    }

    private void reunion(boolean late) {
        cut("gone-detail-3");
        tell("두 아이가 고개를 들었다. 한 아이의 입술이 떨렸다.");
        cut("gone-family-1");
        voice("아이", "누나…….");
        say(SODAM, SAD, "너 왜 이렇게 늦게 왔어!");
        cut("gone-family-2");
        tell("소담이 달려가 동생을 끌어안았다.");
        say(SODAM, SAD, "내가 얼마나 찾았는데…….");
        voice("소담의 동생", "누나가 먼저 가 버렸잖아.");
        say(SODAM, SAD, "내가 가고 싶어서 갔냐고…….");
        cut("gone-family-3");
        say(SODAM, "손목은? 아직도 아파?");
        voice("소담의 동생", "아니. 이제 안 아파. 저 형이 풀어 줬어.");
        say(MINU, NEUTRAL, "끊으면 안 된다고 하길래 매듭만 조금 풀어 줬어.");
        if (origin == THREAD_UP) say(MINU, NEUTRAL, "네가 다시 만나면 느슨하게 해 주고 싶다고 했잖아.");
        say(SODAM, SAD, "……고마워요, 오빠.");
        cut("gone-family-4");
        tell("다른 아이가 뒷걸음질 쳤다. 경비대 차림의 남자가 아이에게 손을 뻗었다.");
        voice("경비대 차림의 남자", "잘못 데려왔군요. 이 아이는 저희가 다시 데려가겠습니다.");
        cut("gone-family-5");
        say(CHEOLYONG, "잠깐. 어디서 찾았는데?");
        voice("경비대 차림의 남자", "강가에서 혼자 울고 있었습니다.");
        say(CHEOLYONG, "그런데 어떻게 소담이 동생인 줄 알았어?");
        voice("경비대 차림의 남자", "그야…… 이 아이가 직접 말해서…….");
        cut("gone-family-6");
        tell("철용이 둘 사이에 들어가 아이와 눈높이를 맞췄다.");
        say(CHEOLYONG, NEUTRAL, "얘야. 네 누나 이름이 뭐니?");
        voice("다른 아이", "……소담이요.");
        cut("gone-family-7");
        say(MINU, NEUTRAL, "괜찮아. 이제 그렇게 말하지 않아도 돼. 네 이름은 뭐야?");
        voice("다른 아이", "……말하면 안 돼요.");
        say(MINU, "왜?");
        voice("다른 아이", "제 이름을 말하면…… 엄마가 저를 못 찾게 된댔어요.");
        say(MINU, "누가 그런 말을 했어?");
        cut("gone-family-9");
        tell("아이가 남자를 돌아보자 남자가 골목으로 내달렸다.");
        say(CHEOLYONG, ANGRY, "거기 서!");
        cut("gone-family-8");
        tell("민우가 일어서자 아이가 앞치마 자락을 붙들었다.");
        voice("다른 아이", "형…… 저도 찾아 주시면 안 돼요?");
        say(MINU, "누구를?");
        voice("다른 아이", "……우리 엄마요. 엄마도 저기 있었어요. 아까 배에 태워서 데려갔어요.");
        cut("gone-shore-4");
        say(CHEOLYONG, "민우야! 저놈이 갈림길로 들어갔어!");
        tell("집에서 나온 주민이 아이 곁에 섰다. “여긴 내가 볼게!”");
        ask("골목을 막으려면 지금 뛰어야 한다. 아이는 민우의 옷자락을 놓지 않는다.", "아이를 주민에게 맡기고 반대쪽 골목을 막는다.", "아이 곁에 남아 엄마가 탄 배를 묻는다.");
        branch(0, Path.CHASE, "gone-shore-4", "“여기서 잠깐만 기다려 줘.” 아이가 고개를 끄덕였다. 민우가 담을 끼고 달렸다.");
        tell(late ? "골목 끝에서 뒷문 하나가 닫혔다. 문틈에 보라색 옷자락이 끼어 있었다." : "민우가 모퉁이를 돌아 길을 막자 남자가 급히 걸음을 멈췄다.");
        branch(1, Path.MOTHER, "gone-family-7", "민우가 다시 무릎을 굽혔다. “어머니가 타신 배, 기억나?”");
        voice("다른 아이", "네. 빨간 천을 묶어 놨어요. 엄마가 저 보라고 거기다 손수건을 묶었어요.");
        branch(2, Path.SILENCE, "gone-family-8", "멀리서 철용이 놓쳤다고 외쳤다. 아이는 입을 꾹 다문 채 민우의 옷자락만 말아 쥐었다.");
    }

    private void workshop(Decision previous) {
        boolean outside = entry == Outcome.WEAK_KEY && last == End.ESCAPE;
        if (previous == Decision.ESCAPE || (outside && arrival != WATCH)) {
            if (previous == Decision.ESCAPE) {
                if (arrival == BOY) voice("줄 맨 앞의 아이", "이름을 말하면 그 이름이 적힌 패를 다른 애한테 줘요.");
                else if (arrival == MOVED) tell("바퀴 소리가 멎었다. 문 안에서 아이가 나무패를 찾았다.");
                else voice("짐꾼", "동문에서 쓴 패는 누가 갖고 있어?");
                if (last != End.SEIZED) say(RIVER_GIRL, "오빠, 저 소리 들려요?");
                voice("문 안의 남자", "애들 패랑 검에 달 패가 섞였잖아. 따로 담으랬지!");
                tell("나무패가 바닥에 떨어졌다. 뒤이어 쇠붙이가 부딪치는 소리가 났다.");
                ask("짐꾼이 문을 등지고 몸을 숙인다. 아이들을 부르면 짐꾼도 듣게 된다.", "아이들에게 패를 숨기라고 한다.", "짐꾼이 주워 담는 패를 살핀다.");
                branch(0, Path.CHILDREN, "gone-shore-7", "“하나씩만 숨겨 둬!” 아이들이 발밑의 패를 밟았다. 짐꾼이 민우를 돌아봤다.");
                branch(1, Path.SWORDS, "gone-token", "짐꾼이 문 안쪽 탁자에 패 하나를 따로 올려놓았다. “이건 빼 둬. 동문에서 한 번 더 쓸 거야.”");
                branch(2, Path.LOCKDOWN, "loan-detail-7", "문이 굳게 잠겼다. “이제부터는 아무도 나가지 마.”");
            } else {
                if (arrival == CAUGHT) tell("등불을 든 남자가 발판 쪽으로 민우를 몰았다. 배에서 짐꾼이 고개를 내밀었다.");
                cut("gone-shore-8");
                voice("짐꾼", "검은 여섯 자루라면서 왜 상자는 두 개야?");
                voice("배 위의 남자", "남은 상자는 비워 둬. 무기 창고에서 사람을 데려온대.");
                ask("뱃사람들이 발판을 걷으려 한다. 물러나면 배에 오를 기회가 없다.", "작업장 쪽으로 사람을 부른다.", "발판 끝의 배로 뛰어든다.");
                branch(0, Path.WITNESS, "back-other-9", "작업장 뒷문이 열렸다. “무슨 소란이야?”");
                branch(1, Path.RIVER, "river-boat", "민우가 뱃전에 매달리자 배가 크게 기울었다.");
                branch(2, Path.LATE, "gone-shore-8", "발판이 걷혔다. 선착장에 상자 하나가 남았다.");
            }
            return;
        }
        boolean boy = arrival == BOY;
        if (boy) son();
        else if (arrival == CHEST) {
            tell("낡은 빗에 묶인 실과 그 옆 칼집에 감긴 실이 같은 색이었다.");
            if (grade == Grade.HIDDEN) {
                cut("back-bench-5");
                tell("민우가 고정쇠를 풀고 등불 쪽으로 검을 기울였다. 희미하게 남은 이름과 똑같은 세 글자가 주머니 한쪽에 수놓여 있었다.");
                think("김도현…… 검 주인의 물건을 한데 모아 둔 거야.");
            } else if (grade == Grade.ERASED) think("이름을 다 지워 버려서 어느 게 누구 건지 알 수 없어.");
            else tell("등불이 돌아왔다. 민우가 급히 검을 제자리에 밀어 넣었다.");
        } else if (arrival == LOCKED) tell("민우가 문에서 한 걸음 물러났다. 문가에 두 사람의 그림자가 겹쳤다.");
        else if (outside) tell("민우가 문틈에 귀를 댔다. 상자 뚜껑을 여는 소리가 났다.");
        else tell("민우가 하던 일을 멈췄다. 작업대 너머에서 두 사람이 목소리를 낮췄다.");

        cut("gone-names-7");
        voice("남자의 동료", "교대할 사람들한테 줄 검은 다 준비됐습니다.");
        say(RIVER_MAN, "나머지는?");
        voice("남자의 동료", "이름만 지우면 됩니다. 그런데 이 검들까지 가져갈 필요가 있습니까?");
        say(RIVER_MAN, "거기서 시키는 대로 해.");
        voice("남자의 동료", "묶어 놓은 놈들한테 다시 검을 쥐여 주는 게 영 찜찜해서 그렇습니다.");
        think("묶어 놓은 사람들한테 검을 준다고?");
        say(RIVER_MAN, "직접 쓸 수 있게 줄 리가 있나.");
        voice("남자의 동료", "그럼…….");
        say(RIVER_MAN, "사람들이 발견했을 때 손에 들려 있기만 하면 돼.");
        cut("gone-names-8");
        voice("뛰어온 남자", "큰일 났습니다! 한 놈이 없어졌답니다!");
        say(RIVER_MAN, SURPRISED, "어디서?");
        voice("뛰어온 남자", "무기 창고에 가둬 둔 경비대원 중 한 명이요!");
        cut("gone-names-9");
        tell("두 남자가 뛰쳐나갔다. 밖에서 기다리던 짐꾼 둘이 들어오더니 검이 담긴 상자를 들고 앞문을 나섰다.");
        if (boy) {
            cut("gone-names-2");
            tell("아이가 문틈으로 다시 얼굴을 내밀었다.");
            voice("아이", "형…… 우리 아버지도 거기 있는 거예요?");
            say(MINU, SAD, "……아직 몰라.");
        } else {
            cut("back-alleys-6");
            tell(outside ? "문 안쪽에서 아이들이 문을 두드렸다." : "닫힌 뒷문 너머에서 아이들이 문을 두드렸다. “밖에 누구 없어요?”");
        }
        if (outside) tell("아이들 손이 닿지 않는 높이에 빗장이 걸려 있었다. 문 옆의 낮은 창에 아이의 얼굴이 비쳤다.");
        ask("상자를 든 사람들이 선착장으로 향한다. 아이들을 먼저 꺼내면 검을 어디로 옮기는지 놓친다.",
                outside ? "창으로 아이들이 나오도록 돕는다." : "뒷문을 열어 아이들을 내보낸다.", "검을 옮기는 사람들을 따라간다.");
        branch(0, Path.CHILDREN, "gone-shore-7", outside ? "민우가 창문을 밀어 올렸다. “한 명씩 이쪽으로 와.”"
                : boy ? "민우가 무거운 문을 활짝 밀었다. 뒤에 웅크리고 있던 아이들도 고개를 들었다."
                : "민우가 빗장을 벗기고 문을 열었다. 안쪽에 아이들이 웅크리고 있었다.");
        voice("아이", "형, 밖에서 우리 이름을 불러도 대답하면 안 되죠?");
        branch(1, Path.SWORDS, "gone-names-9", outside ? "민우가 건물 옆을 돌아 상자를 든 두 사람을 뒤쫓았다."
                : "민우가 앞문을 빠져나가 상자를 옮기는 두 사람의 뒤를 밟았다.");
        voice("짐꾼", "서둘러. 배가 기다리고 있어.");
        branch(2, Path.LOCKDOWN, "back-alleys-6", "앞문으로 돌아온 남자가 뒷문까지 확인하고 빗장을 단단히 걸었다. “한 명도 내보내지 마.”");
    }

    private void son() {
        cut("gone-names-1");
        tell("민우는 문을 조금 더 밀어 아이와 서로 얼굴을 볼 수 있게 했다.");
        say(MINU, "무슨 이름?");
        voice("아이", "민우요.");
        say(MINU, SURPRISED, "……그게 내 이름이야.");
        voice("아이", "정말요?");
        say(MINU, "응. 누가 내 이름을 쓰라고 했어?");
        voice("아이", "저기 아저씨들이요. 대장간에서 일한다고 하랬어요.");
        say(MINU, "그러면 넌 원래 이름이 뭔데?");
        cut("gone-names-2");
        voice("아이", "……지금은 말하면 안 돼요.");
        voice("아이", "형. 저거…….");
        cut("gone-names-1");
        say(MINU, "검?");
        voice("아이", "우리 아버지 거예요.");
        say(MINU, "네 아버지가 경비대원이셔?");
        tell("아이가 고개를 끄덕였다.");
        say(MINU, "잘 봐 봐. 비슷하게 생긴 검이 많잖아.");
        voice("아이", "알아요. 제가 칼집에 넣어 둔 게 있거든요.");
        if (last == End.DENY) {
            cut("back-alleys-4");
            say(MINU, "혹시…… 아버지한테 일찍 돌아오라고 쓴 쪽지?");
            voice("아이", "……형이 봤어요?");
            say(MINU, "응.");
        } else {
            cut("gone-names-2");
            voice("아이", "오늘은 꼭 일찍 돌아오시라고 쪽지를 써서 넣어 뒀어요.");
        }
        voice("아이", "어제 아침에 몰래 넣어 놨어요. 아버지한테 보여 주려고…….");
        if (grade == Grade.LIGHT) {
            cut("back-bench-8");
            tell("등불이 문턱을 비췄다. 민우가 입술에 손가락을 대고 작업대로 돌아갔다.");
            say(RIVER_MAN, "거기서 뭐 해? 내가 확인한다고 했지.");
        } else if (grade == Grade.HIDDEN) {
            cut("back-bench-5");
            tell("민우가 작업대로 돌아가 고정쇠를 풀었다. 검을 비스듬히 기울이자 희미한 글씨가 드러났다.");
            think("다행이다. 아직 읽을 수 있어.");
            say(MINU, "네 아버지 성함이 어떻게 돼?");
            voice("아이", "……김도현이요.");
            think("김도현. 정말 이 아이 아버지의 검이야.");
        } else {
            cut("gone-names-6");
            say(MINU, SAD, "내가…… 지워 버렸어.");
            voice("아이", "형?");
            say(MINU, SAD, "……미안해.");
            voice("아이", "왜요?");
        }
        if (grade != Grade.LIGHT) tell("앞문에서 발소리가 났다. 아이가 문 뒤로 몸을 숨겼다.");
        else tell("남자가 앞문 쪽으로 고개를 돌렸다.");
    }

    private void dock(boolean captive) {
        if (captive || entry != Outcome.FOLLOW_BOAT) {
            awayFromPost(captive);
            return;
        }
        if (arrival == SIGNAL) {
            cut("gone-gate-1");
            say(MINU, "누구한테?");
            voice("소년", "만복 아저씨한테요.");
            say(MINU, SURPRISED, "……뭐?");
            voice("소년", "제가 망치를 잘못 들고 있었거든요. 그러다가 손가락을 다칠 뻔해서…….");
            say(MINU, "만복 아저씨를 만났다고? 어디서?");
            voice("소년", "대장간 밑에서요.");
            say(MINU, "대장간…… 밑?");
            voice("소년", "네. 밑으로 내려가는 계단이 있잖아요.");
            think("우리 대장간에 그런 곳이 있다고?");
            say(MINU, "어제 해 질 때 아저씨는 집에 가셨는데…….");
            voice("소년", "밤에 잠깐 오셨어요. 제가 강 건너 작업장으로 가기 전에요.");
        } else if (arrival == RELEASE) {
            tell("철용이 소년을 등 뒤에 둔 채 한 걸음 앞으로 나섰다.");
            say(CHEOLYONG, "내 옆에 있어. 아무 데도 안 보낼 테니까.");
        } else {
            say(CHEOLYONG, "거기 서. 아이부터 놔줘.");
            tell("철용이 계단 앞을 막았다. 대원이 소년을 데리고 돌아섰다.");
        }
        cut("gone-gate-2");
        say(WATCHMAN, "이제 됐습니까? 제가 안으로 데려가겠습니다.");
        say(CHEOLYONG, "잠깐만 기다려.");
        say(WATCHMAN, "위에서 기다리고 계십니다.");
        say(CHEOLYONG, "누가?");
        say(CHEOLYONG, ANGRY, "내가 묻잖아. 누가 기다리고 있는데?");
        say(WATCHMAN, "……교대 책임자께서요.");
        cut("gone-gate-2");
        say(CHEOLYONG, "오늘 동문 교대는 내가 맡았는데.");
        if (arrival != RELEASE) tell("대원의 손이 느슨해진 틈에 소년이 민우 쪽으로 빠져나왔다.");
        tell("대원이 왼쪽 허리의 칼자루에 손을 뻗었다. 철용이 팔목을 낚아챘다.");
        say(CHEOLYONG, ANGRY, "칼에서 손 떼.");
        cut("gone-detail-4");
        say(WATCHMAN, ANGRY, "놓으십시오.");
        say(CHEOLYONG, "넌 어느 초소 소속이야?");
        tell("대원이 어깨로 철용을 밀쳤다. 돌계단 쪽에서 여러 사람의 발소리가 났다.");
        cut("gone-redo-4");
        voice("소년", "저 사람들이에요!");
        say(MINU, "뭐?");
        voice("소년", "저를 여기로 데려온 사람들이요!");
        if (found) {
            tell("짐꾼들 뒤로 경비대 옷을 입은 남자가 따라붙었다. 소매가 밀려 올라가며 흰 천이 드러났다.");
            cut("gone-gate-1");
            say(MINU, "아저씨! 저기 손목에 흰 천을 감은 사람이요! 아까 말씀드린 짐꾼이에요!");
        }
        cut("gone-detail-1");
        tell("철용이 대원을 밀어내고 골목 입구를 막아섰다.");
        cut("gone-gate-5");
        say(CHEOLYONG, "민우야! 이 아이 데리고 다리 건너로 가!");
        say(MINU, "아저씨는요?");
        say(CHEOLYONG, "난 괜찮아. 어서!");
        if (together) say(MINU, "소담아! 지금이야, 뛰어!");
        cut(together ? "gone-gate-7" : "gone-gate-6");
        tell(together ? "돌담 뒤의 소담이 합류했다. 셋은 다리로 이어지는 골목을 달렸다." : "민우와 소년은 다리로 이어지는 골목을 달렸다.");
        tell("앞쪽에도 등불이 보였다. 10초 안에 빛이 닿지 않는 곳을 세 번 골라 다리까지 가세요.");
        kind = Task.ESCAPE;
        trial = pages.size();
        tell("등불을 피해 다리로 가세요.");
    }

    private void afterEscape() {
        if (mark == Mark.SEEN) {
            tell("“거기 서!” 뒤따라온 남자가 민우의 앞치마 끈을 붙잡았다.");
            cut("gone-hide-7");
            tell("소년이 길가의 빈 나무통을 밀어 넘어뜨렸다. 남자가 발목을 부딪치며 손을 놓았다.");
            voice("소년", "형! 빨리요!");
        } else tell("마지막 등불이 지나갔다. 뒤따라오던 발소리가 옆 골목으로 멀어졌다.");
        cut("gone-hide-8");
        tell(mark == Mark.SEEN ? "일행이 돌다리를 건넜다. 뒤에서 외침이 터졌다. “다리 건너로 갔다!”" : "일행은 빗소리에 맞춰 발을 옮기며 돌다리를 건넜다.");
        tell("다리 건너편에서 강둑으로 내려가는 계단이 보였다. 민우가 먼저 내려가 다리 밑을 살폈다.");
        cut(together ? "gone-detail-2" : "gone-gate-8");
        tell(together ? "셋이 아치 아래 돌턱에 몸을 숨겼다. 소담이 계단 쪽을 살폈다." : "둘이 아치 아래 돌턱에 몸을 숨겼다.");
        say(MINU, "이제 말해 줄 수 있어?");
        voice("소년", "뭘요?");
        say(MINU, "네 이름.");
        say(MINU, NEUTRAL, "계속 내 이름으로 부를 수는 없잖아.");
        cut("gone-gate-9");
        voice("소년", "……서진이요.");
        say(MINU, "서진이?");
        say(SEOJIN, "네.");
        say(MINU, "서진아. 너 어제 동문으로 들어왔어?");
        say(SEOJIN, "네. 해 질 무렵에요.");
        say(MINU, "그때도 내 이름을 썼어?");
        say(SEOJIN, "저는 아무 말도 안 했어요. 저를 데려온 아저씨가 대신 말했어요.");
        say(SEOJIN, "그런데 형. 대장간으로 돌아가면 안 돼요.");
        say(MINU, "왜?");
        say(SEOJIN, "저한테 열쇠를 만들라고 했었어요. 그런데 제가 자꾸 실패하니까…….");
        say(MINU, "그러니까?");
        say(SEOJIN, "이제 진짜 대장장이를 데려와야겠다고 했어요.");
        say(MINU, "……만복 아저씨를?");
        say(SEOJIN, "그분은 벌써 데려왔어요.");
        if (arrival == SIGNAL) say(SEOJIN, "오늘 다시 봤어요. 이번엔 양팔을 붙들고 데려왔어요.");
        say(MINU, "그럼 누구를 데려오겠다는 건데?");
        say(SEOJIN, "……형이요.");
        cut(together ? "gone-detail-2" : "gone-gate-8");
        if (mark == Mark.SEEN) tell("다리 위의 발소리가 계단 쪽으로 가까워졌다.");
        if (together) say(SODAM, "저도 같이 갈게요. 또 혼자 남기 싫어요.");
        ask("대장간으로 가면 기다리던 자들과 맞닥뜨린다. 먼저 형서를 찾으면 그사이 만복이 옮겨질 수 있다.",
                "서진과 대장간으로 가서 만복을 찾는다.", "형서를 찾아 가짜 경비대원을 알린다.");
        branch(0, Path.HOME, "gone-gate-9", "“앞문으로는 안 갈 거야. 서진아, 내려가는 길 좀 알려 줘.”");
        say(SEOJIN, "그럼 제가 앞장설게요. 돌아가는 길이 있어요.");
        branch(1, Path.CAPTAIN, "gone-hide-8", "“대장님한테 먼저 알려야겠어.” 민우가 계단 너머로 길을 살폈다.");
        say(MINU, found ? "아까 그 짐꾼, 초소 뒤로 들어갔다가 경비대 옷을 입고 나왔어." : "교대 책임자가 누군지도 모르는 사람이 초소에 있었어.");
        branch(2, Path.CORNERED, "gone-hide-9", mark == Mark.SEEN ? "계단을 내려온 두 남자가 돌턱 앞을 막았다." : "강둑을 훑던 등불 두 개가 다리 밑을 비췄다.");
        voice("남자", "여기 있었군. 이번에는 둘 다 데려가.");
        if (together) voice("다른 남자", "잠깐. 뒤에 한 명 더 있어!");
    }

    private void awayFromPost(boolean captive) {
        if (captive) {
            if (arrival == MISSED) tell("갈대가 뱃전을 긁었다. 대원이 손을 떼며 뱃사공에게 물었다.");
            else if (arrival == SIGNAL) voice("대원", "헛소리니까 신경 끄고 노나 저어.");
            else tell("물가에서 민우를 부르던 목소리가 한 번 더 들렸다. 대원이 고개를 돌렸다.");
            voice("대원", "동문 대장간에서 온 애는 벌써 초소에 갔지?");
            voice("뱃사공", "그 애도 민우라고 하지 않았소?");
            tell("대원이 민우의 손목에 감긴 줄을 확인하려 몸을 숙였다.");
            ask("뱃사공이 이쪽을 본다. 말을 걸면 대원이 다시 입을 막을 것이다.", "초소에 간 아이에 대해 묻는다.", "손목의 매듭을 뱃사공에게 보여 준다.");
            branch(0, Path.WITNESS, "echo-seated", "“그 애도 대장간에서 왔다고 했어요?” 대원이 민우의 입을 막았다. 뱃사공이 작게 고개를 끄덕였다.");
            branch(1, Path.COVER, "back-alleys-9", "뱃사공이 매듭을 보고 노를 비스듬히 틀었다. 배가 천천히 물가로 붙었다.");
            branch(2, Path.LATE, "echo-lane-9", "배가 갈대를 헤치고 나아갔다. 대원이 민우를 도로 앉혔다.");
            return;
        }
        if (last == End.TRACK) {
            tell(arrival == TRACE ? "민우의 이름에 대답한 아이가 돌계단을 올랐다." : arrival == FOLLOW ? "민우가 모퉁이 앞에서 멎었다. 계단 위에서 목소리가 들렸다."
                    : "빈 배가 멀어졌다. 계단 위에서 누군가 아래쪽에 신호를 보냈다.");
            voice("계단 위의 남자", "동문 대장간 애만 초소로 보내. 나머진 배가 돌아오면 태우고.");
        } else {
            if (arrival == CALL) tell("문이 열린 틈에 아이가 남자 앞을 가로막았다. 민우가 골목 모퉁이로 물러났다.");
            else if (arrival == WATCH) voice("문 안의 아이", "어제는 저도 민우라고 하랬잖아요.");
            else tell("닫힌 문 너머로 누가 계단 쪽에 소리를 질렀다.");
            voice("남자", "먼저 나간 애만 초소로 보내. 나머진 물가로 데려가!");
        }
        if (together) say(SODAM, "오빠, 다른 애들은요?");
        ask("아이들이 두 갈래로 나뉜다. 골목을 돌아가면 물가가 보이지 않는다.", "초소로 가는 아이의 뒤를 밟는다.", "물가에 남은 아이들을 살핀다.");
        branch(0, Path.TRAIL, "back-post-2", "초소 아래에 닿자 등불이 멎었다. 위에서 누가 물었다. “대장간에서 일한다는 게 너냐?”");
        branch(1, Path.CHILDREN, "gone-shore-8", "남자가 상자 뒤쪽으로 아이들을 불러 모았다. “내가 이름을 부르면 그때만 대답해.”");
        branch(2, Path.LOST, "loan-pier-9", "골목에서 호각이 울렸다. 아이들의 발소리가 양쪽으로 흩어졌다.");
    }

    // Each pair is a complete painting. Index the variants by the position of the shadow.
    private static final String[][] COVER = {
        {"gone-hide-2", "gone-hide-1"},
        {"gone-hide-3", "gone-hide-4"},
        {"gone-hide-6", "gone-hide-5"}
    };
    int darkSide() {
        return switch (arrival) {
            case SIGNAL -> step == 1 ? 0 : 1;
            case RELEASE -> step == 0 ? 1 : 0;
            default -> step == 1 ? 1 : 0;
        };
    }
    private String coverArt() { return COVER[step][darkSide()]; }

    static final String[] SHORTCUTS = {
        "23-A  여섯 번째 사람", "23-A  붙잡힌 민우", "23-B  두 아이", "23-B  두 척의 배",
        "23-C  검의 주인", "23-C  지워 버린 이름", "23-C  돌아온 등불", "23-C  주머니의 이름",
        "23-D  또 다른 견습생", "23-D  소년의 경고", "23-D  골목에 남은 아이들"
    };
    static SecondMinu preview(OpeningStory story, int n) {
        if (n < 0 || n >= SHORTCUTS.length) throw new IllegalArgumentException();
        SecondMinu s = Returned.preview(story, n <= 2 ? n : n == 3 ? 2 : n <= 7 ? 4 : n <= 9 ? 5 : 6);
        while (!s.choosing()) {
            if (s.playing()) {
                s.scene22().rub(n == 5 ? 95 : n == 6 || n == 1 ? 0 : 70);
                s.scene22().stop();
            } else s.next();
        }
        s.choose(n == 3 || n == 7 ? 1 : n == 9 ? 2 : 0);
        while (!s.finished()) s.next();
        s.start23(story);
        return s;
    }
}
