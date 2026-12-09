package z0;

import N3.C0403h;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: z0.P, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1803P extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f17419n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f17420o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1804Q f17421p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1803P(C1804Q c1804q, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f17421p = c1804q;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1803P c1803p = new C1803P(this.f17421p, interfaceC1488d);
        c1803p.f17420o = obj;
        return c1803p;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((C1803P) create((C1841r0) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
        return t3.a.f14864n;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f17419n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1841r0 c1841r0 = (C1841r0) this.f17420o;
            this.f17420o = c1841r0;
            C1804Q c1804q = this.f17421p;
            this.f17419n = 1;
            C0403h c0403h = new C0403h(1, e4.l.F(this));
            c0403h.t();
            N0.z zVar = c1804q.f17423o;
            N0.t tVar = zVar.f5909a;
            tVar.a();
            zVar.f5910b.set(new N0.D(zVar, tVar));
            c0403h.w(new q.r(c1841r0, 15, c1804q));
            if (c0403h.s() == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        throw new RuntimeException();
    }
}
