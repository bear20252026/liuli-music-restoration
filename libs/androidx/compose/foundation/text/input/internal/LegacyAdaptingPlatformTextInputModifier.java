package androidx.compose.foundation.text.input.internal;

import C.C0081j0;
import C3.l;
import E.C0146f;
import E.x;
import G.P;
import Z.n;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class LegacyAdaptingPlatformTextInputModifier extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final C0146f f8392b;

    /* renamed from: c, reason: collision with root package name */
    public final C0081j0 f8393c;

    /* renamed from: d, reason: collision with root package name */
    public final P f8394d;

    public LegacyAdaptingPlatformTextInputModifier(C0146f c0146f, C0081j0 c0081j0, P p4) {
        this.f8392b = c0146f;
        this.f8393c = c0081j0;
        this.f8394d = p4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LegacyAdaptingPlatformTextInputModifier)) {
            return false;
        }
        LegacyAdaptingPlatformTextInputModifier legacyAdaptingPlatformTextInputModifier = (LegacyAdaptingPlatformTextInputModifier) obj;
        return l.a(this.f8392b, legacyAdaptingPlatformTextInputModifier.f8392b) && l.a(this.f8393c, legacyAdaptingPlatformTextInputModifier.f8393c) && l.a(this.f8394d, legacyAdaptingPlatformTextInputModifier.f8394d);
    }

    public final int hashCode() {
        return this.f8394d.hashCode() + ((this.f8393c.hashCode() + (this.f8392b.hashCode() * 31)) * 31);
    }

    @Override // y0.Q
    public final n j() {
        return new x(this.f8392b, this.f8393c, this.f8394d);
    }

    @Override // y0.Q
    public final void k(n nVar) {
        x xVar = (x) nVar;
        if (xVar.f7945z) {
            xVar.f1839A.g();
            xVar.f1839A.k(xVar);
        }
        C0146f c0146f = this.f8392b;
        xVar.f1839A = c0146f;
        if (xVar.f7945z) {
            if (c0146f.f1815a != null) {
                throw new IllegalStateException("Expected textInputModifierNode to be null".toString());
            }
            c0146f.f1815a = xVar;
        }
        xVar.f1840B = this.f8393c;
        xVar.f1841C = this.f8394d;
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.f8392b + ", legacyTextFieldState=" + this.f8393c + ", textFieldSelectionManager=" + this.f8394d + ')';
    }
}
