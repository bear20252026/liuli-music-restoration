package v;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public float f15604a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    public boolean f15605b = true;

    /* renamed from: c, reason: collision with root package name */
    public C1577x f15606c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o5 = (O) obj;
        return Float.compare(this.f15604a, o5.f15604a) == 0 && this.f15605b == o5.f15605b && C3.l.a(this.f15606c, o5.f15606c) && C3.l.a(null, null);
    }

    public final int hashCode() {
        int d5 = AbstractC0703a.d(Float.hashCode(this.f15604a) * 31, 31, this.f15605b);
        C1577x c1577x = this.f15606c;
        return (d5 + (c1577x == null ? 0 : c1577x.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.f15604a + ", fill=" + this.f15605b + ", crossAxisAlignment=" + this.f15606c + ", flowLayoutData=null)";
    }
}
