package androidx.compose.foundation.text.handwriting;

import C3.l;
import D.d;
import Z.n;
import y0.Q;

/* loaded from: classes.dex */
final class StylusHandwritingElementWithNegativePadding extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final B3.a f8389b;

    public StylusHandwritingElementWithNegativePadding(B3.a aVar) {
        this.f8389b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StylusHandwritingElementWithNegativePadding) && l.a(this.f8389b, ((StylusHandwritingElementWithNegativePadding) obj).f8389b);
    }

    public final int hashCode() {
        return this.f8389b.hashCode();
    }

    @Override // y0.Q
    public final n j() {
        return new d(this.f8389b);
    }

    @Override // y0.Q
    public final void k(n nVar) {
        ((d) nVar).f1315C = this.f8389b;
    }

    public final String toString() {
        return "StylusHandwritingElementWithNegativePadding(onHandwritingSlopExceeded=" + this.f8389b + ')';
    }
}
