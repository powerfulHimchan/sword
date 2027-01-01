package com.powerfulhimchan.sword;

import java.util.ArrayList;
import java.util.Arrays;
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

import static com.powerfulhimchan.sword.Erased.Path;

/** Scene 24. Rebuild the cards from the prior choices and trial results on load. */
final class RollCall {
    // The touch vector is measured in fractions of the fitted illustration.
    static final class Aim {
        static final float X = .44f, Y = .71f;
        private float vx, vy;
        void pull(float dx, float dy) {
            float scale = Math.min(1f, .25f / Math.max(.001f, (float)Math.hypot(dx, dy)));
            vx = -3.1f * dx * scale;
            vy = -3.1f * dy * scale;
        }
        float x(float t) { return X + vx * t; }
        float y(float t) { return Y + vy * t + .20f * t * t; }
        boolean ready() { return vy < -.12f; }
        boolean hitsBarrel() {
            // The rim is narrower than the middle. Coordinates match call-trial-4.
            float y = y(1);
            float halfWidth = .126f - .12f * Math.abs(y - .395f);
            return y >= .222f && y <= .566f && Math.abs(x(1) - .77f) <= halfWidth;
        }
    }
    enum Task { NONE, BOATS, THROW }
    enum Mark { NONE, RIGHT, WRONG, TIMEOUT }
    private final List<Card> pages = new ArrayList<>();
    private final List<List<Card>> tails = Arrays.asList(new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
    private List<Card> target = pages;
    private final String[] labels = new String[2];
    private final Path path;
    private final Outcome entry;
    private final Returned.Result22 arrival;
    private final End last;
    private final Grade grade;
    private final boolean together;
    private int pos, prompt = -1, trial = -1, pick = -1, order;
    private Task kind = Task.NONE;
    private Mark mark = Mark.NONE;
    private String art;

    RollCall(OpeningStory story, SecondMinu s) {
        path = s.scene23().result();
        entry = s.scene20().outcome();
        last = s.scene21().end();
        arrival = s.scene22().result();
        grade = s.scene22().grade();
        together = story.beat == LOOP_LAND || story.beat == LOOP_WAIT || story.beat == SHED_RESCUE;
        art = s.card().image.replace(".webp", "");
        switch (s.route) {
            case FORGE -> forge();
            case HUT -> hill();
            case KEY -> workshop(s.decision() == Decision.ESCAPE);
            case DOCK -> bridge(s.decision() == Decision.TIMEOUT && s.result() == Result.CAUGHT,
                    s.scene23().mark() == Erased.Mark.SEEN);
        }
    }
    Card card() {
        if (task() == Task.BOATS && order != 0)
            return new Card(art, NARRATOR, "", NEUTRAL, TextKind.NARRATION,
                    "배의 순서가 달라졌어요. 8초 안에 손수건이 묶인 배를 누르세요.");
        return pages.get(pos);
    }
    String label(int n) { return labels[n]; }
    Mark mark() { return mark; }
    int choice() { return pick; }
    boolean choosing() { return pos == prompt; }
    boolean playing() { return pos == trial; }
    Task task() { return playing() ? kind : Task.NONE; }
    boolean finished() { return pick >= 0 && !playing() && pos == pages.size() - 1; }
    int duration() { return playing() ? 8000 : choosing() ? 5000 : 0; }
    void next() { if (!finished() && duration() == 0) pos++; }
    void choose(int i) {
        if (!choosing() || i < 0 || i > 2) return;
        pick = i;
        pages.addAll(tails.get(i));
        pos++;
        if (path == Path.CAPTAIN && i == 1) {
            kind = Task.THROW;
            trial = pos;
        }
    }
    boolean rewind() {
        if (pick < 0) return false;
        pages.subList(prompt + 1, pages.size()).clear();
        pos = prompt;
        pick = -1;
        if (kind == Task.THROW) {
            trial = -1;
            kind = Task.NONE;
            mark = Mark.NONE;
        }
        return true;
    }

    // New games follow the panorama left to right. Keep all six saved layouts readable.
    private static final int[][] ORDERS = {{1,2,3},{1,3,2},{2,1,3},{2,3,1},{3,1,2},{3,2,1}};
    int boat(int slot) { return ORDERS[order][slot]; }
    void answer(int slot) {
        if (!playing()) return;
        boolean hit = task() == Task.BOATS ? slot >= 0 && slot < 3 && boat(slot) == 2 : slot == 1;
        mark = slot < 0 ? Mark.TIMEOUT : hit ? Mark.RIGHT : Mark.WRONG;
        target = pages;
        if (task() == Task.BOATS) afterBoats();
        else afterThrow();
        pos++;
    }
    String save() { return pos + ":" + order + ":" + pick + ":" + mark; }
    boolean restore(String state) {
        String[] fields = state.split(":", -1);
        if (fields.length != 4) return false;
        int page = Integer.parseInt(fields[0]), decision = Integer.parseInt(fields[2]);
        order = Integer.parseInt(fields[1]);
        if (order < 0 || order >= (kind == Task.BOATS ? ORDERS.length : 1)) return false;
        Mark saved = Mark.valueOf(fields[3]);
        if (kind == Task.BOATS && saved != Mark.NONE) {
            pos = trial;
            int slot = 0;
            while ((boat(slot) == 2) != (saved == Mark.RIGHT)) slot++;
            answer(saved == Mark.TIMEOUT ? -1 : slot);
        }
        if (decision != -1) {
            if (prompt < 0 || decision < 0 || decision > 2) return false;
            pos = prompt;
            choose(decision);
        }
        if (kind == Task.THROW && saved != Mark.NONE) answer(saved == Mark.TIMEOUT ? -1 : saved == Mark.RIGHT ? 1 : 0);
        if (saved != mark || page < pos || page >= pages.size()) return false;
        if (pick == -1 && prompt >= 0 && page > prompt) return false;
        if (mark == Mark.NONE && trial >= 0 && page > trial) return false;
        pos = page;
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
    private void branch(int i, String name, String line) {
        target = tails.get(i);
        cut(name);
        tell(line);
    }
    private void fork(String question, String a, String b, String first, String second, String late) {
        ask(question, a, b);
        branch(0, art, first);
        branch(1, art, second);
        branch(2, art, late);
    }

    private void forge() {
        if (path == Path.SMITH || path == Path.TAKEN) {
            tell(path == Path.TAKEN ? "짐꾼이 민우를 붙들고 작업대 앞에 세웠다." : "민우가 풀무 옆에 자리를 잡았다.");
            tell("남자가 만복의 손을 풀어 주고 작업대에 황동 도장 하나를 놓았다.");
            cut("call-extra-1");
            say(MANBOK, "……이것까지 만들라고?");
            voice("경비대 차림의 남자", "모양만 똑같으면 돼.");
            cut("call-extra-2");
            think("저건…….");
            tell("도장 밑면에 꽃잎 다섯 장이 새겨져 있었다.");
            say(MANBOK, "이걸 어디에 쓰려고 그러는 건가?");
            cut("call-extra-3");
            voice("경비대 차림의 남자", "동문을 열어야 하거든.");
            cut("call-extra-1");
            ask("남자가 작은 도장을 도로 집으려 한다. 말을 붙이면 민우 쪽을 볼 것이다.",
                    "만복에게 시간을 끌어 달라고 눈짓한다.", "도장에 새긴 꽃잎을 살핀다.");
            branch(0, "call-smith", "만복이 고개를 끄덕였다. “어두워서 잘 안 보이는군. 등불 하나만 더 가져다주게.”");
            branch(1, "call-print", "작업대에 놓인 종이에도 같은 꽃이 찍혀 있었다. 민우는 손바닥에 꽃잎 다섯 장을 따라 그렸다.");
            branch(2, "call-extra-3", "남자가 도장을 거둬 갔다. “이제 시작해.”");
            return;
        }
        if (path != Path.PASSAGE) {
            outsideForge();
            return;
        }
        say(MINU, "다들 저쪽으로 가고 있어요.");
        cut("call-wall-1");
        voice("벽 너머의 목소리", "그래? 그럼 잠깐만 비켜 봐.");
        tell("민우가 물러서자 남자가 옆으로 누워 한쪽 어깨부터 틈새로 밀어 넣었다.");
        cut("call-wall-2");
        tell("겨우 빠져나온 남자가 벽에 등을 기댔다. 찢어진 소매 아래로 피가 배어 나왔다.");
        boolean seojin = entry == Outcome.TUNNEL || entry == Outcome.EXPOSED || last == End.CORNERED;
        if (entry == Outcome.EXPOSED || last == End.CORNERED)
            tell("문 옆에 앉아 있던 서진이 안으로 몸을 옮겨 복도를 살폈다.");
        else if (entry == Outcome.TUNNEL) tell("기둥 뒤에 숨었던 서진이 문간에서 망을 봤다.");
        say(MINU, "아저씨도 경비대원이세요?");
        voice("남자", "그래. 동문을 지키고 있지.");
        say(MINU, "그런데 왜 여기 갇혀 계셨던 거예요?");
        cut("call-wall-3");
        voice("남자", "어제 교대하러 갔다가 당했어.");
        say(MINU, "누구한테요?");
        voice("남자", "우리하고 똑같은 옷을 입고 있던 놈들한테.");
        cut("call-roll-1");
        tell("어제 해 질 무렵. 동문 초소 앞에 교대하러 온 대원 여섯이 모였다.");
        cut("call-roll-2");
        voice("경비대 차림의 남자", "대장님께서 무기 창고로 오시랍니다.");
        voice("동문 대원", "지금? 교대할 시간인데?");
        voice("경비대 차림의 남자", "여섯 분 모두 무기 창고에 검을 맡기고 오시랍니다.");
        voice("동문 대원", "무슨 일이라도 생겼나?");
        cut("call-continuity-3");
        tell("무기 창고에 검 여섯 자루가 나란히 놓였다. 안쪽 방으로 마지막 대원이 들어서자 문이 닫혔다.");
        tell("철컥.");
        voice("동문 대원", "어이! 문을 왜 닫아!");
        cut("call-wall-2");
        tell("복도에서 멀어지는 수레 소리가 돌벽을 타고 울렸다.");
        say(MINU, "대장님께서는 알고 계세요?");
        voice("남자", "모르실 거야. 알고 계셨으면 벌써 여길 뒤집어 놓으셨겠지.");
        say(MINU, "그런데 아저씨는 어떻게 빠져나오셨어요?");
        voice("남자", "예전에 이곳을 보수할 때 나도 일을 좀 도왔거든.");
        cut("gone-redo-2");
        voice("남자", "저 벽 뒤에 물을 빼던 길이 남아 있는 걸 기억해 냈어.");
        voice("남자", "안에서 돌을 도로 끌어다 막았는데, 저 끝이 무너져 있더라고.");
        say(MINU, "혼자 나가실 수 있으시겠어요?");
        cut("call-wall-3");
        voice("남자", "어떻게든 나가야지. 집에서 기다리는 녀석이 있어서.");
        say(MINU, "자녀분이 있으세요?");
        voice("남자", "아들 하나 있어.");
        cut("call-roll-4");
        tell("복도 모퉁이 너머로 경비대 차림의 남자 여섯이 줄을 섰다. 명단을 든 남자가 목소리를 높였다.");
        voice("복도 너머의 목소리", "동문 교대 인원 확인한다!");
        voice("복도 너머의 목소리", "김도현!");
        voice("다른 목소리", "예!");
        cut("call-wall-8");
        say(MINU, "왜 그러세요?");
        voice("남자", "……방금 뭐라고 불렀지?");
        say(MINU, "김도현이라고 했는데요.");
        voice("남자", "그거 내 이름이야.");
        cut("gone-cell-6");
        think("그럼 방금 대답한 사람은……?");
        cut("call-wall-9");
        tell("일어서던 김도현의 무릎이 꺾였다. 민우가 얼른 어깨를 받쳤다.");
        voice("반대편 통로의 목소리", "대장장이! 빨리 움직여!");
        say(MINU, "만복 아저씨…….");
        voice("김도현", "아는 사람이냐?");
        say(MINU, "저희 대장간 아저씨예요.");
        voice("김도현", "그럼 네가 그 집 제자구나.");
        say(MINU, "네.");
        voice("김도현", "난 저쪽으로 가야 한다. 내 이름을 쓰는 놈이 누군지 확인해야겠어.");
        say(MINU, "그 몸으로 어떻게 가시려고요?");
        voice("김도현", "그렇다고 저놈을 그냥 보낼 수도 없잖아.");
        if (seojin) say(SEOJIN, "형. 제가 앞에서 망볼게요.");
        ask("두 무리가 반대쪽으로 멀어진다. 김도현은 혼자 걷기도 힘들다.",
                "김도현을 부축해 가짜 대원을 확인한다.", "김도현을 숨기고 만복을 뒤쫓는다.");
        branch(0, "call-support", "민우가 김도현을 부축해 모퉁이에 섰다.");
        cut("call-roll-4");
        tell("대열 맨 뒤의 남자가 다시 한번 대답했다.");
        voice("김도현", "……저놈이야.");
        branch(1, "gone-redo-2", "민우가 김도현을 다시 벽 안쪽에 숨기고 만복의 목소리를 따라 뛰었다.");
        branch(2, "gone-cell-4", "돌아온 짐꾼이 감방 안을 들여다봤다.");
        voice("짐꾼", "여기 있다! 도망친 놈이 여기 있어!");
    }
    private void outsideForge() {
        if (entry == Outcome.TRACE_CART) {
            if (path == Path.COVER) voice("수레 안의 목소리", "잠깐. 저 소리 좀 들어 봐.");
            else if (path == Path.RIVER) voice("짐꾼", "한 사람씩 이름을 대고 배에 타!");
            else if (path == Path.TRAIL) tell("강으로 꺾어지는 길목에서 누가 큰 소리로 이름을 읽기 시작했다.");
            else if (path == Path.LATE) tell("가까운 곳에서 교대 인원을 확인하는 소리가 들렸다.");
            voice("남자", "김도현!");
            voice("두 사람의 목소리", "예!");
            think("방금…… 두 명이 대답했어.");
            fork("한쪽에서 다급한 발소리가 났다. 소리를 내면 이쪽을 돌아볼 것이다.",
                    "한 번 더 이름을 불러 본다.", "말없이 발소리가 나는 쪽을 살핀다.",
                    "“김도현 아저씨!” 발소리가 뚝 끊겼다. “누구냐?”",
                    "등불 아래로 보라색 옷자락이 스쳤다. 남자가 갓을 벗어 얼굴을 가렸다.",
                    "호각 소리가 겹치며 발소리가 묻혔다.");
        } else if (arrival == PROTECT || arrival == CAUGHT || arrival == FOLLOW) {
            if (path == Path.WITNESS) voice("위층의 목소리", "거기 누구 있어요?");
            else if (path == Path.COVER) say(MINU, "어느 벽인지 알아?");
            else tell("아이의 손이 어둠 속에서 민우의 소매를 찾았다.");
            voice("아래층의 아이", "그 아저씨가 저더러 자기 이름 좀 기억해 달랬어요.");
            say(MINU, "무슨 이름?");
            voice("아래층의 아이", "김도현이요.");
            fork("남자가 아이와 민우 사이로 다가선다.", "위층을 향해 이름을 외친다.", "아이를 등 뒤로 숨긴다.",
                    "“김도현! 그분이 여기 갇혀 계세요!” 위층에서 누군가 뛰어가기 시작했다.",
                    "아이가 등 뒤에서 속삭였다. “계단 밑에 돌이 하나 빠져요.”", "남자가 아이를 잡아끌었다. “넌 저쪽으로 가.”");
        } else {
            if (path == Path.TRAIL) tell("발소리가 멎은 쪽에서 낮은 목소리가 들렸다.");
            else if (path == Path.LATE) tell("문 앞의 남자가 등불을 내밀었다. 골목 끝에서 누가 기침을 했다.");
            else tell("계단에서 올라온 남자가 골목 끝을 가리켰다.");
            voice("남자", "김도현! 거기 서!");
            voice("골목 끝의 목소리", "내 이름을 어떻게 알지?");
            voice("문 안쪽의 목소리", "야, 김도현은 지금 동문에 있잖아.");
            fork("골목 끝의 남자가 비틀거렸다. 뒤쫓는 발소리가 빨라진다.", "강 쪽으로 뛰어가 남자를 돕는다.", "문 안쪽에 대고 대장님을 부른다.",
                    "민우가 남자의 팔을 받쳤다. “이쪽으로 오세요.”", "“대장님! 여기예요!” 쫓아가던 남자들이 뒤를 돌아봤다.", "남자들이 골목 양쪽을 막았다.");
        }
    }

    private void hill() {
        if (path == Path.CHASE) {
            if (arrival == LOST) tell("민우가 옷자락을 잡아당겼다. 안에서 문을 열고 빠져나온 남자 앞을 철용이 막았다.");
            cut("call-dusk-3");
            say(CHEOLYONG, "이제 어디로 도망갈 셈이지?");
            tell("철용이 팔을 붙잡자 남자가 남은 손으로 품에서 나무패를 꺼내 물길에 던졌다.");
            cut("call-extra-5");
            tell("민우가 발에 걸린 패 하나를 건져 뒤집었다.");
            cut("call-extra-6");
            say(MINU, SURPRISED, "……민우?");
            cut("call-tag");
            say(CHEOLYONG, "왜 그래?");
            say(MINU, "여기 제 이름이 적혀 있어요.");
            cut("call-dusk-3");
            ask("나머지 패들이 빗물에 떠내려간다. 남자가 철용의 팔을 뿌리치려 한다.",
                    "철용을 도와 남자를 붙잡는다.", "물길을 따라가 나머지 패를 건진다.");
            branch(0, "call-arrest", "둘이 남자를 벽에 붙들었다. “제 이름을 누가 쓰고 있는 거예요?”");
            branch(1, "call-extra-5", "민우가 아래쪽 돌 틈에 걸린 패를 주웠다. 뒷면에 ‘동문’이라고 적혀 있었다.");
            branch(2, "call-extra-5", "마지막 나무패가 돌 밑으로 사라졌다.");
        } else if (path == Path.MOTHER) {
            say(MINU, "빨간 손수건을 어디에 묶으셨는데?");
            cut("call-hill-2");
            voice("다른 아이", "배 뒤쪽에요. 나무로 된 기둥에 묶었어요.");
            say(MINU, "그게 언제였어?");
            voice("다른 아이", "저를 여기로 데려오기 조금 전이요.");
            cut("call-hill-1");
            say(MINU, "어머니랑 어디서 헤어졌는데?");
            voice("다른 아이", "큰 나무가 있는 집에서요.");
            think("큰 나무…… 오두막을 말하는 건가?");
            voice("다른 아이", "엄마가 그랬어요. 혹시 떨어지게 되면 빨간 손수건을 찾으라고요.");
            voice("다른 아이", "그런데 아저씨들이 엄마랑 저를 다른 배에 태웠어요.");
            cut("call-dusk-2");
            say(CHEOLYONG, "놓쳤어. 골목 끝에 말을 준비해 뒀더군.");
            say(MINU, "아저씨, 이 아이 어머니가 배에 타고 계시대요.");
            say(CHEOLYONG, "배?");
            say(MINU, "뒤쪽에 빨간 손수건이 묶여 있대요.");
            say(CHEOLYONG, "잠깐만.");
            cut("call-continuity-1");
            tell("철용이 길 아래 돌담까지 내려갔다. 아이와 민우가 그 옆에 웅크렸다. 빗줄기가 잠시 가늘어졌다.");
            say(CHEOLYONG, "민우야. 저기 보이냐?");
            say(MINU, "어디요?");
            cut("call-river-1");
            say(CHEOLYONG, "다리 아래쪽. 배 세 척이 보여?");
            kind = Task.BOATS;
            trial = pages.size();
            tell("왼쪽 배부터 위에서 아래 순서예요. 8초 안에 손수건이 묶인 배를 누르세요.");
        } else if (path == Path.SILENCE) {
            say(MINU, NEUTRAL, "말하기 싫으면 안 해도 돼. 고개만 끄덕여 줘.");
            say(MINU, "어머니랑 헤어진 곳이 이 근처야?");
            cut("call-point");
            tell("아이가 고개를 저었다. 손을 들어 강 쪽을 가리켰다.");
            voice("다른 아이", "엄마도…… 저처럼 이름을 바꿔야 해요?");
            fork("집 안에서 소담이 아이를 부른다. 아이는 자꾸 어두운 강 쪽을 돌아본다.",
                    "아이를 안으로 데려가 소담과 함께 있는다.", "주민에게 아이를 맡기고 강 쪽을 살핀다.",
                    "소담이 아이 옆에 앉았다. “우리 동생도 다른 이름으로 불렸어.”",
                    "담 아래로 내려가자 강 건너에서 누군가 아이를 부르는 소리가 들렸다.", "주민이 아이를 안으로 데려갔다. 골목에서 말발굽 소리가 났다.");
        } else {
            boolean river = arrival == PURSUE || arrival == TRACE || arrival == HIDE;
            if (river) {
                voice("물가의 짐꾼", "다음 배는 옛 나루로 보내!");
                voice("다른 짐꾼", "애들 이름은 다 바꿨어?");
                voice("물가의 짐꾼", "한 명이 자꾸 제 이름에 대답해.");
            } else if (arrival == CAUGHT) {
                voice("남자", "그럼 이름으로 확인해 보면 되겠네.");
                voice("아이", "형…….");
                voice("남자", "내가 불러 주는 이름을 잘 들어.");
            } else {
                voice("나무 사이의 목소리", "야, 너. 이제부터는 누나가 불러도 돌아보지 마.");
                voice("아이", "……우리 누나가 여기 있어요?");
            }
            fork("등불 하나가 이쪽으로 돌아선다. 말을 걸면 민우가 있는 곳을 들키게 된다.",
                    "누가 이름을 정했느냐고 묻는다.", "목소리를 기억하려고 귀를 기울인다.",
                    "“누가 그렇게 시켰어요?” 남자가 등불을 높이 쳐들었다. “너, 어디서부터 들었어?”",
                    "조금 쉰 목소리가 작게 답했다. “동문에서 쓰던 이름이면 돼.”", "등불이 민우의 얼굴을 비췄다. “저 애도 데려가.”");
        }
    }

    private void afterBoats() {
        if (mark != Mark.RIGHT) {
            cut("call-river-1");
            if (mark == Mark.WRONG) {
                say(MINU, "저 배 같은데…….");
                voice("다른 아이", "아니에요. 엄마는 배 뒤쪽 기둥에 묶었단 말이에요.");
            }
            cut("gone-hide-8");
            tell("손수건이 묶인 배가 다리 밑으로 들어갔다. 반대편으로 나온 배는 이미 돌담에 가려 보이지 않았다.");
            say(CHEOLYONG, "고개 숙여. 저쪽에서 누가 올라온다.");
            fork("담을 따라가면 배를 다시 볼 수 있다. 아이와 함께 움직이면 발소리를 숨기기 어렵다.",
                    "아이 곁에 남아 올라오는 사람을 살핀다.", "철용에게 아이를 맡기고 담 끝으로 간다.",
                    "아이가 민우의 손을 꼭 쥐었다. 계단에서 보라색 옷자락이 보였다.",
                    "담 끝에서 옛 나루에 불이 켜지는 게 보였다. 배는 어느 쪽에도 없었다.", "남자가 돌담 위로 등불을 내밀었다.");
            return;
        }
        cut("call-trial-2");
        say(MINU, "저기요! 뒤에 손수건이 묶여 있어요!");
        say(CHEOLYONG, "그래. 저 배가 어디로 가는지 보자.");
        cut("call-continuity-1");
        tell("셋은 돌담을 따라 강이 좁아지는 곳까지 내려갔다. 맞은편 옛 나루에 배가 닿자 짐꾼이 밧줄을 받아 말뚝에 감았다.");
        voice("다른 아이", "엄마……!");
        say(MINU, "잠깐만. 여기서 소리치면 저 사람들도 우릴 봐.");
        voice("다른 아이", "그런데…….");
        cut("call-hill-6");
        tell("배에서 내린 여자가 짐꾼의 손에서 벗어나려 몸을 틀며 강 쪽을 돌아봤다.");
        voice("여자", "연우야!");
        voice("여자", "연우야! 엄마 여기 있어!");
        cut("call-hill-7");
        say(MINU, "……연우?");
        tell("아이가 눈물을 훔치며 작게 고개를 끄덕였다.");
        say(MINU, NEUTRAL, "그게 네 이름이야?");
        voice("연우", "네…….");
        say(MINU, NEUTRAL, "이름을 말하면 엄마가 널 못 찾게 될 거라고 했잖아.");
        voice("연우", "네.");
        say(MINU, NEUTRAL, "그런데 봐. 엄마는 네 이름을 부르고 계시잖아.");
        voice("연우", "……네.");
        say(CHEOLYONG, "민우야. 엎드려.");
        cut("call-river-4");
        tell("나루에 말 한 필이 매여 있었다. 골목에서 달아난 남자가 여자를 건물 안으로 데리고 들어갔다.");
        say(CHEOLYONG, "저놈이 어떻게 벌써 저기까지…….");
        cut("call-river-2");
        say(CHEOLYONG, "아까 그 배가 이쪽으로 오고 있어. 이번엔 경비대원 둘을 태웠어.");
        say(MINU, "아이들을 데리러 오는 걸까요?");
        say(CHEOLYONG, "그럴지도 모르지. 여기 있는 사람들부터 피신시켜야겠어.");
        ask("지금 윗길로 돌아가면 옛 나루에 있는 여자를 놓칠 수 있다. 다리로 가면 철용 혼자 주민들을 대피시켜야 한다.",
                "철용을 도와 아이들과 주민들을 피신시킨다.", "연우를 철용에게 맡기고 위쪽 다리를 건넌다.");
        branch(0, "call-hill-7", "“연우야. 소담이한테 가자. 다 같이 피해야 해.” 아이가 고개를 끄덕였다.");
        branch(1, "gone-hide-8", "철용이 연우를 데리고 윗길로 향했다. 민우는 다리를 건너 옛 나루 쪽으로 달렸다.");
        branch(2, "call-river-2", "배가 강둑 가까이 다가왔다. 철용이 둘을 뒤로 물렸다. “이제 뛰어!”");
    }
    private void workshop(boolean escape) {
        boolean outside = entry == Outcome.WEAK_KEY && last == End.ESCAPE;
        if (escape) {
            if (path == Path.CHILDREN) {
                voice("짐꾼", "너, 방금 뭐라고 했어?");
                tell("아이들이 신발 밑으로 나무패를 밀어 넣었다.");
            } else if (path == Path.SWORDS) voice("문 안의 남자", "그 패에 적힌 이름으로 대신 대답할 애는 정했어?");
            else voice("문 안의 남자", "패부터 다시 세어 봐.");
            voice("짐꾼", "동문 대장간에서 일하는 애 이름이 뭐였지?");
            voice("아이", "……민우요.");
            fork("짐꾼이 아이들을 한 명씩 일으켜 세운다. 발밑을 살피기 전에 시선을 돌려야 한다.",
                    "내가 민우라고 나선다.", "문 옆의 빈 상자를 걷어찬다.",
                    "“제가 민우예요.” 짐꾼이 아이와 민우를 번갈아 봤다. “그럼 쟤는 누군데?”",
                    "나무가 깨지는 소리에 짐꾼이 몸을 돌렸다. 아이 하나가 패를 소매 안에 넣었다.", "짐꾼이 바닥에 떨어진 패를 집어 들었다. “한 장이 비잖아.”");
        } else if (path == Path.SWORDS) {
            cut("call-extra-7");
            tell("짐꾼들이 작업장에서 가져온 상자를 선착장에 내려놓았다. 뚜껑 아래로 검 다섯 자루가 보였다.");
            voice("짐꾼", "이 검들은 어디로 가져갑니까?");
            voice("경비대 차림의 남자", "옛 나루로.");
            voice("짐꾼", "거기서 경비대원들한테 나눠 주면 됩니까?");
            voice("경비대 차림의 남자", "그래. 손에 하나씩 쥐여 줘.");
            voice("짐꾼", "묶어 둔 건 풀어 주고요?");
            cut("call-extra-8");
            voice("경비대 차림의 남자", "아니. 일 다 끝나고 풀어.");
            voice("짐꾼", "그럼 그 사람들이 도망치면…….");
            voice("경비대 차림의 남자", "그때쯤이면 도망칠 수나 있겠어?");
            think("저 사람들…… 경비대원들을 죽이려는 거야?");
            fork("짐꾼들이 상자를 배에 싣는다. 작업장으로 돌아가면 배를 놓친다.",
                    "강둑을 따라 옛 나루로 간다.", "아이들이 있는 작업장으로 돌아간다.",
                    "배가 물살을 탔다. 민우는 강둑에 몸을 낮추고 배와 나란히 달렸다.",
                    "민우가 돌아서는 순간 작업장 쪽에서 비명이 들렸다.", "남자 하나가 선착장 쪽을 돌아봤다. “거기, 누구야!”");
        } else if (path == Path.CHILDREN) {
            cut(outside ? "call-window" : "call-son-1");
            say(MINU, "왜? 누가 그렇게 말했어?");
            voice("아이", "아저씨들이요. 새로 받은 이름으로 부를 때만 대답하랬어요.");
            say(MINU, "원래 이름으로 부르면?");
            voice("아이", "……모르는 척하래요.");
            cut(outside ? "call-window" : "call-son-2");
            voice("여자아이", "아까 어떤 아줌마가 자기 아들을 찾으러 왔어요.");
            say(MINU, "그래서?");
            voice("여자아이", "바로 옆에 있었는데도 대답을 안 했어요.");
            say(MINU, "왜?");
            voice("여자아이", "대답하면 엄마도 같이 잡아간다고 했거든요.");
            if (entry == Outcome.SOUND_KEY) son();
            else {
                cut(outside ? "call-sill" : "call-door");
                tell(outside ? "마지막 아이가 창틀을 넘어 민우의 손을 잡았다." : "민우가 문을 붙들었다. 아이들이 한 명씩 문턱을 넘었다.");
                voice("밖의 목소리", "작업장부터 확인해!");
                ask("골목 끝에 등불이 나타났다. 아이들을 모두 데리고 달리면 금방 눈에 띈다.",
                        "아이들을 이끌고 샛길로 간다.", "아이들을 숨기고 혼자 반대쪽으로 뛴다.");
                branch(0, "call-lead", "민우가 아이들을 한 줄로 세워 샛길로 들어섰다.");
                branch(1, "call-son-7", "“여기다!” 민우가 뛰자 등불도 그쪽으로 움직였다.");
                branch(2, "call-son-7", "“애들이 밖에 있어!” 골목 입구가 막혔다.");
            }
        } else {
            if (path == Path.RIVER) tell("민우가 뱃전을 짚고 몸을 끌어 올리자 뱃사공이 노를 내려놓았다.");
            if (path == Path.LOCKDOWN) voice("문 너머의 아이", "저…… 다 외웠어요. 내보내 주세요.");
            else voice("짐꾼", "아직 한 명이 덜 왔습니다.");
            voice("작업장 쪽의 목소리", "동문으로 보낼 애야. 걔는 빼.");
            fork("남자가 대장간에서 온 아이를 부른다. 대답하면 얼굴을 들킬 수 있다.",
                    "직접 대답한다.", "다른 아이가 대답하는지 기다린다.",
                    "“예!” 민우의 대답이 채 끝나기도 전에 같은 대답이 돌아왔다.", "작은 목소리가 떨렸다. “제가…… 민우예요.”", "“시간 없어. 그냥 가!” 뱃사공이 노를 잡았다.");
        }
    }

    private void son() {
        cut("call-son-3");
        tell("아이가 작업대에 남은 검 한 자루를 가리켰다.");
        voice("아이", "형. 저거 가져가도 돼요?");
        say(MINU, "검 말이야?");
        voice("아이", "아버지한테 돌려드리고 싶어요.");
        if (arrival != BOY) {
            say(MINU, "네 아버지 검인 줄 어떻게 알아?");
            voice("아이", "제가 칼집에 쪽지를 넣어 뒀어요. 일찍 돌아오시라고요.");
            if (last == End.DENY) think("아까 읽은 그 쪽지…….");
        }
        if (grade == Grade.ERASED) {
            cut("call-erased");
            if (arrival == BOY) {
                say(MINU, SAD, "아까 내가 미안하다고 했잖아.");
                voice("아이", "네.");
            }
            say(MINU, SAD, "여기 네 아버지 이름이 있었는데…… 내가 지워 버렸어.");
            voice("아이", "괜찮아요.");
            say(MINU, SURPRISED, "……뭐?");
            voice("아이", "아버지는 자기 검을 알아보실 거예요.");
            cut("call-son-4");
            voice("아이", "여기, 제가 떨어뜨려서 찌그러진 곳이 있거든요.");
            say(MINU, "……그래?");
            cut("call-son-5");
            voice("아이", "그때 엄청 혼났어요.");
            tell("아이가 살짝 웃었다.");
        } else {
            if (arrival != BOY || grade == Grade.LIGHT) {
                say(MINU, "네 아버지 성함이 어떻게 돼?");
                voice("아이", "……김도현이요.");
            }
            cut(grade == Grade.HIDDEN ? "call-faint" : "call-clear");
            tell(grade == Grade.HIDDEN ? "민우가 검을 비스듬히 기울였다. 희미하게 남은 세 글자. 김도현." : "등불 아래, 미처 지우지 못한 이름이 보였다. 김도현.");
        }
        say(MINU, NEUTRAL, "그래. 우리가 같이 돌려드리자.");
        if (last != End.DENY) {
            cut("echo-paper");
            tell("민우가 검을 조금 뽑아 칼집 안쪽에 끼인 쪽지를 꺼내고 검을 다시 밀어 넣었다.");
        }
        cut("call-fold");
        tell(last == End.DENY ? "민우가 작업대에 놓아둔 쪽지를 집었다." : "칼집 옆에 작은 쪽지를 내려놓았다.");
        say(MINU, "이것도 가져가자.");
        voice("아이", "잠깐만요.");
        cut("call-son-6");
        tell("아이가 쪽지를 뒤집어 뒷면을 들여다봤다.");
        voice("아이", "……어?");
        say(MINU, "왜 그래?");
        voice("아이", "여기…… 아버지 글씨예요.");
        cut("call-letter");
        tell("‘아들아. 오늘은 조금 늦을 것 같구나. 먼저 자고 있어라. 내일은 꼭 같이 낚시하러 가자.’");
        cut("call-son-6");
        voice("아이", "아버지가 보셨구나…….");
        cut("call-son-7");
        voice("밖의 목소리", "작업장부터 확인해!");
        voice("짐꾼", "검 한 자루가 모자랍니다!");
        cut("call-door");
        say(MINU, "다들 저쪽으로 가. 뛰지 말고 앞사람만 따라가.");
        voice("아이", "형은요?");
        say(MINU, "나도 금방 갈게.");
        cut("call-continuity-2");
        tell("아이가 쪽지를 품에 넣었다. 세 아이가 뒷문을 나서서 차례로 샛길에 들어섰다.");
        cut("call-son-9");
        tell("민우가 작업대의 검을 돌아봤다.");
        voice("밖의 목소리", "문이 열려 있어!");
        ask("샛길은 몸을 옆으로 틀어야 지날 만큼 좁다. 긴 검을 들고 가면 아이들을 따라잡기 어렵다.",
                "검을 챙겨 아이들 뒤를 따른다.", "검을 두고 앞문으로 나가 시선을 끈다.");
        branch(0, "call-follow", "칼집 끝이 담에 걸렸다. 민우가 검을 세워 겨우 틈을 빠져나왔다. 아이들의 발소리가 멀었다.");
        branch(1, "call-front", "검을 두고 민우가 앞문을 박차고 나갔다. “저기다! 잡아!”");
        branch(2, "call-stop", "검에 손을 얹은 채 민우가 멈췄다. 등 뒤에서 목소리가 들렸다. “손 떼.”");
    }
    private void bridge(boolean captive, boolean seen) {
        if (path == Path.HOME) {
            tell(seen ? "등불이 다리 밑을 훑기 전에 서진이 일행을 강둑 아래로 이끌었다." : "서진을 따라 강둑을 돌아 대장간 뒷골목으로 들어섰다.");
            if (seen) tell("돌담을 끼고 한참을 돌아 대장간 뒷골목에 닿았다.");
            if (together) say(SODAM, "오빠, 뒤는 제가 볼게요.");
            say(SEOJIN, "형. 잠깐만요.");
            say(MINU, "왜?");
            say(SEOJIN, "안에 누가 있어요.");
            cut("call-extra-9");
            tell("창틈으로 밀짚모자를 쓴 남자와 앞치마를 두른 아이가 보였다.");
            voice("밀짚모자를 쓴 남자", "다시 해 봐.");
            voice("앞치마를 두른 아이", "저는 동문 대장간에서 일하는 민우입니다.");
            voice("밀짚모자를 쓴 남자", "대장장이 이름은?");
            voice("앞치마를 두른 아이", "만복 아저씨입니다.");
            voice("밀짚모자를 쓴 남자", "좋아. 이번에는 제대로 외웠네.");
            say(MINU, "……너 말고도 또 있었어?");
            say(SEOJIN, "저도 처음 보는 애예요.");
            ask("남자가 앞문으로 향한다. 아이에게 말을 걸면 지하로 내려갈 시간을 놓칠 수 있다.",
                    "창을 두드려 아이를 부른다.", "서진을 따라 지하로 가는 길을 찾는다.");
            branch(0, "call-apprentice", "아이가 창가에 다가왔다. “형도 이름 외우러 왔어요?”");
            branch(1, "call-extra-9", "서진이 뒷문 옆에서 멈췄다. “저 선반이 움직여요.”");
            branch(2, "call-extra-9", "남자가 다시 돌아와 아이의 팔을 잡았다. “이제 동문으로 가자.”");
            return;
        }
        if (path != Path.CAPTAIN) {
            if (path == Path.CORNERED) {
                if (together) tell("소담이 돌턱에 몸을 낮췄다.");
                voice("남자", "둘 중에 누가 진짜야?");
                say(SEOJIN, "……제가 민우예요.");
                fork("서진이 민우 앞을 막는다. 가만있으면 서진이 끌려간다.", "서진의 말을 가로막는다.", "서진의 손을 잡고 물가로 피한다.",
                        "“거짓말이에요. 제가 민우예요!” 남자가 둘을 번갈아 봤다.", "물에 발이 잠겼다. 남자가 돌턱을 내려오다 미끄러졌다.", "남자가 서진의 팔을 낚아챘다. “그럼 네가 먼저 가자.”");
            } else if (captive) {
                voice("뱃사공", "동문에 보낼 애는 하나라고 하지 않았소?");
                voice("대원", "그건 어제 얘기고.");
                if (path == Path.COVER) tell("배가 강둑을 스쳤다. 뱃사공이 민우에게 눈짓했다.");
                else tell("대원이 고개를 돌리자 뱃사공이 민우의 손에 감긴 줄을 봤다.");
                fork("대원이 선착장 쪽을 본다. 배가 물살에 흔들린다.", "뱃사공 쪽으로 매듭을 내민다.", "몸을 낮추고 대원의 말을 더 듣는다.",
                        "뱃사공이 노를 내려놓고 줄 끝을 잡았다.", "“이번엔 진짜 대장장이를 데려가는 거야.” 대원이 낮게 말했다.", "대원이 민우의 매듭을 다시 조였다.");
            } else {
                if (path == Path.TRAIL) voice("아이", "네. 제가 민우예요.");
                else if (path == Path.CHILDREN) voice("남자", "동문 대장간, 민우!");
                else voice("계단 위의 목소리", "민우는 어디 갔어?");
                voice("다른 아이", "저도 민우라고 하랬는데요.");
                if (together) say(SODAM, "오빠, 방금 들었어요?");
                fork("두 아이가 서로를 가리킨다. 남자가 호각을 입에 댄다.", "내 이름이라고 외친다.", "아이들이 불려 가는 곳을 본다.",
                        "남자가 호각을 내렸다. “너까지 셋이야?”", "“한 놈은 동문으로, 다른 놈은 옛 나루로 보내.”", "호각이 울렸다. 아이들이 입을 다물었다.");
            }
            return;
        }
        cut(together ? "gone-detail-2" : "gone-gate-8");
        if (seen) tell("계단에 비치던 등불이 멎었다. 민우가 서진의 귀에 입을 가까이 댔다.");
        say(MINU, "서진아. 너 어제 동문을 지날 때 말이야.");
        say(SEOJIN, "네.");
        say(MINU, "경비대원들이 이상하게 생각하지 않았어?");
        cut("call-signal-1");
        say(SEOJIN, "그게…….");
        say(MINU, "응?");
        say(SEOJIN, "저도 그게 좀 이상했어요.");
        say(SEOJIN, "저를 데려온 아저씨가 제 이름을 말하기도 전이었거든요.");
        cut("call-river-3");
        tell("어제 해 질 무렵. 동문 앞에서 대원 하나가 서진을 반겼다.");
        cut("call-dusk-1");
        voice("동문 대원", "민우야, 늦었구나.");
        voice("밀짚모자를 쓴 남자", "예. 대장간 일이 좀 늦게 끝났습니다.");
        voice("동문 대원", "그래. 얼른 들어가라.");
        cut("call-signal-1");
        say(SEOJIN, "그 아저씨가 제 이름을 대신 말해 주기도 전에 그렇게 부르셨어요.");
        think("미리 알고 있었다는 거잖아.");
        if (together) {
            cut("gone-detail-2");
            say(SODAM, "쉿. 위에 누가 있어요.");
        }
        cut("call-signal-4");
        tell("아치 너머로 계단 위가 내다보였다. 두 남자 중 한 명이 손에 든 등불로 아래를 비췄다.");
        voice("경비대 차림의 남자", "이쪽은 확인했나?");
        voice("다른 남자", "예. 다리 건너까지 살펴봤습니다.");
        cut(together ? "gone-detail-2" : "gone-gate-8");
        tell("서진이 민우의 소매를 잡았다.");
        say(MINU, "왜?");
        say(SEOJIN, "저 목소리…….");
        say(MINU, "아는 사람이야?");
        say(SEOJIN, "어제 저한테 민우라고 불렀던 사람이에요.");
        cut("call-signal-5");
        tell("계단 위로 형서가 다가와 두 남자를 막아섰다.");
        say(HYEONGSEO, "거기서 뭘 하고 있어?");
        think("대장님!");
        voice("경비대 차림의 남자", "선착장에서 도망친 아이들을 찾고 있습니다.");
        say(HYEONGSEO, "아이들? 무슨 아이들인데?");
        voice("경비대 차림의 남자", "대장간에서 검을 훔쳐 달아난 아이들입니다.");
        say(HYEONGSEO, "검을 훔쳤다고?");
        voice("경비대 차림의 남자", "예. 대장장이의 제자도 한패라고 합니다.");
        cut("call-signal-6");
        say(HYEONGSEO, "……민우가?");
        voice("경비대 차림의 남자", "예. 직접 목격한 사람도 있습니다.");
        say(HYEONGSEO, "누가 봤는데?");
        voice("경비대 차림의 남자", "그게…….");
        say(HYEONGSEO, ANGRY, "누가 봤냐고 물었어.");
        voice("경비대 차림의 남자", "철용 님께서 직접 보셨습니다.");
        think("거짓말이야. 철용 아저씨가 우리를 보내 주셨는데…….");
        cut("call-signal-5");
        say(HYEONGSEO, "그래. 그럼 철용은 지금 어디 있지?");
        voice("경비대 차림의 남자", "동문에 계십니다.");
        say(HYEONGSEO, "동문에?");
        voice("경비대 차림의 남자", "예.");
        cut("call-signal-6");
        say(HYEONGSEO, "이상하네.");
        say(HYEONGSEO, "내가 조금 전에 철용을 선착장으로 보냈는데.");
        cut("call-signal-7");
        tell("등불을 든 남자가 형서 앞을 가로막았다. 다른 남자가 벽을 따라 형서 뒤로 돌아가 칼자루를 쥐었다.");
        say(SEOJIN, "형…… 저 사람, 칼을…….");
        cut("call-trial-4");
        tell("민우가 발치에서 작은 돌을 집었다. 계단 위 가로등 옆에 빈 나무통이 보였다.");
        ask("외치면 숨은 곳이 드러난다. 나무통을 노리다 빗나가면 늦는다.",
                "형서에게 위험을 알린다.", "나무통을 향해 돌을 던진다.");
        branch(0, "call-dusk-4", "민우가 다리 밑에서 몸을 내밀었다.");
        say(MINU, SURPRISED, "대장님! 뒤예요!");
        cut("call-signal-8");
        tell("형서가 몸을 돌리며 칼을 뽑아 막았다.");
        cut("call-signal-9");
        say(HYEONGSEO, SURPRISED, "민우야?!");
        voice("경비대 차림의 남자", "찾았다! 저기 있다!");
        branch(1, "call-trial-4", "아래 원을 당겨 점선 끝을 나무통에 맞추고 놓으세요. 멀리 당길수록 세게 나갑니다.");
        branch(2, "call-trial-8", "형서가 뒤늦게 몸을 틀었다. 칼끝이 왼팔을 스쳤다.");
        say(HYEONGSEO, ANGRY, "너희…… 어느 초소 소속이야?");
    }

    private void afterThrow() {
        if (mark == Mark.RIGHT) {
            cut("call-toppled");
            tell("텅! 돌이 옆판을 때리자 빈 나무통이 옆으로 넘어졌다.");
            cut("call-continuity-4");
            tell("두 남자가 통이 구르는 소리에 고개를 돌렸다. 형서가 그 틈에 칼을 뽑고 한 걸음 물러섰다.");
            say(HYEONGSEO, ANGRY, "둘 다 칼 내려놔.");
        } else if (mark == Mark.WRONG) {
            cut("call-trial-6");
            tell("돌이 나무통을 비껴 돌계단에 부딪쳤다.");
            voice("경비대 차림의 남자", "다리 밑이다!");
            cut("call-signal-8");
            tell("남자가 한눈을 판 사이 형서가 칼을 받아 냈다.");
        } else {
            cut("call-trial-8");
            tell("미처 돌을 던지기도 전에 칼끝이 형서의 왼팔을 스쳤다.");
            say(HYEONGSEO, ANGRY, "비켜!");
        }
    }

    static final String[] SHORTCUTS = {
        "24-A  사라진 경비대원", "24-A  황동 도장", "24-B  빨간 손수건", "24-B  골목의 나무패",
        "24-C  아버지의 검", "24-C  사라진 이름", "24-C  남아 있는 이름", "24-C  검을 실은 배",
        "24-D  민우야, 늦었구나", "24-D  또 다른 제자"
    };
    static SecondMinu preview(OpeningStory story, int n) {
        int[] from = {0,1,2,2,4,5,6,7,8,9};
        int[] choice = {1,0,1,0,0,0,0,1,1,0};
        SecondMinu s = Erased.preview(story, from[n]);
        while (!s.choosing()) {
            if (s.playing()) s.scene23().answer(s.scene23().task() == Erased.Task.WALL ? 2 : s.scene23().darkSide());
            else s.next();
        }
        s.choose(choice[n]);
        while (!s.finished()) s.next();
        s.start24(story);
        return s;
    }
}
