package N3;

/* loaded from: classes.dex */
public abstract class p0 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f6087a = new ThreadLocal();

    public static P a() {
        ThreadLocal threadLocal = f6087a;
        P p4 = (P) threadLocal.get();
        if (p4 != null) {
            return p4;
        }
        C0399d c0399d = new C0399d(Thread.currentThread());
        threadLocal.set(c0399d);
        return c0399d;
    }
}
