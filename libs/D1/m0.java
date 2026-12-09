package D1;

import G.C0182k;
import K1.AbstractC0295a;
import K1.C0312s;
import K1.C0315v;
import K1.InterfaceC0318y;
import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final E1.l f1641a;

    /* renamed from: e, reason: collision with root package name */
    public final l0 f1645e;

    /* renamed from: h, reason: collision with root package name */
    public final E1.f f1648h;

    /* renamed from: i, reason: collision with root package name */
    public final x1.i f1649i;

    /* renamed from: k, reason: collision with root package name */
    public boolean f1651k;

    /* renamed from: l, reason: collision with root package name */
    public A1.J f1652l;

    /* renamed from: j, reason: collision with root package name */
    public K1.Z f1650j = new K1.Z();

    /* renamed from: c, reason: collision with root package name */
    public final IdentityHashMap f1643c = new IdentityHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f1644d = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f1642b = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f1646f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final HashSet f1647g = new HashSet();

    public m0(l0 l0Var, E1.f fVar, x1.v vVar, E1.l lVar) {
        this.f1641a = lVar;
        this.f1645e = l0Var;
        this.f1648h = fVar;
        this.f1649i = vVar;
    }

    public final u1.g0 a(int i5, List list, K1.Z z4) {
        if (!list.isEmpty()) {
            this.f1650j = z4;
            for (int i6 = i5; i6 < list.size() + i5; i6++) {
                k0 k0Var = (k0) list.get(i6 - i5);
                ArrayList arrayList = this.f1642b;
                if (i6 > 0) {
                    k0 k0Var2 = (k0) arrayList.get(i6 - 1);
                    k0Var.f1622d = k0Var2.f1619a.f4614o.f4593e.p() + k0Var2.f1622d;
                    k0Var.f1623e = false;
                    k0Var.f1621c.clear();
                } else {
                    k0Var.f1622d = 0;
                    k0Var.f1623e = false;
                    k0Var.f1621c.clear();
                }
                int p4 = k0Var.f1619a.f4614o.f4593e.p();
                for (int i7 = i6; i7 < arrayList.size(); i7++) {
                    ((k0) arrayList.get(i7)).f1622d += p4;
                }
                arrayList.add(i6, k0Var);
                this.f1644d.put(k0Var.f1620b, k0Var);
                if (this.f1651k) {
                    e(k0Var);
                    if (this.f1643c.isEmpty()) {
                        this.f1647g.add(k0Var);
                    } else {
                        j0 j0Var = (j0) this.f1646f.get(k0Var);
                        if (j0Var != null) {
                            j0Var.f1616a.c(j0Var.f1617b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final u1.g0 b() {
        ArrayList arrayList = this.f1642b;
        if (arrayList.isEmpty()) {
            return u1.g0.f15224a;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            k0 k0Var = (k0) arrayList.get(i6);
            k0Var.f1622d = i5;
            i5 += k0Var.f1619a.f4614o.f4593e.p();
        }
        return new s0(arrayList, this.f1650j);
    }

    public final void c() {
        Iterator it = this.f1647g.iterator();
        while (it.hasNext()) {
            k0 k0Var = (k0) it.next();
            if (k0Var.f1621c.isEmpty()) {
                j0 j0Var = (j0) this.f1646f.get(k0Var);
                if (j0Var != null) {
                    j0Var.f1616a.c(j0Var.f1617b);
                }
                it.remove();
            }
        }
    }

    public final void d(k0 k0Var) {
        if (k0Var.f1623e && k0Var.f1621c.isEmpty()) {
            j0 j0Var = (j0) this.f1646f.remove(k0Var);
            j0Var.getClass();
            AbstractC0295a abstractC0295a = j0Var.f1616a;
            abstractC0295a.o(j0Var.f1617b);
            E.v vVar = j0Var.f1618c;
            abstractC0295a.r(vVar);
            abstractC0295a.q(vVar);
            this.f1647g.remove(k0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [K1.B, D1.e0] */
    /* JADX WARN: Type inference failed for: r4v2, types: [G1.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, K1.D] */
    public final void e(k0 k0Var) {
        C0315v c0315v = k0Var.f1619a;
        ?? r12 = new K1.B() { // from class: D1.e0
            @Override // K1.B
            public final void a(AbstractC0295a abstractC0295a, u1.g0 g0Var) {
                x1.v vVar = ((U) m0.this.f1645e).f1462u;
                vVar.d(2);
                vVar.e(22);
            }
        };
        E.v vVar = new E.v(this, k0Var);
        this.f1646f.put(k0Var, new j0(c0315v, r12, vVar));
        Handler handler = new Handler(x1.y.q(), null);
        c0315v.getClass();
        C0182k c0182k = c0315v.f4485c;
        c0182k.getClass();
        ?? obj = new Object();
        obj.f4342a = handler;
        obj.f4343b = vVar;
        ((CopyOnWriteArrayList) c0182k.f2632q).add(obj);
        Handler handler2 = new Handler(x1.y.q(), null);
        G1.l lVar = c0315v.f4486d;
        lVar.getClass();
        ?? obj2 = new Object();
        obj2.f2756a = handler2;
        obj2.f2757b = vVar;
        lVar.f2760c.add(obj2);
        c0315v.k(r12, this.f1652l, this.f1641a);
    }

    public final void f(InterfaceC0318y interfaceC0318y) {
        IdentityHashMap identityHashMap = this.f1643c;
        k0 k0Var = (k0) identityHashMap.remove(interfaceC0318y);
        k0Var.getClass();
        k0Var.f1619a.n(interfaceC0318y);
        k0Var.f1621c.remove(((C0312s) interfaceC0318y).f4600n);
        if (!identityHashMap.isEmpty()) {
            c();
        }
        d(k0Var);
    }

    public final void g(int i5, int i6) {
        for (int i7 = i6 - 1; i7 >= i5; i7--) {
            ArrayList arrayList = this.f1642b;
            k0 k0Var = (k0) arrayList.remove(i7);
            this.f1644d.remove(k0Var.f1620b);
            int i8 = -k0Var.f1619a.f4614o.f4593e.p();
            for (int i9 = i7; i9 < arrayList.size(); i9++) {
                ((k0) arrayList.get(i9)).f1622d += i8;
            }
            k0Var.f1623e = true;
            if (this.f1651k) {
                d(k0Var);
            }
        }
    }
}
