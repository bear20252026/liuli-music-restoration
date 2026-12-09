package m;

import p3.AbstractC1304l;

/* renamed from: m.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1002g {

    /* renamed from: a, reason: collision with root package name */
    public static final float[] f11568a;

    static {
        long[] jArr = AbstractC0990D.f11539a;
        int g5 = AbstractC0990D.g(0);
        int max = g5 > 0 ? Math.max(7, AbstractC0990D.f(g5)) : 0;
        if (max != 0) {
            jArr = new long[((max + 15) & (-8)) >> 3];
            AbstractC1304l.P(jArr);
        }
        int i5 = max >> 3;
        long j5 = 255 << ((max & 7) << 3);
        jArr[i5] = (jArr[i5] & (~j5)) | j5;
        float[] fArr = new float[max];
        f11568a = new float[0];
    }
}
