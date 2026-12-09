/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.N0
 */
package m3;

import N.InterfaceC0341a0;
import com.liuli.music.data.LibraryRepo;
import e1.AvatarComponents;
import i3.ServiceLocator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class N0 implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12063n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12064o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12065p;

    public /* synthetic */ N0(InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, int i5) {
        this.f12063n = i5;
        this.f12064o = interfaceC0341a0;
        this.f12065p = interfaceC0341a02;
    }

    @Override // B3.a
    public final Object a() {
        o3.z zVar = o3.z.f13166a;
        InterfaceC0341a0 interfaceC0341a0 = this.f12065p;
        InterfaceC0341a0 interfaceC0341a02 = this.f12064o;
        switch (this.f12063n) {
            case 0:
                List list = NowPlayingScreen.f12327a;
                interfaceC0341a02.setValue(Boolean.TRUE);
                interfaceC0341a0.setValue(Boolean.FALSE);
                return zVar;
            case 1:
                List list2 = NowPlayingScreen.f12327a;
                interfaceC0341a02.setValue(Boolean.FALSE);
                interfaceC0341a0.setValue(Boolean.TRUE);
                return zVar;
            case 2:
                List list3 = NowPlayingScreen.f12327a;
                interfaceC0341a02.setValue(Boolean.FALSE);
                interfaceC0341a0.setValue(Boolean.TRUE);
                return zVar;
            default:
                LibraryRepo.createPlaylist$default(ServiceLocator.f(), (String) interfaceC0341a02.getValue(), null, null, null, null, 30, null);
                AvatarComponents.g(interfaceC0341a0, false);
                return zVar;
        }
    }
}
