/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.C1134y
 */
package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import a4.ShareCardBuilder;
import com.liuli.music.data.Catalog;
import com.liuli.music.data.StyleDef;
import f1.AbstractC0703a;
import java.util.Iterator;
import java.util.List;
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

/* renamed from: m3.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1134y implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12623n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12624o;

    public C1134y(int i5, k3.w0 w0Var) {
        this.f12623n = i5;
        this.f12624o = w0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6, types: [a4.v, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v1, types: [N.q] */
    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        ?? r8 = (C0372q) obj2;
        int intValue = ((Number) obj3).intValue();
        C3.l.f((C1597d) obj, "$this$item");
        if ((intValue & 17) == 16 && r8.D()) {
            r8.S();
        } else {
            Z.l lVar = Z.l.f7932b;
            Z.o l5 = androidx.compose.foundation.layout.a.l(lVar, 16, 0.0f, 2);
            float f5 = 12;
            int i5 = 6;
            C1575v a5 = AbstractC1573t.a(AbstractC1564j.g(f5), Z.b.f7920z, r8, 6);
            int i6 = r8.f5679P;
            InterfaceC0365m0 n5 = r8.n();
            Z.o d5 = Z.a.d(r8, l5);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            boolean z4 = r8.f5680a instanceof InterfaceC0348e;
            if (!z4) {
                C0346d.K();
                throw null;
            }
            r8.b0();
            if (r8.f5678O) {
                r8.m(c1761n);
            } else {
                r8.k0();
            }
            C0346d.Y(C1756i.f17174e, r8, a5);
            C0346d.Y(C1756i.f17173d, r8, n5);
            C1755h c1755h = C1756i.f17175f;
            if (r8.f5678O || !C3.l.a(r8.N(), Integer.valueOf(i6))) {
                AbstractC0703a.l(i6, r8, i6, c1755h);
            }
            C0346d.Y(C1756i.f17172c, r8, d5);
            r8.X(1299833983);
            List<StyleDef> styles = Catalog.INSTANCE.getStyles();
            int i7 = this.f12623n;
            Iterator it = AbstractC1306n.h0(styles, i7).iterator();
            while (true) {
                boolean z5 = false;
                if (!it.hasNext()) {
                    r8.q(false);
                    r8.q(true);
                    break;
                }
                List<StyleDef> list = (List) it.next();
                v.Q a6 = v.P.a(AbstractC1564j.g(f5), Z.b.f7917w, r8, i5);
                int i8 = r8.f5679P;
                InterfaceC0365m0 n6 = r8.n();
                Z.o d6 = Z.a.d(r8, lVar);
                InterfaceC1757j.f17178l.getClass();
                C1761n c1761n2 = C1756i.f17171b;
                if (!z4) {
                    C0346d.K();
                    throw null;
                }
                r8.b0();
                if (r8.f5678O) {
                    r8.m(c1761n2);
                } else {
                    r8.k0();
                }
                C0346d.Y(C1756i.f17174e, r8, a6);
                C0346d.Y(C1756i.f17173d, r8, n6);
                C1755h c1755h2 = C1756i.f17175f;
                if (r8.f5678O || !C3.l.a(r8.N(), Integer.valueOf(i8))) {
                    AbstractC0703a.l(i8, r8, i8, c1755h2);
                }
                C0346d.Y(C1756i.f17172c, r8, d6);
                r8.X(1400113284);
                for (StyleDef styleDef : list) {
                    Z.o a7 = v.S.a(1.0f);
                    InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, z5);
                    int i9 = r8.f5679P;
                    InterfaceC0365m0 n7 = r8.n();
                    Z.o d7 = Z.a.d(r8, a7);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n3 = C1756i.f17171b;
                    if (!z4) {
                        C0346d.K();
                        throw null;
                    }
                    r8.b0();
                    if (r8.f5678O) {
                        r8.m(c1761n3);
                    } else {
                        r8.k0();
                    }
                    C0346d.Y(C1756i.f17174e, r8, e5);
                    C0346d.Y(C1756i.f17173d, r8, n7);
                    C1755h c1755h3 = C1756i.f17175f;
                    if (r8.f5678O || !C3.l.a(r8.N(), Integer.valueOf(i9))) {
                        AbstractC0703a.l(i9, r8, i9, c1755h3);
                    }
                    C0346d.Y(C1756i.f17172c, r8, d7);
                    r8.X(-1853550652);
                    k3.w0 w0Var = this.f12624o;
                    boolean i10 = r8.i(w0Var) | r8.g(styleDef);
                    B3.a N4 = r8.N();
                    if (i10 || N4 == C0364m.f5651a) {
                        N4 = new ShareCardBuilder(w0Var, 11, styleDef);
                        r8.h0(N4);
                    }
                    r8.q(z5);
                    e3.g.m(styleDef, true, N4, r8, 48, 0);
                    r8.q(true);
                    z5 = z5;
                }
                boolean z6 = z5;
                r8.q(z6);
                r8.X(1400119538);
                int size = i7 - list.size();
                for (int i11 = z6 ? 1 : 0; i11 < size; i11++) {
                    AbstractC1557c.b(r8, v.S.a(1.0f));
                }
                r8.q(z6);
                r8.q(true);
                i5 = 6;
            }
        }
        return o3.z.f13166a;
    }
}
