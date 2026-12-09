package androidx.compose.foundation.layout;

import C3.l;
import Z.n;
import v.L;
import v.M;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class PaddingValuesElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final L f8338b;

    public PaddingValuesElement(L l5) {
        this.f8338b = l5;
    }

    public final boolean equals(Object obj) {
        PaddingValuesElement paddingValuesElement = obj instanceof PaddingValuesElement ? (PaddingValuesElement) obj : null;
        if (paddingValuesElement == null) {
            return false;
        }
        return l.a(this.f8338b, paddingValuesElement.f8338b);
    }

    public final int hashCode() {
        return this.f8338b.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [v.M, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f15603A = this.f8338b;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        ((M) nVar).f15603A = this.f8338b;
    }
}
