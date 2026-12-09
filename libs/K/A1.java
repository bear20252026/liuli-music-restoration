package K;

import N.C0364m;
import N.C0372q;
import N.C0374r0;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class A1 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f3444a = M.k.f5148d;

    /* renamed from: b, reason: collision with root package name */
    public static final float f3445b;

    /* renamed from: c, reason: collision with root package name */
    public static final long f3446c;

    /* renamed from: d, reason: collision with root package name */
    public static final float f3447d;

    /* renamed from: e, reason: collision with root package name */
    public static final float f3448e;

    static {
        float f5 = M.k.f5147c;
        f3445b = f5;
        f3446c = android.support.v4.media.session.b.a(f5, M.k.f5146b);
        f3447d = M.k.f5145a;
        f3448e = 2;
    }

    public static final void a(float f5, B3.c cVar, Z.o oVar, boolean z4, B3.a aVar, C0246h1 c0246h1, u.l lVar, int i5, B3.f fVar, B3.f fVar2, H3.a aVar2, C0372q c0372q, int i6, int i7) {
        int i8;
        int i9;
        c0372q.Z(1191170377);
        if ((i6 & 6) == 0) {
            i8 = (c0372q.d(f5) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i8 |= c0372q.i(cVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i8 |= c0372q.g(oVar) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i8 |= c0372q.h(z4) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i8 |= c0372q.i(aVar) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i8 |= c0372q.g(c0246h1) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i8 |= c0372q.g(lVar) ? 1048576 : 524288;
        }
        if ((12582912 & i6) == 0) {
            i8 |= c0372q.e(i5) ? 8388608 : 4194304;
        }
        if ((100663296 & i6) == 0) {
            i8 |= c0372q.i(fVar) ? 67108864 : 33554432;
        }
        if ((i6 & 805306368) == 0) {
            i8 |= c0372q.i(fVar2) ? 536870912 : 268435456;
        }
        if ((i7 & 6) == 0) {
            i9 = i7 | (c0372q.g(aVar2) ? 4 : 2);
        } else {
            i9 = i7;
        }
        if ((i8 & 306783379) == 306783378 && (i9 & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            c0372q.U();
            if ((i6 & 1) != 0 && !c0372q.B()) {
                c0372q.S();
            }
            c0372q.r();
            boolean z5 = ((29360128 & i8) == 8388608) | ((((i9 & 14) ^ 6) > 4 && c0372q.g(aVar2)) || (i9 & 6) == 4);
            Object N4 = c0372q.N();
            if (z5 || N4 == C0364m.f5651a) {
                N4 = new D1(f5, i5, aVar, aVar2);
                c0372q.h0(N4);
            }
            D1 d12 = (D1) N4;
            d12.f3494o = aVar;
            d12.f3497r = cVar;
            d12.d(f5);
            int i10 = ((i8 >> 3) & 1008) | ((i8 >> 6) & 57344);
            int i11 = i8 >> 9;
            c(d12, oVar, z4, null, lVar, fVar, fVar2, c0372q, i10 | (458752 & i11) | (i11 & 3670016));
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0275r1(f5, cVar, oVar, z4, aVar, c0246h1, lVar, i5, fVar, fVar2, aVar2, i6, i7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(float r24, B3.c r25, Z.o r26, boolean r27, H3.a r28, int r29, B3.a r30, K.C0246h1 r31, u.l r32, N.C0372q r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K.A1.b(float, B3.c, Z.o, boolean, H3.a, int, B3.a, K.h1, u.l, N.q, int, int):void");
    }

    public static final void c(D1 d12, Z.o oVar, boolean z4, C0246h1 c0246h1, u.l lVar, B3.f fVar, B3.f fVar2, C0372q c0372q, int i5) {
        int i6;
        int i7;
        C0246h1 d5;
        C0246h1 c0246h12;
        c0372q.Z(-1303883986);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(d12) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(oVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.h(z4) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0372q.g(lVar) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i6 |= c0372q.i(fVar) ? 131072 : 65536;
        }
        if ((1572864 & i5) == 0) {
            i6 |= c0372q.i(fVar2) ? 1048576 : 524288;
        }
        if ((599187 & i6) == 599186 && c0372q.D()) {
            c0372q.S();
            c0246h12 = c0246h1;
        } else {
            c0372q.U();
            if ((i5 & 1) == 0 || c0372q.B()) {
                C0267o1 c0267o1 = C0267o1.f4082a;
                i7 = i6 & (-7169);
                d5 = C0267o1.d((C0289x) c0372q.l(AbstractC0293z.f4286a));
            } else {
                c0372q.S();
                i7 = i6 & (-7169);
                d5 = c0246h1;
            }
            c0372q.r();
            if (d12.f3493n < 0) {
                throw new IllegalArgumentException("steps should be >= 0".toString());
            }
            int i8 = i7 >> 3;
            d(oVar, d12, z4, lVar, fVar, fVar2, c0372q, (i7 & 896) | (i8 & 14) | ((i7 << 3) & 112) | (i8 & 7168) | (57344 & i8) | (i8 & 458752));
            c0246h12 = d5;
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0270p1(d12, oVar, z4, c0246h12, lVar, fVar, fVar2, i5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0155, code lost:
    
        if (r5 == r3) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(Z.o r24, K.D1 r25, boolean r26, u.l r27, B3.f r28, B3.f r29, N.C0372q r30, int r31) {
        /*
            Method dump skipped, instructions count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K.A1.d(Z.o, K.D1, boolean, u.l, B3.f, B3.f, N.q, int):void");
    }

    public static final float e(float f5, float f6, float f7, float[] fArr) {
        Float valueOf;
        int i5;
        if (fArr.length == 0) {
            valueOf = null;
        } else {
            float f8 = fArr[0];
            int length = fArr.length - 1;
            if (length == 0) {
                valueOf = Float.valueOf(f8);
            } else {
                float abs = Math.abs(E3.a.Z(f6, f7, f8) - f5);
                H3.b bVar = new H3.b(1, length, 1);
                int i6 = bVar.f3026p;
                int i7 = bVar.f3025o;
                boolean z4 = i6 <= 0 ? 1 >= i7 : 1 <= i7;
                int i8 = z4 ? 1 : i7;
                while (z4) {
                    if (i8 != i7) {
                        i5 = i8 + i6;
                    } else {
                        if (!z4) {
                            throw new NoSuchElementException();
                        }
                        z4 = false;
                        i5 = i8;
                    }
                    float f9 = fArr[i8];
                    float abs2 = Math.abs(E3.a.Z(f6, f7, f9) - f5);
                    if (Float.compare(abs, abs2) > 0) {
                        f8 = f9;
                        i8 = i5;
                        abs = abs2;
                    } else {
                        i8 = i5;
                    }
                }
                valueOf = Float.valueOf(f8);
            }
        }
        return valueOf != null ? E3.a.Z(f6, f7, valueOf.floatValue()) : f5;
    }
}
