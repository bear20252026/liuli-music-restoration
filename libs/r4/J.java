package r4;

import f1.AbstractC0703a;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class J {

    /* renamed from: d, reason: collision with root package name */
    public static final I f14128d = new Object();

    /* renamed from: a, reason: collision with root package name */
    public boolean f14129a;

    /* renamed from: b, reason: collision with root package name */
    public long f14130b;

    /* renamed from: c, reason: collision with root package name */
    public long f14131c;

    public J a() {
        this.f14129a = false;
        return this;
    }

    public J b() {
        this.f14131c = 0L;
        return this;
    }

    public long c() {
        if (this.f14129a) {
            return this.f14130b;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    public J d(long j5) {
        this.f14129a = true;
        this.f14130b = j5;
        return this;
    }

    public boolean e() {
        return this.f14129a;
    }

    public void f() {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f14129a && this.f14130b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public J g(long j5, TimeUnit timeUnit) {
        C3.l.f(timeUnit, "unit");
        if (j5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.f(j5, "timeout < 0: ").toString());
        }
        this.f14131c = timeUnit.toNanos(j5);
        return this;
    }
}
