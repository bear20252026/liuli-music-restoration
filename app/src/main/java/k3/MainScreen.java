/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】主界面骨架：底部导航「发现 / 分类 / 我的」+ 各 Tab 内容
 * 【判断依据】界面文案 "发现" "分类" "我的"
 * 【重命名】k3.AbstractC0892C → k3.MainScreen（语义推断，非原始命名）
 */
package k3;

import B2.C0049m;
import N.AbstractC0371p0;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0373q0;
import N.C0374r0;
import N.InterfaceC0341a0;
import N.V0;
import a.AbstractC0474a;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.liuli.music.data.IconPack;
import com.liuli.music.data.Song;
import com.liuli.music.data.UiLayout;
import com.liuli.music.data.VisualAssets;
import g0.C0743u;
import i3.ServiceLocator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import m0.AbstractC1017F;
import m0.C1024d;
import m0.C1025e;
import m0.C1029i;
import m0.C1032l;
import m0.C1033m;
import m0.C1037q;
import m0.C1038r;
import m0.C1039s;
import n3.AbstractC1157b;
import n3.AppTheme;
import n3.C1158c;
import n3.C1159d;
import p.AbstractC1250g;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import p3.AbstractC1308p;
import v.C1556b;
import z0.AbstractC1819g0;

/* renamed from: k3.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class MainScreen {

    /* renamed from: a, reason: collision with root package name */
    public static final V0 f10702a = new AbstractC0371p0(new K2.e(7));

    /* renamed from: b, reason: collision with root package name */
    public static final List f10703b;

    /* renamed from: c, reason: collision with root package name */
    public static final Set f10704c;

    /* JADX WARN: Type inference failed for: r1v1, types: [N.p0, N.V0] */
    static {
        C1025e c1025e = AbstractC0474a.f8038d;
        if (c1025e == null) {
            C1024d c1024d = new C1024d("Rounded.Explore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            int i5 = AbstractC1017F.f11676a;
            g0.U u4 = new g0.U(C0743u.f9682b);
            L1.c b5 = B1.s.b(12.0f, 10.9f);
            b5.l(-0.61f, 0.0f, -1.1f, 0.49f, -1.1f, 1.1f);
            b5.t(0.49f, 1.1f, 1.1f, 1.1f);
            b5.l(0.61f, 0.0f, 1.1f, -0.49f, 1.1f, -1.1f);
            b5.t(-0.49f, -1.1f, -1.1f, -1.1f);
            b5.j();
            b5.r(12.0f, 2.0f);
            b5.k(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
            b5.t(4.48f, 10.0f, 10.0f, 10.0f);
            b5.t(10.0f, -4.48f, 10.0f, -10.0f);
            b5.s(17.52f, 2.0f, 12.0f, 2.0f);
            b5.j();
            b5.r(14.19f, 14.19f);
            b5.p(6.0f, 18.0f);
            b5.q(3.81f, -8.19f);
            b5.p(18.0f, 6.0f);
            b5.q(-3.81f, 8.19f);
            b5.j();
            C1024d.a(c1024d, b5.f4874n, u4);
            c1025e = c1024d.b();
            AbstractC0474a.f8038d = c1025e;
        }
        u0 u0Var = new u0("home", "发现", c1025e);
        C1025e c1025e2 = AbstractC0474a.f8036b;
        if (c1025e2 == null) {
            C1024d c1024d2 = new C1024d("Rounded.Category", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            int i6 = AbstractC1017F.f11676a;
            long j5 = C0743u.f9682b;
            g0.U u5 = new g0.U(j5);
            ArrayList arrayList = new ArrayList(32);
            arrayList.add(new C1033m(11.15f, 3.4f));
            arrayList.add(new C1032l(7.43f, 9.48f));
            arrayList.add(new C1038r(-0.41f, 0.66f, 0.07f, 1.52f, 0.85f, 1.52f));
            arrayList.add(new C1039s(7.43f));
            arrayList.add(new C1038r(0.78f, 0.0f, 1.26f, -0.86f, 0.85f, -1.52f));
            arrayList.add(new C1032l(12.85f, 3.4f));
            arrayList.add(new C1038r(-0.39f, -0.64f, -1.31f, -0.64f, -1.7f, 0.0f));
            arrayList.add(C1029i.f11780c);
            C1024d.a(c1024d2, arrayList, u5);
            g0.U u6 = new g0.U(j5);
            ArrayList arrayList2 = new ArrayList(32);
            arrayList2.add(new C1033m(17.5f, 17.5f));
            arrayList2.add(new m0.u(-4.5f, 0.0f));
            arrayList2.add(new C1037q(4.5f, 4.5f, 0.0f, true, true, 9.0f, 0.0f));
            arrayList2.add(new C1037q(4.5f, 4.5f, 0.0f, true, true, -9.0f, 0.0f));
            C1024d.a(c1024d2, arrayList2, u6);
            g0.U u7 = new g0.U(j5);
            L1.c cVar = new L1.c(3);
            cVar.r(4.0f, 21.5f);
            cVar.o(6.0f);
            cVar.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
            cVar.w(-6.0f);
            cVar.l(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
            cVar.n(4.0f);
            cVar.l(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
            cVar.w(6.0f);
            cVar.l(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
            cVar.j();
            C1024d.a(c1024d2, cVar.f4874n, u7);
            c1025e2 = c1024d2.b();
            AbstractC0474a.f8036b = c1025e2;
        }
        List W4 = AbstractC1307o.W(u0Var, new u0("category", "分类", c1025e2), new u0("mine", "我的", m4.l.y()));
        f10703b = W4;
        ArrayList arrayList3 = new ArrayList(AbstractC1308p.c0(W4, 10));
        Iterator it = W4.iterator();
        while (it.hasNext()) {
            arrayList3.add(((u0) it.next()).f10938a);
        }
        f10704c = AbstractC1306n.J0(arrayList3);
    }

    public static final void a(InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, C0372q c0372q, int i5) {
        int i6;
        B2.F f5;
        int i7 = 0;
        C3.l.f(interfaceC0341a0, "shareText");
        C3.l.f(interfaceC0341a02, "openPlayer");
        c0372q.Z(1770940501);
        int i8 = 6;
        int i9 = 4;
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(interfaceC0341a0) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(interfaceC0341a02) ? 32 : 16;
        }
        int i10 = i6;
        if ((i10 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            UiLayout uiLayout = (UiLayout) c0372q.l(AppTheme.f12782c);
            Object obj = (Context) c0372q.l(AndroidCompositionLocals_androidKt.f8490b);
            Object[] copyOf = Arrays.copyOf(new B2.c0[0], 0);
            C2.s sVar = C2.s.f1235o;
            B2.b0 b0Var = new B2.b0(i9, obj);
            E.v vVar = W.m.f7549a;
            E.v vVar2 = new E.v(sVar, 25, b0Var);
            boolean i11 = c0372q.i(obj);
            Object N4 = c0372q.N();
            Object obj2 = C0364m.f5651a;
            if (i11 || N4 == obj2) {
                N4 = new A.b(i8, obj);
                c0372q.h0(N4);
            }
            B2.M m2 = (B2.M) AbstractC0474a.E(copyOf, vVar2, (B3.a) N4, c0372q, 0, 4);
            c0372q.X(1132128854);
            boolean g5 = c0372q.g(m2);
            Object N5 = c0372q.N();
            if (g5 || N5 == obj2) {
                N5 = new w0(m2);
                c0372q.h0(N5);
            }
            w0 w0Var = (w0) N5;
            c0372q.q(false);
            InterfaceC0341a0 w4 = C0346d.w(ServiceLocator.d().getReady(), c0372q);
            InterfaceC0341a0 w5 = C0346d.w(ServiceLocator.d().getStage(), c0372q);
            InterfaceC0341a0 w6 = C0346d.w(ServiceLocator.h().f10497i, c0372q);
            c0372q.X(1132135866);
            Object N6 = c0372q.N();
            if (N6 == obj2) {
                N6 = C0346d.Q(Boolean.FALSE, N.V.f5595s);
                c0372q.h0(N6);
            }
            InterfaceC0341a0 interfaceC0341a03 = (InterfaceC0341a0) N6;
            c0372q.q(false);
            o3.z zVar = o3.z.f13166a;
            c0372q.X(1132137880);
            Object N7 = c0372q.N();
            String str = null;
            if (N7 == obj2) {
                N7 = new C0914d(interfaceC0341a03, null);
                c0372q.h0(N7);
            }
            c0372q.q(false);
            C0346d.e((B3.e) N7, c0372q, zVar);
            boolean z4 = (((Boolean) w4.getValue()).booleanValue() || ((Boolean) interfaceC0341a03.getValue()).booleanValue()) ? false : true;
            Object value = interfaceC0341a0.getValue();
            c0372q.X(1132144411);
            boolean i12 = ((i10 & 14) == 4) | c0372q.i(w0Var);
            Object N8 = c0372q.N();
            if (i12 || N8 == obj2) {
                N8 = new C0915e(interfaceC0341a0, w0Var, null);
                c0372q.h0(N8);
            }
            c0372q.q(false);
            C0346d.e((B3.e) N8, c0372q, value);
            Object value2 = interfaceC0341a02.getValue();
            c0372q.X(1132149807);
            boolean i13 = c0372q.i(w0Var) | ((i10 & 112) == 32);
            Object N9 = c0372q.N();
            if (i13 || N9 == obj2) {
                N9 = new C0916f(interfaceC0341a02, w0Var, null);
                c0372q.h0(N9);
            }
            c0372q.q(false);
            C0346d.e((B3.e) N9, c0372q, value2);
            c0372q.X(1132154391);
            boolean i14 = c0372q.i(w0Var);
            Object N10 = c0372q.N();
            if (i14 || N10 == obj2) {
                N10 = new C0917g(w0Var, null);
                c0372q.h0(N10);
            }
            c0372q.q(false);
            C0346d.e((B3.e) N10, c0372q, zVar);
            C0049m c0049m = (C0049m) C0346d.v(m2.f493D, null, null, c0372q, 48, 2).getValue();
            if (c0049m != null && (f5 = c0049m.f597o) != null) {
                str = f5.f468u;
            }
            boolean i02 = AbstractC1306n.i0(f10704c, str);
            C1158c c1158c = (C1158c) c0372q.l(AbstractC1157b.f12762a);
            WeakHashMap weakHashMap = v.Y.f15622v;
            C0346d.b(new C0373q0[]{x0.f10956a.a(w0Var), f10702a.a(new T0.e(((T0.e) AbstractC1250g.a(((T0.b) c0372q.l(AbstractC1819g0.f17535f)).y0(C1556b.e(c0372q).f15627e.e().f8770d) + (((Song) w6.getValue()) != null ? uiLayout.getMiniHeightDp() + 16 : 0) + ((c1158c.f12764b || !i02) ? 0 : uiLayout.getBottomBarHeightDp()), null, "pad", c0372q, 384, 10).getValue()).f7195n))}, V.f.b(-731701995, new C0924n(uiLayout, w0Var, z4, w6, c1158c, str, m2, i02, w5), c0372q), c0372q, 56);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0911a(interfaceC0341a0, interfaceC0341a02, i5, i7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x018a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(java.lang.String r22, B3.c r23, N.C0372q r24, int r25) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k3.MainScreen.b(java.lang.String, B3.c, N.q, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(B3.a r23, N.C0372q r24, int r25) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k3.MainScreen.c(B3.a, N.q, int):void");
    }

    public static final void d(final String str, final B3.c cVar, final B3.a aVar, final B3.a aVar2, C0372q c0372q, final int i5) {
        int i6;
        c0372q.Z(1851402794);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(str) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(cVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(aVar) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0372q.i(aVar2) ? 2048 : 1024;
        }
        if ((i6 & 1171) == 1170 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            UiLayout uiLayout = (UiLayout) c0372q.l(AppTheme.f12782c);
            IconPack iconPack = uiLayout.getIconPack();
            boolean bearTheme = uiLayout.getBearTheme();
            boolean catTheme = uiLayout.getCatTheme();
            boolean whaleTheme = uiLayout.getWhaleTheme();
            boolean ragdollTheme = uiLayout.getRagdollTheme();
            c0372q.X(-629310391);
            boolean g5 = c0372q.g(iconPack) | c0372q.h(bearTheme) | c0372q.h(catTheme) | c0372q.h(whaleTheme) | c0372q.h(ragdollTheme);
            Object N4 = c0372q.N();
            if (g5 || N4 == C0364m.f5651a) {
                N4 = Integer.valueOf(VisualAssets.INSTANCE.toastBadge(uiLayout.getIconPack(), uiLayout.getBearTheme(), uiLayout.getCatTheme(), uiLayout.getWhaleTheme(), uiLayout.getRagdollTheme()));
                c0372q.h0(N4);
            }
            int intValue = ((Number) N4).intValue();
            c0372q.q(false);
            float f5 = 10;
            e3.d.i(androidx.compose.foundation.layout.a.m(androidx.compose.foundation.layout.d.n(Z.l.f7932b, 86).i(androidx.compose.foundation.layout.d.f8354b), f5, f5, 4, f5), B.e.b(26), true, new C0743u(c1159d.f12777j), V.f.b(187294387, new C0890A(intValue, c1159d, str, cVar, aVar, aVar2), c0372q), c0372q, 24960, 0);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new B3.e() { // from class: k3.b
                @Override // B3.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    MainScreen.d(str, cVar, aVar, aVar2, (C0372q) obj, C0346d.c0(i5 | 1));
                    return o3.z.f13166a;
                }
            };
        }
    }

    public static final InterfaceC0341a0 e(long j5, C0372q c0372q) {
        c0372q.X(1956717474);
        c0372q.X(683329925);
        Object N4 = c0372q.N();
        if (N4 == C0364m.f5651a) {
            N4 = new C0891B(j5, null);
            c0372q.h0(N4);
        }
        c0372q.q(false);
        InterfaceC0341a0 R4 = C0346d.R((B3.e) N4, c0372q, 0L);
        c0372q.q(false);
        return R4;
    }
}
