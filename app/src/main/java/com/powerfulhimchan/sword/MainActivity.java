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
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

import static com.powerfulhimchan.sword.OpeningStory.Beat;
import static com.powerfulhimchan.sword.OpeningStory.Repair;

public final class MainActivity extends Activity {
    private static final int BACKGROUND = 0xff100e14;
    private static final int BODY = 0xff1c1922;
    private static final int BORDER = 0xff5e4a43;
    private static final int TEXT = 0xfff6ebdf;
    private static final int ACCENT = 0xffe4ae72;

    private OpeningStory story;
    private SharedPreferences save;
    private ForgeView forge;
    private LinearLayout footer;
    private LinearLayout actions;
    private TextView chapter;
    private PortraitView portrait;
    private TextView speaker;
    private Typeface regularFont;
    private Typeface boldFont;
    private TextView message;
    private SoundPool sounds;
    private int clink;
    private boolean clinkLoaded;

    private String dialogue;
    private final List<Integer> pageStarts = new ArrayList<>();
    private int page;

    @Override
    public void onCreate(Bundle instanceState) {
        super.onCreate(instanceState);
        save = getSharedPreferences("opening_story", MODE_PRIVATE);
        story = new OpeningStory(
                Beat.restore(save.getString("beat", Beat.PROLOGUE_RIVER.name())),
                Repair.valueOf(save.getString("repair", Repair.NONE.name())));

        regularFont = Typeface.createFromAsset(getAssets(), "fonts/noto_sans_kr_regular.ttf");
        boldFont = Typeface.createFromAsset(getAssets(), "fonts/noto_sans_kr_bold.ttf");

        sounds = new SoundPool.Builder()
                .setMaxStreams(1)
                .setAudioAttributes(new AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_GAME)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build())
                .build();
        sounds.setOnLoadCompleteListener((pool, id, status) -> clinkLoaded = status == 0);
        clink = sounds.load(this, R.raw.clink, 1);

        // Only the available screen height and system font scale size the footer.
        // Text, pages and buttons lay out within it without ever remeasuring the artwork.
        LinearLayout root = new LinearLayout(this) {
            @Override
            protected void onMeasure(int widthSpec, int heightSpec) {
                int height = MeasureSpec.getSize(heightSpec) - getPaddingTop() - getPaddingBottom();
                float fontScale = getResources().getConfiguration().fontScale;
                int minimum = dp(218 + 85 * Math.max(0, fontScale - 1));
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
        root.addView(chapter, new LinearLayout.LayoutParams(-1, -2));

        forge = new ForgeView(this);
        root.addView(forge, new LinearLayout.LayoutParams(-1, 0, 1));

        footer = new LinearLayout(this);
        footer.setOrientation(LinearLayout.VERTICAL);
        footer.setPadding(dp(12), dp(8), dp(12), dp(8));
        root.addView(footer, new LinearLayout.LayoutParams(-1, 0));

        LinearLayout card = new LinearLayout(this);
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
        speaker.setSingleLine();
        words.addView(speaker, new LinearLayout.LayoutParams(-1, -2));

        message = text(16, TEXT, false);
        message.setIncludeFontPadding(false);
        message.setLineSpacing(dp(2), 1f);
        message.setBreakStrategy(LineBreaker.BREAK_STRATEGY_SIMPLE);
        message.setPadding(0, dp(4), 0, 0);
        words.addView(message, new LinearLayout.LayoutParams(-1, 0, 1));
        message.addOnLayoutChangeListener((view, left, top, right, bottom,
                                           oldLeft, oldTop, oldRight, oldBottom) -> {
            if (right - left != oldRight - oldLeft || bottom - top != oldBottom - oldTop) {
                paginate(currentPageStart());
            }
        });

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

    private void commitBeat() {
        save.edit().putString("beat", story.beat.name())
                .putString("repair", story.repair.name()).apply();
        showBeat(0);
        if (clinkLoaded && (story.beat == Beat.REQUEST
                || (story.beat == Beat.REPAIRING && story.repair == Repair.GRIP))) {
            sounds.play(clink, 0.48f, 0.48f, 1, 0, 1f);
        }
    }

    private void choose(Repair repair) {
        if (story.beat == Beat.CHOICE) {
            story.choose(repair);
            commitBeat();
        }
    }

    private void advance() {
        if (page + 1 < pageStarts.size()) {
            page++;
            displayPage();
        } else if (story.beat == Beat.LANE) {
            story.restart();
            commitBeat();
        } else {
            story.beat = story.beat.next();
            commitBeat();
        }
    }

    private void showBeat(int pageStart) {
        Beat beat = story.beat;
        int time = beat.isBeforeDawn() ? R.string.time_night : R.string.time_dawn;
        chapter.setText(beat.isPrologue()
                ? getString(R.string.prologue_title)
                : getString(R.string.chapter_opening, getString(time)));
        forge.show(beat, story.repair);
        portrait.show(beat.speaker, beat.expression);
        speaker.setText(beat.speaker.name);
        speaker.setVisibility(beat.speaker == OpeningStory.Speaker.NARRATOR ? View.GONE : View.VISIBLE);
        dialogue = story.dialogue();
        pageStarts.clear();
        pageStarts.add(0);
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
        if (dialogue == null || width <= 0 || height <= 0) {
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

        // Keep both choices at a fixed measured height while paginating their prompt.
        // A single button row is enough for every other cut.
        if (story.beat == Beat.CHOICE) {
            if (actions.getChildCount() != 2) {
                actions.removeAllViews();
                addButton("닳은 검 손잡이에 가죽끈을 감는다", true, () -> choose(Repair.GRIP));
                addButton("헐거운 칼집 장식을 가죽끈으로 묶는다", true,
                        () -> choose(Repair.SCABBARD));
            }
        } else {
            String label = story.beat == Beat.LANE && !more ? "첫 장면 다시 보기" : "계속  ›";
            if (actions.getChildCount() == 1) {
                ((Button) actions.getChildAt(0)).setText(label);
            } else {
                actions.removeAllViews();
                addButton(label, false, this::advance);
            }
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
