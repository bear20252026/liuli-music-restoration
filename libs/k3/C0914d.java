package k3;

import N.InterfaceC0341a0;
import N.V0;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import i3.ServiceLocator;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: k3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0914d extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f10861n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f10862o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0914d(InterfaceC0341a0 interfaceC0341a0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f10862o = interfaceC0341a0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0914d(this.f10862o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0914d) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f10861n;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.f10861n = 1;
            if (AbstractC0419y.g(12000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        V0 v0 = MainScreen.f10702a;
        this.f10862o.setValue(Boolean.TRUE);
        ServiceLocator.d().markReady();
        return o3.z.f13166a;
    }
}
