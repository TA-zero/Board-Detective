package com.boarddetective.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class BoardDetailActivity extends Activity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        String id = getIntent().getStringExtra("id");
        final Board board = BoardDb.byId(id == null ? "" : id);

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
        bar.addView(Ui.text(this, "板卡详情", 16, Ui.TEXT, true));
        root.addView(bar);

        if (board == null) {
            LinearLayout c = Ui.card(this);
            c.addView(Ui.title(this, "没有找到这块板子"));
            root.addView(c);
            setContentView(root);
            return;
        }

        ScrollView sv = new ScrollView(this);
        LinearLayout body = Ui.col(this);
        body.setPadding(0, Ui.dp(this, 6), 0, Ui.dp(this, 28));

        LinearLayout head = Ui.card(this);
        head.addView(Ui.text(this, board.name, 21, Ui.TEXT, true));
        head.addView(Ui.spacer(this, 8));
        LinearLayout tags = Ui.row(this);
        TextView cat = Ui.tag(this, board.cat, Ui.ACCENT);
        tags.addView(cat);
        TextView fam = Ui.tag(this, board.family, Ui.SUB);
        LinearLayout.LayoutParams fp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        fp.leftMargin = Ui.dp(this, 6);
        fam.setLayoutParams(fp);
        tags.addView(fam);
        head.addView(tags);
        head.addView(Ui.spacer(this, 12));
        head.addView(Ui.text(this, board.intro, 13, Ui.SUB, false));
        body.addView(head);

        LinearLayout spec = Ui.card(this);
        spec.addView(Ui.label(this, "硬件参数"));
        spec.addView(Ui.spacer(this, 6));
        Ui.spec(spec, this, "主控", board.mcu);
        Ui.spec(spec, this, "架构", board.arch);
        Ui.spec(spec, this, "主频", board.clock);
        Ui.spec(spec, this, "Flash", board.flash);
        Ui.spec(spec, this, "RAM", board.ram);
        Ui.spec(spec, this, "IO / GPIO", board.gpio);
        Ui.spec(spec, this, "逻辑电平", board.logic);
        Ui.spec(spec, this, "尺寸", board.dims);
        Ui.spec(spec, this, "USB", board.usb);
        Ui.spec(spec, this, "Arduino FQBN", board.fqbn);
        Ui.spec(spec, this, "烧录方式", board.prog);
        body.addView(spec);

        LinearLayout idc = Ui.card(this);
        idc.addView(Ui.label(this, "怎么认出它"));
        idc.addView(Ui.spacer(this, 8));
        idc.addView(Ui.text(this, board.identify, 13, Ui.TEXT, false));
        idc.addView(Ui.spacer(this, 12));
        idc.addView(Ui.label(this, "常见版本 / 克隆差异"));
        idc.addView(Ui.spacer(this, 6));
        idc.addView(Ui.text(this, board.variants, 12.5f, Ui.SUB, false));
        body.addView(idc);

        LinearLayout tip = Ui.card(this);
        tip.addView(Ui.label(this, "下一步"));
        tip.addView(Ui.spacer(this, 8));
        Ui.bullet(tip, this, "装对应的 Arduino 内核 / 开发环境，FQBN 已在上方列出。");
        Ui.bullet(tip, this, "不确定是否就是这块？把丝印输入「USB 快扫」里的丝印速查再核对一遍。");
        Ui.bullet(tip, this, "数据来自公开资料整理，个别克隆板可能有差异。");
        body.addView(tip);

        sv.addView(body);
        root.addView(sv, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        setContentView(root);
    }
}
