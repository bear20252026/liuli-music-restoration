package G0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: n, reason: collision with root package name */
    public static final a f2687n;

    /* renamed from: o, reason: collision with root package name */
    public static final a f2688o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ a[] f2689p;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, G0.a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, G0.a] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, G0.a] */
    static {
        ?? r02 = new Enum("On", 0);
        f2687n = r02;
        ?? r12 = new Enum("Off", 1);
        f2688o = r12;
        f2689p = new a[]{r02, r12, new Enum("Indeterminate", 2)};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f2689p.clone();
    }
}
