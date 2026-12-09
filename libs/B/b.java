package B;

/* loaded from: classes.dex */
public final class b implements a {

    /* renamed from: a, reason: collision with root package name */
    public final float f332a;

    public b(float f5) {
        this.f332a = f5;
    }

    @Override // B.a
    public final float a(long j5, T0.b bVar) {
        return bVar.B(this.f332a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && T0.e.a(this.f332a, ((b) obj).f332a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f332a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f332a + ".dp)";
    }
}
