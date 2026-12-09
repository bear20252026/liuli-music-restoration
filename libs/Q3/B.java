package Q3;

import s3.InterfaceC1488d;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class B implements Q, InterfaceC0444e, R3.v {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Q f6758n;

    public B(T t4) {
        this.f6758n = t4;
    }

    @Override // Q3.InterfaceC0444e
    public final Object a(InterfaceC0445f interfaceC0445f, InterfaceC1488d interfaceC1488d) {
        return this.f6758n.a(interfaceC0445f, interfaceC1488d);
    }

    @Override // R3.v
    public final InterfaceC0444e b(InterfaceC1493i interfaceC1493i, int i5, P3.a aVar) {
        return (((i5 < 0 || i5 >= 2) && i5 != -2) || aVar != P3.a.f6449o) ? AbstractC0448i.j(this, interfaceC1493i, i5, aVar) : this;
    }

    @Override // Q3.Q
    public final Object getValue() {
        return this.f6758n.getValue();
    }
}
