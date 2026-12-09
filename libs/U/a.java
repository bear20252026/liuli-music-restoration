package U;

import B1.s;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f7242a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f7242a == ((a) obj).f7242a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7242a);
    }

    public final String toString() {
        return s.j(new StringBuilder("DeltaCounter(count="), this.f7242a, ')');
    }
}
