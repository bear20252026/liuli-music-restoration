package w0;

/* renamed from: w0.Q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1623Q {

    /* renamed from: a, reason: collision with root package name */
    public boolean f16033a;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(AbstractC1623Q abstractC1623Q, AbstractC1624S abstractC1624S) {
        abstractC1623Q.getClass();
        if (abstractC1624S instanceof y0.S) {
            ((y0.S) abstractC1624S).U(abstractC1623Q.f16033a);
        }
    }

    public static void d(AbstractC1623Q abstractC1623Q, AbstractC1624S abstractC1624S, int i5, int i6) {
        abstractC1623Q.getClass();
        long a5 = m4.l.a(i5, i6);
        a(abstractC1623Q, abstractC1624S);
        abstractC1624S.k0(T0.h.c(a5, abstractC1624S.f16038r), 0.0f, null);
    }

    public static void e(AbstractC1623Q abstractC1623Q, AbstractC1624S abstractC1624S, long j5) {
        abstractC1623Q.getClass();
        a(abstractC1623Q, abstractC1624S);
        abstractC1624S.k0(T0.h.c(j5, abstractC1624S.f16038r), 0.0f, null);
    }

    public static void f(AbstractC1623Q abstractC1623Q, AbstractC1624S abstractC1624S, int i5, int i6) {
        long a5 = m4.l.a(i5, i6);
        if (abstractC1623Q.b() == T0.k.f7205n || abstractC1623Q.c() == 0) {
            a(abstractC1623Q, abstractC1624S);
            abstractC1624S.k0(T0.h.c(a5, abstractC1624S.f16038r), 0.0f, null);
        } else {
            long a6 = m4.l.a((abstractC1623Q.c() - abstractC1624S.f16034n) - ((int) (a5 >> 32)), (int) (a5 & 4294967295L));
            a(abstractC1623Q, abstractC1624S);
            abstractC1624S.k0(T0.h.c(a6, abstractC1624S.f16038r), 0.0f, null);
        }
    }

    public static void g(AbstractC1623Q abstractC1623Q, AbstractC1624S abstractC1624S, int i5, int i6) {
        int i7 = AbstractC1626U.f16043b;
        C1625T c1625t = C1625T.f16039p;
        long a5 = m4.l.a(i5, i6);
        if (abstractC1623Q.b() == T0.k.f7205n || abstractC1623Q.c() == 0) {
            a(abstractC1623Q, abstractC1624S);
            abstractC1624S.k0(T0.h.c(a5, abstractC1624S.f16038r), 0.0f, c1625t);
        } else {
            long a6 = m4.l.a((abstractC1623Q.c() - abstractC1624S.f16034n) - ((int) (a5 >> 32)), (int) (a5 & 4294967295L));
            a(abstractC1623Q, abstractC1624S);
            abstractC1624S.k0(T0.h.c(a6, abstractC1624S.f16038r), 0.0f, c1625t);
        }
    }

    public static void h(AbstractC1623Q abstractC1623Q, AbstractC1624S abstractC1624S, long j5) {
        int i5 = AbstractC1626U.f16043b;
        C1625T c1625t = C1625T.f16039p;
        if (abstractC1623Q.b() == T0.k.f7205n || abstractC1623Q.c() == 0) {
            a(abstractC1623Q, abstractC1624S);
            abstractC1624S.k0(T0.h.c(j5, abstractC1624S.f16038r), 0.0f, c1625t);
        } else {
            long a5 = m4.l.a((abstractC1623Q.c() - abstractC1624S.f16034n) - ((int) (j5 >> 32)), (int) (j5 & 4294967295L));
            a(abstractC1623Q, abstractC1624S);
            abstractC1624S.k0(T0.h.c(a5, abstractC1624S.f16038r), 0.0f, c1625t);
        }
    }

    public static void i(AbstractC1623Q abstractC1623Q, AbstractC1624S abstractC1624S, int i5, int i6, B3.c cVar, int i7) {
        if ((i7 & 8) != 0) {
            int i8 = AbstractC1626U.f16043b;
            cVar = C1625T.f16039p;
        }
        abstractC1623Q.getClass();
        long a5 = m4.l.a(i5, i6);
        a(abstractC1623Q, abstractC1624S);
        abstractC1624S.k0(T0.h.c(a5, abstractC1624S.f16038r), 0.0f, cVar);
    }

    public static void j(AbstractC1623Q abstractC1623Q, AbstractC1624S abstractC1624S, long j5) {
        int i5 = AbstractC1626U.f16043b;
        C1625T c1625t = C1625T.f16039p;
        abstractC1623Q.getClass();
        a(abstractC1623Q, abstractC1624S);
        abstractC1624S.k0(T0.h.c(j5, abstractC1624S.f16038r), 0.0f, c1625t);
    }

    public abstract T0.k b();

    public abstract int c();
}
