package g3;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public final class D extends AtomicReference implements Runnable {

    /* renamed from: p, reason: collision with root package name */
    public static final v f9737p = new v(0);

    /* renamed from: q, reason: collision with root package name */
    public static final v f9738q = new v(0);

    /* renamed from: n, reason: collision with root package name */
    public final Callable f9739n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ E f9740o;

    public D(E e5, Callable callable) {
        this.f9740o = e5;
        callable.getClass();
        this.f9739n = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        u uVar = null;
        boolean z4 = false;
        int i5 = 0;
        while (true) {
            boolean z5 = runnable instanceof u;
            v vVar = f9738q;
            if (!z5 && runnable != vVar) {
                break;
            }
            if (z5) {
                uVar = (u) runnable;
            }
            i5++;
            if (i5 <= 1000) {
                Thread.yield();
            } else if (runnable == vVar || compareAndSet(runnable, vVar)) {
                z4 = Thread.interrupted() || z4;
                LockSupport.park(uVar);
            }
            runnable = (Runnable) get();
        }
        if (z4) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread currentThread = Thread.currentThread();
        Object obj = null;
        if (compareAndSet(null, currentThread)) {
            E e5 = this.f9740o;
            boolean z4 = !e5.isDone();
            v vVar = f9737p;
            if (z4) {
                try {
                    obj = this.f9739n.call();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(currentThread, vVar)) {
                            a(currentThread);
                        }
                        if (z4) {
                            e5.m(th);
                            return;
                        }
                        return;
                    } finally {
                        if (!compareAndSet(currentThread, vVar)) {
                            a(currentThread);
                        }
                        if (z4) {
                            e5.l(null);
                        }
                    }
                }
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == f9737p) {
            str = "running=[DONE]";
        } else if (runnable instanceof u) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        return str + ", " + this.f9739n.toString();
    }
}
