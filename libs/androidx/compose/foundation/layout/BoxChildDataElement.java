package androidx.compose.foundation.layout;

import C3.l;
import Z.g;
import Z.n;
import v.C1566l;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class BoxChildDataElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final Z.c f8323b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8324c;

    public BoxChildDataElement(g gVar, boolean z4) {
        this.f8323b = gVar;
        this.f8324c = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        BoxChildDataElement boxChildDataElement = obj instanceof BoxChildDataElement ? (BoxChildDataElement) obj : null;
        if (boxChildDataElement == null) {
            return false;
        }
        return l.a(this.f8323b, boxChildDataElement.f8323b) && this.f8324c == boxChildDataElement.f8324c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8324c) + (this.f8323b.hashCode() * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [v.l, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f15683A = this.f8323b;
        nVar.f15684B = this.f8324c;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        C1566l c1566l = (C1566l) nVar;
        c1566l.f15683A = this.f8323b;
        c1566l.f15684B = this.f8324c;
    }
}
