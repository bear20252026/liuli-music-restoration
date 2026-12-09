package K;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: K.j1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0252j1 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f4013n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ u.l f4014o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ X.s f4015p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0252j1(u.l lVar, X.s sVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f4014o = lVar;
        this.f4015p = sVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0252j1(this.f4014o, this.f4015p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0252j1) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f4013n;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
            return o3.z.f13166a;
        }
        e3.d.a0(obj);
        Q3.F f5 = this.f4014o.f14887a;
        C0271q c0271q = new C0271q(this.f4015p, 1);
        this.f4013n = 1;
        f5.getClass();
        Q3.F.m(f5, c0271q, this);
        return aVar;
    }
}
