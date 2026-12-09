/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】l3.K
 */
package l3;

import com.liuli.music.data.Song;
import i3.ServiceLocator;

/* loaded from: classes.dex */
public final /* synthetic */ class K implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11126n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Song f11127o;

    public /* synthetic */ K(Song song, int i5) {
        this.f11126n = i5;
        this.f11127o = song;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f11126n) {
            case 0:
                ServiceLocator.f().toggleLike(this.f11127o);
                return o3.z.f13166a;
            default:
                ServiceLocator.f().toggleLike(this.f11127o);
                return o3.z.f13166a;
        }
    }
}
