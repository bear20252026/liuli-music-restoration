package W2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: n, reason: collision with root package name */
    public static final d f7664n;

    /* renamed from: o, reason: collision with root package name */
    public static final d f7665o;

    /* renamed from: p, reason: collision with root package name */
    public static final d f7666p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ d[] f7667q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, W2.d] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, W2.d] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, W2.d] */
    static {
        ?? r02 = new Enum("EXACT", 0);
        f7664n = r02;
        ?? r12 = new Enum("INEXACT", 1);
        f7665o = r12;
        ?? r22 = new Enum("AUTOMATIC", 2);
        f7666p = r22;
        d[] dVarArr = {r02, r12, r22};
        f7667q = dVarArr;
        e3.f.s(dVarArr);
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f7667q.clone();
    }
}
