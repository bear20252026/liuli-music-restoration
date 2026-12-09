package k3;

import N.C0349e0;
import s.AbstractC1403H;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: k3.U, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0909U extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f10800n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f10801o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.a f10802p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0349e0 f10803q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0909U(B3.a aVar, C0349e0 c0349e0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f10802p = aVar;
        this.f10803q = c0349e0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0909U c0909u = new C0909U(this.f10802p, this.f10803q, interfaceC1488d);
        c0909u.f10801o = obj;
        return c0909u;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0909U) create((C1465B) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f10800n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1465B c1465b = (C1465B) this.f10801o;
            final B3.a aVar2 = this.f10802p;
            final C0349e0 c0349e0 = this.f10803q;
            B3.a aVar3 = new B3.a() { // from class: k3.T

                /* renamed from: n, reason: collision with root package name */
                public final /* synthetic */ float f10797n = 200.0f;

                @Override // B3.a
                public final Object a() {
                    C0349e0 c0349e02 = c0349e0;
                    if (c0349e02.j() >= this.f10797n) {
                        B3.a.this.a();
                    } else {
                        c0349e02.k(0.0f);
                    }
                    return o3.z.f13166a;
                }
            };
            C0931u c0931u = new C0931u(c0349e0, 2);
            C0932v c0932v = new C0932v(1, c0349e0);
            this.f10800n = 1;
            if (AbstractC1403H.d(c1465b, aVar3, c0931u, c0932v, this) == aVar) {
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
