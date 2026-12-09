package h0;

/* renamed from: h0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0767j {

    /* renamed from: a, reason: collision with root package name */
    public static final C0776s f9829a = new C0776s(0.31006f, 0.31616f);

    /* renamed from: b, reason: collision with root package name */
    public static final C0776s f9830b = new C0776s(0.34567f, 0.3585f);

    /* renamed from: c, reason: collision with root package name */
    public static final C0776s f9831c = new C0776s(0.32168f, 0.33767f);

    /* renamed from: d, reason: collision with root package name */
    public static final C0776s f9832d = new C0776s(0.31271f, 0.32902f);

    /* renamed from: e, reason: collision with root package name */
    public static final float[] f9833e = {0.964212f, 1.0f, 0.825188f};

    public static AbstractC0760c a(AbstractC0760c abstractC0760c) {
        C0776s c0776s = f9830b;
        C0758a c0758a = C0758a.f9790b;
        if (!AbstractC0759b.a(abstractC0760c.f9798b, AbstractC0759b.f9792a)) {
            return abstractC0760c;
        }
        C0774q c0774q = (C0774q) abstractC0760c;
        C0776s c0776s2 = c0774q.f9848d;
        if (d(c0776s2, c0776s)) {
            return abstractC0760c;
        }
        float[] a5 = c0776s.a();
        return new C0774q(c0774q.f9797a, c0774q.f9852h, c0776s, h(c(c0758a.f9791a, c0776s2.a(), a5), c0774q.f9853i), c0774q.f9855k, c0774q.f9858n, c0774q.f9849e, c0774q.f9850f, c0774q.f9851g, -1);
    }

    public static float b(float[] fArr) {
        float f5 = fArr[0];
        float f6 = fArr[1];
        float f7 = fArr[2];
        float f8 = fArr[3];
        float f9 = fArr[4];
        float f10 = fArr[5];
        float f11 = (((((f7 * f10) + ((f6 * f9) + (f5 * f8))) - (f8 * f9)) - (f6 * f7)) - (f5 * f10)) * 0.5f;
        return f11 < 0.0f ? -f11 : f11;
    }

    public static final float[] c(float[] fArr, float[] fArr2, float[] fArr3) {
        j(fArr, fArr2);
        j(fArr, fArr3);
        return h(g(fArr), i(new float[]{fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]}, fArr));
    }

    public static final boolean d(C0776s c0776s, C0776s c0776s2) {
        if (c0776s == c0776s2) {
            return true;
        }
        return Math.abs(c0776s.f9869a - c0776s2.f9869a) < 0.001f && Math.abs(c0776s.f9870b - c0776s2.f9870b) < 0.001f;
    }

    public static final C0764g e(AbstractC0760c abstractC0760c, AbstractC0760c abstractC0760c2, int i5) {
        if (abstractC0760c == abstractC0760c2) {
            return new C0764g(abstractC0760c, abstractC0760c, 1);
        }
        long j5 = AbstractC0759b.f9792a;
        return (AbstractC0759b.a(abstractC0760c.f9798b, j5) && AbstractC0759b.a(abstractC0760c2.f9798b, j5)) ? new C0763f((C0774q) abstractC0760c, (C0774q) abstractC0760c2, i5) : new C0764g(abstractC0760c, abstractC0760c2, i5);
    }

    public static float f(float f5, float f6, float f7, float f8) {
        return (f5 * f8) - (f6 * f7);
    }

    public static final float[] g(float[] fArr) {
        float f5 = fArr[0];
        float f6 = fArr[3];
        float f7 = fArr[6];
        float f8 = fArr[1];
        float f9 = fArr[4];
        float f10 = fArr[7];
        float f11 = fArr[2];
        float f12 = fArr[5];
        float f13 = fArr[8];
        float f14 = (f9 * f13) - (f10 * f12);
        float f15 = (f10 * f11) - (f8 * f13);
        float f16 = (f8 * f12) - (f9 * f11);
        float f17 = (f7 * f16) + (f6 * f15) + (f5 * f14);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f14 / f17;
        fArr2[1] = f15 / f17;
        fArr2[2] = f16 / f17;
        fArr2[3] = ((f7 * f12) - (f6 * f13)) / f17;
        fArr2[4] = ((f13 * f5) - (f7 * f11)) / f17;
        fArr2[5] = ((f11 * f6) - (f12 * f5)) / f17;
        fArr2[6] = ((f6 * f10) - (f7 * f9)) / f17;
        fArr2[7] = ((f7 * f8) - (f10 * f5)) / f17;
        fArr2[8] = ((f5 * f9) - (f6 * f8)) / f17;
        return fArr2;
    }

    public static final float[] h(float[] fArr, float[] fArr2) {
        float f5 = fArr[0];
        float f6 = fArr2[0];
        float f7 = fArr[3];
        float f8 = fArr2[1];
        float f9 = fArr[6];
        float f10 = fArr2[2];
        float f11 = (f9 * f10) + (f7 * f8) + (f5 * f6);
        float f12 = fArr[1];
        float f13 = fArr[4];
        float f14 = fArr[7];
        float f15 = (f14 * f10) + (f13 * f8) + (f12 * f6);
        float f16 = fArr[2];
        float f17 = fArr[5];
        float f18 = fArr[8];
        float f19 = (f10 * f18) + (f8 * f17) + (f6 * f16);
        float f20 = fArr2[3];
        float f21 = fArr2[4];
        float f22 = fArr2[5];
        float f23 = (f9 * f22) + (f7 * f21) + (f5 * f20);
        float f24 = (f14 * f22) + (f13 * f21) + (f12 * f20);
        float f25 = (f22 * f18) + (f21 * f17) + (f20 * f16);
        float f26 = fArr2[6];
        float f27 = fArr2[7];
        float f28 = (f7 * f27) + (f5 * f26);
        float f29 = fArr2[8];
        return new float[]{f11, f15, f19, f23, f24, f25, (f9 * f29) + f28, (f14 * f29) + (f13 * f27) + (f12 * f26), (f18 * f29) + (f17 * f27) + (f16 * f26)};
    }

    public static final float[] i(float[] fArr, float[] fArr2) {
        float f5 = fArr[0];
        float f6 = fArr2[0] * f5;
        float f7 = fArr[1];
        float f8 = fArr2[1] * f7;
        float f9 = fArr[2];
        return new float[]{f6, f8, fArr2[2] * f9, fArr2[3] * f5, fArr2[4] * f7, fArr2[5] * f9, f5 * fArr2[6], f7 * fArr2[7], f9 * fArr2[8]};
    }

    public static final void j(float[] fArr, float[] fArr2) {
        float f5 = fArr2[0];
        float f6 = fArr2[1];
        float f7 = fArr2[2];
        fArr2[0] = (fArr[6] * f7) + (fArr[3] * f6) + (fArr[0] * f5);
        fArr2[1] = (fArr[7] * f7) + (fArr[4] * f6) + (fArr[1] * f5);
        fArr2[2] = (fArr[8] * f7) + (fArr[5] * f6) + (fArr[2] * f5);
    }
}
