package com.powerfulhimchan.sword;

import android.app.Activity;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.text.LineBreaker;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

import static com.powerfulhimchan.sword.OpeningStory.Beat;
import static com.powerfulhimchan.sword.OpeningStory.DikeChoice;
import static com.powerfulhimchan.sword.OpeningStory.Duty;
import static com.powerfulhimchan.sword.OpeningStory.GateChoice;
import static com.powerfulhimchan.sword.OpeningStory.BoatChoice;
import static com.powerfulhimchan.sword.OpeningStory.JunctionChoice;
import static com.powerfulhimchan.sword.OpeningStory.PaperChoice;
import static com.powerfulhimchan.sword.OpeningStory.LedgerChoice;
import static com.powerfulhimchan.sword.OpeningStory.AlarmChoice;
import static com.powerfulhimchan.sword.OpeningStory.AlleyChoice;
import static com.powerfulhimchan.sword.OpeningStory.EmberChoice;
import static com.powerfulhimchan.sword.OpeningStory.EntryChoice;
import static com.powerfulhimchan.sword.OpeningStory.RiverChoice;
import static com.powerfulhimchan.sword.OpeningStory.BankChoice;
import static com.powerfulhimchan.sword.OpeningStory.WhistleChoice;
import static com.powerfulhimchan.sword.OpeningStory.LandingChoice;
import static com.powerfulhimchan.sword.OpeningStory.BankOutcome;
import static com.powerfulhimchan.sword.OpeningStory.WhistleOutcome;
import static com.powerfulhimchan.sword.OpeningStory.LandingOutcome;
import static com.powerfulhimchan.sword.OpeningStory.CellarChoice;
import static com.powerfulhimchan.sword.OpeningStory.LiftOutcome;
import static com.powerfulhimchan.sword.OpeningStory.ExitChoice;
import static com.powerfulhimchan.sword.OpeningStory.RoadChoice;
import static com.powerfulhimchan.sword.OpeningStory.HoldChoice;
import static com.powerfulhimchan.sword.OpeningStory.CargoChoice;
import static com.powerfulhimchan.sword.OpeningStory.AnvilChoice;
import static com.powerfulhimchan.sword.OpeningStory.OutletChoice;
import static com.powerfulhimchan.sword.OpeningStory.PassageChoice;
import static com.powerfulhimchan.sword.OpeningStory.TrustChoice;
import static com.powerfulhimchan.sword.OpeningStory.CrossChoice;
import static com.powerfulhimchan.sword.OpeningStory.LeadChoice;
import static com.powerfulhimchan.sword.OpeningStory.TurnChoice;
import static com.powerfulhimchan.sword.OpeningStory.TransferChoice;
import static com.powerfulhimchan.sword.OpeningStory.DepartChoice;
import static com.powerfulhimchan.sword.OpeningStory.FinaleChoice;
import static com.powerfulhimchan.sword.OpeningStory.EntranceChoice;
import static com.powerfulhimchan.sword.OpeningStory.GuardWatchChoice;
import static com.powerfulhimchan.sword.OpeningStory.GuardScoutChoice;
import static com.powerfulhimchan.sword.OpeningStory.GuardRelayChoice;
import static com.powerfulhimchan.sword.OpeningStory.SignalChoice;
import static com.powerfulhimchan.sword.OpeningStory.StruggleOutcome;
import static com.powerfulhimchan.sword.OpeningStory.EmberOutcome;
import static com.powerfulhimchan.sword.OpeningStory.EscortChoice;
import static com.powerfulhimchan.sword.OpeningStory.FireChoice;
import static com.powerfulhimchan.sword.OpeningStory.FireOutcome;
import static com.powerfulhimchan.sword.OpeningStory.OfficeChoice;
import static com.powerfulhimchan.sword.OpeningStory.PostChoice;
import static com.powerfulhimchan.sword.OpeningStory.Repair;
import static com.powerfulhimchan.sword.OpeningStory.RescueChoice;
import static com.powerfulhimchan.sword.OpeningStory.StorehouseChoice;

public final class MainActivity extends Activity {
    private static final int BACKGROUND = 0xff100e14;
    private static final int BODY = 0xff1c1922;
    private static final int BORDER = 0xff5e4a43;
    private static final int TEXT = 0xfff6ebdf;
    private static final int ACCENT = 0xffe4ae72;
    private static final String CHAPTER_1_POST_CHOICE = "chapter_1_post_choice";
    private static final String CHAPTER_1_DIKE_CHOICE = "chapter_1_dike_choice";
    private static final String CHAPTER_1_STOREHOUSE_CHOICE = "chapter_1_storehouse_choice";

    private static final String CHAPTER_1_RESCUE_CHOICE = "chapter_1_rescue_choice";
    private static final String CHAPTER_1_OFFICE_CHOICE = "chapter_1_office_choice";
    private static final String CHAPTER_1_DUTY = "chapter_1_duty";
    private static final String CHAPTER_1_GATE_CHOICE = "chapter_1_gate_choice";
    private static final String CHAPTER_1_JUNCTION_CHOICE = "chapter_1_junction_choice";
    private static final String CHAPTER_1_ALARM_CHOICE = "chapter_1_alarm_choice";
    private static final String BANK_CHOICE = "chapter_2_bank_choice";
    private static final String WHISTLE_CHOICE = "chapter_2_whistle_choice";
    private static final String LANDING_CHOICE = "chapter_2_landing_choice";
    private static final String BANK_OUTCOME = "chapter_2_bank_outcome";
    private static final String WHISTLE_OUTCOME = "chapter_2_whistle_outcome";
    private static final String LANDING_OUTCOME = "chapter_2_landing_outcome";
    private static final String ACTION_ELAPSED = "action_elapsed_ms_v2";
    private static final String WRONG_ROW = "manifest_wrong_row";
    private static final String RIVER_CHOICE = "chapter_2_river_choice";
    private static final String CELLAR_CHOICE = "chapter_2_cellar_choice";
    private static final String LIFT_OUTCOME = "chapter_2_lift_outcome";
    private static final String EXIT_CHOICE = "chapter_2_exit_choice";
    private static final String ROAD_CHOICE = "chapter_3a_road_choice";
    private static final String HOLD_CHOICE = "chapter_3a_hold_choice";
    private static final String CARGO_CHOICE = "chapter_3a_cargo_choice";
    private static final String ANVIL_CHOICE = "chapter_3a_anvil_choice";
    private static final String OUTLET_CHOICE = "chapter_3a_outlet_choice";
    private static final String PASSAGE_CHOICE = "chapter_3a_passage_choice";
    private static final String TRUST_CHOICE = "chapter_3a_trust_choice";
    private static final String CROSS_CHOICE = "chapter_3a_cross_choice";
    private static final String TRANSFER_CHOICE = "chapter_3a_transfer_choice";
    private static final String DEPART_CHOICE = "chapter_3a_depart_choice";
    private static final String FINALE_CHOICE = "chapter_3a_finale_choice";
    private static final String ENTRANCE_CHOICE = "chapter_3b_entrance_choice";
    private static final String GUARD_WATCH_CHOICE = "chapter_3b_watch_choice";
    private static final String GUARD_RELAY_CHOICE = "chapter_3b_relay_choice";
    private static final String GUARD_SCOUT_CHOICE = "chapter_3b_scout_choice";
    private static final String TURN_CHOICE = "chapter_3a_turn_choice";
    private static final String LEAD_CHOICE = "chapter_3a_lead_choice";
    private static final String SIGNAL_CHOICE = "chapter_2_signal_choice";
    private static final String STRUGGLE_OUTCOME = "chapter_2_struggle_outcome";
    private static final String ENTRY_CHOICE = "chapter_2_entry_choice";
    private static final String EMBER_CHOICE = "chapter_2_ember_choice";
    private static final String EMBER_OUTCOME = "chapter_2_ember_outcome";
    private static final String CHAPTER_2_ALLEY_CHOICE = "chapter_2_alley_choice";
    private static final String CHAPTER_2_ESCORT_CHOICE = "chapter_2_escort_choice";
    private static final String CHAPTER_2_FIRE_CHOICE = "chapter_2_fire_choice";
    private static final String CHAPTER_2_FIRE_OUTCOME = "chapter_2_fire_outcome";
    private static final String CHAPTER_1_LEDGER_CHOICE = "chapter_1_ledger_choice";
    private static final String CHAPTER_1_CROSSED_UNSEEN = "chapter_1_crossed_unseen";
    private static final String CHAPTER_1_PAPER_CHOICE = "chapter_1_paper_choice";
    private static final String CHAPTER_1_BOAT_CHOICE = "chapter_1_boat_choice";
    // Keep the original key so an in-progress rescue survives the update.
    private static final String CHOICE_REMAINING = "rescue_remaining_ms";

    private static final String ACTION_STROKES = "action_strokes";
    private static final String ACTION_PROGRESS = "action_progress";
    private static final String ACTION_GRACE = "action_grace_ms";
    // Older saves used a tap count and elapsed milliseconds.
    private static final String ACTION_TIME = "action_elapsed_ms";
    private static final String ACTION_TAPS = "action_taps";
    private SceneAction action;
    private ActionPanel actionPanel;
    private long nextTapAt;

    private OpeningStory story;
    private RescueTimer timer;
    private SecondMinu second;
    private KeyCompareView keyBoard;
    private InspectionView inspection;
    private StrokeView strokes;
    private CallView callView;
    private SearchView search;
    private PierTrial trial;
    private Button trialButton;
    private int sounded = -1, displayedTrialSound = -1, trialFinger = -1;
    private boolean displayedTrialWatching;
    private long trialResultAt = -1;
    private String lastFrame;
    private static final String SECOND = "river.secondMinu.v1";
    private ProgressBar timeBar;
    private boolean resumed;
    private boolean warning;
    private int displayedSeconds;
    private final Runnable tick = this::tickChoice;
    private SharedPreferences save;
    private ForgeView forge;
    private PassengerBook passengerBook;
    private RecallBoard recallBoard;
    private LinearLayout footer;
    private LinearLayout card;
    private LinearLayout actions;
    private TextView chapter;
    private Button previousChoice, landingJump;
    private View heading;
    private ChapterCard chapterCard;
    private int rain;
    private int rainStream;
    private PortraitView portrait;
    private TextView speaker;
    private Typeface regularFont;
    private Typeface boldFont;
    private Typeface dialogueFont;
    private Typeface thoughtFont;
    private TextView message;
    private ScrollView choicePrompt;
    private TextView choiceMessage;
    private SoundPool sounds;
    private int clink, scrape;
    private int bell;
    private int signal;
    private int fireBell;
    private int railKnocks;
    private int sheathKnocks;

    private String dialogue;
    private final List<Integer> pageStarts = new ArrayList<>();
    private int page;

    @Override
    public void onCreate(Bundle instanceState) {
        super.onCreate(instanceState);
        save = getSharedPreferences("opening_story", MODE_PRIVATE);
        Beat beat = Beat.restore(save.getString("beat", Beat.PROLOGUE_RIVER.name()));
        story = new OpeningStory(
                beat,
                Repair.valueOf(save.getString("repair", Repair.NONE.name())),
                PostChoice.restore(save.getString(CHAPTER_1_POST_CHOICE, null), beat),
                DikeChoice.restore(save.getString(CHAPTER_1_DIKE_CHOICE, null), beat),
                StorehouseChoice.valueOf(save.getString(CHAPTER_1_STOREHOUSE_CHOICE,
                        StorehouseChoice.UNRECORDED.name())));

        story.rescueChoice = RescueChoice.valueOf(save.getString(CHAPTER_1_RESCUE_CHOICE,
                RescueChoice.UNRECORDED.name()));
        story.officeChoice = OfficeChoice.valueOf(save.getString(CHAPTER_1_OFFICE_CHOICE,
                OfficeChoice.UNRECORDED.name()));
        story.duty = Duty.valueOf(save.getString(CHAPTER_1_DUTY, Duty.UNRECORDED.name()));
        story.gateChoice = GateChoice.valueOf(save.getString(CHAPTER_1_GATE_CHOICE,
                GateChoice.UNRECORDED.name()));
        story.boatChoice = BoatChoice.valueOf(save.getString(CHAPTER_1_BOAT_CHOICE,
                BoatChoice.UNRECORDED.name()));
        story.junctionChoice = JunctionChoice.valueOf(save.getString(CHAPTER_1_JUNCTION_CHOICE,
                JunctionChoice.UNRECORDED.name()));
        story.paperChoice = PaperChoice.valueOf(save.getString(CHAPTER_1_PAPER_CHOICE,
                PaperChoice.UNRECORDED.name()));
        story.ledgerChoice = LedgerChoice.valueOf(save.getString(CHAPTER_1_LEDGER_CHOICE,
                LedgerChoice.UNRECORDED.name()));
        story.alarmChoice = AlarmChoice.valueOf(save.getString(CHAPTER_1_ALARM_CHOICE,
                AlarmChoice.UNRECORDED.name()));
        story.bankChoice = BankChoice.valueOf(save.getString(BANK_CHOICE, BankChoice.UNRECORDED.name()));
        story.whistleChoice = WhistleChoice.valueOf(save.getString(WHISTLE_CHOICE, WhistleChoice.NONE.name()));
        story.landingChoice = LandingChoice.valueOf(save.getString(LANDING_CHOICE, LandingChoice.NONE.name()));
        story.bankOutcome = BankOutcome.valueOf(save.getString(BANK_OUTCOME, BankOutcome.PENDING.name()));
        story.whistleOutcome = WhistleOutcome.valueOf(save.getString(WHISTLE_OUTCOME, WhistleOutcome.PENDING.name()));
        story.landingOutcome = LandingOutcome.valueOf(save.getString(LANDING_OUTCOME, LandingOutcome.PENDING.name()));
        story.riverChoice = RiverChoice.valueOf(save.getString(RIVER_CHOICE, RiverChoice.UNRECORDED.name()));
        story.cellarChoice = CellarChoice.valueOf(save.getString(CELLAR_CHOICE, CellarChoice.UNRECORDED.name()));
        story.liftOutcome = LiftOutcome.valueOf(save.getString(LIFT_OUTCOME, LiftOutcome.PENDING.name()));
        story.exitChoice = ExitChoice.valueOf(save.getString(EXIT_CHOICE, ExitChoice.UNRECORDED.name()));
        story.roadChoice = RoadChoice.valueOf(save.getString(ROAD_CHOICE, RoadChoice.UNRECORDED.name()));
        story.holdChoice = HoldChoice.valueOf(save.getString(HOLD_CHOICE, HoldChoice.UNRECORDED.name()));
        story.cargoChoice = CargoChoice.valueOf(save.getString(CARGO_CHOICE, CargoChoice.UNRECORDED.name()));
        story.anvilChoice = AnvilChoice.valueOf(save.getString(ANVIL_CHOICE, AnvilChoice.UNRECORDED.name()));
        story.outletChoice = OutletChoice.valueOf(save.getString(OUTLET_CHOICE, OutletChoice.UNRECORDED.name()));
        story.passageChoice = PassageChoice.valueOf(save.getString(PASSAGE_CHOICE, PassageChoice.UNRECORDED.name()));
        story.trustChoice = TrustChoice.valueOf(save.getString(TRUST_CHOICE, TrustChoice.UNRECORDED.name()));
        story.crossChoice = CrossChoice.valueOf(save.getString(CROSS_CHOICE, CrossChoice.UNRECORDED.name()));
        story.leadChoice = LeadChoice.valueOf(save.getString(LEAD_CHOICE, LeadChoice.UNRECORDED.name()));
        story.transferChoice = TransferChoice.valueOf(save.getString(TRANSFER_CHOICE, TransferChoice.UNRECORDED.name()));
        story.departChoice = DepartChoice.valueOf(save.getString(DEPART_CHOICE, DepartChoice.UNRECORDED.name()));
        story.finaleChoice = FinaleChoice.valueOf(save.getString(FINALE_CHOICE, FinaleChoice.UNRECORDED.name()));
        story.entranceChoice = EntranceChoice.valueOf(save.getString(ENTRANCE_CHOICE, EntranceChoice.UNRECORDED.name()));
        story.guardWatchChoice = GuardWatchChoice.valueOf(save.getString(GUARD_WATCH_CHOICE, GuardWatchChoice.UNRECORDED.name()));
        story.guardRelayChoice = GuardRelayChoice.valueOf(save.getString(GUARD_RELAY_CHOICE, GuardRelayChoice.UNRECORDED.name()));
        story.guardScoutChoice = GuardScoutChoice.valueOf(save.getString(GUARD_SCOUT_CHOICE, GuardScoutChoice.UNRECORDED.name()));
        story.turnChoice = TurnChoice.valueOf(save.getString(TURN_CHOICE, TurnChoice.UNRECORDED.name()));
        story.signalChoice = SignalChoice.valueOf(save.getString(SIGNAL_CHOICE, SignalChoice.UNRECORDED.name()));
        story.struggleOutcome = StruggleOutcome.valueOf(save.getString(STRUGGLE_OUTCOME, StruggleOutcome.PENDING.name()));
        story.entryChoice = EntryChoice.valueOf(save.getString(ENTRY_CHOICE, EntryChoice.UNRECORDED.name()));
        story.emberChoice = EmberChoice.valueOf(save.getString(EMBER_CHOICE, EmberChoice.UNRECORDED.name()));
        story.emberOutcome = EmberOutcome.valueOf(save.getString(EMBER_OUTCOME, EmberOutcome.PENDING.name()));
        story.alleyChoice = AlleyChoice.valueOf(save.getString(CHAPTER_2_ALLEY_CHOICE,
                AlleyChoice.UNRECORDED.name()));
        story.escortChoice = EscortChoice.valueOf(save.getString(CHAPTER_2_ESCORT_CHOICE,
                EscortChoice.UNRECORDED.name()));
        story.fireChoice = FireChoice.valueOf(save.getString(CHAPTER_2_FIRE_CHOICE, FireChoice.UNRECORDED.name()));
        story.fireOutcome = FireOutcome.valueOf(save.getString(CHAPTER_2_FIRE_OUTCOME, FireOutcome.PENDING.name()));
        story.crossedUnseen = save.getBoolean(CHAPTER_1_CROSSED_UNSEEN, story.crossedUnseen);
        second = SecondMinu.restore(story, save.getString(SECOND, null));
        if (second != null && second.duration() > 0) {
            timer = new RescueTimer(second.duration(), save.getInt(CHOICE_REMAINING, second.duration()));
        } else if (beat.timeLimitMs() > 0) {
            timer = new RescueTimer(beat.timeLimitMs(), save.getInt(CHOICE_REMAINING, beat.timeLimitMs()));
        }

        regularFont = Typeface.createFromAsset(getAssets(), "fonts/noto_sans_kr_regular.ttf");
        boldFont = Typeface.createFromAsset(getAssets(), "fonts/noto_sans_kr_bold.ttf");
        dialogueFont = Typeface.createFromAsset(getAssets(), "fonts/noto_sans_kr_medium.ttf");
        thoughtFont = Typeface.createFromAsset(getAssets(), "fonts/noto_serif_kr_regular.otf");

        sounds = new SoundPool.Builder()
                .setMaxStreams(2)
                .setAudioAttributes(new AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_GAME)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build())
                .build();
        rain = sounds.load(this, R.raw.chapter_rain, 1);
        sounds.setOnLoadCompleteListener((pool, id, status) -> {
            if (status == 0 && id == rain && resumed) startRain();
        });
        bell = sounds.load(this, R.raw.pier_bell, 1);
        railKnocks = sounds.load(this, R.raw.rail_knocks, 1);
        sheathKnocks = sounds.load(this, R.raw.sheath_knocks, 1);
        fireBell = sounds.load(this, R.raw.fire_bell, 1);
        signal = sounds.load(this, R.raw.pier_signal, 1);
        scrape = sounds.load(this, R.raw.metal_file, 1);
        clink = sounds.load(this, R.raw.clink, 1);

        // Only the available screen height and system font scale size the footer.
        // Text, pages and buttons lay out within it without ever remeasuring the artwork.
        LinearLayout root = new LinearLayout(this) {
            @Override
            protected void onMeasure(int widthSpec, int heightSpec) {
                int height = MeasureSpec.getSize(heightSpec) - getPaddingTop() - getPaddingBottom();
                float fontScale = getResources().getConfiguration().fontScale;
                int minimum = dp(244 + 85 * Math.max(0, fontScale - 1));
                footer.getLayoutParams().height = Math.min(Math.round(height * .58f),
                        Math.max(minimum, Math.round(height * .30f)));
                super.onMeasure(widthSpec, heightSpec);
            }
        };
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BACKGROUND);
        if (Build.VERSION.SDK_INT >= 35) {
            root.setOnApplyWindowInsetsListener((view, insets) -> {
                android.graphics.Insets bars = insets.getInsets(
                        WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
                view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
                return WindowInsets.CONSUMED;
            });
        }

        chapter = text(13, ACCENT, true);
        chapter.setSingleLine();
        chapter.setEllipsize(TextUtils.TruncateAt.END);
        chapter.setPadding(dp(16), dp(8), dp(16), dp(8));
        boolean playtest = getPackageName().endsWith(".playtest");
        if (playtest || getPackageName().endsWith(".preview")) {
            LinearLayout header = new LinearLayout(this);
            header.setGravity(Gravity.CENTER_VERTICAL);
            header.setPadding(0, 0, dp(12), 0);
            header.addView(chapter, new LinearLayout.LayoutParams(0, -2, 1));
            if (playtest) {
                landingJump = new Button(this);
                landingJump.setText("장면 이동");
                landingJump.setTextColor(ACCENT);
                landingJump.setTypeface(boldFont);
                landingJump.setTextSize(13);
                landingJump.setMinWidth(0);
                landingJump.setOnClickListener(v -> selectLanding());
                header.addView(landingJump, new LinearLayout.LayoutParams(-2, -2));
            }
            previousChoice = new Button(this);
            previousChoice.setAllCaps(false);
            previousChoice.setText("‹  이전 선택");
            previousChoice.setContentDescription("이전 선택으로 돌아가기");
            previousChoice.setTextSize(13);
            previousChoice.setTextColor(ACCENT);
            previousChoice.setTypeface(boldFont);
            previousChoice.setMinHeight(dp(48));
            previousChoice.setPadding(dp(12), 0, dp(12), 0);
            previousChoice.setBackground(new RippleDrawable(ColorStateList.valueOf(0x38e4ae72),
                    new android.graphics.drawable.InsetDrawable(panel(BODY), 0, dp(6), 0, dp(6)), null));
            previousChoice.setOnClickListener(view -> {
                if (!resumed) return;
                if (second == null || !second.rewind()) {
                    if (!story.rewindChoice()) return;
                    second = null;
                }
                nextTapAt = 0;
                commitBeat();
            });
            header.addView(previousChoice, new LinearLayout.LayoutParams(-2, -2));
            heading = header;
        } else {
            heading = chapter;
        }
        root.addView(heading, new LinearLayout.LayoutParams(-1, -2));
        chapterCard = new ChapterCard(this, boldFont);
        chapterCard.setOnClickListener(view -> {
            if (isChapterTitle()) advance();
        });
        root.addView(chapterCard, new LinearLayout.LayoutParams(-1, 0, 1));

        forge = new ForgeView(this);
        root.addView(forge, new LinearLayout.LayoutParams(-1, 0, 1));
        keyBoard = new KeyCompareView(this, boldFont);
        keyBoard.setVisibility(View.GONE);
        root.addView(keyBoard, new LinearLayout.LayoutParams(-1, 0, 1));
        callView = new CallView(this);
        callView.setVisibility(View.GONE);
        root.addView(callView, new LinearLayout.LayoutParams(-1, 0, 1));
        search = new SearchView(this);
        search.setVisibility(View.GONE);
        root.addView(search, new LinearLayout.LayoutParams(-1, 0, 1));
        strokes = new StrokeView(this, boldFont);
        strokes.setVisibility(View.GONE);
        root.addView(strokes, new LinearLayout.LayoutParams(-1, 0, 1));
        inspection = new InspectionView(this, thoughtFont, boldFont);
        inspection.setVisibility(View.GONE);
        root.addView(inspection, new LinearLayout.LayoutParams(-1, 0, 1));
        passengerBook = new PassengerBook(this, thoughtFont, boldFont);
        passengerBook.setVisibility(View.GONE);
        root.addView(passengerBook, new LinearLayout.LayoutParams(-1, 0, 1));
        recallBoard = new RecallBoard(this);
        recallBoard.setVisibility(View.GONE);
        root.addView(recallBoard, new LinearLayout.LayoutParams(-1, 0, 1));

        footer = new LinearLayout(this);
        footer.setOrientation(LinearLayout.VERTICAL);
        footer.setPadding(dp(12), dp(8), dp(12), dp(8));
        root.addView(footer, new LinearLayout.LayoutParams(-1, 0));

        card = new LinearLayout(this);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setPadding(dp(12), dp(7), dp(12), dp(7));
        card.setBackground(panel(BODY));
        footer.addView(card, new LinearLayout.LayoutParams(-1, 0, 1));

        portrait = new PortraitView(this);
        LinearLayout.LayoutParams portraitParams = new LinearLayout.LayoutParams(dp(72), -1);
        portraitParams.rightMargin = dp(10);
        card.addView(portrait, portraitParams);

        LinearLayout words = new LinearLayout(this);
        words.setOrientation(LinearLayout.VERTICAL);
        card.addView(words, new LinearLayout.LayoutParams(0, -1, 1));

        speaker = text(13, ACCENT, true);
        speaker.setIncludeFontPadding(false);
        speaker.setSingleLine();
        // Keep both the name and the remaining seconds visible with large system fonts.
        speaker.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        words.addView(speaker, new LinearLayout.LayoutParams(-1, -2));

        message = dialogueText();
        words.addView(message, new LinearLayout.LayoutParams(-1, 0, 1));
        message.addOnLayoutChangeListener((view, left, top, right, bottom,
                                           oldLeft, oldTop, oldRight, oldBottom) -> {
            if (right - left != oldRight - oldLeft || bottom - top != oldBottom - oldTop) {
                paginate(currentPageStart());
            }
        });

        choicePrompt = new ScrollView(this);
        choiceMessage = dialogueText();
        choiceMessage.setTextSize(14);
        choiceMessage.setLineSpacing(dp(1), 1f);
        choicePrompt.addView(choiceMessage, new ScrollView.LayoutParams(-1, -2));
        words.addView(choicePrompt, new LinearLayout.LayoutParams(-1, 0, 1));

        timeBar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        timeBar.setIndeterminate(false);
        timeBar.setProgressBackgroundTintList(ColorStateList.valueOf(BORDER));
        timeBar.setVisibility(View.GONE);
        LinearLayout.LayoutParams barParams = new LinearLayout.LayoutParams(-1, dp(6));
        barParams.topMargin = dp(5);
        footer.addView(timeBar, barParams);

        actions = new LinearLayout(this);
        actions.setOrientation(LinearLayout.VERTICAL);
        footer.addView(actions, new LinearLayout.LayoutParams(-1, -2));

        setContentView(root);
        root.requestApplyInsets();
        showBeat(instanceState == null ? 0 : instanceState.getInt("pageStart"));
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        state.putInt("pageStart", currentPageStart());
        super.onSaveInstanceState(state);
    }

    @Override
    protected void onDestroy() {
        sounds.release();
        super.onDestroy();
    }

    @Override
    protected void onResume() {
        super.onResume();
        resumed = true;
        sounds.autoResume();
        startRain();
        if (actionPanel != null) actionPanel.resumeAction();
        if (timer != null) {
            timeBar.postOnAnimation(tick);
        }
    }

    @Override
    protected void onPause() {
        resumed = false;
        sounds.autoPause();
        if (callView != null) callView.cancelDrag();
        if (keyBoard != null) keyBoard.cancelDrag();
        if (second != null && second.in22() && !second.in23() && second.playing()) {
            strokes.cancelStroke();
            save.edit().putString(SECOND, second.save()).apply();
        }
        if (trial != null) {
            trialFinger = -1;
            if (trialButton != null) trialButton.setPressed(false);
            long now = SystemClock.elapsedRealtime();
            timer.pause(now);
            trial.input(PierTrial.LIMIT - timer.remainingAt(now), false);
            if (!finishTrial()) {
                save.edit().putInt(ACTION_PROGRESS, trial.progress())
                        .putInt(ACTION_GRACE, trial.misses()).putInt(ACTION_STROKES, trial.lastStep()).apply();
            }
        }
        if (actionPanel != null) {
            actionPanel.pauseAction();
            if (action.result() != SceneAction.Result.ACTIVE) {
                // Never lose a result if the app backgrounds during the check mark.
                finishAction(story.beat);
            } else {
                save.edit().putInt(ACTION_PROGRESS, action.progress())
                        .putInt(ACTION_ELAPSED, action.elapsedMs())
                        .putString(WRONG_ROW, action.wrongRow() == null ? null : action.wrongRow().name())
                        .putInt(ACTION_GRACE, action.grace()).putInt(ACTION_STROKES, action.strokes()).apply();
            }
        }
        timeBar.removeCallbacks(tick);
        if (timer != null) {
            long now = SystemClock.elapsedRealtime();
            timer.pause(now);
            save.edit().putInt(CHOICE_REMAINING, timer.remainingAt(now)).apply();
        }
        super.onPause();
    }

    private boolean isChapterTitle() {
        return story.beat.isTitle() || (second != null && second.in25() && second.scene25().chapterTitle());
    }

    private void startRain() {
        if (isChapterTitle() && rainStream == 0) {
            rainStream = sounds.play(rain, .55f, .55f, 0, -1, 1);
        }
    }

    private void tickChoice() {
        if (!resumed || timer == null) {
            return;
        }
        long now = SystemClock.elapsedRealtime();
        timer.start(now);
        int left = timer.remainingAt(now);
        if (trial != null) {
            trial.advance(PierTrial.LIMIT - left);
            if (finishTrial()) return;
            drawTrial();
        }
        if (left == 0) {
            if (second != null) {
                if (second.in24() && second.playing()) {
                    answerCall(second, -1);
                } else if (second.in23() && second.playing()) {
                    answerSearch(second, -1);
                } else if (second.in22() && second.playing()) {
                    finishStroke(second.scene22());
                } else if (second.in21() && second.playing()) {
                    finishInspection(second.scene21(), second.scene21().task(), -1);
                } else if (second.comparing()) {
                    second.scene20().inspect(0);
                    commitBeat();
                } else selectSecond(second, 2);
            } else if (story.beat.isLandingChoice()) {
                chooseLanding(story.beat, LandingChoice.timeout(story.beat));
            } else if (story.beat.isWhistleChoice()) {
                chooseWhistle(story.beat, WhistleChoice.timeout(story.beat));
            } else if (story.beat.isBankChoice()) {
                chooseBank(story.beat, BankChoice.TIMEOUT);
            } else if (story.beat == Beat.RIVER_CHOICE) {
                chooseRiver(RiverChoice.TIMEOUT);
            } else if (story.beat == Beat.CELLAR_CHOICE) {
                chooseCellar(CellarChoice.TIMEOUT);
            } else if (story.beat == Beat.EXIT_CHOICE) {
                chooseExit(ExitChoice.TIMEOUT);
            } else if (story.beat == Beat.ROAD_PICK) {
                chooseRoad(RoadChoice.TIMEOUT);
            } else if (story.beat == Beat.HOLD_PICK) {
                chooseHold(HoldChoice.TIMEOUT);
            } else if (story.beat == Beat.CARGO_PICK) {
                chooseCargo(CargoChoice.TIMEOUT);
            } else if (story.beat == Beat.ANVIL_PICK) {
                chooseAnvil(AnvilChoice.TIMEOUT);
            } else if (story.beat.isGuardRelayChoice()) {
                chooseGuardRelay(GuardRelayChoice.TIMEOUT);
            } else if (story.beat.isGuardScoutChoice()) {
                chooseGuardScout(GuardScoutChoice.TIMEOUT);
            } else if (story.beat.isGuardWatchChoice()) {
                chooseGuardWatch(GuardWatchChoice.TIMEOUT);
            } else if (story.beat.isEntranceChoice()) {
                chooseEntrance(EntranceChoice.TIMEOUT);
            } else if (story.beat.isFinaleChoice()) {
                chooseFinale(FinaleChoice.TIMEOUT);
            } else if (story.beat.isDepartChoice()) {
                chooseDepart(DepartChoice.TIMEOUT);
            } else if (story.beat.isTransferChoice()) {
                chooseTransfer(TransferChoice.TIMEOUT);
            } else if (story.beat.isTurnChoice()) {
                chooseTurn(TurnChoice.TIMEOUT);
            } else if (story.beat.isLeadChoice()) {
                chooseLead(LeadChoice.TIMEOUT);
            } else if (story.beat.isCrossChoice()) {
                chooseCross(CrossChoice.TIMEOUT);
            } else if (story.beat.isTrustChoice()) {
                chooseTrust(TrustChoice.TIMEOUT);
            } else if (story.beat.isPassageChoice()) {
                choosePassage(PassageChoice.TIMEOUT);
            } else if (story.beat == Beat.OUTLET_PICK) {
                chooseOutlet(OutletChoice.TIMEOUT);
            } else if (story.beat == Beat.HUSH_CHOICE) {
                chooseSignal(SignalChoice.TIMEOUT);
            } else if (story.beat.isEntryChoice()) {
                chooseEntry(EntryChoice.timeout(story.beat));
            } else if (story.beat.isEmberChoice()) {
                chooseEmber(null);
            } else if (story.beat == Beat.BOAT_CHOICE) {
                chooseBoat(BoatChoice.TIMEOUT);
            } else if (story.beat == Beat.PAPER_CHOICE) {
                choosePaper(PaperChoice.TIMEOUT);
            } else if (story.beat == Beat.ESCORT_CHOICE) {
                chooseEscort(EscortChoice.TIMEOUT);
            } else if (story.beat == Beat.ALARM_CHOICE) {
                chooseAlarm(AlarmChoice.TIMEOUT);
            } else {
                chooseRescue(RescueChoice.TIMEOUT);
            }
            return;
        }
        if (!warning && left <= RescueTimer.WARNING_MS) {
            warning = true;
            timeBar.setProgressTintList(ColorStateList.valueOf(0xfff35959));
        }
        showCountdown(left);
        timeBar.setProgress(left);
        timeBar.postOnAnimation(tick);
    }

    private void showCountdown(int millis) {
        int seconds = (millis + 999) / 1000;
        if (seconds != displayedSeconds) {
            displayedSeconds = seconds;
            String prefix = second != null || story.beat.speaker == OpeningStory.Speaker.NARRATOR
                    ? "남은 시간  " : story.speakerLabel() + "  ·  ";
            speaker.setText(prefix + seconds + "초");
            speaker.setVisibility(View.VISIBLE);
        }
    }

    private void chooseRescue(RescueChoice requested) {
        if (resumed && story.beat == Beat.RESCUE_CHOICE) {
            // A delayed click must not beat the deadline between two display frames.
            story.chooseRescue(timer.expired(SystemClock.elapsedRealtime()) ? RescueChoice.TIMEOUT : requested);
            commitBeat();
        }
    }

    private void chooseBoat(BoatChoice requested) {
        if (resumed && story.beat == Beat.BOAT_CHOICE) {
            story.chooseBoat(timer.expired(SystemClock.elapsedRealtime()) ? BoatChoice.TIMEOUT : requested);
            commitBeat();
        }
    }

    private void choosePaper(PaperChoice requested) {
        if (resumed && story.beat == Beat.PAPER_CHOICE) {
            story.choosePaper(timer.expired(SystemClock.elapsedRealtime()) ? PaperChoice.TIMEOUT : requested);
            commitBeat();
        }
    }

    private void chooseLanding(Beat prompt, LandingChoice choice) {
        if (!resumed || story.beat != prompt || timer == null) return;
        story.chooseLanding(prompt, timer.expired(SystemClock.elapsedRealtime()) ? LandingChoice.timeout(prompt) : choice);
        commitBeat();
    }

    private void chooseWhistle(Beat prompt, WhistleChoice choice) {
        if (!resumed || story.beat != prompt || timer == null) return;
        story.chooseWhistle(prompt, timer.expired(SystemClock.elapsedRealtime()) ? WhistleChoice.timeout(prompt) : choice);
        commitBeat();
    }

    private void chooseBank(Beat prompt, BankChoice choice) {
        if (!resumed || story.beat != prompt || timer == null) return;
        story.chooseBank(prompt, timer.expired(SystemClock.elapsedRealtime()) ? BankChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseRiver(RiverChoice choice) {
        if (!resumed || story.beat != Beat.RIVER_CHOICE) return;
        story.chooseRiver(timer.expired(SystemClock.elapsedRealtime()) ? RiverChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseCellar(CellarChoice choice) {
        if (!resumed || story.beat != Beat.CELLAR_CHOICE) return;
        story.chooseCellar(timer.expired(SystemClock.elapsedRealtime()) ? CellarChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseExit(ExitChoice choice) {
        if (!resumed || story.beat != Beat.EXIT_CHOICE) return;
        story.chooseExit(timer.expired(SystemClock.elapsedRealtime()) ? ExitChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseRoad(RoadChoice choice) {
        if (!resumed || story.beat != Beat.ROAD_PICK || timer == null) return;
        story.chooseRoad(timer.expired(SystemClock.elapsedRealtime()) ? RoadChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseHold(HoldChoice choice) {
        if (!resumed || story.beat != Beat.HOLD_PICK || timer == null) return;
        story.chooseHold(timer.expired(SystemClock.elapsedRealtime()) ? HoldChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseCargo(CargoChoice choice) {
        if (!resumed || story.beat != Beat.CARGO_PICK || timer == null) return;
        story.chooseCargo(timer.expired(SystemClock.elapsedRealtime()) ? CargoChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseAnvil(AnvilChoice choice) {
        if (!resumed || story.beat != Beat.ANVIL_PICK || timer == null) return;
        story.chooseAnvil(timer.expired(SystemClock.elapsedRealtime()) ? AnvilChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseGuardRelay(GuardRelayChoice choice) {
        if (!resumed || !story.beat.isGuardRelayChoice() || timer == null) return;
        story.chooseGuardRelay(timer.expired(SystemClock.elapsedRealtime()) ? GuardRelayChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseGuardScout(GuardScoutChoice choice) {
        if (!resumed || !story.beat.isGuardScoutChoice() || timer == null) return;
        story.chooseGuardScout(timer.expired(SystemClock.elapsedRealtime()) ? GuardScoutChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseGuardWatch(GuardWatchChoice choice) {
        if (!resumed || !story.beat.isGuardWatchChoice() || timer == null) return;
        story.chooseGuardWatch(timer.expired(SystemClock.elapsedRealtime()) ? GuardWatchChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseEntrance(EntranceChoice choice) {
        if (!resumed || !story.beat.isEntranceChoice() || timer == null) return;
        story.chooseEntrance(timer.expired(SystemClock.elapsedRealtime()) ? EntranceChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseFinale(FinaleChoice choice) {
        if (!resumed || !story.beat.isFinaleChoice() || timer == null) return;
        story.chooseFinale(timer.expired(SystemClock.elapsedRealtime()) ? FinaleChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseDepart(DepartChoice choice) {
        if (!resumed || !story.beat.isDepartChoice() || timer == null) return;
        story.chooseDepart(timer.expired(SystemClock.elapsedRealtime()) ? DepartChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseTransfer(TransferChoice choice) {
        if (!resumed || !story.beat.isTransferChoice() || timer == null) return;
        story.chooseTransfer(timer.expired(SystemClock.elapsedRealtime()) ? TransferChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseTurn(TurnChoice choice) {
        if (!resumed || !story.beat.isTurnChoice() || timer == null) return;
        story.chooseTurn(timer.expired(SystemClock.elapsedRealtime()) ? TurnChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseLead(LeadChoice choice) {
        if (!resumed || !story.beat.isLeadChoice() || timer == null) return;
        story.chooseLead(timer.expired(SystemClock.elapsedRealtime()) ? LeadChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseCross(CrossChoice choice) {
        if (!resumed || !story.beat.isCrossChoice() || timer == null) return;
        story.chooseCross(timer.expired(SystemClock.elapsedRealtime()) ? CrossChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseTrust(TrustChoice choice) {
        if (!resumed || !story.beat.isTrustChoice() || timer == null) return;
        story.chooseTrust(timer.expired(SystemClock.elapsedRealtime()) ? TrustChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void choosePassage(PassageChoice choice) {
        if (!resumed || !story.beat.isPassageChoice() || timer == null) return;
        story.choosePassage(timer.expired(SystemClock.elapsedRealtime()) ? PassageChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseOutlet(OutletChoice choice) {
        if (!resumed || story.beat != Beat.OUTLET_PICK || timer == null) return;
        story.chooseOutlet(timer.expired(SystemClock.elapsedRealtime()) ? OutletChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseSignal(SignalChoice choice) {
        if (!resumed || story.beat != Beat.HUSH_CHOICE) return;
        story.chooseSignal(timer.expired(SystemClock.elapsedRealtime()) ? SignalChoice.TIMEOUT : choice);
        commitBeat();
    }

    private void chooseEntry(EntryChoice choice) {
        if (!resumed || story.beat != choice.prompt) return;
        story.chooseEntry(timer.expired(SystemClock.elapsedRealtime()) ? EntryChoice.timeout(story.beat) : choice);
        commitBeat();
    }

    private void chooseEmber(EmberChoice choice) {
        Beat beat = story.beat;
        if (!resumed || !beat.isEmberChoice()) return;
        if (timer != null && timer.expired(SystemClock.elapsedRealtime())) {
            choice = beat == Beat.FORK_CHOICE ? EmberChoice.SMOKE : EmberChoice.LATE;
        }
        if (choice == null || choice.prompt != beat) return;
        story.chooseEmber(choice);
        commitBeat();
    }

    private void chooseEscort(EscortChoice choice) {
        if (resumed && story.beat == Beat.ESCORT_CHOICE) {
            story.chooseEscort(timer.expired(SystemClock.elapsedRealtime()) ? EscortChoice.TIMEOUT : choice);
            commitBeat();
        }
    }

    private void chooseFire(FireChoice choice) {
        if (resumed && story.beat == Beat.FIRE_CHOICE) {
            story.chooseFire(choice);
            commitBeat();
        }
    }

    private void chooseAlarm(AlarmChoice requested) {
        if (resumed && story.beat == Beat.ALARM_CHOICE) {
            story.chooseAlarm(timer.expired(SystemClock.elapsedRealtime()) ? AlarmChoice.TIMEOUT : requested);
            commitBeat();
        }
    }

    private void chooseLedger(LedgerChoice choice) {
        if (resumed && story.beat == Beat.LEDGER_CHOICE) {
            story.chooseLedger(choice);
            commitBeat();
        }
    }

    private void chooseGate(GateChoice choice) {
        if (story.beat == Beat.WIND_CHOICE) {
            story.chooseGate(choice);
            commitBeat();
        }
    }

    private void commitBeat() {
        timeBar.removeCallbacks(tick);
        timer = null;
        if (trial != null) forge.requestActionRefresh(false);
        trial = null;
        trialButton = null;
        trialFinger = -1;
        if (actionPanel != null) {
            actionPanel.pauseAction();
            footer.removeView(actionPanel);
        }
        actionPanel = null;
        action = null;
        save.edit().putString("beat", story.beat.name())
                .putString(SECOND, second == null ? null : second.save())
                .putString("repair", story.repair.name())
                .putString(CHAPTER_1_RESCUE_CHOICE, story.rescueChoice.name())
                .putString(CHAPTER_1_OFFICE_CHOICE, story.officeChoice.name())
                .putString(CHAPTER_1_DUTY, story.duty.name())
                .putString(CHAPTER_1_GATE_CHOICE, story.gateChoice.name())
                .putString(CHAPTER_1_BOAT_CHOICE, story.boatChoice.name())
                .putString(CHAPTER_1_JUNCTION_CHOICE, story.junctionChoice.name())
                .putString(CHAPTER_1_PAPER_CHOICE, story.paperChoice.name())
                .putString(CHAPTER_1_LEDGER_CHOICE, story.ledgerChoice.name())
                .putString(CHAPTER_1_ALARM_CHOICE, story.alarmChoice.name())
                .putString(CHAPTER_2_FIRE_CHOICE, story.fireChoice.name())
                .putString(CHAPTER_2_FIRE_OUTCOME, story.fireOutcome.name())
                .putString(CHAPTER_2_ESCORT_CHOICE, story.escortChoice.name())
                .putString(RIVER_CHOICE, story.riverChoice.name())
                .putString(BANK_CHOICE, story.bankChoice.name())
                .putString(WHISTLE_CHOICE, story.whistleChoice.name())
                .putString(LANDING_CHOICE, story.landingChoice.name())
                .putString(BANK_OUTCOME, story.bankOutcome.name())
                .putString(WHISTLE_OUTCOME, story.whistleOutcome.name())
                .putString(LANDING_OUTCOME, story.landingOutcome.name())
                .remove(ACTION_ELAPSED).remove(WRONG_ROW)
                .putString(CELLAR_CHOICE, story.cellarChoice.name())
                .putString(LIFT_OUTCOME, story.liftOutcome.name())
                .putString(EXIT_CHOICE, story.exitChoice.name())
                .putString(ROAD_CHOICE, story.roadChoice.name())
                .putString(HOLD_CHOICE, story.holdChoice.name())
                .putString(CARGO_CHOICE, story.cargoChoice.name())
                .putString(ANVIL_CHOICE, story.anvilChoice.name())
                .putString(OUTLET_CHOICE, story.outletChoice.name())
                .putString(PASSAGE_CHOICE, story.passageChoice.name())
                .putString(TRUST_CHOICE, story.trustChoice.name())
                .putString(CROSS_CHOICE, story.crossChoice.name())
                .putString(LEAD_CHOICE, story.leadChoice.name())
                .putString(TURN_CHOICE, story.turnChoice.name())
                .putString(TRANSFER_CHOICE, story.transferChoice.name())
                .putString(DEPART_CHOICE, story.departChoice.name())
                .putString(FINALE_CHOICE, story.finaleChoice.name())
                .putString(ENTRANCE_CHOICE, story.entranceChoice.name())
                .putString(GUARD_WATCH_CHOICE, story.guardWatchChoice.name())
                .putString(GUARD_RELAY_CHOICE, story.guardRelayChoice.name())
                .putString(GUARD_SCOUT_CHOICE, story.guardScoutChoice.name())
                .putString(SIGNAL_CHOICE, story.signalChoice.name())
                .putString(STRUGGLE_OUTCOME, story.struggleOutcome.name())
                .putString(ENTRY_CHOICE, story.entryChoice.name())
                .putString(EMBER_CHOICE, story.emberChoice.name())
                .putString(EMBER_OUTCOME, story.emberOutcome.name())
                .putString(CHAPTER_2_ALLEY_CHOICE, story.alleyChoice.name())
                .putBoolean(CHAPTER_1_CROSSED_UNSEEN, story.crossedUnseen)
                .remove(CHOICE_REMAINING)
                .remove(ACTION_PROGRESS).remove(ACTION_GRACE).remove(ACTION_STROKES)
                .remove(ACTION_TIME).remove(ACTION_TAPS)
                .putString(CHAPTER_1_POST_CHOICE, story.postChoice.name())
                .putString(CHAPTER_1_DIKE_CHOICE, story.dikeChoice.name())
                .putString(CHAPTER_1_STOREHOUSE_CHOICE, story.storehouseChoice.name())
                .apply();
        showBeat(0);
        if (!resumed) return;
        if (second != null) {
            SecondMinu.Card card = second.card();
            if (card.image.equals("smith-taps.webp") || (second.in21() && card.text.endsWith("땅."))) {
                if (card.text.endsWith("땅, 땅.")) sounds.play(sheathKnocks, .8f, .8f, 1, 0, 1f);
                else playClink();
            } else if (card.text.endsWith("철그렁.")) playClink();
            return;
        }
        switch (story.beat) {
            case SIGNAL_ONE, SIGNAL_TWO, SIGNAL_THREE -> sounds.play(bell, .65f, .65f, 1, 0, 1f);
            case ESCORT_THREE, STUB_KNOCK, EXIT_KNOCK -> sounds.play(railKnocks, .8f, .8f, 1, 0, 1f);
            case ESCORT_ECHO -> sounds.play(sheathKnocks, .42f, .42f, 1, 0, .9f);
            case ESCORT_TWO_TAPS, STUB_ECHO -> sounds.play(sheathKnocks, .8f, .8f, 1, 0, 1f);
            case ALARM_SOUND, FIRE_TITLE -> sounds.play(fireBell, .7f, .7f, 1, 0, 1f);
            case TIE_SIGNAL, RING_SAFE, LATE_BELL -> sounds.play(signal, .65f, .65f, 1, 0, 1f);
            case REQUEST, FIX_HIT, CELLAR_METAL, HIDDEN_CLINK, COPY_GIVE -> playClink();
            case REPAIRING -> {
                if (story.repair == Repair.GRIP) playClink();
            }
            case POST_FOOTSTEPS -> {
                if (story.repair != Repair.SCABBARD) playClink();
            }
            default -> { }
        }
    }

    private void playClink() {
        sounds.play(clink, .48f, .48f, 1, 0, 1f);
    }

    private void choose(Repair repair) {
        if (story.beat == Beat.CHOICE) {
            story.choose(repair);
            commitBeat();
        }
    }

    private void advance() {
        if (!resumed || timer != null || story.beat.hasChoices() || story.beat.action() != null
                || SystemClock.elapsedRealtime() < nextTapAt) return;
        if (page + 1 < pageStarts.size()) {
            page++;
            displayPage();
        } else if (second != null && !second.finished()) {
            second.next();
            commitBeat();
        } else if (second != null && !second.in20()) {
            second.start20(story);
            commitBeat();
        } else if (second != null && !second.in21()) {
            second.start21(story);
            commitBeat();
        } else if (second != null && !second.in22()) {
            second.start22(story);
            commitBeat();
        } else if (second != null && !second.in23()) {
            second.start23(story);
            commitBeat();
        } else if (second != null && !second.in24()) {
            second.start24(story);
            commitBeat();
        } else if (second != null && !second.in25()) {
            second.start25(story);
            commitBeat();
        } else if (second == null && SecondMinu.continues(story.beat)) {
            second = new SecondMinu(story);
            commitBeat();
        } else if ((story.beat.isRoadChapter() || story.beat.isGuardChapter()) && story.beat.isEnding()) {
            // The next scene is not implemented yet. Preserve the checkpoint.
            return;
        } else if (story.beat.isEnding()) {
            second = null;
            timer = null;
            story.restart();
            commitBeat();
        } else {
            story.beat = story.beat.next(story);
            commitBeat();
        }
    }

    private void selectLanding() {
        if (!resumed || timer != null || action != null) return;
        OpeningStory.LandingSample[] samples = OpeningStory.LandingSample.values();
        String[] shortcuts = {"20-A  지하 대장간 · 원본 기억", "20-A  지하 대장간 · 원본 미확인",
                "20-B  오두막의 명단", "20-C  작업장의 열쇠", "20-D  선착장의 이름",
                "19-A  대장간 뒷문", "19-B  큰 나무 아래 오두막", "19-C  열쇠를 망가뜨린 뒤",
                "19-C  열쇠 조작 실패", "19-D  선착장에서의 탈출"};
        String[] roadShortcuts = {"26-A  닫히는 문 · 미완성 열쇠 있음", "26-A  닫히는 문 · 미완성 열쇠 없음"};
        String[] holdShortcuts = {"27-A  닫힌 방 · 수레 추적", "27-A  닫힌 방 · 샛길에서 들은 단서", "27-A  닫힌 방 · 시간 초과"};
        String[] cargoShortcuts = {"28-A  감춰 둔 짐 · 구조 성공", "28-A  감춰 둔 짐 · 감시", "28-A  감춰 둔 짐 · 시간 초과"};
        String[] anvilShortcuts = {"29-A  다시 만난 스승 · 구조 / 보따리 추적", "29-A  다시 만난 스승 · 감시 / 상자 조사", "29-A  다시 만난 스승 · 시간 초과"};
        String[] outletShortcuts = {"30-A  열린 출구 · 도식 동행 / 만복 대화", "30-A  열린 출구 · 단독 / 새벽 종 단서", "30-A  열린 출구 · 시간 초과"};
        String[] passageShortcuts = {"31-A  갈라진 길 · 바깥 / 도식 동행", "31-A  갈라진 길 · 바깥 / 단독",
                "31-A  갈라진 길 · 지하 잔류", "31-A  갈라진 길 · 시간 초과 / 도식 동행",
                "31-A  갈라진 길 · 시간 초과 / 단독"};
        String[] trustShortcuts = {"32-A 짧은 기회 · 바깥 / 짐 단서 / 도식 동행", "32-A 짧은 기회 · 바깥 / 길만 나옴",
                "32-A 짧은 기회 · 바깥 / 시간 초과", "32-A 짧은 기회 · 지하 / 계단 확인 / 단독",
                "32-A 짧은 기회 · 지하 / 감방 확인 / 도식 동행", "32-A 짧은 기회 · 지하 / 시간 초과"};
        String[] crossShortcuts = {"33-A 길목의 사람들 · 바깥 / 사정 설명 / 도식 동행",
                "33-A 길목의 사람들 · 바깥 / 길만 질문", "33-A 길목의 사람들 · 바깥 / 시간 초과",
                "33-A 길목의 사람들 · 지하 / 나무패 있음 / 단독",
                "33-A 길목의 사람들 · 지하 / 짐꾼 관찰 / 도식 동행",
                "33-A 길목의 사람들 · 지하 / 나무패 없음 / 시간 초과"};
        String[] leadShortcuts = {"34-A 엇갈리는 발걸음 · 창고 추적 / 도식 동행",
                "34-A 엇갈리는 발걸음 · 경비 관찰", "34-A 엇갈리는 발걸음 · 바깥 시간 초과",
                "34-A 엇갈리는 발걸음 · 계단 확인 / 나무패", "34-A 엇갈리는 발걸음 · 왼쪽 방문 / 도식 동행",
                "34-A 엇갈리는 발걸음 · 지하 시간 초과"};
        String[] turnShortcuts = {"35-A 옮겨지는 짐 · 창고", "35-A 옮겨지는 짐 · 초소", "35-A 옮겨지는 짐 · 바깥 시간 초과", "35-A 옮겨지는 짐 · 계단 / 나무패", "35-A 옮겨지는 짐 · 감방", "35-A 옮겨지는 짐 · 지하 시간 초과"};
        String[] transferShortcuts = {"36-A 새벽 전 인수 · 수레 추적 / 도식", "36-A 새벽 전 인수 · 초소 / 종이", "36-A 새벽 전 인수 · 계단 / 나무패", "36-A 새벽 전 인수 · 감방 / 도식", "36-A 새벽 전 인수 · 계단 / 나무패 없음", "36-A 새벽 전 인수 · 감방 / 시간 초과"};
        String[] departShortcuts = {"37-A 두 갈래 발걸음 · 수레 / 보따리", "37-A 두 갈래 발걸음 · 수레 / 옆문", "37-A 두 갈래 발걸음 · 수레 / 놓침",
                "37-A 두 갈래 발걸음 · 큰길 / 종이", "37-A 두 갈래 발걸음 · 큰길 / 작은 문", "37-A 두 갈래 발걸음 · 큰길 / 놓침",
                "37-A 두 갈래 발걸음 · 지하 / 계단", "37-A 두 갈래 발걸음 · 지하 / 기록", "37-A 두 갈래 발걸음 · 지하 / 놓침",
                "37-A 두 갈래 발걸음 · 노인 은신 / 도식", "37-A 두 갈래 발걸음 · 큰 문 / 도식", "37-A 두 갈래 발걸음 · 큰 문 닫힘"};
        String[] finaleShortcuts = {"38-A 사람을 구할 길 · 수레꾼 추적", "38-A 사람을 구할 길 · 초소 추적", "38-A 사람을 구할 길 · 삼거리 놓침",
                "38-A 사람을 구할 길 · 상인", "38-A 사람을 구할 길 · 마당 입구", "38-A 사람을 구할 길 · 큰길 놓침",
                "38-A 사람을 구할 길 · 계단 위", "38-A 사람을 구할 길 · 옆 방", "38-A 사람을 구할 길 · 닫힌 계단",
                "38-A 사람을 구할 길 · 노인 이동", "38-A 사람을 구할 길 · 노인 대화", "38-A 사람을 구할 길 · 노인 대기",
                "38-A 사람을 구할 길 · 큰 문 안", "38-A 사람을 구할 길 · 큰 문 밖", "38-A 사람을 구할 길 · 큰 문 놓침"};
        String[] entranceShortcuts = {"26-B 닫힌 문 너머 · 위장 / 미완성 열쇠 있음",
                "26-B 닫힌 문 너머 · 위장 / 미완성 열쇠 없음",
                "26-B 닫힌 문 너머 · 노출 / 미완성 열쇠 있음",
                "26-B 닫힌 문 너머 · 노출 / 미완성 열쇠 없음"};
        int finaleCount=finaleShortcuts.length;
        int departCount = finaleCount + departShortcuts.length;
        int transferCount = departCount + transferShortcuts.length;
        int turnCount = transferCount + turnShortcuts.length;
        int leadCount = turnCount + leadShortcuts.length;
        int crossCount = leadCount + crossShortcuts.length;
        int trustCount = crossCount + trustShortcuts.length;
        int passageCount = trustCount + passageShortcuts.length;
        int outletCount = passageCount + outletShortcuts.length;
        int anvilCount = outletCount + anvilShortcuts.length;
        int cargoCount = anvilCount + cargoShortcuts.length;
        int holdCount = cargoCount + holdShortcuts.length;
        int roadCount = holdCount + roadShortcuts.length;
        int dawnCount = roadCount + BeforeDawn.SHORTCUTS.length;
        int callCount = dawnCount + RollCall.SHORTCUTS.length;
        int recent = callCount + Erased.SHORTCUTS.length;
        int count = recent + Returned.SHORTCUTS.length;
        int latest = count + DoNotAnswer.SHORTCUTS.length;
        String[] names = new String[latest + shortcuts.length + samples.length];
        System.arraycopy(finaleShortcuts, 0, names, 0, finaleCount);
        System.arraycopy(departShortcuts, 0, names, finaleCount, departShortcuts.length);
        System.arraycopy(transferShortcuts, 0, names, departCount, transferShortcuts.length);
        System.arraycopy(turnShortcuts, 0, names, transferCount, turnShortcuts.length);
        System.arraycopy(leadShortcuts, 0, names, turnCount, leadShortcuts.length);
        System.arraycopy(crossShortcuts, 0, names, leadCount, crossShortcuts.length);
        System.arraycopy(trustShortcuts, 0, names, crossCount, trustShortcuts.length);
        System.arraycopy(passageShortcuts, 0, names, trustCount, passageCount - trustCount);
        System.arraycopy(outletShortcuts, 0, names, passageCount, outletCount - passageCount);
        System.arraycopy(anvilShortcuts, 0, names, outletCount, anvilCount - outletCount);
        System.arraycopy(cargoShortcuts, 0, names, anvilCount, cargoCount - anvilCount);
        System.arraycopy(holdShortcuts, 0, names, cargoCount, holdCount - cargoCount);
        System.arraycopy(roadShortcuts, 0, names, holdCount, roadCount - holdCount);
        System.arraycopy(BeforeDawn.SHORTCUTS, 0, names, roadCount, dawnCount - roadCount);
        System.arraycopy(RollCall.SHORTCUTS, 0, names, dawnCount, callCount - dawnCount);
        System.arraycopy(Erased.SHORTCUTS, 0, names, callCount, recent - callCount);
        System.arraycopy(Returned.SHORTCUTS, 0, names, recent, count - recent);
        System.arraycopy(DoNotAnswer.SHORTCUTS, 0, names, count, latest - count);
        System.arraycopy(shortcuts, 0, names, latest, shortcuts.length);
        for (int i = 0; i < samples.length; i++) names[latest + shortcuts.length + i] = "18  " + samples[i].label;
        String[] watchShortcuts = {"27-B 갈림길의 기다림 · 위장 / 지시 확인",
                "27-B 갈림길의 기다림 · 위장 / 문밖 대기", "27-B 갈림길의 기다림 · 위장 / 시간 초과",
                "27-B 갈림길의 기다림 · 노출 / 올린 문 / 열쇠 남김",
                "27-B 갈림길의 기다림 · 노출 / 올린 문 / 열쇠 확보",
                "27-B 갈림길의 기다림 · 노출 / 올린 문 / 시간 초과",
                "27-B 갈림길의 기다림 · 노출 / 부서진 문 / 열쇠 남김",
                "27-B 갈림길의 기다림 · 노출 / 부서진 문 / 열쇠 확보",
                "27-B 갈림길의 기다림 · 노출 / 부서진 문 / 시간 초과"};
        String[] scoutShortcuts = {"28-B 문 너머의 종이 · 위장 / 남자 추적",
                "28-B 문 너머의 종이 · 위장 / 벤치 대기",
                "28-B 문 너머의 종이 · 위장 / 경비 질문",
                "28-B 문 너머의 종이 · 노출 / 올린 문 / 두 아이 건넘",
                "28-B 문 너머의 종이 · 노출 / 올린 문 / 민우 남음",
                "28-B 문 너머의 종이 · 노출 / 올린 문 / 시간 초과",
                "28-B 문 너머의 종이 · 노출 / 부서진 문 / 두 아이 건넘",
                "28-B 문 너머의 종이 · 노출 / 부서진 문 / 민우 남음",
                "28-B 문 너머의 종이 · 노출 / 부서진 문 / 시간 초과"};
        String[] relayShortcuts = {"29-B 이어지는 발소리 · 종이 전달 확인", "29-B 이어지는 발소리 · 닫힌 방문", "29-B 이어지는 발소리 · 벤치 복귀",
                "29-B 이어지는 발소리 · 남자 확인", "29-B 이어지는 발소리 · 대기실", "29-B 이어지는 발소리 · 경비 감시",
                "29-B 이어지는 발소리 · 바닥문 / 손수건 남음", "29-B 이어지는 발소리 · 바닥문 / 손수건 챙김",
                "29-B 이어지는 발소리 · 올린 문 / 세 사람 재회", "29-B 이어지는 발소리 · 부서진 문 / 세 사람 재회",
                "29-B 이어지는 발소리 · 올린 문 / 서진 먼저", "29-B 이어지는 발소리 · 부서진 문 / 서진 먼저"};
        String[] allNames = new String[relayShortcuts.length + scoutShortcuts.length + watchShortcuts.length + entranceShortcuts.length + names.length];
        System.arraycopy(relayShortcuts, 0, allNames, 0, relayShortcuts.length);
        System.arraycopy(scoutShortcuts, 0, allNames, relayShortcuts.length, scoutShortcuts.length);
        System.arraycopy(watchShortcuts, 0, allNames, relayShortcuts.length + scoutShortcuts.length, watchShortcuts.length);
        System.arraycopy(entranceShortcuts, 0, allNames, relayShortcuts.length + scoutShortcuts.length + watchShortcuts.length, entranceShortcuts.length);
        System.arraycopy(names, 0, allNames, relayShortcuts.length + scoutShortcuts.length + watchShortcuts.length + entranceShortcuts.length, names.length);
        new android.app.AlertDialog.Builder(this)
                .setTitle("선택하면 테스트 앱의 진행 기록이 바뀝니다")
                .setItems(allNames, (dialog, index) -> {
                    if (!resumed) return;
                    second = null;
                    if (index < relayShortcuts.length) {
                        GuardWatchChoice watch = index<3 || (index>=6 && index<10) ? GuardWatchChoice.ADVANCE : GuardWatchChoice.CAUTION;
                        GuardScoutChoice scout = switch(index) {
                            case 1,5 -> GuardScoutChoice.TIMEOUT;
                            case 2,4,8,9,10,11 -> GuardScoutChoice.CAUTION;
                            default -> GuardScoutChoice.ADVANCE;
                        };
                        story.previewGuardRelay(index%2==1, index<6?ExitChoice.DISGUISE:ExitChoice.TIMEOUT,
                            EntranceChoice.CAUTION,index!=9 && index!=11,watch,scout);
                        nextTapAt=0; commitBeat(); return;
                    }
                    index -= relayShortcuts.length;
                    if (index < scoutShortcuts.length) {
                        story.previewGuardScout(index % 2 == 0, index < 3 ? ExitChoice.DISGUISE : ExitChoice.TIMEOUT,
                                EntranceChoice.CAUTION,index < 6,
                                switch(index % 3) {
                                    case 0 -> GuardWatchChoice.ADVANCE;
                                    case 1 -> GuardWatchChoice.CAUTION;
                                    default -> GuardWatchChoice.TIMEOUT;
                                });
                        nextTapAt=0; commitBeat(); return;
                    }
                    index -= scoutShortcuts.length;
                    if (index < watchShortcuts.length) {
                        story.previewGuardWatch(index % 2 == 0, index < 3 ? ExitChoice.DISGUISE : ExitChoice.TIMEOUT,
                                switch (index % 3) {
                                    case 0 -> EntranceChoice.ADVANCE;
                                    case 1 -> EntranceChoice.CAUTION;
                                    default -> EntranceChoice.TIMEOUT;
                                }, index < 6);
                        nextTapAt=0; commitBeat(); return;
                    }
                    index -= watchShortcuts.length;
                    if (index < entranceShortcuts.length) {
                        story.previewEntrance(index % 2 == 0, index < 2 ? ExitChoice.DISGUISE : ExitChoice.TIMEOUT);
                        nextTapAt=0; commitBeat(); return;
                    }
                    index -= entranceShortcuts.length;
                    int older = index - latest;
                    int trustIndex = index - crossCount;
                    int crossIndex = index - leadCount;
                    if (index < finaleCount) {
                        int group=index/3, answer=index%3;
                        story.previewFinale(RoadChoice.FOLLOW, group==0 || (group>=3 && answer!=2) ? HoldChoice.RELEASE : HoldChoice.WATCH,
                            CargoChoice.FOLLOW, AnvilChoice.TALK, group<2 ? OutletChoice.EXIT : group==2 ? OutletChoice.STAY : OutletChoice.TIMEOUT,
                            PassageChoice.TRACE, group==2 && answer==0 ? TrustChoice.RISK : TrustChoice.CAUTION,
                            group==0 || group==2 ? CrossChoice.TRACE : CrossChoice.SEEK, LeadChoice.ADVANCE,
                            group==1 ? TurnChoice.ALTERNATE : TurnChoice.ADVANCE,
                            group==4 ? TransferChoice.ALTERNATE : TransferChoice.ADVANCE,
                            answer==0 ? DepartChoice.ADVANCE : answer==1 ? DepartChoice.ALTERNATE : DepartChoice.TIMEOUT);
                    } else if (index < departCount) {
                        int group=(index-finaleCount)/3, answer=(index-finaleCount)%3;
                        story.previewDepart(RoadChoice.FOLLOW, group==0 || (group==3 && answer!=2) ? HoldChoice.RELEASE : HoldChoice.WATCH,
                            CargoChoice.FOLLOW, AnvilChoice.TALK, group<2 ? OutletChoice.EXIT : group==3 ? OutletChoice.TIMEOUT : OutletChoice.STAY,
                            PassageChoice.TRACE, group==2 && answer==0 ? TrustChoice.RISK : TrustChoice.CAUTION,
                            group==0 || group==2 ? CrossChoice.TRACE : CrossChoice.SEEK, LeadChoice.ADVANCE,
                            group==1 ? TurnChoice.ALTERNATE : TurnChoice.ADVANCE,
                            answer==0 ? TransferChoice.ADVANCE : answer==1 ? TransferChoice.ALTERNATE : TransferChoice.TIMEOUT);
                    } else if (index < transferCount) {
                        int section = index - departCount;
                        story.previewTransfer(RoadChoice.FOLLOW, section == 0 || section == 3 ? HoldChoice.RELEASE : HoldChoice.WATCH,
                            CargoChoice.FOLLOW, AnvilChoice.TALK, section < 2 ? OutletChoice.EXIT : section == 3 ? OutletChoice.TIMEOUT : OutletChoice.STAY,
                            PassageChoice.TRACE, section == 2 ? TrustChoice.RISK : TrustChoice.CAUTION,
                            section == 0 || section == 2 || section == 4 ? CrossChoice.TRACE : CrossChoice.SEEK,
                            LeadChoice.ADVANCE, section == 5 ? TurnChoice.TIMEOUT : section == 1 ? TurnChoice.ALTERNATE : TurnChoice.ADVANCE);
                    } else if (index < turnCount) story.previewTurn(RoadChoice.FOLLOW,
                            (index - transferCount) == 0 || (index - transferCount) == 4 ? HoldChoice.RELEASE : HoldChoice.WATCH, CargoChoice.FOLLOW, AnvilChoice.TALK,
                            (index - transferCount) < 3 ? OutletChoice.EXIT : (index - transferCount) == 3 ? OutletChoice.STAY : OutletChoice.TIMEOUT,
                            (index - transferCount) % 3 == 0 ? PassageChoice.TRACE : (index - transferCount) % 3 == 1 ? PassageChoice.CHECK : PassageChoice.TIMEOUT,
                            (index - transferCount) % 3 == 0 ? TrustChoice.RISK : (index - transferCount) % 3 == 1 ? TrustChoice.CAUTION : TrustChoice.TIMEOUT,
                            (index - transferCount) % 3 == 0 ? CrossChoice.TRACE : (index - transferCount) % 3 == 1 ? CrossChoice.SEEK : CrossChoice.TIMEOUT,
                            (index - transferCount) % 3 == 0 ? LeadChoice.ADVANCE : (index - transferCount) % 3 == 1 ? LeadChoice.ALTERNATE : LeadChoice.TIMEOUT);
                    else if (index < leadCount) story.previewLead(RoadChoice.FOLLOW,
                            (index - turnCount) == 0 || (index - turnCount) == 4 ? HoldChoice.RELEASE : HoldChoice.WATCH,
                            CargoChoice.FOLLOW, AnvilChoice.TALK,
                            (index - turnCount) < 3 ? OutletChoice.EXIT : (index - turnCount) == 3 ? OutletChoice.STAY : OutletChoice.TIMEOUT,
                            switch ((index - turnCount) % 3) {
                                case 0 -> PassageChoice.TRACE;
                                case 1 -> PassageChoice.CHECK;
                                default -> PassageChoice.TIMEOUT;
                            },
                            switch ((index - turnCount) % 3) {
                                case 0 -> TrustChoice.RISK;
                                case 1 -> TrustChoice.CAUTION;
                                default -> TrustChoice.TIMEOUT;
                            },
                            switch ((index - turnCount) % 3) {
                                case 0 -> CrossChoice.TRACE;
                                case 1 -> CrossChoice.SEEK;
                                default -> CrossChoice.TIMEOUT;
                            });
                    else if (index < crossCount) story.previewCross(RoadChoice.FOLLOW,
                            crossIndex == 0 || crossIndex == 4 ? HoldChoice.RELEASE : HoldChoice.WATCH,
                            CargoChoice.FOLLOW, AnvilChoice.TALK,
                            crossIndex < 3 ? OutletChoice.EXIT : crossIndex == 3 ? OutletChoice.STAY : OutletChoice.TIMEOUT,
                            switch (crossIndex % 3) {
                                case 0 -> PassageChoice.TRACE;
                                case 1 -> PassageChoice.CHECK;
                                default -> PassageChoice.TIMEOUT;
                            },
                            switch (crossIndex % 3) {
                                case 0 -> TrustChoice.RISK;
                                case 1 -> TrustChoice.CAUTION;
                                default -> TrustChoice.TIMEOUT;
                            });
                    else if (index < trustCount) story.previewTrust(RoadChoice.FOLLOW,
                            trustIndex == 0 || trustIndex == 3 || trustIndex == 4 ? HoldChoice.RELEASE : HoldChoice.WATCH,
                            CargoChoice.FOLLOW, AnvilChoice.TALK,
                            trustIndex < 3 ? OutletChoice.EXIT : trustIndex == 3 ? OutletChoice.STAY : OutletChoice.TIMEOUT,
                            switch (trustIndex % 3) {
                                case 0 -> PassageChoice.TRACE;
                                case 1 -> PassageChoice.CHECK;
                                default -> PassageChoice.TIMEOUT;
                            });
                    else if (index < passageCount) story.previewPassage(RoadChoice.FOLLOW,
                            index - trustCount == 0 || index - trustCount == 2 || index - trustCount == 3 ? HoldChoice.RELEASE : HoldChoice.WATCH,
                            CargoChoice.FOLLOW, AnvilChoice.TALK,
                            index - trustCount < 2 ? OutletChoice.EXIT : index - trustCount == 2 ? OutletChoice.STAY : OutletChoice.TIMEOUT);
                    else if (index < outletCount) story.previewOutlet(RoadChoice.FOLLOW,
                            switch (index - passageCount) {
                                case 0 -> HoldChoice.RELEASE;
                                case 1 -> HoldChoice.WATCH;
                                default -> HoldChoice.TIMEOUT;
                            },
                            switch (index - passageCount) {
                                case 0 -> CargoChoice.FOLLOW;
                                case 1 -> CargoChoice.INSPECT;
                                default -> CargoChoice.TIMEOUT;
                            },
                            switch (index - passageCount) {
                                case 0 -> AnvilChoice.TALK;
                                case 1 -> AnvilChoice.LISTEN;
                                default -> AnvilChoice.TIMEOUT;
                            });
                    else if (index < anvilCount) story.previewAnvil(RoadChoice.FOLLOW,
                            switch (index - outletCount) {
                                case 0 -> HoldChoice.RELEASE;
                                case 1 -> HoldChoice.WATCH;
                                default -> HoldChoice.TIMEOUT;
                            },
                            switch (index - outletCount) {
                                case 0 -> CargoChoice.FOLLOW;
                                case 1 -> CargoChoice.INSPECT;
                                default -> CargoChoice.TIMEOUT;
                            });
                    else if (index < cargoCount) story.previewCargo(RoadChoice.FOLLOW, switch (index - anvilCount) {
                        case 0 -> HoldChoice.RELEASE;
                        case 1 -> HoldChoice.WATCH;
                        default -> HoldChoice.TIMEOUT;
                    });
                    else if (index < holdCount) story.previewHold(switch (index - cargoCount) {
                        case 0 -> RoadChoice.FOLLOW;
                        case 1 -> RoadChoice.LISTEN;
                        default -> RoadChoice.TIMEOUT;
                    });
                    else if (index < roadCount) story.previewRoad(index == holdCount);
                    else if (index < dawnCount) second = BeforeDawn.preview(story, index - roadCount);
                    else if (index < callCount) second = RollCall.preview(story, index - dawnCount);
                    else if (index < recent) second = Erased.preview(story, index - callCount);
                    else if (index < count) second = Returned.preview(story, index - recent);
                    else if (index < latest) second = DoNotAnswer.preview(story, index - count);
                    else if (older < 5) second = BorrowedName.preview(story, older);
                    else if (older < shortcuts.length) {
                        SecondMinu.preview(story, older - 5);
                        second = new SecondMinu(story);
                    } else story.previewLanding(samples[older - shortcuts.length]);
                    nextTapAt = 0;
                    commitBeat();
                })
                .setNegativeButton("취소", null)
                .show();
    }

    private void showBeat(int pageStart) {
        Beat beat = story.beat;
        SecondMinu.Card line = second == null ? null : second.card();
        int duration = second == null ? beat.timeLimitMs() : second.duration();
        if (landingJump != null) {
            landingJump.setEnabled(duration == 0 && beat.action() == null);
            landingJump.setAlpha(landingJump.isEnabled() ? 1f : .38f);
        }
        if (previousChoice != null) {
            previousChoice.setEnabled((second != null && (second.in20() || second.finished())) || story.previousChoice() != null);
            previousChoice.setAlpha(previousChoice.isEnabled() ? 1f : .38f);
        }
        boolean chapterTitle = isChapterTitle();
        if (chapterTitle && resumed) {
            TransitionManager.beginDelayedTransition((LinearLayout) heading.getParent(),
                    new Fade(Fade.OUT).setDuration(280));
        }
        heading.setVisibility(chapterTitle ? View.GONE : View.VISIBLE);
        boolean reading = beat.action() == SceneAction.Kind.MANIFEST;
        boolean recall = beat.action() != null && beat.action().isRecall();
        recallBoard.setVisibility(recall ? View.VISIBLE : View.GONE);
        boolean comparing = second != null && second.comparing();
        keyBoard.setVisibility(comparing ? View.VISIBLE : View.GONE);
        boolean searching = second != null && second.in23() && second.playing();
        boolean calling = searching && second.in24();
        callView.setVisibility(calling ? View.VISIBLE : View.GONE);
        search.setVisibility(searching && !calling ? View.VISIBLE : View.GONE);
        boolean rub = second != null && !searching && second.in22() && second.playing();
        strokes.setVisibility(rub ? View.VISIBLE : View.GONE);
        boolean inspect = second != null && !rub && !searching && second.in21() && second.playing()
                && second.scene21().task() != DoNotAnswer.Task.RECALL;
        inspection.setVisibility(inspect ? View.VISIBLE : View.GONE);
        forge.setVisibility(reading || recall || comparing || inspect || rub || searching ? View.GONE : heading.getVisibility());
        passengerBook.setVisibility(reading ? View.VISIBLE : View.GONE);
        footer.setVisibility(heading.getVisibility());
        if (chapterTitle) {
            pageStarts.clear();
            page = 0;
            if (second != null && second.in25() && second.scene25().chapterTitle()) {
                forge.showRiverCut(line.image, line.text);
                android.graphics.Bitmap chapterArt = forge.currentIllustration();
                chapterCard.show(second.scene25().chapterNumber(), second.scene25().chapterTitleText(),
                        chapterArt, forge.toneFor(chapterArt));
            } else {
                android.graphics.Bitmap chapterArt = forge.sceneImage(beat.cut, story.repair);
                chapterCard.show(beat, chapterArt, forge.toneFor(chapterArt));
            }
            if (resumed) startRain();
            return;
        }
        chapterCard.hide();
        if (rainStream != 0) {
            sounds.stop(rainStream);
            rainStream = 0;
        }
        int time = beat.isBeforeDawn() ? R.string.time_night : R.string.time_dawn;
        chapter.setText(beat.isFinaleScene() && beat.isEnding() ? "3장 A 완료 · 다음 " + (story.chapterFourPath()==OpeningStory.ChapterFourPath.TRACE ? "4장 B" : "4장 A") : beat.isRoadChapter() ? "3장 A · 땅속에 숨겨진 길" : beat.isGuardChapter() ? "3장 B · 경비대의 또 다른 얼굴" : switch (beat) {
            default -> beat.isRiverChapter() ? "2장 · 강 건너편의 불빛"
                    : beat.isWarehouseChapter() ? "2장 · 불길 속의 창고"
                    : beat.isPrologue() ? getString(R.string.prologue_title)
                    : getString(R.string.chapter_opening, getString(time));
        });
        if (line == null) {
            forge.show(story);
        } else {
            chapter.setText(second.in25() ? (second.scene25().chapterIntro() ? second.scene25().chapterName() : "2장 B · 새벽이 오기 전에") : second.in24() ? "2장 B · 대신 대답한 사람" : second.in23() ? "2장 B · 지워진 이름" : second.in22() ? "2장 B · 돌아온 사람들" : second.in21() ? "2장 B · 대답하지 마" : second.in20() ? "2장 B · 빌린 이름" : "2장 B · 또 한 명의 민우");
            forge.showRiverCut(line.image, line.text);
        }
        OpeningStory.Speaker who = line == null ? beat.speaker : line.speaker;
        OpeningStory.TextKind kind = line == null ? story.textKind() : line.kind;
        portrait.show(who, line == null ? beat.expression : line.face);
        speaker.setText(line == null ? story.speakerLabel() : line.label);
        speaker.setTextColor(kind == OpeningStory.TextKind.THOUGHT ? 0xffb8cff1 : ACCENT);
        speaker.setVisibility(who == OpeningStory.Speaker.NARRATOR ? View.GONE : View.VISIBLE);
        dialogue = line == null ? story.dialogue() : line.text;
        pageStarts.clear();
        pageStarts.add(0);
        page = 0;
        timeBar.setVisibility(duration > 0 ? View.VISIBLE : View.GONE);
        boolean playing = beat.action() != null;
        card.setVisibility(playing ? View.GONE : View.VISIBLE);
        actions.setVisibility(playing ? View.GONE : View.VISIBLE);
        if (playing) {
            showAction(beat);
            return;
        }
        boolean choosing = second == null ? beat.hasChoices() : duration > 0;
        message.setVisibility(choosing ? View.GONE : View.VISIBLE);
        choicePrompt.setVisibility(choosing ? View.VISIBLE : View.GONE);
        // The paginator must measure the same typeface that the visible view uses.
        applyStoryStyle(choosing ? choiceMessage : message, kind);
        if (choosing) {
            choiceMessage.setText(dialogue);
            choicePrompt.scrollTo(0, 0);
            if (second == null) showChoices(beat);
            else showSecondControls(second);
            return;
        }
        if (pageStart > 0) {
            pageStarts.add(pageStart);
        }
        page = pageStarts.size() - 1;
        displayPage();
        // Button rows can change the text space. Read the measured size after that layout.
        message.post(() -> paginate(currentPageStart()));
    }

    private void paginate(int anchor) {
        int width = message.getWidth() - message.getTotalPaddingLeft() - message.getTotalPaddingRight();
        int height = message.getHeight() - message.getTotalPaddingTop() - message.getTotalPaddingBottom();
        if (second != null && second.duration() > 0) return;
        if (isChapterTitle() || story.beat.hasChoices() || story.beat.action() != null || dialogue == null || width <= 0 || height <= 0) {
            return;
        }

        StaticLayout lines = StaticLayout.Builder.obtain(dialogue, 0, dialogue.length(), message.getPaint(), width)
                .setAlignment(Layout.Alignment.ALIGN_NORMAL)
                .setBreakStrategy(LineBreaker.BREAK_STRATEGY_SIMPLE)
                .setIncludePad(false)
                .setLineSpacing(message.getLineSpacingExtra(), message.getLineSpacingMultiplier())
                .build();
        pageStarts.clear();
        pageStarts.add(0);
        int first = 0;
        for (int line = 1; line < lines.getLineCount(); line++) {
            if (lines.getLineBottom(line) - lines.getLineTop(first) > height) {
                pageStarts.add(lines.getLineStart(line));
                first = line;
            }
        }
        page = 0;
        while (page + 1 < pageStarts.size() && pageStarts.get(page + 1) <= anchor) {
            page++;
        }
        displayPage();
    }

    private int currentPageStart() {
        return pageStarts.isEmpty() ? 0 : pageStarts.get(page);
    }

    private void displayPage() {
        boolean more = page + 1 < pageStarts.size();
        int end = more ? pageStarts.get(page + 1) : dialogue.length();
        message.setText(dialogue.substring(currentPageStart(), end).trim());

        boolean ending = second == null ? story.beat.isEnding() && !SecondMinu.continues(story.beat) : second.in25() && second.finished();
        boolean checkpoint = second == null && (story.beat.isRoadChapter() || story.beat.isGuardChapter()) && ending && !more;
        String label = checkpoint ? (story.beat.isFinaleScene() ? story.chapterFourPath().title + " 준비 중" : "다음 장면 준비 중")
                : ending && !more ? "첫 장면 다시 보기" : "계속  ›";
        if (actions.getChildCount() == 1 && actions.getChildAt(0) instanceof Button && actions.getChildAt(0).getTag() == null) {
            ((Button) actions.getChildAt(0)).setText(label);
        } else {
            actions.removeAllViews();
            addButton(label, false, this::advance);
        }
        actions.getChildAt(0).setEnabled(!checkpoint);
        actions.getChildAt(0).setAlpha(checkpoint ? .55f : 1f);
    }

    private void showAction(Beat beat) {
        actions.removeAllViews();
        String wrongRow = save.getString(WRONG_ROW, null);
        action = save.contains(ACTION_PROGRESS)
                ? new SceneAction(beat.action(), save.getInt(ACTION_PROGRESS, 0), save.getInt(ACTION_GRACE, 0),
                        save.getInt(ACTION_STROKES, 0), save.getInt(ACTION_ELAPSED, 0),
                        wrongRow == null ? null : SceneAction.Passenger.valueOf(wrongRow))
                : SceneAction.fromLegacy(beat.action(), save.getInt(ACTION_TIME, 0), save.getInt(ACTION_TAPS, 0));
        actionPanel = new ActionPanel(this, forge, action, dialogue, boldFont, () -> finishAction(beat));
        if (action.kind.isLanding()) {
            action.rememberKey(story.whistleOutcome == WhistleOutcome.MEMORIZED);
            actionPanel.bindLanding(() -> sounds.play(scrape, .45f, .45f, 1, 0, 1f));
        }
        if (action.kind == SceneAction.Kind.MANIFEST) passengerBook.bind(action, actionPanel);
        if (action.kind.isRecall()) actionPanel.bindRecall(recallBoard);
        footer.addView(actionPanel, new LinearLayout.LayoutParams(-1, 0, 1));
        if (resumed) actionPanel.resumeAction();
    }

    private void finishAction(Beat beat) {
        if (story.beat != beat || action == null || action.result() == SceneAction.Result.ACTIVE) return;
        story.finishAction(beat, action.result() == SceneAction.Result.SUCCESS);
        // A burst of taps or an oar stroke must not advance the next story card.
        nextTapAt = SystemClock.elapsedRealtime() + (action.kind.isRepeatedTap() || action.kind.isLever()
                || action.kind == SceneAction.Kind.ROW ? 450 : 200);
        commitBeat();
    }

    private void startCountdown(int duration) {
        if (duration > 0) {
            if (timer == null) {
                timer = new RescueTimer(duration, duration);
            }
            warning = false;
            timeBar.setMax(duration);
            timeBar.setProgressTintList(ColorStateList.valueOf(ACCENT));
            int left = timer.remainingAt(SystemClock.elapsedRealtime());
            displayedSeconds = -1;
            showCountdown(left);
            timeBar.setProgress(left);
            if (resumed) timeBar.postOnAnimation(tick);
        }
    }

    private void selectSecond(SecondMinu expected, int index) {
        if (!resumed || second != expected || !second.choosing() || timer == null) return;
        second.choose(timer.expired(SystemClock.elapsedRealtime()) ? 2 : index);
        commitBeat();
    }

    private void showSecondControls(SecondMinu scene) {
        actions.removeAllViews();
        if (scene.choosing()) {
            addButton(scene.label(0), true, () -> selectSecond(scene, 0));
            addButton(scene.label(1), true, () -> selectSecond(scene, 1));
        } else if (scene.in24()) {
            callView.bind(scene.scene24(), forge, answer -> answerCall(scene, answer));
        } else if (scene.in23()) {
            bindSearch(scene);
        } else if (scene.in22()) {
            Returned game = scene.scene22();
            strokes.bind(game, forge.currentIllustration(), amount -> {
                if (!resumed || timer == null || second != scene || !game.playing()) return;
                if (!timer.expired(SystemClock.elapsedRealtime())) game.rub(amount);
                if (game.trial() == Returned.Trial.SLIP && game.depth() == 100) finishStroke(game);
            });
            if (game.trial() == Returned.Trial.FILE) {
                addButton("줄질 마치기", true, () -> finishStroke(game));
            }
        } else if (scene.in21()) {
            DoNotAnswer game = scene.scene21();
            DoNotAnswer.Task task = game.task();
            if (task != DoNotAnswer.Task.RECALL) {
                inspection.bind(task, task == DoNotAnswer.Task.DOCUMENT ? null : forge.currentIllustration(),
                        answer -> finishInspection(game, task, answer));
            }
            boolean touchExploration = ((android.view.accessibility.AccessibilityManager)
                    getSystemService(ACCESSIBILITY_SERVICE)).isTouchExplorationEnabled();
            if (task == DoNotAnswer.Task.RECALL || (touchExploration && task != DoNotAnswer.Task.DOCUMENT)) {
                String[] answers = switch (task) {
                    case RECALL -> new String[]{"네 개", "여섯 개", "열두 개"};
                    case FLOOR -> new String[]{"문", "바닥", "상자"};
                    default -> new String[]{"왼쪽", "가운데", "오른쪽"};
                };
                LinearLayout row = new LinearLayout(this);
                for (int i = 0; i < answers.length; i++) {
                    int answer = i;
                    addButton(answers[i], true, () -> finishInspection(game, task, answer));
                    View button = actions.getChildAt(0);
                    actions.removeView(button);
                    row.addView(button, new LinearLayout.LayoutParams(0, -2, 1));
                }
                actions.addView(row, new LinearLayout.LayoutParams(-1, -2));
            }
        } else if (scene.comparing()) {
            BorrowedName game = scene.scene20();
            keyBoard.bind(game, tooth -> inspectKey(game, tooth));
            comparisonControls(game);
        } else {
            int elapsed = timer == null ? 0 : PierTrial.LIMIT - timer.remainingAt(SystemClock.elapsedRealtime());
            trial = new PierTrial(scene.route, elapsed, save.getInt(ACTION_PROGRESS, 0),
                    save.getInt(ACTION_GRACE, 0), save.getInt(ACTION_STROKES, -1));
            forge.prepareTrial(trial.peek());
            sounded = displayedTrialSound = -1;
            trialFinger = -1;
            trialResultAt = -1;
            displayedTrialWatching = false;
            forge.requestActionRefresh(true);
            lastFrame = null;
            addButton("", true, () -> {});
            trialButton = (Button) actions.getChildAt(0);
            trialButton.setTag("trial");
            PierTrial current = trial;
            trialButton.setOnClickListener(view -> {
                if (!resumed || trial != current || timer == null || trial.result() != SecondMinu.Result.PENDING) return;
                trialInput(SystemClock.elapsedRealtime(), !trial.peek() || !trial.held());
            });
            trialButton.setOnTouchListener((view, event) -> {
                if (!resumed || trial != current || timer == null || trial.result() != SecondMinu.Result.PENDING) return true;
                int type = event.getActionMasked();
                if (type == MotionEvent.ACTION_DOWN) {
                    trialFinger = event.getPointerId(0);
                    view.setPressed(true);
                    trialInput(InputTiming.elapsed(event.getEventTime()), true);
                } else if (trialFinger >= 0) {
                    int index = event.findPointerIndex(trialFinger);
                    boolean outside = index < 0 || event.getX(index) < 0 || event.getY(index) < 0
                            || event.getX(index) >= view.getWidth() || event.getY(index) >= view.getHeight();
                    if (outside || type == MotionEvent.ACTION_CANCEL || type == MotionEvent.ACTION_UP
                            || type == MotionEvent.ACTION_POINTER_UP && index == event.getActionIndex()) {
                        trialFinger = -1;
                        view.setPressed(false);
                        if (trial == current && timer != null) trialInput(InputTiming.elapsed(event.getEventTime()), false);
                    }
                }
                return true;
            });
            drawTrial();
        }
        startCountdown(scene.duration());
    }

    private void answerCall(SecondMinu scene, int answer) {
        if (!resumed || second != scene || timer == null || !scene.in24() || !scene.playing()) return;
        long now = SystemClock.elapsedRealtime();
        scene.scene24().answer(timer.expired(now) ? -1 : answer);
        nextTapAt = now + 320;
        commitBeat();
    }

    private void bindSearch(SecondMinu scene) {
        int expected = scene.scene23().step();
        search.bind(scene.scene23(), forge.currentIllustration(), pick -> {
            if (scene.scene23().step() == expected) answerSearch(scene, pick);
        });
    }

    private void answerSearch(SecondMinu scene, int pick) {
        if (!resumed || second != scene || timer == null || !scene.playing()) return;
        long now = SystemClock.elapsedRealtime();
        scene.scene23().answer(timer.expired(now) ? -1 : pick);
        if (scene.playing()) {
            // All three lanes share one deadline, even on process recreation.
            save.edit().putString(SECOND, scene.save()).putInt(CHOICE_REMAINING, timer.remainingAt(now)).apply();
            SecondMinu.Card current = scene.card();
            forge.showRiverCut(current.image, current.text);
            choiceMessage.setText(current.text);
            bindSearch(scene);
            return;
        }
        nextTapAt = now + 320;
        commitBeat();
    }

    private void finishStroke(Returned game) {
        if (!resumed || timer == null || second == null || second.scene22() != game || !game.playing()) return;
        game.stop();
        nextTapAt = SystemClock.elapsedRealtime() + 320;
        commitBeat();
    }

    private void finishInspection(DoNotAnswer game, DoNotAnswer.Task task, int answer) {
        if (!resumed || timer == null || second == null || second.scene21() != game
                || task == DoNotAnswer.Task.NONE || game.task() != task) return;
        long now = SystemClock.elapsedRealtime();
        game.answer(timer.expired(now) ? -1 : answer);
        nextTapAt = now + 320;
        commitBeat();
    }

    private void inspectKey(BorrowedName game, int tooth) {
        if (!resumed || second == null || second.scene20() != game || !game.comparing() || timer == null) return;
        long now = SystemClock.elapsedRealtime();
        if (timer.expired(now) || tooth > 0) {
            game.inspect(timer.expired(now) ? 0 : tooth);
            nextTapAt = now + 300;
            commitBeat();
        } else {
            save.edit().putString(SECOND, second.save()).putInt(CHOICE_REMAINING, timer.remainingAt(now)).apply();
            comparisonControls(game);
        }
    }

    private void comparisonControls(BorrowedName game) {
        actions.removeAllViews();
        if (!game.ready()) {
            choiceMessage.setText("위아래 열쇠를 좌우로 밀어 손잡이를 가운데 줄에 맞추세요.");
            addButton("손잡이 맞추기   " + Integer.bitCount(game.aligned()) + " / 2", true, () -> {
                if (resumed && second != null && second.scene20() == game && !game.ready()) keyBoard.performClick();
            });
            actions.getChildAt(0).setTag("compare");
            return;
        }
        choiceMessage.setText("세 열쇠에서 높이가 서로 다른 톱니를 누르세요. 손잡이에서 가까운 순서입니다.");
        LinearLayout row = new LinearLayout(this);
        for (int i = 1; i <= 3; i++) {
            int tooth = i;
            addButton(i + "번", true, () -> inspectKey(game, tooth));
            View button = actions.getChildAt(0);
            actions.removeView(button);
            row.addView(button, new LinearLayout.LayoutParams(0, -2, 1));
        }
        actions.addView(row, new LinearLayout.LayoutParams(-1, -2));
    }

    private void trialInput(long now, boolean down) {
        int prior = trial.progress();
        trial.inputShown(PierTrial.LIMIT - timer.remainingAt(now), down, displayedTrialWatching, displayedTrialSound);
        if (trial.progress() > prior && !trial.peek()) trialButton.performHapticFeedback(android.view.HapticFeedbackConstants.VIRTUAL_KEY);
        if (!finishTrial()) drawTrial();
    }

    private boolean finishTrial() {
        if (trial == null || trial.result() == SecondMinu.Result.PENDING) return false;
        long now = SystemClock.elapsedRealtime();
        if (resumed) {
            if (trialResultAt < 0) {
                trialResultAt = now;
                String frame = trial.image();
                forge.showRiverCut(frame+".webp", trial.hint());
                boolean success = trial.result() == SecondMinu.Result.MEMORIZED || trial.result() == SecondMinu.Result.CROSSED;
                trialButton.setPressed(false);
                trialButton.setEnabled(false);
                trialButton.setText(success ? "성공" : trial.result() == SecondMinu.Result.SPOTTED ? "들켰다!" : "놓쳤다");
                trialButton.setTextColor(success ? 0xff9be8bf : 0xffff9081);
                trialButton.performHapticFeedback(success ? android.view.HapticFeedbackConstants.VIRTUAL_KEY
                        : android.view.HapticFeedbackConstants.CLOCK_TICK);
            }
            if (now - trialResultAt < 480) {
                timeBar.removeCallbacks(tick);
                timeBar.postOnAnimation(tick);
                return true;
            }
        }
        second.finish(trial.result());
        nextTapAt = now + 350;
        commitBeat();
        return true;
    }

    private void drawTrial() {
        displayedTrialWatching = trial.watching();
        displayedTrialSound = trial.sound();
        String frame = trial.image();
        if (!frame.equals(lastFrame)) {
            lastFrame = frame;
            forge.showRiverCut(frame + ".webp", trial.hint());
        }
        if (!trial.peek() && trial.sound() >= 0 && sounded != trial.sound() && resumed) {
            sounded = trial.sound();
            playClink();
        }
        String hint = trial.hint();
        if (!hint.contentEquals(trialButton.getText())) {
            trialButton.setText(hint);
            trialButton.setTextColor(trial.peek() && (trial.warning() || trial.watching()) ? 0xffff8e85
                    : !trial.peek() && trial.sound() >= 0 && trial.lastStep() != trial.sound() ? 0xff9be8bf : ACCENT);
        }
        String status = trial.peek() ? "살펴보기   " + trial.progress() / 30 + "%  ·  돌아보면 손을 떼세요"
                : "이동   " + trial.progress() + " / 3     실수   " + trial.misses() + " / 2";
        if (!status.contentEquals(choiceMessage.getText())) choiceMessage.setText(status);
    }

    private void showChoices(Beat beat) {
        actions.removeAllViews();
        startCountdown(beat.timeLimitMs());
        if (beat == Beat.CHOICE) {
            addButton("닳은 검 손잡이에 가죽끈을 감는다", true, () -> choose(Repair.GRIP));
            addButton("헐거운 칼집 장식을 가죽끈으로 묶는다", true, () -> choose(Repair.SCABBARD));
        } else if (beat == Beat.POST_CHOICE) {
            addButton("약속 장소에 남아 형서를 기다린다.", true, () -> chooseAtPost(false));
            addButton("돌계단이 꺾이는 곳까지 내려가 누가 있는지 확인한다.", true,
                    () -> chooseAtPost(true));
        } else if (beat == Beat.DIKE_CHOICE) {
            addButton("둑길을 따라 다리로 가서 형서에게 검을 건넨다.", true,
                    () -> chooseAtDike(false));
            addButton("재이와 함께 마을로 돌아가 아랫골목 사람들을 깨운다.", true,
                    () -> chooseAtDike(true));
        } else if (beat == Beat.RESCUE_CHOICE) {
            addButton("지금 자리에서 돌턱 위로 밧줄을 던진다.", true,
                    () -> chooseRescue(RescueChoice.THROW));
            addButton("다리 위쪽으로 이동해 밧줄을 물살에 흘려보낸다.", true,
                    () -> chooseRescue(RescueChoice.UPSTREAM));
        } else if (beat == Beat.WIND_CHOICE) {
            addButton("수문을 조금 더 열어 본다.", true, () -> chooseGate(GateChoice.RAISE));
            addButton("지금 열린 상태로 바퀴를 고정한다.", true, () -> chooseGate(GateChoice.LOCK));
        } else if (beat == Beat.BOAT_CHOICE) {
            addButton("뱃사공과 함께 남은 배를 단단히 묶는다.", true, () -> chooseBoat(BoatChoice.SECURE));
            addButton("뱃사공을 안전한 곳으로 데려가고 종을 울린다.", true, () -> chooseBoat(BoatChoice.SIGNAL));
        } else if (beat == Beat.PAPER_CHOICE) {
            addButton("종이를 먼저 낚아챈다.", true, () -> choosePaper(PaperChoice.TAKE));
            addButton("숨어서 주민의 뒤를 밟는다.", true, () -> choosePaper(PaperChoice.FOLLOW));
        } else if (beat.isLandingChoice()) {
            for (LandingChoice choice : LandingChoice.values()) {
                if (choice.prompt == beat && choice.label != null) {
                    addButton(choice.label, true, () -> chooseLanding(beat, choice));
                }
            }
        } else if (beat.isWhistleChoice()) {
            for (WhistleChoice choice : WhistleChoice.values()) {
                if (choice.prompt == beat && choice.label != null) {
                    addButton(choice.labelFor(story), true, () -> chooseWhistle(beat, choice));
                }
            }
        } else if (beat.isBankChoice()) {
            for (BankChoice choice : BankChoice.values()) {
                if (choice.prompt == beat) addButton(choice.label, true, () -> chooseBank(beat, choice));
            }
        } else if (beat == Beat.RIVER_CHOICE) {
            for (RiverChoice choice : RiverChoice.values()) {
                if (choice.label != null) addButton(choice.label, true, () -> chooseRiver(choice));
            }
        } else if (beat == Beat.CELLAR_CHOICE) {
            for (CellarChoice choice : CellarChoice.values()) {
                if (choice.label != null) addButton(choice.label, true, () -> chooseCellar(choice));
            }
        } else if (beat == Beat.EXIT_CHOICE) {
            for (ExitChoice choice : ExitChoice.values()) {
                if (choice.label != null) addButton(choice.label, true, () -> chooseExit(choice));
            }
        } else if (beat == Beat.ROAD_PICK) {
            for (RoadChoice choice : RoadChoice.values()) {
                if (choice.label != null) addButton(choice.label, true, () -> chooseRoad(choice));
            }
        } else if (beat == Beat.HOLD_PICK) {
            for (HoldChoice choice : HoldChoice.values()) {
                if (choice.label != null) addButton(choice.label, true, () -> chooseHold(choice));
            }
        } else if (beat == Beat.CARGO_PICK) {
            for (CargoChoice choice : CargoChoice.values()) {
                if (choice.label != null) addButton(choice.label, true, () -> chooseCargo(choice));
            }
        } else if (beat == Beat.ANVIL_PICK) {
            for (AnvilChoice choice : AnvilChoice.values()) {
                if (choice.label != null) addButton(choice.label, true, () -> chooseAnvil(choice));
            }
        } else if (beat.isGuardRelayChoice()) {
            for (GuardRelayChoice choice : GuardRelayChoice.values()) {
                String label = choice.labelFor(story);
                if (label != null) addButton(label, true, () -> chooseGuardRelay(choice));
            }
        } else if (beat.isGuardScoutChoice()) {
            for (GuardScoutChoice choice : GuardScoutChoice.values()) {
                String label = choice.labelFor(story);
                if (label != null) addButton(label, true, () -> chooseGuardScout(choice));
            }
        } else if (beat.isGuardWatchChoice()) {
            for (GuardWatchChoice choice : GuardWatchChoice.values()) {
                String label = choice.labelFor(story);
                if (label != null) addButton(label, true, () -> chooseGuardWatch(choice));
            }
        } else if (beat.isEntranceChoice()) {
            for (EntranceChoice choice : EntranceChoice.values()) {
                String label = choice.labelFor(story);
                if (label != null) addButton(label, true, () -> chooseEntrance(choice));
            }
        } else if (beat.isFinaleChoice()) {
            for (FinaleChoice choice : FinaleChoice.values()) {
                String label = choice.labelFor(story);
                if (label != null) addButton(label, true, () -> chooseFinale(choice));
            }
        } else if (beat.isDepartChoice()) {
            for (DepartChoice choice : DepartChoice.values()) {
                String label = choice.labelFor(story);
                if (label != null) addButton(label, true, () -> chooseDepart(choice));
            }
        } else if (beat.isTransferChoice()) {
            for (TransferChoice choice : TransferChoice.values()) {
                String label = choice.labelFor(story);
                if (label != null) addButton(label, true, () -> chooseTransfer(choice));
            }
        } else if (beat.isTurnChoice()) {
            for (TurnChoice choice : TurnChoice.values()) {
                String label = choice.labelFor(story);
                if (label != null) addButton(label, true, () -> chooseTurn(choice));
            }
        } else if (beat.isLeadChoice()) {
            for (LeadChoice choice : LeadChoice.values()) {
                String label = choice.labelFor(story);
                if (label != null) addButton(label, true, () -> chooseLead(choice));
            }
        } else if (beat.isCrossChoice()) {
            for (CrossChoice choice : CrossChoice.values()) {
                String label = choice.labelFor(story);
                if (label != null) addButton(label, true, () -> chooseCross(choice));
            }
        } else if (beat.isTrustChoice()) {
            for (TrustChoice choice : TrustChoice.values()) {
                String label = choice.labelFor(story);
                if (label != null) addButton(label, true, () -> chooseTrust(choice));
            }
        } else if (beat.isPassageChoice()) {
            for (PassageChoice choice : PassageChoice.values()) {
                String label = choice.labelFor(story);
                if (label != null) addButton(label, true, () -> choosePassage(choice));
            }
        } else if (beat == Beat.OUTLET_PICK) {
            for (OutletChoice choice : OutletChoice.values()) {
                if (choice.label != null) addButton(choice.labelFor(story), true, () -> chooseOutlet(choice));
            }
        } else if (beat == Beat.HUSH_CHOICE) {
            for (SignalChoice choice : SignalChoice.values()) {
                if (choice.label != null) addButton(choice.label, true, () -> chooseSignal(choice));
            }
        } else if (beat.isEntryChoice()) {
            for (EntryChoice choice : EntryChoice.values()) {
                if (choice.prompt == beat && choice.label != null) {
                    addButton(choice.label, true, () -> chooseEntry(choice));
                }
            }
        } else if (beat.isEmberChoice()) {
            for (EmberChoice choice : EmberChoice.values()) {
                if (choice.prompt == beat && choice.label != null) {
                    addButton(choice.label, true, () -> chooseEmber(choice));
                }
            }
        } else if (beat.isAlleyChoice()) {
            for (AlleyChoice choice : AlleyChoice.values()) {
                if (choice.prompt != beat) continue;
                addButton(choice.label, true, () -> {
                    if (!resumed || story.beat != beat) return;
                    story.chooseAlley(choice);
                    commitBeat();
                });
            }
        } else if (beat == Beat.ESCORT_CHOICE) {
            addButton("형서에게 달려가\n방금 들은 신호를 알린다.", true,
                    () -> chooseEscort(EscortChoice.REPORT));
            addButton("들키지 않도록 거리를 두고\n세 사람의 뒤를 따라간다.", true,
                    () -> chooseEscort(EscortChoice.FOLLOW));
        } else if (beat == Beat.FIRE_CHOICE) {
            addButton("만복 아저씨가 도착했다고 외쳐\n남자를 창문 쪽으로 유인한다.", true,
                    () -> chooseFire(FireChoice.LURE));
            addButton("창고 안의 주민들에게 남자가\n가짜 경비대원이라는 사실을 알린다.", true,
                    () -> chooseFire(FireChoice.EXPOSE));
        } else if (beat == Beat.ALARM_CHOICE) {
            addButton("철용을 따라 나루 창고로 달려간다.", true, () -> chooseAlarm(AlarmChoice.WAREHOUSE));
            addButton("밀짚모자를 쓴 남자를 뒤쫓는다.", true, () -> chooseAlarm(AlarmChoice.PURSUE));
        } else if (beat == Beat.LEDGER_CHOICE) {
            addButton("장부를 펼쳐 둔 채 철용을 맞이한다.", true, () -> chooseLedger(LedgerChoice.SHOW));
            addButton("장부를 숨기고 철용이 찾아온 이유부터 확인한다.", true,
                    () -> chooseLedger(LedgerChoice.HIDE));
        } else if (beat == Beat.JUNCTION_CHOICE) {
            addButton("형서와 함께 초소로 돌아가 침입한 흔적을 찾는다.", true,
                    () -> chooseAtJunction(JunctionChoice.POST));
            addButton("철용과 함께 마을로 가서 주민들을 돕는다.", true,
                    () -> chooseAtJunction(JunctionChoice.VILLAGE));
        } else if (beat == Beat.DUTY_CHOICE) {
            addButton("관리소에 남아 재이와 함께 수문을 연다.", true,
                    () -> chooseDuty(Duty.WHEEL));
            addButton("나루로 내려가 배에 남아 있는 사람을 찾는다.", true,
                    () -> chooseDuty(Duty.LANDING));
        } else if (beat == Beat.OFFICE_CHOICE) {
            addButton("문을 열어 안에 갇힌 사람을 구한다.", true,
                    () -> chooseAtOffice(OfficeChoice.FREE_KEEPER));
            addButton("검은 옷을 입은 사람을 뒤쫓는다.", true,
                    () -> chooseAtOffice(OfficeChoice.CHASE));
        } else if (beat == Beat.STOREHOUSE_CHOICE) {
            addButton("재이를 받쳐 줘 창으로 들여보낸다.", true,
                    () -> chooseAtStorehouse(StorehouseChoice.WINDOW));
            addButton("재이와 함께 창고 문을 밀어 연다.", true,
                    () -> chooseAtStorehouse(StorehouseChoice.DOOR));
        }
    }

    private void chooseAtJunction(JunctionChoice selection) {
        if (story.beat == Beat.JUNCTION_CHOICE) {
            story.chooseAtJunction(selection);
            commitBeat();
        }
    }

    private void chooseDuty(Duty selection) {
        if (story.beat == Beat.DUTY_CHOICE) {
            story.chooseDuty(selection);
            commitBeat();
        }
    }

    private void chooseAtOffice(OfficeChoice selection) {
        if (story.beat == Beat.OFFICE_CHOICE) {
            story.chooseAtOffice(selection);
            commitBeat();
        }
    }

    private void chooseAtStorehouse(StorehouseChoice selection) {
        if (story.beat == Beat.STOREHOUSE_CHOICE) {
            story.chooseAtStorehouse(selection);
            commitBeat();
        }
    }

    private void chooseAtDike(boolean followJaei) {
        if (story.beat == Beat.DIKE_CHOICE) {
            story.chooseAtDike(followJaei);
            commitBeat();
        }
    }

    private void chooseAtPost(boolean descend) {
        if (story.beat == Beat.POST_CHOICE) {
            story.chooseAtPost(descend);
            commitBeat();
        }
    }

    private void addButton(String label, boolean choice, Runnable onClick) {
        Button control = new Button(this);
        control.setAllCaps(false);
        control.setText(label);
        control.setTextSize(choice ? 15 : 14);
        control.setTextColor(TEXT);
        control.setTypeface(boldFont);
        control.setGravity(choice ? Gravity.CENTER : Gravity.END | Gravity.CENTER_VERTICAL);
        control.setMinHeight(dp(48));
        control.setPadding(dp(10), dp(4), dp(10), dp(4));
        control.setBackground(new RippleDrawable(ColorStateList.valueOf(0x38e4ae72),
                panel(choice ? 0xff342632 : BODY), null));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.topMargin = dp(5);
        actions.addView(control, params);
        control.setOnClickListener(view -> onClick.run());
    }

    private TextView text(float size, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setTextSize(size);
        view.setTextColor(color);
        view.setTypeface(bold ? boldFont : regularFont);
        return view;
    }

    private void applyStoryStyle(TextView view, OpeningStory.TextKind kind) {
        switch (kind) {
            case NARRATION -> {
                view.setTypeface(regularFont);
                view.setTextColor(0xffe7dcd1);
            }
            case THOUGHT -> {
                view.setTypeface(thoughtFont);
                view.setTextColor(0xffd3e3fa);
            }
            case DIALOGUE -> {
                view.setTypeface(dialogueFont);
                view.setTextColor(TEXT);
            }
        }
    }

    private TextView dialogueText() {
        TextView view = text(16, TEXT, false);
        view.setIncludeFontPadding(false);
        view.setLineSpacing(dp(2), 1f);
        view.setBreakStrategy(LineBreaker.BREAK_STRATEGY_SIMPLE);
        view.setPadding(0, dp(4), 0, 0);
        return view;
    }

    private GradientDrawable panel(int color) {
        GradientDrawable border = new GradientDrawable();
        border.setColor(color);
        border.setStroke(dp(1), BORDER);
        border.setCornerRadius(dp(6));
        return border;
    }

    private int dp(float value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
