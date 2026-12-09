package N;

/* loaded from: classes.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public final Object f5560a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f5561b;

    public P(Integer num, Object obj) {
        this.f5560a = num;
        this.f5561b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p4 = (P) obj;
        return C3.l.a(this.f5560a, p4.f5560a) && C3.l.a(this.f5561b, p4.f5561b);
    }

    public final int hashCode() {
        Object obj = this.f5560a;
        int i5 = 0;
        int ordinal = (obj instanceof Enum ? ((Enum) obj).ordinal() : obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f5561b;
        if (obj2 instanceof Enum) {
            i5 = ((Enum) obj2).ordinal();
        } else if (obj2 != null) {
            i5 = obj2.hashCode();
        }
        return i5 + ordinal;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.f5560a + ", right=" + this.f5561b + ')';
    }
}
