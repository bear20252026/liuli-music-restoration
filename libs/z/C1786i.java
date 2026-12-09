package z;

import K.C0254k0;
import N3.AbstractC0419y;
import Z.n;
import d.F;
import f0.C0700d;
import o3.z;
import s.C1435l;
import s3.InterfaceC1488d;
import w0.InterfaceC1650t;
import y0.AbstractC1753f;
import y0.InterfaceC1768v;
import y0.Y;
import y0.o0;

/* renamed from: z.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1786i extends n implements InterfaceC1778a, InterfaceC1768v, o0 {

    /* renamed from: C, reason: collision with root package name */
    public static final F f17291C = new F(26);

    /* renamed from: A, reason: collision with root package name */
    public C1435l f17292A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f17293B;

    public static final C0700d P0(C1786i c1786i, Y y2, B3.a aVar) {
        C0700d c0700d;
        if (!c1786i.f7945z || !c1786i.f17293B) {
            return null;
        }
        Y s5 = AbstractC1753f.s(c1786i);
        if (!y2.X0().f7945z) {
            y2 = null;
        }
        if (y2 == null || (c0700d = (C0700d) aVar.a()) == null) {
            return null;
        }
        C0700d N4 = s5.N(y2, false);
        return c0700d.i(e3.d.r(N4.f9517a, N4.f9518b));
    }

    @Override // Z.n
    public final boolean E0() {
        return false;
    }

    @Override // z.InterfaceC1778a
    public final Object e0(Y y2, B3.a aVar, InterfaceC1488d interfaceC1488d) {
        Object f5 = AbstractC0419y.f(new C1785h(this, y2, aVar, new C0254k0(this, y2, aVar, 10), null), interfaceC1488d);
        return f5 == t3.a.f14864n ? f5 : z.f13166a;
    }

    @Override // y0.InterfaceC1768v
    public final void h0(InterfaceC1650t interfaceC1650t) {
        this.f17293B = true;
    }

    @Override // y0.o0
    public final Object v() {
        return f17291C;
    }
}
