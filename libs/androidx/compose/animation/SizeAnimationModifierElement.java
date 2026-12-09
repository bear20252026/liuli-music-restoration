package androidx.compose.animation;

import B3.e;
import C3.l;
import Z.g;
import Z.n;
import o.C1183W;
import p.InterfaceC1233B;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class SizeAnimationModifierElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1233B f8247b;

    /* renamed from: c, reason: collision with root package name */
    public final e f8248c;

    public SizeAnimationModifierElement(InterfaceC1233B interfaceC1233B, e eVar) {
        this.f8247b = interfaceC1233B;
        this.f8248c = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeAnimationModifierElement)) {
            return false;
        }
        SizeAnimationModifierElement sizeAnimationModifierElement = (SizeAnimationModifierElement) obj;
        if (!l.a(this.f8247b, sizeAnimationModifierElement.f8247b)) {
            return false;
        }
        g gVar = Z.b.f7908n;
        return gVar.equals(gVar) && l.a(this.f8248c, sizeAnimationModifierElement.f8248c);
    }

    public final int hashCode() {
        int hashCode = (Float.hashCode(-1.0f) + (Float.hashCode(-1.0f) * 31) + (this.f8247b.hashCode() * 31)) * 31;
        e eVar = this.f8248c;
        return hashCode + (eVar == null ? 0 : eVar.hashCode());
    }

    @Override // y0.Q
    public final n j() {
        return new C1183W(this.f8247b, this.f8248c);
    }

    @Override // y0.Q
    public final void k(n nVar) {
        C1183W c1183w = (C1183W) nVar;
        c1183w.f12868A = this.f8247b;
        c1183w.f12870C = this.f8248c;
        c1183w.f12869B = Z.b.f7908n;
    }

    public final String toString() {
        return "SizeAnimationModifierElement(animationSpec=" + this.f8247b + ", alignment=" + Z.b.f7908n + ", finishedListener=" + this.f8248c + ')';
    }
}
