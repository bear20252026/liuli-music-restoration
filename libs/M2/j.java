package M2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: n, reason: collision with root package name */
    public static final j f5441n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ j[] f5442o;

    /* JADX WARN: Type inference failed for: r0v0, types: [M2.j, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [M2.j, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [M2.j, java.lang.Enum] */
    static {
        ?? r02 = new Enum("IGNORE", 0);
        ?? r12 = new Enum("RESPECT_PERFORMANCE", 1);
        f5441n = r12;
        j[] jVarArr = {r02, r12, new Enum("RESPECT_ALL", 2)};
        f5442o = jVarArr;
        e3.f.s(jVarArr);
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f5442o.clone();
    }
}
