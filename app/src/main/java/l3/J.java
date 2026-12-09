/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】加入播放队列提示
 * 【判断依据】界面文案 "已添加到下一首" "已加入播放队列"
 * 【原始类名】l3.J
 */
package l3;

import android.net.Uri;
import c3.AbstractC0582K;
import com.liuli.music.data.Song;
import i3.ServiceLocator;
import j3.PlaybackQueue;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p3.AbstractC1306n;
import p3.AbstractC1308p;

/* loaded from: classes.dex */
public final /* synthetic */ class J implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11122n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Song f11123o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f11124p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.a f11125q;

    public /* synthetic */ J(B3.a aVar, k3.w0 w0Var, Song song) {
        this.f11122n = 2;
        this.f11125q = aVar;
        this.f11124p = w0Var;
        this.f11123o = song;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f11122n) {
            case 0:
                j3.x h5 = ServiceLocator.h();
                Song song = this.f11123o;
                C3.l.f(song, "song");
                Iterator it = ((List) h5.f10498j.getValue()).iterator();
                int i5 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i5 = -1;
                    } else if (!C3.l.a(((Song) it.next()).getKey(), song.getKey())) {
                        i5++;
                    }
                }
                PlaybackQueue c0850a = h5.f10490b;
                if (i5 >= 0 && i5 != c0850a.f10389f.Y()) {
                    c0850a.f10389f.r0(i5);
                }
                int P02 = c0850a.f10389f.P0();
                D1.M m2 = c0850a.f10389f;
                int Y4 = P02 != 0 ? m2.Y() + 1 : 0;
                u1.G a5 = c0850a.a(song, h5.m());
                m2.getClass();
                m2.y(Y4, AbstractC0582K.p(a5));
                if (m2.P0() == 1) {
                    m2.b();
                    h5.h();
                }
                this.f11124p.e("已添加到下一首");
                this.f11125q.a();
                return o3.z.f13166a;
            case 1:
                j3.x h6 = ServiceLocator.h();
                List G4 = e4.l.G(this.f11123o);
                Iterable iterable = (Iterable) h6.f10498j.getValue();
                ArrayList arrayList = new ArrayList(AbstractC1308p.c0(iterable, 10));
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((Song) it2.next()).getKey());
                }
                HashSet D02 = AbstractC1306n.D0(arrayList);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : G4) {
                    if (true ^ D02.contains(((Song) obj).getKey())) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(AbstractC1308p.c0(arrayList2, 10));
                Iterator it3 = arrayList2.iterator();
                while (true) {
                    boolean hasNext = it3.hasNext();
                    PlaybackQueue c0850a2 = h6.f10490b;
                    if (!hasNext) {
                        c0850a2.f10389f.n0(arrayList3);
                        D1.M m5 = c0850a2.f10389f;
                        if (m5.e() == 1 && m5.P0() == arrayList3.size()) {
                            m5.b();
                        }
                        this.f11124p.e("已加入播放队列");
                        this.f11125q.a();
                        return o3.z.f13166a;
                    }
                    arrayList3.add(c0850a2.a((Song) it3.next(), h6.m()));
                }
                break;
            default:
                this.f11125q.a();
                this.f11124p.c("search?q=" + Uri.encode(this.f11123o.getFirstArtist()));
                return o3.z.f13166a;
        }
    }

    public /* synthetic */ J(Song song, k3.w0 w0Var, B3.a aVar, int i5) {
        this.f11122n = i5;
        this.f11123o = song;
        this.f11124p = w0Var;
        this.f11125q = aVar;
    }
}
