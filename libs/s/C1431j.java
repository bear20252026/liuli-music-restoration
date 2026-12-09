package s;

import C.C0076h;
import K.C0254k0;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: s.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1431j extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14475n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14476o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ g1 f14477p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1435l f14478q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1421e f14479r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ N3.Y f14480s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1431j(g1 g1Var, C1435l c1435l, InterfaceC1421e interfaceC1421e, N3.Y y2, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14477p = g1Var;
        this.f14478q = c1435l;
        this.f14479r = interfaceC1421e;
        this.f14480s = y2;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1431j c1431j = new C1431j(this.f14477p, this.f14478q, this.f14479r, this.f14480s, interfaceC1488d);
        c1431j.f14476o = obj;
        return c1431j;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1431j) create((C0) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14475n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C0 c02 = (C0) this.f14476o;
            C1435l c1435l = this.f14478q;
            InterfaceC1421e interfaceC1421e = this.f14479r;
            float P02 = C1435l.P0(c1435l, interfaceC1421e);
            g1 g1Var = this.f14477p;
            g1Var.f14468e = P02;
            C0076h c0076h = new C0076h(c1435l, this.f14480s, c02, 14);
            C0254k0 c0254k0 = new C0254k0(c1435l, g1Var, interfaceC1421e, 5);
            this.f14475n = 1;
            if (g1Var.a(c0076h, c0254k0, this) == aVar) {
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
