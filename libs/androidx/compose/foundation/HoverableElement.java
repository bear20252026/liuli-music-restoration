package androidx.compose.foundation;

import Z.n;
import q.U;
import u.l;
import y0.Q;

/* loaded from: classes.dex */
final class HoverableElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final l f8264b;

    public HoverableElement(l lVar) {
        this.f8264b = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HoverableElement) && C3.l.a(((HoverableElement) obj).f8264b, this.f8264b);
    }

    public final int hashCode() {
        return this.f8264b.hashCode() * 31;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [q.U, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f13734A = this.f8264b;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        U u4 = (U) nVar;
        l lVar = u4.f13734A;
        l lVar2 = this.f8264b;
        if (C3.l.a(lVar, lVar2)) {
            return;
        }
        u4.R0();
        u4.f13734A = lVar2;
    }
}
