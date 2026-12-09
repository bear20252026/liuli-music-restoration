package v;

import N.C0364m;
import N.C0372q;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class b0 extends C3.m implements B3.f {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f15651o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(int i5, int i6) {
        super(i5);
        this.f15651o = i6;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        N.V v4 = C0364m.f5651a;
        switch (this.f15651o) {
            case 0:
                C0372q c0372q = (C0372q) obj2;
                ((Number) obj3).intValue();
                c0372q.X(359872873);
                WeakHashMap weakHashMap = Y.f15622v;
                Y e5 = C1556b.e(c0372q);
                boolean g5 = c0372q.g(e5);
                Object N4 = c0372q.N();
                if (g5 || N4 == v4) {
                    N4 = new C1552D(e5.f15625c);
                    c0372q.h0(N4);
                }
                C1552D c1552d = (C1552D) N4;
                c0372q.q(false);
                return c1552d;
            case 1:
                C0372q c0372q2 = (C0372q) obj2;
                ((Number) obj3).intValue();
                c0372q2.X(359872873);
                WeakHashMap weakHashMap2 = Y.f15622v;
                Y e6 = C1556b.e(c0372q2);
                boolean g6 = c0372q2.g(e6);
                Object N5 = c0372q2.N();
                if (g6 || N5 == v4) {
                    N5 = new C1552D(e6.f15627e);
                    c0372q2.h0(N5);
                }
                C1552D c1552d2 = (C1552D) N5;
                c0372q2.q(false);
                return c1552d2;
            default:
                C0372q c0372q3 = (C0372q) obj2;
                ((Number) obj3).intValue();
                c0372q3.X(359872873);
                WeakHashMap weakHashMap3 = Y.f15622v;
                Y e7 = C1556b.e(c0372q3);
                boolean g7 = c0372q3.g(e7);
                Object N6 = c0372q3.N();
                if (g7 || N6 == v4) {
                    N6 = new C1552D(e7.f15628f);
                    c0372q3.h0(N6);
                }
                C1552D c1552d3 = (C1552D) N6;
                c0372q3.q(false);
                return c1552d3;
        }
    }
}
