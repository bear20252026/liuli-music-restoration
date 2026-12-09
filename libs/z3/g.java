package z3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: n, reason: collision with root package name */
    public static final g f18345n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ g[] f18346o;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, z3.g] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, z3.g] */
    static {
        ?? r02 = new Enum("TOP_DOWN", 0);
        ?? r12 = new Enum("BOTTOM_UP", 1);
        f18345n = r12;
        g[] gVarArr = {r02, r12};
        f18346o = gVarArr;
        e3.f.s(gVarArr);
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f18346o.clone();
    }
}
