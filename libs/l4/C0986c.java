package l4;

import java.util.ArrayList;
import java.util.Arrays;
import p3.AbstractC1304l;
import r4.C1392h;
import r4.C1395k;

/* renamed from: l4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0986c {

    /* renamed from: b, reason: collision with root package name */
    public final C1392h f11411b;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11413d;

    /* renamed from: h, reason: collision with root package name */
    public int f11417h;

    /* renamed from: i, reason: collision with root package name */
    public int f11418i;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f11410a = true;

    /* renamed from: c, reason: collision with root package name */
    public int f11412c = Integer.MAX_VALUE;

    /* renamed from: e, reason: collision with root package name */
    public int f11414e = 4096;

    /* renamed from: f, reason: collision with root package name */
    public C0985b[] f11415f = new C0985b[8];

    /* renamed from: g, reason: collision with root package name */
    public int f11416g = 7;

    public C0986c(C1392h c1392h) {
        this.f11411b = c1392h;
    }

    public final void a(int i5) {
        int i6;
        if (i5 > 0) {
            int length = this.f11415f.length - 1;
            int i7 = 0;
            while (true) {
                i6 = this.f11416g;
                if (length < i6 || i5 <= 0) {
                    break;
                }
                C0985b c0985b = this.f11415f[length];
                C3.l.c(c0985b);
                i5 -= c0985b.f11409c;
                int i8 = this.f11418i;
                C0985b c0985b2 = this.f11415f[length];
                C3.l.c(c0985b2);
                this.f11418i = i8 - c0985b2.f11409c;
                this.f11417h--;
                i7++;
                length--;
            }
            C0985b[] c0985bArr = this.f11415f;
            int i9 = i6 + 1;
            System.arraycopy(c0985bArr, i9, c0985bArr, i9 + i7, this.f11417h);
            C0985b[] c0985bArr2 = this.f11415f;
            int i10 = this.f11416g + 1;
            Arrays.fill(c0985bArr2, i10, i10 + i7, (Object) null);
            this.f11416g += i7;
        }
    }

    public final void b(C0985b c0985b) {
        int i5 = this.f11414e;
        int i6 = c0985b.f11409c;
        if (i6 > i5) {
            AbstractC1304l.O(0, r7.length, null, this.f11415f);
            this.f11416g = this.f11415f.length - 1;
            this.f11417h = 0;
            this.f11418i = 0;
            return;
        }
        a((this.f11418i + i6) - i5);
        int i7 = this.f11417h + 1;
        C0985b[] c0985bArr = this.f11415f;
        if (i7 > c0985bArr.length) {
            C0985b[] c0985bArr2 = new C0985b[c0985bArr.length * 2];
            System.arraycopy(c0985bArr, 0, c0985bArr2, c0985bArr.length, c0985bArr.length);
            this.f11416g = this.f11415f.length - 1;
            this.f11415f = c0985bArr2;
        }
        int i8 = this.f11416g;
        this.f11416g = i8 - 1;
        this.f11415f[i8] = c0985b;
        this.f11417h++;
        this.f11418i += i6;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [r4.h, java.lang.Object] */
    public final void c(C1395k c1395k) {
        C3.l.f(c1395k, "data");
        boolean z4 = this.f11410a;
        C1392h c1392h = this.f11411b;
        if (z4) {
            int[] iArr = z.f11529a;
            int d5 = c1395k.d();
            long j5 = 0;
            for (int i5 = 0; i5 < d5; i5++) {
                byte i6 = c1395k.i(i5);
                byte[] bArr = f4.b.f9556a;
                j5 += z.f11530b[i6 & 255];
            }
            if (((int) ((j5 + 7) >> 3)) < c1395k.d()) {
                ?? obj = new Object();
                int[] iArr2 = z.f11529a;
                int d6 = c1395k.d();
                long j6 = 0;
                int i7 = 0;
                for (int i8 = 0; i8 < d6; i8++) {
                    byte i9 = c1395k.i(i8);
                    byte[] bArr2 = f4.b.f9556a;
                    int i10 = i9 & 255;
                    int i11 = z.f11529a[i10];
                    byte b5 = z.f11530b[i10];
                    j6 = (j6 << b5) | i11;
                    i7 += b5;
                    while (i7 >= 8) {
                        i7 -= 8;
                        obj.Q((int) (j6 >> i7));
                    }
                }
                if (i7 > 0) {
                    obj.Q((int) ((255 >>> i7) | (j6 << (8 - i7))));
                }
                C1395k k5 = obj.k(obj.f14154o);
                e(k5.d(), 127, 128);
                c1392h.F(k5);
                return;
            }
        }
        e(c1395k.d(), 127, 0);
        c1392h.F(c1395k);
    }

    public final void d(ArrayList arrayList) {
        int i5;
        int i6;
        if (this.f11413d) {
            int i7 = this.f11412c;
            if (i7 < this.f11414e) {
                e(i7, 31, 32);
            }
            this.f11413d = false;
            this.f11412c = Integer.MAX_VALUE;
            e(this.f11414e, 31, 32);
        }
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            C0985b c0985b = (C0985b) arrayList.get(i8);
            C1395k p4 = c0985b.f11407a.p();
            Integer num = (Integer) d.f11420b.get(p4);
            C1395k c1395k = c0985b.f11408b;
            if (num != null) {
                int intValue = num.intValue();
                i6 = intValue + 1;
                if (2 <= i6 && i6 < 8) {
                    C0985b[] c0985bArr = d.f11419a;
                    if (C3.l.a(c0985bArr[intValue].f11408b, c1395k)) {
                        i5 = i6;
                    } else if (C3.l.a(c0985bArr[i6].f11408b, c1395k)) {
                        i6 = intValue + 2;
                        i5 = i6;
                    }
                }
                i5 = i6;
                i6 = -1;
            } else {
                i5 = -1;
                i6 = -1;
            }
            if (i6 == -1) {
                int i9 = this.f11416g + 1;
                int length = this.f11415f.length;
                while (true) {
                    if (i9 >= length) {
                        break;
                    }
                    C0985b c0985b2 = this.f11415f[i9];
                    C3.l.c(c0985b2);
                    if (C3.l.a(c0985b2.f11407a, p4)) {
                        C0985b c0985b3 = this.f11415f[i9];
                        C3.l.c(c0985b3);
                        if (C3.l.a(c0985b3.f11408b, c1395k)) {
                            i6 = d.f11419a.length + (i9 - this.f11416g);
                            break;
                        } else if (i5 == -1) {
                            i5 = (i9 - this.f11416g) + d.f11419a.length;
                        }
                    }
                    i9++;
                }
            }
            if (i6 != -1) {
                e(i6, 127, 128);
            } else if (i5 == -1) {
                this.f11411b.Q(64);
                c(p4);
                c(c1395k);
                b(c0985b);
            } else {
                C1395k c1395k2 = C0985b.f11401d;
                p4.getClass();
                C3.l.f(c1395k2, "prefix");
                if (!p4.m(0, c1395k2, c1395k2.d()) || C3.l.a(C0985b.f11406i, p4)) {
                    e(i5, 63, 64);
                    c(c1395k);
                    b(c0985b);
                } else {
                    e(i5, 15, 0);
                    c(c1395k);
                }
            }
        }
    }

    public final void e(int i5, int i6, int i7) {
        C1392h c1392h = this.f11411b;
        if (i5 < i6) {
            c1392h.Q(i5 | i7);
            return;
        }
        c1392h.Q(i7 | i6);
        int i8 = i5 - i6;
        while (i8 >= 128) {
            c1392h.Q(128 | (i8 & 127));
            i8 >>>= 7;
        }
        c1392h.Q(i8);
    }
}
