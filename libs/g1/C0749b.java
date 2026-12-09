package g1;

import java.util.Objects;

/* renamed from: g1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0749b {

    /* renamed from: a, reason: collision with root package name */
    public final Object f9695a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9696b;

    public C0749b(Object obj, Object obj2) {
        this.f9695a = obj;
        this.f9696b = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0749b)) {
            return false;
        }
        C0749b c0749b = (C0749b) obj;
        return Objects.equals(c0749b.f9695a, this.f9695a) && Objects.equals(c0749b.f9696b, this.f9696b);
    }

    public final int hashCode() {
        Object obj = this.f9695a;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f9696b;
        return (obj2 != null ? obj2.hashCode() : 0) ^ hashCode;
    }

    public final String toString() {
        return "Pair{" + this.f9695a + " " + this.f9696b + "}";
    }
}
