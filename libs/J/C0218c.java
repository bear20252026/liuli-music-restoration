package J;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import y0.AbstractC1753f;

/* renamed from: J.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0218c extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f3275n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p f3276o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0219d f3277p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ u.n f3278q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0218c(p pVar, C0219d c0219d, u.n nVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f3276o = pVar;
        this.f3277p = c0219d;
        this.f3278q = nVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0218c(this.f3276o, this.f3277p, this.f3278q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0218c) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f3275n;
        u.n nVar = this.f3278q;
        C0219d c0219d = this.f3277p;
        try {
            if (i5 == 0) {
                e3.d.a0(obj);
                p pVar = this.f3276o;
                this.f3275n = 1;
                if (pVar.a(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e3.d.a0(obj);
            }
            c0219d.f3279K.g(nVar);
            AbstractC1753f.m(c0219d);
            return o3.z.f13166a;
        } catch (Throwable th) {
            c0219d.f3279K.g(nVar);
            AbstractC1753f.m(c0219d);
            throw th;
        }
    }
}
