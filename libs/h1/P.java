package h1;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;
import c1.C0563c;

/* loaded from: classes.dex */
public final class P extends O {

    /* renamed from: q, reason: collision with root package name */
    public static final U f9909q;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        f9909q = U.b(null, windowInsets);
    }

    public P(U u4, WindowInsets windowInsets) {
        super(u4, windowInsets);
    }

    @Override // h1.K, h1.Q
    public final void d(View view) {
    }

    @Override // h1.K, h1.Q
    public C0563c f(int i5) {
        Insets insets;
        insets = this.f9900c.getInsets(T.a(i5));
        return C0563c.c(insets);
    }

    @Override // h1.K, h1.Q
    public C0563c g(int i5) {
        Insets insetsIgnoringVisibility;
        insetsIgnoringVisibility = this.f9900c.getInsetsIgnoringVisibility(T.a(i5));
        return C0563c.c(insetsIgnoringVisibility);
    }

    @Override // h1.K, h1.Q
    public boolean o(int i5) {
        boolean isVisible;
        isVisible = this.f9900c.isVisible(T.a(i5));
        return isVisible;
    }
}
