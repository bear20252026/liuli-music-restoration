package K;

import B2.C0055t;
import C.C0076h;
import C.C0093p0;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.C0387y;
import a.AbstractC0474a;
import com.liuli.music.R;
import f0.C0702f;
import o.C1168G;
import p.AbstractC1244d;
import p.AbstractC1250g;
import p.C1242c;
import p.InterfaceC1274z;
import r0.InterfaceC1378a;
import s.EnumC1418c0;
import z0.AbstractC1819g0;

/* renamed from: K.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0286v0 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f4198a = 48;

    /* renamed from: b, reason: collision with root package name */
    public static final float f4199b = 24;

    /* renamed from: c, reason: collision with root package name */
    public static final long f4200c = g0.L.i(0.5f, 0.0f);

    public static final void a(B3.a aVar, Z.o oVar, C0240f1 c0240f1, float f5, g0.S s5, long j5, long j6, float f6, long j7, B3.e eVar, B3.e eVar2, C0288w0 c0288w0, V.a aVar2, C0372q c0372q, int i5, int i6) {
        int i7;
        g0.S a5;
        int i8;
        Z.o oVar2;
        float f7;
        float f8;
        B3.e eVar3;
        C0288w0 c0288w02;
        int i9;
        B3.a aVar3;
        int i10;
        int i11;
        Object obj;
        Object obj2;
        Z.o oVar3;
        float f9;
        g0.S s6;
        float f10;
        B3.e eVar4;
        C0288w0 c0288w03;
        int i12 = 0;
        c0372q.Z(2132719801);
        if ((i5 & 6) == 0) {
            i7 = (c0372q.i(aVar) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        int i13 = i7 | 48;
        if ((i5 & 384) == 0) {
            i13 |= c0372q.g(c0240f1) ? 256 : 128;
        }
        int i14 = i13 | 3072;
        if ((i5 & 24576) == 0) {
            i14 = i13 | 11264;
        }
        if ((196608 & i5) == 0) {
            i14 |= c0372q.f(j5) ? 131072 : 65536;
        }
        if ((1572864 & i5) == 0) {
            i14 |= c0372q.f(j6) ? 1048576 : 524288;
        }
        int i15 = 12582912 | i14;
        if ((100663296 & i5) == 0) {
            i15 |= c0372q.f(j7) ? 67108864 : 33554432;
        }
        if ((805306368 & i5) == 0) {
            i15 |= c0372q.i(eVar) ? 536870912 : 268435456;
        }
        int i16 = ((i6 & 6) == 0 ? i6 | 2 : i6) | 48;
        if ((i6 & 384) == 0) {
            i16 |= c0372q.i(aVar2) ? 256 : 128;
        }
        if ((306783379 & i15) == 306783378 && (i16 & 147) == 146 && c0372q.D()) {
            c0372q.S();
            oVar3 = oVar;
            f9 = f5;
            s6 = s5;
            f10 = f6;
            eVar4 = eVar2;
            c0288w03 = c0288w0;
        } else {
            c0372q.U();
            if ((i5 & 1) == 0 || c0372q.B()) {
                Z.l lVar = Z.l.f7932b;
                float f11 = C0262n.f4063b;
                C0262n c0262n = C0262n.f4062a;
                float f12 = M.j.f5142a;
                a5 = AbstractC0228b1.a(2, c0372q);
                i8 = i16 & (-15);
                oVar2 = lVar;
                f7 = 0;
                f8 = f11;
                eVar3 = B.f3450q;
                c0288w02 = P.f3756a;
                i9 = i15 & (-57345);
            } else {
                c0372q.S();
                oVar2 = oVar;
                f8 = f5;
                a5 = s5;
                f7 = f6;
                eVar3 = eVar2;
                c0288w02 = c0288w0;
                i9 = i15 & (-57345);
                i8 = i16 & (-15);
            }
            c0372q.r();
            Object N4 = c0372q.N();
            Object obj3 = C0364m.f5651a;
            if (N4 == obj3) {
                Object c0387y = new C0387y(C0346d.B(c0372q));
                c0372q.h0(c0387y);
                N4 = c0387y;
            }
            Object obj4 = ((C0387y) N4).f5790n;
            int i17 = (i9 & 896) ^ 384;
            int i18 = i9 & 14;
            boolean i19 = ((i17 > 256 && c0372q.g(c0240f1)) || (i9 & 384) == 256) | c0372q.i(obj4) | (i18 == 4);
            Object N5 = c0372q.N();
            if (i19 || N5 == obj3) {
                aVar3 = aVar;
                N5 = new C0254k0(c0240f1, (S3.c) obj4, aVar3, i12);
                c0372q.h0(N5);
            } else {
                aVar3 = aVar;
            }
            B3.a aVar4 = (B3.a) N5;
            boolean i20 = c0372q.i(obj4) | ((i17 > 256 && c0372q.g(c0240f1)) || (i9 & 384) == 256) | (i18 == 4);
            Object N6 = c0372q.N();
            if (i20 || N6 == obj3) {
                N6 = new C0076h((S3.c) obj4, c0240f1, aVar3, 4);
                c0372q.h0(N6);
            }
            B3.c cVar = (B3.c) N6;
            Object N7 = c0372q.N();
            if (N7 == obj3) {
                N7 = AbstractC1244d.a(0.0f);
                c0372q.h0(N7);
            }
            C1242c c1242c = (C1242c) N7;
            boolean i21 = ((i17 > 256 && c0372q.g(c0240f1)) || (i9 & 384) == 256) | c0372q.i(obj4) | c0372q.i(c1242c) | (i18 == 4);
            Object N8 = c0372q.N();
            if (i21 || N8 == obj3) {
                i10 = 256;
                i11 = i17;
                obj = obj4;
                obj2 = obj3;
                Object j8 = new C.J(c0240f1, (S3.c) obj4, c1242c, aVar, 1);
                c0372q.h0(j8);
                N8 = j8;
            } else {
                i11 = i17;
                obj = obj4;
                obj2 = obj3;
                i10 = 256;
            }
            int i22 = i9;
            int i23 = i10;
            P.d((B3.a) N8, c0288w02, c1242c, V.f.b(-314673510, new C0239f0(j7, aVar4, c0240f1, c1242c, (S3.c) obj, cVar, oVar2, f8, a5, j5, j6, f7, eVar, eVar3, aVar2), c0372q), c0372q, (i8 & 112) | 3584);
            if (c0240f1.f3936c.d().f4701a.containsKey(EnumC0243g1.f3943o)) {
                boolean z4 = (i11 > i23 && c0372q.g(c0240f1)) || (i22 & 384) == i23;
                Object N9 = c0372q.N();
                if (z4 || N9 == obj2) {
                    N9 = new C0242g0(c0240f1, null);
                    c0372q.h0(N9);
                }
                C0346d.e((B3.e) N9, c0372q, c0240f1);
            }
            oVar3 = oVar2;
            f9 = f8;
            s6 = a5;
            f10 = f7;
            eVar4 = eVar3;
            c0288w03 = c0288w02;
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0245h0(aVar, oVar3, c0240f1, f9, s6, j5, j6, f10, j7, eVar, eVar4, c0288w03, aVar2, i5, i6);
        }
    }

    public static final void b(C1242c c1242c, S3.c cVar, B3.a aVar, B3.c cVar2, Z.o oVar, C0240f1 c0240f1, float f5, g0.S s5, long j5, long j6, float f6, B3.e eVar, B3.e eVar2, V.a aVar2, C0372q c0372q, int i5, int i6) {
        int i7;
        androidx.compose.foundation.layout.b bVar;
        int i8;
        int i9;
        androidx.compose.foundation.layout.b bVar2 = androidx.compose.foundation.layout.b.f8350a;
        c0372q.Z(-1676960531);
        if ((i5 & 6) == 0) {
            i7 = (c0372q.g(bVar2) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= (i5 & 64) == 0 ? c0372q.g(c1242c) : c0372q.i(c1242c) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= c0372q.i(cVar) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= c0372q.i(aVar) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i7 |= c0372q.i(cVar2) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i7 |= c0372q.g(oVar) ? 131072 : 65536;
        }
        if ((i5 & 1572864) == 0) {
            i7 |= c0372q.g(c0240f1) ? 1048576 : 524288;
        }
        if ((i5 & 12582912) == 0) {
            i7 |= c0372q.d(f5) ? 8388608 : 4194304;
        }
        if ((i5 & 100663296) == 0) {
            i7 |= c0372q.g(s5) ? 67108864 : 33554432;
        }
        if ((i5 & 805306368) == 0) {
            i7 |= c0372q.f(j5) ? 536870912 : 268435456;
        }
        int i10 = i7;
        if ((i6 & 6) == 0) {
            bVar = bVar2;
            i8 = i6 | (c0372q.f(j6) ? 4 : 2);
        } else {
            bVar = bVar2;
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i8 |= c0372q.d(f6) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i8 |= c0372q.i(eVar) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i8 |= c0372q.i(eVar2) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i8 |= c0372q.i(aVar2) ? 16384 : 8192;
        }
        int i11 = i8;
        if ((i10 & 306783379) == 306783378 && (i11 & 9363) == 9362 && c0372q.D()) {
            c0372q.S();
        } else {
            c0372q.U();
            if ((i5 & 1) != 0 && !c0372q.B()) {
                c0372q.S();
            }
            c0372q.r();
            String b5 = L.u.b(R.string.m3c_bottom_sheet_pane_title, c0372q);
            Z.o d5 = androidx.compose.foundation.layout.d.d(androidx.compose.foundation.layout.d.o(bVar.a(oVar, Z.b.f7909o), f5), 1.0f);
            int i12 = (i10 & 3670016) ^ 1572864;
            boolean z4 = (i12 > 1048576 && c0372q.g(c0240f1)) || (i10 & 1572864) == 1048576;
            Object N4 = c0372q.N();
            Object obj = C0364m.f5651a;
            if (z4 || N4 == obj) {
                float f7 = AbstractC0237e1.f3912a;
                N4 = new C0231c1(c0240f1, cVar2);
                c0372q.h0(N4);
            }
            Z.o a5 = androidx.compose.ui.input.nestedscroll.a.a(d5, (InterfaceC1378a) N4);
            L.t tVar = c0240f1.f3936c;
            EnumC1418c0 enumC1418c0 = EnumC1418c0.f14418n;
            boolean z5 = (i12 > 1048576 && c0372q.g(c0240f1)) || (i10 & 1572864) == 1048576;
            Object N5 = c0372q.N();
            if (z5 || N5 == obj) {
                N5 = new C0093p0(2, c0240f1);
                c0372q.h0(N5);
            }
            Z.o c5 = androidx.compose.material3.internal.a.c(a5, tVar, (B3.e) N5);
            E.v vVar = c0240f1.f3936c.f4830f;
            boolean c6 = c0240f1.c();
            boolean z6 = c0240f1.f3936c.f4836l.getValue() != null;
            boolean z7 = (i10 & 57344) == 16384;
            Object N6 = c0372q.N();
            if (z7 || N6 == obj) {
                N6 = new C0260m0(cVar2, null);
                c0372q.h0(N6);
            }
            Z.o a6 = s.T.a(c5, vVar, enumC1418c0, c6, null, z6, (B3.f) N6, false, 168);
            boolean g5 = c0372q.g(b5);
            Object N7 = c0372q.N();
            if (g5 || N7 == obj) {
                N7 = new F0.k(b5, 4);
                c0372q.h0(N7);
            }
            Z.o a7 = F0.j.a(a6, false, (B3.c) N7);
            boolean z8 = ((i12 > 1048576 && c0372q.g(c0240f1)) || (i10 & 1572864) == 1048576) | ((i10 & 112) == 32 || ((i10 & 64) != 0 && c0372q.i(c1242c)));
            Object N8 = c0372q.N();
            if (z8 || N8 == obj) {
                i9 = 9;
                N8 = new C0055t(c0240f1, i9, c1242c);
                c0372q.h0(N8);
            } else {
                i9 = 9;
            }
            int i13 = i10 >> 21;
            int i14 = i11 << 9;
            H1.a(androidx.compose.ui.graphics.a.a(a7, (B3.c) N8), s5, j5, j6, f6, V.f.b(-692668920, new C0274r0(eVar2, c1242c, eVar, c0240f1, aVar, cVar, aVar2), c0372q), c0372q, (i13 & 896) | (i13 & 112) | 12582912 | (i14 & 7168) | (i14 & 57344), 96);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0277s0(c1242c, cVar, aVar, cVar2, oVar, c0240f1, f5, s5, j5, j6, f6, eVar, eVar2, aVar2, i5, i6);
        }
    }

    public static final void c(long j5, B3.a aVar, boolean z4, C0372q c0372q, int i5) {
        int i6;
        boolean z5;
        c0372q.Z(951870469);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.f(j5) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(aVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.h(z4) ? 256 : 128;
        }
        int i7 = i6;
        if ((i7 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else if (j5 != 16) {
            N.U0 b5 = AbstractC1250g.b(z4 ? 1.0f : 0.0f, new p.A0(0, (InterfaceC1274z) null, 7), null, c0372q, 48, 28);
            Object b6 = L.u.b(R.string.close_sheet, c0372q);
            c0372q.X(-1785653838);
            Object obj = C0364m.f5651a;
            Z.o oVar = Z.l.f7932b;
            if (z4) {
                int i8 = i7 & 112;
                boolean z6 = i8 == 32;
                Object N4 = c0372q.N();
                if (z6 || N4 == obj) {
                    N4 = new C0283u0(aVar, null);
                    c0372q.h0(N4);
                }
                Z.o a5 = s0.v.a(oVar, aVar, (B3.e) N4);
                boolean g5 = (i8 == 32) | c0372q.g(b6);
                Object N5 = c0372q.N();
                if (g5 || N5 == obj) {
                    N5 = new C0055t(b6, 10, aVar);
                    c0372q.h0(N5);
                }
                oVar = F0.j.a(a5, true, (B3.c) N5);
                z5 = false;
            } else {
                z5 = false;
            }
            c0372q.q(z5);
            Z.o i9 = androidx.compose.foundation.layout.d.f8355c.i(oVar);
            boolean g6 = c0372q.g(b5) | ((i7 & 14) == 4);
            Object N6 = c0372q.N();
            if (g6 || N6 == obj) {
                N6 = new C1168G(j5, b5);
                c0372q.h0(N6);
            }
            e3.f.a(i9, (B3.c) N6, c0372q, 0);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0280t0(j5, aVar, z4, i5);
        }
    }

    public static final float d(g0.O o5, float f5) {
        float d5 = C0702f.d(o5.f9609E);
        if (Float.isNaN(d5) || d5 == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (E3.a.Z(0.0f, Math.min(o5.a() * f4198a, d5), f5) / d5);
    }

    public static final float e(g0.O o5, float f5) {
        float b5 = C0702f.b(o5.f9609E);
        if (Float.isNaN(b5) || b5 == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (E3.a.Z(0.0f, Math.min(o5.a() * f4199b, b5), f5) / b5);
    }

    public static final C0240f1 f(int i5, int i6, C0372q c0372q, boolean z4) {
        EnumC0243g1 enumC0243g1 = EnumC0243g1.f3942n;
        boolean z5 = true;
        if ((i6 & 1) != 0) {
            z4 = false;
        }
        C0282u c0282u = C0282u.f4184r;
        int i7 = (i5 & 14) | 384;
        float f5 = AbstractC0237e1.f3912a;
        T0.b bVar = (T0.b) c0372q.l(AbstractC1819g0.f17535f);
        Object[] objArr = {Boolean.valueOf(z4), c0282u, Boolean.FALSE};
        B b5 = B.f3455v;
        C.F f6 = new C.F(z4, bVar, c0282u, false);
        E.v vVar = W.m.f7549a;
        E.v vVar2 = new E.v(b5, 25, f6);
        if ((((i7 & 14) ^ 6) <= 4 || !c0372q.h(z4)) && (i7 & 6) != 4) {
            z5 = false;
        }
        boolean g5 = c0372q.g(bVar) | z5 | c0372q.g(c0282u) | c0372q.h(false);
        Object N4 = c0372q.N();
        if (g5 || N4 == C0364m.f5651a) {
            N4 = new C0234d1(z4, bVar, enumC0243g1, c0282u, false);
            c0372q.h0(N4);
        }
        return (C0240f1) AbstractC0474a.E(objArr, vVar2, (B3.a) N4, c0372q, 0, 4);
    }
}
