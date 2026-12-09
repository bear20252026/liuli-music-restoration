package C3;

/* loaded from: classes.dex */
public abstract class r extends d implements I3.d {

    /* renamed from: t, reason: collision with root package name */
    public final boolean f1296t;

    public r(Object obj, Class cls, String str, String str2, int i5) {
        super(obj, cls, str, str2, (i5 & 1) == 1);
        this.f1296t = false;
    }

    public final I3.a e() {
        if (this.f1296t) {
            return this;
        }
        I3.a aVar = this.f1281n;
        if (aVar != null) {
            return aVar;
        }
        I3.a b5 = b();
        this.f1281n = b5;
        return b5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            return d().equals(rVar.d()) && this.f1284q.equals(rVar.f1284q) && this.f1285r.equals(rVar.f1285r) && l.a(this.f1282o, rVar.f1282o);
        }
        if (obj instanceof I3.d) {
            return obj.equals(e());
        }
        return false;
    }

    public final int hashCode() {
        return this.f1285r.hashCode() + B1.s.a(d().hashCode() * 31, 31, this.f1284q);
    }

    public final String toString() {
        I3.a e5 = e();
        return e5 != this ? e5.toString() : B1.s.l(new StringBuilder("property "), this.f1284q, " (Kotlin reflection is not available)");
    }
}
