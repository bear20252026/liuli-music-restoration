package K;

import J.C0219d;
import y0.AbstractC1753f;

/* loaded from: classes.dex */
public final class F extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f3530o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ G f3531p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F(G g5, int i5) {
        super(0);
        this.f3530o = i5;
        this.f3531p = g5;
    }

    @Override // B3.a
    public final Object a() {
        J.h hVar;
        int i5 = 0;
        G g5 = this.f3531p;
        switch (this.f3530o) {
            case 0:
                W0 w02 = (W0) AbstractC1753f.i(g5, X0.f3839b);
                return (w02 == null || (hVar = w02.f3837b) == null) ? P.f3757b : hVar;
            default:
                if (((W0) AbstractC1753f.i(g5, X0.f3839b)) == null) {
                    J.x xVar = g5.f3568G;
                    if (xVar != null) {
                        g5.Q0(xVar);
                    }
                } else if (g5.f3568G == null) {
                    E e5 = new E(0, g5);
                    F f5 = new F(g5, i5);
                    p.A0 a02 = J.v.f3334a;
                    boolean z4 = J.B.f3244a;
                    u.l lVar = g5.f3564C;
                    boolean z5 = g5.f3565D;
                    float f6 = g5.f3566E;
                    J.x c0219d = z4 ? new C0219d(lVar, z5, f6, e5, f5) : new J.x(lVar, z5, f6, e5, f5);
                    g5.P0(c0219d);
                    g5.f3568G = c0219d;
                }
                return o3.z.f13166a;
        }
    }
}
