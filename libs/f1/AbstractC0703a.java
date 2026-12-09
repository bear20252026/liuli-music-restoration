package f1;

import B2.C;
import N.C0372q;
import e3.d;
import g0.C0743u;
import java.util.HashMap;
import java.util.List;
import y0.C1755h;

/* renamed from: f1.a */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0703a {
    public static int a(float f5, int i5, int i6) {
        return (Float.hashCode(f5) + i5) * i6;
    }

    public static int b(int i5, int i6, long j5) {
        return (Long.hashCode(j5) + i5) * i6;
    }

    public static int c(int i5, int i6, List list) {
        return (list.hashCode() + i5) * i6;
    }

    public static int d(int i5, int i6, boolean z4) {
        return (Boolean.hashCode(z4) + i5) * i6;
    }

    public static String e(int i5, String str) {
        return i5 + str;
    }

    public static String f(long j5, String str) {
        return str + j5;
    }

    public static String g(String str, int i5) {
        return str + i5;
    }

    public static String h(String str, String str2) {
        return str + str2;
    }

    public static String i(StringBuilder sb, float f5, char c5) {
        sb.append(f5);
        sb.append(c5);
        return sb.toString();
    }

    public static StringBuilder j(String str, int i5, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i5);
        sb.append(str2);
        return sb;
    }

    public static void k(int i5, int i6, int i7, int i8, int i9) {
        d.o(i5);
        d.o(i6);
        d.o(i7);
        d.o(i8);
        d.o(i9);
    }

    public static void l(int i5, C0372q c0372q, int i6, C1755h c1755h) {
        c0372q.h0(Integer.valueOf(i5));
        c0372q.c(Integer.valueOf(i6), c1755h);
    }

    public static void m(int i5, HashMap hashMap, String str, int i6, String str2) {
        hashMap.put(str, Integer.valueOf(i5));
        hashMap.put(str2, Integer.valueOf(i6));
    }

    public static void n(long j5, String str, StringBuilder sb) {
        sb.append((Object) C0743u.j(j5));
        sb.append(str);
    }

    public static void o(C c5, long j5) {
        c5.I().m();
        c5.b0(j5);
    }

    public static /* synthetic */ void p(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void q(String str, int i5, String str2) {
        x1.c.x(str2, str + i5);
    }

    public static /* synthetic */ void r(Object obj) {
        throw new ClassCastException();
    }

    public static /* synthetic */ String s(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? i5 != 5 ? "null" : "Idle" : "LookaheadLayingOut" : "LayingOut" : "LookaheadMeasuring" : "Measuring";
    }
}
