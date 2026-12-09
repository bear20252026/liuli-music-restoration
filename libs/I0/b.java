package I0;

import android.graphics.RectF;
import android.text.Layout;
import android.text.SegmentFinder;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f3035a = new Object();

    /* JADX WARN: Type inference failed for: r0v2, types: [I0.a] */
    public final int[] a(z zVar, RectF rectF, int i5, final B3.e eVar) {
        SegmentFinder h5;
        int[] rangeForRect;
        if (i5 == 1) {
            h5 = J0.b.f3348a.a(new E.v(zVar.f3087f.getText(), 15, zVar.j()));
        } else {
            E.q.l();
            h5 = E.q.h(E.q.g(zVar.f3087f.getText(), zVar.f3082a));
        }
        rangeForRect = zVar.f3087f.getRangeForRect(rectF, h5, new Layout.TextInclusionStrategy() { // from class: I0.a
            @Override // android.text.Layout.TextInclusionStrategy
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return ((Boolean) B3.e.this.invoke(rectF2, rectF3)).booleanValue();
            }
        });
        return rangeForRect;
    }
}
