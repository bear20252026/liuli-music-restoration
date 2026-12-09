/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.Q0
 */
package m3;

import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import com.liuli.music.data.PlayerStyle;
import com.liuli.music.data.Song;
import com.liuli.music.data.UiLayout;

/* loaded from: classes.dex */
public final class Q0 implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f12108n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ PlayerStyle f12109o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12110p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ UiLayout f12111q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12112r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12113s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12114t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12115u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12116v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12117w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ Song f12118x;

    public Q0(boolean z4, PlayerStyle playerStyle, InterfaceC0341a0 interfaceC0341a0, UiLayout uiLayout, InterfaceC0341a0 interfaceC0341a02, InterfaceC0341a0 interfaceC0341a03, InterfaceC0341a0 interfaceC0341a04, InterfaceC0341a0 interfaceC0341a05, InterfaceC0341a0 interfaceC0341a06, InterfaceC0341a0 interfaceC0341a07, Song song) {
        this.f12108n = z4;
        this.f12109o = playerStyle;
        this.f12110p = interfaceC0341a0;
        this.f12111q = uiLayout;
        this.f12112r = interfaceC0341a02;
        this.f12113s = interfaceC0341a03;
        this.f12114t = interfaceC0341a04;
        this.f12115u = interfaceC0341a05;
        this.f12116v = interfaceC0341a06;
        this.f12117w = interfaceC0341a07;
        this.f12118x = song;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        androidx.compose.foundation.layout.c cVar = (androidx.compose.foundation.layout.c) obj;
        C0372q c0372q = (C0372q) obj2;
        int intValue = ((Number) obj3).intValue();
        C3.l.f(cVar, "$this$BoxWithConstraints");
        if ((intValue & 6) == 0) {
            intValue |= c0372q.g(cVar) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            float c5 = cVar.c();
            o3.p pVar = new o3.p(Boolean.valueOf(this.f12108n), Boolean.valueOf(NowPlayingScreen.k(this.f12110p)), this.f12109o);
            c0372q.X(1895139154);
            Object N4 = c0372q.N();
            if (N4 == C0364m.f5651a) {
                N4 = new M0(0);
                c0372q.h0(N4);
            }
            c0372q.q(false);
            e3.g.a(pVar, null, (B3.c) N4, null, "main", null, V.f.b(-1234020917, new P0(this.f12111q, this.f12112r, this.f12113s, this.f12110p, (InterfaceC0341a0) this.f12114t, (InterfaceC0341a0) this.f12115u, (InterfaceC0341a0) this.f12116v, (InterfaceC0341a0) this.f12117w, c5, this.f12118x), c0372q), c0372q, 1597824, 42);
        }
        return o3.z.f13166a;
    }
}
