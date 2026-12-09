/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】i3.C0833b
 */
package i3;

import B3.e;
import N3.InterfaceC0417w;
import com.liuli.music.data.HomeRepo;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: i3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0833b extends AbstractC1548i implements e {

    /* renamed from: n, reason: collision with root package name */
    public int f10126n;

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new AbstractC1548i(2, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0833b) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f10126n;
        if (i5 == 0) {
            e3.d.a0(obj);
            HomeRepo d5 = ServiceLocator.d();
            this.f10126n = 1;
            if (HomeRepo.refreshGradually$default(d5, false, this, 1, null) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return z.f13166a;
    }
}
