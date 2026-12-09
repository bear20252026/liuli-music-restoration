/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】官方榜单分区
 * 【判断依据】界面文案 "官方榜单"
 * 【原始类名】m3.Z
 */
package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import a.AbstractC0474a;
import com.liuli.music.data.PlaylistInfo;
import com.liuli.music.data.UiLayout;
import f1.AbstractC0703a;
import java.util.List;
import n3.C1159d;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1573t;
import v.C1575v;
import w.C1597d;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class Z extends C3.m implements B3.g {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12254o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ List f12255p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ UiLayout f12256q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12257r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C1159d f12258s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z(List list, UiLayout uiLayout, k3.w0 w0Var, C1159d c1159d, int i5) {
        super(4);
        this.f12254o = i5;
        this.f12255p = list;
        this.f12256q = uiLayout;
        this.f12257r = w0Var;
        this.f12258s = c1159d;
    }

    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f12254o) {
            case 0:
                C1597d c1597d = (C1597d) obj;
                int intValue = ((Number) obj2).intValue();
                C0372q c0372q = (C0372q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                int i5 = (intValue2 & 6) == 0 ? (c0372q.g(c1597d) ? 4 : 2) | intValue2 : intValue2;
                if ((intValue2 & 48) == 0) {
                    i5 |= c0372q.e(intValue) ? 32 : 16;
                }
                if ((i5 & 147) == 146 && c0372q.D()) {
                    c0372q.S();
                } else {
                    List<PlaylistInfo> list = (List) this.f12255p.get(intValue);
                    c0372q.X(534015812);
                    Z.o d5 = androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f);
                    UiLayout uiLayout = this.f12256q;
                    Z.o k5 = androidx.compose.foundation.layout.a.k(d5, uiLayout.getHomePaddingDp(), 5);
                    v.Q a5 = v.P.a(AbstractC1564j.g(12), Z.b.f7917w, c0372q, 6);
                    int i6 = c0372q.f5679P;
                    InterfaceC0365m0 n5 = c0372q.n();
                    Z.o d6 = Z.a.d(c0372q, k5);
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
                    C0346d.Y(C1756i.f17174e, c0372q, a5);
                    C0346d.Y(C1756i.f17173d, c0372q, n5);
                    C1755h c1755h = C1756i.f17175f;
                    if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                        AbstractC0703a.l(i6, c0372q, i6, c1755h);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q, d6);
                    c0372q.X(959744448);
                    for (PlaylistInfo playlistInfo : list) {
                        Z.o a6 = v.S.a(1.0f);
                        c0372q.X(-2030890072);
                        k3.w0 w0Var = this.f12257r;
                        boolean i7 = c0372q.i(w0Var) | c0372q.g(playlistInfo);
                        Object N4 = c0372q.N();
                        if (i7 || N4 == C0364m.f5651a) {
                            N4 = new C1128w(w0Var, playlistInfo, 2);
                            c0372q.h0(N4);
                        }
                        c0372q.q(false);
                        e3.d.i(e3.d.F(a6, true, (B3.a) N4), B.e.b(16), false, null, V.f.b(-1142060258, new k3.a0(playlistInfo, uiLayout, this.f12258s, 4), c0372q), c0372q, 24576, 12);
                    }
                    c0372q.q(false);
                    c0372q.X(959784486);
                    if (list.size() == 1) {
                        AbstractC1557c.b(c0372q, v.S.a(1.0f));
                    }
                    B1.s.q(c0372q, false, true, false);
                }
                return o3.z.f13166a;
            default:
                C1597d c1597d2 = (C1597d) obj;
                int intValue3 = ((Number) obj2).intValue();
                C0372q c0372q2 = (C0372q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                int i8 = (intValue4 & 6) == 0 ? (c0372q2.g(c1597d2) ? 4 : 2) | intValue4 : intValue4;
                if ((intValue4 & 48) == 0) {
                    i8 |= c0372q2.e(intValue3) ? 32 : 16;
                }
                if ((i8 & 147) == 146 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    PlaylistInfo playlistInfo2 = (PlaylistInfo) this.f12255p.get(intValue3);
                    c0372q2.X(535780425);
                    Z.l lVar = Z.l.f7932b;
                    Z.o d7 = androidx.compose.foundation.layout.d.d(lVar, 1.0f);
                    UiLayout uiLayout2 = this.f12256q;
                    Z.o k6 = androidx.compose.foundation.layout.a.k(d7, uiLayout2.getHomePaddingDp(), 5);
                    c0372q2.X(-1506734038);
                    k3.w0 w0Var2 = this.f12257r;
                    boolean i9 = c0372q2.i(w0Var2) | c0372q2.g(playlistInfo2);
                    Object N5 = c0372q2.N();
                    if (i9 || N5 == C0364m.f5651a) {
                        N5 = new C1128w(w0Var2, playlistInfo2, 1);
                        c0372q2.h0(N5);
                    }
                    c0372q2.q(false);
                    Z.o F4 = e3.d.F(k6, true, (B3.a) N5);
                    v.Q a7 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q2, 48);
                    int i10 = c0372q2.f5679P;
                    InterfaceC0365m0 n6 = c0372q2.n();
                    Z.o d8 = Z.a.d(c0372q2, F4);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n2 = C1756i.f17171b;
                    boolean z4 = c0372q2.f5680a instanceof InterfaceC0348e;
                    if (!z4) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q2.b0();
                    if (c0372q2.f5678O) {
                        c0372q2.m(c1761n2);
                    } else {
                        c0372q2.k0();
                    }
                    C1755h c1755h2 = C1756i.f17174e;
                    C0346d.Y(c1755h2, c0372q2, a7);
                    C1755h c1755h3 = C1756i.f17173d;
                    C0346d.Y(c1755h3, c0372q2, n6);
                    C1755h c1755h4 = C1756i.f17175f;
                    if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i10))) {
                        AbstractC0703a.l(i10, c0372q2, i10, c1755h4);
                    }
                    C1755h c1755h5 = C1756i.f17172c;
                    C0346d.Y(c1755h5, c0372q2, d8);
                    e3.d.q(playlistInfo2.getCoverUrl(), playlistInfo2.getId(), AbstractC0474a.n(androidx.compose.foundation.layout.d.k(lVar, uiLayout2.getRankCoverSizeDp()), B.e.b(uiLayout2.getSongCoverRadiusDp())), 200, null, c0372q2, 3072, 16);
                    AbstractC1557c.b(c0372q2, androidx.compose.foundation.layout.d.n(lVar, 12));
                    Z.o a8 = v.S.a(1.0f);
                    C1575v a9 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q2, 0);
                    int i11 = c0372q2.f5679P;
                    InterfaceC0365m0 n7 = c0372q2.n();
                    Z.o d9 = Z.a.d(c0372q2, a8);
                    if (!z4) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q2.b0();
                    if (c0372q2.f5678O) {
                        c0372q2.m(c1761n2);
                    } else {
                        c0372q2.k0();
                    }
                    C0346d.Y(c1755h2, c0372q2, a9);
                    C0346d.Y(c1755h3, c0372q2, n7);
                    if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i11))) {
                        AbstractC0703a.l(i11, c0372q2, i11, c1755h4);
                    }
                    C0346d.Y(c1755h5, c0372q2, d9);
                    String name = playlistInfo2.getName();
                    C1159d c1159d = this.f12258s;
                    K.O1.b(name, null, c1159d.f12771d, E3.a.V(15), null, M0.k.f5263t, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q2, 199680, 0, 131026);
                    String updateText = playlistInfo2.getUpdateText();
                    if (K3.o.u0(updateText)) {
                        updateText = "官方榜单";
                    }
                    K.O1.b(updateText, null, c1159d.f12773f, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q2, 3072, 0, 131058);
                    B1.s.q(c0372q2, true, true, false);
                }
                return o3.z.f13166a;
        }
    }
}
