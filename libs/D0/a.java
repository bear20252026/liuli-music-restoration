package D0;

import B1.s;
import C3.l;
import m0.C1025e;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final C1025e f1319a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1320b;

    public a(C1025e c1025e, int i5) {
        this.f1319a = c1025e;
        this.f1320b = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f1319a, aVar.f1319a) && this.f1320b == aVar.f1320b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1320b) + (this.f1319a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageVectorEntry(imageVector=");
        sb.append(this.f1319a);
        sb.append(", configFlags=");
        return s.j(sb, this.f1320b, ')');
    }
}
