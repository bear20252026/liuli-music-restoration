package G;

import N3.InterfaceC0417w;
import f0.C0699c;
import p.C1242c;
import p.C1251g0;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class E extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f2519n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1242c f2520o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f2521p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(C1242c c1242c, long j5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f2520o = c1242c;
        this.f2521p = j5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new E(this.f2520o, this.f2521p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((E) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f2519n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C0699c c0699c = new C0699c(this.f2521p);
            C1251g0 c1251g0 = G.f2529d;
            this.f2519n = 1;
            if (C1242c.c(this.f2520o, c0699c, c1251g0, null, this, 12) == aVar) {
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
