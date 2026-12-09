/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.N1
 */
package m3;

import com.liuli.music.data.Song;
import i3.ServiceLocator;

/* loaded from: classes.dex */
public final class N1 implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Song f12066n;

    public N1(Song song) {
        this.f12066n = song;
    }

    @Override // B3.a
    public final Object a() {
        ServiceLocator.h().k(this.f12066n);
        return o3.z.f13166a;
    }
}
