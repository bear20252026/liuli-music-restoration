package i0;

import C3.l;
import f1.AbstractC0703a;
import g0.L;
import p.AbstractC1254i;

/* renamed from: i0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0815h extends AbstractC0812e {

    /* renamed from: a, reason: collision with root package name */
    public final float f9979a;

    /* renamed from: b, reason: collision with root package name */
    public final float f9980b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9981c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9982d;

    public C0815h(float f5, float f6, int i5, int i6, int i7) {
        f6 = (i7 & 2) != 0 ? 4.0f : f6;
        i5 = (i7 & 4) != 0 ? 0 : i5;
        i6 = (i7 & 8) != 0 ? 0 : i6;
        this.f9979a = f5;
        this.f9980b = f6;
        this.f9981c = i5;
        this.f9982d = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0815h)) {
            return false;
        }
        C0815h c0815h = (C0815h) obj;
        if (this.f9979a != c0815h.f9979a || this.f9980b != c0815h.f9980b || !L.s(this.f9981c, c0815h.f9981c) || !L.t(this.f9982d, c0815h.f9982d)) {
            return false;
        }
        c0815h.getClass();
        return l.a(null, null);
    }

    public final int hashCode() {
        return AbstractC1254i.a(this.f9982d, AbstractC1254i.a(this.f9981c, AbstractC0703a.a(this.f9980b, Float.hashCode(this.f9979a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Stroke(width=");
        sb.append(this.f9979a);
        sb.append(", miter=");
        sb.append(this.f9980b);
        sb.append(", cap=");
        int i5 = this.f9981c;
        String str = "Unknown";
        sb.append((Object) (L.s(i5, 0) ? "Butt" : L.s(i5, 1) ? "Round" : L.s(i5, 2) ? "Square" : "Unknown"));
        sb.append(", join=");
        int i6 = this.f9982d;
        if (L.t(i6, 0)) {
            str = "Miter";
        } else if (L.t(i6, 1)) {
            str = "Round";
        } else if (L.t(i6, 2)) {
            str = "Bevel";
        }
        sb.append((Object) str);
        sb.append(", pathEffect=null)");
        return sb.toString();
    }
}
