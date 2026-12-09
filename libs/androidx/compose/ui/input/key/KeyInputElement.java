package androidx.compose.ui.input.key;

import B3.c;
import C3.l;
import Z.n;
import q0.e;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class KeyInputElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final c f8474b;

    /* renamed from: c, reason: collision with root package name */
    public final c f8475c;

    public KeyInputElement(c cVar, c cVar2) {
        this.f8474b = cVar;
        this.f8475c = cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyInputElement)) {
            return false;
        }
        KeyInputElement keyInputElement = (KeyInputElement) obj;
        return l.a(this.f8474b, keyInputElement.f8474b) && l.a(this.f8475c, keyInputElement.f8475c);
    }

    public final int hashCode() {
        c cVar = this.f8474b;
        int hashCode = (cVar == null ? 0 : cVar.hashCode()) * 31;
        c cVar2 = this.f8475c;
        return hashCode + (cVar2 != null ? cVar2.hashCode() : 0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [q0.e, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f13956A = this.f8474b;
        nVar.f13957B = this.f8475c;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        e eVar = (e) nVar;
        eVar.f13956A = this.f8474b;
        eVar.f13957B = this.f8475c;
    }

    public final String toString() {
        return "KeyInputElement(onKeyEvent=" + this.f8474b + ", onPreKeyEvent=" + this.f8475c + ')';
    }
}
