package S0;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: c, reason: collision with root package name */
    public static final o f7084c = new o(E3.a.V(0), E3.a.V(0));

    /* renamed from: a, reason: collision with root package name */
    public final long f7085a;

    /* renamed from: b, reason: collision with root package name */
    public final long f7086b;

    public o(long j5, long j6) {
        this.f7085a = j5;
        this.f7086b = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return T0.m.a(this.f7085a, oVar.f7085a) && T0.m.a(this.f7086b, oVar.f7086b);
    }

    public final int hashCode() {
        T0.n[] nVarArr = T0.m.f7209b;
        return Long.hashCode(this.f7086b) + (Long.hashCode(this.f7085a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) T0.m.d(this.f7085a)) + ", restLine=" + ((Object) T0.m.d(this.f7086b)) + ')';
    }
}
