package V3;

import N3.C0402g;
import N3.InterfaceC0401f;
import N3.x0;
import Q1.n;
import S3.r;
import f1.AbstractC0703a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o3.z;

/* loaded from: classes.dex */
public class h {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7502c = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "head$volatile");

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f7503d = AtomicLongFieldUpdater.newUpdater(h.class, "deqIdx$volatile");

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7504e = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "tail$volatile");

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f7505f = AtomicLongFieldUpdater.newUpdater(h.class, "enqIdx$volatile");

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7506g = AtomicIntegerFieldUpdater.newUpdater(h.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final int f7507a;

    /* renamed from: b, reason: collision with root package name */
    public final C0402g f7508b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public h(int i5, int i6) {
        this.f7507a = i5;
        if (i5 <= 0) {
            throw new IllegalArgumentException(AbstractC0703a.g("Semaphore should have at least 1 permit, but had ", i5).toString());
        }
        if (i6 < 0 || i6 > i5) {
            throw new IllegalArgumentException(AbstractC0703a.g("The number of acquired permits should be in 0..", i5).toString());
        }
        k kVar = new k(0L, null, 2);
        this.head$volatile = kVar;
        this.tail$volatile = kVar;
        this._availablePermits$volatile = i5 - i6;
        this.f7508b = new C0402g(1, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0025, code lost:
    
        r5.k(r3, r4.f7508b);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(s3.InterfaceC1488d r5) {
        /*
            r4 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = V3.h.f7506g
            int r1 = r0.getAndDecrement(r4)
            int r2 = r4.f7507a
            if (r1 > r2) goto L0
            o3.z r3 = o3.z.f13166a
            if (r1 <= 0) goto Lf
            return r3
        Lf:
            s3.d r5 = e4.l.F(r5)
            N3.h r5 = N3.AbstractC0419y.m(r5)
            boolean r1 = r4.b(r5)     // Catch: java.lang.Throwable -> L32
            if (r1 != 0) goto L34
        L1d:
            int r1 = r0.getAndDecrement(r4)     // Catch: java.lang.Throwable -> L32
            if (r1 > r2) goto L1d
            if (r1 <= 0) goto L2b
            N3.g r0 = r4.f7508b     // Catch: java.lang.Throwable -> L32
            r5.k(r3, r0)     // Catch: java.lang.Throwable -> L32
            goto L34
        L2b:
            boolean r1 = r4.b(r5)     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L1d
            goto L34
        L32:
            r0 = move-exception
            goto L42
        L34:
            java.lang.Object r5 = r5.s()
            t3.a r0 = t3.a.f14864n
            if (r5 != r0) goto L3d
            goto L3e
        L3d:
            r5 = r3
        L3e:
            if (r5 != r0) goto L41
            return r5
        L41:
            return r3
        L42:
            r5.B()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: V3.h.a(s3.d):java.lang.Object");
    }

    public final boolean b(x0 x0Var) {
        Object d5;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7504e;
        k kVar = (k) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f7505f.getAndIncrement(this);
        f fVar = f.f7500v;
        long j5 = andIncrement / j.f7514f;
        loop0: while (true) {
            d5 = S3.a.d(kVar, j5, fVar);
            if (!S3.a.g(d5)) {
                r e5 = S3.a.e(d5);
                while (true) {
                    r rVar = (r) atomicReferenceFieldUpdater.get(this);
                    if (rVar.f7176c >= e5.f7176c) {
                        break loop0;
                    }
                    if (!e5.i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, rVar, e5)) {
                        if (atomicReferenceFieldUpdater.get(this) != rVar) {
                            if (e5.e()) {
                                e5.d();
                            }
                        }
                    }
                    if (rVar.e()) {
                        rVar.d();
                    }
                }
            } else {
                break;
            }
        }
        k kVar2 = (k) S3.a.e(d5);
        int i5 = (int) (andIncrement % j.f7514f);
        AtomicReferenceArray atomicReferenceArray = kVar2.f7515e;
        while (!atomicReferenceArray.compareAndSet(i5, null, x0Var)) {
            if (atomicReferenceArray.get(i5) != null) {
                n nVar = j.f7510b;
                n nVar2 = j.f7511c;
                while (!atomicReferenceArray.compareAndSet(i5, nVar, nVar2)) {
                    if (atomicReferenceArray.get(i5) != nVar) {
                        return false;
                    }
                }
                ((InterfaceC0401f) x0Var).k(z.f13166a, this.f7508b);
                return true;
            }
        }
        x0Var.a(kVar2, i5);
        return true;
    }

    public final void c() {
        int i5;
        Object d5;
        boolean z4;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7506g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i6 = this.f7507a;
            if (andIncrement >= i6) {
                do {
                    i5 = atomicIntegerFieldUpdater.get(this);
                    if (i5 <= i6) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, i6));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i6).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7502c;
            k kVar = (k) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f7503d.getAndIncrement(this);
            long j5 = andIncrement2 / j.f7514f;
            g gVar = g.f7501v;
            while (true) {
                d5 = S3.a.d(kVar, j5, gVar);
                if (S3.a.g(d5)) {
                    break;
                }
                r e5 = S3.a.e(d5);
                while (true) {
                    r rVar = (r) atomicReferenceFieldUpdater.get(this);
                    if (rVar.f7176c >= e5.f7176c) {
                        break;
                    }
                    if (!e5.i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, rVar, e5)) {
                        if (atomicReferenceFieldUpdater.get(this) != rVar) {
                            if (e5.e()) {
                                e5.d();
                            }
                        }
                    }
                    if (rVar.e()) {
                        rVar.d();
                    }
                }
            }
            k kVar2 = (k) S3.a.e(d5);
            kVar2.a();
            z4 = false;
            if (kVar2.f7176c <= j5) {
                int i7 = (int) (andIncrement2 % j.f7514f);
                n nVar = j.f7510b;
                AtomicReferenceArray atomicReferenceArray = kVar2.f7515e;
                Object andSet = atomicReferenceArray.getAndSet(i7, nVar);
                if (andSet == null) {
                    int i8 = j.f7509a;
                    for (int i9 = 0; i9 < i8; i9++) {
                        if (atomicReferenceArray.get(i7) == j.f7511c) {
                            z4 = true;
                            break;
                        }
                    }
                    n nVar2 = j.f7510b;
                    n nVar3 = j.f7512d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i7, nVar2, nVar3)) {
                            if (atomicReferenceArray.get(i7) != nVar2) {
                                break;
                            }
                        } else {
                            z4 = true;
                            break;
                        }
                    }
                    z4 = !z4;
                } else if (andSet != j.f7513e) {
                    if (!(andSet instanceof InterfaceC0401f)) {
                        throw new IllegalStateException(("unexpected: " + andSet).toString());
                    }
                    InterfaceC0401f interfaceC0401f = (InterfaceC0401f) andSet;
                    n h5 = interfaceC0401f.h(z.f13166a, this.f7508b);
                    if (h5 != null) {
                        interfaceC0401f.v(h5);
                        z4 = true;
                        break;
                        break;
                    }
                }
            }
        } while (!z4);
    }
}
