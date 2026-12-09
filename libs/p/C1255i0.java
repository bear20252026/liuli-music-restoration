package p;

/* renamed from: p.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1255i0 implements D0 {

    /* renamed from: n, reason: collision with root package name */
    public final D0 f13399n;

    /* renamed from: o, reason: collision with root package name */
    public final long f13400o;

    public C1255i0(D0 d02, long j5) {
        this.f13399n = d02;
        this.f13400o = j5;
    }

    @Override // p.D0
    public final boolean b() {
        return this.f13399n.b();
    }

    @Override // p.D0
    public final long c(r rVar, r rVar2, r rVar3) {
        return this.f13399n.c(rVar, rVar2, rVar3) + this.f13400o;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1255i0)) {
            return false;
        }
        C1255i0 c1255i0 = (C1255i0) obj;
        return c1255i0.f13400o == this.f13400o && C3.l.a(c1255i0.f13399n, this.f13399n);
    }

    @Override // p.D0
    public final r f(long j5, r rVar, r rVar2, r rVar3) {
        long j6 = this.f13400o;
        return j5 < j6 ? rVar3 : this.f13399n.f(j5 - j6, rVar, rVar2, rVar3);
    }

    @Override // p.D0
    public final r g(long j5, r rVar, r rVar2, r rVar3) {
        long j6 = this.f13400o;
        return j5 < j6 ? rVar : this.f13399n.g(j5 - j6, rVar, rVar2, rVar3);
    }

    public final int hashCode() {
        return Long.hashCode(this.f13400o) + (this.f13399n.hashCode() * 31);
    }
}
