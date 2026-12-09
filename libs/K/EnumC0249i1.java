package K;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: K.i1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0249i1 {

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC0249i1 f4001n;

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC0249i1 f4002o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ EnumC0249i1[] f4003p;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, K.i1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, K.i1] */
    static {
        ?? r02 = new Enum("THUMB", 0);
        f4001n = r02;
        ?? r12 = new Enum("TRACK", 1);
        f4002o = r12;
        f4003p = new EnumC0249i1[]{r02, r12};
    }

    public static EnumC0249i1 valueOf(String str) {
        return (EnumC0249i1) Enum.valueOf(EnumC0249i1.class, str);
    }

    public static EnumC0249i1[] values() {
        return (EnumC0249i1[]) f4003p.clone();
    }
}
