package L;

import K.C1;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class s extends AbstractC1548i implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public int f4822n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ E.v f4823o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.e f4824p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(E.v vVar, B3.e eVar, InterfaceC1488d interfaceC1488d) {
        super(3, interfaceC1488d);
        this.f4823o = vVar;
        this.f4824p = eVar;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        return new s(this.f4823o, this.f4824p, (InterfaceC1488d) obj3).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f4822n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1 c12 = (C1) this.f4823o.f1834o;
            this.f4822n = 1;
            if (this.f4824p.invoke(c12, this) == aVar) {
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
