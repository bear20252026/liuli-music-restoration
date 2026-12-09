package q;

import android.content.Context;
import android.widget.EdgeEffect;

/* loaded from: classes.dex */
public final class O extends EdgeEffect {

    /* renamed from: a, reason: collision with root package name */
    public final float f13719a;

    /* renamed from: b, reason: collision with root package name */
    public float f13720b;

    public O(Context context) {
        super(context);
        this.f13719a = E3.a.D(context).f7192n * 1;
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int i5) {
        this.f13720b = 0.0f;
        super.onAbsorb(i5);
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f5, float f6) {
        this.f13720b = 0.0f;
        super.onPull(f5, f6);
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
        this.f13720b = 0.0f;
        super.onRelease();
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f5) {
        this.f13720b = 0.0f;
        super.onPull(f5);
    }
}
