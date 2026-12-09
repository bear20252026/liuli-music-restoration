package k3;

import N.C0349e0;
import s.AbstractC1403H;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: k3.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0933w extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f10945n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f10946o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0349e0 f10947p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0933w(C0349e0 c0349e0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f10947p = c0349e0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0933w c0933w = new C0933w(this.f10947p, interfaceC1488d);
        c0933w.f10946o = obj;
        return c0933w;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0933w) create((C1465B) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f10945n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1465B c1465b = (C1465B) this.f10946o;
            C0349e0 c0349e0 = this.f10947p;
            C0931u c0931u = new C0931u(c0349e0, 0);
            C0931u c0931u2 = new C0931u(c0349e0, 1);
            C0932v c0932v = new C0932v(0, c0349e0);
            this.f10945n = 1;
            if (AbstractC1403H.d(c1465b, c0931u, c0931u2, c0932v, this) == aVar) {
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
