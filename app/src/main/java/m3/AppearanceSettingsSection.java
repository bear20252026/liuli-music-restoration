/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】外观设置分区：主题模式、主题色、底部导航风格、图标包
 * 【判断依据】界面文案 "主题模式" "主题色（自动同步图标配色）" "底部导航风格"
 * 【重命名】m3.C1096l → m3.AppearanceSettingsSection（语义推断，非原始命名）
 */
package m3;

import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import android.content.Context;
import com.liuli.music.data.AppIconPack;
import com.liuli.music.data.AppSettings;
import com.liuli.music.data.IconPack;
import com.liuli.music.data.NavStyle;
import com.liuli.music.data.PlayerStyle;
import com.liuli.music.data.ThemeMode;
import com.liuli.music.data.UiLayout;
import java.util.List;
import l3.C0962d;
import n3.AppTheme;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import v.C1576w;
import v3.InterfaceC1591a;
import w.C1597d;

/* renamed from: m3.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class AppearanceSettingsSection implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12448n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ UiLayout f12449o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Context f12450p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12451q;

    public /* synthetic */ AppearanceSettingsSection(UiLayout uiLayout, Context context, InterfaceC0341a0 interfaceC0341a0, int i5) {
        this.f12448n = i5;
        this.f12449o = uiLayout;
        this.f12450p = context;
        this.f12451q = interfaceC0341a0;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        switch (this.f12448n) {
            case 0:
                C0372q c0372q = (C0372q) obj2;
                int intValue = ((Number) obj3).intValue();
                C3.l.f((C1576w) obj, "$this$LabSection");
                if ((intValue & 17) == 16 && c0372q.D()) {
                    c0372q.S();
                } else {
                    InterfaceC1591a entries = ThemeMode.getEntries();
                    N.U0 u02 = this.f12451q;
                    ThemeMode themeMode = ((AppSettings) u02.getValue()).getThemeMode();
                    c0372q.X(483718057);
                    Object N4 = c0372q.N();
                    N.V v4 = C0364m.f5651a;
                    if (N4 == v4) {
                        N4 = new C0962d(17);
                        c0372q.h0(N4);
                    }
                    B3.c cVar = (B3.c) N4;
                    Object c5 = B1.s.c(483718618, c0372q, false);
                    if (c5 == v4) {
                        c5 = new C1093k(3);
                        c0372q.h0(c5);
                    }
                    c0372q.q(false);
                    AbstractC1111q.c("主题模式", entries, themeMode, cVar, (B3.c) c5, c0372q, 27654);
                    List list = AppTheme.f12780a;
                    C3.l.f(list, "<this>");
                    List F02 = AbstractC1306n.F0(new H3.b(0, list.size() - 1, 1));
                    Integer valueOf = Integer.valueOf(m4.d.q(((AppSettings) u02.getValue()).getAccentIndex(), 0, AbstractC1307o.V(list)));
                    c0372q.X(483726353);
                    Object N5 = c0372q.N();
                    if (N5 == v4) {
                        N5 = new C0962d(18);
                        c0372q.h0(N5);
                    }
                    B3.c cVar2 = (B3.c) N5;
                    Object c6 = B1.s.c(483727427, c0372q, false);
                    if (c6 == v4) {
                        c6 = new C0962d(19);
                        c0372q.h0(c6);
                    }
                    c0372q.q(false);
                    AbstractC1111q.c("主题色（自动同步图标配色）", F02, valueOf, cVar2, (B3.c) c6, c0372q, 27654);
                    InterfaceC1591a entries2 = NavStyle.getEntries();
                    UiLayout uiLayout = this.f12449o;
                    NavStyle navStyle = uiLayout.getNavStyle();
                    c0372q.X(483741801);
                    Object N6 = c0372q.N();
                    if (N6 == v4) {
                        N6 = new C0962d(20);
                        c0372q.h0(N6);
                    }
                    B3.c cVar3 = (B3.c) N6;
                    Object c7 = B1.s.c(483742276, c0372q, false);
                    if (c7 == v4) {
                        c7 = new C0962d(21);
                        c0372q.h0(c7);
                    }
                    c0372q.q(false);
                    AbstractC1111q.c("底部导航风格", entries2, navStyle, cVar3, (B3.c) c7, c0372q, 27654);
                    InterfaceC1591a entries3 = PlayerStyle.getEntries();
                    PlayerStyle playerStyle = ((AppSettings) u02.getValue()).getPlayerStyle();
                    c0372q.X(483745929);
                    Object N7 = c0372q.N();
                    if (N7 == v4) {
                        N7 = new C0962d(22);
                        c0372q.h0(N7);
                    }
                    B3.c cVar4 = (B3.c) N7;
                    Object c8 = B1.s.c(483746494, c0372q, false);
                    if (c8 == v4) {
                        c8 = new C0962d(23);
                        c0372q.h0(c8);
                    }
                    c0372q.q(false);
                    AbstractC1111q.c("播放器样式", entries3, playerStyle, cVar4, (B3.c) c8, c0372q, 27654);
                    List W4 = AbstractC1307o.W(0, 1, 2, 3, 4);
                    Integer valueOf2 = Integer.valueOf(m4.d.q(((AppSettings) u02.getValue()).getBannerIndex(), 0, 4));
                    c0372q.X(483756756);
                    Object N8 = c0372q.N();
                    if (N8 == v4) {
                        N8 = new C0962d(24);
                        c0372q.h0(N8);
                    }
                    B3.c cVar5 = (B3.c) N8;
                    Object c9 = B1.s.c(483759366, c0372q, false);
                    if (c9 == v4) {
                        c9 = new C0962d(25);
                        c0372q.h0(c9);
                    }
                    c0372q.q(false);
                    AbstractC1111q.c("个人页全屏双图背景", W4, valueOf2, cVar5, (B3.c) c9, c0372q, 27702);
                    InterfaceC1591a entries4 = IconPack.getEntries();
                    IconPack iconPack = uiLayout.getIconPack();
                    c0372q.X(483766537);
                    Object N9 = c0372q.N();
                    if (N9 == v4) {
                        N9 = new C0962d(26);
                        c0372q.h0(N9);
                    }
                    B3.c cVar6 = (B3.c) N9;
                    Object c10 = B1.s.c(483767018, c0372q, false);
                    if (c10 == v4) {
                        c10 = new C0962d(27);
                        c0372q.h0(c10);
                    }
                    c0372q.q(false);
                    AbstractC1111q.c("功能图标包", entries4, iconPack, cVar6, (B3.c) c10, c0372q, 27654);
                    InterfaceC1591a entries5 = AppIconPack.getEntries();
                    AppIconPack appIcon = ((AppSettings) u02.getValue()).getAppIcon();
                    c0372q.X(483771433);
                    Object N10 = c0372q.N();
                    if (N10 == v4) {
                        N10 = new C0962d(28);
                        c0372q.h0(N10);
                    }
                    B3.c cVar7 = (B3.c) N10;
                    c0372q.q(false);
                    c0372q.X(483772055);
                    Context context = this.f12450p;
                    boolean i5 = c0372q.i(context);
                    Object N11 = c0372q.N();
                    if (i5 || N11 == v4) {
                        N11 = new N2.b(16, context);
                        c0372q.h0(N11);
                    }
                    c0372q.q(false);
                    AbstractC1111q.c("桌面软件图标", entries5, appIcon, cVar7, (B3.c) N11, c0372q, 3078);
                    boolean whaleTheme = uiLayout.getWhaleTheme();
                    c0372q.X(483779802);
                    Object N12 = c0372q.N();
                    if (N12 == v4) {
                        N12 = new C0962d(29);
                        c0372q.h0(N12);
                    }
                    c0372q.q(false);
                    AbstractC1111q.b("启用海蓝鲸语插画", whaleTheme, (B3.c) N12, c0372q, 390);
                    boolean ragdollTheme = uiLayout.getRagdollTheme();
                    c0372q.X(483788696);
                    Object N13 = c0372q.N();
                    if (N13 == v4) {
                        N13 = new C1093k(0);
                        c0372q.h0(N13);
                    }
                    c0372q.q(false);
                    AbstractC1111q.b("启用暖咖小猫插画", ragdollTheme, (B3.c) N13, c0372q, 390);
                    boolean bearTheme = uiLayout.getBearTheme();
                    c0372q.X(483797435);
                    Object N14 = c0372q.N();
                    if (N14 == v4) {
                        N14 = new C1093k(1);
                        c0372q.h0(N14);
                    }
                    c0372q.q(false);
                    AbstractC1111q.b("启用奶油小熊插画", bearTheme, (B3.c) N14, c0372q, 390);
                    boolean catTheme = uiLayout.getCatTheme();
                    c0372q.X(483806268);
                    Object N15 = c0372q.N();
                    if (N15 == v4) {
                        N15 = new C1093k(2);
                        c0372q.h0(N15);
                    }
                    c0372q.q(false);
                    AbstractC1111q.b("启用灰白涂鸦猫插画", catTheme, (B3.c) N15, c0372q, 390);
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q2 = (C0372q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    AbstractC1111q.f("常用外观微调（展开修改）", false, V.f.b(2098483906, new AppearanceSettingsSection(this.f12449o, this.f12450p, (InterfaceC0341a0) this.f12451q, 0), c0372q2), c0372q2, 438);
                }
                return o3.z.f13166a;
        }
    }
}
