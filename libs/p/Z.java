package p;

import N3.AbstractC0419y;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class Z extends AbstractC1548i implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public int f13304n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f13305o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f13306p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1245d0 f13307q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ v0 f13308r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ float f13309s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(Object obj, Object obj2, C1245d0 c1245d0, v0 v0Var, float f5, InterfaceC1488d interfaceC1488d) {
        super(1, interfaceC1488d);
        this.f13305o = obj;
        this.f13306p = obj2;
        this.f13307q = c1245d0;
        this.f13308r = v0Var;
        this.f13309s = f5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(InterfaceC1488d interfaceC1488d) {
        return new Z(this.f13305o, this.f13306p, this.f13307q, this.f13308r, this.f13309s, interfaceC1488d);
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        return ((Z) create((InterfaceC1488d) obj)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13304n;
        if (i5 == 0) {
            e3.d.a0(obj);
            Y y2 = new Y(this.f13305o, this.f13306p, this.f13307q, this.f13308r, this.f13309s, null);
            this.f13304n = 1;
            if (AbstractC0419y.f(y2, this) == aVar) {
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
