package B2;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public boolean f520a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f521b;

    /* renamed from: c, reason: collision with root package name */
    public int f522c;

    /* renamed from: d, reason: collision with root package name */
    public String f523d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f524e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f525f;

    /* renamed from: g, reason: collision with root package name */
    public int f526g;

    /* renamed from: h, reason: collision with root package name */
    public int f527h;

    /* renamed from: i, reason: collision with root package name */
    public int f528i;

    /* renamed from: j, reason: collision with root package name */
    public int f529j;

    public final P a() {
        String str = this.f523d;
        if (str == null) {
            return new P(this.f520a, this.f521b, this.f522c, this.f524e, this.f525f, this.f526g, this.f527h, this.f528i, this.f529j);
        }
        boolean z4 = this.f520a;
        boolean z5 = this.f521b;
        boolean z6 = this.f524e;
        boolean z7 = this.f525f;
        int i5 = this.f526g;
        int i6 = this.f527h;
        int i7 = this.f528i;
        int i8 = this.f529j;
        int i9 = F.f460w;
        P p4 = new P(z4, z5, "android-app://androidx.navigation/".concat(str).hashCode(), z6, z7, i5, i6, i7, i8);
        p4.f539j = str;
        return p4;
    }
}
