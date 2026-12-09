package q;

import android.view.View;
import android.widget.Magnifier;
import f0.C0702f;

/* loaded from: classes.dex */
public final class A0 implements w0 {

    /* renamed from: a, reason: collision with root package name */
    public static final A0 f13654a = new Object();

    @Override // q.w0
    public final boolean a() {
        return true;
    }

    @Override // q.w0
    public final v0 b(View view, boolean z4, long j5, float f5, float f6, boolean z5, T0.b bVar, float f7) {
        if (z4) {
            return new x0(new Magnifier(view));
        }
        long d02 = bVar.d0(j5);
        float B4 = bVar.B(f5);
        float B5 = bVar.B(f6);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (d02 != 9205357640488583168L) {
            builder.setSize(E3.a.g0(C0702f.d(d02)), E3.a.g0(C0702f.b(d02)));
        }
        if (!Float.isNaN(B4)) {
            builder.setCornerRadius(B4);
        }
        if (!Float.isNaN(B5)) {
            builder.setElevation(B5);
        }
        if (!Float.isNaN(f7)) {
            builder.setInitialZoom(f7);
        }
        builder.setClippingEnabled(z5);
        return new x0(builder.build());
    }
}
