package com.boarddetective.app;

import java.util.ArrayList;

/** 全部板卡数据入口 */
public final class BoardDb {

    public static final String[] CATS = {"全部", "Arduino", "ESP32", "ESP8266", "RP2040", "树莓派", "单板机", "NFC", "其他"};

    private static ArrayList<Board> list;

    private BoardDb() {
    }

    public static synchronized ArrayList<Board> all() {
        if (list == null) {
            ArrayList<Board> l = new ArrayList<Board>();
            BoardDbAvr.add(l);
            BoardDbEsp.add(l);
            BoardDbPi.add(l);
            BoardDbMisc.add(l);
            list = l;
        }
        return list;
    }

    public static int count() {
        return all().size();
    }

    public static Board byId(String id) {
        ArrayList<Board> l = all();
        for (int i = 0; i < l.size(); i++) {
            if (l.get(i).id.equals(id)) {
                return l.get(i);
            }
        }
        return null;
    }

    public static boolean inCat(Board b, String cat) {
        if (cat == null || cat.length() == 0 || cat.equals("全部")) {
            return true;
        }
        return b.cat.startsWith(cat) || b.cat.equals(cat);
    }

    /** 关键词搜索：空格分词，全部命中才返回；空关键词返回该分类全部 */
    public static ArrayList<Board> query(String q, String cat) {
        ArrayList<Board> out = new ArrayList<Board>();
        String[] tokens = q == null ? new String[0] : q.toLowerCase().trim().split("\\s+");
        ArrayList<Board> l = all();
        for (int i = 0; i < l.size(); i++) {
            Board b = l.get(i);
            if (!inCat(b, cat)) {
                continue;
            }
            boolean ok = true;
            for (int t = 0; t < tokens.length; t++) {
                if (tokens[t].length() == 0) {
                    continue;
                }
                if (b.haystack().indexOf(tokens[t]) < 0) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                out.add(b);
            }
        }
        return out;
    }
}
