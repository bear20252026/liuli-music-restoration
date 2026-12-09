package g0;

import android.graphics.ColorFilter;
import f1.AbstractC0703a;

/* renamed from: g0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0735l {

    /* renamed from: a, reason: collision with root package name */
    public final ColorFilter f9671a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9672b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9673c;

    public C0735l(long j5, int i5, ColorFilter colorFilter) {
        this.f9671a = colorFilter;
        this.f9672b = j5;
        this.f9673c = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0735l)) {
            return false;
        }
        C0735l c0735l = (C0735l) obj;
        return C0743u.d(this.f9672b, c0735l.f9672b) && L.p(this.f9673c, c0735l.f9673c);
    }

    public final int hashCode() {
        int i5 = C0743u.f9688h;
        return Integer.hashCode(this.f9673c) + (Long.hashCode(this.f9672b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlendModeColorFilter(color=");
        AbstractC0703a.n(this.f9672b, ", blendMode=", sb);
        int i5 = this.f9673c;
        sb.append((Object) (L.p(i5, 0) ? "Clear" : L.p(i5, 1) ? "Src" : L.p(i5, 2) ? "Dst" : L.p(i5, 3) ? "SrcOver" : L.p(i5, 4) ? "DstOver" : L.p(i5, 5) ? "SrcIn" : L.p(i5, 6) ? "DstIn" : L.p(i5, 7) ? "SrcOut" : L.p(i5, 8) ? "DstOut" : L.p(i5, 9) ? "SrcAtop" : L.p(i5, 10) ? "DstAtop" : L.p(i5, 11) ? "Xor" : L.p(i5, 12) ? "Plus" : L.p(i5, 13) ? "Modulate" : L.p(i5, 14) ? "Screen" : L.p(i5, 15) ? "Overlay" : L.p(i5, 16) ? "Darken" : L.p(i5, 17) ? "Lighten" : L.p(i5, 18) ? "ColorDodge" : L.p(i5, 19) ? "ColorBurn" : L.p(i5, 20) ? "HardLight" : L.p(i5, 21) ? "Softlight" : L.p(i5, 22) ? "Difference" : L.p(i5, 23) ? "Exclusion" : L.p(i5, 24) ? "Multiply" : L.p(i5, 25) ? "Hue" : L.p(i5, 26) ? "Saturation" : L.p(i5, 27) ? "Color" : L.p(i5, 28) ? "Luminosity" : "Unknown"));
        sb.append(')');
        return sb.toString();
    }
}
