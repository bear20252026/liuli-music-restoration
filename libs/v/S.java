package v;

import androidx.compose.foundation.layout.LayoutWeightElement;

/* loaded from: classes.dex */
public final class S {

    /* renamed from: a, reason: collision with root package name */
    public static final S f15610a = new Object();

    public static Z.o a(float f5) {
        if (f5 > 0.0d) {
            return new LayoutWeightElement(m4.d.n(f5, Float.MAX_VALUE), true);
        }
        throw new IllegalArgumentException(("invalid weight " + f5 + "; must be greater than zero").toString());
    }
}
