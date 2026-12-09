/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.C1106o0
 */
package m3;

import N.C0346d;
import N.C0372q;
import com.liuli.music.data.Song;
import v.AbstractC1557c;

/* renamed from: m3.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1106o0 implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12488n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f12489o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f12490p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f12491q;

    public /* synthetic */ C1106o0(Song song, boolean z4, int i5, int i6) {
        this.f12488n = i6;
        this.f12489o = song;
        this.f12490p = z4;
        this.f12491q = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        int i5 = this.f12488n;
        C0372q c0372q = (C0372q) obj;
        ((Integer) obj2).intValue();
        switch (i5) {
            case 0:
                NowPlayingScreen.a((Song) this.f12489o, this.f12490p, c0372q, C0346d.c0(this.f12491q | 1));
                return o3.z.f13166a;
            case 1:
                NowPlayingScreen.v((Song) this.f12489o, this.f12490p, c0372q, C0346d.c0(this.f12491q | 1));
                return o3.z.f13166a;
            case 2:
                NowPlayingScreen.p((Song) this.f12489o, this.f12490p, c0372q, C0346d.c0(this.f12491q | 1));
                return o3.z.f13166a;
            case 3:
                NowPlayingScreen.u((Song) this.f12489o, this.f12490p, c0372q, C0346d.c0(this.f12491q | 1));
                return o3.z.f13166a;
            case 4:
                NowPlayingScreen.b((Song) this.f12489o, this.f12490p, c0372q, C0346d.c0(this.f12491q | 1));
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                NowPlayingScreen.q((Song) this.f12489o, this.f12490p, c0372q, C0346d.c0(this.f12491q | 1));
                return o3.z.f13166a;
            case AbstractC1557c.f15655d /* 6 */:
                NowPlayingScreen.c((Song) this.f12489o, this.f12490p, c0372q, C0346d.c0(this.f12491q | 1));
                return o3.z.f13166a;
            default:
                l3.w0.a(this.f12490p, (B3.c) this.f12489o, c0372q, C0346d.c0(this.f12491q | 1));
                return o3.z.f13166a;
        }
    }

    public /* synthetic */ C1106o0(boolean z4, B3.c cVar, int i5) {
        this.f12488n = 7;
        this.f12490p = z4;
        this.f12489o = cVar;
        this.f12491q = i5;
    }
}
