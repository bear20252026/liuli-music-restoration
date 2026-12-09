package p;

import G.C0188q;
import h1.C0792h;
import m.C1010o;
import m.C1011p;

/* loaded from: classes.dex */
public final class I0 implements E0 {

    /* renamed from: n, reason: collision with root package name */
    public final C1010o f13223n;

    /* renamed from: o, reason: collision with root package name */
    public final C1011p f13224o;

    /* renamed from: p, reason: collision with root package name */
    public final int f13225p;

    /* renamed from: q, reason: collision with root package name */
    public final InterfaceC1274z f13226q;

    /* renamed from: r, reason: collision with root package name */
    public int[] f13227r;

    /* renamed from: s, reason: collision with root package name */
    public float[] f13228s;

    /* renamed from: t, reason: collision with root package name */
    public r f13229t;

    /* renamed from: u, reason: collision with root package name */
    public r f13230u;

    /* renamed from: v, reason: collision with root package name */
    public r f13231v;

    /* renamed from: w, reason: collision with root package name */
    public r f13232w;

    /* renamed from: x, reason: collision with root package name */
    public float[] f13233x;

    /* renamed from: y, reason: collision with root package name */
    public float[] f13234y;

    /* renamed from: z, reason: collision with root package name */
    public C0792h f13235z;

    public I0(C1010o c1010o, C1011p c1011p, int i5, C0188q c0188q) {
        this.f13223n = c1010o;
        this.f13224o = c1011p;
        this.f13225p = i5;
        this.f13226q = c0188q;
    }

    public final int a(int i5) {
        int i6;
        C1010o c1010o = this.f13223n;
        int i7 = c1010o.f11587b;
        if (i7 < 0) {
            throw new IllegalArgumentException("fromIndex(0) > toIndex(" + i7 + ')');
        }
        int i8 = i7 - 1;
        int i9 = 0;
        while (true) {
            if (i9 <= i8) {
                i6 = (i9 + i8) >>> 1;
                int c5 = c1010o.c(i6);
                if (c5 >= i5) {
                    if (c5 <= i5) {
                        break;
                    }
                    i8 = i6 - 1;
                } else {
                    i9 = i6 + 1;
                }
            } else {
                i6 = -(i9 + 1);
                break;
            }
        }
        return i6 < -1 ? -(i6 + 2) : i6;
    }

    public final float d(int i5, int i6, boolean z4) {
        InterfaceC1274z interfaceC1274z;
        float f5;
        C1010o c1010o = this.f13223n;
        if (i5 >= c1010o.f11587b - 1) {
            f5 = i6;
        } else {
            int c5 = c1010o.c(i5);
            int c6 = c1010o.c(i5 + 1);
            if (i6 == c5) {
                f5 = c5;
            } else {
                int i7 = c6 - c5;
                H0 h02 = (H0) this.f13224o.f(c5);
                if (h02 == null || (interfaceC1274z = h02.f13216b) == null) {
                    interfaceC1274z = this.f13226q;
                }
                float f6 = i7;
                float f7 = interfaceC1274z.f((i6 - c5) / f6);
                if (z4) {
                    return f7;
                }
                f5 = (f6 * f7) + c5;
            }
        }
        return f5 / ((float) 1000);
    }

    @Override // p.D0
    public final r f(long j5, r rVar, r rVar2, r rVar3) {
        int i5 = 0;
        long r5 = m4.d.r((j5 / 1000000) - 0, 0L, l());
        if (r5 < 0) {
            return rVar3;
        }
        h(rVar, rVar2, rVar3);
        if (this.f13235z == null) {
            r g5 = g((r5 - 1) * 1000000, rVar, rVar2, rVar3);
            r g6 = g(r5 * 1000000, rVar, rVar2, rVar3);
            int b5 = g5.b();
            while (i5 < b5) {
                r rVar4 = this.f13230u;
                if (rVar4 == null) {
                    C3.l.j("velocityVector");
                    throw null;
                }
                rVar4.e((g5.a(i5) - g6.a(i5)) * 1000.0f, i5);
                i5++;
            }
            r rVar5 = this.f13230u;
            if (rVar5 != null) {
                return rVar5;
            }
            C3.l.j("velocityVector");
            throw null;
        }
        int i6 = (int) r5;
        float d5 = d(a(i6), i6, false);
        C0792h c0792h = this.f13235z;
        if (c0792h == null) {
            C3.l.j("arcSpline");
            throw null;
        }
        float[] fArr = this.f13234y;
        if (fArr == null) {
            C3.l.j("slopeArray");
            throw null;
        }
        C1268t[][] c1268tArr = (C1268t[][]) c0792h.f9926o;
        float f5 = c1268tArr[0][0].f13487a;
        if (d5 < f5) {
            d5 = f5;
        } else if (d5 > c1268tArr[c1268tArr.length - 1][0].f13488b) {
            d5 = c1268tArr[c1268tArr.length - 1][0].f13488b;
        }
        int length = c1268tArr.length;
        boolean z4 = false;
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = 0;
            int i9 = 0;
            while (i8 < fArr.length) {
                C1268t c1268t = c1268tArr[i7][i9];
                if (d5 <= c1268t.f13488b) {
                    if (c1268t.f13504r) {
                        fArr[i8] = c1268t.f13500n;
                        fArr[i8 + 1] = c1268t.f13501o;
                    } else {
                        c1268t.c(d5);
                        fArr[i8] = c1268tArr[i7][i9].a();
                        fArr[i8 + 1] = c1268tArr[i7][i9].b();
                    }
                    z4 = true;
                }
                i8 += 2;
                i9++;
            }
            if (z4) {
                break;
            }
        }
        float[] fArr2 = this.f13234y;
        if (fArr2 == null) {
            C3.l.j("slopeArray");
            throw null;
        }
        int length2 = fArr2.length;
        while (i5 < length2) {
            r rVar6 = this.f13230u;
            if (rVar6 == null) {
                C3.l.j("velocityVector");
                throw null;
            }
            float[] fArr3 = this.f13234y;
            if (fArr3 == null) {
                C3.l.j("slopeArray");
                throw null;
            }
            rVar6.e(fArr3[i5], i5);
            i5++;
        }
        r rVar7 = this.f13230u;
        if (rVar7 != null) {
            return rVar7;
        }
        C3.l.j("velocityVector");
        throw null;
    }

    @Override // p.D0
    public final r g(long j5, r rVar, r rVar2, r rVar3) {
        int i5;
        r rVar4 = rVar;
        r rVar5 = rVar2;
        int i6 = 1;
        int i7 = 0;
        int r5 = (int) m4.d.r((j5 / 1000000) - 0, 0L, l());
        C1011p c1011p = this.f13224o;
        if (c1011p.b(r5)) {
            Object f5 = c1011p.f(r5);
            C3.l.c(f5);
            return ((H0) f5).f13215a;
        }
        if (r5 >= this.f13225p) {
            return rVar5;
        }
        if (r5 <= 0) {
            return rVar4;
        }
        h(rVar4, rVar5, rVar3);
        if (this.f13235z == null) {
            int a5 = a(r5);
            float d5 = d(a5, r5, true);
            C1010o c1010o = this.f13223n;
            int c5 = c1010o.c(a5);
            if (c1011p.b(c5)) {
                Object f6 = c1011p.f(c5);
                C3.l.c(f6);
                rVar4 = ((H0) f6).f13215a;
            }
            int c6 = c1010o.c(a5 + 1);
            if (c1011p.b(c6)) {
                Object f7 = c1011p.f(c6);
                C3.l.c(f7);
                rVar5 = ((H0) f7).f13215a;
            }
            r rVar6 = this.f13229t;
            if (rVar6 == null) {
                C3.l.j("valueVector");
                throw null;
            }
            int b5 = rVar6.b();
            for (int i8 = 0; i8 < b5; i8++) {
                r rVar7 = this.f13229t;
                if (rVar7 == null) {
                    C3.l.j("valueVector");
                    throw null;
                }
                float a6 = rVar4.a(i8);
                float a7 = rVar5.a(i8);
                B0 b02 = C0.f13182a;
                rVar7.e((a7 * d5) + ((1 - d5) * a6), i8);
            }
            r rVar8 = this.f13229t;
            if (rVar8 != null) {
                return rVar8;
            }
            C3.l.j("valueVector");
            throw null;
        }
        float d6 = d(a(r5), r5, false);
        C0792h c0792h = this.f13235z;
        if (c0792h == null) {
            C3.l.j("arcSpline");
            throw null;
        }
        float[] fArr = this.f13233x;
        if (fArr == null) {
            C3.l.j("posArray");
            throw null;
        }
        C1268t[][] c1268tArr = (C1268t[][]) c0792h.f9926o;
        float f8 = c1268tArr[0][0].f13487a;
        if (d6 < f8 || d6 > c1268tArr[c1268tArr.length - 1][0].f13488b) {
            if (d6 > c1268tArr[c1268tArr.length - 1][0].f13488b) {
                i5 = c1268tArr.length - 1;
                f8 = c1268tArr[c1268tArr.length - 1][0].f13488b;
            } else {
                i5 = 0;
            }
            float f9 = d6 - f8;
            int i9 = 0;
            int i10 = 0;
            while (i9 < fArr.length) {
                C1268t c1268t = c1268tArr[i5][i10];
                if (c1268t.f13504r) {
                    float f10 = c1268t.f13487a;
                    float f11 = c1268t.f13497k;
                    float f12 = c1268t.f13491e;
                    float f13 = c1268t.f13489c;
                    fArr[i9] = (c1268t.f13500n * f9) + ((f12 - f13) * (f8 - f10) * f11) + f13;
                    float f14 = (f8 - f10) * f11;
                    float f15 = c1268t.f13492f;
                    float f16 = c1268t.f13490d;
                    fArr[i9 + 1] = (c1268t.f13501o * f9) + ((f15 - f16) * f14) + f16;
                } else {
                    c1268t.c(f8);
                    C1268t c1268t2 = c1268tArr[i5][i10];
                    fArr[i9] = (c1268t2.a() * f9) + (c1268t2.f13498l * c1268t2.f13494h) + c1268t2.f13500n;
                    C1268t c1268t3 = c1268tArr[i5][i10];
                    fArr[i9 + 1] = (c1268t3.b() * f9) + (c1268t3.f13499m * c1268t3.f13495i) + c1268t3.f13501o;
                }
                i9 += 2;
                i10++;
            }
        } else {
            int length = c1268tArr.length;
            int i11 = 0;
            boolean z4 = false;
            while (i11 < length) {
                int i12 = i7;
                int i13 = i12;
                while (i12 < fArr.length) {
                    C1268t c1268t4 = c1268tArr[i11][i13];
                    if (d6 <= c1268t4.f13488b) {
                        if (c1268t4.f13504r) {
                            float f17 = c1268t4.f13487a;
                            float f18 = c1268t4.f13497k;
                            float f19 = c1268t4.f13491e;
                            float f20 = c1268t4.f13489c;
                            fArr[i12] = ((f19 - f20) * (d6 - f17) * f18) + f20;
                            float f21 = (d6 - f17) * f18;
                            float f22 = c1268t4.f13492f;
                            float f23 = c1268t4.f13490d;
                            fArr[i12 + 1] = ((f22 - f23) * f21) + f23;
                        } else {
                            c1268t4.c(d6);
                            C1268t c1268t5 = c1268tArr[i11][i13];
                            fArr[i12] = (c1268t5.f13498l * c1268t5.f13494h) + c1268t5.f13500n;
                            fArr[i12 + 1] = (c1268t5.f13499m * c1268t5.f13495i) + c1268t5.f13501o;
                        }
                        z4 = true;
                    }
                    i12 += 2;
                    i6 = 1;
                    i13++;
                }
                if (z4) {
                    break;
                }
                i11 += i6;
                i7 = 0;
            }
        }
        float[] fArr2 = this.f13233x;
        if (fArr2 == null) {
            C3.l.j("posArray");
            throw null;
        }
        int length2 = fArr2.length;
        for (int i14 = 0; i14 < length2; i14++) {
            r rVar9 = this.f13229t;
            if (rVar9 == null) {
                C3.l.j("valueVector");
                throw null;
            }
            float[] fArr3 = this.f13233x;
            if (fArr3 == null) {
                C3.l.j("posArray");
                throw null;
            }
            rVar9.e(fArr3[i14], i14);
        }
        r rVar10 = this.f13229t;
        if (rVar10 != null) {
            return rVar10;
        }
        C3.l.j("valueVector");
        throw null;
    }

    public final void h(r rVar, r rVar2, r rVar3) {
        float[] fArr;
        float[] fArr2;
        boolean z4 = this.f13235z != null;
        r rVar4 = this.f13229t;
        C1011p c1011p = this.f13224o;
        C1010o c1010o = this.f13223n;
        if (rVar4 == null) {
            this.f13229t = rVar.c();
            this.f13230u = rVar3.c();
            int i5 = c1010o.f11587b;
            float[] fArr3 = new float[i5];
            for (int i6 = 0; i6 < i5; i6++) {
                fArr3[i6] = c1010o.c(i6) / ((float) 1000);
            }
            this.f13228s = fArr3;
            int i7 = c1010o.f11587b;
            int[] iArr = new int[i7];
            for (int i8 = 0; i8 < i7; i8++) {
                H0 h02 = (H0) c1011p.f(c1010o.c(i8));
                int i9 = h02 != null ? h02.f13217c : 0;
                if (i9 != 0) {
                    z4 = true;
                }
                iArr[i8] = i9;
            }
            this.f13227r = iArr;
        }
        if (z4) {
            if (this.f13235z != null) {
                r rVar5 = this.f13231v;
                if (rVar5 == null) {
                    C3.l.j("lastInitialValue");
                    throw null;
                }
                if (rVar5.equals(rVar)) {
                    r rVar6 = this.f13232w;
                    if (rVar6 == null) {
                        C3.l.j("lastTargetValue");
                        throw null;
                    }
                    if (rVar6.equals(rVar2)) {
                        return;
                    }
                }
            }
            this.f13231v = rVar;
            this.f13232w = rVar2;
            int b5 = rVar.b() + (rVar.b() % 2);
            this.f13233x = new float[b5];
            this.f13234y = new float[b5];
            int i10 = c1010o.f11587b;
            float[][] fArr4 = new float[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                int c5 = c1010o.c(i11);
                if (c5 != 0) {
                    if (c5 != this.f13225p) {
                        fArr = new float[b5];
                        Object f5 = c1011p.f(c5);
                        C3.l.c(f5);
                        H0 h03 = (H0) f5;
                        for (int i12 = 0; i12 < b5; i12++) {
                            fArr[i12] = h03.f13215a.a(i12);
                        }
                    } else if (c1011p.b(c5)) {
                        fArr = new float[b5];
                        Object f6 = c1011p.f(c5);
                        C3.l.c(f6);
                        H0 h04 = (H0) f6;
                        for (int i13 = 0; i13 < b5; i13++) {
                            fArr[i13] = h04.f13215a.a(i13);
                        }
                    } else {
                        fArr2 = new float[b5];
                        for (int i14 = 0; i14 < b5; i14++) {
                            fArr2[i14] = rVar2.a(i14);
                        }
                    }
                    fArr2 = fArr;
                } else if (c1011p.b(c5)) {
                    fArr = new float[b5];
                    Object f7 = c1011p.f(c5);
                    C3.l.c(f7);
                    H0 h05 = (H0) f7;
                    for (int i15 = 0; i15 < b5; i15++) {
                        fArr[i15] = h05.f13215a.a(i15);
                    }
                    fArr2 = fArr;
                } else {
                    fArr2 = new float[b5];
                    for (int i16 = 0; i16 < b5; i16++) {
                        fArr2[i16] = rVar.a(i16);
                    }
                }
                fArr4[i11] = fArr2;
            }
            int[] iArr2 = this.f13227r;
            if (iArr2 == null) {
                C3.l.j("modes");
                throw null;
            }
            float[] fArr5 = this.f13228s;
            if (fArr5 == null) {
                C3.l.j("times");
                throw null;
            }
            this.f13235z = new C0792h(iArr2, fArr5, fArr4);
        }
    }

    @Override // p.E0
    public final int j() {
        return 0;
    }

    @Override // p.E0
    public final int l() {
        return this.f13225p;
    }
}
