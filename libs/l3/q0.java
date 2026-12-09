package l3;

import N.InterfaceC0341a0;
import i3.ServiceLocator;

/* loaded from: classes.dex */
public final class q0 implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11333n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B3.a f11334o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f11335p;

    public q0(int i5, B3.a aVar, InterfaceC0341a0 interfaceC0341a0) {
        this.f11333n = i5;
        this.f11334o = aVar;
        this.f11335p = interfaceC0341a0;
    }

    @Override // B3.a
    public final Object a() {
        ServiceLocator.h().o(this.f11333n, ((Boolean) this.f11335p.getValue()).booleanValue());
        this.f11334o.a();
        return o3.z.f13166a;
    }
}
