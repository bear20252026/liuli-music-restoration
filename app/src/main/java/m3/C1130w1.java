/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.C1130w1
 */
package m3;

import N.C0351f0;
import N.InterfaceC0341a0;
import com.liuli.music.data.SettingsRepo;
import i3.ServiceLocator;

/* renamed from: m3.w1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1130w1 implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12604n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12605o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12606p;

    public /* synthetic */ C1130w1(int i5, InterfaceC0341a0 interfaceC0341a0, int i6) {
        this.f12604n = i6;
        this.f12605o = i5;
        this.f12606p = interfaceC0341a0;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f12604n) {
            case 0:
                this.f12606p.setValue(Integer.valueOf(this.f12605o));
                return o3.z.f13166a;
            default:
                SettingsRepo i5 = ServiceLocator.i();
                int i6 = this.f12605o;
                i5.update(new l3.Y(i6, 7));
                ServiceLocator.b().applyLimit(i6);
                C0351f0 c0351f0 = (C0351f0) this.f12606p;
                c0351f0.k(c0351f0.j() + 1);
                return o3.z.f13166a;
        }
    }
}
