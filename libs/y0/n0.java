package y0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class n0 {

    /* renamed from: n, reason: collision with root package name */
    public static final n0 f17185n;

    /* renamed from: o, reason: collision with root package name */
    public static final n0 f17186o;

    /* renamed from: p, reason: collision with root package name */
    public static final n0 f17187p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ n0[] f17188q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, y0.n0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, y0.n0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, y0.n0] */
    static {
        ?? r02 = new Enum("ContinueTraversal", 0);
        f17185n = r02;
        ?? r12 = new Enum("SkipSubtreeAndContinueTraversal", 1);
        f17186o = r12;
        ?? r22 = new Enum("CancelTraversal", 2);
        f17187p = r22;
        f17188q = new n0[]{r02, r12, r22};
    }

    public static n0 valueOf(String str) {
        return (n0) Enum.valueOf(n0.class, str);
    }

    public static n0[] values() {
        return (n0[]) f17188q.clone();
    }
}
