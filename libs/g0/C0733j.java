package g0;

import android.graphics.PathMeasure;

/* renamed from: g0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0733j {

    /* renamed from: a, reason: collision with root package name */
    public final PathMeasure f9670a;

    public C0733j(PathMeasure pathMeasure) {
        this.f9670a = pathMeasure;
    }

    public final void a(float f5, float f6, J j5) {
        if (!(j5 instanceof C0732i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        this.f9670a.getSegment(f5, f6, ((C0732i) j5).f9667a, true);
    }
}
