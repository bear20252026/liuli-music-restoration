package L;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import java.util.concurrent.CancellationException;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: L.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0326g extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f4779n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B3.e f4780o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f4781p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0417w f4782q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0326g(B3.e eVar, Object obj, InterfaceC0417w interfaceC0417w, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f4780o = eVar;
        this.f4781p = obj;
        this.f4782q = interfaceC0417w;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0326g(this.f4780o, this.f4781p, this.f4782q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0326g) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f4779n;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.f4779n = 1;
            if (this.f4780o.invoke(this.f4781p, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        AbstractC0419y.d(this.f4782q, new CancellationException());
        return o3.z.f13166a;
    }
}
