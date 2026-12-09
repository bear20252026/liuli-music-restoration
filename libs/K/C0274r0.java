package K;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N3.InterfaceC0417w;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import com.liuli.music.R;
import f1.AbstractC0703a;
import p.C1242c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1575v;
import v.C1576w;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: K.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0274r0 extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B3.e f4123o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1242c f4124p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.e f4125q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C0240f1 f4126r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ B3.a f4127s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0417w f4128t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ B3.f f4129u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0274r0(B3.e eVar, C1242c c1242c, B3.e eVar2, C0240f1 c0240f1, B3.a aVar, S3.c cVar, V.a aVar2) {
        super(2);
        this.f4123o = eVar;
        this.f4124p = c1242c;
        this.f4125q = eVar2;
        this.f4126r = c0240f1;
        this.f4127s = aVar;
        this.f4128t = cVar;
        this.f4129u = aVar2;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C1576w c1576w;
        boolean z4;
        C0372q c0372q = (C0372q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            Z.o a5 = v.a0.a(androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f), (v.X) this.f4123o.invoke(c0372q, 0));
            C1242c c1242c = this.f4124p;
            boolean i5 = c0372q.i(c1242c);
            Object N4 = c0372q.N();
            N.V v4 = C0364m.f5651a;
            if (i5 || N4 == v4) {
                N4 = new B2.b0(8, c1242c);
                c0372q.h0(N4);
            }
            Z.o a6 = androidx.compose.ui.graphics.a.a(a5, (B3.c) N4);
            C1575v a7 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, 0);
            int i6 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, a6);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            boolean z5 = c0372q.f5680a instanceof InterfaceC0348e;
            if (!z5) {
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
            C0346d.Y(c1755h, c0372q, a7);
            C1755h c1755h2 = C1756i.f17173d;
            C0346d.Y(c1755h2, c0372q, n5);
            C1755h c1755h3 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                AbstractC0703a.l(i6, c0372q, i6, c1755h3);
            }
            C1755h c1755h4 = C1756i.f17172c;
            C0346d.Y(c1755h4, c0372q, d5);
            C1576w c1576w2 = C1576w.f15717a;
            c0372q.X(-1636564008);
            B3.e eVar = this.f4125q;
            if (eVar != null) {
                String b5 = L.u.b(R.string.m3c_bottom_sheet_collapse_description, c0372q);
                String b6 = L.u.b(R.string.m3c_bottom_sheet_dismiss_description, c0372q);
                String b7 = L.u.b(R.string.m3c_bottom_sheet_expand_description, c0372q);
                HorizontalAlignElement horizontalAlignElement = new HorizontalAlignElement(Z.b.f7905A);
                C0240f1 c0240f1 = this.f4126r;
                boolean g5 = c0372q.g(c0240f1) | c0372q.g(b6);
                c1576w = c1576w2;
                B3.a aVar = this.f4127s;
                boolean g6 = g5 | c0372q.g(aVar) | c0372q.g(b7);
                InterfaceC0417w interfaceC0417w = this.f4128t;
                boolean i7 = g6 | c0372q.i(interfaceC0417w) | c0372q.g(b5);
                Object N5 = c0372q.N();
                if (i7 || N5 == v4) {
                    N5 = new C0272q0(c0240f1, b6, b7, b5, aVar, (S3.c) interfaceC0417w, 0);
                    c0372q.h0(N5);
                }
                Z.o a8 = F0.j.a(horizontalAlignElement, true, (B3.c) N5);
                InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, false);
                int i8 = c0372q.f5679P;
                InterfaceC0365m0 n6 = c0372q.n();
                Z.o d6 = Z.a.d(c0372q, a8);
                if (!z5) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q.f5678O) {
                    c0372q.m(c1761n);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(c1755h, c0372q, e5);
                C0346d.Y(c1755h2, c0372q, n6);
                if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                    AbstractC0703a.l(i8, c0372q, i8, c1755h3);
                }
                C0346d.Y(c1755h4, c0372q, d6);
                z4 = false;
                eVar.invoke(c0372q, 0);
                c0372q.q(true);
            } else {
                c1576w = c1576w2;
                z4 = false;
            }
            c0372q.q(z4);
            this.f4129u.c(c1576w, c0372q, 6);
            c0372q.q(true);
        }
        return o3.z.f13166a;
    }
}
