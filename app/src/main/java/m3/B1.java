/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.B1
 */
package m3;

import N3.InterfaceC0417w;
import com.liuli.music.data.source.NeteaseSource;
import i3.ServiceLocator;
import java.util.Collection;
import java.util.List;
import p3.AbstractC1306n;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class B1 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public D1 f11917n;

    /* renamed from: o, reason: collision with root package name */
    public int f11918o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f11919p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ D1 f11920q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B1(D1 d12, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f11920q = d12;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        B1 b12 = new B1(this.f11920q, interfaceC1488d);
        b12.f11919p = obj;
        return b12;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((B1) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        Collection f5;
        D1 d12;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f11918o;
        D1 d13 = this.f11920q;
        try {
            if (i5 == 0) {
                e3.d.a0(obj);
                List<String> B02 = AbstractC1306n.B0(AbstractC1306n.k0(d13.f11949k, d13.f().size()), 50);
                f5 = d13.f();
                NeteaseSource netease = ServiceLocator.j().getNetease();
                this.f11919p = f5;
                this.f11917n = d13;
                this.f11918o = 1;
                obj = netease.songDetails(B02, this);
                if (obj == aVar) {
                    return aVar;
                }
                d12 = d13;
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d12 = this.f11917n;
                f5 = (Collection) this.f11919p;
                e3.d.a0(obj);
            }
            d12.j(AbstractC1306n.x0(f5, (Iterable) obj));
        } catch (Throwable th) {
            e3.d.J(th);
        }
        d13.i(false);
        return o3.z.f13166a;
    }
}
