package s0;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final int f14665a;

    public final boolean equals(Object obj) {
        if (obj instanceof t) {
            return this.f14665a == ((t) obj).f14665a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f14665a);
    }

    public final String toString() {
        return "PointerKeyboardModifiers(packedValue=" + this.f14665a + ')';
    }
}
