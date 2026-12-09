package g3;

import f.C0696a;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* loaded from: classes.dex */
public final class t implements w {

    /* renamed from: o, reason: collision with root package name */
    public static final t f9780o = new t(null);

    /* renamed from: p, reason: collision with root package name */
    public static final C0696a f9781p = new C0696a(t.class);

    /* renamed from: n, reason: collision with root package name */
    public final Object f9782n;

    public t(Object obj) {
        this.f9782n = obj;
    }

    @Override // g3.w
    public final void a(Runnable runnable, Executor executor) {
        m4.l.m(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e5) {
            f9781p.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e5);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z4) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f9782n;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f9782n + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j5, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f9782n;
    }
}
