/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.U
 */
package m3;

import N3.InterfaceC0417w;
import com.liuli.music.data.HomeRepo;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class U extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f12182n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ HomeRepo f12183o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(HomeRepo homeRepo, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12183o = homeRepo;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new U(this.f12183o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((U) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f12182n;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.f12182n = 1;
            if (this.f12183o.refreshGradually(true, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return o3.z.f13166a;
    }
}
