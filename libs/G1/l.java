package G1;

import D1.b0;
import D1.h0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final int f2758a;

    /* renamed from: b, reason: collision with root package name */
    public final K1.A f2759b;

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f2760c;

    public l(CopyOnWriteArrayList copyOnWriteArrayList, int i5, K1.A a5) {
        this.f2760c = copyOnWriteArrayList;
        this.f2758a = i5;
        this.f2759b = a5;
    }

    public final void a() {
        Iterator it = this.f2760c.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            x1.y.I(kVar.f2756a, new j(this, kVar.f2757b, 3));
        }
    }

    public final void b() {
        Iterator it = this.f2760c.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            x1.y.I(kVar.f2756a, new j(this, kVar.f2757b, 1));
        }
    }

    public final void c() {
        Iterator it = this.f2760c.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            x1.y.I(kVar.f2756a, new j(this, kVar.f2757b, 2));
        }
    }

    public final void d(int i5) {
        Iterator it = this.f2760c.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            x1.y.I(kVar.f2756a, new h0(this, kVar.f2757b, i5, 2));
        }
    }

    public final void e(Exception exc) {
        Iterator it = this.f2760c.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            x1.y.I(kVar.f2756a, new b0(this, kVar.f2757b, exc, 4));
        }
    }

    public final void f() {
        Iterator it = this.f2760c.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            x1.y.I(kVar.f2756a, new j(this, kVar.f2757b, 0));
        }
    }
}
