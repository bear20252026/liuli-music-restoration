package p3;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final int f13650a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13651b;

    public z(int i5, Object obj) {
        this.f13650a = i5;
        this.f13651b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f13650a == zVar.f13650a && C3.l.a(this.f13651b, zVar.f13651b);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.f13650a) * 31;
        Object obj = this.f13651b;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f13650a + ", value=" + this.f13651b + ')';
    }
}
