package o;

import C.C0076h;
import C.P0;
import p.p0;
import p.q0;
import p.v0;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;

/* renamed from: o.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1170I extends AbstractC1177P {

    /* renamed from: A, reason: collision with root package name */
    public v0 f12829A;

    /* renamed from: B, reason: collision with root package name */
    public q0 f12830B;

    /* renamed from: C, reason: collision with root package name */
    public q0 f12831C;

    /* renamed from: D, reason: collision with root package name */
    public q0 f12832D;

    /* renamed from: E, reason: collision with root package name */
    public C1171J f12833E;

    /* renamed from: F, reason: collision with root package name */
    public C1172K f12834F;

    /* renamed from: G, reason: collision with root package name */
    public B3.a f12835G;
    public C1163B H;
    public long I = androidx.compose.animation.b.f8249a;

    /* renamed from: J, reason: collision with root package name */
    public Z.c f12836J;

    /* renamed from: K, reason: collision with root package name */
    public final C1169H f12837K;

    /* renamed from: L, reason: collision with root package name */
    public final C1169H f12838L;

    public C1170I(v0 v0Var, q0 q0Var, q0 q0Var2, q0 q0Var3, C1171J c1171j, C1172K c1172k, B3.a aVar, C1163B c1163b) {
        this.f12829A = v0Var;
        this.f12830B = q0Var;
        this.f12831C = q0Var2;
        this.f12832D = q0Var3;
        this.f12833E = c1171j;
        this.f12834F = c1172k;
        this.f12835G = aVar;
        this.H = c1163b;
        J2.a.t(0, 0, 15);
        this.f12837K = new C1169H(this, 0);
        this.f12838L = new C1169H(this, 1);
    }

    @Override // Z.n
    public final void H0() {
        this.I = androidx.compose.animation.b.f8249a;
    }

    public final Z.c P0() {
        Z.c cVar;
        if (this.f12829A.f().b(EnumC1162A.f12801n, EnumC1162A.f12802o)) {
            C1209w c1209w = this.f12833E.f12840a.f12884c;
            if (c1209w == null || (cVar = c1209w.f12970a) == null) {
                C1209w c1209w2 = this.f12834F.f12843a.f12884c;
                if (c1209w2 != null) {
                    return c1209w2.f12970a;
                }
                return null;
            }
        } else {
            C1209w c1209w3 = this.f12834F.f12843a.f12884c;
            if (c1209w3 == null || (cVar = c1209w3.f12970a) == null) {
                C1209w c1209w4 = this.f12833E.f12840a.f12884c;
                if (c1209w4 != null) {
                    return c1209w4.f12970a;
                }
                return null;
            }
        }
        return cVar;
    }

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        g0.X x4;
        if (this.f12829A.f13531a.a() == this.f12829A.f13534d.getValue()) {
            this.f12836J = null;
        } else if (this.f12836J == null) {
            Z.c P02 = P0();
            if (P02 == null) {
                P02 = Z.b.f7908n;
            }
            this.f12836J = P02;
        }
        boolean x5 = interfaceC1618L.x();
        C1315w c1315w = C1315w.f13648n;
        if (x5) {
            AbstractC1624S b5 = interfaceC1615I.b(j5);
            long d5 = q0.c.d(b5.f16034n, b5.f16035o);
            this.I = d5;
            return interfaceC1618L.l((int) (d5 >> 32), (int) (4294967295L & d5), c1315w, new P0(b5, 6));
        }
        if (!((Boolean) this.f12835G.a()).booleanValue()) {
            AbstractC1624S b6 = interfaceC1615I.b(j5);
            return interfaceC1618L.l(b6.f16034n, b6.f16035o, c1315w, new P0(b6, 7));
        }
        C1163B c1163b = this.H;
        q0 q0Var = c1163b.f12805a;
        C1171J c1171j = c1163b.f12808d;
        C1172K c1172k = c1163b.f12809e;
        p0 a5 = q0Var != null ? q0Var.a(new C1164C(c1171j, c1172k, 0), new C1164C(c1171j, c1172k, 1)) : null;
        q0 q0Var2 = c1163b.f12806b;
        p0 a6 = q0Var2 != null ? q0Var2.a(new C1164C(c1171j, c1172k, 2), new C1164C(c1171j, c1172k, 3)) : null;
        if (c1163b.f12807c.f13531a.a() == EnumC1162A.f12801n) {
            C1178Q c1178q = c1171j.f12840a.f12885d;
            if (c1178q != null) {
                x4 = new g0.X(c1178q.f12853b);
            } else {
                C1178Q c1178q2 = c1172k.f12843a.f12885d;
                if (c1178q2 != null) {
                    x4 = new g0.X(c1178q2.f12853b);
                }
                x4 = null;
            }
        } else {
            C1178Q c1178q3 = c1172k.f12843a.f12885d;
            if (c1178q3 != null) {
                x4 = new g0.X(c1178q3.f12853b);
            } else {
                C1178Q c1178q4 = c1171j.f12840a.f12885d;
                if (c1178q4 != null) {
                    x4 = new g0.X(c1178q4.f12853b);
                }
                x4 = null;
            }
        }
        q0 q0Var3 = c1163b.f12810f;
        C0076h c0076h = new C0076h(a5, a6, q0Var3 != null ? q0Var3.a(C1189c.f12896w, new C0076h(x4, c1171j, c1172k, 13)) : null, 12);
        AbstractC1624S b7 = interfaceC1615I.b(j5);
        long d6 = q0.c.d(b7.f16034n, b7.f16035o);
        long j6 = T0.j.a(this.I, androidx.compose.animation.b.f8249a) ^ true ? this.I : d6;
        q0 q0Var4 = this.f12830B;
        p0 a7 = q0Var4 != null ? q0Var4.a(this.f12837K, new C1168G(this, j6, 0)) : null;
        if (a7 != null) {
            d6 = ((T0.j) a7.getValue()).f7204a;
        }
        long K4 = J2.a.K(j5, d6);
        q0 q0Var5 = this.f12831C;
        long j7 = q0Var5 != null ? ((T0.h) q0Var5.a(C1189c.f12899z, new C1168G(this, j6, 1)).getValue()).f7198a : 0L;
        q0 q0Var6 = this.f12832D;
        long j8 = q0Var6 != null ? ((T0.h) q0Var6.a(this.f12838L, new C1168G(this, j6, 2)).getValue()).f7198a : 0L;
        Z.c cVar = this.f12836J;
        return interfaceC1618L.l((int) (K4 >> 32), (int) (4294967295L & K4), c1315w, new C1167F(b7, T0.h.c(cVar != null ? cVar.a(j6, K4, T0.k.f7205n) : 0L, j8), j7, c0076h, 0));
    }
}
