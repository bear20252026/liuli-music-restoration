package m3;

import N.C0346d;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import a.AbstractC0474a;
import e4.AbstractC0691c;
import f1.AbstractC0703a;
import l0.AbstractC0944b;
import n3.C1159d;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1573t;
import v.C1575v;
import w0.C1619M;
import w0.C1641k;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: m3.z1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1139z1 implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12651n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f12652o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1159d f12653p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f12654q;

    public C1139z1(int i5, String str, C1159d c1159d, String str2) {
        this.f12651n = i5;
        this.f12652o = str;
        this.f12653p = c1159d;
        this.f12654q = str2;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C0372q c0372q = (C0372q) obj2;
        int intValue = ((Number) obj3).intValue();
        C3.l.f((v.r) obj, "$this$GlassBox");
        if ((intValue & 17) == 16 && c0372q.D()) {
            c0372q.S();
        } else {
            Z.l lVar = Z.l.f7932b;
            Z.o l5 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.f8355c, 14, 0.0f, 2);
            v.Q a5 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q, 48);
            int i5 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, l5);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            boolean z4 = c0372q.f5680a instanceof InterfaceC0348e;
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C1755h c1755h = C1756i.f17174e;
            C0346d.Y(c1755h, c0372q, a5);
            C1755h c1755h2 = C1756i.f17173d;
            C0346d.Y(c1755h2, c0372q, n5);
            C1755h c1755h3 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i5))) {
                AbstractC0703a.l(i5, c0372q, i5, c1755h3);
            }
            C1755h c1755h4 = C1756i.f17172c;
            C0346d.Y(c1755h4, c0372q, d5);
            AbstractC0944b N4 = m4.d.N(this.f12651n, c0372q);
            C1619M c1619m = C1641k.f16074a;
            Z.o n6 = AbstractC0474a.n(androidx.compose.foundation.layout.d.k(lVar, 40), B.e.b(12));
            String str = this.f12652o;
            AbstractC0691c.e(N4, str, n6, null, c1619m, 0.0f, null, c0372q, 24576, 104);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.n(lVar, 10));
            C1575v a6 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, 0);
            int i6 = c0372q.f5679P;
            InterfaceC0365m0 n7 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q, lVar);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q, a6);
            C0346d.Y(c1755h2, c0372q, n7);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                AbstractC0703a.l(i6, c0372q, i6, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d6);
            C1159d c1159d = this.f12653p;
            K.O1.b(str, null, c1159d.f12771d, E3.a.V(14), null, M0.k.f5263t, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 199680, 0, 131026);
            K.O1.b(this.f12654q, null, c1159d.f12773f, E3.a.V(11), null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q, 3072, 3120, 120818);
            c0372q.q(true);
            c0372q.q(true);
        }
        return o3.z.f13166a;
    }
}
