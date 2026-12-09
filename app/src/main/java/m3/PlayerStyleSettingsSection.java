/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】播放器外观设置：底色风格、迷你播放条、极光光晕
 * 【判断依据】界面文案 "底色风格" "迷你播放条形态" "动态极光光晕"
 * 【重命名】m3.C1099m → m3.PlayerStyleSettingsSection（语义推断，非原始命名）
 */
package m3;

import N.C0364m;
import N.C0372q;
import com.liuli.music.data.BaseStyle;
import com.liuli.music.data.MiniStyle;
import com.liuli.music.data.UiLayout;
import v.C1576w;
import v3.InterfaceC1591a;
import w.C1597d;

/* renamed from: m3.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class PlayerStyleSettingsSection implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12459n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ UiLayout f12460o;

    public /* synthetic */ PlayerStyleSettingsSection(UiLayout uiLayout, int i5) {
        this.f12459n = i5;
        this.f12460o = uiLayout;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        switch (this.f12459n) {
            case 0:
                C0372q c0372q = (C0372q) obj2;
                int intValue = ((Number) obj3).intValue();
                C3.l.f((C1576w) obj, "$this$LabSection");
                if ((intValue & 17) == 16 && c0372q.D()) {
                    c0372q.S();
                } else {
                    InterfaceC1591a entries = BaseStyle.getEntries();
                    UiLayout uiLayout = this.f12460o;
                    BaseStyle baseStyle = uiLayout.getBaseStyle();
                    c0372q.X(483819177);
                    Object N4 = c0372q.N();
                    N.V v4 = C0364m.f5651a;
                    if (N4 == v4) {
                        N4 = new C1093k(4);
                        c0372q.h0(N4);
                    }
                    B3.c cVar = (B3.c) N4;
                    Object c5 = B1.s.c(483819653, c0372q, false);
                    if (c5 == v4) {
                        c5 = new C1093k(5);
                        c0372q.h0(c5);
                    }
                    c0372q.q(false);
                    AbstractC1111q.c("底色风格", entries, baseStyle, cVar, (B3.c) c5, c0372q, 27654);
                    InterfaceC1591a entries2 = MiniStyle.getEntries();
                    MiniStyle miniStyle = uiLayout.getMiniStyle();
                    c0372q.X(483823273);
                    Object N5 = c0372q.N();
                    if (N5 == v4) {
                        N5 = new C1093k(6);
                        c0372q.h0(N5);
                    }
                    B3.c cVar2 = (B3.c) N5;
                    Object c6 = B1.s.c(483823749, c0372q, false);
                    if (c6 == v4) {
                        c6 = new C1093k(7);
                        c0372q.h0(c6);
                    }
                    c0372q.q(false);
                    AbstractC1111q.c("迷你播放条形态", entries2, miniStyle, cVar2, (B3.c) c6, c0372q, 27654);
                    boolean aurora = uiLayout.getAurora();
                    c0372q.X(483826594);
                    Object N6 = c0372q.N();
                    if (N6 == v4) {
                        N6 = new C1093k(8);
                        c0372q.h0(N6);
                    }
                    c0372q.q(false);
                    AbstractC1111q.b("动态极光光晕", aurora, (B3.c) N6, c0372q, 390);
                    int cornerDp = uiLayout.getCornerDp();
                    c0372q.X(483829540);
                    Object N7 = c0372q.N();
                    if (N7 == v4) {
                        N7 = new C1093k(9);
                        c0372q.h0(N7);
                    }
                    c0372q.q(false);
                    AbstractC1111q.e("全局圆角", cornerDp, 6, 34, null, (B3.c) N7, c0372q, 200070, 16);
                    float glassStrength = uiLayout.getGlassStrength();
                    c0372q.X(483832969);
                    Object N8 = c0372q.N();
                    if (N8 == v4) {
                        N8 = new C1093k(10);
                        c0372q.h0(N8);
                    }
                    c0372q.q(false);
                    AbstractC1111q.d(glassStrength, (B3.c) N8, c0372q, 28038);
                    int gridColumns = uiLayout.getGridColumns();
                    c0372q.X(483836359);
                    Object N9 = c0372q.N();
                    if (N9 == v4) {
                        N9 = new C1093k(11);
                        c0372q.h0(N9);
                    }
                    c0372q.q(false);
                    AbstractC1111q.e("歌单列数", gridColumns, 2, 4, "列", (B3.c) N9, c0372q, 224646, 0);
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q2 = (C0372q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    AbstractC1111q.f("更多细节微调（选调）", false, V.f.b(-85792031, new PlayerStyleSettingsSection(this.f12460o, 0), c0372q2), c0372q2, 438);
                }
                return o3.z.f13166a;
        }
    }
}
