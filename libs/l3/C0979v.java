package l3;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: l3.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0979v extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public k3.v0 f11357n;

    /* renamed from: o, reason: collision with root package name */
    public int f11358o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k3.v0 f11359p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.c f11360q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0979v(k3.v0 v0Var, B3.c cVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f11359p = v0Var;
        this.f11360q = cVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0979v(this.f11359p, this.f11360q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0979v) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        k3.v0 v0Var;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f11358o;
        o3.z zVar = o3.z.f13166a;
        if (i5 == 0) {
            e3.d.a0(obj);
            k3.v0 v0Var2 = this.f11359p;
            if (v0Var2 == null) {
                return zVar;
            }
            this.f11357n = v0Var2;
            this.f11358o = 1;
            if (AbstractC0419y.g(2100L, this) == aVar) {
                return aVar;
            }
            v0Var = v0Var2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v0Var = this.f11357n;
            e3.d.a0(obj);
        }
        this.f11360q.invoke(new Long(v0Var.f10943a));
        return zVar;
    }
}
