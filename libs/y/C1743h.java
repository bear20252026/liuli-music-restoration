package y;

import N3.InterfaceC0417w;
import e4.AbstractC0691c;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: y.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1743h extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f16868n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1465B f16869o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ D f16870p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1743h(C1465B c1465b, C1739d c1739d, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f16869o = c1465b;
        this.f16870p = c1739d;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1743h(this.f16869o, (C1739d) this.f16870p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1743h) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f16868n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1742g c1742g = new C1742g((C1739d) this.f16870p, null);
            this.f16868n = 1;
            if (AbstractC0691c.n(this.f16869o, c1742g, this) == aVar) {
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
