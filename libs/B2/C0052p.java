package B2;

import Q3.AbstractC0448i;
import android.util.Log;
import androidx.lifecycle.EnumC0520o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import p3.AbstractC1288B;
import p3.AbstractC1291E;
import p3.AbstractC1306n;
import p3.C1303k;
import p3.C1314v;
import p3.C1316x;

/* renamed from: B2.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0052p {

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantLock f614a;

    /* renamed from: b, reason: collision with root package name */
    public final Q3.T f615b;

    /* renamed from: c, reason: collision with root package name */
    public final Q3.T f616c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f617d;

    /* renamed from: e, reason: collision with root package name */
    public final Q3.B f618e;

    /* renamed from: f, reason: collision with root package name */
    public final Q3.B f619f;

    /* renamed from: g, reason: collision with root package name */
    public final c0 f620g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ M f621h;

    public C0052p(M m2, c0 c0Var) {
        C3.l.f(c0Var, "navigator");
        this.f621h = m2;
        this.f614a = new ReentrantLock(true);
        Q3.T b5 = AbstractC0448i.b(C1314v.f13647n);
        this.f615b = b5;
        Q3.T b6 = AbstractC0448i.b(C1316x.f13649n);
        this.f616c = b6;
        this.f618e = new Q3.B(b5);
        this.f619f = new Q3.B(b6);
        this.f620g = c0Var;
    }

    public final void a(C0049m c0049m) {
        C3.l.f(c0049m, "backStackEntry");
        ReentrantLock reentrantLock = this.f614a;
        reentrantLock.lock();
        try {
            Q3.T t4 = this.f615b;
            ArrayList y02 = AbstractC1306n.y0((Collection) t4.getValue(), c0049m);
            t4.getClass();
            t4.m(null, y02);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(C0049m c0049m) {
        C0059x c0059x;
        C3.l.f(c0049m, "entry");
        M m2 = this.f621h;
        boolean a5 = C3.l.a(m2.f519z.get(c0049m), Boolean.TRUE);
        Q3.T t4 = this.f616c;
        Set set = (Set) t4.getValue();
        C3.l.f(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC1288B.F(set.size()));
        boolean z4 = false;
        for (Object obj : set) {
            boolean z5 = true;
            if (!z4 && C3.l.a(obj, c0049m)) {
                z4 = true;
                z5 = false;
            }
            if (z5) {
                linkedHashSet.add(obj);
            }
        }
        t4.m(null, linkedHashSet);
        m2.f519z.remove(c0049m);
        C1303k c1303k = m2.f500g;
        boolean contains = c1303k.contains(c0049m);
        Q3.T t5 = m2.f502i;
        if (contains) {
            if (this.f617d) {
                return;
            }
            m2.v();
            ArrayList G02 = AbstractC1306n.G0(c1303k);
            Q3.T t6 = m2.f501h;
            t6.getClass();
            t6.m(null, G02);
            ArrayList r5 = m2.r();
            t5.getClass();
            t5.m(null, r5);
            return;
        }
        m2.u(c0049m);
        if (c0049m.f603u.f8588g.compareTo(EnumC0520o.f8579p) >= 0) {
            c0049m.h(EnumC0520o.f8577n);
        }
        boolean z6 = c1303k instanceof Collection;
        String str = c0049m.f601s;
        if (!z6 || !c1303k.isEmpty()) {
            Iterator it = c1303k.iterator();
            while (it.hasNext()) {
                if (C3.l.a(((C0049m) it.next()).f601s, str)) {
                    break;
                }
            }
        }
        if (!a5 && (c0059x = m2.f509p) != null) {
            C3.l.f(str, "backStackEntryId");
            androidx.lifecycle.U u4 = (androidx.lifecycle.U) c0059x.f646b.remove(str);
            if (u4 != null) {
                u4.a();
            }
        }
        m2.v();
        ArrayList r6 = m2.r();
        t5.getClass();
        t5.m(null, r6);
    }

    public final void c(C0049m c0049m, boolean z4) {
        C3.l.f(c0049m, "popUpTo");
        M m2 = this.f621h;
        c0 b5 = m2.f515v.b(c0049m.f597o.f461n);
        m2.f519z.put(c0049m, Boolean.valueOf(z4));
        if (!b5.equals(this.f620g)) {
            Object obj = m2.f516w.get(b5);
            C3.l.c(obj);
            ((C0052p) obj).c(c0049m, z4);
            return;
        }
        B3.c cVar = m2.f518y;
        if (cVar != null) {
            cVar.invoke(c0049m);
            d(c0049m);
            return;
        }
        C1303k c1303k = m2.f500g;
        int indexOf = c1303k.indexOf(c0049m);
        if (indexOf < 0) {
            Log.i("NavController", "Ignoring pop of " + c0049m + " as it was not found on the current back stack");
            return;
        }
        int i5 = indexOf + 1;
        if (i5 != c1303k.f13643p) {
            m2.n(((C0049m) c1303k.get(i5)).f597o.f467t, true, false);
        }
        M.q(m2, c0049m);
        d(c0049m);
        m2.w();
        m2.b();
    }

    public final void d(C0049m c0049m) {
        C3.l.f(c0049m, "popUpTo");
        ReentrantLock reentrantLock = this.f614a;
        reentrantLock.lock();
        try {
            Q3.T t4 = this.f615b;
            Iterable iterable = (Iterable) t4.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (!(!C3.l.a((C0049m) obj, c0049m))) {
                    break;
                } else {
                    arrayList.add(obj);
                }
            }
            t4.getClass();
            t4.m(null, arrayList);
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void e(C0049m c0049m, boolean z4) {
        Object obj;
        C3.l.f(c0049m, "popUpTo");
        Q3.T t4 = this.f616c;
        Iterable iterable = (Iterable) t4.getValue();
        boolean z5 = iterable instanceof Collection;
        Q3.B b5 = this.f618e;
        if (!z5 || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((C0049m) it.next()) == c0049m) {
                    Iterable iterable2 = (Iterable) b5.f6758n.getValue();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (((C0049m) it2.next()) == c0049m) {
                        }
                    }
                    return;
                }
            }
        }
        t4.m(null, AbstractC1291E.x((Set) t4.getValue(), c0049m));
        List list = (List) b5.f6758n.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            C0049m c0049m2 = (C0049m) obj;
            if (!C3.l.a(c0049m2, c0049m)) {
                Q3.Q q5 = b5.f6758n;
                if (((List) q5.getValue()).lastIndexOf(c0049m2) < ((List) q5.getValue()).lastIndexOf(c0049m)) {
                    break;
                }
            }
        }
        C0049m c0049m3 = (C0049m) obj;
        if (c0049m3 != null) {
            t4.m(null, AbstractC1291E.x((Set) t4.getValue(), c0049m3));
        }
        c(c0049m, z4);
    }

    public final void f(C0049m c0049m) {
        C3.l.f(c0049m, "backStackEntry");
        M m2 = this.f621h;
        c0 b5 = m2.f515v.b(c0049m.f597o.f461n);
        if (!b5.equals(this.f620g)) {
            Object obj = m2.f516w.get(b5);
            if (obj == null) {
                throw new IllegalStateException(B1.s.l(new StringBuilder("NavigatorBackStack for "), c0049m.f597o.f461n, " should already be created").toString());
            }
            ((C0052p) obj).f(c0049m);
            return;
        }
        B3.c cVar = m2.f517x;
        if (cVar != null) {
            cVar.invoke(c0049m);
            a(c0049m);
        } else {
            Log.i("NavController", "Ignoring add of destination " + c0049m.f597o + " outside of the call to navigate(). ");
        }
    }
}
