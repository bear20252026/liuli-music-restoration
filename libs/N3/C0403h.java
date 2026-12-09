package N3;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;
import u3.InterfaceC1543d;

/* renamed from: N3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0403h extends F implements InterfaceC0401f, InterfaceC1543d, x0 {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6069s = AtomicIntegerFieldUpdater.newUpdater(C0403h.class, "_decisionAndIndex$volatile");

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6070t = AtomicReferenceFieldUpdater.newUpdater(C0403h.class, Object.class, "_state$volatile");

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6071u = AtomicReferenceFieldUpdater.newUpdater(C0403h.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: q, reason: collision with root package name */
    public final InterfaceC1488d f6072q;

    /* renamed from: r, reason: collision with root package name */
    public final InterfaceC1493i f6073r;

    public C0403h(int i5, InterfaceC1488d interfaceC1488d) {
        super(i5);
        this.f6072q = interfaceC1488d;
        this.f6073r = interfaceC1488d.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C0397b.f6048a;
    }

    public static Object D(k0 k0Var, Object obj, int i5, B3.f fVar) {
        if ((obj instanceof C0411p) || !AbstractC0419y.r(i5)) {
            return obj;
        }
        if (fVar != null || (k0Var instanceof C0400e)) {
            return new C0410o(obj, k0Var instanceof C0400e ? (C0400e) k0Var : null, fVar, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void z(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public String A() {
        return "CancellableContinuation";
    }

    public final void B() {
        InterfaceC1488d interfaceC1488d = this.f6072q;
        Throwable th = null;
        S3.f fVar = interfaceC1488d instanceof S3.f ? (S3.f) interfaceC1488d : null;
        if (fVar == null) {
            return;
        }
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = S3.f.f7144u;
            Object obj = atomicReferenceFieldUpdater.get(fVar);
            Q1.n nVar = S3.a.f7134c;
            if (obj != nVar) {
                if (!(obj instanceof Throwable)) {
                    throw new IllegalStateException(("Inconsistent state " + obj).toString());
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(fVar, obj, null)) {
                    if (atomicReferenceFieldUpdater.get(fVar) != obj) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
                th = (Throwable) obj;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(fVar, nVar, this)) {
                if (atomicReferenceFieldUpdater.get(fVar) != nVar) {
                    break;
                }
            }
        }
        if (th == null) {
            return;
        }
        p();
        m(th);
    }

    public final void C(Object obj, int i5, B3.f fVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6070t;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof k0) {
                Object D4 = D((k0) obj2, obj, i5, fVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, D4)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!y()) {
                    p();
                }
                q(i5);
                return;
            }
            if (obj2 instanceof C0404i) {
                C0404i c0404i = (C0404i) obj2;
                c0404i.getClass();
                if (C0404i.f6074c.compareAndSet(c0404i, 0, 1)) {
                    if (fVar != null) {
                        n(fVar, c0404i.f6086a, obj);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }

    @Override // N3.x0
    public final void a(S3.r rVar, int i5) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i6;
        do {
            atomicIntegerFieldUpdater = f6069s;
            i6 = atomicIntegerFieldUpdater.get(this);
            if ((i6 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i6, ((i6 >> 29) << 29) + i5));
        x(rVar);
    }

    @Override // N3.InterfaceC0401f
    public final boolean b() {
        return f6070t.get(this) instanceof k0;
    }

    @Override // N3.F
    public final void c(CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6070t;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof k0) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj instanceof C0411p) {
                return;
            }
            if (!(obj instanceof C0410o)) {
                C0410o c0410o = new C0410o(obj, (C0400e) null, (B3.f) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0410o)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            C0410o c0410o2 = (C0410o) obj;
            if (!(!(c0410o2.f6084e != null))) {
                throw new IllegalStateException("Must be called at most once".toString());
            }
            C0410o a5 = C0410o.a(c0410o2, null, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, a5)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            C0400e c0400e = c0410o2.f6081b;
            if (c0400e != null) {
                l(c0400e, cancellationException);
            }
            B3.f fVar = c0410o2.f6082c;
            if (fVar != null) {
                n(fVar, cancellationException, c0410o2.f6080a);
                return;
            }
            return;
        }
    }

    @Override // N3.F
    public final InterfaceC1488d d() {
        return this.f6072q;
    }

    @Override // N3.InterfaceC0401f
    public final void e(AbstractC0413s abstractC0413s) {
        o3.z zVar = o3.z.f13166a;
        InterfaceC1488d interfaceC1488d = this.f6072q;
        S3.f fVar = interfaceC1488d instanceof S3.f ? (S3.f) interfaceC1488d : null;
        C(zVar, (fVar != null ? fVar.f7145q : null) == abstractC0413s ? 4 : this.f6019p, null);
    }

    @Override // N3.F
    public final Throwable f(Object obj) {
        Throwable f5 = super.f(obj);
        if (f5 != null) {
            return f5;
        }
        return null;
    }

    @Override // N3.F
    public final Object g(Object obj) {
        return obj instanceof C0410o ? ((C0410o) obj).f6080a : obj;
    }

    @Override // u3.InterfaceC1543d
    public final InterfaceC1543d getCallerFrame() {
        InterfaceC1488d interfaceC1488d = this.f6072q;
        if (interfaceC1488d instanceof InterfaceC1543d) {
            return (InterfaceC1543d) interfaceC1488d;
        }
        return null;
    }

    @Override // s3.InterfaceC1488d
    public final InterfaceC1493i getContext() {
        return this.f6073r;
    }

    @Override // N3.InterfaceC0401f
    public final Q1.n h(Object obj, B3.f fVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6070t;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z4 = obj2 instanceof k0;
            Q1.n nVar = AbstractC0419y.f6111a;
            if (!z4) {
                boolean z5 = obj2 instanceof C0410o;
                return null;
            }
            Object D4 = D((k0) obj2, obj, this.f6019p, fVar);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, D4)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            if (y()) {
                return nVar;
            }
            p();
            return nVar;
        }
    }

    @Override // N3.F
    public final Object j() {
        return f6070t.get(this);
    }

    @Override // N3.InterfaceC0401f
    public final void k(Object obj, B3.f fVar) {
        C(obj, this.f6019p, fVar);
    }

    public final void l(C0400e c0400e, Throwable th) {
        try {
            c0400e.a(th);
        } catch (Throwable th2) {
            AbstractC0419y.n(new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2), this.f6073r);
        }
    }

    @Override // N3.InterfaceC0401f
    public final boolean m(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6070t;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof k0)) {
                return false;
            }
            C0404i c0404i = new C0404i(this, th, (obj instanceof C0400e) || (obj instanceof S3.r));
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0404i)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            k0 k0Var = (k0) obj;
            if (k0Var instanceof C0400e) {
                l((C0400e) obj, th);
            } else if (k0Var instanceof S3.r) {
                o((S3.r) obj, th);
            }
            if (!y()) {
                p();
            }
            q(this.f6019p);
            return true;
        }
    }

    public final void n(B3.f fVar, Throwable th, Object obj) {
        InterfaceC1493i interfaceC1493i = this.f6073r;
        try {
            fVar.c(th, obj, interfaceC1493i);
        } catch (Throwable th2) {
            AbstractC0419y.n(new RuntimeException("Exception in resume onCancellation handler for " + this, th2), interfaceC1493i);
        }
    }

    public final void o(S3.r rVar, Throwable th) {
        InterfaceC1493i interfaceC1493i = this.f6073r;
        int i5 = f6069s.get(this) & 536870911;
        if (i5 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
        }
        try {
            rVar.g(i5, interfaceC1493i);
        } catch (Throwable th2) {
            AbstractC0419y.n(new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2), interfaceC1493i);
        }
    }

    public final void p() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6071u;
        H h5 = (H) atomicReferenceFieldUpdater.get(this);
        if (h5 == null) {
            return;
        }
        h5.a();
        atomicReferenceFieldUpdater.set(this, j0.f6078n);
    }

    public final void q(int i5) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i6;
        do {
            atomicIntegerFieldUpdater = f6069s;
            i6 = atomicIntegerFieldUpdater.get(this);
            int i7 = i6 >> 29;
            if (i7 != 0) {
                if (i7 != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                boolean z4 = i5 == 4;
                InterfaceC1488d interfaceC1488d = this.f6072q;
                if (z4 || !(interfaceC1488d instanceof S3.f) || AbstractC0419y.r(i5) != AbstractC0419y.r(this.f6019p)) {
                    AbstractC0419y.v(this, interfaceC1488d, z4);
                    return;
                }
                S3.f fVar = (S3.f) interfaceC1488d;
                AbstractC0413s abstractC0413s = fVar.f7145q;
                InterfaceC1493i context = fVar.f7146r.getContext();
                if (abstractC0413s.U(context)) {
                    abstractC0413s.S(context, this);
                    return;
                }
                P a5 = p0.a();
                if (a5.a0()) {
                    a5.X(this);
                    return;
                }
                a5.Z(true);
                try {
                    AbstractC0419y.v(this, interfaceC1488d, true);
                    do {
                    } while (a5.c0());
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i6, 1073741824 + (536870911 & i6)));
    }

    public Throwable r(f0 f0Var) {
        return f0Var.C();
    }

    @Override // s3.InterfaceC1488d
    public final void resumeWith(Object obj) {
        Throwable a5 = o3.m.a(obj);
        if (a5 != null) {
            obj = new C0411p(a5, false);
        }
        C(obj, this.f6019p, null);
    }

    public final Object s() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i5;
        boolean y2 = y();
        do {
            atomicIntegerFieldUpdater = f6069s;
            i5 = atomicIntegerFieldUpdater.get(this);
            int i6 = i5 >> 29;
            if (i6 != 0) {
                if (i6 != 2) {
                    throw new IllegalStateException("Already suspended".toString());
                }
                if (y2) {
                    B();
                }
                Object obj = f6070t.get(this);
                if (obj instanceof C0411p) {
                    throw ((C0411p) obj).f6086a;
                }
                if (AbstractC0419y.r(this.f6019p)) {
                    Y y4 = (Y) this.f6073r.i(C0414t.f6098o);
                    if (y4 != null && !y4.b()) {
                        CancellationException C4 = y4.C();
                        c(C4);
                        throw C4;
                    }
                }
                return g(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, 536870912 + (536870911 & i5)));
        if (((H) f6071u.get(this)) == null) {
            u();
        }
        if (y2) {
            B();
        }
        return t3.a.f14864n;
    }

    public final void t() {
        H u4 = u();
        if (u4 != null && (!(f6070t.get(this) instanceof k0))) {
            u4.a();
            f6071u.set(this, j0.f6078n);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(A());
        sb.append('(');
        sb.append(AbstractC0419y.y(this.f6072q));
        sb.append("){");
        Object obj = f6070t.get(this);
        sb.append(obj instanceof k0 ? "Active" : obj instanceof C0404i ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(AbstractC0419y.k(this));
        return sb.toString();
    }

    public final H u() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Y y2 = (Y) this.f6073r.i(C0414t.f6098o);
        if (y2 == null) {
            return null;
        }
        H o5 = AbstractC0419y.o(y2, true, new C0405j(this, 0));
        do {
            atomicReferenceFieldUpdater = f6071u;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, o5)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return o5;
    }

    @Override // N3.InterfaceC0401f
    public final void v(Object obj) {
        q(this.f6019p);
    }

    public final void w(B3.c cVar) {
        x(new C0400e(0, cVar));
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x00ba, code lost:
    
        z(r10, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00bd, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x(java.lang.Object r10) {
        /*
            r9 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = N3.C0403h.f6070t
            java.lang.Object r7 = r0.get(r9)
            boolean r1 = r7 instanceof N3.C0397b
            if (r1 == 0) goto L18
        La:
            boolean r1 = r0.compareAndSet(r9, r7, r10)
            if (r1 == 0) goto L11
            return
        L11:
            java.lang.Object r1 = r0.get(r9)
            if (r1 == r7) goto La
            goto L0
        L18:
            boolean r1 = r7 instanceof N3.C0400e
            r2 = 0
            if (r1 != 0) goto Lba
            boolean r1 = r7 instanceof S3.r
            if (r1 != 0) goto Lba
            boolean r1 = r7 instanceof N3.C0411p
            if (r1 == 0) goto L5c
            r0 = r7
            N3.p r0 = (N3.C0411p) r0
            r0.getClass()
            r1 = 1
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = N3.C0411p.f6085b
            r4 = 0
            boolean r1 = r3.compareAndSet(r0, r4, r1)
            if (r1 == 0) goto L58
            boolean r1 = r7 instanceof N3.C0404i
            if (r1 == 0) goto L57
            boolean r1 = r7 instanceof N3.C0411p
            if (r1 == 0) goto L3e
            goto L3f
        L3e:
            r0 = r2
        L3f:
            if (r0 == 0) goto L43
            java.lang.Throwable r2 = r0.f6086a
        L43:
            boolean r0 = r10 instanceof N3.C0400e
            if (r0 == 0) goto L4d
            N3.e r10 = (N3.C0400e) r10
            r9.l(r10, r2)
            goto L57
        L4d:
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>"
            C3.l.d(r10, r0)
            S3.r r10 = (S3.r) r10
            r9.o(r10, r2)
        L57:
            return
        L58:
            z(r10, r7)
            throw r2
        L5c:
            boolean r1 = r7 instanceof N3.C0410o
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler"
            if (r1 == 0) goto L95
            r1 = r7
            N3.o r1 = (N3.C0410o) r1
            N3.e r4 = r1.f6081b
            if (r4 != 0) goto L91
            boolean r4 = r10 instanceof S3.r
            if (r4 == 0) goto L6e
            return
        L6e:
            C3.l.d(r10, r3)
            r3 = r10
            N3.e r3 = (N3.C0400e) r3
            java.lang.Throwable r4 = r1.f6084e
            if (r4 == 0) goto L7c
            r9.l(r3, r4)
            return
        L7c:
            r4 = 29
            N3.o r1 = N3.C0410o.a(r1, r3, r2, r4)
        L82:
            boolean r2 = r0.compareAndSet(r9, r7, r1)
            if (r2 == 0) goto L89
            return
        L89:
            java.lang.Object r2 = r0.get(r9)
            if (r2 == r7) goto L82
            goto L0
        L91:
            z(r10, r7)
            throw r2
        L95:
            boolean r1 = r10 instanceof S3.r
            if (r1 == 0) goto L9a
            return
        L9a:
            C3.l.d(r10, r3)
            r3 = r10
            N3.e r3 = (N3.C0400e) r3
            N3.o r8 = new N3.o
            r4 = 0
            r5 = 0
            r6 = 28
            r1 = r8
            r2 = r7
            r1.<init>(r2, r3, r4, r5, r6)
        Lab:
            boolean r1 = r0.compareAndSet(r9, r7, r8)
            if (r1 == 0) goto Lb2
            return
        Lb2:
            java.lang.Object r1 = r0.get(r9)
            if (r1 == r7) goto Lab
            goto L0
        Lba:
            z(r10, r7)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: N3.C0403h.x(java.lang.Object):void");
    }

    public final boolean y() {
        if (this.f6019p == 2) {
            InterfaceC1488d interfaceC1488d = this.f6072q;
            C3.l.d(interfaceC1488d, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (S3.f.f7144u.get((S3.f) interfaceC1488d) != null) {
                return true;
            }
        }
        return false;
    }
}
