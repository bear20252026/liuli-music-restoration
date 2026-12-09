package V3;

import N3.AbstractC0419y;
import Q1.n;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class c extends h implements a {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7498h = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public c(boolean z4) {
        super(1, z4 ? 1 : 0);
        this.owner$volatile = z4 ? null : d.f7499a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0022, code lost:
    
        r6 = V3.c.f7498h;
        r2 = r0.f7496o;
        r3 = r0.f7497p;
        r6.set(r3, r2);
        r6 = new O3.d(r3, 1, r0);
        r0 = r0.f7495n;
        r0.C(r1, r0.f6019p, new N3.C0402g(0, r6));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.lang.Object r6, s3.InterfaceC1488d r7) {
        /*
            r5 = this;
            boolean r0 = r5.e(r6)
            o3.z r1 = o3.z.f13166a
            if (r0 == 0) goto L9
            goto L52
        L9:
            s3.d r7 = e4.l.F(r7)
            N3.h r7 = N3.AbstractC0419y.m(r7)
            V3.b r0 = new V3.b     // Catch: java.lang.Throwable -> L53
            r0.<init>(r5, r7, r6)     // Catch: java.lang.Throwable -> L53
        L16:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r6 = V3.h.f7506g     // Catch: java.lang.Throwable -> L53
            int r6 = r6.getAndDecrement(r5)     // Catch: java.lang.Throwable -> L53
            int r2 = r5.f7507a     // Catch: java.lang.Throwable -> L53
            if (r6 > r2) goto L16
            if (r6 <= 0) goto L3f
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = V3.c.f7498h     // Catch: java.lang.Throwable -> L53
            java.lang.Object r2 = r0.f7496o     // Catch: java.lang.Throwable -> L53
            V3.c r3 = r0.f7497p     // Catch: java.lang.Throwable -> L53
            r6.set(r3, r2)     // Catch: java.lang.Throwable -> L53
            O3.d r6 = new O3.d     // Catch: java.lang.Throwable -> L53
            r2 = 1
            r6.<init>(r3, r2, r0)     // Catch: java.lang.Throwable -> L53
            N3.h r0 = r0.f7495n     // Catch: java.lang.Throwable -> L53
            int r2 = r0.f6019p     // Catch: java.lang.Throwable -> L53
            N3.g r3 = new N3.g     // Catch: java.lang.Throwable -> L53
            r4 = 0
            r3.<init>(r4, r6)     // Catch: java.lang.Throwable -> L53
            r0.C(r1, r2, r3)     // Catch: java.lang.Throwable -> L53
            goto L45
        L3f:
            boolean r6 = r5.b(r0)     // Catch: java.lang.Throwable -> L53
            if (r6 == 0) goto L16
        L45:
            java.lang.Object r6 = r7.s()
            t3.a r7 = t3.a.f14864n
            if (r6 != r7) goto L4e
            goto L4f
        L4e:
            r6 = r1
        L4f:
            if (r6 != r7) goto L52
            r1 = r6
        L52:
            return r1
        L53:
            r6 = move-exception
            r7.B()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: V3.c.d(java.lang.Object, s3.d):java.lang.Object");
    }

    public final boolean e(Object obj) {
        int i5;
        char c5;
        char c6;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h.f7506g;
            int i6 = atomicIntegerFieldUpdater.get(this);
            int i7 = this.f7507a;
            if (i6 > i7) {
                do {
                    i5 = atomicIntegerFieldUpdater.get(this);
                    if (i5 > i7) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, i7));
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7498h;
                if (i6 <= 0) {
                    if (obj == null) {
                        break;
                    }
                    while (true) {
                        if (Math.max(atomicIntegerFieldUpdater.get(this), 0) != 0) {
                            c6 = 0;
                            break;
                        }
                        Object obj2 = atomicReferenceFieldUpdater.get(this);
                        if (obj2 != d.f7499a) {
                            c6 = obj2 == obj ? (char) 1 : (char) 2;
                        }
                    }
                    if (c6 == 1) {
                        c5 = 2;
                        break;
                    }
                    if (c6 == 2) {
                        break;
                    }
                } else if (atomicIntegerFieldUpdater.compareAndSet(this, i6, i6 - 1)) {
                    atomicReferenceFieldUpdater.set(this, obj);
                    c5 = 0;
                    break;
                }
            }
        }
        c5 = 1;
        if (c5 == 0) {
            return true;
        }
        if (c5 == 1) {
            return false;
        }
        if (c5 != 2) {
            throw new IllegalStateException("unexpected".toString());
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    public final void f(Object obj) {
        while (Math.max(h.f7506g.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7498h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            n nVar = d.f7499a;
            if (obj2 != nVar) {
                if (obj2 == obj || obj == null) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, nVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            break;
                        }
                    }
                    c();
                    return;
                }
                throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
            }
        }
        throw new IllegalStateException("This mutex is not locked".toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(AbstractC0419y.k(this));
        sb.append("[isLocked=");
        sb.append(Math.max(h.f7506g.get(this), 0) == 0);
        sb.append(",owner=");
        sb.append(f7498h.get(this));
        sb.append(']');
        return sb.toString();
    }
}
