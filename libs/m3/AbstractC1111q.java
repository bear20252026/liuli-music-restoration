package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import a.AbstractC0474a;
import f1.AbstractC0703a;
import i3.ServiceLocator;
import java.util.Arrays;
import java.util.List;
import n3.AppTheme;
import n3.C1159d;
import v.AbstractC1564j;
import v.AbstractC1573t;
import v.C1575v;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: m3.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1111q {
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a9, code lost:
    
        if (C3.l.a(r33.N(), java.lang.Integer.valueOf(r4)) == false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(int r32, N.C0372q r33) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.AbstractC1111q.a(int, N.q):void");
    }

    public static final void b(String str, boolean z4, B3.c cVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(150077095);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(str) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.h(z4) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(cVar) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            int i7 = (i6 & 14) | 48;
            int i8 = i6 << 3;
            l3.w0.u(str, null, z4, cVar, c0372q, i7 | (i8 & 896) | (i8 & 7168), 0);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1069c(str, z4, cVar, i5, 1);
        }
    }

    public static final void c(final String str, final List list, final Object obj, final B3.c cVar, final B3.c cVar2, C0372q c0372q, final int i5) {
        int i6;
        c0372q.Z(-320914713);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(str) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(list) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= (i5 & 512) == 0 ? c0372q.g(obj) : c0372q.i(obj) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0372q.i(cVar) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0372q.i(cVar2) ? 16384 : 8192;
        }
        if ((i6 & 9363) == 9362 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            Z.l lVar = Z.l.f7932b;
            float f5 = 6;
            Z.o k5 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.d.d(lVar, 1.0f), 16, f5);
            C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, 0);
            int i7 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, k5);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C0346d.Y(C1756i.f17174e, c0372q, a5);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            K.O1.b(str, androidx.compose.foundation.layout.a.n(lVar, 0.0f, 0.0f, 0.0f, f5, 7), c1159d.f12771d, E3.a.V(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, (i6 & 14) | 3120, 0, 131056);
            e3.g.n(null, 0.0f, 0.0f, V.f.b(429463311, new C1105o(list, cVar, obj, cVar2), c0372q), c0372q, 3072, 7);
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new B3.e() { // from class: m3.a
                @Override // B3.e
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    AbstractC1111q.c(str, list, obj, cVar, cVar2, (C0372q) obj2, C0346d.c0(i5 | 1));
                    return o3.z.f13166a;
                }
            };
        }
    }

    public static final void d(final float f5, final B3.c cVar, C0372q c0372q, int i5) {
        int i6;
        final int i7;
        c0372q.Z(1985385405);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g("毛玻璃强度") ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.d(f5) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.d(0.3f) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0372q.d(1.5f) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0372q.i(cVar) ? 16384 : 8192;
        }
        if ((i6 & 9363) == 9362 && c0372q.D()) {
            c0372q.S();
            i7 = i5;
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            Z.l lVar = Z.l.f7932b;
            Z.o k5 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.d.d(lVar, 1.0f), 16, 4);
            C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, 0);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, k5);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            boolean z4 = c0372q.f5680a instanceof InterfaceC0348e;
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C1755h c1755h = C1756i.f17174e;
            C0346d.Y(c1755h, c0372q, a5);
            C1755h c1755h2 = C1756i.f17173d;
            C0346d.Y(c1755h2, c0372q, n5);
            C1755h c1755h3 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                AbstractC0703a.l(i8, c0372q, i8, c1755h3);
            }
            C1755h c1755h4 = C1756i.f17172c;
            C0346d.Y(c1755h4, c0372q, d5);
            v.Q a6 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q, 48);
            int i9 = c0372q.f5679P;
            InterfaceC0365m0 n6 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q, lVar);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q, a6);
            C0346d.Y(c1755h2, c0372q, n6);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i9))) {
                AbstractC0703a.l(i9, c0372q, i9, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d6);
            K.O1.b("毛玻璃强度", v.S.a(1.0f), c1159d.f12771d, E3.a.V(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, (i6 & 14) | 3072, 0, 131056);
            K.O1.b(String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f5)}, 1)), null, c1159d.f12769b, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3072, 0, 131058);
            c0372q.q(true);
            i7 = i5;
            K.A1.b(m4.d.p(f5, 0.3f, 1.5f), cVar, androidx.compose.foundation.layout.d.d(lVar, 1.0f), false, new H3.a(0.3f, 1.5f), 0, null, l3.w0.y(c0372q), null, c0372q, ((i6 >> 9) & 112) | 384, 360);
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new B3.e() { // from class: m3.d
                @Override // B3.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int c02 = C0346d.c0(i7 | 1);
                    AbstractC1111q.d(f5, cVar, (C0372q) obj, c02);
                    return o3.z.f13166a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0107, code lost:
    
        if (C3.l.a(r39.N(), java.lang.Integer.valueOf(r14)) == false) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(final java.lang.String r33, final int r34, final int r35, final int r36, java.lang.String r37, final B3.c r38, N.C0372q r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.AbstractC1111q.e(java.lang.String, int, int, int, java.lang.String, B3.c, N.q, int, int):void");
    }

    public static final void f(String str, boolean z4, V.a aVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(315140855);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(str) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.h(z4) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(aVar) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            Object[] objArr = new Object[0];
            c0372q.X(-1642562167);
            boolean z5 = (i6 & 112) == 32;
            Object N4 = c0372q.N();
            if (z5 || N4 == C0364m.f5651a) {
                N4 = new C1066b(0, z4);
                c0372q.h0(N4);
            }
            c0372q.q(false);
            e3.d.i(androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f), B.e.b(16), false, null, V.f.b(1679966144, new C1108p((InterfaceC0341a0) AbstractC0474a.E(objArr, null, (B3.a) N4, c0372q, 0, 6), aVar, c1159d, str, 0), c0372q), c0372q, 24582, 12);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1069c(str, z4, aVar, i5, 0);
        }
    }

    public static final void g(B3.c cVar) {
        ServiceLocator.i().update(new N2.b(13, cVar));
    }
}
