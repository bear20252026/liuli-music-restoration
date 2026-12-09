package T0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: n, reason: collision with root package name */
    public static final k f7205n;

    /* renamed from: o, reason: collision with root package name */
    public static final k f7206o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ k[] f7207p;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, T0.k] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, T0.k] */
    static {
        ?? r02 = new Enum("Ltr", 0);
        f7205n = r02;
        ?? r12 = new Enum("Rtl", 1);
        f7206o = r12;
        f7207p = new k[]{r02, r12};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f7207p.clone();
    }
}
