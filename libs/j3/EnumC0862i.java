package j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j3.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0862i {

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC0862i f10436o;

    /* renamed from: p, reason: collision with root package name */
    public static final EnumC0862i f10437p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ EnumC0862i[] f10438q;

    /* renamed from: n, reason: collision with root package name */
    public final String f10439n;

    static {
        EnumC0862i enumC0862i = new EnumC0862i("ENHANCE", 0, "音质提升", "优化解析、频响平衡与设备听感");
        f10436o = enumC0862i;
        EnumC0862i enumC0862i2 = new EnumC0862i("STYLE", 1, "风格化音质", "按曲风与氛围打造个性听感色彩");
        f10437p = enumC0862i2;
        EnumC0862i[] enumC0862iArr = {enumC0862i, enumC0862i2};
        f10438q = enumC0862iArr;
        e3.f.s(enumC0862iArr);
    }

    public EnumC0862i(String str, int i5, String str2, String str3) {
        this.f10439n = str2;
    }

    public static EnumC0862i valueOf(String str) {
        return (EnumC0862i) Enum.valueOf(EnumC0862i.class, str);
    }

    public static EnumC0862i[] values() {
        return (EnumC0862i[]) f10438q.clone();
    }
}
