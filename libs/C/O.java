package C;

import N3.InterfaceC0417w;
import s.e1;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class O extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f779n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1465B f780o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ G.P f781p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(C1465B c1465b, G.P p4, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f780o = c1465b;
        this.f781p = p4;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new O(this.f780o, this.f781p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((O) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f779n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C0097s c0097s = new C0097s(this.f781p, 1);
            this.f779n = 1;
            if (e1.d(this.f780o, null, c0097s, this, 7) == aVar) {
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
