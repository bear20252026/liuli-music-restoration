package r4;

import java.util.concurrent.locks.ReentrantLock;

/* renamed from: r4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1386b extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ReentrantLock reentrantLock;
        C1389e p4;
        while (true) {
            try {
                ReentrantLock reentrantLock2 = C1389e.f14143h;
                reentrantLock = C1389e.f14143h;
                reentrantLock.lock();
                try {
                    p4 = d.F.p();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            } catch (InterruptedException unused) {
                continue;
            }
            if (p4 == C1389e.f14147l) {
                C1389e.f14147l = null;
                reentrantLock.unlock();
                return;
            } else {
                reentrantLock.unlock();
                if (p4 != null) {
                    p4.k();
                }
            }
        }
    }
}
