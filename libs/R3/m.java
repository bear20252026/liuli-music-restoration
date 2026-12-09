package R3;

import C.C0092p;
import N3.InterfaceC0417w;
import Q3.InterfaceC0444e;
import Q3.InterfaceC0445f;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class m extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f6984n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f6985o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ n f6986p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0445f f6987q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, InterfaceC0445f interfaceC0445f, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f6986p = nVar;
        this.f6987q = interfaceC0445f;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        m mVar = new m(this.f6986p, this.f6987q, interfaceC1488d);
        mVar.f6985o = obj;
        return mVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((m) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f6984n;
        if (i5 == 0) {
            e3.d.a0(obj);
            InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f6985o;
            Object obj2 = new Object();
            n nVar = this.f6986p;
            InterfaceC0444e interfaceC0444e = nVar.f6974q;
            C0092p c0092p = new C0092p(obj2, interfaceC0417w, nVar, this.f6987q, 1);
            this.f6984n = 1;
            if (interfaceC0444e.a(c0092p, this) == aVar) {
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
