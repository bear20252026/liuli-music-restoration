package y;

import N3.AbstractC0419y;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: y.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1744i extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f16871n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f16872o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ D f16873p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1744i(C1739d c1739d, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f16873p = c1739d;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1744i c1744i = new C1744i((C1739d) this.f16873p, interfaceC1488d);
        c1744i.f16872o = obj;
        return c1744i;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1744i) create((C1465B) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f16871n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1743h c1743h = new C1743h((C1465B) this.f16872o, (C1739d) this.f16873p, null);
            this.f16871n = 1;
            if (AbstractC0419y.f(c1743h, this) == aVar) {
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
