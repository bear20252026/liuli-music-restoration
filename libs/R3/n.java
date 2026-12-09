package R3;

import N3.AbstractC0419y;
import Q3.InterfaceC0444e;
import Q3.InterfaceC0445f;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class n extends i {

    /* renamed from: r, reason: collision with root package name */
    public final B3.f f6988r;

    public n(B3.f fVar, InterfaceC0444e interfaceC0444e, InterfaceC1493i interfaceC1493i, int i5, P3.a aVar) {
        super(interfaceC0444e, interfaceC1493i, i5, aVar);
        this.f6988r = fVar;
    }

    @Override // R3.g
    public final g g(InterfaceC1493i interfaceC1493i, int i5, P3.a aVar) {
        return new n(this.f6988r, this.f6974q, interfaceC1493i, i5, aVar);
    }

    @Override // R3.i
    public final Object j(InterfaceC0445f interfaceC0445f, InterfaceC1488d interfaceC1488d) {
        Object f5 = AbstractC0419y.f(new m(this, interfaceC0445f, null), interfaceC1488d);
        return f5 == t3.a.f14864n ? f5 : o3.z.f13166a;
    }
}
