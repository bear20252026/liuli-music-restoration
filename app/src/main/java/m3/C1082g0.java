/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】歌单列表区块（共 N 首；汽水提示）
 * 【判断依据】界面文案 "共 " " 首" "汽水音乐没有公开播放接口：歌曲会在播放 / 下载时自动匹配到其它平台的同名歌曲。"
 * 【原始类名】m3.C1082g0
 */
package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import a.AbstractC0474a;
import com.liuli.music.data.ImportedPlaylist;
import com.liuli.music.data.Song;
import com.liuli.music.data.Source;
import e4.PlaylistImportScreen;
import f1.AbstractC0703a;
import g0.C0743u;
import n3.C1159d;
import p3.AbstractC1306n;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1573t;
import v.C1556b;
import v.C1558d;
import v.C1575v;
import w.C1597d;
import y0.C1755h;
import y0.C1756i;
import y0.InterfaceC1757j;

/* renamed from: m3.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1082g0 implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12381n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ ImportedPlaylist f12382o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1159d f12383p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12384q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12385r;

    public /* synthetic */ C1082g0(ImportedPlaylist importedPlaylist, C1159d c1159d, k3.w0 w0Var, InterfaceC0341a0 interfaceC0341a0, int i5) {
        this.f12381n = i5;
        this.f12382o = importedPlaylist;
        this.f12383p = c1159d;
        this.f12384q = w0Var;
        this.f12385r = interfaceC0341a0;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C1755h c1755h;
        Throwable th;
        switch (this.f12381n) {
            case 0:
                C0372q c0372q = (C0372q) obj2;
                int intValue = ((Number) obj3).intValue();
                C3.l.f((v.r) obj, "$this$GlassBox");
                if ((intValue & 17) == 16 && c0372q.D()) {
                    c0372q.S();
                } else {
                    Z.l lVar = Z.l.f7932b;
                    float f5 = 14;
                    Z.o j5 = androidx.compose.foundation.layout.a.j(lVar, f5);
                    C1558d c1558d = AbstractC1564j.f15676c;
                    Z.e eVar = Z.b.f7920z;
                    C1575v a5 = AbstractC1573t.a(c1558d, eVar, c0372q, 0);
                    int i5 = c0372q.f5679P;
                    InterfaceC0365m0 n5 = c0372q.n();
                    Z.o d5 = Z.a.d(c0372q, j5);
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
                    C1755h c1755h2 = C1756i.f17174e;
                    C0346d.Y(c1755h2, c0372q, a5);
                    C1755h c1755h3 = C1756i.f17173d;
                    C0346d.Y(c1755h3, c0372q, n5);
                    C1755h c1755h4 = C1756i.f17175f;
                    if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i5))) {
                        AbstractC0703a.l(i5, c0372q, i5, c1755h4);
                    }
                    C1755h c1755h5 = C1756i.f17172c;
                    C0346d.Y(c1755h5, c0372q, d5);
                    Z.f fVar = Z.b.f7918x;
                    C1556b c1556b = AbstractC1564j.f15674a;
                    v.Q a6 = v.P.a(c1556b, fVar, c0372q, 48);
                    int i6 = c0372q.f5679P;
                    InterfaceC0365m0 n6 = c0372q.n();
                    Z.o d6 = Z.a.d(c0372q, lVar);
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
                    C0346d.Y(c1755h2, c0372q, a6);
                    C0346d.Y(c1755h3, c0372q, n6);
                    if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                        AbstractC0703a.l(i6, c0372q, i6, c1755h4);
                    }
                    C0346d.Y(c1755h5, c0372q, d6);
                    ImportedPlaylist importedPlaylist = this.f12382o;
                    String coverUrl = importedPlaylist.getCoverUrl();
                    if (coverUrl == null) {
                        Song song = (Song) AbstractC1306n.n0(importedPlaylist.getSongs());
                        coverUrl = song != null ? song.getCoverUrl() : null;
                    }
                    e3.d.q(coverUrl, importedPlaylist.getName(), AbstractC0474a.n(androidx.compose.foundation.layout.d.k(lVar, 72), B.e.b(f5)), 0, null, c0372q, 0, 24);
                    AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.n(lVar, 12));
                    Z.o a7 = v.S.a(1.0f);
                    C1575v a8 = AbstractC1573t.a(c1558d, eVar, c0372q, 0);
                    int i7 = c0372q.f5679P;
                    InterfaceC0365m0 n7 = c0372q.n();
                    Z.o d7 = Z.a.d(c0372q, a7);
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
                    C0346d.Y(c1755h2, c0372q, a8);
                    C0346d.Y(c1755h3, c0372q, n7);
                    if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                        c1755h = c1755h4;
                        AbstractC0703a.l(i7, c0372q, i7, c1755h);
                    } else {
                        c1755h = c1755h4;
                    }
                    C0346d.Y(c1755h5, c0372q, d7);
                    v.Q a9 = v.P.a(c1556b, fVar, c0372q, 48);
                    int i8 = c0372q.f5679P;
                    InterfaceC0365m0 n8 = c0372q.n();
                    Z.o d8 = Z.a.d(c0372q, lVar);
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
                    C0346d.Y(c1755h2, c0372q, a9);
                    C0346d.Y(c1755h3, c0372q, n8);
                    if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                        AbstractC0703a.l(i8, c0372q, i8, c1755h);
                    }
                    C0346d.Y(c1755h5, c0372q, d8);
                    e3.d.z(importedPlaylist.getSource(), c0372q, 0);
                    String g5 = B1.s.g("共 ", importedPlaylist.getSongs().size(), " 首");
                    C1159d c1159d = this.f12383p;
                    C1755h c1755h6 = c1755h;
                    K.O1.b(g5, null, c1159d.f12772e, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3072, 0, 131058);
                    c0372q.q(true);
                    InterfaceC0341a0 interfaceC0341a0 = this.f12385r;
                    String str = (String) interfaceC0341a0.getValue();
                    K.K1 z5 = l3.w0.z(c0372q);
                    c0372q.X(-1161583600);
                    Object N4 = c0372q.N();
                    Object obj4 = C0364m.f5651a;
                    if (N4 == obj4) {
                        N4 = new l3.I(4, interfaceC0341a0);
                        c0372q.h0(N4);
                    }
                    c0372q.q(false);
                    K.I0.a(str, (B3.c) N4, null, false, false, null, F.f11976b, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, null, z5, c0372q, 1572912, 12582912, 0, 4063164);
                    c0372q.q(true);
                    c0372q.q(true);
                    c0372q.X(-1493576982);
                    if (importedPlaylist.getSource() == Source.QISHUI) {
                        th = null;
                        PlaylistImportScreen.k("汽水音乐没有公开播放接口：歌曲会在播放 / 下载时自动匹配到其它平台的同名歌曲。", null, c0372q, 6, 2);
                    } else {
                        th = null;
                    }
                    c0372q.q(false);
                    AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar, 10));
                    Z.o b5 = androidx.compose.foundation.a.b(AbstractC0474a.n(androidx.compose.foundation.layout.d.d(lVar, 1.0f), B.e.a()), c1159d.f12769b, g0.L.f9599a);
                    c0372q.X(-1493565438);
                    boolean i9 = c0372q.i(importedPlaylist);
                    Object obj5 = this.f12384q;
                    boolean i10 = i9 | c0372q.i(obj5);
                    Object N5 = c0372q.N();
                    if (i10 || N5 == obj4) {
                        N5 = new com.liuli.music.data.f(importedPlaylist, obj5, interfaceC0341a0, 8);
                        c0372q.h0(N5);
                    }
                    c0372q.q(false);
                    Z.o l5 = androidx.compose.foundation.layout.a.l(e3.d.F(b5, true, (B3.a) N5), 0.0f, 11, 1);
                    v.Q a10 = v.P.a(AbstractC1564j.f15678e, Z.b.f7917w, c0372q, 6);
                    int i11 = c0372q.f5679P;
                    InterfaceC0365m0 n9 = c0372q.n();
                    Z.o d9 = Z.a.d(c0372q, l5);
                    if (!z4) {
                        C0346d.K();
                        throw th;
                    }
                    c0372q.b0();
                    if (c0372q.f5678O) {
                        c0372q.m(aVar);
                    } else {
                        c0372q.k0();
                    }
                    C0346d.Y(c1755h2, c0372q, a10);
                    C0346d.Y(c1755h3, c0372q, n9);
                    if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i11))) {
                        AbstractC0703a.l(i11, c0372q, i11, c1755h6);
                    }
                    C0346d.Y(c1755h5, c0372q, d9);
                    K.O1.b("保存为我的收藏夹", null, C0743u.f9683c, E3.a.V(15), null, M0.k.f5263t, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 200070, 0, 131026);
                    c0372q.q(true);
                    c0372q.q(true);
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q2 = (C0372q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    Z.l lVar2 = Z.l.f7932b;
                    e3.d.i(androidx.compose.foundation.layout.d.d(lVar2, 1.0f), null, false, null, V.f.b(242685619, new C1082g0(this.f12382o, this.f12383p, this.f12384q, this.f12385r, 0), c0372q2), c0372q2, 24582, 14);
                    AbstractC1557c.b(c0372q2, androidx.compose.foundation.layout.d.f(lVar2, 8));
                }
                return o3.z.f13166a;
        }
    }
}
