/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】k3.C0901L
 */
package k3;

import N.C0346d;
import N.C0372q;
import com.liuli.music.data.LyricLine;
import java.util.List;
import m3.NowPlayingScreen;

/* renamed from: k3.L, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0901L implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10760n = 0;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f10761o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f10762p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f10763q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f10764r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f10765s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f10766t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f10767u;

    public /* synthetic */ C0901L(LyricLine lyricLine, LyricLine lyricLine2, LyricLine lyricLine3, String str, boolean z4, Z.o oVar, int i5) {
        this.f10763q = lyricLine;
        this.f10764r = lyricLine2;
        this.f10765s = lyricLine3;
        this.f10766t = str;
        this.f10761o = z4;
        this.f10767u = oVar;
        this.f10762p = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f10760n) {
            case 0:
                ((Integer) obj2).getClass();
                int c02 = C0346d.c0(this.f10762p | 1);
                boolean z4 = this.f10761o;
                Z.o oVar = (Z.o) this.f10767u;
                e4.l.c((LyricLine) this.f10763q, (LyricLine) this.f10764r, (LyricLine) this.f10765s, (String) this.f10766t, z4, oVar, (C0372q) obj, c02);
                return o3.z.f13166a;
            default:
                ((Integer) obj2).intValue();
                NowPlayingScreen.t((List) this.f10763q, this.f10761o, (B3.a) this.f10764r, (B3.a) this.f10765s, (B3.c) this.f10766t, (B3.c) this.f10767u, (C0372q) obj, C0346d.c0(this.f10762p | 1));
                return o3.z.f13166a;
        }
    }

    public /* synthetic */ C0901L(List list, boolean z4, B3.a aVar, B3.a aVar2, B3.c cVar, B3.c cVar2, int i5) {
        this.f10763q = list;
        this.f10761o = z4;
        this.f10764r = aVar;
        this.f10765s = aVar2;
        this.f10766t = cVar;
        this.f10767u = cVar2;
        this.f10762p = i5;
    }
}
