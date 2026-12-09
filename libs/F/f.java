package F;

import C3.l;
import H0.C0205f;
import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final C0205f f2075a;

    /* renamed from: b, reason: collision with root package name */
    public C0205f f2076b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2077c = false;

    /* renamed from: d, reason: collision with root package name */
    public d f2078d = null;

    public f(C0205f c0205f, C0205f c0205f2) {
        this.f2075a = c0205f;
        this.f2076b = c0205f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return l.a(this.f2075a, fVar.f2075a) && l.a(this.f2076b, fVar.f2076b) && this.f2077c == fVar.f2077c && l.a(this.f2078d, fVar.f2078d);
    }

    public final int hashCode() {
        int d5 = AbstractC0703a.d((this.f2076b.hashCode() + (this.f2075a.hashCode() * 31)) * 31, 31, this.f2077c);
        d dVar = this.f2078d;
        return d5 + (dVar == null ? 0 : dVar.hashCode());
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + ((Object) this.f2075a) + ", substitution=" + ((Object) this.f2076b) + ", isShowingSubstitution=" + this.f2077c + ", layoutCache=" + this.f2078d + ')';
    }
}
