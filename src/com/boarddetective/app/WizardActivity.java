package com.boarddetective.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.HashMap;

public class WizardActivity extends Activity {

    private LinearLayout questionBox;
    private TextView progressText;
    private TextView countText;
    private TextView nextBtn;
    private TextView prevBtn;
    private View progressFill;
    private View progressRest;
    private ScrollView scroll;
    private int lastStep = -1;

    private int step = 0;
    private boolean[][] picked;
    private final HashMap<String, ArrayList<String>> answers = new HashMap<String, ArrayList<String>>();

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        picked = new boolean[Wizard.QS.length][];
        for (int i = 0; i < Wizard.QS.length; i++) {
            picked[i] = new boolean[Wizard.QS[i].labels.length];
        }

        LinearLayout root = Ui.col(this);
        root.setBackgroundColor(Ui.BG);
        root.setFitsSystemWindows(true);

        LinearLayout bar = Ui.row(this);
        bar.setPadding(Ui.dp(this, 12), Ui.dp(this, 14), Ui.dp(this, 16), Ui.dp(this, 6));
        TextView back = Ui.text(this, "←", 20, Ui.ACCENT, true);
        back.setPadding(Ui.dp(this, 8), 0, Ui.dp(this, 12), 0);
        back.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                finish();
            }
        });
        bar.addView(back);

        progressText = Ui.text(this, "", 13, Ui.TEXT, true);
        bar.addView(progressText, new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        countText = Ui.text(this, "", 11, Ui.ACCENT, false);
        countText.setGravity(Gravity.RIGHT);
        bar.addView(countText);
        root.addView(bar);

        LinearLayout track = new LinearLayout(this);
        track.setOrientation(LinearLayout.HORIZONTAL);
        track.setBackground(Ui.box(Ui.LINE, 3, this));
        progressFill = new View(this);
        progressFill.setBackground(Ui.box(Ui.ACCENT, 3, this));
        track.addView(progressFill, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f));
        progressRest = new View(this);
        track.addView(progressRest, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 7f));
        LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 4));
        tp.leftMargin = Ui.dp(this, 16);
        tp.rightMargin = Ui.dp(this, 16);
        tp.topMargin = Ui.dp(this, 2);
        root.addView(track, tp);

        scroll = new ScrollView(this);
        ScrollView sv = scroll;
        questionBox = Ui.col(this);
        questionBox.setPadding(Ui.dp(this, 16), Ui.dp(this, 18), Ui.dp(this, 16), Ui.dp(this, 20));
        sv.addView(questionBox);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f);
        root.addView(sv, sp);

        LinearLayout foot = Ui.row(this);
        foot.setPadding(Ui.dp(this, 16), Ui.dp(this, 8), Ui.dp(this, 16), Ui.dp(this, 18));
        prevBtn = Ui.button(this, "上一题", false);
        LinearLayout.LayoutParams lp1 = new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        prevBtn.setLayoutParams(lp1);
        prevBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (step > 0) {
                    step--;
                    render();
                }
            }
        });
        foot.addView(prevBtn);

        nextBtn = Ui.button(this, "下一步", true);
        LinearLayout.LayoutParams lp2 = new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        lp2.leftMargin = Ui.dp(this, 10);
        nextBtn.setLayoutParams(lp2);
        nextBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (step < Wizard.QS.length - 1) {
                    step++;
                    render();
                } else {
                    openResult();
                }
            }
        });
        foot.addView(nextBtn);
        root.addView(foot);

        setContentView(root);
        render();
    }

    private void render() {
        Wizard.Q q = Wizard.QS[step];
        boolean sameStep = lastStep == step;
        final int keepY = sameStep ? scroll.getScrollY() : 0;
        lastStep = step;
        questionBox.removeAllViews();

        questionBox.addView(Ui.label(this, "问题 " + (step + 1) + " / " + Wizard.QS.length));
        questionBox.addView(Ui.spacer(this, 6));
        questionBox.addView(Ui.text(this, q.title, 19, Ui.TEXT, true));
        questionBox.addView(Ui.spacer(this, 6));
        questionBox.addView(Ui.text(this, q.hint, 12, Ui.SUB, false));
        questionBox.addView(Ui.spacer(this, 16));

        for (int i = 0; i < q.labels.length; i++) {
            if (q.codes[i] == null) {
                TextView h = Ui.label(this, q.labels[i]);
                h.setPadding(0, Ui.dp(this, 10), 0, Ui.dp(this, 6));
                questionBox.addView(h);
                continue;
            }
            questionBox.addView(optionView(q, i));
        }

        progressText.setText("第 " + (step + 1) + " / " + Wizard.QS.length + " 步");
        LinearLayout.LayoutParams p = (LinearLayout.LayoutParams) progressFill.getLayoutParams();
        p.weight = step + 1;
        progressFill.setLayoutParams(p);
        LinearLayout.LayoutParams pr = (LinearLayout.LayoutParams) progressRest.getLayoutParams();
        pr.weight = Math.max(0.001f, Wizard.QS.length - step - 1);
        progressRest.setLayoutParams(pr);

        scroll.post(new Runnable() {
            public void run() {
                scroll.scrollTo(0, keepY);
            }
        });

        boolean canPrev = step > 0;
        prevBtn.setTextColor(canPrev ? Ui.TEXT : 0xFF4A5460);
        prevBtn.setAlpha(canPrev ? 1f : 0.6f);
        nextBtn.setText(step == Wizard.QS.length - 1 ? "查看结果" : "下一步");
        updateCount();
    }

    private View optionView(final Wizard.Q q, final int i) {
        final boolean on = picked[step][i];
        LinearLayout row = Ui.row(this);
        row.setBackground(on ? Ui.box(Ui.ACCENT_DARK, 12, this, 0x663DDC97) : Ui.box(Ui.CARD, 12, this, Ui.LINE));
        row.setPadding(Ui.dp(this, 14), Ui.dp(this, 12), Ui.dp(this, 14), Ui.dp(this, 12));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.bottomMargin = Ui.dp(this, 8);
        row.setLayoutParams(lp);

        TextView label = Ui.text(this, q.labels[i], 13, on ? Ui.TEXT : Ui.SUB, on);
        row.addView(label, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        if (on) {
            TextView tick = Ui.text(this, "✓", 15, Ui.ACCENT, true);
            tick.setPadding(Ui.dp(this, 8), 0, 0, 0);
            row.addView(tick);
        }
        row.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (q.multi) {
                    picked[step][i] = !picked[step][i];
                } else {
                    for (int k = 0; k < picked[step].length; k++) {
                        picked[step][k] = false;
                    }
                    picked[step][i] = true;
                }
                rebuildAnswers();
                render();
            }
        });
        return row;
    }

    private void rebuildAnswers() {
        answers.clear();
        for (int i = 0; i < Wizard.QS.length; i++) {
            Wizard.Q q = Wizard.QS[i];
            ArrayList<String> vals = new ArrayList<String>();
            for (int j = 0; j < q.labels.length; j++) {
                if (!picked[i][j] || q.codes[j] == null) {
                    continue;
                }
                String[] cs = q.codes[j];
                for (int k = 0; k < cs.length; k++) {
                    if (!vals.contains(cs[k])) {
                        vals.add(cs[k]);
                    }
                }
            }
            if (!vals.isEmpty()) {
                answers.put(q.key, vals);
            }
        }
    }

    private void updateCount() {
        rebuildAnswers();
        if (answers.isEmpty()) {
            countText.setText("候选 " + BoardDb.count() + " 款");
            return;
        }
        ArrayList<MatchEngine.Hit> hits = MatchEngine.rank(answers);
        int n = 0;
        MatchEngine.Hit best = hits.isEmpty() ? null : hits.get(0);
        for (int i = 0; i < hits.size(); i++) {
            if (hits.get(i).percent >= 45) {
                n++;
            }
        }
        if (best != null) {
            countText.setText("最像 " + shortName(best.board.name) + " " + best.percent + "%");
        } else {
            countText.setText("候选 " + n + " 款");
        }
    }

    private String shortName(String name) {
        int p = name.indexOf('（');
        String s = p > 0 ? name.substring(0, p) : name;
        if (s.length() > 12) {
            s = s.substring(0, 12) + "…";
        }
        return s;
    }

    private void openResult() {
        rebuildAnswers();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < MatchEngine.DIMS.length; i++) {
            String dim = MatchEngine.DIMS[i];
            ArrayList<String> vals = answers.get(dim);
            if (vals == null || vals.isEmpty()) {
                continue;
            }
            if (sb.length() > 0) {
                sb.append(";");
            }
            sb.append(dim).append("=");
            for (int j = 0; j < vals.size(); j++) {
                if (j > 0) {
                    sb.append(",");
                }
                sb.append(vals.get(j));
            }
        }
        Intent i = new Intent(this, ResultActivity.class);
        i.putExtra("ans", sb.toString());
        startActivity(i);
    }
}
