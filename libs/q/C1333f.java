package q;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: q.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1333f extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f13776n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1354x f13777o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ u.n f13778p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1333f(C1354x c1354x, u.n nVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13777o = c1354x;
        this.f13778p = nVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1333f(this.f13777o, this.f13778p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1333f) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13776n;
        if (i5 == 0) {
            e3.d.a0(obj);
            u.l lVar = this.f13777o.f13910C;
            if (lVar != null) {
                u.o oVar = new u.o(this.f13778p);
                this.f13776n = 1;
                if (lVar.a(oVar, this) == aVar) {
                    return aVar;
                }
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
