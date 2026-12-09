package s;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import e4.AbstractC0691c;
import java.util.concurrent.CancellationException;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: s.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1404I extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14281n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14282o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ AbstractC1412Q f14283p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1465B f14284q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.f f14285r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ B3.c f14286s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ B3.a f14287t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ B3.a f14288u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ B3.e f14289v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1404I(AbstractC1412Q abstractC1412Q, C1465B c1465b, C.I0 i02, q.r rVar, C1405J c1405j, C1405J c1405j2, C2.l lVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14283p = abstractC1412Q;
        this.f14284q = c1465b;
        this.f14285r = i02;
        this.f14286s = rVar;
        this.f14287t = c1405j;
        this.f14288u = c1405j2;
        this.f14289v = lVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1404I c1404i = new C1404I(this.f14283p, this.f14284q, (C.I0) this.f14285r, (q.r) this.f14286s, (C1405J) this.f14287t, (C1405J) this.f14288u, (C2.l) this.f14289v, interfaceC1488d);
        c1404i.f14282o = obj;
        return c1404i;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1404I) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [N3.w] */
    /* JADX WARN: Type inference failed for: r2v11, types: [N3.w] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [C3.v, java.lang.Object] */
    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        ?? r22 = this.f14281n;
        o3.z zVar = o3.z.f13166a;
        AbstractC1412Q abstractC1412Q = this.f14283p;
        try {
            if (r22 == 0) {
                e3.d.a0(obj);
                InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f14282o;
                EnumC1418c0 enumC1418c0 = abstractC1412Q.f14344C;
                C1465B c1465b = this.f14284q;
                B3.f fVar = this.f14285r;
                B3.c cVar = this.f14286s;
                B3.a aVar2 = this.f14287t;
                B3.a aVar3 = this.f14288u;
                B3.e eVar = this.f14289v;
                this.f14282o = interfaceC0417w;
                this.f14281n = 1;
                float f5 = AbstractC1403H.f14276a;
                Object n5 = AbstractC0691c.n(c1465b, new C1398C(aVar3, new Object(), enumC1418c0, fVar, eVar, aVar2, cVar, null), this);
                r22 = n5;
                if (n5 != aVar) {
                    r22 = zVar;
                }
                if (r22 == aVar) {
                    return aVar;
                }
            } else {
                if (r22 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r22 = (InterfaceC0417w) this.f14282o;
                e3.d.a0(obj);
            }
        } catch (CancellationException e5) {
            P3.k kVar = abstractC1412Q.f14348G;
            if (kVar != null) {
                kVar.p(C1448s.f14541a);
            }
            if (!AbstractC0419y.p(r22)) {
                throw e5;
            }
        }
        return zVar;
    }
}
