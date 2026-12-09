package U3;

import B1.s;
import N3.AbstractC0419y;
import Q1.n;
import S3.p;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public final class c implements Executor, Closeable {

    /* renamed from: u */
    public static final /* synthetic */ AtomicLongFieldUpdater f7288u = AtomicLongFieldUpdater.newUpdater(c.class, "parkedWorkersStack$volatile");

    /* renamed from: v */
    public static final /* synthetic */ AtomicLongFieldUpdater f7289v = AtomicLongFieldUpdater.newUpdater(c.class, "controlState$volatile");

    /* renamed from: w */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7290w = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isTerminated$volatile");

    /* renamed from: x */
    public static final n f7291x = new n("NOT_IN_STACK", 1);
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;

    /* renamed from: n */
    public final int f7292n;

    /* renamed from: o */
    public final int f7293o;

    /* renamed from: p */
    public final long f7294p;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* renamed from: q */
    public final String f7295q;

    /* renamed from: r */
    public final f f7296r;

    /* renamed from: s */
    public final f f7297s;

    /* renamed from: t */
    public final p f7298t;

    /* JADX WARN: Type inference failed for: r4v10, types: [U3.f, S3.j] */
    /* JADX WARN: Type inference failed for: r4v9, types: [U3.f, S3.j] */
    public c(int i5, int i6, long j5, String str) {
        this.f7292n = i5;
        this.f7293o = i6;
        this.f7294p = j5;
        this.f7295q = str;
        if (i5 < 1) {
            throw new IllegalArgumentException(s.g("Core pool size ", i5, " should be at least 1").toString());
        }
        if (i6 < i5) {
            throw new IllegalArgumentException(s.e(i6, i5, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        if (i6 > 2097150) {
            throw new IllegalArgumentException(s.g("Max pool size ", i6, " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j5 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j5 + " must be positive").toString());
        }
        this.f7296r = new S3.j();
        this.f7297s = new S3.j();
        this.f7298t = new p((i5 + 1) * 2);
        this.controlState$volatile = i5 << 42;
        this._isTerminated$volatile = 0;
    }

    public static /* synthetic */ void f(c cVar, Runnable runnable, boolean z4, int i5) {
        if ((i5 & 4) != 0) {
            z4 = false;
        }
        cVar.c(runnable, false, z4);
    }

    public final int b() {
        synchronized (this.f7298t) {
            try {
                if (f7290w.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f7289v;
                long j5 = atomicLongFieldUpdater.get(this);
                int i5 = (int) (j5 & 2097151);
                int i6 = i5 - ((int) ((j5 & 4398044413952L) >> 21));
                if (i6 < 0) {
                    i6 = 0;
                }
                if (i6 >= this.f7292n) {
                    return 0;
                }
                if (i5 >= this.f7293o) {
                    return 0;
                }
                int i7 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i7 <= 0 || this.f7298t.b(i7) != null) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                a aVar = new a(this, i7);
                this.f7298t.c(i7, aVar);
                if (i7 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                int i8 = i6 + 1;
                aVar.start();
                return i8;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Runnable runnable, boolean z4, boolean z5) {
        i jVar;
        b bVar;
        k.f7312f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof i) {
            jVar = (i) runnable;
            jVar.f7304n = nanoTime;
            jVar.f7305o = z4;
        } else {
            jVar = new j(runnable, nanoTime, z4);
        }
        boolean z6 = jVar.f7305o;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f7289v;
        long addAndGet = z6 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        a aVar = currentThread instanceof a ? (a) currentThread : null;
        if (aVar == null || !C3.l.a(aVar.f7281u, this)) {
            aVar = null;
        }
        if (aVar != null && (bVar = aVar.f7276p) != b.f7286r && (jVar.f7305o || bVar != b.f7283o)) {
            aVar.f7280t = true;
            m mVar = aVar.f7274n;
            if (z5) {
                jVar = mVar.a(jVar);
            } else {
                mVar.getClass();
                i iVar = (i) m.f7314b.getAndSet(mVar, jVar);
                jVar = iVar == null ? null : mVar.a(iVar);
            }
        }
        if (jVar != null) {
            if (!(jVar.f7305o ? this.f7297s.a(jVar) : this.f7296r.a(jVar))) {
                throw new RejectedExecutionException(s.l(new StringBuilder(), this.f7295q, " was terminated"));
            }
        }
        boolean z7 = z5 && aVar != null;
        if (z6) {
            if (z7 || j() || i(addAndGet)) {
                return;
            }
            j();
            return;
        }
        if (z7 || j() || i(atomicLongFieldUpdater.get(this))) {
            return;
        }
        j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0089, code lost:
    
        if (r1 == null) goto L106;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = U3.c.f7290w
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lc
            goto Lb2
        Lc:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof U3.a
            r3 = 0
            if (r1 == 0) goto L18
            U3.a r0 = (U3.a) r0
            goto L19
        L18:
            r0 = r3
        L19:
            if (r0 == 0) goto L24
            U3.c r1 = r0.f7281u
            boolean r1 = C3.l.a(r1, r8)
            if (r1 == 0) goto L24
            goto L25
        L24:
            r0 = r3
        L25:
            S3.p r1 = r8.f7298t
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = U3.c.f7289v     // Catch: java.lang.Throwable -> Lc4
            long r4 = r4.get(r8)     // Catch: java.lang.Throwable -> Lc4
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r4 = (int) r4
            monitor-exit(r1)
            if (r2 > r4) goto L79
            r1 = r2
        L37:
            S3.p r5 = r8.f7298t
            java.lang.Object r5 = r5.b(r1)
            C3.l.c(r5)
            U3.a r5 = (U3.a) r5
            if (r5 == r0) goto L74
        L44:
            java.lang.Thread$State r6 = r5.getState()
            java.lang.Thread$State r7 = java.lang.Thread.State.TERMINATED
            if (r6 == r7) goto L55
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r6 = 10000(0x2710, double:4.9407E-320)
            r5.join(r6)
            goto L44
        L55:
            U3.m r5 = r5.f7274n
            U3.f r6 = r8.f7297s
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = U3.m.f7314b
            java.lang.Object r7 = r7.getAndSet(r5, r3)
            U3.i r7 = (U3.i) r7
            if (r7 == 0) goto L69
            r6.a(r7)
        L69:
            U3.i r7 = r5.b()
            if (r7 != 0) goto L70
            goto L74
        L70:
            r6.a(r7)
            goto L69
        L74:
            if (r1 == r4) goto L79
            int r1 = r1 + 1
            goto L37
        L79:
            U3.f r1 = r8.f7297s
            r1.b()
            U3.f r1 = r8.f7296r
            r1.b()
        L83:
            if (r0 == 0) goto L8b
            U3.i r1 = r0.a(r2)
            if (r1 != 0) goto Lb3
        L8b:
            U3.f r1 = r8.f7296r
            java.lang.Object r1 = r1.d()
            U3.i r1 = (U3.i) r1
            if (r1 != 0) goto Lb3
            U3.f r1 = r8.f7297s
            java.lang.Object r1 = r1.d()
            U3.i r1 = (U3.i) r1
            if (r1 != 0) goto Lb3
            if (r0 == 0) goto La6
            U3.b r1 = U3.b.f7286r
            r0.h(r1)
        La6:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = U3.c.f7288u
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = U3.c.f7289v
            r0.set(r8, r1)
        Lb2:
            return
        Lb3:
            r1.run()     // Catch: java.lang.Throwable -> Lb7
            goto L83
        Lb7:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L83
        Lc4:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: U3.c.close():void");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        f(this, runnable, false, 6);
    }

    public final void g(a aVar, int i5, int i6) {
        while (true) {
            long j5 = f7288u.get(this);
            int i7 = (int) (2097151 & j5);
            long j6 = (2097152 + j5) & (-2097152);
            if (i7 == i5) {
                if (i6 == 0) {
                    Object c5 = aVar.c();
                    while (true) {
                        if (c5 == f7291x) {
                            i7 = -1;
                            break;
                        }
                        if (c5 == null) {
                            i7 = 0;
                            break;
                        }
                        a aVar2 = (a) c5;
                        int b5 = aVar2.b();
                        if (b5 != 0) {
                            i7 = b5;
                            break;
                        }
                        c5 = aVar2.c();
                    }
                } else {
                    i7 = i6;
                }
            }
            if (i7 >= 0) {
                if (f7288u.compareAndSet(this, j5, i7 | j6)) {
                    return;
                }
            }
        }
    }

    public final boolean i(long j5) {
        int i5 = ((int) (2097151 & j5)) - ((int) ((j5 & 4398044413952L) >> 21));
        if (i5 < 0) {
            i5 = 0;
        }
        int i6 = this.f7292n;
        if (i5 < i6) {
            int b5 = b();
            if (b5 == 1 && i6 > 1) {
                b();
            }
            if (b5 > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean j() {
        n nVar;
        int i5;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f7288u;
            long j5 = atomicLongFieldUpdater.get(this);
            a aVar = (a) this.f7298t.b((int) (2097151 & j5));
            if (aVar == null) {
                aVar = null;
            } else {
                long j6 = (2097152 + j5) & (-2097152);
                Object c5 = aVar.c();
                while (true) {
                    nVar = f7291x;
                    if (c5 == nVar) {
                        i5 = -1;
                        break;
                    }
                    if (c5 == null) {
                        i5 = 0;
                        break;
                    }
                    a aVar2 = (a) c5;
                    i5 = aVar2.b();
                    if (i5 != 0) {
                        break;
                    }
                    c5 = aVar2.c();
                }
                if (i5 >= 0 && atomicLongFieldUpdater.compareAndSet(this, j5, j6 | i5)) {
                    aVar.g(nVar);
                }
            }
            if (aVar == null) {
                return false;
            }
            if (a.f7273v.compareAndSet(aVar, -1, 0)) {
                LockSupport.unpark(aVar);
                return true;
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        p pVar = this.f7298t;
        int a5 = pVar.a();
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 1; i10 < a5; i10++) {
            a aVar = (a) pVar.b(i10);
            if (aVar != null) {
                m mVar = aVar.f7274n;
                mVar.getClass();
                int i11 = m.f7314b.get(mVar) != null ? (m.f7315c.get(mVar) - m.f7316d.get(mVar)) + 1 : m.f7315c.get(mVar) - m.f7316d.get(mVar);
                int ordinal = aVar.f7276p.ordinal();
                if (ordinal == 0) {
                    i5++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i11);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (ordinal == 1) {
                    i6++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i11);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (ordinal == 2) {
                    i7++;
                } else if (ordinal == 3) {
                    i8++;
                    if (i11 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i11);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (ordinal != 4) {
                        throw new RuntimeException();
                    }
                    i9++;
                }
            }
        }
        long j5 = f7289v.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f7295q);
        sb4.append('@');
        sb4.append(AbstractC0419y.k(this));
        sb4.append("[Pool Size {core = ");
        int i12 = this.f7292n;
        sb4.append(i12);
        sb4.append(", max = ");
        sb4.append(this.f7293o);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i5);
        sb4.append(", blocking = ");
        sb4.append(i6);
        sb4.append(", parked = ");
        sb4.append(i7);
        sb4.append(", dormant = ");
        sb4.append(i8);
        sb4.append(", terminated = ");
        sb4.append(i9);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f7296r.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f7297s.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j5));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j5) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i12 - ((int) ((j5 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
