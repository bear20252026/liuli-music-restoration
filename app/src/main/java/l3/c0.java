/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】收藏到收藏夹提示
 * 【判断依据】界面文案 "已收藏到「"
 * 【原始类名】l3.c0
 */
package l3;

import com.liuli.music.data.LibraryRepo;
import com.liuli.music.data.Song;
import com.liuli.music.data.UserPlaylist;
import i3.ServiceLocator;
import java.util.List;

/* loaded from: classes.dex */
public final class c0 implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11215n = 0;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f11216o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f11217p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f11218q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f11219r;

    public c0(UserPlaylist userPlaylist, List list, k3.w0 w0Var, B3.a aVar) {
        this.f11217p = userPlaylist;
        this.f11218q = list;
        this.f11216o = w0Var;
        this.f11219r = aVar;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f11215n) {
            case 0:
                LibraryRepo f5 = ServiceLocator.f();
                UserPlaylist userPlaylist = (UserPlaylist) this.f11217p;
                f5.addToPlaylist(userPlaylist.getId(), (List) this.f11218q);
                this.f11216o.e(B1.s.i("已收藏到「", userPlaylist.getName(), "」"));
                ((B3.a) this.f11219r).a();
                return o3.z.f13166a;
            default:
                k3.o0 o0Var = new k3.o0((Song) this.f11217p, C3.l.a((String) this.f11218q, "user") ? (String) this.f11219r : null);
                k3.w0 w0Var = this.f11216o;
                w0Var.getClass();
                w0Var.d(o0Var);
                return o3.z.f13166a;
        }
    }

    public c0(k3.w0 w0Var, Song song, String str, String str2) {
        this.f11216o = w0Var;
        this.f11217p = song;
        this.f11218q = str;
        this.f11219r = str2;
    }
}
