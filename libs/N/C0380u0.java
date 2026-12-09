package N;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: N.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0380u0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f5737n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f5738o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.f f5739p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ W f5740q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0380u0(C0386x0 c0386x0, W w4, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f5739p = c0386x0;
        this.f5740q = w4;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0380u0 c0380u0 = new C0380u0((C0386x0) this.f5739p, this.f5740q, interfaceC1488d);
        c0380u0.f5738o = obj;
        return c0380u0;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0380u0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f5737n;
        if (i5 == 0) {
            e3.d.a0(obj);
            InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f5738o;
            this.f5737n = 1;
            if (this.f5739p.c(interfaceC0417w, this.f5740q, this) == aVar) {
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
