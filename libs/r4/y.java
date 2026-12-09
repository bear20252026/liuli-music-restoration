package r4;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class y implements Comparable {

    /* renamed from: o, reason: collision with root package name */
    public static final String f14190o;

    /* renamed from: n, reason: collision with root package name */
    public final C1395k f14191n;

    static {
        String str = File.separator;
        C3.l.e(str, "separator");
        f14190o = str;
    }

    public y(C1395k c1395k) {
        C3.l.f(c1395k, "bytes");
        this.f14191n = c1395k;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int a5 = s4.c.a(this);
        C1395k c1395k = this.f14191n;
        if (a5 == -1) {
            a5 = 0;
        } else if (a5 < c1395k.d() && c1395k.i(a5) == 92) {
            a5++;
        }
        int d5 = c1395k.d();
        int i5 = a5;
        while (a5 < d5) {
            if (c1395k.i(a5) == 47 || c1395k.i(a5) == 92) {
                arrayList.add(c1395k.n(i5, a5));
                i5 = a5 + 1;
            }
            a5++;
        }
        if (i5 < c1395k.d()) {
            arrayList.add(c1395k.n(i5, c1395k.d()));
        }
        return arrayList;
    }

    public final y b() {
        C1395k c1395k = s4.c.f14705d;
        C1395k c1395k2 = this.f14191n;
        if (C3.l.a(c1395k2, c1395k)) {
            return null;
        }
        C1395k c1395k3 = s4.c.f14702a;
        if (C3.l.a(c1395k2, c1395k3)) {
            return null;
        }
        C1395k c1395k4 = s4.c.f14703b;
        if (C3.l.a(c1395k2, c1395k4)) {
            return null;
        }
        C1395k c1395k5 = s4.c.f14706e;
        c1395k2.getClass();
        C3.l.f(c1395k5, "suffix");
        int d5 = c1395k2.d();
        byte[] bArr = c1395k5.f14156n;
        if (c1395k2.m(d5 - bArr.length, c1395k5, bArr.length) && (c1395k2.d() == 2 || c1395k2.m(c1395k2.d() - 3, c1395k3, 1) || c1395k2.m(c1395k2.d() - 3, c1395k4, 1))) {
            return null;
        }
        int k5 = C1395k.k(c1395k2, c1395k3);
        if (k5 == -1) {
            k5 = C1395k.k(c1395k2, c1395k4);
        }
        if (k5 == 2 && g() != null) {
            if (c1395k2.d() == 3) {
                return null;
            }
            return new y(C1395k.o(c1395k2, 0, 3, 1));
        }
        if (k5 == 1) {
            C3.l.f(c1395k4, "prefix");
            if (c1395k2.m(0, c1395k4, c1395k4.d())) {
                return null;
            }
        }
        if (k5 != -1 || g() == null) {
            return k5 == -1 ? new y(c1395k) : k5 == 0 ? new y(C1395k.o(c1395k2, 0, 1, 1)) : new y(C1395k.o(c1395k2, 0, k5, 1));
        }
        if (c1395k2.d() == 2) {
            return null;
        }
        return new y(C1395k.o(c1395k2, 0, 2, 1));
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [r4.h, java.lang.Object] */
    public final y c(y yVar) {
        C3.l.f(yVar, "other");
        int a5 = s4.c.a(this);
        C1395k c1395k = this.f14191n;
        y yVar2 = a5 == -1 ? null : new y(c1395k.n(0, a5));
        int a6 = s4.c.a(yVar);
        C1395k c1395k2 = yVar.f14191n;
        if (!C3.l.a(yVar2, a6 != -1 ? new y(c1395k2.n(0, a6)) : null)) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + yVar).toString());
        }
        ArrayList a7 = a();
        ArrayList a8 = yVar.a();
        int min = Math.min(a7.size(), a8.size());
        int i5 = 0;
        while (i5 < min && C3.l.a(a7.get(i5), a8.get(i5))) {
            i5++;
        }
        if (i5 == min && c1395k.d() == c1395k2.d()) {
            return d.F.v(".", false);
        }
        if (a8.subList(i5, a8.size()).indexOf(s4.c.f14706e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + yVar).toString());
        }
        ?? obj = new Object();
        C1395k c5 = s4.c.c(yVar);
        if (c5 == null && (c5 = s4.c.c(this)) == null) {
            c5 = s4.c.f(f14190o);
        }
        int size = a8.size();
        for (int i6 = i5; i6 < size; i6++) {
            obj.F(s4.c.f14706e);
            obj.F(c5);
        }
        int size2 = a7.size();
        while (i5 < size2) {
            obj.F((C1395k) a7.get(i5));
            obj.F(c5);
            i5++;
        }
        return s4.c.d(obj, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        y yVar = (y) obj;
        C3.l.f(yVar, "other");
        return this.f14191n.compareTo(yVar.f14191n);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [r4.h, java.lang.Object] */
    public final y d(String str) {
        C3.l.f(str, "child");
        ?? obj = new Object();
        obj.X(str);
        return s4.c.b(this, s4.c.d(obj, false), false);
    }

    public final File e() {
        return new File(this.f14191n.q());
    }

    public final boolean equals(Object obj) {
        return (obj instanceof y) && C3.l.a(((y) obj).f14191n, this.f14191n);
    }

    public final Path f() {
        Path path = Paths.get(this.f14191n.q(), new String[0]);
        C3.l.e(path, "get(...)");
        return path;
    }

    public final Character g() {
        C1395k c1395k = s4.c.f14702a;
        C1395k c1395k2 = this.f14191n;
        if (C1395k.g(c1395k2, c1395k) != -1 || c1395k2.d() < 2 || c1395k2.i(1) != 58) {
            return null;
        }
        char i5 = (char) c1395k2.i(0);
        if (('a' > i5 || i5 >= '{') && ('A' > i5 || i5 >= '[')) {
            return null;
        }
        return Character.valueOf(i5);
    }

    public final int hashCode() {
        return this.f14191n.hashCode();
    }

    public final String toString() {
        return this.f14191n.q();
    }
}
