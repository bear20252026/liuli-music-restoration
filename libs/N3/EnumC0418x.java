package N3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: N3.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0418x {

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC0418x f6106n;

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC0418x f6107o;

    /* renamed from: p, reason: collision with root package name */
    public static final EnumC0418x f6108p;

    /* renamed from: q, reason: collision with root package name */
    public static final EnumC0418x f6109q;

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ EnumC0418x[] f6110r;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, N3.x] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, N3.x] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, N3.x] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, N3.x] */
    static {
        ?? r02 = new Enum("DEFAULT", 0);
        f6106n = r02;
        ?? r12 = new Enum("LAZY", 1);
        f6107o = r12;
        ?? r22 = new Enum("ATOMIC", 2);
        f6108p = r22;
        ?? r32 = new Enum("UNDISPATCHED", 3);
        f6109q = r32;
        EnumC0418x[] enumC0418xArr = {r02, r12, r22, r32};
        f6110r = enumC0418xArr;
        e3.f.s(enumC0418xArr);
    }

    public static EnumC0418x valueOf(String str) {
        return (EnumC0418x) Enum.valueOf(EnumC0418x.class, str);
    }

    public static EnumC0418x[] values() {
        return (EnumC0418x[]) f6110r.clone();
    }
}
