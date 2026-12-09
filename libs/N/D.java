package N;

import N3.AbstractC0419y;
import N3.C0403h;
import android.view.Choreographer;
import e1.AbstractC0672c;
import s3.InterfaceC1488d;
import s3.InterfaceC1491g;
import s3.InterfaceC1492h;
import s3.InterfaceC1493i;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class D implements W {

    /* renamed from: n, reason: collision with root package name */
    public static final D f5467n = new Object();

    /* renamed from: o, reason: collision with root package name */
    public static final Choreographer f5468o;

    /* JADX WARN: Type inference failed for: r0v0, types: [N.D, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [B3.e, u3.i] */
    static {
        U3.e eVar = N3.G.f6020a;
        f5468o = (Choreographer) AbstractC0419y.w(S3.m.f7169a.f6357s, new AbstractC1548i(2, null));
    }

    @Override // N.W
    public final Object A(B3.c cVar, InterfaceC1488d interfaceC1488d) {
        C0403h c0403h = new C0403h(1, e4.l.F(interfaceC1488d));
        c0403h.t();
        C c5 = new C(cVar, c0403h);
        f5468o.postFrameCallback(c5);
        c0403h.w(new B2.b0(12, c5));
        Object s5 = c0403h.s();
        t3.a aVar = t3.a.f14864n;
        return s5;
    }

    @Override // s3.InterfaceC1493i
    public final Object f(Object obj, B3.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // s3.InterfaceC1493i
    public final InterfaceC1493i g(InterfaceC1493i interfaceC1493i) {
        return AbstractC0672c.x(this, interfaceC1493i);
    }

    @Override // s3.InterfaceC1493i
    public final InterfaceC1491g i(InterfaceC1492h interfaceC1492h) {
        return AbstractC0672c.q(this, interfaceC1492h);
    }

    @Override // s3.InterfaceC1493i
    public final InterfaceC1493i q(InterfaceC1492h interfaceC1492h) {
        return AbstractC0672c.w(this, interfaceC1492h);
    }
}
