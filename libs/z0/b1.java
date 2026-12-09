package z0;

import E.C0142b;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class b1 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f17490n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Q3.Q f17491o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1847u0 f17492p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(Q3.Q q5, C1847u0 c1847u0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f17491o = q5;
        this.f17492p = c1847u0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new b1(this.f17491o, this.f17492p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((b1) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
        return t3.a.f14864n;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f17490n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C0142b c0142b = new C0142b(5, this.f17492p);
            this.f17490n = 1;
            if (this.f17491o.a(c0142b, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        throw new RuntimeException();
    }
}
