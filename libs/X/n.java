package X;

import G.C0182k;
import N.C0350f;
import N.Y0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import m.C0987A;
import p3.AbstractC1304l;
import p3.C1314v;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final B2.C f7748a = new B2.C(5);

    /* renamed from: b, reason: collision with root package name */
    public static final Object f7749b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static l f7750c;

    /* renamed from: d, reason: collision with root package name */
    public static int f7751d;

    /* renamed from: e, reason: collision with root package name */
    public static final j f7752e;

    /* renamed from: f, reason: collision with root package name */
    public static final C0182k f7753f;

    /* renamed from: g, reason: collision with root package name */
    public static List f7754g;

    /* renamed from: h, reason: collision with root package name */
    public static List f7755h;

    /* renamed from: i, reason: collision with root package name */
    public static final AtomicReference f7756i;

    /* renamed from: j, reason: collision with root package name */
    public static final AbstractC0472g f7757j;

    /* renamed from: k, reason: collision with root package name */
    public static final C0350f f7758k;

    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.concurrent.atomic.AtomicInteger, N.f] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.j, java.lang.Object] */
    static {
        l lVar = l.f7740r;
        f7750c = lVar;
        f7751d = 2;
        ?? obj = new Object();
        obj.f7731c = new int[16];
        obj.f7732d = new int[16];
        int[] iArr = new int[16];
        int i5 = 0;
        while (i5 < 16) {
            int i6 = i5 + 1;
            iArr[i5] = i6;
            i5 = i6;
        }
        obj.f7733e = iArr;
        f7752e = obj;
        C0182k c0182k = new C0182k(4, (byte) 0);
        c0182k.f2631p = new int[16];
        c0182k.f2632q = new Y0[16];
        f7753f = c0182k;
        C1314v c1314v = C1314v.f13647n;
        f7754g = c1314v;
        f7755h = c1314v;
        int i7 = f7751d;
        f7751d = i7 + 1;
        C0467b c0467b = new C0467b(i7, lVar);
        f7750c = f7750c.h(c0467b.f7725b);
        AtomicReference atomicReference = new AtomicReference(c0467b);
        f7756i = atomicReference;
        f7757j = (AbstractC0472g) atomicReference.get();
        f7758k = new AtomicInteger(0);
    }

    public static final void a() {
        f(m.f7745p);
    }

    public static final B3.c b(B3.c cVar, B3.c cVar2) {
        return (cVar == null || cVar2 == null || cVar == cVar2) ? cVar == null ? cVar2 : cVar : new C0466a(cVar, cVar2, 2);
    }

    public static final HashMap c(C0468c c0468c, C0468c c0468c2, l lVar) {
        long[] jArr;
        int i5;
        l lVar2;
        long[] jArr2;
        int i6;
        l lVar3;
        C0987A w4 = c0468c2.w();
        int d5 = c0468c.d();
        if (w4 != null) {
            l g5 = c0468c2.e().h(c0468c2.d()).g(c0468c2.f7714j);
            Object[] objArr = w4.f11533b;
            long[] jArr3 = w4.f11532a;
            int length = jArr3.length - 2;
            if (length < 0) {
                return null;
            }
            int i7 = 0;
            HashMap hashMap = null;
            loop0: while (true) {
                long j5 = jArr3[i7];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i8 = 8;
                    int i9 = 8 - ((~(i7 - length)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((255 & j5) < 128) {
                            B b5 = (B) objArr[(i7 << 3) + i10];
                            D a5 = b5.a();
                            D s5 = s(a5, d5, lVar);
                            if (s5 == null) {
                                jArr2 = jArr3;
                            } else {
                                jArr2 = jArr3;
                                D s6 = s(a5, d5, g5);
                                if (s6 != null && !s5.equals(s6)) {
                                    i6 = d5;
                                    lVar3 = g5;
                                    D s7 = s(a5, c0468c2.d(), c0468c2.e());
                                    if (s7 == null) {
                                        r();
                                        throw null;
                                    }
                                    D d6 = b5.d(s6, s5, s7);
                                    if (d6 == null) {
                                        break loop0;
                                    }
                                    if (hashMap == null) {
                                        hashMap = new HashMap();
                                    }
                                    hashMap.put(s5, d6);
                                    hashMap = hashMap;
                                }
                            }
                            i6 = d5;
                            lVar3 = g5;
                        } else {
                            jArr2 = jArr3;
                            i6 = d5;
                            lVar3 = g5;
                        }
                        j5 >>= 8;
                        i10++;
                        i8 = 8;
                        jArr3 = jArr2;
                        d5 = i6;
                        g5 = lVar3;
                    }
                    jArr = jArr3;
                    i5 = d5;
                    lVar2 = g5;
                    if (i9 != i8) {
                        break;
                    }
                } else {
                    jArr = jArr3;
                    i5 = d5;
                    lVar2 = g5;
                }
                if (i7 == length) {
                    break;
                }
                i7++;
                jArr3 = jArr;
                d5 = i5;
                g5 = lVar2;
            }
            return hashMap;
        }
        return null;
    }

    public static final void d(AbstractC0472g abstractC0472g) {
        int i5;
        if (f7750c.e(abstractC0472g.d())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: id=");
        sb.append(abstractC0472g.d());
        sb.append(", disposed=");
        sb.append(abstractC0472g.f7726c);
        sb.append(", applied=");
        C0468c c0468c = abstractC0472g instanceof C0468c ? (C0468c) abstractC0472g : null;
        sb.append(c0468c != null ? Boolean.valueOf(c0468c.f7717m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (f7749b) {
            j jVar = f7752e;
            i5 = jVar.f7729a > 0 ? ((int[]) jVar.f7731c)[0] : -1;
        }
        sb.append(i5);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final l e(l lVar, int i5, int i6) {
        while (i5 < i6) {
            lVar = lVar.h(i5);
            i5++;
        }
        return lVar;
    }

    public static final Object f(B3.c cVar) {
        Object obj;
        C0987A c0987a;
        Object v4;
        AbstractC0472g abstractC0472g = f7757j;
        C3.l.d(abstractC0472g, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot");
        synchronized (f7749b) {
            try {
                obj = f7756i.get();
                c0987a = ((C0467b) obj).f7712h;
                if (c0987a != null) {
                    f7758k.addAndGet(1);
                }
                v4 = v((AbstractC0472g) obj, cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c0987a != null) {
            try {
                List list = f7754g;
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((B3.e) list.get(i5)).invoke(new P.f(c0987a), obj);
                }
            } finally {
                f7758k.addAndGet(-1);
            }
        }
        synchronized (f7749b) {
            g();
            if (c0987a != null) {
                Object[] objArr = c0987a.f11533b;
                long[] jArr = c0987a.f11532a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j5 = jArr[i6];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i7 = 8 - ((~(i6 - length)) >>> 31);
                            for (int i8 = 0; i8 < i7; i8++) {
                                if ((255 & j5) < 128) {
                                    q((B) objArr[(i6 << 3) + i8]);
                                }
                                j5 >>= 8;
                            }
                            if (i7 != 8) {
                                break;
                            }
                        }
                        if (i6 == length) {
                            break;
                        }
                        i6++;
                    }
                }
            }
        }
        return v4;
    }

    public static final void g() {
        C0182k c0182k = f7753f;
        int i5 = c0182k.f2630o;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i6 >= i5) {
                break;
            }
            Y0 y02 = ((Y0[]) c0182k.f2632q)[i6];
            if ((y02 != null ? y02.get() : null) != null && !(!p((B) r5))) {
                if (i7 != i6) {
                    ((Y0[]) c0182k.f2632q)[i7] = y02;
                    int[] iArr = (int[]) c0182k.f2631p;
                    iArr[i7] = iArr[i6];
                }
                i7++;
            }
            i6++;
        }
        for (int i8 = i7; i8 < i5; i8++) {
            ((Y0[]) c0182k.f2632q)[i8] = null;
            ((int[]) c0182k.f2631p)[i8] = 0;
        }
        if (i7 != i5) {
            c0182k.f2630o = i7;
        }
    }

    public static final AbstractC0472g h(AbstractC0472g abstractC0472g, B3.c cVar, boolean z4) {
        boolean z5 = abstractC0472g instanceof C0468c;
        if (z5 || abstractC0472g == null) {
            return new G(z5 ? (C0468c) abstractC0472g : null, cVar, null, false, z4);
        }
        return new H(abstractC0472g, cVar, z4);
    }

    public static final D i(D d5) {
        D s5;
        AbstractC0472g k5 = k();
        D s6 = s(d5, k5.d(), k5.e());
        if (s6 != null) {
            return s6;
        }
        synchronized (f7749b) {
            AbstractC0472g k6 = k();
            s5 = s(d5, k6.d(), k6.e());
        }
        if (s5 != null) {
            return s5;
        }
        r();
        throw null;
    }

    public static final D j(D d5, AbstractC0472g abstractC0472g) {
        D s5 = s(d5, abstractC0472g.d(), abstractC0472g.e());
        if (s5 != null) {
            return s5;
        }
        r();
        throw null;
    }

    public static final AbstractC0472g k() {
        AbstractC0472g abstractC0472g = (AbstractC0472g) f7748a.H();
        return abstractC0472g == null ? (AbstractC0472g) f7756i.get() : abstractC0472g;
    }

    public static final B3.c l(B3.c cVar, B3.c cVar2, boolean z4) {
        if (!z4) {
            cVar2 = null;
        }
        return (cVar == null || cVar2 == null || cVar == cVar2) ? cVar == null ? cVar2 : cVar : new C0466a(cVar, cVar2, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        r6 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.D m(X.D r12, X.B r13) {
        /*
            X.D r0 = r13.a()
            int r1 = X.n.f7751d
            X.j r2 = X.n.f7752e
            int r3 = r2.f7729a
            r4 = 0
            if (r3 <= 0) goto L13
            java.lang.Object r1 = r2.f7731c
            int[] r1 = (int[]) r1
            r1 = r1[r4]
        L13:
            r2 = 1
            int r1 = r1 - r2
            r3 = 0
            r5 = r3
        L17:
            if (r0 == 0) goto L59
            int r6 = r0.f7685a
            if (r6 != 0) goto L1f
        L1d:
            r3 = r0
            goto L59
        L1f:
            if (r6 == 0) goto L56
            if (r6 > r1) goto L56
            int r6 = r6 + 0
            r7 = 0
            r9 = 1
            r11 = 64
            if (r6 < 0) goto L37
            if (r6 >= r11) goto L37
            long r9 = r9 << r6
            long r9 = r9 & r7
            int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r6 == 0) goto L46
        L35:
            r6 = r2
            goto L47
        L37:
            if (r6 < r11) goto L46
            r11 = 128(0x80, float:1.794E-43)
            if (r6 >= r11) goto L46
            int r6 = r6 + (-64)
            long r9 = r9 << r6
            long r9 = r9 & r7
            int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r6 == 0) goto L46
            goto L35
        L46:
            r6 = r4
        L47:
            if (r6 != 0) goto L56
            if (r5 != 0) goto L4d
            r5 = r0
            goto L56
        L4d:
            int r1 = r0.f7685a
            int r2 = r5.f7685a
            if (r1 >= r2) goto L54
            goto L1d
        L54:
            r3 = r5
            goto L59
        L56:
            X.D r0 = r0.f7686b
            goto L17
        L59:
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == 0) goto L61
            r3.f7685a = r0
            goto L70
        L61:
            X.D r3 = r12.b()
            r3.f7685a = r0
            X.D r12 = r13.a()
            r3.f7686b = r12
            r13.e(r3)
        L70:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.n.m(X.D, X.B):X.D");
    }

    public static final void n(AbstractC0472g abstractC0472g, B b5) {
        abstractC0472g.s(abstractC0472g.h() + 1);
        B3.c i5 = abstractC0472g.i();
        if (i5 != null) {
            i5.invoke(b5);
        }
    }

    public static final D o(D d5, B b5, AbstractC0472g abstractC0472g, D d6) {
        D m2;
        if (abstractC0472g.g()) {
            abstractC0472g.n(b5);
        }
        int d7 = abstractC0472g.d();
        if (d6.f7685a == d7) {
            return d6;
        }
        synchronized (f7749b) {
            m2 = m(d5, b5);
        }
        m2.f7685a = d7;
        if (d6.f7685a != 1) {
            abstractC0472g.n(b5);
        }
        return m2;
    }

    public static final boolean p(B b5) {
        D d5;
        int i5 = f7751d;
        j jVar = f7752e;
        if (jVar.f7729a > 0) {
            i5 = ((int[]) jVar.f7731c)[0];
        }
        D d6 = null;
        D d7 = null;
        int i6 = 0;
        for (D a5 = b5.a(); a5 != null; a5 = a5.f7686b) {
            int i7 = a5.f7685a;
            if (i7 != 0) {
                if (i7 >= i5) {
                    i6++;
                } else if (d6 == null) {
                    i6++;
                    d6 = a5;
                } else {
                    if (i7 < d6.f7685a) {
                        d5 = d6;
                        d6 = a5;
                    } else {
                        d5 = a5;
                    }
                    if (d7 == null) {
                        d7 = b5.a();
                        D d8 = d7;
                        while (true) {
                            if (d7 == null) {
                                d7 = d8;
                                break;
                            }
                            int i8 = d7.f7685a;
                            if (i8 >= i5) {
                                break;
                            }
                            if (d8.f7685a < i8) {
                                d8 = d7;
                            }
                            d7 = d7.f7686b;
                        }
                    }
                    d6.f7685a = 0;
                    d6.a(d7);
                    d6 = d5;
                }
            }
        }
        return i6 > 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q(B b5) {
        if (p(b5)) {
            C0182k c0182k = f7753f;
            int i5 = c0182k.f2630o;
            int identityHashCode = System.identityHashCode(b5);
            int i6 = -1;
            if (i5 > 0) {
                int i7 = c0182k.f2630o - 1;
                int i8 = 0;
                while (true) {
                    if (i8 > i7) {
                        i6 = -(i8 + 1);
                        break;
                    }
                    int i9 = (i8 + i7) >>> 1;
                    int i10 = ((int[]) c0182k.f2631p)[i9];
                    if (i10 < identityHashCode) {
                        i8 = i9 + 1;
                    } else if (i10 > identityHashCode) {
                        i7 = i9 - 1;
                    } else {
                        Y0 y02 = ((Y0[]) c0182k.f2632q)[i9];
                        if (b5 == (y02 != null ? y02.get() : null)) {
                            i6 = i9;
                        } else {
                            int i11 = i9 - 1;
                            while (-1 < i11 && ((int[]) c0182k.f2631p)[i11] == identityHashCode) {
                                Y0 y03 = ((Y0[]) c0182k.f2632q)[i11];
                                if ((y03 != null ? y03.get() : null) == b5) {
                                    break;
                                } else {
                                    i11--;
                                }
                            }
                            int i12 = c0182k.f2630o;
                            i11 = i9 + 1;
                            while (true) {
                                if (i11 >= i12) {
                                    i11 = -(c0182k.f2630o + 1);
                                    break;
                                } else {
                                    if (((int[]) c0182k.f2631p)[i11] != identityHashCode) {
                                        i11 = -(i11 + 1);
                                        break;
                                    }
                                    Y0 y04 = ((Y0[]) c0182k.f2632q)[i11];
                                    if ((y04 != null ? y04.get() : null) == b5) {
                                        break;
                                    } else {
                                        i11++;
                                    }
                                }
                            }
                            i6 = i11;
                        }
                    }
                }
                if (i6 >= 0) {
                    return;
                }
            }
            int i13 = -(i6 + 1);
            Y0[] y0Arr = (Y0[]) c0182k.f2632q;
            int length = y0Arr.length;
            if (i5 == length) {
                int i14 = length * 2;
                Y0[] y0Arr2 = new Y0[i14];
                int[] iArr = new int[i14];
                int i15 = i13 + 1;
                AbstractC1304l.I(i15, i13, i5, y0Arr, y0Arr2);
                AbstractC1304l.L(0, i13, 6, (Y0[]) c0182k.f2632q, y0Arr2);
                AbstractC1304l.H(i15, i13, i5, (int[]) c0182k.f2631p, iArr);
                AbstractC1304l.K(0, i13, 6, (int[]) c0182k.f2631p, iArr);
                c0182k.f2632q = y0Arr2;
                c0182k.f2631p = iArr;
            } else {
                int i16 = i13 + 1;
                AbstractC1304l.I(i16, i13, i5, y0Arr, y0Arr);
                int[] iArr2 = (int[]) c0182k.f2631p;
                AbstractC1304l.H(i16, i13, i5, iArr2, iArr2);
            }
            ((Y0[]) c0182k.f2632q)[i13] = new WeakReference(b5);
            ((int[]) c0182k.f2631p)[i13] = identityHashCode;
            c0182k.f2630o++;
        }
    }

    public static final void r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied".toString());
    }

    public static final D s(D d5, int i5, l lVar) {
        D d6 = null;
        while (d5 != null) {
            int i6 = d5.f7685a;
            if (i6 != 0 && i6 <= i5 && !lVar.e(i6) && (d6 == null || d6.f7685a < d5.f7685a)) {
                d6 = d5;
            }
            d5 = d5.f7686b;
        }
        if (d6 != null) {
            return d6;
        }
        return null;
    }

    public static final D t(D d5, B b5) {
        D s5;
        AbstractC0472g k5 = k();
        B3.c f5 = k5.f();
        if (f5 != null) {
            f5.invoke(b5);
        }
        D s6 = s(d5, k5.d(), k5.e());
        if (s6 != null) {
            return s6;
        }
        synchronized (f7749b) {
            AbstractC0472g k6 = k();
            D a5 = b5.a();
            C3.l.d(a5, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9");
            s5 = s(a5, k6.d(), k6.e());
            if (s5 == null) {
                r();
                throw null;
            }
        }
        return s5;
    }

    public static final void u(int i5) {
        int i6;
        j jVar = f7752e;
        int i7 = ((int[]) jVar.f7733e)[i5];
        jVar.b(i7, jVar.f7729a - 1);
        jVar.f7729a--;
        int[] iArr = (int[]) jVar.f7731c;
        int i8 = iArr[i7];
        int i9 = i7;
        while (i9 > 0) {
            int i10 = ((i9 + 1) >> 1) - 1;
            if (iArr[i10] <= i8) {
                break;
            }
            jVar.b(i10, i9);
            i9 = i10;
        }
        int[] iArr2 = (int[]) jVar.f7731c;
        int i11 = jVar.f7729a >> 1;
        while (i7 < i11) {
            int i12 = (i7 + 1) << 1;
            int i13 = i12 - 1;
            if (i12 < jVar.f7729a && (i6 = iArr2[i12]) < iArr2[i13]) {
                if (i6 >= iArr2[i7]) {
                    break;
                }
                jVar.b(i12, i7);
                i7 = i12;
            } else {
                if (iArr2[i13] >= iArr2[i7]) {
                    break;
                }
                jVar.b(i13, i7);
                i7 = i13;
            }
        }
        ((int[]) jVar.f7733e)[i5] = jVar.f7730b;
        jVar.f7730b = i5;
    }

    public static final Object v(AbstractC0472g abstractC0472g, B3.c cVar) {
        Object invoke = cVar.invoke(f7750c.d(abstractC0472g.d()));
        synchronized (f7749b) {
            int i5 = f7751d;
            f7751d = i5 + 1;
            l d5 = f7750c.d(abstractC0472g.d());
            f7750c = d5;
            f7756i.set(new C0467b(i5, d5));
            abstractC0472g.c();
            f7750c = f7750c.h(i5);
        }
        return invoke;
    }

    public static final D w(D d5, B b5, AbstractC0472g abstractC0472g) {
        D s5;
        if (abstractC0472g.g()) {
            abstractC0472g.n(b5);
        }
        int d6 = abstractC0472g.d();
        D s6 = s(d5, d6, abstractC0472g.e());
        if (s6 == null) {
            r();
            throw null;
        }
        if (s6.f7685a == abstractC0472g.d()) {
            return s6;
        }
        synchronized (f7749b) {
            s5 = s(b5.a(), d6, abstractC0472g.e());
            if (s5 == null) {
                r();
                throw null;
            }
            if (s5.f7685a != d6) {
                D m2 = m(s5, b5);
                m2.a(s5);
                m2.f7685a = abstractC0472g.d();
                s5 = m2;
            }
        }
        if (s6.f7685a != 1) {
            abstractC0472g.n(b5);
        }
        return s5;
    }
}
