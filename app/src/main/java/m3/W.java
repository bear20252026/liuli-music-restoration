/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】主题插画预览
 * 【判断依据】界面文案 "海蓝鲸语主题插画" "暖咖小猫主题插画" "奶油小熊主题插画"
 * 【原始类名】m3.W
 */
package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import a.AbstractC0474a;
import com.liuli.music.R;
import com.liuli.music.data.UiLayout;
import e4.PlaylistImportScreen;
import f1.AbstractC0703a;
import g0.C0743u;
import k3.UiActionDispatcher;
import n3.C1158c;
import n3.C1159d;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1575v;
import w.C1597d;
import w0.InterfaceC1616J;
import w0.InterfaceC1642l;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class W implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12213n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ UiLayout f12214o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1158c f12215p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1159d f12216q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12217r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Z.c f12218s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1642l f12219t;

    public /* synthetic */ W(UiLayout uiLayout, C1158c c1158c, C1159d c1159d, k3.w0 w0Var, Z.g gVar, InterfaceC1642l interfaceC1642l, int i5) {
        this.f12213n = i5;
        this.f12214o = uiLayout;
        this.f12215p = c1158c;
        this.f12216q = c1159d;
        this.f12217r = w0Var;
        this.f12218s = gVar;
        this.f12219t = interfaceC1642l;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        switch (this.f12213n) {
            case 0:
                C0372q c0372q = (C0372q) obj2;
                int intValue = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue & 17) == 16 && c0372q.D()) {
                    c0372q.S();
                } else {
                    Z.l lVar = Z.l.f7932b;
                    Z.o d5 = androidx.compose.foundation.layout.d.d(lVar, 1.0f);
                    UiLayout uiLayout = this.f12214o;
                    float f5 = 6;
                    Z.o n5 = AbstractC0474a.n(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.a.k(d5, uiLayout.getHomePaddingDp(), f5), this.f12215p.f12764b ? 224 : 216), B.e.b(uiLayout.getBannerCornerDp()));
                    C1159d c1159d = this.f12216q;
                    Z.o D4 = e3.d.D(androidx.compose.foundation.a.b(n5, c1159d.f12768a ? c1159d.f12774g : g0.L.d(4293587967L), g0.L.f9599a), 1, C0743u.c(0.5f, c1159d.f12776i), B.e.b(uiLayout.getBannerCornerDp()));
                    c0372q.X(877432341);
                    k3.w0 w0Var = this.f12217r;
                    boolean i5 = c0372q.i(w0Var);
                    Object N4 = c0372q.N();
                    if (i5 || N4 == C0364m.f5651a) {
                        N4 = new UiActionDispatcher(19, w0Var);
                        c0372q.h0(N4);
                    }
                    c0372q.q(false);
                    Z.o F4 = e3.d.F(D4, true, (B3.a) N4);
                    Z.g gVar = Z.b.f7908n;
                    InterfaceC1616J e5 = AbstractC1569o.e(gVar, false);
                    int i6 = c0372q.f5679P;
                    InterfaceC0365m0 n6 = c0372q.n();
                    Z.o d6 = Z.a.d(c0372q, F4);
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
                    C0346d.Y(c1755h, c0372q, e5);
                    C1755h c1755h2 = C1756i.f17173d;
                    C0346d.Y(c1755h2, c0372q, n6);
                    C1755h c1755h3 = C1756i.f17175f;
                    if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                        AbstractC0703a.l(i6, c0372q, i6, c1755h3);
                    }
                    C1755h c1755h4 = C1756i.f17172c;
                    C0346d.Y(c1755h4, c0372q, d6);
                    androidx.compose.foundation.layout.b bVar = androidx.compose.foundation.layout.b.f8350a;
                    PlaylistImportScreen.e(m4.d.N(R.drawable.whale_hero_wide, c0372q), "海蓝鲸语主题插画", androidx.compose.foundation.layout.d.f8355c, this.f12218s, this.f12219t, 0.0f, null, c0372q, 432, 96);
                    Z.o j5 = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.d.d(bVar.a(lVar, gVar), 0.5f), 18);
                    C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, 0);
                    int i7 = c0372q.f5679P;
                    InterfaceC0365m0 n7 = c0372q.n();
                    Z.o d7 = Z.a.d(c0372q, j5);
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
                    C0346d.Y(c1755h, c0372q, a5);
                    C0346d.Y(c1755h2, c0372q, n7);
                    if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                        AbstractC0703a.l(i7, c0372q, i7, c1755h3);
                    }
                    C0346d.Y(c1755h4, c0372q, d7);
                    K.O1.b("海蓝鲸语\n静心听歌", null, c1159d.f12771d, E3.a.V(20), null, M0.k.f5264u, null, 0L, null, null, E3.a.V(25), 0, false, 0, 0, null, null, c0372q, 199686, 6, 130002);
                    K.O1.b("静谧海蓝主题已开启，\n听见深海温柔回响～", androidx.compose.foundation.layout.a.n(lVar, 0.0f, f5, 0.0f, 0.0f, 13), c1159d.f12772e, E3.a.V(12), null, null, null, 0L, null, null, E3.a.V(17), 0, false, 0, 0, null, null, c0372q, 3126, 6, 130032);
                    c0372q.q(true);
                    c0372q.q(true);
                }
                return o3.z.f13166a;
            case 1:
                C0372q c0372q2 = (C0372q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    Z.l lVar2 = Z.l.f7932b;
                    Z.o d8 = androidx.compose.foundation.layout.d.d(lVar2, 1.0f);
                    UiLayout uiLayout2 = this.f12214o;
                    float f6 = 6;
                    Z.o n8 = AbstractC0474a.n(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.a.k(d8, uiLayout2.getHomePaddingDp(), f6), this.f12215p.f12764b ? 224 : 216), B.e.b(uiLayout2.getBannerCornerDp()));
                    C1159d c1159d2 = this.f12216q;
                    Z.o D5 = e3.d.D(androidx.compose.foundation.a.b(n8, c1159d2.f12768a ? c1159d2.f12774g : g0.L.d(4294636520L), g0.L.f9599a), 1, C0743u.c(0.5f, c1159d2.f12776i), B.e.b(uiLayout2.getBannerCornerDp()));
                    c0372q2.X(877478357);
                    k3.w0 w0Var2 = this.f12217r;
                    boolean i8 = c0372q2.i(w0Var2);
                    Object N5 = c0372q2.N();
                    if (i8 || N5 == C0364m.f5651a) {
                        N5 = new UiActionDispatcher(20, w0Var2);
                        c0372q2.h0(N5);
                    }
                    c0372q2.q(false);
                    Z.o F5 = e3.d.F(D5, true, (B3.a) N5);
                    Z.g gVar2 = Z.b.f7908n;
                    InterfaceC1616J e6 = AbstractC1569o.e(gVar2, false);
                    int i9 = c0372q2.f5679P;
                    InterfaceC0365m0 n9 = c0372q2.n();
                    Z.o d9 = Z.a.d(c0372q2, F5);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n2 = C1756i.f17171b;
                    boolean z5 = c0372q2.f5680a instanceof InterfaceC0348e;
                    if (!z5) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q2.b0();
                    if (c0372q2.f5678O) {
                        c0372q2.m(c1761n2);
                    } else {
                        c0372q2.k0();
                    }
                    C1755h c1755h5 = C1756i.f17174e;
                    C0346d.Y(c1755h5, c0372q2, e6);
                    C1755h c1755h6 = C1756i.f17173d;
                    C0346d.Y(c1755h6, c0372q2, n9);
                    C1755h c1755h7 = C1756i.f17175f;
                    if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i9))) {
                        AbstractC0703a.l(i9, c0372q2, i9, c1755h7);
                    }
                    C1755h c1755h8 = C1756i.f17172c;
                    C0346d.Y(c1755h8, c0372q2, d9);
                    androidx.compose.foundation.layout.b bVar2 = androidx.compose.foundation.layout.b.f8350a;
                    PlaylistImportScreen.e(m4.d.N(R.drawable.ragdoll_hero_wide, c0372q2), "暖咖小猫主题插画", androidx.compose.foundation.layout.d.f8355c, this.f12218s, this.f12219t, 0.0f, null, c0372q2, 432, 96);
                    Z.o j6 = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.d.d(bVar2.a(lVar2, gVar2), 0.5f), 18);
                    C1575v a6 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q2, 0);
                    int i10 = c0372q2.f5679P;
                    InterfaceC0365m0 n10 = c0372q2.n();
                    Z.o d10 = Z.a.d(c0372q2, j6);
                    if (!z5) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q2.b0();
                    if (c0372q2.f5678O) {
                        c0372q2.m(c1761n2);
                    } else {
                        c0372q2.k0();
                    }
                    C0346d.Y(c1755h5, c0372q2, a6);
                    C0346d.Y(c1755h6, c0372q2, n10);
                    if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i10))) {
                        AbstractC0703a.l(i10, c0372q2, i10, c1755h7);
                    }
                    C0346d.Y(c1755h8, c0372q2, d10);
                    K.O1.b("暖咖小猫\n悠闲听歌", null, c1159d2.f12771d, E3.a.V(20), null, M0.k.f5264u, null, 0L, null, null, E3.a.V(25), 0, false, 0, 0, null, null, c0372q2, 199686, 6, 130002);
                    K.O1.b("暖咖手绘主题已开启，\n戴上耳机轻松一下～", androidx.compose.foundation.layout.a.n(lVar2, 0.0f, f6, 0.0f, 0.0f, 13), c1159d2.f12772e, E3.a.V(12), null, null, null, 0L, null, null, E3.a.V(17), 0, false, 0, 0, null, null, c0372q2, 3126, 6, 130032);
                    c0372q2.q(true);
                    c0372q2.q(true);
                }
                return o3.z.f13166a;
            case 2:
                C0372q c0372q3 = (C0372q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    Z.l lVar3 = Z.l.f7932b;
                    Z.o d11 = androidx.compose.foundation.layout.d.d(lVar3, 1.0f);
                    UiLayout uiLayout3 = this.f12214o;
                    Z.o n11 = AbstractC0474a.n(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.a.k(d11, uiLayout3.getHomePaddingDp(), 6), this.f12215p.f12764b ? 224 : 220), B.e.b(uiLayout3.getBannerCornerDp()));
                    C1159d c1159d3 = this.f12216q;
                    Z.o b5 = androidx.compose.foundation.a.b(n11, c1159d3.f12768a ? c1159d3.f12774g : g0.L.d(4294965998L), g0.L.f9599a);
                    c0372q3.X(877520787);
                    k3.w0 w0Var3 = this.f12217r;
                    boolean i11 = c0372q3.i(w0Var3);
                    Object N6 = c0372q3.N();
                    if (i11 || N6 == C0364m.f5651a) {
                        N6 = new UiActionDispatcher(21, w0Var3);
                        c0372q3.h0(N6);
                    }
                    c0372q3.q(false);
                    Z.o F6 = e3.d.F(b5, true, (B3.a) N6);
                    Z.g gVar3 = Z.b.f7908n;
                    InterfaceC1616J e7 = AbstractC1569o.e(gVar3, false);
                    int i12 = c0372q3.f5679P;
                    InterfaceC0365m0 n12 = c0372q3.n();
                    Z.o d12 = Z.a.d(c0372q3, F6);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n3 = C1756i.f17171b;
                    boolean z6 = c0372q3.f5680a instanceof InterfaceC0348e;
                    if (!z6) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q3.b0();
                    if (c0372q3.f5678O) {
                        c0372q3.m(c1761n3);
                    } else {
                        c0372q3.k0();
                    }
                    C1755h c1755h9 = C1756i.f17174e;
                    C0346d.Y(c1755h9, c0372q3, e7);
                    C1755h c1755h10 = C1756i.f17173d;
                    C0346d.Y(c1755h10, c0372q3, n12);
                    C1755h c1755h11 = C1756i.f17175f;
                    if (c0372q3.f5678O || !C3.l.a(c0372q3.N(), Integer.valueOf(i12))) {
                        AbstractC0703a.l(i12, c0372q3, i12, c1755h11);
                    }
                    C1755h c1755h12 = C1756i.f17172c;
                    C0346d.Y(c1755h12, c0372q3, d12);
                    androidx.compose.foundation.layout.b bVar3 = androidx.compose.foundation.layout.b.f8350a;
                    PlaylistImportScreen.e(m4.d.N(R.drawable.rilakkuma_hero_wide, c0372q3), "奶油小熊主题插画", androidx.compose.foundation.layout.d.f8355c, this.f12218s, this.f12219t, 0.0f, null, c0372q3, 432, 96);
                    Z.o j7 = androidx.compose.foundation.layout.a.j(bVar3.a(lVar3, gVar3), 18);
                    C1575v a7 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q3, 0);
                    int i13 = c0372q3.f5679P;
                    InterfaceC0365m0 n13 = c0372q3.n();
                    Z.o d13 = Z.a.d(c0372q3, j7);
                    if (!z6) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q3.b0();
                    if (c0372q3.f5678O) {
                        c0372q3.m(c1761n3);
                    } else {
                        c0372q3.k0();
                    }
                    C0346d.Y(c1755h9, c0372q3, a7);
                    C0346d.Y(c1755h10, c0372q3, n13);
                    if (c0372q3.f5678O || !C3.l.a(c0372q3.N(), Integer.valueOf(i13))) {
                        AbstractC0703a.l(i13, c0372q3, i13, c1755h11);
                    }
                    C0346d.Y(c1755h12, c0372q3, d13);
                    K.O1.b("和奶油小熊一起听歌", null, c1159d3.f12771d, E3.a.V(20), null, M0.k.f5264u, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q3, 199686, 0, 131026);
                    K.O1.b("奶油色主题已开启，软软地放空一下。", androidx.compose.foundation.layout.a.n(lVar3, 0.0f, 4, 0.0f, 0.0f, 13), c1159d3.f12772e, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q3, 3126, 0, 131056);
                    c0372q3.q(true);
                    c0372q3.q(true);
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q4 = (C0372q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c0372q4.D()) {
                    c0372q4.S();
                } else {
                    Z.l lVar4 = Z.l.f7932b;
                    Z.o d14 = androidx.compose.foundation.layout.d.d(lVar4, 1.0f);
                    UiLayout uiLayout4 = this.f12214o;
                    float f7 = 6;
                    Z.o n14 = AbstractC0474a.n(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.a.k(d14, uiLayout4.getHomePaddingDp(), f7), this.f12215p.f12764b ? 224 : 216), B.e.b(uiLayout4.getBannerCornerDp()));
                    C1159d c1159d4 = this.f12216q;
                    Z.o D6 = e3.d.D(androidx.compose.foundation.a.b(n14, c1159d4.f12768a ? c1159d4.f12774g : g0.L.d(4294112504L), g0.L.f9599a), 1, C0743u.c(0.5f, c1159d4.f12776i), B.e.b(uiLayout4.getBannerCornerDp()));
                    c0372q4.X(877564533);
                    k3.w0 w0Var4 = this.f12217r;
                    boolean i14 = c0372q4.i(w0Var4);
                    Object N7 = c0372q4.N();
                    if (i14 || N7 == C0364m.f5651a) {
                        N7 = new UiActionDispatcher(22, w0Var4);
                        c0372q4.h0(N7);
                    }
                    c0372q4.q(false);
                    Z.o F7 = e3.d.F(D6, true, (B3.a) N7);
                    Z.g gVar4 = Z.b.f7908n;
                    InterfaceC1616J e8 = AbstractC1569o.e(gVar4, false);
                    int i15 = c0372q4.f5679P;
                    InterfaceC0365m0 n15 = c0372q4.n();
                    Z.o d15 = Z.a.d(c0372q4, F7);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n4 = C1756i.f17171b;
                    boolean z7 = c0372q4.f5680a instanceof InterfaceC0348e;
                    if (!z7) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q4.b0();
                    if (c0372q4.f5678O) {
                        c0372q4.m(c1761n4);
                    } else {
                        c0372q4.k0();
                    }
                    C1755h c1755h13 = C1756i.f17174e;
                    C0346d.Y(c1755h13, c0372q4, e8);
                    C1755h c1755h14 = C1756i.f17173d;
                    C0346d.Y(c1755h14, c0372q4, n15);
                    C1755h c1755h15 = C1756i.f17175f;
                    if (c0372q4.f5678O || !C3.l.a(c0372q4.N(), Integer.valueOf(i15))) {
                        AbstractC0703a.l(i15, c0372q4, i15, c1755h15);
                    }
                    C1755h c1755h16 = C1756i.f17172c;
                    C0346d.Y(c1755h16, c0372q4, d15);
                    androidx.compose.foundation.layout.b bVar4 = androidx.compose.foundation.layout.b.f8350a;
                    PlaylistImportScreen.e(m4.d.N(R.drawable.badcat_hero_wide, c0372q4), "灰白涂鸦猫主题插画", androidx.compose.foundation.layout.d.f8355c, this.f12218s, this.f12219t, 0.0f, null, c0372q4, 432, 96);
                    Z.o j8 = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.d.d(bVar4.a(lVar4, gVar4), 0.52f), 18);
                    C1575v a8 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q4, 0);
                    int i16 = c0372q4.f5679P;
                    InterfaceC0365m0 n16 = c0372q4.n();
                    Z.o d16 = Z.a.d(c0372q4, j8);
                    if (!z7) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q4.b0();
                    if (c0372q4.f5678O) {
                        c0372q4.m(c1761n4);
                    } else {
                        c0372q4.k0();
                    }
                    C0346d.Y(c1755h13, c0372q4, a8);
                    C0346d.Y(c1755h14, c0372q4, n16);
                    if (c0372q4.f5678O || !C3.l.a(c0372q4.N(), Integer.valueOf(i16))) {
                        AbstractC0703a.l(i16, c0372q4, i16, c1755h15);
                    }
                    C0346d.Y(c1755h16, c0372q4, d16);
                    K.O1.b("涂鸦小猫\n一起听歌", null, c1159d4.f12771d, E3.a.V(20), null, M0.k.f5264u, null, 0L, null, null, E3.a.V(25), 0, false, 0, 0, null, null, c0372q4, 199686, 6, 130002);
                    K.O1.b("灰白涂鸦主题已开启，\n今天也要轻松听歌～", androidx.compose.foundation.layout.a.n(lVar4, 0.0f, f7, 0.0f, 0.0f, 13), c1159d4.f12772e, E3.a.V(12), null, null, null, 0L, null, null, E3.a.V(17), 0, false, 0, 0, null, null, c0372q4, 3126, 6, 130032);
                    c0372q4.q(true);
                    c0372q4.q(true);
                }
                return o3.z.f13166a;
        }
    }
}
