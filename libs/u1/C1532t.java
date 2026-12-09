package u1;

/* renamed from: u1.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1532t {

    /* renamed from: c, reason: collision with root package name */
    public static final String f15506c;

    /* renamed from: d, reason: collision with root package name */
    public static final String f15507d;

    /* renamed from: a, reason: collision with root package name */
    public final String f15508a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15509b;

    static {
        int i5 = x1.y.f16720a;
        f15506c = Integer.toString(0, 36);
        f15507d = Integer.toString(1, 36);
    }

    public C1532t(String str, String str2) {
        this.f15508a = x1.y.G(str);
        this.f15509b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1532t.class != obj.getClass()) {
            return false;
        }
        C1532t c1532t = (C1532t) obj;
        return x1.y.a(this.f15508a, c1532t.f15508a) && x1.y.a(this.f15509b, c1532t.f15509b);
    }

    public final int hashCode() {
        int hashCode = this.f15509b.hashCode() * 31;
        String str = this.f15508a;
        return hashCode + (str != null ? str.hashCode() : 0);
    }
}
