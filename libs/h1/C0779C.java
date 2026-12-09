package h1;

import android.view.WindowInsetsAnimation;

/* renamed from: h1.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0779C extends AbstractC0780D {

    /* renamed from: d, reason: collision with root package name */
    public final WindowInsetsAnimation f9877d;

    public C0779C(WindowInsetsAnimation windowInsetsAnimation) {
        super(null, 0L);
        this.f9877d = windowInsetsAnimation;
    }

    @Override // h1.AbstractC0780D
    public final long a() {
        long durationMillis;
        durationMillis = this.f9877d.getDurationMillis();
        return durationMillis;
    }

    @Override // h1.AbstractC0780D
    public final float b() {
        float interpolatedFraction;
        interpolatedFraction = this.f9877d.getInterpolatedFraction();
        return interpolatedFraction;
    }

    @Override // h1.AbstractC0780D
    public final void c(float f5) {
        this.f9877d.setFraction(f5);
    }
}
