package K;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import f1.AbstractC0703a;
import v.AbstractC1569o;
import w0.AbstractC1624S;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;
import z0.AbstractC1819g0;

/* loaded from: classes.dex */
public abstract class I0 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f3608a = 4;

    /* renamed from: b, reason: collision with root package name */
    public static final long f3609b;

    static {
        long j5 = M.m.f5203l;
        if (!(!E3.a.Y(j5))) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.".toString());
        }
        f3609b = E3.a.d0(T0.m.c(j5) / 2, 1095216660480L & j5);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(java.lang.String r49, B3.c r50, Z.o r51, boolean r52, boolean r53, H0.J r54, B3.e r55, B3.e r56, B3.e r57, B3.e r58, B3.e r59, B3.e r60, B3.e r61, boolean r62, G.C0188q r63, C.C0079i0 r64, C.C0077h0 r65, boolean r66, int r67, int r68, u.l r69, g0.S r70, K.K1 r71, N.C0372q r72, int r73, int r74, int r75, int r76) {
        /*
            Method dump skipped, instructions count: 855
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K.I0.a(java.lang.String, B3.c, Z.o, boolean, boolean, H0.J, B3.e, B3.e, B3.e, B3.e, B3.e, B3.e, B3.e, boolean, G.q, C.i0, C.h0, boolean, int, int, u.l, g0.S, K.K1, N.q, int, int, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v25 */
    public static final void b(B3.e eVar, V.a aVar, V.a aVar2, V.a aVar3, V.a aVar4, V.a aVar5, V.a aVar6, boolean z4, float f5, B3.c cVar, V.a aVar7, V.a aVar8, v.L l5, C0372q c0372q, int i5, int i6) {
        int i7;
        int i8;
        v.L l6;
        Z.l lVar;
        boolean z5;
        int i9;
        ?? r32;
        float f6;
        InterfaceC0348e interfaceC0348e;
        float f7;
        C1761n c1761n;
        boolean z6;
        Z.l lVar2 = Z.l.f7932b;
        c0372q.Z(1408290209);
        if ((i5 & 6) == 0) {
            i7 = (c0372q.g(lVar2) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= c0372q.i(eVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= c0372q.i(aVar) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= c0372q.i(aVar2) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i7 |= c0372q.i(aVar3) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i7 |= c0372q.i(aVar4) ? 131072 : 65536;
        }
        if ((1572864 & i5) == 0) {
            i7 |= c0372q.i(aVar5) ? 1048576 : 524288;
        }
        if ((12582912 & i5) == 0) {
            i7 |= c0372q.i(aVar6) ? 8388608 : 4194304;
        }
        if ((100663296 & i5) == 0) {
            i7 |= c0372q.h(z4) ? 67108864 : 33554432;
        }
        if ((805306368 & i5) == 0) {
            i7 |= c0372q.d(f5) ? 536870912 : 268435456;
        }
        if ((i6 & 6) == 0) {
            i8 = (c0372q.i(cVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i8 |= c0372q.i(aVar7) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i8 |= c0372q.i(aVar8) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            l6 = l5;
            lVar = lVar2;
            i8 |= c0372q.g(l6) ? 2048 : 1024;
        } else {
            l6 = l5;
            lVar = lVar2;
        }
        if ((i7 & 306783379) == 306783378 && (i8 & 1171) == 1170 && c0372q.D()) {
            c0372q.S();
        } else {
            boolean z7 = ((i8 & 14) == 4) | ((234881024 & i7) == 67108864) | ((1879048192 & i7) == 536870912) | ((i8 & 7168) == 2048);
            Object N4 = c0372q.N();
            if (z7 || N4 == C0364m.f5651a) {
                N4 = new K0(cVar, z4, f5, l6);
                c0372q.h0(N4);
            }
            K0 k02 = (K0) N4;
            T0.k kVar = (T0.k) c0372q.l(AbstractC1819g0.f17541l);
            int i10 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, lVar);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n2 = C1756i.f17171b;
            InterfaceC0348e interfaceC0348e2 = c0372q.f5680a;
            boolean z8 = interfaceC0348e2 instanceof InterfaceC0348e;
            if (!z8) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n2);
            } else {
                c0372q.k0();
            }
            C1755h c1755h = C1756i.f17174e;
            C0346d.Y(c1755h, c0372q, k02);
            C1755h c1755h2 = C1756i.f17173d;
            C0346d.Y(c1755h2, c0372q, n5);
            C1755h c1755h3 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i10))) {
                AbstractC0703a.l(i10, c0372q, i10, c1755h3);
            }
            C1755h c1755h4 = C1756i.f17172c;
            C0346d.Y(c1755h4, c0372q, d5);
            aVar7.invoke(c0372q, Integer.valueOf((i8 >> 3) & 14));
            c0372q.X(250370369);
            Z.g gVar = Z.b.f7912r;
            if (aVar3 != null) {
                Z.o i11 = androidx.compose.ui.layout.a.c(lVar, "Leading").i(L.N.f4762i);
                InterfaceC1616J e5 = AbstractC1569o.e(gVar, false);
                int i12 = c0372q.f5679P;
                i9 = i8;
                InterfaceC0365m0 n6 = c0372q.n();
                Z.o d6 = Z.a.d(c0372q, i11);
                if (!z8) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                z5 = z8;
                if (c0372q.f5678O) {
                    c0372q.m(c1761n2);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(c1755h, c0372q, e5);
                C0346d.Y(c1755h2, c0372q, n6);
                if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i12))) {
                    AbstractC0703a.l(i12, c0372q, i12, c1755h3);
                }
                C0346d.Y(c1755h4, c0372q, d6);
                aVar3.invoke(c0372q, Integer.valueOf((i7 >> 12) & 14));
                c0372q.q(true);
            } else {
                z5 = z8;
                i9 = i8;
            }
            c0372q.q(false);
            c0372q.X(250379492);
            if (aVar4 != null) {
                Z.o i13 = androidx.compose.ui.layout.a.c(lVar, "Trailing").i(L.N.f4762i);
                InterfaceC1616J e6 = AbstractC1569o.e(gVar, false);
                int i14 = c0372q.f5679P;
                InterfaceC0365m0 n7 = c0372q.n();
                Z.o d7 = Z.a.d(c0372q, i13);
                if (!z5) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q.f5678O) {
                    c0372q.m(c1761n2);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(c1755h, c0372q, e6);
                C0346d.Y(c1755h2, c0372q, n7);
                if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i14))) {
                    AbstractC0703a.l(i14, c0372q, i14, c1755h3);
                }
                C0346d.Y(c1755h4, c0372q, d7);
                aVar4.invoke(c0372q, Integer.valueOf((i7 >> 15) & 14));
                c0372q.q(true);
                r32 = 0;
            } else {
                r32 = 0;
            }
            c0372q.q(r32);
            float f8 = androidx.compose.foundation.layout.a.f(l5, kVar);
            float e7 = androidx.compose.foundation.layout.a.e(l5, kVar);
            if (aVar3 != null) {
                f8 = m4.d.k(f8 - L.N.f4756c, (float) r32);
            }
            if (aVar4 != null) {
                e7 = m4.d.k(e7 - L.N.f4756c, (float) r32);
            }
            c0372q.X(250410106);
            Z.g gVar2 = Z.b.f7908n;
            boolean z9 = z5;
            if (aVar5 != null) {
                Z.o n8 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.p(androidx.compose.foundation.layout.d.h(androidx.compose.ui.layout.a.c(lVar, "Prefix"), L.N.f4759f, 0.0f, 2)), f8, 0.0f, L.N.f4758e, 0.0f, 10);
                InterfaceC1616J e8 = AbstractC1569o.e(gVar2, false);
                int i15 = c0372q.f5679P;
                InterfaceC0365m0 n9 = c0372q.n();
                Z.o d8 = Z.a.d(c0372q, n8);
                if (!z9) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                f6 = f8;
                if (c0372q.f5678O) {
                    c0372q.m(c1761n2);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(c1755h, c0372q, e8);
                C0346d.Y(c1755h2, c0372q, n9);
                if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i15))) {
                    AbstractC0703a.l(i15, c0372q, i15, c1755h3);
                }
                C0346d.Y(c1755h4, c0372q, d8);
                aVar5.invoke(c0372q, Integer.valueOf((i7 >> 18) & 14));
                c0372q.q(true);
            } else {
                f6 = f8;
            }
            c0372q.q(false);
            c0372q.X(250422072);
            if (aVar6 != null) {
                interfaceC0348e = interfaceC0348e2;
                Z.o n10 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.p(androidx.compose.foundation.layout.d.h(androidx.compose.ui.layout.a.c(lVar, "Suffix"), L.N.f4759f, 0.0f, 2)), L.N.f4758e, 0.0f, e7, 0.0f, 10);
                InterfaceC1616J e9 = AbstractC1569o.e(gVar2, false);
                int i16 = c0372q.f5679P;
                InterfaceC0365m0 n11 = c0372q.n();
                Z.o d9 = Z.a.d(c0372q, n10);
                if (!z9) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                f7 = e7;
                if (c0372q.f5678O) {
                    c0372q.m(c1761n2);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(c1755h, c0372q, e9);
                C0346d.Y(c1755h2, c0372q, n11);
                if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i16))) {
                    AbstractC0703a.l(i16, c0372q, i16, c1755h3);
                }
                C0346d.Y(c1755h4, c0372q, d9);
                aVar6.invoke(c0372q, Integer.valueOf((i7 >> 21) & 14));
                c0372q.q(true);
            } else {
                interfaceC0348e = interfaceC0348e2;
                f7 = e7;
            }
            c0372q.q(false);
            float f9 = L.N.f4759f;
            Z.o n12 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.p(androidx.compose.foundation.layout.d.h(lVar, f9, 0.0f, 2)), aVar5 == null ? f6 : 0, 0.0f, aVar6 == null ? f7 : 0, 0.0f, 10);
            c0372q.X(250444361);
            if (aVar != null) {
                aVar.c(androidx.compose.ui.layout.a.c(lVar, "Hint").i(n12), c0372q, Integer.valueOf((i7 >> 3) & 112));
            }
            c0372q.q(false);
            Z.o i17 = androidx.compose.ui.layout.a.c(lVar, "TextField").i(n12);
            InterfaceC1616J e10 = AbstractC1569o.e(gVar2, true);
            int i18 = c0372q.f5679P;
            InterfaceC0365m0 n13 = c0372q.n();
            Z.o d10 = Z.a.d(c0372q, i17);
            if (!z9) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n2);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q, e10);
            C0346d.Y(c1755h2, c0372q, n13);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i18))) {
                AbstractC0703a.l(i18, c0372q, i18, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d10);
            eVar.invoke(c0372q, Integer.valueOf((i7 >> 3) & 14));
            c0372q.q(true);
            c0372q.X(250455481);
            if (aVar2 != null) {
                c1761n = c1761n2;
                Z.o c5 = androidx.compose.ui.layout.a.c(androidx.compose.foundation.layout.d.p(androidx.compose.foundation.layout.d.h(lVar, E3.a.Z(f9, L.N.f4760g, f5), 0.0f, 2)), "Label");
                InterfaceC1616J e11 = AbstractC1569o.e(gVar2, false);
                int i19 = c0372q.f5679P;
                InterfaceC0365m0 n14 = c0372q.n();
                Z.o d11 = Z.a.d(c0372q, c5);
                if (!z9) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q.f5678O) {
                    c0372q.m(c1761n);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(c1755h, c0372q, e11);
                C0346d.Y(c1755h2, c0372q, n14);
                if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i19))) {
                    AbstractC0703a.l(i19, c0372q, i19, c1755h3);
                }
                C0346d.Y(c1755h4, c0372q, d11);
                aVar2.invoke(c0372q, Integer.valueOf((i7 >> 9) & 14));
                c0372q.q(true);
            } else {
                c1761n = c1761n2;
            }
            c0372q.q(false);
            c0372q.X(250473414);
            if (aVar8 != null) {
                Z.o p4 = androidx.compose.foundation.layout.d.p(androidx.compose.foundation.layout.d.h(androidx.compose.ui.layout.a.c(lVar, "Supporting"), L.N.f4761h, 0.0f, 2));
                float f10 = L.N.f4755b;
                Z.o i20 = androidx.compose.foundation.layout.a.i(p4, new v.L(f10, L.N.f4757d, f10, 0));
                InterfaceC1616J e12 = AbstractC1569o.e(gVar2, false);
                int i21 = c0372q.f5679P;
                InterfaceC0365m0 n15 = c0372q.n();
                Z.o d12 = Z.a.d(c0372q, i20);
                if (!(interfaceC0348e instanceof InterfaceC0348e)) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q.f5678O) {
                    c0372q.m(c1761n);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(c1755h, c0372q, e12);
                C0346d.Y(c1755h2, c0372q, n15);
                if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i21))) {
                    AbstractC0703a.l(i21, c0372q, i21, c1755h3);
                }
                C0346d.Y(c1755h4, c0372q, d12);
                aVar8.invoke(c0372q, Integer.valueOf((i9 >> 6) & 14));
                z6 = true;
                c0372q.q(true);
            } else {
                z6 = true;
            }
            c0372q.q(false);
            c0372q.q(z6);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new G0(eVar, aVar, aVar2, aVar3, aVar4, aVar5, aVar6, z4, f5, cVar, aVar7, aVar8, l5, i5, i6);
        }
    }

    public static final int c(int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, float f5, long j5, float f6, v.L l5) {
        int[] iArr = {i11, i7, i8, E3.a.a0(f5, i10, 0)};
        for (int i13 = 0; i13 < 4; i13++) {
            i9 = Math.max(i9, iArr[i13]);
        }
        float d5 = l5.d() * f6;
        return Math.max(T0.a.i(j5), Math.max(i5, Math.max(i6, E3.a.g0(E3.a.Z(d5, Math.max(d5, i10 / 2.0f), f5) + i9 + (l5.a() * f6)))) + i12);
    }

    public static final int d(int i5, int i6, int i7, int i8, int i9, int i10, int i11, float f5, long j5, float f6, v.L l5) {
        int i12 = i7 + i8;
        int max = Math.max(i9 + i12, Math.max(i11 + i12, E3.a.a0(f5, i10, 0))) + i5 + i6;
        T0.k kVar = T0.k.f7205n;
        return Math.max(max, Math.max(E3.a.g0((i10 + ((l5.c(kVar) + l5.b(kVar)) * f6)) * f5), T0.a.j(j5)));
    }

    public static final int e(boolean z4, int i5, int i6, AbstractC1624S abstractC1624S, AbstractC1624S abstractC1624S2) {
        if (z4) {
            i6 = Math.round((1 + 0.0f) * ((i5 - abstractC1624S2.f16035o) / 2.0f));
        }
        return Math.max(i6, L.N.e(abstractC1624S) / 2);
    }
}
