package t3;

import e3.f;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: n, reason: collision with root package name */
    public static final a f14864n;

    /* renamed from: o, reason: collision with root package name */
    public static final a f14865o;

    /* renamed from: p, reason: collision with root package name */
    public static final a f14866p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ a[] f14867q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, t3.a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, t3.a] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, t3.a] */
    static {
        ?? r02 = new Enum("COROUTINE_SUSPENDED", 0);
        f14864n = r02;
        ?? r12 = new Enum("UNDECIDED", 1);
        f14865o = r12;
        ?? r22 = new Enum("RESUMED", 2);
        f14866p = r22;
        a[] aVarArr = {r02, r12, r22};
        f14867q = aVarArr;
        f.s(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f14867q.clone();
    }
}
