package W2;

import m4.l;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: c, reason: collision with root package name */
    public static final g f7672c;

    /* renamed from: a, reason: collision with root package name */
    public final l f7673a;

    /* renamed from: b, reason: collision with root package name */
    public final l f7674b;

    static {
        b bVar = b.f7662m;
        f7672c = new g(bVar, bVar);
    }

    public g(l lVar, l lVar2) {
        this.f7673a = lVar;
        this.f7674b = lVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return C3.l.a(this.f7673a, gVar.f7673a) && C3.l.a(this.f7674b, gVar.f7674b);
    }

    public final int hashCode() {
        return this.f7674b.hashCode() + (this.f7673a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.f7673a + ", height=" + this.f7674b + ')';
    }
}
