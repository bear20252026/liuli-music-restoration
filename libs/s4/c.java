package s4;

import C3.l;
import d.F;
import f1.AbstractC0703a;
import java.util.ArrayList;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import r4.C1392h;
import r4.C1395k;
import r4.y;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final C1395k f14702a;

    /* renamed from: b, reason: collision with root package name */
    public static final C1395k f14703b;

    /* renamed from: c, reason: collision with root package name */
    public static final C1395k f14704c;

    /* renamed from: d, reason: collision with root package name */
    public static final C1395k f14705d;

    /* renamed from: e, reason: collision with root package name */
    public static final C1395k f14706e;

    static {
        C1395k c1395k = C1395k.f14155q;
        f14702a = F.t("/");
        f14703b = F.t("\\");
        f14704c = F.t("/\\");
        f14705d = F.t(".");
        f14706e = F.t("..");
    }

    public static final int a(y yVar) {
        if (yVar.f14191n.d() == 0) {
            return -1;
        }
        C1395k c1395k = yVar.f14191n;
        if (c1395k.i(0) != 47) {
            if (c1395k.i(0) != 92) {
                if (c1395k.d() <= 2 || c1395k.i(1) != 58 || c1395k.i(2) != 92) {
                    return -1;
                }
                char i5 = (char) c1395k.i(0);
                return (('a' > i5 || i5 >= '{') && ('A' > i5 || i5 >= '[')) ? -1 : 3;
            }
            if (c1395k.d() > 2 && c1395k.i(1) == 92) {
                C1395k c1395k2 = f14703b;
                l.f(c1395k2, "other");
                int f5 = c1395k.f(c1395k2.f14156n, 2);
                return f5 == -1 ? c1395k.d() : f5;
            }
        }
        return 1;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [r4.h, java.lang.Object] */
    public static final y b(y yVar, y yVar2, boolean z4) {
        l.f(yVar, "<this>");
        l.f(yVar2, "child");
        if (a(yVar2) != -1 || yVar2.g() != null) {
            return yVar2;
        }
        C1395k c5 = c(yVar);
        if (c5 == null && (c5 = c(yVar2)) == null) {
            c5 = f(y.f14190o);
        }
        ?? obj = new Object();
        obj.F(yVar.f14191n);
        if (obj.f14154o > 0) {
            obj.F(c5);
        }
        obj.F(yVar2.f14191n);
        return d(obj, z4);
    }

    public static final C1395k c(y yVar) {
        C1395k c1395k = yVar.f14191n;
        C1395k c1395k2 = f14702a;
        if (C1395k.g(c1395k, c1395k2) != -1) {
            return c1395k2;
        }
        C1395k c1395k3 = f14703b;
        if (C1395k.g(yVar.f14191n, c1395k3) != -1) {
            return c1395k3;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [r4.h, java.lang.Object] */
    public static final y d(C1392h c1392h, boolean z4) {
        C1395k c1395k;
        C1395k c1395k2;
        char g5;
        C1395k c1395k3;
        C1395k k5;
        ?? obj = new Object();
        C1395k c1395k4 = null;
        int i5 = 0;
        while (true) {
            if (!c1392h.o(f14702a)) {
                c1395k = f14703b;
                if (!c1392h.o(c1395k)) {
                    break;
                }
            }
            byte readByte = c1392h.readByte();
            if (c1395k4 == null) {
                c1395k4 = e(readByte);
            }
            i5++;
        }
        boolean z5 = i5 >= 2 && l.a(c1395k4, c1395k);
        C1395k c1395k5 = f14704c;
        if (z5) {
            l.c(c1395k4);
            obj.F(c1395k4);
            obj.F(c1395k4);
        } else if (i5 > 0) {
            l.c(c1395k4);
            obj.F(c1395k4);
        } else {
            long j5 = c1392h.j(c1395k5);
            if (c1395k4 == null) {
                c1395k4 = j5 == -1 ? f(y.f14190o) : e(c1392h.g(j5));
            }
            if (l.a(c1395k4, c1395k)) {
                c1395k2 = c1395k4;
                if (c1392h.f14154o >= 2 && c1392h.g(1L) == 58 && (('a' <= (g5 = (char) c1392h.g(0L)) && g5 < '{') || ('A' <= g5 && g5 < '['))) {
                    if (j5 == 2) {
                        obj.e(c1392h, 3L);
                    } else {
                        obj.e(c1392h, 2L);
                    }
                }
            } else {
                c1395k2 = c1395k4;
            }
            c1395k4 = c1395k2;
        }
        boolean z6 = obj.f14154o > 0;
        ArrayList arrayList = new ArrayList();
        while (true) {
            boolean v4 = c1392h.v();
            c1395k3 = f14705d;
            if (v4) {
                break;
            }
            long j6 = c1392h.j(c1395k5);
            if (j6 == -1) {
                k5 = c1392h.k(c1392h.f14154o);
            } else {
                k5 = c1392h.k(j6);
                c1392h.readByte();
            }
            C1395k c1395k6 = f14706e;
            if (l.a(k5, c1395k6)) {
                if (!z6 || !arrayList.isEmpty()) {
                    if (!z4 || (!z6 && (arrayList.isEmpty() || l.a(AbstractC1306n.t0(arrayList), c1395k6)))) {
                        arrayList.add(k5);
                    } else if ((!z5 || arrayList.size() != 1) && !arrayList.isEmpty()) {
                        arrayList.remove(AbstractC1307o.V(arrayList));
                    }
                }
            } else if (!l.a(k5, c1395k3) && !l.a(k5, C1395k.f14155q)) {
                arrayList.add(k5);
            }
        }
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (i6 > 0) {
                obj.F(c1395k4);
            }
            obj.F((C1395k) arrayList.get(i6));
        }
        if (obj.f14154o == 0) {
            obj.F(c1395k3);
        }
        return new y(obj.k(obj.f14154o));
    }

    public static final C1395k e(byte b5) {
        if (b5 == 47) {
            return f14702a;
        }
        if (b5 == 92) {
            return f14703b;
        }
        throw new IllegalArgumentException(AbstractC0703a.g("not a directory separator: ", b5));
    }

    public static final C1395k f(String str) {
        if (l.a(str, "/")) {
            return f14702a;
        }
        if (l.a(str, "\\")) {
            return f14703b;
        }
        throw new IllegalArgumentException(AbstractC0703a.h("not a directory separator: ", str));
    }
}
