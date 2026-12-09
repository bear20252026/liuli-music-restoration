package l3;

import K.O1;
import N.C0346d;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import a.AbstractC0474a;
import e4.AbstractC0691c;
import f1.AbstractC0703a;
import g0.C0743u;
import n3.C1159d;
import o.InterfaceC1207u;
import v.AbstractC1557c;
import v.AbstractC1564j;
import w0.C1641k;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: l3.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0980w implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ k3.v0 f11363n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f11364o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f11365p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f11366q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f11367r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C1159d f11368s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f11369t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f11370u;

    public C0980w(k3.v0 v0Var, boolean z4, boolean z5, boolean z6, boolean z7, C1159d c1159d, InterfaceC0341a0 interfaceC0341a0, int i5) {
        this.f11363n = v0Var;
        this.f11364o = z4;
        this.f11365p = z5;
        this.f11366q = z6;
        this.f11367r = z7;
        this.f11368s = c1159d;
        this.f11369t = interfaceC0341a0;
        this.f11370u = i5;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        long c5;
        C0372q c0372q = (C0372q) obj2;
        ((Number) obj3).intValue();
        C3.l.f((InterfaceC1207u) obj, "$this$AnimatedVisibility");
        k3.v0 v0Var = this.f11363n;
        if (v0Var != null || (v0Var = (k3.v0) this.f11369t.getValue()) != null) {
            boolean z4 = this.f11367r;
            boolean z5 = this.f11366q;
            boolean z6 = this.f11365p;
            boolean z7 = this.f11364o;
            C1159d c1159d = this.f11368s;
            long d5 = z7 ? g0.L.d(4159830015L) : z6 ? g0.L.d(4160748016L) : z5 ? g0.L.d(4160748014L) : z4 ? g0.L.d(4160223740L) : c1159d.f12768a ? g0.L.d(4028046118L) : g0.L.d(4160749567L);
            if (z7) {
                c5 = g0.L.d(2571796448L);
            } else if (z6) {
                c5 = g0.L.d(2574141231L);
            } else if (z5) {
                c5 = g0.L.d(2581961291L);
            } else if (z4) {
                c5 = g0.L.d(2570074182L);
            } else {
                boolean z8 = c1159d.f12768a;
                long j5 = c1159d.f12769b;
                c5 = z8 ? C0743u.c(0.45f, j5) : C0743u.c(0.35f, j5);
            }
            Z.l lVar = Z.l.f7932b;
            B.d a5 = B.e.a();
            long j6 = C0743u.f9682b;
            float f5 = 10;
            float f6 = 8;
            Z.o m2 = androidx.compose.foundation.layout.a.m(e3.d.D(androidx.compose.foundation.a.b(AbstractC0474a.n(android.support.v4.media.session.b.C(lVar, 14, a5, C0743u.c(0.25f, j6), C0743u.c(0.2f, j6), 4), B.e.a()), d5, g0.L.f9599a), 1, c5, B.e.a()), f5, f6, 16, f6);
            v.Q a6 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q, 48);
            int i5 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q, m2);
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
            C0346d.Y(C1756i.f17174e, c0372q, a6);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i5))) {
                AbstractC0703a.l(i5, c0372q, i5, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d6);
            AbstractC0691c.e(m4.d.N(this.f11370u, c0372q), null, AbstractC0474a.n(androidx.compose.foundation.layout.d.k(lVar, 26), B.e.b(f6)), null, C1641k.f16074a, 0.0f, null, c0372q, 24624, 104);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.n(lVar, f5));
            O1.b(v0Var.f10944b, null, c1159d.f12771d, E3.a.U(13.5d), null, M0.k.f5262s, null, 0L, null, null, 0L, 2, false, 2, 0, null, null, c0372q, 199680, 3120, 120786);
            c0372q.q(true);
        }
        return o3.z.f13166a;
    }
}
