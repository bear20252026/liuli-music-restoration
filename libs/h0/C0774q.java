package h0;

import G.C0188q;
import g0.L;
import java.util.Arrays;

/* renamed from: h0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0774q extends AbstractC0760c {

    /* renamed from: r, reason: collision with root package name */
    public static final C0188q f9847r = new C0188q(22);

    /* renamed from: d, reason: collision with root package name */
    public final C0776s f9848d;

    /* renamed from: e, reason: collision with root package name */
    public final float f9849e;

    /* renamed from: f, reason: collision with root package name */
    public final float f9850f;

    /* renamed from: g, reason: collision with root package name */
    public final C0775r f9851g;

    /* renamed from: h, reason: collision with root package name */
    public final float[] f9852h;

    /* renamed from: i, reason: collision with root package name */
    public final float[] f9853i;

    /* renamed from: j, reason: collision with root package name */
    public final float[] f9854j;

    /* renamed from: k, reason: collision with root package name */
    public final InterfaceC0766i f9855k;

    /* renamed from: l, reason: collision with root package name */
    public final C0773p f9856l;

    /* renamed from: m, reason: collision with root package name */
    public final C0770m f9857m;

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC0766i f9858n;

    /* renamed from: o, reason: collision with root package name */
    public final C0773p f9859o;

    /* renamed from: p, reason: collision with root package name */
    public final C0770m f9860p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f9861q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0226, code lost:
    
        if (h0.AbstractC0767j.f(r3[4] - r3[0], r3[5] - r3[1], r9[4], r9[5]) >= 0.0f) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0235  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0774q(java.lang.String r33, float[] r34, h0.C0776s r35, float[] r36, h0.InterfaceC0766i r37, h0.InterfaceC0766i r38, float r39, float r40, h0.C0775r r41, int r42) {
        /*
            Method dump skipped, instructions count: 746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C0774q.<init>(java.lang.String, float[], h0.s, float[], h0.i, h0.i, float, float, h0.r, int):void");
    }

    @Override // h0.AbstractC0760c
    public final float a(int i5) {
        return this.f9850f;
    }

    @Override // h0.AbstractC0760c
    public final float b(int i5) {
        return this.f9849e;
    }

    @Override // h0.AbstractC0760c
    public final boolean c() {
        return this.f9861q;
    }

    @Override // h0.AbstractC0760c
    public final long d(float f5, float f6, float f7) {
        double d5 = f5;
        C0770m c0770m = this.f9860p;
        float g5 = (float) c0770m.g(d5);
        float g6 = (float) c0770m.g(f6);
        float g7 = (float) c0770m.g(f7);
        float[] fArr = this.f9853i;
        float f8 = (fArr[6] * g7) + (fArr[3] * g6) + (fArr[0] * g5);
        float f9 = (fArr[7] * g7) + (fArr[4] * g6) + (fArr[1] * g5);
        return (Float.floatToRawIntBits(f9) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32);
    }

    @Override // h0.AbstractC0760c
    public final float e(float f5, float f6, float f7) {
        double d5 = f5;
        C0770m c0770m = this.f9860p;
        float g5 = (float) c0770m.g(d5);
        float g6 = (float) c0770m.g(f6);
        float g7 = (float) c0770m.g(f7);
        float[] fArr = this.f9853i;
        return (fArr[8] * g7) + (fArr[5] * g6) + (fArr[2] * g5);
    }

    @Override // h0.AbstractC0760c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0774q.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        C0774q c0774q = (C0774q) obj;
        if (Float.compare(c0774q.f9849e, this.f9849e) != 0 || Float.compare(c0774q.f9850f, this.f9850f) != 0 || !C3.l.a(this.f9848d, c0774q.f9848d) || !Arrays.equals(this.f9852h, c0774q.f9852h)) {
            return false;
        }
        C0775r c0775r = c0774q.f9851g;
        C0775r c0775r2 = this.f9851g;
        if (c0775r2 != null) {
            return C3.l.a(c0775r2, c0775r);
        }
        if (c0775r == null) {
            return true;
        }
        if (C3.l.a(this.f9855k, c0774q.f9855k)) {
            return C3.l.a(this.f9858n, c0774q.f9858n);
        }
        return false;
    }

    @Override // h0.AbstractC0760c
    public final long f(float f5, float f6, float f7, float f8, AbstractC0760c abstractC0760c) {
        float[] fArr = this.f9854j;
        float f9 = (fArr[6] * f7) + (fArr[3] * f6) + (fArr[0] * f5);
        float f10 = (fArr[7] * f7) + (fArr[4] * f6) + (fArr[1] * f5);
        float f11 = (fArr[8] * f7) + (fArr[5] * f6) + (fArr[2] * f5);
        C0770m c0770m = this.f9857m;
        return L.b((float) c0770m.g(f9), (float) c0770m.g(f10), (float) c0770m.g(f11), f8, abstractC0760c);
    }

    @Override // h0.AbstractC0760c
    public final int hashCode() {
        int hashCode = (Arrays.hashCode(this.f9852h) + ((this.f9848d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f5 = this.f9849e;
        int floatToIntBits = (hashCode + (f5 == 0.0f ? 0 : Float.floatToIntBits(f5))) * 31;
        float f6 = this.f9850f;
        int floatToIntBits2 = (floatToIntBits + (f6 == 0.0f ? 0 : Float.floatToIntBits(f6))) * 31;
        C0775r c0775r = this.f9851g;
        int hashCode2 = floatToIntBits2 + (c0775r != null ? c0775r.hashCode() : 0);
        if (c0775r == null) {
            return this.f9858n.hashCode() + ((this.f9855k.hashCode() + (hashCode2 * 31)) * 31);
        }
        return hashCode2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0774q(java.lang.String r12, float[] r13, h0.C0776s r14, final h0.C0775r r15, int r16) {
        /*
            r11 = this;
            r9 = r15
            double r0 = r9.f9867f
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            double r4 = r9.f9868g
            if (r0 != 0) goto L17
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 != 0) goto L17
            h0.o r1 = new h0.o
            r6 = 0
            r1.<init>()
        L15:
            r6 = r1
            goto L1e
        L17:
            h0.o r1 = new h0.o
            r6 = 1
            r1.<init>()
            goto L15
        L1e:
            if (r0 != 0) goto L2c
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L2c
            h0.o r0 = new h0.o
            r1 = 2
            r0.<init>()
        L2a:
            r7 = r0
            goto L33
        L2c:
            h0.o r0 = new h0.o
            r1 = 3
            r0.<init>()
            goto L2a
        L33:
            r8 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            r10 = 0
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r5 = r6
            r6 = r7
            r7 = r10
            r9 = r15
            r10 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C0774q.<init>(java.lang.String, float[], h0.s, h0.r, int):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0774q(java.lang.String r18, float[] r19, h0.C0776s r20, final double r21, float r23, float r24, int r25) {
        /*
            r17 = this;
            r1 = r21
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            G.q r3 = h0.C0774q.f9847r
            if (r0 != 0) goto Lc
            r11 = r3
            goto L13
        Lc:
            h0.n r4 = new h0.n
            r5 = 0
            r4.<init>()
            r11 = r4
        L13:
            if (r0 != 0) goto L17
        L15:
            r12 = r3
            goto L1e
        L17:
            h0.n r3 = new h0.n
            r0 = 1
            r3.<init>()
            goto L15
        L1e:
            h0.r r15 = new h0.r
            r7 = 0
            r9 = 0
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r5 = 0
            r0 = r15
            r1 = r21
            r0.<init>(r1, r3, r5, r7, r9)
            r10 = 0
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r13 = r23
            r14 = r24
            r16 = r25
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C0774q.<init>(java.lang.String, float[], h0.s, double, float, float, int):void");
    }
}
