package q;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: q.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1331e extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f13771n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1354x f13772o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ u.n f13773p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1331e(C1354x c1354x, u.n nVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13772o = c1354x;
        this.f13773p = nVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1331e(this.f13772o, this.f13773p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1331e) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13771n;
        if (i5 == 0) {
            e3.d.a0(obj);
            u.l lVar = this.f13772o.f13910C;
            if (lVar != null) {
                this.f13771n = 1;
                if (lVar.a(this.f13773p, this) == aVar) {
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
