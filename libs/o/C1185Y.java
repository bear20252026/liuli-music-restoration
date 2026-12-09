package o;

import p.InterfaceC1233B;

/* renamed from: o.Y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1185Y {

    /* renamed from: a, reason: collision with root package name */
    public final B3.c f12877a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1233B f12878b;

    public C1185Y(B3.c cVar, InterfaceC1233B interfaceC1233B) {
        this.f12877a = cVar;
        this.f12878b = interfaceC1233B;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1185Y)) {
            return false;
        }
        C1185Y c1185y = (C1185Y) obj;
        return C3.l.a(this.f12877a, c1185y.f12877a) && C3.l.a(this.f12878b, c1185y.f12878b);
    }

    public final int hashCode() {
        return this.f12878b.hashCode() + (this.f12877a.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(slideOffset=" + this.f12877a + ", animationSpec=" + this.f12878b + ')';
    }
}
