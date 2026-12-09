package B1;

import N.C0346d;
import N.C0372q;
import android.os.Bundle;
import m.C1000e;

/* loaded from: classes.dex */
public abstract /* synthetic */ class s {
    public static int a(int i5, int i6, String str) {
        return (str.hashCode() + i5) * i6;
    }

    public static L1.c b(float f5, float f6) {
        L1.c cVar = new L1.c(3);
        cVar.r(f5, f6);
        return cVar;
    }

    public static Object c(int i5, C0372q c0372q, boolean z4) {
        c0372q.q(z4);
        c0372q.X(i5);
        return c0372q.N();
    }

    public static Object d(Bundle bundle, String str, String str2, String str3, String str4) {
        C3.l.f(bundle, str);
        C3.l.f(str2, str3);
        return bundle.get(str4);
    }

    public static String e(int i5, int i6, String str, String str2) {
        return str + i5 + str2 + i6;
    }

    public static String f(long j5, String str, StringBuilder sb) {
        sb.append(j5);
        sb.append(str);
        return sb.toString();
    }

    public static String g(String str, int i5, String str2) {
        return str + i5 + str2;
    }

    public static String h(String str, String str2) {
        return str + str2;
    }

    public static String i(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String j(StringBuilder sb, int i5, char c5) {
        sb.append(i5);
        sb.append(c5);
        return sb.toString();
    }

    public static String k(StringBuilder sb, String str, char c5) {
        sb.append(str);
        sb.append(c5);
        return sb.toString();
    }

    public static String l(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder m(String str, String str2) {
        C3.l.e(str, str2);
        return new StringBuilder();
    }

    public static /* synthetic */ void n(int i5) {
        if (i5 != 0) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        C3.l.i(nullPointerException, C3.l.class.getName());
        throw nullPointerException;
    }

    public static /* synthetic */ void o(int i5, String str) {
        if (i5 == 0) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = C3.l.class.getName();
            int i6 = 0;
            while (!stackTrace[i6].getClassName().equals(name)) {
                i6++;
            }
            while (stackTrace[i6].getClassName().equals(name)) {
                i6++;
            }
            StackTraceElement stackTraceElement = stackTrace[i6];
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str);
            C3.l.i(nullPointerException, C3.l.class.getName());
            throw nullPointerException;
        }
    }

    public static void p(int i5, C1000e c1000e, String str, int i6, String str2) {
        c1000e.put(str, Integer.valueOf(i5));
        c1000e.put(str2, Integer.valueOf(i6));
    }

    public static void q(C0372q c0372q, boolean z4, boolean z5, boolean z6) {
        c0372q.q(z4);
        c0372q.q(z5);
        c0372q.q(z6);
    }

    public static void r(String str, String str2, String str3) {
        x1.c.x(str3, str + str2);
    }

    public static void s(StringBuilder sb, int i5, String str, String str2, String str3) {
        sb.append(i5);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static String t(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static void u(StringBuilder sb, int i5, String str, String str2, String str3) {
        sb.append(i5);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        C0346d.b0(sb.toString());
        throw null;
    }
}
