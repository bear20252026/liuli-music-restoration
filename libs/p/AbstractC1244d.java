package p;

import B2.C0055t;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;

/* renamed from: p.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1244d {

    /* renamed from: a, reason: collision with root package name */
    public static final C1263n f13345a = new C1263n(Float.POSITIVE_INFINITY);

    /* renamed from: b, reason: collision with root package name */
    public static final C1264o f13346b = new C1264o(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* renamed from: c, reason: collision with root package name */
    public static final C1265p f13347c = new C1265p(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* renamed from: d, reason: collision with root package name */
    public static final C1266q f13348d = new C1266q(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* renamed from: e, reason: collision with root package name */
    public static final C1263n f13349e = new C1263n(Float.NEGATIVE_INFINITY);

    /* renamed from: f, reason: collision with root package name */
    public static final C1264o f13350f = new C1264o(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* renamed from: g, reason: collision with root package name */
    public static final C1265p f13351g = new C1265p(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* renamed from: h, reason: collision with root package name */
    public static final C1266q f13352h = new C1266q(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static C1242c a(float f5) {
        return new C1242c(Float.valueOf(f5), C0.f13182a, Float.valueOf(0.01f), 8);
    }

    public static C1262m b(float f5, float f6, int i5) {
        if ((i5 & 2) != 0) {
            f6 = 0.0f;
        }
        return new C1262m(C0.f13182a, Float.valueOf(f5), new C1263n(f6), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static final Object c(float f5, float f6, float f7, InterfaceC1260l interfaceC1260l, B3.e eVar, InterfaceC1488d interfaceC1488d) {
        B0 b02 = C0.f13182a;
        Float f8 = new Float(f5);
        Float f9 = new Float(f6);
        C1263n c1263n = new C1263n(new Float(f7).floatValue());
        Object d5 = d(new C1262m(b02, f8, c1263n, 56), new o0(interfaceC1260l, b02, f8, f9, c1263n), Long.MIN_VALUE, new C0055t(eVar), interfaceC1488d);
        t3.a aVar = t3.a.f14864n;
        o3.z zVar = o3.z.f13166a;
        if (d5 != aVar) {
            d5 = zVar;
        }
        return d5 == aVar ? d5 : zVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x011f A[Catch: CancellationException -> 0x0040, TryCatch #0 {CancellationException -> 0x0040, blocks: (B:13:0x0038, B:16:0x010a, B:18:0x011f, B:20:0x0146, B:27:0x015e, B:36:0x0054), top: B:8:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0184  */
    /* JADX WARN: Type inference failed for: r10v0, types: [s3.d, p.j0] */
    /* JADX WARN: Type inference failed for: r15v0, types: [C3.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v22, types: [N.W] */
    /* JADX WARN: Type inference failed for: r1v36, types: [N.W] */
    /* JADX WARN: Type inference failed for: r2v10, types: [N.W] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [C3.w] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [p.m] */
    /* JADX WARN: Type inference failed for: r5v7, types: [N.W] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(p.C1262m r25, p.InterfaceC1252h r26, long r27, B3.c r29, s3.InterfaceC1488d r30) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p.AbstractC1244d.d(p.m, p.h, long, B3.c, s3.d):java.lang.Object");
    }

    public static /* synthetic */ Object e(float f5, float f6, InterfaceC1260l interfaceC1260l, B3.e eVar, InterfaceC1488d interfaceC1488d, int i5) {
        if ((i5 & 8) != 0) {
            interfaceC1260l = q(0.0f, 0.0f, null, 7);
        }
        return c(f5, f6, 0.0f, interfaceC1260l, eVar, interfaceC1488d);
    }

    public static final Object f(C1262m c1262m, C1272x c1272x, boolean z4, B3.c cVar, InterfaceC1488d interfaceC1488d) {
        Object d5 = d(c1262m, new C1271w(c1272x, c1262m.f13427n, c1262m.f13428o.getValue(), c1262m.f13429p), z4 ? c1262m.f13430q : Long.MIN_VALUE, cVar, interfaceC1488d);
        return d5 == t3.a.f14864n ? d5 : o3.z.f13166a;
    }

    public static final G g(J j5, float f5, float f6, C1237F c1237f, String str, C0372q c0372q, int i5, int i6) {
        return j(j5, Float.valueOf(f5), Float.valueOf(f6), C0.f13182a, c1237f, (i6 & 8) != 0 ? "FloatAnimation" : str, c0372q, (i5 & 1022) | 32768 | ((i5 << 3) & 458752), 0);
    }

    public static final Object h(C1262m c1262m, Float f5, InterfaceC1260l interfaceC1260l, boolean z4, B3.c cVar, InterfaceC1488d interfaceC1488d) {
        Object d5 = d(c1262m, new o0(interfaceC1260l, c1262m.f13427n, c1262m.f13428o.getValue(), f5, c1262m.f13429p), z4 ? c1262m.f13430q : Long.MIN_VALUE, cVar, interfaceC1488d);
        return d5 == t3.a.f14864n ? d5 : o3.z.f13166a;
    }

    public static /* synthetic */ Object i(C1262m c1262m, Float f5, C1251g0 c1251g0, boolean z4, B3.c cVar, InterfaceC1488d interfaceC1488d, int i5) {
        if ((i5 & 2) != 0) {
            c1251g0 = q(0.0f, 0.0f, null, 7);
        }
        C1251g0 c1251g02 = c1251g0;
        if ((i5 & 8) != 0) {
            cVar = n0.f13447p;
        }
        return h(c1262m, f5, c1251g02, z4, cVar, interfaceC1488d);
    }

    public static final G j(J j5, Number number, Number number2, B0 b02, C1237F c1237f, String str, C0372q c0372q, int i5, int i6) {
        Object N4 = c0372q.N();
        N.V v4 = C0364m.f5651a;
        if (N4 == v4) {
            N4 = new G(j5, number, number2, b02, c1237f);
            c0372q.h0(N4);
        }
        G g5 = (G) N4;
        boolean z4 = true;
        boolean z5 = ((((i5 & 112) ^ 48) > 32 && c0372q.i(number)) || (i5 & 48) == 32) | ((((i5 & 896) ^ 384) > 256 && c0372q.i(number2)) || (i5 & 384) == 256);
        if ((((57344 & i5) ^ 24576) <= 16384 || !c0372q.i(c1237f)) && (i5 & 24576) != 16384) {
            z4 = false;
        }
        boolean z6 = z5 | z4;
        Object N5 = c0372q.N();
        if (z6 || N5 == v4) {
            N5 = new C.J(number, g5, number2, c1237f, 4);
            c0372q.h0(N5);
        }
        C0346d.g((B3.a) N5, c0372q);
        boolean i7 = c0372q.i(j5);
        Object N6 = c0372q.N();
        if (i7 || N6 == v4) {
            N6 = new C0055t(j5, 24, g5);
            c0372q.h0(N6);
        }
        C0346d.c(g5, (B3.c) N6, c0372q);
        return g5;
    }

    public static final r k(r rVar) {
        r c5 = rVar.c();
        int b5 = c5.b();
        for (int i5 = 0; i5 < b5; i5++) {
            c5.e(rVar.a(i5), i5);
        }
        return c5;
    }

    public static C1262m l(C1262m c1262m, float f5, float f6, int i5) {
        if ((i5 & 1) != 0) {
            f5 = ((Number) c1262m.f13428o.getValue()).floatValue();
        }
        if ((i5 & 2) != 0) {
            f6 = ((C1263n) c1262m.f13429p).f13438a;
        }
        return new C1262m(c1262m.f13427n, Float.valueOf(f5), new C1263n(f6), c1262m.f13430q, c1262m.f13431r, c1262m.f13432s);
    }

    public static final void m(C1258k c1258k, long j5, float f5, InterfaceC1252h interfaceC1252h, C1262m c1262m, B3.c cVar) {
        long d5 = f5 == 0.0f ? interfaceC1252h.d() : ((float) (j5 - c1258k.f13411c)) / f5;
        c1258k.f13415g = j5;
        c1258k.f13413e.setValue(interfaceC1252h.c(d5));
        c1258k.f13414f = interfaceC1252h.g(d5);
        if (interfaceC1252h.h(d5)) {
            c1258k.f13416h = c1258k.f13415g;
            c1258k.f13417i.setValue(Boolean.FALSE);
        }
        s(c1258k, c1262m);
        cVar.invoke(c1258k);
    }

    public static final float n(InterfaceC1493i interfaceC1493i) {
        Z.p pVar = (Z.p) interfaceC1493i.i(Z.b.f7907C);
        float I = pVar != null ? pVar.I() : 1.0f;
        if (I >= 0.0f) {
            return I;
        }
        throw new IllegalStateException("negative scale factor");
    }

    public static C1237F o(InterfaceC1273y interfaceC1273y, int i5, long j5, int i6) {
        if ((i6 & 2) != 0) {
            i5 = 1;
        }
        if ((i6 & 4) != 0) {
            j5 = 0;
        }
        return new C1237F(interfaceC1273y, i5, j5);
    }

    public static final J p(String str, C0372q c0372q, int i5) {
        Object N4 = c0372q.N();
        if (N4 == C0364m.f5651a) {
            N4 = new J();
            c0372q.h0(N4);
        }
        J j5 = (J) N4;
        j5.a(0, c0372q);
        return j5;
    }

    public static C1251g0 q(float f5, float f6, Object obj, int i5) {
        if ((i5 & 1) != 0) {
            f5 = 1.0f;
        }
        if ((i5 & 2) != 0) {
            f6 = 1500.0f;
        }
        if ((i5 & 4) != 0) {
            obj = null;
        }
        return new C1251g0(f5, f6, obj);
    }

    public static A0 r(int i5, int i6, InterfaceC1274z interfaceC1274z, int i7) {
        if ((i7 & 1) != 0) {
            i5 = 300;
        }
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        if ((i7 & 4) != 0) {
            interfaceC1274z = AbstractC1232A.f13175a;
        }
        return new A0(i5, i6, interfaceC1274z);
    }

    public static final void s(C1258k c1258k, C1262m c1262m) {
        c1262m.f13428o.setValue(c1258k.f13413e.getValue());
        r rVar = c1262m.f13429p;
        r rVar2 = c1258k.f13414f;
        int b5 = rVar.b();
        for (int i5 = 0; i5 < b5; i5++) {
            rVar.e(rVar2.a(i5), i5);
        }
        c1262m.f13431r = c1258k.f13416h;
        c1262m.f13430q = c1258k.f13415g;
        c1262m.f13432s = ((Boolean) c1258k.f13417i.getValue()).booleanValue();
    }
}
