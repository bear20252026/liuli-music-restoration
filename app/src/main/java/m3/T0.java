/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.T0
 */
package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import a.AbstractC0474a;
import com.liuli.music.data.Song;
import f1.AbstractC0703a;
import g0.C0743u;
import k3.C0926p;
import n3.C1159d;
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
public final class T0 implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12167n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f12168o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f12169p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Song f12170q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f12171r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C1159d f12172s;

    public T0(N.U0 u02, long j5, long j6, Song song, boolean z4, C1159d c1159d) {
        this.f12167n = u02;
        this.f12168o = j5;
        this.f12169p = j6;
        this.f12170q = song;
        this.f12171r = z4;
        this.f12172s = c1159d;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C1761n c1761n;
        C1755h c1755h;
        C1761n c1761n2;
        C1755h c1755h2;
        C1755h c1755h3;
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
            float f5 = !T0.e.a(cVar.c(), Float.POSITIVE_INFINITY) ? ((T0.e) m4.d.m(new T0.e(cVar.c() - 66), new T0.e(140))).f7195n : 232;
            T0.e eVar = new T0.e(cVar.d() * 0.62f);
            T0.e eVar2 = new T0.e(f5);
            if (eVar.compareTo(eVar2) > 0) {
                eVar = eVar2;
            }
            T0.e eVar3 = new T0.e(232);
            if (eVar.compareTo(eVar3) > 0) {
                eVar = eVar3;
            }
            float f6 = 22;
            float f7 = eVar.f7195n;
            float f8 = f7 - f6;
            Z.l lVar = Z.l.f7932b;
            Z.o n5 = androidx.compose.foundation.layout.d.n(lVar, f7);
            c0372q.X(1988719708);
            N.U0 u02 = this.f12167n;
            boolean g5 = c0372q.g(u02);
            Object N4 = c0372q.N();
            if (g5 || N4 == C0364m.f5651a) {
                N4 = new C0926p(u02, 14);
                c0372q.h0(N4);
            }
            c0372q.q(false);
            Z.o a5 = androidx.compose.ui.graphics.a.a(n5, (B3.c) N4);
            float f9 = 16;
            Z.o n6 = AbstractC0474a.n(android.support.v4.media.session.b.C(a5, f6, B.e.b(f9), 0L, 0L, 28), B.e.b(f9));
            d.F f10 = g0.L.f9599a;
            Z.o j5 = androidx.compose.foundation.layout.a.j(e3.d.D(androidx.compose.foundation.a.b(n6, this.f12168o, f10), 1, this.f12169p, B.e.b(f9)), 11);
            C1558d c1558d = AbstractC1564j.f15676c;
            Z.e eVar4 = Z.b.f7920z;
            C1575v a6 = AbstractC1573t.a(c1558d, eVar4, c0372q, 0);
            int i5 = c0372q.f5679P;
            InterfaceC0365m0 n7 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, j5);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n3 = C1756i.f17171b;
            boolean z4 = c0372q.f5680a instanceof InterfaceC0348e;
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
            C1755h c1755h4 = C1756i.f17174e;
            C0346d.Y(c1755h4, c0372q, a6);
            C1755h c1755h5 = C1756i.f17173d;
            C0346d.Y(c1755h5, c0372q, n7);
            C1755h c1755h6 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i5))) {
                AbstractC0703a.l(i5, c0372q, i5, c1755h6);
            }
            C1755h c1755h7 = C1756i.f17172c;
            C0346d.Y(c1755h7, c0372q, d5);
            Z.o k5 = androidx.compose.foundation.layout.d.k(lVar, f8);
            Z.g gVar = Z.b.f7908n;
            InterfaceC1616J e5 = AbstractC1569o.e(gVar, false);
            int i6 = c0372q.f5679P;
            InterfaceC0365m0 n8 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q, k5);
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
            C0346d.Y(c1755h4, c0372q, e5);
            C0346d.Y(c1755h5, c0372q, n8);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                AbstractC0703a.l(i6, c0372q, i6, c1755h6);
            }
            C0346d.Y(c1755h7, c0372q, d6);
            androidx.compose.foundation.layout.b bVar = androidx.compose.foundation.layout.b.f8350a;
            B.d b5 = B.e.b(10);
            int i7 = Song.$stable | 24576;
            Song song = this.f12170q;
            e3.d.y(song, f8, null, b5, 700, c0372q, i7, 4);
            float f11 = 7;
            Z.o k6 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(AbstractC0474a.n(androidx.compose.foundation.layout.a.j(bVar.a(lVar, Z.b.f7910p), f11), B.e.a()), C0743u.c(0.45f, C0743u.f9682b), f10), f11, (float) 2.5d);
            InterfaceC1616J e6 = AbstractC1569o.e(gVar, false);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n9 = c0372q.n();
            Z.o d7 = Z.a.d(c0372q, k6);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c1761n = c1761n3;
                c0372q.m(c1761n);
            } else {
                c1761n = c1761n3;
                c0372q.k0();
            }
            C0346d.Y(c1755h4, c0372q, e6);
            C0346d.Y(c1755h5, c0372q, n9);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                c1755h = c1755h6;
                AbstractC0703a.l(i8, c0372q, i8, c1755h);
            } else {
                c1755h = c1755h6;
            }
            C0346d.Y(c1755h7, c0372q, d7);
            String str = this.f12171r ? "ON AIR" : "PAUSED";
            long j6 = C0743u.f9683c;
            long U4 = E3.a.U(8.5d);
            M0.k kVar = M0.k.f5264u;
            C1755h c1755h8 = c1755h;
            C1761n c1761n4 = c1761n;
            K.O1.b(str, null, j6, U4, null, kVar, null, E3.a.V(1), null, null, 0L, 0, false, 0, 0, null, null, c0372q, 12782976, 0, 130898);
            c0372q.q(true);
            c0372q.q(true);
            float f12 = 9;
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar, f12));
            Z.o d8 = androidx.compose.foundation.layout.d.d(lVar, 1.0f);
            v.Q a7 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q, 48);
            int i9 = c0372q.f5679P;
            InterfaceC0365m0 n10 = c0372q.n();
            Z.o d9 = Z.a.d(c0372q, d8);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c1761n2 = c1761n4;
                c0372q.m(c1761n2);
            } else {
                c1761n2 = c1761n4;
                c0372q.k0();
            }
            C0346d.Y(c1755h4, c0372q, a7);
            C0346d.Y(c1755h5, c0372q, n10);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i9))) {
                c1755h2 = c1755h8;
                AbstractC0703a.l(i9, c0372q, i9, c1755h2);
                c1755h3 = c1755h7;
            } else {
                c1755h3 = c1755h7;
                c1755h2 = c1755h8;
            }
            C0346d.Y(c1755h3, c0372q, d9);
            Z.o n11 = AbstractC0474a.n(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.n(lVar, 3), 26), B.e.b(2));
            C1159d c1159d = this.f12172s;
            AbstractC1569o.a(androidx.compose.foundation.a.b(n11, c1159d.f12769b, f10), c0372q, 0);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.n(lVar, f12));
            Z.o a8 = v.S.a(1.0f);
            C1575v a9 = AbstractC1573t.a(c1558d, eVar4, c0372q, 0);
            int i10 = c0372q.f5679P;
            InterfaceC0365m0 n12 = c0372q.n();
            Z.o d10 = Z.a.d(c0372q, a8);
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
            C0346d.Y(c1755h4, c0372q, a9);
            C0346d.Y(c1755h5, c0372q, n12);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i10))) {
                AbstractC0703a.l(i10, c0372q, i10, c1755h2);
            }
            C0346d.Y(c1755h3, c0372q, d10);
            C1755h c1755h9 = c1755h3;
            C1755h c1755h10 = c1755h2;
            C1761n c1761n5 = c1761n2;
            K.O1.b(song.getTitle(), null, c1159d.f12771d, E3.a.V(14), null, kVar, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q, 199680, 3120, 120786);
            K.O1.b(song.getArtist(), null, c1159d.f12772e, E3.a.V(11), null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q, 3072, 3120, 120818);
            c0372q.q(true);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.n(lVar, 8));
            C1575v a10 = AbstractC1573t.a(c1558d, Z.b.f7906B, c0372q, 48);
            int i11 = c0372q.f5679P;
            InterfaceC0365m0 n13 = c0372q.n();
            Z.o d11 = Z.a.d(c0372q, lVar);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n5);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h4, c0372q, a10);
            C0346d.Y(c1755h5, c0372q, n13);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i11))) {
                AbstractC0703a.l(i11, c0372q, i11, c1755h10);
            }
            C0346d.Y(c1755h9, c0372q, d11);
            K.O1.b("HI-FI", null, c1159d.f12769b, E3.a.U(9.5d), null, M0.k.f5265v, null, E3.a.U(0.8d), null, null, 0L, 0, false, 0, 0, null, null, c0372q, 12782598, 0, 130898);
            K.O1.b("33⅓ RPM", null, c1159d.f12773f, E3.a.U(8.5d), null, null, null, E3.a.U(0.5d), null, null, 0L, 0, false, 0, 0, null, null, c0372q, 12585990, 0, 130930);
            B1.s.q(c0372q, true, true, true);
        }
        return o3.z.f13166a;
    }
}
