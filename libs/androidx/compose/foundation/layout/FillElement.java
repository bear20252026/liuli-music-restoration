package androidx.compose.foundation.layout;

import Z.n;
import p.AbstractC1254i;
import v.C1579z;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class FillElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final int f8325b;

    /* renamed from: c, reason: collision with root package name */
    public final float f8326c;

    public FillElement(float f5, int i5) {
        this.f8325b = i5;
        this.f8326c = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FillElement)) {
            return false;
        }
        FillElement fillElement = (FillElement) obj;
        return this.f8325b == fillElement.f8325b && this.f8326c == fillElement.f8326c;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8326c) + (AbstractC1254i.c(this.f8325b) * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [v.z, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f15721A = this.f8325b;
        nVar.f15722B = this.f8326c;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        C1579z c1579z = (C1579z) nVar;
        c1579z.f15721A = this.f8325b;
        c1579z.f15722B = this.f8326c;
    }
}
