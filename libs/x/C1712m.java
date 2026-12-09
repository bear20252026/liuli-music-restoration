package x;

/* renamed from: x.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1712m {

    /* renamed from: a, reason: collision with root package name */
    public final int f16624a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16625b;

    public C1712m(int i5, int i6) {
        this.f16624a = i5;
        this.f16625b = i6;
        if (i5 < 0) {
            throw new IllegalArgumentException("negative start index".toString());
        }
        if (i6 < i5) {
            throw new IllegalArgumentException("end index greater than start".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1712m)) {
            return false;
        }
        C1712m c1712m = (C1712m) obj;
        return this.f16624a == c1712m.f16624a && this.f16625b == c1712m.f16625b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f16625b) + (Integer.hashCode(this.f16624a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Interval(start=");
        sb.append(this.f16624a);
        sb.append(", end=");
        return B1.s.j(sb, this.f16625b, ')');
    }
}
