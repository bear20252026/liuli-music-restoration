package k3;

/* loaded from: classes.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f10973a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10974b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10975c;

    public z0(String str, String str2, String str3) {
        this.f10973a = str;
        this.f10974b = str2;
        this.f10975c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return C3.l.a(this.f10973a, z0Var.f10973a) && C3.l.a(this.f10974b, z0Var.f10974b) && C3.l.a(this.f10975c, z0Var.f10975c);
    }

    public final int hashCode() {
        return this.f10975c.hashCode() + B1.s.a(this.f10973a.hashCode() * 31, 31, this.f10974b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoginConfig(label=");
        sb.append(this.f10973a);
        sb.append(", url=");
        sb.append(this.f10974b);
        sb.append(", cookieUrl=");
        return B1.s.l(sb, this.f10975c, ")");
    }
}
