package g3;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* loaded from: classes.dex */
public final class u extends AbstractOwnableSynchronizer implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final D f9783n;

    public u(D d5) {
        this.f9783n = d5;
    }

    public static void a(u uVar, Thread thread) {
        uVar.setExclusiveOwnerThread(thread);
    }

    @Override // java.lang.Runnable
    public final void run() {
    }

    public final String toString() {
        return this.f9783n.toString();
    }
}
