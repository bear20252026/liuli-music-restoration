package N;

import N3.AbstractC0419y;
import N3.C0414t;
import O.C0421a;
import Q3.C0446g;
import Q3.InterfaceC0444e;
import a.AbstractC0474a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import m.AbstractC0992F;
import m.C0987A;
import p3.AbstractC1304l;
import p3.C1314v;
import s3.C1494j;
import s3.InterfaceC1493i;
import v.AbstractC1557c;

/* renamed from: N.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0346d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0345c0 f5610a = new C0345c0("provider");

    /* renamed from: b, reason: collision with root package name */
    public static final C0345c0 f5611b = new C0345c0("provider");

    /* renamed from: c, reason: collision with root package name */
    public static final C0345c0 f5612c = new C0345c0("compositionLocalMap");

    /* renamed from: d, reason: collision with root package name */
    public static final C0345c0 f5613d = new C0345c0("providers");

    /* renamed from: e, reason: collision with root package name */
    public static final C0345c0 f5614e = new C0345c0("reference");

    /* renamed from: f, reason: collision with root package name */
    public static final I0.o f5615f = new I0.o(9);

    /* renamed from: g, reason: collision with root package name */
    public static final Object f5616g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public static final I f5617h = new Object();

    public static final int A(int i5) {
        switch (i5) {
            case 0:
                return 0;
            case 1:
            case 2:
            case 4:
                return 1;
            case 3:
            case AbstractC1557c.f15657f /* 5 */:
            case AbstractC1557c.f15655d /* 6 */:
                return 2;
            default:
                return 3;
        }
    }

    public static final S3.c B(C0372q c0372q) {
        C1494j c1494j = C1494j.f14697n;
        C0414t c0414t = C0414t.f6098o;
        InterfaceC1493i h5 = c0372q.f5681b.h();
        return AbstractC0419y.a(h5.g(new N3.a0((N3.Y) h5.i(c0414t))).g(c1494j));
    }

    public static final long C() {
        return Thread.currentThread().getId();
    }

    public static final void D(G0 g02, C0379u c0379u) {
        int i5;
        int i6;
        int i7;
        int i8 = g02.f5526t;
        int i9 = g02.f5527u;
        while (i8 < i9) {
            Object y2 = g02.y(i8);
            if (y2 instanceof InterfaceC0360k) {
                c0379u.h((InterfaceC0360k) y2, g02.o() - g02.H(g02.f5508b, g02.p(i8)), -1, -1);
            }
            int H = g02.H(g02.f5508b, g02.p(i8));
            int i10 = i8 + 1;
            int f5 = g02.f(g02.f5508b, g02.p(i10));
            int i11 = H;
            while (i11 < f5) {
                int i12 = i11 - H;
                Object obj = g02.f5509c[g02.g(i11)];
                boolean z4 = obj instanceof A0;
                V v4 = C0364m.f5651a;
                if (z4) {
                    A0 a02 = (A0) obj;
                    z0 z0Var = a02.f5459a;
                    if (z0Var instanceof C0366n) {
                        i5 = i9;
                    } else {
                        int g5 = g02.g(g02.I(i8, i12));
                        Object[] objArr = g02.f5509c;
                        i5 = i9;
                        Object obj2 = objArr[g5];
                        objArr[g5] = v4;
                        if (obj != obj2) {
                            y("Slot table is out of sync");
                            throw null;
                        }
                        int o5 = g02.o() - i12;
                        C0344c c0344c = a02.f5460b;
                        if (c0344c == null || !c0344c.a()) {
                            i6 = -1;
                            i7 = -1;
                        } else {
                            i6 = g02.c(c0344c);
                            i7 = g02.o() - g02.f(g02.f5508b, g02.p(g02.q(i6) + i6));
                        }
                        c0379u.h(z0Var, o5, i6, i7);
                    }
                } else {
                    i5 = i9;
                    if (obj instanceof C0374r0) {
                        int g6 = g02.g(g02.I(i8, i12));
                        Object[] objArr2 = g02.f5509c;
                        Object obj3 = objArr2[g6];
                        objArr2[g6] = v4;
                        if (obj != obj3) {
                            y("Slot table is out of sync");
                            throw null;
                        }
                        ((C0374r0) obj).d();
                    } else {
                        continue;
                    }
                }
                i11++;
                i9 = i5;
            }
            i8 = i10;
        }
    }

    public static final P.d E() {
        B2.C c5 = M0.f5546b;
        P.d dVar = (P.d) c5.H();
        if (dVar != null) {
            return dVar;
        }
        P.d dVar2 = new P.d(new C0370p[0]);
        c5.V(dVar2);
        return dVar2;
    }

    public static final F F(B3.a aVar) {
        B2.C c5 = M0.f5545a;
        return new F(aVar, null);
    }

    public static final F G(B3.a aVar, L0 l02) {
        B2.C c5 = M0.f5545a;
        return new F(aVar, l02);
    }

    public static final int H(int i5, List list) {
        int size = list.size() - 1;
        int i6 = 0;
        while (i6 <= size) {
            int i7 = (i6 + size) >>> 1;
            int g5 = C3.l.g(((O) list.get(i7)).f5554b, i5);
            if (g5 < 0) {
                i6 = i7 + 1;
            } else {
                if (g5 <= 0) {
                    return i7;
                }
                size = i7 - 1;
            }
        }
        return -(i6 + 1);
    }

    public static final int I(C0372q c0372q) {
        return c0372q.f5679P;
    }

    public static final W J(InterfaceC1493i interfaceC1493i) {
        W w4 = (W) interfaceC1493i.i(V.f5591o);
        if (w4 != null) {
            return w4;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.".toString());
    }

    public static final void K() {
        throw new IllegalStateException("Invalid applier".toString());
    }

    public static final void L(C0372q c0372q, B3.e eVar) {
        C3.l.d(eVar, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        C3.z.d(2, eVar);
        eVar.invoke(c0372q, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List M(G0 g02, int i5, G0 g03, boolean z4, boolean z5, boolean z6) {
        C1314v c1314v;
        boolean D4;
        int i6;
        int i7;
        int i8;
        int q5 = g02.q(i5);
        int i9 = i5 + q5;
        int f5 = g02.f(g02.f5508b, g02.p(i5));
        int f6 = g02.f(g02.f5508b, g02.p(i9));
        int i10 = f6 - f5;
        boolean z7 = i5 >= 0 && (g02.f5508b[(g02.p(i5) * 5) + 1] & 201326592) != 0;
        g03.s(q5);
        g03.t(i10, g03.f5526t);
        if (g02.f5513g < i9) {
            g02.w(i9);
        }
        if (g02.f5517k < f6) {
            g02.x(f6, i9);
        }
        int[] iArr = g03.f5508b;
        int i11 = g03.f5526t;
        int i12 = i11 * 5;
        AbstractC1304l.H(i12, i5 * 5, i9 * 5, g02.f5508b, iArr);
        Object[] objArr = g03.f5509c;
        int i13 = g03.f5515i;
        AbstractC1304l.I(i13, f5, f6, g02.f5509c, objArr);
        int i14 = g03.f5528v;
        iArr[i12 + 2] = i14;
        int i15 = i11 - i5;
        int i16 = i11 + q5;
        int f7 = i13 - g03.f(iArr, i11);
        int i17 = g03.f5519m;
        int i18 = g03.f5518l;
        int length = objArr.length;
        boolean z8 = z7;
        int i19 = i17;
        int i20 = i11;
        while (i20 < i16) {
            if (i20 != i11) {
                int i21 = (i20 * 5) + 2;
                iArr[i21] = iArr[i21] + i15;
            }
            int i22 = i16;
            int f8 = g03.f(iArr, i20) + f7;
            if (i19 < i20) {
                i7 = i11;
                i8 = 0;
            } else {
                i7 = i11;
                i8 = g03.f5517k;
            }
            iArr[(i20 * 5) + 4] = G0.h(f8, i8, i18, length);
            if (i20 == i19) {
                i19++;
            }
            i20++;
            i11 = i7;
            i16 = i22;
        }
        int i23 = i11;
        int i24 = i16;
        g03.f5519m = i19;
        int n5 = n(g02.f5510d, i5, g02.n());
        int n6 = n(g02.f5510d, i9, g02.n());
        if (n5 < n6) {
            ArrayList arrayList = g02.f5510d;
            ArrayList arrayList2 = new ArrayList(n6 - n5);
            for (int i25 = n5; i25 < n6; i25++) {
                C0344c c0344c = (C0344c) arrayList.get(i25);
                c0344c.f5608a += i15;
                arrayList2.add(c0344c);
            }
            g03.f5510d.addAll(n(g03.f5510d, g03.f5526t, g03.n()), arrayList2);
            arrayList.subList(n5, n6).clear();
            c1314v = arrayList2;
        } else {
            c1314v = C1314v.f13647n;
        }
        if (!c1314v.isEmpty()) {
            HashMap hashMap = g02.f5511e;
            HashMap hashMap2 = g03.f5511e;
            if (hashMap != null && hashMap2 != null) {
                int size = c1314v.size();
                for (int i26 = 0; i26 < size; i26++) {
                }
            }
        }
        int i27 = g03.f5528v;
        g03.J(i14);
        int z9 = g02.z(g02.f5508b, i5);
        if (!z6) {
            i6 = 1;
            D4 = false;
        } else if (z4) {
            boolean z10 = z9 >= 0;
            if (z10) {
                g02.K();
                g02.a(z9 - g02.f5526t);
                g02.K();
            }
            g02.a(i5 - g02.f5526t);
            boolean C4 = g02.C();
            if (z10) {
                g02.G();
                g02.i();
                g02.G();
                g02.i();
            }
            D4 = C4;
            i6 = 1;
        } else {
            D4 = g02.D(i5, q5);
            i6 = 1;
            g02.E(f5, i10, i5 - 1);
        }
        if (!(!D4)) {
            y("Unexpectedly removed anchors");
            throw null;
        }
        g03.f5521o += m(iArr, i23) ? i6 : o(iArr, i23);
        if (z5) {
            g03.f5526t = i24;
            g03.f5515i = i13 + i10;
        }
        if (z8) {
            g03.P(i14);
        }
        return c1314v;
    }

    public static final C0349e0 N(float f5) {
        int i5 = AbstractC0342b.f5604b;
        return new C0349e0(f5);
    }

    public static final C0351f0 O(int i5) {
        int i6 = AbstractC0342b.f5604b;
        return new C0351f0(i5);
    }

    public static final C0353g0 P(long j5) {
        int i5 = AbstractC0342b.f5604b;
        return new C0353g0(j5);
    }

    public static final C0357i0 Q(Object obj, L0 l02) {
        int i5 = AbstractC0342b.f5604b;
        return new C0357i0(obj, l02);
    }

    public static final InterfaceC0341a0 R(B3.e eVar, C0372q c0372q, Object obj) {
        Object N4 = c0372q.N();
        V v4 = C0364m.f5651a;
        if (N4 == v4) {
            N4 = Q(obj, V.f5595s);
            c0372q.h0(N4);
        }
        InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) N4;
        o3.z zVar = o3.z.f13166a;
        boolean i5 = c0372q.i(eVar);
        Object N5 = c0372q.N();
        if (i5 || N5 == v4) {
            N5 = new N0(eVar, interfaceC0341a0, null);
            c0372q.h0(N5);
        }
        e((B3.e) N5, c0372q, zVar);
        return interfaceC0341a0;
    }

    public static final Object S(InterfaceC0365m0 interfaceC0365m0, AbstractC0371p0 abstractC0371p0) {
        C3.l.d(abstractC0371p0, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        V.d dVar = (V.d) interfaceC0365m0;
        Object obj = dVar.get(abstractC0371p0);
        if (obj == null) {
            obj = abstractC0371p0.b();
        }
        return ((X0) obj).a(dVar);
    }

    public static final C0368o T(C0372q c0372q) {
        c0372q.V(206, f5614e);
        if (c0372q.f5678O) {
            G0.u(c0372q.H);
        }
        Object F4 = c0372q.F();
        C0366n c0366n = F4 instanceof C0366n ? (C0366n) F4 : null;
        if (c0366n == null) {
            int i5 = c0372q.f5679P;
            boolean z4 = c0372q.f5695p;
            boolean z5 = c0372q.f5667B;
            C0381v c0381v = c0372q.f5686g;
            if (!(c0381v instanceof C0381v)) {
                c0381v = null;
            }
            c0366n = new C0366n(new C0368o(c0372q, i5, z4, z5, c0381v != null ? c0381v.f5745E : null));
            c0372q.i0(c0366n);
        }
        InterfaceC0365m0 n5 = c0372q.n();
        C0368o c0368o = c0366n.f5652n;
        c0368o.f5659f.setValue(n5);
        c0372q.q(false);
        return c0368o;
    }

    public static final InterfaceC0341a0 U(Object obj, C0372q c0372q) {
        Object N4 = c0372q.N();
        if (N4 == C0364m.f5651a) {
            N4 = Q(obj, V.f5595s);
            c0372q.h0(N4);
        }
        InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) N4;
        interfaceC0341a0.setValue(obj);
        return interfaceC0341a0;
    }

    public static final void V(G0 g02, C0379u c0379u) {
        int i5;
        int[] iArr = g02.f5508b;
        int i6 = g02.f5526t;
        int f5 = g02.f(iArr, g02.p(g02.q(i6) + i6));
        for (int f6 = g02.f(g02.f5508b, g02.p(g02.f5526t)); f6 < f5; f6++) {
            Object obj = g02.f5509c[g02.g(f6)];
            int i7 = -1;
            if (obj instanceof InterfaceC0360k) {
                int o5 = g02.o() - f6;
                InterfaceC0360k interfaceC0360k = (InterfaceC0360k) obj;
                C0987A c0987a = (C0987A) c0379u.f5734g;
                if (c0987a == null) {
                    int i8 = AbstractC0992F.f11541a;
                    c0987a = new C0987A();
                    c0379u.f5734g = c0987a;
                }
                c0987a.f11533b[c0987a.d(interfaceC0360k)] = interfaceC0360k;
                c0379u.h(interfaceC0360k, o5, -1, -1);
            }
            if (obj instanceof A0) {
                int o6 = g02.o() - f6;
                A0 a02 = (A0) obj;
                C0344c c0344c = a02.f5460b;
                if (c0344c == null || !c0344c.a()) {
                    i5 = -1;
                } else {
                    i7 = g02.c(c0344c);
                    i5 = g02.o() - g02.f(g02.f5508b, g02.p(g02.q(i7) + i7));
                }
                c0379u.h(a02.f5459a, o6, i7, i5);
            }
            if (obj instanceof C0374r0) {
                ((C0374r0) obj).d();
            }
        }
        g02.C();
    }

    public static final void W(boolean z4) {
        if (z4) {
            return;
        }
        y("Check failed");
        throw null;
    }

    public static final int X(ArrayList arrayList, int i5, int i6) {
        int size = arrayList.size() - 1;
        int i7 = 0;
        while (i7 <= size) {
            int i8 = (i7 + size) >>> 1;
            int i9 = ((C0344c) arrayList.get(i8)).f5608a;
            if (i9 < 0) {
                i9 += i6;
            }
            int g5 = C3.l.g(i9, i5);
            if (g5 < 0) {
                i7 = i8 + 1;
            } else {
                if (g5 <= 0) {
                    return i8;
                }
                size = i8 - 1;
            }
        }
        return -(i7 + 1);
    }

    public static final void Y(B3.e eVar, C0372q c0372q, Object obj) {
        if (c0372q.f5678O || !C3.l.a(c0372q.N(), obj)) {
            c0372q.h0(obj);
            c0372q.c(obj, eVar);
        }
    }

    public static final C0446g Z(B3.a aVar) {
        return new C0446g(new S0(aVar, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x004d, code lost:
    
        if (r1 == false) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v0, types: [N.q, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [S.c] */
    /* JADX WARN: Type inference failed for: r2v9, types: [S.c] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(N.C0373q0 r10, B3.e r11, N.C0372q r12, int r13) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N.C0346d.a(N.q0, B3.e, N.q, int):void");
    }

    public static final void a0(String str) {
        throw new IllegalArgumentException(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v4, types: [N.m0, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(N.C0373q0[] r7, B3.e r8, N.C0372q r9, int r10) {
        /*
            r0 = -1390796515(0xffffffffad1a211d, float:-8.761239E-12)
            r9.Z(r0)
            N.m0 r0 = r9.n()
            N.c0 r1 = N.C0346d.f5611b
            r2 = 201(0xc9, float:2.82E-43)
            r9.V(r2, r1)
            boolean r1 = r9.f5678O
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L25
            V.d r1 = V.d.f7326q
            V.d r1 = d0(r7, r0, r1)
            V.d r0 = r9.g0(r0, r1)
            r9.I = r2
        L23:
            r1 = r3
            goto L72
        L25:
            N.D0 r1 = r9.f5671F
            int r4 = r1.f5475g
            java.lang.Object r1 = r1.g(r4, r3)
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"
            C3.l.d(r1, r4)
            N.m0 r1 = (N.InterfaceC0365m0) r1
            N.D0 r5 = r9.f5671F
            int r6 = r5.f5475g
            java.lang.Object r5 = r5.g(r6, r2)
            C3.l.d(r5, r4)
            N.m0 r5 = (N.InterfaceC0365m0) r5
            V.d r4 = d0(r7, r0, r5)
            boolean r6 = r9.D()
            if (r6 == 0) goto L63
            boolean r6 = r9.f5703x
            if (r6 != 0) goto L63
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L56
            goto L63
        L56:
            int r0 = r9.f5690k
            N.D0 r4 = r9.f5671F
            int r4 = r4.l()
            int r4 = r4 + r0
            r9.f5690k = r4
            r0 = r1
            goto L23
        L63:
            V.d r0 = r9.g0(r0, r4)
            boolean r4 = r9.f5703x
            if (r4 != 0) goto L71
            boolean r1 = C3.l.a(r0, r1)
            if (r1 != 0) goto L23
        L71:
            r1 = r2
        L72:
            if (r1 == 0) goto L7b
            boolean r4 = r9.f5678O
            if (r4 != 0) goto L7b
            r9.L(r0)
        L7b:
            boolean r4 = r9.f5701v
            N.N r5 = r9.f5702w
            r5.b(r4)
            r9.f5701v = r1
            r9.f5673J = r0
            N.c0 r1 = N.C0346d.f5612c
            r4 = 202(0xca, float:2.83E-43)
            r9.T(r1, r4, r0, r3)
            int r0 = r10 >> 3
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.invoke(r9, r0)
            r9.q(r3)
            r9.q(r3)
            int r0 = r5.a()
            if (r0 == 0) goto La5
            goto La6
        La5:
            r2 = r3
        La6:
            r9.f5701v = r2
            r0 = 0
            r9.f5673J = r0
            N.r0 r9 = r9.u()
            if (r9 == 0) goto Lb9
            C.m r0 = new C.m
            r1 = 4
            r0.<init>(r7, r8, r10, r1)
            r9.f5715d = r0
        Lb9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: N.C0346d.b(N.q0[], B3.e, N.q, int):void");
    }

    public static final void b0(String str) {
        throw new IllegalStateException(str);
    }

    public static final void c(Object obj, B3.c cVar, C0372q c0372q) {
        boolean g5 = c0372q.g(obj);
        Object N4 = c0372q.N();
        if (g5 || N4 == C0364m.f5651a) {
            N4 = new G(cVar);
            c0372q.h0(N4);
        }
    }

    public static final int c0(int i5) {
        int i6 = 306783378 & i5;
        int i7 = 613566756 & i5;
        return (i5 & (-920350135)) | (i7 >> 1) | i6 | ((i6 << 1) & i7);
    }

    public static final void d(Object obj, Object obj2, B3.c cVar, C0372q c0372q) {
        boolean g5 = c0372q.g(obj) | c0372q.g(obj2);
        Object N4 = c0372q.N();
        if (g5 || N4 == C0364m.f5651a) {
            N4 = new G(cVar);
            c0372q.h0(N4);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [V.c, S.e] */
    public static final V.d d0(C0373q0[] c0373q0Arr, InterfaceC0365m0 interfaceC0365m0, InterfaceC0365m0 interfaceC0365m02) {
        V.d dVar = V.d.f7326q;
        ?? eVar = new S.e(dVar);
        eVar.f7325t = dVar;
        for (C0373q0 c0373q0 : c0373q0Arr) {
            AbstractC0371p0 abstractC0371p0 = c0373q0.f5706a;
            C3.l.d(abstractC0371p0, "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>");
            if (c0373q0.f5711f || !((V.d) interfaceC0365m0).containsKey(abstractC0371p0)) {
                eVar.put(abstractC0371p0, abstractC0371p0.c(c0373q0, (X0) ((V.d) interfaceC0365m02).get(abstractC0371p0)));
            }
        }
        return eVar.c();
    }

    public static final void e(B3.e eVar, C0372q c0372q, Object obj) {
        InterfaceC1493i h5 = c0372q.f5681b.h();
        boolean g5 = c0372q.g(obj);
        Object N4 = c0372q.N();
        if (g5 || N4 == C0364m.f5651a) {
            N4 = new S(h5, eVar);
            c0372q.h0(N4);
        }
    }

    public static final void f(Object obj, Object obj2, B3.e eVar, C0372q c0372q) {
        InterfaceC1493i h5 = c0372q.f5681b.h();
        boolean g5 = c0372q.g(obj) | c0372q.g(obj2);
        Object N4 = c0372q.N();
        if (g5 || N4 == C0364m.f5651a) {
            N4 = new S(h5, eVar);
            c0372q.h0(N4);
        }
    }

    public static final void g(B3.a aVar, C0372q c0372q) {
        C0421a c0421a = c0372q.f5675L.f6143b;
        c0421a.getClass();
        O.z zVar = O.z.f6182c;
        O.H h5 = c0421a.f6141o;
        h5.O(zVar);
        AbstractC0474a.H(h5, 0, aVar);
        int i5 = h5.f6139u;
        int i6 = zVar.f6131a;
        int H = O.H.H(h5, i6);
        int i7 = zVar.f6132b;
        if (i5 == H && h5.f6140v == O.H.H(h5, i7)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i8 = 0;
        for (int i9 = 0; i9 < i6; i9++) {
            if (((1 << i9) & h5.f6139u) != 0) {
                if (i8 > 0) {
                    sb.append(", ");
                }
                sb.append(zVar.b(i9));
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
                m2.append(zVar.c(i11));
                i10++;
            }
        }
        String sb3 = m2.toString();
        C3.l.e(sb3, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb4 = new StringBuilder("Error while pushing ");
        sb4.append(zVar);
        sb4.append(". Not all arguments were provided. Missing ");
        B1.s.s(sb4, i8, " int arguments (", sb2, ") and ");
        B1.s.u(sb4, i10, " object arguments (", sb3, ").");
        throw null;
    }

    public static final boolean h(int[] iArr, int i5) {
        return (iArr[(i5 * 5) + 1] & 67108864) != 0;
    }

    public static final int i(int[] iArr, int i5) {
        return iArr[(i5 * 5) + 4];
    }

    public static final int j(int[] iArr, int i5) {
        return iArr[(i5 * 5) + 3];
    }

    public static final boolean k(int[] iArr, int i5) {
        return (iArr[(i5 * 5) + 1] & 268435456) != 0;
    }

    public static final boolean l(int[] iArr, int i5) {
        return (iArr[(i5 * 5) + 1] & 536870912) != 0;
    }

    public static final boolean m(int[] iArr, int i5) {
        return (iArr[(i5 * 5) + 1] & 1073741824) != 0;
    }

    public static final int n(ArrayList arrayList, int i5, int i6) {
        int X3 = X(arrayList, i5, i6);
        return X3 >= 0 ? X3 : -(X3 + 1);
    }

    public static final int o(int[] iArr, int i5) {
        return iArr[(i5 * 5) + 1] & 67108863;
    }

    public static final int p(int[] iArr, int i5) {
        return iArr[(i5 * 5) + 2];
    }

    public static final void q(int i5, int i6, List list) {
        int H = H(i5, list);
        if (H < 0) {
            H = -(H + 1);
        }
        while (H < list.size() && ((O) list.get(H)).f5554b < i6) {
            list.remove(H);
        }
    }

    public static final int r(int[] iArr, int i5) {
        int i6 = i5 * 5;
        return A(iArr[i6 + 1] >> 28) + iArr[i6 + 4];
    }

    public static final void s(int[] iArr, int i5, int i6) {
        W(i6 >= 0);
        iArr[(i5 * 5) + 3] = i6;
    }

    public static final void t(int[] iArr, int i5, int i6) {
        W(i6 >= 0 && i6 < 67108863);
        int i7 = (i5 * 5) + 1;
        iArr[i7] = i6 | (iArr[i7] & (-67108864));
    }

    public static void u(G0 g02, List list, C0381v c0381v) {
        if (!list.isEmpty()) {
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                int c5 = g02.c((C0344c) list.get(i5));
                int H = g02.H(g02.f5508b, g02.p(c5));
                Object obj = H < g02.f(g02.f5508b, g02.p(c5 + 1)) ? g02.f5509c[g02.g(H)] : C0364m.f5651a;
                C0374r0 c0374r0 = obj instanceof C0374r0 ? (C0374r0) obj : null;
                if (c0374r0 != null) {
                    c0374r0.f5713b = c0381v;
                }
            }
        }
    }

    public static final InterfaceC0341a0 v(InterfaceC0444e interfaceC0444e, Object obj, InterfaceC1493i interfaceC1493i, C0372q c0372q, int i5, int i6) {
        if ((i6 & 2) != 0) {
            interfaceC1493i = C1494j.f14697n;
        }
        boolean i7 = c0372q.i(interfaceC1493i) | c0372q.i(interfaceC0444e);
        Object N4 = c0372q.N();
        Object obj2 = C0364m.f5651a;
        if (i7 || N4 == obj2) {
            N4 = new R0(interfaceC1493i, interfaceC0444e, null);
            c0372q.h0(N4);
        }
        B3.e eVar = (B3.e) N4;
        Object N5 = c0372q.N();
        if (N5 == obj2) {
            N5 = Q(obj, V.f5595s);
            c0372q.h0(N5);
        }
        InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) N5;
        boolean i8 = c0372q.i(eVar);
        Object N6 = c0372q.N();
        if (i8 || N6 == obj2) {
            N6 = new O0(eVar, interfaceC0341a0, null);
            c0372q.h0(N6);
        }
        f(interfaceC0444e, interfaceC1493i, (B3.e) N6, c0372q);
        return interfaceC0341a0;
    }

    public static final InterfaceC0341a0 w(Q3.Q q5, C0372q c0372q) {
        return v(q5, q5.getValue(), C1494j.f14697n, c0372q, 0, 0);
    }

    public static final void x(D0 d02, ArrayList arrayList, int i5) {
        int[] iArr = d02.f5470b;
        if (m(iArr, i5)) {
            arrayList.add(d02.i(i5));
            return;
        }
        int j5 = j(iArr, i5) + i5;
        for (int i6 = i5 + 1; i6 < j5; i6 += iArr[(i6 * 5) + 3]) {
            x(d02, arrayList, i6);
        }
    }

    public static final void y(String str) {
        throw new C0362l(B1.s.i("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final void z(String str) {
        throw new C0362l(B1.s.i("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }
}
