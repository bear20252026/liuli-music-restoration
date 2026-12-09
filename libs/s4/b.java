package s4;

import C3.l;
import C3.w;
import K3.o;
import K3.v;
import d.F;
import f1.AbstractC0703a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import o3.j;
import p3.AbstractC1288B;
import p3.AbstractC1306n;
import r4.B;
import r4.C1392h;
import r4.E;
import r4.y;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f14701a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final int a(char c5) {
        if ('0' <= c5 && c5 < ':') {
            return c5 - '0';
        }
        if ('a' <= c5 && c5 < 'g') {
            return c5 - 'W';
        }
        if ('A' <= c5 && c5 < 'G') {
            return c5 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c5);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Comparator] */
    public static final LinkedHashMap b(ArrayList arrayList) {
        String str = y.f14190o;
        y v4 = F.v("/", false);
        j[] jVarArr = {new j(v4, new f(v4, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1288B.F(1));
        AbstractC1288B.J(linkedHashMap, jVarArr);
        for (f fVar : AbstractC1306n.A0(arrayList, new Object())) {
            if (((f) linkedHashMap.put(fVar.f14714a, fVar)) == null) {
                while (true) {
                    y yVar = fVar.f14714a;
                    y b5 = yVar.b();
                    if (b5 != null) {
                        f fVar2 = (f) linkedHashMap.get(b5);
                        if (fVar2 != null) {
                            fVar2.f14730q.add(yVar);
                            break;
                        }
                        f fVar3 = new f(b5, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532);
                        linkedHashMap.put(b5, fVar3);
                        fVar3.f14730q.add(yVar);
                        fVar = fVar3;
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static final String c(int i5) {
        android.support.v4.media.session.b.h(16);
        String num = Integer.toString(i5, 16);
        l.e(num, "toString(...)");
        return "0x".concat(num);
    }

    /* JADX WARN: Type inference failed for: r13v0, types: [C3.v, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v0, types: [C3.v, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, C3.s] */
    /* JADX WARN: Type inference failed for: r5v0, types: [C3.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [C3.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [C3.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0, types: [C3.v, java.lang.Object] */
    public static final f d(B b5) {
        String str;
        long j5;
        int t4 = b5.t();
        if (t4 != 33639248) {
            throw new IOException("bad zip: expected " + c(33639248) + " but was " + c(t4));
        }
        b5.l(4L);
        short c5 = b5.c();
        int i5 = c5 & 65535;
        if ((c5 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + c(i5));
        }
        int c6 = b5.c() & 65535;
        int c7 = b5.c() & 65535;
        int c8 = b5.c() & 65535;
        long t5 = b5.t() & 4294967295L;
        ?? obj = new Object();
        obj.f1300n = b5.t() & 4294967295L;
        ?? obj2 = new Object();
        obj2.f1300n = b5.t() & 4294967295L;
        int c9 = b5.c() & 65535;
        int c10 = b5.c() & 65535;
        int c11 = b5.c() & 65535;
        b5.l(8L);
        ?? obj3 = new Object();
        obj3.f1300n = b5.t() & 4294967295L;
        String f5 = b5.f(c9);
        if (o.k0(f5, (char) 0)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        if (obj2.f1300n == 4294967295L) {
            j5 = 8;
            str = f5;
        } else {
            str = f5;
            j5 = 0;
        }
        if (obj.f1300n == 4294967295L) {
            j5 += 8;
        }
        if (obj3.f1300n == 4294967295L) {
            j5 += 8;
        }
        long j6 = j5;
        ?? obj4 = new Object();
        ?? obj5 = new Object();
        ?? obj6 = new Object();
        ?? obj7 = new Object();
        String str2 = str;
        e(b5, c10, new i(obj7, j6, obj2, b5, obj, obj3, obj4, obj5, obj6));
        if (j6 > 0 && !obj7.f1297n) {
            throw new IOException("bad zip: zip64 extra required but absent");
        }
        String f6 = b5.f(c11);
        String str3 = y.f14190o;
        return new f(F.v("/", false).d(str2), v.Y(false, str2, "/"), f6, t5, obj.f1300n, obj2.f1300n, c6, obj3.f1300n, c8, c7, (Long) obj4.f1301n, (Long) obj5.f1301n, (Long) obj6.f1301n, 57344);
    }

    public static final void e(B b5, int i5, B3.e eVar) {
        long j5 = i5;
        while (j5 != 0) {
            if (j5 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int c5 = b5.c() & 65535;
            long c6 = b5.c() & 65535;
            long j6 = j5 - 4;
            if (j6 < c6) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            b5.J(c6);
            C1392h c1392h = b5.f14113o;
            long j7 = c1392h.f14154o;
            eVar.invoke(Integer.valueOf(c5), Long.valueOf(c6));
            long j8 = (c1392h.f14154o + c6) - j7;
            if (j8 < 0) {
                throw new IOException(AbstractC0703a.g("unsupported zip: too many bytes processed for ", c5));
            }
            if (j8 > 0) {
                c1392h.l(j8);
            }
            j5 = j6 - c6;
        }
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [C3.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [C3.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [C3.w, java.lang.Object] */
    public static final f f(B b5, f fVar) {
        int t4 = b5.t();
        if (t4 != 67324752) {
            throw new IOException("bad zip: expected " + c(67324752) + " but was " + c(t4));
        }
        b5.l(2L);
        short c5 = b5.c();
        int i5 = c5 & 65535;
        if ((c5 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + c(i5));
        }
        b5.l(18L);
        int c6 = b5.c() & 65535;
        b5.l(b5.c() & 65535);
        if (fVar == null) {
            b5.l(c6);
            return null;
        }
        ?? obj = new Object();
        ?? obj2 = new Object();
        ?? obj3 = new Object();
        e(b5, c6, new h(b5, (w) obj, (w) obj2, (w) obj3));
        return new f(fVar.f14714a, fVar.f14715b, fVar.f14716c, fVar.f14717d, fVar.f14718e, fVar.f14719f, fVar.f14720g, fVar.f14721h, fVar.f14722i, fVar.f14723j, fVar.f14724k, fVar.f14725l, fVar.f14726m, (Integer) obj.f1301n, (Integer) obj2.f1301n, (Integer) obj3.f1301n);
    }

    public static final int g(E e5, int i5) {
        int i6;
        l.f(e5, "<this>");
        int i7 = i5 + 1;
        int length = e5.f14125r.length;
        int[] iArr = e5.f14126s;
        l.f(iArr, "<this>");
        int i8 = length - 1;
        int i9 = 0;
        while (true) {
            if (i9 <= i8) {
                i6 = (i9 + i8) >>> 1;
                int i10 = iArr[i6];
                if (i10 >= i7) {
                    if (i10 <= i7) {
                        break;
                    }
                    i8 = i6 - 1;
                } else {
                    i9 = i6 + 1;
                }
            } else {
                i6 = (-i9) - 1;
                break;
            }
        }
        return i6 >= 0 ? i6 : ~i6;
    }
}
