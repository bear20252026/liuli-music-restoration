package s;

import N3.InterfaceC0417w;
import e4.AbstractC0691c;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class O0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14332n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14333o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1465B f14334p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.f f14335q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.c f14336r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C1424f0 f14337s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0(C1465B c1465b, B3.f fVar, B3.c cVar, C1424f0 c1424f0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14334p = c1465b;
        this.f14335q = fVar;
        this.f14336r = cVar;
        this.f14337s = c1424f0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        O0 o02 = new O0(this.f14334p, this.f14335q, this.f14336r, this.f14337s, interfaceC1488d);
        o02.f14333o = obj;
        return o02;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((O0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14332n;
        if (i5 == 0) {
            e3.d.a0(obj);
            N0 n02 = new N0((InterfaceC0417w) this.f14333o, this.f14335q, this.f14336r, this.f14337s, null);
            this.f14332n = 1;
            if (AbstractC0691c.n(this.f14334p, n02, this) == aVar) {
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
