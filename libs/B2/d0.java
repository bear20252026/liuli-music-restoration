package B2;

import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f575b = new LinkedHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f576a = new LinkedHashMap();

    public final void a(c0 c0Var) {
        C3.l.f(c0Var, "navigator");
        String w4 = m4.l.w(c0Var.getClass());
        if (w4.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string".toString());
        }
        LinkedHashMap linkedHashMap = this.f576a;
        c0 c0Var2 = (c0) linkedHashMap.get(w4);
        if (C3.l.a(c0Var2, c0Var)) {
            return;
        }
        boolean z4 = false;
        if (c0Var2 != null && c0Var2.f574b) {
            z4 = true;
        }
        if (!(!z4)) {
            throw new IllegalStateException(("Navigator " + c0Var + " is replacing an already attached " + c0Var2).toString());
        }
        if (!c0Var.f574b) {
            return;
        }
        throw new IllegalStateException(("Navigator " + c0Var + " is already attached to another NavController").toString());
    }

    public final c0 b(String str) {
        C3.l.f(str, "name");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string".toString());
        }
        c0 c0Var = (c0) this.f576a.get(str);
        if (c0Var != null) {
            return c0Var;
        }
        throw new IllegalStateException(B1.s.i("Could not find Navigator with name \"", str, "\". You must call NavController.addNavigator() for each navigation type."));
    }
}
