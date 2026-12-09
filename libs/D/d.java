package D;

import e0.InterfaceC0660c;
import e0.r;
import p3.C1315w;
import s0.C1465B;
import s0.C1473h;
import s0.EnumC1474i;
import s0.v;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import y0.AbstractC1760m;
import y0.InterfaceC1769w;
import y0.j0;

/* loaded from: classes.dex */
public final class d extends AbstractC1760m implements InterfaceC1769w, j0, InterfaceC0660c {

    /* renamed from: C, reason: collision with root package name */
    public B3.a f1315C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f1316D;

    /* renamed from: E, reason: collision with root package name */
    public final C1465B f1317E;

    public d(B3.a aVar) {
        this.f1315C = aVar;
        b bVar = new b(this, null);
        C1473h c1473h = v.f14666a;
        C1465B c1465b = new C1465B(null, null, null, bVar);
        P0(c1465b);
        this.f1317E = c1465b;
    }

    @Override // e0.InterfaceC0660c
    public final void U(r rVar) {
        this.f1316D = rVar.a();
    }

    @Override // y0.j0
    public final void Z(C1473h c1473h, EnumC1474i enumC1474i, long j5) {
        this.f1317E.Z(c1473h, enumC1474i, j5);
    }

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        int Q4 = interfaceC1618L.Q(androidx.compose.foundation.text.handwriting.a.f8390a);
        int Q5 = interfaceC1618L.Q(androidx.compose.foundation.text.handwriting.a.f8391b);
        int i5 = Q5 * 2;
        int i6 = Q4 * 2;
        AbstractC1624S b5 = interfaceC1615I.b(J2.a.k0(i5, i6, j5));
        int i7 = b5.f16035o - i6;
        return interfaceC1618L.l(b5.f16034n - i5, i7, C1315w.f13648n, new c(b5, Q5, Q4, 0));
    }

    @Override // y0.j0
    public final void k0() {
        this.f1317E.k0();
    }
}
