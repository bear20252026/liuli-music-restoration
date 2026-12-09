package Q3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class H {

    /* renamed from: n, reason: collision with root package name */
    public static final H f6780n;

    /* renamed from: o, reason: collision with root package name */
    public static final H f6781o;

    /* renamed from: p, reason: collision with root package name */
    public static final H f6782p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ H[] f6783q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Q3.H] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Q3.H] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Q3.H] */
    static {
        ?? r02 = new Enum("START", 0);
        f6780n = r02;
        ?? r12 = new Enum("STOP", 1);
        f6781o = r12;
        ?? r22 = new Enum("STOP_AND_RESET_REPLAY_CACHE", 2);
        f6782p = r22;
        H[] hArr = {r02, r12, r22};
        f6783q = hArr;
        e3.f.s(hArr);
    }

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) f6783q.clone();
    }
}
