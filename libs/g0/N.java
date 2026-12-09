package g0;

import android.graphics.RenderEffect;
import f0.C0699c;

/* loaded from: classes.dex */
public final class N {

    /* renamed from: a, reason: collision with root package name */
    public static final N f9604a = new Object();

    public final RenderEffect a(M m2, float f5, float f6, int i5) {
        RenderEffect createBlurEffect;
        RenderEffect createBlurEffect2;
        if (m2 == null) {
            createBlurEffect2 = RenderEffect.createBlurEffect(f5, f6, L.F(i5));
            return createBlurEffect2;
        }
        createBlurEffect = RenderEffect.createBlurEffect(f5, f6, m2.a(), L.F(i5));
        return createBlurEffect;
    }

    public final RenderEffect b(M m2, long j5) {
        RenderEffect createOffsetEffect;
        RenderEffect createOffsetEffect2;
        if (m2 == null) {
            createOffsetEffect2 = RenderEffect.createOffsetEffect(C0699c.d(j5), C0699c.e(j5));
            return createOffsetEffect2;
        }
        createOffsetEffect = RenderEffect.createOffsetEffect(C0699c.d(j5), C0699c.e(j5), m2.a());
        return createOffsetEffect;
    }
}
