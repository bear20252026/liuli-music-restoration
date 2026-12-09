package androidx.compose.ui.input.rotary;

import B3.c;
import C3.l;
import Z.n;
import u0.C1511a;
import y0.Q;
import z0.C1830m;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class RotaryInputElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final c f8484b = C1830m.f17579r;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RotaryInputElement) {
            return l.a(this.f8484b, ((RotaryInputElement) obj).f8484b) && l.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        c cVar = this.f8484b;
        return (cVar == null ? 0 : cVar.hashCode()) * 31;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Z.n, u0.a] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f14894A = this.f8484b;
        nVar.f14895B = null;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        C1511a c1511a = (C1511a) nVar;
        c1511a.f14894A = this.f8484b;
        c1511a.f14895B = null;
    }

    public final String toString() {
        return "RotaryInputElement(onRotaryScrollEvent=" + this.f8484b + ", onPreRotaryScrollEvent=null)";
    }
}
