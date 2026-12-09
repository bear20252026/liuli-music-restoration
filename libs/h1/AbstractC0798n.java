package h1;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: h1.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0798n {
    public static U a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        U b5 = U.b(null, rootWindowInsets);
        Q q5 = b5.f9913a;
        q5.q(b5);
        q5.d(view.getRootView());
        return b5;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i5) {
        view.setScrollIndicators(i5);
    }

    public static void d(View view, int i5, int i6) {
        view.setScrollIndicators(i5, i6);
    }
}
