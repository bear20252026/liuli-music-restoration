package k3;

/* loaded from: classes.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f10943a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10944b;

    public v0(long j5, String str) {
        C3.l.f(str, "text");
        this.f10943a = j5;
        this.f10944b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return this.f10943a == v0Var.f10943a && C3.l.a(this.f10944b, v0Var.f10944b);
    }

    public final int hashCode() {
        return this.f10944b.hashCode() + (Long.hashCode(this.f10943a) * 31);
    }

    public final String toString() {
        return "ToastMessage(id=" + this.f10943a + ", text=" + this.f10944b + ")";
    }
}
