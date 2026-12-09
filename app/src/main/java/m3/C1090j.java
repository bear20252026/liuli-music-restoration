/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.C1090j
 */
package m3;

import N.C0346d;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import a.AbstractC0474a;
import com.liuli.music.data.UiPreset;
import f1.AbstractC0703a;
import java.util.List;
import n3.AppTheme;
import n3.C1156a;
import n3.C1159d;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1575v;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: m3.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1090j implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ UiPreset f12432n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f12433o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1159d f12434p;

    public C1090j(UiPreset uiPreset, boolean z4, C1159d c1159d) {
        this.f12432n = uiPreset;
        this.f12433o = z4;
        this.f12434p = c1159d;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C0372q c0372q = (C0372q) obj2;
        int intValue = ((Number) obj3).intValue();
        C3.l.f((v.r) obj, "$this$GlassBox");
        if ((intValue & 17) == 16 && c0372q.D()) {
            c0372q.S();
        } else {
            Z.l lVar = Z.l.f7932b;
            float f5 = 12;
            Z.o k5 = androidx.compose.foundation.layout.a.k(lVar, 14, f5);
            v.Q a5 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q, 48);
            int i5 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, k5);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            boolean z4 = c0372q.f5680a instanceof InterfaceC0348e;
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
            C1755h c1755h = C1756i.f17174e;
            C0346d.Y(c1755h, c0372q, a5);
            C1755h c1755h2 = C1756i.f17173d;
            C0346d.Y(c1755h2, c0372q, n5);
            C1755h c1755h3 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i5))) {
                AbstractC0703a.l(i5, c0372q, i5, c1755h3);
            }
            C1755h c1755h4 = C1756i.f17172c;
            C0346d.Y(c1755h4, c0372q, d5);
            Z.o n6 = AbstractC0474a.n(androidx.compose.foundation.layout.d.k(lVar, 34), B.e.f338a);
            List list = AppTheme.f12780a;
            UiPreset uiPreset = this.f12432n;
            int accentIndex = uiPreset.getAccentIndex();
            AbstractC1569o.a(androidx.compose.foundation.a.b(n6, ((C1156a) ((accentIndex < 0 || accentIndex >= list.size()) ? (C1156a) list.get(0) : list.get(accentIndex))).f12760b, g0.L.f9599a), c0372q, 0);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.n(lVar, f5));
            Z.o a6 = v.S.a(1.0f);
            C1575v a7 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, 0);
            int i6 = c0372q.f5679P;
            InterfaceC0365m0 n7 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q, a6);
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
            C0346d.Y(c1755h, c0372q, a7);
            C0346d.Y(c1755h2, c0372q, n7);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                AbstractC0703a.l(i6, c0372q, i6, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d6);
            String label = uiPreset.getLabel();
            boolean z5 = this.f12433o;
            C1159d c1159d = this.f12434p;
            K.O1.b(label, null, z5 ? c1159d.f12769b : c1159d.f12771d, E3.a.V(15), null, M0.k.f5263t, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 199680, 0, 131026);
            K.O1.b(uiPreset.getDesc(), null, c1159d.f12773f, E3.a.V(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3072, 0, 131058);
            c0372q.q(true);
            c0372q.X(730536021);
            if (z5) {
                K.L.a(android.support.v4.media.session.b.r(), null, null, c1159d.f12769b, c0372q, 48, 4);
            }
            c0372q.q(false);
            c0372q.q(true);
        }
        return o3.z.f13166a;
    }
}
