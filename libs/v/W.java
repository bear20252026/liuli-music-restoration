package v;

import N.C0346d;
import N.C0357i0;

/* loaded from: classes.dex */
public final class W implements X {

    /* renamed from: a, reason: collision with root package name */
    public final String f15620a;

    /* renamed from: b, reason: collision with root package name */
    public final C0357i0 f15621b;

    public W(C1553E c1553e, String str) {
        this.f15620a = str;
        this.f15621b = C0346d.Q(c1553e, N.V.f5595s);
    }

    @Override // v.X
    public final int a(T0.b bVar, T0.k kVar) {
        return e().f15579a;
    }

    @Override // v.X
    public final int b(T0.b bVar, T0.k kVar) {
        return e().f15581c;
    }

    @Override // v.X
    public final int c(T0.b bVar) {
        return e().f15580b;
    }

    @Override // v.X
    public final int d(T0.b bVar) {
        return e().f15582d;
    }

    public final C1553E e() {
        return (C1553E) this.f15621b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof W) {
            return C3.l.a(e(), ((W) obj).e());
        }
        return false;
    }

    public final void f(C1553E c1553e) {
        this.f15621b.setValue(c1553e);
    }

    public final int hashCode() {
        return this.f15620a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f15620a);
        sb.append("(left=");
        sb.append(e().f15579a);
        sb.append(", top=");
        sb.append(e().f15580b);
        sb.append(", right=");
        sb.append(e().f15581c);
        sb.append(", bottom=");
        return B1.s.j(sb, e().f15582d, ')');
    }
}
