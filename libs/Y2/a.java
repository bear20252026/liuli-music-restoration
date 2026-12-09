package Y2;

import L2.s;
import V2.j;
import V2.p;

/* loaded from: classes.dex */
public final class a implements e {

    /* renamed from: b, reason: collision with root package name */
    public final int f7851b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f7852c = false;

    public a(int i5) {
        this.f7851b = i5;
        if (i5 <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.".toString());
        }
    }

    @Override // Y2.e
    public final f a(s sVar, j jVar) {
        if ((jVar instanceof p) && ((p) jVar).f7488c != M2.f.f5429n) {
            return new b(sVar, jVar, this.f7851b, this.f7852c);
        }
        return new d(sVar, jVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f7851b == aVar.f7851b && this.f7852c == aVar.f7852c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f7852c) + (this.f7851b * 31);
    }
}
