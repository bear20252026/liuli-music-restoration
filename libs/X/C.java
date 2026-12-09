package X;

import N.C0350f;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class C implements B {

    /* renamed from: n, reason: collision with root package name */
    public final C0350f f7684n = new AtomicInteger(0);

    public final boolean h(int i5) {
        return (i5 & this.f7684n.get()) != 0;
    }

    public final void i(int i5) {
        C0350f c0350f;
        int i6;
        do {
            c0350f = this.f7684n;
            i6 = c0350f.get();
            if ((i6 & i5) != 0) {
                return;
            }
        } while (!c0350f.compareAndSet(i6, i6 | i5));
    }
}
