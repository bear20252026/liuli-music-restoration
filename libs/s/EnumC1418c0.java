package s;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: s.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1418c0 {

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC1418c0 f14418n;

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC1418c0 f14419o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ EnumC1418c0[] f14420p;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, s.c0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, s.c0] */
    static {
        ?? r02 = new Enum("Vertical", 0);
        f14418n = r02;
        ?? r12 = new Enum("Horizontal", 1);
        f14419o = r12;
        f14420p = new EnumC1418c0[]{r02, r12};
    }

    public static EnumC1418c0 valueOf(String str) {
        return (EnumC1418c0) Enum.valueOf(EnumC1418c0.class, str);
    }

    public static EnumC1418c0[] values() {
        return (EnumC1418c0[]) f14420p.clone();
    }
}
