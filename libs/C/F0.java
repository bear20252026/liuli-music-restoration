package C;

import N.InterfaceC0341a0;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import f0.C0699c;
import s.C1424f0;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class F0 extends AbstractC1548i implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public int f709n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ C1424f0 f710o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ long f711p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0417w f712q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f713r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ u.l f714s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F0(S3.c cVar, InterfaceC0341a0 interfaceC0341a0, u.l lVar, InterfaceC1488d interfaceC1488d) {
        super(3, interfaceC1488d);
        this.f712q = cVar;
        this.f713r = interfaceC0341a0;
        this.f714s = lVar;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        long j5 = ((C0699c) obj2).f9515a;
        InterfaceC0341a0 interfaceC0341a0 = this.f713r;
        F0 f02 = new F0((S3.c) this.f712q, interfaceC0341a0, this.f714s, (InterfaceC1488d) obj3);
        f02.f710o = (C1424f0) obj;
        f02.f711p = j5;
        return f02.invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f709n;
        InterfaceC0417w interfaceC0417w = this.f712q;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1424f0 c1424f0 = this.f710o;
            AbstractC0419y.s(interfaceC0417w, null, null, new D0(this.f713r, this.f711p, this.f714s, null), 3);
            this.f709n = 1;
            obj = c1424f0.c(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        AbstractC0419y.s(interfaceC0417w, null, null, new E0(this.f713r, ((Boolean) obj).booleanValue(), this.f714s, null), 3);
        return o3.z.f13166a;
    }
}
