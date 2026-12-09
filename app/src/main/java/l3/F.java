/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】l3.F
 */
package l3;

import N.InterfaceC0341a0;
import N.U0;
import N3.LyricLineRenderer;
import android.content.Context;
import com.liuli.music.data.LibraryData;
import com.liuli.music.data.UiLayout;
import com.liuli.music.data.UiPreset;
import com.liuli.music.data.UserPlaylist;
import java.util.List;
import m3.ThemePickerScreen;
import m3.C1084h;
import m3.AppearanceSettingsSection;
import m3.PlayerStyleSettingsSection;
import m3.C1102n;
import n3.C1159d;
import w.C1602i;

/* loaded from: classes.dex */
public final /* synthetic */ class F implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11108n = 1;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ U0 f11109o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1159d f11110p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f11111q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f11112r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f11113s;

    public /* synthetic */ F(InterfaceC0341a0 interfaceC0341a0, List list, k3.w0 w0Var, B3.a aVar, C1159d c1159d) {
        this.f11109o = interfaceC0341a0;
        this.f11111q = list;
        this.f11112r = w0Var;
        this.f11113s = aVar;
        this.f11110p = c1159d;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f11108n) {
            case 0:
                C1602i c1602i = (C1602i) obj;
                C3.l.f(c1602i, "$this$LazyColumn");
                List list = (List) this.f11109o.getValue();
                LyricLineRenderer c0412q = new LyricLineRenderer(9);
                c1602i.U(list.size(), new o0(c0412q, list, 0), new G.J(5, list), new V.a(-1091073711, new e0(list, this.f11110p, (InterfaceC0341a0) ((U0) this.f11111q), (InterfaceC0341a0) ((U0) this.f11112r), (InterfaceC0341a0) ((U0) this.f11113s)), true));
                return o3.z.f13166a;
            case 1:
                C1602i c1602i2 = (C1602i) obj;
                C3.l.f(c1602i2, "$this$LazyColumn");
                List<UserPlaylist> playlists = ((LibraryData) this.f11109o.getValue()).getPlaylists();
                C0962d c0962d = new C0962d(15);
                c1602i2.U(playlists.size(), new d0(c0962d, playlists, 0), new G.J(4, playlists), new V.a(-632812321, new e0(playlists, (List) this.f11111q, (k3.w0) this.f11112r, (B3.a) this.f11113s, this.f11110p), true));
                return o3.z.f13166a;
            default:
                C1602i c1602i3 = (C1602i) obj;
                C3.l.f(c1602i3, "$this$LazyColumn");
                InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) this.f11109o;
                k3.w0 w0Var = (k3.w0) this.f11111q;
                C1159d c1159d = this.f11110p;
                C1602i.T(c1602i3, null, new V.a(-1965664910, new ThemePickerScreen(interfaceC0341a0, w0Var, c1159d, 1), true), 3);
                C1602i.T(c1602i3, null, new V.a(-4994789, new C1084h(c1159d, 0), true), 3);
                List<UiPreset> featured = UiPreset.Companion.getFeatured();
                c1602i3.U(featured.size(), new d0(new C0962d(16), featured, 1), new G.J(8, featured), new V.a(-632812321, new C1102n(featured, w0Var, interfaceC0341a0, c1159d, 0), true));
                C1602i.T(c1602i3, null, new V.a(2105696570, new C1084h(c1159d, 1), true), 3);
                Context context = (Context) this.f11113s;
                UiLayout uiLayout = (UiLayout) this.f11112r;
                C1602i.T(c1602i3, null, new V.a(-78579367, new AppearanceSettingsSection(uiLayout, context, interfaceC0341a0, 1), true), 3);
                C1602i.T(c1602i3, null, new V.a(2032111992, new PlayerStyleSettingsSection(uiLayout, 1), true), 3);
                return o3.z.f13166a;
        }
    }

    public /* synthetic */ F(InterfaceC0341a0 interfaceC0341a0, k3.w0 w0Var, C1159d c1159d, UiLayout uiLayout, Context context) {
        this.f11109o = interfaceC0341a0;
        this.f11111q = w0Var;
        this.f11110p = c1159d;
        this.f11112r = uiLayout;
        this.f11113s = context;
    }

    public /* synthetic */ F(InterfaceC0341a0 interfaceC0341a0, C1159d c1159d, InterfaceC0341a0 interfaceC0341a02, InterfaceC0341a0 interfaceC0341a03, InterfaceC0341a0 interfaceC0341a04) {
        this.f11109o = interfaceC0341a0;
        this.f11110p = c1159d;
        this.f11111q = interfaceC0341a02;
        this.f11112r = interfaceC0341a03;
        this.f11113s = interfaceC0341a04;
    }
}
