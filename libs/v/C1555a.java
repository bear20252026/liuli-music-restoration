package v;

import N.C0346d;
import N.C0357i0;
import c1.C0563c;

/* renamed from: v.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1555a implements X {

    /* renamed from: a, reason: collision with root package name */
    public final int f15645a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15646b;

    /* renamed from: c, reason: collision with root package name */
    public final C0357i0 f15647c;

    /* renamed from: d, reason: collision with root package name */
    public final C0357i0 f15648d;

    public C1555a(int i5, String str) {
        this.f15645a = i5;
        this.f15646b = str;
        C0563c c0563c = C0563c.f8766e;
        N.V v4 = N.V.f5595s;
        this.f15647c = C0346d.Q(c0563c, v4);
        this.f15648d = C0346d.Q(Boolean.TRUE, v4);
    }

    @Override // v.X
    public final int a(T0.b bVar, T0.k kVar) {
        return e().f8767a;
    }

    @Override // v.X
    public final int b(T0.b bVar, T0.k kVar) {
        return e().f8769c;
    }

    @Override // v.X
    public final int c(T0.b bVar) {
        return e().f8768b;
    }

    @Override // v.X
    public final int d(T0.b bVar) {
        return e().f8770d;
    }

    public final C0563c e() {
        return (C0563c) this.f15647c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1555a) {
            return this.f15645a == ((C1555a) obj).f15645a;
        }
        return false;
    }

    public final void f(h1.U u4, int i5) {
        int i6 = this.f15645a;
        if (i5 == 0 || (i5 & i6) != 0) {
            this.f15647c.setValue(u4.f9913a.f(i6));
            this.f15648d.setValue(Boolean.valueOf(u4.f9913a.o(i6)));
        }
    }

    public final int hashCode() {
        return this.f15645a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f15646b);
        sb.append('(');
        sb.append(e().f8767a);
        sb.append(", ");
        sb.append(e().f8768b);
        sb.append(", ");
        sb.append(e().f8769c);
        sb.append(", ");
        return B1.s.j(sb, e().f8770d, ')');
    }
}
