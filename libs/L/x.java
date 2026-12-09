package L;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: n, reason: collision with root package name */
    public static final x f4847n;

    /* renamed from: o, reason: collision with root package name */
    public static final x f4848o;

    /* renamed from: p, reason: collision with root package name */
    public static final x f4849p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ x[] f4850q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, L.x] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, L.x] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, L.x] */
    static {
        ?? r02 = new Enum("Focused", 0);
        f4847n = r02;
        ?? r12 = new Enum("UnfocusedEmpty", 1);
        f4848o = r12;
        ?? r22 = new Enum("UnfocusedNotEmpty", 2);
        f4849p = r22;
        f4850q = new x[]{r02, r12, r22};
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) f4850q.clone();
    }
}
