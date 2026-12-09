package R3;

import N3.InterfaceC0417w;
import Q3.InterfaceC0445f;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class k extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f6975n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ n f6976o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0445f f6977p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f6978q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n nVar, InterfaceC0445f interfaceC0445f, Object obj, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f6976o = nVar;
        this.f6977p = interfaceC0445f;
        this.f6978q = obj;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new k(this.f6976o, this.f6977p, this.f6978q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((k) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f6975n;
        if (i5 == 0) {
            e3.d.a0(obj);
            B3.f fVar = this.f6976o.f6988r;
            this.f6975n = 1;
            if (fVar.c(this.f6977p, this.f6978q, this) == aVar) {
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
