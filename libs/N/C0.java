package N;

import N3.AbstractC0419y;
import e1.AbstractC0672c;
import s3.InterfaceC1488d;
import s3.InterfaceC1491g;
import s3.InterfaceC1492h;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class C0 implements W {

    /* renamed from: n, reason: collision with root package name */
    public static final C0 f5466n = new Object();

    @Override // N.W
    public final Object A(B3.c cVar, InterfaceC1488d interfaceC1488d) {
        U3.e eVar = N3.G.f6020a;
        return AbstractC0419y.B(S3.m.f7169a, new B0(cVar, null), interfaceC1488d);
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
