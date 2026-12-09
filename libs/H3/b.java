package H3;

import java.util.Iterator;

/* loaded from: classes.dex */
public class b implements Iterable, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final int f3024n;

    /* renamed from: o, reason: collision with root package name */
    public final int f3025o;

    /* renamed from: p, reason: collision with root package name */
    public final int f3026p;

    public b(int i5, int i6, int i7) {
        if (i7 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i7 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f3024n = i5;
        this.f3025o = e3.d.N(i5, i6, i7);
        this.f3026p = i7;
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            if (!isEmpty() || !((b) obj).isEmpty()) {
                b bVar = (b) obj;
                if (this.f3024n != bVar.f3024n || this.f3025o != bVar.f3025o || this.f3026p != bVar.f3026p) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f3024n * 31) + this.f3025o) * 31) + this.f3026p;
    }

    public boolean isEmpty() {
        int i5 = this.f3026p;
        int i6 = this.f3025o;
        int i7 = this.f3024n;
        if (i5 > 0) {
            if (i7 <= i6) {
                return false;
            }
        } else if (i7 >= i6) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new c(this.f3024n, this.f3025o, this.f3026p);
    }

    public String toString() {
        StringBuilder sb;
        int i5 = this.f3025o;
        int i6 = this.f3024n;
        int i7 = this.f3026p;
        if (i7 > 0) {
            sb = new StringBuilder();
            sb.append(i6);
            sb.append("..");
            sb.append(i5);
            sb.append(" step ");
            sb.append(i7);
        } else {
            sb = new StringBuilder();
            sb.append(i6);
            sb.append(" downTo ");
            sb.append(i5);
            sb.append(" step ");
            sb.append(-i7);
        }
        return sb.toString();
    }
}
