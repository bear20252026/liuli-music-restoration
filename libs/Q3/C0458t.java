package Q3;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: Q3.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0458t extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ int f6875n;

    /* JADX WARN: Type inference failed for: r0v0, types: [s3.d, u3.i, Q3.t] */
    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        ?? abstractC1548i = new AbstractC1548i(2, interfaceC1488d);
        abstractC1548i.f6875n = ((Number) obj).intValue();
        return abstractC1548i;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0458t) create(Integer.valueOf(((Number) obj).intValue()), (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        return Boolean.valueOf(this.f6875n > 0);
    }
}
