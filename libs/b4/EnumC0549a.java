package b4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: b4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0549a {

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC0549a f8693n;

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC0549a f8694o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ EnumC0549a[] f8695p;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, b4.a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, b4.a] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, b4.a] */
    static {
        ?? r02 = new Enum("NONE", 0);
        f8693n = r02;
        ?? r12 = new Enum("ALL_JSON_OBJECTS", 1);
        ?? r22 = new Enum("POLYMORPHIC", 2);
        f8694o = r22;
        EnumC0549a[] enumC0549aArr = {r02, r12, r22};
        f8695p = enumC0549aArr;
        e3.f.s(enumC0549aArr);
    }

    public static EnumC0549a valueOf(String str) {
        return (EnumC0549a) Enum.valueOf(EnumC0549a.class, str);
    }

    public static EnumC0549a[] values() {
        return (EnumC0549a[]) f8695p.clone();
    }
}
