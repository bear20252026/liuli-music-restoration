package F;

import C.AbstractC0073f0;
import C3.l;
import H0.C0200a;
import H0.J;
import H0.s;
import a.AbstractC0474a;
import p3.C1314v;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public String f2057a;

    /* renamed from: b, reason: collision with root package name */
    public J f2058b;

    /* renamed from: c, reason: collision with root package name */
    public M0.d f2059c;

    /* renamed from: d, reason: collision with root package name */
    public int f2060d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2061e;

    /* renamed from: f, reason: collision with root package name */
    public int f2062f;

    /* renamed from: g, reason: collision with root package name */
    public int f2063g;

    /* renamed from: i, reason: collision with root package name */
    public T0.b f2065i;

    /* renamed from: j, reason: collision with root package name */
    public C0200a f2066j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f2067k;

    /* renamed from: m, reason: collision with root package name */
    public b f2069m;

    /* renamed from: n, reason: collision with root package name */
    public s f2070n;

    /* renamed from: o, reason: collision with root package name */
    public T0.k f2071o;

    /* renamed from: h, reason: collision with root package name */
    public long f2064h = a.f2029a;

    /* renamed from: l, reason: collision with root package name */
    public long f2068l = q0.c.d(0, 0);

    /* renamed from: p, reason: collision with root package name */
    public long f2072p = J2.a.O(0, 0, 0, 0);

    /* renamed from: q, reason: collision with root package name */
    public int f2073q = -1;

    /* renamed from: r, reason: collision with root package name */
    public int f2074r = -1;

    public e(String str, J j5, M0.d dVar, int i5, boolean z4, int i6, int i7) {
        this.f2057a = str;
        this.f2058b = j5;
        this.f2059c = dVar;
        this.f2060d = i5;
        this.f2061e = z4;
        this.f2062f = i6;
        this.f2063g = i7;
    }

    public final int a(int i5, T0.k kVar) {
        int i6 = this.f2073q;
        int i7 = this.f2074r;
        if (i5 == i6 && i6 != -1) {
            return i7;
        }
        int k5 = AbstractC0073f0.k(b(J2.a.s(0, i5, 0, Integer.MAX_VALUE), kVar).b());
        this.f2073q = i5;
        this.f2074r = k5;
        return k5;
    }

    public final C0200a b(long j5, T0.k kVar) {
        int i5;
        s d5 = d(kVar);
        long n5 = android.support.v4.media.session.b.n(j5, this.f2061e, this.f2060d, d5.c());
        boolean z4 = this.f2061e;
        int i6 = this.f2060d;
        int i7 = this.f2062f;
        if (z4 || !q0.c.q(i6, 2)) {
            if (i7 < 1) {
                i7 = 1;
            }
            i5 = i7;
        } else {
            i5 = 1;
        }
        return new C0200a((P0.d) d5, i5, q0.c.q(this.f2060d, 2), n5);
    }

    public final void c(T0.b bVar) {
        long j5;
        T0.b bVar2 = this.f2065i;
        if (bVar != null) {
            int i5 = a.f2030b;
            j5 = a.a(bVar.a(), bVar.r());
        } else {
            j5 = a.f2029a;
        }
        if (bVar2 == null) {
            this.f2065i = bVar;
            this.f2064h = j5;
            return;
        }
        if (bVar == null || this.f2064h != j5) {
            this.f2065i = bVar;
            this.f2064h = j5;
            this.f2066j = null;
            this.f2070n = null;
            this.f2071o = null;
            this.f2073q = -1;
            this.f2074r = -1;
            this.f2072p = J2.a.O(0, 0, 0, 0);
            this.f2068l = q0.c.d(0, 0);
            this.f2067k = false;
        }
    }

    public final s d(T0.k kVar) {
        s sVar = this.f2070n;
        if (sVar == null || kVar != this.f2071o || sVar.b()) {
            this.f2071o = kVar;
            String str = this.f2057a;
            J F4 = AbstractC0474a.F(this.f2058b, kVar);
            T0.b bVar = this.f2065i;
            l.c(bVar);
            M0.d dVar = this.f2059c;
            C1314v c1314v = C1314v.f13647n;
            sVar = new P0.d(str, F4, c1314v, c1314v, dVar, bVar);
        }
        this.f2070n = sVar;
        return sVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.f2066j != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        long j5 = this.f2064h;
        int i5 = a.f2030b;
        sb.append((Object) ("InlineDensity(density=" + Float.intBitsToFloat((int) (j5 >> 32)) + ", fontScale=" + Float.intBitsToFloat((int) (j5 & 4294967295L)) + ')'));
        sb.append(')');
        return sb.toString();
    }
}
