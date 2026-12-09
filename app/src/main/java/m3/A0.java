/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "封面"
 * 【原始类名】m3.A0
 */
package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N3.LyricLineRenderer;
import a.AbstractC0474a;
import androidx.compose.foundation.layout.FillElement;
import com.liuli.music.data.LyricLine;
import com.liuli.music.data.LyricState;
import com.liuli.music.data.UiLayout;
import f1.AbstractC0703a;
import java.util.List;
import n3.C1159d;
import v.AbstractC1569o;
import w.C1602i;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class A0 implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ w.x f11894n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ LyricState f11895o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f11896p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.c f11897q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.a f11898r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ UiLayout f11899s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C1159d f11900t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f11901u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ boolean f11902v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ boolean f11903w;

    public A0(w.x xVar, LyricState lyricState, int i5, B3.c cVar, B3.a aVar, UiLayout uiLayout, C1159d c1159d, int i6, boolean z4, boolean z5) {
        this.f11894n = xVar;
        this.f11895o = lyricState;
        this.f11896p = i5;
        this.f11897q = cVar;
        this.f11898r = aVar;
        this.f11899s = uiLayout;
        this.f11900t = c1159d;
        this.f11901u = i6;
        this.f11902v = z4;
        this.f11903w = z5;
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
            float c5 = (cVar.c() / 2) - 36;
            v.L c6 = androidx.compose.foundation.layout.a.c(0.0f, c5, 0.0f, c5, 5);
            Z.l lVar = Z.l.f7932b;
            FillElement fillElement = androidx.compose.foundation.layout.d.f8355c;
            c0372q.X(-717171503);
            boolean i5 = c0372q.i(this.f11895o) | c0372q.e(this.f11896p) | c0372q.g(this.f11897q);
            B3.a aVar = this.f11898r;
            boolean g5 = i5 | c0372q.g(aVar) | c0372q.i(this.f11899s);
            C1159d c1159d = this.f11900t;
            boolean g6 = g5 | c0372q.g(c1159d) | c0372q.e(this.f11901u) | c0372q.h(this.f11902v);
            Object N4 = c0372q.N();
            if (g6 || N4 == C0364m.f5651a) {
                final UiLayout uiLayout = this.f11899s;
                final C1159d c1159d2 = this.f11900t;
                final LyricState lyricState = this.f11895o;
                final int i6 = this.f11896p;
                final B3.c cVar2 = this.f11897q;
                final B3.a aVar2 = this.f11898r;
                final int i7 = this.f11901u;
                final boolean z4 = this.f11902v;
                N4 = new B3.c() { // from class: m3.x0
                    @Override // B3.c
                    public final Object invoke(Object obj4) {
                        C1602i c1602i = (C1602i) obj4;
                        C3.l.f(c1602i, "$this$LazyColumn");
                        List<LyricLine> lines = LyricState.this.getLines();
                        LyricLineRenderer c0412q = new LyricLineRenderer(11);
                        c1602i.U(lines.size(), new l3.o0(c0412q, lines, 2), new G.J(18, lines), new V.a(-1091073711, new C1138z0(lines, i6, cVar2, aVar2, uiLayout, c1159d2, i7, z4), true));
                        return o3.z.f13166a;
                    }
                };
                c0372q.h0(N4);
            }
            c0372q.q(false);
            e3.g.f(fillElement, this.f11894n, c6, false, null, null, null, false, (B3.c) N4, c0372q, 6, 248);
            if (this.f11903w) {
                Z.o k5 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.g(androidx.compose.foundation.a.b(AbstractC0474a.n(androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.b.f8350a.a(lVar, Z.b.f7910p), 12), B.e.a()), c1159d.f12774g, g0.L.f9599a), false, null, aVar, 7), 10, 4);
                InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, false);
                int i8 = c0372q.f5679P;
                InterfaceC0365m0 n5 = c0372q.n();
                Z.o d5 = Z.a.d(c0372q, k5);
                InterfaceC1757j.f17178l.getClass();
                B3.a aVar3 = C1756i.f17171b;
                if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q.f5678O) {
                    c0372q.m(aVar3);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(C1756i.f17174e, c0372q, e5);
                C0346d.Y(C1756i.f17173d, c0372q, n5);
                C1755h c1755h = C1756i.f17175f;
                if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                    AbstractC0703a.l(i8, c0372q, i8, c1755h);
                }
                C0346d.Y(C1756i.f17172c, c0372q, d5);
                K.O1.b("封面", null, c1159d.f12772e, E3.a.V(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3078, 0, 131058);
                c0372q.q(true);
            }
        }
        return o3.z.f13166a;
    }
}
