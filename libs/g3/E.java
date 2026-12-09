package g3;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public final class E extends n implements RunnableFuture, h {

    /* renamed from: u, reason: collision with root package name */
    public volatile D f9741u;

    public E(Callable callable) {
        this.f9741u = new D(this, callable);
    }

    @Override // g3.n
    public final void c() {
        D d5;
        Object obj = this.f9772n;
        if ((obj instanceof C0753a) && ((C0753a) obj).f9744a && (d5 = this.f9741u) != null) {
            v vVar = D.f9738q;
            v vVar2 = D.f9737p;
            Runnable runnable = (Runnable) d5.get();
            if (runnable instanceof Thread) {
                u uVar = new u(d5);
                u.a(uVar, Thread.currentThread());
                if (d5.compareAndSet(runnable, uVar)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) d5.getAndSet(vVar2)) == vVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    }
                }
            }
        }
        this.f9741u = null;
    }

    @Override // g3.n, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f9772n instanceof C0753a;
    }

    @Override // g3.n
    public final String j() {
        D d5 = this.f9741u;
        if (d5 == null) {
            return super.j();
        }
        return "task=[" + d5 + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        D d5 = this.f9741u;
        if (d5 != null) {
            d5.run();
        }
        this.f9741u = null;
    }
}
