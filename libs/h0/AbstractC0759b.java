package h0;

/* renamed from: h0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0759b {

    /* renamed from: a, reason: collision with root package name */
    public static final long f9792a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f9793b;

    /* renamed from: c, reason: collision with root package name */
    public static final long f9794c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f9795d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f9796e = 0;

    static {
        long j5 = 3;
        long j6 = j5 << 32;
        f9792a = (0 & 4294967295L) | j6;
        f9793b = (1 & 4294967295L) | j6;
        f9794c = j6 | (2 & 4294967295L);
        f9795d = (j5 & 4294967295L) | (4 << 32);
    }

    public static final boolean a(long j5, long j6) {
        return j5 == j6;
    }

    public static String b(long j5) {
        return a(j5, f9792a) ? "Rgb" : a(j5, f9793b) ? "Xyz" : a(j5, f9794c) ? "Lab" : a(j5, f9795d) ? "Cmyk" : "Unknown";
    }
}
