package N3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class E extends S3.q {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6018r = AtomicIntegerFieldUpdater.newUpdater(E.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // S3.q, N3.f0
    public final void s(Object obj) {
        t(obj);
    }

    @Override // S3.q, N3.f0
    public final void t(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f6018r;
            int i5 = atomicIntegerFieldUpdater.get(this);
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                S3.a.j(AbstractC0419y.u(obj), e4.l.F(this.f7174q));
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
