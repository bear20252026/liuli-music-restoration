package S3;

import N3.k0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public abstract class r extends b implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7175d = AtomicIntegerFieldUpdater.newUpdater(r.class, "cleanedAndPointers$volatile");

    /* renamed from: c, reason: collision with root package name */
    public final long f7176c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public r(long j5, r rVar, int i5) {
        super(rVar);
        this.f7176c = j5;
        this.cleanedAndPointers$volatile = i5 << 16;
    }

    @Override // S3.b
    public final boolean c() {
        return f7175d.get(this) == f() && b() != null;
    }

    public final boolean e() {
        return f7175d.addAndGet(this, -65536) == f() && b() != null;
    }

    public abstract int f();

    public abstract void g(int i5, InterfaceC1493i interfaceC1493i);

    public final void h() {
        if (f7175d.incrementAndGet(this) == f()) {
            d();
        }
    }

    public final boolean i() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i5;
        do {
            atomicIntegerFieldUpdater = f7175d;
            i5 = atomicIntegerFieldUpdater.get(this);
            if (i5 == f() && b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, 65536 + i5));
        return true;
    }
}
