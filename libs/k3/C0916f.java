package k3;

import N.InterfaceC0341a0;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: k3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0916f extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f10872n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ w0 f10873o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0916f(InterfaceC0341a0 interfaceC0341a0, w0 w0Var, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f10872n = interfaceC0341a0;
        this.f10873o = w0Var;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0916f(this.f10872n, this.f10873o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0916f c0916f = (C0916f) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2);
        o3.z zVar = o3.z.f13166a;
        c0916f.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        InterfaceC0341a0 interfaceC0341a0 = this.f10872n;
        if (((Boolean) interfaceC0341a0.getValue()).booleanValue()) {
            this.f10873o.f10950c.setValue(Boolean.TRUE);
            interfaceC0341a0.setValue(Boolean.FALSE);
        }
        return o3.z.f13166a;
    }
}
