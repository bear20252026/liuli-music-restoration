/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】均衡器进阶面板：展开手动微调
 * 【判断依据】界面文案 "自定义均衡调节" "点击收起 10 段参量与前级滑块" "展开手动微调 10 段频点与前级增益"
 * 【原始类名】l3.l0
 */
package l3;

import K.O1;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N.U0;
import a.AbstractC0474a;
import com.liuli.music.data.AppSettings;
import f1.AbstractC0703a;
import g0.C0743u;
import m0.AbstractC1017F;
import m0.C1024d;
import m0.C1025e;
import n3.C1159d;
import o.AbstractC1166E;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1558d;
import v.C1575v;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class l0 implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f11288n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f11289o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1159d f11290p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f11291q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ U0 f11292r;

    public l0(boolean z4, InterfaceC0341a0 interfaceC0341a0, C1159d c1159d, boolean z5, InterfaceC0341a0 interfaceC0341a02) {
        this.f11288n = z4;
        this.f11289o = interfaceC0341a0;
        this.f11290p = c1159d;
        this.f11291q = z5;
        this.f11292r = interfaceC0341a02;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C1761n c1761n;
        C1025e c1025e;
        C0372q c0372q = (C0372q) obj2;
        int intValue = ((Number) obj3).intValue();
        C3.l.f((v.r) obj, "$this$GlassBox");
        if ((intValue & 17) == 16 && c0372q.D()) {
            c0372q.S();
        } else {
            Z.l lVar = Z.l.f7932b;
            C1558d c1558d = AbstractC1564j.f15676c;
            Z.e eVar = Z.b.f7920z;
            C1575v a5 = AbstractC1573t.a(c1558d, eVar, c0372q, 0);
            int i5 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, lVar);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n2 = C1756i.f17171b;
            boolean z4 = c0372q.f5680a instanceof InterfaceC0348e;
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n2);
            } else {
                c0372q.k0();
            }
            C1755h c1755h = C1756i.f17174e;
            C0346d.Y(c1755h, c0372q, a5);
            C1755h c1755h2 = C1756i.f17173d;
            C0346d.Y(c1755h2, c0372q, n5);
            C1755h c1755h3 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i5))) {
                AbstractC0703a.l(i5, c0372q, i5, c1755h3);
            }
            C1755h c1755h4 = C1756i.f17172c;
            C0346d.Y(c1755h4, c0372q, d5);
            Z.o d6 = androidx.compose.foundation.layout.d.d(lVar, 1.0f);
            c0372q.X(108938895);
            final boolean z5 = this.f11288n;
            boolean h5 = c0372q.h(z5);
            Object N4 = c0372q.N();
            if (h5 || N4 == C0364m.f5651a) {
                final InterfaceC0341a0 interfaceC0341a0 = this.f11289o;
                N4 = new B3.a() { // from class: l3.i0
                    @Override // B3.a
                    public final Object a() {
                        interfaceC0341a0.setValue(z5 ? null : "custom");
                        return o3.z.f13166a;
                    }
                };
                c0372q.h0(N4);
            }
            c0372q.q(false);
            Z.o k5 = androidx.compose.foundation.layout.a.k(e3.d.F(d6, true, (B3.a) N4), 14, 13);
            v.Q a6 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q, 48);
            int i6 = c0372q.f5679P;
            InterfaceC0365m0 n6 = c0372q.n();
            Z.o d7 = Z.a.d(c0372q, k5);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n2);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q, a6);
            C0346d.Y(c1755h2, c0372q, n6);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                AbstractC0703a.l(i6, c0372q, i6, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d7);
            float f5 = 10;
            Z.o n7 = AbstractC0474a.n(androidx.compose.foundation.layout.d.k(lVar, 34), B.e.b(f5));
            C1159d c1159d = this.f11290p;
            long j5 = c1159d.f12769b;
            U0 u02 = this.f11292r;
            boolean eqEnabled = ((AppSettings) u02.getValue()).getEqEnabled();
            boolean z6 = this.f11291q;
            Z.o b5 = androidx.compose.foundation.a.b(n7, C0743u.c((eqEnabled && z6) ? 0.22f : 0.12f, j5), g0.L.f9599a);
            InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7912r, false);
            int i7 = c0372q.f5679P;
            InterfaceC0365m0 n8 = c0372q.n();
            Z.o d8 = Z.a.d(c0372q, b5);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n2);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q, e5);
            C0346d.Y(c1755h2, c0372q, n8);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d8);
            C1025e c1025e2 = android.support.v4.media.session.b.f8238n;
            if (c1025e2 != null) {
                c1025e = c1025e2;
                c1761n = c1761n2;
            } else {
                C1024d c1024d = new C1024d("Rounded.Tune", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i8 = AbstractC1017F.f11676a;
                g0.U u4 = new g0.U(C0743u.f9682b);
                L1.c b6 = B1.s.b(3.0f, 18.0f);
                b6.l(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                b6.o(5.0f);
                b6.w(-2.0f);
                b6.p(4.0f, 17.0f);
                b6.l(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                b6.j();
                b6.r(3.0f, 6.0f);
                b6.l(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                b6.o(9.0f);
                b6.p(13.0f, 5.0f);
                b6.p(4.0f, 5.0f);
                b6.l(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                b6.j();
                b6.r(13.0f, 20.0f);
                b6.w(-1.0f);
                b6.o(7.0f);
                b6.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                b6.t(-0.45f, -1.0f, -1.0f, -1.0f);
                b6.o(-7.0f);
                b6.w(-1.0f);
                b6.l(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                c1761n = c1761n2;
                b6.t(-1.0f, 0.45f, -1.0f, 1.0f);
                b6.w(4.0f);
                b6.l(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                b6.t(1.0f, -0.45f, 1.0f, -1.0f);
                b6.j();
                b6.r(7.0f, 10.0f);
                b6.w(1.0f);
                b6.p(4.0f, 11.0f);
                b6.l(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                b6.t(0.45f, 1.0f, 1.0f, 1.0f);
                b6.o(3.0f);
                b6.w(1.0f);
                b6.l(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                b6.t(1.0f, -0.45f, 1.0f, -1.0f);
                b6.w(-4.0f);
                b6.l(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                b6.t(-1.0f, 0.45f, -1.0f, 1.0f);
                b6.j();
                b6.r(21.0f, 12.0f);
                b6.l(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                b6.o(-9.0f);
                b6.w(2.0f);
                b6.o(9.0f);
                b6.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                b6.j();
                b6.r(16.0f, 9.0f);
                b6.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                b6.p(17.0f, 7.0f);
                b6.o(3.0f);
                b6.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                b6.t(-0.45f, -1.0f, -1.0f, -1.0f);
                b6.o(-3.0f);
                b6.p(17.0f, 4.0f);
                b6.l(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                b6.t(-1.0f, 0.45f, -1.0f, 1.0f);
                b6.w(4.0f);
                b6.l(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                b6.j();
                C1024d.a(c1024d, b6.f4874n, u4);
                C1025e b7 = c1024d.b();
                android.support.v4.media.session.b.f8238n = b7;
                c1025e = b7;
            }
            C1761n c1761n3 = c1761n;
            K.L.a(c1025e, null, androidx.compose.foundation.layout.d.k(lVar, 19), c1159d.f12769b, c0372q, 432, 0);
            c0372q.q(true);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.n(lVar, f5));
            Z.o a7 = v.S.a(1.0f);
            C1575v a8 = AbstractC1573t.a(c1558d, eVar, c0372q, 0);
            int i9 = c0372q.f5679P;
            InterfaceC0365m0 n9 = c0372q.n();
            Z.o d9 = Z.a.d(c0372q, a7);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n3);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q, a8);
            C0346d.Y(c1755h2, c0372q, n9);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i9))) {
                AbstractC0703a.l(i9, c0372q, i9, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d9);
            long U4 = E3.a.U(14.5d);
            M0.k kVar = M0.k.f5263t;
            O1.b("自定义均衡调节", null, c1159d.f12771d, U4, null, kVar, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 199686, 0, 131026);
            O1.b(z5 ? "点击收起 10 段参量与前级滑块" : "展开手动微调 10 段频点与前级增益", null, c1159d.f12773f, E3.a.U(11.5d), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3072, 0, 131058);
            c0372q.q(true);
            String str = (((AppSettings) u02.getValue()).getEqEnabled() && z6) ? "使用中" : "10 段";
            long j6 = (((AppSettings) u02.getValue()).getEqEnabled() && z6) ? c1159d.f12769b : c1159d.f12773f;
            long U5 = E3.a.U(11.5d);
            if (!((AppSettings) u02.getValue()).getEqEnabled() || !z6) {
                kVar = M0.k.f5261r;
            }
            O1.b(str, null, j6, U5, null, kVar, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3072, 0, 131026);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.n(lVar, 4));
            K.L.a(z5 ? E3.a.R() : J2.a.c0(), null, null, c1159d.f12773f, c0372q, 48, 4);
            c0372q.q(true);
            androidx.compose.animation.a.c(z5, null, AbstractC1166E.a(null, null, 15).a(AbstractC1166E.b(null, 3)), AbstractC1166E.f(null, null, 15).a(AbstractC1166E.c(null, 3)), null, V.f.b(1971157615, new k0(0, (InterfaceC0341a0) u02, c1159d), c0372q), c0372q, 1600518);
            c0372q.q(true);
        }
        return o3.z.f13166a;
    }
}
