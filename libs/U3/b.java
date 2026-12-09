package U3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: n, reason: collision with root package name */
    public static final b f7282n;

    /* renamed from: o, reason: collision with root package name */
    public static final b f7283o;

    /* renamed from: p, reason: collision with root package name */
    public static final b f7284p;

    /* renamed from: q, reason: collision with root package name */
    public static final b f7285q;

    /* renamed from: r, reason: collision with root package name */
    public static final b f7286r;

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ b[] f7287s;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, U3.b] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, U3.b] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, U3.b] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, U3.b] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, U3.b] */
    static {
        ?? r02 = new Enum("CPU_ACQUIRED", 0);
        f7282n = r02;
        ?? r12 = new Enum("BLOCKING", 1);
        f7283o = r12;
        ?? r22 = new Enum("PARKING", 2);
        f7284p = r22;
        ?? r32 = new Enum("DORMANT", 3);
        f7285q = r32;
        ?? r42 = new Enum("TERMINATED", 4);
        f7286r = r42;
        b[] bVarArr = {r02, r12, r22, r32, r42};
        f7287s = bVarArr;
        e3.f.s(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f7287s.clone();
    }
}
