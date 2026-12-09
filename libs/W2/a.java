package W2;

import m4.l;

/* loaded from: classes.dex */
public final class a extends l {

    /* renamed from: m, reason: collision with root package name */
    public final int f7661m;

    public a(int i5) {
        super(24);
        this.f7661m = i5;
        if (i5 <= 0) {
            throw new IllegalArgumentException("px must be > 0.".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            if (this.f7661m == ((a) obj).f7661m) {
                return true;
            }
        }
        return false;
    }

    @Override // m4.l
    public final int hashCode() {
        return this.f7661m;
    }

    @Override // m4.l
    public final String toString() {
        return String.valueOf(this.f7661m);
    }
}
