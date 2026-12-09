/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "这首歌暂时打不开"
 * 【原始类名】m3.P
 */
package m3;

import N3.InterfaceC0417w;
import com.liuli.music.data.Banner;
import com.liuli.music.data.Song;
import com.liuli.music.data.source.NeteaseSource;
import i3.ServiceLocator;
import java.util.List;
import p3.AbstractC1306n;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class P extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f12077n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f12078o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12079p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Banner f12080q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(k3.w0 w0Var, Banner banner, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12079p = w0Var;
        this.f12080q = banner;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        P p4 = new P(this.f12079p, this.f12080q, interfaceC1488d);
        p4.f12078o = obj;
        return p4;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((P) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        Object J4;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f12077n;
        try {
            if (i5 == 0) {
                e3.d.a0(obj);
                Banner banner = this.f12080q;
                NeteaseSource netease = ServiceLocator.j().getNetease();
                List<String> G4 = e4.l.G(banner.getTargetId());
                this.f12077n = 1;
                obj = netease.songDetails(G4, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e3.d.a0(obj);
            }
            J4 = (List) obj;
        } catch (Throwable th) {
            J4 = e3.d.J(th);
        }
        if (J4 instanceof o3.l) {
            J4 = null;
        }
        List list = (List) J4;
        Song song = list != null ? (Song) AbstractC1306n.n0(list) : null;
        if (song != null) {
            ServiceLocator.h().k(song);
        } else {
            this.f12079p.e("这首歌暂时打不开");
        }
        return o3.z.f13166a;
    }
}
