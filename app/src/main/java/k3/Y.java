/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】k3.Y
 */
package k3;

import N.C0372q;
import N.InterfaceC0341a0;
import N.U0;
import com.liuli.music.data.AppSettings;
import com.liuli.music.data.LyricLine;
import com.liuli.music.data.Song;
import o.C1197k;

/* loaded from: classes.dex */
public final class Y implements B3.g {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f10816n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f10817o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ d0 f10818p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ LyricLine f10819q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ LyricLine f10820r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ LyricLine f10821s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f10822t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ U0 f10823u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ U0 f10824v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ U0 f10825w;

    public Y(String str, String str2, d0 d0Var, LyricLine lyricLine, LyricLine lyricLine2, LyricLine lyricLine3, String str3, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, InterfaceC0341a0 interfaceC0341a03) {
        this.f10816n = str;
        this.f10817o = str2;
        this.f10818p = d0Var;
        this.f10819q = lyricLine;
        this.f10820r = lyricLine2;
        this.f10821s = lyricLine3;
        this.f10822t = str3;
        this.f10823u = interfaceC0341a0;
        this.f10824v = interfaceC0341a02;
        this.f10825w = interfaceC0341a03;
    }

    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        int intValue = ((Number) obj2).intValue();
        C0372q c0372q = (C0372q) obj3;
        ((Number) obj4).intValue();
        C3.l.f((C1197k) obj, "$this$AnimatedContent");
        U0 u02 = this.f10824v;
        U0 u03 = this.f10823u;
        String str = this.f10817o;
        String str2 = this.f10816n;
        if (intValue == 0) {
            c0372q.X(847943240);
            C3.l.c(str2);
            C3.l.c(str);
            Song song = (Song) u03.getValue();
            boolean showTranslation = ((AppSettings) u02.getValue()).getShowTranslation();
            e4.l.k(str2, str, this.f10818p, song, this.f10819q, this.f10820r, this.f10821s, this.f10822t, showTranslation, c0372q, 0);
            c0372q.q(false);
        } else if (intValue == 1) {
            c0372q.X(847949547);
            C3.l.c(str2);
            C3.l.c(str);
            Song song2 = (Song) u03.getValue();
            boolean f5 = e4.l.f(this.f10825w);
            boolean showTranslation2 = ((AppSettings) u02.getValue()).getShowTranslation();
            e4.l.l(str2, str, song2, f5, this.f10819q, this.f10820r, this.f10821s, this.f10822t, showTranslation2, c0372q, 0);
            c0372q.q(false);
        } else if (intValue != 2) {
            c0372q.X(847962238);
            C3.l.c(str2);
            C3.l.c(str);
            Song song3 = (Song) u03.getValue();
            boolean showTranslation3 = ((AppSettings) u02.getValue()).getShowTranslation();
            e4.l.j(str2, str, song3, this.f10819q, this.f10820r, this.f10821s, this.f10822t, showTranslation3, c0372q, 0);
            c0372q.q(false);
        } else {
            c0372q.X(847955941);
            C3.l.c(str2);
            C3.l.c(str);
            Song song4 = (Song) u03.getValue();
            boolean showTranslation4 = ((AppSettings) u02.getValue()).getShowTranslation();
            e4.l.i(str2, str, this.f10818p, song4, this.f10820r, this.f10821s, this.f10822t, showTranslation4, c0372q, 0);
            c0372q.q(false);
        }
        return o3.z.f13166a;
    }
}
