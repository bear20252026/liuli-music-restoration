package P3;

import N3.AbstractC0419y;
import N3.C0403h;
import N3.InterfaceC0401f;
import N3.x0;
import e1.AbstractC0672c;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o3.z;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public class g implements k {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f6465p = AtomicLongFieldUpdater.newUpdater(g.class, "sendersAndCloseStatus$volatile");

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f6466q = AtomicLongFieldUpdater.newUpdater(g.class, "receivers$volatile");

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f6467r = AtomicLongFieldUpdater.newUpdater(g.class, "bufferEnd$volatile");

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f6468s = AtomicLongFieldUpdater.newUpdater(g.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6469t = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "sendSegment$volatile");

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6470u = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "receiveSegment$volatile");

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6471v = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "bufferEndSegment$volatile");

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6472w = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_closeCause$volatile");

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6473x = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;

    /* renamed from: n, reason: collision with root package name */
    public final int f6474n;

    /* renamed from: o, reason: collision with root package name */
    public final B3.c f6475o;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public g(int i5, B3.c cVar) {
        this.f6474n = i5;
        this.f6475o = cVar;
        if (i5 < 0) {
            throw new IllegalArgumentException(B1.s.g("Invalid channel capacity: ", i5, ", should be >=0").toString());
        }
        o oVar = i.f6477a;
        this.bufferEnd$volatile = i5 != 0 ? i5 != Integer.MAX_VALUE ? i5 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f6467r.get(this);
        o oVar2 = new o(0L, null, this, 3);
        this.sendSegment$volatile = oVar2;
        this.receiveSegment$volatile = oVar2;
        if (B()) {
            oVar2 = i.f6477a;
            C3.l.d(oVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = oVar2;
        this._closeCause$volatile = i.f6495s;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object E(P3.g r13, s3.InterfaceC1488d r14) {
        /*
            boolean r0 = r14 instanceof P3.e
            if (r0 == 0) goto L14
            r0 = r14
            P3.e r0 = (P3.e) r0
            int r1 = r0.f6461p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f6461p = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            P3.e r0 = new P3.e
            r0.<init>(r13, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.f6459n
            t3.a r0 = t3.a.f14864n
            int r1 = r6.f6461p
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2e
            e3.d.a0(r14)
            P3.n r14 = (P3.n) r14
            java.lang.Object r13 = r14.f6501a
            goto L9a
        L2e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L36:
            e3.d.a0(r14)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = P3.g.f6470u
            java.lang.Object r14 = r14.get(r13)
            P3.o r14 = (P3.o) r14
        L41:
            boolean r1 = r13.z()
            if (r1 == 0) goto L51
            java.lang.Throwable r13 = r13.t()
            P3.l r14 = new P3.l
            r14.<init>(r13)
            goto La0
        L51:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = P3.g.f6466q
            long r4 = r1.getAndIncrement(r13)
            int r1 = P3.i.f6478b
            long r7 = (long) r1
            long r7 = r4 / r7
            long r9 = (long) r1
            long r9 = r4 % r9
            int r3 = (int) r9
            long r9 = r14.f7176c
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 == 0) goto L6e
            P3.o r1 = r13.s(r7, r14)
            if (r1 != 0) goto L6d
            goto L41
        L6d:
            r14 = r1
        L6e:
            r12 = 0
            r7 = r13
            r8 = r14
            r9 = r3
            r10 = r4
            java.lang.Object r1 = r7.J(r8, r9, r10, r12)
            Q1.n r7 = P3.i.f6489m
            if (r1 == r7) goto La1
            Q1.n r7 = P3.i.f6491o
            if (r1 != r7) goto L8b
            long r7 = r13.w()
            int r1 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r1 >= 0) goto L41
            r14.a()
            goto L41
        L8b:
            Q1.n r7 = P3.i.f6490n
            if (r1 != r7) goto L9c
            r6.f6461p = r2
            r1 = r13
            r2 = r14
            java.lang.Object r13 = r1.F(r2, r3, r4, r6)
            if (r13 != r0) goto L9a
            return r0
        L9a:
            r14 = r13
            goto La0
        L9c:
            r14.a()
            r14 = r1
        La0:
            return r14
        La1:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "unexpected"
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: P3.g.E(P3.g, s3.d):java.lang.Object");
    }

    public static boolean I(Object obj) {
        if (obj instanceof InterfaceC0401f) {
            C3.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return i.a((InterfaceC0401f) obj, z.f13166a, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    public static final o b(g gVar, long j5, o oVar) {
        Object d5;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j6;
        long j7;
        gVar.getClass();
        o oVar2 = i.f6477a;
        h hVar = h.f6476v;
        loop0: while (true) {
            d5 = S3.a.d(oVar, j5, hVar);
            if (!S3.a.g(d5)) {
                S3.r e5 = S3.a.e(d5);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6469t;
                    S3.r rVar = (S3.r) atomicReferenceFieldUpdater.get(gVar);
                    if (rVar.f7176c >= e5.f7176c) {
                        break loop0;
                    }
                    if (!e5.i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(gVar, rVar, e5)) {
                        if (atomicReferenceFieldUpdater.get(gVar) != rVar) {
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
        boolean g5 = S3.a.g(d5);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f6466q;
        if (g5) {
            gVar.m();
            if (oVar.f7176c * i.f6478b >= atomicLongFieldUpdater2.get(gVar)) {
                return null;
            }
            oVar.a();
            return null;
        }
        o oVar3 = (o) S3.a.e(d5);
        long j8 = oVar3.f7176c;
        if (j8 <= j5) {
            return oVar3;
        }
        long j9 = i.f6478b * j8;
        do {
            atomicLongFieldUpdater = f6465p;
            j6 = atomicLongFieldUpdater.get(gVar);
            j7 = 1152921504606846975L & j6;
            if (j7 >= j9) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(gVar, j6, j7 + (((int) (j6 >> 60)) << 60)));
        if (j8 * i.f6478b >= atomicLongFieldUpdater2.get(gVar)) {
            return null;
        }
        oVar3.a();
        return null;
    }

    public static final void e(g gVar, Object obj, C0403h c0403h) {
        B3.c cVar = gVar.f6475o;
        if (cVar != null) {
            S3.a.a(cVar, obj, c0403h.f6073r);
        }
        c0403h.resumeWith(e3.d.J(gVar.v()));
    }

    public static final int f(g gVar, o oVar, int i5, Object obj, long j5, Object obj2, boolean z4) {
        gVar.getClass();
        oVar.m(i5, obj);
        if (z4) {
            return gVar.K(oVar, i5, obj, j5, obj2, z4);
        }
        Object k5 = oVar.k(i5);
        if (k5 == null) {
            if (gVar.i(j5)) {
                if (oVar.j(null, i5, i.f6480d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (oVar.j(null, i5, obj2)) {
                    return 2;
                }
            }
        } else if (k5 instanceof x0) {
            oVar.m(i5, null);
            if (gVar.H(k5, obj)) {
                oVar.n(i5, i.f6485i);
                return 0;
            }
            Q1.n nVar = i.f6487k;
            if (oVar.f6503f.getAndSet((i5 * 2) + 1, nVar) != nVar) {
                oVar.l(i5, true);
            }
            return 5;
        }
        return gVar.K(oVar, i5, obj, j5, obj2, z4);
    }

    public static void x(g gVar) {
        gVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6468s;
        if ((atomicLongFieldUpdater.addAndGet(gVar, 1L) & 4611686018427387904L) == 0) {
            return;
        }
        do {
        } while ((atomicLongFieldUpdater.get(gVar) & 4611686018427387904L) != 0);
    }

    public boolean A() {
        return false;
    }

    public final boolean B() {
        long j5 = f6467r.get(this);
        return j5 == 0 || j5 == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void C(long r5, P3.o r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.f7176c
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            S3.b r0 = r7.b()
            P3.o r0 = (P3.o) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.c()
            if (r5 == 0) goto L22
            S3.b r5 = r7.b()
            P3.o r5 = (P3.o) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = P3.g.f6471v
            java.lang.Object r6 = r5.get(r4)
            S3.r r6 = (S3.r) r6
            long r0 = r6.f7176c
            long r2 = r7.f7176c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r7.i()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = r5.compareAndSet(r4, r6, r7)
            if (r0 == 0) goto L4a
            boolean r5 = r6.e()
            if (r5 == 0) goto L49
            r6.d()
        L49:
            return
        L4a:
            java.lang.Object r0 = r5.get(r4)
            if (r0 == r6) goto L3a
            boolean r5 = r7.e()
            if (r5 == 0) goto L22
            r7.d()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: P3.g.C(long, P3.o):void");
    }

    public final Object D(Object obj, InterfaceC1488d interfaceC1488d) {
        D0.e b5;
        C0403h c0403h = new C0403h(1, e4.l.F(interfaceC1488d));
        c0403h.t();
        B3.c cVar = this.f6475o;
        if (cVar == null || (b5 = S3.a.b(cVar, obj, null)) == null) {
            c0403h.resumeWith(e3.d.J(v()));
        } else {
            AbstractC0672c.k(b5, v());
            c0403h.resumeWith(e3.d.J(b5));
        }
        Object s5 = c0403h.s();
        return s5 == t3.a.f14864n ? s5 : z.f13166a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(P3.o r11, int r12, long r13, s3.InterfaceC1488d r15) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P3.g.F(P3.o, int, long, s3.d):java.lang.Object");
    }

    public final void G(x0 x0Var, boolean z4) {
        if (x0Var instanceof InterfaceC0401f) {
            ((InterfaceC1488d) x0Var).resumeWith(e3.d.J(z4 ? u() : v()));
            return;
        }
        if (x0Var instanceof u) {
            ((u) x0Var).f6506n.resumeWith(new n(new l(t())));
            return;
        }
        if (!(x0Var instanceof c)) {
            throw new IllegalStateException(("Unexpected waiter: " + x0Var).toString());
        }
        c cVar = (c) x0Var;
        C0403h c0403h = cVar.f6456o;
        C3.l.c(c0403h);
        cVar.f6456o = null;
        cVar.f6455n = i.f6488l;
        Throwable t4 = cVar.f6457p.t();
        if (t4 == null) {
            c0403h.resumeWith(Boolean.FALSE);
        } else {
            c0403h.resumeWith(e3.d.J(t4));
        }
    }

    public final boolean H(Object obj, Object obj2) {
        boolean z4 = obj instanceof u;
        B3.c cVar = this.f6475o;
        if (z4) {
            C3.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            return i.a(((u) obj).f6506n, new n(obj2), cVar != null ? h() : null);
        }
        if (!(obj instanceof c)) {
            if (obj instanceof InterfaceC0401f) {
                C3.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
                return i.a((InterfaceC0401f) obj, obj2, cVar != null ? g() : null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        C3.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        c cVar2 = (c) obj;
        C0403h c0403h = cVar2.f6456o;
        C3.l.c(c0403h);
        cVar2.f6456o = null;
        cVar2.f6455n = obj2;
        Boolean bool = Boolean.TRUE;
        B3.c cVar3 = cVar2.f6457p.f6475o;
        return i.a(c0403h, bool, cVar3 != null ? new b(cVar3, 0, obj2) : null);
    }

    public final Object J(o oVar, int i5, long j5, Object obj) {
        Object k5 = oVar.k(i5);
        AtomicReferenceArray atomicReferenceArray = oVar.f6503f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6465p;
        if (k5 == null) {
            if (j5 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return i.f6490n;
                }
                if (oVar.j(k5, i5, obj)) {
                    q();
                    return i.f6489m;
                }
            }
        } else if (k5 == i.f6480d && oVar.j(k5, i5, i.f6485i)) {
            q();
            Object obj2 = atomicReferenceArray.get(i5 * 2);
            oVar.m(i5, null);
            return obj2;
        }
        while (true) {
            Object k6 = oVar.k(i5);
            if (k6 == null || k6 == i.f6481e) {
                if (j5 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (oVar.j(k6, i5, i.f6484h)) {
                        q();
                        return i.f6491o;
                    }
                } else {
                    if (obj == null) {
                        return i.f6490n;
                    }
                    if (oVar.j(k6, i5, obj)) {
                        q();
                        return i.f6489m;
                    }
                }
            } else {
                if (k6 != i.f6480d) {
                    Q1.n nVar = i.f6486j;
                    if (k6 != nVar && k6 != i.f6484h) {
                        if (k6 == i.f6488l) {
                            q();
                            return i.f6491o;
                        }
                        if (k6 != i.f6483g && oVar.j(k6, i5, i.f6482f)) {
                            boolean z4 = k6 instanceof x;
                            if (z4) {
                                k6 = ((x) k6).f6507a;
                            }
                            if (I(k6)) {
                                oVar.n(i5, i.f6485i);
                                q();
                                Object obj3 = atomicReferenceArray.get(i5 * 2);
                                oVar.m(i5, null);
                                return obj3;
                            }
                            oVar.n(i5, nVar);
                            oVar.h();
                            if (z4) {
                                q();
                            }
                            return i.f6491o;
                        }
                    }
                    return i.f6491o;
                }
                if (oVar.j(k6, i5, i.f6485i)) {
                    q();
                    Object obj4 = atomicReferenceArray.get(i5 * 2);
                    oVar.m(i5, null);
                    return obj4;
                }
            }
        }
    }

    public final int K(o oVar, int i5, Object obj, long j5, Object obj2, boolean z4) {
        while (true) {
            Object k5 = oVar.k(i5);
            if (k5 == null) {
                if (!i(j5) || z4) {
                    if (z4) {
                        if (oVar.j(null, i5, i.f6486j)) {
                            oVar.h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (oVar.j(null, i5, obj2)) {
                            return 2;
                        }
                    }
                } else if (oVar.j(null, i5, i.f6480d)) {
                    return 1;
                }
            } else {
                if (k5 != i.f6481e) {
                    Q1.n nVar = i.f6487k;
                    if (k5 == nVar) {
                        oVar.m(i5, null);
                        return 5;
                    }
                    if (k5 == i.f6484h) {
                        oVar.m(i5, null);
                        return 5;
                    }
                    if (k5 == i.f6488l) {
                        oVar.m(i5, null);
                        m();
                        return 4;
                    }
                    oVar.m(i5, null);
                    if (k5 instanceof x) {
                        k5 = ((x) k5).f6507a;
                    }
                    if (H(k5, obj)) {
                        oVar.n(i5, i.f6485i);
                        return 0;
                    }
                    if (oVar.f6503f.getAndSet((i5 * 2) + 1, nVar) == nVar) {
                        return 5;
                    }
                    oVar.l(i5, true);
                    return 5;
                }
                if (oVar.j(k5, i5, i.f6480d)) {
                    return 1;
                }
            }
        }
    }

    public final void L(long j5) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j6;
        long j7;
        if (B()) {
            return;
        }
        do {
            atomicLongFieldUpdater = f6467r;
        } while (atomicLongFieldUpdater.get(this) <= j5);
        int i5 = i.f6479c;
        int i6 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f6468s;
            if (i6 >= i5) {
                do {
                    j6 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j6, 4611686018427387904L + (j6 & 4611686018427387903L)));
                while (true) {
                    long j8 = atomicLongFieldUpdater.get(this);
                    long j9 = atomicLongFieldUpdater2.get(this);
                    long j10 = j9 & 4611686018427387903L;
                    boolean z4 = (j9 & 4611686018427387904L) != 0;
                    if (j8 == j10 && j8 == atomicLongFieldUpdater.get(this)) {
                        break;
                    } else if (!z4) {
                        atomicLongFieldUpdater2.compareAndSet(this, j9, j10 + 4611686018427387904L);
                    }
                }
                do {
                    j7 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j7, j7 & 4611686018427387903L));
                return;
            }
            long j11 = atomicLongFieldUpdater.get(this);
            if (j11 == (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) && j11 == atomicLongFieldUpdater.get(this)) {
                return;
            } else {
                i6++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [N3.h] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r16v0, types: [P3.g, java.lang.Object] */
    @Override // P3.v
    public final Object a(InterfaceC1488d interfaceC1488d) {
        o oVar;
        ?? r13;
        C0403h c0403h;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6470u;
        o oVar2 = (o) atomicReferenceFieldUpdater.get(this);
        while (!z()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6466q;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j5 = i.f6478b;
            long j6 = andIncrement / j5;
            int i5 = (int) (andIncrement % j5);
            if (oVar2.f7176c != j6) {
                o s5 = s(j6, oVar2);
                if (s5 == null) {
                    continue;
                } else {
                    oVar = s5;
                }
            } else {
                oVar = oVar2;
            }
            Object J4 = J(oVar, i5, andIncrement, null);
            Q1.n nVar = i.f6489m;
            if (J4 == nVar) {
                throw new IllegalStateException("unexpected".toString());
            }
            Q1.n nVar2 = i.f6491o;
            if (J4 == nVar2) {
                if (andIncrement < w()) {
                    oVar.a();
                }
                oVar2 = oVar;
            } else {
                if (J4 != i.f6490n) {
                    oVar.a();
                    return J4;
                }
                C0403h m2 = AbstractC0419y.m(e4.l.F(interfaceC1488d));
                try {
                    Object J5 = J(oVar, i5, andIncrement, m2);
                    try {
                        if (J5 == nVar) {
                            c0403h = m2;
                            c0403h.a(oVar, i5);
                        } else {
                            c0403h = m2;
                            d dVar = null;
                            B3.c cVar = this.f6475o;
                            if (J5 == nVar2) {
                                if (andIncrement < w()) {
                                    oVar.a();
                                }
                                o oVar3 = (o) atomicReferenceFieldUpdater.get(this);
                                while (true) {
                                    if (z()) {
                                        c0403h.resumeWith(e3.d.J(u()));
                                        break;
                                    }
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                    long j7 = i.f6478b;
                                    long j8 = andIncrement2 / j7;
                                    int i6 = (int) (andIncrement2 % j7);
                                    if (oVar3.f7176c != j8) {
                                        o s6 = s(j8, oVar3);
                                        if (s6 != null) {
                                            oVar3 = s6;
                                        }
                                    }
                                    B3.c cVar2 = cVar;
                                    J5 = J(oVar3, i6, andIncrement2, c0403h);
                                    if (J5 == i.f6489m) {
                                        c0403h.a(oVar3, i6);
                                        break;
                                    }
                                    if (J5 == i.f6491o) {
                                        if (andIncrement2 < w()) {
                                            oVar3.a();
                                        }
                                        cVar = cVar2;
                                    } else {
                                        if (J5 == i.f6490n) {
                                            throw new IllegalStateException("unexpected".toString());
                                        }
                                        oVar3.a();
                                        if (cVar2 != null) {
                                            dVar = g();
                                        }
                                    }
                                }
                            } else {
                                oVar.a();
                                if (cVar != null) {
                                    dVar = g();
                                }
                            }
                            c0403h.k(J5, dVar);
                        }
                        Object s7 = c0403h.s();
                        t3.a aVar = t3.a.f14864n;
                        return s7;
                    } catch (Throwable th) {
                        th = th;
                        r13 = nVar;
                        r13.B();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r13 = m2;
                }
            }
        }
        Throwable u4 = u();
        int i7 = S3.s.f7177a;
        throw u4;
    }

    @Override // P3.v
    public final void c(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        j(cancellationException, true);
    }

    @Override // P3.w
    public final boolean d(Throwable th) {
        return j(th, false);
    }

    public final d g() {
        return new d(3, this, g.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0, 0);
    }

    public final d h() {
        return new d(3, this, g.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0, 1);
    }

    public final boolean i(long j5) {
        return j5 < f6467r.get(this) || j5 < f6466q.get(this) + ((long) this.f6474n);
    }

    @Override // P3.v
    public final c iterator() {
        return new c(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        r3 = P3.i.f6495s;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        r4 = P3.g.f6472w;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (r4.compareAndSet(r13, r3, r14) == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (r4.get(r13) == r3) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (r15 == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        r5 = r9.get(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
    
        if (r9.compareAndSet(r13, r5, (3 << 60) + (r5 & 1152921504606846975L)) == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
    
        m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if (r11 == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0073, code lost:
    
        r14 = P3.g.f6473x;
        r15 = r14.get(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
    
        if (r15 != null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        r0 = P3.i.f6493q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0084, code lost:
    
        if (r14.compareAndSet(r13, r15, r0) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x000a, code lost:
    
        if (r15 != false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009a, code lost:
    
        if (r14.get(r13) == r15) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0086, code lost:
    
        if (r15 != null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0089, code lost:
    
        C3.z.d(1, r15);
        ((B3.c) r15).invoke(t());
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007e, code lost:
    
        r0 = P3.i.f6494r;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009d, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000c, code lost:
    
        r5 = r9.get(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x004e, code lost:
    
        r5 = r9.get(r13);
        r14 = (int) (r5 >> 60);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0055, code lost:
    
        if (r14 == 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0057, code lost:
    
        if (r14 == 1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x005a, code lost:
    
        r14 = r5 & 1152921504606846975L;
        r3 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x006c, code lost:
    
        if (r9.compareAndSet(r13, r5, (r3 << 60) + r14) == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0013, code lost:
    
        if (((int) (r5 >> 60)) != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0061, code lost:
    
        r14 = r5 & 1152921504606846975L;
        r3 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x002e, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
    
        r7 = P3.i.f6477a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0022, code lost:
    
        if (r9.compareAndSet(r13, r5, (1 << 60) + (r5 & 1152921504606846975L)) == false) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean j(java.lang.Throwable r14, boolean r15) {
        /*
            r13 = this;
            r0 = 60
            r1 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r9 = P3.g.f6465p
            r10 = 1
            if (r15 == 0) goto L24
        Lc:
            long r5 = r9.get(r13)
            long r3 = r5 >> r0
            int r3 = (int) r3
            if (r3 != 0) goto L24
            long r3 = r5 & r1
            P3.o r7 = P3.i.f6477a
            long r7 = (long) r10
            long r7 = r7 << r0
            long r7 = r7 + r3
            r3 = r9
            r4 = r13
            boolean r3 = r3.compareAndSet(r4, r5, r7)
            if (r3 == 0) goto Lc
        L24:
            Q1.n r3 = P3.i.f6495s
        L26:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = P3.g.f6472w
            boolean r5 = r4.compareAndSet(r13, r3, r14)
            if (r5 == 0) goto L30
            r11 = r10
            goto L38
        L30:
            java.lang.Object r4 = r4.get(r13)
            if (r4 == r3) goto L26
            r14 = 0
            r11 = r14
        L38:
            r12 = 3
            if (r15 == 0) goto L4e
        L3b:
            long r5 = r9.get(r13)
            long r14 = r5 & r1
            long r3 = (long) r12
            long r3 = r3 << r0
            long r7 = r3 + r14
            r3 = r9
            r4 = r13
            boolean r14 = r3.compareAndSet(r4, r5, r7)
            if (r14 == 0) goto L3b
            goto L6e
        L4e:
            long r5 = r9.get(r13)
            long r14 = r5 >> r0
            int r14 = (int) r14
            if (r14 == 0) goto L61
            if (r14 == r10) goto L5a
            goto L6e
        L5a:
            long r14 = r5 & r1
            long r3 = (long) r12
        L5d:
            long r3 = r3 << r0
            long r3 = r3 + r14
            r7 = r3
            goto L66
        L61:
            long r14 = r5 & r1
            r3 = 2
            long r3 = (long) r3
            goto L5d
        L66:
            r3 = r9
            r4 = r13
            boolean r14 = r3.compareAndSet(r4, r5, r7)
            if (r14 == 0) goto L4e
        L6e:
            r13.m()
            if (r11 == 0) goto L9d
        L73:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = P3.g.f6473x
            java.lang.Object r15 = r14.get(r13)
            if (r15 != 0) goto L7e
            Q1.n r0 = P3.i.f6493q
            goto L80
        L7e:
            Q1.n r0 = P3.i.f6494r
        L80:
            boolean r1 = r14.compareAndSet(r13, r15, r0)
            if (r1 == 0) goto L96
            if (r15 != 0) goto L89
            goto L9d
        L89:
            C3.z.d(r10, r15)
            B3.c r15 = (B3.c) r15
            java.lang.Throwable r14 = r13.t()
            r15.invoke(r14)
            goto L9d
        L96:
            java.lang.Object r1 = r14.get(r13)
            if (r1 == r15) goto L80
            goto L73
        L9d:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: P3.g.j(java.lang.Throwable, boolean):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x008f, code lost:
    
        r1 = (P3.o) ((S3.b) S3.b.f7140b.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final P3.o k(long r13) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P3.g.k(long):P3.o");
    }

    @Override // P3.v
    public final Object l(InterfaceC1488d interfaceC1488d) {
        return E(this, interfaceC1488d);
    }

    public final void m() {
        y(f6465p.get(this), false);
    }

    @Override // P3.v
    public final Object n() {
        o oVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6466q;
        long j5 = atomicLongFieldUpdater.get(this);
        long j6 = f6465p.get(this);
        if (y(j6, true)) {
            return new l(t());
        }
        long j7 = j6 & 1152921504606846975L;
        Object obj = n.f6500b;
        if (j5 >= j7) {
            return obj;
        }
        Object obj2 = i.f6487k;
        o oVar2 = (o) f6470u.get(this);
        while (!z()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j8 = i.f6478b;
            long j9 = andIncrement / j8;
            int i5 = (int) (andIncrement % j8);
            if (oVar2.f7176c != j9) {
                o s5 = s(j9, oVar2);
                if (s5 == null) {
                    continue;
                } else {
                    oVar = s5;
                }
            } else {
                oVar = oVar2;
            }
            Object J4 = J(oVar, i5, andIncrement, obj2);
            if (J4 == i.f6489m) {
                x0 x0Var = obj2 instanceof x0 ? (x0) obj2 : null;
                if (x0Var != null) {
                    x0Var.a(oVar, i5);
                }
                L(andIncrement);
                oVar.h();
            } else if (J4 == i.f6491o) {
                if (andIncrement < w()) {
                    oVar.a();
                }
                oVar2 = oVar;
            } else {
                if (J4 == i.f6490n) {
                    throw new IllegalStateException("unexpected".toString());
                }
                oVar.a();
                obj = J4;
            }
            return obj;
        }
        return new l(t());
    }

    public final void o(long j5) {
        D0.e b5;
        o oVar = (o) f6470u.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6466q;
            long j6 = atomicLongFieldUpdater.get(this);
            if (j5 < Math.max(this.f6474n + j6, f6467r.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j6, j6 + 1)) {
                long j7 = i.f6478b;
                long j8 = j6 / j7;
                int i5 = (int) (j6 % j7);
                if (oVar.f7176c != j8) {
                    o s5 = s(j8, oVar);
                    if (s5 == null) {
                        continue;
                    } else {
                        oVar = s5;
                    }
                }
                Object J4 = J(oVar, i5, j6, null);
                if (J4 != i.f6491o) {
                    oVar.a();
                    B3.c cVar = this.f6475o;
                    if (cVar != null && (b5 = S3.a.b(cVar, J4, null)) != null) {
                        throw b5;
                    }
                } else if (j6 < w()) {
                    oVar.a();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
    
        return r1;
     */
    @Override // P3.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object p(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P3.g.p(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x00c4, code lost:
    
        if ((r0.addAndGet(r16, r14 - r9) & 4611686018427387904L) != 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x00cd, code lost:
    
        if ((r0.get(r16) & 4611686018427387904L) == 0) goto L144;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q() {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P3.g.q():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f0, code lost:
    
        r5 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f2, code lost:
    
        e(r26, r27, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f5, code lost:
    
        r1 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00fa, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fb, code lost:
    
        r1 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01c4, code lost:
    
        r1.B();
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01c7, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0142, code lost:
    
        if (r23 >= r5.get(r26)) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0144, code lost:
    
        r21.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0147, code lost:
    
        r1 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0149, code lost:
    
        e(r26, r27, r1);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    @Override // P3.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object r(java.lang.Object r27, s3.InterfaceC1488d r28) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P3.g.r(java.lang.Object, s3.d):java.lang.Object");
    }

    public final o s(long j5, o oVar) {
        Object d5;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j6;
        o oVar2 = i.f6477a;
        h hVar = h.f6476v;
        loop0: while (true) {
            d5 = S3.a.d(oVar, j5, hVar);
            if (!S3.a.g(d5)) {
                S3.r e5 = S3.a.e(d5);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6470u;
                    S3.r rVar = (S3.r) atomicReferenceFieldUpdater.get(this);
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
        if (S3.a.g(d5)) {
            m();
            if (oVar.f7176c * i.f6478b >= w()) {
                return null;
            }
            oVar.a();
            return null;
        }
        o oVar3 = (o) S3.a.e(d5);
        boolean B4 = B();
        long j7 = oVar3.f7176c;
        if (!B4 && j5 <= f6467r.get(this) / i.f6478b) {
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f6471v;
                S3.r rVar2 = (S3.r) atomicReferenceFieldUpdater2.get(this);
                if (rVar2.f7176c >= j7) {
                    break;
                }
                if (!oVar3.i()) {
                    break;
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, rVar2, oVar3)) {
                    if (atomicReferenceFieldUpdater2.get(this) != rVar2) {
                        if (oVar3.e()) {
                            oVar3.d();
                        }
                    }
                }
                if (rVar2.e()) {
                    rVar2.d();
                }
            }
        }
        if (j7 <= j5) {
            return oVar3;
        }
        long j8 = i.f6478b * j7;
        do {
            atomicLongFieldUpdater = f6466q;
            j6 = atomicLongFieldUpdater.get(this);
            if (j6 >= j8) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j6, j8));
        if (j7 * i.f6478b >= w()) {
            return null;
        }
        oVar3.a();
        return null;
    }

    public final Throwable t() {
        return (Throwable) f6472w.get(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x0195, code lost:
    
        r3 = (P3.o) r3.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x019c, code lost:
    
        if (r3 != null) goto L80;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P3.g.toString():java.lang.String");
    }

    public final Throwable u() {
        Throwable t4 = t();
        return t4 == null ? new NoSuchElementException("Channel was closed") : t4;
    }

    public final Throwable v() {
        Throwable t4 = t();
        return t4 == null ? new IllegalStateException("Channel was closed") : t4;
    }

    public final long w() {
        return f6465p.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x00c6, code lost:
    
        r0 = (P3.o) ((S3.b) S3.b.f7140b.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean y(long r19, boolean r21) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P3.g.y(long, boolean):boolean");
    }

    public final boolean z() {
        return y(f6465p.get(this), true);
    }
}
