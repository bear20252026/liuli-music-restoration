package K;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import f1.AbstractC0703a;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: K.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0253k {

    /* renamed from: a, reason: collision with root package name */
    public static final float f4016a = 280;

    /* renamed from: b, reason: collision with root package name */
    public static final float f4017b = 560;

    /* renamed from: c, reason: collision with root package name */
    public static final float f4018c = 8;

    /* renamed from: d, reason: collision with root package name */
    public static final float f4019d = 12;

    /* renamed from: e, reason: collision with root package name */
    public static final v.L f4020e;

    /* renamed from: f, reason: collision with root package name */
    public static final v.L f4021f;

    /* renamed from: g, reason: collision with root package name */
    public static final v.L f4022g;

    /* renamed from: h, reason: collision with root package name */
    public static final v.L f4023h;

    static {
        float f5 = 24;
        f4020e = new v.L(f5, f5, f5, f5);
        float f6 = 16;
        f4021f = androidx.compose.foundation.layout.a.c(0.0f, 0.0f, 0.0f, f6, 7);
        f4022g = androidx.compose.foundation.layout.a.c(0.0f, 0.0f, 0.0f, f6, 7);
        f4023h = androidx.compose.foundation.layout.a.c(0.0f, 0.0f, 0.0f, f5, 7);
    }

    public static final void a(V.a aVar, Z.o oVar, B3.e eVar, B3.e eVar2, B3.e eVar3, g0.S s5, long j5, float f5, long j6, long j7, long j8, long j9, C0372q c0372q, int i5, int i6) {
        int i7;
        int i8;
        Z.o oVar2;
        c0372q.Z(1522575799);
        if ((i5 & 6) == 0) {
            i7 = (c0372q.i(aVar) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        int i9 = i7 | 48;
        if ((i5 & 384) == 0) {
            i9 |= c0372q.i(eVar) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i9 |= c0372q.i(eVar2) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i9 |= c0372q.i(eVar3) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i9 |= c0372q.g(s5) ? 131072 : 65536;
        }
        if ((1572864 & i5) == 0) {
            i9 |= c0372q.f(j5) ? 1048576 : 524288;
        }
        if ((i5 & 12582912) == 0) {
            i9 |= c0372q.d(f5) ? 8388608 : 4194304;
        }
        if ((100663296 & i5) == 0) {
            i9 |= c0372q.f(j6) ? 67108864 : 33554432;
        }
        if ((805306368 & i5) == 0) {
            i9 |= c0372q.f(j7) ? 536870912 : 268435456;
        }
        if ((i6 & 6) == 0) {
            i8 = i6 | (c0372q.f(j8) ? 4 : 2);
        } else {
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i8 |= c0372q.f(j9) ? 32 : 16;
        }
        if ((306783379 & i9) == 306783378 && (i8 & 19) == 18 && c0372q.D()) {
            c0372q.S();
            oVar2 = oVar;
        } else {
            Z.l lVar = Z.l.f7932b;
            int i10 = i9 >> 12;
            H1.a(lVar, s5, j5, 0L, f5, V.f.b(-2126308228, new C0232d(eVar, eVar2, eVar3, j7, j8, j9, j6, aVar), c0372q), c0372q, ((i9 >> 3) & 14) | 12582912 | (i10 & 112) | (i10 & 896) | ((i9 >> 9) & 57344), 104);
            oVar2 = lVar;
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0235e(aVar, oVar2, eVar, eVar2, eVar3, s5, j5, f5, j6, j7, j8, j9, i5, i6);
        }
    }

    public static final void b(V.a aVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(586821353);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.d(f4018c) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.d(f4019d) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(aVar) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            boolean z4 = ((i6 & 14) == 4) | ((i6 & 112) == 32);
            Object N4 = c0372q.N();
            if (z4 || N4 == C0364m.f5651a) {
                N4 = new C0241g();
                c0372q.h0(N4);
            }
            InterfaceC1616J interfaceC1616J = (InterfaceC1616J) N4;
            Z.l lVar = Z.l.f7932b;
            int i7 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, lVar);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            int i8 = ((((i6 >> 6) & 14) << 6) & 896) | 6;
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
            C0346d.Y(C1756i.f17174e, c0372q, interfaceC1616J);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            aVar.invoke(c0372q, Integer.valueOf((i8 >> 6) & 14));
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C.S(aVar, i5);
        }
    }

    public static final void c(B3.a aVar, V.a aVar2, Z.o oVar, B3.e eVar, B3.e eVar2, B3.e eVar3, B3.e eVar4, g0.S s5, long j5, long j6, long j7, long j8, float f5, W0.q qVar, C0372q c0372q, int i5, int i6) {
        int i7;
        int i8;
        c0372q.Z(-919826268);
        if ((i5 & 6) == 0) {
            i7 = (c0372q.i(aVar) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= c0372q.i(aVar2) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= c0372q.g(oVar) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= c0372q.i(eVar) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i7 |= c0372q.i(eVar2) ? 16384 : 8192;
        }
        if ((i5 & 196608) == 0) {
            i7 |= c0372q.i(eVar3) ? 131072 : 65536;
        }
        if ((i5 & 1572864) == 0) {
            i7 |= c0372q.i(eVar4) ? 1048576 : 524288;
        }
        if ((i5 & 12582912) == 0) {
            i7 |= c0372q.g(s5) ? 8388608 : 4194304;
        }
        if ((i5 & 100663296) == 0) {
            i7 |= c0372q.f(j5) ? 67108864 : 33554432;
        }
        if ((i5 & 805306368) == 0) {
            i7 |= c0372q.f(j6) ? 536870912 : 268435456;
        }
        if ((i6 & 6) == 0) {
            i8 = i6 | (c0372q.f(j7) ? 4 : 2);
        } else {
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i8 |= c0372q.f(j8) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i8 |= c0372q.d(f5) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i8 |= c0372q.g(qVar) ? 2048 : 1024;
        }
        if ((i7 & 306783379) == 306783378 && (i8 & 1171) == 1170 && c0372q.D()) {
            c0372q.S();
        } else {
            d(aVar, oVar, qVar, V.f.b(-1852840226, new C0244h(eVar2, eVar3, eVar4, s5, j5, f5, j6, j7, j8, eVar, aVar2), c0372q), c0372q, ((i7 >> 3) & 112) | (i7 & 14) | 3072 | ((i8 >> 3) & 896));
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0247i(aVar, aVar2, oVar, eVar, eVar2, eVar3, eVar4, s5, j5, j6, j7, j8, f5, qVar, i5, i6, 0);
        }
    }

    public static final void d(B3.a aVar, Z.o oVar, W0.q qVar, V.a aVar2, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(-1922902937);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(aVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(oVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.g(qVar) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0372q.i(aVar2) ? 2048 : 1024;
        }
        if ((i6 & 1171) == 1170 && c0372q.D()) {
            c0372q.S();
        } else {
            m4.d.b(aVar, qVar, V.f.b(905289008, new C2.l(oVar, 3, aVar2), c0372q), c0372q, ((i6 >> 3) & 112) | (i6 & 14) | 384);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0250j(aVar, oVar, qVar, aVar2, i5, 0);
        }
    }
}
