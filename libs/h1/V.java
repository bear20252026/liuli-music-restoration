package h1;

import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public final class V extends e3.f {

    /* renamed from: a, reason: collision with root package name */
    public final Window f9914a;

    public V(Window window) {
        this.f9914a = window;
    }

    @Override // e3.f
    public final void A(boolean z4) {
        Window window = this.f9914a;
        if (!z4) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-17));
        } else {
            window.clearFlags(134217728);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 16);
        }
    }

    @Override // e3.f
    public final void B(boolean z4) {
        Window window = this.f9914a;
        if (!z4) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
        } else {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
        }
    }
}
