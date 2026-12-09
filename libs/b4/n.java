package b4;

import a4.S;
import a4.f0;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final a4.B f8740a = S.a("kotlinx.serialization.json.JsonUnquotedLiteral", f0.f8120a);

    public static final C a(String str) {
        return str == null ? u.INSTANCE : new r(str, true);
    }

    public static final C b(m mVar) {
        C c5 = mVar instanceof C ? (C) mVar : null;
        if (c5 != null) {
            return c5;
        }
        throw new IllegalArgumentException("Element " + C3.x.a(mVar.getClass()) + " is not a JsonPrimitive");
    }
}
