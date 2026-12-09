/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】k3.Z
 */
package k3;

import K.O1;
import N.C0346d;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import com.liuli.music.data.LyricLine;
import com.liuli.music.data.Song;
import f1.AbstractC0703a;
import n3.C1159d;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1573t;
import v.C1558d;
import v.C1575v;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class Z implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Song f10826n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ LyricLine f10827o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ LyricLine f10828p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ LyricLine f10829q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f10830r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ boolean f10831s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f10832t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ C1159d f10833u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ String f10834v;

    public Z(Song song, LyricLine lyricLine, LyricLine lyricLine2, LyricLine lyricLine3, String str, boolean z4, String str2, C1159d c1159d, String str3) {
        this.f10826n = song;
        this.f10827o = lyricLine;
        this.f10828p = lyricLine2;
        this.f10829q = lyricLine3;
        this.f10830r = str;
        this.f10831s = z4;
        this.f10832t = str2;
        this.f10833u = c1159d;
        this.f10834v = str3;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z4;
        C0372q c0372q;
        boolean z5;
        C1761n c1761n;
        C1755h c1755h;
        C0372q c0372q2 = (C0372q) obj2;
        int intValue = ((Number) obj3).intValue();
        C3.l.f((v.r) obj, "$this$GlassBox");
        if ((intValue & 17) == 16 && c0372q2.D()) {
            c0372q2.S();
        } else {
            Z.l lVar = Z.l.f7932b;
            Z.o j5 = androidx.compose.foundation.layout.a.j(lVar, 18);
            Z.e eVar = Z.b.f7905A;
            C1558d c1558d = AbstractC1564j.f15676c;
            C1575v a5 = AbstractC1573t.a(c1558d, eVar, c0372q2, 48);
            int i5 = c0372q2.f5679P;
            InterfaceC0365m0 n5 = c0372q2.n();
            Z.o d5 = Z.a.d(c0372q2, j5);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n2 = C1756i.f17171b;
            boolean z6 = c0372q2.f5680a instanceof InterfaceC0348e;
            if (!z6) {
                C0346d.K();
                throw null;
            }
            c0372q2.b0();
            if (c0372q2.f5678O) {
                c0372q2.m(c1761n2);
            } else {
                c0372q2.k0();
            }
            C1755h c1755h2 = C1756i.f17174e;
            C0346d.Y(c1755h2, c0372q2, a5);
            C1755h c1755h3 = C1756i.f17173d;
            C0346d.Y(c1755h3, c0372q2, n5);
            C1755h c1755h4 = C1756i.f17175f;
            if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i5))) {
                AbstractC0703a.l(i5, c0372q2, i5, c1755h4);
            }
            C1755h c1755h5 = C1756i.f17172c;
            C0346d.Y(c1755h5, c0372q2, d5);
            float f5 = 12;
            Z.o n6 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(lVar, 1.0f), 0.0f, 0.0f, 0.0f, f5, 7);
            Z.f fVar = Z.b.f7918x;
            v.Q a6 = v.P.a(AbstractC1564j.f15680g, fVar, c0372q2, 54);
            int i6 = c0372q2.f5679P;
            InterfaceC0365m0 n7 = c0372q2.n();
            Z.o d6 = Z.a.d(c0372q2, n6);
            if (!z6) {
                C0346d.K();
                throw null;
            }
            c0372q2.b0();
            if (c0372q2.f5678O) {
                c0372q2.m(c1761n2);
            } else {
                c0372q2.k0();
            }
            C0346d.Y(c1755h2, c0372q2, a6);
            C0346d.Y(c1755h3, c0372q2, n7);
            if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i6))) {
                AbstractC0703a.l(i6, c0372q2, i6, c1755h4);
            }
            C0346d.Y(c1755h5, c0372q2, d6);
            C1159d c1159d = this.f10833u;
            O1.b(this.f10832t, null, c1159d.f12771d, E3.a.V(32), null, M0.k.f5260q, null, E3.a.V(1), null, null, 0L, 0, false, 0, 0, null, null, c0372q2, 12782592, 0, 130898);
            O1.b(this.f10834v, null, c1159d.f12772e, E3.a.U(12.5d), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q2, 3072, 0, 131058);
            c0372q2.q(true);
            c0372q2.X(1544237083);
            Song song = this.f10826n;
            if (song != null) {
                Z.o d7 = androidx.compose.foundation.layout.d.d(lVar, 1.0f);
                v.Q a7 = v.P.a(AbstractC1564j.f15674a, fVar, c0372q2, 48);
                int i7 = c0372q2.f5679P;
                InterfaceC0365m0 n8 = c0372q2.n();
                Z.o d8 = Z.a.d(c0372q2, d7);
                if (!z6) {
                    C0346d.K();
                    throw null;
                }
                c0372q2.b0();
                if (c0372q2.f5678O) {
                    c1761n = c1761n2;
                    c0372q2.m(c1761n);
                } else {
                    c1761n = c1761n2;
                    c0372q2.k0();
                }
                C0346d.Y(c1755h2, c0372q2, a7);
                C0346d.Y(c1755h3, c0372q2, n8);
                if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i7))) {
                    c1755h = c1755h4;
                    AbstractC0703a.l(i7, c0372q2, i7, c1755h);
                } else {
                    c1755h = c1755h4;
                }
                C0346d.Y(c1755h5, c0372q2, d8);
                C1755h c1755h6 = c1755h;
                e3.d.y(song, 42, null, B.e.f338a, 200, c0372q2, 24624, 4);
                AbstractC1557c.b(c0372q2, androidx.compose.foundation.layout.d.n(lVar, 10));
                Z.o a8 = v.S.a(1.0f);
                C1575v a9 = AbstractC1573t.a(c1558d, Z.b.f7920z, c0372q2, 0);
                int i8 = c0372q2.f5679P;
                InterfaceC0365m0 n9 = c0372q2.n();
                Z.o d9 = Z.a.d(c0372q2, a8);
                if (!z6) {
                    C0346d.K();
                    throw null;
                }
                c0372q2.b0();
                if (c0372q2.f5678O) {
                    c0372q2.m(c1761n);
                } else {
                    c0372q2.k0();
                }
                C0346d.Y(c1755h2, c0372q2, a9);
                C0346d.Y(c1755h3, c0372q2, n9);
                if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i8))) {
                    AbstractC0703a.l(i8, c0372q2, i8, c1755h6);
                }
                C0346d.Y(c1755h5, c0372q2, d9);
                O1.b(song.getTitle(), null, c1159d.f12771d, E3.a.V(15), null, M0.k.f5264u, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q2, 199680, 3120, 120786);
                O1.b(song.getArtist(), null, c1159d.f12772e, E3.a.V(12), null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q2, 3072, 3120, 120818);
                c0372q = c0372q2;
                z4 = true;
                c0372q.q(true);
                c0372q.q(true);
                AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar, f5));
                z5 = false;
            } else {
                z4 = true;
                c0372q = c0372q2;
                z5 = false;
            }
            c0372q.q(z5);
            e4.l.c(this.f10827o, this.f10828p, this.f10829q, this.f10830r, this.f10831s, androidx.compose.foundation.layout.d.d(lVar, 1.0f), c0372q, 196608);
            c0372q.q(z4);
        }
        return o3.z.f13166a;
    }
}
