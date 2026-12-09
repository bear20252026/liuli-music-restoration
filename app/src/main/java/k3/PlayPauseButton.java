/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】播放/暂停按钮（含无障碍描述）
 * 【判断依据】界面文案 "播放/暂停"
 * 【重命名】k3.C0905P → k3.PlayPauseButton（语义推断，非原始命名）
 */
package k3;

import K.O1;
import K.V0;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import a.AbstractC0474a;
import com.liuli.music.data.ModelsKt;
import com.liuli.music.data.Song;
import f1.AbstractC0703a;
import g0.C0743u;
import n3.C1159d;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1575v;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: k3.P, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class PlayPauseButton implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f10784n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1159d f10785o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f10786p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f10787q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.a f10788r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Song f10789s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f10790t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f10791u;

    public PlayPauseButton(float f5, C1159d c1159d, long j5, long j6, B3.a aVar, Song song, boolean z4, boolean z5) {
        this.f10784n = f5;
        this.f10785o = c1159d;
        this.f10786p = j5;
        this.f10787q = j6;
        this.f10788r = aVar;
        this.f10789s = song;
        this.f10790t = z4;
        this.f10791u = z5;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C1755h c1755h;
        C1755h c1755h2;
        C1761n c1761n;
        C1755h c1755h3;
        C1755h c1755h4;
        C0372q c0372q = (C0372q) obj2;
        int intValue = ((Number) obj3).intValue();
        C3.l.f((v.r) obj, "$this$GlassBox");
        if ((intValue & 17) == 16 && c0372q.D()) {
            c0372q.S();
        } else {
            Z.l lVar = Z.l.f7932b;
            Z.o k5 = androidx.compose.foundation.layout.a.k(lVar, 18, 12);
            C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, 0);
            int i5 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, k5);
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
            C1755h c1755h5 = C1756i.f17174e;
            C0346d.Y(c1755h5, c0372q, a5);
            C1755h c1755h6 = C1756i.f17173d;
            C0346d.Y(c1755h6, c0372q, n5);
            C1755h c1755h7 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i5))) {
                AbstractC0703a.l(i5, c0372q, i5, c1755h7);
            }
            C1755h c1755h8 = C1756i.f17172c;
            C0346d.Y(c1755h8, c0372q, d5);
            c0372q.X(393839537);
            float f5 = this.f10784n;
            boolean d6 = c0372q.d(f5);
            Object N4 = c0372q.N();
            N.V v4 = C0364m.f5651a;
            if (d6 || N4 == v4) {
                N4 = new C0930t(f5);
                c0372q.h0(N4);
            }
            B3.a aVar = (B3.a) N4;
            c0372q.q(false);
            Z.o n6 = AbstractC0474a.n(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(lVar, 1.0f), (float) 3.5d), B.e.b(2));
            C1159d c1159d = this.f10785o;
            long j5 = c1159d.f12769b;
            V0.c(aVar, n6, j5, C0743u.c(0.2f, j5), 0, 0.0f, null, c0372q, 0);
            float f6 = 4;
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar, f6));
            Z.o d7 = androidx.compose.foundation.layout.d.d(lVar, 1.0f);
            v.Q a6 = v.P.a(AbstractC1564j.f15680g, Z.b.f7917w, c0372q, 6);
            int i6 = c0372q.f5679P;
            InterfaceC0365m0 n7 = c0372q.n();
            Z.o d8 = Z.a.d(c0372q, d7);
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
            C0346d.Y(c1755h5, c0372q, a6);
            C0346d.Y(c1755h6, c0372q, n7);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                c1755h = c1755h7;
                AbstractC0703a.l(i6, c0372q, i6, c1755h);
                c1755h2 = c1755h8;
            } else {
                c1755h2 = c1755h8;
                c1755h = c1755h7;
            }
            C0346d.Y(c1755h2, c0372q, d8);
            C1755h c1755h9 = c1755h2;
            C1755h c1755h10 = c1755h;
            O1.b(ModelsKt.formatDuration(this.f10786p), null, c1159d.f12773f, E3.a.U(10.5d), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3072, 0, 131058);
            O1.b(ModelsKt.formatDuration(this.f10787q), null, c1159d.f12773f, E3.a.U(10.5d), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3072, 0, 131058);
            c0372q.q(true);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar, f6));
            Z.o d9 = androidx.compose.foundation.layout.d.d(lVar, 1.0f);
            v.Q a7 = v.P.a(AbstractC1564j.f15679f, Z.b.f7918x, c0372q, 54);
            int i7 = c0372q.f5679P;
            InterfaceC0365m0 n8 = c0372q.n();
            Z.o d10 = Z.a.d(c0372q, d9);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c1761n = c1761n2;
                c0372q.m(c1761n);
            } else {
                c1761n = c1761n2;
                c0372q.k0();
            }
            C0346d.Y(c1755h5, c0372q, a7);
            C0346d.Y(c1755h6, c0372q, n8);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                c1755h3 = c1755h10;
                AbstractC0703a.l(i7, c0372q, i7, c1755h3);
                c1755h4 = c1755h9;
            } else {
                c1755h4 = c1755h9;
                c1755h3 = c1755h10;
            }
            C0346d.Y(c1755h4, c0372q, d10);
            C1755h c1755h11 = c1755h4;
            C1755h c1755h12 = c1755h3;
            K.P.c(this.f10788r, null, this.f10789s != null, null, null, V.f.b(-1339321963, new LikeAction(this.f10790t, c1159d), c0372q), c0372q, 196608, 26);
            c0372q.X(-351054338);
            Object N5 = c0372q.N();
            if (N5 == v4) {
                N5 = new K2.e(11);
                c0372q.h0(N5);
            }
            c0372q.q(false);
            K.P.c((B3.a) N5, null, false, null, null, V.f.b(1276390654, new C0935y(c1159d, 3), c0372q), c0372q, 196614, 30);
            Z.o b5 = androidx.compose.foundation.a.b(AbstractC0474a.n(androidx.compose.foundation.layout.d.k(lVar, 54), B.e.f338a), c1159d.f12769b, g0.L.f9599a);
            c0372q.X(-351042528);
            Object N6 = c0372q.N();
            if (N6 == v4) {
                N6 = new K2.e(12);
                c0372q.h0(N6);
            }
            c0372q.q(false);
            Z.o F4 = e3.d.F(b5, true, (B3.a) N6);
            InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7912r, false);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n9 = c0372q.n();
            Z.o d11 = Z.a.d(c0372q, F4);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h5, c0372q, e5);
            C0346d.Y(c1755h6, c0372q, n9);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                AbstractC0703a.l(i8, c0372q, i8, c1755h12);
            }
            C0346d.Y(c1755h11, c0372q, d11);
            K.L.a(this.f10791u ? m4.d.G() : q0.c.I(), "播放/暂停", androidx.compose.foundation.layout.d.k(lVar, 30), C0743u.f9683c, c0372q, 3504, 0);
            Object c5 = B1.s.c(-351028738, c0372q, true);
            if (c5 == v4) {
                c5 = new K2.e(13);
                c0372q.h0(c5);
            }
            c0372q.q(false);
            K.P.c((B3.a) c5, null, false, null, null, V.f.b(-1680084387, new C0935y(c1159d, 4), c0372q), c0372q, 196614, 30);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.k(lVar, 48));
            c0372q.q(true);
            c0372q.q(true);
        }
        return o3.z.f13166a;
    }
}
