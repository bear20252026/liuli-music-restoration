package R3;

import Q3.InterfaceC0445f;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class E extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f6950n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f6951o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0445f f6952p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(InterfaceC0445f interfaceC0445f, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f6952p = interfaceC0445f;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        E e5 = new E(this.f6952p, interfaceC1488d);
        e5.f6951o = obj;
        return e5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((E) create(obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f6950n;
        if (i5 == 0) {
            e3.d.a0(obj);
            Object obj2 = this.f6951o;
            this.f6950n = 1;
            if (this.f6952p.g(obj2, this) == aVar) {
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
