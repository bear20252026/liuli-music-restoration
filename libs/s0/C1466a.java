package s0;

/* renamed from: s0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1466a implements InterfaceC1478m {

    /* renamed from: b, reason: collision with root package name */
    public final int f14601b;

    public C1466a(int i5) {
        this.f14601b = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C1466a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C3.l.d(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        return this.f14601b == ((C1466a) obj).f14601b;
    }

    public final int hashCode() {
        return this.f14601b;
    }

    public final String toString() {
        return B1.s.j(new StringBuilder("AndroidPointerIcon(type="), this.f14601b, ')');
    }
}
