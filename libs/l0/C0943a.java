package l0;

import C3.l;
import T0.h;
import T0.j;
import f0.C0702f;
import f1.AbstractC0703a;
import g0.C0730g;
import g0.C0735l;
import g0.L;
import i0.InterfaceC0811d;
import q0.c;

/* renamed from: l0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0943a extends AbstractC0944b {

    /* renamed from: r, reason: collision with root package name */
    public final C0730g f11014r;

    /* renamed from: s, reason: collision with root package name */
    public final long f11015s;

    /* renamed from: t, reason: collision with root package name */
    public final long f11016t;

    /* renamed from: u, reason: collision with root package name */
    public int f11017u = 1;

    /* renamed from: v, reason: collision with root package name */
    public final long f11018v;

    /* renamed from: w, reason: collision with root package name */
    public float f11019w;

    /* renamed from: x, reason: collision with root package name */
    public C0735l f11020x;

    public C0943a(C0730g c0730g, long j5, long j6) {
        int i5;
        int i6;
        this.f11014r = c0730g;
        this.f11015s = j5;
        this.f11016t = j6;
        if (((int) (j5 >> 32)) < 0 || ((int) (j5 & 4294967295L)) < 0 || (i5 = (int) (j6 >> 32)) < 0 || (i6 = (int) (j6 & 4294967295L)) < 0 || i5 > c0730g.f9664a.getWidth() || i6 > c0730g.f9664a.getHeight()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this.f11018v = j6;
        this.f11019w = 1.0f;
    }

    @Override // l0.AbstractC0944b
    public final void c(float f5) {
        this.f11019w = f5;
    }

    @Override // l0.AbstractC0944b
    public final void e(C0735l c0735l) {
        this.f11020x = c0735l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0943a)) {
            return false;
        }
        C0943a c0943a = (C0943a) obj;
        return l.a(this.f11014r, c0943a.f11014r) && h.a(this.f11015s, c0943a.f11015s) && j.a(this.f11016t, c0943a.f11016t) && L.r(this.f11017u, c0943a.f11017u);
    }

    @Override // l0.AbstractC0944b
    public final long h() {
        return c.U(this.f11018v);
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11017u) + AbstractC0703a.b(AbstractC0703a.b(this.f11014r.hashCode() * 31, 31, this.f11015s), 31, this.f11016t);
    }

    @Override // l0.AbstractC0944b
    public final void i(InterfaceC0811d interfaceC0811d) {
        long d5 = c.d(Math.round(C0702f.d(interfaceC0811d.d())), Math.round(C0702f.b(interfaceC0811d.d())));
        float f5 = this.f11019w;
        C0735l c0735l = this.f11020x;
        int i5 = this.f11017u;
        InterfaceC0811d.A0(interfaceC0811d, this.f11014r, this.f11015s, this.f11016t, d5, f5, c0735l, i5, 328);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.f11014r);
        sb.append(", srcOffset=");
        sb.append((Object) h.d(this.f11015s));
        sb.append(", srcSize=");
        sb.append((Object) j.d(this.f11016t));
        sb.append(", filterQuality=");
        int i5 = this.f11017u;
        sb.append((Object) (L.r(i5, 0) ? "None" : L.r(i5, 1) ? "Low" : L.r(i5, 2) ? "Medium" : L.r(i5, 3) ? "High" : "Unknown"));
        sb.append(')');
        return sb.toString();
    }
}
