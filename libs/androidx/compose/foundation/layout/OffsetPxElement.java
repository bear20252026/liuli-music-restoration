package androidx.compose.foundation.layout;

import Z.n;
import v.J;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class OffsetPxElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final B3.c f8333b;

    public OffsetPxElement(B3.c cVar) {
        this.f8333b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        OffsetPxElement offsetPxElement = obj instanceof OffsetPxElement ? (OffsetPxElement) obj : null;
        return offsetPxElement != null && this.f8333b == offsetPxElement.f8333b;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.f8333b.hashCode() * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [v.J, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f15592A = this.f8333b;
        nVar.f15593B = true;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        J j5 = (J) nVar;
        j5.f15592A = this.f8333b;
        j5.f15593B = true;
    }

    public final String toString() {
        return "OffsetPxModifier(offset=" + this.f8333b + ", rtlAware=true)";
    }
}
