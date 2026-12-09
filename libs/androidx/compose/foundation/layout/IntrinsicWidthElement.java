package androidx.compose.foundation.layout;

import Z.n;
import p.AbstractC1254i;
import v.C1554F;
import y0.Q;

/* loaded from: classes.dex */
final class IntrinsicWidthElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final int f8328b = 2;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        IntrinsicWidthElement intrinsicWidthElement = obj instanceof IntrinsicWidthElement ? (IntrinsicWidthElement) obj : null;
        return intrinsicWidthElement != null && this.f8328b == intrinsicWidthElement.f8328b;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (AbstractC1254i.c(this.f8328b) * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Z.n, v.F] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f15583A = this.f8328b;
        nVar.f15584B = true;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        C1554F c1554f = (C1554F) nVar;
        c1554f.f15583A = this.f8328b;
        c1554f.f15584B = true;
    }
}
