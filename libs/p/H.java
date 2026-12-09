package p;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class H extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ float f13214n;

    /* JADX WARN: Type inference failed for: r0v0, types: [s3.d, p.H, u3.i] */
    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        ?? abstractC1548i = new AbstractC1548i(2, interfaceC1488d);
        abstractC1548i.f13214n = ((Number) obj).floatValue();
        return abstractC1548i;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((H) create(Float.valueOf(((Number) obj).floatValue()), (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        return Boolean.valueOf(this.f13214n > 0.0f);
    }
}
