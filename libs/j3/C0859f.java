package j3;

import E.C0142b;
import N3.InterfaceC0417w;
import Q3.AbstractC0448i;
import Q3.InterfaceC0444e;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: j3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0859f extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f10412n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0860g f10413o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0859f(C0860g c0860g, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f10413o = c0860g;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0859f(this.f10413o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0859f) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [j3.e, u3.i] */
    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f10412n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C0860g c0860g = this.f10413o;
            InterfaceC0444e f5 = AbstractC0448i.f(new Q3.w(c0860g.f10418d.getState(), c0860g.f10416b.f10497i, new AbstractC1548i(3, null)));
            C0142b c0142b = new C0142b(2, c0860g);
            this.f10412n = 1;
            if (f5.a(c0142b, this) == aVar) {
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
