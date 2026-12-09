/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】粘贴 Cookie 并添加账号
 * 【判断依据】界面文案 "请先粘贴 Cookie" " 已添加 "
 * 【重命名】l3.C0957C → l3.CookieAddAction（语义推断，非原始命名）
 */
package l3;

import N.InterfaceC0341a0;
import N.U0;
import com.liuli.music.data.AccountRepo;
import com.liuli.music.data.CookieAccount;
import com.liuli.music.data.LibraryRepo;
import com.liuli.music.data.PlayerShortcut;
import com.liuli.music.data.UserPlaylist;
import i3.ServiceLocator;
import m3.NowPlayingScreen;
import m3.C1077e1;

/* renamed from: l3.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CookieAddAction implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11090n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f11091o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f11092p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f11093q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f11094r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f11095s;

    public /* synthetic */ CookieAddAction(Object obj, Object obj2, Object obj3, Object obj4, InterfaceC0341a0 interfaceC0341a0, int i5) {
        this.f11090n = i5;
        this.f11092p = obj;
        this.f11093q = obj2;
        this.f11094r = obj3;
        this.f11091o = obj4;
        this.f11095s = interfaceC0341a0;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f11090n) {
            case 0:
                String str = (String) this.f11092p;
                boolean u02 = K3.o.u0(str);
                k3.w0 w0Var = (k3.w0) this.f11091o;
                if (u02) {
                    w0Var.e("请先粘贴 Cookie");
                } else {
                    AccountRepo a5 = ServiceLocator.a();
                    String str2 = (String) this.f11093q;
                    CookieAccount add$default = AccountRepo.add$default(a5, str2, str, null, 4, null);
                    ((X.v) this.f11095s).put(str2, "");
                    w0Var.e(((String) this.f11094r) + " 已添加 " + add$default.getLabel());
                }
                return o3.z.f13166a;
            case 1:
                if (NowPlayingScreen.l((InterfaceC0341a0) this.f11094r)) {
                    NowPlayingScreen.o((k3.w0) this.f11091o, (InterfaceC0341a0) ((U0) this.f11095s), (PlayerShortcut) this.f11092p);
                } else {
                    ((C1077e1) this.f11093q).f12355h.a();
                }
                return o3.z.f13166a;
            case 2:
                LibraryRepo f5 = ServiceLocator.f();
                String str3 = (String) ((InterfaceC0341a0) this.f11093q).getValue();
                if (K3.o.u0(str3)) {
                    str3 = ((UserPlaylist) this.f11094r).getName();
                }
                f5.renamePlaylist((String) this.f11092p, str3, (String) ((InterfaceC0341a0) this.f11091o).getValue());
                ((InterfaceC0341a0) this.f11095s).setValue(Boolean.FALSE);
                return o3.z.f13166a;
            default:
                ServiceLocator.i().update(new com.liuli.music.data.source.b((InterfaceC0341a0) this.f11093q, (InterfaceC0341a0) this.f11094r, (InterfaceC0341a0) this.f11091o, (InterfaceC0341a0) this.f11095s, 4));
                ((B3.a) this.f11092p).a();
                return o3.z.f13166a;
        }
    }

    public /* synthetic */ CookieAddAction(String str, k3.w0 w0Var, String str2, X.v vVar, String str3) {
        this.f11090n = 0;
        this.f11092p = str;
        this.f11091o = w0Var;
        this.f11093q = str2;
        this.f11095s = vVar;
        this.f11094r = str3;
    }
}
