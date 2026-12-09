/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】k3.C0902M
 */
package k3;

import N.InterfaceC0341a0;
import N.U0;
import com.liuli.music.data.Song;
import i3.ServiceLocator;
import java.util.List;

/* renamed from: k3.M, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0902M implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10768n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ U0 f10769o;

    public /* synthetic */ C0902M(int i5, InterfaceC0341a0 interfaceC0341a0) {
        this.f10768n = i5;
        this.f10769o = interfaceC0341a0;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f10768n) {
            case 0:
                Song song = (Song) this.f10769o.getValue();
                if (song != null) {
                    ServiceLocator.f().toggleLike(song);
                }
                return o3.z.f13166a;
            case 1:
                Song song2 = (Song) this.f10769o.getValue();
                if (song2 != null) {
                    ServiceLocator.f().toggleLike(song2);
                }
                return o3.z.f13166a;
            default:
                return Integer.valueOf(((List) this.f10769o.getValue()).size());
        }
    }
}
