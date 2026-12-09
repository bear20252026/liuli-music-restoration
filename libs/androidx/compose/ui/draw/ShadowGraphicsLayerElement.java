package androidx.compose.ui.draw;

import B2.b0;
import C3.l;
import T0.e;
import Z.n;
import f1.AbstractC0703a;
import g0.C0737n;
import g0.C0743u;
import g0.S;
import y0.AbstractC1753f;
import y0.Q;
import y0.Y;

/* loaded from: classes.dex */
public final class ShadowGraphicsLayerElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final float f8437b;

    /* renamed from: c, reason: collision with root package name */
    public final S f8438c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f8439d;

    /* renamed from: e, reason: collision with root package name */
    public final long f8440e;

    /* renamed from: f, reason: collision with root package name */
    public final long f8441f;

    public ShadowGraphicsLayerElement(float f5, S s5, boolean z4, long j5, long j6) {
        this.f8437b = f5;
        this.f8438c = s5;
        this.f8439d = z4;
        this.f8440e = j5;
        this.f8441f = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShadowGraphicsLayerElement)) {
            return false;
        }
        ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) obj;
        return e.a(this.f8437b, shadowGraphicsLayerElement.f8437b) && l.a(this.f8438c, shadowGraphicsLayerElement.f8438c) && this.f8439d == shadowGraphicsLayerElement.f8439d && C0743u.d(this.f8440e, shadowGraphicsLayerElement.f8440e) && C0743u.d(this.f8441f, shadowGraphicsLayerElement.f8441f);
    }

    public final int hashCode() {
        int d5 = AbstractC0703a.d((this.f8438c.hashCode() + (Float.hashCode(this.f8437b) * 31)) * 31, 31, this.f8439d);
        int i5 = C0743u.f9688h;
        return Long.hashCode(this.f8441f) + AbstractC0703a.b(d5, 31, this.f8440e);
    }

    @Override // y0.Q
    public final n j() {
        return new C0737n(new b0(19, this));
    }

    @Override // y0.Q
    public final void k(n nVar) {
        C0737n c0737n = (C0737n) nVar;
        c0737n.f9675A = new b0(19, this);
        Y y2 = AbstractC1753f.r(c0737n, 2).f17111A;
        if (y2 != null) {
            y2.t1(c0737n.f9675A, true);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb.append((Object) e.b(this.f8437b));
        sb.append(", shape=");
        sb.append(this.f8438c);
        sb.append(", clip=");
        sb.append(this.f8439d);
        sb.append(", ambientColor=");
        AbstractC0703a.n(this.f8440e, ", spotColor=", sb);
        sb.append((Object) C0743u.j(this.f8441f));
        sb.append(')');
        return sb.toString();
    }
}
