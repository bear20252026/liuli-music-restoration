/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】账号与登录页：账号池、网页验证码登录、Cookie 粘贴与测试
 * 【判断依据】界面文案 "网易云音乐" "QQ音乐" "酷狗音乐"
 * 【原始类名】l3.w0
 */
package l3;

import C.C0077h0;
import C.C0079i0;
import K.A1;
import K.AbstractC0286v0;
import K.AbstractC0293z;
import K.B0;
import K.C0240f1;
import K.C0246h1;
import K.C0267o1;
import K.C0289x;
import K.I0;
import K.I1;
import K.K1;
import K.O1;
import N.C0346d;
import N.C0349e0;
import N.C0351f0;
import N.C0357i0;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.C0387y;
import N.C0389z;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N.V0;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import a.AbstractC0474a;
import a4.ShareCardBuilder;
import android.content.Context;
import android.media.AudioManager;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.liuli.music.data.AccountRepo;
import com.liuli.music.data.AppIconPack;
import com.liuli.music.data.AppSettings;
import com.liuli.music.data.CookieAccount;
import com.liuli.music.data.PlatformAccounts;
import com.liuli.music.data.Quality;
import com.liuli.music.data.RepeatMode;
import com.liuli.music.data.VisualAssets;
import e4.PlaylistImportScreen;
import f1.AbstractC0703a;
import g0.C0743u;
import i3.ServiceLocator;
import j3.C0860g;
import j3.C0863j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import k3.C0913c;
import k3.UiActionDispatcher;
import k3.PlaylistDetailScreen;
import k3.C0926p;
import k3.C0934x;
import k3.C0935y;
import m0.AbstractC1017F;
import m0.C1024d;
import m0.C1025e;
import m3.C1106o0;
import n3.AppTheme;
import n3.C1159d;
import o.AbstractC1179S;
import p3.AbstractC1307o;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1556b;
import v.C1558d;
import v.C1561g;
import v.C1575v;
import w.AbstractC1593A;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public abstract class w0 {
    public static final C1025e A(RepeatMode repeatMode) {
        C1025e c1025e;
        C3.l.f(repeatMode, "mode");
        int i5 = v0.f11362b[repeatMode.ordinal()];
        if (i5 == 1) {
            c1025e = m4.d.f12668g;
            if (c1025e == null) {
                C1024d c1024d = new C1024d("Rounded.Repeat", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i6 = AbstractC1017F.f11676a;
                g0.U u4 = new g0.U(C0743u.f9682b);
                L1.c cVar = new L1.c(3);
                cVar.r(7.0f, 7.0f);
                cVar.o(10.0f);
                cVar.w(1.79f);
                cVar.l(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
                cVar.q(2.79f, -2.79f);
                cVar.l(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
                cVar.q(-2.79f, -2.79f);
                cVar.l(-0.31f, -0.31f, -0.85f, -0.09f, -0.85f, 0.36f);
                cVar.p(17.0f, 5.0f);
                cVar.p(6.0f, 5.0f);
                cVar.l(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                cVar.w(4.0f);
                cVar.l(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                cVar.t(1.0f, -0.45f, 1.0f, -1.0f);
                cVar.p(7.0f, 7.0f);
                cVar.j();
                cVar.r(17.0f, 17.0f);
                cVar.p(7.0f, 17.0f);
                cVar.w(-1.79f);
                cVar.l(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
                cVar.q(-2.79f, 2.79f);
                cVar.l(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
                cVar.q(2.79f, 2.79f);
                cVar.l(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.36f);
                cVar.p(7.0f, 19.0f);
                cVar.o(11.0f);
                cVar.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                cVar.w(-4.0f);
                cVar.l(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                cVar.t(-1.0f, 0.45f, -1.0f, 1.0f);
                cVar.w(3.0f);
                cVar.j();
                C1024d.a(c1024d, cVar.f4874n, u4);
                C1025e b5 = c1024d.b();
                m4.d.f12668g = b5;
                return b5;
            }
        } else {
            if (i5 != 2) {
                if (i5 != 3) {
                    throw new RuntimeException();
                }
                C1025e c1025e2 = AbstractC0474a.f8042h;
                if (c1025e2 != null) {
                    return c1025e2;
                }
                C1024d c1024d2 = new C1024d("Rounded.Shuffle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i7 = AbstractC1017F.f11676a;
                g0.U u5 = new g0.U(C0743u.f9682b);
                L1.c cVar2 = new L1.c(3);
                cVar2.r(10.59f, 9.17f);
                cVar2.p(6.12f, 4.7f);
                cVar2.l(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                cVar2.l(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                cVar2.q(4.46f, 4.46f);
                cVar2.q(1.42f, -1.4f);
                cVar2.j();
                cVar2.r(15.35f, 4.85f);
                cVar2.q(1.19f, 1.19f);
                cVar2.p(4.7f, 17.88f);
                cVar2.l(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                cVar2.l(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                cVar2.p(17.96f, 7.46f);
                cVar2.q(1.19f, 1.19f);
                cVar2.l(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.36f);
                cVar2.p(20.0f, 4.5f);
                cVar2.l(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
                cVar2.o(-3.79f);
                cVar2.l(-0.45f, 0.0f, -0.67f, 0.54f, -0.36f, 0.85f);
                cVar2.j();
                cVar2.r(14.83f, 13.41f);
                cVar2.q(-1.41f, 1.41f);
                cVar2.q(3.13f, 3.13f);
                cVar2.q(-1.2f, 1.2f);
                cVar2.l(-0.31f, 0.31f, -0.09f, 0.85f, 0.36f, 0.85f);
                cVar2.o(3.79f);
                cVar2.l(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
                cVar2.w(-3.79f);
                cVar2.l(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
                cVar2.q(-1.19f, 1.19f);
                cVar2.q(-3.13f, -3.14f);
                cVar2.j();
                C1024d.a(c1024d2, cVar2.f4874n, u5);
                C1025e b6 = c1024d2.b();
                AbstractC0474a.f8042h = b6;
                return b6;
            }
            c1025e = m4.l.f12696j;
            if (c1025e == null) {
                C1024d c1024d3 = new C1024d("Rounded.RepeatOne", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i8 = AbstractC1017F.f11676a;
                g0.U u6 = new g0.U(C0743u.f9682b);
                L1.c cVar3 = new L1.c(3);
                cVar3.r(7.0f, 7.0f);
                cVar3.o(10.0f);
                cVar3.w(1.79f);
                cVar3.l(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
                cVar3.q(2.79f, -2.79f);
                cVar3.l(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
                cVar3.q(-2.79f, -2.79f);
                cVar3.l(-0.31f, -0.31f, -0.85f, -0.09f, -0.85f, 0.36f);
                cVar3.p(17.0f, 5.0f);
                cVar3.p(6.0f, 5.0f);
                cVar3.l(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                cVar3.w(4.0f);
                cVar3.l(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                cVar3.t(1.0f, -0.45f, 1.0f, -1.0f);
                cVar3.p(7.0f, 7.0f);
                cVar3.j();
                cVar3.r(17.0f, 17.0f);
                cVar3.p(7.0f, 17.0f);
                cVar3.w(-1.79f);
                cVar3.l(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
                cVar3.q(-2.79f, 2.79f);
                cVar3.l(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
                cVar3.q(2.79f, 2.79f);
                cVar3.l(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.36f);
                cVar3.p(7.0f, 19.0f);
                cVar3.o(11.0f);
                cVar3.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                cVar3.w(-4.0f);
                cVar3.l(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                cVar3.t(-1.0f, 0.45f, -1.0f, 1.0f);
                cVar3.w(3.0f);
                cVar3.j();
                cVar3.r(13.0f, 14.25f);
                cVar3.p(13.0f, 9.81f);
                cVar3.l(0.0f, -0.45f, -0.36f, -0.81f, -0.81f, -0.81f);
                cVar3.l(-0.13f, 0.0f, -0.25f, 0.03f, -0.36f, 0.09f);
                cVar3.q(-1.49f, 0.74f);
                cVar3.l(-0.21f, 0.1f, -0.34f, 0.32f, -0.34f, 0.55f);
                cVar3.l(0.0f, 0.34f, 0.28f, 0.62f, 0.62f, 0.62f);
                cVar3.o(0.88f);
                cVar3.w(3.25f);
                cVar3.l(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
                cVar3.t(0.75f, -0.34f, 0.75f, -0.75f);
                cVar3.j();
                C1024d.a(c1024d3, cVar3.f4874n, u6);
                C1025e b7 = c1024d3.b();
                m4.l.f12696j = b7;
                return b7;
            }
        }
        return c1025e;
    }

    public static final void a(boolean z4, B3.c cVar, C0372q c0372q, int i5) {
        int i6;
        C3.l.f(cVar, "onChange");
        c0372q.Z(833523964);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.h(z4) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(cVar) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            long j5 = c1159d.f12769b;
            long j6 = C0743u.f9683c;
            long j7 = C0743u.f9686f;
            float f5 = M.l.f5150a;
            long c5 = AbstractC0293z.c(11, c0372q);
            long c6 = AbstractC0293z.c(24, c0372q);
            long c7 = AbstractC0293z.c(24, c0372q);
            long c8 = AbstractC0293z.c(39, c0372q);
            long c9 = C0743u.c(1.0f, AbstractC0293z.c(35, c0372q));
            V0 v0 = AbstractC0293z.f4286a;
            androidx.compose.material3.a.a(z4, cVar, null, null, false, new I1(j6, j5, j7, c5, c6, c1159d.f12774g, c7, c8, g0.L.m(c9, ((C0289x) c0372q.l(v0)).f4253p), g0.L.m(C0743u.c(0.12f, AbstractC0293z.c(18, c0372q)), ((C0289x) c0372q.l(v0)).f4253p), j7, g0.L.m(C0743u.c(0.38f, AbstractC0293z.c(18, c0372q)), ((C0289x) c0372q.l(v0)).f4253p), g0.L.m(C0743u.c(0.38f, AbstractC0293z.c(18, c0372q)), ((C0289x) c0372q.l(v0)).f4253p), g0.L.m(C0743u.c(0.12f, AbstractC0293z.c(39, c0372q)), ((C0289x) c0372q.l(v0)).f4253p), g0.L.m(C0743u.c(0.12f, AbstractC0293z.c(18, c0372q)), ((C0289x) c0372q.l(v0)).f4253p), g0.L.m(C0743u.c(0.38f, AbstractC0293z.c(39, c0372q)), ((C0289x) c0372q.l(v0)).f4253p)), null, c0372q, i6 & 126);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1106o0(z4, cVar, i5);
        }
    }

    public static final void b(int i5, C0372q c0372q) {
        Z.o d5;
        InterfaceC0341a0 interfaceC0341a0;
        Z.o F4;
        String str;
        Object obj;
        String str2;
        String str3;
        InterfaceC0417w interfaceC0417w;
        Object obj2;
        k3.w0 w0Var;
        final X.v vVar;
        float f5;
        final X.v vVar2;
        Z.e eVar;
        Object obj3;
        Z.f fVar;
        Z.l lVar;
        C0372q c0372q2;
        InterfaceC0417w interfaceC0417w2;
        k3.w0 w0Var2;
        String str4;
        X.v vVar3;
        float f6;
        Z.f fVar2;
        Object obj4;
        String str5;
        Z.o d6;
        long c5;
        float f7;
        String t4;
        C1159d c1159d;
        long d7;
        long j5;
        CookieAccount cookieAccount;
        String str6;
        String str7;
        k3.w0 w0Var3;
        Z.o d8;
        int i6;
        X.v vVar4;
        c0372q.Z(1213826976);
        if (i5 == 0 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d2 = (C1159d) c0372q.l(AppTheme.f12781b);
            k3.w0 w0Var4 = (k3.w0) c0372q.l(k3.x0.f10956a);
            Object obj5 = (Context) c0372q.l(AndroidCompositionLocals_androidKt.f8490b);
            InterfaceC0341a0 w4 = C0346d.w(ServiceLocator.a().getState(), c0372q);
            Object N4 = c0372q.N();
            Object obj6 = C0364m.f5651a;
            if (N4 == obj6) {
                Object c0387y = new C0387y(C0346d.B(c0372q));
                c0372q.h0(c0387y);
                N4 = c0387y;
            }
            InterfaceC0417w interfaceC0417w3 = ((C0387y) N4).f5790n;
            List<o3.p> W4 = AbstractC1307o.W(new o3.p("netease", "网易云音乐", "MUSIC_U=xxx; __csrf=xxx; ..."), new o3.p("qq", "QQ音乐", "uin=o123456; skey=xxx; ..."), new o3.p("kugou", "酷狗音乐", "kg_mid=xxx; ..."), new o3.p("kuwo", "酷我音乐", "kwmid=xxx; ..."));
            c0372q.X(243948523);
            Object N5 = c0372q.N();
            if (N5 == obj6) {
                N5 = C0346d.Q("", N.V.f5595s);
                c0372q.h0(N5);
            }
            InterfaceC0341a0 interfaceC0341a02 = (InterfaceC0341a0) N5;
            Object c6 = B1.s.c(243950780, c0372q, false);
            if (c6 == obj6) {
                c6 = new X.v();
                c0372q.h0(c6);
            }
            X.v vVar5 = (X.v) c6;
            Object c7 = B1.s.c(243954429, c0372q, false);
            if (c7 == obj6) {
                c7 = new X.v();
                c0372q.h0(c7);
            }
            X.v vVar6 = (X.v) c7;
            c0372q.q(false);
            InterfaceC0417w interfaceC0417w4 = interfaceC0417w3;
            Object obj7 = obj5;
            k3.w0 w0Var5 = w0Var4;
            q("账号与登录", "账号池 · 网页验证码登录 / 粘贴 Cookie，一键测试可用性", null, c0372q, 54, 4);
            Z.l lVar2 = Z.l.f7932b;
            Z.o l5 = androidx.compose.foundation.layout.a.l(e4.l.Q(androidx.compose.foundation.layout.d.d(lVar2, 1.0f), e4.l.L(c0372q)), 20, 0.0f, 2);
            C1558d c1558d = AbstractC1564j.f15676c;
            Z.e eVar2 = Z.b.f7920z;
            C1575v a5 = AbstractC1573t.a(c1558d, eVar2, c0372q, 0);
            int i7 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d9 = Z.a.d(c0372q, l5);
            InterfaceC1757j.f17178l.getClass();
            B3.a aVar = C1756i.f17171b;
            if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C0346d.Y(C1756i.f17174e, c0372q, a5);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d9);
            Z.e eVar3 = eVar2;
            C1159d c1159d3 = c1159d2;
            float f8 = 8;
            Object obj8 = obj6;
            X.v vVar7 = vVar6;
            InterfaceC0341a0 interfaceC0341a03 = interfaceC0341a02;
            X.v vVar8 = vVar5;
            float f9 = f8;
            Z.l lVar3 = lVar2;
            int i8 = 12;
            O1.b("可以直接点「网页验证码登录」，在 App 内打开平台官方登录页完成短信验证码 / 扫码；登录成功后点右上角「保存登录」。也可以继续用浏览器/客户端登录后粘贴整行 Cookie。点平台卡片展开账号池，可保存多个账号、切换当前生效、逐条测试。Cookie 只存本机。", androidx.compose.foundation.layout.a.l(lVar2, 0.0f, f8, 1), c1159d2.f12773f, E3.a.V(12), null, null, null, 0L, null, null, E3.a.V(18), 0, false, 0, 0, null, null, c0372q, 3126, 6, 130032);
            C0372q c0372q3 = c0372q;
            c0372q3.X(-1182192694);
            for (o3.p pVar : W4) {
                String str8 = (String) pVar.f13154n;
                String str9 = (String) pVar.f13155o;
                String str10 = (String) pVar.f13156p;
                List<CookieAccount> pool = ((PlatformAccounts) w4.getValue()).pool(str8);
                String activeId = ((PlatformAccounts) w4.getValue()).activeId(str8);
                boolean a6 = C3.l.a((String) interfaceC0341a03.getValue(), str8);
                X.v vVar9 = vVar8;
                String str11 = (String) vVar9.get(str8);
                String str12 = str11 == null ? "" : str11;
                Z.l lVar4 = lVar3;
                float f10 = 6;
                float f11 = 16;
                Z.o n6 = AbstractC0474a.n(androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(lVar4, 1.0f), 0.0f, f10, 1), B.e.b(f11));
                C1159d c1159d4 = c1159d3;
                long j6 = c1159d4.f12774g;
                Z.o c8 = androidx.compose.foundation.a.c(n6, C0743u.c(C0743u.e(j6) * 1.4f, j6));
                float f12 = 1;
                Z.o j7 = androidx.compose.foundation.layout.a.j(e3.d.D(c8, f12, c1159d4.c(), B.e.b(f11)), 14);
                C1558d c1558d2 = AbstractC1564j.f15676c;
                Z.e eVar4 = eVar3;
                C1575v a7 = AbstractC1573t.a(c1558d2, eVar4, c0372q3, 0);
                int I = C0346d.I(c0372q);
                InterfaceC0365m0 z4 = c0372q.z();
                Z.o d10 = Z.a.d(c0372q3, j7);
                InterfaceC1757j.f17178l.getClass();
                B3.a a8 = C1756i.a();
                final String str13 = str12;
                if (!(c0372q.y() instanceof InterfaceC0348e)) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q.C()) {
                    c0372q3.m(a8);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(C1756i.c(), c0372q3, a7);
                C0346d.Y(C1756i.e(), c0372q3, z4);
                C1755h b5 = C1756i.b();
                if (c0372q.C() || !C3.l.a(c0372q.N(), Integer.valueOf(I))) {
                    AbstractC0703a.l(I, c0372q3, I, b5);
                }
                C0346d.Y(C1756i.d(), c0372q3, d10);
                d5 = androidx.compose.foundation.layout.d.d(lVar4, 1.0f);
                c0372q3.X(-1594781651);
                boolean h5 = c0372q3.h(a6) | c0372q3.g(str8);
                Object N6 = c0372q.N();
                Object obj9 = obj8;
                if (h5 || N6 == obj9) {
                    interfaceC0341a0 = interfaceC0341a03;
                    N6 = new DownloadedToastAction(0, str8, interfaceC0341a0, a6);
                    c0372q3.h0(N6);
                } else {
                    interfaceC0341a0 = interfaceC0341a03;
                }
                c0372q.t();
                F4 = e3.d.F(d5, true, (B3.a) N6);
                Z.f fVar3 = Z.b.f7918x;
                v.Q a9 = v.P.a(AbstractC1564j.f15674a, fVar3, c0372q3, 48);
                int I4 = C0346d.I(c0372q);
                InterfaceC0365m0 z5 = c0372q.z();
                Z.o d11 = Z.a.d(c0372q3, F4);
                B3.a a10 = C1756i.a();
                InterfaceC0341a0 interfaceC0341a04 = interfaceC0341a0;
                if (!(c0372q.y() instanceof InterfaceC0348e)) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q.C()) {
                    c0372q3.m(a10);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(C1756i.c(), c0372q3, a9);
                C0346d.Y(C1756i.e(), c0372q3, z5);
                C1755h b6 = C1756i.b();
                if (c0372q.C() || !C3.l.a(c0372q.N(), Integer.valueOf(I4))) {
                    AbstractC0703a.l(I4, c0372q3, I4, b6);
                }
                C0346d.Y(C1756i.d(), c0372q3, d11);
                Z.o a11 = v.S.a(1.0f);
                C1575v a12 = AbstractC1573t.a(c1558d2, eVar4, c0372q3, 0);
                int I5 = C0346d.I(c0372q);
                InterfaceC0365m0 z6 = c0372q.z();
                Z.o d12 = Z.a.d(c0372q3, a11);
                B3.a a13 = C1756i.a();
                if (!(c0372q.y() instanceof InterfaceC0348e)) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q.C()) {
                    c0372q3.m(a13);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(C1756i.c(), c0372q3, a12);
                C0346d.Y(C1756i.e(), c0372q3, z6);
                C1755h b7 = C1756i.b();
                if (c0372q.C() || !C3.l.a(c0372q.N(), Integer.valueOf(I5))) {
                    AbstractC0703a.l(I5, c0372q3, I5, b7);
                }
                C0346d.Y(C1756i.d(), c0372q3, d12);
                long a14 = pool.isEmpty() ^ true ? c1159d4.a() : c1159d4.f();
                long V4 = E3.a.V(15);
                M0.k kVar = M0.k.f5258o;
                float f13 = f10;
                c1159d3 = c1159d4;
                Z.f fVar4 = fVar3;
                Z.e eVar5 = eVar4;
                String str14 = str9;
                String str15 = activeId;
                float f14 = f12;
                Object obj10 = obj9;
                String str16 = str8;
                O1.b(str14, null, a14, V4, null, m4.l.A(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 199680, 0, 131026);
                Iterator<T> it = pool.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = str15;
                        obj = null;
                        break;
                    } else {
                        obj = it.next();
                        str = str15;
                        if (C3.l.a(((CookieAccount) obj).getId(), str)) {
                            break;
                        } else {
                            str15 = str;
                        }
                    }
                }
                CookieAccount cookieAccount2 = (CookieAccount) obj;
                if (pool.isEmpty()) {
                    str3 = "0 个账号 · 未登录";
                } else {
                    int size = pool.size();
                    if (cookieAccount2 == null || (str2 = cookieAccount2.getLabel()) == null) {
                        str2 = "无";
                    }
                    str3 = size + " 个账号 · 当前：" + str2;
                }
                String str17 = str;
                O1.b(str3, null, c1159d3.g(), E3.a.U(11.5d), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3072, 0, 131058);
                c0372q.s();
                K.L.a(a6 ? E3.a.R() : J2.a.c0(), a6 ? "收起" : "展开", null, c1159d3.g(), c0372q, 0, 4);
                c0372q.s();
                c0372q.X(-1594739440);
                if (a6) {
                    float f15 = 10;
                    AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar4, f15));
                    boolean isEmpty = pool.isEmpty();
                    Z.f fVar5 = Z.b.f7917w;
                    if (isEmpty) {
                        c0372q.X(2102589093);
                        fVar = fVar5;
                        lVar = lVar4;
                        O1.b("账号池为空，先在下面粘贴一个 Cookie 添加。", androidx.compose.foundation.layout.a.l(lVar4, 0.0f, 4, 1), c1159d3.g(), E3.a.V(i8), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3126, 0, 131056);
                        c0372q.t();
                        c0372q2 = c0372q;
                        interfaceC0417w2 = interfaceC0417w4;
                        w0Var2 = w0Var5;
                        str4 = str14;
                        vVar3 = vVar7;
                        f6 = f13;
                        fVar2 = fVar4;
                        eVar = eVar5;
                        obj4 = obj10;
                        str5 = str16;
                    } else {
                        fVar = fVar5;
                        lVar = lVar4;
                        C0372q c0372q4 = c0372q;
                        c0372q4.X(2102977461);
                        for (final CookieAccount cookieAccount3 : pool) {
                            String str18 = str17;
                            boolean a15 = C3.l.a(cookieAccount3.getId(), str18);
                            X.v vVar10 = vVar7;
                            boolean a16 = C3.l.a(vVar10.get(cookieAccount3.getId()), Boolean.TRUE);
                            d6 = androidx.compose.foundation.layout.d.d(lVar, 1.0f);
                            float f16 = f13;
                            float f17 = i8;
                            Z.o c9 = androidx.compose.foundation.a.c(AbstractC0474a.n(androidx.compose.foundation.layout.a.l(d6, 0.0f, f16, 1), B.e.b(f17)), a15 ? C0743u.c(0.12f, c1159d3.a()) : C0743u.f9686f);
                            if (a15) {
                                c5 = c1159d3.a();
                                f7 = 0.5f;
                            } else {
                                c5 = c1159d3.c();
                                f7 = 0.4f;
                            }
                            long c10 = C0743u.c(f7, c5);
                            float f18 = f14;
                            Z.o j8 = androidx.compose.foundation.layout.a.j(e3.d.D(c9, f18, c10, B.e.b(f17)), f15);
                            Z.e eVar6 = eVar5;
                            C1575v a17 = AbstractC1573t.a(AbstractC1564j.f15676c, eVar6, c0372q4, 0);
                            int I6 = C0346d.I(c0372q);
                            InterfaceC0365m0 z7 = c0372q.z();
                            Z.o d13 = Z.a.d(c0372q4, j8);
                            InterfaceC1757j.f17178l.getClass();
                            B3.a a18 = C1756i.a();
                            if (!(c0372q.y() instanceof InterfaceC0348e)) {
                                C0346d.K();
                                throw null;
                            }
                            c0372q.b0();
                            if (c0372q.C()) {
                                c0372q4.m(a18);
                            } else {
                                c0372q.k0();
                            }
                            C0346d.Y(C1756i.c(), c0372q4, a17);
                            C0346d.Y(C1756i.e(), c0372q4, z7);
                            C1755h b8 = C1756i.b();
                            if (c0372q.C() || !C3.l.a(c0372q.N(), Integer.valueOf(I6))) {
                                AbstractC0703a.l(I6, c0372q4, I6, b8);
                            }
                            C0346d.Y(C1756i.d(), c0372q4, d13);
                            Z.f fVar6 = fVar4;
                            v.Q a19 = v.P.a(AbstractC1564j.f15674a, fVar6, c0372q4, 48);
                            int I7 = C0346d.I(c0372q);
                            InterfaceC0365m0 z8 = c0372q.z();
                            Z.l lVar5 = lVar;
                            Z.o d14 = Z.a.d(c0372q4, lVar5);
                            B3.a a20 = C1756i.a();
                            if (!(c0372q.y() instanceof InterfaceC0348e)) {
                                C0346d.K();
                                throw null;
                            }
                            c0372q.b0();
                            if (c0372q.C()) {
                                c0372q4.m(a20);
                            } else {
                                c0372q.k0();
                            }
                            C0346d.Y(C1756i.c(), c0372q4, a19);
                            C0346d.Y(C1756i.e(), c0372q4, z8);
                            C1755h b9 = C1756i.b();
                            if (c0372q.C() || !C3.l.a(c0372q.N(), Integer.valueOf(I7))) {
                                AbstractC0703a.l(I7, c0372q4, I7, b9);
                            }
                            C0346d.Y(C1756i.d(), c0372q4, d14);
                            String label = cookieAccount3.getLabel();
                            long f19 = c1159d3.f();
                            long U4 = E3.a.U(13.5d);
                            M0.k kVar2 = M0.k.f5258o;
                            lVar = lVar5;
                            float f20 = f15;
                            O1.b(label, v.S.a(1.0f), f19, U4, null, m4.l.A(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 199680, 0, 131024);
                            c0372q.X(-188404092);
                            if (a15) {
                                O1.b("当前生效", null, c1159d3.a(), E3.a.V(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3078, 0, 131058);
                            }
                            c0372q.t();
                            c0372q.s();
                            String obj11 = K3.o.N0(cookieAccount3.getCookie()).toString();
                            if (obj11.length() <= 14) {
                                t4 = K3.o.M0(8, obj11);
                            } else {
                                String M02 = K3.o.M0(8, obj11);
                                int length = obj11.length();
                                String substring = obj11.substring(length - (6 > length ? length : 6));
                                C3.l.e(substring, "substring(...)");
                                t4 = B1.s.t(M02, "…", substring);
                            }
                            float f21 = 2;
                            O1.b(t4, androidx.compose.foundation.layout.a.n(lVar, 0.0f, f21, 0.0f, 0.0f, 13), c1159d3.g(), E3.a.V(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3120, 0, 131056);
                            String status = a16 ? "测试中…" : cookieAccount3.getStatus();
                            if (a16) {
                                j5 = c1159d3.g();
                                c1159d = c1159d3;
                            } else {
                                String status2 = cookieAccount3.getStatus();
                                if (K3.v.g0(false, status2, "可用") || K3.v.g0(false, status2, "通道可用")) {
                                    c1159d = c1159d3;
                                    d7 = g0.L.d(4286309525L);
                                } else if (status2.equals("未测试")) {
                                    c1159d = c1159d3;
                                    d7 = c1159d.f12773f;
                                } else {
                                    c1159d = c1159d3;
                                    d7 = g0.L.d(4294934656L);
                                }
                                j5 = d7;
                            }
                            c1159d3 = c1159d;
                            O1.b(status, androidx.compose.foundation.layout.a.n(lVar, 0.0f, f21, 0.0f, 0.0f, 13), j5, E3.a.V(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3120, 0, 131056);
                            C1561g g5 = AbstractC1564j.g(4);
                            Z.o n7 = androidx.compose.foundation.layout.a.n(lVar, 0.0f, f16, 0.0f, 0.0f, 13);
                            Z.f fVar7 = fVar;
                            v.Q a21 = v.P.a(g5, fVar7, c0372q, 6);
                            int I8 = C0346d.I(c0372q);
                            InterfaceC0365m0 z9 = c0372q.z();
                            Z.o d15 = Z.a.d(c0372q, n7);
                            B3.a a22 = C1756i.a();
                            if (!(c0372q.y() instanceof InterfaceC0348e)) {
                                C0346d.K();
                                throw null;
                            }
                            c0372q.b0();
                            if (c0372q.C()) {
                                c0372q.m(a22);
                            } else {
                                c0372q.k0();
                            }
                            C0346d.Y(C1756i.c(), c0372q, a21);
                            C0346d.Y(C1756i.e(), c0372q, z9);
                            C1755h b10 = C1756i.b();
                            if (c0372q.C() || !C3.l.a(c0372q.N(), Integer.valueOf(I8))) {
                                AbstractC0703a.l(I8, c0372q, I8, b10);
                            }
                            C0346d.Y(C1756i.d(), c0372q, d15);
                            boolean z10 = !a16;
                            c0372q.X(-188366930);
                            final k3.w0 w0Var6 = w0Var5;
                            InterfaceC0417w interfaceC0417w5 = interfaceC0417w4;
                            final String str19 = str16;
                            final String str20 = str14;
                            boolean i9 = c0372q.i(w0Var6) | c0372q.i(interfaceC0417w5) | c0372q.g(str19) | c0372q.g(str20) | c0372q.g(cookieAccount3);
                            Object N7 = c0372q.N();
                            Object obj12 = obj10;
                            if (i9 || N7 == obj12) {
                                N7 = new C0955A(str19, str20, cookieAccount3, w0Var6, vVar10, interfaceC0417w5, 0);
                                c0372q.h0(N7);
                            }
                            c0372q.t();
                            K.P.e((B3.a) N7, null, z10, null, null, null, null, null, null, V.f.b(-710940286, new Z(a16), c0372q), c0372q, 805306368, 506);
                            c0372q.X(-188360948);
                            if (a15) {
                                fVar = fVar7;
                                cookieAccount = cookieAccount3;
                                str6 = str20;
                                str7 = str19;
                                w0Var3 = w0Var6;
                            } else {
                                c0372q.X(-188356414);
                                boolean g6 = c0372q.g(str19) | c0372q.g(cookieAccount3) | c0372q.i(w0Var6) | c0372q.g(str20);
                                Object N8 = c0372q.N();
                                if (g6 || N8 == obj12) {
                                    final int i10 = 0;
                                    N8 = new B3.a() { // from class: l3.B
                                        @Override // B3.a
                                        public final Object a() {
                                            switch (i10) {
                                                case 0:
                                                    AccountRepo a23 = ServiceLocator.a();
                                                    CookieAccount cookieAccount4 = cookieAccount3;
                                                    a23.activate(str19, cookieAccount4.getId());
                                                    w0Var6.e(str20 + " 已切换到 " + cookieAccount4.getLabel());
                                                    return o3.z.f13166a;
                                                default:
                                                    AccountRepo a24 = ServiceLocator.a();
                                                    CookieAccount cookieAccount5 = cookieAccount3;
                                                    a24.remove(str19, cookieAccount5.getId());
                                                    w0Var6.e(str20 + " 已删除 " + cookieAccount5.getLabel());
                                                    return o3.z.f13166a;
                                            }
                                        }
                                    };
                                    c0372q.h0(N8);
                                }
                                c0372q.t();
                                str6 = str20;
                                w0Var3 = w0Var6;
                                cookieAccount = cookieAccount3;
                                fVar = fVar7;
                                str7 = str19;
                                K.P.e((B3.a) N8, null, false, null, null, null, null, null, null, AbstractC0960b.f11196a, c0372q, 805306368, 510);
                            }
                            c0372q.t();
                            c0372q.X(-188341645);
                            final CookieAccount cookieAccount4 = cookieAccount;
                            final k3.w0 w0Var7 = w0Var3;
                            final String str21 = str6;
                            boolean g7 = c0372q.g(str7) | c0372q.g(cookieAccount4) | c0372q.i(w0Var7) | c0372q.g(str21);
                            Object N9 = c0372q.N();
                            if (g7 || N9 == obj12) {
                                final int i11 = 1;
                                final String str22 = str7;
                                N9 = new B3.a() { // from class: l3.B
                                    @Override // B3.a
                                    public final Object a() {
                                        switch (i11) {
                                            case 0:
                                                AccountRepo a23 = ServiceLocator.a();
                                                CookieAccount cookieAccount42 = cookieAccount4;
                                                a23.activate(str22, cookieAccount42.getId());
                                                w0Var7.e(str21 + " 已切换到 " + cookieAccount42.getLabel());
                                                return o3.z.f13166a;
                                            default:
                                                AccountRepo a24 = ServiceLocator.a();
                                                CookieAccount cookieAccount5 = cookieAccount4;
                                                a24.remove(str22, cookieAccount5.getId());
                                                w0Var7.e(str21 + " 已删除 " + cookieAccount5.getLabel());
                                                return o3.z.f13166a;
                                        }
                                    }
                                };
                                c0372q.h0(N9);
                            }
                            c0372q.t();
                            K.P.e((B3.a) N9, null, false, null, null, null, null, null, null, AbstractC0960b.f11197b, c0372q, 805306368, 510);
                            c0372q.s();
                            c0372q.s();
                            str16 = str7;
                            obj10 = obj12;
                            c0372q4 = c0372q;
                            eVar5 = eVar6;
                            f14 = f18;
                            f13 = f16;
                            vVar7 = vVar10;
                            str17 = str18;
                            f15 = f20;
                            fVar4 = fVar6;
                            interfaceC0417w4 = interfaceC0417w5;
                            str14 = str21;
                            w0Var5 = w0Var7;
                            i8 = 12;
                        }
                        c0372q2 = c0372q4;
                        interfaceC0417w2 = interfaceC0417w4;
                        w0Var2 = w0Var5;
                        str4 = str14;
                        vVar3 = vVar7;
                        f6 = f13;
                        fVar2 = fVar4;
                        eVar = eVar5;
                        obj4 = obj10;
                        str5 = str16;
                        c0372q.t();
                    }
                    d8 = androidx.compose.foundation.layout.d.d(lVar, 1.0f);
                    Z.o n8 = androidx.compose.foundation.layout.a.n(d8, 0.0f, f6, 0.0f, 0.0f, 13);
                    Z.f fVar8 = fVar2;
                    v.Q a23 = v.P.a(AbstractC1564j.f15674a, fVar8, c0372q2, 48);
                    int I9 = C0346d.I(c0372q);
                    InterfaceC0365m0 z11 = c0372q.z();
                    Z.o d16 = Z.a.d(c0372q2, n8);
                    InterfaceC1757j.f17178l.getClass();
                    B3.a a24 = C1756i.a();
                    if (!(c0372q.y() instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q.b0();
                    if (c0372q.C()) {
                        c0372q2.m(a24);
                    } else {
                        c0372q.k0();
                    }
                    C0346d.Y(C1756i.c(), c0372q2, a23);
                    C0346d.Y(C1756i.e(), c0372q2, z11);
                    C1755h b11 = C1756i.b();
                    if (c0372q.C() || !C3.l.a(c0372q.N(), Integer.valueOf(I9))) {
                        AbstractC0703a.l(I9, c0372q2, I9, b11);
                    }
                    C0346d.Y(C1756i.d(), c0372q2, d16);
                    c0372q2.X(476722510);
                    Object obj13 = obj7;
                    boolean i12 = c0372q2.i(obj13) | c0372q2.g(str5);
                    Object N10 = c0372q.N();
                    if (i12 || N10 == obj4) {
                        i6 = 4;
                        N10 = new ShareCardBuilder(obj13, i6, str5);
                        c0372q2.h0(N10);
                    } else {
                        i6 = 4;
                    }
                    c0372q.t();
                    obj2 = obj13;
                    final String str23 = str5;
                    K.P.b((B3.a) N10, null, false, null, null, null, null, null, null, AbstractC0960b.f11198c, c0372q, 805306368, 510);
                    float f22 = f9;
                    Z.l lVar6 = lVar;
                    AbstractC1557c.b(c0372q2, androidx.compose.foundation.layout.d.n(lVar6, f22));
                    Object obj14 = obj4;
                    O1.b("在官方页面完成短信验证码/扫码，登录后回本页保存。", v.S.a(1.0f), c1159d3.g(), E3.a.V(11), null, null, null, 0L, null, null, E3.a.V(16), 0, false, 0, 0, null, null, c0372q, 3078, 6, 130032);
                    c0372q.s();
                    AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar6, f22));
                    long f23 = c1159d3.f();
                    long U5 = E3.a.U(12.5d);
                    M0.k kVar3 = M0.k.f5258o;
                    lVar3 = lVar6;
                    f5 = f22;
                    O1.b("添加新 Cookie", null, f23, U5, null, m4.l.A(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 199686, 0, 131026);
                    C1561g g8 = AbstractC1564j.g(f5);
                    int i13 = 4;
                    Z.o n9 = androidx.compose.foundation.layout.a.n(lVar3, 0.0f, 4, 0.0f, 0.0f, 13);
                    v.Q a25 = v.P.a(g8, fVar8, c0372q, 54);
                    int I10 = C0346d.I(c0372q);
                    InterfaceC0365m0 z12 = c0372q.z();
                    Z.o d17 = Z.a.d(c0372q, n9);
                    B3.a a26 = C1756i.a();
                    if (!(c0372q.y() instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q.b0();
                    if (c0372q.C()) {
                        c0372q.m(a26);
                    } else {
                        c0372q.k0();
                    }
                    C0346d.Y(C1756i.c(), c0372q, a25);
                    C0346d.Y(C1756i.e(), c0372q, z12);
                    C1755h b12 = C1756i.b();
                    if (c0372q.C() || !C3.l.a(c0372q.N(), Integer.valueOf(I10))) {
                        AbstractC0703a.l(I10, c0372q, I10, b12);
                    }
                    C0346d.Y(C1756i.d(), c0372q, d17);
                    K1 z13 = z(c0372q);
                    Z.o a27 = v.S.a(1.0f);
                    c0372q.X(476762972);
                    boolean g9 = c0372q.g(str23);
                    Object N11 = c0372q.N();
                    if (g9 || N11 == obj14) {
                        vVar4 = vVar9;
                        N11 = new O3.d(vVar4, i13, str23);
                        c0372q.h0(N11);
                    } else {
                        vVar4 = vVar9;
                    }
                    c0372q.t();
                    vVar2 = vVar4;
                    I0.a(str13, (B3.c) N11, a27, false, false, null, null, V.f.b(-546842670, new C0959a0(str10, 0, c1159d3), c0372q), null, null, null, null, null, false, null, null, null, false, 3, 0, null, null, z13, c0372q, 12582912, 100663296, 0, 3932024);
                    X.v vVar11 = vVar3;
                    Object obj15 = vVar11.get(str23 + "_draft");
                    Boolean bool = Boolean.TRUE;
                    boolean a28 = C3.l.a(obj15, bool) ^ true;
                    c0372q.X(476778284);
                    final k3.w0 w0Var8 = w0Var2;
                    final InterfaceC0417w interfaceC0417w6 = interfaceC0417w2;
                    final String str24 = str4;
                    boolean i14 = c0372q.i(w0Var8) | c0372q.i(interfaceC0417w6) | c0372q.g(str23) | c0372q.g(str24) | c0372q.g(str13);
                    Object N12 = c0372q.N();
                    if (i14 || N12 == obj14) {
                        N12 = new C0955A(str23, str24, str13, w0Var8, vVar11, interfaceC0417w6, 1);
                        c0372q.h0(N12);
                    }
                    c0372q.t();
                    K.P.b((B3.a) N12, null, a28, null, null, null, null, null, null, V.f.b(-1628221559, new PlaylistDetailScreen(vVar11, 3, str23), c0372q), c0372q, 805306368, 506);
                    c0372q.s();
                    C1561g g10 = AbstractC1564j.g(f5);
                    Z.o n10 = androidx.compose.foundation.layout.a.n(lVar3, 0.0f, f6, 0.0f, 0.0f, 13);
                    v.Q a29 = v.P.a(g10, fVar, c0372q, 6);
                    int I11 = C0346d.I(c0372q);
                    InterfaceC0365m0 z14 = c0372q.z();
                    Z.o d18 = Z.a.d(c0372q, n10);
                    B3.a a30 = C1756i.a();
                    if (!(c0372q.y() instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q.b0();
                    if (c0372q.C()) {
                        c0372q.m(a30);
                    } else {
                        c0372q.k0();
                    }
                    C0346d.Y(C1756i.c(), c0372q, a29);
                    C0346d.Y(C1756i.e(), c0372q, z14);
                    C1755h b13 = C1756i.b();
                    if (c0372q.C() || !C3.l.a(c0372q.N(), Integer.valueOf(I11))) {
                        AbstractC0703a.l(I11, c0372q, I11, b13);
                    }
                    C0346d.Y(C1756i.d(), c0372q, d18);
                    c0372q.X(476793294);
                    boolean g11 = c0372q.g(str13) | c0372q.i(w0Var8) | c0372q.g(str23) | c0372q.g(str24);
                    Object N13 = c0372q.N();
                    if (g11 || N13 == obj14) {
                        N13 = new CookieAddAction(str13, w0Var8, str23, vVar2, str24);
                        c0372q.h0(N13);
                    }
                    c0372q.t();
                    K.P.b((B3.a) N13, null, false, null, null, null, null, null, null, AbstractC0960b.f11199d, c0372q, 805306368, 510);
                    vVar = vVar11;
                    boolean z15 = !C3.l.a(vVar.get(str23 + "_draft"), bool);
                    c0372q.X(476814316);
                    boolean i15 = c0372q.i(w0Var8) | c0372q.i(interfaceC0417w6) | c0372q.g(str23) | c0372q.g(str24) | c0372q.g(str13);
                    Object N14 = c0372q.N();
                    if (i15 || N14 == obj14) {
                        N14 = new B3.a() { // from class: l3.D
                            @Override // B3.a
                            public final Object a() {
                                String str25 = str13;
                                String str26 = str23;
                                w0.c(w0Var8, vVar, interfaceC0417w6, str26, str24, str25, null, new L2.C(str25, str26, vVar2, 2));
                                return o3.z.f13166a;
                            }
                        };
                        c0372q.h0(N14);
                    }
                    c0372q.t();
                    obj3 = obj14;
                    interfaceC0417w = interfaceC0417w6;
                    w0Var = w0Var8;
                    K.P.e((B3.a) N14, null, z15, null, null, null, null, null, null, AbstractC0960b.f11200e, c0372q, 805306368, 506);
                    c0372q.s();
                } else {
                    interfaceC0417w = interfaceC0417w4;
                    obj2 = obj7;
                    w0Var = w0Var5;
                    vVar = vVar7;
                    f5 = f9;
                    lVar3 = lVar4;
                    vVar2 = vVar9;
                    eVar = eVar5;
                    obj3 = obj10;
                }
                c0372q.t();
                c0372q.s();
                i8 = 12;
                c0372q3 = c0372q;
                vVar7 = vVar;
                obj8 = obj3;
                w0Var5 = w0Var;
                f9 = f5;
                interfaceC0341a03 = interfaceC0341a04;
                eVar3 = eVar;
                vVar8 = vVar2;
                obj7 = obj2;
                interfaceC0417w4 = interfaceC0417w;
            }
            c0372q.t();
            Z.l lVar7 = lVar3;
            O1.b("测试说明：网易云用 weapi 账号接口真判登录态（含黑胶VIP）；QQ 用 GetLoginUserInfo 判登录；酷狗 / 酷我无公开用户信息接口，用真实搜索通道 + Cookie 关键字段判定，最终以试听 VIP 歌曲为准。", androidx.compose.foundation.layout.a.l(lVar7, 0.0f, 12, 1), c1159d3.g(), E3.a.U(11.5d), null, null, null, 0L, null, null, E3.a.V(17), 0, false, 0, 0, null, null, c0372q, 3126, 6, 130032);
            AbstractC1557c.b(c0372q, AbstractC1557c.f(lVar7));
            c0372q.s();
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f(new C0970l(i5, 2));
        }
    }

    public static final void c(k3.w0 w0Var, X.v vVar, InterfaceC0417w interfaceC0417w, String str, String str2, String str3, CookieAccount cookieAccount, B3.c cVar) {
        String h5;
        if (K3.o.u0(str3)) {
            w0Var.e("请先粘贴 " + str2 + " 的 Cookie");
            return;
        }
        if (cookieAccount == null || (h5 = cookieAccount.getId()) == null) {
            h5 = B1.s.h(str, "_draft");
        }
        String str4 = h5;
        if (C3.l.a(vVar.get(str4), Boolean.TRUE)) {
            return;
        }
        AbstractC0419y.s(interfaceC0417w, null, null, new b0(vVar, str4, str, str3, cookieAccount, w0Var, str2, cVar, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(final m0.C1025e r36, final java.lang.String r37, g0.C0743u r38, java.lang.String r39, final B3.a r40, N.C0372q r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l3.w0.d(m0.e, java.lang.String, g0.u, java.lang.String, B3.a, N.q, int, int):void");
    }

    public static final void e(List list, B3.a aVar, C0372q c0372q, int i5) {
        int i6;
        Z.l lVar;
        C0372q c0372q2;
        N.V v4;
        boolean z4;
        k3.w0 w0Var;
        C1159d c1159d;
        InterfaceC0341a0 interfaceC0341a0;
        boolean z5;
        C0372q c0372q3;
        boolean z6;
        B3.c cVar;
        InterfaceC0341a0 interfaceC0341a02;
        Object obj;
        c0372q.Z(-1507164522);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(list) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(aVar) ? 32 : 16;
        }
        int i7 = i6;
        if ((i7 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d2 = (C1159d) c0372q.l(AppTheme.f12781b);
            k3.w0 w0Var2 = (k3.w0) c0372q.l(k3.x0.f10956a);
            InterfaceC0341a0 w4 = C0346d.w(ServiceLocator.f().getData(), c0372q);
            c0372q.X(-867556256);
            Object N4 = c0372q.N();
            N.V v5 = C0364m.f5651a;
            N.V v6 = N.V.f5595s;
            Object obj2 = N4;
            if (N4 == v5) {
                C0357i0 Q4 = C0346d.Q(Boolean.FALSE, v6);
                c0372q.h0(Q4);
                obj2 = Q4;
            }
            InterfaceC0341a0 interfaceC0341a03 = (InterfaceC0341a0) obj2;
            Object c5 = B1.s.c(-867554627, c0372q, false);
            Object obj3 = c5;
            if (c5 == v5) {
                C0357i0 Q5 = C0346d.Q("", v6);
                c0372q.h0(Q5);
                obj3 = Q5;
            }
            InterfaceC0341a0 interfaceC0341a04 = (InterfaceC0341a0) obj3;
            c0372q.q(false);
            q("收藏到收藏夹", AbstractC0703a.e(list.size(), " 首歌曲"), null, c0372q, 6, 4);
            boolean booleanValue = ((Boolean) interfaceC0341a03.getValue()).booleanValue();
            Z.l lVar2 = Z.l.f7932b;
            if (booleanValue) {
                c0372q.X(-1124265008);
                Z.o k5 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.d.d(lVar2, 1.0f), 20, 6);
                v.Q a5 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q, 48);
                int i8 = c0372q.f5679P;
                InterfaceC0365m0 n5 = c0372q.n();
                Z.o d5 = Z.a.d(c0372q, k5);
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
                if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                    AbstractC0703a.l(i8, c0372q, i8, c1755h);
                }
                C0346d.Y(C1756i.f17172c, c0372q, d5);
                String str = (String) interfaceC0341a04.getValue();
                Z.o a6 = v.S.a(1.0f);
                K1 z7 = z(c0372q);
                C0079i0 c0079i0 = new C0079i0(7, 119);
                c0372q.X(-1073200770);
                int i9 = i7 & 112;
                boolean i10 = c0372q.i(list) | c0372q.i(w0Var2) | (i9 == 32);
                Object N5 = c0372q.N();
                if (i10 || N5 == v5) {
                    cVar = null;
                    lVar = lVar2;
                    com.liuli.music.data.source.b bVar = new com.liuli.music.data.source.b(list, w0Var2, aVar, interfaceC0341a04, 1);
                    c0372q.h0(bVar);
                    N5 = bVar;
                } else {
                    cVar = null;
                    lVar = lVar2;
                }
                c0372q.q(false);
                C0077h0 c0077h0 = new C0077h0((B3.c) N5, cVar, 62);
                c0372q.X(-1073211885);
                Object N6 = c0372q.N();
                if (N6 == v5) {
                    interfaceC0341a02 = interfaceC0341a04;
                    I i11 = new I(0, interfaceC0341a02);
                    c0372q.h0(i11);
                    obj = i11;
                } else {
                    interfaceC0341a02 = interfaceC0341a04;
                    obj = N6;
                }
                c0372q.q(false);
                v4 = v5;
                interfaceC0341a0 = w4;
                c0372q2 = c0372q;
                I0.a(str, (B3.c) obj, a6, false, false, null, null, V.f.b(739240974, new C0935y(c1159d2, 5), c0372q), null, null, null, null, null, false, null, c0079i0, c0077h0, true, 0, 0, null, null, z7, c0372q, 12582960, 12779520, 0, 3964792);
                c0372q2.X(-1073194034);
                boolean i12 = c0372q2.i(list) | c0372q2.i(w0Var2) | (i9 == 32);
                Object N7 = c0372q.N();
                if (i12 || N7 == v4) {
                    N7 = new E(list, w0Var2, aVar, interfaceC0341a02);
                    c0372q2.h0(N7);
                }
                B3.a aVar2 = (B3.a) N7;
                z4 = false;
                c0372q2.q(false);
                c1159d = c1159d2;
                w0Var = w0Var2;
                K.P.c(aVar2, null, false, null, null, V.f.b(789960754, new C0935y(c1159d2, 6), c0372q2), c0372q, 196608, 30);
                z5 = true;
                c0372q2.q(true);
                c0372q2.q(false);
            } else {
                lVar = lVar2;
                c0372q2 = c0372q;
                v4 = v5;
                z4 = false;
                w0Var = w0Var2;
                c1159d = c1159d2;
                interfaceC0341a0 = w4;
                z5 = true;
                c0372q2.X(-1123314486);
                C1025e r5 = m4.l.r();
                C0743u c0743u = new C0743u(c1159d.f12769b);
                c0372q2.X(-867517935);
                Object N8 = c0372q.N();
                if (N8 == v4) {
                    N8 = new H(2, interfaceC0341a03);
                    c0372q2.h0(N8);
                }
                c0372q2.q(false);
                d(r5, "新建收藏夹", c0743u, null, (B3.a) N8, c0372q, 24624, 8);
                c0372q2.q(false);
            }
            Z.o h5 = androidx.compose.foundation.layout.d.h(lVar, 0.0f, 420, z5 ? 1 : 0);
            c0372q2.X(-867514363);
            k3.w0 w0Var3 = w0Var;
            boolean z8 = (c0372q2.g(interfaceC0341a0) ? 1 : 0) | (c0372q2.i(list) ? 1 : 0) | (c0372q2.i(w0Var3) ? 1 : 0);
            if ((i7 & 112) != 32) {
                z5 = z4;
            }
            boolean z9 = z5 | z8 | (c0372q2.g(c1159d) ? 1 : 0);
            Object N9 = c0372q.N();
            if (z9 != 0 || N9 == v4) {
                c0372q3 = c0372q2;
                z6 = z4;
                N9 = new F(interfaceC0341a0, list, w0Var3, aVar, c1159d);
                c0372q3.h0(N9);
            } else {
                c0372q3 = c0372q2;
                z6 = z4;
            }
            c0372q3.q(z6);
            e3.g.f(h5, null, null, false, null, null, null, false, (B3.c) N9, c0372q, 6, 254);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new G(list, aVar, i5, 1);
        }
    }

    public static final void f(String str, boolean z4, Z.o oVar, B3.a aVar, C0372q c0372q, int i5) {
        int i6;
        Z.o oVar2;
        C3.l.f(str, "text");
        C3.l.f(aVar, "onClick");
        c0372q.Z(-244247657);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(str) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.h(z4) ? 32 : 16;
        }
        int i7 = i6 | 384;
        if ((i5 & 3072) == 0) {
            i7 |= c0372q.i(aVar) ? 2048 : 1024;
        }
        if ((i7 & 1171) == 1170 && c0372q.D()) {
            c0372q.S();
            oVar2 = oVar;
        } else {
            Z.l lVar = Z.l.f7932b;
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            Z.o k5 = androidx.compose.foundation.layout.a.k(e3.d.F(e3.d.D(androidx.compose.foundation.a.b(AbstractC0474a.n(lVar, B.e.a()), ((C0743u) AbstractC1179S.a(z4 ? c1159d.f12769b : c1159d.f12774g, null, "chip", c0372q, 384, 10).getValue()).f9689a, g0.L.f9599a), (float) 0.6d, z4 ? C0743u.f9686f : c1159d.f12776i, B.e.a()), true, aVar), 14, 7);
            InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, false);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, k5);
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
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                AbstractC0703a.l(i8, c0372q, i8, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            O1.b(str, null, z4 ? C0743u.f9683c : c1159d.f12771d, E3.a.V(13), null, z4 ? M0.k.f5263t : M0.k.f5261r, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, (i7 & 14) | 3072, 0, 131026);
            c0372q.q(true);
            oVar2 = lVar;
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new U(str, z4, oVar2, aVar, i5, 0);
        }
    }

    public static final void g(List list, B3.a aVar, C0372q c0372q, int i5) {
        int i6;
        int i7;
        Z.o oVar;
        float f5;
        Quality quality;
        Object obj = list;
        C0372q c0372q2 = c0372q;
        int i8 = i5;
        c0372q2.Z(-502450356);
        if ((i8 & 6) == 0) {
            i6 = (c0372q2.i(obj) ? 4 : 2) | i8;
        } else {
            i6 = i8;
        }
        int i9 = 32;
        if ((i8 & 48) == 0) {
            i6 |= c0372q2.i(aVar) ? 32 : 16;
        }
        int i10 = i6;
        if ((i10 & 19) == 18 && c0372q.D()) {
            c0372q.S();
            i7 = i8;
        } else {
            C1159d c1159d = (C1159d) c0372q2.l(AppTheme.f12781b);
            k3.w0 w0Var = (k3.w0) c0372q2.l(k3.x0.f10956a);
            InterfaceC0341a0 w4 = C0346d.w(ServiceLocator.i().getState(), c0372q2);
            q("选择下载音质", AbstractC0703a.e(list.size(), " 首 · 按实际拿到的音质保存为对应格式"), null, c0372q, 6, 4);
            c0372q2.X(-302590117);
            Iterator<E> it = Quality.getEntries().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                N.V v4 = C0364m.f5651a;
                Z.l lVar = Z.l.f7932b;
                if (hasNext) {
                    Quality quality2 = (Quality) it.next();
                    boolean z4 = quality2 == ((AppSettings) w4.getValue()).getDownloadQuality();
                    Z.o d5 = androidx.compose.foundation.layout.d.d(lVar, 1.0f);
                    c0372q2.X(1012000553);
                    boolean g5 = c0372q2.g(quality2) | c0372q2.i(obj) | c0372q2.i(w0Var) | ((i10 & 112) == i9);
                    Object N4 = c0372q.N();
                    if (g5 || N4 == v4) {
                        oVar = d5;
                        f5 = 1.0f;
                        quality = quality2;
                        E e5 = new E(list, quality2, w0Var, aVar, 1);
                        c0372q2.h0(e5);
                        N4 = e5;
                    } else {
                        oVar = d5;
                        quality = quality2;
                        f5 = 1.0f;
                    }
                    c0372q2.q(false);
                    Z.o k5 = androidx.compose.foundation.layout.a.k(e3.d.F(oVar, true, (B3.a) N4), 20, 12);
                    Z.f fVar = Z.b.f7918x;
                    C1556b c1556b = AbstractC1564j.f15674a;
                    v.Q a5 = v.P.a(c1556b, fVar, c0372q2, 48);
                    int i11 = c0372q2.f5679P;
                    InterfaceC0365m0 n5 = c0372q.n();
                    Z.o d6 = Z.a.d(c0372q2, k5);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n = C1756i.f17171b;
                    boolean z5 = c0372q2.f5680a instanceof InterfaceC0348e;
                    if (!z5) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q.b0();
                    if (c0372q2.f5678O) {
                        c0372q2.m(c1761n);
                    } else {
                        c0372q.k0();
                    }
                    C1755h c1755h = C1756i.f17174e;
                    C0346d.Y(c1755h, c0372q2, a5);
                    C1755h c1755h2 = C1756i.f17173d;
                    C0346d.Y(c1755h2, c0372q2, n5);
                    C1755h c1755h3 = C1756i.f17175f;
                    k3.w0 w0Var2 = w0Var;
                    if (c0372q2.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i11))) {
                        AbstractC0703a.l(i11, c0372q2, i11, c1755h3);
                    }
                    C1755h c1755h4 = C1756i.f17172c;
                    C0346d.Y(c1755h4, c0372q2, d6);
                    Z.o a6 = v.S.a(f5);
                    C1575v a7 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q2, 0);
                    int i12 = c0372q2.f5679P;
                    InterfaceC0365m0 n6 = c0372q.n();
                    Z.o d7 = Z.a.d(c0372q2, a6);
                    if (!z5) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q.b0();
                    if (c0372q2.f5678O) {
                        c0372q2.m(c1761n);
                    } else {
                        c0372q.k0();
                    }
                    C0346d.Y(c1755h, c0372q2, a7);
                    C0346d.Y(c1755h2, c0372q2, n6);
                    if (c0372q2.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i12))) {
                        AbstractC0703a.l(i12, c0372q2, i12, c1755h3);
                    }
                    C0346d.Y(c1755h4, c0372q2, d7);
                    v.Q a8 = v.P.a(c1556b, fVar, c0372q2, 48);
                    int i13 = c0372q2.f5679P;
                    InterfaceC0365m0 n7 = c0372q.n();
                    Z.o d8 = Z.a.d(c0372q2, lVar);
                    if (!z5) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q.b0();
                    if (c0372q2.f5678O) {
                        c0372q2.m(c1761n);
                    } else {
                        c0372q.k0();
                    }
                    C0346d.Y(c1755h, c0372q2, a8);
                    C0346d.Y(c1755h2, c0372q2, n7);
                    if (c0372q2.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i13))) {
                        AbstractC0703a.l(i13, c0372q2, i13, c1755h3);
                    }
                    C0346d.Y(c1755h4, c0372q2, d8);
                    C1159d c1159d2 = c1159d;
                    C0372q c0372q3 = c0372q2;
                    O1.b(quality.getLabel(), null, z4 ? c1159d.f12769b : c1159d.f12771d, E3.a.V(16), null, M0.k.f5263t, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 199680, 0, 131026);
                    AbstractC1557c.b(c0372q3, androidx.compose.foundation.layout.d.n(lVar, 8));
                    e3.d.x(AbstractC0703a.h(".", quality.getDefaultExt()), quality.getRank() >= Quality.LOSSLESS.getRank() ? g0.L.d(4294946848L) : c1159d2.f12772e, false, c0372q, 0);
                    c0372q3.q(true);
                    O1.b(quality.getDesc(), null, c1159d2.f12773f, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3072, 0, 131058);
                    c0372q3.q(true);
                    c0372q3.X(1958597414);
                    if (z4) {
                        K.L.a(android.support.v4.media.session.b.r(), null, null, c1159d2.f12769b, c0372q, 48, 4);
                    }
                    c0372q3.q(false);
                    c0372q3.q(true);
                    obj = list;
                    c0372q2 = c0372q3;
                    i8 = i5;
                    c1159d = c1159d2;
                    w0Var = w0Var2;
                    i9 = 32;
                } else {
                    i7 = i8;
                    C0372q c0372q4 = c0372q2;
                    c0372q4.q(false);
                    O1.b("提示：VIP / 无版权歌曲会自动去其它平台找免费版本；平台给不了所选音质时自动降一档，并按真实格式命名（不会把 mp3 改名成 flac）。", androidx.compose.foundation.layout.a.k(lVar, 20, 8), c1159d.f12773f, E3.a.U(11.5d), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3126, 0, 131056);
                    boolean askQualityOnDownload = ((AppSettings) w4.getValue()).getAskQualityOnDownload();
                    c0372q4.X(-302546767);
                    Object N5 = c0372q.N();
                    if (N5 == v4) {
                        N5 = new C0962d(6);
                        c0372q4.h0(N5);
                    }
                    c0372q4.q(false);
                    u("每次下载都询问音质", null, askQualityOnDownload, (B3.c) N5, c0372q, 3078, 2);
                }
            }
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new G(list, aVar, i7, 0);
        }
    }

    public static final void h(final C1025e c1025e, final String str, final String str2, final String str3, final String str4, final boolean z4, final boolean z5, final B3.a aVar, final ArrayList arrayList, final String str5, final B3.c cVar, C0372q c0372q, final int i5, final int i6) {
        int i7;
        int i8;
        Object obj;
        c0372q.Z(939708645);
        if ((i5 & 6) == 0) {
            i7 = (c0372q.g(c1025e) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= c0372q.g(str) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= c0372q.g(str2) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= c0372q.g(str3) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i7 |= c0372q.g(str4) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i7 |= c0372q.h(z4) ? 131072 : 65536;
        }
        if ((1572864 & i5) == 0) {
            i7 |= c0372q.h(z5) ? 1048576 : 524288;
        }
        if ((12582912 & i5) == 0) {
            i7 |= c0372q.i(aVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i5) == 0) {
            i7 |= c0372q.i(arrayList) ? 67108864 : 33554432;
        }
        if ((i5 & 805306368) == 0) {
            i7 |= c0372q.g(str5) ? 536870912 : 268435456;
        }
        if ((i6 & 6) == 0) {
            i8 = i6 | (c0372q.i(cVar) ? 4 : 2);
        } else {
            i8 = i6;
        }
        if ((i7 & 306783379) == 306783378 && (i8 & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (C3.l.a(((C0863j) obj).f10440a, str5)) {
                        break;
                    }
                }
            }
            C0863j c0863j = (C0863j) obj;
            float f5 = 16;
            e3.d.i(androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f), f5, 5), B.e.b(f5), false, null, V.f.b(378126702, new g0(aVar, z5, c1159d, z4, str4, c1025e, str3, str, str2, c0863j, arrayList, str5, cVar), c0372q), c0372q, 24582, 12);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new B3.e() { // from class: l3.W
                @Override // B3.e
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int c02 = C0346d.c0(i5 | 1);
                    int c03 = C0346d.c0(i6);
                    B3.c cVar2 = cVar;
                    ArrayList arrayList2 = (ArrayList) arrayList;
                    w0.h(C1025e.this, str, str2, str3, str4, z4, z5, aVar, arrayList2, str5, cVar2, (C0372q) obj2, c02, c03);
                    return o3.z.f13166a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0254 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0528 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x021c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(int r38, N.C0372q r39) {
        /*
            Method dump skipped, instructions count: 1449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l3.w0.i(int, N.q):void");
    }

    public static final void j(boolean z4, String str, List list, float f5) {
        ServiceLocator.i().update(new V(z4, str, list, f5));
        ServiceLocator.h().c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void k(InterfaceC0341a0 interfaceC0341a0, boolean z4, String str, ArrayList arrayList, float f5, int i5) {
        if ((i5 & 4) != 0) {
            str = ((AppSettings) interfaceC0341a0.getValue()).getEqPreset();
        }
        List list = arrayList;
        if ((i5 & 8) != 0) {
            list = ((AppSettings) interfaceC0341a0.getValue()).getEqGains();
        }
        if ((i5 & 16) != 0) {
            f5 = ((AppSettings) interfaceC0341a0.getValue()).getEqPreamp();
        }
        j(z4, str, list, f5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    public static final void l(int i5, C0372q c0372q) {
        ?? r10;
        float f5;
        C1159d c1159d;
        c0372q.Z(841911854);
        if (i5 == 0 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d2 = (C1159d) c0372q.l(AppTheme.f12781b);
            Context context = (Context) c0372q.l(AndroidCompositionLocals_androidKt.f8490b);
            k3.w0 w0Var = (k3.w0) c0372q.l(k3.x0.f10956a);
            InterfaceC0341a0 w4 = C0346d.w(ServiceLocator.i().getState(), c0372q);
            q("歌词设置", null, null, c0372q, 6, 6);
            boolean desktopLyrics = ((AppSettings) w4.getValue()).getDesktopLyrics();
            c0372q.X(678757868);
            boolean i6 = c0372q.i(context) | c0372q.i(w0Var);
            Object N4 = c0372q.N();
            Object obj = C0364m.f5651a;
            if (i6 || N4 == obj) {
                N4 = new O3.d(context, 8, w0Var);
                c0372q.h0(N4);
            }
            c0372q.q(false);
            u("桌面歌词", "切到后台时在屏幕上显示歌词（需要悬浮窗权限）", desktopLyrics, (B3.c) N4, c0372q, 54, 0);
            boolean desktopLyricsLocked = ((AppSettings) w4.getValue()).getDesktopLyricsLocked();
            c0372q.X(678768624);
            Object N5 = c0372q.N();
            if (N5 == obj) {
                N5 = new C0962d(11);
                c0372q.h0(N5);
            }
            c0372q.q(false);
            u("锁定桌面歌词", "锁定后歌词不响应触摸，点击直接穿透到下面", desktopLyricsLocked, (B3.c) N5, c0372q, 3126, 0);
            Z.l lVar = Z.l.f7932b;
            float f6 = 20;
            float f7 = 8;
            Z.o k5 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.d.d(lVar, 1.0f), f6, f7);
            Z.f fVar = Z.b.f7918x;
            v.Q a5 = v.P.a(AbstractC1564j.f15674a, fVar, c0372q, 48);
            int i7 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, k5);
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
            C0346d.Y(C1756i.f17174e, c0372q, a5);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            Object obj2 = obj;
            C1159d c1159d3 = c1159d2;
            O1.b("桌面歌词颜色", v.S.a(1.0f), c1159d2.f12771d, E3.a.V(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3078, 0, 131056);
            c0372q.X(472334115);
            int i8 = 0;
            for (Object obj3 : C0860g.f10414l) {
                int i9 = i8 + 1;
                if (i8 < 0) {
                    AbstractC1307o.b0();
                    throw null;
                }
                int intValue = ((Number) obj3).intValue();
                Z.o k6 = androidx.compose.foundation.layout.d.k(androidx.compose.foundation.layout.a.n(lVar, f7, 0.0f, 0.0f, 0.0f, 14), 24);
                B.d dVar = B.e.f338a;
                Z.o b5 = androidx.compose.foundation.a.b(AbstractC0474a.n(k6, dVar), g0.L.c(intValue), g0.L.f9599a);
                if (i8 == ((AppSettings) w4.getValue()).getDesktopLyricsColor()) {
                    f5 = 2;
                    c1159d = c1159d3;
                    r10 = 0;
                } else {
                    r10 = 0;
                    f5 = 0;
                    c1159d = c1159d3;
                }
                Z.o D4 = e3.d.D(b5, f5, c1159d.f12771d, dVar);
                c0372q.X(1420213788);
                boolean e5 = c0372q.e(i8);
                Object N6 = c0372q.N();
                Object obj4 = obj2;
                if (e5 || N6 == obj4) {
                    N6 = new M(i8, 0);
                    c0372q.h0(N6);
                }
                c0372q.q(r10);
                AbstractC1569o.a(e3.d.F(D4, true, (B3.a) N6), c0372q, r10);
                i8 = i9;
                obj2 = obj4;
                c1159d3 = c1159d;
            }
            Object obj5 = obj2;
            C1159d c1159d4 = c1159d3;
            c0372q.q(false);
            c0372q.q(true);
            boolean showTranslation = ((AppSettings) w4.getValue()).getShowTranslation();
            c0372q.X(678792544);
            Object N7 = c0372q.N();
            if (N7 == obj5) {
                N7 = new C0962d(12);
                c0372q.h0(N7);
            }
            c0372q.q(false);
            u("显示翻译", "外语歌显示中文翻译", showTranslation, (B3.c) N7, c0372q, 3126, 0);
            Z.o l5 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(lVar, 1.0f), f6, 0.0f, 2);
            v.Q a6 = v.P.a(AbstractC1564j.f15674a, fVar, c0372q, 48);
            int i10 = c0372q.f5679P;
            InterfaceC0365m0 n6 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q, l5);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n2 = C1756i.f17171b;
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n2);
            } else {
                c0372q.k0();
            }
            C0346d.Y(C1756i.f17174e, c0372q, a6);
            C0346d.Y(C1756i.f17173d, c0372q, n6);
            C1755h c1755h2 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i10))) {
                AbstractC0703a.l(i10, c0372q, i10, c1755h2);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d6);
            O1.b("播放页歌词字号", null, c1159d4.f12771d, E3.a.V(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3078, 0, 131058);
            float lyricFontSp = ((AppSettings) w4.getValue()).getLyricFontSp();
            H3.a aVar = new H3.a(13.0f, 26.0f);
            C0246h1 y2 = y(c0372q);
            Z.o l6 = androidx.compose.foundation.layout.a.l(v.S.a(1.0f), 10, 0.0f, 2);
            c0372q.X(472357256);
            Object N8 = c0372q.N();
            if (N8 == obj5) {
                N8 = new C0962d(13);
                c0372q.h0(N8);
            }
            c0372q.q(false);
            A1.b(lyricFontSp, (B3.c) N8, l6, false, aVar, 0, null, y2, null, c0372q, 48, 360);
            O1.b(String.valueOf(((AppSettings) w4.getValue()).getLyricFontSp()), null, c1159d4.f12772e, E3.a.V(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3072, 0, 131058);
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0970l(i5, 9);
        }
    }

    public static final void m(B3.a aVar, C0372q c0372q, int i5) {
        int i6;
        C1159d c1159d;
        C0372q c0372q2 = c0372q;
        c0372q2.Z(-1908996427);
        int i7 = 4;
        if ((i5 & 6) == 0) {
            i6 = (c0372q2.i(aVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i6 & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d2 = (C1159d) c0372q2.l(AppTheme.f12781b);
            InterfaceC0341a0 w4 = C0346d.w(ServiceLocator.i().getState(), c0372q2);
            q("在线播放音质", "切换后从下一首开始生效", null, c0372q, 54, 4);
            c0372q2.X(-776207488);
            Iterator<E> it = Quality.getEntries().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                N.V v4 = C0364m.f5651a;
                Z.l lVar = Z.l.f7932b;
                if (hasNext) {
                    Quality quality = (Quality) it.next();
                    boolean z4 = quality == ((AppSettings) w4.getValue()).getPlayQuality();
                    Z.o d5 = androidx.compose.foundation.layout.d.d(lVar, 1.0f);
                    c0372q2.X(930633709);
                    boolean g5 = c0372q2.g(quality) | ((i6 & 14) == i7);
                    Object N4 = c0372q.N();
                    if (g5 || N4 == v4) {
                        N4 = new ShareCardBuilder(aVar, 5, quality);
                        c0372q2.h0(N4);
                    }
                    c0372q2.q(false);
                    Z.o k5 = androidx.compose.foundation.layout.a.k(e3.d.F(d5, true, (B3.a) N4), 20, 12);
                    v.Q a5 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q2, 48);
                    int i8 = c0372q2.f5679P;
                    InterfaceC0365m0 n5 = c0372q.n();
                    Z.o d6 = Z.a.d(c0372q2, k5);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n = C1756i.f17171b;
                    boolean z5 = c0372q2.f5680a instanceof InterfaceC0348e;
                    if (!z5) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q.b0();
                    if (c0372q2.f5678O) {
                        c0372q2.m(c1761n);
                    } else {
                        c0372q.k0();
                    }
                    C1755h c1755h = C1756i.f17174e;
                    C0346d.Y(c1755h, c0372q2, a5);
                    C1755h c1755h2 = C1756i.f17173d;
                    C0346d.Y(c1755h2, c0372q2, n5);
                    C1755h c1755h3 = C1756i.f17175f;
                    if (c0372q2.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                        AbstractC0703a.l(i8, c0372q2, i8, c1755h3);
                    }
                    C1755h c1755h4 = C1756i.f17172c;
                    C0346d.Y(c1755h4, c0372q2, d6);
                    Z.o a6 = v.S.a(1.0f);
                    C1575v a7 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q2, 0);
                    int i9 = c0372q2.f5679P;
                    InterfaceC0365m0 n6 = c0372q.n();
                    Z.o d7 = Z.a.d(c0372q2, a6);
                    if (!z5) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q.b0();
                    if (c0372q2.f5678O) {
                        c0372q2.m(c1761n);
                    } else {
                        c0372q.k0();
                    }
                    C0346d.Y(c1755h, c0372q2, a7);
                    C0346d.Y(c1755h2, c0372q2, n6);
                    if (c0372q2.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i9))) {
                        AbstractC0703a.l(i9, c0372q2, i9, c1755h3);
                    }
                    C0346d.Y(c1755h4, c0372q2, d7);
                    C1159d c1159d3 = c1159d2;
                    O1.b(quality.getLabel(), null, z4 ? c1159d2.f12769b : c1159d2.f12771d, E3.a.V(15), null, M0.k.f5263t, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 199680, 0, 131026);
                    O1.b(quality.getDesc(), null, c1159d3.f12773f, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3072, 0, 131058);
                    c0372q.q(true);
                    c0372q.X(269031992);
                    if (z4) {
                        c1159d = c1159d3;
                        K.L.a(android.support.v4.media.session.b.r(), null, null, c1159d.f12769b, c0372q, 48, 4);
                    } else {
                        c1159d = c1159d3;
                    }
                    c0372q.q(false);
                    c0372q.q(true);
                    c1159d2 = c1159d;
                    c0372q2 = c0372q;
                    i7 = 4;
                } else {
                    C0372q c0372q3 = c0372q2;
                    C1159d c1159d4 = c1159d2;
                    c0372q3.q(false);
                    boolean lowDataMode = ((AppSettings) w4.getValue()).getLowDataMode();
                    c0372q3.X(-776183809);
                    Object N5 = c0372q.N();
                    if (N5 == v4) {
                        N5 = new C0962d(10);
                        c0372q3.h0(N5);
                    }
                    c0372q3.q(false);
                    u("省流模式", "使用移动数据时自动切到标准音质", lowDataMode, (B3.c) N5, c0372q, 3126, 0);
                    O1.b("默认使用最高音质 Hi-Res；平台拿不到 Hi-Res 时自动向下回退，并在播放器下方标注实际音质。手动改过音质后尊重你的选择。", androidx.compose.foundation.layout.a.k(lVar, 20, 8), c1159d4.f12773f, E3.a.V(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3126, 0, 131056);
                }
            }
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0913c(aVar, i5, 3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x049e, code lost:
    
        if (C3.l.a(r47.N(), java.lang.Integer.valueOf(r4)) == false) goto L81;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:34:0x0120. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0657 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0470  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(B3.a r46, N.C0372q r47, int r48) {
        /*
            Method dump skipped, instructions count: 1680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l3.w0.n(B3.a, N.q, int):void");
    }

    public static final void o(int i5, C0372q c0372q) {
        c0372q.Z(1565575599);
        if (i5 == 0 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            InterfaceC0341a0 w4 = C0346d.w(ServiceLocator.h().f10499k, c0372q);
            InterfaceC0341a0 w5 = C0346d.w(ServiceLocator.h().f10501m, c0372q);
            InterfaceC0341a0 w6 = C0346d.w(ServiceLocator.h().f10503o, c0372q);
            InterfaceC0341a0 w7 = C0346d.w(ServiceLocator.h().f10509u, c0372q);
            InterfaceC0341a0 w8 = C0346d.w(ServiceLocator.j().getResolvedQuality(), c0372q);
            w.x a5 = AbstractC1593A.a(c0372q);
            o3.z zVar = o3.z.f13166a;
            c0372q.X(-1927405233);
            boolean g5 = c0372q.g(w5) | c0372q.g(a5);
            Object N4 = c0372q.N();
            Object obj = C0364m.f5651a;
            if (g5 || N4 == obj) {
                N4 = new m0(a5, w5, null);
                c0372q.h0(N4);
            }
            c0372q.q(false);
            C0346d.e((B3.e) N4, c0372q, zVar);
            q("当前播放", AbstractC0703a.e(((List) w4.getValue()).size(), " 首"), V.f.b(-415634313, new C0934x(2, w7, c1159d), c0372q), c0372q, 390, 0);
            Z.o h5 = androidx.compose.foundation.layout.d.h(Z.l.f7932b, 0.0f, 480, 1);
            c0372q.X(-1927376236);
            boolean g6 = c0372q.g(w4) | c0372q.g(w5) | c0372q.g(w6) | c0372q.g(c1159d) | c0372q.g(w8);
            Object N5 = c0372q.N();
            if (g6 || N5 == obj) {
                Object f5 = new F(w4, c1159d, w5, w6, w8);
                c0372q.h0(f5);
                N5 = f5;
            }
            c0372q.q(false);
            e3.g.f(h5, a5, null, false, null, null, null, false, (B3.c) N5, c0372q, 6, 252);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0970l(i5, 3);
        }
    }

    public static final void p(int i5, C0372q c0372q) {
        c0372q.Z(584251474);
        if (i5 == 0 && c0372q.D()) {
            c0372q.S();
        } else {
            k3.w0 w0Var = (k3.w0) c0372q.l(k3.x0.f10956a);
            Object obj = (k3.t0) w0Var.f10949b.getValue();
            if (obj == null) {
                C0374r0 u4 = c0372q.u();
                if (u4 != null) {
                    u4.f5715d = new C0970l(i5, 1);
                    return;
                }
                return;
            }
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            C0240f1 f5 = AbstractC0286v0.f(6, 2, c0372q, true);
            Object N4 = c0372q.N();
            Object obj2 = C0364m.f5651a;
            if (N4 == obj2) {
                Object c0387y = new C0387y(C0346d.B(c0372q));
                c0372q.h0(c0387y);
                N4 = c0387y;
            }
            Object obj3 = ((C0387y) N4).f5790n;
            c0372q.X(643996638);
            boolean i6 = c0372q.i(obj3) | c0372q.g(f5) | c0372q.i(w0Var) | c0372q.i(obj);
            Object N5 = c0372q.N();
            if (i6 || N5 == obj2) {
                Object e5 = new E((S3.c) obj3, f5, w0Var, obj, 0);
                c0372q.h0(e5);
                N5 = e5;
            }
            B3.a aVar = (B3.a) N5;
            c0372q.q(false);
            c0372q.X(644001352);
            boolean i7 = c0372q.i(w0Var);
            Object N6 = c0372q.N();
            if (i7 || N6 == obj2) {
                N6 = new UiActionDispatcher(5, w0Var);
                c0372q.h0(N6);
            }
            B3.a aVar2 = (B3.a) N6;
            c0372q.q(false);
            AbstractC0286v0.a(aVar2, null, f5, 0.0f, null, g0.L.d(c1159d.f12768a ? 4111865636L : 4177526783L), c1159d.f12771d, 0.0f, C0743u.c(0.45f, C0743u.f9682b), V.f.b(859839125, new C0935y(c1159d, 9), c0372q), null, null, V.f.b(-1876963371, new k3.a0(w0Var, obj, aVar, 2), c0372q), c0372q, 905969664, 384);
        }
        C0374r0 u5 = c0372q.u();
        if (u5 != null) {
            u5.f5715d = new C0970l(i5, 6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void q(java.lang.String r34, java.lang.String r35, B3.e r36, N.C0372q r37, int r38, int r39) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l3.w0.q(java.lang.String, java.lang.String, B3.e, N.q, int, int):void");
    }

    public static final void r(B3.a aVar, C0372q c0372q, int i5) {
        int i6;
        InterfaceC0341a0 interfaceC0341a0;
        String str;
        InterfaceC0341a0 interfaceC0341a02;
        C0349e0 c0349e0;
        InterfaceC0341a0 interfaceC0341a03;
        c0372q.Z(245582089);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(aVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i6 & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            InterfaceC0341a0 w4 = C0346d.w(ServiceLocator.h().f10513y, c0372q);
            c0372q.X(-1831668586);
            Object N4 = c0372q.N();
            N.V v4 = C0364m.f5651a;
            if (N4 == v4) {
                N4 = C0346d.Q(Boolean.TRUE, N.V.f5595s);
                c0372q.h0(N4);
            }
            InterfaceC0341a0 interfaceC0341a04 = (InterfaceC0341a0) N4;
            Object c5 = B1.s.c(-1831666918, c0372q, false);
            if (c5 == v4) {
                c5 = C0346d.N(25.0f);
                c0372q.h0(c5);
            }
            C0349e0 c0349e02 = (C0349e0) c5;
            c0372q.q(false);
            Long l5 = (Long) w4.getValue();
            if (l5 != null) {
                long longValue = l5.longValue();
                interfaceC0341a0 = interfaceC0341a04;
                str = String.format("剩余 %d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(longValue / 60000), Long.valueOf((longValue / 1000) % 60)}, 2));
            } else {
                interfaceC0341a0 = interfaceC0341a04;
                str = "未开启";
            }
            q("定时关闭", str, V.f.b(893437761, new h0(1, w4), c0372q), c0372q, 390, 0);
            float f5 = 20;
            v.L a5 = androidx.compose.foundation.layout.a.a(f5, 2);
            C1561g g5 = AbstractC1564j.g(8);
            c0372q.X(-1831652120);
            int i7 = i6 & 14;
            boolean z4 = i7 == 4;
            Object N5 = c0372q.N();
            if (z4 || N5 == v4) {
                interfaceC0341a02 = interfaceC0341a0;
                N5 = new O3.d(aVar, 7, interfaceC0341a02);
                c0372q.h0(N5);
            } else {
                interfaceC0341a02 = interfaceC0341a0;
            }
            c0372q.q(false);
            InterfaceC0341a0 interfaceC0341a05 = interfaceC0341a02;
            e3.g.h(null, null, a5, false, g5, null, null, false, (B3.c) N5, c0372q, 24960);
            Z.l lVar = Z.l.f7932b;
            float f6 = 10;
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar, f6));
            Z.o l6 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(lVar, 1.0f), f5, 0.0f, 2);
            v.Q a6 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q, 48);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, l6);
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
            C0346d.Y(C1756i.f17174e, c0372q, a6);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                AbstractC0703a.l(i8, c0372q, i8, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            O1.b("自定义", null, c1159d.f12771d, E3.a.V(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3078, 0, 131058);
            float j5 = c0349e02.j();
            H3.a aVar2 = new H3.a(1.0f, 180.0f);
            C0246h1 y2 = y(c0372q);
            Z.o l7 = androidx.compose.foundation.layout.a.l(v.S.a(1.0f), f6, 0.0f, 2);
            c0372q.X(-1834518525);
            Object N6 = c0372q.N();
            if (N6 == v4) {
                c0349e0 = c0349e02;
                N6 = new N2.b(11, c0349e0);
                c0372q.h0(N6);
            } else {
                c0349e0 = c0349e02;
            }
            c0372q.q(false);
            A1.b(j5, (B3.c) N6, l7, false, aVar2, 0, null, y2, null, c0372q, 48, 360);
            String str2 = E3.a.g0(c0349e0.j()) + " 分";
            c0372q.X(-1834512932);
            boolean z5 = i7 == 4;
            Object N7 = c0372q.N();
            if (z5 || N7 == v4) {
                interfaceC0341a03 = interfaceC0341a05;
                N7 = new com.liuli.music.data.f(aVar, c0349e0, interfaceC0341a03, 5);
                c0372q.h0(N7);
            } else {
                interfaceC0341a03 = interfaceC0341a05;
            }
            c0372q.q(false);
            f(str2, true, null, (B3.a) N7, c0372q, 48);
            c0372q.q(true);
            boolean booleanValue = ((Boolean) interfaceC0341a03.getValue()).booleanValue();
            c0372q.X(-1831626969);
            Object N8 = c0372q.N();
            if (N8 == v4) {
                N8 = new I(1, interfaceC0341a03);
                c0372q.h0(N8);
            }
            c0372q.q(false);
            u("播完整首歌再停", "到时间后不会把歌掐断", booleanValue, (B3.c) N8, c0372q, 3126, 0);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0913c(aVar, i5, 5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ea, code lost:
    
        if (C3.l.a(r53.N(), java.lang.Integer.valueOf(r12)) == false) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void s(com.liuli.music.data.Song r50, java.lang.String r51, B3.a r52, N.C0372q r53, int r54) {
        /*
            Method dump skipped, instructions count: 1637
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l3.w0.s(com.liuli.music.data.Song, java.lang.String, B3.a, N.q, int):void");
    }

    public static final void t(int i5, C0372q c0372q) {
        c0372q.Z(-2104620059);
        if (i5 == 0 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            InterfaceC0341a0 w4 = C0346d.w(ServiceLocator.h().f10511w, c0372q);
            InterfaceC0341a0 w5 = C0346d.w(ServiceLocator.i().getState(), c0372q);
            q("播放速度", String.format("%.2fx", Arrays.copyOf(new Object[]{Float.valueOf(((Number) w4.getValue()).floatValue())}, 1)), null, c0372q, 6, 4);
            float f5 = 20;
            v.L a5 = androidx.compose.foundation.layout.a.a(f5, 2);
            float f6 = 8;
            C1561g g5 = AbstractC1564j.g(f6);
            c0372q.X(131497279);
            boolean g6 = c0372q.g(w4);
            Object N4 = c0372q.N();
            Object obj = C0364m.f5651a;
            if (g6 || N4 == obj) {
                N4 = new C0926p(w4, 6);
                c0372q.h0(N4);
            }
            c0372q.q(false);
            e3.g.h(null, null, a5, false, g5, null, null, false, (B3.c) N4, c0372q, 24960);
            float floatValue = ((Number) w4.getValue()).floatValue();
            H3.a aVar = new H3.a(0.5f, 3.0f);
            C0246h1 y2 = y(c0372q);
            Z.l lVar = Z.l.f7932b;
            Z.o k5 = androidx.compose.foundation.layout.a.k(lVar, f5, f6);
            c0372q.X(131504767);
            Object N5 = c0372q.N();
            if (N5 == obj) {
                N5 = new C0962d(9);
                c0372q.h0(N5);
            }
            c0372q.q(false);
            A1.b(floatValue, (B3.c) N5, k5, false, aVar, 0, null, y2, null, c0372q, 432, 360);
            boolean rememberSpeed = ((AppSettings) w5.getValue()).getRememberSpeed();
            c0372q.X(131513216);
            boolean g7 = c0372q.g(w4);
            Object N6 = c0372q.N();
            if (g7 || N6 == obj) {
                N6 = new C0926p(w4, 7);
                c0372q.h0(N6);
            }
            c0372q.q(false);
            u("记住倍速", "下次打开 App 继续使用这个速度", rememberSpeed, (B3.c) N6, c0372q, 54, 0);
            O1.b("变速不变调，听播客、学英语、跟唱都很好用", androidx.compose.foundation.layout.a.l(lVar, f5, 0.0f, 2), c1159d.f12773f, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3126, 0, 131056);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0970l(i5, 7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void u(final java.lang.String r34, java.lang.String r35, final boolean r36, final B3.c r37, N.C0372q r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l3.w0.u(java.lang.String, java.lang.String, boolean, B3.c, N.q, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x020c, code lost:
    
        if (C3.l.a(r47.N(), java.lang.Integer.valueOf(r13)) == false) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void v(B3.a r46, N.C0372q r47, int r48) {
        /*
            Method dump skipped, instructions count: 906
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l3.w0.v(B3.a, N.q, int):void");
    }

    public static final void w(int i5, C0372q c0372q) {
        c0372q.Z(-427339525);
        if (i5 == 0 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            k3.w0 w0Var = (k3.w0) c0372q.l(k3.x0.f10956a);
            Context context = (Context) c0372q.l(AndroidCompositionLocals_androidKt.f8490b);
            InterfaceC0341a0 w4 = C0346d.w(ServiceLocator.i().getState(), c0372q);
            Z.l lVar = Z.l.f7932b;
            Z.o Q4 = e4.l.Q(androidx.compose.foundation.layout.d.h(androidx.compose.foundation.layout.d.d(lVar, 1.0f), 0.0f, 560, 1), e4.l.L(c0372q));
            C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, 0);
            int i6 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, Q4);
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
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                AbstractC0703a.l(i6, c0372q, i6, c1755h3);
            }
            C1755h c1755h4 = C1756i.f17172c;
            C0346d.Y(c1755h4, c0372q, d5);
            q("图标 / 背景 / 软件图标", "一键切换，立即生效", null, c0372q, 54, 4);
            float f5 = 20;
            float f6 = 6;
            Context context2 = context;
            O1.b("功能图标包", androidx.compose.foundation.layout.a.k(lVar, f5, f6), c1159d.f12769b, E3.a.V(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3126, 0, 131056);
            float f7 = 16;
            e3.g.n(androidx.compose.foundation.layout.a.l(lVar, f7, 0.0f, 2), 0.0f, 0.0f, V.f.b(-1890753757, new u0(w0Var, w4, 0), c0372q), c0372q, 3078, 6);
            O1.b("个人页竖屏全屏双图背景", androidx.compose.foundation.layout.a.k(lVar, f5, f6), c1159d.f12769b, E3.a.V(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3126, 0, 131056);
            e3.g.n(androidx.compose.foundation.layout.a.l(lVar, f7, 0.0f, 2), 0.0f, 0.0f, V.f.b(1260899532, new u0(w0Var, w4, 1), c0372q), c0372q, 3078, 6);
            C1159d c1159d2 = c1159d;
            float f8 = f6;
            k3.w0 w0Var2 = w0Var;
            O1.b("软件图标（桌面入口）", androidx.compose.foundation.layout.a.k(lVar, f5, f6), c1159d.f12769b, E3.a.V(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3126, 0, 131056);
            Z.l lVar2 = lVar;
            float f9 = 12;
            Z.o l5 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(lVar2, 1.0f), f9, 0.0f, 2);
            C0372q c0372q2 = c0372q;
            v.Q a6 = v.P.a(AbstractC1564j.f15679f, Z.b.f7917w, c0372q2, 6);
            int i7 = c0372q2.f5679P;
            InterfaceC0365m0 n6 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q2, l5);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q2.f5678O) {
                c0372q2.m(c1761n);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q2, a6);
            C0346d.Y(c1755h2, c0372q2, n6);
            if (c0372q2.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q2, i7, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q2, d6);
            c0372q2.X(405327898);
            for (AppIconPack appIconPack : AppIconPack.getEntries()) {
                Z.e eVar = Z.b.f7905A;
                c0372q2.X(-827361986);
                Context context3 = context2;
                k3.w0 w0Var3 = w0Var2;
                boolean g5 = c0372q2.g(appIconPack) | c0372q2.i(context3) | c0372q2.i(w0Var3);
                Object N4 = c0372q.N();
                if (g5 || N4 == C0364m.f5651a) {
                    N4 = new com.liuli.music.data.f(context3, appIconPack, w0Var3, 2);
                    c0372q2.h0(N4);
                }
                c0372q2.q(false);
                float f10 = f8;
                Z.o j5 = androidx.compose.foundation.layout.a.j(e3.d.F(lVar2, true, (B3.a) N4), f10);
                C1575v a7 = AbstractC1573t.a(AbstractC1564j.f15676c, eVar, c0372q2, 48);
                int i8 = c0372q2.f5679P;
                InterfaceC0365m0 n7 = c0372q.n();
                Z.o d7 = Z.a.d(c0372q2, j5);
                InterfaceC1757j.f17178l.getClass();
                C1761n c1761n2 = C1756i.f17171b;
                if (!z4) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q2.f5678O) {
                    c0372q2.m(c1761n2);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(C1756i.f17174e, c0372q2, a7);
                C0346d.Y(C1756i.f17173d, c0372q2, n7);
                C1755h c1755h5 = C1756i.f17175f;
                if (c0372q2.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                    AbstractC0703a.l(i8, c0372q2, i8, c1755h5);
                }
                C0346d.Y(C1756i.f17172c, c0372q2, d7);
                PlaylistImportScreen.e(m4.d.N(VisualAssets.INSTANCE.appIcon(appIconPack), c0372q2), appIconPack.getLabel(), AbstractC0474a.n(androidx.compose.foundation.layout.d.k(lVar2, 52), B.e.b(f9)), null, null, 0.0f, null, c0372q, 0, 120);
                AbstractC1557c.b(c0372q2, androidx.compose.foundation.layout.d.f(lVar2, 4));
                C1159d c1159d3 = c1159d2;
                O1.b(appIconPack.getLabel(), null, ((AppSettings) w4.getValue()).getAppIcon() == appIconPack ? c1159d3.f12769b : c1159d3.f12772e, E3.a.V(10), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3072, 0, 131058);
                c0372q.q(true);
                c0372q2 = c0372q;
                f8 = f10;
                w0Var2 = w0Var3;
                context2 = context3;
                f9 = f9;
                c1159d2 = c1159d3;
                lVar2 = lVar2;
            }
            C0372q c0372q3 = c0372q2;
            Z.l lVar3 = lVar2;
            c0372q3.q(false);
            c0372q3.q(true);
            O1.b("切换软件图标会更新桌面入口；部分桌面需要返回主屏刷新一次。", androidx.compose.foundation.layout.a.k(lVar3, f5, 8), c1159d2.f12773f, E3.a.V(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3126, 0, 131056);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar3, f9));
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0970l(i5, 4);
        }
    }

    public static final void x(int i5, C0372q c0372q) {
        c0372q.Z(1527046228);
        if (i5 == 0 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            Context context = (Context) c0372q.l(AndroidCompositionLocals_androidKt.f8490b);
            c0372q.X(1057460736);
            Object N4 = c0372q.N();
            Object obj = C0364m.f5651a;
            if (N4 == obj) {
                Object systemService = context.getSystemService("audio");
                C3.l.d(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                N4 = (AudioManager) systemService;
                c0372q.h0(N4);
            }
            AudioManager audioManager = (AudioManager) N4;
            Object c5 = B1.s.c(1057463509, c0372q, false);
            if (c5 == obj) {
                c5 = Integer.valueOf(audioManager.getStreamMaxVolume(3));
                c0372q.h0(c5);
            }
            int intValue = ((Number) c5).intValue();
            c0372q.q(false);
            c0372q.X(1057465989);
            Object N5 = c0372q.N();
            if (N5 == obj) {
                N5 = C0346d.O(audioManager.getStreamVolume(3));
                c0372q.h0(N5);
            }
            C0351f0 c0351f0 = (C0351f0) N5;
            c0372q.q(false);
            float f5 = intValue;
            q("音量", AbstractC0703a.e(E3.a.g0((c0351f0.j() * 100.0f) / f5), "%"), null, c0372q, 6, 4);
            Z.l lVar = Z.l.f7932b;
            Z.o l5 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(lVar, 1.0f), 16, 0.0f, 2);
            v.Q a5 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q, 48);
            int i6 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, l5);
            InterfaceC1757j.f17178l.getClass();
            B3.a aVar = C1756i.f17171b;
            if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C0346d.Y(C1756i.f17174e, c0372q, a5);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                AbstractC0703a.l(i6, c0372q, i6, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            c0372q.X(-769042602);
            boolean i7 = c0372q.i(audioManager);
            Object N6 = c0372q.N();
            if (i7 || N6 == obj) {
                N6 = new ShareCardBuilder(audioManager, 7, c0351f0);
                c0372q.h0(N6);
            }
            c0372q.q(false);
            K.P.c((B3.a) N6, null, false, null, null, V.f.b(1676562163, new C0935y(c1159d, 10), c0372q), c0372q, 196608, 30);
            float j5 = c0351f0.j();
            H3.a aVar2 = new H3.a(0.0f, f5);
            int i8 = intValue - 1;
            int i9 = i8 < 0 ? 0 : i8;
            C0246h1 y2 = y(c0372q);
            Z.o a6 = v.S.a(1.0f);
            c0372q.X(-769034670);
            boolean i10 = c0372q.i(audioManager);
            Object N7 = c0372q.N();
            if (i10 || N7 == obj) {
                N7 = new O3.d(audioManager, 6, c0351f0);
                c0372q.h0(N7);
            }
            c0372q.q(false);
            A1.b(j5, (B3.c) N7, a6, false, aVar2, i9, null, y2, null, c0372q, 0, 328);
            K.L.a(m4.l.D(), null, androidx.compose.foundation.layout.a.l(lVar, 12, 0.0f, 2), c1159d.f12772e, c0372q, 432, 0);
            c0372q.q(true);
            O1.b("调节的是系统媒体音量，与音量键同步", androidx.compose.foundation.layout.a.l(lVar, 20, 0.0f, 2), c1159d.f12773f, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3126, 0, 131056);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0970l(i5, 8);
        }
    }

    public static final C0246h1 y(C0372q c0372q) {
        c0372q.X(-1643525467);
        C0267o1 c0267o1 = C0267o1.f4082a;
        C0389z c0389z = AppTheme.f12781b;
        long j5 = ((C1159d) c0372q.l(c0389z)).f12769b;
        long j6 = ((C1159d) c0372q.l(c0389z)).f12769b;
        long j7 = ((C1159d) c0372q.l(c0389z)).f12775h;
        long j8 = C0743u.f9687g;
        C0246h1 d5 = C0267o1.d((C0289x) c0372q.l(AbstractC0293z.f4286a));
        if (j5 == 16) {
            j5 = d5.f3972a;
        }
        long j9 = j5;
        if (j6 == 16) {
            j6 = d5.f3973b;
        }
        long j10 = j6;
        long j11 = j8 != 16 ? j8 : d5.f3974c;
        if (j7 == 16) {
            j7 = d5.f3975d;
        }
        long j12 = j7;
        long j13 = j8 != 16 ? j8 : d5.f3976e;
        long j14 = j8 != 16 ? j8 : d5.f3977f;
        long j15 = j8 != 16 ? j8 : d5.f3978g;
        long j16 = j8 != 16 ? j8 : d5.f3979h;
        long j17 = j8 != 16 ? j8 : d5.f3980i;
        if (j8 == 16) {
            j8 = d5.f3981j;
        }
        C0246h1 c0246h1 = new C0246h1(j9, j10, j11, j12, j13, j14, j15, j16, j17, j8);
        c0372q.q(false);
        return c0246h1;
    }

    public static final K1 z(C0372q c0372q) {
        long j5;
        long j6;
        c0372q.X(1704376656);
        B0 b02 = B0.f3457a;
        C0389z c0389z = AppTheme.f12781b;
        long j7 = ((C1159d) c0372q.l(c0389z)).f12769b;
        long j8 = ((C1159d) c0372q.l(c0389z)).f12776i;
        long j9 = ((C1159d) c0372q.l(c0389z)).f12771d;
        long j10 = ((C1159d) c0372q.l(c0389z)).f12771d;
        long j11 = ((C1159d) c0372q.l(c0389z)).f12769b;
        long j12 = C0743u.f9687g;
        C0289x c0289x = (C0289x) c0372q.l(AbstractC0293z.f4286a);
        K1 k12 = c0289x.f4237O;
        c0372q.X(1540400102);
        if (k12 == null) {
            long b5 = AbstractC0293z.b(c0289x, 18);
            long b6 = AbstractC0293z.b(c0289x, 18);
            j6 = j8;
            j5 = j7;
            long c5 = C0743u.c(0.38f, AbstractC0293z.b(c0289x, 18));
            long b7 = AbstractC0293z.b(c0289x, 18);
            long j13 = C0743u.f9686f;
            k12 = new K1(b5, b6, c5, b7, j13, j13, j13, j13, AbstractC0293z.b(c0289x, 26), AbstractC0293z.b(c0289x, 2), (G.X) c0372q.l(G.Y.f2591a), AbstractC0293z.b(c0289x, 26), AbstractC0293z.b(c0289x, 24), C0743u.c(0.12f, AbstractC0293z.b(c0289x, 18)), AbstractC0293z.b(c0289x, 2), AbstractC0293z.b(c0289x, 19), AbstractC0293z.b(c0289x, 19), C0743u.c(0.38f, AbstractC0293z.b(c0289x, 18)), AbstractC0293z.b(c0289x, 19), AbstractC0293z.b(c0289x, 19), AbstractC0293z.b(c0289x, 19), C0743u.c(0.38f, AbstractC0293z.b(c0289x, 18)), AbstractC0293z.b(c0289x, 2), AbstractC0293z.b(c0289x, 26), AbstractC0293z.b(c0289x, 19), C0743u.c(0.38f, AbstractC0293z.b(c0289x, 18)), AbstractC0293z.b(c0289x, 2), AbstractC0293z.b(c0289x, 19), AbstractC0293z.b(c0289x, 19), C0743u.c(0.38f, AbstractC0293z.b(c0289x, 18)), AbstractC0293z.b(c0289x, 19), AbstractC0293z.b(c0289x, 19), AbstractC0293z.b(c0289x, 19), C0743u.c(0.38f, AbstractC0293z.b(c0289x, 18)), AbstractC0293z.b(c0289x, 2), AbstractC0293z.b(c0289x, 19), AbstractC0293z.b(c0289x, 19), C0743u.c(0.38f, AbstractC0293z.b(c0289x, 19)), AbstractC0293z.b(c0289x, 19), AbstractC0293z.b(c0289x, 19), AbstractC0293z.b(c0289x, 19), C0743u.c(0.38f, AbstractC0293z.b(c0289x, 19)), AbstractC0293z.b(c0289x, 19));
            c0289x.f4237O = k12;
        } else {
            j5 = j7;
            j6 = j8;
        }
        c0372q.q(false);
        if (j9 == 16) {
            j9 = k12.f3678a;
        }
        long j14 = j9;
        if (j10 == 16) {
            j10 = k12.f3679b;
        }
        long j15 = j10;
        long j16 = j12 != 16 ? j12 : k12.f3680c;
        long j17 = j12 != 16 ? j12 : k12.f3681d;
        long j18 = j12 != 16 ? j12 : k12.f3682e;
        long j19 = j12 != 16 ? j12 : k12.f3683f;
        long j20 = j12 != 16 ? j12 : k12.f3684g;
        long j21 = j12 != 16 ? j12 : k12.f3685h;
        if (j11 == 16) {
            j11 = k12.f3686i;
        }
        long j22 = j11;
        long j23 = j12 != 16 ? j12 : k12.f3687j;
        long j24 = j5 != 16 ? j5 : k12.f3689l;
        long j25 = j6 != 16 ? j6 : k12.f3690m;
        long j26 = j12 != 16 ? j12 : k12.f3691n;
        long j27 = j12 != 16 ? j12 : k12.f3692o;
        long j28 = j12 != 16 ? j12 : k12.f3693p;
        long j29 = j12 != 16 ? j12 : k12.f3694q;
        long j30 = j12 != 16 ? j12 : k12.f3695r;
        long j31 = j12 != 16 ? j12 : k12.f3696s;
        long j32 = j12 != 16 ? j12 : k12.f3697t;
        long j33 = j12 != 16 ? j12 : k12.f3698u;
        long j34 = j12 != 16 ? j12 : k12.f3699v;
        long j35 = j12 != 16 ? j12 : k12.f3700w;
        long j36 = j12 != 16 ? j12 : k12.f3701x;
        long j37 = j12 != 16 ? j12 : k12.f3702y;
        long j38 = j12 != 16 ? j12 : k12.f3703z;
        long j39 = j12 != 16 ? j12 : k12.f3663A;
        long j40 = j12 != 16 ? j12 : k12.f3664B;
        long j41 = j12 != 16 ? j12 : k12.f3665C;
        long j42 = j12 != 16 ? j12 : k12.f3666D;
        long j43 = j12 != 16 ? j12 : k12.f3667E;
        long j44 = j12 != 16 ? j12 : k12.f3668F;
        long j45 = j12 != 16 ? j12 : k12.f3669G;
        long j46 = j12 != 16 ? j12 : k12.H;
        long j47 = j12 != 16 ? j12 : k12.I;
        long j48 = j12 != 16 ? j12 : k12.f3670J;
        long j49 = j12 != 16 ? j12 : k12.f3671K;
        long j50 = j12 != 16 ? j12 : k12.f3672L;
        long j51 = j12 != 16 ? j12 : k12.f3673M;
        long j52 = j12 != 16 ? j12 : k12.f3674N;
        long j53 = j12 != 16 ? j12 : k12.f3675O;
        long j54 = j12 != 16 ? j12 : k12.f3676P;
        if (j12 == 16) {
            j12 = k12.f3677Q;
        }
        K1 k13 = new K1(j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, k12.f3688k, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j40, j41, j42, j43, j44, j45, j46, j47, j48, j49, j50, j51, j52, j53, j54, j12);
        c0372q.q(false);
        return k13;
    }
}
