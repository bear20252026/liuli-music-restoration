/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】l3.C0959a0
 */
package l3;

import K.I0;
import K.O1;
import N.C0346d;
import N.C0351f0;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N.U0;
import a4.ShareCardBuilder;
import com.liuli.music.data.AppSettings;
import f1.AbstractC0703a;
import java.util.Iterator;
import java.util.List;
import m3.C1084h;
import m3.C1130w1;
import n3.C1159d;
import p3.AbstractC1307o;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1573t;
import v.C1575v;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: l3.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0959a0 implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11193n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f11194o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f11195p;

    public /* synthetic */ C0959a0(Object obj, int i5, Object obj2) {
        this.f11193n = i5;
        this.f11194o = obj;
        this.f11195p = obj2;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11193n) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    O1.b((String) this.f11194o, null, ((C1159d) this.f11195p).f12773f, E3.a.V(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3072, 0, 131058);
                }
                return o3.z.f13166a;
            case 1:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    for (String str : (List) this.f11194o) {
                        c0372q2.X(-833940137);
                        k3.w0 w0Var = (k3.w0) this.f11195p;
                        boolean i5 = c0372q2.i(w0Var) | c0372q2.g(str);
                        Object N4 = c0372q2.N();
                        if (i5 || N4 == C0364m.f5651a) {
                            N4 = new ShareCardBuilder(w0Var, 12, str);
                            c0372q2.h0(N4);
                        }
                        c0372q2.q(false);
                        w0.f(str, false, null, (B3.a) N4, c0372q2, 48);
                    }
                }
                return o3.z.f13166a;
            case 2:
                C0372q c0372q3 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    Z.l lVar = Z.l.f7932b;
                    C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q3, 0);
                    int i6 = c0372q3.f5679P;
                    InterfaceC0365m0 n5 = c0372q3.n();
                    Z.o d5 = Z.a.d(c0372q3, lVar);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n = C1756i.f17171b;
                    if (!(c0372q3.f5680a instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q3.b0();
                    if (c0372q3.f5678O) {
                        c0372q3.m(c1761n);
                    } else {
                        c0372q3.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q3, a5);
                    C0346d.Y(C1756i.f17173d, c0372q3, n5);
                    C1755h c1755h = C1756i.f17175f;
                    if (c0372q3.f5678O || !C3.l.a(c0372q3.N(), Integer.valueOf(i6))) {
                        AbstractC0703a.l(i6, c0372q3, i6, c1755h);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q3, d5);
                    InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) this.f11194o;
                    String str2 = (String) interfaceC0341a0.getValue();
                    c0372q3.X(1443493988);
                    Object N5 = c0372q3.N();
                    N.V v4 = C0364m.f5651a;
                    if (N5 == v4) {
                        N5 = new I(6, interfaceC0341a0);
                        c0372q3.h0(N5);
                    }
                    c0372q3.q(false);
                    I0.a(str2, (B3.c) N5, null, false, false, null, m3.G.f11987d, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, null, w0.z(c0372q3), c0372q3, 1572912, 12582912, 0, 4063164);
                    AbstractC1557c.b(c0372q3, androidx.compose.foundation.layout.d.f(lVar, 8));
                    InterfaceC0341a0 interfaceC0341a02 = (InterfaceC0341a0) this.f11195p;
                    String str3 = (String) interfaceC0341a02.getValue();
                    c0372q3.X(1443499970);
                    Object N6 = c0372q3.N();
                    if (N6 == v4) {
                        N6 = new I(7, interfaceC0341a02);
                        c0372q3.h0(N6);
                    }
                    c0372q3.q(false);
                    I0.a(str3, (B3.c) N6, null, false, false, null, m3.G.f11988e, null, null, null, null, null, null, false, null, null, null, false, 0, 0, null, null, w0.z(c0372q3), c0372q3, 1572912, 0, 0, 4194236);
                    c0372q3.q(true);
                }
                return o3.z.f13166a;
            case 3:
                C0372q c0372q4 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q4.D()) {
                    c0372q4.S();
                } else {
                    K.P.e((B3.a) this.f11194o, null, false, null, null, null, null, null, null, V.f.b(-2127301467, new C1084h((C1159d) this.f11195p, 9), c0372q4), c0372q4, 805306368, 510);
                }
                return o3.z.f13166a;
            case 4:
                C0372q c0372q5 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q5.D()) {
                    c0372q5.S();
                } else {
                    for (String str4 : (List) this.f11194o) {
                        c0372q5.X(809221270);
                        B3.c cVar = (B3.c) this.f11195p;
                        boolean g5 = c0372q5.g(cVar) | c0372q5.g(str4);
                        Object N7 = c0372q5.N();
                        if (g5 || N7 == C0364m.f5651a) {
                            N7 = new ShareCardBuilder(cVar, 19, str4);
                            c0372q5.h0(N7);
                        }
                        c0372q5.q(false);
                        w0.f(str4, false, null, (B3.a) N7, c0372q5, 48);
                    }
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q6 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q6.D()) {
                    c0372q6.S();
                } else {
                    Iterator it = AbstractC1307o.W(256, 512, 1024, 2048, 4096).iterator();
                    while (it.hasNext()) {
                        int intValue = ((Number) it.next()).intValue();
                        String e5 = intValue >= 1024 ? AbstractC0703a.e(intValue / 1024, " GB") : AbstractC0703a.e(intValue, " MB");
                        boolean z4 = intValue == ((AppSettings) ((U0) this.f11194o).getValue()).getCacheLimitMb();
                        c0372q6.X(1594107772);
                        boolean e6 = c0372q6.e(intValue);
                        Object N8 = c0372q6.N();
                        if (e6 || N8 == C0364m.f5651a) {
                            N8 = new C1130w1(intValue, (C0351f0) this.f11195p, 1);
                            c0372q6.h0(N8);
                        }
                        c0372q6.q(false);
                        w0.f(e5, z4, null, (B3.a) N8, c0372q6, 0);
                    }
                }
                return o3.z.f13166a;
        }
    }
}
