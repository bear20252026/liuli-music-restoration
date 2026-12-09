package p0;

/* renamed from: p0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1275a {

    /* renamed from: a, reason: collision with root package name */
    public final int f13561a;

    public final boolean equals(Object obj) {
        if (obj instanceof C1275a) {
            return this.f13561a == ((C1275a) obj).f13561a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f13561a);
    }

    public final String toString() {
        int i5 = this.f13561a;
        return i5 == 1 ? "Touch" : i5 == 2 ? "Keyboard" : "Error";
    }
}
