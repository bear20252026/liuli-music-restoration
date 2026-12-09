package N;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: N.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0376s0 {

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC0376s0 f5719n;

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC0376s0 f5720o;

    /* renamed from: p, reason: collision with root package name */
    public static final EnumC0376s0 f5721p;

    /* renamed from: q, reason: collision with root package name */
    public static final EnumC0376s0 f5722q;

    /* renamed from: r, reason: collision with root package name */
    public static final EnumC0376s0 f5723r;

    /* renamed from: s, reason: collision with root package name */
    public static final EnumC0376s0 f5724s;

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ EnumC0376s0[] f5725t;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, N.s0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, N.s0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, N.s0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, N.s0] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, N.s0] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, N.s0] */
    static {
        ?? r02 = new Enum("ShutDown", 0);
        f5719n = r02;
        ?? r12 = new Enum("ShuttingDown", 1);
        f5720o = r12;
        ?? r22 = new Enum("Inactive", 2);
        f5721p = r22;
        ?? r32 = new Enum("InactivePendingWork", 3);
        f5722q = r32;
        ?? r42 = new Enum("Idle", 4);
        f5723r = r42;
        ?? r5 = new Enum("PendingWork", 5);
        f5724s = r5;
        f5725t = new EnumC0376s0[]{r02, r12, r22, r32, r42, r5};
    }

    public static EnumC0376s0 valueOf(String str) {
        return (EnumC0376s0) Enum.valueOf(EnumC0376s0.class, str);
    }

    public static EnumC0376s0[] values() {
        return (EnumC0376s0[]) f5725t.clone();
    }
}
