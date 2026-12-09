package h1;

import android.view.animation.Interpolator;

/* renamed from: h1.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0780D {

    /* renamed from: a, reason: collision with root package name */
    public float f9878a;

    /* renamed from: b, reason: collision with root package name */
    public final Interpolator f9879b;

    /* renamed from: c, reason: collision with root package name */
    public final long f9880c;

    public AbstractC0780D(Interpolator interpolator, long j5) {
        this.f9879b = interpolator;
        this.f9880c = j5;
    }

    public long a() {
        return this.f9880c;
    }

    public float b() {
        Interpolator interpolator = this.f9879b;
        return interpolator != null ? interpolator.getInterpolation(this.f9878a) : this.f9878a;
    }

    public void c(float f5) {
        this.f9878a = f5;
    }
}
