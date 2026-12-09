package e0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: n, reason: collision with root package name */
    public static final r f9234n;

    /* renamed from: o, reason: collision with root package name */
    public static final r f9235o;

    /* renamed from: p, reason: collision with root package name */
    public static final r f9236p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ r[] f9237q;

    /* JADX WARN: Type inference failed for: r0v0, types: [e0.r, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [e0.r, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [e0.r, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [e0.r, java.lang.Enum] */
    static {
        ?? r02 = new Enum("Active", 0);
        f9234n = r02;
        ?? r12 = new Enum("ActiveParent", 1);
        f9235o = r12;
        ?? r22 = new Enum("Captured", 2);
        ?? r32 = new Enum("Inactive", 3);
        f9236p = r32;
        f9237q = new r[]{r02, r12, r22, r32};
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f9237q.clone();
    }

    public final boolean a() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return true;
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                return true;
            }
            if (ordinal != 3) {
                throw new RuntimeException();
            }
        }
        return false;
    }
}
