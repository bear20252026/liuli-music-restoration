package Q1;

/* loaded from: classes.dex */
public final class D {

    /* renamed from: c, reason: collision with root package name */
    public static final D f6521c = new D(0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final long f6522a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6523b;

    public D(long j5, long j6) {
        this.f6522a = j5;
        this.f6523b = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || D.class != obj.getClass()) {
            return false;
        }
        D d5 = (D) obj;
        return this.f6522a == d5.f6522a && this.f6523b == d5.f6523b;
    }

    public final int hashCode() {
        return (((int) this.f6522a) * 31) + ((int) this.f6523b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[timeUs=");
        sb.append(this.f6522a);
        sb.append(", position=");
        return B1.s.f(this.f6523b, "]", sb);
    }
}
