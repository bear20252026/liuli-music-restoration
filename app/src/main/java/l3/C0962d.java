/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】主题名列表（暖咖小猫/晴空晨曦/海蓝鲸语）
 * 【判断依据】界面文案 "暖咖小猫" "晴空晨曦" "海蓝鲸语"
 * 【原始类名】l3.C0962d
 */
package l3;

import N.InterfaceC0341a0;
import com.liuli.music.data.AppIconPack;
import com.liuli.music.data.IconPack;
import com.liuli.music.data.NavStyle;
import com.liuli.music.data.PlayerStyle;
import com.liuli.music.data.ThemeMode;
import com.liuli.music.data.UiPreset;
import com.liuli.music.data.UserPlaylist;
import com.liuli.music.data.source.CookieTestResult;
import i3.ServiceLocator;
import j3.C0863j;
import j3.PlaybackController;
import m3.AbstractC1111q;
import n3.AppTheme;
import n3.C1156a;
import o.AbstractC1166E;
import o.C1201o;
import p3.AbstractC1307o;
import v.AbstractC1557c;

/* renamed from: l3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0962d implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11220n;

    public /* synthetic */ C0962d(int i5) {
        this.f11220n = i5;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f11220n) {
            case 0:
                C3.l.f((C1201o) obj, "$this$AnimatedContent");
                return e3.g.I(AbstractC1166E.g(new C0962d(1)).a(AbstractC1166E.b(null, 3)), AbstractC1166E.h(new C0962d(2)).a(AbstractC1166E.c(null, 3)));
            case 1:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 2:
                return Integer.valueOf((-((Integer) obj).intValue()) / 2);
            case 3:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 4:
                g0.O o5 = (g0.O) obj;
                C3.l.f(o5, "$this$graphicsLayer");
                o5.b(0.5f);
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                return Integer.valueOf(((Integer) obj).intValue() / 3);
            case AbstractC1557c.f15655d /* 6 */:
                ServiceLocator.i().update(new S(0, ((Boolean) obj).booleanValue()));
                return o3.z.f13166a;
            case 7:
                C0863j c0863j = (C0863j) obj;
                C3.l.f(c0863j, "p");
                w0.j(true, c0863j.f10440a, c0863j.f10443d, c0863j.f10444e);
                return o3.z.f13166a;
            case 8:
                C0863j c0863j2 = (C0863j) obj;
                C3.l.f(c0863j2, "p");
                w0.j(true, c0863j2.f10440a, c0863j2.f10443d, c0863j2.f10444e);
                return o3.z.f13166a;
            case AbstractC1557c.f15654c /* 9 */:
                ServiceLocator.h().n(E3.a.g0(((Float) obj).floatValue() * 20) / 20.0f);
                return o3.z.f13166a;
            case AbstractC1557c.f15656e /* 10 */:
                ServiceLocator.i().update(new S(1, ((Boolean) obj).booleanValue()));
                return o3.z.f13166a;
            case 11:
                ServiceLocator.i().update(new S(2, ((Boolean) obj).booleanValue()));
                return o3.z.f13166a;
            case 12:
                ServiceLocator.i().update(new S(4, ((Boolean) obj).booleanValue()));
                return o3.z.f13166a;
            case 13:
                ServiceLocator.i().update(new PlaybackController(((Float) obj).floatValue(), 1));
                return o3.z.f13166a;
            case 14:
                C3.l.f((CookieTestResult) obj, "it");
                return o3.z.f13166a;
            case 15:
                UserPlaylist userPlaylist = (UserPlaylist) obj;
                C3.l.f(userPlaylist, "it");
                return userPlaylist.getId();
            case 16:
                UiPreset uiPreset = (UiPreset) obj;
                C3.l.f(uiPreset, "it");
                return uiPreset.name();
            case 17:
                ThemeMode themeMode = (ThemeMode) obj;
                C3.l.f(themeMode, "it");
                return themeMode.getLabel();
            case 18:
                return ((C1156a) AppTheme.f12780a.get(((Integer) obj).intValue())).f12759a;
            case 19:
                ServiceLocator.i().update(new Y(((Integer) obj).intValue(), 2));
                return o3.z.f13166a;
            case 20:
                NavStyle navStyle = (NavStyle) obj;
                C3.l.f(navStyle, "it");
                return navStyle.getLabel();
            case 21:
                NavStyle navStyle2 = (NavStyle) obj;
                C3.l.f(navStyle2, "it");
                AbstractC1111q.g(new N2.b(14, navStyle2));
                return o3.z.f13166a;
            case 22:
                PlayerStyle playerStyle = (PlayerStyle) obj;
                C3.l.f(playerStyle, "it");
                return playerStyle.getLabel();
            case 23:
                PlayerStyle playerStyle2 = (PlayerStyle) obj;
                C3.l.f(playerStyle2, "st");
                ServiceLocator.i().update(new O(playerStyle2, 1));
                return o3.z.f13166a;
            case 24:
                return (String) AbstractC1307o.W("暖咖小猫", "晴空晨曦", "海蓝鲸语", "奶油小熊", "灰白涂鸦猫").get(((Integer) obj).intValue());
            case 25:
                ServiceLocator.i().update(new Y(((Integer) obj).intValue(), 3));
                return o3.z.f13166a;
            case 26:
                IconPack iconPack = (IconPack) obj;
                C3.l.f(iconPack, "it");
                return iconPack.getLabel();
            case 27:
                IconPack iconPack2 = (IconPack) obj;
                C3.l.f(iconPack2, "ip");
                AbstractC1111q.g(new t0(iconPack2, 1));
                return o3.z.f13166a;
            case 28:
                AppIconPack appIconPack = (AppIconPack) obj;
                C3.l.f(appIconPack, "it");
                return appIconPack.getLabel();
            default:
                AbstractC1111q.g(new S(8, ((Boolean) obj).booleanValue()));
                return o3.z.f13166a;
        }
    }

    public /* synthetic */ C0962d(int i5, InterfaceC0341a0 interfaceC0341a0) {
        this.f11220n = i5;
    }
}
