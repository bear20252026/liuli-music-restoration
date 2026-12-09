package G;

import A2.C0032v;
import C.InterfaceC0100t0;
import e4.AbstractC0691c;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import y0.AbstractC1753f;

/* renamed from: G.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0194x extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f2675n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f2676o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0032v f2677p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0100t0 f2678q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0194x(C0032v c0032v, InterfaceC0100t0 interfaceC0100t0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f2677p = c0032v;
        this.f2678q = interfaceC0100t0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0194x c0194x = new C0194x(this.f2677p, this.f2678q, interfaceC1488d);
        c0194x.f2676o = obj;
        return c0194x;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0194x) create((C1465B) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f2675n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1465B c1465b = (C1465B) this.f2676o;
            c1465b.getClass();
            C0193w c0193w = new C0193w(this.f2677p, new C0182k(AbstractC1753f.t(c1465b).f16953F), this.f2678q, null);
            this.f2675n = 1;
            if (AbstractC0691c.n(c1465b, c0193w, this) == aVar) {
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
