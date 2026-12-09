package h1;

import android.os.Build;
import android.view.animation.Interpolator;

/* renamed from: h1.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0781E {

    /* renamed from: a, reason: collision with root package name */
    public AbstractC0780D f9881a;

    public C0781E(int i5, Interpolator interpolator, long j5) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f9881a = new C0779C(I0.h.h(i5, interpolator, j5));
        } else {
            this.f9881a = new AbstractC0780D(interpolator, j5);
        }
    }
}
