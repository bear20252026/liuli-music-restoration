/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】正在播放页：封面、歌词、喜欢/收藏、关闭
 * 【判断依据】界面文案 "歌词加载中…" "纯音乐 / 暂无歌词 · 点击查看歌词" "正在加载原图…"
 * 【重命名】m3.AbstractC1074d1 → m3.NowPlayingScreen（语义推断，非原始命名）
 */
package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.C0387y;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N3.InterfaceC0417w;
import a.AbstractC0474a;
import a4.ShareCardBuilder;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.liuli.music.data.AppSettings;
import com.liuli.music.data.Catalog;
import com.liuli.music.data.LyricLine;
import com.liuli.music.data.LyricState;
import com.liuli.music.data.ModelsKt;
import com.liuli.music.data.PlayerShortcut;
import com.liuli.music.data.Quality;
import com.liuli.music.data.Song;
import com.liuli.music.data.UiLayout;
import f1.AbstractC0703a;
import g0.C0743u;
import i3.ServiceLocator;
import j3.AbstractC0864k;
import j3.C0863j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import k3.C0911a;
import k3.UiActionDispatcher;
import k3.PlaylistDetailScreen;
import l3.DownloadedToastAction;
import m0.AbstractC1017F;
import m0.C1024d;
import m0.C1025e;
import m0.C1028h;
import m0.C1029i;
import m0.C1030j;
import m0.C1033m;
import m0.C1037q;
import m0.C1038r;
import m0.C1039s;
import n3.AppTheme;
import n3.C1159d;
import p.AbstractC1232A;
import p.AbstractC1244d;
import p.AbstractC1250g;
import p.C1242c;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import v.AbstractC1557c;
import v.AbstractC1569o;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: m3.d1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class NowPlayingScreen {

    /* renamed from: a, reason: collision with root package name */
    public static final List f12327a = AbstractC1307o.W(PlayerShortcut.SPEED, PlayerShortcut.VOLUME, PlayerShortcut.SLEEP, PlayerShortcut.EQUALIZER, PlayerShortcut.DESKTOP_LYRICS, PlayerShortcut.LYRIC_LOCK, PlayerShortcut.QUALITY, PlayerShortcut.STYLE, PlayerShortcut.COVER_HD, PlayerShortcut.SHARE);

    /** 播放器样式·封面卡片（PlayerStyle.CARD）：大封面卡片，暂停时轻微收缩；LYRIC 样式也回落到这里。证据：scale 动画键 "card"。 */
    public static final void a(Song song, boolean z4, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(-447540589);
        if ((i5 & 6) == 0) {
            i6 = ((i5 & 8) == 0 ? c0372q.g(song) : c0372q.i(song) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.h(z4) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            AbstractC1557c.a(androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f), Z.b.f7912r, false, V.f.b(-1855866883, new PlaylistDetailScreen(AbstractC1250g.b(z4 ? 1.0f : 0.86f, AbstractC1244d.q(0.55f, 200.0f, null, 4), "card", c0372q, 3120, 20), 9, song), c0372q), c0372q, 3126, 4);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1106o0(song, z4, i5, 0);
        }
    }

    /** 播放器样式·复古磁带（PlayerStyle.CASSETTE）：半透卡带外壳 + 双卷轴同步旋转。证据：动画键 "cass_scale"。 */
    public static final void b(Song song, boolean z4, C0372q c0372q, int i5) {
        int i6;
        long j5;
        float f5;
        c0372q.Z(-1951342943);
        if ((i5 & 6) == 0) {
            i6 = ((i5 & 8) == 0 ? c0372q.g(song) : c0372q.i(song) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.h(z4) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            C1242c x4 = x(6500, ((i6 >> 3) & 14) | 48, c0372q, z4);
            N.U0 b5 = AbstractC1250g.b(z4 ? 1.0f : 0.96f, AbstractC1244d.q(0.65f, 240.0f, null, 4), "cass_scale", c0372q, 3120, 20);
            long d5 = g0.L.d(c1159d.f12768a ? 3424526896L : 3976200191L);
            boolean z5 = c1159d.f12768a;
            if (z5) {
                j5 = C0743u.f9683c;
                f5 = 0.22f;
            } else {
                j5 = c1159d.f12769b;
                f5 = 0.28f;
            }
            AbstractC1557c.a(androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f), Z.b.f7912r, false, V.f.b(-1682260213, new C1117s0(b5, d5, C0743u.c(f5, j5), g0.L.d(z5 ? 4287403176L : 4288587448L), c1159d, g0.L.d(z5 ? 3859484183L : 4279902252L), song, x4), c0372q), c0372q, 3126, 4);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1106o0(song, z4, i5, 4);
        }
    }

    /** 播放器样式·透明 CD 盒（PlayerStyle.CD_CASE）：亚克力盒 + 半露光盘流光。证据：与 a/b/p/q/u/v 同构，仅样式分支不同。 */
    public static final void c(Song song, boolean z4, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(734276084);
        if ((i5 & 6) == 0) {
            i6 = ((i5 & 8) == 0 ? c0372q.g(song) : c0372q.i(song) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.h(z4) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            AbstractC1557c.a(androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f), Z.b.f7912r, false, V.f.b(247405790, new C1120t0(z4, x(16000, ((i6 >> 3) & 14) | 48, c0372q, z4), (C1159d) c0372q.l(AppTheme.f12781b), song), c0372q), c0372q, 3126, 4);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1106o0(song, z4, i5, 6);
        }
    }

    /** 歌词行：按播放进度取当前行；加载中显示“歌词加载中…”，无歌词显示“纯音乐 / 暂无歌词 · 点击查看歌词”。 */
    public static final void d(final LyricState lyricState, final long j5, final B3.a aVar, C0372q c0372q, final int i5) {
        int i6;
        String text;
        c0372q.Z(1801908688);
        if ((i5 & 6) == 0) {
            i6 = ((i5 & 8) == 0 ? c0372q.g(lyricState) : c0372q.i(lyricState) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.f(j5) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(aVar) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            int indexAt = lyricState.indexAt(j5);
            if (lyricState.getLoading()) {
                text = "歌词加载中…";
            } else if (lyricState.getLines().isEmpty()) {
                text = "纯音乐 / 暂无歌词 · 点击查看歌词";
            } else if (indexAt < 0) {
                LyricLine lyricLine = (LyricLine) AbstractC1306n.n0(lyricState.getLines());
                if (lyricLine == null || (text = lyricLine.getText()) == null) {
                    text = "";
                }
            } else {
                text = lyricState.getLines().get(indexAt).getText();
            }
            String str = text;
            c0372q.X(-2084065390);
            Object N4 = c0372q.N();
            if (N4 == C0364m.f5651a) {
                N4 = new C1093k(24);
                c0372q.h0(N4);
            }
            c0372q.q(false);
            e3.g.a(str, null, (B3.c) N4, null, "line", null, V.f.b(-1436970010, new C1123u0(c1159d, aVar), c0372q), c0372q, 1597824, 42);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new B3.e() { // from class: m3.q0
                @Override // B3.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    NowPlayingScreen.d(LyricState.this, j5, aVar, (C0372q) obj, C0346d.c0(i5 | 1));
                    return o3.z.f13166a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(final com.liuli.music.data.LyricState r42, final long r43, final int r45, final boolean r46, final B3.c r47, final B3.a r48, boolean r49, final Z.o r50, N.C0372q r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 1419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.NowPlayingScreen.e(com.liuli.music.data.LyricState, long, int, boolean, B3.c, B3.a, boolean, Z.o, N.q, int, int):void");
    }

    /** 封面大图查看：原图地址为空时用内置古风封面（“内置高清古风封面”），点击进入查看/保存。 */
    public static final void f(Song song, B3.a aVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(-193488576);
        if ((i5 & 6) == 0) {
            i6 = ((i5 & 8) == 0 ? c0372q.g(song) : c0372q.i(song) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(aVar) ? 32 : 16;
        }
        int i7 = i6;
        if ((i7 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            k3.w0 w0Var = (k3.w0) c0372q.l(k3.x0.f10956a);
            Context context = (Context) c0372q.l(AndroidCompositionLocals_androidKt.f8490b);
            Object N4 = c0372q.N();
            Object obj = C0364m.f5651a;
            if (N4 == obj) {
                Object c0387y = new C0387y(C0346d.B(c0372q));
                c0372q.h0(c0387y);
                N4 = c0387y;
            }
            InterfaceC0417w interfaceC0417w = ((C0387y) N4).f5790n;
            Object key = song.getKey();
            Object coverUrl = song.getCoverUrl();
            c0372q.X(1417783745);
            boolean g5 = c0372q.g(key) | c0372q.g(coverUrl);
            Object N5 = c0372q.N();
            if (g5 || N5 == obj) {
                N5 = ModelsKt.originalCoverUrl(song.getCoverUrl());
                c0372q.h0(N5);
            }
            String str = (String) N5;
            c0372q.q(false);
            Object key2 = song.getKey();
            c0372q.X(1417786674);
            boolean g6 = c0372q.g(key2);
            Object N6 = c0372q.N();
            if (g6 || N6 == obj) {
                N6 = Integer.valueOf(Catalog.INSTANCE.fallbackCover(song.getKey()));
                c0372q.h0(N6);
            }
            int intValue = ((Number) N6).intValue();
            c0372q.q(false);
            c0372q.X(1417789041);
            boolean g7 = c0372q.g(str);
            Object N7 = c0372q.N();
            N.V v4 = N.V.f5595s;
            if (g7 || N7 == obj) {
                N7 = C0346d.Q(Boolean.valueOf(str != null), v4);
                c0372q.h0(N7);
            }
            InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) N7;
            c0372q.q(false);
            c0372q.X(1417791463);
            boolean g8 = c0372q.g(str);
            Object N8 = c0372q.N();
            if (g8 || N8 == obj) {
                N8 = C0346d.Q(Boolean.FALSE, v4);
                c0372q.h0(N8);
            }
            InterfaceC0341a0 interfaceC0341a02 = (InterfaceC0341a0) N8;
            c0372q.q(false);
            c0372q.X(1417793616);
            boolean g9 = c0372q.g(str);
            Object N9 = c0372q.N();
            if (g9 || N9 == obj) {
                N9 = C0346d.Q(str != null ? "正在加载原图…" : "内置高清古风封面", v4);
                c0372q.h0(N9);
            }
            InterfaceC0341a0 interfaceC0341a03 = (InterfaceC0341a0) N9;
            Object c5 = B1.s.c(1417796862, c0372q, false);
            if (c5 == obj) {
                c5 = C0346d.Q(Boolean.FALSE, v4);
                c0372q.h0(c5);
            }
            c0372q.q(false);
            m4.d.b(aVar, new W0.q(3), V.f.b(-959380969, new E0(aVar, c1159d, w0Var, song, str, context, interfaceC0341a0, interfaceC0341a03, interfaceC0341a02, intValue, (S3.c) interfaceC0417w, (InterfaceC0341a0) c5), c0372q), c0372q, ((i7 >> 3) & 14) | 432);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0911a(song, aVar, i5, 5);
        }
    }

    /** 播放控制区：上一首 / 播放暂停（"pp"）/ 下一首 / 进度 / 收藏 / 下载等按钮组。 */
    public static final void g(final boolean z4, final boolean z5, final B3.a aVar, C0372q c0372q, final int i5) {
        int i6;
        c0372q.Z(1898204141);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.h(z4) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.h(z5) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(aVar) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            float playerControlSizeDp = ((UiLayout) c0372q.l(AppTheme.f12782c)).getPlayerControlSizeDp();
            Z.l lVar = Z.l.f7932b;
            B.d dVar = B.e.f338a;
            long j5 = c1159d.f12769b;
            Z.o n5 = AbstractC0474a.n(android.support.v4.media.session.b.C(androidx.compose.foundation.layout.d.k(lVar, playerControlSizeDp), 16, dVar, j5, j5, 4), dVar);
            long j6 = c1159d.f12769b;
            Z.o F4 = e3.d.F(androidx.compose.foundation.a.a(n5, new g0.D(AbstractC1307o.W(new C0743u(j6), new C0743u(C0743u.c(0.7f, j6))), null, 0L, 9187343241974906880L, 0), null, 6), true, aVar);
            InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7912r, false);
            int i7 = c0372q.f5679P;
            InterfaceC0365m0 n6 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, F4);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C0346d.Y(C1756i.f17174e, c0372q, e5);
            C0346d.Y(C1756i.f17173d, c0372q, n6);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            Boolean valueOf = Boolean.valueOf(z4);
            c0372q.X(1186798503);
            Object N4 = c0372q.N();
            if (N4 == C0364m.f5651a) {
                N4 = new C1093k(20);
                c0372q.h0(N4);
            }
            c0372q.q(false);
            e3.g.a(valueOf, null, (B3.c) N4, null, "pp", null, V.f.b(-306375690, new F0(playerControlSizeDp), c0372q), c0372q, (i6 & 14) | 1597824, 42);
            c0372q.X(1186806893);
            if (z5) {
                K.V0.b(androidx.compose.foundation.layout.d.k(lVar, playerControlSizeDp), C0743u.c(0.7f, C0743u.f9683c), 2, 0L, 0, c0372q, 432);
            }
            c0372q.q(false);
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new B3.e() { // from class: m3.j0
                @Override // B3.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int c02 = C0346d.c0(i5 | 1);
                    NowPlayingScreen.g(z4, z5, aVar, (C0372q) obj, c02);
                    return o3.z.f13166a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x0406, code lost:
    
        if (C3.l.a(r82.N(), java.lang.Integer.valueOf(r2)) == false) goto L100;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(B3.a r81, N.C0372q r82, int r83) {
        /*
            Method dump skipped, instructions count: 2435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.NowPlayingScreen.h(B3.a, N.q, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x03da, code lost:
    
        if (C3.l.a(r104.N(), java.lang.Integer.valueOf(r4)) == false) goto L87;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(com.liuli.music.data.UiLayout r78, java.util.List r79, N.InterfaceC0341a0 r80, N.InterfaceC0341a0 r81, k3.w0 r82, N.InterfaceC0341a0 r83, boolean r84, boolean r85, boolean r86, com.liuli.music.data.Quality r87, com.liuli.music.data.Song r88, N.InterfaceC0341a0 r89, N.InterfaceC0341a0 r90, N.InterfaceC0341a0 r91, N.InterfaceC0341a0 r92, N.InterfaceC0341a0 r93, android.content.Context r94, n3.C1159d r95, N.InterfaceC0341a0 r96, N.InterfaceC0341a0 r97, N.InterfaceC0341a0 r98, N.InterfaceC0341a0 r99, N.InterfaceC0341a0 r100, com.liuli.music.data.Quality r101, N.InterfaceC0341a0 r102, Z.o r103, N.C0372q r104) {
        /*
            Method dump skipped, instructions count: 2759
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.NowPlayingScreen.i(com.liuli.music.data.UiLayout, java.util.List, N.a0, N.a0, k3.w0, N.a0, boolean, boolean, boolean, com.liuli.music.data.Quality, com.liuli.music.data.Song, N.a0, N.a0, N.a0, N.a0, N.a0, android.content.Context, n3.d, N.a0, N.a0, N.a0, N.a0, N.a0, com.liuli.music.data.Quality, N.a0, Z.o, N.q):void");
    }

    public static final long j(N.U0 u02) {
        return ((Number) u02.getValue()).longValue();
    }

    public static final boolean k(InterfaceC0341a0 interfaceC0341a0) {
        return ((Boolean) interfaceC0341a0.getValue()).booleanValue();
    }

    public static final boolean l(InterfaceC0341a0 interfaceC0341a0) {
        return ((Boolean) interfaceC0341a0.getValue()).booleanValue();
    }

    public static final boolean m(N.U0 u02) {
        return ((Boolean) u02.getValue()).booleanValue();
    }

    /** 快捷栏条目工厂：按 PlayerShortcut 生成一行（图标、标题、副标题、是否高亮、点击动作）。 */
    public static final C1077e1 n(boolean z4, boolean z5, boolean z6, Quality quality, Song song, InterfaceC0341a0 interfaceC0341a0, k3.w0 w0Var, InterfaceC0341a0 interfaceC0341a02, InterfaceC0341a0 interfaceC0341a03, InterfaceC0341a0 interfaceC0341a04, InterfaceC0341a0 interfaceC0341a05, InterfaceC0341a0 interfaceC0341a06, Context context, PlayerShortcut playerShortcut) {
        String str;
        C1077e1 c1077e1;
        boolean z7;
        boolean z8;
        String str2;
        C1025e c1025e;
        str = "关闭";
        switch (AbstractC1065a1.f12275a[playerShortcut.ordinal()]) {
            case 1:
                return new C1077e1(playerShortcut, z4 ? m4.d.E() : android.support.v4.media.session.b.u(), z4 ? "已喜欢" : "喜欢", "喜欢", z4 ? "已收藏" : "点击收藏", z4, true, (B3.a) new l3.K(song, 1));
            case 2:
                c1077e1 = new C1077e1(playerShortcut, z5 ? android.support.v4.media.session.b.s() : m4.d.D(), z5 ? "已下载" : "下载", "本地下载", z5 ? "已下载" : ((AppSettings) interfaceC0341a0.getValue()).getDownloadQuality().getLabel(), z5, new DownloadedToastAction(1, w0Var, song, z5), 64);
                break;
            case 3:
                return new C1077e1(playerShortcut, AbstractC0474a.B(), "收藏", "收藏歌单", "加入歌单", false, (B3.a) new l3.L(w0Var, song, 2), 96);
            case 4:
                return new C1077e1(playerShortcut, J2.a.f0(), z6 ? "封面" : "歌词", "歌词/封面", z6 ? "切回封面" : "查看歌词", z6, new DownloadedToastAction(z6, interfaceC0341a02, interfaceC0341a03), 64);
            case AbstractC1557c.f15657f /* 5 */:
                String h5 = B1.s.h(K3.o.O0(K3.o.O0(String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(((Number) interfaceC0341a04.getValue()).floatValue())}, 1)), '0'), '.'), "x");
                C1025e c1025e2 = m4.l.f12697k;
                if (c1025e2 == null) {
                    C1024d c1024d = new C1024d("Rounded.Speed", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i5 = AbstractC1017F.f11676a;
                    long j5 = C0743u.f9682b;
                    g0.U u4 = new g0.U(j5);
                    L1.c b5 = B1.s.b(19.46f, 10.0f);
                    b5.h(1.0f, 1.0f, -0.07f, 1.0f, false);
                    b5.h(7.55f, 7.55f, 0.52f, 1.81f, true);
                    b5.h(8.0f, 8.0f, -0.69f, 4.73f, true);
                    b5.h(1.0f, 1.0f, -0.89f, 0.53f, true);
                    b5.n(5.68f);
                    b5.h(1.0f, 1.0f, -0.89f, -0.54f, true);
                    ArrayList arrayList = b5.f4874n;
                    arrayList.add(new C1028h(8.0f, 8.0f, 0.0f, false, true, 13.0f, 6.06f));
                    b5.h(7.69f, 7.69f, 2.11f, 0.56f, true);
                    b5.h(1.0f, 1.0f, 1.0f, -0.07f, false);
                    b5.h(1.0f, 1.0f, -0.17f, -1.76f, false);
                    arrayList.add(new C1028h(10.0f, 10.0f, 0.0f, false, false, 3.35f, 19.0f));
                    b5.h(2.0f, 2.0f, 1.72f, 1.0f, false);
                    b5.o(13.85f);
                    b5.h(2.0f, 2.0f, 1.74f, -1.0f, false);
                    b5.h(10.0f, 10.0f, 0.55f, -8.89f, false);
                    b5.h(1.0f, 1.0f, -1.75f, -0.11f, false);
                    b5.j();
                    C1024d.a(c1024d, arrayList, u4);
                    g0.U u5 = new g0.U(j5);
                    ArrayList arrayList2 = new ArrayList(32);
                    arrayList2.add(new C1033m(10.59f, 12.59f));
                    arrayList2.add(new C1037q(2.0f, 2.0f, 0.0f, false, false, 2.83f, 2.83f));
                    arrayList2.add(new m0.t(5.66f, -8.49f));
                    arrayList2.add(C1029i.f11780c);
                    C1024d.a(c1024d, arrayList2, u5);
                    c1025e2 = c1024d.b();
                    m4.l.f12697k = c1025e2;
                }
                String str3 = ((Number) interfaceC0341a04.getValue()).floatValue() == 1.0f ? "倍速" : h5;
                if (((Number) interfaceC0341a04.getValue()).floatValue() == 1.0f) {
                    z8 = true;
                    z7 = true;
                } else {
                    z7 = false;
                    z8 = true;
                }
                c1077e1 = new C1077e1(playerShortcut, c1025e2, str3, "倍速", h5, z8 ^ z7, new UiActionDispatcher(28, w0Var), 64);
                break;
            case AbstractC1557c.f15655d /* 6 */:
                return new C1077e1(playerShortcut, m4.l.D(), "音量", "音量", "系统媒体", false, (B3.a) new UiActionDispatcher(29, w0Var), 96);
            case 7:
                Long l5 = (Long) interfaceC0341a05.getValue();
                if (l5 != null) {
                    long longValue = l5.longValue();
                    str2 = String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(longValue / 60000), Long.valueOf((longValue / 1000) % 60)}, 2));
                } else {
                    str2 = null;
                }
                C1025e c1025e3 = AbstractC0474a.f8043i;
                if (c1025e3 == null) {
                    C1024d c1024d2 = new C1024d("Rounded.Timer", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i6 = AbstractC1017F.f11676a;
                    long j6 = C0743u.f9682b;
                    g0.U u6 = new g0.U(j6);
                    ArrayList arrayList3 = new ArrayList(32);
                    arrayList3.add(new C1033m(10.0f, 3.0f));
                    arrayList3.add(new C1039s(4.0f));
                    arrayList3.add(new C1038r(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f));
                    arrayList3.add(new C1038r(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f));
                    arrayList3.add(new C1039s(-4.0f));
                    arrayList3.add(new C1030j(9.45f, 1.0f, 9.0f, 1.45f, 9.0f, 2.0f));
                    arrayList3.add(new C1030j(9.0f, 2.55f, 9.45f, 3.0f, 10.0f, 3.0f));
                    arrayList3.add(C1029i.f11780c);
                    C1024d.a(c1024d2, arrayList3, u6);
                    g0.U u7 = new g0.U(j6);
                    L1.c cVar = new L1.c(3);
                    cVar.r(19.03f, 7.39f);
                    cVar.q(0.75f, -0.75f);
                    cVar.l(0.38f, -0.38f, 0.39f, -1.01f, 0.0f, -1.4f);
                    cVar.l(0.0f, 0.0f, -0.01f, -0.01f, -0.01f, -0.01f);
                    cVar.l(-0.39f, -0.39f, -1.01f, -0.38f, -1.4f, 0.0f);
                    cVar.q(-0.75f, 0.75f);
                    cVar.k(16.07f, 4.74f, 14.12f, 4.0f, 12.0f, 4.0f);
                    cVar.l(-4.8f, 0.0f, -8.88f, 3.96f, -9.0f, 8.76f);
                    cVar.k(2.87f, 17.84f, 6.94f, 22.0f, 12.0f, 22.0f);
                    cVar.l(4.98f, 0.0f, 9.0f, -4.03f, 9.0f, -9.0f);
                    cVar.k(21.0f, 10.88f, 20.26f, 8.93f, 19.03f, 7.39f);
                    cVar.j();
                    cVar.r(13.0f, 13.0f);
                    cVar.l(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                    cVar.t(-1.0f, -0.45f, -1.0f, -1.0f);
                    cVar.v(9.0f);
                    cVar.l(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                    cVar.t(1.0f, 0.45f, 1.0f, 1.0f);
                    cVar.v(13.0f);
                    cVar.j();
                    C1024d.a(c1024d2, cVar.f4874n, u7);
                    c1025e3 = c1024d2.b();
                    AbstractC0474a.f8043i = c1025e3;
                }
                String str4 = str2 == null ? "定时" : str2;
                if (str2 == null) {
                    str2 = "未开启";
                }
                c1077e1 = new C1077e1(playerShortcut, c1025e3, str4, "定时关闭", str2, ((Long) interfaceC0341a05.getValue()) != null, new AboutSettingsSection(0, w0Var), 64);
                break;
            case 8:
                C1025e z9 = q0.c.z();
                if (((AppSettings) interfaceC0341a0.getValue()).getEqEnabled()) {
                    List list = AbstractC0864k.f10446a;
                    C0863j a5 = AbstractC0864k.a(((AppSettings) interfaceC0341a0.getValue()).getEqPreset());
                    if (a5 == null || (str = a5.f10441b) == null) {
                        str = "自定义";
                    }
                }
                return new C1077e1(playerShortcut, z9, "均衡器", "均衡器", str, ((AppSettings) interfaceC0341a0.getValue()).getEqEnabled(), new AboutSettingsSection(1, w0Var), 64);
            case AbstractC1557c.f15654c /* 9 */:
                return new C1077e1(playerShortcut, J2.a.f0(), "桌面歌词", "桌面歌词", ((AppSettings) interfaceC0341a0.getValue()).getDesktopLyrics() ? "已开启" : "关闭", ((AppSettings) interfaceC0341a0.getValue()).getDesktopLyrics(), new AboutSettingsSection(2, w0Var), 64);
            case AbstractC1557c.f15656e /* 10 */:
                if (((AppSettings) interfaceC0341a0.getValue()).getDesktopLyricsLocked()) {
                    c1025e = E3.a.f2025f;
                    if (c1025e == null) {
                        C1024d c1024d3 = new C1024d("Rounded.Lock", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i7 = AbstractC1017F.f11676a;
                        g0.U u8 = new g0.U(C0743u.f9682b);
                        L1.c cVar2 = new L1.c(3);
                        cVar2.r(18.0f, 8.0f);
                        cVar2.o(-1.0f);
                        cVar2.p(17.0f, 6.0f);
                        cVar2.l(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
                        cVar2.s(7.0f, 3.24f, 7.0f, 6.0f);
                        cVar2.w(2.0f);
                        cVar2.p(6.0f, 8.0f);
                        cVar2.l(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        cVar2.w(10.0f);
                        cVar2.l(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        cVar2.o(12.0f);
                        cVar2.l(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        cVar2.p(20.0f, 10.0f);
                        cVar2.l(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        cVar2.j();
                        cVar2.r(12.0f, 17.0f);
                        cVar2.l(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
                        cVar2.t(0.9f, -2.0f, 2.0f, -2.0f);
                        cVar2.t(2.0f, 0.9f, 2.0f, 2.0f);
                        cVar2.t(-0.9f, 2.0f, -2.0f, 2.0f);
                        cVar2.j();
                        cVar2.r(9.0f, 8.0f);
                        cVar2.p(9.0f, 6.0f);
                        cVar2.l(0.0f, -1.66f, 1.34f, -3.0f, 3.0f, -3.0f);
                        cVar2.t(3.0f, 1.34f, 3.0f, 3.0f);
                        cVar2.w(2.0f);
                        cVar2.p(9.0f, 8.0f);
                        cVar2.j();
                        C1024d.a(c1024d3, cVar2.f4874n, u8);
                        c1025e = c1024d3.b();
                        E3.a.f2025f = c1025e;
                    }
                } else {
                    c1025e = J2.a.f3371f;
                    if (c1025e == null) {
                        C1024d c1024d4 = new C1024d("Rounded.LockOpen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i8 = AbstractC1017F.f11676a;
                        g0.U u9 = new g0.U(C0743u.f9682b);
                        L1.c b6 = B1.s.b(12.0f, 13.0f);
                        b6.l(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        b6.t(0.9f, 2.0f, 2.0f, 2.0f);
                        b6.t(2.0f, -0.9f, 2.0f, -2.0f);
                        b6.t(-0.9f, -2.0f, -2.0f, -2.0f);
                        b6.j();
                        b6.r(18.0f, 8.0f);
                        b6.o(-1.0f);
                        b6.p(17.0f, 6.0f);
                        b6.l(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
                        b6.l(-2.28f, 0.0f, -4.27f, 1.54f, -4.84f, 3.75f);
                        b6.l(-0.14f, 0.54f, 0.18f, 1.08f, 0.72f, 1.22f);
                        b6.l(0.53f, 0.14f, 1.08f, -0.18f, 1.22f, -0.72f);
                        b6.k(9.44f, 3.93f, 10.63f, 3.0f, 12.0f, 3.0f);
                        b6.l(1.65f, 0.0f, 3.0f, 1.35f, 3.0f, 3.0f);
                        b6.w(2.0f);
                        b6.p(6.0f, 8.0f);
                        b6.l(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        b6.w(10.0f);
                        b6.l(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        b6.o(12.0f);
                        b6.l(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        b6.p(20.0f, 10.0f);
                        b6.l(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        b6.j();
                        b6.r(18.0f, 19.0f);
                        b6.l(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                        b6.p(7.0f, 20.0f);
                        b6.l(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        b6.w(-8.0f);
                        b6.l(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                        b6.o(10.0f);
                        b6.l(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        b6.w(8.0f);
                        b6.j();
                        C1024d.a(c1024d4, b6.f4874n, u9);
                        c1025e = c1024d4.b();
                        J2.a.f3371f = c1025e;
                    }
                }
                return new C1077e1(playerShortcut, c1025e, ((AppSettings) interfaceC0341a0.getValue()).getDesktopLyricsLocked() ? "已锁定" : "歌词锁", "歌词锁定", ((AppSettings) interfaceC0341a0.getValue()).getDesktopLyricsLocked() ? "已锁定" : "未锁定", ((AppSettings) interfaceC0341a0.getValue()).getDesktopLyricsLocked(), new C1078f(w0Var, interfaceC0341a0, 1), 64);
            case 11:
                return new C1077e1(playerShortcut, J2.a.d0(), "音质", "播放音质", quality.getLabel(), false, (B3.a) new UiActionDispatcher(26, w0Var), 96);
            case 12:
                return new C1077e1(playerShortcut, q0.c.A(), "样式", "播放器样式", ((AppSettings) interfaceC0341a0.getValue()).getPlayerStyle().getLabel(), false, (B3.a) new UiActionDispatcher(27, w0Var), 96);
            case 13:
                return new C1077e1(playerShortcut, AbstractC0474a.z(), "封面原图", "封面原图", "查看/保存", false, (B3.a) new l3.H(5, interfaceC0341a06), 96);
            case 14:
                C1025e c1025e4 = J2.a.f3373h;
                if (c1025e4 == null) {
                    C1024d c1024d5 = new C1024d("Rounded.Share", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i9 = AbstractC1017F.f11676a;
                    g0.U u10 = new g0.U(C0743u.f9682b);
                    L1.c b7 = B1.s.b(18.0f, 16.08f);
                    b7.l(-0.76f, 0.0f, -1.44f, 0.3f, -1.96f, 0.77f);
                    b7.p(8.91f, 12.7f);
                    b7.l(0.05f, -0.23f, 0.09f, -0.46f, 0.09f, -0.7f);
                    b7.t(-0.04f, -0.47f, -0.09f, -0.7f);
                    b7.q(7.05f, -4.11f);
                    b7.l(0.54f, 0.5f, 1.25f, 0.81f, 2.04f, 0.81f);
                    b7.l(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
                    b7.t(-1.34f, -3.0f, -3.0f, -3.0f);
                    b7.t(-3.0f, 1.34f, -3.0f, 3.0f);
                    b7.l(0.0f, 0.24f, 0.04f, 0.47f, 0.09f, 0.7f);
                    b7.p(8.04f, 9.81f);
                    b7.k(7.5f, 9.31f, 6.79f, 9.0f, 6.0f, 9.0f);
                    b7.l(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
                    b7.t(1.34f, 3.0f, 3.0f, 3.0f);
                    b7.l(0.79f, 0.0f, 1.5f, -0.31f, 2.04f, -0.81f);
                    b7.q(7.12f, 4.16f);
                    b7.l(-0.05f, 0.21f, -0.08f, 0.43f, -0.08f, 0.65f);
                    b7.l(0.0f, 1.61f, 1.31f, 2.92f, 2.92f, 2.92f);
                    b7.t(2.92f, -1.31f, 2.92f, -2.92f);
                    b7.t(-1.31f, -2.92f, -2.92f, -2.92f);
                    b7.j();
                    C1024d.a(c1024d5, b7.f4874n, u10);
                    c1025e4 = c1024d5.b();
                    J2.a.f3373h = c1025e4;
                }
                return new C1077e1(playerShortcut, c1025e4, "分享", "分享", "发给朋友", false, (B3.a) new ShareCardBuilder(song, 16, context), 96);
            default:
                throw new RuntimeException();
        }
        return c1077e1;
    }

    /** 快捷栏开关：已固定则移除，未固定且未满 4 项则加入，满 4 项提示“快捷栏最多固定 4 项，请先点一项取消”。 */
    public static final void o(k3.w0 w0Var, InterfaceC0341a0 interfaceC0341a0, final PlayerShortcut playerShortcut) {
        final List B02 = AbstractC1306n.B0(AbstractC1306n.j0(((AppSettings) interfaceC0341a0.getValue()).getPlayerShortcuts()), 4);
        if (B02.contains(playerShortcut)) {
            final int i5 = 0;
            ServiceLocator.i().update(new B3.c() { // from class: m3.k0
                @Override // B3.c
                public final Object invoke(Object obj) {
                    AppSettings copy;
                    AppSettings copy2;
                    AppSettings appSettings = (AppSettings) obj;
                    switch (i5) {
                        case 0:
                            C3.l.f(appSettings, "it");
                            copy = appSettings.copy((r60 & 1) != 0 ? appSettings.playQuality : null, (r60 & 2) != 0 ? appSettings.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings.lowDataMode : false, (r60 & 8) != 0 ? appSettings.fadeInOut : false, (r60 & 16) != 0 ? appSettings.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings.autoNextOnError : false, (r60 & 128) != 0 ? appSettings.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings.rememberSpeed : false, (r60 & 512) != 0 ? appSettings.speed : 0.0f, (r60 & 1024) != 0 ? appSettings.repeatMode : null, (r60 & 2048) != 0 ? appSettings.downloadQuality : null, (r60 & 4096) != 0 ? appSettings.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings.downloadLyric : false, (r60 & 16384) != 0 ? appSettings.showTranslation : false, (r60 & 32768) != 0 ? appSettings.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings.playerStyle : null, (r60 & 8388608) != 0 ? appSettings.themeMode : null, (r60 & 16777216) != 0 ? appSettings.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings.uiPreset : null, (r60 & 67108864) != 0 ? appSettings.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings.ui : null, (r60 & 268435456) != 0 ? appSettings.appIcon : null, (r60 & 536870912) != 0 ? appSettings.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings.eqGains : null, (r61 & 1) != 0 ? appSettings.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings.nickname : null, (r61 & 8) != 0 ? appSettings.signature : null, (r61 & 16) != 0 ? appSettings.avatarPath : null, (r61 & 32) != 0 ? appSettings.bannerIndex : 0, (r61 & 64) != 0 ? appSettings.searchSource : null, (r61 & 128) != 0 ? appSettings.searchHistory : null, (r61 & 256) != 0 ? appSettings.disabledSources : null, (r61 & 512) != 0 ? appSettings.playerShortcuts : AbstractC1306n.w0(B02, playerShortcut));
                            return copy;
                        default:
                            C3.l.f(appSettings, "it");
                            copy2 = appSettings.copy((r60 & 1) != 0 ? appSettings.playQuality : null, (r60 & 2) != 0 ? appSettings.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings.lowDataMode : false, (r60 & 8) != 0 ? appSettings.fadeInOut : false, (r60 & 16) != 0 ? appSettings.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings.autoNextOnError : false, (r60 & 128) != 0 ? appSettings.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings.rememberSpeed : false, (r60 & 512) != 0 ? appSettings.speed : 0.0f, (r60 & 1024) != 0 ? appSettings.repeatMode : null, (r60 & 2048) != 0 ? appSettings.downloadQuality : null, (r60 & 4096) != 0 ? appSettings.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings.downloadLyric : false, (r60 & 16384) != 0 ? appSettings.showTranslation : false, (r60 & 32768) != 0 ? appSettings.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings.playerStyle : null, (r60 & 8388608) != 0 ? appSettings.themeMode : null, (r60 & 16777216) != 0 ? appSettings.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings.uiPreset : null, (r60 & 67108864) != 0 ? appSettings.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings.ui : null, (r60 & 268435456) != 0 ? appSettings.appIcon : null, (r60 & 536870912) != 0 ? appSettings.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings.eqGains : null, (r61 & 1) != 0 ? appSettings.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings.nickname : null, (r61 & 8) != 0 ? appSettings.signature : null, (r61 & 16) != 0 ? appSettings.avatarPath : null, (r61 & 32) != 0 ? appSettings.bannerIndex : 0, (r61 & 64) != 0 ? appSettings.searchSource : null, (r61 & 128) != 0 ? appSettings.searchHistory : null, (r61 & 256) != 0 ? appSettings.disabledSources : null, (r61 & 512) != 0 ? appSettings.playerShortcuts : AbstractC1306n.y0(B02, playerShortcut));
                            return copy2;
                    }
                }
            });
        } else if (B02.size() >= 4) {
            w0Var.e("快捷栏最多固定 4 项，请先点一项取消");
        } else {
            final int i6 = 1;
            ServiceLocator.i().update(new B3.c() { // from class: m3.k0
                @Override // B3.c
                public final Object invoke(Object obj) {
                    AppSettings copy;
                    AppSettings copy2;
                    AppSettings appSettings = (AppSettings) obj;
                    switch (i6) {
                        case 0:
                            C3.l.f(appSettings, "it");
                            copy = appSettings.copy((r60 & 1) != 0 ? appSettings.playQuality : null, (r60 & 2) != 0 ? appSettings.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings.lowDataMode : false, (r60 & 8) != 0 ? appSettings.fadeInOut : false, (r60 & 16) != 0 ? appSettings.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings.autoNextOnError : false, (r60 & 128) != 0 ? appSettings.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings.rememberSpeed : false, (r60 & 512) != 0 ? appSettings.speed : 0.0f, (r60 & 1024) != 0 ? appSettings.repeatMode : null, (r60 & 2048) != 0 ? appSettings.downloadQuality : null, (r60 & 4096) != 0 ? appSettings.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings.downloadLyric : false, (r60 & 16384) != 0 ? appSettings.showTranslation : false, (r60 & 32768) != 0 ? appSettings.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings.playerStyle : null, (r60 & 8388608) != 0 ? appSettings.themeMode : null, (r60 & 16777216) != 0 ? appSettings.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings.uiPreset : null, (r60 & 67108864) != 0 ? appSettings.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings.ui : null, (r60 & 268435456) != 0 ? appSettings.appIcon : null, (r60 & 536870912) != 0 ? appSettings.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings.eqGains : null, (r61 & 1) != 0 ? appSettings.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings.nickname : null, (r61 & 8) != 0 ? appSettings.signature : null, (r61 & 16) != 0 ? appSettings.avatarPath : null, (r61 & 32) != 0 ? appSettings.bannerIndex : 0, (r61 & 64) != 0 ? appSettings.searchSource : null, (r61 & 128) != 0 ? appSettings.searchHistory : null, (r61 & 256) != 0 ? appSettings.disabledSources : null, (r61 & 512) != 0 ? appSettings.playerShortcuts : AbstractC1306n.w0(B02, playerShortcut));
                            return copy;
                        default:
                            C3.l.f(appSettings, "it");
                            copy2 = appSettings.copy((r60 & 1) != 0 ? appSettings.playQuality : null, (r60 & 2) != 0 ? appSettings.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings.lowDataMode : false, (r60 & 8) != 0 ? appSettings.fadeInOut : false, (r60 & 16) != 0 ? appSettings.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings.autoNextOnError : false, (r60 & 128) != 0 ? appSettings.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings.rememberSpeed : false, (r60 & 512) != 0 ? appSettings.speed : 0.0f, (r60 & 1024) != 0 ? appSettings.repeatMode : null, (r60 & 2048) != 0 ? appSettings.downloadQuality : null, (r60 & 4096) != 0 ? appSettings.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings.downloadLyric : false, (r60 & 16384) != 0 ? appSettings.showTranslation : false, (r60 & 32768) != 0 ? appSettings.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings.playerStyle : null, (r60 & 8388608) != 0 ? appSettings.themeMode : null, (r60 & 16777216) != 0 ? appSettings.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings.uiPreset : null, (r60 & 67108864) != 0 ? appSettings.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings.ui : null, (r60 & 268435456) != 0 ? appSettings.appIcon : null, (r60 & 536870912) != 0 ? appSettings.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings.eqGains : null, (r61 & 1) != 0 ? appSettings.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings.nickname : null, (r61 & 8) != 0 ? appSettings.signature : null, (r61 & 16) != 0 ? appSettings.avatarPath : null, (r61 & 32) != 0 ? appSettings.bannerIndex : 0, (r61 & 64) != 0 ? appSettings.searchSource : null, (r61 & 128) != 0 ? appSettings.searchHistory : null, (r61 & 256) != 0 ? appSettings.disabledSources : null, (r61 & 512) != 0 ? appSettings.playerShortcuts : AbstractC1306n.y0(B02, playerShortcut));
                            return copy2;
                    }
                }
            });
        }
    }

    /** 播放器样式·极简画报（PlayerStyle.POSTER）：画廊留白相框 + 唱片信息铭牌。证据：动画键 "poster_s"。 */
    public static final void p(Song song, boolean z4, C0372q c0372q, int i5) {
        int i6;
        long j5;
        float f5;
        c0372q.Z(-2113375984);
        if ((i5 & 6) == 0) {
            i6 = ((i5 & 8) == 0 ? c0372q.g(song) : c0372q.i(song) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.h(z4) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            N.U0 b5 = AbstractC1250g.b(z4 ? 1.0f : 0.96f, AbstractC1244d.q(0.65f, 240.0f, null, 4), "poster_s", c0372q, 3120, 20);
            long d5 = g0.L.d(c1159d.f12768a ? 3894157355L : 4210883576L);
            if (c1159d.f12768a) {
                j5 = C0743u.f9683c;
                f5 = 0.16f;
            } else {
                j5 = C0743u.f9682b;
                f5 = 0.08f;
            }
            AbstractC1557c.a(androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f), Z.b.f7912r, false, V.f.b(1694721018, new T0(b5, d5, C0743u.c(f5, j5), song, z4, c1159d), c0372q), c0372q, 3126, 4);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1106o0(song, z4, i5, 2);
        }
    }

    /** 播放器样式·律动光环（PlayerStyle.PULSE）：圆形旋转封面 + 呼吸扩散光环。证据：动画键 "pulse" / "wave" / "breathe"。 */
    public static final void q(Song song, boolean z4, C0372q c0372q, int i5) {
        int i6;
        int i7;
        c0372q.Z(980450624);
        if ((i5 & 6) == 0) {
            i6 = ((i5 & 8) == 0 ? c0372q.g(song) : c0372q.i(song) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.h(z4) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
            i7 = i5;
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            C1242c x4 = x(30000, ((i6 >> 3) & 14) | 48, c0372q, z4);
            p.J p4 = AbstractC1244d.p("pulse", c0372q, 0);
            i7 = i5;
            AbstractC1557c.a(androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f), Z.b.f7912r, false, V.f.b(272008470, new T(AbstractC1244d.g(p4, 0.0f, 1.0f, AbstractC1244d.o(AbstractC1244d.r(2400, 0, AbstractC1232A.f13176b, 2), 0, 0L, 6), "wave", c0372q, 29112, 0), z4, c1159d, AbstractC1244d.g(p4, 0.97f, 1.03f, AbstractC1244d.o(AbstractC1244d.r(1600, 0, null, 6), 2, 0L, 4), "breathe", c0372q, 29112, 0), x4, song), c0372q), c0372q, 3126, 4);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1106o0(song, z4, i7, 5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0155, code lost:
    
        if (C3.l.a(r36.N(), java.lang.Integer.valueOf(r5)) == false) goto L64;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void r(m3.C1077e1 r32, boolean r33, Z.o r34, B3.a r35, N.C0372q r36, int r37) {
        /*
            Method dump skipped, instructions count: 778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.NowPlayingScreen.r(m3.e1, boolean, Z.o, B3.a, N.q, int):void");
    }

    /** 播放进度条：拖动中显示时间气泡，松手 seek。证据：seekBarHeightDp、时间格式化 "%d:%02d"。 */
    public static final void s(final float f5, final B3.c cVar, final B3.c cVar2, C0372q c0372q, final int i5) {
        int i6;
        c0372q.Z(213040014);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.d(f5) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(cVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(cVar2) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            float seekBarHeightDp = ((UiLayout) c0372q.l(AppTheme.f12782c)).getSeekBarHeightDp();
            c0372q.X(530178962);
            Object N4 = c0372q.N();
            Object obj = C0364m.f5651a;
            if (N4 == obj) {
                N4 = C0346d.Q(null, N.V.f5595s);
                c0372q.h0(N4);
            }
            InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) N4;
            c0372q.q(false);
            InterfaceC0341a0 U4 = C0346d.U(cVar2, c0372q);
            InterfaceC0341a0 U5 = C0346d.U(cVar, c0372q);
            Float f6 = (Float) interfaceC0341a0.getValue();
            float floatValue = f6 != null ? f6.floatValue() : f5;
            if (((Float) interfaceC0341a0.getValue()) != null) {
                seekBarHeightDp += 3;
            }
            float f7 = floatValue;
            N.U0 a5 = AbstractC1250g.a(seekBarHeightDp, null, "h", c0372q, 384, 10);
            Z.o f8 = androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f), 30);
            o3.z zVar = o3.z.f13166a;
            c0372q.X(530190353);
            boolean g5 = c0372q.g(U4);
            Object N5 = c0372q.N();
            if (g5 || N5 == obj) {
                N5 = new W0(U4, null);
                c0372q.h0(N5);
            }
            c0372q.q(false);
            Z.o a6 = s0.v.a(f8, zVar, (B3.e) N5);
            c0372q.X(530194169);
            boolean g6 = c0372q.g(U4) | c0372q.g(U5);
            Object N6 = c0372q.N();
            if (g6 || N6 == obj) {
                N6 = new Y0(interfaceC0341a0, U4, U5, null);
                c0372q.h0(N6);
            }
            c0372q.q(false);
            AbstractC1557c.a(s0.v.a(a6, zVar, (B3.e) N6), Z.b.f7911q, false, V.f.b(1228050936, new Z0(c1159d, f7, a5, interfaceC0341a0), c0372q), c0372q, 3120, 4);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new B3.e() { // from class: m3.l0
                @Override // B3.e
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    int c02 = C0346d.c0(i5 | 1);
                    NowPlayingScreen.s(f5, cVar, cVar2, (C0372q) obj2, c02);
                    return o3.z.f13166a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x02dd, code lost:
    
        if (C3.l.a(r93.N(), java.lang.Integer.valueOf(r10)) == false) goto L114;
     */
    /* JADX WARN: Removed duplicated region for block: B:153:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0a3e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x06e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    /** 快捷栏横向列表：渲染若干 ShortcutRow（图标 + 标题 + 副标题 + 开关态）。 */
    public static final void t(java.util.List r87, boolean r88, B3.a r89, B3.a r90, final B3.c r91, B3.c r92, N.C0372q r93, int r94) {
        /*
            Method dump skipped, instructions count: 2765
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.NowPlayingScreen.t(java.util.List, boolean, B3.a, B3.a, B3.c, B3.c, N.q, int):void");
    }

    /** 播放器样式·黑胶唱片（PlayerStyle.VINYL）：唱针 + 旋转黑胶。证据：动画键 "arm"。 */
    public static final void u(Song song, boolean z4, C0372q c0372q, int i5) {
        int i6;
        int i7;
        c0372q.Z(826355669);
        if ((i5 & 6) == 0) {
            i6 = ((i5 & 8) == 0 ? c0372q.g(song) : c0372q.i(song) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.h(z4) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
            i7 = i5;
        } else {
            C1242c x4 = x(22000, ((i6 >> 3) & 14) | 48, c0372q, z4);
            N.U0 b5 = AbstractC1250g.b(z4 ? 0.0f : -26.0f, AbstractC1244d.q(0.6f, 120.0f, null, 4), "arm", c0372q, 3120, 20);
            Z.o d5 = androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f);
            Z.g gVar = Z.b.f7909o;
            V.a b6 = V.f.b(117913515, new k3.a0(b5, x4, song, 6, false), c0372q);
            i7 = i5;
            AbstractC1557c.a(d5, gVar, false, b6, c0372q, 3126, 4);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1106o0(song, z4, i7, 3);
        }
    }

    /** 播放器样式·律动频谱（PlayerStyle.WAVEFORM）：柔和封面卡 + 实时跳动均衡音浪。证据：动画键 "wave_eq" / "wave_phase" / "wave_energy"。 */
    public static final void v(Song song, boolean z4, C0372q c0372q, int i5) {
        int i6;
        int i7;
        c0372q.Z(-1788424320);
        if ((i5 & 6) == 0) {
            i6 = ((i5 & 8) == 0 ? c0372q.g(song) : c0372q.i(song) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.h(z4) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
            i7 = i5;
        } else {
            i7 = i5;
            AbstractC1557c.a(androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f), Z.b.f7912r, false, V.f.b(-1519341590, new k3.b0((C1159d) c0372q.l(AppTheme.f12781b), AbstractC1244d.g(AbstractC1244d.p("wave_eq", c0372q, 0), 0.0f, 6.2831855f, AbstractC1244d.o(AbstractC1244d.r(2200, 0, AbstractC1232A.f13176b, 2), 0, 0L, 6), "wave_phase", c0372q, 28728, 0), AbstractC1250g.b(z4 ? 1.0f : 0.14f, AbstractC1244d.r(360, 0, null, 6), "wave_energy", c0372q, 3120, 20), z4, song), c0372q), c0372q, 3126, 4);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1106o0(song, z4, i7, 1);
        }
    }

    public static final boolean w(InterfaceC0341a0 interfaceC0341a0) {
        return ((Boolean) interfaceC0341a0.getValue()).booleanValue();
    }

    /** 图标规格缓存：按尺寸/主题返回图标绘制参数（圆角、线宽等）。 */
    public static final C1242c x(int i5, int i6, C0372q c0372q, boolean z4) {
        c0372q.X(1716840835);
        c0372q.X(410049180);
        Object N4 = c0372q.N();
        Object obj = C0364m.f5651a;
        if (N4 == obj) {
            N4 = AbstractC1244d.a(0.0f);
            c0372q.h0(N4);
        }
        C1242c c1242c = (C1242c) N4;
        c0372q.q(false);
        Boolean valueOf = Boolean.valueOf(z4);
        c0372q.X(410051072);
        boolean z5 = true;
        boolean i7 = ((((i6 & 14) ^ 6) > 4 && c0372q.h(z4)) || (i6 & 6) == 4) | c0372q.i(c1242c);
        if ((((i6 & 112) ^ 48) <= 32 || !c0372q.e(i5)) && (i6 & 48) != 32) {
            z5 = false;
        }
        boolean z6 = i7 | z5;
        Object N5 = c0372q.N();
        if (z6 || N5 == obj) {
            N5 = new C1068b1(z4, c1242c, i5, null);
            c0372q.h0(N5);
        }
        c0372q.q(false);
        C0346d.e((B3.e) N5, c0372q, valueOf);
        c0372q.q(false);
        return c1242c;
    }
}
