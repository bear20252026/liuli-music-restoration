package F;

import C.AbstractC0073f0;
import F0.p;
import F0.s;
import F0.t;
import H0.AbstractC0206g;
import H0.AbstractC0211l;
import H0.C;
import H0.C0203d;
import H0.C0205f;
import H0.G;
import H0.J;
import Z.n;
import e4.AbstractC0691c;
import e4.l;
import f0.C0700d;
import g0.AbstractC0739p;
import g0.C0743u;
import g0.InterfaceC0744v;
import g0.Q;
import g0.r;
import i0.AbstractC0812e;
import i0.C0814g;
import java.util.List;
import java.util.Map;
import p3.C1314v;
import w0.InterfaceC1615I;
import w0.InterfaceC1647q;
import y0.AbstractC1753f;
import y0.F;
import y0.InterfaceC1762o;
import y0.InterfaceC1769w;
import y0.l0;

/* loaded from: classes.dex */
public final class h extends n implements InterfaceC1769w, InterfaceC1762o, l0 {

    /* renamed from: A, reason: collision with root package name */
    public C0205f f2081A;

    /* renamed from: B, reason: collision with root package name */
    public J f2082B;

    /* renamed from: C, reason: collision with root package name */
    public M0.d f2083C;

    /* renamed from: D, reason: collision with root package name */
    public B3.c f2084D;

    /* renamed from: E, reason: collision with root package name */
    public int f2085E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f2086F;

    /* renamed from: G, reason: collision with root package name */
    public int f2087G;
    public int H;
    public List I;

    /* renamed from: J, reason: collision with root package name */
    public B3.c f2088J;

    /* renamed from: K, reason: collision with root package name */
    public InterfaceC0744v f2089K;

    /* renamed from: L, reason: collision with root package name */
    public B3.c f2090L;

    /* renamed from: M, reason: collision with root package name */
    public Map f2091M;

    /* renamed from: N, reason: collision with root package name */
    public d f2092N;

    /* renamed from: O, reason: collision with root package name */
    public g f2093O;

    /* renamed from: P, reason: collision with root package name */
    public f f2094P;

    @Override // y0.l0
    public final void C(F0.i iVar) {
        g gVar = this.f2093O;
        if (gVar == null) {
            gVar = new g(this, 0);
            this.f2093O = gVar;
        }
        C0205f c0205f = this.f2081A;
        I3.d[] dVarArr = s.f2218a;
        iVar.e(p.f2209u, l.G(c0205f));
        f fVar = this.f2094P;
        if (fVar != null) {
            C0205f c0205f2 = fVar.f2076b;
            t tVar = p.f2210v;
            I3.d[] dVarArr2 = s.f2218a;
            I3.d dVar = dVarArr2[14];
            tVar.a(iVar, c0205f2);
            boolean z4 = fVar.f2077c;
            t tVar2 = p.f2211w;
            I3.d dVar2 = dVarArr2[15];
            tVar2.a(iVar, Boolean.valueOf(z4));
        }
        iVar.e(F0.h.f2136j, new F0.a(null, new g(this, 1)));
        iVar.e(F0.h.f2137k, new F0.a(null, new g(this, 2)));
        iVar.e(F0.h.f2138l, new F0.a(null, new A.b(9, this)));
        s.c(iVar, gVar);
    }

    public final void P0(boolean z4, boolean z5, boolean z6, boolean z7) {
        if (z5 || z6 || z7) {
            d Q02 = Q0();
            C0205f c0205f = this.f2081A;
            J j5 = this.f2082B;
            M0.d dVar = this.f2083C;
            int i5 = this.f2085E;
            boolean z8 = this.f2086F;
            int i6 = this.f2087G;
            int i7 = this.H;
            List list = this.I;
            Q02.f2041a = c0205f;
            Q02.f2042b = j5;
            Q02.f2043c = dVar;
            Q02.f2044d = i5;
            Q02.f2045e = z8;
            Q02.f2046f = i6;
            Q02.f2047g = i7;
            Q02.f2048h = list;
            Q02.f2052l = null;
            Q02.f2054n = null;
            Q02.f2056p = -1;
            Q02.f2055o = -1;
        }
        if (this.f7945z) {
            if (z5 || (z4 && this.f2093O != null)) {
                AbstractC1753f.o(this);
            }
            if (z5 || z6 || z7) {
                AbstractC1753f.n(this);
                AbstractC1753f.m(this);
            }
            if (z4) {
                AbstractC1753f.m(this);
            }
        }
    }

    public final d Q0() {
        if (this.f2092N == null) {
            this.f2092N = new d(this.f2081A, this.f2082B, this.f2083C, this.f2085E, this.f2086F, this.f2087G, this.H, this.I);
        }
        d dVar = this.f2092N;
        C3.l.c(dVar);
        return dVar;
    }

    public final d R0(T0.b bVar) {
        d dVar;
        f fVar = this.f2094P;
        if (fVar != null && fVar.f2077c && (dVar = fVar.f2078d) != null) {
            dVar.c(bVar);
            return dVar;
        }
        d Q02 = Q0();
        Q02.c(bVar);
        return Q02;
    }

    public final boolean S0(B3.c cVar, B3.c cVar2) {
        boolean z4;
        if (this.f2084D != cVar) {
            this.f2084D = cVar;
            z4 = true;
        } else {
            z4 = false;
        }
        if (this.f2088J != null) {
            this.f2088J = null;
            z4 = true;
        }
        if (!C3.l.a(null, null)) {
            z4 = true;
        }
        if (this.f2090L == cVar2) {
            return z4;
        }
        this.f2090L = cVar2;
        return true;
    }

    public final boolean T0(J j5, int i5, int i6, boolean z4, M0.d dVar, int i7) {
        boolean z5 = !this.f2082B.c(j5);
        this.f2082B = j5;
        if (!C3.l.a(this.I, null)) {
            this.I = null;
            z5 = true;
        }
        if (this.H != i5) {
            this.H = i5;
            z5 = true;
        }
        if (this.f2087G != i6) {
            this.f2087G = i6;
            z5 = true;
        }
        if (this.f2086F != z4) {
            this.f2086F = z4;
            z5 = true;
        }
        if (!C3.l.a(this.f2083C, dVar)) {
            this.f2083C = dVar;
            z5 = true;
        }
        if (q0.c.q(this.f2085E, i7)) {
            return z5;
        }
        this.f2085E = i7;
        return true;
    }

    public final boolean U0(C0205f c0205f) {
        boolean z4 = true;
        boolean z5 = !C3.l.a(this.f2081A.f2873a, c0205f.f2873a);
        boolean z6 = !this.f2081A.a().equals(c0205f.a());
        List list = this.f2081A.f2875c;
        List list2 = C1314v.f13647n;
        if (list == null) {
            list = list2;
        }
        List list3 = c0205f.f2875c;
        if (list3 != null) {
            list2 = list3;
        }
        boolean z7 = !list.equals(list2);
        boolean z8 = !C3.l.a(this.f2081A.f2876d, c0205f.f2876d);
        if (!z5 && !z6 && !z7 && !z8) {
            z4 = false;
        }
        if (z4) {
            this.f2081A = c0205f;
        }
        if (z5) {
            this.f2094P = null;
        }
        return z4;
    }

    @Override // y0.InterfaceC1769w
    public final int b(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return R0(interfaceC1647q).a(i5, interfaceC1647q.getLayoutDirection());
    }

    @Override // y0.InterfaceC1769w
    public final int c(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return AbstractC0073f0.k(R0(interfaceC1647q).d(interfaceC1647q.getLayoutDirection()).c());
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0122  */
    @Override // y0.InterfaceC1769w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final w0.InterfaceC1617K e(w0.InterfaceC1618L r8, w0.InterfaceC1615I r9, long r10) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F.h.e(w0.L, w0.I, long):w0.K");
    }

    @Override // y0.InterfaceC1769w
    public final int f(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return R0(interfaceC1647q).a(i5, interfaceC1647q.getLayoutDirection());
    }

    @Override // y0.InterfaceC1762o
    public final void g(F f5) {
        if (this.f7945z) {
            r I = f5.f16988n.f9974o.I();
            G g5 = R0(f5).f2054n;
            if (g5 == null) {
                throw new IllegalStateException("You must call layoutWithConstraints first");
            }
            long j5 = g5.f2838c;
            float f6 = (int) (j5 >> 32);
            H0.n nVar = g5.f2837b;
            boolean z4 = ((f6 > nVar.f2899d ? 1 : (f6 == nVar.f2899d ? 0 : -1)) < 0 || nVar.f2898c || (((float) ((int) (j5 & 4294967295L))) > nVar.f2900e ? 1 : (((float) ((int) (j5 & 4294967295L))) == nVar.f2900e ? 0 : -1)) < 0) && !q0.c.q(this.f2085E, 3);
            if (z4) {
                C0700d f7 = e3.f.f(0L, AbstractC0691c.i((int) (j5 >> 32), (int) (j5 & 4294967295L)));
                I.n();
                r.v(I, f7);
            }
            try {
                C c5 = this.f2082B.f2850a;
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
                H0.n nVar2 = g5.f2837b;
                if (c6 != null) {
                    H0.n.h(nVar2, I, c6, this.f2082B.f2850a.f2804a.a(), q6, jVar2, abstractC0812e2);
                } else {
                    InterfaceC0744v interfaceC0744v = this.f2089K;
                    long a5 = interfaceC0744v != null ? interfaceC0744v.a() : C0743u.f9687g;
                    if (a5 == 16) {
                        a5 = this.f2082B.b() != 16 ? this.f2082B.b() : C0743u.f9682b;
                    }
                    H0.n.g(nVar2, I, a5, q6, jVar2, abstractC0812e2);
                }
                if (z4) {
                    I.m();
                }
                f fVar = this.f2094P;
                if (fVar == null || !fVar.f2077c) {
                    C0205f c0205f = this.f2081A;
                    int length = c0205f.f2873a.length();
                    List list = c0205f.f2876d;
                    if (list != null) {
                        int size = list.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            C0203d c0203d = (C0203d) list.get(i5);
                            if ((c0203d.f2869a instanceof AbstractC0211l) && AbstractC0206g.c(0, length, c0203d.f2870b, c0203d.f2871c)) {
                                break;
                            }
                        }
                    }
                }
                List list2 = this.I;
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                f5.b();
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
        return AbstractC0073f0.k(R0(interfaceC1647q).d(interfaceC1647q.getLayoutDirection()).a());
    }

    @Override // y0.l0
    public final boolean n0() {
        return true;
    }
}
