package w0;

import y0.e0;
import z0.C1842s;

/* renamed from: w0.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1613G extends AbstractC1623Q {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f16024b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f16025c;

    public /* synthetic */ C1613G(int i5, Object obj) {
        this.f16024b = i5;
        this.f16025c = obj;
    }

    @Override // w0.AbstractC1623Q
    public final T0.k b() {
        switch (this.f16024b) {
            case 0:
                return ((y0.M) this.f16025c).getLayoutDirection();
            default:
                return ((C1842s) ((e0) this.f16025c)).getLayoutDirection();
        }
    }

    @Override // w0.AbstractC1623Q
    public final int c() {
        switch (this.f16024b) {
            case 0:
                return ((y0.M) this.f16025c).h0();
            default:
                return ((C1842s) ((e0) this.f16025c)).getRoot().f16955J.f17054r.f16034n;
        }
    }
}
