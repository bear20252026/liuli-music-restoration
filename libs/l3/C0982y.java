package l3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.U0;
import k3.C0926p;
import p.AbstractC1244d;
import p.AbstractC1250g;

/* renamed from: l3.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0982y implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f11375n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B3.a f11376o;

    public C0982y(B3.a aVar, boolean z4) {
        this.f11375n = z4;
        this.f11376o = aVar;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        Z.o oVar = (Z.o) obj;
        C0372q c0372q = (C0372q) obj2;
        ((Number) obj3).intValue();
        C3.l.f(oVar, "$this$composed");
        c0372q.X(1006104451);
        c0372q.X(49371193);
        Object N4 = c0372q.N();
        Object obj4 = C0364m.f5651a;
        if (N4 == obj4) {
            N4 = new u.l();
            c0372q.h0(N4);
        }
        u.l lVar = (u.l) N4;
        c0372q.q(false);
        Object N5 = c0372q.N();
        if (N5 == obj4) {
            N5 = C0346d.Q(Boolean.FALSE, N.V.f5595s);
            c0372q.h0(N5);
        }
        InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) N5;
        Object N6 = c0372q.N();
        if (N6 == obj4) {
            N6 = new u.q(lVar, interfaceC0341a0, null);
            c0372q.h0(N6);
        }
        C0346d.e((B3.e) N6, c0372q, lVar);
        U0 b5 = AbstractC1250g.b(((Boolean) interfaceC0341a0.getValue()).booleanValue() ? 0.95f : 1.0f, AbstractC1244d.q(0.5f, 700.0f, null, 4), "press", c0372q, 3120, 20);
        c0372q.X(49379315);
        boolean g5 = c0372q.g(b5);
        Object N7 = c0372q.N();
        if (g5 || N7 == obj4) {
            N7 = new C0926p(b5, 5);
            c0372q.h0(N7);
        }
        c0372q.q(false);
        Z.o f5 = androidx.compose.foundation.a.f(androidx.compose.ui.graphics.a.a(oVar, (B3.c) N7), lVar, null, this.f11375n, null, this.f11376o, 24);
        c0372q.q(false);
        return f5;
    }
}
