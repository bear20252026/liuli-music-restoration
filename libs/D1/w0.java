package D1;

import android.os.SystemClock;

/* loaded from: classes.dex */
public final class w0 implements Y {

    /* renamed from: n, reason: collision with root package name */
    public final x1.t f1743n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f1744o;

    /* renamed from: p, reason: collision with root package name */
    public long f1745p;

    /* renamed from: q, reason: collision with root package name */
    public long f1746q;

    /* renamed from: r, reason: collision with root package name */
    public u1.Q f1747r = u1.Q.f15089d;

    public w0(x1.t tVar) {
        this.f1743n = tVar;
    }

    public final void a(long j5) {
        this.f1745p = j5;
        if (this.f1744o) {
            this.f1743n.getClass();
            this.f1746q = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (this.f1744o) {
            return;
        }
        this.f1743n.getClass();
        this.f1746q = SystemClock.elapsedRealtime();
        this.f1744o = true;
    }

    @Override // D1.Y
    public final void d(u1.Q q5) {
        if (this.f1744o) {
            a(l());
        }
        this.f1747r = q5;
    }

    @Override // D1.Y
    public final u1.Q j() {
        return this.f1747r;
    }

    @Override // D1.Y
    public final long l() {
        long j5 = this.f1745p;
        if (!this.f1744o) {
            return j5;
        }
        this.f1743n.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f1746q;
        return j5 + (this.f1747r.f15092a == 1.0f ? x1.y.F(elapsedRealtime) : elapsedRealtime * r4.f15094c);
    }
}
