package androidx.compose.material3;

import B1.s;
import B3.c;
import B3.e;
import F0.f;
import K.AbstractC0228b1;
import K.D;
import K.I1;
import K.J1;
import K.M;
import K.X0;
import M.l;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N.V0;
import Z.b;
import Z.o;
import androidx.compose.foundation.layout.d;
import f1.AbstractC0703a;
import g0.C0743u;
import g0.S;
import p.A0;
import p.C1247e0;
import p.InterfaceC1274z;
import v.AbstractC1569o;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final float f8418a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f8419b;

    /* renamed from: c, reason: collision with root package name */
    public static final float f8420c;

    /* renamed from: d, reason: collision with root package name */
    public static final float f8421d;

    /* renamed from: e, reason: collision with root package name */
    public static final float f8422e;

    /* renamed from: f, reason: collision with root package name */
    public static final C1247e0 f8423f;

    /* renamed from: g, reason: collision with root package name */
    public static final A0 f8424g;

    static {
        float f5 = l.f5151b;
        f8418a = f5;
        f8419b = l.f5156g;
        f8420c = l.f5155f;
        float f6 = l.f5153d;
        f8421d = f6;
        f8422e = (f6 - f5) / 2;
        f8423f = new C1247e0();
        f8424g = new A0(100, (InterfaceC1274z) null, 6);
    }

    public static final void a(boolean z4, c cVar, o oVar, e eVar, boolean z5, I1 i12, u.l lVar, C0372q c0372q, int i5) {
        int i6;
        boolean z6;
        e eVar2;
        u.l lVar2;
        o oVar2;
        u.l lVar3;
        o oVar3;
        e eVar3;
        boolean z7;
        u.l lVar4;
        c0372q.Z(1580463220);
        if ((i5 & 6) == 0) {
            i6 = i5 | (c0372q.h(z4) ? 4 : 2);
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(cVar) ? 32 : 16;
        }
        int i7 = i6 | 28032;
        if ((i5 & 196608) == 0) {
            i7 |= c0372q.g(i12) ? 131072 : 65536;
        }
        int i8 = i7 | 1572864;
        if ((599187 & i8) == 599186 && c0372q.D()) {
            c0372q.S();
            oVar3 = oVar;
            eVar3 = eVar;
            z7 = z5;
            lVar4 = lVar;
        } else {
            c0372q.U();
            int i9 = i5 & 1;
            o oVar4 = Z.l.f7932b;
            if (i9 == 0 || c0372q.B()) {
                z6 = true;
                eVar2 = null;
                lVar2 = null;
                oVar2 = oVar4;
            } else {
                c0372q.S();
                oVar2 = oVar;
                eVar2 = eVar;
                z6 = z5;
                lVar2 = lVar;
            }
            c0372q.r();
            c0372q.X(783532531);
            if (lVar2 == null) {
                Object N4 = c0372q.N();
                if (N4 == C0364m.f5651a) {
                    N4 = new u.l();
                    c0372q.h0(N4);
                }
                lVar3 = (u.l) N4;
            } else {
                lVar3 = lVar2;
            }
            c0372q.q(false);
            if (cVar != null) {
                V0 v0 = M.f3712a;
                oVar4 = androidx.compose.foundation.selection.a.a(MinimumInteractiveModifier.f8415b, z4, lVar3, z6, new f(2), cVar);
            }
            o i10 = d.i(d.q(oVar2.i(oVar4)), f8420c, f8421d);
            float f5 = l.f5150a;
            int i11 = i8 << 3;
            int i13 = i8 >> 6;
            oVar3 = oVar2;
            b(i10, z4, z6, i12, eVar2, lVar3, AbstractC0228b1.a(5, c0372q), c0372q, (i11 & 57344) | (i11 & 112) | (i13 & 896) | (i13 & 7168));
            eVar3 = eVar2;
            z7 = z6;
            lVar4 = lVar2;
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new J1(z4, cVar, oVar3, eVar3, z7, i12, lVar4, i5);
        }
    }

    public static final void b(o oVar, boolean z4, boolean z5, I1 i12, e eVar, u.l lVar, S s5, C0372q c0372q, int i5) {
        int i6;
        int i7;
        long j5;
        c0372q.Z(-1594099146);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(oVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.h(z4) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.h(z5) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0372q.g(i12) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0372q.i(eVar) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i6 |= c0372q.g(lVar) ? 131072 : 65536;
        }
        if ((1572864 & i5) == 0) {
            i6 |= c0372q.g(s5) ? 1048576 : 524288;
        }
        if ((599187 & i6) == 599186 && c0372q.D()) {
            c0372q.S();
        } else {
            long j6 = z5 ? z4 ? i12.f3611b : i12.f3615f : z4 ? i12.f3619j : i12.f3623n;
            long j7 = z5 ? z4 ? i12.f3610a : i12.f3614e : z4 ? i12.f3618i : i12.f3622m;
            float f5 = l.f5150a;
            S a5 = AbstractC0228b1.a(5, c0372q);
            float f6 = l.f5154e;
            if (z5) {
                i7 = i6;
                j5 = z4 ? i12.f3612c : i12.f3616g;
            } else {
                i7 = i6;
                j5 = z4 ? i12.f3620k : i12.f3624o;
            }
            o b5 = androidx.compose.foundation.a.b(e3.d.D(oVar, f6, j5, a5), j6, a5);
            InterfaceC1616J e5 = AbstractC1569o.e(b.f7908n, false);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            o d5 = Z.a.d(c0372q, b5);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            boolean z6 = c0372q.f5680a instanceof InterfaceC0348e;
            if (!z6) {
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
            C0346d.Y(c1755h, c0372q, e5);
            C1755h c1755h2 = C1756i.f17173d;
            C0346d.Y(c1755h2, c0372q, n5);
            C1755h c1755h3 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                AbstractC0703a.l(i8, c0372q, i8, c1755h3);
            }
            C1755h c1755h4 = C1756i.f17172c;
            C0346d.Y(c1755h4, c0372q, d5);
            o b6 = androidx.compose.foundation.a.b(androidx.compose.foundation.d.a(androidx.compose.foundation.layout.b.f8350a.a(Z.l.f7932b, b.f7911q).i(new ThumbElement(lVar, z4)), lVar, X0.a(l.f5152c / 2, c0372q, 54, 4)), j7, s5);
            InterfaceC1616J e6 = AbstractC1569o.e(b.f7912r, false);
            int i9 = c0372q.f5679P;
            InterfaceC0365m0 n6 = c0372q.n();
            o d6 = Z.a.d(c0372q, b6);
            if (!z6) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q, e6);
            C0346d.Y(c1755h2, c0372q, n6);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i9))) {
                AbstractC0703a.l(i9, c0372q, i9, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d6);
            c0372q.X(1163457794);
            if (eVar != null) {
                C0346d.a(D.f3474a.a(new C0743u(z5 ? z4 ? i12.f3613d : i12.f3617h : z4 ? i12.f3621l : i12.f3625p)), eVar, c0372q, ((i7 >> 9) & 112) | 8);
            }
            s.q(c0372q, false, true, true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new J1(oVar, z4, z5, i12, eVar, lVar, s5, i5);
        }
    }
}
