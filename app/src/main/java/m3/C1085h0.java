/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.C1085h0
 */
package m3;

import com.liuli.music.data.ImportedPlaylist;
import i3.ServiceLocator;
import java.util.List;

/* renamed from: m3.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1085h0 implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12409n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12410o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f12411p;

    public /* synthetic */ C1085h0(int i5, int i6, Object obj) {
        this.f12409n = i6;
        this.f12411p = obj;
        this.f12410o = i5;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f12409n) {
            case 0:
                ServiceLocator.h().j(this.f12410o, ((ImportedPlaylist) this.f12411p).getSongs());
                return o3.z.f13166a;
            default:
                ServiceLocator.h().j(this.f12410o, (List) this.f12411p);
                return o3.z.f13166a;
        }
    }
}
