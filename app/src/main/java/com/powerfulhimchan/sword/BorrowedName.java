package com.powerfulhimchan.sword;

import java.util.ArrayList;
import java.util.List;

import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;
import static com.powerfulhimchan.sword.OpeningStory.Speaker.*;
import static com.powerfulhimchan.sword.OpeningStory.Expression.*;
import static com.powerfulhimchan.sword.SecondMinu.*;

/** River scene 20. The preceding decision and trial stay in the parent save. */
final class BorrowedName {
    enum Comparison { NONE, FOUND, MISSED }
    enum Outcome {
        NONE, ANSWER, TUNNEL, EXPOSED, TRACE_CART, ALERT, LOST_CART, WAIT_BY_DOOR, SILENT, TAKEN,
        LIST, RESCUE, LOCKED, REFUGE, LISTEN, PURSUED, TRAIL, BOAT, TOO_LATE,
        SOUND_KEY, WEAK_KEY, SEPARATED, SEND_GIRL, STAY, CAUGHT,
        FOLLOW_BOAT, ALLEY, DEPARTED, CALL, DETAINED, RETURN
    }
    private final List<Card> pages = new ArrayList<>();
    private final Outcome[] outcomes = new Outcome[3];
    private final Card[] ends = new Card[3];
    final String[] labels = new String[2];
    final boolean memorized;
    private int page, trial = -1, prompt = -1, aligned;
    private String art;
    private Comparison comparison = Comparison.NONE;
    private Outcome outcome = Outcome.NONE;

    BorrowedName(OpeningStory story, SecondMinu last) {
        memorized = last.result() == Result.MEMORIZED;
        switch (last.route) {
            case FORGE -> forge(story, last);
            case HUT -> hut(story.beat, last.decision());
            case KEY -> shop(story.beat, last.decision());
            case DOCK -> dock(story.beat, last);
        }
    }

    static SecondMinu preview(OpeningStory story, int shortcut) {
        SecondMinu.preview(story, switch (shortcut) {
            case 0, 1 -> 0;
            case 2 -> 1;
            case 3 -> 2;
            case 4 -> 4;
            default -> throw new IllegalArgumentException();
        });
        SecondMinu scene = new SecondMinu(story);
        while (!scene.choosing()) {
            if (!scene.playing()) scene.next();
            else scene.finish(shortcut == 4 ? Result.CROSSED : shortcut == 0 ? Result.MEMORIZED : Result.MISSED);
        }
        scene.choose(shortcut == 2 ? 1 : 0);
        scene.start20(story);
        return scene;
    }

    Card card() { return pages.get(page); }
    boolean comparing() { return page == trial; }
    boolean choosing() { return page == prompt; }
    boolean finished() { return outcome != Outcome.NONE; }
    Outcome outcome() { return outcome; }
    Comparison comparison() { return comparison; }
    int aligned() { return aligned; }
    void next() {
        if (!comparing() && !choosing() && !finished()) page++;
    }
    void align(int row) {
        if (comparing() && (row == 0 || row == 2)) aligned |= 1 << row;
    }
    boolean ready() { return aligned == 5; }
    void inspect(int tooth) {
        if (!comparing() || tooth < 0 || tooth > 3 || (tooth > 0 && !ready())) return;
        comparison = tooth == 3 ? Comparison.FOUND : Comparison.MISSED;
        afterKeys();
        page++;
    }
    void choose(int i) {
        if (!choosing() || i < 0 || i >= ends.length) return;
        outcome = outcomes[i];
        pages.add(ends[i]);
        page++;
    }
    void rewind() {
        if (!finished()) return;
        pages.remove(page);
        outcome = Outcome.NONE;
        page = prompt;
    }
    String save() { return page + ":" + aligned + ":" + comparison + ":" + outcome; }

    // Rebuild only reachable cards. Never accept a result for an unplayed event.
    boolean restore(String state) {
        String[] fields = state.split(":", -1);
        if (fields.length != 4) return false;
        int pos = Integer.parseInt(fields[0]), bits = Integer.parseInt(fields[1]);
        Comparison checked = Comparison.valueOf(fields[2]);
        Outcome end = Outcome.valueOf(fields[3]);
        if ((bits & ~5) != 0 || (bits != 0 && (trial < 0 || pos < trial))) return false;
        aligned = bits;
        if (checked != Comparison.NONE) {
            if (trial < 0 || pos <= trial || (checked == Comparison.FOUND && !ready())) return false;
            page = trial;
            inspect(checked == Comparison.FOUND ? 3 : 0);
        }
        if (end != Outcome.NONE) {
            if (prompt < 0 || pos != prompt + 1) return false;
            page = prompt;
            for (int i = 0; i < 3; i++) if (outcomes[i] == end) choose(i);
            if (outcome != end) return false;
        }
        if (pos < 0 || pos >= pages.size()) return false;
        page = pos;
        return true;
    }

    private void cut(String image) { art = image; }
    private Card narration(String image, String text) { return new Card(image, NARRATOR, "", NEUTRAL, TextKind.NARRATION, text); }
    private void tell(String text) { pages.add(narration(art, text)); }
    private void say(Speaker who, String text) {
        pages.add(new Card(art, who, who == APPRENTICE ? "소년" : who.name, TENSE, TextKind.DIALOGUE, text));
    }
    private void voice(String label, String text) {
        pages.add(new Card(art, UNKNOWN_VOICE, label, TENSE, TextKind.DIALOGUE, text));
    }
    private void think(String text) { pages.add(new Card(art, MINU, "민우 · 속마음", TENSE, TextKind.THOUGHT, text)); }
    private void ask(String text) { prompt = pages.size(); tell(text); }
    private void option(Outcome id, String label, String image, String text) {
        int i = labels[0] == null ? 0 : 1;
        labels[i] = label;
        outcomes[i] = id;
        ends[i] = narration(image, text);
    }
    private void late(Outcome id, String image, String text) {
        outcomes[2] = id;
        ends[2] = narration(image, text);
    }

    private void forge(OpeningStory story, SecondMinu last) {
        Beat b = story.beat;
        boolean captain = b == LANE_REPORT || b == REPORT_GO || b == THREAD_BLOCK;
        boolean girl = b == LANE_FOLLOW || b == LANE_LATE;
        if (last.decision() != Decision.STAIRS) {
            outside(last, captain, girl, girl && story.whistleChoice == WhistleChoice.OTHER_MORE);
            return;
        }
        boolean known = girl && story.whistleChoice == WhistleChoice.OTHER_MORE;
        Speaker boy = known ? SEOJIN : APPRENTICE;
        cut("smith-stairs");
        tell("민우가 계단 중간에서 멈췄다. 아래쪽에서 바퀴 구르는 소리가 점점 멀어졌다.");
        say(MINU, "……내 이름을 어떻게 알아?");
        cut("loan-cellar-1");
        tell("마지막 계단을 내려서자 상자 뒤에서 소년이 손짓했다. 민우가 그 옆에 몸을 낮췄다.");
        say(boy, "아까 저랑 내려온 분이요. 수염 나고 덩치 큰 아저씨요.");
        say(boy, "저더러 여기 숨어 있다가 누가 따라오면 민우가 맞는지 꼭 확인하랬어요.");
        say(MINU, "만복 아저씨는 어디 계셔?");
        say(boy, "짐꾼이 저쪽으로 데려갔어요. 여기 세워 둔 수레에 연장을 싣고요.");
        cut("cellar-ruts");
        tell("돌로 쌓은 통로 안쪽에서 수레 뒤에 달린 등불이 모퉁이 너머로 멀어졌다.");
        cut("loan-cellar-2");
        tell("소년이 일어서다 앞치마 자락이 상자에 걸렸다. 왼쪽 아랫단의 삐뚤빼뚤한 바느질을 보자 오래전 일이 떠올랐다.");
        think("여기서부터 바늘땀이 두 번 겹쳐 있어. 처음 꿰매다 매듭을 잘못 지어서…….");
        say(MINU, "이거 내 건데. 지난번에 빨아 널었다가 없어진 거야. 누가 줬어?");
        cut("loan-cellar-1");
        say(boy, "밀짚모자 쓴 아저씨가요. 이걸 입고 민우라고 하면 된다고…….");
        if (known) {
            say(MINU, "서진아. 소담이가 널 알아봤어. 창밖에서 나랑 같이 봤거든.");
            say(SEOJIN, "소담이가요? 무사해요?");
            say(MINU, "응. 뒷집에 도움을 청하러 갔어.");
        } else {
            say(MINU, "난 민우야. 넌 뭐라고 불러 주면 돼?");
            say(APPRENTICE, "……서진이요.");
        }
        say(MINU, "서진아. 왜 내 이름을 쓰라고 한 거야?");
        cut("loan-cellar-3");
        say(SEOJIN, "어제 대장간에 일자리가 났다길래 따라갔어요. 그런데 동문에 닿으니까 해가 졌더라고요.");
        say(SEOJIN, "해가 지면 마을 사람만 들어갈 수 있대요. 이름만 잠깐 빌리면 된다고 했어요.");
        say(MINU, "그래서 네가 내 이름을 댔어?");
        say(SEOJIN, "아뇨. 아저씨가 대신 대답했어요. 근데 그 전에…….");
        say(SEOJIN, "문을 지키던 사람이 먼저 그랬어요. ‘민우야, 늦었구나. 빨리 들어가.’");
        think("서진이를 보자마자 내 이름을 불렀다고? 누가 미리 일러 둔 건가?");
        cut("loan-cellar-5");
        say(SEOJIN, "일하러 온 날부터 줄곧 열쇠만 만들었어요. 어제는 강 건너 작업장에서, 오늘은 여기서요.");
        say(MINU, "잠깐 볼 수 있을까?");
        cut("loan-cellar-4");
        tell("서진이 상자 위에 미완성 열쇠 세 개를 나란히 놓았다.");
        if (memorized) think("창틈으로 본 원본은 꽃무늬 끝이 깨져 있었어. 톱니 세 개의 높이도 기억나. 어디가 다른지 보자.");
        else think("원본을 제대로 못 봤어. 그래도 셋을 나란히 맞춰 보면…….");
        tell("위아래 열쇠를 좌우로 밀어 손잡이를 가운데 줄에 맞추세요. 세 열쇠를 비교해 높이가 서로 다른 톱니를 누르세요. 제한 시간은 8초입니다.");
        trial = pages.size();
        tell("손잡이를 세로로 맞춘 뒤 높이가 다른 톱니를 누르세요.");
    }

    private void afterKeys() {
        cut("loan-cellar-4");
        if (comparison == Comparison.FOUND) {
            tell("손잡이에서 세 번째 톱니만 높이가 달랐다. 그 아래에 못 끝으로 찍은 작은 점이 하나씩 있었다.");
            say(MINU, "서진아. 여기 일부러 덜 깎았지?");
            cut("loan-cellar-5");
            say(SEOJIN, "……열리면 안 될 것 같았어요.");
            say(SEOJIN, "어젯밤에 들었어요. 문만 열리면 안에 있는 걸 다 꺼내서 배에 실으라고요.");
        } else {
            tell("민우가 열쇠를 다시 집어 들려 하자 서진이 손을 뻗어 거뒀다.");
            cut("loan-cellar-5");
            say(SEOJIN, "제가 잘 못 만드는 거예요.");
        }
        cut("loan-cellar-6");
        tell("계단 맞은편 쪽문 아래로 빛이 비쳤다. 발소리가 문 앞에서 멈췄다.");
        voice("문밖의 남자", "민우야!");
        tell("두 사람이 동시에 돌아봤다.");
        voice("문밖의 남자", "열쇠 가지고 나와. 이제 네가 직접 열어 봐야겠다.");
        say(SEOJIN, "처음 듣는 목소리예요.");
        tell("서진이 열쇠 하나를 민우 손에 쥐여 줬다. 쪽문 옆으로 수레가 지나간 통로가 뻗어 있었다.");
        ask("대신 나가면 서진을 숨길 수 있다. 함께 통로로 뛰면 만복을 따라잡을 수도 있지만 발소리가 들린다.");
        option(Outcome.ANSWER, "서진을 숨기고 대신 대답한다.", "loan-cellar-7",
                "서진이 상자 뒤로 숨었다. “네, 지금 가요.” 민우가 쪽문을 열자 등을 보인 남자가 앞장섰다. “따라와.”");
        option(Outcome.TUNNEL, "서진과 수레가 지나간 통로로 뛴다.", "loan-cellar-8",
                "둘이 통로로 뛰어들었다. 뒤에서 문이 열렸다. “거기 서!” 앞쪽 모퉁이에서 수레바퀴가 덜컹거렸다.");
        late(Outcome.EXPOSED, "loan-cellar-9", "쪽문이 활짝 열렸다. 등불이 두 사람의 앞치마를 번갈아 비췄다. “……민우가 왜 둘이야?”");
    }

    private void outside(SecondMinu last, boolean captain, boolean girl, boolean known) {
        boolean spotted = last.result() == Result.SPOTTED;
        if (last.decision() == Decision.TIMEOUT) {
            cut(spotted ? "loan-road-4" : "loan-road-3");
            if (!spotted) tell("경비대원이 수레 손잡이를 내려놓고 다가왔다. 막다른 담벼락에 민우의 등이 닿았다.");
            else say(PORTER, "잡았습니다! 이놈이 창문을 들여다보고 있었습니다.");
            say(WATCHMAN, "너, 이름이 뭐야?");
            think("안에서 분명히 저 아이를 민우라고 불렀어.");
            if (girl && spotted) think("소담이는 담 끝에 있어. 그쪽을 봐선 안 돼.");
            ask("본명을 대면 저들이 왜 내 이름을 쓰는지 알 수도 있다. 모른 척하려면 지금 입을 다물어야 한다.");
            option(Outcome.ANSWER, "대장간에서 일하는 민우라고 한다.", "loan-road-8",
                    "“진짜가 여길 어떻게…….” 대원이 말을 끊고 뒷문에 대고 소리쳤다. “안에 있는 애부터 옮겨!”");
            option(Outcome.SILENT, "고개를 숙이고 대답하지 않는다.", "loan-road-8",
                    "“얼굴을 아는 사람한테 물어보지.” 대원이 민우의 어깨를 잡고 뒷문을 두드렸다.");
            late(Outcome.TAKEN, "loan-road-8", "경비대원이 민우의 팔을 뒤로 돌려 잡고 뒷문 앞으로 밀어붙였다. “문 열어!”");
            return;
        }
        if (last.decision() == Decision.DISTRACT) {
            cut("loan-road-6");
            tell("소년이 창호지 틈에 입을 댔다. 경비대원이 등을 돌린 틈이었다.");
            say(known ? SEOJIN : APPRENTICE, "아래에 길이 있어요. 수레가 다니는 길이요.");
            cut("loan-road-8");
            tell("안에서 뒷문을 닫는 소리가 났다. 골목 끝에선 돌을 쫓아간 짐꾼이 돌아오고 있었다.");
        } else if (last.decision() == Decision.FOLLOW_KEY) {
            cut("loan-detail-1");
            tell("대원이 열쇠를 세워 보이더니 덮개 밑으로 건넸다.");
            voice("수레 안의 남자", "민우는?");
            say(WATCHMAN, "아래에 있습니다. 이번에도 못 만들면 어쩌죠?");
            voice("수레 안의 남자", "그럼 진짜를 찾아야지.");
            cut("loan-road-2");
            tell("경비대원이 다시 손잡이를 들었다. 수레가 동문 쪽 비탈길을 내려갔다.");
        } else {
            cut("cart-trace-wet");
            tell("빈 골목의 젖은 돌바닥 위로 바퀴에서 떨어진 듯한 흙탕물 자국 두 줄이 담 모퉁이 쪽까지 이어졌다.");
        }
        if (girl && spotted) {
            cut("lane-wall");
            tell("민우가 담 끝으로 물러나자 소담이 옷자락을 붙잡았다.");
            say(MINU, "저기 불 켜진 집으로 들어가. 대장님을 불러 달라고 해.");
            tell("소담이 안으로 들어가고 대문이 닫혔다.");
        }
        boolean door = last.decision() == Decision.DISTRACT;
        cut(door ? "loan-road-3" : "cart-trace-wet");
        ask(door ? "짐꾼이 돌아온다. 뒷문 가까이 숨으면 안으로 들어갈 기회가 생기지만 도움을 청하기 어렵다."
                : "바퀴 자국에 남은 흙이 빗물에 씻겨 나가고 있다. 사람을 부르러 돌아가면 수레가 어느 골목으로 갔는지 알 수 없다.");
        if (door) option(Outcome.WAIT_BY_DOOR, "뒷문 옆 장작더미 뒤에 숨는다.", "loan-road-8",
                "짐꾼이 문을 두 번 두드렸다. 안에서 빗장이 풀렸다. “계단 열어 둬. 애부터 데리고 내려가.”");
        else option(Outcome.TRACE_CART, "바퀴 자국을 따라간다.", "loan-road-9",
                "마지막 갈림길에서 바퀴 소리가 다시 들렸다. 고개를 드니 비탈 아래 동문이 보였다.");
        option(Outcome.ALERT, captain ? "앞문에 있는 형서에게 알린다." : "불이 켜진 집에 도움을 청한다.",
                captain ? "loan-road-7" : "loan-road-5", captain ? "앞문으로 달려간 민우가 형서에게 본 것을 전했다. “네 이름을 쓴다고?”"
                        : "민우가 골목을 달려가 불 켜진 집 문을 두드렸다. “동문 경비대장님을 찾아 주세요!”");
        late(Outcome.LOST_CART, "loan-road-8", door ? "짐꾼이 길목을 막았다. 민우는 더 멀리 물러나야 했다."
                : "빗물이 골목을 가로질러 흘렀다. 바퀴에 묻었던 흙은 씻겨 나갔고 소리도 멀어졌다.");
    }

    private void hut(Beat b, Decision d) {
        boolean friend = b == THREAD_UP || b == SCRAP_RESCUE;
        boolean boatman = b == BEACON_HILL || b == BEACON_TREEWAY;
        if (d == Decision.WINDOW) {
            cut("loan-shack-7");
            tell("민우가 아이를 내려놓고 손을 잡았다. 둘이 나무 사이로 뛰어들자 등 뒤에서 고함이 터졌다.");
            voice("뒤쫓는 남자", "애부터 잡아! 아직 이름도 못 줬잖아!");
            voice("아이", "형, 전 제 이름이 있는데…….");
            say(MINU, "그래. 그 이름 잊지 마. 이쪽으로 와.");
            if (friend) tell("돌다리 쪽에서 철용의 기침이 들렸다.");
            if (boatman) tell("나무뿌리 아래서 뱃사공이 노로 뱃전을 두드렸다.");
            ask("아이의 숨이 가빠졌다. 길로 나가면 빨리 벗어날 수 있지만 등불에 그대로 노출된다.");
            option(Outcome.REFUGE, friend ? "철용에게 달려간다." : boatman ? "뱃사공에게 달려간다." : "큰길로 뛰어나간다.",
                    "loan-shack-7", friend ? "철용이 아이를 받아 안았다. 뒤쫓던 남자가 철용의 옷을 보더니 휘파람을 불었다."
                    : boatman ? "물가에 닿자 뱃사공이 손을 뻗었다. 뒤따라온 남자가 배를 향해 등불을 흔들었다."
                    : "둘이 큰길에 나서자 앞서가던 행인이 돌아봤다. 뒤에서 남자가 소리쳤다. “저 둘 좀 잡아 주시오!”");
            option(Outcome.LISTEN, "나무 뒤에서 아이의 숨을 고르게 한다.", "hut-tree",
                    "발소리가 갈라졌다. “동문으로 먼저 가! 애 이름은 가서 다시 받으면 돼.”");
            late(Outcome.PURSUED, "hut-tree", "아이가 멈춰 서서 숨을 몰아쉬었다. 두 갈래 길에 등불이 하나씩 나타났다.");
            return;
        }
        if (d == Decision.TIMEOUT) {
            cut("loan-shack-8");
            tell("민우가 오두막 모퉁이를 돌아보니 남자가 아이를 고쳐 업고 물가로 내려가고 있었다.");
            voice("아이", "아저씨, 누나도 그 배에 타요?");
            voice("아이를 업은 남자", "쉿. 거기선 누나라고 부르지 마.");
            cut("loan-shack-3");
            voice("달려오는 남자", "잠깐! 그 명단 쓰면 안 됩니다! 대피소에 들어간 사람들이랍니다!");
            cut("loan-shack-8");
            ask("남자가 아이를 업고 숲으로 방향을 틀었다. 배를 지키러 간 사람은 아직 물가에 있다.");
            option(Outcome.TRAIL, "아이를 업은 남자를 뒤쫓는다.", "loan-shack-8",
                    "남자가 가지를 밀칠 때마다 아이의 노란 소매가 보였다. 숲길 끝에서 다른 아이가 기침했다.");
            option(Outcome.BOAT, "물가로 내려가 배를 확인한다.", "hut-tree",
                    "민우가 나무뿌리 아래로 내려갔다. 빈 배 옆에서 누군가 다른 명단을 건네고 있었다.");
            late(Outcome.TOO_LATE, "hut-tree", "숲길에서 발소리가 끊겼다. 물가의 등불도 하나둘 꺼졌다.");
            return;
        }
        cut("loan-shack-1");
        tell("문이 열리자 민우는 나무 뒤에서 창문 밑으로 옮겨 앉았다. 등불이 창호지 너머로 어른거렸다.");
        cut("loan-shack-2");
        voice("아이", "제 이름은 언제 다시 써도 돼요?");
        voice("남자", "일이 끝나면.");
        voice("아이", "누나도요?");
        voice("남자", "그래.");
        tell("남자가 품에서 접은 종이를 꺼내 등불 가까이 가져갔다.");
        voice("남자", "잘 들어. 이제부터 네 이름은…….");
        cut("loan-shack-3");
        voice("달려오는 남자", "그 명단 쓰면 안 됩니다! 대피소에 들어간 사람들이랍니다. 확인하면 바로 들켜요!");
        cut("loan-shack-4");
        tell("남자가 문밖으로 뛰어나오다 종이를 놓쳤다. 바람에 밀린 종이가 창가에 걸렸다.");
        cut("hut-boy");
        tell("아이가 헐거운 창살을 밀었다. 못이 빠진 아래쪽이 벌어졌다.");
        ask("종이가 물가로 밀려간다. 창살을 뜯는 소리가 나면 두 남자가 곧장 돌아볼 것이다.");
        option(Outcome.LIST, "날아가는 명단을 먼저 챙긴다.", "loan-shack-5",
                "민우가 젖은 종이를 낚아챘다. 뒤에서 창살을 도로 끼우는 소리가 났다. “이쪽부터 막아.”");
        option(Outcome.RESCUE, "창살을 뜯고 아이를 꺼낸다.", "loan-shack-6",
                "민우가 창살을 젖히고 아이를 받쳐 내렸다. 종이가 물에 빠졌다. “저기다!”");
        late(Outcome.LOCKED, "loan-shack-9", "한 사람이 종이를 주워 갔다. 다른 남자가 안에서 창을 닫고 빗장을 걸었다.");
    }

    private void shop(Beat b, Decision d) {
        boolean sent = b == WORK_HAND || b == WORK_LATE;
        if (d == Decision.ESCAPE) {
            cut("loan-pier-4");
            tell("수레 옆에 쌓인 나무통 뒤로 둘이 몸을 옮겼다. 다가오던 두 사람이 수레 손잡이를 잡았다.");
            voice("짐꾼", "저 안에 있는 애가 민우야?");
            voice("다른 짐꾼", "이번엔 진짜래. 어제 동문으로 들어간 녀석은 이름만 빌린 거고.");
            say(RIVER_GIRL, "어제 데려간 오빠 얘기예요.");
            ask("수레가 움직인다. 따라가면 몸을 가릴 수 있다. 남으면 뒤따라오는 사람의 얼굴을 볼 수 있지만 숨을 곳이 드러난다.");
            option(Outcome.TRAIL, "아이와 수레 뒤를 따라간다.", "loan-shop-9",
                    "둘은 수레 뒤에 붙어 작업장을 벗어났다. 골목 끝에서 아이들을 부르는 목소리가 들렸다.");
            option(Outcome.LISTEN, "통 뒤에 더 머문다.", "loan-pier-4",
                    "검은 갓 아래로 경비대 옷깃이 보였다. 대원이 지나가다 멈췄다. “어디서 숨소리가 나는데.”");
            late(Outcome.CAUGHT, "dock-look", "수레가 모퉁이를 돌아갔다. 뒤따라오던 남자가 둘을 발견했다. “여기 있었네.”");
            return;
        }
        if (sent && d != Decision.GIRL) {
            cut(d == Decision.FOLLOW_KEY ? "loan-detail-7" : "loan-detail-4");
            tell(d == Decision.FOLLOW_KEY ? "남자가 기름종이로 싼 열쇠를 들고 문밖에 있는 사람을 불렀다."
                    : "빗장을 건 남자가 소매에서 원래 열쇠를 꺼냈다. 문밖에서 발소리가 멈췄다.");
            voice("문밖의 목소리", "초소에 돌려줄 건 제가 가져가겠습니다.");
            say(RIVER_MAN, "잠깐. 어제 장부에 이름 쓴 녀석이 누구라고 했지?");
            voice("문밖의 목소리", "민우요. 저 안에 있는 애랑 이름이 같습니다.");
            think("내 이름으로 누가 장부에……?");
            tell(d == Decision.FOLLOW_KEY ? "남자가 문을 조금 열었다. 틈 사이로 경비대 옷깃이 보였다."
                    : "남자가 빗장을 풀고 문을 조금 열었다. 멀리서 아이가 기침했다.");
            ask("아이를 부르면 이쪽을 돌아볼 것이다. 남자와 열쇠를 받아 가는 사람의 대화는 끊길지도 모른다.");
            option(Outcome.CALL, "아이에게 어디로 가는지 묻는다.", "loan-shop-8",
                    "“어디로 가는 거야?” “동생이 있는 큰 나무요!” 아이의 대답이 끝나자 문이 쾅 닫혔다.");
            option(Outcome.LISTEN, "문틈으로 두 사람의 말을 듣는다.", "loan-detail-7",
                    "“동문 근무가 끝나기 전에 갖다 놔.” 열쇠가 건너가고 문이 닫혔다. 아이의 기척은 더 이상 들리지 않았다.");
            late(Outcome.TOO_LATE, "loan-detail-7", "남자가 문을 닫고 돌아섰다. 손에 들려 있던 꾸러미가 사라졌다.");
            return;
        }
        if (d == Decision.SIGNAL && b == WORK_ANGRY) {
            cut("loan-shop-7");
            tell("아이가 문 뒤에서 살짝 밀었다. 문이 열리며 바닥에 빗물이 튀었다.");
            say(RIVER_GIRL, "오빠도 같이 가요.");
            say(RIVER_MAN, "줄 하나 줍는 데 뭐가 그렇게 오래 걸려?");
            ask("민우가 일어서면 남자에게 문이 보인다. 아이가 먼저 빠져나가려면 민우가 여기 남아 시선을 붙들어야 한다.");
            option(Outcome.SEND_GIRL, "줄을 집으며 먼저 가라고 눈짓한다.", "loan-detail-9",
                    "민우가 줄을 내밀자 남자가 손을 뻗었다. 그사이 아이의 발소리가 빗속으로 멀어졌다.");
            option(Outcome.STAY, "아이에게 숨으라고 하고 작업을 잇는다.", "loan-detail-4",
                    "아이가 문 뒤에 웅크렸다. 민우는 다시 작업대에 앉아 남자에게 원본을 보여 달라고 했다.");
            late(Outcome.SEPARATED, "loan-shop-8", "남자가 문 뒤를 들여다봤다. 밖에 있던 동료가 아이를 데리고 나갔다.");
            return;
        }
        boolean alone = d == Decision.TIMEOUT && b != RUSE_GUARD;
        if (alone) {
            cut("loan-shop-8");
            tell("동료가 아이를 데리고 나갔다. 작업장에 남은 남자가 안에서 빗장을 걸었다.");
            cut("loan-detail-4");
            say(RIVER_MAN, "아이를 다시 보고 싶으면 이번엔 제대로 해.");
        } else if (d == Decision.REPORT) {
            cut("key-news");
            say(RIVER_MAN, "우리가 열쇠를 맡긴 대원이라면 나머지 하나는 누구야?");
            say(PARTNER, "그게…… 대장이라고 부르는 걸 들었습니다.");
            say(RIVER_MAN, "그럼 이쪽부터 서둘러야겠군.");
        } else if (d == Decision.SIGNAL) {
            cut("loan-detail-7");
            tell("남자가 문을 닫고 빗장을 걸자 아이가 작업대 옆으로 돌아왔다.");
            say(MINU, "저 아이는 여기 두세요. 제가 다시 해 볼게요.");
        } else if (d == Decision.GIRL) {
            cut("loan-shop-3");
            say(MINU, "하나 더 만들라는 말이에요? 방금 가져갔잖아요.");
            say(RIVER_MAN, "그게 맞는지 확인도 못 하고 보냈잖아. 안 맞으면 누가 책임질래?");
        } else if (b == RUSE_GUARD) {
            cut("work-room");
            tell("민우가 혼자 작업대에 섰다. 아이는 문 옆에서 민우를 바라봤다.");
        }
        cut("loan-detail-4");
        if (d == Decision.TOOLS) {
            think("한 번이면 몰라도 세 번씩이나 같은 자리에 점을 찍었어.");
            say(MINU, "저기, 그 오빠가 열쇠 만들 때 뭐라고 한 적 있어?");
            say(RIVER_GIRL, "다 만들면 큰일 난다고요. 그래서 제가 옆에서 망치 소리만 내 줬어요.");
            think("서진이가 일부러 시간을 끌었구나.");
        } else {
            tell("작업대 구석, 다 만들지 못한 열쇠마다 세 번째 톱니 아래에 작은 점이 찍혀 있었다.");
            think("이건 줄이 미끄러진 자국이 아닌데…….");
        }
        cut(alone ? "loan-detail-4" : "loan-shop-1");
        tell("남자가 나무 상자를 작업대에 올렸다. 열쇠 구멍 둘레에 꽃무늬가 새겨져 있었다.");
        say(RIVER_MAN, "같은 자물쇠가 하나 더 있어. 여기서 먼저 시험해 보자.");
        cut("loan-shop-4");
        tell("남자가 원래 열쇠로 상자를 열어 보이고 다시 잠갔다. 뚜껑 틈으로 종이 뭉치가 보였다.");
        say(MINU, "이번엔 제가 직접 열어 볼게요.");
        say(RIVER_MAN, "아니. 내가 해.");
        cut("loan-detail-4");
        tell("한참을 다듬고 보니 세 번째 톱니가 유난히 얇았다. 작업대 한쪽에 조금 더 두꺼운 예비 열쇠가 남아 있었다.");
        think("얇은 건 한 번만 돌려도 부러질 수 있어. 두꺼운 건 조금만 손보면 튼튼하게 쓸 수 있고…….");
        ask("튼튼한 열쇠는 저들이 계속 쓸 수 있다. 얇은 열쇠는 여기서 시험할 때 부러질지도 모른다.");
        option(Outcome.SOUND_KEY, "튼튼한 예비 열쇠를 마저 다듬어 건넨다.", "loan-shop-5",
                "남자가 두 번이나 열고 닫았다. 뚜껑이 들린 순간 맨 위 종이에 적힌 ‘동문’ 두 글자가 보였다.");
        option(Outcome.WEAK_KEY, "톱니가 얇은 열쇠를 그대로 건넨다.", "loan-detail-6",
                "딸깍. 뚜껑이 들렸다. 열쇠를 빼는 순간 쇳조각이 떨어졌다. 남자가 열쇠를 민우 눈앞에 들이밀었다. “이게 뭐지?”");
        late(alone ? Outcome.DETAINED : Outcome.SEPARATED, alone ? "loan-detail-7" : "loan-shop-8",
                alone ? "남자가 열쇠를 빼앗아 문을 두드렸다. “이 녀석은 여기 가둬 둬.”"
                : "남자가 열쇠를 빼앗았다. “따로 데려가.” 문을 열고 들어온 경비대원이 아이를 데리고 나갔다.");
    }

    private void dock(Beat b, SecondMinu last) {
        boolean together = b == LOOP_LAND || b == LOOP_WAIT || b == SHED_RESCUE;
        boolean tied = b == LOOP_SPLIT || b == LOOP_LOST || b == SKIFF_LATE;
        Decision d = last.decision();
        String hide = together ? "loan-pier-4" : "loan-pier-3";
        String alley = together ? "loan-pier-7" : "loan-pier-9";
        if (d == Decision.TIMEOUT && last.result() == Result.CAUGHT) {
            cut("dock-look");
            tell("작업장 쪽에서 경비대원이 나왔다. 짐꾼이 민우 앞을 막았다.");
            if (together) tell("다른 짐꾼이 소담의 어깨를 붙들었다. 둘 사이로 상자가 내려앉았다.");
            voice("경비대원", "이 녀석 이름은 받았어?");
            voice("짐꾼", "아직이요. 동문 쪽에서 빈자리가 몇인지 알려 줘야 합니다.");
            tell(tied ? "대원이 민우의 묶인 손목을 확인했다." : "대원이 민우의 두 손을 앞으로 모아 묶었다.");
            ask("대원이 민우를 배로 데려간다. 소리치면 주위에 알릴 수 있지만 대원은 곧장 자리를 뜰 것이다.");
            option(Outcome.CALL, "사람을 크게 부른다.", "loan-pier-8", "민우가 소리치자 강가의 집에 불이 켜졌다. 대원이 민우를 배에 태우고 뱃줄을 풀었다.");
            option(Outcome.LISTEN, "조용히 뱃전에 앉아 귀를 기울인다.", "loan-pier-8", "대원이 민우를 배에 앉히고 뱃줄을 풀었다. “이 녀석은 명단에 넣지 마. 대장간으로 데려갈 거야.”");
            late(Outcome.DETAINED, "loan-pier-8", "대원이 뱃줄을 풀었다. 민우가 자리에 앉기도 전에 배가 흔들리며 선착장에서 멀어졌다.");
            return;
        }
        if (d == Decision.TIMEOUT) {
            cut("loan-detail-7");
            tell("잠긴 문 안에서 가느다란 목소리가 들렸다. “제 이름을 쓰면 왜 안 되는데요?”");
            voice("문 안의 남자", "그 이름은 장부에 없으니까.");
            if (together) say(SODAM, "오빠, 방금 목소리…… 한 번만 더 들어 봐요.");
            ask("발소리가 문에서 멀어진다. 소리 내서 부르면 아이가 돌아올 수도 있지만 남자에게도 들린다.");
            option(Outcome.CALL, "문틈으로 아이를 부른다.", "loan-detail-7", "“거기 누구예요?” 아이가 돌아왔다. 무거운 발소리도 함께였다.");
            option(Outcome.RETURN, "담장을 돌아 다른 입구를 찾는다.", alley, "담장 끝으로 돌아가자 다른 문이 보였다. 앞쪽에서 들리던 가벼운 발소리가 그 문 가까이에서 멎었다.");
            late(Outcome.TOO_LATE, "loan-detail-7", "망치 소리가 다시 울렸다. 벽 너머로 아무 말도 들리지 않았다.");
            return;
        }
        if (d == Decision.SEARCH) {
            cut("loan-pier-9");
            voice("담 너머의 남자", "잊어버리면 내가 대신 대답할 테니까 넌 고개만 끄덕여.");
            voice("아이", "제 이름은 안 잊어버리는데…….");
            tell("담 너머에서 아이를 재촉하는 소리가 났다. 멀리 선착장에서 배가 떠나는 소리가 들렸다.");
            if (together) say(SODAM, "저도 저렇게 대답하라고 배웠어요.");
            ask("짐꾼 한 명이 모퉁이로 사라졌다. 따라가면 담 너머 아이를 놓친다. 아이를 부르면 위치가 드러난다.");
            option(Outcome.TRAIL, "짐꾼의 뒤를 밟는다.", alley, "골목을 돌아가니 짐꾼이 등불 아래서 명단을 꺼냈다. “이 이름도 지워야겠는데.”");
            option(Outcome.CALL, "작은 소리로 아이를 부른다.", "loan-pier-9", "발소리가 멎었다. 아이가 담 너머로 속삭였다. “저한테 줄 이름을 가져오셨어요?”");
            late(Outcome.TOO_LATE, "loan-detail-7", "문이 안에서 닫혔다. 짐꾼의 모습도 보이지 않았다.");
            return;
        }
        if (d == Decision.HIDE) {
            cut("loan-pier-5");
            tell(together ? "소담도 바로 옆 낮은 발판에 웅크렸다. 둘은 기둥에 등을 댔다."
                    : "민우는 물에 잠긴 발판에서 기둥에 등을 댔다. 위에서 두 사람이 상자를 옮기는 소리가 났다.");
            voice("짐꾼", "검은 거의 다 실었어. 애들은 어디로 보내지?");
        } else if (d == Decision.DISTRACT) {
            cut("dock-steel");
            tell("한 사람이 칼집을 밀어 넣고 뚜껑을 눌렀다. 그 틈에 민우가 기둥 뒤로 물러났다.");
            cut(hide);
            if (together) tell("소담도 민우를 따라 나무통 뒤로 숨었다.");
            voice("짐꾼", "이제 마지막 상자야. 애들은 어디로 데려가랬지?");
        } else cut("dock-load");
        voice("남자", "동문으로 데려가면 돼.");
        voice("짐꾼", "몇 명이나?");
        voice("남자", "그건 저쪽에서 자리가 얼마나 비었는지 봐야지.");
        if (d == Decision.HIDE) {
            tell("등불이 멀어졌다. 발판 끝에는 강둑으로 올라가는 돌계단이 있었다.");
            tell(tied ? "민우는 묶인 손을 가슴에 붙이고 한 계단씩 옆으로 올라갔다." :
                    together ? "민우가 먼저 계단을 올라 소담의 손을 잡아 줬다." : "민우는 물살이 약해졌을 때 계단을 밟고 강둑으로 올라갔다.");
        }
        cut("loan-pier-1");
        tell("선착장 끝에서 짐꾼들이 상자를 하나 더 들고 왔다. 두 사람이 잠시 짐을 내려놓고 허리를 폈다.");
        cut("loan-pier-2");
        tell("상자 밑에 종이 한 장이 삐져나와 있었다. 짐꾼들이 다시 상자를 들자 젖은 종이가 판자 위로 펼쳐졌다.");
        if (tied) {
            cut(hide);
            tell("민우가 몸을 숙였다. 묶인 손으로 종이를 집으려면 등불 아래까지 나가야 했다.");
            think("여기서 읽을 수 있는 건 맨 위 두 줄뿐이야.");
        } else if (b == DIVE_TAKE) {
            cut("loan-detail-8");
            tell("짐꾼들이 돌아선 뒤 민우가 종이를 끌어왔다. 품에서 가장자리가 그을린 명단을 꺼내 옆에 댔다.");
            think("이미 썼다던 이름들만 이쪽 종이에선 줄이 그어져 있어.");
        } else {
            cut(hide);
            tell("바람이 종이를 밀어 왔다. 사람 이름 옆에 동그라미와 가로줄이 번갈아 그어져 있었다.");
            if (together) {
                say(SODAM, "저도 저런 종이에서 이름을 하나 받았어요.");
                say(MINU, "여기에 그 이름이 있어?");
                say(SODAM, "글씨가 번져서 잘 안 보여요.");
            }
        }
        cut("dock-load");
        tell("배에 매인 마지막 줄이 풀렸다. 샛길 안쪽에서 아이가 기침했다.");
        ask("강둑을 따라가면 배가 닿는 곳을 확인할 수 있다. 샛길로 가면 아이들을 만날 수 있지만 배는 놓친다.");
        option(Outcome.FOLLOW_BOAT, "강둑을 따라 배를 쫓는다.", together || tied ? "river-boat" : "loan-pier-6",
                together ? "민우와 소담은 나란히 강둑을 달렸다. 물길이 굽는 곳에서 배가 속도를 늦췄다."
                : tied ? "손이 묶인 민우는 넓은 둑길로 돌아갔다. 한발 늦었지만 강 건너 배를 맞는 등불이 보였다."
                : "민우는 강둑을 달렸다. 배가 굽이를 돌자 강 건너에서 등불 두 개가 마주 흔들렸다.");
        option(Outcome.ALLEY, "기침이 들린 샛길로 들어간다.", alley,
                together ? "소담이 앞장서서 골목을 돌았다. “저기요. 저 문 안에서 또 기침했어요.”"
                : "민우가 샛길로 들어섰다. 닫힌 문틈으로 아이가 낮게 이름 하나를 되뇌고 있었다.");
        late(Outcome.DEPARTED, "river-boat", "배가 굽이 너머로 사라졌다. 샛길 쪽에서도 문을 잠그는 소리가 났다.");
    }
}
