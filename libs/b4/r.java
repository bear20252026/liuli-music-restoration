package b4;

/* loaded from: classes.dex */
public final class r extends C {

    /* renamed from: n, reason: collision with root package name */
    public final boolean f8744n;

    /* renamed from: o, reason: collision with root package name */
    public final Y3.g f8745o;

    /* renamed from: p, reason: collision with root package name */
    public final String f8746p;

    public r(Object obj, boolean z4) {
        C3.l.f(obj, "body");
        this.f8744n = z4;
        this.f8745o = null;
        this.f8746p = obj.toString();
    }

    @Override // b4.C
    public final String a() {
        return this.f8746p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        r rVar = (r) obj;
        return this.f8744n == rVar.f8744n && C3.l.a(this.f8746p, rVar.f8746p);
    }

    public final int hashCode() {
        return this.f8746p.hashCode() + (Boolean.hashCode(this.f8744n) * 31);
    }

    @Override // b4.C
    public final String toString() {
        String str = this.f8746p;
        if (!this.f8744n) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        c4.w.a(sb, str);
        String sb2 = sb.toString();
        C3.l.e(sb2, "toString(...)");
        return sb2;
    }
}
