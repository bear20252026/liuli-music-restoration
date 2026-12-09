/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】LRC 解析器（含逐字歌词时间轴）
 * 【原始类名】com.liuli.music.data.LrcParser
 */
package com.liuli.music.data;

import C3.l;
import J3.r;
import K3.m;
import K3.o;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import p3.AbstractC1291E;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import p3.AbstractC1308p;
import p3.C1314v;

/* loaded from: classes.dex */
public final class LrcParser {
    public static final LrcParser INSTANCE = new LrcParser();
    private static final m tag = new m("\\[(\\d{1,3}):(\\d{1,2})(?:[.:](\\d{1,3}))?]");
    public static final int $stable = 8;

    private LrcParser() {
    }

    private final List<o3.j> parseRaw(String str) {
        long j5;
        long parseLong;
        int i5;
        if (str == null || o.u0(str)) {
            return C1314v.f13647n;
        }
        ArrayList arrayList = new ArrayList();
        r y02 = o.y0(str);
        Iterator it = y02.f3420b.iterator();
        while (it.hasNext()) {
            String str2 = (String) y02.f3421c.invoke(it.next());
            List x02 = J3.m.x0(m.c(tag, str2));
            if (!x02.isEmpty()) {
                String substring = str2.substring(((K3.j) ((K3.h) AbstractC1306n.t0(x02))).b().f3025o + 1);
                l.e(substring, "substring(...)");
                String obj = o.N0(substring).toString();
                Iterator it2 = x02.iterator();
                while (it2.hasNext()) {
                    K3.j jVar = (K3.j) ((K3.h) it2.next());
                    long parseLong2 = Long.parseLong((String) ((K3.i) jVar.a()).get(1));
                    long parseLong3 = Long.parseLong((String) ((K3.i) jVar.a()).get(2));
                    String str3 = (String) ((K3.i) jVar.a()).get(3);
                    int length = str3.length();
                    if (length != 0) {
                        if (length == 1) {
                            parseLong = Long.parseLong(str3);
                            i5 = 100;
                        } else if (length != 2) {
                            j5 = Long.parseLong(o.M0(3, str3));
                        } else {
                            parseLong = Long.parseLong(str3);
                            i5 = 10;
                        }
                        j5 = parseLong * i5;
                    } else {
                        j5 = 0;
                    }
                    arrayList.add(new o3.j(Long.valueOf((parseLong3 * 1000) + (parseLong2 * 60000) + j5), obj));
                }
            }
        }
        return AbstractC1306n.A0(arrayList, new Comparator() { // from class: com.liuli.music.data.LrcParser$parseRaw$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t4, T t5) {
                return AbstractC1291E.k((Long) ((o3.j) t4).f13145n, (Long) ((o3.j) t5).f13145n);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v6, types: [p3.v] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Iterable] */
    public final o3.j parse(String str, String str2) {
        String str3;
        ?? r12;
        List<o3.j> parseRaw = parseRaw(str);
        int i5 = 0;
        if (parseRaw.isEmpty()) {
            if (str != null) {
                List x02 = J3.m.x0(o.y0(str));
                ArrayList arrayList = new ArrayList(AbstractC1308p.c0(x02, 10));
                Iterator it = x02.iterator();
                while (it.hasNext()) {
                    arrayList.add(o.N0((String) it.next()).toString());
                }
                r12 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((String) next).length() > 0) {
                        r12.add(next);
                    }
                }
            } else {
                r12 = C1314v.f13647n;
            }
            ArrayList arrayList2 = new ArrayList(AbstractC1308p.c0(r12, 10));
            for (Object obj : r12) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    AbstractC1307o.b0();
                    throw null;
                }
                arrayList2.add(new LyricLine(i5, (String) obj, null, 4, null));
                i5 = i6;
            }
            return new o3.j(arrayList2, Boolean.TRUE);
        }
        List<o3.j> parseRaw2 = parseRaw(str2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : parseRaw2) {
            o3.j jVar = (o3.j) obj2;
            if ((!o.u0((CharSequence) jVar.f13146o)) && !l.a(jVar.f13146o, "//")) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : parseRaw) {
            if (!o.u0((CharSequence) ((o3.j) obj3).f13146o)) {
                arrayList4.add(obj3);
            }
        }
        ArrayList arrayList5 = new ArrayList(AbstractC1308p.c0(arrayList4, 10));
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            o3.j jVar2 = (o3.j) it3.next();
            long longValue = ((Number) jVar2.f13145n).longValue();
            String str4 = (String) jVar2.f13146o;
            while (i5 < arrayList3.size() && ((Number) ((o3.j) arrayList3.get(i5)).f13145n).longValue() < longValue - 300) {
                i5++;
            }
            o3.j jVar3 = (o3.j) AbstractC1306n.o0(i5, arrayList3);
            if (jVar3 != null) {
                if (Math.abs(((Number) jVar3.f13145n).longValue() - longValue) > 300) {
                    jVar3 = null;
                }
                if (jVar3 != null) {
                    str3 = (String) jVar3.f13146o;
                    arrayList5.add(new LyricLine(longValue, str4, str3));
                }
            }
            str3 = null;
            arrayList5.add(new LyricLine(longValue, str4, str3));
        }
        return new o3.j(arrayList5, Boolean.FALSE);
    }
}
