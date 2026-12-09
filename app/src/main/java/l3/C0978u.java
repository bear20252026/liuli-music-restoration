/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】l3.C0978u
 */
package l3;

import N.InterfaceC0341a0;
import N3.InterfaceC0417w;
import com.liuli.music.data.Song;
import com.liuli.music.data.source.SourceManager;
import i3.ServiceLocator;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: l3.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0978u extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f11351n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Song f11352o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f11353p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0978u(Song song, InterfaceC0341a0 interfaceC0341a0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f11352o = song;
        this.f11353p = interfaceC0341a0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0978u(this.f11352o, this.f11353p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0978u) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f11351n;
        InterfaceC0341a0 interfaceC0341a0 = this.f11353p;
        if (i5 == 0) {
            e3.d.a0(obj);
            String str = (String) interfaceC0341a0.getValue();
            if (str == null || K3.o.u0(str)) {
                SourceManager j5 = ServiceLocator.j();
                this.f11351n = 1;
                obj = j5.cover(this.f11352o, this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            return o3.z.f13166a;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        e3.d.a0(obj);
        String str2 = (String) obj;
        if (str2 != null) {
            interfaceC0341a0.setValue(str2);
        }
        return o3.z.f13166a;
    }
}
