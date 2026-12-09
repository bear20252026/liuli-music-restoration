package K1;

import A1.InterfaceC0006g;
import B2.C0045i;
import u1.C1537y;

/* loaded from: classes.dex */
public final class P implements InterfaceC0319z {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0006g f4423a;

    /* renamed from: b, reason: collision with root package name */
    public final D1.G f4424b;

    /* renamed from: c, reason: collision with root package name */
    public final B2.C f4425c;

    /* renamed from: d, reason: collision with root package name */
    public final C0045i f4426d;

    /* renamed from: e, reason: collision with root package name */
    public final int f4427e;

    public P(InterfaceC0006g interfaceC0006g, Q1.r rVar) {
        D1.G g5 = new D1.G(9, rVar);
        B2.C c5 = new B2.C(2);
        C0045i c0045i = new C0045i(15);
        this.f4423a = interfaceC0006g;
        this.f4424b = g5;
        this.f4425c = c5;
        this.f4426d = c0045i;
        this.f4427e = 1048576;
    }

    @Override // K1.InterfaceC0319z
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Q g(u1.G g5) {
        G1.p pVar;
        g5.f14964b.getClass();
        InterfaceC0006g interfaceC0006g = this.f4423a;
        D1.G g6 = this.f4424b;
        B2.C c5 = this.f4425c;
        c5.getClass();
        g5.f14964b.getClass();
        C1537y c1537y = g5.f14964b.f14921c;
        if (c1537y == null) {
            pVar = G1.p.f2762a;
        } else {
            synchronized (c5.f450o) {
                try {
                    if (!c1537y.equals((C1537y) c5.f451p)) {
                        c5.f451p = c1537y;
                        c5.f452q = B2.C.C(c1537y);
                    }
                    pVar = (G1.g) c5.f452q;
                    pVar.getClass();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return new Q(g5, interfaceC0006g, g6, pVar, this.f4426d, this.f4427e);
    }

    @Override // K1.InterfaceC0319z
    public final InterfaceC0319z e() {
        x1.c.g(null, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        throw null;
    }

    @Override // K1.InterfaceC0319z
    public final InterfaceC0319z f() {
        x1.c.g(null, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        throw null;
    }
}
