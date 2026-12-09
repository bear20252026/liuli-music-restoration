package L;

import K.Q0;
import N.C0372q;
import p.A0;
import p.AbstractC1232A;
import p.AbstractC1244d;
import p.r0;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1618L;

/* renamed from: L.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0320a extends C3.m implements B3.f {

    /* renamed from: p, reason: collision with root package name */
    public static final C0320a f4765p = new C0320a(3, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C0320a f4766q = new C0320a(3, 1);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4767o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0320a(int i5, int i6) {
        super(i5);
        this.f4767o = i6;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        switch (this.f4767o) {
            case 0:
                InterfaceC1618L interfaceC1618L = (InterfaceC1618L) obj;
                long j5 = ((T0.a) obj3).f7189a;
                int Q4 = interfaceC1618L.Q(AbstractC0322c.f4769a);
                int i5 = Q4 * 2;
                AbstractC1624S b5 = ((InterfaceC1615I) obj2).b(J2.a.k0(i5, 0, j5));
                return interfaceC1618L.l(b5.f16034n - i5, b5.f16035o, C1315w.f13648n, new Q0(Q4, 1, b5));
            default:
                r0 r0Var = (r0) obj;
                C0372q c0372q = (C0372q) obj2;
                ((Number) obj3).intValue();
                c0372q.X(-1154662212);
                x xVar = x.f4847n;
                x xVar2 = x.f4848o;
                Object r5 = r0Var.b(xVar, xVar2) ? AbstractC1244d.r(67, 0, AbstractC1232A.f13176b, 2) : (r0Var.b(xVar2, xVar) || r0Var.b(x.f4849p, xVar2)) ? new A0(83, 67, AbstractC1232A.f13176b) : AbstractC1244d.q(0.0f, 0.0f, null, 7);
                c0372q.q(false);
                return r5;
        }
    }
}
