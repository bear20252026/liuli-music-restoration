package h1;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* loaded from: classes.dex */
public final class W extends e3.f {

    /* renamed from: a, reason: collision with root package name */
    public final WindowInsetsController f9915a;

    /* renamed from: b, reason: collision with root package name */
    public final Window f9916b;

    public W(Window window) {
        WindowInsetsController insetsController;
        insetsController = window.getInsetsController();
        this.f9915a = insetsController;
        this.f9916b = window;
    }

    @Override // e3.f
    public final void A(boolean z4) {
        Window window = this.f9916b;
        if (z4) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f9915a.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f9915a.setSystemBarsAppearance(0, 16);
    }

    @Override // e3.f
    public final void B(boolean z4) {
        Window window = this.f9916b;
        if (z4) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f9915a.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f9915a.setSystemBarsAppearance(0, 8);
    }
}
