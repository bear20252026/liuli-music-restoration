/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】个人页背景设置（相册选图、双图渐变）
 * 【判断依据】界面文案 "点头像从相册选择" "竖屏全屏双图背景（滑动渐变切换）" "歌曲"
 * 【重命名】m3.C1115r1 → m3.BackgroundSettingsSection（语义推断，非原始命名）
 */
package m3;

import N.C0346d;
import N.C0351f0;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N3.InterfaceC0417w;
import a.AbstractC0474a;
import androidx.compose.foundation.layout.FillElement;
import com.liuli.music.data.CacheSizes;
import com.liuli.music.data.UserPlaylist;
import com.liuli.music.data.VisualAssets;
import e.C0654g;
import e1.AvatarComponents;
import e4.PlaylistImportScreen;
import f1.AbstractC0703a;
import l0.AbstractC0944b;
import l3.CookieAddAction;
import l3.C0959a0;
import n3.C1159d;
import p3.AbstractC1307o;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1561g;
import v.C1575v;
import w0.C1619M;
import w0.C1641k;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: m3.r1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BackgroundSettingsSection implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12528n = 1;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12529o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f12530p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f12531q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C1159d f12532r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f12533s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f12534t;

    public BackgroundSettingsSection(B3.a aVar, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, InterfaceC0341a0 interfaceC0341a03, InterfaceC0341a0 interfaceC0341a04, C1159d c1159d) {
        this.f12533s = aVar;
        this.f12529o = interfaceC0341a0;
        this.f12530p = interfaceC0341a02;
        this.f12531q = interfaceC0341a03;
        this.f12534t = interfaceC0341a04;
        this.f12532r = c1159d;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f12528n) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    c0372q.X(260579999);
                    boolean g5 = c0372q.g((String) this.f12533s) | c0372q.i((UserPlaylist) this.f12534t);
                    Object N4 = c0372q.N();
                    if (g5 || N4 == C0364m.f5651a) {
                        N4 = new CookieAddAction((String) this.f12533s, this.f12529o, (UserPlaylist) this.f12534t, (InterfaceC0341a0) this.f12530p, (InterfaceC0341a0) this.f12531q, 2);
                        c0372q.h0(N4);
                    }
                    c0372q.q(false);
                    K.P.e((B3.a) N4, null, false, null, null, null, null, null, null, V.f.b(86712606, new C1084h(this.f12532r, 6), c0372q), c0372q, 805306368, 510);
                }
                return o3.z.f13166a;
            case 1:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    c0372q2.X(849522069);
                    boolean g6 = c0372q2.g((B3.a) this.f12533s);
                    Object N5 = c0372q2.N();
                    if (g6 || N5 == C0364m.f5651a) {
                        N5 = new CookieAddAction((B3.a) this.f12533s, this.f12529o, (InterfaceC0341a0) this.f12530p, (InterfaceC0341a0) this.f12531q, (InterfaceC0341a0) this.f12534t, 3);
                        c0372q2.h0(N5);
                    }
                    c0372q2.q(false);
                    K.P.e((B3.a) N5, null, false, null, null, null, null, null, null, V.f.b(-154136089, new C1084h(this.f12532r, 8), c0372q2), c0372q2, 805306368, 510);
                }
                return o3.z.f13166a;
            case 2:
                C0372q c0372q3 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    float f5 = 10;
                    C1561g g7 = AbstractC1564j.g(f5);
                    Z.l lVar = Z.l.f7932b;
                    C1575v a5 = AbstractC1573t.a(g7, Z.b.f7920z, c0372q3, 6);
                    int i5 = c0372q3.f5679P;
                    InterfaceC0365m0 n5 = c0372q3.n();
                    Z.o d5 = Z.a.d(c0372q3, lVar);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n = C1756i.f17171b;
                    boolean z4 = c0372q3.f5680a instanceof InterfaceC0348e;
                    if (!z4) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q3.b0();
                    if (c0372q3.f5678O) {
                        c0372q3.m(c1761n);
                    } else {
                        c0372q3.k0();
                    }
                    C1755h c1755h = C1756i.f17174e;
                    C0346d.Y(c1755h, c0372q3, a5);
                    C1755h c1755h2 = C1756i.f17173d;
                    C0346d.Y(c1755h2, c0372q3, n5);
                    C1755h c1755h3 = C1756i.f17175f;
                    if (c0372q3.f5678O || !C3.l.a(c0372q3.N(), Integer.valueOf(i5))) {
                        AbstractC0703a.l(i5, c0372q3, i5, c1755h3);
                    }
                    C1755h c1755h4 = C1756i.f17172c;
                    C0346d.Y(c1755h4, c0372q3, d5);
                    v.Q a6 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q3, 48);
                    int i6 = c0372q3.f5679P;
                    InterfaceC0365m0 n6 = c0372q3.n();
                    Z.o d6 = Z.a.d(c0372q3, lVar);
                    if (!z4) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q3.b0();
                    if (c0372q3.f5678O) {
                        c0372q3.m(c1761n);
                    } else {
                        c0372q3.k0();
                    }
                    C0346d.Y(c1755h, c0372q3, a6);
                    C0346d.Y(c1755h2, c0372q3, n6);
                    if (c0372q3.f5678O || !C3.l.a(c0372q3.N(), Integer.valueOf(i6))) {
                        AbstractC0703a.l(i6, c0372q3, i6, c1755h3);
                    }
                    C0346d.Y(c1755h4, c0372q3, d6);
                    c0372q3.X(360201262);
                    C0654g c0654g = (C0654g) this.f12533s;
                    boolean i7 = c0372q3.i(c0654g);
                    Object N6 = c0372q3.N();
                    N.V v4 = C0364m.f5651a;
                    if (i7 || N6 == v4) {
                        N6 = new L2.j(9, c0654g);
                        c0372q3.h0(N6);
                    }
                    c0372q3.q(false);
                    Z.o F4 = e3.d.F(lVar, true, (B3.a) N6);
                    InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, false);
                    int i8 = c0372q3.f5679P;
                    InterfaceC0365m0 n7 = c0372q3.n();
                    Z.o d7 = Z.a.d(c0372q3, F4);
                    if (!z4) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q3.b0();
                    if (c0372q3.f5678O) {
                        c0372q3.m(c1761n);
                    } else {
                        c0372q3.k0();
                    }
                    C0346d.Y(c1755h, c0372q3, e5);
                    C0346d.Y(c1755h2, c0372q3, n7);
                    if (c0372q3.f5678O || !C3.l.a(c0372q3.N(), Integer.valueOf(i8))) {
                        AbstractC0703a.l(i8, c0372q3, i8, c1755h3);
                    }
                    C0346d.Y(c1755h4, c0372q3, d7);
                    AvatarComponents.a((String) this.f12529o.getValue(), 64, c0372q3, 48);
                    c0372q3.q(true);
                    AbstractC1557c.b(c0372q3, androidx.compose.foundation.layout.d.n(lVar, 12));
                    C1159d c1159d = this.f12532r;
                    K.O1.b("点头像从相册选择", null, c1159d.f12773f, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q3, 3078, 0, 131058);
                    c0372q3.q(true);
                    InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) this.f12530p;
                    String str = (String) interfaceC0341a0.getValue();
                    c0372q3.X(2034611177);
                    Object N7 = c0372q3.N();
                    if (N7 == v4) {
                        N7 = new l3.I(8, interfaceC0341a0);
                        c0372q3.h0(N7);
                    }
                    c0372q3.q(false);
                    K.I0.a(str, (B3.c) N7, null, false, false, null, H.f12000d, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, null, l3.w0.z(c0372q3), c0372q3, 1572912, 12582912, 0, 4063164);
                    InterfaceC0341a0 interfaceC0341a02 = (InterfaceC0341a0) this.f12531q;
                    String str2 = (String) interfaceC0341a02.getValue();
                    c0372q3.X(2034615529);
                    Object N8 = c0372q3.N();
                    if (N8 == v4) {
                        N8 = new l3.I(9, interfaceC0341a02);
                        c0372q3.h0(N8);
                    }
                    c0372q3.q(false);
                    N.V v5 = v4;
                    K.I0.a(str2, (B3.c) N8, null, false, false, null, H.f12001e, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, null, l3.w0.z(c0372q3), c0372q3, 1572912, 12582912, 0, 4063164);
                    C1159d c1159d2 = c1159d;
                    K.O1.b("竖屏全屏双图背景（滑动渐变切换）", null, c1159d.f12772e, E3.a.V(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q3, 3078, 0, 131058);
                    C1561g g8 = AbstractC1564j.g(8);
                    Z.f fVar = Z.b.f7917w;
                    v.Q a7 = v.P.a(g8, fVar, c0372q3, 6);
                    int i9 = c0372q3.f5679P;
                    InterfaceC0365m0 n8 = c0372q3.n();
                    Z.o d8 = Z.a.d(c0372q3, lVar);
                    if (!z4) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q3.b0();
                    if (c0372q3.f5678O) {
                        c0372q3.m(c1761n);
                    } else {
                        c0372q3.k0();
                    }
                    C0346d.Y(c1755h, c0372q3, a7);
                    C0346d.Y(c1755h2, c0372q3, n8);
                    if (c0372q3.f5678O || !C3.l.a(c0372q3.N(), Integer.valueOf(i9))) {
                        AbstractC0703a.l(i9, c0372q3, i9, c1755h3);
                    }
                    C0346d.Y(c1755h4, c0372q3, d8);
                    c0372q3.X(360225381);
                    int i10 = 0;
                    for (Object obj3 : VisualAssets.INSTANCE.getProfilePairs()) {
                        int i11 = i10 + 1;
                        if (i10 < 0) {
                            AbstractC1307o.b0();
                            throw null;
                        }
                        o3.j jVar = (o3.j) obj3;
                        int intValue = ((Number) jVar.f13145n).intValue();
                        int intValue2 = ((Number) jVar.f13146o).intValue();
                        Z.o n9 = AbstractC0474a.n(androidx.compose.foundation.layout.a.d(v.S.a(1.0f), 0.85f), B.e.b(f5));
                        InterfaceC0341a0 interfaceC0341a03 = (InterfaceC0341a0) this.f12534t;
                        C1159d c1159d3 = c1159d2;
                        Z.o D4 = e3.d.D(n9, i10 == ((Number) interfaceC0341a03.getValue()).intValue() ? 2 : (float) 0.8d, i10 == ((Number) interfaceC0341a03.getValue()).intValue() ? c1159d3.f12769b : c1159d3.f12776i, B.e.b(f5));
                        c0372q3.X(-720357281);
                        boolean e6 = c0372q3.e(i10);
                        Object N9 = c0372q3.N();
                        N.V v6 = v5;
                        if (e6 || N9 == v6) {
                            N9 = new C1130w1(i10, interfaceC0341a03, 0);
                            c0372q3.h0(N9);
                        }
                        c0372q3.q(false);
                        Z.o F5 = e3.d.F(D4, true, (B3.a) N9);
                        v.Q a8 = v.P.a(AbstractC1564j.f15674a, fVar, c0372q3, 0);
                        int i12 = c0372q3.f5679P;
                        InterfaceC0365m0 n10 = c0372q3.n();
                        Z.o d9 = Z.a.d(c0372q3, F5);
                        InterfaceC1757j.f17178l.getClass();
                        C1761n c1761n2 = C1756i.f17171b;
                        if (!z4) {
                            C0346d.K();
                            throw null;
                        }
                        c0372q3.b0();
                        if (c0372q3.f5678O) {
                            c0372q3.m(c1761n2);
                        } else {
                            c0372q3.k0();
                        }
                        C0346d.Y(C1756i.f17174e, c0372q3, a8);
                        C0346d.Y(C1756i.f17173d, c0372q3, n10);
                        C1755h c1755h5 = C1756i.f17175f;
                        if (c0372q3.f5678O || !C3.l.a(c0372q3.N(), Integer.valueOf(i12))) {
                            AbstractC0703a.l(i12, c0372q3, i12, c1755h5);
                        }
                        C0346d.Y(C1756i.f17172c, c0372q3, d9);
                        AbstractC0944b N10 = m4.d.N(intValue, c0372q3);
                        C1619M c1619m = C1641k.f16074a;
                        Z.o a9 = v.S.a(1.0f);
                        FillElement fillElement = androidx.compose.foundation.layout.d.f8354b;
                        PlaylistImportScreen.e(N10, null, a9.i(fillElement), null, c1619m, 0.0f, null, c0372q3, 24624, 104);
                        PlaylistImportScreen.e(m4.d.N(intValue2, c0372q3), null, v.S.a(1.0f).i(fillElement), null, c1619m, 0.0f, null, c0372q3, 24624, 104);
                        c0372q3.q(true);
                        i10 = i11;
                        v5 = v6;
                        c1159d2 = c1159d3;
                    }
                    B1.s.q(c0372q3, false, true, true);
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q4 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q4.D()) {
                    c0372q4.S();
                } else {
                    Z.l lVar2 = Z.l.f7932b;
                    float f6 = 20;
                    float f7 = 6;
                    Z.o k5 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.d.d(lVar2, 1.0f), f6, f7);
                    v.Q a10 = v.P.a(AbstractC1564j.f15680g, Z.b.f7917w, c0372q4, 6);
                    int i13 = c0372q4.f5679P;
                    InterfaceC0365m0 n11 = c0372q4.n();
                    Z.o d10 = Z.a.d(c0372q4, k5);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n3 = C1756i.f17171b;
                    if (!(c0372q4.f5680a instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q4.b0();
                    if (c0372q4.f5678O) {
                        c0372q4.m(c1761n3);
                    } else {
                        c0372q4.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q4, a10);
                    C0346d.Y(C1756i.f17173d, c0372q4, n11);
                    C1755h c1755h6 = C1756i.f17175f;
                    if (c0372q4.f5678O || !C3.l.a(c0372q4.N(), Integer.valueOf(i13))) {
                        AbstractC0703a.l(i13, c0372q4, i13, c1755h6);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q4, d10);
                    InterfaceC0341a0 interfaceC0341a04 = this.f12529o;
                    e3.d.e("歌曲", ((CacheSizes) interfaceC0341a04.getValue()).getAudio(), c0372q4, 6);
                    e3.d.e("封面", ((CacheSizes) interfaceC0341a04.getValue()).getImage(), c0372q4, 6);
                    e3.d.e("首页数据", ((CacheSizes) interfaceC0341a04.getValue()).getData(), c0372q4, 6);
                    e3.d.e("合计", ((CacheSizes) interfaceC0341a04.getValue()).getTotal(), c0372q4, 6);
                    c0372q4.q(true);
                    K.O1.b("缓存上限（超出后自动清理最久没听的）", androidx.compose.foundation.layout.a.k(lVar2, f6, f7), this.f12532r.f12771d, E3.a.V(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q4, 3126, 0, 131056);
                    Z.o l5 = androidx.compose.foundation.layout.a.l(lVar2, f6, 0.0f, 2);
                    InterfaceC0341a0 interfaceC0341a05 = (InterfaceC0341a0) ((N.U0) this.f12533s);
                    C0351f0 c0351f0 = (C0351f0) this.f12534t;
                    e3.g.n(l5, 0.0f, 0.0f, V.f.b(1206923618, new C0959a0(interfaceC0341a05, 5, c0351f0), c0372q4), c0372q4, 3078, 6);
                    AbstractC1557c.b(c0372q4, androidx.compose.foundation.layout.d.f(lVar2, f7));
                    e3.g.n(androidx.compose.foundation.layout.a.l(lVar2, f6, 0.0f, 2), 0.0f, 0.0f, V.f.b(-698302119, new C1105o((S3.c) ((InterfaceC0417w) this.f12530p), (k3.w0) this.f12531q, interfaceC0341a05, c0351f0, 2), c0372q4), c0372q4, 3078, 6);
                    e3.d.n("已下载的歌曲和收藏夹不属于缓存，不会被清理。", c0372q4, 6);
                }
                return o3.z.f13166a;
        }
    }

    public BackgroundSettingsSection(InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, C0351f0 c0351f0, S3.c cVar, k3.w0 w0Var, C1159d c1159d) {
        this.f12532r = c1159d;
        this.f12529o = interfaceC0341a0;
        this.f12533s = interfaceC0341a02;
        this.f12534t = c0351f0;
        this.f12530p = cVar;
        this.f12531q = w0Var;
    }

    public BackgroundSettingsSection(String str, UserPlaylist userPlaylist, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, InterfaceC0341a0 interfaceC0341a03, C1159d c1159d) {
        this.f12533s = str;
        this.f12534t = userPlaylist;
        this.f12529o = interfaceC0341a0;
        this.f12530p = interfaceC0341a02;
        this.f12531q = interfaceC0341a03;
        this.f12532r = c1159d;
    }

    public BackgroundSettingsSection(C1159d c1159d, C0654g c0654g, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, InterfaceC0341a0 interfaceC0341a03, InterfaceC0341a0 interfaceC0341a04) {
        this.f12532r = c1159d;
        this.f12533s = c0654g;
        this.f12529o = interfaceC0341a0;
        this.f12530p = interfaceC0341a02;
        this.f12531q = interfaceC0341a03;
        this.f12534t = interfaceC0341a04;
    }
}
