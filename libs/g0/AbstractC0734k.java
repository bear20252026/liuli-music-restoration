package g0;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;
import h0.AbstractC0760c;
import h0.C0761d;

/* renamed from: g0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0734k {
    public static final AbstractC0760c a(Bitmap bitmap) {
        AbstractC0760c b5;
        ColorSpace colorSpace = bitmap.getColorSpace();
        if (colorSpace != null && (b5 = AbstractC0747y.b(colorSpace)) != null) {
            return b5;
        }
        float[] fArr = C0761d.f9800a;
        return C0761d.f9802c;
    }

    public static final Bitmap b(int i5, int i6, int i7, boolean z4, AbstractC0760c abstractC0760c) {
        return Bitmap.createBitmap((DisplayMetrics) null, i5, i6, L.H(i7), z4, AbstractC0747y.a(abstractC0760c));
    }
}
