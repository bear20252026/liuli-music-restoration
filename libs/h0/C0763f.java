package h0;

import g0.C0743u;
import g0.L;
import java.util.Arrays;

/* renamed from: h0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0763f extends C0764g {

    /* renamed from: e, reason: collision with root package name */
    public final C0774q f9821e;

    /* renamed from: f, reason: collision with root package name */
    public final C0774q f9822f;

    /* renamed from: g, reason: collision with root package name */
    public final float[] f9823g;

    public C0763f(C0774q c0774q, C0774q c0774q2, int i5) {
        super(c0774q2, c0774q, c0774q2, null);
        float[] h5;
        this.f9821e = c0774q;
        this.f9822f = c0774q2;
        C0776s c0776s = c0774q2.f9848d;
        C0776s c0776s2 = c0774q.f9848d;
        boolean d5 = AbstractC0767j.d(c0776s2, c0776s);
        float[] fArr = c0774q.f9853i;
        float[] fArr2 = c0774q2.f9854j;
        if (d5) {
            h5 = AbstractC0767j.h(fArr2, fArr);
        } else {
            float[] a5 = c0776s2.a();
            C0776s c0776s3 = c0774q2.f9848d;
            float[] a6 = c0776s3.a();
            C0776s c0776s4 = AbstractC0767j.f9830b;
            boolean d6 = AbstractC0767j.d(c0776s2, c0776s4);
            float[] fArr3 = AbstractC0767j.f9833e;
            float[] fArr4 = C0758a.f9790b.f9791a;
            if (!d6) {
                float[] copyOf = Arrays.copyOf(fArr3, 3);
                C3.l.e(copyOf, "copyOf(this, size)");
                fArr = AbstractC0767j.h(AbstractC0767j.c(fArr4, a5, copyOf), fArr);
            }
            if (!AbstractC0767j.d(c0776s3, c0776s4)) {
                float[] copyOf2 = Arrays.copyOf(fArr3, 3);
                C3.l.e(copyOf2, "copyOf(this, size)");
                fArr2 = AbstractC0767j.g(AbstractC0767j.h(AbstractC0767j.c(fArr4, a6, copyOf2), c0774q2.f9853i));
            }
            h5 = AbstractC0767j.h(fArr2, i5 == 3 ? AbstractC0767j.i(new float[]{a5[0] / a6[0], a5[1] / a6[1], a5[2] / a6[2]}, fArr) : fArr);
        }
        this.f9823g = h5;
    }

    @Override // h0.C0764g
    public final long a(long j5) {
        float i5 = C0743u.i(j5);
        float h5 = C0743u.h(j5);
        float f5 = C0743u.f(j5);
        float e5 = C0743u.e(j5);
        C0774q c0774q = this.f9821e;
        float g5 = (float) c0774q.f9860p.g(i5);
        C0770m c0770m = c0774q.f9860p;
        float g6 = (float) c0770m.g(h5);
        float g7 = (float) c0770m.g(f5);
        float[] fArr = this.f9823g;
        float f6 = (fArr[6] * g7) + (fArr[3] * g6) + (fArr[0] * g5);
        float f7 = (fArr[7] * g7) + (fArr[4] * g6) + (fArr[1] * g5);
        float f8 = (fArr[8] * g7) + (fArr[5] * g6) + (fArr[2] * g5);
        C0774q c0774q2 = this.f9822f;
        float g8 = (float) c0774q2.f9857m.g(f6);
        double d5 = f7;
        C0770m c0770m2 = c0774q2.f9857m;
        return L.b(g8, (float) c0770m2.g(d5), (float) c0770m2.g(f8), e5, c0774q2);
    }
}
