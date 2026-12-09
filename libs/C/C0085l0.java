package C;

import N3.InterfaceC0417w;
import e4.AbstractC0691c;
import s.AbstractC1403H;
import s.C1397B;
import s.C1398C;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: C.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0085l0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f955n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1465B f956o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0100t0 f957p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0085l0(C1465B c1465b, InterfaceC0100t0 interfaceC0100t0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f956o = c1465b;
        this.f957p = interfaceC0100t0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0085l0(this.f956o, this.f957p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0085l0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [C3.v, java.lang.Object] */
    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f955n;
        o3.z zVar = o3.z.f13166a;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.f955n = 1;
            InterfaceC0100t0 interfaceC0100t0 = this.f957p;
            C0089n0 c0089n0 = new C0089n0(interfaceC0100t0, 0);
            C0091o0 c0091o0 = new C0091o0(interfaceC0100t0, 0);
            C0091o0 c0091o02 = new C0091o0(interfaceC0100t0, 1);
            C0093p0 c0093p0 = new C0093p0(0, interfaceC0100t0);
            float f5 = AbstractC1403H.f14276a;
            Object n5 = AbstractC0691c.n(this.f956o, new C1398C(C1397B.f14206o, new Object(), null, new Q0(4, c0089n0), c0093p0, c0091o02, new F0.r(c0091o0, 7), null), this);
            if (n5 != aVar) {
                n5 = zVar;
            }
            if (n5 != aVar) {
                n5 = zVar;
            }
            if (n5 != aVar) {
                n5 = zVar;
            }
            if (n5 == aVar) {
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
