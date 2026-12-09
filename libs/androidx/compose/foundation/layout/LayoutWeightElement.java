package androidx.compose.foundation.layout;

import Z.n;
import v.G;
import y0.Q;

/* loaded from: classes.dex */
public final class LayoutWeightElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final float f8329b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8330c;

    public LayoutWeightElement(float f5, boolean z4) {
        this.f8329b = f5;
        this.f8330c = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        LayoutWeightElement layoutWeightElement = obj instanceof LayoutWeightElement ? (LayoutWeightElement) obj : null;
        if (layoutWeightElement == null) {
            return false;
        }
        return this.f8329b == layoutWeightElement.f8329b && this.f8330c == layoutWeightElement.f8330c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8330c) + (Float.hashCode(this.f8329b) * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Z.n, v.G] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f15585A = this.f8329b;
        nVar.f15586B = this.f8330c;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        G g5 = (G) nVar;
        g5.f15585A = this.f8329b;
        g5.f15586B = this.f8330c;
    }
}
