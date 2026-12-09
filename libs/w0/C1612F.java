package w0;

import N.AbstractC0375s;
import N.C0346d;
import N.C0372q;
import N.C0381v;
import N.InterfaceC0360k;
import X.AbstractC0472g;
import X.C0467b;
import android.view.ViewGroup;
import f1.AbstractC0703a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import m.C0987A;
import y0.q0;
import z0.m1;

/* renamed from: w0.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1612F implements InterfaceC0360k {

    /* renamed from: A, reason: collision with root package name */
    public int f16008A;

    /* renamed from: B, reason: collision with root package name */
    public int f16009B;

    /* renamed from: n, reason: collision with root package name */
    public final y0.D f16011n;

    /* renamed from: o, reason: collision with root package name */
    public AbstractC0375s f16012o;

    /* renamed from: p, reason: collision with root package name */
    public d0 f16013p;

    /* renamed from: q, reason: collision with root package name */
    public int f16014q;

    /* renamed from: r, reason: collision with root package name */
    public int f16015r;

    /* renamed from: s, reason: collision with root package name */
    public final HashMap f16016s = new HashMap();

    /* renamed from: t, reason: collision with root package name */
    public final HashMap f16017t = new HashMap();

    /* renamed from: u, reason: collision with root package name */
    public final C1607A f16018u = new C1607A(this);

    /* renamed from: v, reason: collision with root package name */
    public final C1655y f16019v = new C1655y(this);

    /* renamed from: w, reason: collision with root package name */
    public final HashMap f16020w = new HashMap();

    /* renamed from: x, reason: collision with root package name */
    public final c0 f16021x = new c0();

    /* renamed from: y, reason: collision with root package name */
    public final LinkedHashMap f16022y = new LinkedHashMap();

    /* renamed from: z, reason: collision with root package name */
    public final P.d f16023z = new P.d(new Object[16]);

    /* renamed from: C, reason: collision with root package name */
    public final String f16010C = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    public C1612F(y0.D d5, d0 d0Var) {
        this.f16011n = d5;
        this.f16013p = d0Var;
    }

    public static C0381v i(C0381v c0381v, y0.D d5, boolean z4, AbstractC0375s abstractC0375s, V.a aVar) {
        if (c0381v == null || c0381v.f5747G) {
            ViewGroup.LayoutParams layoutParams = m1.f17583a;
            c0381v = new C0381v(abstractC0375s, new q0(d5));
        }
        if (z4) {
            C0372q c0372q = c0381v.f5746F;
            c0372q.f5704y = 100;
            c0372q.f5703x = true;
            c0381v.l(aVar);
            if (c0372q.f5670E || c0372q.f5704y != 100) {
                C0346d.a0("Cannot disable reuse from root if it was caused by other groups");
                throw null;
            }
            c0372q.f5704y = -1;
            c0372q.f5703x = false;
        } else {
            c0381v.l(aVar);
        }
        return c0381v;
    }

    @Override // N.InterfaceC0360k
    public final void a() {
        f(false);
    }

    @Override // N.InterfaceC0360k
    public final void b() {
        y0.D d5 = this.f16011n;
        d5.f16975x = true;
        HashMap hashMap = this.f16016s;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            C0381v c0381v = ((C1654x) it.next()).f16094c;
            if (c0381v != null) {
                c0381v.a();
            }
        }
        d5.M();
        d5.f16975x = false;
        hashMap.clear();
        this.f16017t.clear();
        this.f16009B = 0;
        this.f16008A = 0;
        this.f16020w.clear();
        e();
    }

    @Override // N.InterfaceC0360k
    public final void c() {
        f(true);
    }

    public final void d(int i5) {
        boolean z4;
        boolean z5 = false;
        this.f16008A = 0;
        int size = (this.f16011n.p().size() - this.f16009B) - 1;
        if (i5 <= size) {
            this.f16021x.clear();
            if (i5 <= size) {
                int i6 = i5;
                while (true) {
                    Object obj = this.f16016s.get((y0.D) this.f16011n.p().get(i6));
                    C3.l.c(obj);
                    this.f16021x.f16059n.add(((C1654x) obj).f16092a);
                    if (i6 == size) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
            this.f16013p.j(this.f16021x);
            AbstractC0472g c5 = X.t.c();
            B3.c f5 = c5 != null ? c5.f() : null;
            AbstractC0472g d5 = X.t.d(c5);
            z4 = false;
            while (size >= i5) {
                try {
                    y0.D d6 = (y0.D) this.f16011n.p().get(size);
                    Object obj2 = this.f16016s.get(d6);
                    C3.l.c(obj2);
                    C1654x c1654x = (C1654x) obj2;
                    Object obj3 = c1654x.f16092a;
                    if (this.f16021x.f16059n.contains(obj3)) {
                        this.f16008A++;
                        if (((Boolean) c1654x.f16097f.getValue()).booleanValue()) {
                            y0.K k5 = d6.f16955J;
                            k5.f17054r.f17034x = 3;
                            y0.I i7 = k5.f17055s;
                            if (i7 != null) {
                                i7.f17006v = 3;
                            }
                            c1654x.f16097f.setValue(Boolean.FALSE);
                            z4 = true;
                        }
                    } else {
                        y0.D d7 = this.f16011n;
                        d7.f16975x = true;
                        this.f16016s.remove(d6);
                        C0381v c0381v = c1654x.f16094c;
                        if (c0381v != null) {
                            c0381v.a();
                        }
                        this.f16011n.N(size, 1);
                        d7.f16975x = false;
                    }
                    this.f16017t.remove(obj3);
                    size--;
                } catch (Throwable th) {
                    X.t.f(c5, d5, f5);
                    throw th;
                }
            }
            X.t.f(c5, d5, f5);
        } else {
            z4 = false;
        }
        if (z4) {
            synchronized (X.n.f7749b) {
                C0987A c0987a = ((C0467b) X.n.f7756i.get()).f7712h;
                if (c0987a != null) {
                    if (c0987a.h()) {
                        z5 = true;
                    }
                }
            }
            if (z5) {
                X.n.a();
            }
        }
        e();
    }

    public final void e() {
        int size = this.f16011n.p().size();
        HashMap hashMap = this.f16016s;
        if (hashMap.size() != size) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + hashMap.size() + ") and the children count on the SubcomposeLayout (" + size + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if ((size - this.f16008A) - this.f16009B < 0) {
            StringBuilder j5 = AbstractC0703a.j("Incorrect state. Total children ", size, ". Reusable children ");
            j5.append(this.f16008A);
            j5.append(". Precomposed children ");
            j5.append(this.f16009B);
            throw new IllegalArgumentException(j5.toString().toString());
        }
        HashMap hashMap2 = this.f16020w;
        if (hashMap2.size() == this.f16009B) {
            return;
        }
        throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.f16009B + ". Map size " + hashMap2.size()).toString());
    }

    public final void f(boolean z4) {
        this.f16009B = 0;
        this.f16020w.clear();
        y0.D d5 = this.f16011n;
        int size = d5.p().size();
        if (this.f16008A != size) {
            this.f16008A = size;
            AbstractC0472g c5 = X.t.c();
            B3.c f5 = c5 != null ? c5.f() : null;
            AbstractC0472g d6 = X.t.d(c5);
            for (int i5 = 0; i5 < size; i5++) {
                try {
                    y0.D d7 = (y0.D) d5.p().get(i5);
                    C1654x c1654x = (C1654x) this.f16016s.get(d7);
                    if (c1654x != null && ((Boolean) c1654x.f16097f.getValue()).booleanValue()) {
                        y0.K k5 = d7.f16955J;
                        k5.f17054r.f17034x = 3;
                        y0.I i6 = k5.f17055s;
                        if (i6 != null) {
                            i6.f17006v = 3;
                        }
                        if (z4) {
                            C0381v c0381v = c1654x.f16094c;
                            if (c0381v != null) {
                                c0381v.m();
                            }
                            c1654x.f16097f = C0346d.Q(Boolean.FALSE, N.V.f5595s);
                        } else {
                            c1654x.f16097f.setValue(Boolean.FALSE);
                        }
                        c1654x.f16092a = AbstractC1629X.f16047a;
                    }
                } catch (Throwable th) {
                    X.t.f(c5, d6, f5);
                    throw th;
                }
            }
            X.t.f(c5, d6, f5);
            this.f16017t.clear();
        }
        e();
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [w0.Y, java.lang.Object] */
    public final InterfaceC1630Y g(Object obj, B3.e eVar) {
        y0.D d5 = this.f16011n;
        if (!d5.E()) {
            return new Object();
        }
        e();
        if (!this.f16017t.containsKey(obj)) {
            this.f16022y.remove(obj);
            HashMap hashMap = this.f16020w;
            Object obj2 = hashMap.get(obj);
            if (obj2 == null) {
                obj2 = j(obj);
                if (obj2 != null) {
                    int indexOf = d5.p().indexOf(obj2);
                    int size = d5.p().size();
                    d5.f16975x = true;
                    d5.I(indexOf, size, 1);
                    d5.f16975x = false;
                    this.f16009B++;
                } else {
                    int size2 = d5.p().size();
                    y0.D d6 = new y0.D(2, 0, true);
                    d5.f16975x = true;
                    d5.x(size2, d6);
                    d5.f16975x = false;
                    this.f16009B++;
                    obj2 = d6;
                }
                hashMap.put(obj, obj2);
            }
            h((y0.D) obj2, obj, eVar);
        }
        return new C1611E(this, obj);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [w0.x, java.lang.Object] */
    public final void h(y0.D d5, Object obj, B3.e eVar) {
        boolean z4;
        HashMap hashMap = this.f16016s;
        Object obj2 = hashMap.get(d5);
        Object obj3 = obj2;
        if (obj2 == null) {
            V.a aVar = AbstractC1640j.f16073a;
            ?? obj4 = new Object();
            obj4.f16092a = obj;
            obj4.f16093b = aVar;
            obj4.f16094c = null;
            obj4.f16097f = C0346d.Q(Boolean.TRUE, N.V.f5595s);
            hashMap.put(d5, obj4);
            obj3 = obj4;
        }
        C1654x c1654x = (C1654x) obj3;
        C0381v c0381v = c1654x.f16094c;
        if (c0381v != null) {
            synchronized (c0381v.f5751q) {
                z4 = ((m.x) c0381v.f5741A.f311n).f11634e > 0;
            }
        } else {
            z4 = true;
        }
        if (c1654x.f16093b != eVar || z4 || c1654x.f16095d) {
            c1654x.f16093b = eVar;
            AbstractC0472g c5 = X.t.c();
            B3.c f5 = c5 != null ? c5.f() : null;
            AbstractC0472g d6 = X.t.d(c5);
            try {
                y0.D d7 = this.f16011n;
                d7.f16975x = true;
                B3.e eVar2 = c1654x.f16093b;
                C0381v c0381v2 = c1654x.f16094c;
                AbstractC0375s abstractC0375s = this.f16012o;
                if (abstractC0375s == null) {
                    throw new IllegalStateException("parent composition reference not set".toString());
                }
                c1654x.f16094c = i(c0381v2, d5, c1654x.f16096e, abstractC0375s, new V.a(-1750409193, new C2.l(c1654x, 11, eVar2), true));
                c1654x.f16096e = false;
                d7.f16975x = false;
                X.t.f(c5, d6, f5);
                c1654x.f16095d = false;
            } catch (Throwable th) {
                X.t.f(c5, d6, f5);
                throw th;
            }
        }
    }

    public final y0.D j(Object obj) {
        HashMap hashMap;
        int i5;
        if (this.f16008A == 0) {
            return null;
        }
        y0.D d5 = this.f16011n;
        int size = d5.p().size() - this.f16009B;
        int i6 = size - this.f16008A;
        int i7 = size - 1;
        int i8 = i7;
        while (true) {
            hashMap = this.f16016s;
            if (i8 < i6) {
                i5 = -1;
                break;
            }
            Object obj2 = hashMap.get((y0.D) d5.p().get(i8));
            C3.l.c(obj2);
            if (C3.l.a(((C1654x) obj2).f16092a, obj)) {
                i5 = i8;
                break;
            }
            i8--;
        }
        if (i5 == -1) {
            while (i7 >= i6) {
                Object obj3 = hashMap.get((y0.D) d5.p().get(i7));
                C3.l.c(obj3);
                C1654x c1654x = (C1654x) obj3;
                Object obj4 = c1654x.f16092a;
                if (obj4 == AbstractC1629X.f16047a || this.f16013p.n(obj, obj4)) {
                    c1654x.f16092a = obj;
                    i8 = i7;
                    i5 = i8;
                    break;
                }
                i7--;
            }
            i8 = i7;
        }
        if (i5 == -1) {
            return null;
        }
        if (i8 != i6) {
            d5.f16975x = true;
            d5.I(i8, i6, 1);
            d5.f16975x = false;
        }
        this.f16008A--;
        y0.D d6 = (y0.D) d5.p().get(i6);
        Object obj5 = hashMap.get(d6);
        C3.l.c(obj5);
        C1654x c1654x2 = (C1654x) obj5;
        c1654x2.f16097f = C0346d.Q(Boolean.TRUE, N.V.f5595s);
        c1654x2.f16096e = true;
        c1654x2.f16095d = true;
        return d6;
    }
}
