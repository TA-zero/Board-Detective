package com.boarddetective.app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/**
 * 加权匹配：用户每回答一个维度，命中的板子加分，不符合的减分。
 * 置信度同时考虑"答了多少题"，答得越全，最高分越接近 100%。
 */
public final class MatchEngine {

    public static final String[] DIMS = {"f", "p", "c", "u", "o", "r", "s", "v"};
    public static final String[] DIM_NAMES = {"外形", "引脚", "主控", "转串口", "接口", "无线", "元件", "电平"};
    public static final int[] WEIGHTS = {20, 10, 30, 16, 6, 14, 10, 6};

    private static final int TOTAL_WEIGHT = 112;

    public static final class Hit {
        public final Board board;
        public final int percent;
        public final ArrayList<String> matched = new ArrayList<String>();
        public final ArrayList<String> missed = new ArrayList<String>();

        Hit(Board b, int p) {
            this.board = b;
            this.percent = p;
        }
    }

    private MatchEngine() {
    }

    public static int weightOf(int dimIndex) {
        return WEIGHTS[dimIndex];
    }

    public static ArrayList<Hit> rank(HashMap<String, ArrayList<String>> answers) {
        int answered = 0;
        for (int i = 0; i < DIMS.length; i++) {
            ArrayList<String> a = answers.get(DIMS[i]);
            if (a != null && !a.isEmpty()) {
                answered += WEIGHTS[i];
            }
        }
        if (answered == 0) {
            answered = 1;
        }
        double coverage = 0.45 + 0.55 * Math.min(1.0, (double) answered / TOTAL_WEIGHT);

        ArrayList<Hit> out = new ArrayList<Hit>();
        ArrayList<Board> all = BoardDb.all();
        for (int i = 0; i < all.size(); i++) {
            Board b = all.get(i);
            int score = 0;
            ArrayList<String> matched = new ArrayList<String>();
            ArrayList<String> missed = new ArrayList<String>();
            for (int d = 0; d < DIMS.length; d++) {
                ArrayList<String> a = answers.get(DIMS[d]);
                if (a == null || a.isEmpty()) {
                    continue;
                }
                if (b.hit(DIMS[d], a)) {
                    score += WEIGHTS[d];
                    matched.add(DIM_NAMES[d] + "：" + joinLabels(DIMS[d], a));
                } else {
                    score -= (int) Math.round(WEIGHTS[d] * 0.85);
                    missed.add(DIM_NAMES[d]);
                }
            }
            double ratio = (double) score / answered;
            double conf = (ratio + 1.0) / 2.0 * coverage * 100.0;
            int pct = (int) Math.round(conf);
            if (pct < 0) {
                pct = 0;
            }
            if (pct > 100) {
                pct = 100;
            }
            Hit h = new Hit(b, pct);
            h.matched.addAll(matched);
            h.missed.addAll(missed);
            out.add(h);
        }
        Collections.sort(out, new Comparator<Hit>() {
            public int compare(Hit a, Hit b) {
                if (a.percent != b.percent) {
                    return b.percent - a.percent;
                }
                return a.board.name.compareTo(b.board.name);
            }
        });
        return out;
    }

    public static String joinLabels(String dim, ArrayList<String> values) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) {
                sb.append(" / ");
            }
            sb.append(label(dim, values.get(i)));
        }
        return sb.toString();
    }

    private static final String[][] LABELS = {
            {"f", "uno", "Uno 尺寸长条板"},
            {"f", "nano", "窄长条 / Nano 尺寸"},
            {"f", "mega", "超大板 Mega 尺寸"},
            {"f", "small", "名片大小或更小"},
            {"f", "sbc", "单板电脑"},
            {"f", "module", "只是排针模块"},
            {"f", "other", "其他外形"},

            {"p", "few", "20 针以内"},
            {"p", "24", "约 24 针"},
            {"p", "30", "约 30 针"},
            {"p", "40", "约 40 针"},
            {"p", "70", "约 60–70 针"},
            {"p", "86", "80 针以上"},
            {"p", "many", "上百针"}, 

            {"c", "m328", "ATmega328P"},
            {"c", "m2560", "ATmega2560"},
            {"c", "m32u4", "ATmega32U4"},
            {"c", "m4809", "ATmega4809"},
            {"c", "samd21", "SAMD21"},
            {"c", "samd51", "SAMD51 / SAM3X"},
            {"c", "ra4m1", "Renesas RA4M1"},
            {"c", "esp32", "ESP32"},
            {"c", "esp32s2", "ESP32-S2"},
            {"c", "esp32s3", "ESP32-S3"},
            {"c", "esp32c3", "ESP32-C3"},
            {"c", "esp32c6", "ESP32-C6"},
            {"c", "esp8266", "ESP8266"},
            {"c", "rp2040", "RP2040"},
            {"c", "rp2350", "RP2350"},
            {"c", "stm32f103", "STM32F103"},
            {"c", "stm32f4", "STM32F4"},
            {"c", "stm32h7", "STM32H7"},
            {"c", "nrf52840", "nRF52840"},
            {"c", "nrf52833", "nRF52833"},
            {"c", "attiny85", "ATtiny85"},
            {"c", "rt1062", "i.MX RT1062"},
            {"c", "bcm", "博通 BCM 系列"},
            {"c", "soc", "其他 ARM SoC"},
            {"c", "am3358", "TI AM3358"},
            {"c", "other", "其他/未知主控"},

            {"u", "ch340", "CH340 / CH341"},
            {"u", "cp2102", "CP2102 / CP2104"},
            {"u", "ftdi", "FT232 / FTDI"},
            {"u", "u16u2", "ATmega16U2"},
            {"u", "native", "主控原生 USB"},
            {"u", "none", "没有 USB 转串口"},
            {"u", "other", "其他桥接芯片"},

            {"o", "typec", "Type-C"},
            {"o", "micro", "Micro-USB"},
            {"o", "mini", "Mini-USB"},
            {"o", "b", "USB-B 方口"},
            {"o", "none", "没有 USB 口"},
            {"o", "other", "其他接口"},

            {"r", "wifi_bt", "WiFi + 蓝牙"},
            {"r", "wifi", "只有 WiFi"},
            {"r", "bt", "只有蓝牙"},
            {"r", "ipx", "外置天线座"},
            {"r", "none", "没有无线"},
            {"r", "other", "不确定无线"},

            {"s", "nfc", "NFC / RFID 线圈"},
            {"s", "driver", "继电器 / 电机驱动"},
            {"s", "cam", "摄像头 / TF 卡"},
            {"s", "eth", "以太网口"},
            {"s", "display", "屏幕"},
            {"s", "none", "没有特殊元件"},
            {"s", "other", "其他元件"},

            {"v", "5v", "5V 逻辑"},
            {"v", "3v3", "3.3V 逻辑"},
            {"v", "other", "不确定电压"},
    };

    public static String label(String dim, String code) {
        for (int i = 0; i < LABELS.length; i++) {
            if (LABELS[i][0].equals(dim) && LABELS[i][1].equals(code)) {
                return LABELS[i][2];
            }
        }
        return code;
    }
}
