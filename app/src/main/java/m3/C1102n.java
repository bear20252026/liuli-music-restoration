/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.C1102n
 */
package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import com.liuli.music.data.AppSettings;
import com.liuli.music.data.Song;
import com.liuli.music.data.UiLayout;
import com.liuli.music.data.UiPreset;
import f1.AbstractC0703a;
import java.util.List;
import n3.C1158c;
import n3.C1159d;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1573t;
import v.C1575v;
import w.C1597d;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: m3.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1102n extends C3.m implements B3.g {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12466o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ List f12467p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1159d f12468q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f12469r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f12470s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1102n(List list, Object obj, Object obj2, C1159d c1159d, int i5) {
        super(4);
        this.f12466o = i5;
        this.f12467p = list;
        this.f12469r = obj;
        this.f12470s = obj2;
        this.f12468q = c1159d;
    }

    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        int i5;
        int i6;
        int i7;
        switch (this.f12466o) {
            case 0:
                C1597d c1597d = (C1597d) obj;
                int intValue = ((Number) obj2).intValue();
                C0372q c0372q = (C0372q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i5 = (c0372q.g(c1597d) ? 4 : 2) | intValue2;
                } else {
                    i5 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i5 |= c0372q.e(intValue) ? 32 : 16;
                }
                if ((i5 & 147) == 146 && c0372q.D()) {
                    c0372q.S();
                } else {
                    UiPreset uiPreset = (UiPreset) this.f12467p.get(intValue);
                    c0372q.X(352314604);
                    N.U0 u02 = (N.U0) this.f12470s;
                    boolean z4 = !((AppSettings) u02.getValue()).getUiCustomized() && ((AppSettings) u02.getValue()).getUiPreset() == uiPreset;
                    Z.o d5 = androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f);
                    c0372q.X(-127179250);
                    boolean g5 = c0372q.g(uiPreset);
                    k3.w0 w0Var = (k3.w0) this.f12469r;
                    boolean i8 = g5 | c0372q.i(w0Var);
                    Object N4 = c0372q.N();
                    if (i8 || N4 == C0364m.f5651a) {
                        N4 = new l4.k(w0Var, 1, uiPreset);
                        c0372q.h0(N4);
                    }
                    c0372q.q(false);
                    e3.d.i(e3.d.F(d5, true, (B3.a) N4), B.e.b(16), z4, null, V.f.b(2018779460, new C1090j(uiPreset, z4, this.f12468q), c0372q), c0372q, 24576, 8);
                    c0372q.q(false);
                }
                return o3.z.f13166a;
            case 1:
                C1597d c1597d2 = (C1597d) obj;
                int intValue3 = ((Number) obj2).intValue();
                C0372q c0372q2 = (C0372q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i6 = (c0372q2.g(c1597d2) ? 4 : 2) | intValue4;
                } else {
                    i6 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i6 |= c0372q2.e(intValue3) ? 32 : 16;
                }
                if ((i6 & 147) == 146 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    Song song = (Song) this.f12467p.get(intValue3);
                    c0372q2.X(323078139);
                    Z.l lVar = Z.l.f7932b;
                    float f5 = 96;
                    Z.o n5 = androidx.compose.foundation.layout.d.n(lVar, f5);
                    c0372q2.X(703159367);
                    List list = (List) this.f12469r;
                    boolean i9 = c0372q2.i(list) | c0372q2.i(song);
                    Object N5 = c0372q2.N();
                    if (i9 || N5 == C0364m.f5651a) {
                        N5 = new l4.k(list, 2, song);
                        c0372q2.h0(N5);
                    }
                    c0372q2.q(false);
                    Z.o F4 = e3.d.F(n5, true, (B3.a) N5);
                    C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q2, 0);
                    int i10 = c0372q2.f5679P;
                    InterfaceC0365m0 n6 = c0372q2.n();
                    Z.o d6 = Z.a.d(c0372q2, F4);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n = C1756i.f17171b;
                    if (!(c0372q2.f5680a instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q2.b0();
                    if (c0372q2.f5678O) {
                        c0372q2.m(c1761n);
                    } else {
                        c0372q2.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q2, a5);
                    C0346d.Y(C1756i.f17173d, c0372q2, n6);
                    C1755h c1755h = C1756i.f17175f;
                    if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i10))) {
                        AbstractC0703a.l(i10, c0372q2, i10, c1755h);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q2, d6);
                    e3.d.y(song, f5, null, B.e.b(((UiLayout) this.f12470s).getSongCoverRadiusDp()), 0, c0372q2, Song.$stable | 48, 20);
                    AbstractC1557c.b(c0372q2, androidx.compose.foundation.layout.d.f(lVar, 5));
                    String title = song.getTitle();
                    C1159d c1159d = this.f12468q;
                    K.O1.b(title, null, c1159d.f12771d, E3.a.V(12), null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q2, 3072, 3120, 120818);
                    K.O1.b(song.getArtist(), null, c1159d.f12773f, E3.a.V(11), null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q2, 3072, 3120, 120818);
                    c0372q2.q(true);
                    c0372q2.q(false);
                }
                return o3.z.f13166a;
            default:
                C1597d c1597d3 = (C1597d) obj;
                int intValue5 = ((Number) obj2).intValue();
                C0372q c0372q3 = (C0372q) obj3;
                int intValue6 = ((Number) obj4).intValue();
                if ((intValue6 & 6) == 0) {
                    i7 = (c0372q3.g(c1597d3) ? 4 : 2) | intValue6;
                } else {
                    i7 = intValue6;
                }
                if ((intValue6 & 48) == 0) {
                    i7 |= c0372q3.e(intValue5) ? 32 : 16;
                }
                if ((i7 & 147) == 146 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    C1064a0 c1064a0 = (C1064a0) this.f12467p.get(intValue5);
                    c0372q3.X(-1383868227);
                    e3.g.l((C1158c) this.f12470s, this.f12468q, c1064a0, androidx.compose.foundation.layout.d.n(Z.l.f7932b, ((UiLayout) this.f12469r).getQuickEntryWidthDp()), c0372q3);
                    c0372q3.q(false);
                }
                return o3.z.f13166a;
        }
    }
}
