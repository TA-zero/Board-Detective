package com.boarddetective.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.HashMap;

public class ResultActivity extends Activity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        HashMap<String, ArrayList<String>> answers = parse(getIntent().getStringExtra("ans"));
        ArrayList<MatchEngine.Hit> hits = MatchEngine.rank(answers);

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
        bar.addView(Ui.text(this, "识别结果", 16, Ui.TEXT, true), new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        TextView retry = Ui.text(this, "重新答题", 12, Ui.ACCENT, false);
        retry.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                finish();
            }
        });
        bar.addView(retry);
        root.addView(bar);

        ScrollView sv = new ScrollView(this);
        LinearLayout body = Ui.col(this);
        body.setPadding(0, Ui.dp(this, 6), 0, Ui.dp(this, 24));

        if (answers.isEmpty()) {
            LinearLayout c = Ui.card(this);
            c.addView(Ui.title(this, "还没有回答任何问题"));
            c.addView(Ui.spacer(this, 6));
            c.addView(Ui.text(this, "返回上一页，至少回答「外形」或「主控」其中一项，再来看结果。",
                    12.5f, Ui.SUB, false));
            TextView btn = Ui.button(this, "返回继续答题", true);
            btn.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    finish();
                }
            });
            c.addView(Ui.spacer(this, 14));
            c.addView(btn);
            body.addView(c);
        } else {
            MatchEngine.Hit best = hits.get(0);
            LinearLayout c = Ui.card(this);
            c.addView(Ui.label(this, "最可能"));
            c.addView(Ui.spacer(this, 6));
            c.addView(Ui.text(this, best.board.name, 21, Ui.TEXT, true));
            c.addView(Ui.spacer(this, 4));
            c.addView(Ui.text(this, best.board.family + " · " + best.board.brief(), 12, Ui.SUB, false));
            c.addView(Ui.spacer(this, 14));
            c.addView(confidenceRow(best.percent, true));
            c.addView(Ui.spacer(this, 12));
            if (!best.matched.isEmpty()) {
                c.addView(Ui.text(this, "匹配依据", 11, Ui.SUB, true));
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < best.matched.size(); i++) {
                    if (i > 0) {
                        sb.append(" · ");
                    }
                    sb.append(best.matched.get(i));
                }
                c.addView(Ui.spacer(this, 3));
                c.addView(Ui.text(this, sb.toString(), 11.5f, Ui.ACCENT, false));
            }
            c.addView(Ui.spacer(this, 14));
            TextView open = Ui.button(this, "查看完整参数", true);
            open.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    openBoard(best.board.id);
                }
            });
            c.addView(open);
            body.addView(c);

            LinearLayout note = Ui.card(this);
            note.addView(Ui.label(this, "说明"));
            note.addView(Ui.spacer(this, 6));
            note.addView(Ui.text(this,
                    "置信度由「答了几题」和「对上了几项」共同决定：题目答得越全，最高分越接近 100%。外观相似的板子（例如各种 Nano 兼容板）需要再结合丝印确认。",
                    12, Ui.SUB, false));
            body.addView(note);

            body.addView(Ui.label(this, "其他可能的板子"));
            View pad = Ui.spacer(this, 3);
            body.addView(pad);

            int shown = 0;
            for (int i = 1; i < hits.size() && shown < 11; i++) {
                MatchEngine.Hit h = hits.get(i);
                if (h.percent < 30) {
                    break;
                }
                body.addView(hitCard(h));
                shown++;
            }
        }

        sv.addView(body);
        root.addView(sv, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        setContentView(root);
    }

    private View hitCard(final MatchEngine.Hit h) {
        LinearLayout c = Ui.card(this);
        c.addView(Ui.text(this, h.board.name, 15, Ui.TEXT, true));
        c.addView(Ui.spacer(this, 3));
        c.addView(Ui.text(this, h.board.family + " · " + h.board.brief(), 11.5f, Ui.SUB, false));
        c.addView(Ui.spacer(this, 10));
        c.addView(confidenceRow(h.percent, false));
        if (!h.matched.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < h.matched.size(); i++) {
                if (i > 0) {
                    sb.append(" · ");
                }
                sb.append(h.matched.get(i));
            }
            c.addView(Ui.spacer(this, 8));
            c.addView(Ui.text(this, sb.toString(), 11, Ui.ACCENT, false));
        }
        c.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                openBoard(h.board.id);
            }
        });
        return c;
    }

    private View confidenceRow(int percent, boolean big) {
        LinearLayout col = Ui.col(this);
        LinearLayout top = Ui.row(this);
        top.addView(Ui.text(this, "置信度", 11, Ui.SUB, false),
                new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        int color = percent >= 70 ? Ui.ACCENT : (percent >= 45 ? Ui.WARN : Ui.SUB);
        TextView pct = Ui.text(this, percent + "%", big ? 16 : 13, color, true);
        top.addView(pct);
        col.addView(top);

        LinearLayout track = new LinearLayout(this);
        track.setOrientation(LinearLayout.HORIZONTAL);
        track.setBackground(Ui.box(Ui.CARD2, 3, this));
        View fill = new View(this);
        fill.setBackground(Ui.box(color, 3, this));
        int h = Ui.dp(this, big ? 6 : 4);
        LinearLayout.LayoutParams fp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT,
                Math.max(1, percent));
        track.addView(fill, fp);
        track.addView(new View(this), new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.MATCH_PARENT, Math.max(0.01f, 100 - percent)));
        LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, h);
        tp.topMargin = Ui.dp(this, 6);
        col.addView(track, tp);
        return col;
    }

    private void openBoard(String id) {
        Intent i = new Intent(this, BoardDetailActivity.class);
        i.putExtra("id", id);
        startActivity(i);
    }

    private HashMap<String, ArrayList<String>> parse(String s) {
        HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
        if (s == null || s.length() == 0) {
            return map;
        }
        String[] parts = s.split(";");
        for (int i = 0; i < parts.length; i++) {
            int eq = parts[i].indexOf('=');
            if (eq <= 0) {
                continue;
            }
            String key = parts[i].substring(0, eq);
            String[] vals = parts[i].substring(eq + 1).split(",");
            ArrayList<String> list = new ArrayList<String>();
            for (int j = 0; j < vals.length; j++) {
                if (vals[j].length() > 0) {
                    list.add(vals[j]);
                }
            }
            if (!list.isEmpty()) {
                map.put(key, list);
            }
        }
        return map;
    }
}
