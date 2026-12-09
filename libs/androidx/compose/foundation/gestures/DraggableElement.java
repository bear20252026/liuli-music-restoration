package androidx.compose.foundation.gestures;

import B3.f;
import Z.n;
import f1.AbstractC0703a;
import s.AbstractC1412Q;
import s.C1423f;
import s.EnumC1418c0;
import s.X;
import s.Y;
import u.l;
import y0.Q;

/* loaded from: classes.dex */
public final class DraggableElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final Y f8302b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC1418c0 f8303c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f8304d;

    /* renamed from: e, reason: collision with root package name */
    public final l f8305e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8306f;

    /* renamed from: g, reason: collision with root package name */
    public final f f8307g;

    /* renamed from: h, reason: collision with root package name */
    public final f f8308h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f8309i;

    public DraggableElement(Y y2, EnumC1418c0 enumC1418c0, boolean z4, l lVar, boolean z5, f fVar, f fVar2, boolean z6) {
        this.f8302b = y2;
        this.f8303c = enumC1418c0;
        this.f8304d = z4;
        this.f8305e = lVar;
        this.f8306f = z5;
        this.f8307g = fVar;
        this.f8308h = fVar2;
        this.f8309i = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DraggableElement.class != obj.getClass()) {
            return false;
        }
        DraggableElement draggableElement = (DraggableElement) obj;
        return C3.l.a(this.f8302b, draggableElement.f8302b) && this.f8303c == draggableElement.f8303c && this.f8304d == draggableElement.f8304d && C3.l.a(this.f8305e, draggableElement.f8305e) && this.f8306f == draggableElement.f8306f && C3.l.a(this.f8307g, draggableElement.f8307g) && C3.l.a(this.f8308h, draggableElement.f8308h) && this.f8309i == draggableElement.f8309i;
    }

    public final int hashCode() {
        int d5 = AbstractC0703a.d((this.f8303c.hashCode() + (this.f8302b.hashCode() * 31)) * 31, 31, this.f8304d);
        l lVar = this.f8305e;
        return Boolean.hashCode(this.f8309i) + ((this.f8308h.hashCode() + ((this.f8307g.hashCode() + AbstractC0703a.d((d5 + (lVar != null ? lVar.hashCode() : 0)) * 31, 31, this.f8306f)) * 31)) * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [s.Q, Z.n, s.X] */
    @Override // y0.Q
    public final n j() {
        C1423f c1423f = C1423f.f14447r;
        boolean z4 = this.f8304d;
        l lVar = this.f8305e;
        EnumC1418c0 enumC1418c0 = this.f8303c;
        ?? abstractC1412Q = new AbstractC1412Q(c1423f, z4, lVar, enumC1418c0);
        abstractC1412Q.f14378K = this.f8302b;
        abstractC1412Q.f14379L = enumC1418c0;
        abstractC1412Q.f14380M = this.f8306f;
        abstractC1412Q.f14381N = this.f8307g;
        abstractC1412Q.f14382O = this.f8308h;
        abstractC1412Q.f14383P = this.f8309i;
        return abstractC1412Q;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        boolean z4;
        boolean z5;
        X x4 = (X) nVar;
        C1423f c1423f = C1423f.f14447r;
        Y y2 = x4.f14378K;
        Y y4 = this.f8302b;
        if (C3.l.a(y2, y4)) {
            z4 = false;
        } else {
            x4.f14378K = y4;
            z4 = true;
        }
        EnumC1418c0 enumC1418c0 = x4.f14379L;
        EnumC1418c0 enumC1418c02 = this.f8303c;
        if (enumC1418c0 != enumC1418c02) {
            x4.f14379L = enumC1418c02;
            z4 = true;
        }
        boolean z6 = x4.f14383P;
        boolean z7 = this.f8309i;
        if (z6 != z7) {
            x4.f14383P = z7;
            z5 = true;
        } else {
            z5 = z4;
        }
        x4.f14381N = this.f8307g;
        x4.f14382O = this.f8308h;
        x4.f14380M = this.f8306f;
        x4.a1(c1423f, this.f8304d, this.f8305e, enumC1418c02, z5);
    }
}
