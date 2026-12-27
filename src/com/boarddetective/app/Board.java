package com.boarddetective.app;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 一块板子的资料。数据来自 BoardDb 里的单行文本，字段用 '|' 分隔。
 * 纯 Java，不依赖 Android，方便单独编译做自测。
 */
public final class Board {

    public final String id;
    public final String name;
    public final String cat;
    public final String family;
    public final String mcu;
    public final String arch;
    public final String clock;
    public final String flash;
    public final String ram;
    public final String gpio;
    public final String logic;
    public final String dims;
    public final String usb;
    public final String fqbn;
    public final String prog;
    public final String intro;
    public final String identify;
    public final String variants;

    private final Map<String, String> codes;
    private String haystack;

    private Board(String[] f, Map<String, String> codes) {
        this.id = f[0];
        this.name = f[1];
        this.cat = f[2];
        this.family = f[3];
        this.mcu = f[4];
        this.arch = f[5];
        this.clock = f[6];
        this.flash = f[7];
        this.ram = f[8];
        this.gpio = f[9];
        this.logic = f[10];
        this.dims = f[11];
        this.usb = f[12];
        this.fqbn = f[13];
        this.prog = f[14];
        this.intro = f[15];
        this.identify = f[16];
        this.variants = f[17];
        this.codes = codes;
    }

    public static Board parse(String raw) {
        String[] f = raw.split("\\|", -1);
        if (f.length < 19) {
            throw new IllegalArgumentException("board field count " + f.length + " : " + raw);
        }
        Map<String, String> m = new LinkedHashMap<String, String>();
        String[] parts = f[18].split(";");
        for (int i = 0; i < parts.length; i++) {
            int eq = parts[i].indexOf('=');
            if (eq > 0) {
                m.put(parts[i].substring(0, eq).trim(), parts[i].substring(eq + 1).trim());
            }
        }
        return new Board(f, m);
    }

    /** 该板在某个维度上有哪些取值，例如 "ch340/ftdi" */
    public String code(String dim) {
        String v = codes.get(dim);
        return v == null ? "" : v;
    }

    public boolean has(String dim, String code) {
        String v = codes.get(dim);
        if (v == null || v.length() == 0) {
            return false;
        }
        String[] arr = v.split("/");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(code)) {
                return true;
            }
        }
        return false;
    }

    /** 是否命中用户给出的任一个候选值 */
    public boolean hit(String dim, java.util.ArrayList<String> accepted) {
        if (accepted == null || accepted.isEmpty()) {
            return false;
        }
        for (int i = 0; i < accepted.size(); i++) {
            if (has(dim, accepted.get(i))) {
                return true;
            }
        }
        return false;
    }

    /** 关键词搜索用的扁平文本 */
    public String haystack() {
        if (haystack == null) {
            haystack = (name + " " + cat + " " + family + " " + mcu + " " + arch + " " + clock + " "
                    + flash + " " + ram + " " + logic + " " + dims + " " + usb + " " + fqbn + " " + prog
                    + " " + intro + " " + identify + " " + variants).toLowerCase();
        }
        return haystack;
    }

    public String brief() {
        StringBuilder sb = new StringBuilder();
        sb.append(mcu);
        if (clock.length() > 0) {
            sb.append(" · ").append(clock);
        }
        if (logic.length() > 0) {
            sb.append(" · ").append(logic);
        }
        return sb.toString();
    }
}
