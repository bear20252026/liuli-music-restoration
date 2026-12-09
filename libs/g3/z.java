package g3;

import c3.AbstractC0614r;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class z extends AbstractC0614r implements ScheduledFuture, w, Future {

    /* renamed from: o, reason: collision with root package name */
    public final w f9786o;

    /* renamed from: p, reason: collision with root package name */
    public final ScheduledFuture f9787p;

    public z(n nVar, ScheduledFuture scheduledFuture) {
        super(2);
        this.f9786o = nVar;
        this.f9787p = scheduledFuture;
    }

    @Override // g3.w
    public final void a(Runnable runnable, Executor executor) {
        this.f9786o.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z4) {
        boolean y2 = y(z4);
        if (y2) {
            this.f9787p.cancel(z4);
        }
        return y2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f9787p.compareTo(delayed);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f9786o.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f9787p.getDelay(timeUnit);
    }

    @Override // c3.AbstractC0614r
    public final Object i() {
        return this.f9786o;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f9786o.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f9786o.isDone();
    }

    public final boolean y(boolean z4) {
        return this.f9786o.cancel(z4);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j5, TimeUnit timeUnit) {
        return this.f9786o.get(j5, timeUnit);
    }
}
