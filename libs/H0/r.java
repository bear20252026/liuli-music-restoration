package H0;

import p.AbstractC1254i;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final s f2918a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2919b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2920c;

    public r(P0.d dVar, int i5, int i6) {
        this.f2918a = dVar;
        this.f2919b = i5;
        this.f2920c = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return C3.l.a(this.f2918a, rVar.f2918a) && this.f2919b == rVar.f2919b && this.f2920c == rVar.f2920c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2920c) + AbstractC1254i.a(this.f2919b, this.f2918a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb.append(this.f2918a);
        sb.append(", startIndex=");
        sb.append(this.f2919b);
        sb.append(", endIndex=");
        return B1.s.j(sb, this.f2920c, ')');
    }
}
