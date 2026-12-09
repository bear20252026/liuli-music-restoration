package N3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p3.C1303k;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public abstract class O extends P implements D {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6030t = AtomicReferenceFieldUpdater.newUpdater(O.class, Object.class, "_queue$volatile");

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6031u = AtomicReferenceFieldUpdater.newUpdater(O.class, Object.class, "_delayed$volatile");

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6032v = AtomicIntegerFieldUpdater.newUpdater(O.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    @Override // N3.D
    public H F(long j5, Runnable runnable, InterfaceC1493i interfaceC1493i) {
        return A.f6017a.F(j5, runnable, interfaceC1493i);
    }

    @Override // N3.AbstractC0413s
    public final void S(InterfaceC1493i interfaceC1493i, Runnable runnable) {
        e0(runnable);
    }

    @Override // N3.P
    public final long b0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Q1.n nVar;
        Runnable runnable;
        M m2;
        if (c0()) {
            return 0L;
        }
        f0();
        loop0: while (true) {
            atomicReferenceFieldUpdater = f6030t;
            Object obj = atomicReferenceFieldUpdater.get(this);
            nVar = AbstractC0419y.f6113c;
            if (obj == null) {
                break;
            }
            if (!(obj instanceof S3.l)) {
                if (obj == nVar) {
                    break;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                runnable = (Runnable) obj;
                break loop0;
            }
            S3.l lVar = (S3.l) obj;
            Object d5 = lVar.d();
            if (d5 != S3.l.f7164g) {
                runnable = (Runnable) d5;
                break;
            }
            S3.l c5 = lVar.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c5) && atomicReferenceFieldUpdater.get(this) == obj) {
            }
        }
        runnable = null;
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        C1303k c1303k = this.f6036r;
        if (((c1303k == null || c1303k.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        if (obj2 != null) {
            if (!(obj2 instanceof S3.l)) {
                if (obj2 != nVar) {
                    return 0L;
                }
                return Long.MAX_VALUE;
            }
            long j5 = S3.l.f7163f.get((S3.l) obj2);
            if (((int) (1073741823 & j5)) != ((int) ((j5 & 1152921503533105152L) >> 30))) {
                return 0L;
            }
        }
        N n5 = (N) f6031u.get(this);
        if (n5 != null) {
            synchronized (n5) {
                M[] mArr = n5.f7180a;
                m2 = mArr != null ? mArr[0] : null;
            }
            if (m2 != null) {
                return m4.d.l(m2.f6027n - System.nanoTime());
            }
        }
        return Long.MAX_VALUE;
    }

    public void e0(Runnable runnable) {
        f0();
        if (!g0(runnable)) {
            RunnableC0420z.f6123w.e0(runnable);
            return;
        }
        Thread Y4 = Y();
        if (Thread.currentThread() != Y4) {
            LockSupport.unpark(Y4);
        }
    }

    public final void f0() {
        M m2;
        N n5 = (N) f6031u.get(this);
        if (n5 == null || S3.u.f7179b.get(n5) == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (n5) {
                try {
                    M[] mArr = n5.f7180a;
                    M m5 = mArr != null ? mArr[0] : null;
                    if (m5 != null) {
                        m2 = ((nanoTime - m5.f6027n) > 0L ? 1 : ((nanoTime - m5.f6027n) == 0L ? 0 : -1)) >= 0 ? g0(m5) : false ? n5.b(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (m2 != null);
    }

    public final boolean g0(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6030t;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f6032v.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                return true;
            }
            if (!(obj instanceof S3.l)) {
                if (obj == AbstractC0419y.f6113c) {
                    return false;
                }
                S3.l lVar = new S3.l(8, true);
                lVar.a((Runnable) obj);
                lVar.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, lVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return true;
            }
            S3.l lVar2 = (S3.l) obj;
            int a5 = lVar2.a(runnable);
            if (a5 == 0) {
                return true;
            }
            if (a5 == 1) {
                S3.l c5 = lVar2.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c5) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (a5 == 2) {
                return false;
            }
        }
    }

    public final boolean h0() {
        C1303k c1303k = this.f6036r;
        if (!(c1303k != null ? c1303k.isEmpty() : true)) {
            return false;
        }
        N n5 = (N) f6031u.get(this);
        if (n5 != null && S3.u.f7179b.get(n5) != 0) {
            return false;
        }
        Object obj = f6030t.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof S3.l) {
            long j5 = S3.l.f7163f.get((S3.l) obj);
            if (((int) (1073741823 & j5)) == ((int) ((j5 & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == AbstractC0419y.f6113c) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [N3.N, java.lang.Object] */
    public final void i0(long j5, M m2) {
        int d5;
        Thread Y4;
        boolean z4 = f6032v.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6031u;
        if (z4) {
            d5 = 1;
        } else {
            N n5 = (N) atomicReferenceFieldUpdater.get(this);
            if (n5 == null) {
                ?? obj = new Object();
                obj.f6029c = j5;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, obj) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                C3.l.c(obj2);
                n5 = (N) obj2;
            }
            d5 = m2.d(j5, n5, this);
        }
        if (d5 != 0) {
            if (d5 == 1) {
                d0(j5, m2);
                return;
            } else {
                if (d5 != 2) {
                    throw new IllegalStateException("unexpected result".toString());
                }
                return;
            }
        }
        N n6 = (N) atomicReferenceFieldUpdater.get(this);
        if (n6 != null) {
            synchronized (n6) {
                M[] mArr = n6.f7180a;
                r4 = mArr != null ? mArr[0] : null;
            }
        }
        if (r4 != m2 || Thread.currentThread() == (Y4 = Y())) {
            return;
        }
        LockSupport.unpark(Y4);
    }

    @Override // N3.D
    public final void o(long j5, C0403h c0403h) {
        long j6 = j5 > 0 ? j5 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j5 : 0L;
        if (j6 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            K k5 = new K(this, j6 + nanoTime, c0403h);
            i0(nanoTime, k5);
            c0403h.x(new C0400e(1, k5));
        }
    }

    @Override // N3.P
    public void shutdown() {
        M b5;
        ThreadLocal threadLocal = p0.f6087a;
        p0.f6087a.set(null);
        f6032v.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6030t;
            Object obj = atomicReferenceFieldUpdater.get(this);
            Q1.n nVar = AbstractC0419y.f6113c;
            if (obj != null) {
                if (!(obj instanceof S3.l)) {
                    if (obj != nVar) {
                        S3.l lVar = new S3.l(8, true);
                        lVar.a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, lVar)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((S3.l) obj).b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, nVar)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        do {
        } while (b0() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            N n5 = (N) f6031u.get(this);
            if (n5 == null) {
                return;
            }
            synchronized (n5) {
                b5 = S3.u.f7179b.get(n5) > 0 ? n5.b(0) : null;
            }
            if (b5 == null) {
                return;
            } else {
                d0(nanoTime, b5);
            }
        }
    }
}
