package C;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class W {

    /* renamed from: n, reason: collision with root package name */
    public static final W f824n;

    /* renamed from: o, reason: collision with root package name */
    public static final W f825o;

    /* renamed from: p, reason: collision with root package name */
    public static final W f826p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ W[] f827q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, C.W] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, C.W] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, C.W] */
    static {
        ?? r02 = new Enum("None", 0);
        f824n = r02;
        ?? r12 = new Enum("Selection", 1);
        f825o = r12;
        ?? r22 = new Enum("Cursor", 2);
        f826p = r22;
        f827q = new W[]{r02, r12, r22};
    }

    public static W valueOf(String str) {
        return (W) Enum.valueOf(W.class, str);
    }

    public static W[] values() {
        return (W[]) f827q.clone();
    }
}
