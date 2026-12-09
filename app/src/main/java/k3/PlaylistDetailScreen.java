/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】歌单详情页：曲目列表、来源标记（· 导入自）、一键测试/导入
 * 【判断依据】界面文案 " 首" " · 导入自" "测试中…"
 * 【重命名】k3.C0921k → k3.PlaylistDetailScreen（语义推断，非原始命名）
 */
package k3;

import K.O1;
import N.C0346d;
import N.C0357i0;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N.U0;
import a.AbstractC0474a;
import com.liuli.music.data.DailyData;
import com.liuli.music.data.SearchPage;
import com.liuli.music.data.Song;
import com.liuli.music.data.Source;
import com.liuli.music.data.UiLayout;
import com.liuli.music.data.UserPlaylist;
import f1.AbstractC0703a;
import java.util.List;
import java.util.WeakHashMap;
import l3.C0959a0;
import m3.C1084h;
import m3.C1116s;
import m3.D1;
import n3.C1158c;
import n3.C1159d;
import o.InterfaceC1207u;
import p3.AbstractC1306n;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1556b;
import v.C1561g;
import v.C1575v;
import w.C1597d;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: k3.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class PlaylistDetailScreen implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10887n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f10888o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f10889p;

    public /* synthetic */ PlaylistDetailScreen(Object obj, int i5, Object obj2) {
        this.f10887n = i5;
        this.f10888o = obj;
        this.f10889p = obj2;
    }

    private final Object b(Object obj, Object obj2, Object obj3) {
        C1755h c1755h;
        C1755h c1755h2;
        C1755h c1755h3;
        C1755h c1755h4;
        C1755h c1755h5;
        C1159d c1159d;
        C0372q c0372q;
        boolean z4;
        int i5;
        C0372q c0372q2 = (C0372q) obj2;
        int intValue = ((Number) obj3).intValue();
        C3.l.f((v.r) obj, "$this$GlassBox");
        if ((intValue & 17) == 16 && c0372q2.D()) {
            c0372q2.S();
        } else {
            Z.l lVar = Z.l.f7932b;
            float f5 = 12;
            Z.o k5 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.d.d(lVar, 1.0f), f5, 10);
            v.Q a5 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q2, 48);
            int i6 = c0372q2.f5679P;
            InterfaceC0365m0 n5 = c0372q2.n();
            Z.o d5 = Z.a.d(c0372q2, k5);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            boolean z5 = c0372q2.f5680a instanceof InterfaceC0348e;
            if (!z5) {
                C0346d.K();
                throw null;
            }
            c0372q2.b0();
            if (c0372q2.f5678O) {
                c0372q2.m(c1761n);
            } else {
                c0372q2.k0();
            }
            C1755h c1755h6 = C1756i.f17174e;
            C0346d.Y(c1755h6, c0372q2, a5);
            C1755h c1755h7 = C1756i.f17173d;
            C0346d.Y(c1755h7, c0372q2, n5);
            C1755h c1755h8 = C1756i.f17175f;
            if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i6))) {
                AbstractC0703a.l(i6, c0372q2, i6, c1755h8);
            }
            C1755h c1755h9 = C1756i.f17172c;
            C0346d.Y(c1755h9, c0372q2, d5);
            UserPlaylist userPlaylist = (UserPlaylist) this.f10888o;
            Song song = (Song) AbstractC1306n.n0(userPlaylist.getSongs());
            C1159d c1159d2 = (C1159d) this.f10889p;
            if (song != null) {
                c0372q2.X(-2036037650);
                c1755h = c1755h9;
                e3.d.y(song, 52, null, B.e.b(13), 0, c0372q2, 48, 20);
                c0372q2.q(false);
                i5 = 0;
                c0372q = c0372q2;
                c1159d = c1159d2;
                c1755h3 = c1755h8;
                c1755h4 = c1755h7;
                c1755h5 = c1755h6;
                z4 = true;
            } else {
                c1755h = c1755h9;
                c0372q2.X(-2036035056);
                Z.o b5 = androidx.compose.foundation.a.b(AbstractC0474a.n(androidx.compose.foundation.layout.d.k(lVar, 52), B.e.b(13)), c1159d2.f12775h, g0.L.f9599a);
                InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7912r, false);
                int i7 = c0372q2.f5679P;
                InterfaceC0365m0 n6 = c0372q2.n();
                Z.o d6 = Z.a.d(c0372q2, b5);
                if (!z5) {
                    C0346d.K();
                    throw null;
                }
                c0372q2.b0();
                if (c0372q2.f5678O) {
                    c0372q2.m(c1761n);
                } else {
                    c0372q2.k0();
                }
                C0346d.Y(c1755h6, c0372q2, e5);
                C0346d.Y(c1755h7, c0372q2, n6);
                if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i7))) {
                    c1755h2 = c1755h8;
                    AbstractC0703a.l(i7, c0372q2, i7, c1755h2);
                } else {
                    c1755h2 = c1755h8;
                }
                C0346d.Y(c1755h, c0372q2, d6);
                c1755h3 = c1755h2;
                c1755h4 = c1755h7;
                c1755h5 = c1755h6;
                c1159d = c1159d2;
                K.L.a(android.support.v4.media.session.b.v(), null, null, c1159d2.f12772e, c0372q2, 48, 4);
                c0372q = c0372q2;
                z4 = true;
                c0372q.q(true);
                i5 = 0;
                c0372q.q(false);
            }
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.n(lVar, f5));
            Z.o a6 = v.S.a(1.0f);
            C1575v a7 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, i5);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n7 = c0372q.n();
            Z.o d7 = Z.a.d(c0372q, a6);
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
            C0346d.Y(c1755h5, c0372q, a7);
            C0346d.Y(c1755h4, c0372q, n7);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                AbstractC0703a.l(i8, c0372q, i8, c1755h3);
            }
            C0346d.Y(c1755h, c0372q, d7);
            C0372q c0372q3 = c0372q;
            boolean z6 = z4;
            O1.b(userPlaylist.getName(), null, c1159d.f12771d, E3.a.V(15), null, M0.k.f5262s, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q3, 199680, 3120, 120786);
            O1.b(userPlaylist.getSongs().size() + " 首" + (K3.o.u0(userPlaylist.getImportedFrom()) ^ z6 ? AbstractC0703a.h(" · 导入自", userPlaylist.getImportedFrom()) : ""), null, c1159d.f12773f, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q3, 3072, 0, 131058);
            c0372q3.q(z6);
            c0372q3.q(z6);
        }
        return o3.z.f13166a;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        Object obj4 = C0364m.f5651a;
        Z.o oVar = Z.l.f7932b;
        o3.z zVar = o3.z.f13166a;
        Object obj5 = this.f10889p;
        Object obj6 = this.f10888o;
        switch (this.f10887n) {
            case 0:
                C0372q c0372q = (C0372q) obj2;
                ((Number) obj3).intValue();
                C3.l.f((InterfaceC1207u) obj, "$this$AnimatedVisibility");
                if (((C1158c) obj6).f12764b) {
                    oVar = androidx.compose.foundation.layout.d.o(oVar, 560);
                }
                Z.o d5 = androidx.compose.foundation.layout.d.d(oVar, 1.0f);
                InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, false);
                int i5 = c0372q.f5679P;
                InterfaceC0365m0 n5 = c0372q.n();
                Z.o d6 = Z.a.d(c0372q, d5);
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
                C0346d.Y(C1756i.f17172c, c0372q, d6);
                c0372q.X(-1471502743);
                w0 w0Var = (w0) obj5;
                boolean i6 = c0372q.i(w0Var);
                Object N4 = c0372q.N();
                if (i6 || N4 == obj4) {
                    N4 = new UiActionDispatcher(2, w0Var);
                    c0372q.h0(N4);
                }
                c0372q.q(false);
                MainScreen.c((B3.a) N4, c0372q, 0);
                c0372q.q(true);
                return zVar;
            case 1:
                C0372q c0372q2 = (C0372q) obj2;
                ((Number) obj3).intValue();
                C3.l.f((InterfaceC1207u) obj, "$this$AnimatedVisibility");
                c0372q2.X(-1913818115);
                B2.M m2 = (B2.M) obj5;
                boolean i7 = c0372q2.i(m2);
                Object N5 = c0372q2.N();
                if (i7 || N5 == obj4) {
                    N5 = new C0920j(m2, 1);
                    c0372q2.h0(N5);
                }
                c0372q2.q(false);
                MainScreen.b((String) obj6, (B3.c) ((C3.j) N5), c0372q2, 0);
                return zVar;
            case 2:
                C0372q c0372q3 = (C0372q) obj2;
                int intValue = ((Number) obj3).intValue();
                C3.l.f((v.r) obj, "$this$GlassBox");
                if ((intValue & 17) == 16 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    float f5 = 12;
                    Z.o j5 = androidx.compose.foundation.layout.a.j(oVar, f5);
                    v.Q a5 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q3, 48);
                    int i8 = c0372q3.f5679P;
                    InterfaceC0365m0 n6 = c0372q3.n();
                    Z.o d7 = Z.a.d(c0372q3, j5);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n2 = C1756i.f17171b;
                    boolean z4 = c0372q3.f5680a instanceof InterfaceC0348e;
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
                    C1755h c1755h2 = C1756i.f17174e;
                    C0346d.Y(c1755h2, c0372q3, a5);
                    C1755h c1755h3 = C1756i.f17173d;
                    C0346d.Y(c1755h3, c0372q3, n6);
                    C1755h c1755h4 = C1756i.f17175f;
                    if (c0372q3.f5678O || !C3.l.a(c0372q3.N(), Integer.valueOf(i8))) {
                        AbstractC0703a.l(i8, c0372q3, i8, c1755h4);
                    }
                    C1755h c1755h5 = C1756i.f17172c;
                    C0346d.Y(c1755h5, c0372q3, d7);
                    Song song = (Song) obj6;
                    e3.d.y(song, 46, null, B.e.b(f5), 200, c0372q3, 24624, 4);
                    AbstractC1557c.b(c0372q3, androidx.compose.foundation.layout.d.n(oVar, f5));
                    Z.o a6 = v.S.a(1.0f);
                    C1575v a7 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q3, 0);
                    int i9 = c0372q3.f5679P;
                    InterfaceC0365m0 n7 = c0372q3.n();
                    Z.o d8 = Z.a.d(c0372q3, a6);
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
                    C0346d.Y(c1755h2, c0372q3, a7);
                    C0346d.Y(c1755h3, c0372q3, n7);
                    if (c0372q3.f5678O || !C3.l.a(c0372q3.N(), Integer.valueOf(i9))) {
                        AbstractC0703a.l(i9, c0372q3, i9, c1755h4);
                    }
                    C0346d.Y(c1755h5, c0372q3, d8);
                    C1159d c1159d = (C1159d) obj5;
                    O1.b(song.getTitle(), null, c1159d.f12771d, E3.a.V(15), null, M0.k.f5263t, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q3, 199680, 3120, 120786);
                    O1.b(song.getArtist(), null, c1159d.f12772e, E3.a.V(12), null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q3, 3072, 3120, 120818);
                    c0372q3.q(true);
                    c0372q3.q(true);
                }
                return zVar;
            case 3:
                C0372q c0372q4 = (C0372q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C3.l.f((v.S) obj, "$this$Button");
                if ((intValue2 & 17) == 16 && c0372q4.D()) {
                    c0372q4.S();
                } else {
                    O1.b(C3.l.a(((X.v) obj6).get(B1.s.l(new StringBuilder(), (String) obj5, "_draft")), Boolean.TRUE) ? "测试中…" : "一键测试", null, 0L, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q4, 3072, 0, 131062);
                }
                return zVar;
            case 4:
                C0372q c0372q5 = (C0372q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c0372q5.D()) {
                    c0372q5.S();
                } else {
                    C1116s c1116s = (C1116s) obj6;
                    if (((Boolean) c1116s.f12537d.getValue()).booleanValue()) {
                        c0372q5.X(486669620);
                        e3.f.h(2, c0372q5, 6);
                        c0372q5.q(false);
                    } else {
                        C0357i0 c0357i0 = c1116s.f12539f;
                        if (((String) c0357i0.getValue()) != null) {
                            c0372q5.X(486671525);
                            e3.d.h("加载失败：" + ((String) c0357i0.getValue()), null, c0372q5, 0);
                            c0372q5.q(false);
                        } else if (((Boolean) c1116s.f12538e.getValue()).booleanValue()) {
                            c0372q5.X(486674029);
                            Z.o j6 = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.d.d(oVar, 1.0f), 16);
                            InterfaceC1616J e6 = AbstractC1569o.e(Z.b.f7912r, false);
                            int i10 = c0372q5.f5679P;
                            InterfaceC0365m0 n8 = c0372q5.n();
                            Z.o d9 = Z.a.d(c0372q5, j6);
                            InterfaceC1757j.f17178l.getClass();
                            C1761n c1761n3 = C1756i.f17171b;
                            if (!(c0372q5.f5680a instanceof InterfaceC0348e)) {
                                C0346d.K();
                                throw null;
                            }
                            c0372q5.b0();
                            if (c0372q5.f5678O) {
                                c0372q5.m(c1761n3);
                            } else {
                                c0372q5.k0();
                            }
                            C0346d.Y(C1756i.f17174e, c0372q5, e6);
                            C0346d.Y(C1756i.f17173d, c0372q5, n8);
                            C1755h c1755h6 = C1756i.f17175f;
                            if (c0372q5.f5678O || !C3.l.a(c0372q5.N(), Integer.valueOf(i10))) {
                                AbstractC0703a.l(i10, c0372q5, i10, c1755h6);
                            }
                            C0346d.Y(C1756i.f17172c, c0372q5, d9);
                            C1159d c1159d2 = (C1159d) obj5;
                            long j7 = c1159d2.f12771d;
                            long V4 = E3.a.V(14);
                            Z.o b5 = androidx.compose.foundation.a.b(AbstractC0474a.n(oVar, B.e.a()), c1159d2.f12775h, g0.L.f9599a);
                            c0372q5.X(2084219381);
                            boolean g5 = c0372q5.g(c1116s);
                            Object N6 = c0372q5.N();
                            if (g5 || N6 == obj4) {
                                N6 = new L2.j(7, c1116s);
                                c0372q5.h0(N6);
                            }
                            c0372q5.q(false);
                            O1.b("加载更多", androidx.compose.foundation.layout.a.k(e3.d.F(b5, true, (B3.a) N6), 24, 10), j7, V4, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q5, 3078, 0, 131056);
                            c0372q5.q(true);
                            c0372q5.q(false);
                        } else {
                            c0372q5.X(486690103);
                            e3.d.h("没有更多了", null, c0372q5, 6);
                            c0372q5.q(false);
                        }
                    }
                }
                return zVar;
            case AbstractC1557c.f15657f /* 5 */:
                C0372q c0372q6 = (C0372q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c0372q6.D()) {
                    c0372q6.S();
                } else {
                    WeakHashMap weakHashMap = v.Y.f15622v;
                    Z.o j8 = androidx.compose.foundation.layout.a.j(v.a0.a(oVar, C1556b.e(c0372q6).f15628f), 16);
                    C1575v a8 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q6, 0);
                    int i11 = c0372q6.f5679P;
                    InterfaceC0365m0 n9 = c0372q6.n();
                    Z.o d10 = Z.a.d(c0372q6, j8);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n4 = C1756i.f17171b;
                    if (!(c0372q6.f5680a instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q6.b0();
                    if (c0372q6.f5678O) {
                        c0372q6.m(c1761n4);
                    } else {
                        c0372q6.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q6, a8);
                    C0346d.Y(C1756i.f17173d, c0372q6, n9);
                    C1755h c1755h7 = C1756i.f17175f;
                    if (c0372q6.f5678O || !C3.l.a(c0372q6.N(), Integer.valueOf(i11))) {
                        AbstractC0703a.l(i11, c0372q6, i11, c1755h7);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q6, d10);
                    C1159d c1159d3 = (C1159d) obj6;
                    O1.b("分类", null, c1159d3.f12771d, E3.a.V(24), null, M0.k.f5264u, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q6, 199686, 0, 131026);
                    AbstractC1557c.b(c0372q6, androidx.compose.foundation.layout.d.f(oVar, 10));
                    Z.o f6 = androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(oVar, 1.0f), 42);
                    c0372q6.X(1299809876);
                    w0 w0Var2 = (w0) obj5;
                    boolean i12 = c0372q6.i(w0Var2);
                    Object N7 = c0372q6.N();
                    if (i12 || N7 == obj4) {
                        N7 = new UiActionDispatcher(8, w0Var2);
                        c0372q6.h0(N7);
                    }
                    c0372q6.q(false);
                    e3.d.i(e3.d.F(f6, true, (B3.a) N7), B.e.b(21), false, null, V.f.b(-1963653381, new C1084h(c1159d3, 2), c0372q6), c0372q6, 24576, 12);
                    c0372q6.q(true);
                }
                return zVar;
            case AbstractC1557c.f15655d /* 6 */:
                C0372q c0372q7 = (C0372q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue5 & 17) == 16 && c0372q7.D()) {
                    c0372q7.S();
                } else {
                    U0 u02 = (U0) obj6;
                    DailyData dailyData = (DailyData) u02.getValue();
                    List<Song> songs = dailyData != null ? dailyData.getSongs() : null;
                    DailyData dailyData2 = (DailyData) u02.getValue();
                    e3.g.d(songs, dailyData2 != null ? dailyData2.getBasedOn() : null, C3.l.a((String) ((U0) obj5).getValue(), "daily"), c0372q7, 0);
                }
                return zVar;
            case 7:
                C0372q c0372q8 = (C0372q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue6 & 17) == 16 && c0372q8.D()) {
                    c0372q8.S();
                } else {
                    v.L a9 = androidx.compose.foundation.layout.a.a(((UiLayout) obj6).getHomePaddingDp(), 2);
                    C1561g g6 = AbstractC1564j.g(12);
                    c0372q8.X(-1506861056);
                    w0 w0Var3 = (w0) obj5;
                    boolean i13 = c0372q8.i(w0Var3);
                    Object N8 = c0372q8.N();
                    if (i13 || N8 == obj4) {
                        N8 = new C0919i(2, w0Var3);
                        c0372q8.h0(N8);
                    }
                    c0372q8.q(false);
                    e3.g.h(null, null, a9, false, g6, null, null, false, (B3.c) N8, c0372q8, 24576);
                }
                return zVar;
            case 8:
                C0372q c0372q9 = (C0372q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                C3.l.f((v.r) obj, "$this$GlassBox");
                if ((intValue7 & 17) == 16 && c0372q9.D()) {
                    c0372q9.S();
                } else {
                    Z.o j9 = androidx.compose.foundation.layout.a.j(oVar, 14);
                    C1575v a10 = AbstractC1573t.a(AbstractC1564j.g(10), Z.b.f7920z, c0372q9, 6);
                    int i14 = c0372q9.f5679P;
                    InterfaceC0365m0 n10 = c0372q9.n();
                    Z.o d11 = Z.a.d(c0372q9, j9);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n5 = C1756i.f17171b;
                    boolean z5 = c0372q9.f5680a instanceof InterfaceC0348e;
                    if (!z5) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q9.b0();
                    if (c0372q9.f5678O) {
                        c0372q9.m(c1761n5);
                    } else {
                        c0372q9.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q9, a10);
                    C0346d.Y(C1756i.f17173d, c0372q9, n10);
                    C1755h c1755h8 = C1756i.f17175f;
                    if (c0372q9.f5678O || !C3.l.a(c0372q9.N(), Integer.valueOf(i14))) {
                        AbstractC0703a.l(i14, c0372q9, i14, c1755h8);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q9, d11);
                    C1159d c1159d4 = (C1159d) obj6;
                    O1.b("支持的平台", null, c1159d4.f12771d, E3.a.V(15), null, M0.k.f5263t, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q9, 199686, 0, 131026);
                    c0372q9.X(-1377367277);
                    for (o3.j jVar : (List) obj5) {
                        Source source = (Source) jVar.f13145n;
                        String str = (String) jVar.f13146o;
                        v.Q a11 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q9, 48);
                        int i15 = c0372q9.f5679P;
                        InterfaceC0365m0 n11 = c0372q9.n();
                        Z.o d12 = Z.a.d(c0372q9, oVar);
                        InterfaceC1757j.f17178l.getClass();
                        C1761n c1761n6 = C1756i.f17171b;
                        if (!z5) {
                            C0346d.K();
                            throw null;
                        }
                        c0372q9.b0();
                        if (c0372q9.f5678O) {
                            c0372q9.m(c1761n6);
                        } else {
                            c0372q9.k0();
                        }
                        C0346d.Y(C1756i.f17174e, c0372q9, a11);
                        C0346d.Y(C1756i.f17173d, c0372q9, n11);
                        C1755h c1755h9 = C1756i.f17175f;
                        if (c0372q9.f5678O || !C3.l.a(c0372q9.N(), Integer.valueOf(i15))) {
                            AbstractC0703a.l(i15, c0372q9, i15, c1755h9);
                        }
                        C0346d.Y(C1756i.f17172c, c0372q9, d12);
                        e3.d.z(source, c0372q9, 0);
                        O1.b(str, null, c1159d4.f12772e, E3.a.V(12), null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, null, c0372q9, 3072, 3120, 120818);
                        c0372q9.q(true);
                    }
                    c0372q9.q(false);
                    O1.b("也可以在其它音乐 App 里直接“分享 → 琉璃音乐”，会自动打开这个页面。", null, c1159d4.f12773f, E3.a.V(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q9, 3078, 0, 131058);
                    c0372q9.q(true);
                }
                return zVar;
            case AbstractC1557c.f15654c /* 9 */:
                androidx.compose.foundation.layout.c cVar = (androidx.compose.foundation.layout.c) obj;
                C0372q c0372q10 = (C0372q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                C3.l.f(cVar, "$this$BoxWithConstraints");
                if ((6 & intValue8) == 0) {
                    intValue8 |= c0372q10.g(cVar) ? 4 : 2;
                }
                if ((intValue8 & 19) == 18 && c0372q10.D()) {
                    c0372q10.S();
                } else {
                    float f7 = !T0.e.a(cVar.c(), Float.POSITIVE_INFINITY) ? ((T0.e) m4.d.m(new T0.e(cVar.c() * 0.9f), new T0.e(140))).f7195n : 340;
                    T0.e eVar = new T0.e(cVar.d() * 0.82f);
                    T0.e eVar2 = new T0.e(f7);
                    if (eVar.compareTo(eVar2) > 0) {
                        eVar = eVar2;
                    }
                    T0.e eVar3 = new T0.e(330);
                    if (eVar.compareTo(eVar3) > 0) {
                        eVar = eVar3;
                    }
                    float f8 = eVar.f7195n;
                    Z.o k5 = androidx.compose.foundation.layout.d.k(oVar, f8);
                    c0372q10.X(179339699);
                    U0 u03 = (U0) obj6;
                    boolean g7 = c0372q10.g(u03);
                    Object N9 = c0372q10.N();
                    if (g7 || N9 == obj4) {
                        N9 = new C0926p(u03, 12);
                        c0372q10.h0(N9);
                    }
                    c0372q10.q(false);
                    float f9 = 26;
                    Z.o C4 = android.support.v4.media.session.b.C(androidx.compose.ui.graphics.a.a(k5, (B3.c) N9), 30, B.e.b(f9), 0L, 0L, 28);
                    InterfaceC1616J e7 = AbstractC1569o.e(Z.b.f7908n, false);
                    int i16 = c0372q10.f5679P;
                    InterfaceC0365m0 n12 = c0372q10.n();
                    Z.o d13 = Z.a.d(c0372q10, C4);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n7 = C1756i.f17171b;
                    if (!(c0372q10.f5680a instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q10.b0();
                    if (c0372q10.f5678O) {
                        c0372q10.m(c1761n7);
                    } else {
                        c0372q10.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q10, e7);
                    C0346d.Y(C1756i.f17173d, c0372q10, n12);
                    C1755h c1755h10 = C1756i.f17175f;
                    if (c0372q10.f5678O || !C3.l.a(c0372q10.N(), Integer.valueOf(i16))) {
                        AbstractC0703a.l(i16, c0372q10, i16, c1755h10);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q10, d13);
                    e3.d.y((Song) obj5, f8, null, B.e.b(f9), 800, c0372q10, Song.$stable | 24576, 4);
                    c0372q10.q(true);
                }
                return zVar;
            case AbstractC1557c.f15656e /* 10 */:
                C0372q c0372q11 = (C0372q) obj2;
                int intValue9 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue9 & 17) == 16 && c0372q11.D()) {
                    c0372q11.S();
                } else {
                    D1 d14 = (D1) obj6;
                    if (d14 != null && ((Boolean) d14.f11947i.getValue()).booleanValue()) {
                        c0372q11.X(-979473284);
                        e3.f.h(8, c0372q11, 6);
                        c0372q11.q(false);
                    } else if ((d14 != null ? (String) d14.f11948j.getValue() : null) != null) {
                        c0372q11.X(-979471087);
                        e3.d.h("加载失败：" + ((String) d14.f11948j.getValue()), null, c0372q11, 0);
                        c0372q11.q(false);
                    } else if (C3.l.a((String) obj5, "daily")) {
                        c0372q11.X(-979468530);
                        e3.d.h("每日推荐还在后台慢慢生成，先去听听别的吧", null, c0372q11, 6);
                        c0372q11.q(false);
                    } else {
                        c0372q11.X(-979466431);
                        e3.d.h("这里还空空的～", null, c0372q11, 6);
                        c0372q11.q(false);
                    }
                }
                return zVar;
            case 11:
                return b(obj, obj2, obj3);
            case 12:
                C0372q c0372q12 = (C0372q) obj2;
                int intValue10 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue10 & 17) == 16 && c0372q12.D()) {
                    c0372q12.S();
                } else {
                    Z.o d15 = androidx.compose.foundation.layout.d.d(androidx.compose.foundation.layout.a.j(oVar, 16), 1.0f);
                    c0372q12.X(765285298);
                    Object N10 = c0372q12.N();
                    if (N10 == obj4) {
                        N10 = new l3.H(21, (InterfaceC0341a0) obj6);
                        c0372q12.h0(N10);
                    }
                    c0372q12.q(false);
                    e3.d.i(e3.d.F(d15, true, (B3.a) N10), null, false, null, V.f.b(1707285240, new C1084h((C1159d) obj5, 10), c0372q12), c0372q12, 24576, 14);
                }
                return zVar;
            case 13:
                C0372q c0372q13 = (C0372q) obj2;
                int intValue11 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue11 & 17) == 16 && c0372q13.D()) {
                    c0372q13.S();
                } else {
                    e3.g.n(androidx.compose.foundation.layout.a.l(oVar, 16, 0.0f, 2), 0.0f, 0.0f, V.f.b(-674043761, new C0959a0((List) obj6, 4, (B3.c) obj5), c0372q13), c0372q13, 3078, 6);
                }
                return zVar;
            default:
                C0372q c0372q14 = (C0372q) obj2;
                int intValue12 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue12 & 17) == 16 && c0372q14.D()) {
                    c0372q14.S();
                } else {
                    Z.o k6 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.d.d(oVar, 1.0f), 16, 8);
                    Z.f fVar = Z.b.f7918x;
                    C1556b c1556b = AbstractC1564j.f15674a;
                    v.Q a12 = v.P.a(c1556b, fVar, c0372q14, 48);
                    int i17 = c0372q14.f5679P;
                    InterfaceC0365m0 n13 = c0372q14.n();
                    Z.o d16 = Z.a.d(c0372q14, k6);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n8 = C1756i.f17171b;
                    boolean z6 = c0372q14.f5680a instanceof InterfaceC0348e;
                    if (!z6) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q14.b0();
                    if (c0372q14.f5678O) {
                        c0372q14.m(c1761n8);
                    } else {
                        c0372q14.k0();
                    }
                    C1755h c1755h11 = C1756i.f17174e;
                    C0346d.Y(c1755h11, c0372q14, a12);
                    C1755h c1755h12 = C1756i.f17173d;
                    C0346d.Y(c1755h12, c0372q14, n13);
                    C1755h c1755h13 = C1756i.f17175f;
                    if (c0372q14.f5678O || !C3.l.a(c0372q14.N(), Integer.valueOf(i17))) {
                        AbstractC0703a.l(i17, c0372q14, i17, c1755h13);
                    }
                    C1755h c1755h14 = C1756i.f17172c;
                    C0346d.Y(c1755h14, c0372q14, d16);
                    c0372q14.X(-1145077179);
                    SearchPage searchPage = (SearchPage) obj6;
                    boolean i18 = c0372q14.i(searchPage);
                    Object N11 = c0372q14.N();
                    if (i18 || N11 == obj4) {
                        N11 = new L2.j(11, searchPage);
                        c0372q14.h0(N11);
                    }
                    c0372q14.q(false);
                    Z.o F4 = e3.d.F(oVar, true, (B3.a) N11);
                    v.Q a13 = v.P.a(c1556b, fVar, c0372q14, 48);
                    int i19 = c0372q14.f5679P;
                    InterfaceC0365m0 n14 = c0372q14.n();
                    Z.o d17 = Z.a.d(c0372q14, F4);
                    if (!z6) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q14.b0();
                    if (c0372q14.f5678O) {
                        c0372q14.m(c1761n8);
                    } else {
                        c0372q14.k0();
                    }
                    C0346d.Y(c1755h11, c0372q14, a13);
                    C0346d.Y(c1755h12, c0372q14, n14);
                    if (c0372q14.f5678O || !C3.l.a(c0372q14.N(), Integer.valueOf(i19))) {
                        AbstractC0703a.l(i19, c0372q14, i19, c1755h13);
                    }
                    C0346d.Y(c1755h14, c0372q14, d17);
                    C1159d c1159d5 = (C1159d) obj5;
                    K.L.a(E3.a.S(), null, androidx.compose.foundation.layout.d.k(oVar, 22), c1159d5.f12769b, c0372q14, 432, 0);
                    AbstractC1557c.b(c0372q14, androidx.compose.foundation.layout.d.n(oVar, 6));
                    O1.b("播放本页", null, c1159d5.f12771d, E3.a.V(14), null, M0.k.f5263t, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q14, 199686, 0, 131026);
                    c0372q14.q(true);
                    AbstractC1557c.b(c0372q14, v.S.a(1.0f));
                    O1.b(B1.s.g("约 ", searchPage.getTotal(), " 条结果"), null, c1159d5.f12773f, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q14, 3072, 0, 131058);
                    c0372q14.q(true);
                }
                return zVar;
        }
    }
}
