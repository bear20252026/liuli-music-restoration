package C2;

import B2.C0049m;
import B2.C0055t;
import K.I0;
import N.C0346d;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import f1.AbstractC0703a;
import p.C1245d0;
import r.C1368b;
import s.C0;
import s.F0;
import v.AbstractC1569o;
import v.L;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;
import z0.AbstractC1819g0;
import z0.C1842s;
import z0.W;

/* loaded from: classes.dex */
public final class z extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1266o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f1267p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f1268q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f1269r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(Object obj, Object obj2, Object obj3, int i5) {
        super(2);
        this.f1266o = i5;
        this.f1267p = obj;
        this.f1268q = obj2;
        this.f1269r = obj3;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        o3.z zVar = o3.z.f13166a;
        Object obj3 = this.f1269r;
        Object obj4 = this.f1268q;
        Object obj5 = this.f1267p;
        switch (this.f1266o) {
            case 0:
                float floatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                AbstractC0419y.s((InterfaceC0417w) obj5, null, null, new y(floatValue, (C1245d0) obj4, (C0049m) obj3, null), 3);
                return zVar;
            case 1:
                C0372q c0372q = (C0372q) obj;
                if ((3 & ((Number) obj2).intValue()) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    Z.o c5 = androidx.compose.ui.layout.a.c(Z.l.f7932b, "Container");
                    L.F f5 = new L.F(0, 0, InterfaceC0341a0.class, (InterfaceC0341a0) obj5, "value", "getValue()Ljava/lang/Object;");
                    float f6 = I0.f3608a;
                    Z.o c6 = androidx.compose.ui.draw.a.c(c5, new C0055t(f5, 11, (L) obj4));
                    InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, true);
                    int i5 = c0372q.f5679P;
                    InterfaceC0365m0 n5 = c0372q.n();
                    Z.o d5 = Z.a.d(c0372q, c6);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n = C1756i.f17171b;
                    if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q.b0();
                    if (c0372q.f5678O) {
                        c0372q.m(c1761n);
                    } else {
                        c0372q.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q, e5);
                    C0346d.Y(C1756i.f17173d, c0372q, n5);
                    C1755h c1755h = C1756i.f17175f;
                    if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i5))) {
                        AbstractC0703a.l(i5, c0372q, i5, c1755h);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q, d5);
                    ((B3.e) obj3).invoke(c0372q, 0);
                    c0372q.q(true);
                }
                return zVar;
            case 2:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    C1368b c1368b = (C1368b) obj5;
                    r.o.a(c1368b, (Z.o) obj4, V.f.b(1156688164, new C.I0((C0055t) ((B3.c) obj3), 6, c1368b), c0372q2), c0372q2, 384);
                }
                return zVar;
            case 3:
                float floatValue2 = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                C3.t tVar = (C3.t) obj5;
                F0 f02 = (F0) obj4;
                long g5 = f02.g(f02.c(floatValue2 - tVar.f1298n));
                F0 f03 = ((C0) obj3).f14232a;
                tVar.f1298n += f02.c(f02.f(F0.a(f03, f03.f14261h, g5, 1)));
                return zVar;
            default:
                C0372q c0372q3 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    AbstractC1819g0.a((C1842s) obj5, (W) obj4, (B3.e) obj3, c0372q3, 0);
                }
                return zVar;
        }
    }
}
