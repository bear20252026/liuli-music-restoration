package U3;

import C3.w;
import Q1.n;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public final class a extends Thread {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7273v = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl$volatile");
    private volatile int indexInArray;

    /* renamed from: n, reason: collision with root package name */
    public final m f7274n;
    private volatile Object nextParkedWorker;

    /* renamed from: o, reason: collision with root package name */
    public final w f7275o;

    /* renamed from: p, reason: collision with root package name */
    public b f7276p;

    /* renamed from: q, reason: collision with root package name */
    public long f7277q;

    /* renamed from: r, reason: collision with root package name */
    public long f7278r;

    /* renamed from: s, reason: collision with root package name */
    public int f7279s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7280t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ c f7281u;
    private volatile /* synthetic */ int workerCtl$volatile;

    /* JADX WARN: Type inference failed for: r3v4, types: [C3.w, java.lang.Object] */
    public a(c cVar, int i5) {
        this.f7281u = cVar;
        setDaemon(true);
        setContextClassLoader(cVar.getClass().getClassLoader());
        this.f7274n = new m();
        this.f7275o = new Object();
        this.f7276p = b.f7285q;
        this.nextParkedWorker = c.f7291x;
        int nanoTime = (int) System.nanoTime();
        this.f7279s = nanoTime == 0 ? 42 : nanoTime;
        f(i5);
    }

    public final i a(boolean z4) {
        i e5;
        i e6;
        c cVar;
        long j5;
        b bVar = this.f7276p;
        b bVar2 = b.f7282n;
        i iVar = null;
        m mVar = this.f7274n;
        c cVar2 = this.f7281u;
        if (bVar != bVar2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.f7289v;
            do {
                cVar = this.f7281u;
                j5 = atomicLongFieldUpdater.get(cVar);
                if (((int) ((9223367638808264704L & j5) >> 42)) == 0) {
                    mVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f7314b;
                        i iVar2 = (i) atomicReferenceFieldUpdater.get(mVar);
                        if (iVar2 == null || !iVar2.f7305o) {
                            break;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(mVar, iVar2, null)) {
                            if (atomicReferenceFieldUpdater.get(mVar) != iVar2) {
                                break;
                            }
                        }
                        iVar = iVar2;
                    }
                    int i5 = m.f7316d.get(mVar);
                    int i6 = m.f7315c.get(mVar);
                    while (true) {
                        if (i5 == i6 || m.f7317e.get(mVar) == 0) {
                            break;
                        }
                        i6--;
                        i c5 = mVar.c(i6, true);
                        if (c5 != null) {
                            iVar = c5;
                            break;
                        }
                    }
                    if (iVar != null) {
                        return iVar;
                    }
                    i iVar3 = (i) cVar2.f7297s.d();
                    return iVar3 == null ? i(1) : iVar3;
                }
            } while (!c.f7289v.compareAndSet(cVar, j5, j5 - 4398046511104L));
            this.f7276p = b.f7282n;
        }
        if (z4) {
            boolean z5 = d(cVar2.f7292n * 2) == 0;
            if (z5 && (e6 = e()) != null) {
                return e6;
            }
            mVar.getClass();
            i iVar4 = (i) m.f7314b.getAndSet(mVar, null);
            if (iVar4 == null) {
                iVar4 = mVar.b();
            }
            if (iVar4 != null) {
                return iVar4;
            }
            if (!z5 && (e5 = e()) != null) {
                return e5;
            }
        } else {
            i e7 = e();
            if (e7 != null) {
                return e7;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i5) {
        int i6 = this.f7279s;
        int i7 = i6 ^ (i6 << 13);
        int i8 = i7 ^ (i7 >> 17);
        int i9 = i8 ^ (i8 << 5);
        this.f7279s = i9;
        int i10 = i5 - 1;
        return (i10 & i5) == 0 ? i9 & i10 : (i9 & Integer.MAX_VALUE) % i5;
    }

    public final i e() {
        int d5 = d(2);
        c cVar = this.f7281u;
        if (d5 == 0) {
            i iVar = (i) cVar.f7296r.d();
            return iVar != null ? iVar : (i) cVar.f7297s.d();
        }
        i iVar2 = (i) cVar.f7297s.d();
        return iVar2 != null ? iVar2 : (i) cVar.f7296r.d();
    }

    public final void f(int i5) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f7281u.f7295q);
        sb.append("-worker-");
        sb.append(i5 == 0 ? "TERMINATED" : String.valueOf(i5));
        setName(sb.toString());
        this.indexInArray = i5;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(b bVar) {
        b bVar2 = this.f7276p;
        boolean z4 = bVar2 == b.f7282n;
        if (z4) {
            c.f7289v.addAndGet(this.f7281u, 4398046511104L);
        }
        if (bVar2 != bVar) {
            this.f7276p = bVar;
        }
        return z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final U3.i i(int r21) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: U3.a.i(int):U3.i");
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        boolean z4;
        boolean z5 = false;
        loop0: while (true) {
            boolean z6 = z5;
            while (true) {
                c cVar = this.f7281u;
                cVar.getClass();
                if (c.f7290w.get(cVar) == 0) {
                    b bVar = this.f7276p;
                    b bVar2 = b.f7286r;
                    if (bVar == bVar2) {
                        break loop0;
                    }
                    i a5 = a(this.f7280t);
                    long j5 = -2097152;
                    if (a5 != null) {
                        this.f7278r = 0L;
                        this.f7277q = 0L;
                        if (this.f7276p == b.f7284p) {
                            this.f7276p = b.f7283o;
                        }
                        boolean z7 = a5.f7305o;
                        c cVar2 = this.f7281u;
                        if (z7) {
                            if (h(b.f7283o) && !cVar2.j() && !cVar2.i(c.f7289v.get(cVar2))) {
                                cVar2.j();
                            }
                            cVar2.getClass();
                            try {
                                a5.run();
                            } catch (Throwable th) {
                                Thread currentThread = Thread.currentThread();
                                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                            }
                            c.f7289v.addAndGet(cVar2, -2097152L);
                            if (this.f7276p != bVar2) {
                                this.f7276p = b.f7285q;
                            }
                        } else {
                            cVar2.getClass();
                            try {
                                a5.run();
                            } catch (Throwable th2) {
                                Thread currentThread2 = Thread.currentThread();
                                currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th2);
                            }
                        }
                    } else {
                        this.f7280t = z5;
                        if (this.f7278r == 0) {
                            Object obj = this.nextParkedWorker;
                            n nVar = c.f7291x;
                            if (obj != nVar ? true : z5) {
                                f7273v.set(this, -1);
                                while (this.nextParkedWorker != c.f7291x) {
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = f7273v;
                                    if (atomicIntegerFieldUpdater2.get(this) != -1) {
                                        break;
                                    }
                                    c cVar3 = this.f7281u;
                                    cVar3.getClass();
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater3 = c.f7290w;
                                    if (atomicIntegerFieldUpdater3.get(cVar3) != 0) {
                                        break;
                                    }
                                    b bVar3 = this.f7276p;
                                    b bVar4 = b.f7286r;
                                    if (bVar3 == bVar4) {
                                        break;
                                    }
                                    h(b.f7284p);
                                    Thread.interrupted();
                                    if (this.f7277q == 0) {
                                        atomicIntegerFieldUpdater = atomicIntegerFieldUpdater2;
                                        this.f7277q = System.nanoTime() + this.f7281u.f7294p;
                                    } else {
                                        atomicIntegerFieldUpdater = atomicIntegerFieldUpdater2;
                                    }
                                    LockSupport.parkNanos(this.f7281u.f7294p);
                                    if (System.nanoTime() - this.f7277q >= 0) {
                                        this.f7277q = 0L;
                                        c cVar4 = this.f7281u;
                                        synchronized (cVar4.f7298t) {
                                            try {
                                                if (!(atomicIntegerFieldUpdater3.get(cVar4) != 0)) {
                                                    AtomicLongFieldUpdater atomicLongFieldUpdater = c.f7289v;
                                                    if (((int) (atomicLongFieldUpdater.get(cVar4) & 2097151)) > cVar4.f7292n) {
                                                        if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                            int i5 = this.indexInArray;
                                                            z4 = false;
                                                            f(0);
                                                            cVar4.g(this, i5, 0);
                                                            int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(cVar4) & 2097151);
                                                            if (andDecrement != i5) {
                                                                Object b5 = cVar4.f7298t.b(andDecrement);
                                                                C3.l.c(b5);
                                                                a aVar = (a) b5;
                                                                cVar4.f7298t.c(i5, aVar);
                                                                aVar.f(i5);
                                                                cVar4.g(aVar, andDecrement, i5);
                                                            }
                                                            cVar4.f7298t.c(andDecrement, null);
                                                            this.f7276p = bVar4;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                        z5 = z4;
                                    }
                                    z4 = false;
                                    z5 = z4;
                                }
                            } else {
                                c cVar5 = this.f7281u;
                                cVar5.getClass();
                                if (this.nextParkedWorker == nVar) {
                                    while (true) {
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = c.f7288u;
                                        long j6 = atomicLongFieldUpdater2.get(cVar5);
                                        int i6 = this.indexInArray;
                                        this.nextParkedWorker = cVar5.f7298t.b((int) (j6 & 2097151));
                                        if (atomicLongFieldUpdater2.compareAndSet(cVar5, j6, ((2097152 + j6) & j5) | i6)) {
                                            break;
                                        } else {
                                            j5 = -2097152;
                                        }
                                    }
                                }
                            }
                            z5 = z5;
                        } else {
                            if (z6) {
                                h(b.f7284p);
                                Thread.interrupted();
                                LockSupport.parkNanos(this.f7278r);
                                this.f7278r = 0L;
                                break;
                            }
                            z6 = true;
                        }
                    }
                } else {
                    break loop0;
                }
            }
        }
        h(b.f7286r);
    }
}
