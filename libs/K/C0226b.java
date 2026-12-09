package K;

import N.C0346d;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.List;
import v.AbstractC1569o;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: K.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0226b extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f3866o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.e f3867p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0226b(B3.e eVar, int i5) {
        super(2);
        this.f3866o = i5;
        this.f3867p = eVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        W.i iVar;
        switch (this.f3866o) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    Z.o i5 = androidx.compose.foundation.layout.a.i(Z.l.f7932b, AbstractC0253k.f4021f).i(new HorizontalAlignElement(Z.b.f7905A));
                    InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, false);
                    int i6 = c0372q.f5679P;
                    InterfaceC0365m0 n5 = c0372q.n();
                    Z.o d5 = Z.a.d(c0372q, i5);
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
                    if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                        AbstractC0703a.l(i6, c0372q, i6, c1755h);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q, d5);
                    this.f3867p.invoke(c0372q, 0);
                    c0372q.q(true);
                }
                return o3.z.f13166a;
            case 1:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    Z.o i7 = androidx.compose.foundation.layout.a.i(new LayoutWeightElement(m4.d.n(1.0f, Float.MAX_VALUE), false), AbstractC0253k.f4023h).i(new HorizontalAlignElement(Z.b.f7920z));
                    InterfaceC1616J e6 = AbstractC1569o.e(Z.b.f7908n, false);
                    int i8 = c0372q2.f5679P;
                    InterfaceC0365m0 n6 = c0372q2.n();
                    Z.o d6 = Z.a.d(c0372q2, i7);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n2 = C1756i.f17171b;
                    if (!(c0372q2.f5680a instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q2.b0();
                    if (c0372q2.f5678O) {
                        c0372q2.m(c1761n2);
                    } else {
                        c0372q2.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q2, e6);
                    C0346d.Y(C1756i.f17173d, c0372q2, n6);
                    C1755h c1755h2 = C1756i.f17175f;
                    if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i8))) {
                        AbstractC0703a.l(i8, c0372q2, i8, c1755h2);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q2, d6);
                    this.f3867p.invoke(c0372q2, 0);
                    c0372q2.q(true);
                }
                return o3.z.f13166a;
            default:
                W.b bVar = (W.b) obj;
                List list = (List) this.f3867p.invoke(bVar, obj2);
                int size = list.size();
                for (int i9 = 0; i9 < size; i9++) {
                    Object obj3 = list.get(i9);
                    if (obj3 != null && (iVar = bVar.f7523o) != null && !iVar.b(obj3)) {
                        throw new IllegalArgumentException("item can't be saved".toString());
                    }
                }
                if (!list.isEmpty()) {
                    return new ArrayList(list);
                }
                return null;
        }
    }
}
