/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】搜索源设置：启停各平台
 * 【判断依据】界面文案 "已启用 " "已暂停 " "至少保留 1 个已启用的搜索源"
 * 【重命名】m3.C1125v → m3.SearchSourceSettings（语义推断，非原始命名）
 */
package m3;

import com.liuli.music.data.Catalog;
import com.liuli.music.data.SettingsRepo;
import com.liuli.music.data.Source;
import f1.AbstractC0703a;
import i3.ServiceLocator;
import java.util.List;
import k3.PlaylistDetailScreen;
import l3.C0963e;
import n3.C1159d;
import w.C1602i;

/* renamed from: m3.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class SearchSourceSettings implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12580n = 1;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12581o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12582p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f12583q;

    public /* synthetic */ SearchSourceSettings(int i5, k3.w0 w0Var, Source source) {
        this.f12581o = i5;
        this.f12582p = w0Var;
        this.f12583q = source;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        String label;
        String str;
        switch (this.f12580n) {
            case 0:
                C1602i c1602i = (C1602i) obj;
                C3.l.f(c1602i, "$this$LazyColumn");
                C1159d c1159d = (C1159d) this.f12583q;
                k3.w0 w0Var = this.f12582p;
                C1602i.T(c1602i, "head", new V.a(1360563624, new PlaylistDetailScreen(c1159d, 5, w0Var), true), 2);
                C1602i.T(c1602i, "styleTitle", AbstractC1062A.f11893a, 2);
                C1602i.T(c1602i, "styles", new V.a(-234712720, new C1134y(this.f12581o, w0Var), true), 2);
                for (o3.j jVar : Catalog.INSTANCE.getCategoryGroups()) {
                    String str2 = (String) jVar.f13145n;
                    C1602i.T(c1602i, AbstractC0703a.h("g_", str2), new V.a(1118308433, new k3.a0(str2, (List) jVar.f13146o, w0Var, 3), true), 2);
                }
                return o3.z.f13166a;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                k3.w0 w0Var2 = this.f12582p;
                if (booleanValue || this.f12581o > 1) {
                    SettingsRepo i5 = ServiceLocator.i();
                    Source source = (Source) this.f12583q;
                    i5.update(new C0963e(2, source, booleanValue));
                    if (booleanValue) {
                        label = source.getLabel();
                        str = "已启用 ";
                    } else {
                        label = source.getLabel();
                        str = "已暂停 ";
                    }
                    w0Var2.e(AbstractC0703a.h(str, label));
                } else {
                    w0Var2.e("至少保留 1 个已启用的搜索源");
                }
                return o3.z.f13166a;
        }
    }

    public /* synthetic */ SearchSourceSettings(C1159d c1159d, k3.w0 w0Var, int i5) {
        this.f12583q = c1159d;
        this.f12582p = w0Var;
        this.f12581o = i5;
    }
}
