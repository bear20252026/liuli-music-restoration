package N0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class A {

    /* renamed from: n, reason: collision with root package name */
    public static final A f5816n;

    /* renamed from: o, reason: collision with root package name */
    public static final A f5817o;

    /* renamed from: p, reason: collision with root package name */
    public static final A f5818p;

    /* renamed from: q, reason: collision with root package name */
    public static final A f5819q;

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ A[] f5820r;

    /* JADX WARN: Type inference failed for: r0v0, types: [N0.A, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [N0.A, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [N0.A, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [N0.A, java.lang.Enum] */
    static {
        ?? r02 = new Enum("StartInput", 0);
        f5816n = r02;
        ?? r12 = new Enum("StopInput", 1);
        f5817o = r12;
        ?? r22 = new Enum("ShowKeyboard", 2);
        f5818p = r22;
        ?? r32 = new Enum("HideKeyboard", 3);
        f5819q = r32;
        f5820r = new A[]{r02, r12, r22, r32};
    }

    public static A valueOf(String str) {
        return (A) Enum.valueOf(A.class, str);
    }

    public static A[] values() {
        return (A[]) f5820r.clone();
    }
}
