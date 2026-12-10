package com.powerfulhimchan.sword;

import android.app.Activity;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Gravity;
import android.view.View;
import android.view.WindowInsets;
import android.widget.LinearLayout;
import android.widget.TextView;

import static com.powerfulhimchan.sword.OpeningStory.Beat;
import static com.powerfulhimchan.sword.OpeningStory.Repair;

public final class MainActivity extends Activity {
    private static final int BACKGROUND = 0xff100e14;
    private static final int BODY = 0xff1c1922;
    private static final int BORDER = 0xff5e4a43;
    private static final int TEXT = 0xfff6ebdf;
    private static final int ACCENT = 0xffe4ae72;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable advanceBeat = this::advance;
    private final Runnable playClink = this::playMetalClink;

    private OpeningStory story;
    private SharedPreferences save;
    private ForgeView forge;
    private LinearLayout bottom;
    private TextView chapter;
    private SoundPool sounds;
    private int clink;
    private boolean running;
    private long startedAt;
    private long elapsedBeforeStart;

    @Override
    public void onCreate(Bundle instanceState) {
        super.onCreate(instanceState);
        save = getSharedPreferences("opening_story", MODE_PRIVATE);
        story = new OpeningStory(
                Beat.valueOf(save.getString("beat", Beat.ARRIVAL.name())),
                Repair.valueOf(save.getString("repair", Repair.NONE.name())));
        if (instanceState != null) {
            elapsedBeforeStart = instanceState.getLong("elapsed");
        }

        sounds = new SoundPool.Builder()
                .setMaxStreams(1)
                .setAudioAttributes(new AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_GAME)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build())
                .build();
        clink = sounds.load(this, R.raw.clink, 1);

        LinearLayout root = new LinearLayout(this);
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

        chapter = text("", 13, ACCENT, true);
        chapter.setPadding(dp(16), dp(8), dp(16), dp(8));
        root.addView(chapter, new LinearLayout.LayoutParams(-1, -2));

        forge = new ForgeView(this);
        root.addView(forge, new LinearLayout.LayoutParams(-1, 0, 1));

        bottom = new LinearLayout(this);
        bottom.setOrientation(LinearLayout.VERTICAL);
        bottom.setPadding(dp(14), dp(8), dp(14), dp(10));
        root.addView(bottom, new LinearLayout.LayoutParams(-1, -2));
        setContentView(root);
        root.requestApplyInsets();
        showBeat();
    }

    @Override
    protected void onStart() {
        super.onStart();
        running = true;
        startClock();
    }

    @Override
    protected void onStop() {
        elapsedBeforeStart = elapsed();
        running = false;
        handler.removeCallbacks(advanceBeat);
        handler.removeCallbacks(playClink);
        forge.pause();
        super.onStop();
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        state.putLong("elapsed", elapsed());
        super.onSaveInstanceState(state);
    }

    @Override
    protected void onDestroy() {
        sounds.release();
        super.onDestroy();
    }

    private long elapsed() {
        return running ? elapsedBeforeStart + SystemClock.uptimeMillis() - startedAt
                : elapsedBeforeStart;
    }

    private void startClock() {
        handler.removeCallbacks(advanceBeat);
        handler.removeCallbacks(playClink);
        startedAt = SystemClock.uptimeMillis();
        forge.show(story.beat, story.repair, elapsedBeforeStart, running);
        if (!running) {
            return;
        }
        if (story.beat.durationMs > 0) {
            handler.postDelayed(advanceBeat, Math.max(0, story.beat.durationMs - elapsedBeforeStart));
        }
        long clinkAt = switch (story.beat) {
            case ARRIVAL -> 1640;
            case TEST_FIT -> 1110;
            case REPAIRING -> story.repair == Repair.GRIP ? 1910 : -1;
            default -> -1;
        };
        if (clinkAt > elapsedBeforeStart) {
            handler.postDelayed(playClink, clinkAt - elapsedBeforeStart);
        }
    }

    private void playMetalClink() {
        sounds.play(clink, 0.48f, 0.48f, 1, 0, 1f);
    }

    private void advance() {
        story.beat = story.beat.next();
        commitBeat();
    }

    private void commitBeat() {
        elapsedBeforeStart = 0;
        save.edit().putString("beat", story.beat.name())
                .putString("repair", story.repair.name()).apply();
        showBeat();
        startClock();
    }

    private void choose(Repair repair) {
        if (story.beat == Beat.CHOICE) {
            story.choose(repair);
            commitBeat();
        }
    }

    private void showBeat() {
        bottom.removeAllViews();
        int time = story.beat.isBeforeDawn() ? R.string.time_night : R.string.time_dawn;
        chapter.setText(getString(R.string.chapter_opening, getString(time)));
        Beat beat = story.beat;
        if (!beat.dialogue.isEmpty()) {
            bottom.addView(dialogue(beat.speaker, beat.dialogue));
        }
        switch (beat) {
            case CHOICE -> {
                bottom.addView(dialogue("민우", "가죽끈 한 줄로 어디를 손볼까?"));
                addButton("닳은 검 손잡이에 가죽끈을 감는다", true, () -> choose(Repair.GRIP));
                addButton("헐거운 칼집 장식을 가죽끈으로 묶는다", true,
                        () -> choose(Repair.SCABBARD));
            }
            case LANE -> addButton("첫 장면 다시 보기", false, () -> {
                story.restart();
                commitBeat();
            });
            default -> {
                if (beat.durationMs == 0) {
                    addButton("계속  ›", false, this::advance);
                } else {
                    // Keep the camera steady while the text or buttons are temporarily hidden.
                    bottom.setMinimumHeight(dp(132));
                }
            }
        }
        if (beat.durationMs == 0) {
            bottom.setMinimumHeight(0);
        }
        forge.setContentDescription(switch (beat) {
            case CHOICE -> "작업대에 놓인 검과 가죽끈";
            case REPAIRING -> story.repair == Repair.GRIP
                    ? "민우가 검 손잡이에 가죽끈을 감는다" : "민우가 칼집 장식을 가죽끈으로 묶는다";
            case LANE -> "비가 그친 골목과 동문 초소의 등불";
            default -> "화로가 켜진 대장간";
        });
    }

    private View dialogue(String speaker, String line) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(13), dp(9), dp(13), dp(10));
        card.setBackground(panel(BODY));
        card.addView(text(speaker, 13, ACCENT, true));
        TextView message = text(line, 16, TEXT, false);
        message.setLineSpacing(dp(2), 1f);
        message.setPadding(0, dp(4), 0, 0);
        card.addView(message);
        return card;
    }

    private void addButton(String label, boolean choice, Runnable onClick) {
        android.widget.Button control = new android.widget.Button(this);
        control.setAllCaps(false);
        control.setText(label);
        control.setTextSize(choice ? 16 : 14);
        control.setTextColor(TEXT);
        control.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
        control.setGravity(choice ? Gravity.CENTER : Gravity.END | Gravity.CENTER_VERTICAL);
        control.setMinHeight(dp(48));
        control.setPadding(dp(12), dp(6), dp(12), dp(6));
        control.setBackground(new RippleDrawable(ColorStateList.valueOf(0x38e4ae72),
                panel(choice ? 0xff342632 : BODY), null));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.topMargin = dp(6);
        bottom.addView(control, params);
        control.setOnClickListener(view -> onClick.run());
    }

    private TextView text(String value, float size, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        view.setTypeface(Typeface.create("sans-serif", bold ? Typeface.BOLD : Typeface.NORMAL));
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
