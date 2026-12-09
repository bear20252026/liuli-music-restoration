package androidx.compose.foundation.layout;

import Z.n;
import v.C1565k;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class AspectRatioElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final float f8321b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8322c;

    public AspectRatioElement(float f5, boolean z4) {
        this.f8321b = f5;
        this.f8322c = z4;
        if (f5 > 0.0f) {
            return;
        }
        throw new IllegalArgumentException(("aspectRatio " + f5 + " must be > 0").toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        AspectRatioElement aspectRatioElement = obj instanceof AspectRatioElement ? (AspectRatioElement) obj : null;
        if (aspectRatioElement == null) {
            return false;
        }
        if (this.f8321b == aspectRatioElement.f8321b) {
            if (this.f8322c == ((AspectRatioElement) obj).f8322c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8322c) + (Float.hashCode(this.f8321b) * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [v.k, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f15681A = this.f8321b;
        nVar.f15682B = this.f8322c;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        C1565k c1565k = (C1565k) nVar;
        c1565k.f15681A = this.f8321b;
        c1565k.f15682B = this.f8322c;
    }
}
