/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】收藏夹预览（「预览前 100 首…」）
 * 【判断依据】界面文案 "预览前 100 首，保存后可查看全部 " " 首" "我的收藏夹"
 * 【原始类名】k3.W
 */
package k3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import com.liuli.music.data.ImportedPlaylist;
import e4.PlaylistImportScreen;
import f1.AbstractC0703a;
import o.InterfaceC1207u;
import v.AbstractC1564j;
import v.AbstractC1573t;
import v.C1575v;
import w.C1597d;
import w0.C1641k;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class W implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10808n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f10809o;

    public /* synthetic */ W(int i5, Object obj) {
        this.f10808n = i5;
        this.f10809o = obj;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        switch (this.f10808n) {
            case 0:
                C0372q c0372q = (C0372q) obj2;
                int intValue = ((Number) obj3).intValue();
                C3.l.f((v.r) obj, "$this$GlassBox");
                if ((intValue & 17) == 16 && c0372q.D()) {
                    c0372q.S();
                } else {
                    PlaylistImportScreen.e(m4.d.N(((d0) this.f10809o).f10863a, c0372q), null, androidx.compose.foundation.layout.d.f8355c, null, C1641k.f16074a, 0.0f, null, c0372q, 25008, 104);
                }
                return o3.z.f13166a;
            case 1:
                C0372q c0372q2 = (C0372q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    PlaylistImportScreen.k(B1.s.g("预览前 100 首，保存后可查看全部 ", ((ImportedPlaylist) this.f10809o).getSongs().size(), " 首"), null, c0372q2, 0, 2);
                }
                return o3.z.f13166a;
            case 2:
                C0372q c0372q3 = (C0372q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    c0372q3.X(765273810);
                    Object N4 = c0372q3.N();
                    if (N4 == C0364m.f5651a) {
                        N4 = new l3.H(20, (InterfaceC0341a0) this.f10809o);
                        c0372q3.h0(N4);
                    }
                    c0372q3.q(false);
                    e3.d.v("我的收藏夹", null, "新建", false, (B3.a) N4, c0372q3, 24966, 10);
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q4 = (C0372q) obj2;
                ((Number) obj3).intValue();
                C3.l.f((InterfaceC1207u) obj, "$this$AnimatedVisibility");
                Z.o n5 = androidx.compose.foundation.layout.a.n(Z.l.f7932b, 0.0f, 0.0f, 0.0f, 10, 7);
                C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q4, 0);
                int i5 = c0372q4.f5679P;
                InterfaceC0365m0 n6 = c0372q4.n();
                Z.o d5 = Z.a.d(c0372q4, n5);
                InterfaceC1757j.f17178l.getClass();
                C1761n c1761n = C1756i.f17171b;
                if (!(c0372q4.f5680a instanceof InterfaceC0348e)) {
                    C0346d.K();
                    throw null;
                }
                c0372q4.b0();
                if (c0372q4.f5678O) {
                    c0372q4.m(c1761n);
                } else {
                    c0372q4.k0();
                }
                C0346d.Y(C1756i.f17174e, c0372q4, a5);
                C0346d.Y(C1756i.f17173d, c0372q4, n6);
                C1755h c1755h = C1756i.f17175f;
                if (c0372q4.f5678O || !C3.l.a(c0372q4.N(), Integer.valueOf(i5))) {
                    AbstractC0703a.l(i5, c0372q4, i5, c1755h);
                }
                C0346d.Y(C1756i.f17172c, c0372q4, d5);
                ((B3.e) this.f10809o).invoke(c0372q4, 0);
                c0372q4.q(true);
                return o3.z.f13166a;
        }
    }
}
