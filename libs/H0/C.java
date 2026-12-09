package H0;

import f1.AbstractC0703a;
import g0.AbstractC0739p;
import g0.C0743u;
import g0.Q;
import i0.AbstractC0812e;

/* loaded from: classes.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public final S0.m f2804a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2805b;

    /* renamed from: c, reason: collision with root package name */
    public final M0.k f2806c;

    /* renamed from: d, reason: collision with root package name */
    public final M0.i f2807d;

    /* renamed from: e, reason: collision with root package name */
    public final M0.j f2808e;

    /* renamed from: f, reason: collision with root package name */
    public final M0.q f2809f;

    /* renamed from: g, reason: collision with root package name */
    public final String f2810g;

    /* renamed from: h, reason: collision with root package name */
    public final long f2811h;

    /* renamed from: i, reason: collision with root package name */
    public final S0.a f2812i;

    /* renamed from: j, reason: collision with root package name */
    public final S0.n f2813j;

    /* renamed from: k, reason: collision with root package name */
    public final O0.b f2814k;

    /* renamed from: l, reason: collision with root package name */
    public final long f2815l;

    /* renamed from: m, reason: collision with root package name */
    public final S0.j f2816m;

    /* renamed from: n, reason: collision with root package name */
    public final Q f2817n;

    /* renamed from: o, reason: collision with root package name */
    public final w f2818o;

    /* renamed from: p, reason: collision with root package name */
    public final AbstractC0812e f2819p;

    public C(long j5, long j6, M0.k kVar, M0.i iVar, M0.j jVar, M0.q qVar, String str, long j7, S0.a aVar, S0.n nVar, O0.b bVar, long j8, S0.j jVar2, Q q5, w wVar, AbstractC0812e abstractC0812e) {
        this(j5 != 16 ? new S0.c(j5) : S0.l.f7080a, j6, kVar, iVar, jVar, qVar, str, j7, aVar, nVar, bVar, j8, jVar2, q5, wVar, abstractC0812e);
    }

    public final boolean a(C c5) {
        if (this == c5) {
            return true;
        }
        return T0.m.a(this.f2805b, c5.f2805b) && C3.l.a(this.f2806c, c5.f2806c) && C3.l.a(this.f2807d, c5.f2807d) && C3.l.a(this.f2808e, c5.f2808e) && C3.l.a(this.f2809f, c5.f2809f) && C3.l.a(this.f2810g, c5.f2810g) && T0.m.a(this.f2811h, c5.f2811h) && C3.l.a(this.f2812i, c5.f2812i) && C3.l.a(this.f2813j, c5.f2813j) && C3.l.a(this.f2814k, c5.f2814k) && C0743u.d(this.f2815l, c5.f2815l) && C3.l.a(this.f2818o, c5.f2818o);
    }

    public final boolean b(C c5) {
        return C3.l.a(this.f2804a, c5.f2804a) && C3.l.a(this.f2816m, c5.f2816m) && C3.l.a(this.f2817n, c5.f2817n) && C3.l.a(this.f2819p, c5.f2819p);
    }

    public final C c(C c5) {
        if (c5 == null) {
            return this;
        }
        S0.m mVar = c5.f2804a;
        return D.a(this, mVar.b(), mVar.c(), mVar.a(), c5.f2805b, c5.f2806c, c5.f2807d, c5.f2808e, c5.f2809f, c5.f2810g, c5.f2811h, c5.f2812i, c5.f2813j, c5.f2814k, c5.f2815l, c5.f2816m, c5.f2817n, c5.f2818o, c5.f2819p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c5 = (C) obj;
        return a(c5) && b(c5);
    }

    public final int hashCode() {
        S0.m mVar = this.f2804a;
        long b5 = mVar.b();
        int i5 = C0743u.f9688h;
        int hashCode = Long.hashCode(b5) * 31;
        AbstractC0739p c5 = mVar.c();
        int hashCode2 = (Float.hashCode(mVar.a()) + ((hashCode + (c5 != null ? c5.hashCode() : 0)) * 31)) * 31;
        T0.n[] nVarArr = T0.m.f7209b;
        int b6 = AbstractC0703a.b(hashCode2, 31, this.f2805b);
        M0.k kVar = this.f2806c;
        int i6 = (b6 + (kVar != null ? kVar.f5266n : 0)) * 31;
        M0.i iVar = this.f2807d;
        int hashCode3 = (i6 + (iVar != null ? Integer.hashCode(iVar.f5256a) : 0)) * 31;
        M0.j jVar = this.f2808e;
        int hashCode4 = (hashCode3 + (jVar != null ? Integer.hashCode(jVar.f5257a) : 0)) * 31;
        M0.q qVar = this.f2809f;
        int hashCode5 = (hashCode4 + (qVar != null ? qVar.hashCode() : 0)) * 31;
        String str = this.f2810g;
        int b7 = AbstractC0703a.b((hashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f2811h);
        S0.a aVar = this.f2812i;
        int hashCode6 = (b7 + (aVar != null ? Float.hashCode(aVar.f7058a) : 0)) * 31;
        S0.n nVar = this.f2813j;
        int hashCode7 = (hashCode6 + (nVar != null ? nVar.hashCode() : 0)) * 31;
        O0.b bVar = this.f2814k;
        int b8 = AbstractC0703a.b((hashCode7 + (bVar != null ? bVar.f6185n.hashCode() : 0)) * 31, 31, this.f2815l);
        S0.j jVar2 = this.f2816m;
        int i7 = (b8 + (jVar2 != null ? jVar2.f7078a : 0)) * 31;
        Q q5 = this.f2817n;
        int hashCode8 = (i7 + (q5 != null ? q5.hashCode() : 0)) * 31;
        w wVar = this.f2818o;
        int hashCode9 = (hashCode8 + (wVar != null ? wVar.hashCode() : 0)) * 31;
        AbstractC0812e abstractC0812e = this.f2819p;
        return hashCode9 + (abstractC0812e != null ? abstractC0812e.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        S0.m mVar = this.f2804a;
        sb.append((Object) C0743u.j(mVar.b()));
        sb.append(", brush=");
        sb.append(mVar.c());
        sb.append(", alpha=");
        sb.append(mVar.a());
        sb.append(", fontSize=");
        sb.append((Object) T0.m.d(this.f2805b));
        sb.append(", fontWeight=");
        sb.append(this.f2806c);
        sb.append(", fontStyle=");
        sb.append(this.f2807d);
        sb.append(", fontSynthesis=");
        sb.append(this.f2808e);
        sb.append(", fontFamily=");
        sb.append(this.f2809f);
        sb.append(", fontFeatureSettings=");
        sb.append(this.f2810g);
        sb.append(", letterSpacing=");
        sb.append((Object) T0.m.d(this.f2811h));
        sb.append(", baselineShift=");
        sb.append(this.f2812i);
        sb.append(", textGeometricTransform=");
        sb.append(this.f2813j);
        sb.append(", localeList=");
        sb.append(this.f2814k);
        sb.append(", background=");
        AbstractC0703a.n(this.f2815l, ", textDecoration=", sb);
        sb.append(this.f2816m);
        sb.append(", shadow=");
        sb.append(this.f2817n);
        sb.append(", platformStyle=");
        sb.append(this.f2818o);
        sb.append(", drawStyle=");
        sb.append(this.f2819p);
        sb.append(')');
        return sb.toString();
    }

    public C(S0.m mVar, long j5, M0.k kVar, M0.i iVar, M0.j jVar, M0.q qVar, String str, long j6, S0.a aVar, S0.n nVar, O0.b bVar, long j7, S0.j jVar2, Q q5, w wVar, AbstractC0812e abstractC0812e) {
        this.f2804a = mVar;
        this.f2805b = j5;
        this.f2806c = kVar;
        this.f2807d = iVar;
        this.f2808e = jVar;
        this.f2809f = qVar;
        this.f2810g = str;
        this.f2811h = j6;
        this.f2812i = aVar;
        this.f2813j = nVar;
        this.f2814k = bVar;
        this.f2815l = j7;
        this.f2816m = jVar2;
        this.f2817n = q5;
        this.f2818o = wVar;
        this.f2819p = abstractC0812e;
    }

    public C(long j5, long j6, M0.k kVar, M0.i iVar, M0.j jVar, M0.q qVar, String str, long j7, S0.a aVar, S0.n nVar, O0.b bVar, long j8, S0.j jVar2, Q q5, int i5) {
        this((i5 & 1) != 0 ? C0743u.f9687g : j5, (i5 & 2) != 0 ? T0.m.f7210c : j6, (i5 & 4) != 0 ? null : kVar, (i5 & 8) != 0 ? null : iVar, (i5 & 16) != 0 ? null : jVar, (i5 & 32) != 0 ? null : qVar, (i5 & 64) != 0 ? null : str, (i5 & 128) != 0 ? T0.m.f7210c : j7, (i5 & 256) != 0 ? null : aVar, (i5 & 512) != 0 ? null : nVar, (i5 & 1024) != 0 ? null : bVar, (i5 & 2048) != 0 ? C0743u.f9687g : j8, (i5 & 4096) != 0 ? null : jVar2, (i5 & 8192) != 0 ? null : q5, (w) null, (AbstractC0812e) null);
    }
}
