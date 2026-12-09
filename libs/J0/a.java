package J0;

import android.text.SegmentFinder;

/* loaded from: classes.dex */
public final class a extends SegmentFinder {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f3347a;

    public a(f fVar) {
        this.f3347a = fVar;
    }

    public final int nextEndBoundary(int i5) {
        return this.f3347a.e(i5);
    }

    public final int nextStartBoundary(int i5) {
        return this.f3347a.h(i5);
    }

    public final int previousEndBoundary(int i5) {
        return this.f3347a.k(i5);
    }

    public final int previousStartBoundary(int i5) {
        return this.f3347a.b(i5);
    }
}
