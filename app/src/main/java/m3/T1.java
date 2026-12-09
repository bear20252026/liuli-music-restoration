/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.T1
 */
package m3;

import N.C0346d;
import N.C0351f0;
import N.C0357i0;
import N3.AbstractC0419y;
import com.liuli.music.data.AppSettings;
import com.liuli.music.data.SearchPage;
import com.liuli.music.data.Source;
import i3.ServiceLocator;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p3.AbstractC1304l;
import p3.AbstractC1306n;

/* loaded from: classes.dex */
public final class T1 extends androidx.lifecycle.O {

    /* renamed from: b, reason: collision with root package name */
    public final C0357i0 f12173b;

    /* renamed from: c, reason: collision with root package name */
    public final C0357i0 f12174c;

    /* renamed from: d, reason: collision with root package name */
    public final C0357i0 f12175d;

    /* renamed from: e, reason: collision with root package name */
    public final C0351f0 f12176e;

    /* renamed from: f, reason: collision with root package name */
    public final C0357i0 f12177f;

    /* renamed from: g, reason: collision with root package name */
    public final C0357i0 f12178g;

    /* renamed from: h, reason: collision with root package name */
    public final C0357i0 f12179h;

    /* renamed from: i, reason: collision with root package name */
    public N3.m0 f12180i;

    /* renamed from: j, reason: collision with root package name */
    public final S1 f12181j;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.LinkedHashMap, m3.S1] */
    public T1() {
        Object obj;
        N.V v4 = N.V.f5595s;
        this.f12173b = C0346d.Q("", v4);
        this.f12174c = C0346d.Q("", v4);
        AppSettings value = ServiceLocator.i().getValue();
        Iterator<E> it = Source.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            Source source = (Source) obj;
            if (C3.l.a(source.name(), value.getSearchSource()) && source.getSearchable() && value.isSourceEnabled(source)) {
                break;
            }
        }
        this.f12175d = C0346d.Q((Source) obj, v4);
        this.f12176e = C0346d.O(1);
        this.f12177f = C0346d.Q(null, v4);
        this.f12178g = C0346d.Q(Boolean.FALSE, v4);
        this.f12179h = C0346d.Q(null, v4);
        this.f12181j = new LinkedHashMap(8, 0.75f, true);
    }

    public final void e(Source source) {
        this.f12175d.setValue(source);
        ServiceLocator.i().update(new N2.b(20, source));
        if (f().length() > 0) {
            this.f12176e.k(1);
            h();
        }
    }

    public final String f() {
        return (String) this.f12174c.getValue();
    }

    public final boolean g() {
        return ((Boolean) this.f12178g.getValue()).booleanValue();
    }

    public final void h() {
        List C4;
        N3.m0 m0Var = this.f12180i;
        if (m0Var != null) {
            m0Var.c(null);
        }
        String s02 = AbstractC1306n.s0(ServiceLocator.a().getValue().loggedSources(), ",", null, null, new M0(9), 30);
        List<String> disabledSources = ServiceLocator.i().getValue().getDisabledSources();
        C3.l.f(disabledSources, "<this>");
        if (disabledSources.size() <= 1) {
            C4 = AbstractC1306n.F0(disabledSources);
        } else {
            Object[] array = disabledSources.toArray(new Comparable[0]);
            Comparable[] comparableArr = (Comparable[]) array;
            C3.l.f(comparableArr, "<this>");
            if (comparableArr.length > 1) {
                Arrays.sort(comparableArr);
            }
            C4 = AbstractC1304l.C(array);
        }
        String s03 = AbstractC1306n.s0(C4, ",", null, null, null, 62);
        String f5 = f();
        C0357i0 c0357i0 = this.f12175d;
        Source source = (Source) c0357i0.getValue();
        String name = source != null ? source.name() : null;
        C0351f0 c0351f0 = this.f12176e;
        String str = f5 + "|" + name + "|" + c0351f0.j() + "|" + s02 + "|" + s03;
        SearchPage searchPage = (SearchPage) this.f12181j.get(str);
        C0357i0 c0357i02 = this.f12179h;
        if (searchPage != null) {
            this.f12177f.setValue(searchPage);
            c0357i02.setValue(null);
        } else {
            i(true);
            c0357i02.setValue(null);
            this.f12180i = AbstractC0419y.s(androidx.lifecycle.J.l(this), null, null, new SearchFailedState(f(), (Source) c0357i0.getValue(), c0351f0.j(), this, str, null), 3);
        }
    }

    public final void i(boolean z4) {
        this.f12178g.setValue(Boolean.valueOf(z4));
    }

    public final void j(String str) {
        C3.l.f(str, "text");
        String obj = K3.o.N0(str).toString();
        if (obj.length() == 0) {
            return;
        }
        this.f12173b.setValue(obj);
        this.f12174c.setValue(obj);
        this.f12176e.k(1);
        ServiceLocator.i().addSearchHistory(obj);
        h();
    }
}
