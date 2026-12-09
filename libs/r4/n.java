package r4;

import java.io.FileNotFoundException;
import java.util.List;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final u f14170a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [r4.u] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    static {
        ?? r02;
        try {
            Class.forName("java.nio.file.Files");
            r02 = new Object();
        } catch (ClassNotFoundException unused) {
            r02 = new Object();
        }
        f14170a = r02;
        String str = y.f14190o;
        String property = System.getProperty("java.io.tmpdir");
        C3.l.e(property, "getProperty(...)");
        d.F.v(property, false);
        ClassLoader classLoader = s4.e.class.getClassLoader();
        C3.l.e(classLoader, "getClassLoader(...)");
        new s4.e(classLoader);
    }

    public abstract F a(y yVar);

    public abstract void b(y yVar, y yVar2);

    public abstract void c(y yVar);

    public abstract void d(y yVar);

    public final void e(y yVar) {
        C3.l.f(yVar, "path");
        d(yVar);
    }

    public final boolean f(y yVar) {
        C3.l.f(yVar, "path");
        return i(yVar) != null;
    }

    public abstract List g(y yVar);

    public final m h(y yVar) {
        C3.l.f(yVar, "path");
        m i5 = i(yVar);
        if (i5 != null) {
            return i5;
        }
        throw new FileNotFoundException("no such file: " + yVar);
    }

    public abstract m i(y yVar);

    public abstract t j(y yVar);

    public abstract F k(y yVar);

    public abstract H l(y yVar);
}
