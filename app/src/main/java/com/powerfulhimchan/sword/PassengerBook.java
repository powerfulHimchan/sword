package com.powerfulhimchan.sword;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

import static com.powerfulhimchan.sword.SceneAction.Passenger;

/** A legible enlargement of the lit page. Each whole entry is a single touch target. */
final class PassengerBook extends LinearLayout {
    private final LinearLayout[] rows = new LinearLayout[Passenger.values().length];
    private final Typeface body, heading;

    PassengerBook(Context context, Typeface body, Typeface heading) {
        super(context);
        this.body = body;
        this.heading = heading;
        setOrientation(VERTICAL);
        setLayoutDirection(LAYOUT_DIRECTION_LTR);
        setBackgroundColor(0xff39231e);
        setPadding(dp(9), dp(5), dp(9), dp(5));
        TextView title = cell("나루 승선 장부", true);
        title.setTextColor(0xffffda91);
        addView(title, new LayoutParams(-1, 0, .9f));
        LinearLayout header = row("이름", "출발지", "사유", true);
        header.setBackgroundColor(0xffd8b37d);
        addView(header, new LayoutParams(-1, 0, .8f));
        for (Passenger passenger : Passenger.values()) {
            LinearLayout line = row(passenger.name, passenger.origin, passenger.reason, false);
            rows[passenger.ordinal()] = line;
            line.setFocusable(true);
            line.setContentDescription(passenger.name + ", " + passenger.origin + ", " + passenger.reason);
            LayoutParams slot = new LayoutParams(-1, 0, 1f);
            slot.topMargin = dp(1);
            addView(line, slot);
        }
    }

    private TextView cell(String text, boolean bold) {
        TextView cell = new TextView(getContext());
        cell.setText(text);
        cell.setTextColor(0xff372219);
        cell.setGravity(Gravity.CENTER);
        cell.setTypeface(bold ? heading : body);
        cell.setIncludeFontPadding(false);
        return cell;
    }

    private LinearLayout row(String name, String from, String reason, boolean bold) {
        LinearLayout line = new LinearLayout(getContext());
        line.setGravity(Gravity.CENTER_VERTICAL);
        line.addView(cell(name, bold), new LayoutParams(0, -1, .8f));
        line.addView(cell(from, bold), new LayoutParams(0, -1, 1.1f));
        line.addView(cell(reason, bold), new LayoutParams(0, -1, 1.1f));
        return line;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    @Override protected void onMeasure(int widthSpec, int heightSpec) {
        // Keep all five lines visible together, including on short phones.
        float width = MeasureSpec.getSize(widthSpec) - getPaddingLeft() - getPaddingRight();
        float size = Math.min(width / 16f, MeasureSpec.getSize(heightSpec) / 14f);
        size = Math.min(size, TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, 19,
                getResources().getDisplayMetrics()));
        ((TextView) getChildAt(0)).setTextSize(TypedValue.COMPLEX_UNIT_PX, size * 1.08f);
        for (int i = 1; i < getChildCount(); i++) {
            LinearLayout line = (LinearLayout) getChildAt(i);
            for (int col = 0; col < 3; col++) {
                ((TextView) line.getChildAt(col)).setTextSize(TypedValue.COMPLEX_UNIT_PX, size);
            }
        }
        super.onMeasure(widthSpec, heightSpec);
    }

    void bind(SceneAction action, ActionPanel panel) {
        for (Passenger passenger : Passenger.values()) {
            LinearLayout line = rows[passenger.ordinal()];
            line.setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT,
                    new int[]{0xffdbb77e, 0xffffe9bd, 0xfff6deae, 0xffdbb77e}));
            if (action.wrongRow() == passenger) line.setBackgroundColor(0xffe39980);
            line.setOnClickListener(view -> {
                if (action.result() != SceneAction.Result.ACTIVE) return;
                panel.inspectPassenger(passenger);
                if (action.result() == SceneAction.Result.SUCCESS) line.setBackgroundColor(0xffb7d4a8);
                else if (action.wrongRow() == passenger) line.setBackgroundColor(0xffe39980);
            });
        }
    }
}
