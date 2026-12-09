package W2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: n, reason: collision with root package name */
    public static final f f7669n;

    /* renamed from: o, reason: collision with root package name */
    public static final f f7670o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ f[] f7671p;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, W2.f] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, W2.f] */
    static {
        ?? r02 = new Enum("FILL", 0);
        f7669n = r02;
        ?? r12 = new Enum("FIT", 1);
        f7670o = r12;
        f[] fVarArr = {r02, r12};
        f7671p = fVarArr;
        e3.f.s(fVarArr);
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f7671p.clone();
    }
}
