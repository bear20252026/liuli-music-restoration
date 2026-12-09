/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.C1118s1
 */
package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import com.liuli.music.data.DownloadedSong;
import com.liuli.music.data.LibraryData;
import com.liuli.music.data.Song;
import f1.AbstractC0703a;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import n3.C1159d;
import p3.AbstractC1306n;
import v.AbstractC1564j;
import v.AbstractC1573t;
import v.C1575v;
import w.C1597d;
import y0.C1755h;
import y0.C1756i;
import y0.InterfaceC1757j;

/* renamed from: m3.s1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1118s1 extends C3.m implements B3.g {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ List f12548o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f12549p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12550q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12551r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ String f12552s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ List f12553t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12554u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12555v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12556w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ C1159d f12557x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1118s1(List list, String str, InterfaceC0341a0 interfaceC0341a0, k3.w0 w0Var, String str2, List list2, InterfaceC0341a0 interfaceC0341a02, InterfaceC0341a0 interfaceC0341a03, InterfaceC0341a0 interfaceC0341a04, C1159d c1159d) {
        super(4);
        this.f12548o = list;
        this.f12549p = str;
        this.f12550q = interfaceC0341a0;
        this.f12551r = w0Var;
        this.f12552s = str2;
        this.f12553t = list2;
        this.f12554u = interfaceC0341a02;
        this.f12555v = interfaceC0341a03;
        this.f12556w = interfaceC0341a04;
        this.f12557x = c1159d;
    }

    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        int i5;
        boolean z4;
        boolean z5;
        Object obj5 = (C1597d) obj;
        int intValue = ((Number) obj2).intValue();
        C0372q c0372q = (C0372q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i5 = (c0372q.g(obj5) ? 4 : 2) | intValue2;
        } else {
            i5 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i5 |= c0372q.e(intValue) ? 32 : 16;
        }
        if ((i5 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            Song song = (Song) this.f12548o.get(intValue);
            c0372q.X(-298496985);
            String str = this.f12549p;
            DownloadedSong downloadedSong = C3.l.a(str, "downloads") ? (DownloadedSong) AbstractC1306n.o0(intValue, ((LibraryData) this.f12550q.getValue()).getDownloads()) : null;
            Z.l lVar = Z.l.f7932b;
            C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, 0);
            int i6 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, lVar);
            InterfaceC1757j.f17178l.getClass();
            B3.a aVar = C1756i.f17171b;
            boolean z6 = c0372q.f5680a instanceof InterfaceC0348e;
            if (!z6) {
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
            C0346d.Y(c1755h, c0372q, a5);
            C1755h c1755h2 = C1756i.f17173d;
            C0346d.Y(c1755h2, c0372q, n5);
            C1755h c1755h3 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                AbstractC0703a.l(i6, c0372q, i6, c1755h3);
            }
            C1755h c1755h4 = C1756i.f17172c;
            C0346d.Y(c1755h4, c0372q, d5);
            Integer valueOf = Integer.valueOf(intValue + 1);
            Song song2 = (Song) this.f12554u.getValue();
            boolean a6 = C3.l.a(song2 != null ? song2.getKey() : null, song.getKey());
            boolean booleanValue = ((Boolean) this.f12555v.getValue()).booleanValue();
            boolean contains = ((Set) this.f12556w.getValue()).contains(song.getKey());
            c0372q.X(1258159471);
            k3.w0 w0Var = this.f12551r;
            boolean i7 = c0372q.i(w0Var) | c0372q.i(song) | c0372q.g(str);
            String str2 = this.f12552s;
            boolean g5 = i7 | c0372q.g(str2);
            Object N4 = c0372q.N();
            Object obj6 = C0364m.f5651a;
            if (g5 || N4 == obj6) {
                N4 = new l3.c0(w0Var, song, str, str2);
                c0372q.h0(N4);
            }
            B3.a aVar2 = (B3.a) N4;
            c0372q.q(false);
            c0372q.X(1258162354);
            Object obj7 = this.f12553t;
            boolean i8 = ((((i5 & 112) ^ 48) > 32 && c0372q.e(intValue)) || (i5 & 48) == 32) | c0372q.i(obj7);
            Object N5 = c0372q.N();
            if (i8 || N5 == obj6) {
                N5 = new C1085h0(intValue, 1, obj7);
                c0372q.h0(N5);
            }
            c0372q.q(false);
            e3.f.g(song, null, valueOf, a6, booleanValue, contains, false, aVar2, (B3.a) N5, c0372q, 0, 66);
            c0372q.X(1258164573);
            if (downloadedSong != null) {
                Z.o n6 = androidx.compose.foundation.layout.a.n(lVar, 106, 0.0f, 0.0f, 4, 6);
                z4 = false;
                v.Q a7 = v.P.a(AbstractC1564j.f15674a, Z.b.f7917w, c0372q, 0);
                int i9 = c0372q.f5679P;
                InterfaceC0365m0 n7 = c0372q.n();
                Z.o d6 = Z.a.d(c0372q, n6);
                if (!z6) {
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
                C0346d.Y(c1755h2, c0372q, n7);
                if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i9))) {
                    AbstractC0703a.l(i9, c0372q, i9, c1755h3);
                }
                C0346d.Y(c1755h4, c0372q, d6);
                String label = downloadedSong.getQuality().getLabel();
                C1159d c1159d = this.f12557x;
                e3.d.x(label, c1159d.f12769b, false, c0372q, 0);
                String upperCase = downloadedSong.getExt().toUpperCase(Locale.ROOT);
                C3.l.e(upperCase, "toUpperCase(...)");
                e3.d.x(upperCase, c1159d.f12772e, false, c0372q, 0);
                z5 = true;
                e3.d.x(String.format("%.1f MB", Arrays.copyOf(new Object[]{Float.valueOf((((float) downloadedSong.getSize()) / 1024.0f) / 1024.0f)}, 1)), c1159d.f12773f, false, c0372q, 0);
                c0372q.q(true);
            } else {
                z4 = false;
                z5 = true;
            }
            B1.s.q(c0372q, z4, z5, z4);
        }
        return o3.z.f13166a;
    }
}
