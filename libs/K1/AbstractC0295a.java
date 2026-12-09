package K1;

import G.C0182k;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: K1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0295a {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4483a = new ArrayList(1);

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f4484b = new HashSet(1);

    /* renamed from: c, reason: collision with root package name */
    public final C0182k f4485c = new C0182k(new CopyOnWriteArrayList(), 0, (A) null);

    /* renamed from: d, reason: collision with root package name */
    public final G1.l f4486d = new G1.l(new CopyOnWriteArrayList(), 0, null);

    /* renamed from: e, reason: collision with root package name */
    public Looper f4487e;

    /* renamed from: f, reason: collision with root package name */
    public u1.g0 f4488f;

    /* renamed from: g, reason: collision with root package name */
    public E1.l f4489g;

    public boolean a(u1.G g5) {
        return false;
    }

    public abstract InterfaceC0318y b(A a5, N1.e eVar, long j5);

    public final void c(B b5) {
        HashSet hashSet = this.f4484b;
        boolean z4 = !hashSet.isEmpty();
        hashSet.remove(b5);
        if (z4 && hashSet.isEmpty()) {
            d();
        }
    }

    public void d() {
    }

    public final void e(B b5) {
        this.f4487e.getClass();
        HashSet hashSet = this.f4484b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(b5);
        if (isEmpty) {
            f();
        }
    }

    public void f() {
    }

    public u1.g0 g() {
        return null;
    }

    public abstract u1.G h();

    public boolean i() {
        return true;
    }

    public abstract void j();

    public final void k(B b5, A1.J j5, E1.l lVar) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.f4487e;
        x1.c.d(looper == null || looper == myLooper);
        this.f4489g = lVar;
        u1.g0 g0Var = this.f4488f;
        this.f4483a.add(b5);
        if (this.f4487e == null) {
            this.f4487e = myLooper;
            this.f4484b.add(b5);
            l(j5);
        } else if (g0Var != null) {
            e(b5);
            b5.a(this, g0Var);
        }
    }

    public abstract void l(A1.J j5);

    public final void m(u1.g0 g0Var) {
        this.f4488f = g0Var;
        Iterator it = this.f4483a.iterator();
        while (it.hasNext()) {
            ((B) it.next()).a(this, g0Var);
        }
    }

    public abstract void n(InterfaceC0318y interfaceC0318y);

    public final void o(B b5) {
        ArrayList arrayList = this.f4483a;
        arrayList.remove(b5);
        if (!arrayList.isEmpty()) {
            c(b5);
            return;
        }
        this.f4487e = null;
        this.f4488f = null;
        this.f4489g = null;
        this.f4484b.clear();
        p();
    }

    public abstract void p();

    public final void q(G1.m mVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f4486d.f2760c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            G1.k kVar = (G1.k) it.next();
            if (kVar.f2757b == mVar) {
                copyOnWriteArrayList.remove(kVar);
            }
        }
    }

    public final void r(E e5) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f4485c.f2632q;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            D d5 = (D) it.next();
            if (d5.f4343b == e5) {
                copyOnWriteArrayList.remove(d5);
            }
        }
    }

    public void s(u1.G g5) {
    }
}
