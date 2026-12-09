package D;

import e4.AbstractC0691c;
import o3.z;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class b extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f1308n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f1309o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ d f1310p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f1310p = dVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        b bVar = new b(this.f1310p, interfaceC1488d);
        bVar.f1309o = obj;
        return bVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((C1465B) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f1308n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1465B c1465b = (C1465B) this.f1309o;
            a aVar2 = new a(this.f1310p, null);
            this.f1308n = 1;
            if (AbstractC0691c.n(c1465b, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return z.f13166a;
    }
}
