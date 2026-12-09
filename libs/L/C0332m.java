package L;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: L.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0332m extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f4802n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f4803o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.f f4804p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ t f4805q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0332m(s sVar, t tVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f4804p = sVar;
        this.f4805q = tVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0332m c0332m = new C0332m((s) this.f4804p, this.f4805q, interfaceC1488d);
        c0332m.f4803o = obj;
        return c0332m;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0332m) create((B) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f4802n;
        if (i5 == 0) {
            e3.d.a0(obj);
            B b5 = (B) this.f4803o;
            r rVar = this.f4805q.f4838n;
            this.f4802n = 1;
            if (this.f4804p.c(rVar, b5, this) == aVar) {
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
