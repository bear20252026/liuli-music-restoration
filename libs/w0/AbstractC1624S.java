package w0;

/* renamed from: w0.S, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1624S {

    /* renamed from: n, reason: collision with root package name */
    public int f16034n;

    /* renamed from: o, reason: collision with root package name */
    public int f16035o;

    /* renamed from: p, reason: collision with root package name */
    public long f16036p = q0.c.d(0, 0);

    /* renamed from: q, reason: collision with root package name */
    public long f16037q = AbstractC1626U.f16042a;

    /* renamed from: r, reason: collision with root package name */
    public long f16038r = 0;

    public Object h() {
        return null;
    }

    public final int h0() {
        return (int) (this.f16036p >> 32);
    }

    public final void i0() {
        this.f16034n = m4.d.q((int) (this.f16036p >> 32), T0.a.j(this.f16037q), T0.a.h(this.f16037q));
        int q5 = m4.d.q((int) (this.f16036p & 4294967295L), T0.a.i(this.f16037q), T0.a.g(this.f16037q));
        this.f16035o = q5;
        int i5 = this.f16034n;
        long j5 = this.f16036p;
        this.f16038r = m4.l.a((i5 - ((int) (j5 >> 32))) / 2, (q5 - ((int) (j5 & 4294967295L))) / 2);
    }

    public abstract void k0(long j5, float f5, B3.c cVar);

    public final void n0(long j5) {
        if (T0.j.a(this.f16036p, j5)) {
            return;
        }
        this.f16036p = j5;
        i0();
    }

    public final void p0(long j5) {
        if (T0.a.b(this.f16037q, j5)) {
            return;
        }
        this.f16037q = j5;
        i0();
    }
}
