/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.Q
 */
package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N3.InterfaceC0417w;
import a.AbstractC0474a;
import com.liuli.music.data.Banner;
import f1.AbstractC0703a;
import g0.C0743u;
import java.util.List;
import n3.C1159d;
import v.AbstractC1569o;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class Q implements B3.g {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f12102n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f12103o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0417w f12104p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12105q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12106r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C1159d f12107s;

    public Q(float f5, float f6, S3.c cVar, k3.w0 w0Var, InterfaceC0341a0 interfaceC0341a0, C1159d c1159d) {
        this.f12102n = f5;
        this.f12103o = f6;
        this.f12104p = cVar;
        this.f12105q = w0Var;
        this.f12106r = interfaceC0341a0;
        this.f12107s = c1159d;
    }

    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z4;
        boolean z5;
        C0372q c0372q;
        int intValue = ((Number) obj2).intValue();
        C0372q c0372q2 = (C0372q) obj3;
        ((Number) obj4).intValue();
        C3.l.f((y.y) obj, "$this$HorizontalPager");
        Banner banner = (Banner) ((List) this.f12106r.getValue()).get(intValue);
        Z.l lVar = Z.l.f7932b;
        Z.o n5 = AbstractC0474a.n(androidx.compose.foundation.layout.a.d(androidx.compose.foundation.layout.d.d(lVar, 1.0f), this.f12102n), B.e.b(this.f12103o));
        c0372q2.X(1515863261);
        boolean g5 = c0372q2.g(banner);
        InterfaceC0417w interfaceC0417w = this.f12104p;
        boolean i5 = g5 | c0372q2.i(interfaceC0417w);
        k3.w0 w0Var = this.f12105q;
        boolean i6 = i5 | c0372q2.i(w0Var);
        Object N4 = c0372q2.N();
        if (i6 || N4 == C0364m.f5651a) {
            N4 = new com.liuli.music.data.f(banner, interfaceC0417w, w0Var, 6);
            c0372q2.h0(N4);
        }
        c0372q2.q(false);
        Z.o F4 = e3.d.F(n5, true, (B3.a) N4);
        InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, false);
        int i7 = c0372q2.f5679P;
        InterfaceC0365m0 n6 = c0372q2.n();
        Z.o d5 = Z.a.d(c0372q2, F4);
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
        C0346d.Y(C1756i.f17174e, c0372q2, e5);
        C0346d.Y(C1756i.f17173d, c0372q2, n6);
        C1755h c1755h = C1756i.f17175f;
        if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i7))) {
            AbstractC0703a.l(i7, c0372q2, i7, c1755h);
        }
        C0346d.Y(C1756i.f17172c, c0372q2, d5);
        androidx.compose.foundation.layout.b bVar = androidx.compose.foundation.layout.b.f8350a;
        e3.d.d(banner.getImageUrl(), banner.getImageUrl(), androidx.compose.foundation.layout.d.f8355c, c0372q2, 384);
        c0372q2.X(568435596);
        if (!K3.o.u0(banner.getTitle())) {
            String title = banner.getTitle();
            long j5 = C0743u.f9683c;
            long V4 = E3.a.V(10);
            Z.o k5 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(AbstractC0474a.n(bVar.a(lVar, Z.b.f7916v), B.e.c(10, 0.0f, 0.0f, 0.0f, 14)), C0743u.c(0.85f, this.f12107s.f12769b), g0.L.f9599a), 8, 3);
            z4 = false;
            z5 = true;
            K.O1.b(title, k5, j5, V4, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q2, 3456, 0, 131056);
            c0372q = c0372q2;
        } else {
            z4 = false;
            z5 = true;
            c0372q = c0372q2;
        }
        c0372q.q(z4);
        c0372q.q(z5);
        return o3.z.f13166a;
    }
}
