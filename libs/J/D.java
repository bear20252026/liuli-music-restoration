package J;

import N3.InterfaceC0417w;
import p.A0;
import p.C1242c;
import p.InterfaceC1260l;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class D extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f3249n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ E f3250o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1260l f3251p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(E e5, A0 a02, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f3250o = e5;
        this.f3251p = a02;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new D(this.f3250o, (A0) this.f3251p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((D) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f3249n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1242c c1242c = (C1242c) this.f3250o.f3254c;
            Float f5 = new Float(0.0f);
            this.f3249n = 1;
            if (C1242c.c(c1242c, f5, this.f3251p, null, this, 12) == aVar) {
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
