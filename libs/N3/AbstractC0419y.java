package N3;

import C.A0;
import a.AbstractC0474a;
import e1.AbstractC0672c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import s3.C1489e;
import s3.C1494j;
import s3.InterfaceC1488d;
import s3.InterfaceC1490f;
import s3.InterfaceC1491g;
import s3.InterfaceC1492h;
import s3.InterfaceC1493i;
import u3.AbstractC1540a;
import u3.InterfaceC1543d;

/* renamed from: N3.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0419y {

    /* renamed from: b, reason: collision with root package name */
    public static final Q1.n f6112b;

    /* renamed from: c, reason: collision with root package name */
    public static final Q1.n f6113c;

    /* renamed from: d, reason: collision with root package name */
    public static final Q1.n f6114d;

    /* renamed from: e, reason: collision with root package name */
    public static final Q1.n f6115e;

    /* renamed from: f, reason: collision with root package name */
    public static final Q1.n f6116f;

    /* renamed from: g, reason: collision with root package name */
    public static final Q1.n f6117g;

    /* renamed from: h, reason: collision with root package name */
    public static final Q1.n f6118h;

    /* renamed from: a, reason: collision with root package name */
    public static final Q1.n f6111a = new Q1.n("RESUME_TOKEN", 1);

    /* renamed from: i, reason: collision with root package name */
    public static final J f6119i = new J(false);

    /* renamed from: j, reason: collision with root package name */
    public static final J f6120j = new J(true);

    static {
        int i5 = 1;
        f6112b = new Q1.n("REMOVED_TASK", i5);
        f6113c = new Q1.n("CLOSED_EMPTY", i5);
        int i6 = 1;
        f6114d = new Q1.n("COMPLETING_ALREADY", i6);
        f6115e = new Q1.n("COMPLETING_WAITING_CHILDREN", i6);
        f6116f = new Q1.n("COMPLETING_RETRY", i6);
        f6117g = new Q1.n("TOO_LATE_TO_CANCEL", i6);
        f6118h = new Q1.n("SEALED", i6);
    }

    public static final v0 A(InterfaceC1488d interfaceC1488d, InterfaceC1493i interfaceC1493i, Object obj) {
        v0 v0Var = null;
        if (!(interfaceC1488d instanceof InterfaceC1543d)) {
            return null;
        }
        if (interfaceC1493i.i(w0.f6105n) != null) {
            InterfaceC1543d interfaceC1543d = (InterfaceC1543d) interfaceC1488d;
            while (true) {
                if ((interfaceC1543d instanceof E) || (interfaceC1543d = interfaceC1543d.getCallerFrame()) == null) {
                    break;
                }
                if (interfaceC1543d instanceof v0) {
                    v0Var = (v0) interfaceC1543d;
                    break;
                }
            }
            if (v0Var != null) {
                v0Var.m0(interfaceC1493i, obj);
            }
        }
        return v0Var;
    }

    public static final Object B(InterfaceC1493i interfaceC1493i, B3.e eVar, InterfaceC1488d interfaceC1488d) {
        Object z4;
        InterfaceC1493i context = interfaceC1488d.getContext();
        InterfaceC1493i g5 = !((Boolean) interfaceC1493i.f(Boolean.FALSE, new C0412q(0))).booleanValue() ? context.g(interfaceC1493i) : i(context, interfaceC1493i, false);
        h(g5);
        if (g5 == context) {
            S3.q qVar = new S3.q(interfaceC1488d, g5);
            z4 = AbstractC0474a.I(qVar, qVar, eVar);
        } else {
            C1489e c1489e = C1489e.f14695n;
            if (C3.l.a(g5.i(c1489e), context.i(c1489e))) {
                v0 v0Var = new v0(interfaceC1488d, g5);
                InterfaceC1493i interfaceC1493i2 = v0Var.f6046p;
                Object n5 = S3.a.n(interfaceC1493i2, null);
                try {
                    Object I = AbstractC0474a.I(v0Var, v0Var, eVar);
                    S3.a.i(interfaceC1493i2, n5);
                    z4 = I;
                } catch (Throwable th) {
                    S3.a.i(interfaceC1493i2, n5);
                    throw th;
                }
            } else {
                S3.q qVar2 = new S3.q(interfaceC1488d, g5);
                try {
                    S3.a.j(o3.z.f13166a, e4.l.F(e4.l.v(eVar, qVar2, qVar2)));
                    while (true) {
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = E.f6018r;
                        int i5 = atomicIntegerFieldUpdater.get(qVar2);
                        if (i5 != 0) {
                            if (i5 != 2) {
                                throw new IllegalStateException("Already suspended".toString());
                            }
                            z4 = z(f0.f6064n.get(qVar2));
                            if (z4 instanceof C0411p) {
                                throw ((C0411p) z4).f6086a;
                            }
                        } else if (atomicIntegerFieldUpdater.compareAndSet(qVar2, 0, 1)) {
                            z4 = t3.a.f14864n;
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    qVar2.resumeWith(e3.d.J(th2));
                    throw th2;
                }
            }
        }
        t3.a aVar = t3.a.f14864n;
        return z4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r10v3, types: [C3.w, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object C(long r7, B3.e r9, s3.InterfaceC1488d r10) {
        /*
            boolean r0 = r10 instanceof N3.t0
            if (r0 == 0) goto L13
            r0 = r10
            N3.t0 r0 = (N3.t0) r0
            int r1 = r0.f6101p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6101p = r1
            goto L18
        L13:
            N3.t0 r0 = new N3.t0
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f6100o
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f6101p
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            C3.w r7 = r0.f6099n
            e3.d.a0(r10)     // Catch: N3.r0 -> L2a
            goto L58
        L2a:
            r8 = move-exception
            goto L5b
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            e3.d.a0(r10)
            r5 = 0
            int r10 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r10 > 0) goto L3e
            return r3
        L3e:
            C3.w r10 = new C3.w
            r10.<init>()
            r0.getClass()     // Catch: N3.r0 -> L59
            r0.f6099n = r10     // Catch: N3.r0 -> L59
            r0.f6101p = r4     // Catch: N3.r0 -> L59
            N3.s0 r2 = new N3.s0     // Catch: N3.r0 -> L59
            r2.<init>(r7, r0)     // Catch: N3.r0 -> L59
            r10.f1301n = r2     // Catch: N3.r0 -> L59
            java.lang.Object r10 = x(r2, r9)     // Catch: N3.r0 -> L59
            if (r10 != r1) goto L58
            return r1
        L58:
            return r10
        L59:
            r8 = move-exception
            r7 = r10
        L5b:
            N3.Y r9 = r8.f6094n
            java.lang.Object r7 = r7.f1301n
            if (r9 != r7) goto L62
            return r3
        L62:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: N3.AbstractC0419y.C(long, B3.e, s3.d):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0081 A[RETURN] */
    /* JADX WARN: Type inference failed for: r3v1, types: [N3.y0, s3.a, s3.i] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object D(u3.AbstractC1542c r6) {
        /*
            s3.i r0 = r6.getContext()
            h(r0)
            s3.d r6 = e4.l.F(r6)
            boolean r1 = r6 instanceof S3.f
            if (r1 == 0) goto L12
            S3.f r6 = (S3.f) r6
            goto L13
        L12:
            r6 = 0
        L13:
            o3.z r1 = o3.z.f13166a
            if (r6 != 0) goto L19
        L17:
            r6 = r1
            goto L7d
        L19:
            N3.s r2 = r6.f7145q
            boolean r3 = r2.U(r0)
            r4 = 1
            if (r3 == 0) goto L2a
            r6.f7147s = r1
            r6.f6019p = r4
            r2.T(r0, r6)
            goto L7b
        L2a:
            N3.y0 r3 = new N3.y0
            N3.t r5 = N3.y0.f6121p
            r3.<init>(r5)
            s3.i r0 = r0.g(r3)
            r6.f7147s = r1
            r6.f6019p = r4
            r2.T(r0, r6)
            boolean r0 = r3.f6122o
            if (r0 == 0) goto L7b
            N3.P r0 = N3.p0.a()
            p3.k r2 = r0.f6036r
            if (r2 == 0) goto L4d
            boolean r2 = r2.isEmpty()
            goto L4e
        L4d:
            r2 = r4
        L4e:
            if (r2 == 0) goto L51
            goto L17
        L51:
            boolean r2 = r0.a0()
            if (r2 == 0) goto L61
            r6.f7147s = r1
            r6.f6019p = r4
            r0.X(r6)
            t3.a r6 = t3.a.f14864n
            goto L7d
        L61:
            r0.Z(r4)
            r6.run()     // Catch: java.lang.Throwable -> L71
        L67:
            boolean r2 = r0.c0()     // Catch: java.lang.Throwable -> L71
            if (r2 != 0) goto L67
        L6d:
            r0.W(r4)
            goto L17
        L71:
            r2 = move-exception
            r6.i(r2)     // Catch: java.lang.Throwable -> L76
            goto L6d
        L76:
            r6 = move-exception
            r0.W(r4)
            throw r6
        L7b:
            t3.a r6 = t3.a.f14864n
        L7d:
            t3.a r0 = t3.a.f14864n
            if (r6 != r0) goto L82
            return r6
        L82:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: N3.AbstractC0419y.D(u3.c):java.lang.Object");
    }

    public static final S3.c a(InterfaceC1493i interfaceC1493i) {
        if (interfaceC1493i.i(C0414t.f6098o) == null) {
            interfaceC1493i = interfaceC1493i.g(new a0(null));
        }
        return new S3.c(interfaceC1493i);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [N3.n0, N3.a0] */
    public static n0 b() {
        return new a0(null);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [N3.a, N3.C] */
    public static C c(InterfaceC0417w interfaceC0417w, InterfaceC1493i interfaceC1493i, B3.e eVar, int i5) {
        if ((i5 & 1) != 0) {
            interfaceC1493i = C1494j.f14697n;
        }
        EnumC0418x enumC0418x = EnumC0418x.f6106n;
        InterfaceC1493i t4 = t(interfaceC0417w, interfaceC1493i);
        EnumC0418x enumC0418x2 = EnumC0418x.f6106n;
        ?? abstractC0396a = new AbstractC0396a(t4, true);
        abstractC0396a.k0(enumC0418x, abstractC0396a, eVar);
        return abstractC0396a;
    }

    public static final void d(InterfaceC0417w interfaceC0417w, CancellationException cancellationException) {
        Y y2 = (Y) interfaceC0417w.o().i(C0414t.f6098o);
        if (y2 != null) {
            y2.c(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + interfaceC0417w).toString());
        }
    }

    public static final Object e(Y y2, InterfaceC1488d interfaceC1488d) {
        y2.c(null);
        Object Q4 = y2.Q(interfaceC1488d);
        return Q4 == t3.a.f14864n ? Q4 : o3.z.f13166a;
    }

    public static final Object f(B3.e eVar, InterfaceC1488d interfaceC1488d) {
        S3.q qVar = new S3.q(interfaceC1488d, interfaceC1488d.getContext());
        Object I = AbstractC0474a.I(qVar, qVar, eVar);
        t3.a aVar = t3.a.f14864n;
        return I;
    }

    public static final Object g(long j5, InterfaceC1488d interfaceC1488d) {
        o3.z zVar = o3.z.f13166a;
        if (j5 <= 0) {
            return zVar;
        }
        C0403h c0403h = new C0403h(1, e4.l.F(interfaceC1488d));
        c0403h.t();
        if (j5 < Long.MAX_VALUE) {
            j(c0403h.f6073r).o(j5, c0403h);
        }
        Object s5 = c0403h.s();
        return s5 == t3.a.f14864n ? s5 : zVar;
    }

    public static final void h(InterfaceC1493i interfaceC1493i) {
        Y y2 = (Y) interfaceC1493i.i(C0414t.f6098o);
        if (y2 != null && !y2.b()) {
            throw y2.C();
        }
    }

    public static final InterfaceC1493i i(InterfaceC1493i interfaceC1493i, InterfaceC1493i interfaceC1493i2, boolean z4) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) interfaceC1493i.f(bool, new C0412q(0))).booleanValue();
        boolean booleanValue2 = ((Boolean) interfaceC1493i2.f(bool, new C0412q(0))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return interfaceC1493i.g(interfaceC1493i2);
        }
        C1494j c1494j = C1494j.f14697n;
        InterfaceC1493i interfaceC1493i3 = (InterfaceC1493i) interfaceC1493i.f(c1494j, new C0412q(1));
        Object obj = interfaceC1493i2;
        if (booleanValue2) {
            obj = interfaceC1493i2.f(c1494j, new C0412q(2));
        }
        return interfaceC1493i3.g((InterfaceC1493i) obj);
    }

    public static final D j(InterfaceC1493i interfaceC1493i) {
        InterfaceC1491g i5 = interfaceC1493i.i(C1489e.f14695n);
        D d5 = i5 instanceof D ? (D) i5 : null;
        return d5 == null ? A.f6017a : d5;
    }

    public static final String k(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final Y l(InterfaceC1493i interfaceC1493i) {
        Y y2 = (Y) interfaceC1493i.i(C0414t.f6098o);
        if (y2 != null) {
            return y2;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + interfaceC1493i).toString());
    }

    public static final C0403h m(InterfaceC1488d interfaceC1488d) {
        C0403h c0403h;
        C0403h c0403h2;
        if (!(interfaceC1488d instanceof S3.f)) {
            return new C0403h(1, interfaceC1488d);
        }
        S3.f fVar = (S3.f) interfaceC1488d;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = S3.f.f7144u;
            Object obj = atomicReferenceFieldUpdater.get(fVar);
            Q1.n nVar = S3.a.f7134c;
            c0403h = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(fVar, nVar);
                c0403h2 = null;
                break;
            }
            if (obj instanceof C0403h) {
                while (!atomicReferenceFieldUpdater.compareAndSet(fVar, obj, nVar)) {
                    if (atomicReferenceFieldUpdater.get(fVar) != obj) {
                        break;
                    }
                }
                c0403h2 = (C0403h) obj;
                break loop0;
            }
            if (obj != nVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c0403h2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0403h.f6070t;
            Object obj2 = atomicReferenceFieldUpdater2.get(c0403h2);
            if (!(obj2 instanceof C0410o) || ((C0410o) obj2).f6083d == null) {
                C0403h.f6069s.set(c0403h2, 536870911);
                atomicReferenceFieldUpdater2.set(c0403h2, C0397b.f6048a);
                c0403h = c0403h2;
            } else {
                c0403h2.p();
            }
            if (c0403h != null) {
                return c0403h;
            }
        }
        return new C0403h(2, interfaceC1488d);
    }

    public static final void n(Throwable th, InterfaceC1493i interfaceC1493i) {
        try {
            InterfaceC0415u interfaceC0415u = (InterfaceC0415u) interfaceC1493i.i(C0414t.f6097n);
            if (interfaceC0415u != null) {
                interfaceC0415u.z(th, interfaceC1493i);
            } else {
                S3.a.f(th, interfaceC1493i);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                AbstractC0672c.k(runtimeException, th);
                th = runtimeException;
            }
            S3.a.f(th, interfaceC1493i);
        }
    }

    public static final H o(Y y2, boolean z4, b0 b0Var) {
        if (y2 instanceof f0) {
            return ((f0) y2).T(z4, b0Var);
        }
        return y2.j(b0Var.k(), z4, new A0(1, b0Var, b0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 1));
    }

    public static final boolean p(InterfaceC0417w interfaceC0417w) {
        Y y2 = (Y) interfaceC0417w.o().i(C0414t.f6098o);
        if (y2 != null) {
            return y2.b();
        }
        return true;
    }

    public static final boolean q(InterfaceC1493i interfaceC1493i) {
        Y y2 = (Y) interfaceC1493i.i(C0414t.f6098o);
        if (y2 != null) {
            return y2.b();
        }
        return true;
    }

    public static final boolean r(int i5) {
        return i5 == 1 || i5 == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [N3.a, N3.m0] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public static m0 s(InterfaceC0417w interfaceC0417w, InterfaceC1493i interfaceC1493i, EnumC0418x enumC0418x, B3.e eVar, int i5) {
        if ((i5 & 1) != 0) {
            interfaceC1493i = C1494j.f14697n;
        }
        if ((i5 & 2) != 0) {
            enumC0418x = EnumC0418x.f6106n;
        }
        InterfaceC1493i t4 = t(interfaceC0417w, interfaceC1493i);
        enumC0418x.getClass();
        ?? g0Var = enumC0418x == EnumC0418x.f6107o ? new g0(t4, eVar) : new AbstractC0396a(t4, true);
        g0Var.k0(enumC0418x, g0Var, eVar);
        return g0Var;
    }

    public static final InterfaceC1493i t(InterfaceC0417w interfaceC0417w, InterfaceC1493i interfaceC1493i) {
        InterfaceC1493i i5 = i(interfaceC0417w.o(), interfaceC1493i, true);
        U3.e eVar = G.f6020a;
        return (i5 == eVar || i5.i(C1489e.f14695n) != null) ? i5 : i5.g(eVar);
    }

    public static final Object u(Object obj) {
        return obj instanceof C0411p ? e3.d.J(((C0411p) obj).f6086a) : obj;
    }

    public static final void v(F f5, InterfaceC1488d interfaceC1488d, boolean z4) {
        Object j5 = f5.j();
        Throwable f6 = f5.f(j5);
        Object J4 = f6 != null ? e3.d.J(f6) : f5.g(j5);
        if (!z4) {
            interfaceC1488d.resumeWith(J4);
            return;
        }
        C3.l.d(interfaceC1488d, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        S3.f fVar = (S3.f) interfaceC1488d;
        InterfaceC1488d interfaceC1488d2 = fVar.f7146r;
        InterfaceC1493i context = interfaceC1488d2.getContext();
        Object n5 = S3.a.n(context, fVar.f7148t);
        v0 A4 = n5 != S3.a.f7135d ? A(interfaceC1488d2, context, n5) : null;
        try {
            interfaceC1488d2.resumeWith(J4);
        } finally {
            if (A4 == null || A4.l0()) {
                S3.a.i(context, n5);
            }
        }
    }

    public static final Object w(InterfaceC1493i interfaceC1493i, B3.e eVar) {
        P p4;
        InterfaceC1493i i5;
        Thread currentThread = Thread.currentThread();
        InterfaceC1492h interfaceC1492h = C1489e.f14695n;
        InterfaceC1490f interfaceC1490f = (InterfaceC1490f) interfaceC1493i.i(interfaceC1492h);
        C1494j c1494j = C1494j.f14697n;
        if (interfaceC1490f == null) {
            p4 = p0.a();
            i5 = i(c1494j, interfaceC1493i.g(p4), true);
            U3.e eVar2 = G.f6020a;
            if (i5 != eVar2 && i5.i(interfaceC1492h) == null) {
                i5 = i5.g(eVar2);
            }
        } else {
            if (interfaceC1490f instanceof P) {
            }
            p4 = (P) p0.f6087a.get();
            i5 = i(c1494j, interfaceC1493i, true);
            U3.e eVar3 = G.f6020a;
            if (i5 != eVar3 && i5.i(interfaceC1492h) == null) {
                i5 = i5.g(eVar3);
            }
        }
        C0398c c0398c = new C0398c(i5, currentThread, p4);
        c0398c.k0(EnumC0418x.f6106n, c0398c, eVar);
        P p5 = c0398c.f6051r;
        if (p5 != null) {
            int i6 = P.f6033s;
            p5.Z(false);
        }
        while (!Thread.interrupted()) {
            try {
                long b02 = p5 != null ? p5.b0() : Long.MAX_VALUE;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f0.f6064n;
                if (!(atomicReferenceFieldUpdater.get(c0398c) instanceof U)) {
                    if (p5 != null) {
                        int i7 = P.f6033s;
                        p5.W(false);
                    }
                    Object z4 = z(atomicReferenceFieldUpdater.get(c0398c));
                    C0411p c0411p = z4 instanceof C0411p ? (C0411p) z4 : null;
                    if (c0411p == null) {
                        return z4;
                    }
                    throw c0411p.f6086a;
                }
                LockSupport.parkNanos(c0398c, b02);
            } catch (Throwable th) {
                if (p5 != null) {
                    int i8 = P.f6033s;
                    p5.W(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        c0398c.w(interruptedException);
        throw interruptedException;
    }

    public static final Object x(s0 s0Var, B3.e eVar) {
        Object c0411p;
        Object W4;
        o(s0Var, true, new I(0, j(s0Var.f7174q.getContext()).F(s0Var.f6096r, s0Var, s0Var.f6046p)));
        try {
            if (eVar instanceof AbstractC1540a) {
                C3.z.d(2, eVar);
                c0411p = eVar.invoke(s0Var, s0Var);
            } else {
                c0411p = e4.l.S(eVar, s0Var, s0Var);
            }
        } catch (Throwable th) {
            c0411p = new C0411p(th, false);
        }
        t3.a aVar = t3.a.f14864n;
        if (c0411p == aVar || (W4 = s0Var.W(c0411p)) == f6115e) {
            return aVar;
        }
        if (W4 instanceof C0411p) {
            Throwable th2 = ((C0411p) W4).f6086a;
            if (!(th2 instanceof r0)) {
                throw th2;
            }
            if (((r0) th2).f6094n != s0Var) {
                throw th2;
            }
            if (c0411p instanceof C0411p) {
                throw ((C0411p) c0411p).f6086a;
            }
        } else {
            c0411p = z(W4);
        }
        return c0411p;
    }

    public static final String y(InterfaceC1488d interfaceC1488d) {
        Object J4;
        if (interfaceC1488d instanceof S3.f) {
            return ((S3.f) interfaceC1488d).toString();
        }
        try {
            J4 = interfaceC1488d + '@' + k(interfaceC1488d);
        } catch (Throwable th) {
            J4 = e3.d.J(th);
        }
        if (o3.m.a(J4) != null) {
            J4 = interfaceC1488d.getClass().getName() + '@' + k(interfaceC1488d);
        }
        return (String) J4;
    }

    public static final Object z(Object obj) {
        U u4;
        V v4 = obj instanceof V ? (V) obj : null;
        return (v4 == null || (u4 = v4.f6039a) == null) ? obj : u4;
    }
}
