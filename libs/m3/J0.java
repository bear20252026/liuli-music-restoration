package m3;

import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class J0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f12020n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f12021o;

    /* JADX WARN: Type inference failed for: r0v0, types: [s3.d, m3.J0, u3.i] */
    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        ?? abstractC1548i = new AbstractC1548i(2, interfaceC1488d);
        abstractC1548i.f12021o = obj;
        return abstractC1548i;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((J0) create((C1465B) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f12020n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1465B c1465b = (C1465B) this.f12021o;
            C1093k c1093k = new C1093k(27);
            this.f12020n = 1;
            if (s.e1.d(c1465b, null, c1093k, this, 7) == aVar) {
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
