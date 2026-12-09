package s;

import s0.EnumC1474i;
import s3.InterfaceC1488d;
import u3.AbstractC1547h;

/* loaded from: classes.dex */
public final class S0 extends AbstractC1547h implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public int f14357o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f14358p;

    /* JADX WARN: Type inference failed for: r0v0, types: [s3.d, s.S0, u3.h] */
    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        ?? abstractC1547h = new AbstractC1547h(2, interfaceC1488d);
        abstractC1547h.f14358p = obj;
        return abstractC1547h;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((S0) create((s0.z) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14357o;
        if (i5 == 0) {
            e3.d.a0(obj);
            s0.z zVar = (s0.z) this.f14358p;
            this.f14357o = 1;
            obj = e1.e(zVar, EnumC1474i.f14627o, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return obj;
    }
}
