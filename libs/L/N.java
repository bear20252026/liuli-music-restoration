package L;

import N.C0346d;
import N.C0372q;
import N.C0374r0;
import g0.C0743u;
import w0.AbstractC1624S;
import w0.C1651u;
import w0.InterfaceC1615I;

/* loaded from: classes.dex */
public abstract class N {

    /* renamed from: b, reason: collision with root package name */
    public static final float f4755b;

    /* renamed from: g, reason: collision with root package name */
    public static final float f4760g;

    /* renamed from: h, reason: collision with root package name */
    public static final float f4761h;

    /* renamed from: i, reason: collision with root package name */
    public static final Z.o f4762i;

    /* renamed from: a, reason: collision with root package name */
    public static final long f4754a = J2.a.s(0, 0, 0, 0);

    /* renamed from: c, reason: collision with root package name */
    public static final float f4756c = 12;

    /* renamed from: d, reason: collision with root package name */
    public static final float f4757d = 4;

    /* renamed from: e, reason: collision with root package name */
    public static final float f4758e = 2;

    /* renamed from: f, reason: collision with root package name */
    public static final float f4759f = 24;

    static {
        float f5 = 16;
        f4755b = f5;
        f4760g = f5;
        f4761h = f5;
        float f6 = 48;
        f4762i = androidx.compose.foundation.layout.d.a(Z.l.f7932b, f6, f6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:292:0x034f, code lost:
    
        if (r5 != false) goto L219;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0321, code lost:
    
        if (r5 != false) goto L207;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0427 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x04d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x06e1  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x070e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0413  */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v69 */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v73 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(int r43, int r44, B3.e r45, B3.e r46, B3.e r47, B3.e r48, B3.e r49, B3.e r50, B3.e r51, B3.e r52, B3.e r53, G.C0188q r54, K.K1 r55, N.C0372q r56, java.lang.String r57, u.l r58, v.L r59, boolean r60, boolean r61, boolean r62) {
        /*
            Method dump skipped, instructions count: 1926
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: L.N.a(int, int, B3.e, B3.e, B3.e, B3.e, B3.e, B3.e, B3.e, B3.e, B3.e, G.q, K.K1, N.q, java.lang.String, u.l, v.L, boolean, boolean, boolean):void");
    }

    public static final void b(long j5, H0.J j6, B3.e eVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(1208685580);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.f(j5) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(j6) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(eVar) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            u.a(j5, j6, eVar, c0372q, i6 & 1022);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new D(j5, j6, eVar, i5, 1);
        }
    }

    public static final void c(long j5, B3.e eVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(660142980);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.f(j5) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(eVar) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            C0346d.a(K.D.f3474a.a(new C0743u(j5)), eVar, c0372q, (i6 & 112) | 8);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new L(j5, eVar, i5);
        }
    }

    public static final Object d(InterfaceC1615I interfaceC1615I) {
        Object h5 = interfaceC1615I.h();
        C1651u c1651u = h5 instanceof C1651u ? (C1651u) h5 : null;
        if (c1651u != null) {
            return c1651u.f16090A;
        }
        return null;
    }

    public static final int e(AbstractC1624S abstractC1624S) {
        if (abstractC1624S != null) {
            return abstractC1624S.f16035o;
        }
        return 0;
    }

    public static final int f(AbstractC1624S abstractC1624S) {
        if (abstractC1624S != null) {
            return abstractC1624S.f16034n;
        }
        return 0;
    }
}
