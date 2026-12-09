package S0;

import f1.AbstractC0703a;
import g0.AbstractC0739p;
import g0.C0743u;
import g0.P;

/* loaded from: classes.dex */
public final class b implements m {

    /* renamed from: a, reason: collision with root package name */
    public final P f7059a;

    /* renamed from: b, reason: collision with root package name */
    public final float f7060b;

    public b(P p4, float f5) {
        this.f7059a = p4;
        this.f7060b = f5;
    }

    @Override // S0.m
    public final float a() {
        return this.f7060b;
    }

    @Override // S0.m
    public final long b() {
        int i5 = C0743u.f9688h;
        return C0743u.f9687g;
    }

    @Override // S0.m
    public final AbstractC0739p c() {
        return this.f7059a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return C3.l.a(this.f7059a, bVar.f7059a) && Float.compare(this.f7060b, bVar.f7060b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7060b) + (this.f7059a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrushStyle(value=");
        sb.append(this.f7059a);
        sb.append(", alpha=");
        return AbstractC0703a.i(sb, this.f7060b, ')');
    }
}
