package v;

import androidx.compose.foundation.layout.LayoutWeightElement;

/* renamed from: v.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1576w {

    /* renamed from: a, reason: collision with root package name */
    public static final C1576w f15717a = new Object();

    public static Z.o a() {
        if (1.0f > 0.0d) {
            return new LayoutWeightElement(m4.d.n(1.0f, Float.MAX_VALUE), true);
        }
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
    }
}
