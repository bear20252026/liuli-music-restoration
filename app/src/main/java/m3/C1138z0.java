/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.C1138z0
 */
package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import com.liuli.music.data.LyricLine;
import com.liuli.music.data.UiLayout;
import f1.AbstractC0703a;
import java.util.List;
import n3.C1159d;
import p.AbstractC1244d;
import p.AbstractC1250g;
import v.AbstractC1564j;
import v.AbstractC1573t;
import v.C1575v;
import w.C1597d;
import y0.C1755h;
import y0.C1756i;
import y0.InterfaceC1757j;

/* renamed from: m3.z0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1138z0 extends C3.m implements B3.g {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ List f12643o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f12644p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.c f12645q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.a f12646r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ UiLayout f12647s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C1159d f12648t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f12649u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ boolean f12650v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1138z0(List list, int i5, B3.c cVar, B3.a aVar, UiLayout uiLayout, C1159d c1159d, int i6, boolean z4) {
        super(4);
        this.f12643o = list;
        this.f12644p = i5;
        this.f12645q = cVar;
        this.f12646r = aVar;
        this.f12647s = uiLayout;
        this.f12648t = c1159d;
        this.f12649u = i6;
        this.f12650v = z4;
    }

    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        int i5;
        String trans;
        Object obj5 = (C1597d) obj;
        int intValue = ((Number) obj2).intValue();
        C0372q c0372q = (C0372q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i5 = (c0372q.g(obj5) ? 4 : 2) | intValue2;
        } else {
            i5 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i5 |= c0372q.e(intValue) ? 32 : 16;
        }
        if ((i5 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            LyricLine lyricLine = (LyricLine) this.f12643o.get(intValue);
            c0372q.X(16675894);
            boolean z4 = intValue == this.f12644p;
            Object b5 = AbstractC1250g.b(z4 ? 1.08f : 1.0f, AbstractC1244d.q(0.7f, 0.0f, null, 6), "s", c0372q, 3120, 20);
            Object b6 = AbstractC1250g.b(z4 ? 1.0f : 0.42f, AbstractC1244d.r(300, 0, null, 6), "a", c0372q, 3120, 20);
            Z.l lVar = Z.l.f7932b;
            Z.o d5 = androidx.compose.foundation.layout.d.d(lVar, 1.0f);
            c0372q.X(1108927655);
            B3.c cVar = this.f12645q;
            boolean g5 = c0372q.g(cVar) | c0372q.g(lyricLine);
            B3.a aVar = this.f12646r;
            boolean g6 = g5 | c0372q.g(aVar);
            Object N4 = c0372q.N();
            Object obj6 = C0364m.f5651a;
            if (g6 || N4 == obj6) {
                N4 = new C1135y0(cVar, lyricLine, aVar);
                c0372q.h0(N4);
            }
            c0372q.q(false);
            Z.o f5 = androidx.compose.foundation.a.f(d5, null, null, false, null, (B3.a) N4, 28);
            UiLayout uiLayout = this.f12647s;
            Z.o k5 = androidx.compose.foundation.layout.a.k(f5, uiLayout.getLyricPaddingHorizontalDp(), 9);
            c0372q.X(1108937466);
            boolean g7 = c0372q.g(b5) | c0372q.g(b6);
            Object N5 = c0372q.N();
            if (g7 || N5 == obj6) {
                N5 = new Z2.f(b5, 1, b6);
                c0372q.h0(N5);
            }
            c0372q.q(false);
            Z.o a5 = androidx.compose.ui.graphics.a.a(k5, (B3.c) N5);
            C1575v a6 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7905A, c0372q, 48);
            int i6 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q, a5);
            InterfaceC1757j.f17178l.getClass();
            B3.a aVar2 = C1756i.f17171b;
            if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar2);
            } else {
                c0372q.k0();
            }
            C0346d.Y(C1756i.f17174e, c0372q, a6);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                AbstractC0703a.l(i6, c0372q, i6, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d6);
            String text = lyricLine.getText();
            C1159d c1159d = this.f12648t;
            long j5 = z4 ? c1159d.f12769b : c1159d.f12771d;
            int i7 = this.f12649u;
            K.O1.b(text, null, j5, E3.a.V(i7), null, z4 ? M0.k.f5264u : M0.k.f5261r, null, 0L, null, new S0.i(3), E3.a.V(uiLayout.getLyricLineSpacingSp() + i7), 0, false, 0, 0, null, null, c0372q, 0, 0, 129490);
            c0372q.X(1757876957);
            if (this.f12650v && (trans = lyricLine.getTrans()) != null && !K3.o.u0(trans)) {
                K.O1.b(lyricLine.getTrans(), androidx.compose.foundation.layout.a.n(lVar, 0.0f, 2, 0.0f, 0.0f, 13), c1159d.f12772e, E3.a.V(i7 - 3), null, null, null, 0L, null, new S0.i(3), 0L, 0, false, 0, 0, null, null, c0372q, 48, 0, 130544);
            }
            B1.s.q(c0372q, false, true, false);
        }
        return o3.z.f13166a;
    }
}
