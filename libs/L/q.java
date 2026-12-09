package L;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class q extends AbstractC1548i implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public int f4817n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ t f4818o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f4819p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.g f4820q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar, Object obj, C0324e c0324e, InterfaceC1488d interfaceC1488d) {
        super(1, interfaceC1488d);
        this.f4818o = tVar;
        this.f4819p = obj;
        this.f4820q = c0324e;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(InterfaceC1488d interfaceC1488d) {
        return new q(this.f4818o, this.f4819p, (C0324e) this.f4820q, interfaceC1488d);
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        return ((q) create((InterfaceC1488d) obj)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f4817n;
        if (i5 == 0) {
            e3.d.a0(obj);
            Object obj2 = this.f4819p;
            t tVar = this.f4818o;
            tVar.i(obj2);
            C0331l c0331l = new C0331l(tVar, 1);
            p pVar = new p((C0324e) this.f4820q, tVar, null);
            this.f4817n = 1;
            if (androidx.compose.material3.internal.a.a(c0331l, pVar, this) == aVar) {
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
