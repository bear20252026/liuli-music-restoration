/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】k3.C0907S
 */
package k3;

import N.InterfaceC0341a0;
import N.U0;
import N3.InterfaceC0417w;
import com.liuli.music.data.Song;
import i3.ServiceLocator;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: k3.S, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0907S extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ U0 f10796n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0907S(InterfaceC0341a0 interfaceC0341a0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f10796n = interfaceC0341a0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0907S((InterfaceC0341a0) this.f10796n, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0907S c0907s = (C0907S) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2);
        o3.z zVar = o3.z.f13166a;
        c0907s.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        Song song = (Song) this.f10796n.getValue();
        if (song != null) {
            ServiceLocator.g().load(song);
        }
        return o3.z.f13166a;
    }
}
