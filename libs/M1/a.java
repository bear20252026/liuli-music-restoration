package M1;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f5282a;

    /* renamed from: b, reason: collision with root package name */
    public final long f5283b;

    public a(long j5, long j6) {
        this.f5282a = j5;
        this.f5283b = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f5282a == aVar.f5282a && this.f5283b == aVar.f5283b;
    }

    public final int hashCode() {
        return (((int) this.f5282a) * 31) + ((int) this.f5283b);
    }
}
