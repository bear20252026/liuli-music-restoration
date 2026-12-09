package K;

import f0.C0699c;
import g0.C0743u;
import i0.C0814g;
import i0.InterfaceC0811d;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1618L;

/* loaded from: classes.dex */
public final class R0 extends C3.m implements B3.f {

    /* renamed from: p, reason: collision with root package name */
    public static final R0 f3775p = new R0(3, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final R0 f3776q = new R0(3, 1);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f3777o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ R0(int i5, int i6) {
        super(i5);
        this.f3777o = i6;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        switch (this.f3777o) {
            case 0:
                InterfaceC1618L interfaceC1618L = (InterfaceC1618L) obj;
                long j5 = ((T0.a) obj3).f7189a;
                int Q4 = interfaceC1618L.Q(V0.f3827a);
                int i5 = Q4 * 2;
                AbstractC1624S b5 = ((InterfaceC1615I) obj2).b(J2.a.k0(0, i5, j5));
                int i6 = b5.f16035o - i5;
                return interfaceC1618L.l(b5.f16034n, i6, C1315w.f13648n, new Q0(Q4, 0, b5));
            default:
                InterfaceC0811d interfaceC0811d = (InterfaceC0811d) obj;
                interfaceC0811d.R(((C0743u) obj3).f9689a, interfaceC0811d.B(C0267o1.f4084c) / 2.0f, (r19 & 4) != 0 ? interfaceC0811d.Y() : ((C0699c) obj2).f9515a, 1.0f, (r19 & 16) != 0 ? C0814g.f9978a : null, null, 3);
                return o3.z.f13166a;
        }
    }
}
