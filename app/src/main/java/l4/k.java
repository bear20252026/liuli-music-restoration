/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】桌面图标一键切换
 * 【判断依据】界面文案 "已一键切换「"
 * 【原始类名】l4.k
 */
package l4;

import N.InterfaceC0341a0;
import android.net.Uri;
import com.liuli.music.data.SettingsRepo;
import com.liuli.music.data.Song;
import com.liuli.music.data.Source;
import com.liuli.music.data.StyleDef;
import com.liuli.music.data.UiPreset;
import com.liuli.music.data.UserPlaylist;
import f1.AbstractC0703a;
import i3.ServiceLocator;
import java.io.IOException;
import java.util.List;
import k3.o0;
import k3.w0;
import m3.C1087i;
import m3.T1;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final class k implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11436n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f11437o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f11438p;

    public /* synthetic */ k(Object obj, int i5, Object obj2) {
        this.f11436n = i5;
        this.f11437o = obj;
        this.f11438p = obj2;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f11436n) {
            case 0:
                p pVar = (p) this.f11438p;
                t tVar = (t) this.f11437o;
                try {
                    tVar.c(this);
                    do {
                    } while (tVar.b(false, this));
                    pVar.b(1, 9, null);
                } catch (IOException e5) {
                    pVar.b(2, 2, e5);
                } catch (Throwable th) {
                    pVar.b(3, 3, null);
                    f4.b.d(tVar);
                    throw th;
                }
                f4.b.d(tVar);
                return o3.z.f13166a;
            case 1:
                SettingsRepo i5 = ServiceLocator.i();
                UiPreset uiPreset = (UiPreset) this.f11438p;
                i5.update(new C1087i(uiPreset));
                ((w0) this.f11437o).e(B1.s.i("已一键切换「", uiPreset.getLabel(), "」"));
                return o3.z.f13166a;
            case 2:
                j3.x h5 = ServiceLocator.h();
                Song song = (Song) this.f11438p;
                List list = (List) this.f11437o;
                h5.j(list.indexOf(song), list);
                return o3.z.f13166a;
            case 3:
                String id = ((StyleDef) this.f11438p).getId();
                C3.l.f(id, "id");
                ((w0) this.f11437o).c(AbstractC0703a.h("playlist/style/", Uri.encode(id)));
                return o3.z.f13166a;
            case 4:
                ((InterfaceC0341a0) this.f11438p).setValue((String) this.f11437o);
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                String id2 = ((UserPlaylist) this.f11438p).getId();
                C3.l.f(id2, "id");
                ((w0) this.f11437o).c(AbstractC0703a.h("playlist/user/", Uri.encode(id2)));
                return o3.z.f13166a;
            case AbstractC1557c.f15655d /* 6 */:
                ((B3.c) this.f11437o).invoke((String) this.f11438p);
                return o3.z.f13166a;
            case 7:
                ((T1) this.f11437o).e((Source) this.f11438p);
                return o3.z.f13166a;
            default:
                o0 o0Var = new o0((Song) this.f11438p, null);
                w0 w0Var = (w0) this.f11437o;
                w0Var.getClass();
                w0Var.d(o0Var);
                return o3.z.f13166a;
        }
    }

    public k(p pVar, t tVar) {
        this.f11436n = 0;
        this.f11438p = pVar;
        this.f11437o = tVar;
    }
}
