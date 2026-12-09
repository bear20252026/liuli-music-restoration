package H0;

import f1.AbstractC0703a;
import p.AbstractC1254i;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final int f2921a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2922b;

    /* renamed from: c, reason: collision with root package name */
    public final long f2923c;

    /* renamed from: d, reason: collision with root package name */
    public final S0.o f2924d;

    /* renamed from: e, reason: collision with root package name */
    public final v f2925e;

    /* renamed from: f, reason: collision with root package name */
    public final S0.g f2926f;

    /* renamed from: g, reason: collision with root package name */
    public final int f2927g;

    /* renamed from: h, reason: collision with root package name */
    public final int f2928h;

    /* renamed from: i, reason: collision with root package name */
    public final S0.p f2929i;

    public t(int i5, int i6, long j5, S0.o oVar, v vVar, S0.g gVar, int i7, int i8, S0.p pVar) {
        this.f2921a = i5;
        this.f2922b = i6;
        this.f2923c = j5;
        this.f2924d = oVar;
        this.f2925e = vVar;
        this.f2926f = gVar;
        this.f2927g = i7;
        this.f2928h = i8;
        this.f2929i = pVar;
        if (T0.m.a(j5, T0.m.f7210c) || T0.m.c(j5) >= 0.0f) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + T0.m.c(j5) + ')').toString());
    }

    public final t a(t tVar) {
        if (tVar == null) {
            return this;
        }
        return u.a(this, tVar.f2921a, tVar.f2922b, tVar.f2923c, tVar.f2924d, tVar.f2925e, tVar.f2926f, tVar.f2927g, tVar.f2928h, tVar.f2929i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return S0.i.a(this.f2921a, tVar.f2921a) && S0.k.a(this.f2922b, tVar.f2922b) && T0.m.a(this.f2923c, tVar.f2923c) && C3.l.a(this.f2924d, tVar.f2924d) && C3.l.a(this.f2925e, tVar.f2925e) && C3.l.a(this.f2926f, tVar.f2926f) && this.f2927g == tVar.f2927g && S0.d.a(this.f2928h, tVar.f2928h) && C3.l.a(this.f2929i, tVar.f2929i);
    }

    public final int hashCode() {
        int a5 = AbstractC1254i.a(this.f2922b, Integer.hashCode(this.f2921a) * 31, 31);
        T0.n[] nVarArr = T0.m.f7209b;
        int b5 = AbstractC0703a.b(a5, 31, this.f2923c);
        S0.o oVar = this.f2924d;
        int hashCode = (b5 + (oVar != null ? oVar.hashCode() : 0)) * 31;
        v vVar = this.f2925e;
        int hashCode2 = (hashCode + (vVar != null ? vVar.hashCode() : 0)) * 31;
        S0.g gVar = this.f2926f;
        int a6 = AbstractC1254i.a(this.f2928h, AbstractC1254i.a(this.f2927g, (hashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31, 31), 31);
        S0.p pVar = this.f2929i;
        return a6 + (pVar != null ? pVar.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) S0.i.b(this.f2921a)) + ", textDirection=" + ((Object) S0.k.b(this.f2922b)) + ", lineHeight=" + ((Object) T0.m.d(this.f2923c)) + ", textIndent=" + this.f2924d + ", platformStyle=" + this.f2925e + ", lineHeightStyle=" + this.f2926f + ", lineBreak=" + ((Object) S0.e.a(this.f2927g)) + ", hyphens=" + ((Object) S0.d.b(this.f2928h)) + ", textMotion=" + this.f2929i + ')';
    }
}
