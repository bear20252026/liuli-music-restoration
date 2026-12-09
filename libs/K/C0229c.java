package K;

import N.C0346d;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import f1.AbstractC0703a;
import v.AbstractC1569o;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: K.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0229c extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f3873o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.e f3874p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.e f3875q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0229c(B3.e eVar, B3.e eVar2, int i5) {
        super(2);
        this.f3873o = i5;
        this.f3874p = eVar;
        this.f3875q = eVar2;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        int i5 = 1;
        o3.z zVar = o3.z.f13166a;
        B3.e eVar = this.f3874p;
        B3.e eVar2 = this.f3875q;
        switch (this.f3873o) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    Z.o i6 = androidx.compose.foundation.layout.a.i(Z.l.f7932b, AbstractC0253k.f4022g).i(new HorizontalAlignElement(eVar == null ? Z.b.f7920z : Z.b.f7905A));
                    InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, false);
                    int i7 = c0372q.f5679P;
                    InterfaceC0365m0 n5 = c0372q.n();
                    Z.o d5 = Z.a.d(c0372q, i6);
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
                    if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                        AbstractC0703a.l(i7, c0372q, i7, c1755h);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q, d5);
                    eVar2.invoke(c0372q, 0);
                    c0372q.q(true);
                }
                return zVar;
            case 1:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    c0372q2.X(1497073862);
                    if (eVar != null) {
                        eVar.invoke(c0372q2, 0);
                    }
                    c0372q2.q(false);
                    eVar2.invoke(c0372q2, 0);
                }
                return zVar;
            default:
                C0372q c0372q3 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    float f5 = AbstractC0253k.f4016a;
                    AbstractC0253k.b(V.f.b(1887135077, new C0229c(eVar, (V.a) eVar2, i5), c0372q3), c0372q3, 438);
                }
                return zVar;
        }
    }
}
