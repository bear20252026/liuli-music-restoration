package androidx.compose.foundation;

import C3.l;
import Z.n;
import f1.AbstractC0703a;
import q.E0;
import q.H0;
import s.Z;
import y0.Q;

/* loaded from: classes.dex */
final class ScrollSemanticsElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final H0 f8283b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8284c;

    /* renamed from: d, reason: collision with root package name */
    public final Z f8285d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f8286e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8287f = true;

    public ScrollSemanticsElement(H0 h02, boolean z4, Z z5, boolean z6) {
        this.f8283b = h02;
        this.f8284c = z4;
        this.f8285d = z5;
        this.f8286e = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollSemanticsElement)) {
            return false;
        }
        ScrollSemanticsElement scrollSemanticsElement = (ScrollSemanticsElement) obj;
        return l.a(this.f8283b, scrollSemanticsElement.f8283b) && this.f8284c == scrollSemanticsElement.f8284c && l.a(this.f8285d, scrollSemanticsElement.f8285d) && this.f8286e == scrollSemanticsElement.f8286e && this.f8287f == scrollSemanticsElement.f8287f;
    }

    public final int hashCode() {
        int d5 = AbstractC0703a.d(this.f8283b.hashCode() * 31, 31, this.f8284c);
        Z z4 = this.f8285d;
        return Boolean.hashCode(this.f8287f) + AbstractC0703a.d((d5 + (z4 == null ? 0 : z4.hashCode())) * 31, 31, this.f8286e);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Z.n, q.E0] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f13681A = this.f8283b;
        nVar.f13682B = this.f8284c;
        nVar.f13683C = this.f8287f;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        E0 e02 = (E0) nVar;
        e02.f13681A = this.f8283b;
        e02.f13682B = this.f8284c;
        e02.f13683C = this.f8287f;
    }

    public final String toString() {
        return "ScrollSemanticsElement(state=" + this.f8283b + ", reverseScrolling=" + this.f8284c + ", flingBehavior=" + this.f8285d + ", isScrollable=" + this.f8286e + ", isVertical=" + this.f8287f + ')';
    }
}
