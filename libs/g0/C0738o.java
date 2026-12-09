package g0;

import f1.AbstractC0703a;

/* renamed from: g0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0738o extends M {

    /* renamed from: b, reason: collision with root package name */
    public final float f9676b;

    /* renamed from: c, reason: collision with root package name */
    public final float f9677c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9678d;

    public C0738o(float f5, float f6, int i5) {
        this.f9676b = f5;
        this.f9677c = f6;
        this.f9678d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0738o)) {
            return false;
        }
        C0738o c0738o = (C0738o) obj;
        return this.f9676b == c0738o.f9676b && this.f9677c == c0738o.f9677c && L.u(this.f9678d, c0738o.f9678d) && C3.l.a(null, null);
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9678d) + AbstractC0703a.a(this.f9677c, Float.hashCode(this.f9676b) * 31, 31);
    }

    public final String toString() {
        return "BlurEffect(renderEffect=null, radiusX=" + this.f9676b + ", radiusY=" + this.f9677c + ", edgeTreatment=" + ((Object) L.K(this.f9678d)) + ')';
    }
}
