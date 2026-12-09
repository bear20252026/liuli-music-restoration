package K;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: K.g1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0243g1 {

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC0243g1 f3942n;

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC0243g1 f3943o;

    /* renamed from: p, reason: collision with root package name */
    public static final EnumC0243g1 f3944p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ EnumC0243g1[] f3945q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, K.g1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, K.g1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, K.g1] */
    static {
        ?? r02 = new Enum("Hidden", 0);
        f3942n = r02;
        ?? r12 = new Enum("Expanded", 1);
        f3943o = r12;
        ?? r22 = new Enum("PartiallyExpanded", 2);
        f3944p = r22;
        f3945q = new EnumC0243g1[]{r02, r12, r22};
    }

    public static EnumC0243g1 valueOf(String str) {
        return (EnumC0243g1) Enum.valueOf(EnumC0243g1.class, str);
    }

    public static EnumC0243g1[] values() {
        return (EnumC0243g1[]) f3945q.clone();
    }
}
