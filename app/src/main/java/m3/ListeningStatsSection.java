/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】听歌统计：听歌小时、喜欢、收藏夹
 * 【判断依据】界面文案 "听歌小时" "喜欢" "收藏夹"
 * 【重命名】m3.C1136y1 → m3.ListeningStatsSection（语义推断，非原始命名）
 */
package m3;

import N.C0346d;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import com.liuli.music.data.LibraryData;
import com.liuli.music.data.Song;
import com.liuli.music.data.UserPlaylist;
import e1.AvatarComponents;
import f1.AbstractC0703a;
import java.util.Arrays;
import java.util.List;
import v.AbstractC1564j;
import w.C1597d;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: m3.y1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ListeningStatsSection implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12628n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f12629o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ UserPlaylist f12630p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12631q;

    public /* synthetic */ ListeningStatsSection(float f5, UserPlaylist userPlaylist, InterfaceC0341a0 interfaceC0341a0, int i5) {
        this.f12628n = i5;
        this.f12629o = f5;
        this.f12630p = userPlaylist;
        this.f12631q = interfaceC0341a0;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        List<Song> songs;
        switch (this.f12628n) {
            case 0:
                C0372q c0372q = (C0372q) obj2;
                int intValue = ((Number) obj3).intValue();
                C3.l.f((v.r) obj, "$this$GlassBox");
                if ((intValue & 17) == 16 && c0372q.D()) {
                    c0372q.S();
                } else {
                    Z.o l5 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f), 0.0f, 14, 1);
                    v.Q a5 = v.P.a(AbstractC1564j.f15679f, Z.b.f7918x, c0372q, 54);
                    int i5 = c0372q.f5679P;
                    InterfaceC0365m0 n5 = c0372q.n();
                    Z.o d5 = Z.a.d(c0372q, l5);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n = C1756i.f17171b;
                    if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q.b0();
                    if (c0372q.f5678O) {
                        c0372q.m(c1761n);
                    } else {
                        c0372q.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q, a5);
                    C0346d.Y(C1756i.f17173d, c0372q, n5);
                    C1755h c1755h = C1756i.f17175f;
                    if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i5))) {
                        AbstractC0703a.l(i5, c0372q, i5, c1755h);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q, d5);
                    AvatarComponents.h(String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(this.f12629o)}, 1)), "听歌小时", c0372q, 48);
                    AvatarComponents.i(0, c0372q);
                    UserPlaylist userPlaylist = this.f12630p;
                    AvatarComponents.h(String.valueOf((userPlaylist == null || (songs = userPlaylist.getSongs()) == null) ? 0 : songs.size()), "喜欢", c0372q, 48);
                    AvatarComponents.i(0, c0372q);
                    N.U0 u02 = this.f12631q;
                    AvatarComponents.h(String.valueOf(((LibraryData) u02.getValue()).getPlaylists().size()), "收藏夹", c0372q, 48);
                    AvatarComponents.i(0, c0372q);
                    AvatarComponents.h(String.valueOf(((LibraryData) u02.getValue()).getDownloads().size()), "已下载", c0372q, 48);
                    c0372q.q(true);
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q2 = (C0372q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    e3.d.i(androidx.compose.foundation.layout.d.d(androidx.compose.foundation.layout.a.k(Z.l.f7932b, 16, 14), 1.0f), null, false, null, V.f.b(-684240996, new ListeningStatsSection(this.f12629o, this.f12630p, (InterfaceC0341a0) this.f12631q, 0), c0372q2), c0372q2, 24582, 14);
                }
                return o3.z.f13166a;
        }
    }
}
