package q;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: q.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1325b extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f13753n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ u.l f13754o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ u.j f13755p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1325b(u.l lVar, u.j jVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13754o = lVar;
        this.f13755p = jVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1325b(this.f13754o, this.f13755p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1325b) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13753n;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.f13753n = 1;
            if (this.f13754o.a(this.f13755p, this) == aVar) {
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
