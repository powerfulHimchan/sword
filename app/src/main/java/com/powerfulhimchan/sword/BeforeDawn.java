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
import static com.powerfulhimchan.sword.Returned.Result22;
import static com.powerfulhimchan.sword.Returned.Grade;
import static com.powerfulhimchan.sword.DoNotAnswer.End;
import static com.powerfulhimchan.sword.Erased.Path;
import static com.powerfulhimchan.sword.RollCall.Mark;

/** Chapter 2B, scene 25. Never replace the earlier route history with a generic ending. */
final class BeforeDawn {
    enum Destination { NONE, OLD_FERRY, EAST_GATE }
    private final List<Card> pages = new ArrayList<>();
    private final List<List<Card>> tails = Arrays.asList(new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
    private List<Card> target = pages;
    private final String[] labels = new String[2];
    private final Destination[] destinations = new Destination[3];
    private final Path path;
    private final Route route;
    private final Outcome entry;
    private final Result22 arrival;
    private final End last;
    private final Grade grade;
    private final boolean together, captiveBoat, escape;
    private final int previous;
    private final Mark mark;
    private int pos, prompt = -1, pick = -1;
    private String art;

    BeforeDawn(OpeningStory story, SecondMinu s) {
        path = s.scene23().result();
        route = s.route;
        entry = s.scene20().outcome();
        arrival = s.scene22().result();
        last = s.scene21().end();
        grade = s.scene22().grade();
        together = story.beat == LOOP_LAND || story.beat == LOOP_WAIT || story.beat == SHED_RESCUE;
        captiveBoat = s.decision() == Decision.TIMEOUT && s.result() == Result.CAUGHT;
        escape = s.decision() == Decision.ESCAPE;
        previous = s.scene24().choice();
        mark = s.scene24().mark();
        art = s.card().image.replace(".webp", "");
        switch (s.route) {
            case FORGE -> below();
            case HUT -> river();
            case KEY -> workshop();
            case DOCK -> bridge();
        }
    }

    Card card() { return pages.get(pos); }
    String label(int i) { return labels[i]; }
    int choice() { return pick; }
    boolean choosing() { return pos == prompt; }
    boolean finished() { return pick >= 0 && pos == pages.size() - 1; }
    int duration() { return choosing() ? 5000 : 0; }
    Destination destination() { return pick < 0 ? Destination.NONE : destinations[pick]; }
    boolean chapterTitle() { return pick >= 0 && pos == pages.size() - 2; }
    boolean chapterIntro() { return finished(); }
    String chapterNumber() { return destination() == Destination.OLD_FERRY ? "제3장 C" : "제3장 D"; }
    String chapterTitleText() { return destination() == Destination.OLD_FERRY ? "옛 나루에 남은 사람들" : "동문을 여는 자"; }
    String chapterName() { return chapterNumber().substring(1) + " · " + chapterTitleText(); }
    void next() { if (!choosing() && !finished()) pos++; }
    void choose(int i) {
        if (!choosing() || i < 0 || i > 2) return;
        pick = i;
        pages.addAll(tails.get(i));
        pos++;
    }
    boolean rewind() {
        if (pick < 0) return false;
        pages.subList(prompt + 1, pages.size()).clear();
        pos = prompt;
        pick = -1;
        return true;
    }
    String save() { return pos + ":" + pick; }
    boolean restore(String state) {
        String[] f = state.split(":", -1);
        if (f.length != 2) return false;
        int page = Integer.parseInt(f[0]), decision = Integer.parseInt(f[1]);
        if (decision < -1 || decision > 2) return false;
        if (decision >= 0) {
            pos = prompt;
            choose(decision);
        }
        if (page < pos || page >= pages.size() || (pick < 0 && page > prompt)) return false;
        pos = page;
        return true;
    }

    private void cut(String name) { art = name; }
    private void tell(String text) { target.add(new Card(art, NARRATOR, "", NEUTRAL, TextKind.NARRATION, text)); }
    private void say(Speaker who, String text) {
        target.add(new Card(art, who, who.name, TENSE, TextKind.DIALOGUE, text));
    }
    private void voice(String name, String text) { target.add(new Card(art, UNKNOWN_VOICE, name, TENSE, TextKind.DIALOGUE, text)); }
    private void think(String text) { target.add(new Card(art, MINU, "민우 · 속마음", TENSE, TextKind.THOUGHT, text)); }

    private void order(String source) {
        // A new overheard clue, not prior knowledge: outsiders do not magically know the plan.
        switch (route) {
            case FORGE -> {
                voice(source, "수레는 옛 나루로 보내. 동문 쪽에는 새 명단을 가져가.");
                voice("다른 목소리", "날 밝기 전에 둘 다 도착해야 해.");
            }
            case HUT -> {
                voice(source, "강가에 남은 배들을 옛 나루로 보내라고 해.");
                voice("다른 목소리", "동문에서 명단을 확인할 동안 사람부터 옮기라는 거지?");
            }
            case KEY -> {
                voice(source, "검이 담긴 상자는 옛 나루로 보내.");
                voice("다른 목소리", "동문에는 검 말고 이름이 적힌 명단을 가져가면 되죠?");
            }
            case DOCK -> {
                voice(source, "옛 나루에 보낼 아이들은 따로 세워.");
                voice("다른 목소리", "동문에서 쓰는 명단은 제가 들고 가겠습니다.");
            }
        }
        think("옛 나루와 동문…… 두 곳에서 무슨 일이 벌어지는 거야?");
    }
    private void ask(String question, String a, String b) {
        prompt = pages.size(); tell(question);
        labels[0] = a; labels[1] = b;
    }
    private void branch(int i, Destination d, String image, String consequence) {
        destinations[i] = d;
        target = tails.get(i);
        cut(image); tell(consequence);
    }
    private void intro(Destination destination) {
        // An establishing shot at the beginning of the next chapter, not a claim
        // that Minu has already reached the place. His location remains in the saved history.
        if (destination == Destination.OLD_FERRY) {
            cut("dawn-ferry");
            tell("옛 나루에 남은 사람들");
            tell("옛 나루. 비는 조금씩 잦아들고 있었다. 빈 배 한 척이 말뚝에 묶여 있고, 창의 불은 아직 꺼지지 않았다.");
        } else {
            cut("dawn-east");
            tell("동문을 여는 자");
            tell("동문. 해가 뜨기 전, 두꺼운 문짝 사이로 가느다란 빛이 새어 나왔다.");
        }
    }
    private void fork(String question, String a, String b, String aArt, String ta, String bArt, String tb,
                      Destination timeout, String tArt, String tt) {
        ask(question, a, b);
        branch(0, Destination.OLD_FERRY, aArt, ta); intro(Destination.OLD_FERRY);
        branch(1, Destination.EAST_GATE, bArt, tb); intro(Destination.EAST_GATE);
        branch(2, timeout, tArt, tt); intro(timeout);
    }

    private void below() {
        if (path == Path.PASSAGE) {
            if (previous == 0) {
                cut("call-support");
                tell("대열이 모퉁이를 돌아 사라졌다. 민우는 김도현을 부축해 빈 감방으로 돌아와 벽에 기대게 했다.");
                cut("dawn-kim");
                voice("김도현", "얼굴은 봤다. 나를 대신해서 동문에 서려는 놈이야.");
                say(MINU, "대장님한테 이 사실을 알려야 해요.");
                voice("김도현", "그래. 하지만 나머지 다섯도 아직 잡혀 있어.");
                voice("복도 너머의 목소리", "수레부터 올려! 옛 나루에서 기다리고 있대!");
                voice("김도현", "저 수레에 타고 있겠군. 왜 다섯을 데려가는지는 모르겠어.");
                say(MINU, "아저씨, 걸으실 수 있겠어요?");
                voice("김도현", "벽을 잡으면 돼. 빠르게 갈 수는 없겠지만.");
                cut("dawn-fork");
                tell("복도 끝에서 바퀴 소리가 멀어졌다. 반대편 어두운 통로에서 찬 바람이 느껴졌다.");
                fork("수레를 따라가면 김도현을 다시 숨겨야 한다. 함께 나가면 수레를 놓친다.",
                        "김도현을 숨기고 수레를 따른다.", "김도현과 나가 형서를 찾는다.",
                        "gone-redo-2", "민우가 김도현을 벽 뒤에 숨겼다. “다시 돌아올게요.” 바퀴 소리가 난 통로를 향했다.",
                        "call-support", "민우가 김도현의 팔을 어깨에 걸쳤다. 지상으로 이어지는 길을 함께 찾기로 했다.",
                        Destination.EAST_GATE, "dawn-kim", "바퀴 소리가 끊겼다. 민우는 다친 김도현부터 지상으로 데려가기로 했다.");
            } else if (previous == 1) {
                cut("dawn-fork");
                tell("김도현을 숨긴 뒤 만복의 목소리를 따라가자 갈라진 통로가 나타났다.");
                voice("만복의 목소리", "저기, 잠깐만. 이렇게 급히 갈 일이 뭔가?");
                voice("남자", "옛 나루에 다섯을 보내야 해. 어서 걸어.");
                voice("다른 남자", "명단은 동문에서 기다리는 자에게 줘.");
                think("만복 아저씨는 저쪽으로 끌려가고 있어. 김도현 아저씨의 말을 전할 기회도 놓치면 안 돼.");
                fork("만복을 따라가면 형서에게 알리는 것이 늦어진다. 계단 쪽으로 가면 만복을 놓칠 수 있다.",
                        "만복을 따라 수레가 가는 곳으로 향한다.", "지상으로 나가 형서를 찾는다.",
                        "dawn-fork", "민우는 만복의 목소리가 들리던 통로로 들어갔다.",
                        "dawn-fork", "민우는 지상 계단을 향했다. 김도현을 숨겨 둔 벽의 위치를 기억했다.",
                        Destination.OLD_FERRY, "dawn-fork", "발소리가 멀어졌다. 민우는 만복을 부르던 방향으로 조심스레 걸음을 옮겼다.");
            } else {
                voice("짐꾼", "이 자는 나루로 보내. 애는 동문에서 쓸 수 있는지 확인해.");
                tell("김도현을 다시 붙들어 세웠다. 민우 앞에 짐꾼이 섰다.");
                voice("김도현", "……민우야. 무리하지 마.");
                say(MINU, "아저씨를 어디로 데려가려고요?");
                voice("짐꾼", "입 다물어. 짐을 옮기라면 옮겨.");
                fork("붙잡힌 채로는 둘 다 따라갈 수 없다. 어느 쪽 일을 맡을지 지금 정해야 한다.",
                        "수레를 밀겠다고 나선다.", "동문으로 보낼 짐을 들겠다고 한다.",
                        "gone-cell-8", "“수레는 제가 밀게요.” 남자가 민우를 수레 옆으로 밀었다. 김도현이 타는 곳을 보려는 생각이었다.",
                        "gone-cell-4", "민우는 동문으로 갈 짐을 맡겠다고 했다. 남자는 다른 짐꾼을 부르며 민우를 감시하게 했다.",
                        Destination.OLD_FERRY, "gone-cell-8", "남자가 민우의 등을 떠밀었다. “수레 뒤에 붙어.”");
            }
        } else if (path == Path.SMITH || path == Path.TAKEN) {
            if (previous == 0) {
                cut("call-extra-1");
                tell("만복은 등불을 더 가져오라며 작업을 늦췄다. 민우가 풀무 옆에서 시간을 기다렸다.");
                say(MANBOK, "민우야, 여기서 소란 피우지 마라. 나갈 기회가 생기면 놓치지 말고.");
            } else if (previous == 1) {
                cut("dawn-stamp");
                tell("남자가 인영이 보이지 않게 종이를 접었다. 황동 도장은 아직 작업대에 있었다.");
                tell("민우는 손바닥의 꽃잎 다섯 장을 다시 확인했다.");
                think("모양을 기억해 뒀어. 실제 도장을 가져온 건 아니야.");
                voice("경비대 차림의 남자", "이건 내가 가져간다. 저쪽도 준비해.");
            } else {
                tell("황동 도장은 남자의 손으로 돌아갔다. 만복은 작업대 위 쇠붙이를 만지작거렸다.");
            }
            cut("call-extra-3");
            voice("경비대 차림의 남자", "새 도장이 나오면 동문으로 보내. 옛 나루에 사람 실은 수레부터 올려.");
            say(MINU, "만복 아저씨…….");
            say(MANBOK, "일단 시키는 대로 하자. 여기서 둘이 다 붙잡히면 아무것도 못 해.");
            fork("짐꾼 하나는 수레 쪽으로, 다른 하나는 위층으로 향한다. 맡은 일을 바꾸려면 지금뿐이다.",
                    "만복 곁에 남아 수레 준비를 돕는다.", "동문 쪽 물건을 나르는 일을 맡는다.",
                    "call-smith", "민우는 만복 곁에 붙어 수레 쪽 짐을 들었다. 나루로 옮기는 사람들을 확인하려는 생각이었다.",
                    "call-extra-3", "민우가 위층으로 갈 짐을 맡겠다고 말했다. 남자가 바로 뒤에서 감시하며 따라왔다.",
                    Destination.OLD_FERRY, "call-extra-1", "남자는 민우를 만복 옆에 남겨 두었다. 멀리서 수레가 삐걱였다.");
        } else {
            // The other 24-A entrances did not meet Kim in the cell; retain their
            // own scene art and knowledge, including a voice instead of a face.
            if (entry == Outcome.TRACE_CART) {
                if (previous == 0) tell("이름을 부르자 발소리가 멈췄지만 대답한 사람의 얼굴은 보이지 않았다.");
                else if (previous == 1) tell("갓으로 얼굴을 가린 사람이 골목 끝으로 사라졌다.");
                else tell("호각이 잦아들자 수레 소리가 들렸다.");
            } else if (arrival == Result22.PROTECT || arrival == Result22.CAUGHT || arrival == Result22.FOLLOW) {
                if (previous == 0) tell("위층으로 뛰어가는 발소리가 끊겼다. 아직 누가 들었는지는 알 수 없었다.");
                else if (previous == 1) tell("아이의 말을 기억했다. 계단 아래에 빠지는 돌이 하나 있다고 했다.");
                else tell("아이가 남자에게 끌려가자 민우는 뒤를 돌아보았다.");
            } else {
                if (previous == 0) tell("비틀거리던 남자가 가까운 벽을 짚고 몸을 숨겼다.");
                else if (previous == 1) tell("외침에 돌아보던 남자들이 다시 움직이기 시작했다.");
                else tell("골목을 가로막은 남자들이 서로 소리를 주고받았다.");
            }
            order("가까운 곳의 남자");
            say(MINU, "두 곳을 한꺼번에 확인할 수는 없어.");
            fork("길을 살피는 사이 수레가 움직이기 시작한다. 어느 쪽 단서를 놓치더라도 하나는 따라가야 한다.",
                    "수레가 향하는 쪽의 단서를 놓치지 않는다.", "동문 명단을 가져가는 사람을 살핀다.",
                    art, "민우는 수레 소리가 나는 방향을 눈에 새겼다. 그곳으로 이어지는 길을 찾기로 했다.",
                    art, "민우는 명단을 언급한 남자의 움직임을 지켜봤다. 동문에서 벌어질 일을 확인해야 했다.",
                    Destination.EAST_GATE, art, "민우는 명단이라는 말을 잊지 않으려 되뇌었다. 수레 소리는 이미 멀어졌다.");
        }
    }

    private void river() {
        if (path == Path.MOTHER) {
            if (mark == Mark.RIGHT) {
                if (previous == 0) {
                    cut("call-hill-7");
                    tell("연우가 철용의 옆에 붙어 윗길로 올라갔다. 민우도 뒤를 따랐다.");
                    cut("gone-shore-4");
                    say(CHEOLYONG, "소담이 있는 집에 아이들을 데려다 놓자. 그동안 주민들에게도 문을 닫으라고 알릴게.");
                    cut("gone-family-7");
                    voice("연우", "엄마는요?");
                    say(MINU, "어머니가 들어가신 곳은 확인했어. 다시 찾으러 갈게.");
                    tell("철용이 가까운 집의 주민에게 연우를 맡겼다. 아이는 문 안에서 민우를 바라봤다.");
                } else if (previous == 1) {
                    cut("dawn-bridge");
                    tell("민우는 위쪽 다리를 건너 강둑을 따라 내려왔다. 철용과 연우는 반대편에 남아 있었다.");
                    cut("dawn-ferry");
                    tell("옛 나루 건물이 보였다. 아까 여자가 들어간 문은 닫혀 있었고, 매여 있던 말도 보이지 않았다.");
                    think("연우의 어머니가 아직 안에 계시려나. 바로 들어가면 들킬지도 몰라.");
                } else {
                    cut("call-continuity-1");
                    tell("민우 일행은 돌담을 벗어나 윗길로 짧게 물러섰다. 배는 강둑에 가까워졌다.");
                    say(CHEOLYONG, "애부터 안전한 데로 보내야 해.");
                    voice("연우", "엄마…….");
                    say(MINU, "어머니가 어디로 들어가셨는지는 알아. 잊지 않을게.");
                }
            } else {
                // This history has neither the child's name nor the mother's destination.
                if (previous == 0) tell("아이는 민우의 손을 놓지 않았다. 계단 위에 나타났던 옷자락이 사라졌다.");
                else if (previous == 1) tell("철용에게 아이를 맡긴 민우는 담 끝에서 강을 다시 살폈다. 어느 배가 아이의 어머니를 태웠는지는 끝내 확인하지 못했다.");
                else tell("민우는 돌담 아래로 몸을 낮췄다. 등불이 지나가기를 기다렸다.");
                say(MINU, "배를 제대로 찾았어야 했는데…….");
                think("아직 단정하면 안 돼. 다른 단서라도 찾아야 해.");
            }
            if (mark == Mark.RIGHT && previous == 0) {
                tell("집 아래 골목에서 강 쪽을 향해 누군가 큰 소리로 외쳤다.");
                order("골목 아래의 남자");
            } else order("강가에서 들리는 목소리");
            fork("옛 나루를 확인하면 동문에 소식을 전할 시간이 줄어든다. 동문으로 가면 강가의 사람들을 놓칠 수 있다.",
                    "옛 나루 쪽 사람들을 살핀다.", "동문 쪽 움직임을 확인하러 간다.",
                    mark == Mark.RIGHT && previous == 1 ? "dawn-ferry" : "dawn-bridge",
                    mark == Mark.RIGHT && previous == 1 ? "민우는 건물 밖 담과 말뚝 사이에서 몸을 낮추었다. 안에서 누가 나오는지 지켜보기로 했다."
                            : "민우는 담을 따라 내려가 다리 건너 나루로 갈 길을 살폈다.",
                    "gone-shore-4", "민우는 윗길로 향했다. 동문으로 가는 사람보다 먼저 소식을 전해야 한다.",
                    Destination.OLD_FERRY, mark == Mark.RIGHT && previous == 1 ? "dawn-ferry" : "dawn-bridge",
                    "강 쪽에서 노 젓는 소리가 다시 들렸다. 민우는 물가의 움직임을 놓치지 않기로 했다.");
        } else if (path == Path.CHASE) {
            if (previous == 0) {
                cut("call-arrest");
                say(CHEOLYONG, "네가 먼저 뛰어가면 안 돼. 이놈을 놓치면 또 도망갈 거야.");
                voice("붙잡힌 남자", "나 하나 잡는다고 뭐가 달라질 것 같아?");
                say(MINU, "제 이름을 왜 나무패에 적어 놓은 거예요?");
                voice("붙잡힌 남자", "난 패를 전해 받은 것뿐이야.");
                voice("붙잡힌 남자", "옛 나루와 동문에 보낼 몫이 따로 있다고 들었어.");
                tell("철용이 남자를 벽 쪽에 붙들었다. 민우는 손을 놓고 품속의 패를 다시 꺼냈다.");
            } else if (previous == 1) {
                cut("call-extra-5");
                tell("민우가 건진 두 번째 패의 뒷면에는 ‘동문’이라고 적혀 있었다. 철용은 뒤에서 남자와 씨름하고 있었다.");
                say(MINU, "아저씨! 여기 동문이라고 적힌 패가 또 있어요!");
                voice("철용", "알겠다! 이쪽은 내가 막아 볼게!");
            } else {
                tell("나머지 나무패는 어둠 속 물길로 떠내려갔다. 철용의 외침이 들렸다.");
                think("처음 건진 패라도 잃으면 안 돼.");
            }
            cut("dawn-tag");
            tell("민우는 제 이름이 적힌 첫 번째 나무패를 품에 넣었다. 이름을 적은 사람은 아직 모른다.");
            if (previous == 1) tell("동문이라고 적힌 두 번째 패도 함께 품었다.");
            if (previous != 0) order("골목 아래에서 들리는 남자");
            fork("철용이 있는 곳에 남아 더 캐묻거나 동문을 향할 수도 있다. 나루의 움직임도 곧 사라진다.",
                    "나무패를 가지고 옛 나루를 살핀다.", "나무패를 가지고 동문으로 향한다.",
                    "gone-shore-4", "민우는 패를 꼭 쥐고 아래쪽 길을 바라봤다. 철용에게 나루를 살피겠다고 외쳤다.",
                    "dawn-tag", "민우는 품속의 패를 확인했다. 동문에서 쓰인다는 이름과 나무패를 확인하기로 했다.",
                    Destination.EAST_GATE, "dawn-tag", "떠내려간 패를 더는 찾을 수 없었다. 민우는 손에 남은 패와 동문이라는 단서를 지키기로 했다.");
        } else if (path == Path.SILENCE) {
            if (previous == 0) tell("민우는 소담 곁에 앉은 아이를 바라봤다. 이름을 묻지 않기로 했다.");
            else if (previous == 1) tell("담 밑에 내려온 민우는 강 건너에서 들려오던 목소리를 다시 들으려 했다.");
            else tell("주민이 아이를 집 안으로 데려갔다. 말발굽 소리는 멀어졌다.");
            say(MINU, "어디로 데려간 건지부터 알아야 해.");
            order("윗길에서 내려오는 목소리");
            fork("강 쪽 소리를 따라가면 집 주변을 지키기 어렵다. 동문에 가면 배를 놓칠 수 있다.",
                    "옛 나루의 배를 살핀다.", "동문에 소식을 전할 길을 찾는다.",
                    "gone-shore-4", "민우는 집을 등지고 강으로 내려가는 길을 찾았다.",
                    "gone-shore-4", "민우는 집 앞 길을 돌아 윗길 쪽으로 향했다.",
                    Destination.OLD_FERRY, art, "아이는 아직 자신의 이름을 말하지 않았다. 민우는 들은 장소부터 확인하기로 했다.");
        } else {
            if (previous == 0) tell("민우가 이름을 누가 정하느냐고 묻자 남자가 경계하며 다가섰다.");
            else if (previous == 1) tell("민우는 동문에서 쓰던 이름이라는 말을 기억했다. 목소리가 누구 것인지는 확신하지 못했다.");
            else tell("등불이 민우가 있는 곳을 비췄다. 남자가 가까이에서 다른 사람을 불렀다.");
            order("남자");
            fork("민우는 지금 상대를 따돌리지 못했다. 우선 이름을 바꾸는 일과 사람을 옮기는 일 중 무엇을 살필지 정해야 한다.",
                    "옛 나루로 보내는 사람들에 주목한다.", "동문에서 쓰는 명단에 주목한다.",
                    art, "민우는 남자가 옛 나루를 부르는 말을 기억했다. 옮겨지는 사람들을 확인할 기회를 기다렸다.",
                    art, "민우는 동문 명단에 관한 말을 잊지 않으려 했다. 그 명단의 주인을 알아낼 기회를 기다렸다.",
                    Destination.EAST_GATE, art, "등불이 더 가까워졌다. 민우는 동문이라는 단어를 속으로 되뇌었다.");
        }
    }

    private void workshop() {
        if (!escape && path == Path.CHILDREN) {
            boolean fatherSword = entry == Outcome.SOUND_KEY;
            if (fatherSword && previous == 0) {
                cut("dawn-sword");
                tell("민우가 검을 곧추세워 담 사이를 빠져나왔다. 칼집 끝의 황동 장식이 젖어 있었다.");
                if (grade == Grade.ERASED) think("이름은 지워졌어도 아이가 말한 흠집은 남아 있어.");
                else if (grade == Grade.HIDDEN) think("희미한 이름이 남아 있어. 다시 지워지게 두면 안 돼.");
                else think("이름이 아직 읽혀. 이 검이 증거가 될 수 있겠어.");
                tell("아이들의 발소리는 앞쪽 골목으로 멀어졌다. 쪽지는 아이가 품고 있었다.");
                say(MINU, "얘들아, 잠깐만!");
                cut("dawn-children");
                tell("골목 끝 작은 빈방에 숨어 있던 세 아이가 민우를 향해 손짓했다. 민우는 입구에 서서 검을 품에 붙였다.");
                voice("아이", "형, 여기서 기다리면 아버지가 오실까요?");
                say(MINU, "어디 계신지 아직 모르겠어. 이 검은 꼭 지킬게.");
            } else if (fatherSword && previous == 1) {
                cut("call-front");
                tell("민우는 일부러 앞문 밖으로 달려나와 발소리를 끌었다. 검은 작업대에 남겨 두었다.");
                think("아이들은 쪽지를 가져갔어. 제발 무사했으면 좋겠어.");
                tell("쫓아오던 등불 두 개가 골목 중간에서 갈라졌다.");
            } else if (fatherSword) {
                cut("call-stop");
                tell("민우가 작업대의 검에서 손을 뗐다. 남자가 검을 거둬 옆 사람에게 건넸다.");
                voice("남자", "모자라던 한 자루가 여기 있었군. 이건 상자에 넣어.");
                think("아이들이 나간 샛길은 말하지 않을 거야.");
            } else if (previous == 0) {
                cut("call-lead");
                tell("민우가 앞장서 골목을 돌았다. 아이들이 뒤에서 조용히 따라왔다.");
                cut("dawn-children");
                tell("아이 셋이 문 안쪽에 몸을 낮췄다. 민우는 입구에 서서 바깥을 살폈다.");
                voice("아이", "형. 우리 이제 이름 말해도 돼요?");
                say(MINU, "그래. 하지만 지금은 조용히 있어야 해.");
            } else if (previous == 1) {
                tell("민우는 아이들을 숨겨 둔 골목 반대쪽으로 달렸다. 아직 안전한지 확인할 수 없었다.");
            } else {
                tell("골목 입구가 막혔다. 민우는 아이들이 있는 방향을 남자에게서 가리려 했다.");
            }
            order("작업장 쪽 남자");
            if (previous == 2) {
                fork("남자가 민우에게 움직이지 말라고 한다. 열린 길은 없지만 두 곳 중 하나에 관한 말을 더 들을 수 있다.",
                        "옛 나루에 보낼 짐을 살핀다.", "동문으로 갈 사람들의 말을 듣는다.",
                        art, "민우는 옮기는 짐에 주목했다. 나루 쪽에 갈 기회를 기다리기로 했다.",
                        art, "민우는 동문에 보낼 명단을 언급하는 목소리를 기억했다.",
                        Destination.OLD_FERRY, art, "남자가 짐을 옮기라며 손짓했다. 민우는 나루로 실려 갈 짐을 눈으로 확인했다.");
            } else {
                String heldArt = fatherSword && previous == 0 ? "dawn-sword" : art;
                fork("옛 나루에 끌려가는 사람을 먼저 찾을지, 동문에서 이름을 바꾼 자를 알릴지 선택해야 한다.",
                        "옛 나루로 이어진 길을 확인한다.", "동문에서 도움을 구할 길을 찾는다.",
                        heldArt, "민우는 강가로 이어지는 샛길을 찾아보기로 했다. 아이들이 나간 방향을 잊지 않으려 했다.",
                        heldArt, "민우는 동문 쪽으로 향할 길을 살피기로 했다. 아이들이 본 일을 알릴 사람이 필요했다.",
                        Destination.EAST_GATE, heldArt, "발소리가 가까워졌다. 민우는 더 늦기 전에 동문 쪽에 알릴 방법을 찾기로 했다.");
            }
        } else if (path == Path.SWORDS && !escape) {
            if (previous == 0) {
                tell("상자를 실은 배가 강을 따라 멀어졌다. 민우는 강둑을 걸어 그 배를 놓치지 않으려 했다.");
                cut("dawn-ferry");
                tell("멀리 옛 나루의 불빛이 보였다. 배가 들어갈 곳인지는 아직 확신할 수 없었다.");
            } else if (previous == 1) {
                cut("gone-shore-9");
                tell("민우는 작업장 쪽으로 돌아왔다. 비명이 그친 뒤 문 안에서 다시 발소리가 들렸다.");
                think("아이들이 어떤 상태인지 모르겠어. 먼저 살펴야 해.");
            } else {
                tell("남자의 외침에 민우가 몸을 낮췄다. 짐꾼이 부근을 살피기 시작했다.");
            }
            order("짐꾼");
            fork("배를 놓치면 갇힌 대원들이 어디로 옮겨지는지 알기 어렵다. 동문 쪽 명단도 지금 움직인다.",
                    "옛 나루의 배를 따라갈 기회를 찾는다.", "동문으로 가는 명단을 확인한다.",
                    art, "민우는 배가 향하는 쪽을 다시 살폈다. 상자의 행방을 놓치지 않기로 했다.",
                    art, "민우는 명단을 가져갈 사람의 움직임을 기억했다. 동문에서 확인하기로 했다.",
                    Destination.OLD_FERRY, art, "강가에서 물소리가 멀어졌다. 민우는 상자와 대원들이 향할 곳부터 확인하기로 했다.");
        } else {
            if (escape) {
                if (previous == 0) tell("남자는 민우와 다른 아이의 얼굴을 번갈아 살폈다. 민우는 대답한 아이가 다치지 않게 앞을 막았다.");
                else if (previous == 1) tell("깨진 나무상자 쪽으로 시선이 쏠렸다. 민우는 패를 숨긴 아이에게 말없이 기다리라는 손짓을 했다.");
                else tell("남자가 바닥에서 주운 패를 쥐었다. 아이들을 다시 일렬로 세웠다.");
            } else if (previous == 0) tell("같은 이름에 대답했던 다른 목소리가 끊겼다. 민우는 누가 대답했는지 보려고 고개를 돌렸다.");
            else if (previous == 1) tell("민우는 다른 아이가 제 이름으로 대답한 말을 똑똑히 들었다.");
            else tell("남자는 재촉했고 민우는 더 말하지 못했다.");
            voice("남자", "나루 쪽 아이들부터 보내. 나머지는 동문에서 확인해.");
            think("아이들마다 다른 곳으로 보낼 셈이야.");
            fork("아직 여기서 마음대로 나갈 수 없다. 두 무리 중 하나를 놓치지 않아야 한다.",
                    "옛 나루로 보내는 아이를 살핀다.", "동문에 갈 아이와 패를 살핀다.",
                    art, "민우는 나루로 보내려는 아이들의 모습을 기억하려 했다.",
                    art, "민우는 동문 쪽 아이가 어떤 이름을 쓰는지 알아내기로 했다.",
                    Destination.EAST_GATE, art, "남자가 아이들을 재촉했다. 민우는 동문에서 다시 확인한다는 말을 기억했다.");
        }
    }

    private void bridge() {
        if (path == Path.CAPTAIN) {
            boolean injured = previous == 2 || (previous == 1 && mark == Mark.TIMEOUT);
            boolean undiscovered = previous == 1 && mark == Mark.RIGHT;
            if (undiscovered) {
                cut("call-continuity-4");
                tell("넘어진 나무통 옆에서 형서가 검을 겨누었다. 두 남자는 서로 눈짓했다.");
                think("아직 우리가 여기 있는 줄은 몰라.");
            } else if (injured) {
                cut("call-trial-8");
                tell("형서의 왼팔에서 피가 배어 나왔다. 두 남자가 형서에게 달려들려고 한 걸음 내디뎠다.");
            } else {
                cut("call-signal-8");
                tell("형서가 검을 받아 냈다. 두 남자가 발을 물리며 서로의 얼굴을 봤다.");
            }
            voice("멀리서 들리는 목소리", "거기! 동문으로 와!");
            tell("호각이 한 번 울렸다. 두 남자는 형서와 거리를 둔 채 위쪽 길로 달아났다.");
            cut("dawn-bridge");
            tell("민우가 서진과 함께 돌계단을 올라왔다." + (together ? " 소담도 뒤따라 계단을 올랐다." : ""));
            cut(injured ? "dawn-injured" : "dawn-captain");
            if (injured) tell("형서는 검을 칼집에 넣고 작은 천으로 왼팔의 상처를 눌렀다.");
            say(HYEONGSEO, undiscovered ? "민우야? 아까 그 소리는 네가 낸 거야?" : "민우야. 다친 데는 없어?");
            say(MINU, "저는 괜찮아요. 대장님, 저 사람들 조심하셔야 해요.");
            if (injured) {
                say(HYEONGSEO, "왼팔을 조금 베였어. 움직일 수는 있어. 피부터 눌러 막아야겠어.");
                say(MINU, "대장님, 그 천을 놓지 마세요. 제가 곁에 있을게요.");
                tell("형서의 검은 칼집에 들어가 있었다. 오른손으로 천을 눌러 지혈하는 동안 민우가 곁에 섰다.");
            } else say(HYEONGSEO, "그래. 우선 여기서 벗어나자.");
            say(SEOJIN, "아까 그 아저씨…… 어제 동문에서 저를 민우라고 불렀던 사람이에요.");
            say(HYEONGSEO, "뭐? 너를 민우라고 불렀어?");
            say(MINU, "네. 저 대신 제 이름을 쓰게 했대요.");
            if (together) say(SODAM, "대장님, 저도 봤어요. 조금 전에 저쪽으로 달아났어요.");
            voice("강 쪽에서 들리는 목소리", "옛 나루로 가! 동문에 명단이 도착하면 바로 출발이다!");
            say(HYEONGSEO, "동문을 아무한테나 맡겨 둘 수 없어. 그렇다고 나루 쪽을 그냥 두기도 어렵고.");
            say(MINU, "둘 다 가려면 갈라져야겠네요.");
            say(HYEONGSEO, injured ? "아이들은 가까운 집에 먼저 들여보내자. 난 천천히 움직일 수 있어." : "아이들은 가까운 집에 먼저 들여보내자. 난 움직일 수 있으니까.");
            fork("형서를 따라가면 나루의 사람들을 놓칠 수 있다. 혼자 나루에 가면 형서에게 동문을 맡겨야 한다.",
                    "아이들을 맡긴 뒤 옛 나루를 살핀다.", "형서와 함께 동문으로 향한다.",
                    injured ? "dawn-injured" : "dawn-captain", "민우는 형서와 함께 가까운 집에 아이들을 맡기기로 했다. 그 뒤 나루로 갈 길을 살필 생각이었다.",
                    injured ? "dawn-injured" : "dawn-captain", "민우는 형서 곁을 지키기로 했다. 아이들을 안전한 집에 맡기는 것부터 시작해야 한다.",
                    Destination.EAST_GATE, injured ? "dawn-injured" : "dawn-captain", "발소리가 멀어졌다. 민우는 형서와 아이들을 먼저 안전한 곳으로 옮기기로 했다.");
        } else if (path == Path.HOME) {
            if (previous == 0) {
                cut("call-apprentice");
                say(MINU, "너도 이름을 외우라고 했어?");
                voice("앞치마를 두른 아이", "네. 동문에 가서 제가 민우라고 말해야 한대요.");
                voice("앞치마를 두른 아이", "다른 애들은 나루로 간다고 했어요.");
                say(SEOJIN, "형, 저도 저렇게 배웠어요.");
            } else if (previous == 1) {
                cut("call-extra-9");
                tell("서진이 선반 뒤쪽을 가리켰다. 지하로 이어지는 길을 열던 소리가 들렸다.");
                say(SEOJIN, "방금 안에서 나루 얘기도 들렸어요. 무슨 일인지는 모르겠어요.");
                voice("안쪽의 남자", "동문에서 부를 때까지 대기해.");
            } else {
                tell("남자가 앞치마 차림의 아이를 끌고 앞문을 나섰다. 민우는 창가에서 바로 물러났다.");
                voice("남자", "동문에 가기 전에 나루 쪽에도 전해!");
            }
            if (together) say(SODAM, "오빠, 발소리가 가까워져요.");
            think("서진 말고도 내 이름을 쓸 아이가 있어. 이대로 두면 또 누군가 대신 잡혀갈지도 몰라.");
            fork("서진과 함께 움직이면 두 방향을 동시에 볼 수 없다. 지하 쪽 사람을 찾거나 동문에 갈 아이를 따라야 한다.",
                    "지하와 나루로 이어지는 단서를 찾는다.", "아이가 향하는 동문을 확인한다.",
                    "call-extra-9", "민우는 서진에게 지하로 이어지는 길을 알려 달라고 했다. 옛 나루로 가는 사람이 있는지 살필 생각이었다.",
                    "gone-shore-9", "민우는 서진과 함께 뒷골목으로 물러났다. 동문으로 향할 길을 찾아야 한다.",
                    Destination.EAST_GATE, "gone-shore-9", "앞문의 발소리가 멀어졌다. 민우는 동문 쪽을 먼저 알아보기로 했다.");
        } else if (path == Path.CORNERED) {
            if (previous == 0) tell("남자는 자신이 민우라고 말한 두 소년을 번갈아 쳐다봤다.");
            else if (previous == 1) tell("물가로 피한 민우는 젖은 발을 돌턱 위로 올리며 서진의 손을 놓지 않았다.");
            else tell("남자가 서진을 먼저 끌고 갔다. 민우는 서진이 사라진 방향을 놓치지 않으려 했다.");
            if (together) tell("소담이 있었던 돌턱 쪽도 살폈다. 어둠 속에 누구의 모습이 있는지 분간하기 어려웠다.");
            voice("남자", "하나는 동문에 보내. 나머지는 옛 나루로 데려가.");
            fork("급히 움직이면 남자들이 따라붙는다. 먼저 어느 쪽 아이들을 찾아야 할지 결정해야 한다.",
                    "나루 쪽으로 데려가는 사람을 살핀다.", "동문 쪽으로 향하는 사람을 살핀다.",
                    art, "민우는 나루 쪽으로 향하는 발소리를 기억했다.",
                    art, "민우는 동문 쪽 사람의 옷차림과 목소리를 기억했다.",
                    Destination.EAST_GATE, art, "민우는 서진을 부르려던 말을 삼켰다. 동문에서 확인한다는 말만 기억했다.");
        } else if (captiveBoat) {
            if (previous == 0) tell("뱃사공이 줄 끝을 잡았다. 매듭이 조금 느슨해졌지만 민우는 아직 자유롭게 움직이지 못했다.");
            else if (previous == 1) tell("민우는 진짜 대장장이를 데려간다는 말을 기억했다. 손에 감긴 줄은 그대로였다.");
            else tell("대원이 매듭을 다시 조였다. 민우는 손을 움직이지 못했다.");
            voice("대원", "옛 나루에 내려. 동문에 갈 자들은 거기서 갈라진다.");
            think("배가 닿으면 기회가 있을지도 몰라.");
            fork("지금은 배에서 뛰어내릴 수 없다. 나루에 도착해서 무엇을 먼저 확인할지 정해야 한다.",
                    "옛 나루의 붙잡힌 사람들을 살핀다.", "동문으로 갈 사람들의 움직임을 살핀다.",
                    art, "민우는 나루에 옮겨지는 사람들을 알아볼 기회를 기다렸다.",
                    art, "민우는 동문으로 떠날 사람이 누군지 기억하기로 했다.",
                    Destination.OLD_FERRY, art, "뱃사공이 노를 움직였다. 민우는 나루의 도착을 기다렸다.");
        } else {
            if (previous == 0) tell("또 한 명의 민우라는 말에 남자가 돌아봤다. 민우는 뒤로 물러설 틈을 찾았다.");
            else if (previous == 1) tell("동문과 옛 나루로 아이들을 나눈다는 말을 들었다.");
            else tell("호각이 울렸다. 민우는 움직이지 않고 발소리가 지나갈 때까지 기다렸다.");
            if (together) tell("소담이 있는 쪽을 돌아보았다. 등불이 지나가는 동안 더 움직이지 않았다.");
            order("경비대 차림의 남자");
            fork("두 무리가 갈라진다. 한쪽을 살피면 다른 쪽의 일을 놓친다.",
                    "옛 나루로 보내는 아이들을 살핀다.", "동문으로 가는 아이들을 살핀다.",
                    art, "민우는 나루 쪽으로 옮겨지는 아이들의 모습을 기억하기로 했다.",
                    art, "민우는 동문에서 쓰는 이름에 관한 실마리를 놓치지 않으려 했다.",
                    Destination.EAST_GATE, art, "발소리가 멀어졌다. 민우는 동문에 관한 말을 되뇌었다.");
        }
    }

    static final String[] SHORTCUTS = {
        "25-A  벽 너머의 사람", "25-A  도장과 수레", "25-B  연우의 어머니", "25-B  놓친 배",
        "25-B  이름이 적힌 패", "25-C  검을 가지고 탈출", "25-C  검을 두고 탈출",
        "25-C  검을 실은 배", "25-D  형서와 재회", "25-D  형서의 부상", "25-D  또 다른 제자"
    };
    static SecondMinu preview(OpeningStory story, int n) {
        int[] from = {0,1,2,2,3,4,4,7,8,8,9};
        int[] chosen = {0,1,1,0,0,0,1,0,0,2,0};
        SecondMinu s = RollCall.preview(story, from[n]);
        while (!s.choosing()) {
            if (s.playing()) s.scene24().answer(n == 3 ? -1 : 1);
            else s.next();
        }
        s.choose(chosen[n]);
        while (!s.finished()) {
            if (s.playing()) s.scene24().answer(1);
            else s.next();
        }
        s.start25(story);
        return s;
    }
}
