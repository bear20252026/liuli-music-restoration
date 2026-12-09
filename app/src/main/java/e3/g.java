/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】通用 UI 组件集合
 * 【原始类名】e3.g
 */
package e3;

import C3.l;
import K.C0241g;
import K.O1;
import N.AbstractC0371p0;
import N.C0346d;
import N.C0351f0;
import N.C0357i0;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.C0387y;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N.V;
import N3.InterfaceC0417w;
import T0.k;
import X.AbstractC0472g;
import X.s;
import X.t;
import X.y;
import Z.o;
import a.AbstractC0474a;
import a4.ShareCardBuilder;
import com.liuli.music.data.Catalog;
import com.liuli.music.data.ModelsKt;
import com.liuli.music.data.PlaylistInfo;
import com.liuli.music.data.UiLayout;
import e4.PlaylistImportScreen;
import e4.B;
import f0.AbstractC0697a;
import f0.C0701e;
import f1.AbstractC0703a;
import g0.C0743u;
import g0.L;
import g3.C0756d;
import g3.n;
import i3.ServiceLocator;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Pattern;
import k3.C0902M;
import k3.C0911a;
import k3.w0;
import k3.x0;
import l3.C0972n;
import m.AbstractC0990D;
import m.x;
import m0.C1025e;
import m3.C1064a0;
import m3.C1069c;
import m3.O;
import m3.Q;
import m3.T;
import n3.AbstractC1157b;
import n3.AppTheme;
import n3.C1158c;
import n3.C1159d;
import o.AbstractC1186Z;
import o.C1171J;
import o.C1172K;
import o.C1184X;
import o.C1192f;
import o.C1193g;
import o.C1194h;
import o.C1196j;
import o.C1200n;
import o.C1201o;
import o.C1210x;
import p.C0;
import p.C1272x;
import p.q0;
import p.v0;
import p.z0;
import p3.AbstractC1304l;
import p3.AbstractC1306n;
import r.C1370d;
import r4.C1392h;
import r4.C1395k;
import s.C1415b;
import s.C1439n;
import s.EnumC1418c0;
import s.Z;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1575v;
import v.InterfaceC1560f;
import v.P;
import v.S;
import w.AbstractC1593A;
import w.C1596c;
import w0.AbstractC1622P;
import w0.C1641k;
import w0.InterfaceC1616J;
import x.C1681B;
import x.C1683D;
import x.C1684E;
import x.C1715p;
import x.C1724y;
import x.InterfaceC1716q;
import y.C1739d;
import y.C1745j;
import y.C1746k;
import y.H;
import y.I;
import y.m;
import y.v;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public abstract class g {
    public static final C1745j C(C1681B c1681b, int i5, long j5, v vVar, long j6, Z.f fVar, k kVar, boolean z4, int i6) {
        return new C1745j(i5, i6, c1681b.b(j5, i5), j6, vVar.b(i5), fVar, kVar, z4);
    }

    public static final String D(C3.f fVar) {
        String str;
        Class cls = fVar.f1290a;
        l.f(cls, "jClass");
        String str2 = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        boolean isArray = cls.isArray();
        HashMap hashMap = C3.f.f1288c;
        if (!isArray) {
            String str3 = (String) hashMap.get(cls.getName());
            return str3 == null ? cls.getCanonicalName() : str3;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (str = (String) hashMap.get(componentType.getName())) != null) {
            str2 = str.concat("Array");
        }
        return str2 == null ? "kotlin.Array" : str2;
    }

    public static final boolean E(C0701e c0701e) {
        float b5 = AbstractC0697a.b(c0701e.f9525e);
        long j5 = c0701e.f9525e;
        if (b5 == AbstractC0697a.c(j5)) {
            float b6 = AbstractC0697a.b(j5);
            long j6 = c0701e.f9526f;
            if (b6 == AbstractC0697a.b(j6) && AbstractC0697a.b(j5) == AbstractC0697a.c(j6)) {
                float b7 = AbstractC0697a.b(j5);
                long j7 = c0701e.f9527g;
                if (b7 == AbstractC0697a.b(j7) && AbstractC0697a.b(j5) == AbstractC0697a.c(j7)) {
                    float b8 = AbstractC0697a.b(j5);
                    long j8 = c0701e.f9528h;
                    if (b8 == AbstractC0697a.b(j8) && AbstractC0697a.b(j5) == AbstractC0697a.c(j8)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final o F(o oVar, InterfaceC1716q interfaceC1716q, C1415b c1415b, boolean z4, k kVar, EnumC1418c0 enumC1418c0, boolean z5, C0372q c0372q, int i5) {
        if (!z5) {
            c0372q.X(-1890658823);
            c0372q.q(false);
            return oVar;
        }
        c0372q.X(-1890632411);
        boolean z6 = true;
        boolean z7 = ((((i5 & 112) ^ 48) > 32 && c0372q.g(interfaceC1716q)) || (i5 & 48) == 32) | ((((i5 & 896) ^ 384) > 256 && c0372q.g(c1415b)) || (i5 & 384) == 256) | ((((i5 & 7168) ^ 3072) > 2048 && c0372q.h(z4)) || (i5 & 3072) == 2048) | ((((57344 & i5) ^ 24576) > 16384 && c0372q.g(kVar)) || (i5 & 24576) == 16384);
        if ((((458752 & i5) ^ 196608) <= 131072 || !c0372q.g(enumC1418c0)) && (i5 & 196608) != 131072) {
            z6 = false;
        }
        boolean z8 = z7 | z6;
        Object N4 = c0372q.N();
        if (z8 || N4 == C0364m.f5651a) {
            N4 = new C1715p(interfaceC1716q, c1415b, z4, kVar, enumC1418c0);
            c0372q.h0(N4);
        }
        o i6 = oVar.i((C1715p) N4);
        c0372q.q(false);
        return i6;
    }

    public static final C1210x I(C1171J c1171j, C1172K c1172k) {
        return new C1210x(c1171j, c1172k, 0.0f, new C1184X(true, C1194h.f12926p));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(java.io.Serializable r17, Z.o r18, B3.c r19, Z.c r20, java.lang.String r21, B3.c r22, V.a r23, N.C0372q r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e3.g.a(java.io.Serializable, Z.o, B3.c, Z.c, java.lang.String, B3.c, V.a, N.q, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    public static final void b(v0 v0Var, o oVar, B3.c cVar, Z.c cVar2, B3.c cVar3, V.a aVar, C0372q c0372q, int i5) {
        int i6;
        C1201o c1201o;
        x xVar;
        s sVar;
        Object obj;
        C1201o c1201o2;
        ?? r13;
        int i7;
        c0372q.Z(-114689412);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(v0Var) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(oVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(cVar) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0372q.g(cVar2) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0372q.i(cVar3) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i6 |= c0372q.i(aVar) ? 131072 : 65536;
        }
        if ((74899 & i6) == 74898 && c0372q.D()) {
            c0372q.S();
        } else {
            int i8 = i6 & 14;
            boolean z4 = i8 == 4;
            Object N4 = c0372q.N();
            Object obj2 = C0364m.f5651a;
            if (z4 || N4 == obj2) {
                N4 = new C1201o(v0Var, cVar2);
                c0372q.h0(N4);
            }
            C1201o c1201o3 = (C1201o) N4;
            boolean z5 = i8 == 4;
            Object N5 = c0372q.N();
            Object obj3 = N5;
            if (z5 || N5 == obj2) {
                Object[] objArr = {v0Var.f13531a.a()};
                s sVar2 = new s();
                sVar2.addAll(AbstractC1304l.U(objArr));
                c0372q.h0(sVar2);
                obj3 = sVar2;
            }
            s sVar3 = (s) obj3;
            boolean z6 = i8 == 4;
            Object N6 = c0372q.N();
            if (z6 || N6 == obj2) {
                long[] jArr = AbstractC0990D.f11539a;
                N6 = new x();
                c0372q.h0(N6);
            }
            x xVar2 = (x) N6;
            boolean contains = sVar3.contains(v0Var.f13531a.a());
            W1.d dVar = v0Var.f13531a;
            if (!contains) {
                sVar3.clear();
                sVar3.add(dVar.a());
            }
            Object a5 = dVar.a();
            C0357i0 c0357i0 = v0Var.f13534d;
            if (l.a(a5, c0357i0.getValue())) {
                if (sVar3.size() != 1 || !l.a(sVar3.get(0), dVar.a())) {
                    sVar3.clear();
                    sVar3.add(dVar.a());
                }
                if (xVar2.f11634e != 1 || xVar2.b(dVar.a())) {
                    xVar2.a();
                }
                c1201o3.f12942b = cVar2;
            }
            if (l.a(dVar.a(), c0357i0.getValue()) || sVar3.contains(c0357i0.getValue())) {
                c1201o = c1201o3;
            } else {
                ListIterator listIterator = sVar3.listIterator();
                int i9 = 0;
                while (true) {
                    y yVar = (y) listIterator;
                    ListIterator listIterator2 = listIterator;
                    if (!yVar.hasNext()) {
                        c1201o = c1201o3;
                        i7 = -1;
                        i9 = -1;
                        break;
                    }
                    Object invoke = cVar3.invoke(yVar.next());
                    c1201o = c1201o3;
                    if (l.a(invoke, cVar3.invoke(c0357i0.getValue()))) {
                        i7 = -1;
                        break;
                    } else {
                        i9++;
                        c1201o3 = c1201o;
                        listIterator = listIterator2;
                    }
                }
                if (i9 == i7) {
                    sVar3.add(c0357i0.getValue());
                } else {
                    sVar3.set(i9, c0357i0.getValue());
                }
            }
            if (xVar2.b(c0357i0.getValue()) && xVar2.b(dVar.a())) {
                c0372q.X(915535767);
                c0372q.q(false);
                xVar = xVar2;
                sVar = sVar3;
                obj = obj2;
                r13 = 0;
                c1201o2 = c1201o;
            } else {
                boolean z7 = false;
                c0372q.X(912931457);
                xVar2.a();
                int size = sVar3.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj4 = sVar3.get(i10);
                    x xVar3 = xVar2;
                    s sVar4 = sVar3;
                    C1201o c1201o4 = c1201o;
                    xVar3.i(obj4, V.f.b(885640742, new C1192f(v0Var, obj4, cVar, c1201o4, sVar4, aVar), c0372q));
                    i10++;
                    xVar2 = xVar3;
                    obj2 = obj2;
                    z7 = z7;
                    sVar3 = sVar4;
                    c1201o = c1201o4;
                }
                xVar = xVar2;
                sVar = sVar3;
                obj = obj2;
                boolean z8 = z7;
                c1201o2 = c1201o;
                c0372q.q(z8);
                r13 = z8;
            }
            C1201o c1201o5 = c1201o2;
            boolean g5 = c0372q.g(v0Var.f()) | c0372q.g(c1201o5);
            Object N7 = c0372q.N();
            if (g5 || N7 == obj) {
                N7 = (C1210x) cVar.invoke(c1201o5);
                c0372q.h0(N7);
            }
            C1210x c1210x = (C1210x) N7;
            c1201o5.getClass();
            boolean g6 = c0372q.g(c1201o5);
            Object N8 = c0372q.N();
            if (g6 || N8 == obj) {
                N8 = C0346d.Q(Boolean.FALSE, V.f5595s);
                c0372q.h0(N8);
            }
            InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) N8;
            InterfaceC0341a0 U4 = C0346d.U(c1210x.f12977d, c0372q);
            v0 v0Var2 = c1201o5.f12941a;
            if (l.a(v0Var2.f13531a.a(), v0Var2.f13534d.getValue())) {
                interfaceC0341a0.setValue(Boolean.FALSE);
            } else if (U4.getValue() != null) {
                interfaceC0341a0.setValue(Boolean.TRUE);
            }
            boolean booleanValue = ((Boolean) interfaceC0341a0.getValue()).booleanValue();
            o oVar2 = Z.l.f7932b;
            if (booleanValue) {
                c0372q.X(249037309);
                q0 a6 = z0.a(c1201o5.f12941a, C0.f13189h, null, c0372q, 0, 2);
                boolean g7 = c0372q.g(a6);
                Object N9 = c0372q.N();
                if (g7 || N9 == obj) {
                    C1184X c1184x = (C1184X) U4.getValue();
                    if (c1184x == null || c1184x.f12875a) {
                        oVar2 = AbstractC0474a.o(oVar2);
                    }
                    N9 = oVar2.i(new C1200n(c1201o5, a6, U4));
                    c0372q.h0(N9);
                }
                oVar2 = (o) N9;
                c0372q.q(r13);
            } else {
                c0372q.X(249353726);
                c0372q.q(r13);
            }
            o i11 = oVar.i(oVar2);
            Object N10 = c0372q.N();
            if (N10 == obj) {
                N10 = new C1196j(c1201o5);
                c0372q.h0(N10);
            }
            C1196j c1196j = (C1196j) N10;
            int i12 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            o d5 = Z.a.d(c0372q, i11);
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
            C0346d.Y(C1756i.f17174e, c0372q, c1196j);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i12))) {
                AbstractC0703a.l(i12, c0372q, i12, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            c0372q.X(-1491001814);
            int size2 = sVar.size();
            int i13 = r13;
            while (i13 < size2) {
                s sVar5 = sVar;
                Object obj5 = sVar5.get(i13);
                c0372q.T(cVar3.invoke(obj5), 1908315325, null, r13);
                B3.e eVar = (B3.e) xVar.e(obj5);
                if (eVar == null) {
                    c0372q.X(-971711888);
                } else {
                    c0372q.X(1908317105);
                    eVar.invoke(c0372q, Integer.valueOf((int) r13));
                }
                c0372q.q(r13);
                c0372q.q(r13);
                i13++;
                sVar = sVar5;
            }
            c0372q.q(r13);
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1193g(v0Var, oVar, cVar, cVar2, cVar3, aVar, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v26 */
    public static final void c(final int i5, C0372q c0372q, final boolean z4) {
        int i6;
        m mVar;
        androidx.compose.foundation.layout.b bVar;
        Throwable th;
        final int i7;
        final ?? r02;
        boolean z5;
        c0372q.Z(-1281221150);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.h(z4) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i6 & 3) == 2 && c0372q.D()) {
            c0372q.S();
            i7 = 1;
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            UiLayout uiLayout = (UiLayout) c0372q.l(AppTheme.f12782c);
            C1158c c1158c = (C1158c) c0372q.l(AbstractC1157b.f12762a);
            w0 w0Var = (w0) c0372q.l(x0.f10956a);
            InterfaceC0341a0 w4 = C0346d.w(ServiceLocator.d().getBanners(), c0372q);
            Object N4 = c0372q.N();
            V v4 = C0364m.f5651a;
            if (N4 == v4) {
                C0387y c0387y = new C0387y(C0346d.B(c0372q));
                c0372q.h0(c0387y);
                N4 = c0387y;
            }
            InterfaceC0417w interfaceC0417w = ((C0387y) N4).f5790n;
            float k5 = m4.d.k(uiLayout.getBannerRatio(), 2.7f);
            float bannerCornerDp = uiLayout.getBannerCornerDp();
            int i8 = c1158c.f12766d;
            if (i8 >= 780) {
                int i9 = i8 - 120;
                if (i9 < 520) {
                    i9 = 520;
                }
                mVar = new y.l(((T0.e) m4.d.s(new T0.e(i9 * 0.56f), new T0.e(420), new T0.e(580))).f7195n);
            } else {
                mVar = C1746k.f16888a;
            }
            c0372q.X(695120783);
            boolean isEmpty = ((List) w4.getValue()).isEmpty();
            androidx.compose.foundation.layout.b bVar2 = androidx.compose.foundation.layout.b.f8350a;
            Z.g gVar = Z.b.f7908n;
            Z.l lVar = Z.l.f7932b;
            InterfaceC0348e interfaceC0348e = c0372q.f5680a;
            if (isEmpty) {
                o n5 = AbstractC0474a.n(androidx.compose.foundation.layout.a.d(androidx.compose.foundation.layout.d.d(androidx.compose.foundation.layout.a.j(lVar, uiLayout.getHomePaddingDp()), 1.0f), k5), B.e.b(bannerCornerDp));
                InterfaceC1616J e5 = AbstractC1569o.e(gVar, false);
                int i10 = c0372q.f5679P;
                InterfaceC0365m0 n6 = c0372q.n();
                o d5 = Z.a.d(c0372q, n5);
                InterfaceC1757j.f17178l.getClass();
                C1761n c1761n = C1756i.f17171b;
                boolean z6 = interfaceC0348e instanceof InterfaceC0348e;
                if (!z6) {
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
                if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i10))) {
                    AbstractC0703a.l(i10, c0372q, i10, c1755h3);
                }
                C1755h c1755h4 = C1756i.f17172c;
                C0346d.Y(c1755h4, c0372q, d5);
                PlaylistImportScreen.e(m4.d.N(Catalog.INSTANCE.getBanners()[1], c0372q), null, androidx.compose.foundation.layout.d.f8355c, null, C1641k.f16074a, 0.0f, null, c0372q, 25008, 104);
                c0372q.X(-1694122988);
                if (z4) {
                    o j5 = androidx.compose.foundation.layout.a.j(bVar2.a(lVar, Z.b.f7910p), 10);
                    InterfaceC1616J e6 = AbstractC1569o.e(gVar, false);
                    int i11 = c0372q.f5679P;
                    InterfaceC0365m0 n7 = c0372q.n();
                    o d6 = Z.a.d(c0372q, j5);
                    if (!z6) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q.b0();
                    if (c0372q.f5678O) {
                        c0372q.m(c1761n);
                    } else {
                        c0372q.k0();
                    }
                    C0346d.Y(c1755h, c0372q, e6);
                    C0346d.Y(c1755h2, c0372q, n7);
                    if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i11))) {
                        AbstractC0703a.l(i11, c0372q, i11, c1755h3);
                    }
                    C0346d.Y(c1755h4, c0372q, d6);
                    r02 = 0;
                    d.u(0, c0372q);
                    z5 = true;
                    c0372q.q(true);
                } else {
                    r02 = 0;
                    z5 = true;
                }
                c0372q.q(r02);
                c0372q.q(z5);
                c0372q.q(r02);
                C0374r0 u4 = c0372q.u();
                if (u4 != null) {
                    u4.f5715d = new B3.e() { // from class: m3.M
                        @Override // B3.e
                        public final Object invoke(Object obj, Object obj2) {
                            int i12 = r02;
                            C0372q c0372q2 = (C0372q) obj;
                            ((Integer) obj2).intValue();
                            switch (i12) {
                                case 0:
                                    e3.g.c(C0346d.c0(i5 | 1), c0372q2, z4);
                                    return o3.z.f13166a;
                                default:
                                    e3.g.c(C0346d.c0(i5 | 1), c0372q2, z4);
                                    return o3.z.f13166a;
                            }
                        }
                    };
                    return;
                }
                return;
            }
            c0372q.q(false);
            c0372q.X(695135157);
            boolean g5 = c0372q.g(w4);
            Object N5 = c0372q.N();
            if (g5 || N5 == v4) {
                N5 = new C0902M(2, w4);
                c0372q.h0(N5);
            }
            B3.a aVar = (B3.a) N5;
            c0372q.q(false);
            float f5 = I.f16829a;
            Object[] objArr = new Object[0];
            E.v vVar = C1739d.H;
            boolean e7 = c0372q.e(0) | c0372q.d(0.0f) | c0372q.g(aVar);
            Object N6 = c0372q.N();
            if (e7 || N6 == v4) {
                bVar = bVar2;
                N6 = new H(0, 0.0f, aVar);
                c0372q.h0(N6);
            } else {
                bVar = bVar2;
            }
            androidx.compose.foundation.layout.b bVar3 = bVar;
            C1739d c1739d = (C1739d) AbstractC0474a.E(objArr, vVar, (B3.a) N6, c0372q, 0, 4);
            c1739d.f16843G.setValue(aVar);
            Integer valueOf = Integer.valueOf(((List) w4.getValue()).size());
            c0372q.X(695136914);
            boolean g6 = c0372q.g(c1739d) | c0372q.g(w4);
            Object N7 = c0372q.N();
            if (g6 || N7 == v4) {
                th = null;
                N7 = new O(c1739d, w4, null);
                c0372q.h0(N7);
            } else {
                th = null;
            }
            c0372q.q(false);
            C0346d.e((B3.e) N7, c0372q, valueOf);
            o l5 = androidx.compose.foundation.layout.a.l(lVar, 0.0f, 10, 1);
            InterfaceC1616J e8 = AbstractC1569o.e(gVar, false);
            int i12 = c0372q.f5679P;
            InterfaceC0365m0 n8 = c0372q.n();
            o d7 = Z.a.d(c0372q, l5);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n2 = C1756i.f17171b;
            boolean z7 = interfaceC0348e instanceof InterfaceC0348e;
            if (!z7) {
                Throwable th2 = th;
                C0346d.K();
                throw th2;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n2);
            } else {
                c0372q.k0();
            }
            C1755h c1755h5 = C1756i.f17174e;
            C0346d.Y(c1755h5, c0372q, e8);
            C1755h c1755h6 = C1756i.f17173d;
            C0346d.Y(c1755h6, c0372q, n8);
            C1755h c1755h7 = C1756i.f17175f;
            if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i12))) {
                AbstractC0703a.l(i12, c0372q, i12, c1755h7);
            }
            C1755h c1755h8 = C1756i.f17172c;
            C0346d.Y(c1755h8, c0372q, d7);
            f.c(12, 0, 196608, 3072, null, c0372q, V.f.b(773915834, new Q(k5, bannerCornerDp, (S3.c) interfaceC0417w, w0Var, w4, c1159d), c0372q), null, null, null, null, null, androidx.compose.foundation.layout.a.a(uiLayout.getHomePaddingDp(), 2), c1739d, mVar, false, false);
            o n9 = androidx.compose.foundation.layout.a.n(bVar3.a(lVar, Z.b.f7915u), 0.0f, 0.0f, 0.0f, 6, 7);
            v.Q a5 = P.a(AbstractC1564j.g(4), Z.b.f7917w, c0372q, 6);
            int i13 = c0372q.f5679P;
            InterfaceC0365m0 n10 = c0372q.n();
            o d8 = Z.a.d(c0372q, n9);
            if (!z7) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n2);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h5, c0372q, a5);
            C0346d.Y(c1755h6, c0372q, n10);
            if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i13))) {
                AbstractC0703a.l(i13, c0372q, i13, c1755h7);
            }
            C0346d.Y(c1755h8, c0372q, d8);
            c0372q.X(1515901913);
            int size = ((List) w4.getValue()).size();
            int i14 = 0;
            while (i14 < size) {
                float f6 = (float) 4.5d;
                o f7 = androidx.compose.foundation.layout.d.f(androidx.compose.animation.b.a(lVar), f6);
                if (i14 == c1739d.j()) {
                    f6 = 13;
                }
                AbstractC1569o.a(androidx.compose.foundation.a.b(AbstractC0474a.n(androidx.compose.foundation.layout.d.n(f7, f6), B.e.a()), i14 == c1739d.j() ? C0743u.f9683c : C0743u.c(0.45f, C0743u.f9683c), L.f9599a), c0372q, 0);
                i14++;
            }
            i7 = 1;
            B1.s.q(c0372q, false, true, true);
        }
        C0374r0 u5 = c0372q.u();
        if (u5 != null) {
            u5.f5715d = new B3.e() { // from class: m3.M
                @Override // B3.e
                public final Object invoke(Object obj, Object obj2) {
                    int i122 = i7;
                    C0372q c0372q2 = (C0372q) obj;
                    ((Integer) obj2).intValue();
                    switch (i122) {
                        case 0:
                            e3.g.c(C0346d.c0(i5 | 1), c0372q2, z4);
                            return o3.z.f13166a;
                        default:
                            e3.g.c(C0346d.c0(i5 | 1), c0372q2, z4);
                            return o3.z.f13166a;
                    }
                }
            };
        }
    }

    public static final void d(List list, String str, boolean z4, C0372q c0372q, int i5) {
        int i6;
        int i7;
        c0372q.Z(-1943814851);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(list) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(str) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.h(z4) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && c0372q.D()) {
            c0372q.S();
            i7 = i5;
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            UiLayout uiLayout = (UiLayout) c0372q.l(AppTheme.f12782c);
            w0 w0Var = (w0) c0372q.l(x0.f10956a);
            o d5 = androidx.compose.foundation.layout.d.d(androidx.compose.foundation.layout.a.j(Z.l.f7932b, uiLayout.getHomePaddingDp()), 1.0f);
            V.a b5 = V.f.b(-902492474, new T(c1159d, list, uiLayout, w0Var, str, z4), c0372q);
            i7 = i5;
            d.i(d5, null, false, null, b5, c0372q, 24576, 14);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1069c(list, str, z4, i7);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v21 ??, still in use, count: 1, list:
          (r10v21 ?? I:java.lang.Object) from 0x0126: INVOKE (r29v0 ?? I:N.q), (r10v21 ?? I:java.lang.Object) VIRTUAL call: N.q.h0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:34)
        */
    public static final void e(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v21 ??, still in use, count: 1, list:
          (r10v21 ?? I:java.lang.Object) from 0x0126: INVOKE (r29v0 ?? I:N.q), (r10v21 ?? I:java.lang.Object) VIRTUAL call: N.q.h0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r28v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:237)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */

    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(Z.o r25, w.x r26, v.L r27, boolean r28, v.InterfaceC1562h r29, Z.e r30, s.Z r31, boolean r32, B3.c r33, N.C0372q r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e3.g.f(Z.o, w.x, v.L, boolean, v.h, Z.e, s.Z, boolean, B3.c, N.q, int, int):void");
    }

    public static final void g(Object obj, int i5, C1684E c1684e, V.a aVar, C0372q c0372q, int i6) {
        int i7;
        c0372q.Z(-2079116560);
        if ((i6 & 6) == 0) {
            i7 = (c0372q.i(obj) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= c0372q.e(i5) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= c0372q.i(c1684e) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= c0372q.i(aVar) ? 2048 : 1024;
        }
        if ((i7 & 1171) == 1170 && c0372q.D()) {
            c0372q.S();
        } else {
            boolean g5 = c0372q.g(obj) | c0372q.g(c1684e);
            Object N4 = c0372q.N();
            Object obj2 = C0364m.f5651a;
            if (g5 || N4 == obj2) {
                N4 = new C1683D(obj, c1684e);
                c0372q.h0(N4);
            }
            C1683D c1683d = (C1683D) N4;
            C0351f0 c0351f0 = c1683d.f16530c;
            C0357i0 c0357i0 = c1683d.f16532e;
            C0357i0 c0357i02 = c1683d.f16533f;
            c0351f0.k(i5);
            AbstractC0371p0 abstractC0371p0 = AbstractC1622P.f16032a;
            C1683D c1683d2 = (C1683D) c0372q.l(abstractC0371p0);
            AbstractC0472g c5 = t.c();
            B3.c f5 = c5 != null ? c5.f() : null;
            AbstractC0472g d5 = t.d(c5);
            try {
                if (c1683d2 != ((C1683D) c0357i02.getValue())) {
                    c0357i02.setValue(c1683d2);
                    if (c1683d.f16531d.j() > 0) {
                        C1683D c1683d3 = (C1683D) c0357i0.getValue();
                        if (c1683d3 != null) {
                            c1683d3.c();
                        }
                        if (c1683d2 != null) {
                            c1683d2.b();
                        } else {
                            c1683d2 = null;
                        }
                        c0357i0.setValue(c1683d2);
                    }
                }
                t.f(c5, d5, f5);
                boolean g6 = c0372q.g(c1683d);
                Object N5 = c0372q.N();
                if (g6 || N5 == obj2) {
                    N5 = new C1370d(6, c1683d);
                    c0372q.h0(N5);
                }
                C0346d.c(c1683d, (B3.c) N5, c0372q);
                C0346d.a(abstractC0371p0.a(c1683d), aVar, c0372q, ((i7 >> 6) & 112) | 8);
            } catch (Throwable th) {
                t.f(c5, d5, f5);
                throw th;
            }
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1724y(obj, i5, c1684e, aVar, i6);
        }
    }

    public static final void h(o oVar, w.x xVar, v.L l5, boolean z4, InterfaceC1560f interfaceC1560f, Z.f fVar, Z z5, boolean z6, B3.c cVar, C0372q c0372q, int i5) {
        int i6;
        o oVar2;
        boolean z7;
        w.x xVar2;
        Z.f fVar2;
        Z z8;
        boolean z9;
        o oVar3;
        w.x xVar3;
        boolean z10;
        Z.f fVar3;
        Z z11;
        boolean z12;
        c0372q.Z(-1724297413);
        int i7 = i5 | 6;
        if ((i5 & 48) == 0) {
            i7 = i5 | 22;
        }
        if ((i5 & 384) == 0) {
            i7 |= c0372q.g(l5) ? 256 : 128;
        }
        int i8 = i7 | 3072;
        if ((i5 & 24576) == 0) {
            i8 |= c0372q.g(interfaceC1560f) ? 16384 : 8192;
        }
        int i9 = 196608 | i8;
        if ((1572864 & i5) == 0) {
            i9 = 720896 | i8;
        }
        int i10 = 12582912 | i9;
        if ((100663296 & i5) == 0) {
            i10 |= c0372q.i(cVar) ? 67108864 : 33554432;
        }
        if ((38347923 & i10) == 38347922 && c0372q.D()) {
            c0372q.S();
            oVar3 = oVar;
            xVar3 = xVar;
            z10 = z4;
            fVar3 = fVar;
            z11 = z5;
            z12 = z6;
        } else {
            c0372q.U();
            if ((i5 & 1) == 0 || c0372q.B()) {
                Z.l lVar = Z.l.f7932b;
                w.x a5 = AbstractC1593A.a(c0372q);
                Z.f fVar4 = Z.b.f7917w;
                C1272x a6 = AbstractC1186Z.a(c0372q);
                boolean g5 = c0372q.g(a6);
                Object N4 = c0372q.N();
                if (g5 || N4 == C0364m.f5651a) {
                    N4 = new C1439n(a6);
                    c0372q.h0(N4);
                }
                i6 = i10 & (-3670129);
                oVar2 = lVar;
                z7 = true;
                xVar2 = a5;
                fVar2 = fVar4;
                z8 = (C1439n) N4;
                z9 = false;
            } else {
                c0372q.S();
                i6 = i10 & (-3670129);
                oVar2 = oVar;
                xVar2 = xVar;
                z9 = z4;
                fVar2 = fVar;
                z8 = z5;
                z7 = z6;
            }
            c0372q.r();
            PlaylistImportScreen.g(oVar2, xVar2, l5, z9, false, z8, z7, 0, null, null, fVar2, interfaceC1560f, cVar, c0372q, (i6 & 14) | 24576 | (i6 & 896) | (i6 & 7168) | ((i6 >> 3) & 3670016), ((i6 >> 15) & 14) | ((i6 >> 9) & 112) | ((i6 >> 18) & 896), 896);
            oVar3 = oVar2;
            xVar3 = xVar2;
            z10 = z9;
            fVar3 = fVar2;
            z11 = z8;
            z12 = z7;
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1596c(oVar3, xVar3, l5, z10, interfaceC1560f, fVar3, z11, z12, cVar, i5);
        }
    }

    public static final void i(PlaylistInfo playlistInfo, o oVar, B3.a aVar, C0372q c0372q, int i5) {
        int i6;
        Z.l lVar;
        C0372q c0372q2;
        C1159d c1159d;
        boolean z4;
        l.f(playlistInfo, "p");
        l.f(aVar, "onClick");
        c0372q.Z(-1060147756);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(playlistInfo) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(oVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(aVar) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d2 = (C1159d) c0372q.l(AppTheme.f12781b);
            UiLayout uiLayout = (UiLayout) c0372q.l(AppTheme.f12782c);
            o F4 = d.F(oVar, true, aVar);
            C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, 0);
            int i7 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            o d5 = Z.a.d(c0372q, F4);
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
            if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h3);
            }
            C1755h c1755h4 = C1756i.f17172c;
            C0346d.Y(c1755h4, c0372q, d5);
            Z.l lVar2 = Z.l.f7932b;
            o D4 = d.D(AbstractC0474a.n(androidx.compose.foundation.layout.a.d(androidx.compose.foundation.layout.d.d(lVar2, 1.0f), uiLayout.getPlaylistCardRatio()), B.e.b(uiLayout.getPlaylistCardCornerDp())), (float) 0.8d, C0743u.c(0.45f, c1159d2.f12776i), B.e.b(uiLayout.getPlaylistCardCornerDp()));
            InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, false);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n6 = c0372q.n();
            o d6 = Z.a.d(c0372q, D4);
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
            C0346d.Y(c1755h, c0372q, e5);
            C0346d.Y(c1755h2, c0372q, n6);
            if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i8))) {
                AbstractC0703a.l(i8, c0372q, i8, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d6);
            androidx.compose.foundation.layout.b bVar = androidx.compose.foundation.layout.b.f8350a;
            d.q(playlistInfo.getCoverUrl(), playlistInfo.getId(), androidx.compose.foundation.layout.d.f8355c, 300, null, c0372q, 3456, 16);
            c0372q.X(-548998592);
            if (playlistInfo.getPlayCount() > 0) {
                o k5 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(AbstractC0474a.n(androidx.compose.foundation.layout.a.j(bVar.a(lVar2, Z.b.f7910p), 5), B.e.a()), L.c(1711276032), L.f9599a), 6, 1);
                v.Q a6 = P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q, 48);
                int i9 = c0372q.f5679P;
                InterfaceC0365m0 n7 = c0372q.n();
                o d7 = Z.a.d(c0372q, k5);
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
                C0346d.Y(c1755h2, c0372q, n7);
                if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i9))) {
                    AbstractC0703a.l(i9, c0372q, i9, c1755h3);
                }
                C0346d.Y(c1755h4, c0372q, d7);
                C1025e I = q0.c.I();
                long j5 = C0743u.f9683c;
                K.L.a(I, null, androidx.compose.foundation.layout.d.k(lVar2, 11), j5, c0372q, 3504, 0);
                lVar = lVar2;
                c1159d = c1159d2;
                O1.b(ModelsKt.formatCount(playlistInfo.getPlayCount()), null, j5, E3.a.V(10), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3456, 0, 131058);
                c0372q2 = c0372q;
                z4 = true;
                c0372q2.q(true);
            } else {
                lVar = lVar2;
                c0372q2 = c0372q;
                c1159d = c1159d2;
                z4 = true;
            }
            c0372q2.q(false);
            c0372q2.q(z4);
            AbstractC1557c.b(c0372q2, androidx.compose.foundation.layout.d.f(lVar, 5));
            O1.b(playlistInfo.getName(), null, c1159d.f12771d, E3.a.V(12), null, null, null, 0L, null, null, E3.a.V(16), 2, false, 2, 0, null, null, c0372q, 3072, 3126, 119794);
            c0372q2.q(z4);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0972n(playlistInfo, oVar, aVar, i5);
        }
    }

    public static final void j(List list, B3.c cVar, C0372q c0372q, int i5) {
        l.f(cVar, "onClick");
        c0372q.Z(-426108802);
        int i6 = (i5 & 6) == 0 ? (c0372q.i(list) ? 4 : 2) | i5 : i5;
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(cVar) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            int c5 = ((C1158c) c0372q.l(AbstractC1157b.f12762a)).c(m4.d.q(((UiLayout) c0372q.l(AppTheme.f12782c)).getGridColumns(), 1, 4));
            Z.l lVar = Z.l.f7932b;
            o l5 = androidx.compose.foundation.layout.a.l(lVar, r7.getHomePaddingDp(), 0.0f, 2);
            int i7 = 6;
            C1575v a5 = AbstractC1573t.a(AbstractC1564j.g(12), Z.b.f7920z, c0372q, 6);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            o d5 = Z.a.d(c0372q, l5);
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
            C0346d.Y(C1756i.f17174e, c0372q, a5);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i8))) {
                AbstractC0703a.l(i8, c0372q, i8, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            c0372q.X(-599732199);
            for (List<PlaylistInfo> list2 : AbstractC1306n.h0(list, c5)) {
                v.Q a6 = P.a(AbstractC1564j.g(10), Z.b.f7917w, c0372q, i7);
                int i9 = c0372q.f5679P;
                InterfaceC0365m0 n6 = c0372q.n();
                o d6 = Z.a.d(c0372q, lVar);
                InterfaceC1757j.f17178l.getClass();
                B3.a aVar2 = C1756i.f17171b;
                if (!z4) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q.f5678O) {
                    c0372q.m(aVar2);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(C1756i.f17174e, c0372q, a6);
                C0346d.Y(C1756i.f17173d, c0372q, n6);
                C1755h c1755h2 = C1756i.f17175f;
                if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i9))) {
                    AbstractC0703a.l(i9, c0372q, i9, c1755h2);
                }
                C0346d.Y(C1756i.f17172c, c0372q, d6);
                c0372q.X(319401803);
                for (PlaylistInfo playlistInfo : list2) {
                    o a7 = S.a(1.0f);
                    c0372q.X(1401500948);
                    boolean g5 = ((i6 & 112) == 32) | c0372q.g(playlistInfo);
                    Object N4 = c0372q.N();
                    if (g5 || N4 == C0364m.f5651a) {
                        N4 = new ShareCardBuilder(cVar, 13, playlistInfo);
                        c0372q.h0(N4);
                    }
                    c0372q.q(false);
                    i(playlistInfo, a7, (B3.a) N4, c0372q, 0);
                }
                c0372q.q(false);
                c0372q.X(319404510);
                int size = c5 - list2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    AbstractC1557c.b(c0372q, S.a(1.0f));
                }
                c0372q.q(false);
                c0372q.q(true);
                i7 = 6;
            }
            c0372q.q(false);
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0911a(list, cVar, i5, 4);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v17 ??, still in use, count: 1, list:
          (r1v17 ?? I:java.lang.Object) from 0x0265: INVOKE (r21v0 ?? I:N.q), (r1v17 ?? I:java.lang.Object) VIRTUAL call: N.q.h0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:34)
        */
    public static final void k(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v17 ??, still in use, count: 1, list:
          (r1v17 ?? I:java.lang.Object) from 0x0265: INVOKE (r21v0 ?? I:N.q), (r1v17 ?? I:java.lang.Object) VIRTUAL call: N.q.h0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r20v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:237)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */

    public static final void l(C1158c c1158c, C1159d c1159d, C1064a0 c1064a0, o oVar, C0372q c0372q) {
        C0372q c0372q2;
        Z.l lVar;
        boolean z4;
        c0372q.X(-745667419);
        o F4 = d.F(oVar, true, c1064a0.f12273c);
        C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7905A, c0372q, 48);
        int i5 = c0372q.f5679P;
        InterfaceC0365m0 n5 = c0372q.n();
        o d5 = Z.a.d(c0372q, F4);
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
        if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i5))) {
            AbstractC0703a.l(i5, c0372q, i5, c1755h3);
        }
        C1755h c1755h4 = C1756i.f17172c;
        C0346d.Y(c1755h4, c0372q, d5);
        Z.l lVar2 = Z.l.f7932b;
        o n6 = AbstractC0474a.n(androidx.compose.foundation.layout.d.k(lVar2, c1158c.f12764b ? 56 : 50), B.e.b(14));
        InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7912r, false);
        int i6 = c0372q.f5679P;
        InterfaceC0365m0 n7 = c0372q.n();
        o d6 = Z.a.d(c0372q, n6);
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
        C0346d.Y(c1755h, c0372q, e5);
        C0346d.Y(c1755h2, c0372q, n7);
        if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i6))) {
            AbstractC0703a.l(i6, c0372q, i6, c1755h3);
        }
        C0346d.Y(c1755h4, c0372q, d6);
        androidx.compose.foundation.layout.b bVar = androidx.compose.foundation.layout.b.f8350a;
        PlaylistImportScreen.e(m4.d.N(c1064a0.f12272b, c0372q), c1064a0.f12271a, androidx.compose.foundation.layout.d.f8355c, null, C1641k.f16074a, 0.0f, null, c0372q, 24960, 104);
        c0372q.X(2038820509);
        if (c1064a0.f12274d != null) {
            o k5 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(AbstractC0474a.n(androidx.compose.foundation.layout.a.j(bVar.a(lVar2, Z.b.f7916v), 3), B.e.b(6)), C0743u.c(0.92f, c1159d.f12769b), L.f9599a), 4, (float) 0.5d);
            InterfaceC1616J e6 = AbstractC1569o.e(Z.b.f7908n, false);
            int i7 = c0372q.f5679P;
            InterfaceC0365m0 n8 = c0372q.n();
            o d7 = Z.a.d(c0372q, k5);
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
            C0346d.Y(c1755h, c0372q, e6);
            C0346d.Y(c1755h2, c0372q, n8);
            if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d7);
            lVar = lVar2;
            O1.b(c1064a0.f12274d, null, C0743u.f9683c, E3.a.U(8.5d), null, M0.k.f5264u, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 200064, 0, 131026);
            c0372q2 = c0372q;
            z4 = true;
            c0372q2.q(true);
        } else {
            c0372q2 = c0372q;
            lVar = lVar2;
            z4 = true;
        }
        c0372q2.q(false);
        c0372q2.q(z4);
        AbstractC1557c.b(c0372q2, androidx.compose.foundation.layout.d.f(lVar, 6));
        C0372q c0372q3 = c0372q2;
        O1.b(c1064a0.f12271a, null, c1159d.f12772e, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3072, 0, 131058);
        c0372q3.q(z4);
        c0372q3.q(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m(final com.liuli.music.data.StyleDef r44, boolean r45, final B3.a r46, N.C0372q r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 1160
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e3.g.m(com.liuli.music.data.StyleDef, boolean, B3.a, N.q, int, int):void");
    }

    public static final void n(o oVar, float f5, float f6, final V.a aVar, C0372q c0372q, final int i5, final int i6) {
        o oVar2;
        int i7;
        final o oVar3;
        final float f7;
        final float f8;
        c0372q.Z(-1013009237);
        int i8 = i6 & 1;
        if (i8 != 0) {
            i7 = i5 | 6;
            oVar2 = oVar;
        } else if ((i5 & 6) == 0) {
            oVar2 = oVar;
            i7 = (c0372q.g(oVar) ? 4 : 2) | i5;
        } else {
            oVar2 = oVar;
            i7 = i5;
        }
        int i9 = i7 | 432;
        if ((i5 & 3072) == 0) {
            i9 |= c0372q.i(aVar) ? 2048 : 1024;
        }
        if ((i9 & 1171) == 1170 && c0372q.D()) {
            c0372q.S();
            f7 = f6;
            oVar3 = oVar2;
            f8 = f5;
        } else {
            oVar3 = i8 != 0 ? Z.l.f7932b : oVar2;
            float f9 = 8;
            float f10 = 8;
            c0372q.X(-1321096340);
            boolean z4 = ((i9 & 112) == 32) | ((i9 & 896) == 256);
            Object N4 = c0372q.N();
            if (z4 || N4 == C0364m.f5651a) {
                N4 = new C0241g(f9, f10);
                c0372q.h0(N4);
            }
            InterfaceC1616J interfaceC1616J = (InterfaceC1616J) N4;
            c0372q.q(false);
            int i10 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            o d5 = Z.a.d(c0372q, oVar3);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            int i11 = (((((i9 << 3) & 112) | ((i9 >> 9) & 14)) << 6) & 896) | 6;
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
            C0346d.Y(C1756i.f17174e, c0372q, interfaceC1616J);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i10))) {
                AbstractC0703a.l(i10, c0372q, i10, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            aVar.invoke(c0372q, Integer.valueOf((i11 >> 6) & 14));
            c0372q.q(true);
            f7 = f10;
            f8 = f9;
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new B3.e() { // from class: l3.A0
                @Override // B3.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int c02 = C0346d.c0(i5 | 1);
                    int i12 = i6;
                    V.a aVar2 = (V.a) aVar;
                    e3.g.n(Z.o.this, f8, f7, aVar2, (C0372q) obj, c02, i12);
                    return o3.z.f13166a;
                }
            };
        }
    }

    public static final void o(h4.a aVar, h4.c cVar, String str) {
        h4.d.f9959h.getClass();
        h4.d.f9961j.fine(cVar.f9954b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + aVar.f9947a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [r4.h, r4.H, java.lang.Object] */
    public static void p(long j5, C1392h c1392h, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        int i8;
        int i9;
        int i10;
        int i11;
        Object obj;
        int i12 = i5;
        if (i6 >= i7) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        for (int i13 = i6; i13 < i7; i13++) {
            if (((C1395k) arrayList.get(i13)).d() < i12) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        }
        C1395k c1395k = (C1395k) arrayList.get(i6);
        C1395k c1395k2 = (C1395k) arrayList.get(i7 - 1);
        int i14 = -1;
        if (i12 == c1395k.d()) {
            int intValue = ((Number) arrayList2.get(i6)).intValue();
            int i15 = i6 + 1;
            C1395k c1395k3 = (C1395k) arrayList.get(i15);
            i8 = i15;
            i9 = intValue;
            c1395k = c1395k3;
        } else {
            i8 = i6;
            i9 = -1;
        }
        if (c1395k.i(i12) == c1395k2.i(i12)) {
            int min = Math.min(c1395k.d(), c1395k2.d());
            int i16 = 0;
            for (int i17 = i12; i17 < min && c1395k.i(i17) == c1395k2.i(i17); i17++) {
                i16++;
            }
            long j6 = 4;
            long j7 = (c1392h.f14154o / j6) + j5 + 2 + i16 + 1;
            c1392h.U(-i16);
            c1392h.U(i9);
            int i18 = i16 + i12;
            while (i12 < i18) {
                c1392h.U(c1395k.i(i12) & 255);
                i12++;
            }
            if (i8 + 1 == i7) {
                if (i18 != ((C1395k) arrayList.get(i8)).d()) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                c1392h.U(((Number) arrayList2.get(i8)).intValue());
                return;
            } else {
                ?? obj2 = new Object();
                c1392h.U(((int) ((obj2.f14154o / j6) + j7)) * (-1));
                p(j7, obj2, i18, arrayList, i8, i7, arrayList2);
                c1392h.I(obj2);
                return;
            }
        }
        int i19 = 1;
        for (int i20 = i8 + 1; i20 < i7; i20++) {
            if (((C1395k) arrayList.get(i20 - 1)).i(i12) != ((C1395k) arrayList.get(i20)).i(i12)) {
                i19++;
            }
        }
        long j8 = 4;
        long j9 = (c1392h.f14154o / j8) + j5 + 2 + (i19 * 2);
        c1392h.U(i19);
        c1392h.U(i9);
        for (int i21 = i8; i21 < i7; i21++) {
            byte i22 = ((C1395k) arrayList.get(i21)).i(i12);
            if (i21 == i8 || i22 != ((C1395k) arrayList.get(i21 - 1)).i(i12)) {
                c1392h.U(i22 & 255);
            }
        }
        int i23 = i8;
        C1392h c1392h2 = new Object();
        while (i23 < i7) {
            byte i24 = ((C1395k) arrayList.get(i23)).i(i12);
            int i25 = i23 + 1;
            int i26 = i25;
            while (true) {
                if (i26 >= i7) {
                    i10 = i7;
                    break;
                } else {
                    if (i24 != ((C1395k) arrayList.get(i26)).i(i12)) {
                        i10 = i26;
                        break;
                    }
                    i26++;
                }
            }
            if (i25 == i10 && i12 + 1 == ((C1395k) arrayList.get(i23)).d()) {
                c1392h.U(((Number) arrayList2.get(i23)).intValue());
                i11 = i10;
                obj = c1392h2;
            } else {
                c1392h.U(((int) ((c1392h2.f14154o / j8) + j9)) * i14);
                i11 = i10;
                obj = c1392h2;
                p(j9, c1392h2, i12 + 1, arrayList, i23, i10, arrayList2);
            }
            c1392h2 = obj;
            i23 = i11;
            i14 = -1;
        }
        c1392h.I(c1392h2);
    }

    public static void t(int i5, int i6, int i7) {
        if (i5 >= 0 && i6 <= i7) {
            if (i5 > i6) {
                throw new IllegalArgumentException(B1.s.e(i5, i6, "startIndex: ", " > endIndex: "));
            }
            return;
        }
        throw new IndexOutOfBoundsException("startIndex: " + i5 + ", endIndex: " + i6 + ", size: " + i7);
    }

    public static void u(long j5, String str) {
        if (j5 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " (" + j5 + ") must be >= 0");
    }

    public static void v(int i5, int i6, int i7) {
        if (i5 >= 0 && i6 <= i7) {
            if (i5 > i6) {
                throw new IllegalArgumentException(B1.s.e(i5, i6, "fromIndex: ", " > toIndex: "));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i5 + ", toIndex: " + i6 + ", size: " + i7);
    }

    public static final void w(long j5, EnumC1418c0 enumC1418c0) {
        if (enumC1418c0 == EnumC1418c0.f14418n) {
            if (T0.a.g(j5) == Integer.MAX_VALUE) {
                throw new IllegalStateException("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.".toString());
            }
        } else if (T0.a.h(j5) == Integer.MAX_VALUE) {
            throw new IllegalStateException("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.".toString());
        }
    }

    public static B y(String str, e4.v vVar) {
        l.f(str, "<this>");
        Charset charset = K3.a.f4666a;
        Pattern pattern = e4.v.f9445c;
        Charset a5 = vVar.a(null);
        if (a5 == null) {
            String str2 = vVar + "; charset=utf-8";
            l.f(str2, "<this>");
            try {
                vVar = d.M(str2);
            } catch (IllegalArgumentException unused) {
                vVar = null;
            }
        } else {
            charset = a5;
        }
        byte[] bytes = str.getBytes(charset);
        l.e(bytes, "this as java.lang.String).getBytes(charset)");
        int length = bytes.length;
        f4.b.c(bytes.length, 0, length);
        return new B(vVar, length, bytes, 0);
    }

    public static final String z(long j5) {
        String f5;
        if (j5 <= -999500000) {
            f5 = B1.s.f((j5 - 500000000) / 1000000000, " s ", new StringBuilder());
        } else if (j5 <= -999500) {
            f5 = B1.s.f((j5 - 500000) / 1000000, " ms", new StringBuilder());
        } else if (j5 <= 0) {
            f5 = B1.s.f((j5 - 500) / 1000, " µs", new StringBuilder());
        } else if (j5 < 999500) {
            f5 = B1.s.f((j5 + 500) / 1000, " µs", new StringBuilder());
        } else if (j5 < 999500000) {
            f5 = B1.s.f((j5 + 500000) / 1000000, " ms", new StringBuilder());
        } else {
            f5 = B1.s.f((j5 + 500000000) / 1000000000, " s ", new StringBuilder());
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{f5}, 1));
    }

    public abstract C0756d A(n nVar);

    public abstract g3.m B(n nVar);

    public abstract void G(g3.m mVar, g3.m mVar2);

    public abstract void H(g3.m mVar, Thread thread);

    public abstract boolean q(n nVar, C0756d c0756d, C0756d c0756d2);

    public abstract boolean r(n nVar, Object obj, Object obj2);

    public abstract boolean s(n nVar, g3.m mVar, g3.m mVar2);

    public abstract List x(String str, List list);
}
