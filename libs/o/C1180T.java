package o;

import p.C1242c;

/* renamed from: o.T, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1180T {

    /* renamed from: a, reason: collision with root package name */
    public final C1242c f12856a;

    /* renamed from: b, reason: collision with root package name */
    public long f12857b;

    public C1180T(C1242c c1242c, long j5) {
        this.f12856a = c1242c;
        this.f12857b = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1180T)) {
            return false;
        }
        C1180T c1180t = (C1180T) obj;
        return C3.l.a(this.f12856a, c1180t.f12856a) && T0.j.a(this.f12857b, c1180t.f12857b);
    }

    public final int hashCode() {
        return Long.hashCode(this.f12857b) + (this.f12856a.hashCode() * 31);
    }

    public final String toString() {
        return "AnimData(anim=" + this.f12856a + ", startSize=" + ((Object) T0.j.d(this.f12857b)) + ')';
    }
}
