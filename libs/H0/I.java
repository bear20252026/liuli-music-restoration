package H0;

/* loaded from: classes.dex */
public final class I {

    /* renamed from: b, reason: collision with root package name */
    public static final long f2846b = J2.a.w(0, 0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f2847c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f2848a;

    public /* synthetic */ I(long j5) {
        this.f2848a = j5;
    }

    public static final boolean a(long j5, long j6) {
        return j5 == j6;
    }

    public static final boolean b(long j5) {
        return ((int) (j5 >> 32)) == ((int) (j5 & 4294967295L));
    }

    public static final int c(long j5) {
        return d(j5) - e(j5);
    }

    public static final int d(long j5) {
        int i5 = (int) (j5 >> 32);
        int i6 = (int) (j5 & 4294967295L);
        return i5 > i6 ? i5 : i6;
    }

    public static final int e(long j5) {
        int i5 = (int) (j5 >> 32);
        int i6 = (int) (j5 & 4294967295L);
        return i5 > i6 ? i6 : i5;
    }

    public static final boolean f(long j5) {
        return ((int) (j5 >> 32)) > ((int) (j5 & 4294967295L));
    }

    public static String g(long j5) {
        StringBuilder sb = new StringBuilder("TextRange(");
        sb.append((int) (j5 >> 32));
        sb.append(", ");
        return B1.s.j(sb, (int) (j5 & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof I) {
            return this.f2848a == ((I) obj).f2848a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2848a);
    }

    public final String toString() {
        return g(this.f2848a);
    }
}
