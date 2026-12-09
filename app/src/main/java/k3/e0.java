/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】MainActivity 的根 composable（主题 + 主界面）
 * 【原始类名】k3.e0
 */
package k3;

import N.C0346d;
import N.C0372q;
import N.InterfaceC0341a0;
import com.liuli.music.data.AppSettings;
import com.liuli.music.ui.MainActivity;
import i3.ServiceLocator;
import n3.AppTheme;

/* loaded from: classes.dex */
public final class e0 implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10870n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ MainActivity f10871o;

    public /* synthetic */ e0(MainActivity mainActivity, int i5) {
        this.f10870n = i5;
        this.f10871o = mainActivity;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f10870n) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    MainActivity mainActivity = this.f10871o;
                    MainScreen.a(mainActivity.H, mainActivity.I, c0372q, 0);
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    InterfaceC0341a0 w4 = C0346d.w(ServiceLocator.i().getState(), c0372q2);
                    AppTheme.a(((AppSettings) w4.getValue()).getThemeMode(), ((AppSettings) w4.getValue()).getAccentIndex(), ((AppSettings) w4.getValue()).getUi(), V.f.b(-2027399165, new e0(this.f10871o, 0), c0372q2), c0372q2, 3072);
                }
                return o3.z.f13166a;
        }
    }
}
