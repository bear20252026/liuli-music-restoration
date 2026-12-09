package s0;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: s0.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1464A extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14591n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1465B f14592o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1464A(C1465B c1465b, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14592o = c1465b;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1464A(this.f14592o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1464A) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14591n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1465B c1465b = this.f14592o;
            B3.e eVar = c1465b.f14596D;
            this.f14591n = 1;
            if (eVar.invoke(c1465b, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return o3.z.f13166a;
    }
}
