package h1;

import android.view.WindowInsets;
import c1.C0563c;

/* loaded from: classes.dex */
public class L extends K {

    /* renamed from: m, reason: collision with root package name */
    public C0563c f9905m;

    public L(U u4, WindowInsets windowInsets) {
        super(u4, windowInsets);
        this.f9905m = null;
    }

    @Override // h1.Q
    public U b() {
        return U.b(null, this.f9900c.consumeStableInsets());
    }

    @Override // h1.Q
    public U c() {
        return U.b(null, this.f9900c.consumeSystemWindowInsets());
    }

    @Override // h1.Q
    public final C0563c i() {
        if (this.f9905m == null) {
            WindowInsets windowInsets = this.f9900c;
            this.f9905m = C0563c.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f9905m;
    }

    @Override // h1.Q
    public boolean m() {
        return this.f9900c.isConsumed();
    }

    @Override // h1.Q
    public void r(C0563c c0563c) {
        this.f9905m = c0563c;
    }
}
