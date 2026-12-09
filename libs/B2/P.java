package B2;

/* loaded from: classes.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f530a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f531b;

    /* renamed from: c, reason: collision with root package name */
    public final int f532c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f533d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f534e;

    /* renamed from: f, reason: collision with root package name */
    public final int f535f;

    /* renamed from: g, reason: collision with root package name */
    public final int f536g;

    /* renamed from: h, reason: collision with root package name */
    public final int f537h;

    /* renamed from: i, reason: collision with root package name */
    public final int f538i;

    /* renamed from: j, reason: collision with root package name */
    public String f539j;

    public P(boolean z4, boolean z5, int i5, boolean z6, boolean z7, int i6, int i7, int i8, int i9) {
        this.f530a = z4;
        this.f531b = z5;
        this.f532c = i5;
        this.f533d = z6;
        this.f534e = z7;
        this.f535f = i6;
        this.f536g = i7;
        this.f537h = i8;
        this.f538i = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof P)) {
            return false;
        }
        P p4 = (P) obj;
        if (this.f530a == p4.f530a && this.f531b == p4.f531b && this.f532c == p4.f532c && C3.l.a(this.f539j, p4.f539j)) {
            p4.getClass();
            if (C3.l.a(null, null)) {
                p4.getClass();
                if (C3.l.a(null, null) && this.f533d == p4.f533d && this.f534e == p4.f534e && this.f535f == p4.f535f && this.f536g == p4.f536g && this.f537h == p4.f537h && this.f538i == p4.f538i) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i5 = (((((this.f530a ? 1 : 0) * 31) + (this.f531b ? 1 : 0)) * 31) + this.f532c) * 31;
        String str = this.f539j;
        return ((((((((((((((((i5 + (str != null ? str.hashCode() : 0)) * 31) + 0) * 31) + 0) * 31) + (this.f533d ? 1 : 0)) * 31) + (this.f534e ? 1 : 0)) * 31) + this.f535f) * 31) + this.f536g) * 31) + this.f537h) * 31) + this.f538i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(P.class.getSimpleName());
        sb.append("(");
        if (this.f530a) {
            sb.append("launchSingleTop ");
        }
        if (this.f531b) {
            sb.append("restoreState ");
        }
        int i5 = this.f532c;
        String str = this.f539j;
        if ((str != null || i5 != -1) && str != null) {
            sb.append("popUpTo(");
            if (str != null) {
                sb.append(str);
            } else {
                sb.append("0x");
                sb.append(Integer.toHexString(i5));
            }
            if (this.f533d) {
                sb.append(" inclusive");
            }
            if (this.f534e) {
                sb.append(" saveState");
            }
            sb.append(")");
        }
        int i6 = this.f538i;
        int i7 = this.f537h;
        int i8 = this.f536g;
        int i9 = this.f535f;
        if (i9 != -1 || i8 != -1 || i7 != -1 || i6 != -1) {
            sb.append("anim(enterAnim=0x");
            sb.append(Integer.toHexString(i9));
            sb.append(" exitAnim=0x");
            sb.append(Integer.toHexString(i8));
            sb.append(" popEnterAnim=0x");
            sb.append(Integer.toHexString(i7));
            sb.append(" popExitAnim=0x");
            sb.append(Integer.toHexString(i6));
            sb.append(")");
        }
        String sb2 = sb.toString();
        C3.l.e(sb2, "sb.toString()");
        return sb2;
    }
}
