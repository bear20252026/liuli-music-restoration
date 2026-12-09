package H0;

import f1.AbstractC0703a;
import g0.C0743u;
import g0.Q;
import i0.AbstractC0812e;

/* loaded from: classes.dex */
public final class J {

    /* renamed from: d, reason: collision with root package name */
    public static final J f2849d = new J(0, 0, null, 0, 0, 0, 16777215);

    /* renamed from: a, reason: collision with root package name */
    public final C f2850a;

    /* renamed from: b, reason: collision with root package name */
    public final t f2851b;

    /* renamed from: c, reason: collision with root package name */
    public final x f2852c;

    public J(C c5, t tVar, x xVar) {
        this.f2850a = c5;
        this.f2851b = tVar;
        this.f2852c = xVar;
    }

    public static J a(J j5, long j6, long j7, M0.k kVar, M0.q qVar, long j8, long j9, x xVar, S0.g gVar, int i5) {
        long j10;
        long j11;
        S0.m cVar;
        long b5 = (i5 & 1) != 0 ? j5.f2850a.f2804a.b() : j6;
        long j12 = (i5 & 2) != 0 ? j5.f2850a.f2805b : j7;
        M0.k kVar2 = (i5 & 4) != 0 ? j5.f2850a.f2806c : kVar;
        C c5 = j5.f2850a;
        M0.i iVar = c5.f2807d;
        M0.j jVar = c5.f2808e;
        M0.q qVar2 = (i5 & 32) != 0 ? c5.f2809f : qVar;
        String str = c5.f2810g;
        long j13 = (i5 & 128) != 0 ? c5.f2811h : j8;
        S0.a aVar = c5.f2812i;
        S0.n nVar = c5.f2813j;
        O0.b bVar = c5.f2814k;
        long j14 = j13;
        long j15 = c5.f2815l;
        S0.j jVar2 = c5.f2816m;
        Q q5 = c5.f2817n;
        AbstractC0812e abstractC0812e = c5.f2819p;
        t tVar = j5.f2851b;
        int i6 = tVar.f2921a;
        int i7 = tVar.f2922b;
        if ((i5 & 131072) != 0) {
            j10 = j15;
            j11 = tVar.f2923c;
        } else {
            j10 = j15;
            j11 = j9;
        }
        S0.o oVar = tVar.f2924d;
        x xVar2 = (524288 & i5) != 0 ? j5.f2852c : xVar;
        S0.g gVar2 = (i5 & 1048576) != 0 ? tVar.f2926f : gVar;
        int i8 = tVar.f2927g;
        S0.g gVar3 = gVar2;
        int i9 = tVar.f2928h;
        S0.p pVar = tVar.f2929i;
        if (C0743u.d(b5, c5.f2804a.b())) {
            cVar = c5.f2804a;
        } else {
            cVar = b5 != 16 ? new S0.c(b5) : S0.l.f7080a;
        }
        return new J(new C(cVar, j12, kVar2, iVar, jVar, qVar2, str, j14, aVar, nVar, bVar, j10, jVar2, q5, xVar2 != null ? xVar2.f2936a : null, abstractC0812e), new t(i6, i7, j11, oVar, xVar2 != null ? xVar2.f2937b : null, gVar3, i8, i9, pVar), xVar2);
    }

    public static J e(J j5, long j6, long j7, M0.k kVar, M0.i iVar, M0.q qVar, long j8, S0.j jVar, int i5, long j9, int i6) {
        long j10 = (i6 & 2) != 0 ? T0.m.f7210c : j7;
        M0.k kVar2 = (i6 & 4) != 0 ? null : kVar;
        M0.i iVar2 = (i6 & 8) != 0 ? null : iVar;
        M0.q qVar2 = (i6 & 32) != 0 ? null : qVar;
        long j11 = (i6 & 128) != 0 ? T0.m.f7210c : j8;
        long j12 = C0743u.f9687g;
        S0.j jVar2 = (i6 & 4096) != 0 ? null : jVar;
        int i7 = (32768 & i6) != 0 ? Integer.MIN_VALUE : i5;
        long j13 = (i6 & 131072) != 0 ? T0.m.f7210c : j9;
        C a5 = D.a(j5.f2850a, j6, null, Float.NaN, j10, kVar2, iVar2, null, qVar2, null, j11, null, null, null, j12, jVar2, null, null, null);
        t a6 = u.a(j5.f2851b, i7, Integer.MIN_VALUE, j13, null, null, null, 0, Integer.MIN_VALUE, null);
        return (j5.f2850a == a5 && j5.f2851b == a6) ? j5 : new J(a5, a6);
    }

    public final long b() {
        return this.f2850a.f2804a.b();
    }

    public final boolean c(J j5) {
        if (this != j5) {
            if (!C3.l.a(this.f2851b, j5.f2851b) || !this.f2850a.a(j5.f2850a)) {
                return false;
            }
        }
        return true;
    }

    public final J d(J j5) {
        return (j5 == null || j5.equals(f2849d)) ? this : new J(this.f2850a.c(j5.f2850a), this.f2851b.a(j5.f2851b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j5 = (J) obj;
        return C3.l.a(this.f2850a, j5.f2850a) && C3.l.a(this.f2851b, j5.f2851b) && C3.l.a(this.f2852c, j5.f2852c);
    }

    public final int hashCode() {
        int hashCode = (this.f2851b.hashCode() + (this.f2850a.hashCode() * 31)) * 31;
        x xVar = this.f2852c;
        return hashCode + (xVar != null ? xVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) C0743u.j(b()));
        sb.append(", brush=");
        C c5 = this.f2850a;
        sb.append(c5.f2804a.c());
        sb.append(", alpha=");
        sb.append(c5.f2804a.a());
        sb.append(", fontSize=");
        sb.append((Object) T0.m.d(c5.f2805b));
        sb.append(", fontWeight=");
        sb.append(c5.f2806c);
        sb.append(", fontStyle=");
        sb.append(c5.f2807d);
        sb.append(", fontSynthesis=");
        sb.append(c5.f2808e);
        sb.append(", fontFamily=");
        sb.append(c5.f2809f);
        sb.append(", fontFeatureSettings=");
        sb.append(c5.f2810g);
        sb.append(", letterSpacing=");
        sb.append((Object) T0.m.d(c5.f2811h));
        sb.append(", baselineShift=");
        sb.append(c5.f2812i);
        sb.append(", textGeometricTransform=");
        sb.append(c5.f2813j);
        sb.append(", localeList=");
        sb.append(c5.f2814k);
        sb.append(", background=");
        AbstractC0703a.n(c5.f2815l, ", textDecoration=", sb);
        sb.append(c5.f2816m);
        sb.append(", shadow=");
        sb.append(c5.f2817n);
        sb.append(", drawStyle=");
        sb.append(c5.f2819p);
        sb.append(", textAlign=");
        t tVar = this.f2851b;
        sb.append((Object) S0.i.b(tVar.f2921a));
        sb.append(", textDirection=");
        sb.append((Object) S0.k.b(tVar.f2922b));
        sb.append(", lineHeight=");
        sb.append((Object) T0.m.d(tVar.f2923c));
        sb.append(", textIndent=");
        sb.append(tVar.f2924d);
        sb.append(", platformStyle=");
        sb.append(this.f2852c);
        sb.append(", lineHeightStyle=");
        sb.append(tVar.f2926f);
        sb.append(", lineBreak=");
        sb.append((Object) S0.e.a(tVar.f2927g));
        sb.append(", hyphens=");
        sb.append((Object) S0.d.b(tVar.f2928h));
        sb.append(", textMotion=");
        sb.append(tVar.f2929i);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public J(H0.C r4, H0.t r5) {
        /*
            r3 = this;
            H0.w r0 = r4.f2818o
            H0.v r1 = r5.f2925e
            if (r0 != 0) goto La
            if (r1 != 0) goto La
            r0 = 0
            goto L10
        La:
            H0.x r2 = new H0.x
            r2.<init>(r0, r1)
            r0 = r2
        L10:
            r3.<init>(r4, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.J.<init>(H0.C, H0.t):void");
    }

    public J(long j5, long j6, M0.k kVar, long j7, int i5, long j8, int i6) {
        this(new C((i6 & 1) != 0 ? C0743u.f9687g : j5, (i6 & 2) != 0 ? T0.m.f7210c : j6, (i6 & 4) != 0 ? null : kVar, (M0.i) null, (M0.j) null, (M0.q) null, (String) null, (i6 & 128) != 0 ? T0.m.f7210c : j7, (S0.a) null, (S0.n) null, (O0.b) null, C0743u.f9687g, (S0.j) null, (Q) null, (w) null, (AbstractC0812e) null), new t((32768 & i6) != 0 ? Integer.MIN_VALUE : i5, Integer.MIN_VALUE, (i6 & 131072) != 0 ? T0.m.f7210c : j8, null, null, null, 0, Integer.MIN_VALUE, null), null);
    }
}
