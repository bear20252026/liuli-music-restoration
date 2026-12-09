package androidx.compose.material3.internal;

import B3.e;
import C3.l;
import L.t;
import L.v;
import Z.n;
import s.EnumC1418c0;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class DraggableAnchorsElement<T> extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final t f8425b;

    /* renamed from: c, reason: collision with root package name */
    public final e f8426c;

    /* renamed from: d, reason: collision with root package name */
    public final EnumC1418c0 f8427d;

    public DraggableAnchorsElement(t tVar, e eVar) {
        EnumC1418c0 enumC1418c0 = EnumC1418c0.f14418n;
        this.f8425b = tVar;
        this.f8426c = eVar;
        this.f8427d = enumC1418c0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DraggableAnchorsElement)) {
            return false;
        }
        DraggableAnchorsElement draggableAnchorsElement = (DraggableAnchorsElement) obj;
        return l.a(this.f8425b, draggableAnchorsElement.f8425b) && this.f8426c == draggableAnchorsElement.f8426c && this.f8427d == draggableAnchorsElement.f8427d;
    }

    public final int hashCode() {
        return this.f8427d.hashCode() + ((this.f8426c.hashCode() + (this.f8425b.hashCode() * 31)) * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [L.v, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f4840A = this.f8425b;
        nVar.f4841B = this.f8426c;
        nVar.f4842C = this.f8427d;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        v vVar = (v) nVar;
        vVar.f4840A = this.f8425b;
        vVar.f4841B = this.f8426c;
        vVar.f4842C = this.f8427d;
    }
}
