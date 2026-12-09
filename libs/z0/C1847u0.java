package z0;

import N.C0346d;
import N.C0349e0;
import e1.AbstractC0672c;
import s3.InterfaceC1491g;
import s3.InterfaceC1492h;
import s3.InterfaceC1493i;

/* renamed from: z0.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1847u0 implements Z.p {

    /* renamed from: n, reason: collision with root package name */
    public final C0349e0 f17701n = C0346d.N(1.0f);

    @Override // Z.p
    public final float I() {
        return this.f17701n.j();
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
