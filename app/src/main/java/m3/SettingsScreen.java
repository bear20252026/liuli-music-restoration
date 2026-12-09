/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】设置页主体（编辑资料、各设置分区入口）
 * 【判断依据】界面文案 "编辑资料" "设置"
 * 【重命名】m3.C1133x1 → m3.SettingsScreen（语义推断，非原始命名）
 */
package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import a.AbstractC0474a;
import com.liuli.music.data.AppSettings;
import e1.AvatarComponents;
import f1.AbstractC0703a;
import g0.C0743u;
import java.util.WeakHashMap;
import m0.C1025e;
import n3.C1159d;
import p3.AbstractC1307o;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1556b;
import v.C1575v;
import w.C1597d;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.InterfaceC1757j;

/* renamed from: m3.x1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class SettingsScreen implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12618n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12619o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12620p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1159d f12621q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f12622r;

    public SettingsScreen(k3.w0 w0Var, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, C1159d c1159d, int i5) {
        this.f12618n = w0Var;
        this.f12619o = interfaceC0341a0;
        this.f12620p = interfaceC0341a02;
        this.f12621q = c1159d;
        this.f12622r = i5;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C0372q c0372q = (C0372q) obj2;
        int intValue = ((Number) obj3).intValue();
        C3.l.f((C1597d) obj, "$this$item");
        if ((intValue & 17) == 16 && c0372q.D()) {
            c0372q.S();
        } else {
            Z.l lVar = Z.l.f7932b;
            Z.o f5 = androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(lVar, 1.0f), 320);
            Z.g gVar = Z.b.f7908n;
            InterfaceC1616J e5 = AbstractC1569o.e(gVar, false);
            int i5 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, f5);
            InterfaceC1757j.f17178l.getClass();
            B3.a aVar = C1756i.f17171b;
            boolean z4 = c0372q.f5680a instanceof InterfaceC0348e;
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C1755h c1755h = C1756i.f17174e;
            C0346d.Y(c1755h, c0372q, e5);
            C1755h c1755h2 = C1756i.f17173d;
            C0346d.Y(c1755h2, c0372q, n5);
            C1755h c1755h3 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i5))) {
                AbstractC0703a.l(i5, c0372q, i5, c1755h3);
            }
            C1755h c1755h4 = C1756i.f17172c;
            C0346d.Y(c1755h4, c0372q, d5);
            androidx.compose.foundation.layout.b bVar = androidx.compose.foundation.layout.b.f8350a;
            WeakHashMap weakHashMap = v.Y.f15622v;
            float f6 = 14;
            float f7 = 10;
            Z.o k5 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.d.d(v.a0.a(lVar, C1556b.e(c0372q).f15628f), 1.0f), f6, f7);
            Z.f fVar = Z.b.f7918x;
            v.Q a5 = v.P.a(AbstractC1564j.f15675b, fVar, c0372q, 54);
            int i6 = c0372q.f5679P;
            InterfaceC0365m0 n6 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q, k5);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q, a5);
            C0346d.Y(c1755h2, c0372q, n6);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                AbstractC0703a.l(i6, c0372q, i6, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d6);
            C1025e t4 = m4.l.t();
            c0372q.X(-1741658957);
            Object N4 = c0372q.N();
            Object obj4 = C0364m.f5651a;
            if (N4 == obj4) {
                N4 = new l3.H(19, this.f12619o);
                c0372q.h0(N4);
            }
            c0372q.q(false);
            e3.d.l(t4, "编辑资料", null, 0.0f, null, (B3.a) N4, c0372q, 196656);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.n(lVar, f7));
            C1025e T3 = E3.a.T();
            c0372q.X(-1741654243);
            k3.w0 w0Var = this.f12618n;
            boolean i7 = c0372q.i(w0Var);
            Object N5 = c0372q.N();
            if (i7 || N5 == obj4) {
                N5 = new AboutSettingsSection(6, w0Var);
                c0372q.h0(N5);
            }
            c0372q.q(false);
            e3.d.l(T3, "设置", null, 0.0f, null, (B3.a) N5, c0372q, 48);
            c0372q.q(true);
            Z.o k6 = androidx.compose.foundation.layout.a.k(bVar.a(lVar, Z.b.f7914t), 20, 4);
            C1556b c1556b = AbstractC1564j.f15674a;
            v.Q a6 = v.P.a(c1556b, fVar, c0372q, 48);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n7 = c0372q.n();
            Z.o d7 = Z.a.d(c0372q, k6);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q, a6);
            C0346d.Y(c1755h2, c0372q, n7);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                AbstractC0703a.l(i8, c0372q, i8, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d7);
            N.U0 u02 = this.f12620p;
            AvatarComponents.a(((AppSettings) u02.getValue()).getAvatarPath(), 92, c0372q, 48);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.n(lVar, f6));
            float f8 = 8;
            Z.o n8 = androidx.compose.foundation.layout.a.n(lVar, 0.0f, f8, 0.0f, 0.0f, 13);
            C1575v a7 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, 0);
            int i9 = c0372q.f5679P;
            InterfaceC0365m0 n9 = c0372q.n();
            Z.o d8 = Z.a.d(c0372q, n8);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q, a7);
            C0346d.Y(c1755h2, c0372q, n9);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i9))) {
                AbstractC0703a.l(i9, c0372q, i9, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d8);
            v.Q a8 = v.P.a(c1556b, fVar, c0372q, 48);
            int i10 = c0372q.f5679P;
            InterfaceC0365m0 n10 = c0372q.n();
            Z.o d9 = Z.a.d(c0372q, lVar);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q, a8);
            C0346d.Y(c1755h2, c0372q, n10);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i10))) {
                AbstractC0703a.l(i10, c0372q, i10, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d9);
            String nickname = ((AppSettings) u02.getValue()).getNickname();
            C1159d c1159d = this.f12621q;
            long j5 = c1159d.f12771d;
            long V4 = E3.a.V(22);
            M0.k kVar = M0.k.f5264u;
            K.O1.b(nickname, null, j5, V4, null, kVar, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 199680, 0, 131026);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.n(lVar, f8));
            long j6 = C0743u.f9683c;
            Z.o k7 = androidx.compose.foundation.layout.a.k(e3.d.D(androidx.compose.foundation.a.a(AbstractC0474a.n(lVar, B.e.a()), d.F.y(AbstractC1307o.W(new C0743u(g0.L.d(4283228646L)), new C0743u(c1159d.f12769b))), null, 6), (float) 0.7d, C0743u.c(0.45f, j6), B.e.a()), 9, 2);
            InterfaceC1616J e6 = AbstractC1569o.e(gVar, false);
            int i11 = c0372q.f5679P;
            InterfaceC0365m0 n11 = c0372q.n();
            Z.o d10 = Z.a.d(c0372q, k7);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q, e6);
            C0346d.Y(c1755h2, c0372q, n11);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i11))) {
                AbstractC0703a.l(i11, c0372q, i11, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d10);
            K.O1.b("Lv." + this.f12622r, null, j6, E3.a.U(10.5d), null, kVar, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 200064, 0, 131026);
            c0372q.q(true);
            c0372q.q(true);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar, 3));
            K.O1.b(((AppSettings) u02.getValue()).getSignature(), null, c1159d.f12772e, E3.a.U(12.5d), null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q, 3072, 3120, 120818);
            B1.s.q(c0372q, true, true, true);
        }
        return o3.z.f13166a;
    }
}
