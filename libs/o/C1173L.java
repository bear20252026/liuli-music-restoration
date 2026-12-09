package o;

import p.InterfaceC1233B;

/* renamed from: o.L, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1173L {

    /* renamed from: a, reason: collision with root package name */
    public final float f12844a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1233B f12845b;

    public C1173L(float f5, InterfaceC1233B interfaceC1233B) {
        this.f12844a = f5;
        this.f12845b = interfaceC1233B;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1173L)) {
            return false;
        }
        C1173L c1173l = (C1173L) obj;
        return Float.compare(this.f12844a, c1173l.f12844a) == 0 && C3.l.a(this.f12845b, c1173l.f12845b);
    }

    public final int hashCode() {
        return this.f12845b.hashCode() + (Float.hashCode(this.f12844a) * 31);
    }

    public final String toString() {
        return "Fade(alpha=" + this.f12844a + ", animationSpec=" + this.f12845b + ')';
    }
}
