/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】主题快捷切换
 * 【判断依据】界面文案 "自定义 · " "一键快捷切换主题" "功能 "
 * 【原始类名】l3.f0
 */
package l3;

import K.C0289x;
import K.T1;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.U0;
import a4.ShareCardBuilder;
import com.liuli.music.data.AppSettings;
import f1.AbstractC0703a;
import j3.C0863j;
import java.util.List;
import m3.C1084h;
import m3.AboutSettingsSection;
import m3.N0;
import n3.C1158c;
import n3.C1159d;

/* loaded from: classes.dex */
public final class f0 implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11236n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f11237o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f11238p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f11239q;

    public /* synthetic */ f0(Object obj, Object obj2, Object obj3, int i5) {
        this.f11236n = i5;
        this.f11238p = obj;
        this.f11237o = obj2;
        this.f11239q = obj3;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11236n) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    for (C0863j c0863j : (List) this.f11238p) {
                        String str = c0863j.f10441b;
                        boolean a5 = C3.l.a(c0863j.f10440a, (String) this.f11237o);
                        c0372q.X(-1168830352);
                        Object obj3 = (B3.c) this.f11239q;
                        boolean g5 = c0372q.g(obj3) | c0372q.i(c0863j);
                        Object N4 = c0372q.N();
                        if (g5 || N4 == C0364m.f5651a) {
                            N4 = new ShareCardBuilder(obj3, 8, c0863j);
                            c0372q.h0(N4);
                        }
                        c0372q.q(false);
                        w0.f(str, a5, null, (B3.a) N4, c0372q, 0);
                    }
                }
                return o3.z.f13166a;
            case 1:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    c0372q2.X(260600846);
                    String str2 = (String) this.f11237o;
                    boolean g6 = c0372q2.g(str2);
                    k3.w0 w0Var = (k3.w0) this.f11238p;
                    boolean i5 = g6 | c0372q2.i(w0Var);
                    Object N5 = c0372q2.N();
                    if (i5 || N5 == C0364m.f5651a) {
                        N5 = new com.liuli.music.data.f(str2, w0Var, (InterfaceC0341a0) this.f11239q, 11);
                        c0372q2.h0(N5);
                    }
                    c0372q2.q(false);
                    K.P.e((B3.a) N5, null, false, null, null, null, null, null, null, m3.G.f11989f, c0372q2, 805306368, 510);
                }
                return o3.z.f13166a;
            case 2:
                C0372q c0372q3 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    c0372q3.X(753934612);
                    Object N6 = c0372q3.N();
                    if (N6 == C0364m.f5651a) {
                        N6 = new N0((InterfaceC0341a0) this.f11238p, (InterfaceC0341a0) this.f11237o, 3);
                        c0372q3.h0(N6);
                    }
                    c0372q3.q(false);
                    K.P.e((B3.a) N6, null, false, null, null, null, null, null, null, V.f.b(1323953166, new C1084h((C1159d) this.f11239q, 11), c0372q3), c0372q3, 805306374, 510);
                }
                return o3.z.f13166a;
            case 3:
                C0372q c0372q4 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q4.D()) {
                    c0372q4.S();
                } else {
                    U0 u02 = (U0) this.f11239q;
                    String h5 = ((AppSettings) u02.getValue()).getUiCustomized() ? AbstractC0703a.h("自定义 · ", ((AppSettings) u02.getValue()).getUiPreset().getLabel()) : ((AppSettings) u02.getValue()).getUiPreset().getLabel();
                    c0372q4.X(-1641509189);
                    k3.w0 w0Var2 = (k3.w0) this.f11238p;
                    boolean i6 = c0372q4.i(w0Var2);
                    Object N7 = c0372q4.N();
                    N.V v4 = C0364m.f5651a;
                    if (i6 || N7 == v4) {
                        N7 = new AboutSettingsSection(14, w0Var2);
                        c0372q4.h0(N7);
                    }
                    c0372q4.q(false);
                    e3.d.p("一键快捷切换主题", h5, (B3.a) N7, c0372q4, 6);
                    String str3 = "功能 " + ((AppSettings) u02.getValue()).getUi().getIconPack().getLabel() + " · 桌面 " + ((AppSettings) u02.getValue()).getAppIcon().getLabel();
                    c0372q4.X(-1641504929);
                    boolean i7 = c0372q4.i(w0Var2);
                    Object N8 = c0372q4.N();
                    if (i7 || N8 == v4) {
                        N8 = new AboutSettingsSection(15, w0Var2);
                        c0372q4.h0(N8);
                    }
                    c0372q4.q(false);
                    e3.d.p("图标 / 双图背景 / 软件图标", str3, (B3.a) N8, c0372q4, 6);
                    String label = ((AppSettings) u02.getValue()).getPlayerStyle().getLabel();
                    c0372q4.X(-1641501924);
                    boolean i8 = c0372q4.i(w0Var2);
                    Object N9 = c0372q4.N();
                    if (i8 || N9 == v4) {
                        N9 = new AboutSettingsSection(16, w0Var2);
                        c0372q4.h0(N9);
                    }
                    c0372q4.q(false);
                    e3.d.p("播放器样式", label, (B3.a) N9, c0372q4, 6);
                    c0372q4.X(-1641499080);
                    boolean i9 = c0372q4.i(w0Var2);
                    Object N10 = c0372q4.N();
                    if (i9 || N10 == v4) {
                        N10 = new AboutSettingsSection(17, w0Var2);
                        c0372q4.h0(N10);
                    }
                    c0372q4.q(false);
                    e3.d.p("更多外观自定义", "主题色 / 导航 / 布局", (B3.a) N10, c0372q4, 54);
                    C1158c c1158c = (C1158c) this.f11237o;
                    String a6 = c1158c.a();
                    c0372q4.X(-1641496244);
                    boolean i10 = c0372q4.i(w0Var2) | c0372q4.g(c1158c);
                    Object N11 = c0372q4.N();
                    if (i10 || N11 == v4) {
                        N11 = new ShareCardBuilder(w0Var2, 21, c1158c);
                        c0372q4.h0(N11);
                    }
                    c0372q4.q(false);
                    e3.d.p("当前设备形态（自动识别）", a6, (B3.a) N11, c0372q4, 6);
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q5 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q5.D()) {
                    c0372q5.S();
                } else {
                    K.N.a((C0289x) this.f11238p, null, (T1) this.f11237o, (V.a) ((B3.e) this.f11239q), c0372q5, 384);
                }
                return o3.z.f13166a;
        }
    }

    public f0(String str, k3.w0 w0Var, InterfaceC0341a0 interfaceC0341a0) {
        this.f11236n = 1;
        this.f11237o = str;
        this.f11238p = w0Var;
        this.f11239q = interfaceC0341a0;
    }
}
