package I0;

import p.AbstractC1254i;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final int f3046a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3047b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f3048c;

    public m(int i5, int i6, boolean z4) {
        this.f3046a = i5;
        this.f3047b = i6;
        this.f3048c = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f3046a == mVar.f3046a && this.f3047b == mVar.f3047b && this.f3048c == mVar.f3048c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3048c) + AbstractC1254i.a(this.f3047b, Integer.hashCode(this.f3046a) * 31, 31);
    }

    public final String toString() {
        return "BidiRun(start=" + this.f3046a + ", end=" + this.f3047b + ", isRtl=" + this.f3048c + ')';
    }
}
