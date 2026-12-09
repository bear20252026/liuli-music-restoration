package S0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: n, reason: collision with root package name */
    public static final h f7071n;

    /* renamed from: o, reason: collision with root package name */
    public static final h f7072o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ h[] f7073p;

    /* JADX WARN: Type inference failed for: r0v0, types: [S0.h, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [S0.h, java.lang.Enum] */
    static {
        ?? r02 = new Enum("Ltr", 0);
        f7071n = r02;
        ?? r12 = new Enum("Rtl", 1);
        f7072o = r12;
        f7073p = new h[]{r02, r12};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f7073p.clone();
    }
}
