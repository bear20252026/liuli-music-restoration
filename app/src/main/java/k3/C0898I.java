/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】k3.C0898I
 */
package k3;

import N.C0346d;
import N.C0372q;
import com.liuli.music.data.LyricLine;
import com.liuli.music.data.Song;

/* renamed from: k3.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0898I implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10739n = 1;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f10740o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f10741p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Song f10742q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ LyricLine f10743r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ LyricLine f10744s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f10745t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f10746u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f10747v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f10748w;

    public /* synthetic */ C0898I(String str, String str2, Song song, LyricLine lyricLine, LyricLine lyricLine2, LyricLine lyricLine3, String str3, boolean z4, int i5) {
        this.f10740o = str;
        this.f10741p = str2;
        this.f10742q = song;
        this.f10743r = lyricLine;
        this.f10744s = lyricLine2;
        this.f10748w = lyricLine3;
        this.f10745t = str3;
        this.f10746u = z4;
        this.f10747v = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f10739n) {
            case 0:
                ((Integer) obj2).intValue();
                e4.l.i(this.f10740o, this.f10741p, (d0) this.f10748w, this.f10742q, this.f10743r, this.f10744s, this.f10745t, this.f10746u, (C0372q) obj, C0346d.c0(this.f10747v | 1));
                return o3.z.f13166a;
            default:
                ((Integer) obj2).intValue();
                e4.l.j(this.f10740o, this.f10741p, this.f10742q, this.f10743r, this.f10744s, (LyricLine) this.f10748w, this.f10745t, this.f10746u, (C0372q) obj, C0346d.c0(this.f10747v | 1));
                return o3.z.f13166a;
        }
    }

    public /* synthetic */ C0898I(String str, String str2, d0 d0Var, Song song, LyricLine lyricLine, LyricLine lyricLine2, String str3, boolean z4, int i5) {
        this.f10740o = str;
        this.f10741p = str2;
        this.f10748w = d0Var;
        this.f10742q = song;
        this.f10743r = lyricLine;
        this.f10744s = lyricLine2;
        this.f10745t = str3;
        this.f10746u = z4;
        this.f10747v = i5;
    }
}
