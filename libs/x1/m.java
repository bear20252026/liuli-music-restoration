package x1;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final Object f16684a;

    /* renamed from: b, reason: collision with root package name */
    public c4.e f16685b = new c4.e();

    /* renamed from: c, reason: collision with root package name */
    public boolean f16686c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f16687d;

    public m(Object obj) {
        this.f16684a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        return this.f16684a.equals(((m) obj).f16684a);
    }

    public final int hashCode() {
        return this.f16684a.hashCode();
    }
}
