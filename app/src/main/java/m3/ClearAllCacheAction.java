/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】清理全部缓存
 * 【判断依据】界面文案 "缓存已全部清理，首页会重新加载"
 * 【重命名】m3.g2 → m3.ClearAllCacheAction（语义推断，非原始命名）
 */
package m3;

import N.C0351f0;
import N3.InterfaceC0417w;
import com.liuli.music.data.CacheRepo;
import i3.ServiceLocator;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class ClearAllCacheAction extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f12403n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f12404o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12405p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0351f0 f12406q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClearAllCacheAction(String str, k3.w0 w0Var, C0351f0 c0351f0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12404o = str;
        this.f12405p = w0Var;
        this.f12406q = c0351f0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new ClearAllCacheAction(this.f12404o, this.f12405p, this.f12406q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((ClearAllCacheAction) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f12403n;
        if (i5 == 0) {
            e3.d.a0(obj);
            CacheRepo b5 = ServiceLocator.b();
            this.f12403n = 1;
            if (b5.clear(true, true, true, this.f12404o, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        C0351f0 c0351f0 = this.f12406q;
        c0351f0.k(c0351f0.j() + 1);
        this.f12405p.e("缓存已全部清理，首页会重新加载");
        return o3.z.f13166a;
    }
}
