package h0;

import g0.C0743u;

/* renamed from: h0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0764g {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0760c f9824a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0760c f9825b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC0760c f9826c;

    /* renamed from: d, reason: collision with root package name */
    public final float[] f9827d;

    public C0764g(AbstractC0760c abstractC0760c, AbstractC0760c abstractC0760c2, AbstractC0760c abstractC0760c3, float[] fArr) {
        this.f9824a = abstractC0760c;
        this.f9825b = abstractC0760c2;
        this.f9826c = abstractC0760c3;
        this.f9827d = fArr;
    }

    public long a(long j5) {
        float i5 = C0743u.i(j5);
        float h5 = C0743u.h(j5);
        float f5 = C0743u.f(j5);
        float e5 = C0743u.e(j5);
        AbstractC0760c abstractC0760c = this.f9825b;
        long d5 = abstractC0760c.d(i5, h5, f5);
        float intBitsToFloat = Float.intBitsToFloat((int) (d5 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (d5 & 4294967295L));
        float e6 = abstractC0760c.e(i5, h5, f5);
        float[] fArr = this.f9827d;
        if (fArr != null) {
            intBitsToFloat *= fArr[0];
            intBitsToFloat2 *= fArr[1];
            e6 *= fArr[2];
        }
        float f6 = intBitsToFloat;
        float f7 = intBitsToFloat2;
        return this.f9826c.f(f6, f7, e6, e5, this.f9824a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0764g(h0.AbstractC0760c r12, h0.AbstractC0760c r13, int r14) {
        /*
            r11 = this;
            r0 = 2
            r1 = 1
            r2 = 0
            r3 = 3
            long r4 = r12.f9798b
            long r6 = h0.AbstractC0759b.f9792a
            boolean r4 = h0.AbstractC0759b.a(r4, r6)
            if (r4 == 0) goto L13
            h0.c r4 = h0.AbstractC0767j.a(r12)
            goto L14
        L13:
            r4 = r12
        L14:
            long r8 = r13.f9798b
            boolean r5 = h0.AbstractC0759b.a(r8, r6)
            if (r5 == 0) goto L21
            h0.c r5 = h0.AbstractC0767j.a(r13)
            goto L22
        L21:
            r5 = r13
        L22:
            r8 = 0
            if (r14 != r3) goto L69
            long r9 = r12.f9798b
            boolean r14 = h0.AbstractC0759b.a(r9, r6)
            long r9 = r13.f9798b
            boolean r6 = h0.AbstractC0759b.a(r9, r6)
            if (r14 == 0) goto L36
            if (r6 == 0) goto L36
            goto L69
        L36:
            if (r14 != 0) goto L3a
            if (r6 == 0) goto L69
        L3a:
            if (r14 == 0) goto L3d
            goto L3e
        L3d:
            r12 = r13
        L3e:
            h0.q r12 = (h0.C0774q) r12
            float[] r7 = h0.AbstractC0767j.f9833e
            h0.s r12 = r12.f9848d
            if (r14 == 0) goto L4b
            float[] r14 = r12.a()
            goto L4c
        L4b:
            r14 = r7
        L4c:
            if (r6 == 0) goto L52
            float[] r7 = r12.a()
        L52:
            r12 = r14[r2]
            r6 = r7[r2]
            float r12 = r12 / r6
            r6 = r14[r1]
            r8 = r7[r1]
            float r6 = r6 / r8
            r14 = r14[r0]
            r7 = r7[r0]
            float r14 = r14 / r7
            float[] r8 = new float[r3]
            r8[r2] = r12
            r8[r1] = r6
            r8[r0] = r14
        L69:
            r11.<init>(r13, r4, r5, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C0764g.<init>(h0.c, h0.c, int):void");
    }
}
