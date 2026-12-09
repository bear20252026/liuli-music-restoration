/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】k3.C0924n
 */
package k3;

import L2.CookieProvider;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N.U0;
import androidx.compose.foundation.layout.FillElement;
import com.liuli.music.data.Song;
import com.liuli.music.data.UiLayout;
import f1.AbstractC0703a;
import n3.C1158c;
import o.AbstractC1166E;
import o.C1171J;
import o.C1172K;
import o.C1185Y;
import p.A0;
import p.AbstractC1244d;
import p.C1251g0;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1575v;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.InterfaceC1757j;

/* renamed from: k3.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0924n implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ UiLayout f10897n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ w0 f10898o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f10899p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ U0 f10900q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C1158c f10901r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ String f10902s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ B2.M f10903t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f10904u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ U0 f10905v;

    public C0924n(UiLayout uiLayout, w0 w0Var, boolean z4, InterfaceC0341a0 interfaceC0341a0, C1158c c1158c, String str, B2.M m2, boolean z5, InterfaceC0341a0 interfaceC0341a02) {
        this.f10897n = uiLayout;
        this.f10898o = w0Var;
        this.f10899p = z4;
        this.f10900q = interfaceC0341a0;
        this.f10901r = c1158c;
        this.f10902s = str;
        this.f10903t = m2;
        this.f10904u = z5;
        this.f10905v = interfaceC0341a02;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C1755h c1755h;
        String str;
        w0 w0Var;
        Object obj3;
        C1158c c1158c;
        B2.M m2;
        U0 u02;
        C1755h c1755h2;
        C0924n c0924n;
        int i5;
        C0372q c0372q = (C0372q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            Z.l lVar = Z.l.f7932b;
            FillElement fillElement = androidx.compose.foundation.layout.d.f8355c;
            Z.g gVar = Z.b.f7908n;
            InterfaceC1616J e5 = AbstractC1569o.e(gVar, false);
            int i6 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, fillElement);
            InterfaceC1757j.f17178l.getClass();
            B3.a aVar = C1756i.f17171b;
            boolean z4 = c0372q.f5680a instanceof InterfaceC0348e;
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C1755h c1755h3 = C1756i.f17174e;
            C0346d.Y(c1755h3, c0372q, e5);
            C1755h c1755h4 = C1756i.f17173d;
            C0346d.Y(c1755h4, c0372q, n5);
            C1755h c1755h5 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                AbstractC0703a.l(i6, c0372q, i6, c1755h5);
            }
            C1755h c1755h6 = C1756i.f17172c;
            C0346d.Y(c1755h6, c0372q, d5);
            androidx.compose.foundation.layout.b bVar = androidx.compose.foundation.layout.b.f8350a;
            U0 u03 = this.f10900q;
            e3.d.c((Song) u03.getValue(), null, this.f10897n.getBackdropDim() * 1.15f, c0372q, Song.$stable, 2);
            v.Q a5 = v.P.a(AbstractC1564j.f15674a, Z.b.f7917w, c0372q, 0);
            int i7 = c0372q.f5679P;
            InterfaceC0365m0 n6 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q, fillElement);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h3, c0372q, a5);
            C0346d.Y(c1755h4, c0372q, n6);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                c1755h = c1755h5;
                AbstractC0703a.l(i7, c0372q, i7, c1755h);
            } else {
                c1755h = c1755h5;
            }
            C0346d.Y(c1755h6, c0372q, d6);
            c0372q.X(1921513718);
            C1158c c1158c2 = this.f10901r;
            boolean z5 = c1158c2.f12764b;
            Object obj4 = C0364m.f5651a;
            w0 w0Var2 = this.f10898o;
            String str2 = this.f10902s;
            C1755h c1755h7 = c1755h;
            B2.M m5 = this.f10903t;
            if (z5) {
                c0372q.X(1921517664);
                boolean i8 = c0372q.i(m5);
                Object N4 = c0372q.N();
                if (i8 || N4 == obj4) {
                    N4 = new C0920j(m5, 0);
                    c0372q.h0(N4);
                }
                c0372q.q(false);
                B3.c cVar = (B3.c) ((C3.j) N4);
                c0372q.X(1921519217);
                boolean i9 = c0372q.i(w0Var2);
                Object N5 = c0372q.N();
                if (i9 || N5 == obj4) {
                    N5 = new UiActionDispatcher(0, w0Var2);
                    c0372q.h0(N5);
                }
                B3.a aVar2 = (B3.a) N5;
                c0372q.q(false);
                c0372q.X(1921521365);
                boolean i10 = c0372q.i(w0Var2);
                m2 = m5;
                Object N6 = c0372q.N();
                if (i10 || N6 == obj4) {
                    N6 = new UiActionDispatcher(1, w0Var2);
                    c0372q.h0(N6);
                }
                c0372q.q(false);
                w0Var = w0Var2;
                str = str2;
                obj3 = obj4;
                c1158c = c1158c2;
                u02 = u03;
                c1755h2 = c1755h7;
                MainScreen.d(str2, cVar, aVar2, (B3.a) N6, c0372q, 0);
            } else {
                str = str2;
                w0Var = w0Var2;
                obj3 = obj4;
                c1158c = c1158c2;
                m2 = m5;
                u02 = u03;
                c1755h2 = c1755h7;
            }
            c0372q.q(false);
            Z.o i11 = v.S.a(1.0f).i(androidx.compose.foundation.layout.d.f8354b);
            InterfaceC1616J e6 = AbstractC1569o.e(gVar, false);
            int i12 = c0372q.f5679P;
            InterfaceC0365m0 n7 = c0372q.n();
            Z.o d7 = Z.a.d(c0372q, i11);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h3, c0372q, e6);
            C0346d.Y(c1755h4, c0372q, n7);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i12))) {
                AbstractC0703a.l(i12, c0372q, i12, c1755h2);
            }
            C0346d.Y(c1755h6, c0372q, d7);
            c0372q.X(238086238);
            Object N7 = c0372q.N();
            if (N7 == obj3) {
                N7 = new CookieProvider(22);
                c0372q.h0(N7);
            }
            B3.c cVar2 = (B3.c) N7;
            Object c5 = B1.s.c(238096130, c0372q, false);
            if (c5 == obj3) {
                c5 = new CookieProvider(23);
                c0372q.h0(c5);
            }
            B3.c cVar3 = (B3.c) c5;
            Object c6 = B1.s.c(238106072, c0372q, false);
            if (c6 == obj3) {
                c6 = new CookieProvider(24);
                c0372q.h0(c6);
            }
            B3.c cVar4 = (B3.c) c6;
            Object c7 = B1.s.c(238109721, c0372q, false);
            if (c7 == obj3) {
                c7 = new CookieProvider(25);
                c0372q.h0(c7);
            }
            B3.c cVar5 = (B3.c) c7;
            Object c8 = B1.s.c(238113978, c0372q, false);
            if (c8 == obj3) {
                c8 = new CookieProvider(26);
                c0372q.h0(c8);
            }
            c0372q.q(false);
            w0 w0Var3 = w0Var;
            Object obj5 = obj3;
            android.support.v4.media.session.b.c(m2, null, null, null, cVar2, cVar3, cVar4, cVar5, null, (B3.c) c8, c0372q, 115015728, 6);
            Z.g gVar2 = Z.b.f7915u;
            Z.o d8 = androidx.compose.foundation.layout.d.d(bVar.a(lVar, gVar2), 1.0f);
            C1575v a6 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7905A, c0372q, 48);
            int i13 = c0372q.f5679P;
            InterfaceC0365m0 n8 = c0372q.n();
            Z.o d9 = Z.a.d(c0372q, d8);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h3, c0372q, a6);
            C0346d.Y(c1755h4, c0372q, n8);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i13))) {
                AbstractC0703a.l(i13, c0372q, i13, c1755h2);
            }
            C0346d.Y(c1755h6, c0372q, d9);
            boolean z6 = ((Song) u02.getValue()) != null;
            c0372q.X(-1020526311);
            Object N8 = c0372q.N();
            if (N8 == obj5) {
                N8 = new CookieProvider(21);
                c0372q.h0(N8);
            }
            c0372q.q(false);
            C1171J a7 = AbstractC1166E.g((B3.c) N8).a(AbstractC1166E.b(null, 3));
            c0372q.X(-1020524871);
            Object N9 = c0372q.N();
            if (N9 == obj5) {
                N9 = new CookieProvider(21);
                c0372q.h0(N9);
            }
            c0372q.q(false);
            C1158c c1158c3 = c1158c;
            androidx.compose.animation.a.c(z6, null, a7, AbstractC1166E.h((B3.c) N9).a(AbstractC1166E.c(null, 3)), null, V.f.b(-1317637933, new PlaylistDetailScreen(c1158c3, 0, w0Var3), c0372q), c0372q, 1600518);
            if (c1158c3.f12764b) {
                c0924n = this;
                i5 = 6;
                c0372q.X(-1570202174);
                AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(AbstractC1557c.f(lVar), 6));
                c0372q.q(false);
            } else {
                c0372q.X(-1571002408);
                A0 r5 = AbstractC1244d.r(280, 0, null, 6);
                Z.f fVar = Z.b.f7919y;
                C1171J a8 = AbstractC1166E.a(r5, fVar, 12).a(AbstractC1166E.b(AbstractC1244d.r(180, 0, null, 6), 2));
                C1172K a9 = AbstractC1166E.f(AbstractC1244d.r(280, 0, null, 6), fVar, 12).a(AbstractC1166E.c(AbstractC1244d.r(180, 0, null, 6), 2));
                V.a b5 = V.f.b(-524476498, new PlaylistDetailScreen(str, 1, m2), c0372q);
                c0924n = this;
                boolean z7 = c0924n.f10904u;
                i5 = 6;
                androidx.compose.animation.a.c(z7, null, a8, a9, null, b5, c0372q, 1600518);
                if (!z7) {
                    AbstractC1557c.b(c0372q, AbstractC1557c.f(lVar));
                }
                c0372q.q(false);
            }
            B1.s.q(c0372q, true, true, true);
            boolean booleanValue = ((Boolean) w0Var3.f10950c.getValue()).booleanValue();
            C1251g0 q5 = AbstractC1244d.q(0.86f, 380.0f, null, 4);
            c0372q.X(1092424220);
            Object N10 = c0372q.N();
            if (N10 == obj5) {
                N10 = new CookieProvider(21);
                c0372q.h0(N10);
            }
            c0372q.q(false);
            C1171J a10 = new C1171J(new o.a0(null, new C1185Y(new C2.H(8, (B3.c) N10), q5), null, null, false, null, 61)).a(AbstractC1166E.b(AbstractC1244d.r(200, 0, null, i5), 2));
            A0 r6 = AbstractC1244d.r(320, 0, null, i5);
            c0372q.X(1092426876);
            Object N11 = c0372q.N();
            if (N11 == obj5) {
                N11 = new CookieProvider(21);
                c0372q.h0(N11);
            }
            c0372q.q(false);
            androidx.compose.animation.a.b(booleanValue, null, a10, new C1172K(new o.a0(null, new C1185Y(new C2.H(10, (B3.c) N11), r6), null, null, false, null, 61)).a(AbstractC1166E.c(AbstractC1244d.r(300, 0, null, i5), 2)), null, V.f.b(1303628147, new C0922l(0, w0Var3), c0372q), c0372q, 200064);
            l3.w0.p(0, c0372q);
            androidx.compose.animation.a.b(c0924n.f10899p, null, AbstractC1166E.b(null, 3), AbstractC1166E.c(AbstractC1244d.r(600, 0, null, i5), 2).a(AbstractC1166E.e(AbstractC1244d.r(600, 0, null, i5), 1.08f, 4)), null, V.f.b(699576362, new RankingSection(0, (InterfaceC0341a0) c0924n.f10905v), c0372q), c0372q, 200064);
            c0372q.X(1092438204);
            if (((t0) w0Var3.f10949b.getValue()) == null) {
                v0 v0Var = (v0) w0Var3.f10952e.getValue();
                c0372q.X(1092442347);
                boolean i14 = c0372q.i(w0Var3);
                Object N12 = c0372q.N();
                if (i14 || N12 == obj5) {
                    N12 = new C0919i(0, w0Var3);
                    c0372q.h0(N12);
                }
                c0372q.q(false);
                e3.d.A(v0Var, (B3.c) N12, bVar.a(lVar, gVar2), 0.0f, c0372q, 0, 8);
            }
            c0372q.q(false);
            c0372q.q(true);
        }
        return o3.z.f13166a;
    }
}
