package g3;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class l extends e3.g {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f9759a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f9760b;

    /* renamed from: c, reason: collision with root package name */
    public static final long f9761c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f9762d;

    /* renamed from: e, reason: collision with root package name */
    public static final long f9763e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f9764f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e5) {
                throw new RuntimeException("Could not initialize intrinsics", e5.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new k());
        }
        try {
            f9761c = unsafe.objectFieldOffset(n.class.getDeclaredField("p"));
            f9760b = unsafe.objectFieldOffset(n.class.getDeclaredField("o"));
            f9762d = unsafe.objectFieldOffset(n.class.getDeclaredField("n"));
            f9763e = unsafe.objectFieldOffset(m.class.getDeclaredField("a"));
            f9764f = unsafe.objectFieldOffset(m.class.getDeclaredField("b"));
            f9759a = unsafe;
        } catch (NoSuchFieldException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // e3.g
    public final C0756d A(n nVar) {
        C0756d c0756d;
        C0756d c0756d2 = C0756d.f9748d;
        do {
            c0756d = nVar.f9773o;
            if (c0756d2 == c0756d) {
                return c0756d;
            }
        } while (!q(nVar, c0756d, c0756d2));
        return c0756d;
    }

    @Override // e3.g
    public final m B(n nVar) {
        m mVar;
        m mVar2 = m.f9765c;
        do {
            mVar = nVar.f9774p;
            if (mVar2 == mVar) {
                return mVar;
            }
        } while (!s(nVar, mVar, mVar2));
        return mVar;
    }

    @Override // e3.g
    public final void G(m mVar, m mVar2) {
        f9759a.putObject(mVar, f9764f, mVar2);
    }

    @Override // e3.g
    public final void H(m mVar, Thread thread) {
        f9759a.putObject(mVar, f9763e, thread);
    }

    @Override // e3.g
    public final boolean q(n nVar, C0756d c0756d, C0756d c0756d2) {
        return j.a(f9759a, nVar, f9760b, c0756d, c0756d2);
    }

    @Override // e3.g
    public final boolean r(n nVar, Object obj, Object obj2) {
        return j.a(f9759a, nVar, f9762d, obj, obj2);
    }

    @Override // e3.g
    public final boolean s(n nVar, m mVar, m mVar2) {
        return j.a(f9759a, nVar, f9761c, mVar, mVar2);
    }
}
