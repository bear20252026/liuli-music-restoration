package k3;

import E.C0142b;
import N3.InterfaceC0417w;
import i3.ServiceLocator;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: k3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0917g extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f10875n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ w0 f10876o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0917g(w0 w0Var, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f10876o = w0Var;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0917g(this.f10876o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((C0917g) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
        return t3.a.f14864n;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f10875n;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
            throw new RuntimeException();
        }
        e3.d.a0(obj);
        Q3.F f5 = ServiceLocator.h().f10483B;
        C0142b c0142b = new C0142b(3, this.f10876o);
        this.f10875n = 1;
        f5.getClass();
        Q3.F.m(f5, c0142b, this);
        return aVar;
    }
}
