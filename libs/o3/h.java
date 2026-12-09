package o3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: n, reason: collision with root package name */
    public static final h f13142n;

    /* renamed from: o, reason: collision with root package name */
    public static final h f13143o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ h[] f13144p;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, o3.h] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, o3.h] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, o3.h] */
    static {
        ?? r02 = new Enum("SYNCHRONIZED", 0);
        ?? r12 = new Enum("PUBLICATION", 1);
        f13142n = r12;
        ?? r22 = new Enum("NONE", 2);
        f13143o = r22;
        h[] hVarArr = {r02, r12, r22};
        f13144p = hVarArr;
        e3.f.s(hVarArr);
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f13144p.clone();
    }
}
