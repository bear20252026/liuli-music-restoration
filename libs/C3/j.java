package C3;

import o3.InterfaceC1230e;

/* loaded from: classes.dex */
public abstract class j extends d implements i, I3.a, InterfaceC1230e {

    /* renamed from: t, reason: collision with root package name */
    public final int f1291t;

    /* renamed from: u, reason: collision with root package name */
    public final int f1292u;

    public j(int i5, Class cls, String str, String str2, int i6) {
        this(i5, i6, cls, c.f1280n, str, str2);
    }

    @Override // C3.d
    public final I3.a b() {
        x.f1302a.getClass();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            return this.f1284q.equals(jVar.f1284q) && this.f1285r.equals(jVar.f1285r) && this.f1292u == jVar.f1292u && this.f1291t == jVar.f1291t && l.a(this.f1282o, jVar.f1282o) && l.a(d(), jVar.d());
        }
        if (!(obj instanceof j)) {
            return false;
        }
        I3.a aVar = this.f1281n;
        if (aVar == null) {
            b();
            this.f1281n = this;
            aVar = this;
        }
        return obj.equals(aVar);
    }

    @Override // C3.i
    public final int getArity() {
        return this.f1291t;
    }

    public final int hashCode() {
        return this.f1285r.hashCode() + B1.s.a(d() == null ? 0 : d().hashCode() * 31, 31, this.f1284q);
    }

    public final String toString() {
        I3.a aVar = this.f1281n;
        if (aVar == null) {
            b();
            this.f1281n = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.f1284q;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : B1.s.i("function ", str, " (Kotlin reflection is not available)");
    }

    public j(int i5, int i6, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, (i6 & 1) == 1);
        this.f1291t = i5;
        this.f1292u = 0;
    }
}
