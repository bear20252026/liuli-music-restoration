package G;

import C.C0090o;
import N.C0346d;
import N.U0;
import N3.InterfaceC0417w;
import Q3.C0446g;
import p.C1242c;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class F extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f2522n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f2523o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ U0 f2524p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1242c f2525q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(U0 u02, C1242c c1242c, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f2524p = u02;
        this.f2525q = c1242c;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        F f5 = new F(this.f2524p, this.f2525q, interfaceC1488d);
        f5.f2523o = obj;
        return f5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((F) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f2522n;
        if (i5 == 0) {
            e3.d.a0(obj);
            InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f2523o;
            C0446g Z4 = C0346d.Z(new C0090o(this.f2524p, 3));
            C2.u uVar = new C2.u(this.f2525q, 1, interfaceC0417w);
            this.f2522n = 1;
            if (Z4.a(uVar, this) == aVar) {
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
