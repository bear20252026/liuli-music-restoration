/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】导入歌单页（粘贴分享链接）
 * 【判断依据】界面文案 "导入歌单" "歌单页 → 分享 → 复制链接（163cn.tv 短链也可以）" "歌单页 → 分享 → 复制链接"
 * 【重命名】e4.AbstractC0691c → e4.PlaylistImportScreen（语义推断，非原始命名）
 */
package e4;

import B2.C0055t;
import C.C0074g;
import C.S;
import K.O1;
import K.v1;
import N.AbstractC0371p0;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.C0387y;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N.V;
import N3.AbstractC0419y;
import N3.LyricLineRenderer;
import a.AbstractC0474a;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import androidx.compose.foundation.layout.FillElement;
import com.liuli.music.data.ImportedPlaylist;
import com.liuli.music.data.Source;
import f0.C0700d;
import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import java.util.concurrent.Future;
import k1.AbstractC0877a;
import k3.MainScreen;
import k3.UiActionDispatcher;
import k3.PlaylistDetailScreen;
import k3.C0935y;
import k3.w0;
import k3.x0;
import l3.C0970l;
import m3.C1076e0;
import m3.C1088i0;
import m3.C1122u;
import n3.AppTheme;
import n3.C1159d;
import o.C1211y;
import p.InterfaceC1233B;
import p.z0;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import p3.C1305m;
import p3.C1314v;
import r.C1367a;
import r.C1371e;
import r.C1373g;
import r.C1374h;
import s.C1415b;
import s.C1416b0;
import s0.C1465B;
import s3.InterfaceC1488d;
import t2.C1508g;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1556b;
import v.C1575v;
import v.L;
import v.P;
import v.Q;
import v.Y;
import v.a0;
import w.C1602i;
import w0.InterfaceC1616J;
import x.C1683D;
import x.C1684E;
import x.C1693N;
import x.C1694O;
import x.C1695P;
import x.C1712m;
import x.InterfaceC1725z;
import y0.AbstractC1753f;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;
import y0.InterfaceC1759l;
import z.C1786i;
import z.C1787j;
import z.InterfaceC1778a;
import z0.AbstractC1819g0;
import z0.InterfaceC1811c0;

/* renamed from: e4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class PlaylistImportScreen {
    public static void A(EditorInfo editorInfo, CharSequence charSequence, int i5, int i6) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i5);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i6);
    }

    public static final void a(r.n nVar, B3.a aVar, Z.o oVar, C0055t c0055t, C0372q c0372q, int i5) {
        int i6;
        Z.o oVar2;
        c0372q.Z(645832757);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(nVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(aVar) ? 32 : 16;
        }
        int i7 = i6 | 384;
        if ((i5 & 3072) == 0) {
            i7 |= c0372q.i(c0055t) ? 2048 : 1024;
        }
        if ((i7 & 1171) == 1170 && c0372q.D()) {
            c0372q.S();
            oVar2 = oVar;
        } else {
            Z.l lVar = Z.l.f7932b;
            r.m mVar = (r.m) nVar.f14041a.getValue();
            if (!(mVar instanceof r.l)) {
                C0374r0 u4 = c0372q.u();
                if (u4 != null) {
                    u4.f5715d = new C1367a(nVar, aVar, lVar, c0055t, i5, 0);
                    return;
                }
                return;
            }
            boolean g5 = c0372q.g(mVar);
            Object N4 = c0372q.N();
            if (g5 || N4 == C0364m.f5651a) {
                N4 = new C1374h(m4.l.H(((r.l) mVar).f14040a));
                c0372q.h0(N4);
            }
            r.o.c((C1374h) N4, aVar, lVar, c0055t, c0372q, i7 & 8176);
            oVar2 = lVar;
        }
        C0374r0 u5 = c0372q.u();
        if (u5 != null) {
            u5.f5715d = new C1367a(nVar, aVar, oVar2, c0055t, i5, 1);
        }
    }

    public static final void b(r.n nVar, B3.a aVar, C0055t c0055t, Z.o oVar, boolean z4, V.a aVar2, C0372q c0372q, int i5) {
        int i6;
        Z.o oVar2;
        c0372q.Z(-84584070);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(nVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(aVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(c0055t) ? 256 : 128;
        }
        int i7 = i6 | 3072;
        if ((i5 & 24576) == 0) {
            i7 |= c0372q.h(z4) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i7 |= c0372q.i(aVar2) ? 131072 : 65536;
        }
        if ((74899 & i7) == 74898 && c0372q.D()) {
            c0372q.S();
            oVar2 = oVar;
        } else {
            Z.l lVar = Z.l.f7932b;
            Z.o a5 = z4 ? s0.v.a(lVar, C1373g.f14022a, new C1371e(nVar, null)) : lVar;
            InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, true);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, a5);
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
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                AbstractC0703a.l(i8, c0372q, i8, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            aVar2.invoke(c0372q, Integer.valueOf((i7 >> 15) & 14));
            a(nVar, aVar, null, c0055t, c0372q, (i7 & 126) | ((i7 << 3) & 7168));
            c0372q.q(true);
            oVar2 = lVar;
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new v1(nVar, aVar, c0055t, oVar2, z4, aVar2, i5);
        }
    }

    public static final void c(o3.j jVar, Z.o oVar, InterfaceC1233B interfaceC1233B, String str, V.a aVar, C0372q c0372q, int i5) {
        int i6;
        Z.o oVar2;
        c0372q.Z(-310686752);
        if ((i5 & 6) == 0) {
            i6 = ((i5 & 8) == 0 ? c0372q.g(jVar) : c0372q.i(jVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        int i7 = i6 | 48;
        if ((i5 & 384) == 0) {
            i7 |= c0372q.i(interfaceC1233B) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= c0372q.g(str) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i7 |= c0372q.i(aVar) ? 16384 : 8192;
        }
        if ((i7 & 9363) == 9362 && c0372q.D()) {
            c0372q.S();
            oVar2 = oVar;
        } else {
            Z.l lVar = Z.l.f7932b;
            d(z0.c(jVar, str, c0372q, (i7 & 14) | ((i7 >> 6) & 112)), lVar, interfaceC1233B, null, aVar, c0372q, i7 & 58352);
            oVar2 = lVar;
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1211y(jVar, oVar2, interfaceC1233B, str, aVar, i5, 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x01c3, code lost:
    
        r25 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01cd, code lost:
    
        if (((r1 & ((~r1) << 6)) & (-9187201950435737472L)) == 0) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01cf, code lost:
    
        r7 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(p.v0 r22, Z.o r23, p.InterfaceC1233B r24, B3.c r25, V.a r26, N.C0372q r27, int r28) {
        /*
            Method dump skipped, instructions count: 795
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.PlaylistImportScreen.d(p.v0, Z.o, p.B, B3.c, V.a, N.q, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(l0.AbstractC0944b r17, java.lang.String r18, Z.o r19, Z.c r20, w0.InterfaceC1642l r21, float r22, g0.C0735l r23, N.C0372q r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.PlaylistImportScreen.e(l0.b, java.lang.String, Z.o, Z.c, w0.l, float, g0.l, N.q, int, int):void");
    }

    public static final void f(String str, C0372q c0372q, int i5) {
        int i6;
        o3.z zVar;
        Throwable th;
        InterfaceC0341a0 interfaceC0341a0;
        InterfaceC1811c0 interfaceC1811c0;
        w0 w0Var;
        Object obj;
        C1159d c1159d;
        int i7;
        int i8;
        int i9;
        c0372q.Z(-1038715765);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(str) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i6 & 3) == 2 && c0372q.D()) {
            c0372q.S();
            i9 = i5;
            i8 = 1;
        } else {
            C1159d c1159d2 = (C1159d) c0372q.l(AppTheme.f12781b);
            w0 w0Var2 = (w0) c0372q.l(x0.f10956a);
            InterfaceC1811c0 interfaceC1811c02 = (InterfaceC1811c0) c0372q.l(AbstractC1819g0.f17533d);
            Object N4 = c0372q.N();
            Object obj2 = C0364m.f5651a;
            if (N4 == obj2) {
                Object c0387y = new C0387y(C0346d.B(c0372q));
                c0372q.h0(c0387y);
                N4 = c0387y;
            }
            Object obj3 = ((C0387y) N4).f5790n;
            Object[] objArr = new Object[0];
            c0372q.X(1194076610);
            int i10 = i6 & 14;
            boolean z4 = i10 == 4;
            Object N5 = c0372q.N();
            if (z4 || N5 == obj2) {
                N5 = new L2.j(8, str);
                c0372q.h0(N5);
            }
            c0372q.q(false);
            InterfaceC0341a0 interfaceC0341a02 = (InterfaceC0341a0) AbstractC0474a.E(objArr, null, (B3.a) N5, c0372q, 0, 6);
            c0372q.X(1194078245);
            Object N6 = c0372q.N();
            V v4 = V.f5595s;
            if (N6 == obj2) {
                N6 = C0346d.Q(Boolean.FALSE, v4);
                c0372q.h0(N6);
            }
            final InterfaceC0341a0 interfaceC0341a03 = (InterfaceC0341a0) N6;
            Object c5 = B1.s.c(1194079959, c0372q, false);
            if (c5 == obj2) {
                c5 = C0346d.Q(null, v4);
                c0372q.h0(c5);
            }
            final InterfaceC0341a0 interfaceC0341a04 = (InterfaceC0341a0) c5;
            Object c6 = B1.s.c(1194082189, c0372q, false);
            if (c6 == obj2) {
                c6 = C0346d.Q(null, v4);
                c0372q.h0(c6);
            }
            final InterfaceC0341a0 interfaceC0341a05 = (InterfaceC0341a0) c6;
            Object c7 = B1.s.c(1194084066, c0372q, false);
            if (c7 == obj2) {
                c7 = C0346d.Q("", v4);
                c0372q.h0(c7);
            }
            final InterfaceC0341a0 interfaceC0341a06 = (InterfaceC0341a0) c7;
            c0372q.q(false);
            o3.z zVar2 = o3.z.f13166a;
            c0372q.X(1194103532);
            boolean g5 = (i10 == 4) | c0372q.g(interfaceC0341a02) | c0372q.i(obj3);
            Object N7 = c0372q.N();
            if (g5 || N7 == obj2) {
                zVar = zVar2;
                th = null;
                interfaceC0341a0 = interfaceC0341a02;
                interfaceC1811c0 = interfaceC1811c02;
                w0Var = w0Var2;
                obj = obj2;
                c1159d = c1159d2;
                Object c1076e0 = new C1076e0(str, (S3.c) obj3, interfaceC0341a02, interfaceC0341a03, interfaceC0341a05, interfaceC0341a04, interfaceC0341a06, null);
                c0372q.h0(c1076e0);
                N7 = c1076e0;
            } else {
                zVar = zVar2;
                th = null;
                interfaceC0341a0 = interfaceC0341a02;
                interfaceC1811c0 = interfaceC1811c02;
                w0Var = w0Var2;
                obj = obj2;
                c1159d = c1159d2;
            }
            c0372q.q(false);
            C0346d.e((B3.e) N7, c0372q, zVar);
            Z.l lVar = Z.l.f7932b;
            FillElement fillElement = androidx.compose.foundation.layout.d.f8355c;
            WeakHashMap weakHashMap = Y.f15622v;
            Z.o a5 = a0.a(fillElement, C1556b.e(c0372q).f15628f);
            C1575v a6 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, 0);
            int i11 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, a5);
            InterfaceC1757j.f17178l.getClass();
            B3.a aVar = C1756i.f17171b;
            boolean z5 = c0372q.f5680a instanceof InterfaceC0348e;
            if (!z5) {
                C0346d.K();
                throw th;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C1755h c1755h = C1756i.f17174e;
            C0346d.Y(c1755h, c0372q, a6);
            C1755h c1755h2 = C1756i.f17173d;
            C0346d.Y(c1755h2, c0372q, n5);
            C1755h c1755h3 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i11))) {
                AbstractC0703a.l(i11, c0372q, i11, c1755h3);
            }
            C1755h c1755h4 = C1756i.f17172c;
            C0346d.Y(c1755h4, c0372q, d5);
            float f5 = 4;
            Z.o k5 = androidx.compose.foundation.layout.a.k(lVar, f5, f5);
            Q a7 = P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q, 48);
            int i12 = c0372q.f5679P;
            InterfaceC0365m0 n6 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q, k5);
            if (!z5) {
                C0346d.K();
                throw th;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q, a7);
            C0346d.Y(c1755h2, c0372q, n6);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i12))) {
                AbstractC0703a.l(i12, c0372q, i12, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d6);
            c0372q.X(1239595418);
            final w0 w0Var3 = w0Var;
            boolean i13 = c0372q.i(w0Var3);
            Object N8 = c0372q.N();
            Object obj4 = obj;
            if (i13 || N8 == obj4) {
                i7 = 24;
                N8 = new UiActionDispatcher(i7, w0Var3);
                c0372q.h0(N8);
            } else {
                i7 = 24;
            }
            c0372q.q(false);
            final C1159d c1159d3 = c1159d;
            K.P.c((B3.a) N8, null, false, null, null, V.f.b(-1874829132, new C0935y(c1159d3, 18), c0372q), c0372q, 196608, 30);
            i8 = 1;
            i9 = i5;
            O1.b("导入歌单", null, c1159d3.f12771d, E3.a.V(20), null, M0.k.f5264u, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 199686, 0, 131026);
            c0372q.q(true);
            float f6 = 16;
            L c8 = androidx.compose.foundation.layout.a.c(f6, 0.0f, f6, ((T0.e) c0372q.l(MainScreen.f10702a)).f7195n + 24, 2);
            c0372q.X(787453706);
            final InterfaceC0341a0 interfaceC0341a07 = interfaceC0341a0;
            final InterfaceC1811c0 interfaceC1811c03 = interfaceC1811c0;
            boolean g6 = c0372q.g(c1159d3) | c0372q.g(interfaceC0341a07) | c0372q.i(interfaceC1811c03) | c0372q.i(obj3) | c0372q.i(w0Var3);
            Object N9 = c0372q.N();
            if (g6 || N9 == obj4) {
                final S3.c cVar = (S3.c) obj3;
                N9 = new B3.c() { // from class: m3.c0
                    @Override // B3.c
                    public final Object invoke(Object obj5) {
                        C1602i c1602i = (C1602i) obj5;
                        C3.l.f(c1602i, "$this$LazyColumn");
                        S3.c cVar2 = (S3.c) cVar;
                        C1159d c1159d4 = C1159d.this;
                        InterfaceC0341a0 interfaceC0341a08 = interfaceC0341a07;
                        InterfaceC1811c0 interfaceC1811c04 = interfaceC1811c03;
                        InterfaceC0341a0 interfaceC0341a09 = interfaceC0341a03;
                        InterfaceC0341a0 interfaceC0341a010 = interfaceC0341a05;
                        InterfaceC0341a0 interfaceC0341a011 = interfaceC0341a04;
                        InterfaceC0341a0 interfaceC0341a012 = interfaceC0341a06;
                        C1602i.T(c1602i, "input", new V.a(-398020287, new C1079f0(c1159d4, interfaceC0341a08, interfaceC1811c04, cVar2, interfaceC0341a09, interfaceC0341a010, interfaceC0341a011, interfaceC0341a012, 1), true), 2);
                        C1602i.T(c1602i, "state", new V.a(-1374749910, new k3.a0(interfaceC0341a011, interfaceC0341a010, interfaceC0341a09, 5), true), 2);
                        ImportedPlaylist importedPlaylist = (ImportedPlaylist) interfaceC0341a011.getValue();
                        if (importedPlaylist != null) {
                            C1602i.T(c1602i, "preview", new V.a(-1481739236, new C1082g0(importedPlaylist, c1159d4, w0Var3, interfaceC0341a012, 1), true), 2);
                            List B02 = AbstractC1306n.B0(importedPlaylist.getSongs(), 100);
                            c1602i.U(B02.size(), new l3.o0(new LyricLineRenderer(10), B02, 1), new G.J(17, B02), new V.a(-1091073711, new l3.s0(B02, importedPlaylist, 2), true));
                            if (importedPlaylist.getSongs().size() > 100) {
                                C1602i.T(c1602i, "moreTip", new V.a(1134982199, new k3.W(1, importedPlaylist), true), 2);
                            }
                        }
                        return o3.z.f13166a;
                    }
                };
                c0372q.h0(N9);
            }
            c0372q.q(false);
            e3.g.f(null, null, c8, false, null, null, null, false, (B3.c) N9, c0372q, 0, 251);
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1122u(i9, i8, str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:154:0x0340, code lost:
    
        if (r12.g(r3) == false) goto L224;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0360 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x016a  */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.lang.Object, w.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(Z.o r41, w.x r42, v.L r43, boolean r44, boolean r45, s.Z r46, boolean r47, int r48, Z.e r49, v.InterfaceC1562h r50, Z.f r51, v.InterfaceC1560f r52, B3.c r53, N.C0372q r54, int r55, int r56, int r57) {
        /*
            Method dump skipped, instructions count: 1178
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.PlaylistImportScreen.g(Z.o, w.x, v.L, boolean, boolean, s.Z, boolean, int, Z.e, v.h, Z.f, v.f, B3.c, N.q, int, int, int):void");
    }

    public static final void h(V.a aVar, C0372q c0372q, int i5) {
        int i6;
        int i7 = 9;
        c0372q.Z(674185128);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(aVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i6 & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            AbstractC0371p0 abstractC0371p0 = W.k.f7548a;
            W.i iVar = (W.i) c0372q.l(abstractC0371p0);
            Object[] objArr = {iVar};
            C1694O c1694o = C1694O.f16559o;
            C1693N c1693n = new C1693N(iVar, 1);
            E.v vVar = W.m.f7549a;
            E.v vVar2 = new E.v(c1694o, 25, c1693n);
            boolean i8 = c0372q.i(iVar);
            Object N4 = c0372q.N();
            if (i8 || N4 == C0364m.f5651a) {
                N4 = new C1305m(i7, iVar);
                c0372q.h0(N4);
            }
            Object obj = (C1695P) AbstractC0474a.E(objArr, vVar2, (B3.a) N4, c0372q, 0, 4);
            C0346d.a(abstractC0371p0.a(obj), V.f.b(1863926504, new C2.l(obj, 14, aVar), c0372q), c0372q, 56);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new S(i5, i7, aVar);
        }
    }

    public static final long i(float f5, float f6) {
        return (Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32);
    }

    public static final void j(int i5, C0372q c0372q) {
        c0372q.Z(1979938813);
        if (i5 == 0 && c0372q.D()) {
            c0372q.S();
        } else {
            e3.d.i(androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f), null, false, null, V.f.b(-117480826, new PlaylistDetailScreen((C1159d) c0372q.l(AppTheme.f12781b), 8, AbstractC1307o.W(new o3.j(Source.NETEASE, "歌单页 → 分享 → 复制链接（163cn.tv 短链也可以）"), new o3.j(Source.QQ, "歌单页 → 分享 → 复制链接"), new o3.j(Source.KUGOU, "歌单页 → 分享 → 复制链接"), new o3.j(Source.KUWO, "歌单页 → 分享 → 复制链接"), new o3.j(Source.BILIBILI, "视频 / 多P 音乐合集页 → 分享 → 复制 BV 链接"), new o3.j(Source.FIVESING, "5sing 歌单页 → 复制链接"), new o3.j(Source.QIANQIAN, "千千音乐歌单页 → 复制链接"), new o3.j(Source.MIGU, "咪咕音乐歌单页 → 复制链接"), new o3.j(Source.QISHUI, "歌单页 → 分享 → 复制链接（播放时自动匹配其它平台）"))), c0372q), c0372q, 24582, 14);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0970l(i5, 15);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(final java.lang.String r32, g0.C0743u r33, N.C0372q r34, final int r35, final int r36) {
        /*
            r13 = r32
            r14 = r34
            r4 = r35
            r5 = r36
            r0 = 161593314(0x9a1b7e2, float:3.8932263E-33)
            r14.Z(r0)
            r0 = r4 & 6
            if (r0 != 0) goto L1d
            boolean r0 = r14.g(r13)
            if (r0 == 0) goto L1a
            r0 = 4
            goto L1b
        L1a:
            r0 = 2
        L1b:
            r0 = r0 | r4
            goto L1e
        L1d:
            r0 = r4
        L1e:
            r1 = r5 & 2
            if (r1 == 0) goto L27
            r0 = r0 | 48
        L24:
            r2 = r33
            goto L39
        L27:
            r2 = r4 & 48
            if (r2 != 0) goto L24
            r2 = r33
            boolean r3 = r14.g(r2)
            if (r3 == 0) goto L36
            r3 = 32
            goto L38
        L36:
            r3 = 16
        L38:
            r0 = r0 | r3
        L39:
            r3 = r0 & 19
            r6 = 18
            if (r3 != r6) goto L4a
            boolean r3 = r34.D()
            if (r3 != 0) goto L46
            goto L4a
        L46:
            r34.S()
            goto La3
        L4a:
            if (r1 == 0) goto L4e
            r1 = 0
            r2 = r1
        L4e:
            N.z r1 = n3.AppTheme.f12781b
            java.lang.Object r1 = r14.l(r1)
            n3.d r1 = (n3.C1159d) r1
            if (r2 == 0) goto L5d
            long r7 = r2.f9689a
        L5a:
            r25 = r7
            goto L60
        L5d:
            long r7 = r1.f12773f
            goto L5a
        L60:
            r1 = 12
            long r27 = E3.a.V(r1)
            long r29 = E3.a.V(r6)
            Z.l r1 = Z.l.f7932b
            r3 = 8
            float r3 = (float) r3
            r6 = 0
            r7 = 1
            Z.o r1 = androidx.compose.foundation.layout.a.l(r1, r6, r3, r7)
            r0 = r0 & 14
            r0 = r0 | 3120(0xc30, float:4.372E-42)
            r22 = r0
            r19 = 0
            r20 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r23 = 6
            r24 = 130032(0x1fbf0, float:1.82214E-40)
            r0 = r32
            r31 = r2
            r2 = r25
            r4 = r27
            r13 = r29
            r21 = r34
            K.O1.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r2 = r31
        La3:
            N.r0 r0 = r34.u()
            if (r0 == 0) goto Lb6
            m3.d0 r1 = new m3.d0
            r3 = r32
            r4 = r35
            r5 = r36
            r1.<init>()
            r0.f5715d = r1
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.PlaylistImportScreen.k(java.lang.String, g0.u, N.q, int, int):void");
    }

    public static final void l(S3.c cVar, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, InterfaceC0341a0 interfaceC0341a03, InterfaceC0341a0 interfaceC0341a04, InterfaceC0341a0 interfaceC0341a05) {
        if (K3.o.u0((String) interfaceC0341a0.getValue()) || ((Boolean) interfaceC0341a02.getValue()).booleanValue()) {
            return;
        }
        interfaceC0341a02.setValue(Boolean.TRUE);
        interfaceC0341a03.setValue(null);
        interfaceC0341a04.setValue(null);
        AbstractC0419y.s(cVar, null, null, new C1088i0(interfaceC0341a0, interfaceC0341a04, interfaceC0341a05, interfaceC0341a03, interfaceC0341a02, null), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0053, code lost:
    
        if ((!r8) == false) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005f -> B:10:0x0062). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m(s0.z r7, s3.InterfaceC1488d r8) {
        /*
            boolean r0 = r8 instanceof s.C1414a0
            if (r0 == 0) goto L13
            r0 = r8
            s.a0 r0 = (s.C1414a0) r0
            int r1 = r0.f14393p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14393p = r1
            goto L18
        L13:
            s.a0 r0 = new s.a0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f14392o
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f14393p
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            s0.z r7 = r0.f14391n
            e3.d.a0(r8)
            goto L62
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            e3.d.a0(r8)
            s0.B r8 = r7.f14681r
            s0.h r8 = r8.f14598F
            java.util.List r8 = r8.f14623a
            int r2 = r8.size()
            r5 = r4
        L40:
            if (r5 >= r2) goto L51
            java.lang.Object r6 = r8.get(r5)
            s0.q r6 = (s0.q) r6
            boolean r6 = r6.f14641d
            if (r6 == 0) goto L4e
            r8 = r3
            goto L52
        L4e:
            int r5 = r5 + 1
            goto L40
        L51:
            r8 = r4
        L52:
            r8 = r8 ^ r3
            if (r8 != 0) goto L7b
        L55:
            s0.i r8 = s0.EnumC1474i.f14628p
            r0.f14391n = r7
            r0.f14393p = r3
            java.lang.Object r8 = r7.c(r8, r0)
            if (r8 != r1) goto L62
            return r1
        L62:
            s0.h r8 = (s0.C1473h) r8
            java.util.List r8 = r8.f14623a
            int r2 = r8.size()
            r5 = r4
        L6b:
            if (r5 >= r2) goto L7b
            java.lang.Object r6 = r8.get(r5)
            s0.q r6 = (s0.q) r6
            boolean r6 = r6.f14641d
            if (r6 == 0) goto L78
            goto L55
        L78:
            int r5 = r5 + 1
            goto L6b
        L7b:
            o3.z r7 = o3.z.f13166a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.PlaylistImportScreen.m(s0.z, s3.d):java.lang.Object");
    }

    public static final Object n(C1465B c1465b, B3.e eVar, InterfaceC1488d interfaceC1488d) {
        Object P02 = c1465b.P0(new C1416b0(interfaceC1488d.getContext(), eVar, null), interfaceC1488d);
        return P02 == t3.a.f14864n ? P02 : o3.z.f13166a;
    }

    public static final List o(InterfaceC1725z interfaceC1725z, C1684E c1684e, C1415b c1415b) {
        H3.b bVar;
        if (!c1415b.f14401a.l() && c1684e.f16534n.isEmpty()) {
            return C1314v.f13647n;
        }
        ArrayList arrayList = new ArrayList();
        P.d dVar = c1415b.f14401a;
        if (!dVar.l()) {
            bVar = H3.d.f3031q;
        } else {
            if (dVar.k()) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            Object[] objArr = dVar.f6365n;
            int i5 = ((C1712m) objArr[0]).f16624a;
            int i6 = dVar.f6367p;
            if (i6 > 0) {
                int i7 = 0;
                do {
                    int i8 = ((C1712m) objArr[i7]).f16624a;
                    if (i8 < i5) {
                        i5 = i8;
                    }
                    i7++;
                } while (i7 < i6);
            }
            if (i5 < 0) {
                throw new IllegalArgumentException("negative minIndex".toString());
            }
            if (dVar.k()) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            Object[] objArr2 = dVar.f6365n;
            int i9 = ((C1712m) objArr2[0]).f16625b;
            int i10 = dVar.f6367p;
            if (i10 > 0) {
                int i11 = 0;
                do {
                    int i12 = ((C1712m) objArr2[i11]).f16625b;
                    if (i12 > i9) {
                        i9 = i12;
                    }
                    i11++;
                } while (i11 < i10);
            }
            bVar = new H3.b(i5, Math.min(i9, interfaceC1725z.a() - 1), 1);
        }
        int size = c1684e.f16534n.size();
        for (int i13 = 0; i13 < size; i13++) {
            C1683D c1683d = (C1683D) c1684e.get(i13);
            int L4 = e3.d.L(c1683d.f16530c.j(), c1683d.f16528a, interfaceC1725z);
            int i14 = bVar.f3024n;
            if ((L4 > bVar.f3025o || i14 > L4) && L4 >= 0 && L4 < interfaceC1725z.a()) {
                arrayList.add(Integer.valueOf(L4));
            }
        }
        int i15 = bVar.f3024n;
        int i16 = bVar.f3025o;
        if (i15 <= i16) {
            while (true) {
                arrayList.add(Integer.valueOf(i15));
                if (i15 == i16) {
                    break;
                }
                i15++;
            }
        }
        return arrayList;
    }

    public static final void r(int i5, int i6) {
        if (i5 <= i6) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i5 + ") is greater than size (" + i6 + ").");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static m1.C1057r s(android.content.Context r8) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto Le
            m1.c r0 = new m1.c
            r1 = 8
            r0.<init>(r1)
            goto L15
        Le:
            d.F r0 = new d.F
            r1 = 8
            r0.<init>(r1)
        L15:
            android.content.pm.PackageManager r1 = r8.getPackageManager()
            java.lang.String r2 = "Package manager required to locate emoji font provider"
            e3.f.o(r1, r2)
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "androidx.content.action.LOAD_EMOJI_FONT"
            r2.<init>(r3)
            r3 = 0
            java.util.List r2 = r1.queryIntentContentProviders(r2, r3)
            java.util.Iterator r2 = r2.iterator()
        L2e:
            boolean r4 = r2.hasNext()
            r5 = 0
            if (r4 == 0) goto L4a
            java.lang.Object r4 = r2.next()
            android.content.pm.ResolveInfo r4 = (android.content.pm.ResolveInfo) r4
            android.content.pm.ProviderInfo r4 = r4.providerInfo
            if (r4 == 0) goto L2e
            android.content.pm.ApplicationInfo r6 = r4.applicationInfo
            if (r6 == 0) goto L2e
            int r6 = r6.flags
            r7 = 1
            r6 = r6 & r7
            if (r6 != r7) goto L2e
            goto L4b
        L4a:
            r4 = r5
        L4b:
            if (r4 != 0) goto L4f
        L4d:
            r1 = r5
            goto L7e
        L4f:
            java.lang.String r2 = r4.authority     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            java.lang.String r4 = r4.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            android.content.pm.Signature[] r0 = r0.x(r1, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            r1.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            int r6 = r0.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
        L5d:
            if (r3 >= r6) goto L6b
            r7 = r0[r3]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            byte[] r7 = r7.toByteArray()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            r1.add(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            int r3 = r3 + 1
            goto L5d
        L6b:
            java.util.List r0 = java.util.Collections.singletonList(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            D2.a r1 = new D2.a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            java.lang.String r3 = "emojicompat-emoji-font"
            r1.<init>(r2, r4, r3, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            goto L7e
        L77:
            r0 = move-exception
            java.lang.String r1 = "emoji2.text.DefaultEmojiConfig"
            android.util.Log.wtf(r1, r0)
            goto L4d
        L7e:
            if (r1 != 0) goto L81
            goto L8b
        L81:
            m1.r r5 = new m1.r
            m1.q r0 = new m1.q
            r0.<init>(r8, r1)
            r5.<init>(r0)
        L8b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.PlaylistImportScreen.s(android.content.Context):m1.r");
    }

    public static final long t(long j5) {
        if (j5 != 9205357640488583168L) {
            return e3.d.r(Float.intBitsToFloat((int) (j5 >> 32)) / 2.0f, Float.intBitsToFloat((int) (j5 & 4294967295L)) / 2.0f);
        }
        throw new IllegalStateException("Size is unspecified");
    }

    public static Object u(Future future) {
        Object obj;
        if (!future.isDone()) {
            throw new IllegalStateException(q0.c.Q("Future was expected to be done: %s", future));
        }
        boolean z4 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z4 = true;
            } catch (Throwable th) {
                if (z4) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static g3.t v(Object obj) {
        return obj == null ? g3.t.f9780o : new g3.t(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    /* JADX WARN: Type inference failed for: r4v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static e4.C0692d w(e4.q r25) {
        /*
            Method dump skipped, instructions count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.PlaylistImportScreen.w(e4.q):e4.d");
    }

    public static C1508g x(C1508g c1508g, String[] strArr, Map map) {
        int i5 = 0;
        if (c1508g == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (C1508g) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                C1508g c1508g2 = new C1508g();
                int length = strArr.length;
                while (i5 < length) {
                    c1508g2.a((C1508g) map.get(strArr[i5]));
                    i5++;
                }
                return c1508g2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                c1508g.a((C1508g) map.get(strArr[0]));
                return c1508g;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i5 < length2) {
                    c1508g.a((C1508g) map.get(strArr[i5]));
                    i5++;
                }
            }
        }
        return c1508g;
    }

    public static final Object y(InterfaceC1759l interfaceC1759l, C0700d c0700d, InterfaceC1488d interfaceC1488d) {
        InterfaceC1778a interfaceC1778a;
        Object e02;
        boolean z4 = ((Z.n) interfaceC1759l).f7933n.f7945z;
        o3.z zVar = o3.z.f13166a;
        if (!z4) {
            return zVar;
        }
        y0.Y s5 = AbstractC1753f.s(interfaceC1759l);
        if (((Z.n) interfaceC1759l).f7933n.f7945z) {
            InterfaceC1778a interfaceC1778a2 = (InterfaceC1778a) AbstractC1753f.j(interfaceC1759l, C1786i.f17291C);
            if (interfaceC1778a2 == null) {
                interfaceC1778a2 = new C1787j(interfaceC1759l);
            }
            interfaceC1778a = interfaceC1778a2;
        } else {
            interfaceC1778a = null;
        }
        return (interfaceC1778a != null && (e02 = interfaceC1778a.e0(s5, new C0074g(c0700d, 15, s5), interfaceC1488d)) == t3.a.f14864n) ? e02 : zVar;
    }

    public static void z(EditorInfo editorInfo, CharSequence charSequence) {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 30) {
            AbstractC0877a.a(editorInfo, charSequence);
            return;
        }
        charSequence.getClass();
        if (i5 >= 30) {
            AbstractC0877a.a(editorInfo, charSequence);
            return;
        }
        int i6 = editorInfo.initialSelStart;
        int i7 = editorInfo.initialSelEnd;
        int i8 = i6 > i7 ? i7 : i6;
        if (i6 <= i7) {
            i6 = i7;
        }
        int length = charSequence.length();
        if (i8 < 0 || i6 > length) {
            A(editorInfo, null, 0, 0);
            return;
        }
        int i9 = editorInfo.inputType & 4095;
        if (i9 == 129 || i9 == 225 || i9 == 18) {
            A(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            A(editorInfo, charSequence, i8, i6);
            return;
        }
        int i10 = i6 - i8;
        int i11 = i10 > 1024 ? 0 : i10;
        int i12 = 2048 - i11;
        int min = Math.min(charSequence.length() - i6, i12 - Math.min(i8, (int) (i12 * 0.8d)));
        int min2 = Math.min(i8, i12 - min);
        int i13 = i8 - min2;
        if (Character.isLowSurrogate(charSequence.charAt(i13))) {
            i13++;
            min2--;
        }
        if (Character.isHighSurrogate(charSequence.charAt((i6 + min) - 1))) {
            min--;
        }
        int i14 = min2 + i11;
        A(editorInfo, i11 != i10 ? TextUtils.concat(charSequence.subSequence(i13, i13 + min2), charSequence.subSequence(i6, min + i6)) : charSequence.subSequence(i13, i14 + min + i13), min2, i14);
    }

    public abstract void B(r4.A a5);

    public abstract long p();

    public abstract v q();
}
