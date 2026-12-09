package q;

import N3.AbstractC0419y;
import s.C1424f0;
import s.O0;
import s.e1;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: q.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1339i extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f13799n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f13800o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1354x f13801p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1339i(C1354x c1354x, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13801p = c1354x;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1339i c1339i = new C1339i(this.f13801p, interfaceC1488d);
        c1339i.f13800o = obj;
        return c1339i;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1339i) create((C1465B) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13799n;
        o3.z zVar = o3.z.f13166a;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1465B c1465b = (C1465B) this.f13800o;
            this.f13799n = 1;
            C1354x c1354x = this.f13801p;
            c1354x.getClass();
            C1353w c1353w = new C1353w(c1354x, null);
            B2.b0 b0Var = new B2.b0(28, c1354x);
            s.S s5 = e1.f14444a;
            Object f5 = AbstractC0419y.f(new O0(c1465b, c1353w, b0Var, new C1424f0(c1465b), null), this);
            if (f5 != aVar) {
                f5 = zVar;
            }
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
