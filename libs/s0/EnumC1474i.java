package s0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: s0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1474i {

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC1474i f14626n;

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC1474i f14627o;

    /* renamed from: p, reason: collision with root package name */
    public static final EnumC1474i f14628p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ EnumC1474i[] f14629q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, s0.i] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, s0.i] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, s0.i] */
    static {
        ?? r02 = new Enum("Initial", 0);
        f14626n = r02;
        ?? r12 = new Enum("Main", 1);
        f14627o = r12;
        ?? r22 = new Enum("Final", 2);
        f14628p = r22;
        f14629q = new EnumC1474i[]{r02, r12, r22};
    }

    public static EnumC1474i valueOf(String str) {
        return (EnumC1474i) Enum.valueOf(EnumC1474i.class, str);
    }

    public static EnumC1474i[] values() {
        return (EnumC1474i[]) f14629q.clone();
    }
}
