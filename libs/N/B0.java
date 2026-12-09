package N;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class B0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f5461n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B3.c f5462o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B0(B3.c cVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f5462o = cVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new B0(this.f5462o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((B0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f5461n;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.f5461n = 1;
            if (AbstractC0419y.g(16L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return this.f5462o.invoke(new Long(System.nanoTime()));
    }
}
