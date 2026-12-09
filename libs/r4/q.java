package r4;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class q extends J {

    /* renamed from: e, reason: collision with root package name */
    public J f14173e;

    public q(J j5) {
        C3.l.f(j5, "delegate");
        this.f14173e = j5;
    }

    @Override // r4.J
    public final J a() {
        return this.f14173e.a();
    }

    @Override // r4.J
    public final J b() {
        return this.f14173e.b();
    }

    @Override // r4.J
    public final long c() {
        return this.f14173e.c();
    }

    @Override // r4.J
    public final J d(long j5) {
        return this.f14173e.d(j5);
    }

    @Override // r4.J
    public final boolean e() {
        return this.f14173e.e();
    }

    @Override // r4.J
    public final void f() {
        this.f14173e.f();
    }

    @Override // r4.J
    public final J g(long j5, TimeUnit timeUnit) {
        C3.l.f(timeUnit, "unit");
        return this.f14173e.g(j5, timeUnit);
    }
}
