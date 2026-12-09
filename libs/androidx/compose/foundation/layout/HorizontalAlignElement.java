package androidx.compose.foundation.layout;

import C3.l;
import Z.e;
import Z.n;
import v.C1550B;
import y0.Q;

/* loaded from: classes.dex */
public final class HorizontalAlignElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final e f8327b;

    public HorizontalAlignElement(e eVar) {
        this.f8327b = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        HorizontalAlignElement horizontalAlignElement = obj instanceof HorizontalAlignElement ? (HorizontalAlignElement) obj : null;
        if (horizontalAlignElement == null) {
            return false;
        }
        return l.a(this.f8327b, horizontalAlignElement.f8327b);
    }

    public final int hashCode() {
        return Float.hashCode(this.f8327b.f7923a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Z.n, v.B] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f15569A = this.f8327b;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        ((C1550B) nVar).f15569A = this.f8327b;
    }
}
