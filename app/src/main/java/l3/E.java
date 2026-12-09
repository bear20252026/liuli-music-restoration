/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】批量下载提示
 * 【判断依据】界面文案 "这些歌已经下载过啦" "已加入下载：" " 首（"
 * 【原始类名】l3.E
 */
package l3;

import K.C0240f1;
import N.InterfaceC0341a0;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import com.liuli.music.data.LibraryRepo;
import com.liuli.music.data.Quality;
import com.liuli.music.data.SettingsRepo;
import i3.ServiceLocator;
import java.util.List;
import m3.D1;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final /* synthetic */ class E implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11103n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f11104o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f11105p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f11106q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f11107r;

    public /* synthetic */ E(Object obj, Object obj2, k3.w0 w0Var, Object obj3, int i5) {
        this.f11103n = i5;
        this.f11105p = obj;
        this.f11106q = obj2;
        this.f11104o = w0Var;
        this.f11107r = obj3;
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [B3.e, u3.i] */
    @Override // B3.a
    public final Object a() {
        String str;
        switch (this.f11103n) {
            case 0:
                AbstractC0419y.s((InterfaceC0417w) this.f11105p, null, null, new p0((C0240f1) this.f11106q, null), 3).B(new O3.d(this.f11104o, 5, (k3.t0) this.f11107r));
                return o3.z.f13166a;
            case 1:
                SettingsRepo i5 = ServiceLocator.i();
                Quality quality = (Quality) this.f11106q;
                i5.update(new Q(quality, 1));
                int enqueue = ServiceLocator.c().enqueue((List) this.f11105p, quality);
                if (enqueue == 0) {
                    str = "这些歌已经下载过啦";
                } else {
                    str = "已加入下载：" + enqueue + " 首（" + quality.getLabel() + "）";
                }
                this.f11104o.e(str);
                ((B3.a) this.f11107r).a();
                return o3.z.f13166a;
            case 2:
                LibraryRepo.createPlaylist$default(ServiceLocator.f(), (String) ((InterfaceC0341a0) this.f11107r).getValue(), null, (List) this.f11105p, null, null, 26, null);
                this.f11104o.e("已创建并收藏");
                ((B3.a) this.f11106q).a();
                return o3.z.f13166a;
            default:
                if (C3.l.a((String) this.f11106q, "style")) {
                    D1 d12 = (D1) this.f11107r;
                    if (d12 != null) {
                        d12.g(true);
                    }
                } else {
                    AbstractC0419y.s((InterfaceC0417w) this.f11105p, null, null, new AbstractC1548i(2, null), 3);
                }
                this.f11104o.e("正在重新挑选…");
                return o3.z.f13166a;
        }
    }

    public /* synthetic */ E(String str, D1 d12, S3.c cVar, k3.w0 w0Var) {
        this.f11103n = 3;
        this.f11106q = str;
        this.f11107r = d12;
        this.f11105p = cVar;
        this.f11104o = w0Var;
    }

    public /* synthetic */ E(List list, k3.w0 w0Var, B3.a aVar, InterfaceC0341a0 interfaceC0341a0) {
        this.f11103n = 2;
        this.f11105p = list;
        this.f11104o = w0Var;
        this.f11106q = aVar;
        this.f11107r = interfaceC0341a0;
    }
}
