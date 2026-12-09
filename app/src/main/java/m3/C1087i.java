/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.C1087i
 */
package m3;

import com.liuli.music.data.AppSettings;
import com.liuli.music.data.UiPreset;

/* renamed from: m3.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1087i implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ UiPreset f12417n;

    public C1087i(UiPreset uiPreset) {
        this.f12417n = uiPreset;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        AppSettings appSettings = (AppSettings) obj;
        C3.l.f(appSettings, "it");
        return this.f12417n.applyTo(appSettings);
    }
}
