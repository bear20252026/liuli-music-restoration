package Q1;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    public final D f6519a;

    /* renamed from: b, reason: collision with root package name */
    public final D f6520b;

    public B(D d5, D d6) {
        this.f6519a = d5;
        this.f6520b = d6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || B.class != obj.getClass()) {
            return false;
        }
        B b5 = (B) obj;
        return this.f6519a.equals(b5.f6519a) && this.f6520b.equals(b5.f6520b);
    }

    public final int hashCode() {
        return this.f6520b.hashCode() + (this.f6519a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        D d5 = this.f6519a;
        sb.append(d5);
        D d6 = this.f6520b;
        if (d5.equals(d6)) {
            str = "";
        } else {
            str = ", " + d6;
        }
        return B1.s.l(sb, str, "]");
    }
}
