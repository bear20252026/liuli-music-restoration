package M2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: n, reason: collision with root package name */
    public static final f f5429n;

    /* renamed from: o, reason: collision with root package name */
    public static final f f5430o;

    /* renamed from: p, reason: collision with root package name */
    public static final f f5431p;

    /* renamed from: q, reason: collision with root package name */
    public static final f f5432q;

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ f[] f5433r;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, M2.f] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, M2.f] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, M2.f] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, M2.f] */
    static {
        ?? r02 = new Enum("MEMORY_CACHE", 0);
        f5429n = r02;
        ?? r12 = new Enum("MEMORY", 1);
        f5430o = r12;
        ?? r22 = new Enum("DISK", 2);
        f5431p = r22;
        ?? r32 = new Enum("NETWORK", 3);
        f5432q = r32;
        f[] fVarArr = {r02, r12, r22, r32};
        f5433r = fVarArr;
        e3.f.s(fVarArr);
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f5433r.clone();
    }
}
