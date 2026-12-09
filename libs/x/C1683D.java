package x;

import N.C0346d;
import N.C0351f0;
import N.C0357i0;
import N.V;

/* renamed from: x.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1683D {

    /* renamed from: a, reason: collision with root package name */
    public final Object f16528a;

    /* renamed from: b, reason: collision with root package name */
    public final C1684E f16529b;

    /* renamed from: c, reason: collision with root package name */
    public final C0351f0 f16530c = C0346d.O(-1);

    /* renamed from: d, reason: collision with root package name */
    public final C0351f0 f16531d = C0346d.O(0);

    /* renamed from: e, reason: collision with root package name */
    public final C0357i0 f16532e;

    /* renamed from: f, reason: collision with root package name */
    public final C0357i0 f16533f;

    public C1683D(Object obj, C1684E c1684e) {
        this.f16528a = obj;
        this.f16529b = c1684e;
        V v4 = V.f5595s;
        this.f16532e = C0346d.Q(null, v4);
        this.f16533f = C0346d.Q(null, v4);
    }

    public final int a() {
        return this.f16531d.j();
    }

    public final C1683D b() {
        C0351f0 c0351f0 = this.f16531d;
        if (c0351f0.j() == 0) {
            this.f16529b.f16534n.add(this);
            C1683D c1683d = (C1683D) this.f16533f.getValue();
            if (c1683d != null) {
                c1683d.b();
            } else {
                c1683d = null;
            }
            this.f16532e.setValue(c1683d);
        }
        c0351f0.k(c0351f0.j() + 1);
        return this;
    }

    public final void c() {
        C0351f0 c0351f0 = this.f16531d;
        if (c0351f0.j() <= 0) {
            throw new IllegalStateException("Release should only be called once".toString());
        }
        c0351f0.k(c0351f0.j() - 1);
        if (c0351f0.j() == 0) {
            this.f16529b.f16534n.remove(this);
            C0357i0 c0357i0 = this.f16532e;
            C1683D c1683d = (C1683D) c0357i0.getValue();
            if (c1683d != null) {
                c1683d.c();
            }
            c0357i0.setValue(null);
        }
    }
}
