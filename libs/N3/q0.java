package N3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class q0 extends b0 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6089t = AtomicIntegerFieldUpdater.newUpdater(q0.class, "_state$volatile");
    private volatile /* synthetic */ int _state$volatile;

    /* renamed from: r, reason: collision with root package name */
    public final Thread f6090r = Thread.currentThread();

    /* renamed from: s, reason: collision with root package name */
    public H f6091s;

    public static void n(int i5) {
        throw new IllegalStateException(("Illegal state " + i5).toString());
    }

    @Override // N3.b0
    public final boolean k() {
        return true;
    }

    @Override // N3.b0
    public final void l(Throwable th) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i5;
        do {
            atomicIntegerFieldUpdater = f6089t;
            i5 = atomicIntegerFieldUpdater.get(this);
            if (i5 != 0) {
                if (i5 == 1 || i5 == 2 || i5 == 3) {
                    return;
                }
                n(i5);
                throw null;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, 2));
        this.f6090r.interrupt();
        atomicIntegerFieldUpdater.set(this, 3);
    }

    public final void m() {
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6089t;
            int i5 = atomicIntegerFieldUpdater.get(this);
            if (i5 != 0) {
                if (i5 != 2) {
                    if (i5 == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        n(i5);
                        throw null;
                    }
                }
            } else if (atomicIntegerFieldUpdater.compareAndSet(this, i5, 1)) {
                H h5 = this.f6091s;
                if (h5 != null) {
                    h5.a();
                    return;
                }
                return;
            }
        }
    }
}
