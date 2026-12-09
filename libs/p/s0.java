package p;

/* loaded from: classes.dex */
public final class s0 implements r0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f13484a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13485b;

    public s0(Object obj, Object obj2) {
        this.f13484a = obj;
        this.f13485b = obj2;
    }

    @Override // p.r0
    public final Object a() {
        return this.f13484a;
    }

    @Override // p.r0
    public final Object c() {
        return this.f13485b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r0) {
            r0 r0Var = (r0) obj;
            if (C3.l.a(this.f13484a, r0Var.a())) {
                if (C3.l.a(this.f13485b, r0Var.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f13484a;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f13485b;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
