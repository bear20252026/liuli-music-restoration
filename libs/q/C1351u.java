package q;

import g0.AbstractC0739p;

/* renamed from: q.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1351u {

    /* renamed from: a, reason: collision with root package name */
    public final float f13899a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0739p f13900b;

    public C1351u(float f5, g0.U u4) {
        this.f13899a = f5;
        this.f13900b = u4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1351u)) {
            return false;
        }
        C1351u c1351u = (C1351u) obj;
        return T0.e.a(this.f13899a, c1351u.f13899a) && C3.l.a(this.f13900b, c1351u.f13900b);
    }

    public final int hashCode() {
        return this.f13900b.hashCode() + (Float.hashCode(this.f13899a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ((Object) T0.e.b(this.f13899a)) + ", brush=" + this.f13900b + ')';
    }
}
