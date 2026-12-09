package s3;

import e1.AbstractC0672c;

/* renamed from: s3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1485a implements InterfaceC1491g {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC1492h f14689n;

    public AbstractC1485a(InterfaceC1492h interfaceC1492h) {
        this.f14689n = interfaceC1492h;
    }

    @Override // s3.InterfaceC1493i
    public final Object f(Object obj, B3.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // s3.InterfaceC1493i
    public final InterfaceC1493i g(InterfaceC1493i interfaceC1493i) {
        return AbstractC0672c.x(this, interfaceC1493i);
    }

    @Override // s3.InterfaceC1491g
    public final InterfaceC1492h getKey() {
        return this.f14689n;
    }

    @Override // s3.InterfaceC1493i
    public InterfaceC1491g i(InterfaceC1492h interfaceC1492h) {
        return AbstractC0672c.q(this, interfaceC1492h);
    }

    @Override // s3.InterfaceC1493i
    public InterfaceC1493i q(InterfaceC1492h interfaceC1492h) {
        return AbstractC0672c.w(this, interfaceC1492h);
    }
}
