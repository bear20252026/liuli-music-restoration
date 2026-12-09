package androidx.compose.ui.semantics;

import B3.c;
import C3.l;
import Z.m;
import Z.n;
import y0.Q;

/* loaded from: classes.dex */
public final class AppendedSemanticsElement extends Q implements m {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8496b;

    /* renamed from: c, reason: collision with root package name */
    public final c f8497c;

    public AppendedSemanticsElement(c cVar, boolean z4) {
        this.f8496b = z4;
        this.f8497c = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppendedSemanticsElement)) {
            return false;
        }
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) obj;
        return this.f8496b == appendedSemanticsElement.f8496b && l.a(this.f8497c, appendedSemanticsElement.f8497c);
    }

    public final int hashCode() {
        return this.f8497c.hashCode() + (Boolean.hashCode(this.f8496b) * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Z.n, F0.c] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f2115A = this.f8496b;
        nVar.f2116B = false;
        nVar.f2117C = this.f8497c;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        F0.c cVar = (F0.c) nVar;
        cVar.f2115A = this.f8496b;
        cVar.f2117C = this.f8497c;
    }

    public final String toString() {
        return "AppendedSemanticsElement(mergeDescendants=" + this.f8496b + ", properties=" + this.f8497c + ')';
    }
}
