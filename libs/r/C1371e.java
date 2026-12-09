package r;

import e4.AbstractC0691c;
import o3.z;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: r.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1371e extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14016n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14017o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ n f14018p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1371e(n nVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14018p = nVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1371e c1371e = new C1371e(this.f14018p, interfaceC1488d);
        c1371e.f14017o = obj;
        return c1371e;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1371e) create((C1465B) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14016n;
        z zVar = z.f13166a;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1465B c1465b = (C1465B) this.f14017o;
            C1370d c1370d = new C1370d(0, this.f14018p);
            this.f14016n = 1;
            Object n5 = AbstractC0691c.n(c1465b, new C1372f(c1370d, null), this);
            if (n5 != aVar) {
                n5 = zVar;
            }
            if (n5 == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return zVar;
    }
}
