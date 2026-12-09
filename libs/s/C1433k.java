package s;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import java.util.concurrent.CancellationException;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: s.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1433k extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14481n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14482o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1435l f14483p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ g1 f14484q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1421e f14485r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1433k(C1435l c1435l, g1 g1Var, InterfaceC1421e interfaceC1421e, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14483p = c1435l;
        this.f14484q = g1Var;
        this.f14485r = interfaceC1421e;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1433k c1433k = new C1433k(this.f14483p, this.f14484q, this.f14485r, interfaceC1488d);
        c1433k.f14482o = obj;
        return c1433k;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1433k) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14481n;
        C1435l c1435l = this.f14483p;
        try {
            try {
                if (i5 == 0) {
                    e3.d.a0(obj);
                    N3.Y l5 = AbstractC0419y.l(((InterfaceC0417w) this.f14482o).o());
                    c1435l.f14493J = true;
                    F0 f02 = c1435l.f14487B;
                    q.n0 n0Var = q.n0.f13843n;
                    C1431j c1431j = new C1431j(this.f14484q, c1435l, this.f14485r, l5, null);
                    this.f14481n = 1;
                    if (f02.e(n0Var, c1431j, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    e3.d.a0(obj);
                }
                c1435l.f14490E.e();
                c1435l.f14493J = false;
                c1435l.f14490E.b(null);
                c1435l.H = false;
                return o3.z.f13166a;
            } catch (CancellationException e5) {
                throw e5;
            }
        } catch (Throwable th) {
            c1435l.f14493J = false;
            c1435l.f14490E.b(null);
            c1435l.H = false;
            throw th;
        }
    }
}
