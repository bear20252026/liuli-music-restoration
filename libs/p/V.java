package p;

import N3.AbstractC0419y;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class V extends AbstractC1548i implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public int f13286n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ v0 f13287o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1245d0 f13288p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f13289q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1233B f13290r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(Object obj, InterfaceC1233B interfaceC1233B, C1245d0 c1245d0, v0 v0Var, InterfaceC1488d interfaceC1488d) {
        super(1, interfaceC1488d);
        this.f13287o = v0Var;
        this.f13288p = c1245d0;
        this.f13289q = obj;
        this.f13290r = interfaceC1233B;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(InterfaceC1488d interfaceC1488d) {
        return new V(this.f13289q, this.f13290r, this.f13288p, this.f13287o, interfaceC1488d);
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        return ((V) create((InterfaceC1488d) obj)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13286n;
        if (i5 == 0) {
            e3.d.a0(obj);
            U u4 = new U(this.f13289q, this.f13290r, this.f13288p, this.f13287o, null);
            this.f13286n = 1;
            if (AbstractC0419y.f(u4, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        this.f13287o.i();
        return o3.z.f13166a;
    }
}
