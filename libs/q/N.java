package q;

import r.C1370d;
import w0.InterfaceC1650t;
import y0.AbstractC1753f;

/* loaded from: classes.dex */
public final class N extends Z.n implements y0.o0 {

    /* renamed from: B, reason: collision with root package name */
    public static final r0 f13717B = new r0(6);

    /* renamed from: A, reason: collision with root package name */
    public final B3.c f13718A;

    public N(C1370d c1370d) {
        this.f13718A = c1370d;
    }

    public final void P0(InterfaceC1650t interfaceC1650t) {
        this.f13718A.invoke(interfaceC1650t);
        N n5 = (N) AbstractC1753f.k(this);
        if (n5 != null) {
            n5.P0(interfaceC1650t);
        }
    }

    @Override // y0.o0
    public final Object v() {
        return f13717B;
    }
}
