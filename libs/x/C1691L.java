package x;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import w.C1598e;

/* renamed from: x.L, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1691L extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f16547n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1692M f16548o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f16549p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1691L(C1692M c1692m, int i5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f16548o = c1692m;
        this.f16549p = i5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1691L(this.f16548o, this.f16549p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1691L) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f16547n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1598e c1598e = this.f16548o.f16551B;
            this.f16547n = 1;
            if (c1598e.f(this.f16549p, this) == aVar) {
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
