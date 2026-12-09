package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import a.AbstractC0474a;
import f1.AbstractC0703a;
import g0.C0743u;
import m0.AbstractC1017F;
import m0.C1024d;
import m0.C1025e;
import n3.C1159d;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import w.C1597d;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: m3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1084h implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12407n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1159d f12408o;

    public /* synthetic */ C1084h(C1159d c1159d, int i5) {
        this.f12407n = i5;
        this.f12408o = c1159d;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C1025e c1025e;
        boolean z4;
        Z.l lVar = Z.l.f7932b;
        o3.z zVar = o3.z.f13166a;
        C1159d c1159d = this.f12408o;
        switch (this.f12407n) {
            case 0:
                C0372q c0372q = (C0372q) obj2;
                int intValue = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue & 17) == 16 && c0372q.D()) {
                    c0372q.S();
                } else {
                    K.O1.b("精选一键主题", androidx.compose.foundation.layout.a.k(lVar, 6, 2), c1159d.f12769b, E3.a.V(14), null, M0.k.f5264u, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 199734, 0, 131024);
                }
                return zVar;
            case 1:
                C0372q c0372q2 = (C0372q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    K.O1.b("常用快捷修改", androidx.compose.foundation.layout.a.k(lVar, 6, 2), c1159d.f12769b, E3.a.V(14), null, M0.k.f5264u, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q2, 199734, 0, 131024);
                }
                return zVar;
            case 2:
                C0372q c0372q3 = (C0372q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                C3.l.f((v.r) obj, "$this$GlassBox");
                if ((intValue3 & 17) == 16 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    Z.o l5 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.f8355c, 16, 0.0f, 2);
                    v.Q a5 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q3, 48);
                    int i5 = c0372q3.f5679P;
                    InterfaceC0365m0 n5 = c0372q3.n();
                    Z.o d5 = Z.a.d(c0372q3, l5);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n = C1756i.f17171b;
                    if (!(c0372q3.f5680a instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q3.b0();
                    if (c0372q3.f5678O) {
                        c0372q3.m(c1761n);
                    } else {
                        c0372q3.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q3, a5);
                    C0346d.Y(C1756i.f17173d, c0372q3, n5);
                    C1755h c1755h = C1756i.f17175f;
                    if (c0372q3.f5678O || !C3.l.a(c0372q3.N(), Integer.valueOf(i5))) {
                        AbstractC0703a.l(i5, c0372q3, i5, c1755h);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q3, d5);
                    K.L.a(q0.c.K(), null, androidx.compose.foundation.layout.d.k(lVar, 18), c1159d.f12773f, c0372q3, 432, 0);
                    AbstractC1557c.b(c0372q3, androidx.compose.foundation.layout.d.n(lVar, 8));
                    K.O1.b("搜索", null, c1159d.f12773f, E3.a.V(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q3, 3078, 0, 131058);
                    c0372q3.q(true);
                }
                return zVar;
            case 3:
                v.r rVar = (v.r) obj;
                C0372q c0372q4 = (C0372q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                C3.l.f(rVar, "$this$GlassBox");
                if ((6 & intValue4) == 0) {
                    intValue4 |= c0372q4.g(rVar) ? 4 : 2;
                }
                if ((intValue4 & 19) == 18 && c0372q4.D()) {
                    c0372q4.S();
                } else {
                    K.L.a(android.support.v4.media.session.b.w(), "刷新", androidx.compose.foundation.layout.d.k(rVar.a(lVar, Z.b.f7912r), 20), c1159d.f12769b, c0372q4, 48, 0);
                }
                return zVar;
            case 4:
                C0372q c0372q5 = (C0372q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                C3.l.f((v.r) obj, "$this$GlassBox");
                if ((intValue5 & 17) == 16 && c0372q5.D()) {
                    c0372q5.S();
                } else {
                    Z.o l6 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.f8355c, 14, 0.0f, 2);
                    v.Q a6 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q5, 48);
                    int i6 = c0372q5.f5679P;
                    InterfaceC0365m0 n6 = c0372q5.n();
                    Z.o d6 = Z.a.d(c0372q5, l6);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n2 = C1756i.f17171b;
                    boolean z5 = c0372q5.f5680a instanceof InterfaceC0348e;
                    if (!z5) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q5.b0();
                    if (c0372q5.f5678O) {
                        c0372q5.m(c1761n2);
                    } else {
                        c0372q5.k0();
                    }
                    C1755h c1755h2 = C1756i.f17174e;
                    C0346d.Y(c1755h2, c0372q5, a6);
                    C1755h c1755h3 = C1756i.f17173d;
                    C0346d.Y(c1755h3, c0372q5, n6);
                    C1755h c1755h4 = C1756i.f17175f;
                    if (c0372q5.f5678O || !C3.l.a(c0372q5.N(), Integer.valueOf(i6))) {
                        AbstractC0703a.l(i6, c0372q5, i6, c1755h4);
                    }
                    C1755h c1755h5 = C1756i.f17172c;
                    C0346d.Y(c1755h5, c0372q5, d6);
                    K.L.a(q0.c.K(), null, androidx.compose.foundation.layout.d.k(lVar, 19), c1159d.f12769b, c0372q5, 432, 0);
                    float f5 = 8;
                    AbstractC1557c.b(c0372q5, androidx.compose.foundation.layout.d.n(lVar, f5));
                    K.O1.b("搜索歌曲、歌手（多平台 + B站/咪咕/5sing/千千）", v.S.a(1.0f), c1159d.f12773f, E3.a.V(13), null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q5, 3078, 3120, 120816);
                    Z.o n7 = AbstractC0474a.n(lVar, B.e.a());
                    long j5 = c1159d.f12769b;
                    Z.o k5 = androidx.compose.foundation.layout.a.k(e3.d.D(androidx.compose.foundation.a.b(n7, C0743u.c(0.16f, j5), g0.L.f9599a), (float) 0.6d, C0743u.c(0.45f, j5), B.e.a()), f5, 2);
                    InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, false);
                    int i7 = c0372q5.f5679P;
                    InterfaceC0365m0 n8 = c0372q5.n();
                    Z.o d7 = Z.a.d(c0372q5, k5);
                    if (!z5) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q5.b0();
                    if (c0372q5.f5678O) {
                        c0372q5.m(c1761n2);
                    } else {
                        c0372q5.k0();
                    }
                    C0346d.Y(c1755h2, c0372q5, e5);
                    C0346d.Y(c1755h3, c0372q5, n8);
                    if (c0372q5.f5678O || !C3.l.a(c0372q5.N(), Integer.valueOf(i7))) {
                        AbstractC0703a.l(i7, c0372q5, i7, c1755h4);
                    }
                    C0346d.Y(c1755h5, c0372q5, d7);
                    K.O1.b("多源", null, c1159d.f12769b, E3.a.V(10), null, M0.k.f5263t, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q5, 199686, 0, 131026);
                    c0372q5.q(true);
                    c0372q5.q(true);
                }
                return zVar;
            case AbstractC1557c.f15657f /* 5 */:
                C0372q c0372q6 = (C0372q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                C3.l.f((v.S) obj, "$this$TextButton");
                if ((intValue6 & 17) == 16 && c0372q6.D()) {
                    c0372q6.S();
                } else {
                    K.O1.b("取消", null, c1159d.f12772e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q6, 6, 0, 131066);
                }
                return zVar;
            case AbstractC1557c.f15655d /* 6 */:
                C0372q c0372q7 = (C0372q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                C3.l.f((v.S) obj, "$this$TextButton");
                if ((intValue7 & 17) == 16 && c0372q7.D()) {
                    c0372q7.S();
                } else {
                    K.O1.b("保存", null, c1159d.f12769b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q7, 6, 0, 131066);
                }
                return zVar;
            case 7:
                C0372q c0372q8 = (C0372q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                C3.l.f((v.S) obj, "$this$TextButton");
                if ((intValue8 & 17) == 16 && c0372q8.D()) {
                    c0372q8.S();
                } else {
                    K.O1.b("取消", null, c1159d.f12772e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q8, 6, 0, 131066);
                }
                return zVar;
            case 8:
                C0372q c0372q9 = (C0372q) obj2;
                int intValue9 = ((Number) obj3).intValue();
                C3.l.f((v.S) obj, "$this$TextButton");
                if ((intValue9 & 17) == 16 && c0372q9.D()) {
                    c0372q9.S();
                } else {
                    K.O1.b("保存", null, c1159d.f12769b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q9, 6, 0, 131066);
                }
                return zVar;
            case AbstractC1557c.f15654c /* 9 */:
                C0372q c0372q10 = (C0372q) obj2;
                int intValue10 = ((Number) obj3).intValue();
                C3.l.f((v.S) obj, "$this$TextButton");
                if ((intValue10 & 17) == 16 && c0372q10.D()) {
                    c0372q10.S();
                } else {
                    K.O1.b("取消", null, c1159d.f12772e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q10, 6, 0, 131066);
                }
                return zVar;
            case AbstractC1557c.f15656e /* 10 */:
                C0372q c0372q11 = (C0372q) obj2;
                int intValue11 = ((Number) obj3).intValue();
                C3.l.f((v.r) obj, "$this$GlassBox");
                if ((intValue11 & 17) == 16 && c0372q11.D()) {
                    c0372q11.S();
                } else {
                    Z.o j6 = androidx.compose.foundation.layout.a.j(lVar, 18);
                    v.Q a7 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q11, 48);
                    int i8 = c0372q11.f5679P;
                    InterfaceC0365m0 n9 = c0372q11.n();
                    Z.o d8 = Z.a.d(c0372q11, j6);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n3 = C1756i.f17171b;
                    if (!(c0372q11.f5680a instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q11.b0();
                    if (c0372q11.f5678O) {
                        c0372q11.m(c1761n3);
                    } else {
                        c0372q11.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q11, a7);
                    C0346d.Y(C1756i.f17173d, c0372q11, n9);
                    C1755h c1755h6 = C1756i.f17175f;
                    if (c0372q11.f5678O || !C3.l.a(c0372q11.N(), Integer.valueOf(i8))) {
                        AbstractC0703a.l(i8, c0372q11, i8, c1755h6);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q11, d8);
                    K.L.a(m4.l.r(), null, null, c1159d.f12769b, c0372q11, 48, 4);
                    AbstractC1557c.b(c0372q11, androidx.compose.foundation.layout.d.n(lVar, 10));
                    K.O1.b("新建一个收藏夹，或从其它平台导入歌单", null, c1159d.f12772e, E3.a.V(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q11, 3078, 0, 131058);
                    c0372q11.q(true);
                }
                return zVar;
            case 11:
                C0372q c0372q12 = (C0372q) obj2;
                int intValue12 = ((Number) obj3).intValue();
                C3.l.f((v.S) obj, "$this$TextButton");
                if ((intValue12 & 17) == 16 && c0372q12.D()) {
                    c0372q12.S();
                } else {
                    K.O1.b("创建", null, c1159d.f12769b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q12, 6, 0, 131066);
                }
                return zVar;
            case 12:
                C0372q c0372q13 = (C0372q) obj2;
                int intValue13 = ((Number) obj3).intValue();
                C3.l.f((v.S) obj, "$this$TextButton");
                if ((intValue13 & 17) == 16 && c0372q13.D()) {
                    c0372q13.S();
                } else {
                    K.O1.b("取消", null, c1159d.f12772e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q13, 6, 0, 131066);
                }
                return zVar;
            case 13:
                C0372q c0372q14 = (C0372q) obj2;
                int intValue14 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue14 & 17) == 16 && c0372q14.D()) {
                    c0372q14.S();
                } else {
                    Z.o k6 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.d.d(lVar, 1.0f), 16, 10);
                    v.Q a8 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q14, 48);
                    int i9 = c0372q14.f5679P;
                    InterfaceC0365m0 n10 = c0372q14.n();
                    Z.o d9 = Z.a.d(c0372q14, k6);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n4 = C1756i.f17171b;
                    if (!(c0372q14.f5680a instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q14.b0();
                    if (c0372q14.f5678O) {
                        c0372q14.m(c1761n4);
                    } else {
                        c0372q14.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q14, a8);
                    C0346d.Y(C1756i.f17173d, c0372q14, n10);
                    C1755h c1755h7 = C1756i.f17175f;
                    if (c0372q14.f5678O || !C3.l.a(c0372q14.N(), Integer.valueOf(i9))) {
                        AbstractC0703a.l(i9, c0372q14, i9, c1755h7);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q14, d9);
                    K.O1.b("搜索历史", v.S.a(1.0f), c1159d.f12771d, E3.a.V(16), null, M0.k.f5264u, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q14, 199686, 0, 131024);
                    C1025e c1025e2 = J2.a.f3368c;
                    if (c1025e2 != null) {
                        c1025e = c1025e2;
                    } else {
                        C1024d c1024d = new C1024d("Rounded.DeleteOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i10 = AbstractC1017F.f11676a;
                        g0.U u4 = new g0.U(C0743u.f9682b);
                        L1.c b5 = B1.s.b(6.0f, 19.0f);
                        b5.l(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        b5.o(8.0f);
                        b5.l(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        b5.p(18.0f, 9.0f);
                        b5.l(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        b5.p(8.0f, 7.0f);
                        b5.l(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        b5.w(10.0f);
                        b5.j();
                        b5.r(9.0f, 9.0f);
                        b5.o(6.0f);
                        b5.l(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        b5.w(8.0f);
                        b5.l(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                        b5.p(9.0f, 19.0f);
                        b5.l(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        b5.w(-8.0f);
                        b5.l(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                        b5.j();
                        b5.r(15.5f, 4.0f);
                        b5.q(-0.71f, -0.71f);
                        b5.l(-0.18f, -0.18f, -0.44f, -0.29f, -0.7f, -0.29f);
                        b5.p(9.91f, 3.0f);
                        b5.l(-0.26f, 0.0f, -0.52f, 0.11f, -0.7f, 0.29f);
                        b5.p(8.5f, 4.0f);
                        b5.p(6.0f, 4.0f);
                        b5.l(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        b5.t(0.45f, 1.0f, 1.0f, 1.0f);
                        b5.o(12.0f);
                        b5.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        b5.t(-0.45f, -1.0f, -1.0f, -1.0f);
                        b5.o(-2.5f);
                        b5.j();
                        C1024d.a(c1024d, b5.f4874n, u4);
                        C1025e b6 = c1024d.b();
                        J2.a.f3368c = b6;
                        c1025e = b6;
                    }
                    Z.o k7 = androidx.compose.foundation.layout.d.k(lVar, 20);
                    c0372q14.X(-1776773425);
                    Object N4 = c0372q14.N();
                    if (N4 == C0364m.f5651a) {
                        z4 = true;
                        N4 = new C1104n1(1);
                        c0372q14.h0(N4);
                    } else {
                        z4 = true;
                    }
                    c0372q14.q(false);
                    K.L.a(c1025e, "清空", e3.d.F(k7, z4, (B3.a) N4), c1159d.f12773f, c0372q14, 48, 0);
                    c0372q14.q(true);
                }
                return zVar;
            default:
                C0372q c0372q15 = (C0372q) obj2;
                int intValue15 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue15 & 17) == 16 && c0372q15.D()) {
                    c0372q15.S();
                } else {
                    K.O1.b("热搜榜", androidx.compose.foundation.layout.a.n(Z.l.f7932b, 16, 18, 0.0f, 8, 4), c1159d.f12771d, E3.a.V(16), null, M0.k.f5264u, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q15, 199734, 0, 131024);
                }
                return zVar;
        }
    }
}
