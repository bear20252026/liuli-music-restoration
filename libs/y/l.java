package y;

/* loaded from: classes.dex */
public final class l implements m {

    /* renamed from: a, reason: collision with root package name */
    public final float f16889a;

    public l(float f5) {
        this.f16889a = f5;
    }

    @Override // y.m
    public final int a(T0.b bVar, int i5) {
        return bVar.Q(this.f16889a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        return T0.e.a(this.f16889a, ((l) obj).f16889a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f16889a);
    }
}
