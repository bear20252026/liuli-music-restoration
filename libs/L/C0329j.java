package L;

import N.C0346d;
import N3.InterfaceC0417w;
import Q3.C0446g;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: L.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0329j extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f4792n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f4793o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.a f4794p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.e f4795q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0329j(B3.a aVar, B3.e eVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f4794p = aVar;
        this.f4795q = eVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0329j c0329j = new C0329j(this.f4794p, this.f4795q, interfaceC1488d);
        c0329j.f4793o = obj;
        return c0329j;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0329j) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f4792n;
        if (i5 == 0) {
            e3.d.a0(obj);
            InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f4793o;
            Object obj2 = new Object();
            C0446g Z4 = C0346d.Z(this.f4794p);
            C0328i c0328i = new C0328i(obj2, interfaceC0417w, this.f4795q, 0);
            this.f4792n = 1;
            if (Z4.a(c0328i, this) == aVar) {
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
