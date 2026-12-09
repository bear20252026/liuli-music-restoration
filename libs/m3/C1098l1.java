package m3;

import E.C0142b;
import N.C0346d;
import N3.InterfaceC0417w;
import Q3.AbstractC0448i;
import Q3.InterfaceC0444e;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: m3.l1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1098l1 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f12456n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ D1 f12457o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ w.x f12458p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1098l1(D1 d12, w.x xVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12457o = d12;
        this.f12458p = xVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1098l1(this.f12457o, this.f12458p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1098l1) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f12456n;
        o3.z zVar = o3.z.f13166a;
        if (i5 == 0) {
            e3.d.a0(obj);
            D1 d12 = this.f12457o;
            if (d12 == null) {
                return zVar;
            }
            w.x xVar = this.f12458p;
            InterfaceC0444e f5 = AbstractC0448i.f(C0346d.Z(new C1080f1(xVar, 1)));
            C0142b c0142b = new C0142b(4, d12);
            this.f12456n = 1;
            Object a5 = f5.a(new C2.u(c0142b, 7, xVar), this);
            if (a5 != aVar) {
                a5 = zVar;
            }
            if (a5 == aVar) {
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
