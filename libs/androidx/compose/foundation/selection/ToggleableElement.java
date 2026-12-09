package androidx.compose.foundation.selection;

import B3.c;
import F0.f;
import Z.n;
import f1.AbstractC0703a;
import q.InterfaceC1328c0;
import u.l;
import y0.AbstractC1753f;
import y0.Q;

/* loaded from: classes.dex */
final class ToggleableElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8383b;

    /* renamed from: c, reason: collision with root package name */
    public final l f8384c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1328c0 f8385d = null;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f8386e;

    /* renamed from: f, reason: collision with root package name */
    public final f f8387f;

    /* renamed from: g, reason: collision with root package name */
    public final c f8388g;

    public ToggleableElement(boolean z4, l lVar, boolean z5, f fVar, c cVar) {
        this.f8383b = z4;
        this.f8384c = lVar;
        this.f8386e = z5;
        this.f8387f = fVar;
        this.f8388g = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ToggleableElement.class != obj.getClass()) {
            return false;
        }
        ToggleableElement toggleableElement = (ToggleableElement) obj;
        return this.f8383b == toggleableElement.f8383b && C3.l.a(this.f8384c, toggleableElement.f8384c) && C3.l.a(this.f8385d, toggleableElement.f8385d) && this.f8386e == toggleableElement.f8386e && C3.l.a(this.f8387f, toggleableElement.f8387f) && this.f8388g == toggleableElement.f8388g;
    }

    public final int hashCode() {
        int hashCode = Boolean.hashCode(this.f8383b) * 31;
        l lVar = this.f8384c;
        int hashCode2 = (hashCode + (lVar != null ? lVar.hashCode() : 0)) * 31;
        InterfaceC1328c0 interfaceC1328c0 = this.f8385d;
        int d5 = AbstractC0703a.d((hashCode2 + (interfaceC1328c0 != null ? interfaceC1328c0.hashCode() : 0)) * 31, 31, this.f8386e);
        f fVar = this.f8387f;
        return this.f8388g.hashCode() + ((d5 + (fVar != null ? Integer.hashCode(fVar.f2122a) : 0)) * 31);
    }

    @Override // y0.Q
    public final n j() {
        return new A.c(this.f8383b, this.f8384c, this.f8386e, this.f8387f, this.f8388g);
    }

    @Override // y0.Q
    public final void k(n nVar) {
        A.c cVar = (A.c) nVar;
        boolean z4 = cVar.f6U;
        boolean z5 = this.f8383b;
        if (z4 != z5) {
            cVar.f6U = z5;
            AbstractC1753f.o(cVar);
        }
        cVar.f7V = this.f8388g;
        cVar.V0(this.f8384c, this.f8385d, this.f8386e, null, this.f8387f, cVar.f8W);
    }
}
