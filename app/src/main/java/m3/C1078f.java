/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "已还原「" "桌面歌词已锁定（点击穿透）" "桌面歌词已解锁，可拖动位置"
 * 【原始类名】m3.C1078f
 */
package m3;

import N.InterfaceC0341a0;
import com.liuli.music.data.AppSettings;
import com.liuli.music.data.SettingsRepo;
import i3.ServiceLocator;
import k3.C0926p;

/* renamed from: m3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1078f implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12360n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12361o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12362p;

    public /* synthetic */ C1078f(k3.w0 w0Var, InterfaceC0341a0 interfaceC0341a0, int i5) {
        this.f12360n = i5;
        this.f12361o = w0Var;
        this.f12362p = interfaceC0341a0;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f12360n) {
            case 0:
                SettingsRepo i5 = ServiceLocator.i();
                N.U0 u02 = this.f12362p;
                i5.update(new C0926p((InterfaceC0341a0) u02, 10));
                this.f12361o.e(B1.s.i("已还原「", ((AppSettings) u02.getValue()).getUiPreset().getLabel(), "」"));
                return o3.z.f13166a;
            default:
                ServiceLocator.i().update(new C1093k(23));
                this.f12361o.e(!((AppSettings) this.f12362p.getValue()).getDesktopLyricsLocked() ? "桌面歌词已锁定（点击穿透）" : "桌面歌词已解锁，可拖动位置");
                return o3.z.f13166a;
        }
    }
}
