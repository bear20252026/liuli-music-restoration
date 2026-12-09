package q;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class n0 {

    /* renamed from: n, reason: collision with root package name */
    public static final n0 f13843n;

    /* renamed from: o, reason: collision with root package name */
    public static final n0 f13844o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ n0[] f13845p;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, q.n0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, q.n0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, q.n0] */
    static {
        ?? r02 = new Enum("Default", 0);
        f13843n = r02;
        ?? r12 = new Enum("UserInput", 1);
        f13844o = r12;
        f13845p = new n0[]{r02, r12, new Enum("PreventUserInput", 2)};
    }

    public static n0 valueOf(String str) {
        return (n0) Enum.valueOf(n0.class, str);
    }

    public static n0[] values() {
        return (n0[]) f13845p.clone();
    }
}
