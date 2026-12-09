/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】主题选择页：一键主题 + 微调入口
 * 【判断依据】界面文案 "当前：自定义（基于「" "当前主题：" "精选 5 套一键主题，也可在下方快速微调常用项。"
 * 【重命名】m3.C1081g → m3.ThemePickerScreen（语义推断，非原始命名）
 */
package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import com.liuli.music.data.AppSettings;
import com.liuli.music.data.PlatformAccounts;
import com.liuli.music.data.Source;
import f1.AbstractC0703a;
import i3.ServiceLocator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k3.UiActionDispatcher;
import n3.C1159d;
import p3.AbstractC1291E;
import p3.AbstractC1306n;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1573t;
import v.C1575v;
import v3.InterfaceC1591a;
import w.C1597d;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: m3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ThemePickerScreen implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12377n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12378o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12379p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1159d f12380q;

    public /* synthetic */ ThemePickerScreen(InterfaceC0341a0 interfaceC0341a0, k3.w0 w0Var, C1159d c1159d, int i5) {
        this.f12377n = i5;
        this.f12378o = interfaceC0341a0;
        this.f12379p = w0Var;
        this.f12380q = c1159d;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z4;
        int i5;
        switch (this.f12377n) {
            case 0:
                C0372q c0372q = (C0372q) obj2;
                int intValue = ((Number) obj3).intValue();
                C3.l.f((v.r) obj, "$this$GlassBox");
                if ((intValue & 17) == 16 && c0372q.D()) {
                    c0372q.S();
                } else {
                    Z.l lVar = Z.l.f7932b;
                    Z.o j5 = androidx.compose.foundation.layout.a.j(lVar, 14);
                    v.Q a5 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q, 48);
                    int i6 = c0372q.f5679P;
                    InterfaceC0365m0 n5 = c0372q.n();
                    Z.o d5 = Z.a.d(c0372q, j5);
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
                    if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                        AbstractC0703a.l(i6, c0372q, i6, c1755h3);
                    }
                    C1755h c1755h4 = C1756i.f17172c;
                    C0346d.Y(c1755h4, c0372q, d5);
                    Z.o a6 = v.S.a(1.0f);
                    C1575v a7 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, 0);
                    int i7 = c0372q.f5679P;
                    InterfaceC0365m0 n6 = c0372q.n();
                    Z.o d6 = Z.a.d(c0372q, a6);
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
                    C0346d.Y(c1755h, c0372q, a7);
                    C0346d.Y(c1755h2, c0372q, n6);
                    if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                        AbstractC0703a.l(i7, c0372q, i7, c1755h3);
                    }
                    C0346d.Y(c1755h4, c0372q, d6);
                    N.U0 u02 = this.f12378o;
                    String i8 = ((AppSettings) u02.getValue()).getUiCustomized() ? B1.s.i("当前：自定义（基于「", ((AppSettings) u02.getValue()).getUiPreset().getLabel(), "」）") : AbstractC0703a.h("当前主题：", ((AppSettings) u02.getValue()).getUiPreset().getLabel());
                    C1159d c1159d = this.f12380q;
                    K.O1.b(i8, null, c1159d.f12771d, E3.a.U(15.5d), null, M0.k.f5264u, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 199680, 0, 131026);
                    K.O1.b("精选 5 套一键主题，也可在下方快速微调常用项。", androidx.compose.foundation.layout.a.n(lVar, 0.0f, 3, 0.0f, 0.0f, 13), c1159d.f12773f, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3126, 0, 131056);
                    c0372q.q(true);
                    c0372q.X(730484274);
                    if (((AppSettings) u02.getValue()).getUiCustomized()) {
                        c0372q.X(730486356);
                        boolean g5 = c0372q.g(u02);
                        k3.w0 w0Var = this.f12379p;
                        boolean i9 = g5 | c0372q.i(w0Var);
                        Object N4 = c0372q.N();
                        if (i9 || N4 == C0364m.f5651a) {
                            N4 = new C1078f(w0Var, (InterfaceC0341a0) u02, 0);
                            c0372q.h0(N4);
                        }
                        z4 = false;
                        c0372q.q(false);
                        l3.w0.f("还原", false, null, (B3.a) N4, c0372q, 54);
                    } else {
                        z4 = false;
                    }
                    c0372q.q(z4);
                    c0372q.q(true);
                }
                return o3.z.f13166a;
            case 1:
                C0372q c0372q2 = (C0372q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    e3.d.i(androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f), B.e.b(16), false, null, V.f.b(-829694085, new ThemePickerScreen((InterfaceC0341a0) this.f12378o, this.f12379p, this.f12380q, 0), c0372q2), c0372q2, 24582, 12);
                }
                return o3.z.f13166a;
            case 2:
                C0372q c0372q3 = (C0372q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    Z.l lVar2 = Z.l.f7932b;
                    Z.o d7 = androidx.compose.foundation.layout.d.d(lVar2, 1.0f);
                    c0372q3.X(-1481906891);
                    k3.w0 w0Var2 = this.f12379p;
                    boolean i10 = c0372q3.i(w0Var2);
                    Object N5 = c0372q3.N();
                    if (i10 || N5 == C0364m.f5651a) {
                        N5 = new UiActionDispatcher(10, w0Var2);
                        c0372q3.h0(N5);
                    }
                    c0372q3.q(false);
                    e3.d.i(e3.d.F(d7, true, (B3.a) N5), null, false, null, V.f.b(-1784713345, new l3.k0(1, (InterfaceC0341a0) this.f12378o, this.f12380q), c0372q3), c0372q3, 24576, 14);
                    AbstractC1557c.b(c0372q3, androidx.compose.foundation.layout.d.f(lVar2, 12));
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q4 = (C0372q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c0372q4.D()) {
                    c0372q4.S();
                } else {
                    PlatformAccounts platformAccounts = (PlatformAccounts) C0346d.w(ServiceLocator.a().getState(), c0372q4).getValue();
                    c0372q4.X(1829286249);
                    boolean g6 = c0372q4.g(platformAccounts);
                    Object N6 = c0372q4.N();
                    Object obj4 = C0364m.f5651a;
                    if (g6 || N6 == obj4) {
                        N6 = AbstractC1306n.J0(platformAccounts.loggedSources());
                        c0372q4.h0(N6);
                    }
                    Set set = (Set) N6;
                    c0372q4.q(false);
                    c0372q4.X(1829289025);
                    boolean g7 = c0372q4.g(set);
                    Object N7 = c0372q4.N();
                    if (g7 || N7 == obj4) {
                        InterfaceC1591a entries = Source.getEntries();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj5 : entries) {
                            if (((Source) obj5).getSearchable()) {
                                arrayList.add(obj5);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            if (set.contains((Source) next)) {
                                arrayList2.add(next);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            Object next2 = it2.next();
                            if (!set.contains((Source) next2)) {
                                arrayList3.add(next2);
                            }
                        }
                        N7 = AbstractC1306n.x0(arrayList2, arrayList3);
                        c0372q4.h0(N7);
                    }
                    List list = (List) N7;
                    c0372q4.q(false);
                    Set J02 = AbstractC1306n.J0(((AppSettings) this.f12378o.getValue()).getDisabledSources());
                    if ((list instanceof Collection) && list.isEmpty()) {
                        i5 = 0;
                    } else {
                        Iterator it3 = list.iterator();
                        int i11 = 0;
                        while (it3.hasNext()) {
                            if ((!J02.contains(((Source) it3.next()).name())) && (i11 = i11 + 1) < 0) {
                                throw new ArithmeticException("Count overflow has happened.");
                            }
                        }
                        i5 = i11;
                    }
                    c0372q4.X(1829300814);
                    Object N8 = c0372q4.N();
                    if (N8 == obj4) {
                        N8 = AbstractC1291E.A(Source.BILIBILI, Source.MIGU, Source.FIVESING, Source.QIANQIAN);
                        c0372q4.h0(N8);
                    }
                    Set set2 = (Set) N8;
                    c0372q4.q(false);
                    e3.d.m(q0.c.K(), "搜索源服务", i5 + "/" + list.size() + " 已启用", false, V.f.b(-94261149, new c2(list, i5, this.f12380q, J02, this.f12379p, set, set2), c0372q4), c0372q4, 27696);
                }
                return o3.z.f13166a;
        }
    }

    public ThemePickerScreen(InterfaceC0341a0 interfaceC0341a0, C1159d c1159d, k3.w0 w0Var) {
        this.f12377n = 3;
        this.f12378o = interfaceC0341a0;
        this.f12380q = c1159d;
        this.f12379p = w0Var;
    }

    public ThemePickerScreen(k3.w0 w0Var, C1159d c1159d, InterfaceC0341a0 interfaceC0341a0) {
        this.f12377n = 2;
        this.f12379p = w0Var;
        this.f12380q = c1159d;
        this.f12378o = interfaceC0341a0;
    }
}
