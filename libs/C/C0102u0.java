package C;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: C.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0102u0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f1034n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ E.o f1035o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0102u0(E.o oVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f1035o = oVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0102u0(this.f1035o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0102u0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f1034n;
        o3.z zVar = o3.z.f13166a;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.f1034n = 1;
            E.o oVar = this.f1035o;
            oVar.getClass();
            Object f5 = AbstractC0419y.f(new E.n(oVar, null), this);
            if (f5 != aVar) {
                f5 = zVar;
            }
            if (f5 == aVar) {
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
