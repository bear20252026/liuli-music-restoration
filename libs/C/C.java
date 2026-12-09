package C;

import N.C0357i0;
import a.AbstractC0474a;
import f0.C0700d;
import w0.InterfaceC1650t;
import z0.V0;

/* loaded from: classes.dex */
public final class C extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0081j0 f677o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f678p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ z0.U0 f679q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ G.P f680r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ N0.y f681s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ N0.s f682t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(C0081j0 c0081j0, boolean z4, z0.U0 u02, G.P p4, N0.y yVar, N0.s sVar) {
        super(1);
        this.f677o = c0081j0;
        this.f678p = z4;
        this.f679q = u02;
        this.f680r = p4;
        this.f681s = yVar;
        this.f682t = sVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        N0.D d5;
        InterfaceC1650t interfaceC1650t;
        InterfaceC1650t interfaceC1650t2;
        InterfaceC1650t interfaceC1650t3 = (InterfaceC1650t) obj;
        C0081j0 c0081j0 = this.f677o;
        c0081j0.f922h = interfaceC1650t3;
        R0 d6 = c0081j0.d();
        if (d6 != null) {
            d6.f801b = interfaceC1650t3;
        }
        if (this.f678p) {
            W a5 = c0081j0.a();
            W w4 = W.f825o;
            C0357i0 c0357i0 = c0081j0.f929o;
            N0.y yVar = this.f681s;
            G.P p4 = this.f680r;
            if (a5 == w4) {
                if (((Boolean) c0081j0.f926l.getValue()).booleanValue() && ((V0) this.f679q).a()) {
                    p4.t();
                } else {
                    p4.m();
                }
                c0081j0.f927m.setValue(Boolean.valueOf(AbstractC0474a.D(p4, true)));
                c0081j0.f928n.setValue(Boolean.valueOf(AbstractC0474a.D(p4, false)));
                c0357i0.setValue(Boolean.valueOf(H0.I.b(yVar.f5907b)));
            } else if (c0081j0.a() == W.f826p) {
                c0357i0.setValue(Boolean.valueOf(AbstractC0474a.D(p4, true)));
            }
            AbstractC0073f0.q(c0081j0, yVar, this.f682t);
            R0 d7 = c0081j0.d();
            if (d7 != null && (d5 = c0081j0.f919e) != null && c0081j0.b() && (interfaceC1650t = d7.f801b) != null && interfaceC1650t.J() && (interfaceC1650t2 = d7.f802c) != null) {
                B2.b0 b0Var = new B2.b0(2, interfaceC1650t);
                C0700d n02 = E3.a.n0(interfaceC1650t);
                C0700d N4 = interfaceC1650t.N(interfaceC1650t2, false);
                if (C3.l.a((N0.D) d5.f5837a.f5910b.get(), d5)) {
                    d5.f5838b.c(this.f681s, this.f682t, d7.f800a, b0Var, n02, N4);
                }
            }
        }
        return o3.z.f13166a;
    }
}
