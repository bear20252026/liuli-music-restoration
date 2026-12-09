package androidx.compose.ui.input.pointer;

import B2.K;
import C.AbstractC0073f0;
import C3.l;
import Z.n;
import s0.C1466a;
import s0.C1476k;
import s0.InterfaceC1478m;
import y0.AbstractC1753f;
import y0.Q;

/* loaded from: classes.dex */
public final class PointerHoverIconModifierElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1478m f8478b = AbstractC0073f0.f870b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8479c;

    public PointerHoverIconModifierElement(boolean z4) {
        this.f8479c = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PointerHoverIconModifierElement)) {
            return false;
        }
        PointerHoverIconModifierElement pointerHoverIconModifierElement = (PointerHoverIconModifierElement) obj;
        return l.a(this.f8478b, pointerHoverIconModifierElement.f8478b) && this.f8479c == pointerHoverIconModifierElement.f8479c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8479c) + (((C1466a) this.f8478b).f14601b * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Z.n, s0.k] */
    @Override // y0.Q
    public final n j() {
        boolean z4 = this.f8479c;
        C1466a c1466a = AbstractC0073f0.f870b;
        ?? nVar = new n();
        nVar.f14630A = c1466a;
        nVar.f14631B = z4;
        return nVar;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [C3.w, java.lang.Object] */
    @Override // y0.Q
    public final void k(n nVar) {
        C1476k c1476k = (C1476k) nVar;
        InterfaceC1478m interfaceC1478m = c1476k.f14630A;
        InterfaceC1478m interfaceC1478m2 = this.f8478b;
        if (!l.a(interfaceC1478m, interfaceC1478m2)) {
            c1476k.f14630A = interfaceC1478m2;
            if (c1476k.f14632C) {
                c1476k.Q0();
            }
        }
        boolean z4 = c1476k.f14631B;
        boolean z5 = this.f8479c;
        if (z4 != z5) {
            c1476k.f14631B = z5;
            if (z5) {
                if (c1476k.f14632C) {
                    c1476k.P0();
                    return;
                }
                return;
            }
            boolean z6 = c1476k.f14632C;
            if (z6 && z6) {
                if (!z5) {
                    ?? obj = new Object();
                    AbstractC1753f.x(c1476k, new K(obj, 2));
                    C1476k c1476k2 = (C1476k) obj.f1301n;
                    if (c1476k2 != null) {
                        c1476k = c1476k2;
                    }
                }
                c1476k.P0();
            }
        }
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.f8478b + ", overrideDescendants=" + this.f8479c + ')';
    }
}
