package J;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: J.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0222g extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f3284n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f3285o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ u.l f3286p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ u f3287q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0222g(u.l lVar, C0216a c0216a, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f3286p = lVar;
        this.f3287q = c0216a;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0222g c0222g = new C0222g(this.f3286p, (C0216a) this.f3287q, interfaceC1488d);
        c0222g.f3285o = obj;
        return c0222g;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0222g) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f3284n;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
            return o3.z.f13166a;
        }
        e3.d.a0(obj);
        InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f3285o;
        Q3.F f5 = this.f3286p.f14887a;
        C2.u uVar = new C2.u((C0216a) this.f3287q, 2, interfaceC0417w);
        this.f3284n = 1;
        f5.getClass();
        Q3.F.m(f5, uVar, this);
        return aVar;
    }
}
