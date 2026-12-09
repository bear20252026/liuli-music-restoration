package K;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import androidx.compose.foundation.layout.FillElement;
import e1.AbstractC0672c;
import e4.AbstractC0691c;
import f0.C0699c;
import f0.C0700d;
import f0.C0701e;
import f0.C0702f;
import g0.C0732i;
import g0.C0743u;
import i0.InterfaceC0811d;
import v.AbstractC1557c;
import z0.AbstractC1819g0;

/* renamed from: K.o1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0267o1 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0267o1 f4082a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final float f4083b;

    /* renamed from: c, reason: collision with root package name */
    public static final float f4084c;

    /* renamed from: d, reason: collision with root package name */
    public static final C0732i f4085d;

    /* JADX WARN: Type inference failed for: r0v0, types: [K.o1, java.lang.Object] */
    static {
        float f5 = M.k.f5149e;
        f4083b = f5;
        f4084c = f5;
        f4085d = g0.L.h();
    }

    public static void c(InterfaceC0811d interfaceC0811d, long j5, long j6, long j7, float f5, float f6) {
        long b5 = AbstractC0672c.b(f5, f5);
        long b6 = AbstractC0672c.b(f6, f6);
        C0700d f7 = e3.f.f(e3.d.r(C0699c.d(j5), 0.0f), AbstractC0691c.i(C0702f.d(j6), C0702f.b(j6)));
        C0701e c0701e = new C0701e(f7.f9517a, f7.f9518b, f7.f9519c, f7.f9520d, b5, b6, b6, b5);
        C0732i c0732i = f4085d;
        g0.J.b(c0732i, c0701e);
        InterfaceC0811d.s(interfaceC0811d, c0732i, j7, null, 60);
        c0732i.f9667a.rewind();
    }

    public static C0246h1 d(C0289x c0289x) {
        C0246h1 c0246h1 = c0289x.f4236N;
        if (c0246h1 != null) {
            return c0246h1;
        }
        float f5 = M.k.f5145a;
        C0246h1 c0246h12 = new C0246h1(AbstractC0293z.b(c0289x, 26), AbstractC0293z.b(c0289x, 26), AbstractC0293z.b(c0289x, 32), AbstractC0293z.b(c0289x, 32), AbstractC0293z.b(c0289x, 26), g0.L.m(C0743u.c(0.38f, AbstractC0293z.b(c0289x, 18)), c0289x.f4253p), C0743u.c(0.38f, AbstractC0293z.b(c0289x, 18)), C0743u.c(0.12f, AbstractC0293z.b(c0289x, 18)), C0743u.c(0.12f, AbstractC0293z.b(c0289x, 18)), C0743u.c(0.38f, AbstractC0293z.b(c0289x, 18)));
        c0289x.f4236N = c0246h12;
        return c0246h12;
    }

    public final void a(u.l lVar, Z.o oVar, C0246h1 c0246h1, boolean z4, long j5, C0372q c0372q, int i5) {
        int i6;
        Z.o oVar2;
        long j6;
        long j7;
        Z.o oVar3;
        long j8;
        c0372q.Z(-290277409);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(lVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        int i7 = i6 | 48;
        if ((i5 & 384) == 0) {
            i7 |= c0372q.g(c0246h1) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= c0372q.h(z4) ? 2048 : 1024;
        }
        int i8 = i7 | 24576;
        if ((196608 & i5) == 0) {
            i8 |= c0372q.g(this) ? 131072 : 65536;
        }
        if ((74899 & i8) == 74898 && c0372q.D()) {
            c0372q.S();
            oVar3 = oVar;
            j8 = j5;
        } else {
            c0372q.U();
            if ((i5 & 1) == 0 || c0372q.B()) {
                oVar2 = Z.l.f7932b;
                j6 = A1.f3446c;
            } else {
                c0372q.S();
                oVar2 = oVar;
                j6 = j5;
            }
            c0372q.r();
            Object N4 = c0372q.N();
            N.V v4 = C0364m.f5651a;
            if (N4 == v4) {
                N4 = new X.s();
                c0372q.h0(N4);
            }
            X.s sVar = (X.s) N4;
            boolean z5 = (i8 & 14) == 4;
            Object N5 = c0372q.N();
            if (z5 || N5 == v4) {
                N5 = new C0252j1(lVar, sVar, null);
                c0372q.h0(N5);
            }
            C0346d.e((B3.e) N5, c0372q, lVar);
            if (true ^ sVar.isEmpty()) {
                j7 = (Float.floatToRawIntBits(T0.g.b(j6) / 2) << 32) | (Float.floatToRawIntBits(T0.g.a(j6)) & 4294967295L);
            } else {
                j7 = j6;
            }
            FillElement fillElement = androidx.compose.foundation.layout.d.f8353a;
            Z.o h5 = androidx.compose.foundation.a.h(androidx.compose.foundation.layout.d.l(oVar2, T0.g.b(j7), T0.g.a(j7)), lVar);
            long j9 = z4 ? c0246h1.f3972a : c0246h1.f3977f;
            float f5 = M.k.f5145a;
            AbstractC1557c.b(c0372q, androidx.compose.foundation.a.b(h5, j9, AbstractC0228b1.a(5, c0372q)));
            oVar3 = oVar2;
            j8 = j6;
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0255k1(this, lVar, oVar3, c0246h1, z4, j8, i5);
        }
    }

    public final void b(D1 d12, Z.o oVar, boolean z4, C0246h1 c0246h1, B3.e eVar, B3.f fVar, float f5, float f6, C0372q c0372q, int i5) {
        int i6;
        int i7;
        Z.o oVar2;
        B3.f fVar2;
        float f7;
        float f8;
        B3.e eVar2;
        B3.e eVar3;
        long j5;
        long j6;
        long j7;
        B3.e eVar4;
        Z.o oVar3;
        Z.o oVar4;
        C0372q c0372q2;
        B3.f fVar3;
        float f9;
        float f10;
        Z.o oVar5;
        B3.e eVar5;
        c0372q.Z(49984771);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(d12) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        int i8 = i6 | 48;
        if ((i5 & 384) == 0) {
            i8 |= c0372q.h(z4) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i8 |= c0372q.g(c0246h1) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i8 |= 8192;
        }
        int i9 = i8 | 14352384;
        if ((100663296 & i5) == 0) {
            i9 |= c0372q.g(this) ? 67108864 : 33554432;
        }
        if ((38347923 & i9) == 38347922 && c0372q.D()) {
            c0372q.S();
            oVar5 = oVar;
            eVar5 = eVar;
            fVar3 = fVar;
            f9 = f5;
            f10 = f6;
        } else {
            c0372q.U();
            int i10 = i5 & 1;
            N.V v4 = C0364m.f5651a;
            if (i10 == 0 || c0372q.B()) {
                Z.l lVar = Z.l.f7932b;
                boolean z5 = ((i9 & 896) == 256) | ((((i9 & 7168) ^ 3072) > 2048 && c0372q.g(c0246h1)) || (i9 & 3072) == 2048);
                Object N4 = c0372q.N();
                if (z5 || N4 == v4) {
                    N4 = new C0258l1(0, c0246h1, z4);
                    c0372q.h0(N4);
                }
                B3.e eVar6 = (B3.e) N4;
                i7 = i9 & (-57345);
                oVar2 = lVar;
                fVar2 = R0.f3776q;
                f7 = A1.f3447d;
                f8 = A1.f3448e;
                eVar2 = eVar6;
            } else {
                c0372q.S();
                i7 = i9 & (-57345);
                oVar2 = oVar;
                eVar2 = eVar;
                fVar2 = fVar;
                f7 = f5;
                f8 = f6;
            }
            c0372q.r();
            long a5 = c0246h1.a(z4, false);
            Z.o oVar6 = oVar2;
            long a6 = c0246h1.a(z4, true);
            if (z4) {
                eVar3 = eVar2;
                j5 = c0246h1.f3976e;
            } else {
                eVar3 = eVar2;
                j5 = c0246h1.f3981j;
            }
            if (z4) {
                j6 = a5;
                j7 = c0246h1.f3974c;
            } else {
                j6 = a5;
                j7 = c0246h1.f3979h;
            }
            long j8 = j7;
            Z.o f11 = androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(oVar6, 1.0f), A1.f3444a);
            float f12 = c0372q.l(AbstractC1819g0.f17541l) == T0.k.f7206o ? 180.0f : 0.0f;
            if (f12 != 0.0f) {
                f11 = androidx.compose.ui.graphics.a.b(f11, 0.0f, 0.0f, f12, null, false, 130815);
            }
            Z.o oVar7 = f11;
            long j9 = j6;
            boolean i11 = c0372q.i(d12) | c0372q.f(j9) | c0372q.f(a6) | c0372q.f(j5) | c0372q.f(j8) | ((i7 & 3670016) == 1048576) | ((29360128 & i7) == 8388608);
            B3.e eVar7 = eVar3;
            boolean g5 = ((i7 & 458752) == 131072) | i11 | c0372q.g(eVar7);
            Object N5 = c0372q.N();
            if (g5 || N5 == v4) {
                eVar4 = eVar7;
                oVar3 = oVar6;
                oVar4 = oVar7;
                c0372q2 = c0372q;
                C0261m1 c0261m1 = new C0261m1(d12, j9, a6, j5, j8, f7, f8, eVar4, fVar2);
                c0372q2.h0(c0261m1);
                N5 = c0261m1;
            } else {
                oVar3 = oVar6;
                eVar4 = eVar7;
                oVar4 = oVar7;
                c0372q2 = c0372q;
            }
            e3.f.a(oVar4, (B3.c) N5, c0372q2, 0);
            fVar3 = fVar2;
            f9 = f7;
            f10 = f8;
            oVar5 = oVar3;
            eVar5 = eVar4;
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0264n1(this, d12, oVar5, z4, c0246h1, eVar5, fVar3, f9, f10, i5);
        }
    }
}
