/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.Y1
 */
package m3;

import N.InterfaceC0341a0;
import N3.InterfaceC0417w;
import android.content.Context;
import com.liuli.music.data.CacheRepo;
import com.liuli.music.data.CacheSizes;
import com.liuli.music.player.PlaybackService;
import i3.ServiceLocator;
import p3.AbstractC1291E;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class Y1 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public InterfaceC0341a0 f12249n;

    /* renamed from: o, reason: collision with root package name */
    public int f12250o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Context f12251p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12252q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12253r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y1(Context context, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12251p = context;
        this.f12252q = interfaceC0341a0;
        this.f12253r = interfaceC0341a02;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new Y1(this.f12251p, this.f12252q, this.f12253r, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((Y1) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        InterfaceC0341a0 interfaceC0341a0;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f12250o;
        if (i5 == 0) {
            e3.d.a0(obj);
            CacheRepo b5 = ServiceLocator.b();
            InterfaceC0341a0 interfaceC0341a02 = this.f12252q;
            this.f12249n = interfaceC0341a02;
            this.f12250o = 1;
            obj = b5.sizes(this);
            if (obj == aVar) {
                return aVar;
            }
            interfaceC0341a0 = interfaceC0341a02;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC0341a0 = this.f12249n;
            e3.d.a0(obj);
        }
        interfaceC0341a0.setValue((CacheSizes) obj);
        int i6 = PlaybackService.f9042z;
        this.f12253r.setValue(Boolean.valueOf(AbstractC1291E.r(this.f12251p)));
        return o3.z.f13166a;
    }
}
