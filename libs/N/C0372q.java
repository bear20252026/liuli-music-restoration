package N;

import A2.C0032v;
import C.C0093p0;
import O.C0421a;
import O.C0422b;
import O.C0423c;
import O.C0425e;
import a.AbstractC0474a;
import android.os.Trace;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import m.AbstractC0992F;
import m.C0987A;
import m.C1009n;
import m.C1011p;
import p3.AbstractC1311s;

/* renamed from: N.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0372q {

    /* renamed from: A, reason: collision with root package name */
    public int f5666A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f5667B;

    /* renamed from: C, reason: collision with root package name */
    public final C0370p f5668C;

    /* renamed from: D, reason: collision with root package name */
    public final L1.c f5669D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f5670E;

    /* renamed from: F, reason: collision with root package name */
    public D0 f5671F;

    /* renamed from: G, reason: collision with root package name */
    public E0 f5672G;
    public G0 H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public InterfaceC0365m0 f5673J;

    /* renamed from: K, reason: collision with root package name */
    public C0421a f5674K;

    /* renamed from: L, reason: collision with root package name */
    public final C0422b f5675L;

    /* renamed from: M, reason: collision with root package name */
    public C0344c f5676M;

    /* renamed from: N, reason: collision with root package name */
    public C0423c f5677N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f5678O;

    /* renamed from: P, reason: collision with root package name */
    public int f5679P;

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0348e f5680a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0375s f5681b;

    /* renamed from: c, reason: collision with root package name */
    public final E0 f5682c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f5683d;

    /* renamed from: e, reason: collision with root package name */
    public final C0421a f5684e;

    /* renamed from: f, reason: collision with root package name */
    public final C0421a f5685f;

    /* renamed from: g, reason: collision with root package name */
    public final C0381v f5686g;

    /* renamed from: i, reason: collision with root package name */
    public C0363l0 f5688i;

    /* renamed from: j, reason: collision with root package name */
    public int f5689j;

    /* renamed from: k, reason: collision with root package name */
    public int f5690k;

    /* renamed from: l, reason: collision with root package name */
    public int f5691l;

    /* renamed from: n, reason: collision with root package name */
    public int[] f5693n;

    /* renamed from: o, reason: collision with root package name */
    public C1009n f5694o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f5695p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f5696q;

    /* renamed from: u, reason: collision with root package name */
    public C0032v f5700u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f5701v;

    /* renamed from: x, reason: collision with root package name */
    public boolean f5703x;

    /* renamed from: z, reason: collision with root package name */
    public int f5705z;

    /* renamed from: h, reason: collision with root package name */
    public final L1.c f5687h = new L1.c(1);

    /* renamed from: m, reason: collision with root package name */
    public final N f5692m = new N();

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f5697r = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    public final N f5698s = new N();

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC0365m0 f5699t = V.d.f7326q;

    /* renamed from: w, reason: collision with root package name */
    public final N f5702w = new N();

    /* renamed from: y, reason: collision with root package name */
    public int f5704y = -1;

    public C0372q(y0.q0 q0Var, AbstractC0375s abstractC0375s, E0 e02, m.z zVar, C0421a c0421a, C0421a c0421a2, C0381v c0381v) {
        this.f5680a = q0Var;
        this.f5681b = abstractC0375s;
        this.f5682c = e02;
        this.f5683d = zVar;
        this.f5684e = c0421a;
        this.f5685f = c0421a2;
        this.f5686g = c0381v;
        this.f5667B = abstractC0375s.e() || abstractC0375s.c();
        this.f5668C = new C0370p(0, this);
        this.f5669D = new L1.c(1);
        D0 e5 = e02.e();
        e5.c();
        this.f5671F = e5;
        E0 e03 = new E0();
        if (abstractC0375s.e()) {
            e03.d();
        }
        if (abstractC0375s.c()) {
            e03.f5498w = new C1011p();
        }
        this.f5672G = e03;
        G0 g5 = e03.g();
        g5.e(true);
        this.H = g5;
        this.f5675L = new C0422b(this, c0421a);
        D0 e6 = this.f5672G.e();
        try {
            C0344c a5 = e6.a(0);
            e6.c();
            this.f5676M = a5;
            this.f5677N = new C0423c();
        } catch (Throwable th) {
            e6.c();
            throw th;
        }
    }

    public static final int P(int i5, int i6, C0372q c0372q, boolean z4) {
        D0 d02 = c0372q.f5671F;
        int[] iArr = d02.f5470b;
        int i7 = i5 * 5;
        if (!((iArr[i7 + 1] & 134217728) != 0)) {
            if (!C0346d.h(iArr, i5)) {
                if (C0346d.m(iArr, i5)) {
                    return 1;
                }
                return C0346d.o(iArr, i5);
            }
            int i8 = iArr[i7 + 3] + i5;
            int i9 = 0;
            for (int i10 = i5 + 1; i10 < i8; i10 += iArr[(i10 * 5) + 3]) {
                boolean m2 = C0346d.m(iArr, i10);
                C0422b c0422b = c0372q.f5675L;
                if (m2) {
                    c0422b.g();
                    Object i11 = d02.i(i10);
                    c0422b.g();
                    c0422b.f6149h.f4874n.add(i11);
                }
                i9 += P(i10, m2 ? 0 : i6 + i9, c0372q, m2 || z4);
                if (m2) {
                    c0422b.g();
                    c0422b.e();
                }
            }
            if (C0346d.m(iArr, i5)) {
                return 1;
            }
            return i9;
        }
        int i12 = iArr[i7];
        Object j5 = d02.j(iArr, i5);
        if (i12 != 206 || !C3.l.a(j5, C0346d.f5614e)) {
            if (C0346d.m(iArr, i5)) {
                return 1;
            }
            return C0346d.o(iArr, i5);
        }
        Object g5 = d02.g(i5, 0);
        C0366n c0366n = g5 instanceof C0366n ? (C0366n) g5 : null;
        if (c0366n != null) {
            for (C0372q c0372q2 : c0366n.f5652n.f5658e) {
                C0422b c0422b2 = c0372q2.f5675L;
                E0 e02 = c0372q2.f5682c;
                if (e02.f5490o > 0 && C0346d.h(e02.f5489n, 0)) {
                    C0421a c0421a = new C0421a();
                    c0372q2.f5674K = c0421a;
                    D0 e5 = e02.e();
                    try {
                        c0372q2.f5671F = e5;
                        C0421a c0421a2 = c0422b2.f6143b;
                        try {
                            c0422b2.f6143b = c0421a;
                            c0372q2.O(0);
                            c0422b2.f();
                            if (c0422b2.f6144c) {
                                C0421a c0421a3 = c0422b2.f6143b;
                                c0421a3.getClass();
                                c0421a3.f6141o.N(O.A.f6125c);
                                if (c0422b2.f6144c) {
                                    c0422b2.h(false);
                                    c0422b2.h(false);
                                    C0421a c0421a4 = c0422b2.f6143b;
                                    c0421a4.getClass();
                                    c0421a4.f6141o.N(O.m.f6165c);
                                    c0422b2.f6144c = false;
                                }
                            }
                            c0422b2.f6143b = c0421a2;
                        } catch (Throwable th) {
                            c0422b2.f6143b = c0421a2;
                            throw th;
                        }
                    } finally {
                        e5.c();
                    }
                }
                c0372q.f5681b.m(c0372q2.f5686g);
            }
        }
        return C0346d.o(iArr, i5);
    }

    public static final void b(C0372q c0372q, InterfaceC0365m0 interfaceC0365m0, Object obj) {
        c0372q.T(null, 126665345, null, 0);
        c0372q.F();
        c0372q.i0(obj);
        int i5 = c0372q.f5679P;
        try {
            c0372q.f5679P = 126665345;
            if (c0372q.f5678O) {
                G0.u(c0372q.H);
            }
            boolean z4 = (c0372q.f5678O || C3.l.a(c0372q.f5671F.e(), interfaceC0365m0)) ? false : true;
            if (z4) {
                c0372q.L(interfaceC0365m0);
            }
            c0372q.T(C0346d.f5612c, 202, interfaceC0365m0, 0);
            c0372q.f5673J = null;
            boolean z5 = c0372q.f5701v;
            c0372q.f5701v = z4;
            C0346d.L(c0372q, new V.a(316014703, new C0093p0(3, obj), true));
            c0372q.f5701v = z5;
            c0372q.q(false);
            c0372q.f5673J = null;
            c0372q.f5679P = i5;
            c0372q.q(false);
        } catch (Throwable th) {
            c0372q.q(false);
            c0372q.f5673J = null;
            c0372q.f5679P = i5;
            c0372q.q(false);
            throw th;
        }
    }

    public final C0374r0 A() {
        if (this.f5705z == 0) {
            L1.c cVar = this.f5669D;
            if (!cVar.f4874n.isEmpty()) {
                return (C0374r0) cVar.f4874n.get(r0.size() - 1);
            }
        }
        return null;
    }

    public final boolean B() {
        C0374r0 A4;
        return (D() && !this.f5701v && ((A4 = A()) == null || (A4.f5712a & 4) == 0)) ? false : true;
    }

    public final boolean C() {
        return this.f5678O;
    }

    public final boolean D() {
        C0374r0 A4;
        return (this.f5678O || this.f5703x || this.f5701v || (A4 = A()) == null || (A4.f5712a & 8) != 0) ? false : true;
    }

    public final void E(ArrayList arrayList) {
        C0421a c0421a = this.f5685f;
        C0422b c0422b = this.f5675L;
        C0421a c0421a2 = c0422b.f6143b;
        try {
            c0422b.f6143b = c0421a;
            c0421a.getClass();
            c0421a.f6141o.N(O.y.f6181c);
            if (arrayList.size() <= 0) {
                C0421a c0421a3 = c0422b.f6143b;
                c0421a3.getClass();
                c0421a3.f6141o.N(O.n.f6166c);
                c0422b.f6147f = 0;
                return;
            }
            o3.j jVar = (o3.j) arrayList.get(0);
            Y y2 = (Y) jVar.f13145n;
            y2.getClass();
            y2.getClass();
            throw null;
        } finally {
            c0422b.f6143b = c0421a2;
        }
    }

    public final Object F() {
        boolean z4 = this.f5678O;
        V v4 = C0364m.f5651a;
        if (z4) {
            l0();
            return v4;
        }
        Object h5 = this.f5671F.h();
        return (!this.f5703x || (h5 instanceof C0366n)) ? h5 : v4;
    }

    public final int G(int i5) {
        int p4 = C0346d.p(this.f5671F.f5470b, i5) + 1;
        int i6 = 0;
        while (p4 < i5) {
            if (!C0346d.l(this.f5671F.f5470b, p4)) {
                i6++;
            }
            p4 += C0346d.j(this.f5671F.f5470b, p4);
        }
        return i6;
    }

    public final boolean H(C0032v c0032v) {
        C0421a c0421a = this.f5684e;
        if (!c0421a.f6141o.K()) {
            C0346d.y("Expected applyChanges() to have been called");
            throw null;
        }
        if (((m.x) c0032v.f311n).f11634e <= 0 && !(!this.f5697r.isEmpty())) {
            return false;
        }
        o(c0032v, null);
        return c0421a.f6141o.L();
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        if (r10 == null) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object I(N.C0381v r9, N.C0381v r10, java.lang.Integer r11, java.util.List r12, B3.a r13) {
        /*
            r8 = this;
            boolean r0 = r8.f5670E
            int r1 = r8.f5689j
            r2 = 1
            r8.f5670E = r2     // Catch: java.lang.Throwable -> L24
            r2 = 0
            r8.f5689j = r2     // Catch: java.lang.Throwable -> L24
            int r3 = r12.size()     // Catch: java.lang.Throwable -> L24
            r4 = r2
        Lf:
            r5 = 0
            if (r4 >= r3) goto L2c
            java.lang.Object r6 = r12.get(r4)     // Catch: java.lang.Throwable -> L24
            o3.j r6 = (o3.j) r6     // Catch: java.lang.Throwable -> L24
            java.lang.Object r7 = r6.f13145n     // Catch: java.lang.Throwable -> L24
            N.r0 r7 = (N.C0374r0) r7     // Catch: java.lang.Throwable -> L24
            java.lang.Object r6 = r6.f13146o     // Catch: java.lang.Throwable -> L24
            if (r6 == 0) goto L26
            r8.d0(r7, r6)     // Catch: java.lang.Throwable -> L24
            goto L29
        L24:
            r9 = move-exception
            goto L62
        L26:
            r8.d0(r7, r5)     // Catch: java.lang.Throwable -> L24
        L29:
            int r4 = r4 + 1
            goto Lf
        L2c:
            if (r9 == 0) goto L59
            if (r11 == 0) goto L35
            int r11 = r11.intValue()     // Catch: java.lang.Throwable -> L24
            goto L36
        L35:
            r11 = -1
        L36:
            if (r10 == 0) goto L53
            boolean r12 = r10.equals(r9)     // Catch: java.lang.Throwable -> L24
            if (r12 != 0) goto L53
            if (r11 < 0) goto L53
            r9.f5743C = r10     // Catch: java.lang.Throwable -> L24
            r9.f5744D = r11     // Catch: java.lang.Throwable -> L24
            java.lang.Object r10 = r13.a()     // Catch: java.lang.Throwable -> L4d
            r9.f5743C = r5     // Catch: java.lang.Throwable -> L24
            r9.f5744D = r2     // Catch: java.lang.Throwable -> L24
            goto L57
        L4d:
            r10 = move-exception
            r9.f5743C = r5     // Catch: java.lang.Throwable -> L24
            r9.f5744D = r2     // Catch: java.lang.Throwable -> L24
            throw r10     // Catch: java.lang.Throwable -> L24
        L53:
            java.lang.Object r10 = r13.a()     // Catch: java.lang.Throwable -> L24
        L57:
            if (r10 != 0) goto L5d
        L59:
            java.lang.Object r10 = r13.a()     // Catch: java.lang.Throwable -> L24
        L5d:
            r8.f5670E = r0
            r8.f5689j = r1
            return r10
        L62:
            r8.f5670E = r0
            r8.f5689j = r1
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: N.C0372q.I(N.v, N.v, java.lang.Integer, java.util.List, B3.a):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0037, code lost:
    
        if (r10.f5554b < r3) goto L11;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J() {
        /*
            Method dump skipped, instructions count: 781
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N.C0372q.J():void");
    }

    public final void K() {
        O(this.f5671F.f5475g);
        C0422b c0422b = this.f5675L;
        c0422b.h(false);
        C0372q c0372q = c0422b.f6142a;
        D0 d02 = c0372q.f5671F;
        if (d02.f5471c > 0) {
            int i5 = d02.f5477i;
            N n5 = c0422b.f6145d;
            int i6 = n5.f5548b;
            if ((i6 > 0 ? n5.f5547a[i6 - 1] : -2) != i5) {
                if (!c0422b.f6144c && c0422b.f6146e) {
                    c0422b.h(false);
                    C0421a c0421a = c0422b.f6143b;
                    c0421a.getClass();
                    c0421a.f6141o.N(O.p.f6168c);
                    c0422b.f6144c = true;
                }
                if (i5 > 0) {
                    C0344c a5 = d02.a(i5);
                    n5.b(i5);
                    c0422b.h(false);
                    C0421a c0421a2 = c0422b.f6143b;
                    c0421a2.getClass();
                    O.o oVar = O.o.f6167c;
                    O.H h5 = c0421a2.f6141o;
                    h5.O(oVar);
                    AbstractC0474a.H(h5, 0, a5);
                    int i7 = h5.f6139u;
                    int i8 = oVar.f6131a;
                    int H = O.H.H(h5, i8);
                    int i9 = oVar.f6132b;
                    if (i7 != H || h5.f6140v != O.H.H(h5, i9)) {
                        StringBuilder sb = new StringBuilder();
                        int i10 = 0;
                        for (int i11 = 0; i11 < i8; i11++) {
                            if (((1 << i11) & h5.f6139u) != 0) {
                                if (i10 > 0) {
                                    sb.append(", ");
                                }
                                sb.append(oVar.b(i11));
                                i10++;
                            }
                        }
                        String sb2 = sb.toString();
                        StringBuilder m2 = B1.s.m(sb2, "StringBuilder().apply(builderAction).toString()");
                        int i12 = 0;
                        for (int i13 = 0; i13 < i9; i13++) {
                            if (((1 << i13) & h5.f6140v) != 0) {
                                if (i10 > 0) {
                                    m2.append(", ");
                                }
                                m2.append(oVar.c(i13));
                                i12++;
                            }
                        }
                        String sb3 = m2.toString();
                        C3.l.e(sb3, "StringBuilder().apply(builderAction).toString()");
                        StringBuilder sb4 = new StringBuilder("Error while pushing ");
                        sb4.append(oVar);
                        sb4.append(". Not all arguments were provided. Missing ");
                        B1.s.s(sb4, i10, " int arguments (", sb2, ") and ");
                        B1.s.u(sb4, i12, " object arguments (", sb3, ").");
                        throw null;
                    }
                    c0422b.f6144c = true;
                }
            }
        }
        C0421a c0421a3 = c0422b.f6143b;
        c0421a3.getClass();
        c0421a3.f6141o.N(O.w.f6179c);
        int i14 = c0422b.f6147f;
        D0 d03 = c0372q.f5671F;
        c0422b.f6147f = C0346d.j(d03.f5470b, d03.f5475g) + i14;
    }

    public final void L(InterfaceC0365m0 interfaceC0365m0) {
        C0032v c0032v = this.f5700u;
        if (c0032v == null) {
            c0032v = new C0032v(19);
            this.f5700u = c0032v;
        }
        ((SparseArray) c0032v.f311n).put(this.f5671F.f5475g, interfaceC0365m0);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x008a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void M(int r8, int r9, int r10) {
        /*
            r7 = this;
            N.D0 r0 = r7.f5671F
            if (r8 != r9) goto L7
        L4:
            r10 = r8
            goto L79
        L7:
            if (r8 == r10) goto L79
            if (r9 != r10) goto Ld
            goto L79
        Ld:
            int[] r1 = r0.f5470b
            int r1 = N.C0346d.p(r1, r8)
            if (r1 != r9) goto L18
            r10 = r9
            goto L79
        L18:
            int[] r1 = r0.f5470b
            int r2 = N.C0346d.p(r1, r9)
            if (r2 != r8) goto L21
            goto L4
        L21:
            int r2 = r8 * 5
            int r2 = r2 + 2
            r2 = r1[r2]
            int r3 = r9 * 5
            int r3 = r3 + 2
            r3 = r1[r3]
            if (r2 != r3) goto L31
            r10 = r2
            goto L79
        L31:
            r2 = 0
            r3 = r8
            r4 = r2
        L34:
            if (r3 <= 0) goto L3f
            if (r3 == r10) goto L3f
            int r3 = N.C0346d.p(r1, r3)
            int r4 = r4 + 1
            goto L34
        L3f:
            r3 = r9
            r5 = r2
        L41:
            if (r3 <= 0) goto L4c
            if (r3 == r10) goto L4c
            int r3 = N.C0346d.p(r1, r3)
            int r5 = r5 + 1
            goto L41
        L4c:
            int r10 = r4 - r5
            r6 = r8
            r3 = r2
        L50:
            if (r3 >= r10) goto L5b
            int r6 = r6 * 5
            int r6 = r6 + 2
            r6 = r1[r6]
            int r3 = r3 + 1
            goto L50
        L5b:
            int r5 = r5 - r4
            r10 = r9
        L5d:
            if (r2 >= r5) goto L68
            int r10 = r10 * 5
            int r10 = r10 + 2
            r10 = r1[r10]
            int r2 = r2 + 1
            goto L5d
        L68:
            r2 = r10
            r10 = r6
        L6a:
            if (r10 == r2) goto L79
            int r10 = r10 * 5
            int r10 = r10 + 2
            r10 = r1[r10]
            int r2 = r2 * 5
            int r2 = r2 + 2
            r2 = r1[r2]
            goto L6a
        L79:
            if (r8 <= 0) goto L91
            if (r8 == r10) goto L91
            int[] r1 = r0.f5470b
            boolean r1 = N.C0346d.m(r1, r8)
            if (r1 == 0) goto L8a
            O.b r1 = r7.f5675L
            r1.e()
        L8a:
            int[] r1 = r0.f5470b
            int r8 = N.C0346d.p(r1, r8)
            goto L79
        L91:
            r7.p(r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: N.C0372q.M(int, int, int):void");
    }

    public final Object N() {
        boolean z4 = this.f5678O;
        V v4 = C0364m.f5651a;
        if (z4) {
            l0();
            return v4;
        }
        Object h5 = this.f5671F.h();
        return (!this.f5703x || (h5 instanceof C0366n)) ? h5 instanceof A0 ? ((A0) h5).f5459a : h5 : v4;
    }

    public final void O(int i5) {
        P(i5, 0, this, false);
        this.f5675L.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Q() {
        /*
            r12 = this;
            java.util.ArrayList r0 = r12.f5697r
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L15
            int r0 = r12.f5690k
            N.D0 r1 = r12.f5671F
            int r1 = r1.l()
            int r1 = r1 + r0
            r12.f5690k = r1
            goto Ldf
        L15:
            N.D0 r0 = r12.f5671F
            int r1 = r0.f()
            int r2 = r0.f5475g
            int r3 = r0.f5476h
            r4 = 0
            int[] r5 = r0.f5470b
            if (r2 >= r3) goto L29
            java.lang.Object r2 = r0.j(r5, r2)
            goto L2a
        L29:
            r2 = r4
        L2a:
            java.lang.Object r3 = r0.e()
            int r6 = r12.f5691l
            N.V r7 = N.C0364m.f5651a
            r8 = 207(0xcf, float:2.9E-43)
            r9 = 3
            if (r2 != 0) goto L63
            if (r3 == 0) goto L54
            if (r1 != r8) goto L54
            boolean r10 = r3.equals(r7)
            if (r10 != 0) goto L54
            int r10 = r3.hashCode()
            int r11 = r12.f5679P
            int r11 = java.lang.Integer.rotateLeft(r11, r9)
            r10 = r10 ^ r11
            int r10 = java.lang.Integer.rotateLeft(r10, r9)
            r10 = r10 ^ r6
            r12.f5679P = r10
            goto L7f
        L54:
            int r10 = r12.f5679P
            int r10 = java.lang.Integer.rotateLeft(r10, r9)
            r10 = r10 ^ r1
            int r10 = java.lang.Integer.rotateLeft(r10, r9)
            r10 = r10 ^ r6
        L60:
            r12.f5679P = r10
            goto L7f
        L63:
            boolean r10 = r2 instanceof java.lang.Enum
            if (r10 == 0) goto L7a
            r10 = r2
            java.lang.Enum r10 = (java.lang.Enum) r10
            int r10 = r10.ordinal()
        L6e:
            int r11 = r12.f5679P
            int r11 = java.lang.Integer.rotateLeft(r11, r9)
            r10 = r10 ^ r11
            int r10 = java.lang.Integer.rotateLeft(r10, r9)
            goto L60
        L7a:
            int r10 = r2.hashCode()
            goto L6e
        L7f:
            int r10 = r0.f5475g
            boolean r5 = N.C0346d.m(r5, r10)
            r12.W(r4, r5)
            r12.J()
            r0.d()
            if (r2 != 0) goto Lc4
            if (r3 == 0) goto Lb1
            if (r1 != r8) goto Lb1
            boolean r0 = r3.equals(r7)
            if (r0 != 0) goto Lb1
            int r0 = r3.hashCode()
            int r1 = r12.f5679P
            r1 = r1 ^ r6
            int r1 = java.lang.Integer.rotateRight(r1, r9)
            int r0 = java.lang.Integer.hashCode(r0)
            r0 = r0 ^ r1
            int r0 = java.lang.Integer.rotateRight(r0, r9)
            r12.f5679P = r0
            goto Ldf
        Lb1:
            int r0 = r12.f5679P
            r0 = r0 ^ r6
            int r0 = java.lang.Integer.rotateRight(r0, r9)
            int r1 = java.lang.Integer.hashCode(r1)
            r0 = r0 ^ r1
        Lbd:
            int r0 = java.lang.Integer.rotateRight(r0, r9)
            r12.f5679P = r0
            goto Ldf
        Lc4:
            boolean r0 = r2 instanceof java.lang.Enum
            if (r0 == 0) goto Lda
            java.lang.Enum r2 = (java.lang.Enum) r2
            int r0 = r2.ordinal()
        Lce:
            int r1 = r12.f5679P
            int r1 = java.lang.Integer.rotateRight(r1, r9)
            int r0 = java.lang.Integer.hashCode(r0)
            r0 = r0 ^ r1
            goto Lbd
        Lda:
            int r0 = r2.hashCode()
            goto Lce
        Ldf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: N.C0372q.Q():void");
    }

    public final void R() {
        D0 d02 = this.f5671F;
        int i5 = d02.f5477i;
        this.f5690k = i5 >= 0 ? C0346d.o(d02.f5470b, i5) : 0;
        this.f5671F.m();
    }

    public final void S() {
        if (this.f5690k != 0) {
            C0346d.y("No nodes can be emitted before calling skipAndEndGroup");
            throw null;
        }
        C0374r0 A4 = A();
        if (A4 != null) {
            A4.f5712a |= 16;
        }
        if (this.f5697r.isEmpty()) {
            R();
        } else {
            J();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T(java.lang.Object r27, int r28, java.lang.Object r29, int r30) {
        /*
            Method dump skipped, instructions count: 1165
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N.C0372q.T(java.lang.Object, int, java.lang.Object, int):void");
    }

    public final void U() {
        T(null, -127, null, 0);
    }

    public final void V(int i5, C0345c0 c0345c0) {
        T(c0345c0, i5, null, 0);
    }

    public final void W(Object obj, boolean z4) {
        if (z4) {
            D0 d02 = this.f5671F;
            if (d02.f5479k <= 0) {
                if (C0346d.m(d02.f5470b, d02.f5475g)) {
                    d02.n();
                    return;
                } else {
                    C0346d.a0("Expected a node group");
                    throw null;
                }
            }
            return;
        }
        if (obj != null && this.f5671F.e() != obj) {
            C0422b c0422b = this.f5675L;
            c0422b.getClass();
            c0422b.h(false);
            C0421a c0421a = c0422b.f6143b;
            c0421a.getClass();
            O.C c5 = O.C.f6127c;
            O.H h5 = c0421a.f6141o;
            h5.O(c5);
            AbstractC0474a.H(h5, 0, obj);
            int i5 = h5.f6139u;
            int i6 = c5.f6131a;
            int H = O.H.H(h5, i6);
            int i7 = c5.f6132b;
            if (i5 != H || h5.f6140v != O.H.H(h5, i7)) {
                StringBuilder sb = new StringBuilder();
                int i8 = 0;
                for (int i9 = 0; i9 < i6; i9++) {
                    if (((1 << i9) & h5.f6139u) != 0) {
                        if (i8 > 0) {
                            sb.append(", ");
                        }
                        sb.append(c5.b(i9));
                        i8++;
                    }
                }
                String sb2 = sb.toString();
                StringBuilder m2 = B1.s.m(sb2, "StringBuilder().apply(builderAction).toString()");
                int i10 = 0;
                for (int i11 = 0; i11 < i7; i11++) {
                    if (((1 << i11) & h5.f6140v) != 0) {
                        if (i8 > 0) {
                            m2.append(", ");
                        }
                        m2.append(c5.c(i11));
                        i10++;
                    }
                }
                String sb3 = m2.toString();
                C3.l.e(sb3, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb4 = new StringBuilder("Error while pushing ");
                sb4.append(c5);
                sb4.append(". Not all arguments were provided. Missing ");
                B1.s.s(sb4, i8, " int arguments (", sb2, ") and ");
                B1.s.u(sb4, i10, " object arguments (", sb3, ").");
                throw null;
            }
        }
        this.f5671F.n();
    }

    public final void X(int i5) {
        int i6;
        int i7;
        if (this.f5688i != null) {
            T(null, i5, null, 0);
            return;
        }
        l0();
        this.f5679P = this.f5691l ^ Integer.rotateLeft(Integer.rotateLeft(this.f5679P, 3) ^ i5, 3);
        this.f5691l++;
        D0 d02 = this.f5671F;
        boolean z4 = this.f5678O;
        V v4 = C0364m.f5651a;
        if (z4) {
            d02.f5479k++;
            this.H.L(i5, v4, v4, false);
            w(false, null);
            return;
        }
        if (d02.f() == i5 && ((i7 = d02.f5475g) >= d02.f5476h || !C0346d.l(d02.f5470b, i7))) {
            d02.n();
            w(false, null);
            return;
        }
        if (d02.f5479k <= 0 && (i6 = d02.f5475g) != d02.f5476h) {
            int i8 = this.f5689j;
            K();
            this.f5675L.i(i8, d02.l());
            C0346d.q(i6, d02.f5475g, this.f5697r);
        }
        d02.f5479k++;
        this.f5678O = true;
        this.f5673J = null;
        if (this.H.f5529w) {
            G0 g5 = this.f5672G.g();
            this.H = g5;
            g5.G();
            this.I = false;
            this.f5673J = null;
        }
        G0 g02 = this.H;
        g02.d();
        int i9 = g02.f5526t;
        g02.L(i5, v4, v4, false);
        this.f5676M = g02.b(i9);
        w(false, null);
    }

    public final void Y(int i5) {
        T(null, i5, null, 0);
    }

    public final C0372q Z(int i5) {
        C0374r0 c0374r0;
        X(i5);
        boolean z4 = this.f5678O;
        L1.c cVar = this.f5669D;
        C0381v c0381v = this.f5686g;
        if (z4) {
            C3.l.d(c0381v, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            C0374r0 c0374r02 = new C0374r0(c0381v);
            cVar.f4874n.add(c0374r02);
            i0(c0374r02);
            c0374r02.f5716e = this.f5666A;
            c0374r02.f5712a &= -17;
        } else {
            ArrayList arrayList = this.f5697r;
            int H = C0346d.H(this.f5671F.f5477i, arrayList);
            O o5 = H >= 0 ? (O) arrayList.remove(H) : null;
            Object h5 = this.f5671F.h();
            if (C3.l.a(h5, C0364m.f5651a)) {
                C3.l.d(c0381v, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
                c0374r0 = new C0374r0(c0381v);
                i0(c0374r0);
            } else {
                C3.l.d(h5, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                c0374r0 = (C0374r0) h5;
            }
            if (o5 == null) {
                int i6 = c0374r0.f5712a;
                boolean z5 = (i6 & 64) != 0;
                if (z5) {
                    c0374r0.f5712a = i6 & (-65);
                }
                if (!z5) {
                    c0374r0.f5712a &= -9;
                    cVar.f4874n.add(c0374r0);
                    c0374r0.f5716e = this.f5666A;
                    c0374r0.f5712a &= -17;
                }
            }
            c0374r0.f5712a |= 8;
            cVar.f4874n.add(c0374r0);
            c0374r0.f5716e = this.f5666A;
            c0374r0.f5712a &= -17;
        }
        return this;
    }

    public final void a() {
        j();
        this.f5687h.f4874n.clear();
        this.f5692m.f5548b = 0;
        this.f5698s.f5548b = 0;
        this.f5702w.f5548b = 0;
        this.f5700u = null;
        C0423c c0423c = this.f5677N;
        c0423c.f6155p.I();
        c0423c.f6154o.I();
        this.f5679P = 0;
        this.f5705z = 0;
        this.f5696q = false;
        this.f5678O = false;
        this.f5703x = false;
        this.f5670E = false;
        this.f5704y = -1;
        D0 d02 = this.f5671F;
        if (!d02.f5474f) {
            d02.c();
        }
        if (this.H.f5529w) {
            return;
        }
        x();
    }

    public final void a0(Object obj) {
        if (!this.f5678O && this.f5671F.f() == 207 && !C3.l.a(this.f5671F.e(), obj) && this.f5704y < 0) {
            this.f5704y = this.f5671F.f5475g;
            this.f5703x = true;
        }
        T(null, 207, obj, 0);
    }

    public final void b0() {
        T(null, 125, null, 2);
        this.f5696q = true;
    }

    public final void c(Object obj, B3.e eVar) {
        int i5 = 0;
        if (this.f5678O) {
            C0423c c0423c = this.f5677N;
            c0423c.getClass();
            O.D d5 = O.D.f6128c;
            O.H h5 = c0423c.f6154o;
            h5.O(d5);
            AbstractC0474a.H(h5, 0, obj);
            C3.l.d(eVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
            C3.z.d(2, eVar);
            AbstractC0474a.H(h5, 1, eVar);
            int i6 = h5.f6139u;
            int i7 = d5.f6131a;
            int H = O.H.H(h5, i7);
            int i8 = d5.f6132b;
            if (i6 == H && h5.f6140v == O.H.H(h5, i8)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i9 = 0;
            while (i9 < i7) {
                int i10 = i7;
                if (((1 << i9) & h5.f6139u) != 0) {
                    if (i5 > 0) {
                        sb.append(", ");
                    }
                    sb.append(d5.b(i9));
                    i5++;
                }
                i9++;
                i7 = i10;
            }
            String sb2 = sb.toString();
            StringBuilder m2 = B1.s.m(sb2, "StringBuilder().apply(builderAction).toString()");
            int i11 = 0;
            int i12 = 0;
            while (i12 < i8) {
                int i13 = i8;
                if (((1 << i12) & h5.f6140v) != 0) {
                    if (i5 > 0) {
                        m2.append(", ");
                    }
                    m2.append(d5.c(i12));
                    i11++;
                }
                i12++;
                i8 = i13;
            }
            String sb3 = m2.toString();
            C3.l.e(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(d5);
            sb4.append(". Not all arguments were provided. Missing ");
            B1.s.s(sb4, i5, " int arguments (", sb2, ") and ");
            B1.s.u(sb4, i11, " object arguments (", sb3, ").");
            throw null;
        }
        C0422b c0422b = this.f5675L;
        c0422b.f();
        C0421a c0421a = c0422b.f6143b;
        c0421a.getClass();
        O.D d6 = O.D.f6128c;
        O.H h6 = c0421a.f6141o;
        h6.O(d6);
        int i14 = 0;
        AbstractC0474a.H(h6, 0, obj);
        C3.l.d(eVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        C3.z.d(2, eVar);
        AbstractC0474a.H(h6, 1, eVar);
        int i15 = h6.f6139u;
        int i16 = d6.f6131a;
        int H2 = O.H.H(h6, i16);
        int i17 = d6.f6132b;
        if (i15 == H2 && h6.f6140v == O.H.H(h6, i17)) {
            return;
        }
        StringBuilder sb5 = new StringBuilder();
        for (int i18 = 0; i18 < i16; i18++) {
            if (((1 << i18) & h6.f6139u) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(d6.b(i18));
                i14++;
            }
        }
        String sb6 = sb5.toString();
        StringBuilder m5 = B1.s.m(sb6, "StringBuilder().apply(builderAction).toString()");
        int i19 = 0;
        int i20 = 0;
        while (i19 < i17) {
            int i21 = i17;
            if (((1 << i19) & h6.f6140v) != 0) {
                if (i14 > 0) {
                    m5.append(", ");
                }
                m5.append(d6.c(i19));
                i20++;
            }
            i19++;
            i17 = i21;
        }
        String sb7 = m5.toString();
        C3.l.e(sb7, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb8 = new StringBuilder("Error while pushing ");
        sb8.append(d6);
        sb8.append(". Not all arguments were provided. Missing ");
        B1.s.s(sb8, i14, " int arguments (", sb6, ") and ");
        B1.s.u(sb8, i20, " object arguments (", sb7, ").");
        throw null;
    }

    public final void c0() {
        this.f5691l = 0;
        E0 e02 = this.f5682c;
        this.f5671F = e02.e();
        T(null, 100, null, 0);
        AbstractC0375s abstractC0375s = this.f5681b;
        abstractC0375s.n();
        this.f5699t = abstractC0375s.f();
        this.f5702w.b(this.f5701v ? 1 : 0);
        this.f5701v = g(this.f5699t);
        this.f5673J = null;
        if (!this.f5695p) {
            this.f5695p = abstractC0375s.d();
        }
        if (!this.f5667B) {
            this.f5667B = abstractC0375s.e();
        }
        Set set = (Set) C0346d.S(this.f5699t, Y.b.f7829a);
        if (set != null) {
            set.add(e02);
            abstractC0375s.k(set);
        }
        T(null, abstractC0375s.g(), null, 0);
    }

    public final boolean d(float f5) {
        Object F4 = F();
        if ((F4 instanceof Float) && f5 == ((Number) F4).floatValue()) {
            return false;
        }
        i0(Float.valueOf(f5));
        return true;
    }

    public final boolean d0(C0374r0 c0374r0, Object obj) {
        C0344c c0344c = c0374r0.f5714c;
        if (c0344c == null) {
            return false;
        }
        int a5 = this.f5671F.f5469a.a(c0344c);
        if (!this.f5670E || a5 < this.f5671F.f5475g) {
            return false;
        }
        ArrayList arrayList = this.f5697r;
        int H = C0346d.H(a5, arrayList);
        if (H < 0) {
            int i5 = -(H + 1);
            if (!(obj instanceof F)) {
                obj = null;
            }
            arrayList.add(i5, new O(c0374r0, a5, obj));
        } else {
            O o5 = (O) arrayList.get(H);
            if (obj instanceof F) {
                Object obj2 = o5.f5555c;
                if (obj2 == null) {
                    o5.f5555c = obj;
                } else if (obj2 instanceof C0987A) {
                    ((C0987A) obj2).a(obj);
                } else {
                    int i6 = AbstractC0992F.f11541a;
                    C0987A c0987a = new C0987A(2);
                    c0987a.f11533b[c0987a.d(obj2)] = obj2;
                    c0987a.f11533b[c0987a.d(obj)] = obj;
                    o5.f5555c = c0987a;
                }
            } else {
                o5.f5555c = null;
            }
        }
        return true;
    }

    public final boolean e(int i5) {
        Object F4 = F();
        if ((F4 instanceof Integer) && i5 == ((Number) F4).intValue()) {
            return false;
        }
        i0(Integer.valueOf(i5));
        return true;
    }

    public final void e0(int i5, int i6) {
        if (j0(i5) != i6) {
            if (i5 < 0) {
                C1009n c1009n = this.f5694o;
                if (c1009n == null) {
                    c1009n = new C1009n();
                    this.f5694o = c1009n;
                }
                c1009n.f(i5, i6);
                return;
            }
            int[] iArr = this.f5693n;
            if (iArr == null) {
                int i7 = this.f5671F.f5471c;
                int[] iArr2 = new int[i7];
                Arrays.fill(iArr2, 0, i7, -1);
                this.f5693n = iArr2;
                iArr = iArr2;
            }
            iArr[i5] = i6;
        }
    }

    public final boolean f(long j5) {
        Object F4 = F();
        if ((F4 instanceof Long) && j5 == ((Number) F4).longValue()) {
            return false;
        }
        i0(Long.valueOf(j5));
        return true;
    }

    public final void f0(int i5, int i6) {
        int j02 = j0(i5);
        if (j02 != i6) {
            int i7 = i6 - j02;
            L1.c cVar = this.f5687h;
            int size = cVar.f4874n.size() - 1;
            while (i5 != -1) {
                int j03 = j0(i5) + i7;
                e0(i5, j03);
                int i8 = size;
                while (true) {
                    if (-1 < i8) {
                        C0363l0 c0363l0 = (C0363l0) cVar.f4874n.get(i8);
                        if (c0363l0 != null && c0363l0.a(i5, j03)) {
                            size = i8 - 1;
                            break;
                        }
                        i8--;
                    } else {
                        break;
                    }
                }
                if (i5 < 0) {
                    i5 = this.f5671F.f5477i;
                } else if (C0346d.m(this.f5671F.f5470b, i5)) {
                    return;
                } else {
                    i5 = C0346d.p(this.f5671F.f5470b, i5);
                }
            }
        }
    }

    public final boolean g(Object obj) {
        if (C3.l.a(F(), obj)) {
            return false;
        }
        i0(obj);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [V.c, S.e] */
    public final V.d g0(InterfaceC0365m0 interfaceC0365m0, V.d dVar) {
        V.d dVar2 = (V.d) interfaceC0365m0;
        dVar2.getClass();
        ?? eVar = new S.e(dVar2);
        eVar.f7325t = dVar2;
        eVar.putAll(dVar);
        V.d c5 = eVar.c();
        V(204, C0346d.f5613d);
        F();
        i0(c5);
        F();
        i0(dVar);
        q(false);
        return c5;
    }

    public final boolean h(boolean z4) {
        Object F4 = F();
        if ((F4 instanceof Boolean) && z4 == ((Boolean) F4).booleanValue()) {
            return false;
        }
        i0(Boolean.valueOf(z4));
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, N.A0] */
    public final void h0(Object obj) {
        int i5;
        D0 d02;
        int i6;
        G0 g02;
        if (obj instanceof z0) {
            C0344c c0344c = null;
            if (this.f5678O) {
                C0421a c0421a = this.f5675L.f6143b;
                c0421a.getClass();
                O.v vVar = O.v.f6178c;
                O.H h5 = c0421a.f6141o;
                h5.O(vVar);
                AbstractC0474a.H(h5, 0, (z0) obj);
                int i7 = h5.f6139u;
                int i8 = vVar.f6131a;
                int H = O.H.H(h5, i8);
                int i9 = vVar.f6132b;
                if (i7 != H || h5.f6140v != O.H.H(h5, i9)) {
                    StringBuilder sb = new StringBuilder();
                    int i10 = 0;
                    for (int i11 = 0; i11 < i8; i11++) {
                        if (((1 << i11) & h5.f6139u) != 0) {
                            if (i10 > 0) {
                                sb.append(", ");
                            }
                            sb.append(vVar.b(i11));
                            i10++;
                        }
                    }
                    String sb2 = sb.toString();
                    StringBuilder m2 = B1.s.m(sb2, "StringBuilder().apply(builderAction).toString()");
                    int i12 = 0;
                    for (int i13 = 0; i13 < i9; i13++) {
                        if (((1 << i13) & h5.f6140v) != 0) {
                            if (i10 > 0) {
                                m2.append(", ");
                            }
                            m2.append(vVar.c(i13));
                            i12++;
                        }
                    }
                    String sb3 = m2.toString();
                    C3.l.e(sb3, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb4 = new StringBuilder("Error while pushing ");
                    sb4.append(vVar);
                    sb4.append(". Not all arguments were provided. Missing ");
                    B1.s.s(sb4, i10, " int arguments (", sb2, ") and ");
                    B1.s.u(sb4, i12, " object arguments (", sb3, ").");
                    throw null;
                }
            }
            this.f5683d.add(obj);
            z0 z0Var = (z0) obj;
            if (this.f5678O) {
                G0 g03 = this.H;
                int i14 = g03.f5526t;
                if (i14 > g03.f5528v + 1) {
                    int i15 = i14 - 1;
                    int z4 = g03.z(g03.f5508b, i15);
                    while (true) {
                        i6 = i15;
                        i15 = z4;
                        g02 = this.H;
                        if (i15 == g02.f5528v || i15 < 0) {
                            break;
                        } else {
                            z4 = g02.z(g02.f5508b, i15);
                        }
                    }
                    c0344c = g02.b(i6);
                }
            } else {
                D0 d03 = this.f5671F;
                int i16 = d03.f5475g;
                if (i16 > d03.f5477i + 1) {
                    int i17 = i16 - 1;
                    int p4 = C0346d.p(d03.f5470b, i17);
                    while (true) {
                        i5 = i17;
                        i17 = p4;
                        d02 = this.f5671F;
                        if (i17 == d02.f5477i || i17 < 0) {
                            break;
                        } else {
                            p4 = C0346d.p(d02.f5470b, i17);
                        }
                    }
                    c0344c = d02.a(i5);
                }
            }
            ?? obj2 = new Object();
            obj2.f5459a = z0Var;
            obj2.f5460b = c0344c;
            obj = obj2;
        }
        i0(obj);
    }

    public final boolean i(Object obj) {
        if (F() == obj) {
            return false;
        }
        i0(obj);
        return true;
    }

    public final void i0(Object obj) {
        if (this.f5678O) {
            this.H.N(obj);
            return;
        }
        D0 d02 = this.f5671F;
        boolean z4 = d02.f5482n;
        C0422b c0422b = this.f5675L;
        int i5 = 0;
        if (!z4) {
            C0344c a5 = d02.a(d02.f5477i);
            C0421a c0421a = c0422b.f6143b;
            c0421a.getClass();
            C0425e c0425e = C0425e.f6157c;
            O.H h5 = c0421a.f6141o;
            h5.O(c0425e);
            AbstractC0474a.H(h5, 0, a5);
            AbstractC0474a.H(h5, 1, obj);
            int i6 = h5.f6139u;
            int i7 = c0425e.f6131a;
            int H = O.H.H(h5, i7);
            int i8 = c0425e.f6132b;
            if (i6 == H && h5.f6140v == O.H.H(h5, i8)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i9 = 0;
            for (int i10 = 0; i10 < i7; i10++) {
                if (((1 << i10) & h5.f6139u) != 0) {
                    if (i9 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c0425e.b(i10));
                    i9++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder m2 = B1.s.m(sb2, "StringBuilder().apply(builderAction).toString()");
            int i11 = 0;
            int i12 = 0;
            while (i11 < i8) {
                int i13 = i8;
                if (((1 << i11) & h5.f6140v) != 0) {
                    if (i9 > 0) {
                        m2.append(", ");
                    }
                    m2.append(c0425e.c(i11));
                    i12++;
                }
                i11++;
                i8 = i13;
            }
            String sb3 = m2.toString();
            C3.l.e(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(c0425e);
            sb4.append(". Not all arguments were provided. Missing ");
            B1.s.s(sb4, i9, " int arguments (", sb2, ") and ");
            B1.s.u(sb4, i12, " object arguments (", sb3, ").");
            throw null;
        }
        int r5 = (d02.f5480l - C0346d.r(d02.f5470b, d02.f5477i)) - 1;
        if (c0422b.f6142a.f5671F.f5477i - c0422b.f6147f < 0) {
            D0 d03 = this.f5671F;
            C0344c a6 = d03.a(d03.f5477i);
            C0421a c0421a2 = c0422b.f6143b;
            O.q qVar = O.q.f6171f;
            O.H h6 = c0421a2.f6141o;
            h6.O(qVar);
            AbstractC0474a.H(h6, 0, obj);
            AbstractC0474a.H(h6, 1, a6);
            AbstractC0474a.G(h6, 0, r5);
            if (h6.f6139u == O.H.H(h6, 1) && h6.f6140v == O.H.H(h6, 2)) {
                return;
            }
            StringBuilder sb5 = new StringBuilder();
            int i14 = 0;
            for (int i15 = 1; i14 < i15; i15 = 1) {
                if (((i15 << i14) & h6.f6139u) != 0) {
                    if (i5 > 0) {
                        sb5.append(", ");
                    }
                    sb5.append(qVar.b(i14));
                    i5++;
                }
                i14++;
            }
            String sb6 = sb5.toString();
            StringBuilder m5 = B1.s.m(sb6, "StringBuilder().apply(builderAction).toString()");
            int i16 = 0;
            int i17 = 0;
            for (int i18 = 2; i17 < i18; i18 = 2) {
                if (((1 << i17) & h6.f6140v) != 0) {
                    if (i5 > 0) {
                        m5.append(", ");
                    }
                    m5.append(qVar.c(i17));
                    i16++;
                }
                i17++;
            }
            String sb7 = m5.toString();
            C3.l.e(sb7, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb8 = new StringBuilder("Error while pushing ");
            sb8.append(qVar);
            sb8.append(". Not all arguments were provided. Missing ");
            B1.s.s(sb8, i5, " int arguments (", sb6, ") and ");
            B1.s.u(sb8, i16, " object arguments (", sb7, ").");
            throw null;
        }
        c0422b.h(true);
        C0421a c0421a3 = c0422b.f6143b;
        O.q qVar2 = O.q.f6172g;
        O.H h7 = c0421a3.f6141o;
        h7.O(qVar2);
        AbstractC0474a.H(h7, 0, obj);
        AbstractC0474a.G(h7, 0, r5);
        if (h7.f6139u == O.H.H(h7, 1) && h7.f6140v == O.H.H(h7, 1)) {
            return;
        }
        StringBuilder sb9 = new StringBuilder();
        int i19 = 0;
        int i20 = 0;
        for (int i21 = 1; i19 < i21; i21 = 1) {
            if ((h7.f6139u & (i21 << i19)) != 0) {
                if (i20 > 0) {
                    sb9.append(", ");
                }
                sb9.append(qVar2.b(i19));
                i20++;
            }
            i19++;
        }
        String sb10 = sb9.toString();
        StringBuilder m6 = B1.s.m(sb10, "StringBuilder().apply(builderAction).toString()");
        int i22 = 0;
        int i23 = 0;
        for (int i24 = 1; i23 < i24; i24 = 1) {
            if (((i24 << i23) & h7.f6140v) != 0) {
                if (i20 > 0) {
                    m6.append(", ");
                }
                m6.append(qVar2.c(i23));
                i22++;
            }
            i23++;
        }
        String sb11 = m6.toString();
        C3.l.e(sb11, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb12 = new StringBuilder("Error while pushing ");
        sb12.append(qVar2);
        sb12.append(". Not all arguments were provided. Missing ");
        B1.s.s(sb12, i20, " int arguments (", sb10, ") and ");
        B1.s.u(sb12, i22, " object arguments (", sb11, ").");
        throw null;
    }

    public final void j() {
        this.f5688i = null;
        this.f5689j = 0;
        this.f5690k = 0;
        this.f5679P = 0;
        this.f5696q = false;
        C0422b c0422b = this.f5675L;
        c0422b.f6144c = false;
        c0422b.f6145d.f5548b = 0;
        c0422b.f6147f = 0;
        this.f5669D.f4874n.clear();
        this.f5693n = null;
        this.f5694o = null;
    }

    public final int j0(int i5) {
        int i6;
        if (i5 >= 0) {
            int[] iArr = this.f5693n;
            return (iArr == null || (i6 = iArr[i5]) < 0) ? C0346d.o(this.f5671F.f5470b, i5) : i6;
        }
        C1009n c1009n = this.f5694o;
        if (c1009n == null || c1009n.c(i5) < 0) {
            return 0;
        }
        return c1009n.d(i5);
    }

    public final int k(int i5, int i6, int i7, int i8) {
        int i9;
        Object b5;
        if (i5 == i7) {
            return i8;
        }
        D0 d02 = this.f5671F;
        boolean l5 = C0346d.l(d02.f5470b, i5);
        int[] iArr = d02.f5470b;
        if (l5) {
            Object j5 = d02.j(iArr, i5);
            i9 = j5 != null ? j5 instanceof Enum ? ((Enum) j5).ordinal() : j5.hashCode() : 0;
        } else {
            int i10 = iArr[i5 * 5];
            if (i10 == 207 && (b5 = d02.b(iArr, i5)) != null && !b5.equals(C0364m.f5651a)) {
                i10 = b5.hashCode();
            }
            i9 = i10;
        }
        if (i9 == 126665345) {
            return i9;
        }
        int p4 = C0346d.p(this.f5671F.f5470b, i5);
        if (p4 != i7) {
            i8 = k(p4, G(p4), i7, i8);
        }
        if (C0346d.l(this.f5671F.f5470b, i5)) {
            i6 = 0;
        }
        return Integer.rotateLeft(Integer.rotateLeft(i8, 3) ^ i9, 3) ^ i6;
    }

    public final void k0() {
        if (!this.f5696q) {
            C0346d.y("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.f5696q = false;
        if (!(!this.f5678O)) {
            C0346d.y("useNode() called while inserting");
            throw null;
        }
        D0 d02 = this.f5671F;
        Object i5 = d02.i(d02.f5477i);
        C0422b c0422b = this.f5675L;
        c0422b.g();
        c0422b.f6149h.f4874n.add(i5);
        if (this.f5703x && (i5 instanceof InterfaceC0360k)) {
            c0422b.f();
            C0421a c0421a = c0422b.f6143b;
            c0421a.getClass();
            if (i5 instanceof InterfaceC0360k) {
                c0421a.f6141o.N(O.F.f6130c);
            }
        }
    }

    public final Object l(AbstractC0371p0 abstractC0371p0) {
        return C0346d.S(n(), abstractC0371p0);
    }

    public final void l0() {
        if (!this.f5696q) {
            return;
        }
        C0346d.y("A call to createNode(), emitNode() or useNode() expected");
        throw null;
    }

    public final void m(B3.a aVar) {
        if (!this.f5696q) {
            C0346d.y("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.f5696q = false;
        if (!this.f5678O) {
            C0346d.y("createNode() can only be called when inserting");
            throw null;
        }
        N n5 = this.f5692m;
        int i5 = n5.f5547a[n5.f5548b - 1];
        G0 g02 = this.H;
        C0344c b5 = g02.b(g02.f5528v);
        this.f5690k++;
        C0423c c0423c = this.f5677N;
        O.q qVar = O.q.f6169d;
        O.H h5 = c0423c.f6154o;
        h5.O(qVar);
        AbstractC0474a.H(h5, 0, aVar);
        AbstractC0474a.G(h5, 0, i5);
        AbstractC0474a.H(h5, 1, b5);
        if (!(h5.f6139u == O.H.H(h5, 1) && h5.f6140v == O.H.H(h5, 2))) {
            StringBuilder sb = new StringBuilder();
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 1; i6 < i8; i8 = 1) {
                if ((h5.f6139u & (i8 << i6)) != 0) {
                    if (i7 > 0) {
                        sb.append(", ");
                    }
                    sb.append(qVar.b(i6));
                    i7++;
                }
                i6++;
            }
            String sb2 = sb.toString();
            StringBuilder m2 = B1.s.m(sb2, "StringBuilder().apply(builderAction).toString()");
            int i9 = 0;
            int i10 = 0;
            for (int i11 = 2; i9 < i11; i11 = 2) {
                if (((1 << i9) & h5.f6140v) != 0) {
                    if (i7 > 0) {
                        m2.append(", ");
                    }
                    m2.append(qVar.c(i9));
                    i10++;
                }
                i9++;
            }
            String sb3 = m2.toString();
            C3.l.e(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(qVar);
            sb4.append(". Not all arguments were provided. Missing ");
            B1.s.s(sb4, i7, " int arguments (", sb2, ") and ");
            B1.s.u(sb4, i10, " object arguments (", sb3, ").");
            throw null;
        }
        O.q qVar2 = O.q.f6170e;
        O.H h6 = c0423c.f6155p;
        h6.O(qVar2);
        AbstractC0474a.G(h6, 0, i5);
        AbstractC0474a.H(h6, 0, b5);
        if (h6.f6139u == O.H.H(h6, 1) && h6.f6140v == O.H.H(h6, 1)) {
            return;
        }
        StringBuilder sb5 = new StringBuilder();
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 1; i12 < i14; i14 = 1) {
            if ((h6.f6139u & (i14 << i12)) != 0) {
                if (i13 > 0) {
                    sb5.append(", ");
                }
                sb5.append(qVar2.b(i12));
                i13++;
            }
            i12++;
        }
        String sb6 = sb5.toString();
        StringBuilder m5 = B1.s.m(sb6, "StringBuilder().apply(builderAction).toString()");
        int i15 = 0;
        for (int i16 = 0; i16 < 1; i16++) {
            if (((1 << i16) & h6.f6140v) != 0) {
                if (i13 > 0) {
                    m5.append(", ");
                }
                m5.append(qVar2.c(i16));
                i15++;
            }
        }
        String sb7 = m5.toString();
        C3.l.e(sb7, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb8 = new StringBuilder("Error while pushing ");
        sb8.append(qVar2);
        sb8.append(". Not all arguments were provided. Missing ");
        B1.s.s(sb8, i13, " int arguments (", sb6, ") and ");
        B1.s.u(sb8, i15, " object arguments (", sb7, ").");
        throw null;
    }

    public final InterfaceC0365m0 n() {
        InterfaceC0365m0 interfaceC0365m0;
        InterfaceC0365m0 interfaceC0365m02;
        Object obj;
        Object obj2;
        InterfaceC0365m0 interfaceC0365m03 = this.f5673J;
        if (interfaceC0365m03 != null) {
            return interfaceC0365m03;
        }
        int i5 = this.f5671F.f5477i;
        boolean z4 = this.f5678O;
        C0345c0 c0345c0 = C0346d.f5612c;
        if (z4 && this.I) {
            int i6 = this.H.f5528v;
            while (i6 > 0) {
                G0 g02 = this.H;
                if (g02.f5508b[g02.p(i6) * 5] == 202) {
                    G0 g03 = this.H;
                    int p4 = g03.p(i6);
                    if (C0346d.l(g03.f5508b, p4)) {
                        Object[] objArr = g03.f5509c;
                        int[] iArr = g03.f5508b;
                        int i7 = p4 * 5;
                        obj = objArr[C0346d.A(iArr[i7 + 1] >> 30) + iArr[i7 + 4]];
                    } else {
                        obj = null;
                    }
                    if (C3.l.a(obj, c0345c0)) {
                        G0 g04 = this.H;
                        int p5 = g04.p(i6);
                        if (C0346d.k(g04.f5508b, p5)) {
                            Object[] objArr2 = g04.f5509c;
                            int[] iArr2 = g04.f5508b;
                            obj2 = objArr2[C0346d.A(iArr2[(p5 * 5) + 1] >> 29) + g04.f(iArr2, p5)];
                        } else {
                            obj2 = C0364m.f5651a;
                        }
                        C3.l.d(obj2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        InterfaceC0365m0 interfaceC0365m04 = (InterfaceC0365m0) obj2;
                        this.f5673J = interfaceC0365m04;
                        return interfaceC0365m04;
                    }
                }
                G0 g05 = this.H;
                i6 = g05.z(g05.f5508b, i6);
            }
        }
        if (this.f5671F.f5471c > 0) {
            while (i5 > 0) {
                D0 d02 = this.f5671F;
                int[] iArr3 = d02.f5470b;
                if (iArr3[i5 * 5] == 202 && C3.l.a(d02.j(iArr3, i5), c0345c0)) {
                    C0032v c0032v = this.f5700u;
                    if (c0032v == null || (interfaceC0365m02 = (InterfaceC0365m0) ((SparseArray) c0032v.f311n).get(i5)) == null) {
                        D0 d03 = this.f5671F;
                        Object b5 = d03.b(d03.f5470b, i5);
                        C3.l.d(b5, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        interfaceC0365m0 = (InterfaceC0365m0) b5;
                    } else {
                        interfaceC0365m0 = interfaceC0365m02;
                    }
                    this.f5673J = interfaceC0365m0;
                    return interfaceC0365m0;
                }
                i5 = C0346d.p(this.f5671F.f5470b, i5);
            }
        }
        InterfaceC0365m0 interfaceC0365m05 = this.f5699t;
        this.f5673J = interfaceC0365m05;
        return interfaceC0365m05;
    }

    public final void o(C0032v c0032v, V.a aVar) {
        int i5;
        if (!(!this.f5670E)) {
            C0346d.y("Reentrant composition is not supported");
            throw null;
        }
        Trace.beginSection("Compose:recompose");
        try {
            this.f5666A = X.n.k().d();
            this.f5700u = null;
            m.x xVar = (m.x) c0032v.f311n;
            Object[] objArr = xVar.f11631b;
            Object[] objArr2 = xVar.f11632c;
            long[] jArr = xVar.f11630a;
            int length = jArr.length - 2;
            ArrayList arrayList = this.f5697r;
            if (length >= 0) {
                int i6 = 0;
                while (true) {
                    long j5 = jArr[i6];
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i7 = 8;
                        int i8 = 8 - ((~(i6 - length)) >>> 31);
                        int i9 = 0;
                        while (i9 < i8) {
                            if ((j5 & 255) < 128) {
                                int i10 = (i6 << 3) + i9;
                                Object obj = objArr[i10];
                                Object obj2 = objArr2[i10];
                                C3.l.d(obj, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                                C0344c c0344c = ((C0374r0) obj).f5714c;
                                if (c0344c != null) {
                                    int i11 = c0344c.f5608a;
                                    C0374r0 c0374r0 = (C0374r0) obj;
                                    if (obj2 == V.f5594r) {
                                        obj2 = null;
                                    }
                                    arrayList.add(new O(c0374r0, i11, obj2));
                                }
                                i5 = 8;
                            } else {
                                i5 = i7;
                            }
                            j5 >>= i5;
                            i9++;
                            i7 = i5;
                        }
                        if (i8 != i7) {
                            break;
                        }
                    }
                    if (i6 == length) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
            AbstractC1311s.d0(arrayList, C0346d.f5615f);
            this.f5689j = 0;
            this.f5670E = true;
            try {
                c0();
                Object F4 = F();
                if (F4 != aVar && aVar != null) {
                    i0(aVar);
                }
                C0370p c0370p = this.f5668C;
                P.d E4 = C0346d.E();
                try {
                    E4.b(c0370p);
                    C0345c0 c0345c0 = C0346d.f5610a;
                    if (aVar != null) {
                        V(200, c0345c0);
                        C0346d.L(this, aVar);
                        q(false);
                    } else if (!this.f5701v || F4 == null || F4.equals(C0364m.f5651a)) {
                        Q();
                    } else {
                        V(200, c0345c0);
                        C3.z.d(2, F4);
                        C0346d.L(this, (B3.e) F4);
                        q(false);
                    }
                    E4.n(E4.f6367p - 1);
                    v();
                    this.f5670E = false;
                    arrayList.clear();
                    C0346d.W(this.H.f5529w);
                    x();
                    Trace.endSection();
                } finally {
                    E4.n(E4.f6367p - 1);
                }
            } catch (Throwable th) {
                this.f5670E = false;
                arrayList.clear();
                a();
                C0346d.W(this.H.f5529w);
                x();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final void p(int i5, int i6) {
        if (i5 <= 0 || i5 == i6) {
            return;
        }
        p(C0346d.p(this.f5671F.f5470b, i5), i6);
        if (C0346d.m(this.f5671F.f5470b, i5)) {
            Object i7 = this.f5671F.i(i5);
            C0422b c0422b = this.f5675L;
            c0422b.g();
            c0422b.f6149h.f4874n.add(i7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0813  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q(boolean r41) {
        /*
            Method dump skipped, instructions count: 2636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N.C0372q.q(boolean):void");
    }

    public final void r() {
        q(false);
        C0374r0 A4 = A();
        if (A4 != null) {
            int i5 = A4.f5712a;
            if ((i5 & 1) != 0) {
                A4.f5712a = i5 | 2;
            }
        }
    }

    public final void s() {
        q(true);
    }

    public final void t() {
        q(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final N.C0374r0 u() {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N.C0372q.u():N.r0");
    }

    public final void v() {
        q(false);
        this.f5681b.b();
        q(false);
        C0422b c0422b = this.f5675L;
        if (c0422b.f6144c) {
            c0422b.h(false);
            c0422b.h(false);
            C0421a c0421a = c0422b.f6143b;
            c0421a.getClass();
            c0421a.f6141o.N(O.m.f6165c);
            c0422b.f6144c = false;
        }
        c0422b.f();
        if (!(c0422b.f6145d.f5548b == 0)) {
            C0346d.y("Missed recording an endGroup()");
            throw null;
        }
        if (!this.f5687h.f4874n.isEmpty()) {
            C0346d.y("Start/end imbalance");
            throw null;
        }
        j();
        this.f5671F.c();
        this.f5701v = this.f5702w.a() != 0;
    }

    public final void w(boolean z4, C0363l0 c0363l0) {
        this.f5687h.f4874n.add(this.f5688i);
        this.f5688i = c0363l0;
        int i5 = this.f5690k;
        N n5 = this.f5692m;
        n5.b(i5);
        n5.b(this.f5691l);
        n5.b(this.f5689j);
        if (z4) {
            this.f5689j = 0;
        }
        this.f5690k = 0;
        this.f5691l = 0;
    }

    public final void x() {
        E0 e02 = new E0();
        if (this.f5667B) {
            e02.d();
        }
        if (this.f5681b.c()) {
            e02.f5498w = new C1011p();
        }
        this.f5672G = e02;
        G0 g5 = e02.g();
        g5.e(true);
        this.H = g5;
    }

    public final InterfaceC0348e y() {
        return this.f5680a;
    }

    public final InterfaceC0365m0 z() {
        return n();
    }
}
