package p;

import N.C0346d;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class u0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public float f13522n;

    /* renamed from: o, reason: collision with root package name */
    public int f13523o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f13524p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ v0 f13525q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(v0 v0Var, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13525q = v0Var;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        u0 u0Var = new u0(this.f13525q, interfaceC1488d);
        u0Var.f13524p = obj;
        return u0Var;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((u0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        float n5;
        InterfaceC0417w interfaceC0417w;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13523o;
        if (i5 == 0) {
            e3.d.a0(obj);
            InterfaceC0417w interfaceC0417w2 = (InterfaceC0417w) this.f13524p;
            n5 = AbstractC1244d.n(interfaceC0417w2.o());
            interfaceC0417w = interfaceC0417w2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5 = this.f13522n;
            interfaceC0417w = (InterfaceC0417w) this.f13524p;
            e3.d.a0(obj);
        }
        while (AbstractC0419y.p(interfaceC0417w)) {
            L.E e5 = new L.E(this.f13525q, n5);
            this.f13524p = interfaceC0417w;
            this.f13522n = n5;
            this.f13523o = 1;
            if (C0346d.J(getContext()).A(e5, this) == aVar) {
                return aVar;
            }
        }
        return o3.z.f13166a;
    }
}
