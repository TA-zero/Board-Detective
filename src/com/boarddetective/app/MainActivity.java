package com.boarddetective.app;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends Activity {

    private static final String ACTION_USB_PERMISSION = "com.boarddetective.app.USB_PERMISSION";

    private FrameLayout content;
    private LinearLayout tabBar;
    private final TextView[] tabs = new TextView[3];
    private int current = 0;

    private LinearLayout usbList;
    private TextView usbStatus;
    private LinearLayout searchResults;
    private EditText searchInput;
    private String libQuery = "";
    private String libCat = "全部";
    private LinearLayout libList;
    private TextView libCount;
    private TextView libEmpty;

    private boolean receiverOn = false;

    private final BroadcastReceiver usbReceiver = new BroadcastReceiver() {
        public void onReceive(Context c, Intent intent) {
            String a = intent.getAction();
            if (ACTION_USB_PERMISSION.equals(a)
                    || UsbManager.ACTION_USB_DEVICE_ATTACHED.equals(a)
                    || UsbManager.ACTION_USB_DEVICE_DETACHED.equals(a)) {
                if (current == 0) {
                    scanUsb();
                }
            }
        }
    };

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = Ui.col(this);
        root.setBackgroundColor(Ui.BG);
        root.setFitsSystemWindows(true);

        LinearLayout head = Ui.col(this);
        head.setPadding(Ui.dp(this, 20), Ui.dp(this, 20), Ui.dp(this, 20), Ui.dp(this, 12));
        TextView t1 = Ui.text(this, "板子侦探", 25, Ui.TEXT, true);
        head.addView(t1);
        head.addView(Ui.text(this, "插上 USB，或者回答几个问题，认出你的板子", 12.5f, Ui.SUB, false));
        root.addView(head);

        tabBar = Ui.row(this);
        tabBar.setPadding(Ui.dp(this, 14), 0, Ui.dp(this, 14), Ui.dp(this, 8));
        String[] names = {"USB 快扫", "引导识别", "型号图鉴"};
        for (int i = 0; i < 3; i++) {
            final int idx = i;
            TextView tab = Ui.text(this, names[i], 13, Ui.SUB, false);
            tab.setGravity(Gravity.CENTER);
            tab.setPadding(0, Ui.dp(this, 10), 0, Ui.dp(this, 10));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0,
                    ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            lp.leftMargin = Ui.dp(this, 3);
            lp.rightMargin = Ui.dp(this, 3);
            tab.setLayoutParams(lp);
            tab.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    selectTab(idx);
                }
            });
            tabs[i] = tab;
            tabBar.addView(tab);
        }
        root.addView(tabBar);

        content = new FrameLayout(this);
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f);
        content.setLayoutParams(cp);
        root.addView(content);

        setContentView(root);
        selectTab(0);

        if (UsbManager.ACTION_USB_DEVICE_ATTACHED.equals(getIntent().getAction())) {
            selectTab(0);
            content.post(new Runnable() {
                public void run() {
                    scanUsb();
                }
            });
        }
    }

    protected void onResume() {
        super.onResume();
        IntentFilter f = new IntentFilter();
        f.addAction(ACTION_USB_PERMISSION);
        f.addAction(UsbManager.ACTION_USB_DEVICE_ATTACHED);
        f.addAction(UsbManager.ACTION_USB_DEVICE_DETACHED);
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                registerReceiver(usbReceiver, f, 0x00000002); // Context.RECEIVER_EXPORTED (API 33)
            } else {
                registerReceiver(usbReceiver, f);
            }
            receiverOn = true;
        } catch (Exception e) {
            receiverOn = false;
        }
    }

    protected void onPause() {
        super.onPause();
        if (receiverOn) {
            try {
                unregisterReceiver(usbReceiver);
            } catch (Exception ignored) {
            }
            receiverOn = false;
        }
    }

    private void selectTab(int idx) {
        current = idx;
        for (int i = 0; i < 3; i++) {
            boolean on = i == idx;
            tabs[i].setTextColor(on ? Ui.TEXT : Ui.SUB);
            tabs[i].setTypeface(tabs[i].getTypeface(), on ? android.graphics.Typeface.BOLD
                    : android.graphics.Typeface.NORMAL);
            tabs[i].setBackground(on ? Ui.box(Ui.CARD2, 12, this, Ui.LINE) : null);
        }
        content.removeAllViews();
        if (idx == 0) {
            content.addView(buildUsbPage());
        } else if (idx == 1) {
            content.addView(buildGuidePage());
        } else {
            content.addView(buildLibPage());
        }
    }

    // ---------------- USB 快扫 ----------------

    private View buildUsbPage() {
        ScrollView sv = new ScrollView(this);
        sv.setFillViewport(true);
        LinearLayout root = Ui.col(this);
        root.setPadding(0, Ui.dp(this, 2), 0, Ui.dp(this, 24));

        LinearLayout c1 = Ui.card(this);
        c1.addView(Ui.label(this, "第 1 步"));
        c1.addView(Ui.spacer(this, 4));
        c1.addView(Ui.title(this, "把板子插到手机上"));
        c1.addView(Ui.spacer(this, 6));
        c1.addView(Ui.text(this,
                "用 OTG 转接头把开发板接到手机，点下面的按钮扫描。应用只读取 USB 的厂商号和产品号，不写入任何数据。",
                12.5f, Ui.SUB, false));
        c1.addView(Ui.spacer(this, 14));

        TextView btn = Ui.button(this, "扫描 USB 设备", true);
        btn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                scanUsb();
            }
        });
        c1.addView(btn);
        c1.addView(Ui.spacer(this, 10));
        usbStatus = Ui.text(this, "尚未扫描", 11.5f, Ui.SUB, false);
        c1.addView(usbStatus);
        usbList = Ui.col(this);
        usbList.setPadding(0, Ui.dp(this, 4), 0, 0);
        c1.addView(usbList);
        root.addView(c1);

        LinearLayout c2 = Ui.card(this);
        c2.addView(Ui.label(this, "丝印速查"));
        c2.addView(Ui.spacer(this, 4));
        c2.addView(Ui.title(this, "直接搜芯片型号"));
        c2.addView(Ui.spacer(this, 6));
        c2.addView(Ui.text(this,
                "板子上的字还没磨干净时，把芯片或接口旁边的丝印输进来，例如 ATmega328P、CH340、ESP32-WROOM、MFRC522、RP2040。",
                12.5f, Ui.SUB, false));
        c2.addView(Ui.spacer(this, 12));
        searchInput = new EditText(this);
        searchInput.setSingleLine(true);
        searchInput.setTextSize(13);
        searchInput.setTextColor(Ui.TEXT);
        searchInput.setHintTextColor(0xFF6C7885);
        searchInput.setHint("输入丝印或型号…");
        searchInput.setInputType(InputType.TYPE_CLASS_TEXT);
        searchInput.setBackground(Ui.box(Ui.CARD2, 10, this, Ui.LINE));
        searchInput.setPadding(Ui.dp(this, 12), Ui.dp(this, 10), Ui.dp(this, 12), Ui.dp(this, 10));
        searchInput.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {
            }

            public void onTextChanged(CharSequence s, int a, int b, int c) {
            }

            public void afterTextChanged(Editable e) {
                doSilkSearch(e.toString());
            }
        });
        c2.addView(searchInput);
        searchResults = Ui.col(this);
        searchResults.setPadding(0, Ui.dp(this, 8), 0, 0);
        c2.addView(searchResults);
        root.addView(c2);

        LinearLayout c3 = Ui.card(this);
        c3.addView(Ui.label(this, "扫不到怎么办"));
        c3.addView(Ui.spacer(this, 6));
        Ui.bullet(c3, this, "没有 USB 口的板子（Pro Mini、NFC 模块、裸模块）请用「引导识别」。");
        Ui.bullet(c3, this, "手机要支持 OTG。耗电大的板子（带屏、树莓派）请单独供电，只接数据线。");
        Ui.bullet(c3, this, "USB 只能认出转串口芯片，最终型号还是要看板面丝印或外形。");
        c3.addView(Ui.spacer(this, 6));
        c3.addView(Ui.text(this, "提示：插上板子时，如果弹出「用板子侦探打开」，直接点它即可。", 11.5f, Ui.WARN, false));
        root.addView(c3);

        sv.addView(root);
        return sv;
    }

    private void scanUsb() {
        if (usbList == null) {
            return;
        }
        usbList.removeAllViews();
        UsbManager um = (UsbManager) getSystemService(Context.USB_SERVICE);
        if (um == null) {
            if (usbStatus != null) {
                usbStatus.setText("这台手机没有 USB Host 服务，请用「引导识别」。");
            }
            return;
        }
        HashMap<String, UsbDevice> map;
        try {
            map = um.getDeviceList();
        } catch (Exception e) {
            map = new HashMap<String, UsbDevice>();
        }
        if (map.isEmpty()) {
            if (usbStatus != null) {
                usbStatus.setText("没有发现 USB 设备，检查 OTG 线和板子供电。");
            }
            return;
        }
        if (usbStatus != null) {
            usbStatus.setText("发现 " + map.size() + " 个 USB 设备");
        }
        for (UsbDevice d : map.values()) {
            usbList.addView(deviceCard(um, d));
        }
    }

    private View deviceCard(final UsbManager um, final UsbDevice d) {
        LinearLayout card = Ui.col(this);
        card.setBackground(Ui.box(Ui.CARD2, 12, this, Ui.LINE));
        card.setPadding(Ui.dp(this, 13), Ui.dp(this, 12), Ui.dp(this, 13), Ui.dp(this, 12));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = Ui.dp(this, 8);
        card.setLayoutParams(lp);

        UsbIds.Info info = UsbIds.lookup(d.getVendorId(), d.getProductId());
        card.addView(Ui.text(this, info == null ? "未知 USB 设备" : info.title, 14.5f, Ui.TEXT, true));
        card.addView(Ui.text(this, "VID " + UsbIds.hex(d.getVendorId())
                + " · PID " + UsbIds.hex(d.getProductId()), 11.5f, Ui.ACCENT, false));
        if (info != null) {
            card.addView(Ui.spacer(this, 6));
            card.addView(Ui.text(this, info.desc, 11.5f, Ui.SUB, false));
        }

        if (um.hasPermission(d)) {
            String man = null;
            String prod = null;
            String serial = null;
            try {
                man = d.getManufacturerName();
                prod = d.getProductName();
                serial = d.getSerialNumber();
            } catch (Exception ignored) {
            }
            if (man != null && man.length() > 0) {
                card.addView(Ui.spacer(this, 6));
                card.addView(Ui.text(this, "厂商：" + man, 11.5f, Ui.SUB, false));
            }
            if (prod != null && prod.length() > 0) {
                card.addView(Ui.text(this, "产品：" + prod, 11.5f, Ui.SUB, false));
            }
            if (serial != null && serial.length() > 0) {
                card.addView(Ui.text(this, "序列号：" + serial, 11.5f, Ui.SUB, false));
            }
        } else {
            card.addView(Ui.spacer(this, 10));
            TextView perm = Ui.button(this, "授权读取厂商 / 产品名", false);
            perm.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    try {
                        int flags = PendingIntent.FLAG_UPDATE_CURRENT;
                        if (Build.VERSION.SDK_INT >= 23) {
                            flags |= 0x04000000; // PendingIntent.FLAG_IMMUTABLE (API 23)
                        }
                        PendingIntent pi = PendingIntent.getBroadcast(MainActivity.this, 0,
                                new Intent(ACTION_USB_PERMISSION).setPackage(getPackageName()), flags);
                        um.requestPermission(d, pi);
                    } catch (Exception e) {
                        android.widget.Toast.makeText(MainActivity.this, "授权失败：" + e.getMessage(),
                                android.widget.Toast.LENGTH_SHORT).show();
                    }
                }
            });
            card.addView(perm);
        }

        if (info != null && info.boardIds.length > 0) {
            card.addView(Ui.spacer(this, 12));
            card.addView(Ui.text(this, "可能是这些板子：", 11, Ui.SUB, true));
            HorizontalScrollView hsv = new HorizontalScrollView(this);
            hsv.setHorizontalScrollBarEnabled(false);
            LinearLayout row = Ui.row(this);
            row.setPadding(0, Ui.dp(this, 6), 0, 0);
            for (int i = 0; i < info.boardIds.length; i++) {
                final Board b = BoardDb.byId(info.boardIds[i]);
                if (b == null) {
                    continue;
                }
                TextView chip = Ui.chip(this, b.name, false);
                LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                cp.rightMargin = Ui.dp(this, 6);
                chip.setLayoutParams(cp);
                chip.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        openBoard(b.id);
                    }
                });
                row.addView(chip);
            }
            hsv.addView(row);
            card.addView(hsv);
        }
        return card;
    }

    private void doSilkSearch(String q) {
        if (searchResults == null) {
            return;
        }
        searchResults.removeAllViews();
        if (q == null || q.trim().length() == 0) {
            return;
        }
        ArrayList<Board> res = BoardDb.query(q, "全部");
        if (res.isEmpty()) {
            searchResults.addView(Ui.text(this, "没有找到，试试更短的丝印，比如 328、CH34、ESP32、RC522。",
                    11.5f, Ui.SUB, false));
            return;
        }
        int n = Math.min(8, res.size());
        searchResults.addView(Ui.text(this, "命中 " + res.size() + " 款，显示前 " + n + " 款",
                11, Ui.SUB, false));
        for (int i = 0; i < n; i++) {
            final Board b = res.get(i);
            LinearLayout row = Ui.col(this);
            row.setPadding(0, Ui.dp(this, 9), 0, Ui.dp(this, 9));
            row.addView(Ui.text(this, b.name, 13.5f, Ui.TEXT, false));
            row.addView(Ui.text(this, b.family + " · " + b.brief(), 11, Ui.SUB, false));
            row.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    openBoard(b.id);
                }
            });
            searchResults.addView(row);
        }
    }

    private void openBoard(String id) {
        Intent i = new Intent(this, BoardDetailActivity.class);
        i.putExtra("id", id);
        startActivity(i);
    }

    // ---------------- 引导识别入口 ----------------

    private View buildGuidePage() {
        ScrollView sv = new ScrollView(this);
        sv.setFillViewport(true);
        LinearLayout root = Ui.col(this);
        root.setPadding(0, Ui.dp(this, 2), 0, Ui.dp(this, 24));

        LinearLayout c1 = Ui.card(this);
        c1.addView(Ui.label(this, "推荐"));
        c1.addView(Ui.spacer(this, 4));
        c1.addView(Ui.title(this, "8 个问题，锁定型号"));
        c1.addView(Ui.spacer(this, 8));
        c1.addView(Ui.text(this,
                "字磨掉了也没关系。数一数排针、量一下板子大小、看 USB 座旁边那颗小芯片，就能把范围缩到几块板。",
                12.5f, Ui.SUB, false));
        c1.addView(Ui.spacer(this, 14));
        TextView go = Ui.button(this, "开始引导识别", true);
        go.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, WizardActivity.class));
            }
        });
        c1.addView(go);
        c1.addView(Ui.spacer(this, 8));
        c1.addView(Ui.text(this, "图鉴已收录 " + BoardDb.count() + " 款板卡，答得越全越准。",
                11.5f, Ui.SUB, false));
        root.addView(c1);

        LinearLayout c2 = Ui.card(this);
        c2.addView(Ui.label(this, "找线索的方法"));
        c2.addView(Ui.spacer(this, 8));
        Ui.bullet(c2, this, "主控：板上最大的方形或长条芯片，放大看上面的丝印（ATmega328P、ESP32-WROOM-32、RP2040…）。");
        Ui.bullet(c2, this, "USB 座旁边的小芯片：CH340G 是国产兼容板，CP2102 多见于 ESP32，ATmega16U2 是官方 Uno。");
        Ui.bullet(c2, this, "尺寸：Uno 约 69×53mm，Nano 约 45×18mm，Mega 约 102×53mm，树莓派 4B 约 85×56mm。");
        Ui.bullet(c2, this, "特殊元件：铜色线圈＝NFC/RFID，RJ45＝网口，黄色大电容＋继电器＝控制板，屏蔽罩＋小天线＝无线板。");
        root.addView(c2);

        LinearLayout c3 = Ui.card(this);
        c3.addView(Ui.label(this, "改主意了"));
        c3.addView(Ui.spacer(this, 6));
        c3.addView(Ui.text(this, "识别过程中可以随时返回上一题，或直接跳到结果页看当前候选。",
                12.5f, Ui.SUB, false));
        root.addView(c3);

        sv.addView(root);
        return sv;
    }

    // ---------------- 型号图鉴 ----------------

    private View buildLibPage() {
        LinearLayout root = Ui.col(this);

        LinearLayout top = Ui.col(this);
        top.setPadding(Ui.dp(this, 16), 0, Ui.dp(this, 16), Ui.dp(this, 4));
        EditText et = new EditText(this);
        et.setSingleLine(true);
        et.setTextSize(13);
        et.setTextColor(Ui.TEXT);
        et.setHintTextColor(0xFF6C7885);
        et.setHint("搜型号 / 芯片 / 丝印 / 关键词");
        et.setInputType(InputType.TYPE_CLASS_TEXT);
        et.setBackground(Ui.box(Ui.CARD, 10, this, Ui.LINE));
        et.setPadding(Ui.dp(this, 12), Ui.dp(this, 10), Ui.dp(this, 12), Ui.dp(this, 10));
        et.setText(libQuery);
        et.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {
            }

            public void onTextChanged(CharSequence s, int a, int b, int c) {
            }

            public void afterTextChanged(Editable e) {
                libQuery = e.toString();
                refreshLib();
            }
        });
        top.addView(et);
        root.addView(top);

        HorizontalScrollView hsv = new HorizontalScrollView(this);
        hsv.setHorizontalScrollBarEnabled(false);
        hsv.setPadding(Ui.dp(this, 16), Ui.dp(this, 6), Ui.dp(this, 16), Ui.dp(this, 4));
        LinearLayout chips = Ui.row(this);
        for (int i = 0; i < BoardDb.CATS.length; i++) {
            final String cat = BoardDb.CATS[i];
            TextView chip = Ui.chip(this, cat, cat.equals(libCat));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.rightMargin = Ui.dp(this, 6);
            chip.setLayoutParams(lp);
            chip.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    libCat = cat;
                    selectTab(2);
                }
            });
            chips.addView(chip);
        }
        hsv.addView(chips);
        root.addView(hsv);

        libCount = Ui.text(this, "", 11, Ui.SUB, false);
        libCount.setPadding(Ui.dp(this, 18), Ui.dp(this, 6), Ui.dp(this, 18), Ui.dp(this, 4));
        root.addView(libCount);

        libList = Ui.col(this);
        ScrollView sv = new ScrollView(this);
        sv.addView(libList);
        root.addView(sv, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        refreshLib();
        return root;
    }

    private void refreshLib() {
        if (libList == null) {
            return;
        }
        libList.removeAllViews();
        ArrayList<Board> res = BoardDb.query(libQuery, libCat);
        libCount.setText("共 " + res.size() + " 款" + (libQuery.length() > 0 ? "（关键词：" + libQuery + "）" : ""));
        if (res.isEmpty()) {
            libEmpty = Ui.text(this, "没有匹配的板卡，换个关键词试试。", 12.5f, Ui.SUB, false);
            libEmpty.setPadding(Ui.dp(this, 18), Ui.dp(this, 16), Ui.dp(this, 18), Ui.dp(this, 16));
            libList.addView(libEmpty);
            return;
        }
        for (int i = 0; i < res.size(); i++) {
            final Board b = res.get(i);
            LinearLayout row = Ui.col(this);
            row.setPadding(Ui.dp(this, 18), Ui.dp(this, 12), Ui.dp(this, 18), Ui.dp(this, 12));
            LinearLayout line1 = Ui.row(this);
            TextView name = Ui.text(this, b.name, 14.5f, Ui.TEXT, true);
            line1.addView(name, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            line1.addView(Ui.tag(this, b.cat, Ui.SUB));
            row.addView(line1);
            row.addView(Ui.spacer(this, 3));
            row.addView(Ui.text(this, b.brief(), 11.5f, Ui.SUB, false));
            row.setBackground(null);
            row.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    openBoard(b.id);
                }
            });
            libList.addView(row);

            View line = new View(this);
            line.setBackgroundColor(Ui.LINE);
            libList.addView(line, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, 1));
        }
    }
}
