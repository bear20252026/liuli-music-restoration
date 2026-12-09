/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】后台保活、锁屏歌词开关的提示
 * 【判断依据】界面文案 "已开启后台防杀保护" "已关闭后台防杀保护" "已开启主题锁屏歌词"
 * 【原始类名】k3.C0919i
 */
package k3;

import android.net.Uri;
import com.liuli.music.data.Catalog;
import com.liuli.music.data.PlaylistInfo;
import com.liuli.music.data.StyleDef;
import i3.ServiceLocator;
import java.util.List;
import m3.C1093k;
import v.AbstractC1557c;
import w.C1602i;

/* renamed from: k3.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0919i implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10881n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ w0 f10882o;

    public /* synthetic */ C0919i(int i5, w0 w0Var) {
        this.f10881n = i5;
        this.f10882o = w0Var;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f10881n) {
            case 0:
                this.f10882o.a(((Long) obj).longValue());
                return o3.z.f13166a;
            case 1:
                this.f10882o.a(((Long) obj).longValue());
                return o3.z.f13166a;
            case 2:
                C1602i c1602i = (C1602i) obj;
                C3.l.f(c1602i, "$this$LazyRow");
                List<StyleDef> styles = Catalog.INSTANCE.getStyles();
                c1602i.U(styles.size(), new l3.d0(new C1093k(17), styles, 5), new G.J(12, styles), new V.a(-632812321, new m3.X(0, styles, this.f10882o), true));
                return o3.z.f13166a;
            case 3:
                PlaylistInfo playlistInfo = (PlaylistInfo) obj;
                C3.l.f(playlistInfo, "p");
                String id = playlistInfo.getId();
                C3.l.f(id, "id");
                this.f10882o.c("playlist/netease/" + Uri.encode(id));
                return o3.z.f13166a;
            case 4:
                this.f10882o.a(((Long) obj).longValue());
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                ServiceLocator.i().update(new l3.S(12, booleanValue));
                this.f10882o.e(booleanValue ? "已开启后台防杀保护" : "已关闭后台防杀保护");
                return o3.z.f13166a;
            default:
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                ServiceLocator.i().update(new l3.S(17, booleanValue2));
                this.f10882o.e(booleanValue2 ? "已开启主题锁屏歌词" : "已关闭主题锁屏歌词");
                return o3.z.f13166a;
        }
    }
}
