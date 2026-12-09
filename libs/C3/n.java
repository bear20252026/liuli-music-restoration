package C3;

/* loaded from: classes.dex */
public final class n extends o implements I3.d, B3.c {
    public n(String str, String str2) {
        super(c.f1280n, F0.s.class, str, str2, 1);
    }

    @Override // C3.d
    public final I3.a b() {
        x.f1302a.getClass();
        return this;
    }

    public final void f() {
        if (this.f1296t) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        I3.a e5 = e();
        if (e5 == this) {
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ((n) ((I3.d) e5)).f();
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        f();
        throw null;
    }
}
