package com.boarddetective.app;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/** 一套手写的轻量 UI 组件，全部用平台控件，不依赖 AndroidX。 */
public final class Ui {

    public static final int BG = 0xFF0E1116;
    public static final int CARD = 0xFF171C23;
    public static final int CARD2 = 0xFF1F252E;
    public static final int LINE = 0xFF272E38;
    public static final int TEXT = 0xFFE9EEF4;
    public static final int SUB = 0xFF98A4B2;
    public static final int ACCENT = 0xFF3DDC97;
    public static final int ACCENT_DARK = 0xFF16352A;
    public static final int WARN = 0xFFF0B457;

    private Ui() {
    }

    public static int dp(Context c, float v) {
        return (int) (v * c.getResources().getDisplayMetrics().density + 0.5f);
    }

    public static GradientDrawable box(int color, float radiusDp, Context c) {
        return box(color, radiusDp, c, 0);
    }

    public static GradientDrawable box(int color, float radiusDp, Context c, int strokeColor) {
        GradientDrawable d = new GradientDrawable();
        d.setShape(GradientDrawable.RECTANGLE);
        d.setColor(color);
        d.setCornerRadius(dp(c, radiusDp));
        if (strokeColor != 0) {
            d.setStroke(dp(c, 1), strokeColor);
        }
        return d;
    }

    public static LinearLayout col(Context c) {
        LinearLayout l = new LinearLayout(c);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    public static LinearLayout row(Context c) {
        LinearLayout l = new LinearLayout(c);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER_VERTICAL);
        return l;
    }

    public static TextView text(Context c, CharSequence s, float sp, int color, boolean bold) {
        TextView t = new TextView(c);
        t.setText(s);
        t.setTextSize(TypedValue.COMPLEX_UNIT_SP, sp);
        t.setTextColor(color);
        if (bold) {
            t.setTypeface(t.getTypeface(), android.graphics.Typeface.BOLD);
        }
        t.setLineSpacing(dp(c, 3), 1f);
        return t;
    }

    public static TextView title(Context c, String s) {
        TextView t = text(c, s, 19, TEXT, true);
        return t;
    }

    public static TextView label(Context c, String s) {
        TextView t = text(c, s, 11, SUB, true);
        if (android.os.Build.VERSION.SDK_INT >= 21) {
            t.setLetterSpacing(0.08f);
        }
        return t;
    }

    public static TextView chip(Context c, String s, boolean on) {
        TextView t = text(c, s, 12, on ? 0xFF07110D : SUB, on);
        t.setPadding(dp(c, 12), dp(c, 7), dp(c, 12), dp(c, 7));
        t.setBackground(box(on ? ACCENT : CARD2, 20, c, on ? 0 : LINE));
        return t;
    }

    public static TextView button(Context c, String s, boolean primary) {
        TextView t = text(c, s, 14, primary ? 0xFF07110D : TEXT, true);
        t.setGravity(Gravity.CENTER);
        t.setPadding(0, dp(c, 12), 0, dp(c, 12));
        StateListDrawable sd = new StateListDrawable();
        sd.addState(new int[]{android.R.attr.state_pressed},
                box(primary ? 0xFF35C489 : 0xFF2A323D, 12, c));
        sd.addState(new int[]{}, primary ? box(ACCENT, 12, c) : box(CARD2, 12, c, LINE));
        t.setBackground(sd);
        t.setClickable(true);
        return t;
    }

    /** 圆角卡片，左右 16dp 边距，底部 12dp */
    public static LinearLayout card(Context c) {
        LinearLayout l = col(c);
        l.setBackground(box(CARD, 16, c, LINE));
        l.setPadding(dp(c, 16), dp(c, 15), dp(c, 16), dp(c, 15));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        p.leftMargin = dp(c, 16);
        p.rightMargin = dp(c, 16);
        p.bottomMargin = dp(c, 12);
        l.setLayoutParams(p);
        return l;
    }

    public static View spacer(Context c, int h) {
        View v = new View(c);
        v.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(c, h)));
        return v;
    }

    public static View line(Context c) {
        View v = new View(c);
        v.setBackgroundColor(LINE);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(c, 1));
        p.topMargin = dp(c, 10);
        p.bottomMargin = dp(c, 10);
        v.setLayoutParams(p);
        return v;
    }

    public static void marginBottom(View v, Context c, int dp) {
        ViewGroup.LayoutParams p = v.getLayoutParams();
        if (p instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) p).bottomMargin = dp(c, dp);
        }
    }

    /** 参数行：左标签，右值 */
    public static void spec(LinearLayout parent, Context c, String k, String v) {
        if (v == null || v.length() == 0) {
            return;
        }
        LinearLayout r = row(c);
        r.setPadding(0, dp(c, 6), 0, dp(c, 6));
        TextView key = text(c, k, 12, SUB, false);
        key.setSingleLine(false);
        LinearLayout.LayoutParams kp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 0.36f);
        key.setLayoutParams(kp);

        TextView val = text(c, v, 12, TEXT, false);
        LinearLayout.LayoutParams vp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 0.64f);
        val.setLayoutParams(vp);

        r.addView(key);
        r.addView(val);
        parent.addView(r);
    }

    public static void bullet(LinearLayout parent, Context c, String s) {
        LinearLayout r = row(c);
        r.setGravity(Gravity.TOP);
        r.setPadding(0, dp(c, 4), 0, dp(c, 4));
        TextView dot = text(c, "·", 15, ACCENT, true);
        dot.setPadding(0, 0, dp(c, 8), 0);
        r.addView(dot);
        TextView t = text(c, s, 12.5f, SUB, false);
        t.setLineSpacing(dp(c, 4), 1f);
        r.addView(t, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        parent.addView(r);
    }

    public static Drawable accentBox(Context c) {
        return box(ACCENT_DARK, 8, c, 0x333DDC97);
    }

    public static TextView tag(Context c, String s, int color) {
        TextView t = text(c, s, 11, color, true);
        t.setPadding(dp(c, 8), dp(c, 4), dp(c, 8), dp(c, 4));
        GradientDrawable d = box(color == ACCENT ? ACCENT_DARK : CARD2, 6, c, LINE);
        t.setBackground(d);
        return t;
    }

    public static int color(int c) {
        return Color.argb(255, Color.red(c), Color.green(c), Color.blue(c));
    }
}
