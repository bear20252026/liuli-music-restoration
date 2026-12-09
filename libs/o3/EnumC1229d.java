package o3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: o3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1229d {

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC1229d f13139n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ EnumC1229d[] f13140o;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, o3.d] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, o3.d] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, o3.d] */
    static {
        ?? r02 = new Enum("WARNING", 0);
        f13139n = r02;
        EnumC1229d[] enumC1229dArr = {r02, new Enum("ERROR", 1), new Enum("HIDDEN", 2)};
        f13140o = enumC1229dArr;
        e3.f.s(enumC1229dArr);
    }

    public static EnumC1229d valueOf(String str) {
        return (EnumC1229d) Enum.valueOf(EnumC1229d.class, str);
    }

    public static EnumC1229d[] values() {
        return (EnumC1229d[]) f13140o.clone();
    }
}
