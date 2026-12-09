package N3;

import C.A0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class X extends b0 {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6042s = AtomicIntegerFieldUpdater.newUpdater(X.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile = 0;

    /* renamed from: r, reason: collision with root package name */
    public final B3.c f6043r;

    public X(A0 a02) {
        this.f6043r = a02;
    }

    @Override // N3.b0
    public final boolean k() {
        return true;
    }

    @Override // N3.b0
    public final void l(Throwable th) {
        if (f6042s.compareAndSet(this, 0, 1)) {
            this.f6043r.invoke(th);
        }
    }
}
