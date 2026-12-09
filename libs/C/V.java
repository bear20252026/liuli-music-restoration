package C;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class V {

    /* renamed from: n, reason: collision with root package name */
    public static final V f820n;

    /* renamed from: o, reason: collision with root package name */
    public static final V f821o;

    /* renamed from: p, reason: collision with root package name */
    public static final V f822p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ V[] f823q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, C.V] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, C.V] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, C.V] */
    static {
        ?? r02 = new Enum("Cursor", 0);
        f820n = r02;
        ?? r12 = new Enum("SelectionStart", 1);
        f821o = r12;
        ?? r22 = new Enum("SelectionEnd", 2);
        f822p = r22;
        f823q = new V[]{r02, r12, r22};
    }

    public static V valueOf(String str) {
        return (V) Enum.valueOf(V.class, str);
    }

    public static V[] values() {
        return (V[]) f823q.clone();
    }
}
