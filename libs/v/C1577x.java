package v;

/* renamed from: v.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1577x {

    /* renamed from: a, reason: collision with root package name */
    public final Z.e f15718a;

    public C1577x(Z.e eVar) {
        this.f15718a = eVar;
    }

    public final int a(int i5, T0.k kVar) {
        return this.f15718a.a(0, i5, kVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1577x) && C3.l.a(this.f15718a, ((C1577x) obj).f15718a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f15718a.f7923a);
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.f15718a + ')';
    }
}
