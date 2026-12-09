package K;

import g0.C0743u;
import g0.InterfaceC0744v;
import y0.AbstractC1753f;

/* loaded from: classes.dex */
public final class E implements InterfaceC0744v {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f3506n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f3507o;

    public /* synthetic */ E(int i5, Object obj) {
        this.f3506n = i5;
        this.f3507o = obj;
    }

    @Override // g0.InterfaceC0744v
    public final long a() {
        switch (this.f3506n) {
            case 0:
                G g5 = (G) this.f3507o;
                long a5 = g5.f3567F.a();
                if (a5 != 16) {
                    return a5;
                }
                W0 w02 = (W0) AbstractC1753f.i(g5, X0.f3839b);
                if (w02 != null) {
                    long j5 = w02.f3836a;
                    if (j5 != 16) {
                        return j5;
                    }
                }
                return ((C0743u) AbstractC1753f.i(g5, D.f3474a)).f9689a;
            default:
                return ((Y0) this.f3507o).f3851c;
        }
    }
}
