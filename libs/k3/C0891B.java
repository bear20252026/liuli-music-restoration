package k3;

import N.C0369o0;
import N3.AbstractC0419y;
import i3.ServiceLocator;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: k3.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0891B extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f10699n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f10700o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f10701p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0891B(long j5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f10701p = j5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0891B c0891b = new C0891B(this.f10701p, interfaceC1488d);
        c0891b.f10700o = obj;
        return c0891b;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0891B) create((C0369o0) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        C0369o0 c0369o0;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f10699n;
        if (i5 == 0) {
            e3.d.a0(obj);
            c0369o0 = (C0369o0) this.f10700o;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0369o0 = (C0369o0) this.f10700o;
            e3.d.a0(obj);
        }
        while (AbstractC0419y.p(c0369o0)) {
            c0369o0.setValue(new Long(ServiceLocator.h().f10490b.f10389f.I0()));
            this.f10700o = c0369o0;
            this.f10699n = 1;
            if (AbstractC0419y.g(this.f10701p, this) == aVar) {
                return aVar;
            }
        }
        return o3.z.f13166a;
    }
}
