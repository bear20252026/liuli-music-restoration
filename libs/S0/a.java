package S0;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final float f7058a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return Float.compare(this.f7058a, ((a) obj).f7058a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7058a);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.f7058a + ')';
    }
}
