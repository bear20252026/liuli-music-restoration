package i0;

import C3.l;
import T0.k;
import f0.C0702f;
import g0.r;

/* renamed from: i0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0808a {

    /* renamed from: a, reason: collision with root package name */
    public T0.b f9969a;

    /* renamed from: b, reason: collision with root package name */
    public k f9970b;

    /* renamed from: c, reason: collision with root package name */
    public r f9971c;

    /* renamed from: d, reason: collision with root package name */
    public long f9972d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0808a)) {
            return false;
        }
        C0808a c0808a = (C0808a) obj;
        return l.a(this.f9969a, c0808a.f9969a) && this.f9970b == c0808a.f9970b && l.a(this.f9971c, c0808a.f9971c) && C0702f.a(this.f9972d, c0808a.f9972d);
    }

    public final int hashCode() {
        return Long.hashCode(this.f9972d) + ((this.f9971c.hashCode() + ((this.f9970b.hashCode() + (this.f9969a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DrawParams(density=" + this.f9969a + ", layoutDirection=" + this.f9970b + ", canvas=" + this.f9971c + ", size=" + ((Object) C0702f.f(this.f9972d)) + ')';
    }
}
