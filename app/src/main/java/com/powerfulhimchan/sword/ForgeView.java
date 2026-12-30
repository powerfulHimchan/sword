package com.powerfulhimchan.sword;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.LruCache;
import android.view.MotionEvent;
import android.view.View;

import java.io.IOException;
import java.io.InputStream;
import java.util.WeakHashMap;

import static com.powerfulhimchan.sword.OpeningStory.Beat;
import static com.powerfulhimchan.sword.OpeningStory.Cut;

final class ForgeView extends View {
    private final LruCache<String, Bitmap> art = new LruCache<>(5);
    private final SceneTone sceneTone;
    private final WeakHashMap<Bitmap, ColorFilter> toneByBitmap = new WeakHashMap<>();
    ColorFilter toneFor(Bitmap bitmap) { return toneByBitmap.get(bitmap); }
    private final Paint paint = new Paint(Paint.FILTER_BITMAP_FLAG);
    private final Rect source = new Rect();
    private final RectF frame = new RectF();
    private final RectF inset = new RectF();
    private Bitmap illustration;
    private Bitmap detail;
    private Bitmap entryInk;
    private boolean focusRight;
    private boolean ropeInset;
    private boolean lowering;
    private Beat scene;
    private Cut sceneCut;
    private Bitmap[] poses;
    private SceneAction.Gaze gaze;
    private int currentPose;
    private boolean warning;
    private SceneAction.Gaze drawnGaze;
    private StampScene stamp;
    private SceneDrag drag;
    private LandingView landing;
    private boolean compareSeals;
    private float minimumAspect;
    private Runnable search;
    private boolean searchHint;
    private int searchFinger = -1;
    private float searchDownX, searchDownY;
    private boolean clothInset;
    private boolean nameClueInset;

    ForgeView(Context context) {
        super(context);
        try { sceneTone = SceneTone.load(context.getAssets().open("scene-tone.tsv")); }
        catch (IOException e) { throw new IllegalStateException("Missing scene tone calibration", e); }
        setId(R.id.scene_art);
        setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_YES);
    }

    void show(OpeningStory story) {
        Beat beat = story.beat;
        Cut cut = story.currentCut();
        scene = beat;
        sceneCut = cut;
        gaze = drawnGaze = null;
        poses = null;
        currentPose = -1;
        warning = false;
        stamp = null;
        search = null;
        searchHint = false;
        searchFinger = -1;
        clothInset = beat == Beat.CELLAR_RED || beat == Beat.CELLAR_CHOICE;
        nameClueInset = beat == Beat.SCRAP_CIRCLES || beat == Beat.SCRAP_MARK
                || beat == Beat.SCRAP_NO || beat == Beat.SCRAP_JAEI
                || beat == Beat.SCRAP_ME || beat == Beat.SCRAP_MORE;
        drag = null;
        landing = null;
        setClickable(false);
        setFocusable(false);
        minimumAspect = switch (cut) {
            // The falling tag is just inside the left edge. Keep it in frame on tall phones.
            case PAPER_DESK, PAPER_MUD, PAPER_SCRAP, PAPER_NEWS, THREAD_TALK,
                    THREAD_RED, THREAD_BRIDGE, LANE_PAIR, LANE_WALL, LAMP_SKIFF,
                    LAMP_HUT, LAMP_SHADOW, DIVE_SHEET, DIVE_FIRE, DIVE_TAKEN, DIVE_BURNED, DIVE_WATER,
                    SHED_OUT, SHED_WINDOW, SKIFF_SHOE, WORK_PIER, WORK_ROOM,
                    WORK_KEYS, WORK_TALK, WORK_FILE, WORK_COPY, WORK_ORIGINAL, WORK_REPORT,
                    LOOP_BOAT, LOOP_BOAT_BOUND, LOOP_DOCK, BEAM_ZERO, BEAM_ONE, BEAM_TWO,
                    BEAM_THREE, BEAM_FOUR, BEAM_FIVE, GUARD_MEET, GUARD_ASK,
                    GUARD_GO -> .96f;
            case FORGE_DROP, RECORD_NOTE, ENTRY_PAGE, CELLAR_CRATES, CELLAR_CHOICE,
                    LOWER_ROPE, ROPE_PULL, MINU_THROW, MINU_THROW_HIGH, HURT_THROW,
                    CAPTAIN_THROW, UPSTREAM, UPSTREAM_DROP, HAUL,
                    CATCH_THROW, CATCH_THROW_HIGH, CATCH_CURRENT, CATCH_CURRENT_HIGH,
                    TREE_HIT, TREE_HIT_HIGH, ROPE_DRIFT, ROPE_FLOOD, ROPE_LIFT, ROPE_LIFT_HIGH,
                    STOREHOUSE_DOOR, STOREHOUSE_WINDOW, STOREHOUSE_BOOST, STOREHOUSE_PUSH,
                    DOOR_LIFT, DOOR_OPEN, ROPE_WINDOW, WINDOW_EXIT, SORE_HAND,
                    CARRY_ROPE, CARRY_BLANKET, DIKE_VILLAGE, DOOR_ADVICE,
                    VILLAGE_HOUSE_EVACUATION, BRIDGE_MINU_ARRIVES, BRIDGE_SECOND_LIGHT,
                    BRIDGE_HANDOFF, BRIDGE_SWORD_TRANSFER, BRIDGE_RETURN, BRIDGE_LISTEN,
                    TWO_LANTERNS, OVER_RAIL, SAFE_DECK, WRAP_BLANKET, WRAP_CLOAK,
                    POINT_BLANKET, POINT_CLOAK, GUARD_POST, GUARD_POST_WAIT,
                    ARRIVAL, REQUEST, CAPTAIN_LEAVES -> 1f;
            case CART_CHASE, CART_PUSH, CART_BARRIER, CART_WHEEL, SODAM_COVER,
                    SODAM_WRIST, SODAM_NAME, SODAM_SHOCK, SODAM_TREE, LOG_OPEN,
                    LOG_ASK, LOG_BACK, LOG_WRITE, LOG_PAGE, LOG_WATCH,
                    LOG_ROUTE, LOG_SAIL, LOG_REEDS, PIER_PORTER, PIER_HANDS,
                    PIER_KEY, PIER_DEAL, PIER_WHISPER, PIER_WIND, PIER_CRATE,
                    PIER_WILLING, PIER_CAPTIVE, SODAM_FIRE, SODAM_ROAD, SODAM_APART,
                    REED_RUN, REED_BOAT, REED_EMPTY, PIER_TOPPLE, PIER_UNTIE,
                    REED_LOST,
                    LIST_FIRE, LIST_PORTER, LIST_JAEI, FERRY_SHELTER, FERRY_MAP,
                    FERRY_TAIL, TRAIL_FORK, TRAIL_CART, TRAIL_TAKEN, WHISTLE_RUN,
                    WHISTLE_OAR, WHISTLE_POST, WHISTLE_DOCK, WHISTLE_TIE, WHISTLE_HIDE,
                    WHISTLE_MEN, WHISTLE_HEAR, WHISTLE_GIRL, COPY_PROMISE, COPY_IRON,
                    COPY_EYE, KNOT_TALK, KNOT_PLANK, KNOT_GUARD, KNOT_HIDE,
                    OTHER_CRATE, OTHER_MEMORY -> .96f;
            case RIVER_TITLE, RIVER_ALLEY, RIVER_HAT, RIVER_HIDE, RIVER_MEETING,
                    RIVER_SHOCK, RIVER_LAMP, RIVER_COVER, RIVER_ANSWER, RIVER_ORDER,
                    RIVER_BOAT, RIVER_STEPS, RIVER_HAND, RIVER_GIRL, RIVER_QUIET,
                    RIVER_SISTER, RIVER_KNOT, RIVER_LIGHT, RIVER_LOOSE, RIVER_ESCAPE,
                    RIVER_WATCH, RIVER_BOARD, RIVER_CAUGHT, RIVER_SHIELD, RIVER_CHOICE,
                    DIKE_BRIDGE, ROPE_HOOK, BLANKET,
                    BOAT_MEMORY, BOAT_BELL, BOAT_MOORED, PIER, PIER_HIGH, BELL, BELL_HIGH,
                    SIGNAL_RETURN, SIGNAL_RETURN_HIGH, SIGNAL_BELL, SIGNAL_BELL_HIGH,
                    DESK_KEY, SEAL_DRAWER, OPEN_DRAWER, DESK_PAPER, CLOAK_BACK, CLOAK_TURN,
                    STORE_DUCK, CLOAK_SHADOW, CLOAK_LOOK, LOOK_SHOP, LOOK_STREET, LOOK_PLAYER,
                    SMITH_SIGNAL, LEDGER_SEARCH, TICKET_MARK, TICKET_MEMORY, TICKET_NUMBER,
                    FORGE_FLEE, FORGE_BUNDLE, FORGE_TICKET,
                    ESCORT_FAMILY, ESCORT_CROWD, ESCORT_SLEEVE, ESCORT_ALLEY, ESCORT_GRAB,
                    ESCORT_REVEAL, ESCORT_WALL, ESCORT_GLARE, ESCORT_SPARKS, ESCORT_WARNING,
                    ESCORT_ORDER, ESCORT_STAIRS, ESCORT_RAIL, ESCORT_SHEATH, ESCORT_TURN,
                    ESCORT_FORK, ESCORT_REPORT, ESCORT_TRAIL, ESCORT_EMPTY, ESCORT_LATE,
                    WITNESS_LOCK, WITNESS_BROWSE, WITNESS_ENTRANCE, WITNESS_SCORCHED,
                    WITNESS_FLAME, WITNESS_BOUND, WITNESS_PASS_EMPTY, WITNESS_READ_EMPTY,
                    WITNESS_FORK_EMPTY, WITNESS_EXCHANGE, WITNESS_WOUND, WITNESS_FLEE,
                    WITNESS_QUESTION, WITNESS_KNEEL, WITNESS_SHAME, WITNESS_DUSK,
                    WITNESS_HOOD, WITNESS_HEIGHT, WITNESS_LAMP, WITNESS_WATCH,
                    WITNESS_PASS, WITNESS_READ, WITNESS_FORK, WITNESS_DOOR,
                    WITNESS_SHOW, WITNESS_SLEEVE, WITNESS_FREE, WITNESS_OFFER,
                    WITNESS_WRIST, WITNESS_RELEASE, WITNESS_TAIL, WITNESS_CLOAK,
                    WITNESS_REST, WITNESS_MEET, WITNESS_NEWS, WITNESS_CHASE,
                    WITNESS_OUTSIDE, WITNESS_WAREHOUSE, WITNESS_POUND, WITNESS_SHELF,
                    WITNESS_SECRET, WITNESS_STUN,
                    CELLAR_ARRIVE, CELLAR_GREET, CELLAR_ROOM, CELLAR_ASH,
                    CELLAR_CLOTH, CELLAR_BLANK, CELLAR_DESCENT, CELLAR_TURN,
                    CELLAR_GATE, CELLAR_PULL, CELLAR_PROP, CELLAR_BREAK,
                    CELLAR_FORGE, CELLAR_TOOLS, CELLAR_BOY, CELLAR_TWINS,
                    CELLAR_CALM, CELLAR_APRON, CELLAR_REGISTER, CELLAR_LOCKS,
                    CELLAR_FILE, CELLAR_RAID, CELLAR_HIDE, CELLAR_KEY,
                    CELLAR_HOLDER, CELLAR_ARMORY, CELLAR_RACK, CELLAR_MATCH,
                    CELLAR_RUTS, CELLAR_HANDS, CELLAR_POINT, CELLAR_SIDE,
                    CELLAR_SLEEVE, CELLAR_THREE, CELLAR_CAUGHT, CELLAR_RUN,
                    CELLAR_BOUND, CELLAR_WARN, CELLAR_OPEN, CELLAR_GIVE,
                    CELLAR_BANNER, CELLAR_ALERT, CELLAR_BRUISE, CELLAR_FLEE,
                    CELLAR_BANDAGE, CELLAR_THINK, CELLAR_TUNNEL, CELLAR_SHADOW,
                    ENTRY_PIN, ENTRY_ROPE, ENTRY_TIED, ENTRY_DRAWER,
                    ENTRY_LIFT, ENTRY_CAPTAIN, ENTRY_COVER, ENTRY_COUGH,
                    ENTRY_STUB, ENTRY_BURNT, ENTRY_RETURN, ENTRY_EMPTY,
                    ENTRY_WATCH, ENTRY_KNIFE, ENTRY_KNOCK, ENTRY_POCKET,
                    ENTRY_FLEE, ENTRY_ASH, ENTRY_LISTEN, ENTRY_HIDE,
                    ENTRY_ALLEY, ENTRY_CLIMB, ENTRY_FACE, ENTRY_REACH,
                    ENTRY_DUEL, ENTRY_TWIST, ENTRY_KNEEL, ENTRY_SPLIT,
                    ENTRY_TRAIL, ENTRY_ENTER, ENTRY_ASSIGN, ENTRY_STEPS,
                    ENTRY_HELP, ENTRY_PARTNER, ENTRY_SOOT,
                    EMBER_HANDOVER, EMBER_LOCKED, EMBER_PRY, EMBER_RAISE_KEY,
                    EMBER_GLANCE, EMBER_UNLOCK, EMBER_RIP, EMBER_TIP,
                    EMBER_BOLT, EMBER_CART_HOLD, EMBER_FORK, EMBER_SMOKE,
                    EMBER_TAKE, EMBER_PASS, EMBER_BROWSE, EMBER_ROW,
                    EMBER_CAUGHT, EMBER_LEAVE, EMBER_FLOOR, EMBER_TABLE,
                    EMBER_SAFE, EMBER_CHAR, EMBER_DAMAGED, EMBER_BLOCK,
                    EMBER_HANDS, EMBER_BEHIND, EMBER_GRIP, EMBER_SHOUT,
                    EMBER_PARRY, EMBER_OPEN, EMBER_SHUTTER, EMBER_CALL,
                    EMBER_DISTRACT,
                    RECORD_COINS, RECORD_KEYS, RECORD_DEMAND, RECORD_FREE, RECORD_BIND,
                    RECORD_READ, RECORD_TEAR, RECORD_DRAIN, RECORD_ESCAPE, RECORD_POUCH,
                    RECORD_STANDOFF, RECORD_SPILL, RECORD_SHOUT, RECORD_ARRIVE, RECORD_EXIT, RECORD_PEEK,
                    RECORD_UNTIE, RECORD_PLAN, RECORD_HIDE, RECORD_ENTRY, RECORD_FALL,
                    RECORD_LAMP, RECORD_DESK, RECORD_PAGE, RECORD_CONCEAL,
                    ALLEY_DETAILS, ALLEY_PAIR, ALLEY_PUSH,
                    ALLEY_HANDOFF, ALLEY_CORNER, ALLEY_FACE, ALLEY_ROPE, ALLEY_CART, ALLEY_HIDE,
                    ALLEY_KNOT, ALLEY_LISTEN, ALLEY_EMPTY, ALLEY_RETURN, ALLEY_SCOLD, ALLEY_RUSH,
                    SEARCH_POUCH, SEARCH_WRISTS, SHADOW_WARN, SHADOW_FOLLOW, APPROACH_DOOR, APPROACH_WINDOW,
                    FIRE_FRONT, FIRE_ARRIVE, FIRE_CAPTAIN, FIRE_PUSH, FIRE_WINDOW, FIRE_LOWER,
                    FIRE_SAFE, FIRE_WHISPER, FIRE_BAR, FIRE_CRASH, FIRE_DISTRACT, FIRE_RALLY,
                    FIRE_HANDOFF, FIRE_LOOK, FIRE_GAP, FIRE_OPEN -> .96f;
            case FORGERY, LEDGER_PAGE -> .78f;
            // Keep the sword near the edge in frame on tall screens.
            case MINU_LEAVES -> .93f;
            case VILLAGE_REUNION, VILLAGE_FAMILY_JAEI, VILLAGE_ASK, VILLAGE_HANDOFF,
                    RETURN_TO_FAMILY, WIND, WIND_HURT, PIER_ASCENT,
                    DIKE_PARTY, DIKE_SUPPORT, GROUP_STANDING, GROUP_SEATED, REUNION,
                    FORGE_STARTLE, LEDGER_KNOCK, LEDGER_SHOWN, LEDGER_HIDDEN,
                    TWO_BOOK, TWO_EMPTY, TWO_TALK, TWO_PIN, RECALL_GUARD, RECALL_WINDOW,
                    RECALL_SHOCK, KEY_SHELF, KEY_BOX,
                    KEY_EMPTY, ALARM_DOOR, ALARM_FORK, ALARM_FORK_EMPTY, ALARM_SMOKE -> .91f;
            default -> 0f;
        };
        compareSeals = beat == Beat.CASE_COMPARE || beat == Beat.CASE_MATCH;
        // Keep the framing and costumes identical when the controls appear.
        // After a failed push, the narrow-gap cut shows the partially opened exit.
        illustration = switch (cut) {
            case FIRE_PUSH -> effortFrame("door", 0);
            case CART_PUSH -> effortFrame("cart", 0);
            default -> sceneImage(cut, story.repair);
        };
        // Full square paintings use one fixed square viewport. Previously the
        // per-cut aspect hints could zoom/crop adjacent images differently on tall phones.
        if (illustration.getWidth() == illustration.getHeight()) minimumAspect = 1f;
        entryInk = cut == Cut.ENTRY_PAGE ? image("entry-ink.webp") : null;
        focusRight = cut == Cut.ROPE_DRIFT || cut == Cut.ROPE_FLOOD
                || cut == Cut.ROPE_LIFT || cut == Cut.ROPE_LIFT_HIGH
                || cut == Cut.FUGITIVE;
        lowering = cut == Cut.LOWER_ROPE || cut == Cut.LOWER_ROPE_HURT;
        ropeInset = beat == Beat.RESCUE_LOWER;
        detail = null;
        String description = cut.description;
        if (beat == Beat.REPAIRING || beat == Beat.LANE) {
            switch (story.repair) {
                case GRIP -> {
                    detail = image("wrapped-grip.webp");
                    description += ". 확대 컷에 적갈색 가죽끈을 교차해 감은 손잡이가 보인다.";
                }
                case SCABBARD -> {
                    detail = image("bound-scabbard.webp");
                    description += ". 확대 컷에 검은 손잡이와 짧은 황갈색 가죽끈으로 묶은 칼집 장식이 보인다.";
                }
                default -> { }
            }
        } else if (beat == Beat.WINDOW_SCRATCH && story.jaeiHurt()) {
            detail = image("palm-scratch.webp");
            description += ". 확대 컷에 재이의 손바닥에 난 가느다란 상처가 보인다.";
        } else if (clothInset) {
            detail = image(Cut.CELLAR_CLOTH.asset);
            description += ". 작업대 아래로 붉은 꽃무늬가 있는 천이 삐져나와 있다.";
        } else if (ropeInset) {
            detail = image(story.ledgeFlooded() ? "rope-lower-reach-high.webp" : "rope-lower-reach.webp");
            description += ". 확대 컷에 물에 닿기 전 나루지기 손 위에 내려온 밧줄 끝이 보인다.";
        }
        if (beat == Beat.STUB_NAME || beat == Beat.STUB_DOUBT
                || beat == Beat.SHOW_MINE || beat == Beat.LURE_NAME) {
            detail = image("entry-slip.webp");
            description += ". 확대 컷에 민우라는 이름이 보인다.";
        } else if (beat == Beat.AID_JOB || beat == Beat.AID_WHAT || beat == Beat.AID_CROSS || beat == Beat.AID_LOST) {
            detail = image("entry-occupation.webp");
            description += ". 이름은 타서 사라지고 직업란에 대장장이 견습생이라고 적혀 있다.";
        }
        if (compareSeals) {
            detail = image(Cut.FALSE_ORDER.asset);
            description = "방금 찍은 도장과 앞서 본 명령서에 찍힌 붉은 도장의 문양이 거의 같다.";
        }
        if (nameClueInset) description += ". 확대 컷에 재이라는 이름 옆과 다른 기록에 동그라미가 보인다.";
        setContentDescription(description);
        invalidate();
    }

    Bitmap boatArt(int n) { return image("call-trial-" + n + ".webp"); }
    Bitmap currentIllustration() { return illustration; }

    void showRiverCut(String asset, String description) {
        // Scene 19 uses complete, independent cards and trial cels. No tooltip,
        // inset, click target or crop from the scene-18 anchor may leak into them.
        detail = entryInk = null;
        nameClueInset = clothInset = ropeInset = focusRight = lowering = compareSeals = false;
        stamp = null;
        drag = null;
        search = null;
        searchFinger = -1;
        searchHint = false;
        landing = null;
        poses = null;
        gaze = drawnGaze = null;
        warning = false;
        currentPose = -1;
        setClickable(false);
        setFocusable(false);
        illustration = image(asset);
        minimumAspect = illustration.getWidth() == illustration.getHeight() ? 1f : .97f;
        setContentDescription(description);
        invalidate();
    }

    void prepareTrial(boolean peek) {
        for (String frame : peek ? new String[]{"smith-wall", "smith-back", "smith-turn-0", "smith-turn-1", "smith-seen"}
                : new String[]{"dock-haul", "dock-haul-step", "dock-haul-lower", "dock-steel"}) image(frame + ".webp");
    }

    private Bitmap[] artSequence(String... names) {
        Bitmap[] sequence = new Bitmap[names.length];
        for (int i = 0; i < names.length; i++) sequence[i] = image(names[i] + ".webp");
        return sequence;
    }

    private Bitmap[] watchSequence(String actor) {
        Bitmap[] sequence = new Bitmap[9];
        for (int i = 0; i < 5; i++) {
            sequence[2*i] = image("watch-" + actor + "-" + i + ".webp");
            if (i < 4) sequence[2*i+1] = image("watch-" + actor + "-mid-" + i + ".webp");
        }
        return sequence;
    }

    // Decode all complete paintings before the clock starts. No file decoding
    // or cross-faded duplicate limbs in the middle of an input frame.
    void prepareMotion(SceneAction action) {
        if (action.kind.isWatch()) {
            minimumAspect = .88f;
            poses = watchSequence(action.kind == SceneAction.Kind.CROSS ? "shop" : "boat");
        } else if (action.kind == SceneAction.Kind.ROW) {
            minimumAspect = 1f;
            poses = artSequence("rowing-0", "rowing-left-mid-0", "rowing-1", "rowing-left-mid-1",
                    "rowing-2", "rowing-3", "rowing-6", "rowing-right-mid-0", "rowing-7",
                    "rowing-right-mid-1", "rowing-8");
        } else if (action.kind.isTiming()) {
            minimumAspect = 1f;
            String name = action.kind == SceneAction.Kind.STRIKE ? "strike" : "distract";
            poses = artSequence(name+"-ready", name+(name.equals("strike") ? "-swing" : "-turn"), name+"-hit", name+"-miss");
        } else if (scene == Beat.CARRY_TEST) {
            // The elder remains on Cheolyong's back, and the flood remains at
            // the same height throughout every cel on the flooded path.
            boolean high = sceneCut == Cut.CARRY_START_HIGH;
            String name = high ? "effort-carry-high-step-" : "effort-carry-step-";
            poses = artSequence(high ? "carry-start-high" : "carry-start",
                    name+"0", name+"1", name+"2", name+"3",
                    high ? "carry-flooded" : "carry-elder");
            minimumAspect = 1f;
        } else {
            String name = switch (scene) {
                case HAUL_TEST -> "haul";
                case FIRE_PUSH_TEST -> "door";
                case PIER_TEST -> "crate";
                case CART_TEST -> "cart";
                case LIFT_TEST, LIFT_SORE -> "handles";
                default -> null;
            };
            if (name != null) {
                minimumAspect = 1f;
                poses = artSequence("effort-"+name+"-0", "effort-"+name+"-mid-0", "effort-"+name+"-1",
                        "effort-"+name+"-mid-1", "effort-"+name+"-2");
            }
        }
        showMotion(action, action.position(), android.os.SystemClock.elapsedRealtime(), -1);
    }

    private Bitmap effortFrame(String name, int index) {
        return image("effort-" + name + "-" + index + ".webp");
    }

    void showMotion(SceneAction action, float visibleProgress, long now, long resultAge) {
        if (poses == null) return;
        boolean watch = action.kind.isWatch();
        int pose = action.kind.isTiming()
                ? MotionFrames.timing(action.kind == SceneAction.Kind.DISTRACT, visibleProgress,
                        resultAge, action.result() == SceneAction.Result.SUCCESS)
                : action.detailFrame(poses.length, visibleProgress, now);
        boolean turning = watch && action.warning();
        SceneAction.Gaze nextGaze = watch ? action.gaze() : null;
        if (currentPose == pose && turning == warning && gaze == nextGaze) return;
        currentPose = pose;
        warning = turning;
        illustration = poses[pose];
        if (watch) {
            gaze = nextGaze;
            setContentDescription(warning ? "이쪽으로 돌아보는 중" : switch (gaze) {
                case STREET -> "옆을 살피는 중";
                case PLAYER -> "이쪽을 보고 있음";
                case SHOP -> "등을 돌린 상태";
            });
        }
        invalidate();
    }

    void requestActionRefresh(boolean enabled) {
        // API 35 exposes a per-view display rate hint; older phones naturally
        // use their display's vsync through postOnAnimation.
        if (android.os.Build.VERSION.SDK_INT >= 35) {
            setRequestedFrameRate(enabled ? View.REQUESTED_FRAME_RATE_CATEGORY_HIGH
                    : View.REQUESTED_FRAME_RATE_CATEGORY_DEFAULT);
        }
    }

    SceneAction.Gaze displayedGaze() {
        return drawnGaze;
    }

    void enableSearch(Runnable finish) {
        search = finish;
        setClickable(true);
        setFocusable(true);
        setContentDescription("상자 틈에 신발이 보인다. 두 번 눌러 확인하세요.");
    }

    void enableStamp(Runnable finish) {
        stamp = new StampScene(image("stamp.webp"), image(Cut.FALSE_ORDER.asset), finish);
        setClickable(true);
        setFocusable(true);
        setContentDescription("도장을 종이 위로 끌어 놓으세요. 이중 탭으로도 찍을 수 있습니다.");
        invalidate();
    }

    void enableDrag(SceneAction action, Runnable refresh) {
        boolean book = action.kind == SceneAction.Kind.LEDGER;
        Bitmap object = action.kind == SceneAction.Kind.ESCAPE ? null
                : image(book ? "ember-book.webp" : "ember-panel.webp");
        drag = new SceneDrag(action, object, refresh);
        setContentDescription(switch (action.kind) {
            case ESCAPE -> "5초 안에 장면을 좌우로 번갈아 미세요.";
            case LEDGER -> "3초 안에 장부를 아래로 끌어당기세요.";
            default -> "덧문을 천천히 위로 밀어 올리세요.";
        });
        setClickable(true);
        setFocusable(true);
        invalidate();
    }

    void enableLanding(SceneAction action, Runnable changed, Runnable scrape) {
        Bitmap[] frames = switch (action.kind) {
            case DIVE -> artSequence("beam-zero", "beam-mid-0", "beam-one", "beam-mid-1",
                    "beam-two", "beam-mid-2", "beam-three", "beam-mid-3", "beam-four", "beam-five");
            case KNOT -> watchSequence("boat");
            case LIGHTS -> new Bitmap[]{image("lamp-pan.webp")};
            default -> null;
        };
        landing = new LandingView(action, frames, changed, scrape, this::toneFor);
        setClickable(true);
        invalidate();
    }

    void cancelDrag() {
        if (landing != null) landing.cancel();
        if (drag != null) {
            drag.cancel();
            invalidate();
        }
        if (stamp != null) {
            stamp.cancel();
            invalidate();
        }
    }

    @Override public boolean onTouchEvent(MotionEvent event) {
        if (landing != null) {
            landing.touch(event);
            invalidate();
            return true;
        }
        if (drag != null) {
            drag.touch(event);
            invalidate();
            return true;
        }
        if (search != null) {
            int type = event.getActionMasked();
            if (type == MotionEvent.ACTION_DOWN) {
                searchFinger = frame.contains(event.getX(),event.getY()) ? event.getPointerId(0) : -1;
                searchDownX = event.getX(); searchDownY = event.getY();
            } else if (type == MotionEvent.ACTION_CANCEL) {
                searchFinger = -1;
            } else if (searchFinger >= 0) {
                int index = event.findPointerIndex(searchFinger);
                if (index < 0) searchFinger = -1;
                else if (type == MotionEvent.ACTION_UP ||
                        type == MotionEvent.ACTION_POINTER_UP && index == event.getActionIndex()) {
                    searchFinger = -1;
                    float size = Math.max(frame.width(), frame.height());
                    float px = event.getX(index), py = event.getY(index);
                    if (!frame.contains(px,py) || Math.hypot(px-searchDownX,py-searchDownY) > size*.06f)
                        return true;
                    float x = (px - frame.centerX()) / size + .5f;
                    float y = (py - frame.centerY()) / size + .5f;
                    if (x >= .30f && x <= .66f && y >= .35f && y <= .84f) performClick();
                    else {
                        searchHint = true;
                        announceForAccessibility("상자 사이의 옷자락 아래를 살펴보세요.");
                        invalidate();
                    }
                }
            }
            return true;
        }
        if (stamp == null) return super.onTouchEvent(event);
        if (stamp.touch(event)) performClick();
        invalidate();
        return true;
    }

    @Override public boolean performClick() {
        if (search != null) {
            super.performClick();
            search.run();
            return true;
        }
        if (stamp == null) return super.performClick();
        super.performClick();
        stamp.press();
        invalidate();
        return true;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (illustration == null || getWidth() == 0 || getHeight() == 0) {
            return;
        }

        // Standardized portrait cuts share the same frame. On short screens,
        // keep enough of the picture visible for the table and people to stay in view.
        float width = Math.min(getWidth(), getHeight() * (minimumAspect == 1f ? 1f : 1.04f));
        float left = (getWidth() - width) / 2;
        frame.set(left, 0, left + width, getHeight());
        // Keep document text, people and hand positions in view on tall phones.
        if (width < getHeight() * minimumAspect) {
            float margin = (getHeight() - width / minimumAspect) / 2;
            frame.inset(0, margin);
        }
        if (landing != null) {
            landing.draw(canvas, frame, illustration);
            return;
        }
        drawCrop(canvas, illustration, frame, focusRight);
        if (searchHint && search != null) {
            float size = Math.max(frame.width(), frame.height());
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(size * .006f);
            paint.setColor(0xffffd595);
            canvas.drawCircle(frame.centerX() - size * .04f, frame.centerY() + size * .19f, size * .135f, paint);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(0xffffffff);
        }
        if (entryInk != null) {
            // The hand-lettered insert is only shown on routes with the full entry.
            float w = frame.width() * .90f;
            float h = w * entryInk.getHeight() / entryInk.getWidth();
            float x = frame.centerX() + .02f * frame.width(), y = frame.centerY();
            inset.set(x - w / 2, y - h / 2, x + w / 2, y + h / 2);
            canvas.drawBitmap(entryInk, null, inset, paint);
            return;
        }
        if (drag != null) {
            drag.draw(canvas, frame);
            return;
        }
        drawnGaze = gaze;
        if (stamp != null || compareSeals) {
            // Match the same center crop as the square paper artwork, even on tall devices.
            float side = Math.max(frame.width(), frame.height());
            canvas.save();
            canvas.clipRect(frame);
            canvas.translate(frame.centerX() - side / 2, frame.centerY() - side / 2);
            canvas.scale(side, side);
            if (stamp != null) stamp.draw(canvas, frame.centerX(), frame.centerY(), side);
            else StampScene.compare(canvas, detail);
            canvas.restore();
            return;
        }

        if (detail != null || nameClueInset) {
            float margin = width * .045f;
            float insetWidth = width * .57f;
            float insetHeight = Math.min(insetWidth / 1.65f, getHeight() * .29f);
            // Keep the rope visible over the right railing as it is lowered.
            float insetLeft = ropeInset ? frame.left + margin : frame.right - margin - insetWidth;
            inset.set(insetLeft, frame.bottom - margin - insetHeight,
                    insetLeft + insetWidth, frame.bottom - margin);
            paint.setColor(0xff16121a);
            canvas.drawRect(inset.left - 6, inset.top - 6, inset.right + 6, inset.bottom + 6, paint);
            paint.setColor(0xffd7b185);
            canvas.drawRect(inset.left - 3, inset.top - 3, inset.right + 3, inset.bottom + 3, paint);
            if (nameClueInset) {
                drawNameClue(canvas, inset);
            } else if (clothInset) {
                source.set(42, 366, 192, 458);
                paint.setColor(0xffffffff);
                paint.setColorFilter(toneFor(detail));
                canvas.drawBitmap(detail, source, inset, paint);
                paint.setColorFilter(null);
            } else if (ropeInset) {
                int widthPx = detail.getWidth();
                int heightPx = detail.getHeight();
                int cropHeight = Math.min(heightPx, Math.round(widthPx * inset.height() / inset.width()));
                source.set(0, 0, widthPx, cropHeight);
                paint.setColor(0xffffffff);
                paint.setColorFilter(toneFor(detail));
                canvas.drawBitmap(detail, source, inset, paint);
                paint.setColorFilter(null);
            } else {
                drawCrop(canvas, detail, inset, false);
            }
        }
    }

    // This vital clue must stay legible in Korean. Reuse the exact name
    // shown in the interactive scrap rather than inventing other identities.
    private void drawNameClue(Canvas canvas, RectF box) {
        canvas.save();
        canvas.translate(box.left, box.top);
        canvas.scale(box.width() / 300f, box.height() / 180f);
        Paint ink = new Paint(Paint.ANTI_ALIAS_FLAG);
        ink.setColor(0xffdbc49a);
        canvas.drawRect(0, 0, 300, 180, ink);
        ink.setColor(0xffb69a72);
        for (int i = 0; i < 3; i++) canvas.drawLine(18, 54 + 52*i, 282, 54 + 52*i, ink);
        // The other damaged lines need not reveal fictional names before the plot does.
        ink.setColor(0xff675344);
        ink.setStrokeWidth(7);
        canvas.drawLine(34, 29, 132, 29, ink);
        canvas.drawLine(34, 135, 116, 135, ink);
        ink.setStrokeWidth(4);
        ink.setStyle(Paint.Style.STROKE);
        canvas.drawCircle(229, 29, 14, ink);
        canvas.drawCircle(229, 81, 14, ink);
        canvas.drawCircle(229, 135, 14, ink);
        ink.setStyle(Paint.Style.FILL);
        ink.setTypeface(android.graphics.Typeface.create("sans-serif", android.graphics.Typeface.BOLD));
        ink.setTextSize(44);
        canvas.drawText("재이", 35, 96, ink);
        canvas.restore();
    }

    private void drawCrop(Canvas canvas, Bitmap bitmap, RectF box, boolean alignRight) {
        float ratio = box.width() / box.height();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int cropWidth = Math.max(1, Math.min(width, Math.round(height * ratio)));
        int cropHeight = Math.max(1, Math.min(height, Math.round(width / ratio)));
        int x = alignRight ? width - cropWidth : (width - cropWidth) / 2;
        if (lowering && bitmap == illustration) {
            // The hanging rope is at 90% of the full image width.
            x = Math.max(x, Math.round(width * .93f) - cropWidth);
        }
        int y = (height - cropHeight) / 2;
        source.set(x, y, x + cropWidth, y + cropHeight);
        paint.setColor(0xffffffff);
        paint.setColorFilter(toneFor(bitmap));
        canvas.drawBitmap(bitmap, source, box, paint);
        paint.setColorFilter(null);
    }

    Bitmap sceneImage(Cut cut, OpeningStory.Repair repair) {
        // The gate and repair details belong to the complete scene painting.
        // Never composite a second gate at runtime.
        return image(SwordLeather.artwork(cut, repair));
    }

    private Bitmap image(String name) {
        Bitmap bitmap = art.get(name);
        if (bitmap == null) {
            try (InputStream stream = getContext().getAssets().open(name)) {
                bitmap = BitmapFactory.decodeStream(stream);
                if (bitmap == null) {
                    throw new IOException("Invalid artwork: " + name);
                }
                SceneTone.Grade grade = sceneTone.grade(name);
                if (!grade.identity()) toneByBitmap.put(bitmap, new ColorMatrixColorFilter(grade.matrix()));
                art.put(name, bitmap);
            } catch (IOException exception) {
                throw new IllegalStateException("Missing scene artwork: " + name, exception);
            }
        }
        return bitmap;
    }
}
