package g3;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class B extends y implements ScheduledExecutorService {

    /* renamed from: o, reason: collision with root package name */
    public final ScheduledExecutorService f9736o;

    public B(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.f9736o = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j5, TimeUnit timeUnit) {
        E e5 = new E(callable);
        return new z(e5, this.f9736o.schedule(e5, j5, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j5, long j6, TimeUnit timeUnit) {
        RunnableC0752A runnableC0752A = new RunnableC0752A(runnable);
        return new z(runnableC0752A, this.f9736o.scheduleAtFixedRate(runnableC0752A, j5, j6, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j5, long j6, TimeUnit timeUnit) {
        RunnableC0752A runnableC0752A = new RunnableC0752A(runnable);
        return new z(runnableC0752A, this.f9736o.scheduleWithFixedDelay(runnableC0752A, j5, j6, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j5, TimeUnit timeUnit) {
        E e5 = new E(Executors.callable(runnable, null));
        return new z(e5, this.f9736o.schedule(e5, j5, timeUnit));
    }
}
