package N3;

import C.A0;
import e1.AbstractC0672c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s3.InterfaceC1488d;
import s3.InterfaceC1491g;
import s3.InterfaceC1492h;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public class f0 implements Y, InterfaceC0408m, l0 {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6064n = AtomicReferenceFieldUpdater.newUpdater(f0.class, Object.class, "_state$volatile");

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6065o = AtomicReferenceFieldUpdater.newUpdater(f0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public f0(boolean z4) {
        this._state$volatile = z4 ? AbstractC0419y.f6120j : AbstractC0419y.f6119i;
    }

    public static C0407l Y(S3.i iVar) {
        while (iVar.i()) {
            S3.i f5 = iVar.f();
            if (f5 == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = S3.i.f7158o;
                Object obj = atomicReferenceFieldUpdater.get(iVar);
                while (true) {
                    iVar = (S3.i) obj;
                    if (!iVar.i()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(iVar);
                }
            } else {
                iVar = f5;
            }
        }
        while (true) {
            iVar = iVar.h();
            if (!iVar.i()) {
                if (iVar instanceof C0407l) {
                    return (C0407l) iVar;
                }
                if (iVar instanceof h0) {
                    return null;
                }
            }
        }
    }

    public static String f0(Object obj) {
        if (!(obj instanceof e0)) {
            return obj instanceof U ? ((U) obj).b() ? "Active" : "New" : obj instanceof C0411p ? "Cancelled" : "Completed";
        }
        e0 e0Var = (e0) obj;
        return e0Var.e() ? "Cancelling" : e0.f6060o.get(e0Var) != 0 ? "Completing" : "Active";
    }

    @Override // N3.Y
    public final H B(B3.c cVar) {
        return T(true, new I(1, cVar));
    }

    @Override // N3.Y
    public final CancellationException C() {
        CancellationException cancellationException;
        Object obj = f6064n.get(this);
        if (!(obj instanceof e0)) {
            if (obj instanceof U) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(obj instanceof C0411p)) {
                return new Z(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C0411p) obj).f6086a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new Z(E(), th, this) : cancellationException;
        }
        Throwable c5 = ((e0) obj).c();
        if (c5 == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = c5 instanceof CancellationException ? (CancellationException) c5 : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (concat == null) {
            concat = E();
        }
        return new Z(concat, c5, this);
    }

    public final boolean D(Throwable th) {
        if (U()) {
            return true;
        }
        boolean z4 = th instanceof CancellationException;
        InterfaceC0406k interfaceC0406k = (InterfaceC0406k) f6065o.get(this);
        return (interfaceC0406k == null || interfaceC0406k == j0.f6078n) ? z4 : interfaceC0406k.c(th) || z4;
    }

    public String E() {
        return "Job was cancelled";
    }

    public boolean F(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return w(th) && M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.RuntimeException, D0.e] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Throwable, D0.e] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public final void G(U u4, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6065o;
        InterfaceC0406k interfaceC0406k = (InterfaceC0406k) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0406k != null) {
            interfaceC0406k.a();
            atomicReferenceFieldUpdater.set(this, j0.f6078n);
        }
        D0.e eVar = 0;
        C0411p c0411p = obj instanceof C0411p ? (C0411p) obj : null;
        Throwable th = c0411p != null ? c0411p.f6086a : null;
        if (u4 instanceof b0) {
            try {
                ((b0) u4).l(th);
                return;
            } catch (Throwable th2) {
                R(new RuntimeException("Exception in completion handler " + u4 + " for " + this, th2));
                return;
            }
        }
        h0 d5 = u4.d();
        if (d5 != null) {
            d5.e(new S3.h(1), 1);
            Object obj2 = S3.i.f7157n.get(d5);
            C3.l.d(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            S3.i iVar = (S3.i) obj2;
            while (!iVar.equals(d5)) {
                if (iVar instanceof b0) {
                    try {
                        ((b0) iVar).l(th);
                    } catch (Throwable th3) {
                        if (eVar != 0) {
                            AbstractC0672c.k(eVar, th3);
                        } else {
                            eVar = new RuntimeException("Exception in completion handler " + iVar + " for " + this, th3);
                        }
                    }
                }
                iVar = iVar.h();
                eVar = eVar;
            }
            if (eVar != 0) {
                R(eVar);
            }
        }
    }

    @Override // N3.Y
    public final InterfaceC0406k H(f0 f0Var) {
        C0407l c0407l = new C0407l(f0Var);
        c0407l.f6049q = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6064n;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof J) {
                J j5 = (J) obj;
                if (j5.f6023n) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0407l)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                c0(j5);
            } else {
                boolean z4 = obj instanceof U;
                j0 j0Var = j0.f6078n;
                if (!z4) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    C0411p c0411p = obj2 instanceof C0411p ? (C0411p) obj2 : null;
                    c0407l.l(c0411p != null ? c0411p.f6086a : null);
                    return j0Var;
                }
                h0 d5 = ((U) obj).d();
                if (d5 == null) {
                    C3.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    d0((b0) obj);
                } else if (!d5.e(c0407l, 7)) {
                    boolean e5 = d5.e(c0407l, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof e0) {
                        r4 = ((e0) obj3).c();
                    } else {
                        C0411p c0411p2 = obj3 instanceof C0411p ? (C0411p) obj3 : null;
                        if (c0411p2 != null) {
                            r4 = c0411p2.f6086a;
                        }
                    }
                    c0407l.l(r4);
                    if (e5) {
                        break loop0;
                    }
                    return j0Var;
                }
            }
        }
        return c0407l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    public final Throwable J(Object obj) {
        CancellationException cancellationException;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        f0 f0Var = (f0) ((l0) obj);
        Object obj2 = f6064n.get(f0Var);
        if (obj2 instanceof e0) {
            cancellationException = ((e0) obj2).c();
        } else if (obj2 instanceof C0411p) {
            cancellationException = ((C0411p) obj2).f6086a;
        } else {
            if (obj2 instanceof U) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj2).toString());
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        if (cancellationException2 == null) {
            cancellationException2 = new Z("Parent job is ".concat(f0(obj2)), cancellationException, f0Var);
        }
        return cancellationException2;
    }

    public final Object K(e0 e0Var, Object obj) {
        Throwable L4;
        C0411p c0411p = obj instanceof C0411p ? (C0411p) obj : null;
        Throwable th = c0411p != null ? c0411p.f6086a : null;
        synchronized (e0Var) {
            e0Var.e();
            ArrayList<Throwable> f5 = e0Var.f(th);
            L4 = L(e0Var, f5);
            if (L4 != null && f5.size() > 1) {
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(f5.size()));
                for (Throwable th2 : f5) {
                    if (th2 != L4 && th2 != L4 && !(th2 instanceof CancellationException) && newSetFromMap.add(th2)) {
                        AbstractC0672c.k(L4, th2);
                    }
                }
            }
        }
        if (L4 != null && L4 != th) {
            obj = new C0411p(L4, false);
        }
        if (L4 != null && (D(L4) || P(L4))) {
            C3.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C0411p.f6085b.compareAndSet((C0411p) obj, 0, 1);
        }
        a0(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6064n;
        Object v4 = obj instanceof U ? new V((U) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, e0Var, v4) && atomicReferenceFieldUpdater.get(this) == e0Var) {
        }
        G(e0Var, obj);
        return obj;
    }

    public final Throwable L(e0 e0Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (e0Var.e()) {
                return new Z(E(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof r0) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                Throwable th3 = (Throwable) next;
                if (th3 != th2 && (th3 instanceof r0)) {
                    obj2 = next;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean M() {
        return true;
    }

    public boolean N() {
        return this instanceof C0409n;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [N3.h0, S3.i] */
    public final h0 O(U u4) {
        h0 d5 = u4.d();
        if (d5 != null) {
            return d5;
        }
        if (u4 instanceof J) {
            return new S3.i();
        }
        if (u4 instanceof b0) {
            d0((b0) u4);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + u4).toString());
    }

    public boolean P(Throwable th) {
        return false;
    }

    @Override // N3.Y
    public final Object Q(InterfaceC1488d interfaceC1488d) {
        Object obj;
        o3.z zVar;
        do {
            obj = f6064n.get(this);
            boolean z4 = obj instanceof U;
            zVar = o3.z.f13166a;
            if (!z4) {
                AbstractC0419y.h(interfaceC1488d.getContext());
                return zVar;
            }
        } while (e0(obj) < 0);
        C0403h c0403h = new C0403h(1, e4.l.F(interfaceC1488d));
        c0403h.t();
        c0403h.x(new C0400e(1, AbstractC0419y.o(this, true, new I(2, c0403h))));
        Object s5 = c0403h.s();
        t3.a aVar = t3.a.f14864n;
        if (s5 != aVar) {
            s5 = zVar;
        }
        return s5 == aVar ? s5 : zVar;
    }

    public void R(D0.e eVar) {
        throw eVar;
    }

    public final void S(Y y2) {
        j0 j0Var = j0.f6078n;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6065o;
        if (y2 == null) {
            atomicReferenceFieldUpdater.set(this, j0Var);
            return;
        }
        y2.start();
        InterfaceC0406k H = y2.H(this);
        atomicReferenceFieldUpdater.set(this, H);
        if (!(f6064n.get(this) instanceof U)) {
            H.a();
            atomicReferenceFieldUpdater.set(this, j0Var);
        }
    }

    public final H T(boolean z4, b0 b0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        j0 j0Var;
        boolean z5;
        boolean e5;
        b0Var.f6049q = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = f6064n;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z6 = obj instanceof J;
            j0Var = j0.f6078n;
            z5 = true;
            if (!z6) {
                if (!(obj instanceof U)) {
                    z5 = false;
                    break;
                }
                U u4 = (U) obj;
                h0 d5 = u4.d();
                if (d5 == null) {
                    C3.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    d0((b0) obj);
                } else {
                    if (b0Var.k()) {
                        e0 e0Var = u4 instanceof e0 ? (e0) u4 : null;
                        Throwable c5 = e0Var != null ? e0Var.c() : null;
                        if (c5 != null) {
                            if (z4) {
                                b0Var.l(c5);
                            }
                            return j0Var;
                        }
                        e5 = d5.e(b0Var, 5);
                    } else {
                        e5 = d5.e(b0Var, 1);
                    }
                    if (e5) {
                        break;
                    }
                }
            } else {
                J j5 = (J) obj;
                if (j5.f6023n) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, b0Var)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                c0(j5);
            }
        }
        if (z5) {
            return b0Var;
        }
        if (z4) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C0411p c0411p = obj2 instanceof C0411p ? (C0411p) obj2 : null;
            b0Var.l(c0411p != null ? c0411p.f6086a : null);
        }
        return j0Var;
    }

    public boolean U() {
        return this instanceof C0398c;
    }

    public final boolean V(Object obj) {
        Object g02;
        do {
            g02 = g0(f6064n.get(this), obj);
            if (g02 == AbstractC0419y.f6114d) {
                return false;
            }
            if (g02 == AbstractC0419y.f6115e) {
                return true;
            }
        } while (g02 == AbstractC0419y.f6116f);
        s(g02);
        return true;
    }

    public final Object W(Object obj) {
        Object g02;
        do {
            g02 = g0(f6064n.get(this), obj);
            if (g02 == AbstractC0419y.f6114d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C0411p c0411p = obj instanceof C0411p ? (C0411p) obj : null;
                throw new IllegalStateException(str, c0411p != null ? c0411p.f6086a : null);
            }
        } while (g02 == AbstractC0419y.f6116f);
        return g02;
    }

    public String X() {
        return getClass().getSimpleName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Throwable, D0.e] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final void Z(h0 h0Var, Throwable th) {
        h0Var.e(new S3.h(4), 4);
        Object obj = S3.i.f7157n.get(h0Var);
        C3.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        S3.i iVar = (S3.i) obj;
        D0.e eVar = 0;
        while (!iVar.equals(h0Var)) {
            if ((iVar instanceof b0) && ((b0) iVar).k()) {
                try {
                    ((b0) iVar).l(th);
                } catch (Throwable th2) {
                    if (eVar != 0) {
                        AbstractC0672c.k(eVar, th2);
                    } else {
                        eVar = new RuntimeException("Exception in completion handler " + iVar + " for " + this, th2);
                    }
                }
            }
            iVar = iVar.h();
            eVar = eVar;
        }
        if (eVar != 0) {
            R(eVar);
        }
        D(th);
    }

    public void a0(Object obj) {
    }

    @Override // N3.Y
    public boolean b() {
        Object obj = f6064n.get(this);
        return (obj instanceof U) && ((U) obj).b();
    }

    public void b0() {
    }

    @Override // N3.Y
    public void c(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new Z(E(), null, this);
        }
        y(cancellationException);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [N3.h0, S3.i] */
    public final void c0(J j5) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        ?? iVar = new S3.i();
        T t4 = iVar;
        if (!j5.f6023n) {
            t4 = new T(iVar);
        }
        do {
            atomicReferenceFieldUpdater = f6064n;
            if (atomicReferenceFieldUpdater.compareAndSet(this, j5, t4)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == j5);
    }

    public final void d0(b0 b0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        S3.i iVar = new S3.i();
        b0Var.getClass();
        S3.i.f7158o.set(iVar, b0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = S3.i.f7157n;
        atomicReferenceFieldUpdater2.set(iVar, b0Var);
        loop0: while (true) {
            if (atomicReferenceFieldUpdater2.get(b0Var) != b0Var) {
                break;
            }
            while (!atomicReferenceFieldUpdater2.compareAndSet(b0Var, b0Var, iVar)) {
                if (atomicReferenceFieldUpdater2.get(b0Var) != b0Var) {
                    break;
                }
            }
            iVar.g(b0Var);
        }
        S3.i h5 = b0Var.h();
        do {
            atomicReferenceFieldUpdater = f6064n;
            if (atomicReferenceFieldUpdater.compareAndSet(this, b0Var, h5)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == b0Var);
    }

    public final int e0(Object obj) {
        boolean z4 = obj instanceof J;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6064n;
        if (z4) {
            if (((J) obj).f6023n) {
                return 0;
            }
            J j5 = AbstractC0419y.f6120j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, j5)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            b0();
            return 1;
        }
        if (!(obj instanceof T)) {
            return 0;
        }
        h0 h0Var = ((T) obj).f6038n;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, h0Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        b0();
        return 1;
    }

    @Override // s3.InterfaceC1493i
    public final Object f(Object obj, B3.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // s3.InterfaceC1493i
    public final InterfaceC1493i g(InterfaceC1493i interfaceC1493i) {
        return AbstractC0672c.x(this, interfaceC1493i);
    }

    public final Object g0(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof U)) {
            return AbstractC0419y.f6114d;
        }
        if (((obj instanceof J) || (obj instanceof b0)) && !(obj instanceof C0407l) && !(obj2 instanceof C0411p)) {
            U u4 = (U) obj;
            Object v4 = obj2 instanceof U ? new V((U) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f6064n;
                if (atomicReferenceFieldUpdater.compareAndSet(this, u4, v4)) {
                    a0(obj2);
                    G(u4, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == u4);
            return AbstractC0419y.f6116f;
        }
        U u5 = (U) obj;
        h0 O4 = O(u5);
        if (O4 == null) {
            return AbstractC0419y.f6116f;
        }
        e0 e0Var = u5 instanceof e0 ? (e0) u5 : null;
        if (e0Var == null) {
            e0Var = new e0(O4, null);
        }
        synchronized (e0Var) {
            try {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = e0.f6060o;
                if (atomicIntegerFieldUpdater.get(e0Var) != 0) {
                    return AbstractC0419y.f6114d;
                }
                atomicIntegerFieldUpdater.set(e0Var, 1);
                if (e0Var != u5) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f6064n;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, u5, e0Var)) {
                        if (atomicReferenceFieldUpdater2.get(this) != u5) {
                            return AbstractC0419y.f6116f;
                        }
                    }
                }
                boolean e5 = e0Var.e();
                C0411p c0411p = obj2 instanceof C0411p ? (C0411p) obj2 : null;
                if (c0411p != null) {
                    e0Var.a(c0411p.f6086a);
                }
                Throwable c5 = e5 ^ true ? e0Var.c() : null;
                if (c5 != null) {
                    Z(O4, c5);
                }
                C0407l Y4 = Y(O4);
                if (Y4 != null && h0(e0Var, Y4, obj2)) {
                    return AbstractC0419y.f6115e;
                }
                O4.e(new S3.h(2), 2);
                C0407l Y5 = Y(O4);
                return (Y5 == null || !h0(e0Var, Y5, obj2)) ? K(e0Var, obj2) : AbstractC0419y.f6115e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // s3.InterfaceC1491g
    public final InterfaceC1492h getKey() {
        return C0414t.f6098o;
    }

    public final boolean h0(e0 e0Var, C0407l c0407l, Object obj) {
        while (AbstractC0419y.o(c0407l.f6079r, false, new d0(this, e0Var, c0407l, obj)) == j0.f6078n) {
            c0407l = Y(c0407l);
            if (c0407l == null) {
                return false;
            }
        }
        return true;
    }

    @Override // s3.InterfaceC1493i
    public final InterfaceC1491g i(InterfaceC1492h interfaceC1492h) {
        return AbstractC0672c.q(this, interfaceC1492h);
    }

    @Override // N3.Y
    public final H j(boolean z4, boolean z5, A0 a02) {
        return T(z5, z4 ? new X(a02) : new I(1, a02));
    }

    @Override // s3.InterfaceC1493i
    public final InterfaceC1493i q(InterfaceC1492h interfaceC1492h) {
        return AbstractC0672c.w(this, interfaceC1492h);
    }

    public void s(Object obj) {
    }

    @Override // N3.Y
    public final boolean start() {
        int e02;
        do {
            e02 = e0(f6064n.get(this));
            if (e02 == 0) {
                return false;
            }
        } while (e02 != 1);
        return true;
    }

    public void t(Object obj) {
        s(obj);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(X() + '{' + f0(f6064n.get(this)) + '}');
        sb.append('@');
        sb.append(AbstractC0419y.k(this));
        return sb.toString();
    }

    public final Object u(InterfaceC1488d interfaceC1488d) {
        Object obj;
        int i5 = 1;
        do {
            obj = f6064n.get(this);
            if (!(obj instanceof U)) {
                if (obj instanceof C0411p) {
                    throw ((C0411p) obj).f6086a;
                }
                return AbstractC0419y.z(obj);
            }
        } while (e0(obj) < 0);
        c0 c0Var = new c0(e4.l.F(interfaceC1488d), this);
        c0Var.t();
        c0Var.x(new C0400e(i5, AbstractC0419y.o(this, true, new C0405j(c0Var, i5))));
        Object s5 = c0Var.s();
        t3.a aVar = t3.a.f14864n;
        return s5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
    
        r0 = N3.AbstractC0419y.f6114d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
    
        if (r0 != N3.AbstractC0419y.f6115e) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
    
        r0 = g0(r0, new N3.C0411p(J(r10), false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        if (r0 == N3.AbstractC0419y.f6116f) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        if (r0 != N3.AbstractC0419y.f6114d) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
    
        r0 = null;
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
    
        r4 = N3.f0.f6064n.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
    
        if ((r4 instanceof N3.e0) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009f, code lost:
    
        if ((r4 instanceof N3.U) == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a1, code lost:
    
        if (r1 != null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a3, code lost:
    
        r1 = J(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a7, code lost:
    
        r5 = (N3.U) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x0008, code lost:
    
        if (N() != false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ae, code lost:
    
        if (r5.b() == false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d2, code lost:
    
        r5 = g0(r4, new N3.C0411p(r1, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00dd, code lost:
    
        if (r5 == N3.AbstractC0419y.f6114d) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e1, code lost:
    
        if (r5 == N3.AbstractC0419y.f6116f) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e3, code lost:
    
        r0 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000a, code lost:
    
        r0 = N3.f0.f6064n.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00fc, code lost:
    
        throw new java.lang.IllegalStateException(("Cannot happen in " + r4).toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b0, code lost:
    
        r6 = O(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b4, code lost:
    
        if (r6 != null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b7, code lost:
    
        r7 = new N3.e0(r6, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00bc, code lost:
    
        r4 = N3.f0.f6064n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c2, code lost:
    
        if (r4.compareAndSet(r9, r5, r7) == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if ((r0 instanceof N3.U) == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ce, code lost:
    
        if (r4.get(r9) == r5) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c4, code lost:
    
        Z(r6, r1);
        r10 = N3.AbstractC0419y.f6114d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0069, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00fd, code lost:
    
        r10 = N3.AbstractC0419y.f6117g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0050, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0051, code lost:
    
        r5 = (N3.e0) r4;
        r5.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x005f, code lost:
    
        if (N3.e0.f6062q.get(r5) != N3.AbstractC0419y.f6118h) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0061, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0064, code lost:
    
        if (r5 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0066, code lost:
    
        r10 = N3.AbstractC0419y.f6117g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0068, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x006c, code lost:
    
        r5 = ((N3.e0) r4).e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if ((r0 instanceof N3.e0) == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0073, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0075, code lost:
    
        r1 = J(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x007c, code lost:
    
        ((N3.e0) r4).a(r1);
        r10 = ((N3.e0) r4).c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x008b, code lost:
    
        if ((!r5) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x008d, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x008e, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x008f, code lost:
    
        if (r0 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0091, code lost:
    
        Z(((N3.e0) r4).f6063n, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0098, code lost:
    
        r10 = N3.AbstractC0419y.f6114d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        r1 = (N3.e0) r0;
        r1.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0063, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x007a, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x009c, code lost:
    
        throw r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0103, code lost:
    
        if (r0 != N3.AbstractC0419y.f6114d) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0115, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0109, code lost:
    
        if (r0 != N3.AbstractC0419y.f6115e) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0024, code lost:
    
        if (N3.e0.f6060o.get(r1) == 0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x010e, code lost:
    
        if (r0 != N3.AbstractC0419y.f6117g) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0111, code lost:
    
        s(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:?, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean w(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N3.f0.w(java.lang.Object):boolean");
    }

    public void y(CancellationException cancellationException) {
        w(cancellationException);
    }
}
