package L;

import C.C0076h;
import p3.C1315w;
import s.EnumC1418c0;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import y0.InterfaceC1769w;

/* loaded from: classes.dex */
public final class v extends Z.n implements InterfaceC1769w {

    /* renamed from: A, reason: collision with root package name */
    public t f4840A;

    /* renamed from: B, reason: collision with root package name */
    public B3.e f4841B;

    /* renamed from: C, reason: collision with root package name */
    public EnumC1418c0 f4842C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f4843D;

    @Override // Z.n
    public final void I0() {
        this.f4843D = false;
    }

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        AbstractC1624S b5 = interfaceC1615I.b(j5);
        if (!interfaceC1618L.x() || !this.f4843D) {
            o3.j jVar = (o3.j) this.f4841B.invoke(new T0.j(q0.c.d(b5.f16034n, b5.f16035o)), new T0.a(j5));
            t tVar = this.f4840A;
            B b6 = (B) jVar.f13145n;
            if (!C3.l.a(tVar.d(), b6)) {
                tVar.f4837m.setValue(b6);
                V3.c cVar = tVar.f4829e.f4700b;
                boolean e5 = cVar.e(null);
                Object obj = jVar.f13146o;
                if (e5) {
                    try {
                        r rVar = tVar.f4838n;
                        float d5 = tVar.d().d(obj);
                        if (!Float.isNaN(d5)) {
                            r.a(rVar, d5);
                            tVar.i(null);
                        }
                        tVar.h(obj);
                    } finally {
                        cVar.f(null);
                    }
                }
                if (!e5) {
                    tVar.i(obj);
                }
            }
        }
        this.f4843D = interfaceC1618L.x() || this.f4843D;
        return interfaceC1618L.l(b5.f16034n, b5.f16035o, C1315w.f13648n, new C0076h(interfaceC1618L, this, b5, 5));
    }
}
