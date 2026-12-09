package C;

import N.InterfaceC0341a0;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import s.C1424f0;
import s.e1;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class H0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f727n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f728o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0417w f729p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f730q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ u.l f731r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ N.U0 f732s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H0(S3.c cVar, InterfaceC0341a0 interfaceC0341a0, u.l lVar, InterfaceC0341a0 interfaceC0341a02, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f729p = cVar;
        this.f730q = interfaceC0341a0;
        this.f731r = lVar;
        this.f732s = interfaceC0341a02;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        H0 h02 = new H0((S3.c) this.f729p, this.f730q, this.f731r, (InterfaceC0341a0) this.f732s, interfaceC1488d);
        h02.f728o = obj;
        return h02;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((H0) create((C1465B) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f727n;
        o3.z zVar = o3.z.f13166a;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1465B c1465b = (C1465B) this.f728o;
            F0 f02 = new F0((S3.c) this.f729p, this.f730q, this.f731r, null);
            G0 g02 = new G0((InterfaceC0341a0) this.f732s, 0);
            this.f727n = 1;
            s.S s5 = e1.f14444a;
            Object f5 = AbstractC0419y.f(new s.O0(c1465b, f02, g02, new C1424f0(c1465b), null), this);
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
