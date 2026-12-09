package androidx.lifecycle;

/* renamed from: androidx.lifecycle.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0517l {
    public static EnumC0519n a(EnumC0520o enumC0520o) {
        C3.l.f(enumC0520o, "state");
        int ordinal = enumC0520o.ordinal();
        if (ordinal == 1) {
            return EnumC0519n.ON_CREATE;
        }
        if (ordinal == 2) {
            return EnumC0519n.ON_START;
        }
        if (ordinal != 3) {
            return null;
        }
        return EnumC0519n.ON_RESUME;
    }
}
