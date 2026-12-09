package P3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: n, reason: collision with root package name */
    public static final a f6448n;

    /* renamed from: o, reason: collision with root package name */
    public static final a f6449o;

    /* renamed from: p, reason: collision with root package name */
    public static final a f6450p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ a[] f6451q;

    /* JADX WARN: Type inference failed for: r0v0, types: [P3.a, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [P3.a, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [P3.a, java.lang.Enum] */
    static {
        ?? r02 = new Enum("SUSPEND", 0);
        f6448n = r02;
        ?? r12 = new Enum("DROP_OLDEST", 1);
        f6449o = r12;
        ?? r22 = new Enum("DROP_LATEST", 2);
        f6450p = r22;
        a[] aVarArr = {r02, r12, r22};
        f6451q = aVarArr;
        e3.f.s(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f6451q.clone();
    }
}
