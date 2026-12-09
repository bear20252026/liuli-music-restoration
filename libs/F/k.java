package F;

import C.AbstractC0073f0;
import C.P0;
import F0.p;
import F0.s;
import F0.t;
import H0.C;
import H0.C0200a;
import H0.C0205f;
import H0.J;
import I0.z;
import Z.n;
import e4.l;
import g0.AbstractC0739p;
import g0.C0743u;
import g0.InterfaceC0744v;
import g0.Q;
import g0.r;
import i0.AbstractC0812e;
import i0.C0814g;
import java.util.LinkedHashMap;
import java.util.Map;
import w0.AbstractC1624S;
import w0.AbstractC1633c;
import w0.C1646p;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1647q;
import y0.AbstractC1753f;
import y0.F;
import y0.InterfaceC1762o;
import y0.InterfaceC1769w;
import y0.l0;

/* loaded from: classes.dex */
public final class k extends n implements InterfaceC1769w, InterfaceC1762o, l0 {

    /* renamed from: A, reason: collision with root package name */
    public String f2101A;

    /* renamed from: B, reason: collision with root package name */
    public J f2102B;

    /* renamed from: C, reason: collision with root package name */
    public M0.d f2103C;

    /* renamed from: D, reason: collision with root package name */
    public int f2104D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f2105E;

    /* renamed from: F, reason: collision with root package name */
    public int f2106F;

    /* renamed from: G, reason: collision with root package name */
    public int f2107G;
    public InterfaceC0744v H;
    public Map I;

    /* renamed from: J, reason: collision with root package name */
    public e f2108J;

    /* renamed from: K, reason: collision with root package name */
    public j f2109K;

    /* renamed from: L, reason: collision with root package name */
    public i f2110L;

    @Override // y0.l0
    public final void C(F0.i iVar) {
        j jVar = this.f2109K;
        if (jVar == null) {
            jVar = new j(this, 0);
            this.f2109K = jVar;
        }
        C0205f c0205f = new C0205f(this.f2101A, null, 6);
        I3.d[] dVarArr = s.f2218a;
        iVar.e(p.f2209u, l.G(c0205f));
        i iVar2 = this.f2110L;
        if (iVar2 != null) {
            boolean z4 = iVar2.f2097c;
            t tVar = p.f2211w;
            I3.d[] dVarArr2 = s.f2218a;
            I3.d dVar = dVarArr2[15];
            tVar.a(iVar, Boolean.valueOf(z4));
            C0205f c0205f2 = new C0205f(iVar2.f2096b, null, 6);
            t tVar2 = p.f2210v;
            I3.d dVar2 = dVarArr2[14];
            tVar2.a(iVar, c0205f2);
        }
        iVar.e(F0.h.f2136j, new F0.a(null, new j(this, 1)));
        iVar.e(F0.h.f2137k, new F0.a(null, new j(this, 2)));
        iVar.e(F0.h.f2138l, new F0.a(null, new A.b(10, this)));
        s.c(iVar, jVar);
    }

    public final e P0() {
        if (this.f2108J == null) {
            this.f2108J = new e(this.f2101A, this.f2102B, this.f2103C, this.f2104D, this.f2105E, this.f2106F, this.f2107G);
        }
        e eVar = this.f2108J;
        C3.l.c(eVar);
        return eVar;
    }

    public final e Q0(T0.b bVar) {
        e eVar;
        i iVar = this.f2110L;
        if (iVar != null && iVar.f2097c && (eVar = iVar.f2098d) != null) {
            eVar.c(bVar);
            return eVar;
        }
        e P02 = P0();
        P02.c(bVar);
        return P02;
    }

    @Override // y0.InterfaceC1769w
    public final int b(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return Q0(interfaceC1647q).a(i5, interfaceC1647q.getLayoutDirection());
    }

    @Override // y0.InterfaceC1769w
    public final int c(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return AbstractC0073f0.k(Q0(interfaceC1647q).d(interfaceC1647q.getLayoutDirection()).c());
    }

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        long j6;
        boolean z4;
        H0.s sVar;
        e Q02 = Q0(interfaceC1618L);
        T0.k layoutDirection = interfaceC1618L.getLayoutDirection();
        if (Q02.f2063g > 1) {
            b bVar = Q02.f2069m;
            J j7 = Q02.f2058b;
            T0.b bVar2 = Q02.f2065i;
            C3.l.c(bVar2);
            b B4 = m4.d.B(bVar, layoutDirection, j7, bVar2, Q02.f2059c);
            Q02.f2069m = B4;
            j6 = B4.a(j5, Q02.f2063g);
        } else {
            j6 = j5;
        }
        C0200a c0200a = Q02.f2066j;
        if (c0200a == null || (sVar = Q02.f2070n) == null || sVar.b() || layoutDirection != Q02.f2071o || (!T0.a.b(j6, Q02.f2072p) && (T0.a.h(j6) != T0.a.h(Q02.f2072p) || T0.a.g(j6) < c0200a.b() || c0200a.f2858d.f3085d))) {
            C0200a b5 = Q02.b(j6, layoutDirection);
            Q02.f2072p = j6;
            long K4 = J2.a.K(j6, q0.c.d(AbstractC0073f0.k(b5.d()), AbstractC0073f0.k(b5.b())));
            Q02.f2068l = K4;
            Q02.f2067k = !q0.c.q(Q02.f2060d, 3) && (((float) ((int) (K4 >> 32))) < b5.d() || ((float) ((int) (K4 & 4294967295L))) < b5.b());
            Q02.f2066j = b5;
            z4 = true;
        } else {
            if (!T0.a.b(j6, Q02.f2072p)) {
                C0200a c0200a2 = Q02.f2066j;
                C3.l.c(c0200a2);
                long K5 = J2.a.K(j6, q0.c.d(AbstractC0073f0.k(Math.min(c0200a2.f2855a.f6390v.b(), c0200a2.d())), AbstractC0073f0.k(c0200a2.b())));
                Q02.f2068l = K5;
                Q02.f2067k = !q0.c.q(Q02.f2060d, 3) && (((float) ((int) (K5 >> 32))) < c0200a2.d() || ((float) ((int) (K5 & 4294967295L))) < c0200a2.b());
                Q02.f2072p = j6;
            }
            z4 = false;
        }
        H0.s sVar2 = Q02.f2070n;
        if (sVar2 != null) {
            sVar2.b();
        }
        C0200a c0200a3 = Q02.f2066j;
        C3.l.c(c0200a3);
        long j8 = Q02.f2068l;
        if (z4) {
            AbstractC1753f.r(this, 2).d1();
            Map map = this.I;
            if (map == null) {
                map = new LinkedHashMap(2);
            }
            C1646p c1646p = AbstractC1633c.f16057a;
            z zVar = c0200a3.f2858d;
            map.put(c1646p, Integer.valueOf(Math.round(zVar.d(0))));
            map.put(AbstractC1633c.f16058b, Integer.valueOf(Math.round(zVar.d(zVar.f3088g - 1))));
            this.I = map;
        }
        int i5 = (int) (j8 >> 32);
        int i6 = (int) (j8 & 4294967295L);
        int min = Math.min(i5, 262142);
        int min2 = i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i5, 262142);
        int A4 = J2.a.A(min2 == Integer.MAX_VALUE ? min : min2);
        AbstractC1624S b6 = interfaceC1615I.b(J2.a.s(min, min2, Math.min(A4, i6), i6 != Integer.MAX_VALUE ? Math.min(A4, i6) : Integer.MAX_VALUE));
        Map map2 = this.I;
        C3.l.c(map2);
        return interfaceC1618L.l(i5, i6, map2, new P0(b6, 2));
    }

    @Override // y0.InterfaceC1769w
    public final int f(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return Q0(interfaceC1647q).a(i5, interfaceC1647q.getLayoutDirection());
    }

    @Override // y0.InterfaceC1762o
    public final void g(F f5) {
        if (this.f7945z) {
            e Q02 = Q0(f5);
            C0200a c0200a = Q02.f2066j;
            if (c0200a == null) {
                throw new IllegalArgumentException(("no paragraph (layoutCache=" + this.f2108J + ", textSubstitution=" + this.f2110L + ')').toString());
            }
            r I = f5.f16988n.f9974o.I();
            boolean z4 = Q02.f2067k;
            if (z4) {
                long j5 = Q02.f2068l;
                I.n();
                I.i(0.0f, 0.0f, (int) (j5 >> 32), (int) (j5 & 4294967295L), 1);
            }
            try {
                C c5 = this.f2102B.f2850a;
                S0.j jVar = c5.f2816m;
                if (jVar == null) {
                    jVar = S0.j.f7075b;
                }
                S0.j jVar2 = jVar;
                Q q5 = c5.f2817n;
                if (q5 == null) {
                    q5 = Q.f9627d;
                }
                Q q6 = q5;
                AbstractC0812e abstractC0812e = c5.f2819p;
                if (abstractC0812e == null) {
                    abstractC0812e = C0814g.f9978a;
                }
                AbstractC0812e abstractC0812e2 = abstractC0812e;
                AbstractC0739p c6 = c5.f2804a.c();
                if (c6 != null) {
                    c0200a.g(I, c6, this.f2102B.f2850a.f2804a.a(), q6, jVar2, abstractC0812e2, 3);
                } else {
                    InterfaceC0744v interfaceC0744v = this.H;
                    long a5 = interfaceC0744v != null ? interfaceC0744v.a() : C0743u.f9687g;
                    if (a5 == 16) {
                        a5 = this.f2102B.b() != 16 ? this.f2102B.b() : C0743u.f9682b;
                    }
                    c0200a.f(I, a5, q6, jVar2, abstractC0812e2, 3);
                }
                if (z4) {
                    I.m();
                }
            } catch (Throwable th) {
                if (z4) {
                    I.m();
                }
                throw th;
            }
        }
    }

    @Override // y0.InterfaceC1769w
    public final int h(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return AbstractC0073f0.k(Q0(interfaceC1647q).d(interfaceC1647q.getLayoutDirection()).a());
    }
}
