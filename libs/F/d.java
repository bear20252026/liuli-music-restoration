package F;

import C.AbstractC0073f0;
import C3.l;
import H0.C0205f;
import H0.F;
import H0.G;
import H0.J;
import H0.n;
import H0.p;
import a.AbstractC0474a;
import java.util.List;
import p3.C1314v;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public C0205f f2041a;

    /* renamed from: b, reason: collision with root package name */
    public J f2042b;

    /* renamed from: c, reason: collision with root package name */
    public M0.d f2043c;

    /* renamed from: d, reason: collision with root package name */
    public int f2044d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2045e;

    /* renamed from: f, reason: collision with root package name */
    public int f2046f;

    /* renamed from: g, reason: collision with root package name */
    public int f2047g;

    /* renamed from: h, reason: collision with root package name */
    public List f2048h;

    /* renamed from: i, reason: collision with root package name */
    public b f2049i;

    /* renamed from: k, reason: collision with root package name */
    public T0.b f2051k;

    /* renamed from: l, reason: collision with root package name */
    public p f2052l;

    /* renamed from: m, reason: collision with root package name */
    public T0.k f2053m;

    /* renamed from: n, reason: collision with root package name */
    public G f2054n;

    /* renamed from: j, reason: collision with root package name */
    public long f2050j = a.f2029a;

    /* renamed from: o, reason: collision with root package name */
    public int f2055o = -1;

    /* renamed from: p, reason: collision with root package name */
    public int f2056p = -1;

    public d(C0205f c0205f, J j5, M0.d dVar, int i5, boolean z4, int i6, int i7, List list) {
        this.f2041a = c0205f;
        this.f2042b = j5;
        this.f2043c = dVar;
        this.f2044d = i5;
        this.f2045e = z4;
        this.f2046f = i6;
        this.f2047g = i7;
        this.f2048h = list;
    }

    public final int a(int i5, T0.k kVar) {
        int i6 = this.f2055o;
        int i7 = this.f2056p;
        if (i5 == i6 && i6 != -1) {
            return i7;
        }
        int k5 = AbstractC0073f0.k(b(J2.a.s(0, i5, 0, Integer.MAX_VALUE), kVar).f2900e);
        this.f2055o = i5;
        this.f2056p = k5;
        return k5;
    }

    public final n b(long j5, T0.k kVar) {
        p d5 = d(kVar);
        long n5 = android.support.v4.media.session.b.n(j5, this.f2045e, this.f2044d, d5.c());
        boolean z4 = this.f2045e;
        int i5 = this.f2044d;
        int i6 = this.f2046f;
        int i7 = 1;
        if (z4 || !q0.c.q(i5, 2)) {
            if (i6 < 1) {
                i6 = 1;
            }
            i7 = i6;
        }
        return new n(d5, n5, i7, q0.c.q(this.f2044d, 2));
    }

    public final void c(T0.b bVar) {
        long j5;
        T0.b bVar2 = this.f2051k;
        if (bVar != null) {
            int i5 = a.f2030b;
            j5 = a.a(bVar.a(), bVar.r());
        } else {
            j5 = a.f2029a;
        }
        if (bVar2 == null) {
            this.f2051k = bVar;
            this.f2050j = j5;
        } else if (bVar == null || this.f2050j != j5) {
            this.f2051k = bVar;
            this.f2050j = j5;
            this.f2052l = null;
            this.f2054n = null;
            this.f2056p = -1;
            this.f2055o = -1;
        }
    }

    public final p d(T0.k kVar) {
        p pVar = this.f2052l;
        if (pVar == null || kVar != this.f2053m || pVar.b()) {
            this.f2053m = kVar;
            C0205f c0205f = this.f2041a;
            J F4 = AbstractC0474a.F(this.f2042b, kVar);
            T0.b bVar = this.f2051k;
            l.c(bVar);
            M0.d dVar = this.f2043c;
            List list = this.f2048h;
            if (list == null) {
                list = C1314v.f13647n;
            }
            pVar = new p(c0205f, F4, list, bVar, dVar);
        }
        this.f2052l = pVar;
        return pVar;
    }

    public final G e(T0.k kVar, long j5, n nVar) {
        float min = Math.min(nVar.f2896a.c(), nVar.f2899d);
        C0205f c0205f = this.f2041a;
        J j6 = this.f2042b;
        List list = this.f2048h;
        if (list == null) {
            list = C1314v.f13647n;
        }
        int i5 = this.f2046f;
        boolean z4 = this.f2045e;
        int i6 = this.f2044d;
        T0.b bVar = this.f2051k;
        l.c(bVar);
        return new G(new F(c0205f, j6, list, i5, z4, i6, bVar, kVar, this.f2043c, j5), nVar, J2.a.K(j5, q0.c.d(AbstractC0073f0.k(min), AbstractC0073f0.k(nVar.f2900e))));
    }
}
