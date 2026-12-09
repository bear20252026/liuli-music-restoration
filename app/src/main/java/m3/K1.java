/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.K1
 */
package m3;

import N.InterfaceC0341a0;
import N3.InterfaceC0417w;
import com.liuli.music.data.AppSettings;
import com.liuli.music.data.Source;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class K1 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ T1 f12027n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12028o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K1(T1 t12, InterfaceC0341a0 interfaceC0341a0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12027n = t12;
        this.f12028o = interfaceC0341a0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new K1(this.f12027n, (InterfaceC0341a0) this.f12028o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        K1 k12 = (K1) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2);
        o3.z zVar = o3.z.f13166a;
        k12.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        T1 t12 = this.f12027n;
        Source source = (Source) t12.f12175d.getValue();
        if (source != null && !((AppSettings) this.f12028o.getValue()).isSourceEnabled(source)) {
            t12.e(null);
        }
        return o3.z.f13166a;
    }
}
