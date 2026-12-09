package N;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class N0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f5549n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f5550o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.e f5551p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f5552q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N0(B3.e eVar, InterfaceC0341a0 interfaceC0341a0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f5551p = eVar;
        this.f5552q = interfaceC0341a0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        N0 n02 = new N0(this.f5551p, this.f5552q, interfaceC1488d);
        n02.f5550o = obj;
        return n02;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((N0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f5549n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C0369o0 c0369o0 = new C0369o0(this.f5552q, ((InterfaceC0417w) this.f5550o).o());
            this.f5549n = 1;
            if (this.f5551p.invoke(c0369o0, this) == aVar) {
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
