/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】k3.C0936z
 */
package k3;

import K.O1;
import K.V0;
import N.C0346d;
import N.C0349e0;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N.U0;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.liuli.music.data.Quality;
import com.liuli.music.data.Song;
import com.liuli.music.data.UiLayout;
import f1.AbstractC0703a;
import n3.C1159d;
import p.C1242c;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1556b;
import v.C1575v;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.InterfaceC1757j;

/* renamed from: k3.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0936z implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ B3.a f10961n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0349e0 f10962o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ UiLayout f10963p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1242c f10964q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Song f10965r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ U0 f10966s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ w0 f10967t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ C1159d f10968u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Quality f10969v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ U0 f10970w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ U0 f10971x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ U0 f10972y;

    public C0936z(B3.a aVar, C0349e0 c0349e0, UiLayout uiLayout, C1242c c1242c, Song song, U0 u02, w0 w0Var, C1159d c1159d, Quality quality, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, InterfaceC0341a0 interfaceC0341a03) {
        this.f10961n = aVar;
        this.f10962o = c0349e0;
        this.f10963p = uiLayout;
        this.f10964q = c1242c;
        this.f10965r = song;
        this.f10966s = u02;
        this.f10967t = w0Var;
        this.f10968u = c1159d;
        this.f10969v = quality;
        this.f10970w = interfaceC0341a0;
        this.f10971x = interfaceC0341a02;
        this.f10972y = interfaceC0341a03;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C1755h c1755h;
        C1755h c1755h2;
        B3.a aVar;
        C1755h c1755h3;
        C1755h c1755h4;
        C1159d c1159d;
        boolean z4;
        Object obj4;
        boolean z5;
        C0372q c0372q = (C0372q) obj2;
        int intValue = ((Number) obj3).intValue();
        C3.l.f((v.r) obj, "$this$GlassBox");
        int i5 = intValue & 17;
        o3.z zVar = o3.z.f13166a;
        if (i5 == 16 && c0372q.D()) {
            c0372q.S();
            return zVar;
        }
        Z.l lVar = Z.l.f7932b;
        Z.o F4 = e3.d.F(androidx.compose.foundation.layout.d.f8355c, true, this.f10961n);
        c0372q.X(484824260);
        Object N4 = c0372q.N();
        Object obj5 = C0364m.f5651a;
        if (N4 == obj5) {
            N4 = new C0933w(this.f10962o, null);
            c0372q.h0(N4);
        }
        c0372q.q(false);
        float f5 = 8;
        Z.o l5 = androidx.compose.foundation.layout.a.l(s0.v.a(F4, zVar, (B3.e) N4), f5, 0.0f, 2);
        Z.f fVar = Z.b.f7918x;
        C1556b c1556b = AbstractC1564j.f15674a;
        v.Q a5 = v.P.a(c1556b, fVar, c0372q, 48);
        int i6 = c0372q.f5679P;
        InterfaceC0365m0 n5 = c0372q.n();
        Z.o d5 = Z.a.d(c0372q, l5);
        InterfaceC1757j.f17178l.getClass();
        B3.a aVar2 = C1756i.f17171b;
        boolean z6 = c0372q.f5680a instanceof InterfaceC0348e;
        if (!z6) {
            C0346d.K();
            throw null;
        }
        c0372q.b0();
        if (c0372q.f5678O) {
            c0372q.m(aVar2);
        } else {
            c0372q.k0();
        }
        C1755h c1755h5 = C1756i.f17174e;
        C0346d.Y(c1755h5, c0372q, a5);
        C1755h c1755h6 = C1756i.f17173d;
        C0346d.Y(c1755h6, c0372q, n5);
        C1755h c1755h7 = C1756i.f17175f;
        if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
            AbstractC0703a.l(i6, c0372q, i6, c1755h7);
        }
        C1755h c1755h8 = C1756i.f17172c;
        C0346d.Y(c1755h8, c0372q, d5);
        UiLayout uiLayout = this.f10963p;
        float miniCoverSizeDp = uiLayout.getMiniCoverSizeDp();
        B.d b5 = uiLayout.getMiniRoundCover() ? B.e.f338a : B.e.b(uiLayout.getSongCoverRadiusDp());
        c0372q.X(192873510);
        C1242c c1242c = this.f10964q;
        boolean i7 = c0372q.i(c1242c);
        Object N5 = c0372q.N();
        if (i7 || N5 == obj5) {
            c1755h = c1755h7;
            N5 = new C0929s(c1242c, 0);
            c0372q.h0(N5);
        } else {
            c1755h = c1755h7;
        }
        c0372q.q(false);
        Z.o a6 = androidx.compose.ui.graphics.a.a(lVar, (B3.c) N5);
        int i8 = Song.$stable | 24576;
        Song song = this.f10965r;
        C1755h c1755h9 = c1755h;
        e3.d.y(song, miniCoverSizeDp, a6, b5, 150, c0372q, i8, 0);
        AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.n(lVar, 10));
        Z.o a7 = v.S.a(1.0f);
        c0372q.X(192878568);
        U0 u02 = this.f10966s;
        boolean g5 = c0372q.g(u02);
        Object N6 = c0372q.N();
        if (g5 || N6 == obj5) {
            N6 = new C0926p(u02, 1);
            c0372q.h0(N6);
        }
        c0372q.q(false);
        Z.o g6 = androidx.compose.foundation.layout.a.g(a7, (B3.c) N6);
        c0372q.X(192880987);
        boolean g7 = c0372q.g(u02);
        Object N7 = c0372q.N();
        if (g7 || N7 == obj5) {
            N7 = new C0926p(u02, 2);
            c0372q.h0(N7);
        }
        c0372q.q(false);
        Z.o a8 = androidx.compose.ui.graphics.a.a(g6, (B3.c) N7);
        C1575v a9 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, 0);
        int i9 = c0372q.f5679P;
        InterfaceC0365m0 n6 = c0372q.n();
        Z.o d6 = Z.a.d(c0372q, a8);
        if (!z6) {
            C0346d.K();
            throw null;
        }
        c0372q.b0();
        if (c0372q.f5678O) {
            c0372q.m(aVar2);
        } else {
            c0372q.k0();
        }
        C0346d.Y(c1755h5, c0372q, a9);
        C0346d.Y(c1755h6, c0372q, n6);
        if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i9))) {
            c1755h2 = c1755h9;
            AbstractC0703a.l(i9, c0372q, i9, c1755h2);
        } else {
            c1755h2 = c1755h9;
        }
        C0346d.Y(c1755h8, c0372q, d6);
        String title = song.getTitle();
        C1159d c1159d2 = this.f10968u;
        C1755h c1755h10 = c1755h2;
        O1.b(title, null, c1159d2.f12771d, E3.a.V(14), null, M0.k.f5262s, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q, 199680, 3120, 120786);
        v.Q a10 = v.P.a(c1556b, fVar, c0372q, 48);
        int i10 = c0372q.f5679P;
        InterfaceC0365m0 n7 = c0372q.n();
        Z.o d7 = Z.a.d(c0372q, lVar);
        if (!z6) {
            C0346d.K();
            throw null;
        }
        c0372q.b0();
        if (c0372q.f5678O) {
            aVar = aVar2;
            c0372q.m(aVar);
        } else {
            aVar = aVar2;
            c0372q.k0();
        }
        C0346d.Y(c1755h5, c0372q, a10);
        C0346d.Y(c1755h6, c0372q, n7);
        if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i10))) {
            c1755h3 = c1755h10;
            AbstractC0703a.l(i10, c0372q, i10, c1755h3);
            c1755h4 = c1755h8;
        } else {
            c1755h4 = c1755h8;
            c1755h3 = c1755h10;
        }
        C0346d.Y(c1755h4, c0372q, d7);
        String artist = song.getArtist();
        long V4 = E3.a.V(11);
        if (1.0f <= 0.0d) {
            throw new IllegalArgumentException(("invalid weight 1.0; must be greater than zero").toString());
        }
        C1755h c1755h11 = c1755h3;
        C1755h c1755h12 = c1755h4;
        B3.a aVar3 = aVar;
        O1.b(artist, new LayoutWeightElement(m4.d.n(1.0f, Float.MAX_VALUE), false), c1159d2.f12772e, V4, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q, 3072, 3120, 120816);
        c0372q.X(176302006);
        if (uiLayout.getShowMiniQuality()) {
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.n(lVar, f5));
            c1159d = c1159d2;
            e3.d.x(this.f10969v.getLabel(), c1159d.f12769b, false, c0372q, 0);
        } else {
            c1159d = c1159d2;
        }
        c0372q.q(false);
        c0372q.q(true);
        c0372q.q(true);
        boolean showMiniProgress = uiLayout.getShowMiniProgress();
        U0 u03 = this.f10972y;
        if (showMiniProgress) {
            c0372q.X(1685054164);
            Z.g gVar = Z.b.f7912r;
            Z.o k5 = androidx.compose.foundation.layout.d.k(lVar, 42);
            InterfaceC1616J e5 = AbstractC1569o.e(gVar, false);
            int i11 = c0372q.f5679P;
            InterfaceC0365m0 n8 = c0372q.n();
            Z.o d8 = Z.a.d(c0372q, k5);
            if (!z6) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar3);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h5, c0372q, e5);
            C0346d.Y(c1755h6, c0372q, n8);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i11))) {
                AbstractC0703a.l(i11, c0372q, i11, c1755h11);
            }
            C0346d.Y(c1755h12, c0372q, d8);
            U0 u04 = this.f10970w;
            float p4 = ((Number) ((InterfaceC0341a0) u04).getValue()).longValue() > 0 ? m4.d.p(((float) ((Number) this.f10971x.getValue()).longValue()) / ((float) ((Number) u04.getValue()).longValue()), 0.0f, 1.0f) : 0.0f;
            float f6 = 36;
            Z.o k6 = androidx.compose.foundation.layout.d.k(lVar, f6);
            float f7 = (float) 2.5d;
            c0372q.X(-640228404);
            boolean d9 = c0372q.d(p4);
            Object N8 = c0372q.N();
            if (d9 || N8 == obj5) {
                N8 = new C0930t(p4);
                c0372q.h0(N8);
            }
            c0372q.q(false);
            obj4 = obj5;
            z4 = true;
            V0.a((B3.a) N8, k6, c1159d.f12769b, f7, c1159d.f12775h, 0, 0.0f, c0372q, 3120);
            c0372q.X(-640221924);
            Object N9 = c0372q.N();
            if (N9 == obj4) {
                N9 = new K2.e(8);
                c0372q.h0(N9);
            }
            c0372q.q(false);
            K.P.c((B3.a) N9, androidx.compose.foundation.layout.d.k(lVar, f6), false, null, null, V.f.b(-1914183939, new C0934x(0, (InterfaceC0341a0) u03, c1159d), c0372q), c0372q, 196662, 28);
            c0372q.q(true);
            c0372q.q(false);
        } else {
            z4 = true;
            obj4 = obj5;
            c0372q.X(1685755787);
            c0372q.X(192927613);
            Object N10 = c0372q.N();
            if (N10 == obj4) {
                N10 = new K2.e(9);
                c0372q.h0(N10);
            }
            c0372q.q(false);
            K.P.c((B3.a) N10, null, false, null, null, V.f.b(321717952, new C0934x(1, (InterfaceC0341a0) u03, c1159d), c0372q), c0372q, 196614, 30);
            c0372q.q(false);
        }
        c0372q.X(192933810);
        if (uiLayout.getShowMiniQueue()) {
            c0372q.X(192935548);
            z5 = z4;
            w0 w0Var = this.f10967t;
            boolean i12 = c0372q.i(w0Var);
            Object N11 = c0372q.N();
            if (i12 || N11 == obj4) {
                N11 = new UiActionDispatcher(4, w0Var);
                c0372q.h0(N11);
            }
            c0372q.q(false);
            K.P.c((B3.a) N11, null, false, null, null, V.f.b(-1529485970, new C0935y(c1159d, 0), c0372q), c0372q, 196608, 30);
        } else {
            z5 = z4;
        }
        c0372q.q(false);
        c0372q.q(z5);
        return zVar;
    }
}
