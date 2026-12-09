/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】分类/我的入口页（风格推荐、全部分类、账号与登录）
 * 【判断依据】界面文案 "风格推荐" "全部分类" "账号与登录"
 * 【原始类名】k3.C0922l
 */
package k3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import com.liuli.music.data.PlatformAccounts;
import g0.C0743u;
import i3.ServiceLocator;
import m0.AbstractC1017F;
import m0.C1024d;
import m0.C1025e;
import m3.NowPlayingScreen;
import m3.DeletePlaylistDialog;
import m3.b2;
import o.InterfaceC1207u;
import w.C1597d;

/* renamed from: k3.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0922l implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10891n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ w0 f10892o;

    public /* synthetic */ C0922l(int i5, w0 w0Var) {
        this.f10891n = i5;
        this.f10892o = w0Var;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        N.V v4 = C0364m.f5651a;
        o3.z zVar = o3.z.f13166a;
        w0 w0Var = this.f10892o;
        switch (this.f10891n) {
            case 0:
                C0372q c0372q = (C0372q) obj2;
                ((Number) obj3).intValue();
                C3.l.f((InterfaceC1207u) obj, "$this$AnimatedVisibility");
                c0372q.X(1921669166);
                boolean i5 = c0372q.i(w0Var);
                Object N4 = c0372q.N();
                if (i5 || N4 == v4) {
                    N4 = new UiActionDispatcher(3, w0Var);
                    c0372q.h0(N4);
                }
                c0372q.q(false);
                NowPlayingScreen.h((B3.a) N4, c0372q, 0);
                return zVar;
            case 1:
                C0372q c0372q2 = (C0372q) obj2;
                int intValue = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue & 17) == 16 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    c0372q2.X(-1506868487);
                    boolean i6 = c0372q2.i(w0Var);
                    Object N5 = c0372q2.N();
                    if (i6 || N5 == v4) {
                        N5 = new UiActionDispatcher(23, w0Var);
                        c0372q2.h0(N5);
                    }
                    c0372q2.q(false);
                    e3.d.v("风格推荐", null, "全部分类", false, (B3.a) N5, c0372q2, 390, 10);
                }
                return zVar;
            case 2:
                C0372q c0372q3 = (C0372q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    PlatformAccounts platformAccounts = (PlatformAccounts) C0346d.w(ServiceLocator.a().getState(), c0372q3).getValue();
                    int loggedPlatforms = platformAccounts.loggedPlatforms();
                    int accountCount = platformAccounts.accountCount();
                    e3.d.m(m4.l.y(), "账号与登录", accountCount > 0 ? B1.s.g("已登录 ", loggedPlatforms, " 个平台") : "未登录", false, V.f.b(23375620, new b2(accountCount, loggedPlatforms, w0Var), c0372q3), c0372q3, 27696);
                }
                return zVar;
            default:
                C0372q c0372q4 = (C0372q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c0372q4.D()) {
                    c0372q4.S();
                } else {
                    C1025e c1025e = android.support.v4.media.session.b.f8234j;
                    if (c1025e == null) {
                        C1024d c1024d = new C1024d("Rounded.Info", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i7 = AbstractC1017F.f11676a;
                        g0.U u4 = new g0.U(C0743u.f9682b);
                        L1.c b5 = B1.s.b(12.0f, 2.0f);
                        b5.k(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                        b5.t(4.48f, 10.0f, 10.0f, 10.0f);
                        b5.t(10.0f, -4.48f, 10.0f, -10.0f);
                        b5.s(17.52f, 2.0f, 12.0f, 2.0f);
                        b5.j();
                        b5.r(12.0f, 17.0f);
                        b5.l(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        b5.w(-4.0f);
                        b5.l(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                        b5.t(1.0f, 0.45f, 1.0f, 1.0f);
                        b5.w(4.0f);
                        b5.l(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                        b5.j();
                        b5.r(13.0f, 9.0f);
                        b5.o(-2.0f);
                        b5.p(11.0f, 7.0f);
                        b5.o(2.0f);
                        b5.w(2.0f);
                        b5.j();
                        C1024d.a(c1024d, b5.f4874n, u4);
                        c1025e = c1024d.b();
                        android.support.v4.media.session.b.f8234j = c1025e;
                    }
                    e3.d.m(c1025e, "关于", "v1.1.8", false, V.f.b(-682444994, new DeletePlaylistDialog(2, w0Var), c0372q4), c0372q4, 27696);
                }
                return zVar;
        }
    }
}
