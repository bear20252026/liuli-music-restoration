/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】主题风格列表（深海鲸语/暖咖手绘/灰白涂鸦）
 * 【判断依据】界面文案 "深海鲸语 · 静听时光" "暖咖手绘 · 悠闲旋律" "灰白涂鸦 · 偷闲听歌"
 * 【原始类名】e4.l
 */
package e4;

import A2.C0032v;
import G.C0182k;
import K.O1;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N.U0;
import a.AbstractC0474a;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableStringBuilder;
import androidx.lifecycle.InterfaceC0515j;
import androidx.lifecycle.O;
import androidx.lifecycle.Q;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import com.liuli.music.R;
import com.liuli.music.data.BaseStyle;
import com.liuli.music.data.IconPack;
import com.liuli.music.data.LyricLine;
import com.liuli.music.data.LyricState;
import com.liuli.music.data.Song;
import com.liuli.music.data.UiLayout;
import com.liuli.music.data.VisualAssets;
import e1.AvatarComponents;
import f1.AbstractC0703a;
import f3.C0711b;
import g0.C0743u;
import g0.L;
import java.io.Closeable;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k3.C0898I;
import k3.PlayPauseButton;
import k3.C0929s;
import k3.Z;
import k3.a0;
import k3.b0;
import k3.c0;
import k3.d0;
import l3.C0972n;
import m0.C1025e;
import n3.AppTheme;
import n3.C1159d;
import p.AbstractC1232A;
import p.AbstractC1244d;
import p.C1242c;
import p.J;
import p3.AbstractC1307o;
import q.C0;
import q.H0;
import q3.C1362b;
import r1.C1380a;
import s3.C1494j;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;
import u3.AbstractC1540a;
import u3.AbstractC1542c;
import u3.AbstractC1546g;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1558d;
import v.C1575v;
import v.C1576w;
import v.P;
import w0.InterfaceC1616J;
import x.C1704e;
import x.C1706g;
import x.InterfaceC1718s;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public abstract class l {
    public static G A(String str) {
        C3.l.f(str, "javaName");
        int hashCode = str.hashCode();
        if (hashCode != 79201641) {
            if (hashCode != 79923350) {
                switch (hashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return G.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return G.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return G.TLS_1_3;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return G.TLS_1_0;
            }
        } else if (str.equals("SSLv3")) {
            return G.SSL_3_0;
        }
        throw new IllegalArgumentException("Unexpected TLS version: ".concat(str));
    }

    public static int B(byte[] bArr) {
        boolean z4 = bArr.length >= 4;
        int length = bArr.length;
        if (!z4) {
            throw new IllegalArgumentException(q0.c.Q("array too small: %s < %s", Integer.valueOf(length), 4));
        }
        return (bArr[3] & 255) | (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }

    public static InterfaceC1488d F(InterfaceC1488d interfaceC1488d) {
        InterfaceC1488d intercepted;
        C3.l.f(interfaceC1488d, "<this>");
        AbstractC1542c abstractC1542c = interfaceC1488d instanceof AbstractC1542c ? (AbstractC1542c) interfaceC1488d : null;
        return (abstractC1542c == null || (intercepted = abstractC1542c.intercepted()) == null) ? interfaceC1488d : intercepted;
    }

    public static List G(Object obj) {
        List singletonList = Collections.singletonList(obj);
        C3.l.e(singletonList, "singletonList(...)");
        return singletonList;
    }

    public static long J(int i5, String str) {
        int y2 = y(str, 0, i5, false);
        Matcher matcher = m.f9406m.matcher(str);
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        int i9 = -1;
        int i10 = -1;
        int i11 = -1;
        while (y2 < i5) {
            int y4 = y(str, y2 + 1, i5, true);
            matcher.region(y2, y4);
            if (i7 == -1 && matcher.usePattern(m.f9406m).matches()) {
                String group = matcher.group(1);
                C3.l.e(group, "matcher.group(1)");
                i7 = Integer.parseInt(group);
                String group2 = matcher.group(2);
                C3.l.e(group2, "matcher.group(2)");
                i10 = Integer.parseInt(group2);
                String group3 = matcher.group(3);
                C3.l.e(group3, "matcher.group(3)");
                i11 = Integer.parseInt(group3);
            } else if (i8 == -1 && matcher.usePattern(m.f9405l).matches()) {
                String group4 = matcher.group(1);
                C3.l.e(group4, "matcher.group(1)");
                i8 = Integer.parseInt(group4);
            } else {
                if (i9 == -1) {
                    Pattern pattern = m.f9404k;
                    if (matcher.usePattern(pattern).matches()) {
                        String group5 = matcher.group(1);
                        C3.l.e(group5, "matcher.group(1)");
                        Locale locale = Locale.US;
                        C3.l.e(locale, "US");
                        String lowerCase = group5.toLowerCase(locale);
                        C3.l.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                        String pattern2 = pattern.pattern();
                        C3.l.e(pattern2, "MONTH_PATTERN.pattern()");
                        i9 = K3.o.s0(pattern2, lowerCase, 0, false, 6) / 4;
                    }
                }
                if (i6 == -1 && matcher.usePattern(m.f9403j).matches()) {
                    String group6 = matcher.group(1);
                    C3.l.e(group6, "matcher.group(1)");
                    i6 = Integer.parseInt(group6);
                }
            }
            y2 = y(str, y4 + 1, i5, false);
        }
        if (70 <= i6 && i6 < 100) {
            i6 += 1900;
        }
        if (i6 >= 0 && i6 < 70) {
            i6 += 2000;
        }
        if (i6 < 1601) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i9 == -1) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (1 > i8 || i8 >= 32) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i7 < 0 || i7 >= 24) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i10 < 0 || i10 >= 60) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i11 < 0 || i11 >= 60) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(f4.b.f9560e);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i6);
        gregorianCalendar.set(2, i9 - 1);
        gregorianCalendar.set(5, i8);
        gregorianCalendar.set(11, i7);
        gregorianCalendar.set(12, i10);
        gregorianCalendar.set(13, i11);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    public static final H0 L(C0372q c0372q) {
        Object[] objArr = new Object[0];
        E.v vVar = H0.f13692i;
        boolean e5 = c0372q.e(0);
        Object N4 = c0372q.N();
        if (e5 || N4 == C0364m.f5651a) {
            N4 = new C0(0);
            c0372q.h0(N4);
        }
        return (H0) AbstractC0474a.E(objArr, vVar, (B3.a) N4, c0372q, 0, 4);
    }

    public static final d0 M(UiLayout uiLayout, boolean z4) {
        d0 d0Var;
        if (uiLayout.getWhaleTheme() || uiLayout.getBaseStyle() == BaseStyle.WHALE || uiLayout.getIconPack() == IconPack.GLASS) {
            d0Var = new d0(R.drawable.whale_hero_wide, R.drawable.bg_profile_sakura_1, R.drawable.ic_toast_whale, "深海鲸语 · 静听时光", z4 ? AbstractC1307o.W(new C0743u(L.d(4279246132L)), new C0743u(L.d(4279905615L)), new C0743u(L.d(4279113771L))) : AbstractC1307o.W(new C0743u(L.d(4293325311L)), new C0743u(L.d(4294179071L)), new C0743u(L.d(4292668415L))));
        } else if (uiLayout.getRagdollTheme() || uiLayout.getBaseStyle() == BaseStyle.RAGDOLL || uiLayout.getIconPack() == IconPack.CREAM) {
            d0Var = new d0(R.drawable.ragdoll_hero_wide, R.drawable.bg_profile_night_1, R.drawable.ic_toast_ragdoll, "暖咖手绘 · 悠闲旋律", z4 ? AbstractC1307o.W(new C0743u(L.d(4280490516L)), new C0743u(L.d(4281541915L)), new C0743u(L.d(4279898895L))) : AbstractC1307o.W(new C0743u(L.d(4294636004L)), new C0743u(L.d(4294966002L)), new C0743u(L.d(4294174162L))));
        } else if (uiLayout.getCatTheme() || uiLayout.getBaseStyle() == BaseStyle.CAT || uiLayout.getIconPack() == IconPack.NEON) {
            d0Var = new d0(R.drawable.badcat_hero_wide, R.drawable.bg_profile_cat_1, R.drawable.ic_toast_cat, "灰白涂鸦 · 偷闲听歌", z4 ? AbstractC1307o.W(new C0743u(L.d(4279901734L)), new C0743u(L.d(4280692026L)), new C0743u(L.d(4279572512L))) : AbstractC1307o.W(new C0743u(L.d(4293718005L)), new C0743u(L.d(4294441468L)), new C0743u(L.d(4293126384L))));
        } else if (uiLayout.getBearTheme() || uiLayout.getBaseStyle() == BaseStyle.BEAR || uiLayout.getIconPack() == IconPack.BEAR) {
            d0Var = new d0(R.drawable.rilakkuma_hero_wide, R.drawable.bg_profile_bear_1, R.drawable.ic_toast_bear, "奶油暖白 · 温柔放空", z4 ? AbstractC1307o.W(new C0743u(L.d(4280883986L)), new C0743u(L.d(4282066714L)), new C0743u(L.d(4280226829L))) : AbstractC1307o.W(new C0743u(L.d(4294964448L)), new C0743u(L.d(4294966000L)), new C0743u(L.d(4294961609L))));
        } else {
            d0Var = new d0(R.drawable.bg_profile_dawn_1, R.drawable.bg_profile_dawn_1, VisualAssets.INSTANCE.toastBadge(uiLayout.getIconPack(), uiLayout.getBearTheme(), uiLayout.getCatTheme(), uiLayout.getWhaleTheme(), uiLayout.getRagdollTheme()), "纸感晴空 · 轻盈聆听", z4 ? AbstractC1307o.W(new C0743u(L.d(4279572772L)), new C0743u(L.d(4280165944L)), new C0743u(L.d(4279375392L))) : AbstractC1307o.W(new C0743u(L.d(4294310142L)), new C0743u(L.d(4293522175L)), new C0743u(L.d(4294507263L))));
        }
        return d0Var;
    }

    public static int N(long j5) {
        if (j5 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j5 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j5;
    }

    public static void O(int i5, Object[] objArr) {
        C3.l.f(objArr, "array");
        if (i5 < objArr.length) {
            objArr[i5] = null;
        }
    }

    public static int[] P(Collection collection) {
        if (collection instanceof C0711b) {
            C0711b c0711b = (C0711b) collection;
            return Arrays.copyOfRange(c0711b.f9550n, c0711b.f9551o, c0711b.f9552p);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i5 = 0; i5 < length; i5++) {
            Object obj = array[i5];
            obj.getClass();
            iArr[i5] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static Z.o Q(Z.o oVar, H0 h02) {
        return Z.a.b(oVar, new androidx.compose.foundation.e(h02, false, null, true));
    }

    public static final O R(C3.f fVar, V v4, String str, r1.c cVar, r1.b bVar, C0372q c0372q) {
        C0032v c0032v;
        c0372q.Y(1673618944);
        C3.l.f(bVar, "extras");
        if (cVar != null) {
            c0032v = new C0032v(v4.e(), cVar, bVar);
        } else {
            boolean z4 = v4 instanceof InterfaceC0515j;
            if (z4) {
                U e5 = v4.e();
                Q c5 = ((InterfaceC0515j) v4).c();
                C3.l.f(c5, "factory");
                c0032v = new C0032v(e5, c5, bVar);
            } else {
                Q c6 = z4 ? ((InterfaceC0515j) v4).c() : t1.b.f14796a;
                r1.b d5 = z4 ? ((InterfaceC0515j) v4).d() : C1380a.f14064b;
                C3.l.f(c6, "factory");
                C3.l.f(d5, "extras");
                c0032v = new C0032v(v4.e(), c6, d5);
            }
        }
        O Q4 = str != null ? ((B2.C) c0032v.f311n).Q(fVar, str) : c0032v.o(fVar);
        c0372q.q(false);
        return Q4;
    }

    public static Object S(B3.e eVar, Object obj, InterfaceC1488d interfaceC1488d) {
        C3.l.f(eVar, "<this>");
        InterfaceC1493i context = interfaceC1488d.getContext();
        Object abstractC1546g = context == C1494j.f14697n ? new AbstractC1546g(interfaceC1488d) : new AbstractC1542c(interfaceC1488d, context);
        C3.z.d(2, eVar);
        return eVar.invoke(obj, abstractC1546g);
    }

    public static final void a(C1025e c1025e, String str, B3.a aVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(439214102);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(c1025e) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(str) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(aVar) ? 256 : 128;
        }
        int i7 = i6;
        if ((i7 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            Z.l lVar = Z.l.f7932b;
            Z.o k5 = androidx.compose.foundation.layout.a.k(e3.d.F(androidx.compose.foundation.a.b(AbstractC0474a.n(lVar, B.e.b(14)), c1159d.f12774g, L.f9599a), true, aVar), 12, 5);
            C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7905A, c0372q, 48);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, k5);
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
            C0346d.Y(C1756i.f17174e, c0372q, a5);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                AbstractC0703a.l(i8, c0372q, i8, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            K.L.a(c1025e, str, androidx.compose.foundation.layout.d.k(lVar, 20), c1159d.f12771d, c0372q, (i7 & 14) | 384 | (i7 & 112), 0);
            O1.b(str, null, c1159d.f12772e, E3.a.V(10), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, ((i7 >> 3) & 14) | 3072, 0, 131058);
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0972n(c1025e, str, aVar, i5, 3);
        }
    }

    public static final void b(final Song song, final boolean z4, final long j5, final long j6, final boolean z5, final B3.a aVar, C0372q c0372q, final int i5) {
        int i6;
        c0372q.Z(948942572);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(song) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.h(z4) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.f(j5) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0372q.f(j6) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0372q.h(z5) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i6 |= c0372q.i(aVar) ? 131072 : 65536;
        }
        if ((i6 & 74899) == 74898 && c0372q.D()) {
            c0372q.S();
        } else {
            e3.d.i(androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f), B.e.b(24), true, null, V.f.b(-1156532285, new PlayPauseButton(j6 > 0 ? m4.d.p(((float) j5) / ((float) j6), 0.0f, 1.0f) : 0.0f, (C1159d) c0372q.l(AppTheme.f12781b), j5, j6, aVar, song, z5, z4), c0372q), c0372q, 24966, 8);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new B3.e() { // from class: k3.K
                @Override // B3.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    e4.l.b(Song.this, z4, j5, j6, z5, aVar, (C0372q) obj, C0346d.c0(i5 | 1));
                    return o3.z.f13166a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0175, code lost:
    
        if (r7 == null) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0251  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(com.liuli.music.data.LyricLine r44, com.liuli.music.data.LyricLine r45, com.liuli.music.data.LyricLine r46, java.lang.String r47, boolean r48, Z.o r49, N.C0372q r50, int r51) {
        /*
            Method dump skipped, instructions count: 717
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.l.c(com.liuli.music.data.LyricLine, com.liuli.music.data.LyricLine, com.liuli.music.data.LyricLine, java.lang.String, boolean, Z.o, N.q, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0f60  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x041f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(final int r73, boolean r74, final B3.a r75, N.C0372q r76, final int r77) {
        /*
            Method dump skipped, instructions count: 3941
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.l.d(int, boolean, B3.a, N.q, int):void");
    }

    public static final Song e(InterfaceC0341a0 interfaceC0341a0) {
        return (Song) interfaceC0341a0.getValue();
    }

    public static final boolean f(U0 u02) {
        return ((Boolean) u02.getValue()).booleanValue();
    }

    public static final LyricState g(InterfaceC0341a0 interfaceC0341a0) {
        return (LyricState) interfaceC0341a0.getValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0276, code lost:
    
        if (r7 == null) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0401, code lost:
    
        if (C3.l.a(r60.N(), java.lang.Integer.valueOf(r2)) == false) goto L178;
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0728  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02ed  */
    /* JADX WARN: Type inference failed for: r4v4, types: [C3.w, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(final java.lang.String r58, final java.lang.String r59, N.C0372q r60, int r61) {
        /*
            Method dump skipped, instructions count: 1980
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.l.h(java.lang.String, java.lang.String, N.q, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x037d, code lost:
    
        if (r1 == null) goto L134;
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0481  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(java.lang.String r52, java.lang.String r53, k3.d0 r54, com.liuli.music.data.Song r55, com.liuli.music.data.LyricLine r56, com.liuli.music.data.LyricLine r57, java.lang.String r58, boolean r59, N.C0372q r60, int r61) {
        /*
            Method dump skipped, instructions count: 1247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.l.i(java.lang.String, java.lang.String, k3.d0, com.liuli.music.data.Song, com.liuli.music.data.LyricLine, com.liuli.music.data.LyricLine, java.lang.String, boolean, N.q, int):void");
    }

    public static final void j(String str, String str2, Song song, LyricLine lyricLine, LyricLine lyricLine2, LyricLine lyricLine3, String str3, boolean z4, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(907024945);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(str) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(str2) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(song) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0372q.g(lyricLine) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0372q.g(lyricLine2) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i6 |= c0372q.g(lyricLine3) ? 131072 : 65536;
        }
        if ((1572864 & i5) == 0) {
            i6 |= c0372q.g(str3) ? 1048576 : 524288;
        }
        if ((12582912 & i5) == 0) {
            i6 |= c0372q.h(z4) ? 8388608 : 4194304;
        }
        if ((i6 & 4793491) == 4793490 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            Z.l lVar = Z.l.f7932b;
            Z.o l5 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.f8355c, 0.0f, 8, 1);
            C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15677d, Z.b.f7905A, c0372q, 54);
            int i7 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, l5);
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
            C0346d.Y(C1756i.f17174e, c0372q, a5);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            AbstractC1557c.b(c0372q, C1576w.a());
            e3.d.i(androidx.compose.foundation.layout.d.d(lVar, 1.0f), B.e.b(24), true, null, V.f.b(-8157442, new Z(song, lyricLine, lyricLine2, lyricLine3, str3, z4, str, c1159d, str2), c0372q), c0372q, 24966, 8);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar, 10));
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0898I(str, str2, song, lyricLine, lyricLine2, lyricLine3, str3, z4, i5);
        }
    }

    public static final void k(final String str, final String str2, final d0 d0Var, final Song song, final LyricLine lyricLine, final LyricLine lyricLine2, final LyricLine lyricLine3, final String str3, final boolean z4, C0372q c0372q, final int i5) {
        int i6;
        c0372q.Z(1553363094);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(str) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(str2) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(d0Var) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0372q.i(song) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0372q.g(lyricLine) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i6 |= c0372q.g(lyricLine2) ? 131072 : 65536;
        }
        if ((1572864 & i5) == 0) {
            i6 |= c0372q.g(lyricLine3) ? 1048576 : 524288;
        }
        if ((12582912 & i5) == 0) {
            i6 |= c0372q.g(str3) ? 8388608 : 4194304;
        }
        if ((100663296 & i5) == 0) {
            i6 |= c0372q.h(z4) ? 67108864 : 33554432;
        }
        int i7 = i6;
        if ((i7 & 38347923) == 38347922 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            Z.l lVar = Z.l.f7932b;
            Z.o l5 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.f8355c, 0.0f, 8, 1);
            Z.e eVar = Z.b.f7905A;
            C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15679f, eVar, c0372q, 54);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, l5);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            boolean z5 = c0372q.f5680a instanceof InterfaceC0348e;
            if (!z5) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C1755h c1755h = C1756i.f17174e;
            C0346d.Y(c1755h, c0372q, a5);
            C1755h c1755h2 = C1756i.f17173d;
            C0346d.Y(c1755h2, c0372q, n5);
            C1755h c1755h3 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                AbstractC0703a.l(i8, c0372q, i8, c1755h3);
            }
            C1755h c1755h4 = C1756i.f17172c;
            C0346d.Y(c1755h4, c0372q, d5);
            C1575v a6 = AbstractC1573t.a(AbstractC1564j.f15676c, eVar, c0372q, 48);
            int i9 = c0372q.f5679P;
            InterfaceC0365m0 n6 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q, lVar);
            if (!z5) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q, a6);
            C0346d.Y(c1755h2, c0372q, n6);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i9))) {
                AbstractC0703a.l(i9, c0372q, i9, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d6);
            O1.b(str, null, c1159d.f12771d, E3.a.V(54), null, M0.k.f5260q, null, E3.a.V(2), null, null, 0L, 0, false, 0, 0, null, null, c0372q, (i7 & 14) | 12782592, 0, 130898);
            O1.b(str2, null, c1159d.f12772e, E3.a.V(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, ((i7 >> 3) & 14) | 3072, 0, 131058);
            c0372q.q(true);
            e3.d.i(androidx.compose.foundation.layout.a.d(androidx.compose.foundation.layout.d.d(lVar, 1.0f), 1.78f), B.e.b(24), true, null, V.f.b(1643586595, new a0(d0Var, song, c1159d, 0), c0372q), c0372q, 24966, 8);
            e3.d.i(androidx.compose.foundation.layout.d.d(lVar, 1.0f), B.e.b(20), true, null, V.f.b(-1564133990, new b0(lyricLine, lyricLine2, lyricLine3, str3, z4), c0372q), c0372q, 24966, 8);
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new B3.e() { // from class: k3.O
                @Override // B3.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    e4.l.k(str, str2, d0Var, song, lyricLine, lyricLine2, lyricLine3, str3, z4, (C0372q) obj, C0346d.c0(i5 | 1));
                    return o3.z.f13166a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v14 */
    public static final void l(final String str, final String str2, final Song song, final boolean z4, final LyricLine lyricLine, final LyricLine lyricLine2, final LyricLine lyricLine3, final String str3, final boolean z5, C0372q c0372q, final int i5) {
        int i6;
        C1755h c1755h;
        int i7;
        C1755h c1755h2;
        float f5;
        C1755h c1755h3;
        C1159d c1159d;
        Z.l lVar;
        C1558d c1558d;
        Z.e eVar;
        Throwable th;
        ?? r13;
        C0372q c0372q2;
        boolean z6;
        c0372q.Z(1862536863);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(str) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(str2) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(song) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0372q.h(z4) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0372q.g(lyricLine) ? 16384 : 8192;
        }
        if ((i5 & 196608) == 0) {
            i6 |= c0372q.g(lyricLine2) ? 131072 : 65536;
        }
        if ((1572864 & i5) == 0) {
            i6 |= c0372q.g(lyricLine3) ? 1048576 : 524288;
        }
        if ((12582912 & i5) == 0) {
            i6 |= c0372q.g(str3) ? 8388608 : 4194304;
        }
        if ((100663296 & i5) == 0) {
            i6 |= c0372q.h(z5) ? 67108864 : 33554432;
        }
        if ((38347923 & i6) == 38347922 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d2 = (C1159d) c0372q.l(AppTheme.f12781b);
            c0372q.X(758265047);
            Object N4 = c0372q.N();
            Object obj = C0364m.f5651a;
            if (N4 == obj) {
                N4 = AbstractC1244d.a(0.0f);
                c0372q.h0(N4);
            }
            C1242c c1242c = (C1242c) N4;
            c0372q.q(false);
            Boolean valueOf = Boolean.valueOf(z4);
            c0372q.X(758266929);
            boolean i8 = ((i6 & 7168) == 2048) | c0372q.i(c1242c);
            Object N5 = c0372q.N();
            if (i8 || N5 == obj) {
                N5 = new c0(z4, c1242c, null);
                c0372q.h0(N5);
            }
            c0372q.q(false);
            C0346d.e((B3.e) N5, c0372q, valueOf);
            Z.l lVar2 = Z.l.f7932b;
            float f6 = 8;
            Z.o l5 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.f8355c, 0.0f, f6, 1);
            Z.e eVar2 = Z.b.f7905A;
            C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15679f, eVar2, c0372q, 54);
            int i9 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, l5);
            InterfaceC1757j.f17178l.getClass();
            B3.a aVar = C1756i.f17171b;
            boolean z7 = c0372q.f5680a instanceof InterfaceC0348e;
            if (!z7) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C1755h c1755h4 = C1756i.f17174e;
            C0346d.Y(c1755h4, c0372q, a5);
            C1755h c1755h5 = C1756i.f17173d;
            C0346d.Y(c1755h5, c0372q, n5);
            C1755h c1755h6 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i9))) {
                AbstractC0703a.l(i9, c0372q, i9, c1755h6);
            }
            C1755h c1755h7 = C1756i.f17172c;
            C0346d.Y(c1755h7, c0372q, d5);
            C1558d c1558d2 = AbstractC1564j.f15676c;
            C1575v a6 = AbstractC1573t.a(c1558d2, eVar2, c0372q, 48);
            int i10 = c0372q.f5679P;
            InterfaceC0365m0 n6 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q, lVar2);
            if (!z7) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h4, c0372q, a6);
            C0346d.Y(c1755h5, c0372q, n6);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i10))) {
                AbstractC0703a.l(i10, c0372q, i10, c1755h6);
            }
            C0346d.Y(c1755h7, c0372q, d6);
            O1.b(str, null, c1159d2.f12771d, E3.a.V(44), null, M0.k.f5260q, null, E3.a.U(1.5d), null, null, 0L, 0, false, 0, 0, null, null, c0372q, (i6 & 14) | 12782592, 0, 130898);
            O1.b(str2, null, c1159d2.f12772e, E3.a.U(12.5d), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, ((i6 >> 3) & 14) | 3072, 0, 131058);
            c0372q.q(true);
            Z.o k5 = androidx.compose.foundation.layout.d.k(lVar2, 214);
            B.d dVar = B.e.f338a;
            long j5 = c1159d2.f12769b;
            Z.o D4 = e3.d.D(androidx.compose.foundation.a.a(AbstractC0474a.n(k5, dVar), d.F.E(AbstractC1307o.W(new C0743u(L.d(4280822582L)), new C0743u(L.d(4279243288L)), new C0743u(L.d(4280427824L))), 0L, 0.0f, 14), null, 6), (float) 2.5d, C0743u.c(0.45f, j5), dVar);
            c0372q.X(-415165700);
            boolean i11 = c0372q.i(c1242c);
            Object N6 = c0372q.N();
            if (i11 || N6 == obj) {
                N6 = new C0929s(c1242c, 2);
                c0372q.h0(N6);
            }
            c0372q.q(false);
            Z.o a7 = androidx.compose.ui.graphics.a.a(D4, (B3.c) N6);
            InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7912r, false);
            int i12 = c0372q.f5679P;
            InterfaceC0365m0 n7 = c0372q.n();
            Z.o d7 = Z.a.d(c0372q, a7);
            if (!z7) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h4, c0372q, e5);
            C0346d.Y(c1755h5, c0372q, n7);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i12))) {
                c1755h = c1755h6;
                AbstractC0703a.l(i12, c0372q, i12, c1755h);
            } else {
                c1755h = c1755h6;
            }
            C0346d.Y(c1755h7, c0372q, d7);
            c0372q.X(1215332930);
            if (song != null) {
                i7 = i6;
                c1755h2 = c1755h5;
                c1558d = c1558d2;
                r13 = 0;
                c1159d = c1159d2;
                lVar = lVar2;
                f5 = f6;
                eVar = eVar2;
                th = null;
                c1755h3 = c1755h7;
                c0372q2 = c0372q;
                e3.d.y(song, 138, null, dVar, 500, c0372q, ((i6 >> 6) & 14) | 24624, 4);
            } else {
                i7 = i6;
                c1755h2 = c1755h5;
                f5 = f6;
                c1755h3 = c1755h7;
                c1159d = c1159d2;
                lVar = lVar2;
                c1558d = c1558d2;
                eVar = eVar2;
                th = null;
                r13 = 0;
                c0372q2 = c0372q;
            }
            c0372q2.q(r13);
            Z.l lVar3 = lVar;
            C1159d c1159d3 = c1159d;
            AbstractC1569o.a(e3.d.D(androidx.compose.foundation.a.b(AbstractC0474a.n(androidx.compose.foundation.layout.d.k(lVar3, 16), dVar), c1159d3.f12777j, L.f9599a), 2, j5, dVar), c0372q2, r13);
            c0372q2.q(true);
            c0372q2.X(-415154407);
            if (song != null) {
                C1575v a8 = AbstractC1573t.a(c1558d, eVar, c0372q2, 48);
                int i13 = c0372q2.f5679P;
                InterfaceC0365m0 n8 = c0372q.n();
                Z.o d8 = Z.a.d(c0372q2, lVar3);
                if (!z7) {
                    C0346d.K();
                    throw th;
                }
                c0372q.b0();
                if (c0372q2.f5678O) {
                    c0372q2.m(aVar);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(c1755h4, c0372q2, a8);
                C0346d.Y(c1755h2, c0372q2, n8);
                if (c0372q2.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i13))) {
                    AbstractC0703a.l(i13, c0372q2, i13, c1755h);
                }
                C0346d.Y(c1755h3, c0372q2, d8);
                z6 = r13;
                O1.b(song.getTitle(), null, c1159d3.f12771d, E3.a.V(17), null, M0.k.f5264u, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q, 199680, 3120, 120786);
                O1.b(song.getArtist(), null, c1159d3.f12772e, E3.a.U(12.5d), null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q, 3072, 3120, 120818);
                c0372q2.q(true);
            } else {
                z6 = r13;
            }
            c0372q2.q(z6);
            int i14 = i7 >> 12;
            c(lyricLine, lyricLine2, lyricLine3, str3, z5, androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(lVar3, 1.0f), f5, 0.0f, 2), c0372q, (i14 & 14) | 196608 | (i14 & 112) | (i14 & 896) | (i14 & 7168) | (i14 & 57344));
            c0372q2.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new B3.e() { // from class: k3.H
                @Override // B3.e
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    e4.l.l(str, str2, song, z4, lyricLine, lyricLine2, lyricLine3, str3, z5, (C0372q) obj2, C0346d.c0(i5 | 1));
                    return o3.z.f13166a;
                }
            };
        }
    }

    public static final void m(final float f5, final boolean z4, boolean z5, C0372q c0372q, final int i5) {
        int i6;
        float f6;
        Z.l lVar;
        C1159d c1159d;
        long j5;
        float f7;
        long j6;
        float f8;
        String str;
        char c5;
        float p4;
        C1159d c1159d2;
        long j7;
        final boolean z6 = z5;
        c0372q.Z(-1114759262);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.d(f5) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.h(z4) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.h(z6) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d3 = (C1159d) c0372q.l(AppTheme.f12781b);
            J p5 = AbstractC1244d.p("swipe_arrow", c0372q, 0);
            p.G g5 = AbstractC1244d.g(p5, 0.0f, 1.0f, AbstractC1244d.o(AbstractC1244d.r(1500, 0, AbstractC1232A.f13176b, 2), 1, 0L, 4), "arrow_wave", c0372q, 29112, 0);
            p.G g6 = AbstractC1244d.g(p5, 0.0f, 5.0f, AbstractC1244d.o(AbstractC1244d.r(900, 0, null, 6), 2, 0L, 4), "arrow_nudge", c0372q, 29112, 0);
            Z.l lVar2 = Z.l.f7932b;
            Z.o n5 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(lVar2, 1.0f), 0.0f, 0.0f, 0.0f, 4, 7);
            InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7912r, false);
            int i7 = c0372q.f5679P;
            InterfaceC0365m0 n6 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, n5);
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
            C1755h c1755h = C1756i.f17174e;
            C0346d.Y(c1755h, c0372q, e5);
            C1755h c1755h2 = C1756i.f17173d;
            C0346d.Y(c1755h2, c0372q, n6);
            C1755h c1755h3 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h3);
            }
            C1755h c1755h4 = C1756i.f17172c;
            C0346d.Y(c1755h4, c0372q, d5);
            float f9 = 0;
            Z.o n7 = AbstractC0474a.n(androidx.compose.foundation.layout.a.h(lVar2, 22.0f * f5, f9), B.e.a());
            if (z4) {
                f6 = f9;
                lVar = lVar2;
                c1159d = c1159d3;
                j5 = c1159d.f12769b;
                f7 = 0.22f;
            } else {
                f6 = f9;
                lVar = lVar2;
                c1159d = c1159d3;
                j5 = c1159d.f12775h;
                f7 = 0.78f;
            }
            Z.o b5 = androidx.compose.foundation.a.b(n7, C0743u.c(f7, j5), L.f9599a);
            float f10 = (float) 0.9d;
            if (z4) {
                j6 = c1159d.f12769b;
                f8 = 0.75f;
            } else {
                j6 = c1159d.f12776i;
                f8 = 0.65f;
            }
            float f11 = 16;
            Z.o k5 = androidx.compose.foundation.layout.a.k(e3.d.D(b5, f10, C0743u.c(f8, j6), B.e.a()), f11, 7);
            Z.f fVar = Z.b.f7918x;
            v.Q a5 = P.a(AbstractC1564j.f15678e, fVar, c0372q, 54);
            int i8 = c0372q.f5679P;
            float f12 = f11;
            InterfaceC0365m0 n8 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q, k5);
            if (!z7) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            C1159d c1159d4 = c1159d;
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q, a5);
            C0346d.Y(c1755h2, c0372q, n8);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                AbstractC0703a.l(i8, c0372q, i8, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d6);
            Z.l lVar3 = lVar;
            float f13 = f6;
            Z.o h5 = androidx.compose.foundation.layout.a.h(lVar3, ((Number) g6.f13204q.getValue()).floatValue(), f13);
            v.Q a6 = P.a(AbstractC1564j.f15674a, fVar, c0372q, 48);
            int i9 = c0372q.f5679P;
            InterfaceC0365m0 n9 = c0372q.n();
            Z.o d7 = Z.a.d(c0372q, h5);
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
            C0346d.Y(c1755h, c0372q, a6);
            C0346d.Y(c1755h2, c0372q, n9);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i9))) {
                AbstractC0703a.l(i9, c0372q, i9, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d7);
            c0372q.X(-1957495241);
            int i10 = 0;
            while (i10 < 3) {
                float floatValue = ((((((Number) g5.f13204q.getValue()).floatValue() * 3.0f) - i10) % 3.0f) + 3.0f) % 3.0f;
                if (z4) {
                    p4 = 1.0f;
                    c5 = 0;
                } else {
                    c5 = 0;
                    p4 = 1.0f - m4.d.p(floatValue / 2.2f, 0.0f, 0.72f);
                }
                C1025e C4 = q0.c.C();
                if (z4) {
                    c1159d2 = c1159d4;
                    j7 = c1159d2.f12769b;
                } else {
                    c1159d2 = c1159d4;
                    j7 = c1159d2.f12772e;
                }
                float f14 = f12;
                K.L.a(C4, null, androidx.compose.foundation.layout.a.h(androidx.compose.foundation.layout.d.k(lVar3, f14), (-i10) * 5, f13), C0743u.c(p4, j7), c0372q, 48, 0);
                i10++;
                c1159d4 = c1159d2;
                f12 = f14;
            }
            C1159d c1159d5 = c1159d4;
            c0372q.q(false);
            c0372q.q(true);
            if (z4) {
                str = "松手退出锁屏";
                z6 = z5;
            } else {
                z6 = z5;
                str = z6 ? "右滑退出锁屏预览" : "右滑退出锁屏";
            }
            O1.b(str, null, z4 ? c1159d5.f12769b : c1159d5.f12772e, E3.a.U(11.5d), null, z4 ? M0.k.f5263t : M0.k.f5262s, null, E3.a.U(0.6d), null, null, 0L, 0, false, 0, 0, null, null, c0372q, 12585984, 0, 130898);
            c0372q.q(true);
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new B3.e() { // from class: k3.J
                @Override // B3.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int c02 = C0346d.c0(i5 | 1);
                    e4.l.m(f5, z4, z6, (C0372q) obj, c02);
                    return o3.z.f13166a;
                }
            };
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003e -> B:10:0x0041). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object n(s0.z r8, s3.InterfaceC1488d r9) {
        /*
            boolean r0 = r9 instanceof r.C1369c
            if (r0 == 0) goto L13
            r0 = r9
            r.c r0 = (r.C1369c) r0
            int r1 = r0.f14013p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14013p = r1
            goto L18
        L13:
            r.c r0 = new r.c
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f14012o
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f14013p
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            s0.z r8 = r0.f14011n
            e3.d.a0(r9)
            goto L41
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            e3.d.a0(r9)
        L34:
            r0.f14011n = r8
            r0.f14013p = r3
            s0.i r9 = s0.EnumC1474i.f14627o
            java.lang.Object r9 = r8.c(r9, r0)
            if (r9 != r1) goto L41
            goto L6e
        L41:
            s0.h r9 = (s0.C1473h) r9
            int r2 = r9.f14624b
            r2 = r2 & 66
            if (r2 == 0) goto L34
            java.util.List r9 = r9.f14623a
            int r2 = r9.size()
            r4 = 0
            r5 = r4
        L51:
            if (r5 >= r2) goto L6a
            java.lang.Object r6 = r9.get(r5)
            s0.q r6 = (s0.q) r6
            boolean r7 = r6.b()
            if (r7 != 0) goto L34
            boolean r7 = r6.f14645h
            if (r7 != 0) goto L34
            boolean r6 = r6.f14641d
            if (r6 == 0) goto L34
            int r5 = r5 + 1
            goto L51
        L6a:
            java.lang.Object r1 = r9.get(r4)
        L6e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.l.n(s0.z, s3.d):java.lang.Object");
    }

    public static void o(SpannableStringBuilder spannableStringBuilder, Object obj, int i5, int i6) {
        for (Object obj2 : spannableStringBuilder.getSpans(i5, i6, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i5 && spannableStringBuilder.getSpanEnd(obj2) == i6 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i5, i6, 33);
    }

    public static List p(int... iArr) {
        return iArr.length == 0 ? Collections.emptyList() : new C0711b(iArr, 0, iArr.length);
    }

    public static C1362b q(C1362b c1362b) {
        c1362b.i();
        c1362b.f13977p = true;
        return c1362b.f13976o > 0 ? c1362b : C1362b.f13974q;
    }

    public static int r(long j5) {
        int i5 = (int) j5;
        m4.l.k(((long) i5) == j5, "Out of range: %s", j5);
        return i5;
    }

    public static final void s(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                AvatarComponents.k(th, th2);
            }
        }
    }

    public static InterfaceC0341a0 t() {
        return C0346d.Q(o3.z.f13166a, N.V.f5592p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] u(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i5 = 0; i5 < iArr.length; i5++) {
            jArr[i5] = iArr[i5];
        }
        return jArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InterfaceC1488d v(B3.e eVar, Object obj, InterfaceC1488d interfaceC1488d) {
        C3.l.f(eVar, "<this>");
        C3.l.f(interfaceC1488d, "completion");
        if (eVar instanceof AbstractC1540a) {
            return ((AbstractC1540a) eVar).create(obj, interfaceC1488d);
        }
        InterfaceC1493i context = interfaceC1488d.getContext();
        return context == C1494j.f14697n ? new t3.b(eVar, obj, interfaceC1488d) : new t3.c(interfaceC1488d, context, eVar, obj);
    }

    public static C1362b x() {
        return new C1362b(10);
    }

    public static int y(String str, int i5, int i6, boolean z4) {
        while (i5 < i6) {
            char charAt = str.charAt(i5);
            if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || ('0' <= charAt && charAt < ':') || (('a' <= charAt && charAt < '{') || (('A' <= charAt && charAt < '[') || charAt == ':'))) == (!z4)) {
                return i5;
            }
            i5++;
        }
        return i6;
    }

    public static final boolean z(int i5, int i6) {
        return i5 == i6;
    }

    public abstract C0182k C();

    public Object D(int i5) {
        Object invoke;
        C1706g l5 = C().l(i5);
        int i6 = i5 - l5.f16591a;
        B3.c key = ((InterfaceC1718s) l5.f16593c).getKey();
        return (key == null || (invoke = key.invoke(Integer.valueOf(i6))) == null) ? new C1704e(i5) : invoke;
    }

    public abstract d.F E(Context context, Object obj);

    public abstract void H(Throwable th);

    public abstract void I(D2.a aVar);

    public abstract Object K(Intent intent, int i5);

    public abstract Intent w(Context context, Object obj);
}
