/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】清理歌曲缓存
 * 【判断依据】界面文案 "歌曲缓存已清理"
 * 【重命名】m3.e2 → m3.ClearSongCacheAction（语义推断，非原始命名）
 */
package m3;

import N.C0351f0;
import N3.InterfaceC0417w;
import com.liuli.music.data.CacheRepo;
import i3.ServiceLocator;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class ClearSongCacheAction extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f12356n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f12357o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12358p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0351f0 f12359q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClearSongCacheAction(String str, k3.w0 w0Var, C0351f0 c0351f0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12357o = str;
        this.f12358p = w0Var;
        this.f12359q = c0351f0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new ClearSongCacheAction(this.f12357o, this.f12358p, this.f12359q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((ClearSongCacheAction) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f12356n;
        if (i5 == 0) {
            e3.d.a0(obj);
            CacheRepo b5 = ServiceLocator.b();
            this.f12356n = 1;
            if (b5.clear(true, false, false, this.f12357o, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        C0351f0 c0351f0 = this.f12359q;
        c0351f0.k(c0351f0.j() + 1);
        this.f12358p.e("歌曲缓存已清理");
        return o3.z.f13166a;
    }
}
