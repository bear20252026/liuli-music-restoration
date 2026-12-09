package w;

import s.InterfaceC1426g0;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class u extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ x f15962n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f15963o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f15964p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(x xVar, int i5, int i6, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f15962n = xVar;
        this.f15963o = i5;
        this.f15964p = i6;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new u(this.f15962n, this.f15963o, this.f15964p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        u uVar = (u) create((InterfaceC1426g0) obj, (InterfaceC1488d) obj2);
        o3.z zVar = o3.z.f13166a;
        uVar.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        this.f15962n.j(this.f15963o, this.f15964p);
        return o3.z.f13166a;
    }
}
