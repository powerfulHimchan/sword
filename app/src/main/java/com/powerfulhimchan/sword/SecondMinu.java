package com.powerfulhimchan.sword;

import java.util.ArrayList;
import java.util.List;

import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;
import static com.powerfulhimchan.sword.OpeningStory.Speaker.*;
import static com.powerfulhimchan.sword.OpeningStory.Expression.*;

/** Scene 19 keeps the scene 18 endpoint as its save anchor and rewind history. */
final class SecondMinu {
    enum Route { FORGE, HUT, KEY, DOCK }
    enum Result { PENDING, MEMORIZED, MISSED, SPOTTED, CROSSED, CAUGHT }
    enum Decision {
        NONE, STAIRS, FOLLOW_KEY, DISTRACT, RETREAT, WINDOW, WAIT,
        SIGNAL, TOOLS, GIRL, REPORT, ESCAPE, CARGO, SEARCH, HIDE, TIMEOUT
    }

    static boolean continues(Beat b) { return b.isRiverChapter() && b.isEnding(); }
    static void preview(OpeningStory story, int shortcut) {
        story.previewLanding(switch (shortcut) {
            case 0 -> LandingSample.STREET;
            case 1 -> LandingSample.FIRE;
            case 2, 3 -> LandingSample.FILE;
            case 4 -> LandingSample.ROPE;
            default -> throw new IllegalArgumentException();
        });
        // Use the real scene 18 transitions so the back button has a complete history.
        while (!continues(story.beat)) {
            Beat b = story.beat;
            if (b.action() != null) story.finishAction(b, shortcut != 3);
            else if (b.isLandingChoice()) {
                LandingChoice choice = switch (b) {
                    case LANE_PICK -> LandingChoice.LANE_FOLLOW;
                    case BEACON_PICK -> LandingChoice.BEACON_TREEWAY;
                    case WORK_PICK -> LandingChoice.WORK_RUIN;
                    default -> throw new IllegalStateException(b.name());
                };
                story.chooseLanding(b, choice);
            } else {
                story.beat = b.next(story);
                if (b == story.beat) throw new IllegalStateException(b.name());
            }
        }
    }

    static final class Card {
        final String image, label, text;
        final Speaker speaker;
        final Expression face;
        final TextKind kind;

        Card(String image, Speaker speaker, String label, Expression face, TextKind kind, String text) {
            this.image = image + ".webp";
            this.speaker = speaker;
            this.label = label;
            this.face = face;
            this.kind = kind;
            this.text = text;
        }
    }

    private final List<Card> script = new ArrayList<>();
    private String art;
    private int index, trial = -1, prompt = -1;
    private final Beat origin;
    final Route route;
    private Result result = Result.PENDING;
    private Decision decision = Decision.NONE;
    private final Decision[] options = new Decision[3];
    private final String[] endings = new String[3];
    final String[] labels = new String[2];

    SecondMinu(OpeningStory story) {
        origin = story.beat;
        if (!continues(origin)) throw new IllegalArgumentException(origin.name());
        route = switch (origin) {
            case LANE_FOLLOW, SCRAP_RUN, LANE_REPORT, REPORT_GO, LANE_LATE, THREAD_BLOCK, SCRAP_LATE -> Route.FORGE;
            case BEACON_TREEWAY, DIVE_TREE, THREAD_UP, SCRAP_RESCUE, BEACON_HILL,
                    DIVE_FAR, SHED_WATCH, SKIFF_FLOOD, SHED_WAIT -> Route.HUT;
            case WORK_HAND, WORK_RUIN, WORK_LATE, WORK_ANGRY, RUSE_GUARD -> Route.KEY;
            default -> Route.DOCK;
        };
        switch (route) {
            case FORGE -> forge(story);
            case HUT -> hut(story);
            case KEY -> workshop();
            case DOCK -> dock(story);
        }
    }

    private BorrowedName continuation;
    private DoNotAnswer latest;
    private BeforeDawn beforeDawn;
    boolean in25() { return beforeDawn != null; }
    BeforeDawn scene25() { return beforeDawn; }
    void start25(OpeningStory story) {
        if (origin != story.beat || !in24() || in25() || !finished()) throw new IllegalStateException();
        beforeDawn = new BeforeDawn(story, this);
    }
    private RollCall rollCall;
    boolean in24() { return rollCall != null; }
    RollCall scene24() { return rollCall; }
    void start24(OpeningStory story) {
        if (origin != story.beat || !in23() || in24() || !finished()) throw new IllegalStateException();
        rollCall = new RollCall(story, this);
    }

    private Erased erased;
    boolean in23() { return erased != null; }
    Erased scene23() { return erased; }
    void start23(OpeningStory story) {
        if (origin != story.beat || !in22() || in23() || !finished()) throw new IllegalStateException();
        erased = new Erased(story, this);
    }

    private Returned returned;

    boolean in22() { return returned != null; }
    Returned scene22() { return returned; }
    void start22(OpeningStory story) {
        if (origin != story.beat || !in21() || in22() || !finished()) throw new IllegalStateException();
        returned = new Returned(story, this);
    }

    boolean in21() { return latest != null; }
    DoNotAnswer scene21() { return latest; }
    void start21(OpeningStory story) {
        if (origin != story.beat || !in20() || in21() || !finished()) throw new IllegalStateException();
        latest = new DoNotAnswer(story, this);
    }

    boolean in20() { return continuation != null; }
    BorrowedName scene20() { return continuation; }
    boolean comparing() { return !in21() && in20() && continuation.comparing(); }
    String label(int i) { return in25() ? beforeDawn.label(i) : in24() ? rollCall.label(i) : in23() ? erased.label(i) : in22() ? returned.label(i) : in21() ? latest.label(i) : in20() ? continuation.labels[i] : labels[i]; }

    void start20(OpeningStory story) {
        if (origin != story.beat || in20() || !finished()) throw new IllegalStateException();
        continuation = new BorrowedName(story, this);
    }

    Card card() { return in25() ? beforeDawn.card() : in24() ? rollCall.card() : in23() ? erased.card() : in22() ? returned.card() : in21() ? latest.card() : in20() ? continuation.card() : script.get(index); }
    boolean playing() { return in25() ? false : in24() ? rollCall.playing() : in23() ? erased.playing() : in22() ? returned.playing() : in21() ? latest.task() != DoNotAnswer.Task.NONE : in20() ? comparing() : index == trial; }
    boolean choosing() { return in25() ? beforeDawn.choosing() : in24() ? rollCall.choosing() : in23() ? erased.choosing() : in22() ? returned.choosing() : in21() ? latest.choosing() : in20() ? continuation.choosing() : index == prompt; }
    boolean finished() { return in25() ? beforeDawn.finished() : in24() ? rollCall.finished() : in23() ? erased.finished() : in22() ? returned.finished() : in21() ? latest.finished() : in20() ? continuation.finished() : decision != Decision.NONE; }
    Result result() { return result; }
    Decision decision() { return decision; }
    int duration() { return in25() ? beforeDawn.duration() : in24() ? rollCall.duration() : in23() ? erased.duration() : in22() ? returned.duration() : in21() ? latest.duration() : choosing() ? 5000 : playing() ? 8000 : 0; }
    void next() {
        if (in25()) beforeDawn.next();
        else if (in24()) rollCall.next();
        else if (in23()) erased.next();
        else if (in22()) returned.next();
        else if (in21()) latest.next();
        else if (in20()) continuation.next();
        else if (!playing() && !choosing() && !finished()) index++;
    }

    private void cut(String name) { art = name; }
    private void narrate(String text) { script.add(new Card(art, NARRATOR, "", NEUTRAL, TextKind.NARRATION, text)); }
    private void say(Speaker who, Expression face, String text) {
        String label = who == PORTER ? "짐꾼" : who == APPRENTICE ? "소년" : who.name;
        script.add(new Card(art, who, label, face, TextKind.DIALOGUE, text));
    }
    private void child(String text) { script.add(new Card(art, UNKNOWN_VOICE, "아이", TENSE, TextKind.DIALOGUE, text)); }
    private void think(String text) { script.add(new Card(art, MINU, "민우 · 속마음", TENSE, TextKind.THOUGHT, text)); }
    private void challenge(String line) { trial = script.size(); narrate(line); }
    private void choice(String line, Decision first, String a, String firstEnd,
                        Decision second, String b, String secondEnd, String late) {
        prompt = script.size();
        narrate(line);
        options[0] = first; options[1] = second; options[2] = Decision.TIMEOUT;
        labels[0] = a; labels[1] = b;
        endings[0] = firstEnd; endings[1] = secondEnd; endings[2] = late;
    }

    void finish(Result outcome) {
        if (in20() || !playing() || outcome == Result.PENDING) return;
        boolean dockResult = outcome == Result.CROSSED || outcome == Result.CAUGHT;
        if (dockResult != (route == Route.DOCK)) return;
        result = outcome;
        if (dockResult) afterDock(); else afterWindow();
        index++;
    }

    void choose(int option) {
        if (in25()) { beforeDawn.choose(option); return; }
        if (in24()) { rollCall.choose(option); return; }
        if (in23()) { erased.choose(option); return; }
        if (in22()) { returned.choose(option); return; }
        if (in21()) { latest.choose(option); return; }
        if (in20()) { continuation.choose(option); return; }
        if (!choosing() || option < 0 || option > 2) return;
        decision = options[option];
        if (decision == Decision.WINDOW) cut("loan-shack-6");
        if (decision == Decision.TIMEOUT && route == Route.HUT) cut("loan-shack-8");
        if (decision == Decision.DISTRACT && route == Route.FORGE) cut("loan-road-6");
        if (decision == Decision.TIMEOUT && result == Result.SPOTTED) cut("loan-road-4");
        if (decision == Decision.HIDE) cut("loan-pier-5");
        if (decision == Decision.DISTRACT && route == Route.DOCK) cut("dock-steel");
        if (decision == Decision.TOOLS) cut("loan-detail-4");
        if (decision == Decision.SIGNAL && origin == WORK_ANGRY) cut("loan-shop-7");
        if (decision == Decision.TIMEOUT && route == Route.KEY && origin != RUSE_GUARD) cut("loan-shop-8");
        if (decision == Decision.WAIT) cut("hut-unlock");
        if (decision == Decision.STAIRS) cut("smith-stairs");
        if (route == Route.FORGE && decision == Decision.FOLLOW_KEY) cut("loan-detail-2");
        narrate(endings[option]);
        index++;
    }

    boolean rewind() {
        if (in25()) {
            if (beforeDawn.rewind()) return true;
            beforeDawn = null;
        }
        if (in24()) {
            if (rollCall.rewind()) return true;
            rollCall = null;
        }
        if (in23()) {
            if (erased.rewind()) return true;
            erased = null;
        }
        if (in22()) {
            if (returned.rewind()) return true;
            returned = null;
        }
        if (in21()) {
            if (finished()) {
                latest.rewind();
                return true;
            }
            latest = null;
        }
        if (in20()) {
            if (finished()) {
                continuation.rewind();
                return true;
            }
            continuation = null;
        }
        if (!finished()) return false;
        script.remove(index);
        art = script.get(prompt).image.replace(".webp", "");
        decision = Decision.NONE;
        index = prompt;
        return true;
    }

    String save() { return origin.name() + "/" + index + "/" + result + "/" + decision
            + (in20() ? "|" + continuation.save() : "") + (in21() ? "|" + latest.save() : "")
            + (in22() ? "|" + returned.save() : "")
            + (in23() ? "|" + erased.save() : "") + (in24() ? "|" + rollCall.save() : "") + (in25() ? "|" + beforeDawn.save() : ""); }

    static SecondMinu restore(OpeningStory story, String state) {
        if (!continues(story.beat) || state == null) return null;
        int split = state.indexOf('|');
        String[] parts = (split < 0 ? state : state.substring(0, split)).split("/", -1);
        if (parts.length != 4 || !parts[0].equals(story.beat.name())) return null;
        SecondMinu s = new SecondMinu(story);
        try {
            int page = Integer.parseInt(parts[1]);
            Result result = Result.valueOf(parts[2]);
            Decision choice = Decision.valueOf(parts[3]);
            if (result != Result.PENDING) {
                if (s.trial < 0 || page <= s.trial) return null;
                s.index = s.trial;
                s.finish(result);
                if (s.result != result) return null;
            }
            if (choice != Decision.NONE) {
                if (s.prompt < 0 || page != s.prompt + 1) return null;
                s.index = s.prompt;
                for (int i = 0; i < 3; i++) if (s.options[i] == choice) s.choose(i);
                if (s.decision != choice) return null;
            }
            if (page < 0 || page >= s.script.size()) return null;
            s.index = page;
            if (split >= 0) {
                if (!s.finished()) return null;
                s.start20(story);
                int tail = state.indexOf('|', split + 1);
                if (!s.continuation.restore(state.substring(split + 1, tail < 0 ? state.length() : tail))) return null;
                if (tail >= 0) {
                    if (!s.finished()) return null;
                    s.start21(story);
                    int end = state.indexOf('|', tail + 1);
                    if (!s.latest.restore(state.substring(tail + 1, end < 0 ? state.length() : end))) return null;
                    if (end >= 0) {
                        if (!s.finished()) return null;
                        s.start22(story);
                        int next = state.indexOf('|', end + 1);
                        if (!s.returned.restore(state.substring(end + 1, next < 0 ? state.length() : next))) return null;
                        if (next >= 0) {
                            if (!s.finished()) return null;
                            s.start23(story);
                            int call = state.indexOf('|', next + 1);
                            if (!s.erased.restore(state.substring(next + 1, call < 0 ? state.length() : call))) return null;
                            if (call >= 0) {
                                if (!s.finished()) return null;
                                s.start24(story);
                                int dawn = state.indexOf('|', call + 1);
                                if (!s.rollCall.restore(state.substring(call + 1, dawn < 0 ? state.length() : dawn))) return null;
                                if (dawn >= 0) {
                                    if (!s.finished()) return null;
                                    s.start25(story);
                                    if (!s.beforeDawn.restore(state.substring(dawn + 1))) return null;
                                }
                            }
                        }
                    }
                }
            }
            return s;
        } catch (IllegalArgumentException invalidSave) {
            return null;
        }
    }

    private boolean withCaptain() {
        return origin == LANE_REPORT || origin == REPORT_GO || origin == THREAD_BLOCK;
    }

    private boolean withSodam() { return origin == LANE_FOLLOW || origin == LANE_LATE; }

    private void forge(OpeningStory story) {
        switch (origin) {
            case SCRAP_RUN -> {
                cut("smith-wall");
                narrate("지름길 끝에서 민우가 숨을 골랐다. 뒷문 앞에 서 있던 두 사람이 처마 밑으로 들어섰다.");
            }
            case LANE_FOLLOW -> cut("lane-pair");
            case LANE_LATE -> {
                cut("lane-wall");
                narrate("소담이 발을 거두는 순간, 길고양이 한 마리가 수레 밑에서 튀어나왔다.");
                say(WATCHMAN, ANGRY, "쯧. 고양이잖아.");
                narrate("두 사람이 모퉁이를 돌고 나서야 민우는 소담과 함께 대장간 쪽으로 움직였다.");
            }
            case SCRAP_LATE -> {
                cut("list-fire");
                narrate("민우가 문을 받쳐 주자 철용이 기침하는 주민을 업고 나왔다. 소담도 이웃의 손을 잡고 있었다.");
                say(CHEOLYONG, TENSE, "여긴 내가 맡을게. 너희 대장간으로 갔다는 그 사람부터 찾아봐.");
                cut("smith-wall");
                narrate("지름길을 달려온 민우가 뒷담에 몸을 붙였다. 처마 아래에서 말소리가 들렸다.");
            }
            default -> {
                cut("guard-meet");
                if (origin == THREAD_BLOCK) {
                    narrate("소담을 지키는 철용을 뒤로하고 민우는 순찰 중인 형서를 찾았다.");
                    say(MINU, TENSE, "대장님, 아이들을 데려가는 사람들이 있어요. 나루 쪽이에요.");
                    say(HYEONGSEO, TENSE, "방금 나루에서 수상한 짐꾼 하나가 대장간 쪽으로 갔다는 얘길 들었어. 같이 가자.");
                } else if (origin == LANE_REPORT) {
                    narrate("민우는 골목 입구에서 형서를 찾아 경비대원 이야기를 전했다. 소담은 문을 열어 준 이웃에게 맡겼다.");
                    say(HYEONGSEO, TENSE, "누군지 내가 직접 볼게. 뒷문으로 가자.");
                }
                cut("smith-wall");
                narrate("대장간 뒤편에서 형서가 걸음을 멈췄다. 등불 아래 드러난 경비대원의 얼굴을 보자 눈매가 가늘어졌다.");
                say(HYEONGSEO, TENSE, "저 사람, 오늘 초소를 비우면 안 되는 사람인데…….");
            }
        }
        cut("smith-rear");
        say(WATCHMAN, TENSE, "왜 이렇게 늦었어?");
        // On the stakeout route, the girl was put on the boat rather than escaping.
        boolean girlEscaped = story.riverChoice != RiverChoice.HIDE;
        say(PORTER, TENSE, girlEscaped
                ? "일이 좀 꼬였습니다. 나루에서 애 하나가 도망치는 바람에……."
                : "나루에서 애를 태운 배는 출발했습니다. 그런데 누가 갈대밭 쪽에서 지켜보는 것 같았습니다.");
        say(WATCHMAN, TENSE, girlEscaped ? "그래서? 잡았어?" : "그래서? 누군지 확인했어?");
        say(PORTER, SAD, girlEscaped ? "아직 못 찾았습니다." : "확인하지 못했습니다.");
        say(WATCHMAN, TENSE, "하아…… 됐어. 일단 들어가.");
        cut("smith-rap");
        narrate("경비대원이 뒷문을 두 번 두드렸다. 안에서 빗장이 풀렸다. 두 사람이 들어가자 문이 다시 닫혔다.");
        think("안에서 문을 열어 줬어.");
        think("만복 아저씨가 저 사람들을 들여보내실 리가 없는데…….");
        if (withSodam()) {
            cut("lane-wall");
            say(SODAM, TENSE, "오빠. 저 사람들 따라가려고요?");
            say(MINU, TENSE, "안에 내가 아는 분이 계셔. 무사하신지만 확인할게.");
            say(SODAM, TENSE, "……저도 같이 갈래요.");
        }
        if (withCaptain()) say(HYEONGSEO, TENSE, "난 앞문을 볼게. 넌 여기서 안을 살펴봐. 위험하면 바로 불러.");
        cut("smith-wall");
        narrate("민우는 처마 밑 작은 창으로 다가갔다. 찢어진 창호지 틈으로 화롯불이 새어 나왔다.");
        cut("smith-stairs");
        narrate("벽에 붙어 있던 선반이 앞으로 밀려 있었다. 흩어진 연장들 사이로 처음 보는 계단이 땅 밑까지 이어졌다.");
        cut("smith-captive");
        narrate("만복은 모루 옆에 앉아 있었다. 경비대원이 바로 뒤에 버티고 섰다.");
        think("만복 아저씨……!");
        say(PORTER, TENSE, "그래서 얼마나 더 걸립니까?");
        say(MANBOK, TENSE, "아까도 말하지 않았나. 이걸 보고 똑같이 만들려면 시간이 필요하다고.");
        say(WATCHMAN, NEUTRAL, "날이 밝기 전까지는 끝내셔야 합니다.");
        say(MANBOK, ANGRY, "그렇게 급하면 처음부터 제대로 된 대장장이를 찾아오지 그랬나.");
        cut("smith-call");
        say(WATCHMAN, ANGRY, "민우야!");
        cut("smith-gasp");
        narrate("민우가 반사적으로 입을 틀어막았다.");
        say(WATCHMAN, ANGRY, "민우야! 거기서 뭐 하고 있어? 올라오라니까!");
        think("내가 여기 있는 걸 어떻게…….");
        say(UNKNOWN_VOICE, TENSE, "네…….");
        cut("smith-double");
        narrate("계단에서 검은 머리의 소년이 올라왔다. 민우 또래였다. 소년의 허리엔 민우와 똑같은 갈색 앞치마가 매여 있었다.");
        say(WATCHMAN, NEUTRAL, "이 아이가 만들던 겁니다. 어디가 잘못됐는지 좀 봐 주시죠.");
        say(MANBOK, SURPRISED, "……이걸 네가 만들었느냐?");
        say(APPRENTICE, TENSE, "네.");
        say(MANBOK, NEUTRAL, "어디서 배웠어?");
        say(APPRENTICE, SAD, "아버지가 대장장이셨어요.");
        say(MANBOK, SAD, "그래…….");
        boolean knows = story.whistleChoice == WhistleChoice.OTHER_MORE;
        if (withSodam() && knows) {
            cut("lane-wall");
            say(SODAM, SURPRISED, "서진 오빠……!");
            say(MINU, SURPRISED, "저 아이가 서진이야?");
            say(SODAM, SAD, "네. 저희랑 같이 있던 오빠예요.");
        } else {
            think(knows ? "소담이가 말한 서진이라는 아이가…… 저 아이일까?" : "저 아이가 왜 내 이름을 쓰고 있는 거지?");
            think("게다가 저 앞치마는…….");
        }
        cut("smith-fingers");
        say(MANBOK, NEUTRAL, "손 좀 이리 줘 보거라.");
        say(knows && withSodam() ? SEOJIN : APPRENTICE, SURPRISED, "네……?");
        narrate("만복이 소년의 손을 펼쳤다. 손끝마다 천이 감겨 있었다.");
        say(MANBOK, SAD, "많이 아팠겠구나.");
        say(knows && withSodam() ? SEOJIN : APPRENTICE, SAD, "…….");
        say(PORTER, TENSE, "쓸 만합니까?");
        say(MANBOK, TENSE, "이건 못 쓰겠어.");
        say(WATCHMAN, NEUTRAL, "그럼 새로 만드셔야겠군요.");
        say(MANBOK, ANGRY, "내가 만들 테니 이 아이는 보내 줘.");
        say(WATCHMAN, TENSE, "그건 제가 결정할 수 있는 일이 아닙니다.");
        cut("smith-key");
        narrate("경비대원이 품에서 열쇠 하나를 꺼내 만복에게 보여 주었다. 만복의 얼굴이 굳었다.");
        say(MANBOK, SURPRISED, "자네들…… 이걸 어디서 났나?");
        say(WATCHMAN, TENSE, "그건 모르셔도 됩니다.");
        say(MANBOK, ANGRY, "이게 어디에 쓰이는 물건인지 내가 모를 거라고 생각하나?");
        say(WATCHMAN, NEUTRAL, "알고 계시니 설명할 필요가 없겠군요.");
        think("아저씨가 저 열쇠를 아신다고?");
        cut("smith-wall");
        narrate("대원이 열쇠를 작업대에 내려놓았다. 등을 보일 때만 꾹 누르고, 어깨를 돌리면 손을 떼세요. 8초 안에 총 3초 동안 열쇠를 살펴보세요.");
        challenge("창틈으로 열쇠를 살펴보세요.");
    }

    private void afterWindow() {
        if (result == Result.SPOTTED) {
            cut("smith-seen");
            say(WATCHMAN, ANGRY, "거기 누구야!");
            say(WATCHMAN, ANGRY, "밖에 누가 있는 것 같아. 나가 봐!");
            cut("smith-wall");
            if (withSodam()) say(MINU, TENSE, "소담아, 저 담 끝에서 기다려. 빨리!");
            choice("뒷문이 열린다. 창가에 남으면 안을 더 볼 수 있지만 등불을 피할 곳이 없다.",
                    Decision.DISTRACT, "골목에 돌을 던져 시선을 돌린다.", "짐꾼이 돌 소리를 쫓아갔다. 창 안에서 소년이 민우와 눈을 맞추더니 계단 아래를 가리켰다.",
                    Decision.RETREAT, "담 끝까지 물러난다.", "민우가 담을 돌아서자 창문이 닫혔다. 빗속에서 멀어지는 수레 소리만 들렸다.",
                    "등불이 얼굴을 비췄다. 짐꾼이 민우의 팔을 낚아챘다.");
            return;
        }
        if (result == Result.MEMORIZED) {
            cut("smith-back");
            think("둥근 손잡이에 꽃무늬가 있어. 한쪽이 살짝 깨졌고…… 톱니 세 개의 높이가 제각각이야.");
        } else {
            cut("smith-wall");
            think("아…… 조금만 더 봤으면 됐는데.");
        }
        cut("smith-taps");
        narrate("만복이 모루를 두드렸다. 땅, 땅.");
        narrate("잠시 뒤, 한 번 더. 땅.");
        cut("smith-lesson");
        narrate("처음 망치를 잡던 날에도, 저 소리가 났다.");
        say(MANBOK, NEUTRAL, "민우야. 내가 이렇게 두 번 두드리고, 잠깐 쉬었다가 한 번 더 두드리면 어떻게 하라고 했지?");
        say(MINU, NEUTRAL, "하던 일을 멈추고 뒤로 물러나요.");
        say(MANBOK, HAPPY, "그래. 위험한 게 떨어지거나 튈 수도 있으니까.");
        say(MINU, NEUTRAL, "그냥 말로 알려 주시면 되잖아요.");
        say(MANBOK, HAPPY, "네가 망치질할 때 내 말이 들리긴 하더냐?");
        say(MINU, SAD, "……아뇨.");
        cut("smith-glance");
        narrate("빗소리가 다시 귀에 들어왔다. 만복의 시선이 창호지에 비친 민우의 그림자에 잠시 머물렀다.");
        think("아저씨가…… 내가 여기 있는 걸 알고 계셔.");
        think("물러나라는 거야?");
        narrate("뒷문 밖에서 수레바퀴가 삐걱거렸다.");
        say(PORTER, NEUTRAL, "수레 준비됐습니다.");
        say(WATCHMAN, TENSE, "그럼 내려가시죠. 나머지는 아래에서 하시면 됩니다.");
        cut("smith-below");
        narrate("소년이 먼저 계단 아래로 내려갔다. 그 뒤를 짐꾼과 만복이 따라 내려가자 선반이 천천히 제자리로 움직였다.");
        cut("loan-road-2");
        narrate("경비대원은 열쇠를 챙겨 열린 뒷문을 나섰다. 밖에 기다리던 덮개 씌운 수레를 끌고 골목으로 향했다.");
        if (withSodam()) {
            say(MINU, TENSE, "소담아, 뒷집에 불 켜진 거 보이지? 거기 가서 대장님을 불러 달라고 해.");
            cut("loan-detail-9");
            narrate("소담이 뒷집으로 들어가는 걸 보고 민우는 열린 문 앞으로 다가갔다.");
        }
        if (withCaptain()) {
            cut("loan-road-8");
            narrate("앞문 쪽에서 형서가 문고리를 흔들었다. 안쪽에선 아직도 빗장이 걸려 있었다.");
        }
        cut("smith-stairs");
        choice("선반이 닫히면 계단이 막힌다. 지금 안으로 들어가면 열쇠를 가져간 대원을 놓친다.",
                Decision.STAIRS, "만복을 따라 지하로 내려간다.", "민우가 몸을 밀어 넣자 등 뒤에서 선반이 맞물렸다. 아래에서 소년의 목소리가 들렸다. “거기…… 혹시 민우예요?”",
                Decision.FOLLOW_KEY, "열쇠를 든 경비대원을 미행한다.", "모퉁이 너머에서 대원이 열쇠를 꺼냈다. 수레 덮개 밑에서 누군가 손을 내밀었다.",
                "민우가 머뭇거리는 사이 수레를 끌던 경비대원이 모퉁이에서 뒤돌아봤다. 민우와 눈이 마주쳤다. “거기 서!”");
    }

    private void hut(OpeningStory story) {
        boolean knows = true;
        switch (origin) {
            case BEACON_HILL, BEACON_TREEWAY -> {
                if (origin == BEACON_HILL) {
                    cut("lamp-skiff");
                    narrate(story.canCrossByBoat() ? "산등성이 너머에 묶어 둔 배는 무사했다. 뱃사공이 노를 저어 큰 나무 아래로 다가갔다."
                            : "산등성이를 돌아 어부에게 작은 배를 빌렸다. 강을 건너자 큰 나무 아래 희미한 불빛이 보였다.");
                }
                cut("lamp-shadow");
                say(BOATMAN, TENSE, "난 배를 붙들고 있겠네. 발밑 조심하게.");
                narrate("민우가 젖은 뿌리를 밟고 뭍에 올랐다.");
            }
            case THREAD_UP, SCRAP_RESCUE -> {
                cut("thread-bridge");
                narrate("돌다리를 건너 강을 따라 내려가자 큰 나무 아래 오두막이 보였다. 철용이 길목에 멈춰 섰다.");
                say(CHEOLYONG, TENSE, "사람이 오면 내가 기침할게. 넌 창문 쪽으로 가 봐.");
            }
            case SHED_WAIT -> {
                cut("shed-window");
                narrate("소담이 몸을 숨기는 걸 보고 민우는 건물 뒤로 돌아갔다. 진흙 위 작은 발자국이 큰 나무까지 이어졌다.");
            }
            case DIVE_TREE -> {
                knows = false;
                cut("lamp-skiff");
                narrate("민우는 늘어진 나뭇가지 아래 배를 묶고 물가로 올라섰다. 오두막 안에서 톡, 톡 소리가 났다.");
            }
            case DIVE_FAR, SHED_WATCH, SKIFF_FLOOD -> {
                knows = false;
                cut("thread-bridge");
                narrate("마을 높은 길에서 만난 어부가 상류의 돌다리를 가리켰다. 민우는 강을 건너 나무 사이로 난 길을 따라 내려갔다.");
                narrate("선착장 쪽으로 가려는데 가까운 오두막 안에서 작은 기침 소리가 났다.");
            }
            default -> throw new IllegalStateException();
        }
        cut("hut-tree");
        narrate("문은 밖에서 잠겨 있었다. 창호지 한쪽이 바스락거리더니 창살 사이로 작은 손이 보였다.");
        cut("hut-talk");
        say(MINU, TENSE, "안에 누구 있어?");
        child("…….");
        say(MINU, NEUTRAL, "괜찮아. 널 도와주려고 왔어.");
        cut("hut-boy");
        child("……누나가 보냈어요?");
        if (knows) {
            say(MINU, SURPRISED, "혹시 누나 이름이 소담이야?");
            child("누나 알아요?");
        } else {
            say(MINU, NEUTRAL, "누나도 여기 있었어?");
            child("네. 아저씨들이 따로 데려갔어요.");
        }
        cut("hut-hand");
        narrate("아이가 손목을 내밀었다. 빨간 실팔찌가 살을 파고들고 있었다.");
        child("이거 좀 풀어 주시면 안 돼요?");
        say(MINU, SAD, "많이 아파?");
        child("네. 그런데 끊으면 안 돼요.");
        say(MINU, NEUTRAL, "왜?");
        cut("hut-band");
        child("누나가 만들어 준 거예요.");
        if (origin == THREAD_UP) {
            cut("thread-red");
            narrate("창고 앞에서 소담이 하던 말이 떠올랐다.");
            say(SODAM, SAD, "다시 만나면 조금 느슨하게 해 주려고 했는데…….");
        }
        cut("hut-loosen");
        narrate("민우가 손톱 끝으로 매듭을 조금씩 밀었다. 실과 손목 사이로 손가락 하나가 들어갈 틈이 생겼다.");
        say(MINU, NEUTRAL, "이만하면 어때?");
        child("이젠 안 아파요.");
        cut("hut-boy");
        child("아저씨들이 저보고 아침에 배를 타야 한대요.");
        say(MINU, TENSE, "어디로 가는데?");
        child("몰라요. 그런데 거기 가면 제 이름을 말하면 안 된대요.");
        say(MINU, TENSE, "그럼 뭐라고 하래?");
        child("아직 안 정해졌대요.");
        think("아직…… 안 정해졌다고?");
        cut("hut-men");
        if (origin == THREAD_UP || origin == SCRAP_RESCUE) narrate("길목에서 철용의 마른기침이 들렸다. 두 남자가 나란히 오두막을 향해 걸어오고 있었다.");
        else narrate("물가 쪽에서 등불을 든 남자와 그 일행이 다가왔다.");
        say(DOOR_VOICE, TENSE, "명단은 받았어?");
        say(PARTNER, TENSE, "아직입니다. 이름이 하나 더 필요하답니다.");
        choice("못 하나가 빠진 창살이 흔들린다. 뜯으면 바로 들킨다. 문이 열릴 때까지 기다리면 아이가 먼저 끌려갈 수도 있다.",
                Decision.WINDOW, "창살을 뜯고 아이를 꺼낸다.", "나무가 갈라졌다. 민우가 아이를 받아 안자마자 두 남자가 창 쪽으로 돌아섰다.",
                Decision.WAIT, "나무 뒤에 숨어 문이 열리길 기다린다.", "한 남자가 자물쇠를 풀었다. 다른 남자가 배를 대러 내려가자 문 앞에 한 사람만 남았다.",
                "문이 벌컥 열렸다. 한 남자가 아이를 안고 다른 쪽 문으로 나갔다. 창살에 빨간 실 한 올이 걸려 있었다.");
    }

    private void workshop() {
        switch (origin) {
            case WORK_HAND, WORK_LATE -> {
                if (origin == WORK_HAND) {
                    cut("key-pass");
                    say(RIVER_MAN, NEUTRAL, "이걸 가지고 먼저 출발해.");
                    say(PARTNER, TENSE, "원래 있던 건 어떻게 합니까?");
                    say(RIVER_MAN, NEUTRAL, "그건 내가 돌려주지. 교대하기 전에 가져다 놔야 하니까.");
                    think("교대?");
                } else {
                    cut("key-runner");
                    narrate("발소리가 벌써 선착장 끝까지 멀어졌다. 남자는 원래 열쇠만 소매 속에 넣었다.");
                    say(RIVER_MAN, ANGRY, "뭘 그렇게 꾸물거려? 배 놓칠 뻔했잖아.");
                }
                cut("key-girl");
                say(MINU, TENSE, "이제 약속을 지켜 주세요.");
                say(RIVER_MAN, NEUTRAL, "무슨 약속?");
                say(MINU, ANGRY, "이 아이를 보내 주기로 했잖아요!");
                say(RIVER_MAN, NEUTRAL, "그래. 보내 줘야지.");
                say(RIVER_MAN, TENSE, "동생이 있는 곳으로 데려다줘.");
                say(MINU, SURPRISED, "잠깐만요. 그게 무슨…….");
                cut("key-exit");
                choice(origin == WORK_HAND ? "남자가 아이를 데리고 나간다. 지금 뒤따라가면 원래 열쇠를 어디에 돌려주는지 알아낼 수 없다."
                                : "아이를 데려가는 남자가 문턱을 넘는다. 복제 열쇠를 든 사람은 이미 떠났다. 원본을 가진 남자만 남는다.",
                        Decision.GIRL, "아이의 손을 잡고 함께 가겠다고 한다.", "아이가 민우의 소매를 꼭 잡았다. 남자가 문을 막았다. “둘이 같이 가려면 한 가지 더 해 줘야겠는데.”",
                        Decision.FOLLOW_KEY, "남아서 원래 열쇠의 행방을 확인한다.", "문이 닫히자 남자가 원본을 기름종이에 쌌다. “초소 뒤에 배를 대. 교대 전에 들러야 해.”",
                        "아이가 문밖으로 끌려갔다. 남자가 작업장 문을 닫고 빗장을 걸었다.");
            }
            case WORK_RUIN, WORK_ANGRY -> {
                boolean deliberate = origin == WORK_RUIN;
                cut("key-file");
                if (deliberate) {
                    say(RIVER_MAN, TENSE, "……일부러 그런 거냐?");
                    say(MINU, TENSE, "손이 미끄러졌어요.");
                    say(RIVER_MAN, ANGRY, "내가 아까부터 네 손만 보고 있었는데?");
                    cut("key-wrist");
                    narrate("남자가 민우의 손목을 움켜쥐었다. 줄을 놓고도 한참 동안 손을 뺄 수 없었다.");
                    say(RIVER_MAN, ANGRY, "다시 만들어. 또 실수하면 저 아이부터 데려갈 거야.");
                    narrate("남자가 민우의 등 뒤에 자리를 잡았다. 출입문까지 가려면 그를 지나쳐야 한다.");
                } else {
                    say(RIVER_MAN, TENSE, "먼저 온 녀석도 꼭 거기서 실수하더군.");
                    say(MINU, SURPRISED, "서진이라는 아이 말이에요?");
                    say(RIVER_MAN, ANGRY, "……그 이름은 어떻게 알았지?");
                    cut("key-girl");
                    narrate("남자의 시선이 아이에게 옮겨 갔다. 아이가 벽에 바짝 붙었다.");
                    say(MINU, TENSE, "제가 물어봤어요. 어디가 잘못됐는지 알아야 하니까요.");
                }
                cut("key-file");
                choice(deliberate ? "남자가 뒤를 지킨다. 다시 만들면 시간을 벌 수 있지만, 아이를 먼저 내보내려면 지금 감시를 따돌려야 한다."
                                : "남자가 아이에게 다가간다. 다시 작업하면 시선을 돌릴 수 있다. 아이에게 신호를 보내면 둘 다 들킬 수 있다.",
                        Decision.TOOLS, "다른 쇳조각을 달라고 한다.", "“다른 쇳조각 좀 주세요.” 남자가 재료를 찾는 사이 민우가 미완성 열쇠들을 늘어놓았다. 세 번째 톱니 아래에만 같은 자국이 있었다. 줄이 아니라 못 끝으로 새긴 점이었다.",
                        Decision.SIGNAL, "아이에게 문 쪽으로 가라고 눈짓한다.",
                        deliberate ? "민우가 고개를 돌리자마자 남자가 작업대와 문 사이를 막아섰다. “어딜 보니?”" : "민우가 줄을 바닥에 떨어뜨렸다. 남자가 돌아보는 사이 아이가 문 뒤로 몸을 옮겼다.",
                        "남자가 아이를 문밖의 동료에게 넘겼다. “다 만들 때까지 따로 둬.”");
            }
            case RUSE_GUARD -> {
                cut("key-news");
                say(RIVER_MAN, TENSE, "몇 명이나?");
                say(PARTNER, TENSE, "확인한 건 두 명입니다.");
                say(RIVER_MAN, TENSE, "우리 쪽 사람이야?");
                say(PARTNER, TENSE, "그건 아직…….");
                think("우리 쪽 사람이라고? 경비대 안에도 한패가 있다는 거야?");
                say(RIVER_MAN, ANGRY, "그럼 뭘 보고 있어. 누구인지부터 알아봐!");
                cut("key-runner");
                narrate("달려 나가는 남자가 작업장 문을 활짝 열어 두었다. 아이가 민우의 옷자락을 당겼다.");
                choice("문밖은 선착장이다. 지금 빠져나가면 대장간 소식을 놓친다. 남으면 다시 문이 잠길 수 있다.",
                        Decision.ESCAPE, "아이와 함께 문을 빠져나간다.", "둘은 문밖의 빈 수레 뒤로 몸을 숨겼다. 젖은 판자 사이로 두 켤레의 짚신이 다가왔다.",
                        Decision.REPORT, "남아서 대장간 소식을 더 듣는다.", "문밖에서 숨찬 목소리가 들렸다. “한 명은 확실합니다. 저희가 열쇠를 맡긴 대원입니다.”",
                        "남자가 발로 문을 밀어 닫았다. “기다릴 시간이 없겠어. 너 혼자 시작해.”");
            }
            default -> throw new IllegalStateException();
        }
    }

    private boolean together() { return origin == LOOP_LAND || origin == LOOP_WAIT || origin == SHED_RESCUE; }

    private void dock(OpeningStory story) {
        cut("whistle-dock");
        switch (origin) {
            case LOOP_LAND -> narrate("소담이 풀린 밧줄을 슬며시 뱃전에 내려놓았다. 민우는 소담을 등 뒤에 세우고 작업장 쪽으로 걸었다.");
            case LOOP_WAIT -> {
                cut("knot-talk");
                narrate("샛길로 접어들자 남자가 앞서 걸었다. 민우는 소매에 감춰 둔 밧줄을 벗고 소담의 손목에 남은 매듭도 풀어 줬다.");
                say(MINU, TENSE, "발을 맞춰야 해. 내가 움직일 때만 따라와.");
            }
            case LOOP_SPLIT -> narrate("갈림길 끝에서 민우를 끌고 가던 남자가 멈췄다. 소담이 사라진 길은 작업장 뒤편으로 이어져 있었다.");
            case LOOP_BLOCK -> narrate("소담을 데리고 앞서 가는 남자의 등이 멀어졌다. 민우는 소매에 감춘 밧줄을 빼며 샛길로 한 걸음 물러났다.");
            case LOOP_LOCATION -> {
                cut("knot-plank");
                narrate("배가 멈추자 민우가 짧은 줄을 잡아당겼다. 매듭은 풀렸지만 소담은 이미 남자에게 이끌려 선착장 끝을 돌고 있었다.");
            }
            case LOOP_TAKEN -> think("배가 사라진 곳에 등불이 하나 더 있어. 저 끝까지 가면 소담이가 탄 배를 볼 수 있을지도 몰라.");
            case LOOP_LOST -> narrate("남자가 민우를 작업장 벽에 기대 세웠다. 손목은 여전히 묶여 있었다. 민우는 소담이 사라진 선착장 끝을 살폈다.");
            case SKIFF_HIDE -> {
                cut("skiff-shoe");
                narrate("배가 선착장에 닿았다. 짐이 들리는 순간 민우는 짚 아래에서 빠져나와 낮은 뱃전을 넘어갔다.");
            }
            case SKIFF_ROW -> narrate("민우가 강을 건너 선착장 기둥에 배를 묶었다. 멀리서 뱃전을 두드리는 다급한 소리가 들렸다.");
            case SKIFF_LATE -> narrate("남자들이 배 옆에서 민우를 붙잡아 두 손을 묶었다. 두 사람이 민우를 배에 태우고 강을 건너 선착장에 내렸다.");
            case BEACON_EXPOSED, BEACON_LATE, BEACON_REEDS -> {
                cut("lamp-skiff");
                if (origin != BEACON_REEDS) narrate("뱃사공은 등불을 끄고 노로 갈대를 밀어냈다. 뒤따라오던 불빛이 큰 물길 쪽으로 멀어졌다.");
                say(BOATMAN, TENSE, "저 기둥 뒤로 올라가게. 난 여기서 배를 잡고 있겠네.");
                narrate("민우가 선착장 아래 사다리에 발을 디뎠다.");
            }
            case CHASE_SIGNAL -> narrate("갈대밭을 가리키던 소담의 손을 떠올리며 민우는 어부에게 강을 건너게 해 달라고 부탁했다. 작은 배가 선착장 아래에 닿았다.");
            case DIVE_TAKE -> narrate("민우는 명단을 품에 밀어 넣고 빈 수레 뒤로 굴러 들어갔다. 배로 가는 길은 막혔다.");
            case DIVE_LATE -> narrate("명단이 재가 되어 흩어졌다. 두 사람이 물가로 내려온 사이 민우는 선착장 위로 기어올랐다.");
            case DIVE_CHASE -> narrate(story.bankChoice == BankChoice.DIKE
                    ? "민우는 갈대 사이로 몸을 빼 어부에게 도움을 청했다. 강을 건너 선착장에 내릴 때까지 뒤를 돌아보지 못했다."
                    : "민우는 갈대 사이로 돌아 물속에 잠긴 사다리를 붙잡았다. 남자가 배를 살피는 사이 선착장 위로 올라섰다.");
            case SHED_RESCUE -> {
                cut("shed-rescued");
                narrate("짐을 내려놓는 소리에 맞춰 민우가 창살을 비틀었다. 못이 빠지자 민우는 소담의 손을 잡아 주며 창턱 아래로 내려오게 도왔다.");
                say(SODAM, TENSE, "저 아저씨들이 작업장 뒤쪽에서 왔어요. 그쪽에 동생이 있는지도 확인해 봐요.");
            }
            case SHED_LATE -> {
                cut("shed-out");
                narrate("문이 열리자 남자가 소담을 데리고 나왔다. 창문 아래서 기다리던 민우는 두 사람이 돌아선 모퉁이를 살폈다.");
            }
            case SHED_LOST -> narrate(story.bankChoice == BankChoice.DIKE
                    ? "민우는 둑 아래에서 그물을 걷던 어부에게 사정을 설명했다. 건너편에 내려 보니 등불 하나가 아직 선착장 끝에 남아 있었다."
                    : "민우가 불빛을 따라 배를 대고 선착장에 올랐다. 젖은 판자 위에 작은 발자국이 이어졌다.");
            default -> throw new IllegalStateException(origin.name());
        }
        cut("dock-haul");
        narrate("좁은 길로 두 남자가 무거운 나무 상자를 맞들고 들어섰다.");
        say(UNKNOWN_VOICE, ANGRY, "그쪽 좀 비켜!");
        say(PARTNER, TENSE, "조심해. 안에 든 게 뭔지는 알고 있지?");
        cut("dock-steel");
        narrate("상자가 기울 때마다 쇠붙이가 맞부딪혔다. 철그렁.");
        think("저 소리…….");
        think("여러 자루의 검을 한꺼번에 옮길 때 나는 소리랑 비슷한데?");
        if (origin == LOOP_SPLIT || origin == LOOP_LOST || origin == SKIFF_LATE)
            narrate("남자가 짐을 받치려고 민우의 팔을 놓았다. 두 손이 묶인 채로 지나갈 수 있는 곳은 작업장 벽을 따라 난 좁은 길뿐이었다.");
        if (together()) say(MINU, TENSE, "소담아, 저 소리에 맞춰서 한 발씩. 할 수 있지?");
        cut("dock-haul");
        narrate("‘철그렁’이 뜰 때마다 한 번씩 누르세요. 8초 안에 세 걸음을 옮기세요. 두 번 어긋나면 들킵니다.");
        challenge("상자 소리에 맞춰 이동하세요.");
    }

    private void afterDock() {
        if (result == Result.CAUGHT) {
            cut("dock-look");
            narrate("짐꾼이 걸음을 멈췄다. 발밑에서 젖은 판자가 길게 삐걱거렸다.");
            say(UNKNOWN_VOICE, ANGRY, "거기, 누구야?");
            choice(together() ? "소담이 민우 뒤로 숨었다. 대답하면 위치가 드러난다. 더 물러나면 물가다." : "등불이 다가온다. 대답하면 위치가 드러난다. 더 물러나면 물가다.",
                    Decision.DISTRACT, "상자가 기울었다고 외친다.", "두 남자가 반사적으로 상자를 내려다봤다. 뚜껑 한쪽이 들리며 나란히 놓인 칼집들이 보였다.",
                    Decision.HIDE, "부두 아래 발판으로 내려간다.", "발판이 깊이 잠겼다. 차가운 강물이 무릎을 넘었지만 등불은 머리 위로 지나갔다.",
                    "등불이 민우의 얼굴 앞에서 멎었다. 짐꾼이 작업장 쪽으로 소리쳤다. “이리 와 봐!”");
            return;
        }
        cut("dock-load");
        narrate(together() ? "소담이 민우와 나란히 마지막 판자를 밟았다. 두 사람은 작업장 뒤편에 무사히 닿았다."
                : "세 번째 쇳소리에 민우가 모퉁이를 돌았다. 작업장 뒤쪽에 배 한 척이 매여 있었다.");
        say(PARTNER, TENSE, "검은 이 배로 옮겨. 애들은 저쪽 샛길로 데려오고.");
        if (origin == DIVE_TAKE) think("명단은 무사해. 저 배까지 확인할 수 있다면…….");
        if (together()) say(SODAM, TENSE, "오빠, 저쪽에서 기침 소리 안 들려요?");
        choice("상자를 실은 배가 곧 떠난다. 샛길을 확인하고 돌아올 시간은 없다.",
                Decision.CARGO, "검을 실은 배의 목적지를 엿듣는다.", "사공이 뱃줄 하나를 걷어 올렸다. “검을 초소에 내려놓으면 애들은 어디로 보내지?”",
                Decision.SEARCH, "아이들이 온다는 샛길로 간다.", "담장 너머로 작은 목소리가 새어 나왔다. “이름을 잊어버리면 어떻게 해요?”",
                "배가 떠나고 샛길에 빗장이 걸렸다. 작업장 안에서 망치 소리가 두 번 울렸다.");
    }
}
