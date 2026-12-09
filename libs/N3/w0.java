package N3;

import e1.AbstractC0672c;
import s3.InterfaceC1491g;
import s3.InterfaceC1492h;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class w0 implements InterfaceC1491g, InterfaceC1492h {

    /* renamed from: n, reason: collision with root package name */
    public static final w0 f6105n = new Object();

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
        return this;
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
