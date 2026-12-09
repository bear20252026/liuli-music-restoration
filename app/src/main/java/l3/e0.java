/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】歌曲/歌单列表区块
 * 【判断依据】界面文案 " 首"
 * 【原始类名】l3.e0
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
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.liuli.music.data.DownloadedSong;
import com.liuli.music.data.LibraryRepo;
import com.liuli.music.data.Quality;
import com.liuli.music.data.Song;
import com.liuli.music.data.UserPlaylist;
import f1.AbstractC0703a;
import g0.C0743u;
import i3.ServiceLocator;
import java.util.List;
import java.util.Map;
import k3.C0935y;
import n3.C1159d;
import p3.AbstractC1306n;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1575v;
import w.C1597d;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class e0 extends C3.m implements B3.g {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f11227o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ List f11228p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1159d f11229q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f11230r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f11231s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f11232t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(List list, List list2, k3.w0 w0Var, B3.a aVar, C1159d c1159d) {
        super(4);
        this.f11228p = list;
        this.f11230r = list2;
        this.f11231s = w0Var;
        this.f11232t = aVar;
        this.f11229q = c1159d;
    }

    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        int i5;
        C1755h c1755h;
        boolean z4;
        C1755h c1755h2;
        C1755h c1755h3;
        C1159d c1159d;
        boolean z5;
        int i6;
        N.V v4;
        C1159d c1159d2;
        boolean z6;
        switch (this.f11227o) {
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
                    UserPlaylist userPlaylist = (UserPlaylist) this.f11228p.get(intValue);
                    c0372q.X(-659084779);
                    Z.l lVar = Z.l.f7932b;
                    Z.o d5 = androidx.compose.foundation.layout.d.d(lVar, 1.0f);
                    c0372q.X(1502760700);
                    boolean i7 = c0372q.i(userPlaylist);
                    List list = (List) this.f11230r;
                    boolean i8 = i7 | c0372q.i(list);
                    k3.w0 w0Var = (k3.w0) this.f11231s;
                    boolean i9 = i8 | c0372q.i(w0Var);
                    B3.a aVar = (B3.a) this.f11232t;
                    boolean g5 = i9 | c0372q.g(aVar);
                    Object N4 = c0372q.N();
                    if (g5 || N4 == C0364m.f5651a) {
                        N4 = new c0(userPlaylist, list, w0Var, aVar);
                        c0372q.h0(N4);
                    }
                    c0372q.q(false);
                    Z.o k5 = androidx.compose.foundation.layout.a.k(e3.d.F(d5, true, (B3.a) N4), 20, 8);
                    v.Q a5 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q, 48);
                    int i10 = c0372q.f5679P;
                    InterfaceC0365m0 n5 = c0372q.n();
                    Z.o d6 = Z.a.d(c0372q, k5);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n = C1756i.f17171b;
                    boolean z7 = c0372q.f5680a instanceof InterfaceC0348e;
                    if (!z7) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q.b0();
                    if (c0372q.f5678O) {
                        c0372q.m(c1761n);
                    } else {
                        c0372q.k0();
                    }
                    C1755h c1755h4 = C1756i.f17174e;
                    C0346d.Y(c1755h4, c0372q, a5);
                    C1755h c1755h5 = C1756i.f17173d;
                    C0346d.Y(c1755h5, c0372q, n5);
                    C1755h c1755h6 = C1756i.f17175f;
                    if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i10))) {
                        AbstractC0703a.l(i10, c0372q, i10, c1755h6);
                    }
                    C1755h c1755h7 = C1756i.f17172c;
                    C0346d.Y(c1755h7, c0372q, d6);
                    Song song = (Song) AbstractC1306n.n0(userPlaylist.getSongs());
                    C1159d c1159d3 = this.f11229q;
                    if (song != null) {
                        c0372q.X(82439860);
                        c1755h = c1755h6;
                        z4 = z7;
                        e3.d.y(song, 48, null, B.e.b(10), 0, c0372q, 48, 20);
                        c0372q.q(false);
                        c1159d = c1159d3;
                        c1755h2 = c1755h5;
                        c1755h3 = c1755h4;
                        z5 = true;
                    } else {
                        c1755h = c1755h6;
                        z4 = z7;
                        c0372q.X(82442668);
                        Z.o b5 = androidx.compose.foundation.a.b(AbstractC0474a.n(androidx.compose.foundation.layout.d.k(lVar, 48), B.e.b(10)), C0743u.c(0.3f, c1159d3.f12769b), g0.L.f9599a);
                        InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7912r, false);
                        int i11 = c0372q.f5679P;
                        InterfaceC0365m0 n6 = c0372q.n();
                        Z.o d7 = Z.a.d(c0372q, b5);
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
                        C0346d.Y(c1755h4, c0372q, e5);
                        C0346d.Y(c1755h5, c0372q, n6);
                        if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i11))) {
                            AbstractC0703a.l(i11, c0372q, i11, c1755h);
                        }
                        C0346d.Y(c1755h7, c0372q, d7);
                        c1755h2 = c1755h5;
                        c1755h3 = c1755h4;
                        c1159d = c1159d3;
                        K.L.a(C3.l.a(userPlaylist.getId(), LibraryRepo.LIKED_ID) ? m4.d.E() : android.support.v4.media.session.b.v(), null, null, C0743u.f9683c, c0372q, 3120, 4);
                        z5 = true;
                        c0372q.q(true);
                        c0372q.q(false);
                    }
                    AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.n(lVar, 14));
                    Z.o a6 = v.S.a(1.0f);
                    C1575v a7 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, 0);
                    int i12 = c0372q.f5679P;
                    InterfaceC0365m0 n7 = c0372q.n();
                    Z.o d8 = Z.a.d(c0372q, a6);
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
                    C0346d.Y(c1755h3, c0372q, a7);
                    C0346d.Y(c1755h2, c0372q, n7);
                    if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i12))) {
                        AbstractC0703a.l(i12, c0372q, i12, c1755h);
                    }
                    C0346d.Y(c1755h7, c0372q, d8);
                    C1159d c1159d4 = c1159d;
                    O1.b(userPlaylist.getName(), null, c1159d4.f12771d, E3.a.V(15), null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q, 3072, 3120, 120818);
                    O1.b(AbstractC0703a.e(userPlaylist.getSongs().size(), " 首"), null, c1159d4.f12773f, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3072, 0, 131058);
                    B1.s.q(c0372q, true, true, false);
                }
                return o3.z.f13166a;
            default:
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
                    Song song2 = (Song) this.f11228p.get(intValue3);
                    c0372q2.X(-311499014);
                    Z.l lVar2 = Z.l.f7932b;
                    Z.o d9 = androidx.compose.foundation.layout.d.d(lVar2, 1.0f);
                    c0372q2.X(405594261);
                    int i13 = (i6 & 112) ^ 48;
                    boolean z8 = (i13 > 32 && c0372q2.e(intValue3)) || (i6 & 48) == 32;
                    Object N5 = c0372q2.N();
                    N.V v5 = C0364m.f5651a;
                    if (z8 || N5 == v5) {
                        N5 = new n0(intValue3, 0);
                        c0372q2.h0(N5);
                    }
                    c0372q2.q(false);
                    float f5 = 8;
                    Z.o m2 = androidx.compose.foundation.layout.a.m(e3.d.F(d9, true, (B3.a) N5), 20, f5, f5, f5);
                    v.Q a8 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q2, 48);
                    int i14 = c0372q2.f5679P;
                    InterfaceC0365m0 n8 = c0372q2.n();
                    Z.o d10 = Z.a.d(c0372q2, m2);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n2 = C1756i.f17171b;
                    if (!(c0372q2.f5680a instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q2.b0();
                    if (c0372q2.f5678O) {
                        c0372q2.m(c1761n2);
                    } else {
                        c0372q2.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q2, a8);
                    C0346d.Y(C1756i.f17173d, c0372q2, n8);
                    C1755h c1755h8 = C1756i.f17175f;
                    if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i14))) {
                        AbstractC0703a.l(i14, c0372q2, i14, c1755h8);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q2, d10);
                    c0372q2.X(-348924257);
                    U0 u02 = (U0) this.f11230r;
                    int intValue5 = ((Number) u02.getValue()).intValue();
                    C1159d c1159d5 = this.f11229q;
                    if (intValue3 == intValue5) {
                        v4 = v5;
                        c1159d2 = c1159d5;
                        z6 = false;
                        e3.f.e(((Boolean) ((U0) this.f11231s).getValue()).booleanValue(), c1159d5.f12769b, null, c0372q2, 0);
                        AbstractC1557c.b(c0372q2, androidx.compose.foundation.layout.d.n(lVar2, 10));
                    } else {
                        v4 = v5;
                        c1159d2 = c1159d5;
                        z6 = false;
                    }
                    c0372q2.q(z6);
                    String title = song2.getTitle();
                    long j5 = intValue3 == ((Number) u02.getValue()).intValue() ? c1159d2.f12769b : c1159d2.f12771d;
                    long V4 = E3.a.V(14);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(("invalid weight 1.0; must be greater than zero").toString());
                    }
                    C1159d c1159d6 = c1159d2;
                    O1.b(title, new LayoutWeightElement(m4.d.n(1.0f, Float.MAX_VALUE), false), j5, V4, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q2, 3072, 3120, 120816);
                    O1.b(AbstractC0703a.h(" · ", song2.getArtist()), v.S.a(1.0f), c1159d6.f12773f, E3.a.V(12), null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q2, 3072, 3120, 120816);
                    Quality quality = (Quality) ((Map) ((U0) this.f11232t).getValue()).get(song2.getKey());
                    if (quality == null) {
                        DownloadedSong download = ServiceLocator.f().download(song2.getKey());
                        Quality quality2 = download != null ? download.getQuality() : null;
                        quality = quality2 == null ? ServiceLocator.h().m() : quality2;
                    }
                    e3.d.x(quality.getLabel(), c1159d6.f12769b, false, c0372q2, 0);
                    c0372q2.X(-348899274);
                    boolean z9 = (i13 > 32 && c0372q2.e(intValue3)) || (i6 & 48) == 32;
                    Object N6 = c0372q2.N();
                    if (z9 || N6 == v4) {
                        N6 = new n0(intValue3, 1);
                        c0372q2.h0(N6);
                    }
                    c0372q2.q(false);
                    K.P.c((B3.a) N6, androidx.compose.foundation.layout.d.k(lVar2, 32), false, null, null, V.f.b(-548919023, new C0935y(c1159d6, 8), c0372q2), c0372q2, 196656, 28);
                    c0372q2.q(true);
                    c0372q2.q(false);
                }
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(List list, C1159d c1159d, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, InterfaceC0341a0 interfaceC0341a03) {
        super(4);
        this.f11228p = list;
        this.f11229q = c1159d;
        this.f11230r = interfaceC0341a0;
        this.f11231s = interfaceC0341a02;
        this.f11232t = interfaceC0341a03;
    }
}
