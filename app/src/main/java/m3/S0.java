/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.S0
 */
package m3;

import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import android.content.Context;
import com.liuli.music.data.PlayerShortcut;
import com.liuli.music.data.Quality;
import com.liuli.music.data.Song;
import java.util.List;
import o.InterfaceC1207u;

/* loaded from: classes.dex */
public final class S0 implements B3.f {

    /* renamed from: A, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12145A;

    /* renamed from: B, reason: collision with root package name */
    public final /* synthetic */ Context f12146B;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ List f12147n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12148o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12149p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12150q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f12151r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Song f12152s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f12153t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f12154u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12155v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12156w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12157x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12158y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ Quality f12159z;

    public S0(List list, InterfaceC0341a0 interfaceC0341a0, k3.w0 w0Var, InterfaceC0341a0 interfaceC0341a02, boolean z4, Song song, boolean z5, boolean z6, InterfaceC0341a0 interfaceC0341a03, InterfaceC0341a0 interfaceC0341a04, InterfaceC0341a0 interfaceC0341a05, InterfaceC0341a0 interfaceC0341a06, Quality quality, InterfaceC0341a0 interfaceC0341a07, Context context) {
        this.f12147n = list;
        this.f12148o = interfaceC0341a0;
        this.f12149p = w0Var;
        this.f12150q = interfaceC0341a02;
        this.f12151r = z4;
        this.f12152s = song;
        this.f12153t = z5;
        this.f12154u = z6;
        this.f12155v = interfaceC0341a03;
        this.f12156w = interfaceC0341a04;
        this.f12157x = interfaceC0341a05;
        this.f12158y = interfaceC0341a06;
        this.f12159z = quality;
        this.f12145A = interfaceC0341a07;
        this.f12146B = context;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        B3.c cVar;
        C0372q c0372q = (C0372q) obj2;
        ((Number) obj3).intValue();
        C3.l.f((InterfaceC1207u) obj, "$this$AnimatedVisibility");
        InterfaceC0341a0 interfaceC0341a0 = this.f12148o;
        boolean l5 = NowPlayingScreen.l(interfaceC0341a0);
        c0372q.X(-1149687618);
        boolean g5 = c0372q.g(interfaceC0341a0);
        Object N4 = c0372q.N();
        Object obj4 = C0364m.f5651a;
        if (g5 || N4 == obj4) {
            N4 = new l3.H(9, interfaceC0341a0);
            c0372q.h0(N4);
        }
        B3.a aVar = (B3.a) N4;
        c0372q.q(false);
        c0372q.X(-1149685431);
        k3.w0 w0Var = this.f12149p;
        boolean i5 = c0372q.i(w0Var);
        Object N5 = c0372q.N();
        if (i5 || N5 == obj4) {
            N5 = new AboutSettingsSection(4, w0Var);
            c0372q.h0(N5);
        }
        B3.a aVar2 = (B3.a) N5;
        c0372q.q(false);
        c0372q.X(-1149678961);
        Object obj5 = this.f12150q;
        boolean g6 = c0372q.g(obj5) | c0372q.i(w0Var);
        Object N6 = c0372q.N();
        if (g6 || N6 == obj4) {
            N6 = new O3.d(w0Var, 12, (InterfaceC0341a0) obj5);
            c0372q.h0(N6);
        }
        B3.c cVar2 = (B3.c) N6;
        c0372q.q(false);
        c0372q.X(-1149677428);
        boolean i6 = c0372q.i(w0Var) | c0372q.h(this.f12151r) | c0372q.i(this.f12152s) | c0372q.h(this.f12153t) | c0372q.g(obj5) | c0372q.h(this.f12154u) | c0372q.g(this.f12155v) | c0372q.g(this.f12156w);
        Object obj6 = this.f12157x;
        boolean g7 = i6 | c0372q.g(obj6);
        Object obj7 = this.f12158y;
        boolean g8 = g7 | c0372q.g(obj7) | c0372q.g(this.f12159z) | c0372q.g(this.f12145A) | c0372q.i(this.f12146B);
        Object N7 = c0372q.N();
        if (g8 || N7 == obj4) {
            final InterfaceC0341a0 interfaceC0341a02 = (InterfaceC0341a0) obj5;
            final InterfaceC0341a0 interfaceC0341a03 = (InterfaceC0341a0) obj6;
            final InterfaceC0341a0 interfaceC0341a04 = (InterfaceC0341a0) obj7;
            final boolean z4 = this.f12151r;
            final boolean z5 = this.f12153t;
            final boolean z6 = this.f12154u;
            final Quality quality = this.f12159z;
            final Song song = this.f12152s;
            final k3.w0 w0Var2 = this.f12149p;
            final InterfaceC0341a0 interfaceC0341a05 = this.f12155v;
            final InterfaceC0341a0 interfaceC0341a06 = this.f12156w;
            final InterfaceC0341a0 interfaceC0341a07 = this.f12145A;
            cVar = cVar2;
            final Context context = this.f12146B;
            N7 = new B3.c() { // from class: m3.R0
                @Override // B3.c
                public final Object invoke(Object obj8) {
                    PlayerShortcut playerShortcut = (PlayerShortcut) obj8;
                    C3.l.f(playerShortcut, "it");
                    return NowPlayingScreen.n(z4, z5, z6, quality, song, (InterfaceC0341a0) interfaceC0341a02, w0Var2, interfaceC0341a05, interfaceC0341a06, (InterfaceC0341a0) interfaceC0341a03, (InterfaceC0341a0) interfaceC0341a04, interfaceC0341a07, context, playerShortcut);
                }
            };
            c0372q.h0(N7);
        } else {
            cVar = cVar2;
        }
        c0372q.q(false);
        NowPlayingScreen.t(this.f12147n, l5, aVar, aVar2, cVar, (B3.c) N7, c0372q, 0);
        return o3.z.f13166a;
    }
}
