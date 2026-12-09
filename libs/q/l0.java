package q;

import N.C0346d;
import N3.InterfaceC0417w;
import Q3.AbstractC0448i;
import Q3.C0446g;
import p3.C1305m;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class l0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f13822n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ m0 f13823o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(m0 m0Var, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13823o = m0Var;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new l0(this.f13823o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((l0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13822n;
        if (i5 == 0) {
            e3.d.a0(obj);
            m0 m0Var = this.f13823o;
            C0446g Z4 = C0346d.Z(new C1305m(3, m0Var));
            k0 k0Var = new k0(m0Var, null);
            this.f13822n = 1;
            if (AbstractC0448i.e(Z4, k0Var, this) == aVar) {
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
