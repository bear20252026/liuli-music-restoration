package o;

import f1.AbstractC0703a;
import p.InterfaceC1233B;

/* renamed from: o.Q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1178Q {

    /* renamed from: a, reason: collision with root package name */
    public final float f12852a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12853b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1233B f12854c;

    public C1178Q(float f5, long j5, InterfaceC1233B interfaceC1233B) {
        this.f12852a = f5;
        this.f12853b = j5;
        this.f12854c = interfaceC1233B;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1178Q)) {
            return false;
        }
        C1178Q c1178q = (C1178Q) obj;
        return Float.compare(this.f12852a, c1178q.f12852a) == 0 && g0.X.a(this.f12853b, c1178q.f12853b) && C3.l.a(this.f12854c, c1178q.f12854c);
    }

    public final int hashCode() {
        int hashCode = Float.hashCode(this.f12852a) * 31;
        int i5 = g0.X.f9652c;
        return this.f12854c.hashCode() + AbstractC0703a.b(hashCode, 31, this.f12853b);
    }

    public final String toString() {
        return "Scale(scale=" + this.f12852a + ", transformOrigin=" + ((Object) g0.X.d(this.f12853b)) + ", animationSpec=" + this.f12854c + ')';
    }
}
