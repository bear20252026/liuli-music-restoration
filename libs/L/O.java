package L;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class O {

    /* renamed from: n, reason: collision with root package name */
    public static final O f4763n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ O[] f4764o;

    /* JADX INFO: Fake field, exist only in values array */
    O EF0;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, L.O] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, L.O] */
    static {
        ?? r02 = new Enum("Filled", 0);
        ?? r12 = new Enum("Outlined", 1);
        f4763n = r12;
        f4764o = new O[]{r02, r12};
    }

    public static O valueOf(String str) {
        return (O) Enum.valueOf(O.class, str);
    }

    public static O[] values() {
        return (O[]) f4764o.clone();
    }
}
