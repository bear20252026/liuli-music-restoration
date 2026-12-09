package q;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: q.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1323a extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f13749n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ u.l f13750o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ u.i f13751p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1323a(u.l lVar, u.i iVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13750o = lVar;
        this.f13751p = iVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1323a(this.f13750o, this.f13751p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1323a) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13749n;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.f13749n = 1;
            if (this.f13750o.a(this.f13751p, this) == aVar) {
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
