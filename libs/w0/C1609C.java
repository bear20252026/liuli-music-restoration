package w0;

import java.util.List;

/* renamed from: w0.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1609C extends y0.B {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1612F f16004b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B3.e f16005c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1609C(C1612F c1612f, B3.e eVar, String str) {
        super(str);
        this.f16004b = c1612f;
        this.f16005c = eVar;
    }

    @Override // w0.InterfaceC1616J
    public final InterfaceC1617K b(InterfaceC1618L interfaceC1618L, List list, long j5) {
        C1612F c1612f = this.f16004b;
        c1612f.f16018u.f15995n = interfaceC1618L.getLayoutDirection();
        c1612f.f16018u.f15996o = interfaceC1618L.a();
        c1612f.f16018u.f15997p = interfaceC1618L.r();
        boolean x4 = interfaceC1618L.x();
        B3.e eVar = this.f16005c;
        if (x4 || c1612f.f16011n.f16967p == null) {
            c1612f.f16014q = 0;
            InterfaceC1617K interfaceC1617K = (InterfaceC1617K) eVar.invoke(c1612f.f16018u, new T0.a(j5));
            return new C1608B(interfaceC1617K, c1612f, c1612f.f16014q, interfaceC1617K, 1);
        }
        c1612f.f16015r = 0;
        InterfaceC1617K interfaceC1617K2 = (InterfaceC1617K) eVar.invoke(c1612f.f16019v, new T0.a(j5));
        return new C1608B(interfaceC1617K2, c1612f, c1612f.f16015r, interfaceC1617K2, 0);
    }
}
