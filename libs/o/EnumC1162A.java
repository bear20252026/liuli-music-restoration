package o;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: o.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1162A {

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC1162A f12801n;

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC1162A f12802o;

    /* renamed from: p, reason: collision with root package name */
    public static final EnumC1162A f12803p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ EnumC1162A[] f12804q;

    /* JADX WARN: Type inference failed for: r0v0, types: [o.A, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [o.A, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [o.A, java.lang.Enum] */
    static {
        ?? r02 = new Enum("PreEnter", 0);
        f12801n = r02;
        ?? r12 = new Enum("Visible", 1);
        f12802o = r12;
        ?? r22 = new Enum("PostExit", 2);
        f12803p = r22;
        f12804q = new EnumC1162A[]{r02, r12, r22};
    }

    public static EnumC1162A valueOf(String str) {
        return (EnumC1162A) Enum.valueOf(EnumC1162A.class, str);
    }

    public static EnumC1162A[] values() {
        return (EnumC1162A[]) f12804q.clone();
    }
}
