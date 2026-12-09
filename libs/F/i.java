package F;

import B1.s;
import C3.l;
import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f2095a;

    /* renamed from: b, reason: collision with root package name */
    public String f2096b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2097c = false;

    /* renamed from: d, reason: collision with root package name */
    public e f2098d = null;

    public i(String str, String str2) {
        this.f2095a = str;
        this.f2096b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return l.a(this.f2095a, iVar.f2095a) && l.a(this.f2096b, iVar.f2096b) && this.f2097c == iVar.f2097c && l.a(this.f2098d, iVar.f2098d);
    }

    public final int hashCode() {
        int d5 = AbstractC0703a.d(s.a(this.f2095a.hashCode() * 31, 31, this.f2096b), 31, this.f2097c);
        e eVar = this.f2098d;
        return d5 + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.f2098d + ", isShowingSubstitution=" + this.f2097c + ')';
    }
}
