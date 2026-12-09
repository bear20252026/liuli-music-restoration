package N;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: N.t0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0378t0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f5727n;

    /* JADX WARN: Type inference failed for: r0v0, types: [s3.d, N.t0, u3.i] */
    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        ?? abstractC1548i = new AbstractC1548i(2, interfaceC1488d);
        abstractC1548i.f5727n = obj;
        return abstractC1548i;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0378t0) create((EnumC0376s0) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        return Boolean.valueOf(((EnumC0376s0) this.f5727n) == EnumC0376s0.f5719n);
    }
}
