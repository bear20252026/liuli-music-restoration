package androidx.compose.foundation;

import Z.n;
import q.C1326b0;
import q.InterfaceC1328c0;
import u.l;
import y0.AbstractC1760m;
import y0.InterfaceC1759l;
import y0.Q;

/* loaded from: classes.dex */
final class IndicationModifierElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final l f8265b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1328c0 f8266c;

    public IndicationModifierElement(l lVar, InterfaceC1328c0 interfaceC1328c0) {
        this.f8265b = lVar;
        this.f8266c = interfaceC1328c0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndicationModifierElement)) {
            return false;
        }
        IndicationModifierElement indicationModifierElement = (IndicationModifierElement) obj;
        return C3.l.a(this.f8265b, indicationModifierElement.f8265b) && C3.l.a(this.f8266c, indicationModifierElement.f8266c);
    }

    public final int hashCode() {
        return this.f8266c.hashCode() + (this.f8265b.hashCode() * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [y0.m, Z.n, q.b0] */
    @Override // y0.Q
    public final n j() {
        InterfaceC1759l b5 = this.f8266c.b(this.f8265b);
        ?? abstractC1760m = new AbstractC1760m();
        abstractC1760m.f13756C = b5;
        abstractC1760m.P0(b5);
        return abstractC1760m;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        C1326b0 c1326b0 = (C1326b0) nVar;
        InterfaceC1759l b5 = this.f8266c.b(this.f8265b);
        c1326b0.Q0(c1326b0.f13756C);
        c1326b0.f13756C = b5;
        c1326b0.P0(b5);
    }
}
