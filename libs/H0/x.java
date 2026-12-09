package H0;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final w f2936a;

    /* renamed from: b, reason: collision with root package name */
    public final v f2937b;

    public x(w wVar, v vVar) {
        this.f2936a = wVar;
        this.f2937b = vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return C3.l.a(this.f2937b, xVar.f2937b) && C3.l.a(this.f2936a, xVar.f2936a);
    }

    public final int hashCode() {
        w wVar = this.f2936a;
        int hashCode = (wVar != null ? wVar.hashCode() : 0) * 31;
        v vVar = this.f2937b;
        return hashCode + (vVar != null ? vVar.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.f2936a + ", paragraphSyle=" + this.f2937b + ')';
    }
}
