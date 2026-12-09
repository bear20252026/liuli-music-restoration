package V2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: p, reason: collision with root package name */
    public static final b f7351p;

    /* renamed from: q, reason: collision with root package name */
    public static final b f7352q;

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ b[] f7353r;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f7354n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f7355o;

    static {
        b bVar = new b("ENABLED", 0, true, true);
        f7351p = bVar;
        b bVar2 = new b("READ_ONLY", 1, true, false);
        b bVar3 = new b("WRITE_ONLY", 2, false, true);
        b bVar4 = new b("DISABLED", 3, false, false);
        f7352q = bVar4;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4};
        f7353r = bVarArr;
        e3.f.s(bVarArr);
    }

    public b(String str, int i5, boolean z4, boolean z5) {
        this.f7354n = z4;
        this.f7355o = z5;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f7353r.clone();
    }
}
