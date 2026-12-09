/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.C1128w
 */
package m3;

import android.net.Uri;
import com.liuli.music.data.PlaylistInfo;
import f1.AbstractC0703a;

/* renamed from: m3.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1128w implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12596n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12597o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ PlaylistInfo f12598p;

    public /* synthetic */ C1128w(k3.w0 w0Var, PlaylistInfo playlistInfo, int i5) {
        this.f12596n = i5;
        this.f12597o = w0Var;
        this.f12598p = playlistInfo;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f12596n) {
            case 0:
                String id = this.f12598p.getId();
                C3.l.f(id, "id");
                this.f12597o.c(AbstractC0703a.h("playlist/netease/", Uri.encode(id)));
                return o3.z.f13166a;
            case 1:
                String id2 = this.f12598p.getId();
                C3.l.f(id2, "id");
                this.f12597o.c(AbstractC0703a.h("playlist/netease/", Uri.encode(id2)));
                return o3.z.f13166a;
            default:
                String id3 = this.f12598p.getId();
                C3.l.f(id3, "id");
                this.f12597o.c(AbstractC0703a.h("playlist/netease/", Uri.encode(id3)));
                return o3.z.f13166a;
        }
    }
}
