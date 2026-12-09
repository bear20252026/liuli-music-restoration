package androidx.compose.ui.layout;

import B3.c;
import Z.n;
import w0.C1621O;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class OnSizeChangedModifier extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final c f8488b;

    public OnSizeChangedModifier(c cVar) {
        this.f8488b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnSizeChangedModifier) {
            return this.f8488b == ((OnSizeChangedModifier) obj).f8488b;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8488b.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Z.n, w0.O] */
    @Override // y0.Q
    public final n j() {
        c cVar = this.f8488b;
        ?? nVar = new n();
        nVar.f16030A = cVar;
        nVar.f16031B = q0.c.d(Integer.MIN_VALUE, Integer.MIN_VALUE);
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        C1621O c1621o = (C1621O) nVar;
        c1621o.f16030A = this.f8488b;
        c1621o.f16031B = q0.c.d(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
