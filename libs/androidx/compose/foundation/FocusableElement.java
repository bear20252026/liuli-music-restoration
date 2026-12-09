package androidx.compose.foundation;

import Z.n;
import q.K;
import u.l;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class FocusableElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final l f8263b;

    public FocusableElement(l lVar) {
        this.f8263b = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FocusableElement) {
            return C3.l.a(this.f8263b, ((FocusableElement) obj).f8263b);
        }
        return false;
    }

    public final int hashCode() {
        l lVar = this.f8263b;
        if (lVar != null) {
            return lVar.hashCode();
        }
        return 0;
    }

    @Override // y0.Q
    public final n j() {
        return new K(this.f8263b);
    }

    @Override // y0.Q
    public final void k(n nVar) {
        ((K) nVar).S0(this.f8263b);
    }
}
