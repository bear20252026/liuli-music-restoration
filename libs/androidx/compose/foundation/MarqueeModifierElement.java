package androidx.compose.foundation;

import C3.l;
import D1.C0139y;
import Z.n;
import p.AbstractC1254i;
import q.C1338h0;
import q.m0;
import y0.Q;

/* loaded from: classes.dex */
final class MarqueeModifierElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final int f8277b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8278c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8279d;

    /* renamed from: e, reason: collision with root package name */
    public final int f8280e;

    /* renamed from: f, reason: collision with root package name */
    public final C0139y f8281f;

    /* renamed from: g, reason: collision with root package name */
    public final float f8282g;

    public MarqueeModifierElement(int i5, int i6, int i7, int i8, C0139y c0139y, float f5) {
        this.f8277b = i5;
        this.f8278c = i6;
        this.f8279d = i7;
        this.f8280e = i8;
        this.f8281f = c0139y;
        this.f8282g = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MarqueeModifierElement)) {
            return false;
        }
        MarqueeModifierElement marqueeModifierElement = (MarqueeModifierElement) obj;
        return this.f8277b == marqueeModifierElement.f8277b && this.f8278c == marqueeModifierElement.f8278c && this.f8279d == marqueeModifierElement.f8279d && this.f8280e == marqueeModifierElement.f8280e && l.a(this.f8281f, marqueeModifierElement.f8281f) && T0.e.a(this.f8282g, marqueeModifierElement.f8282g);
    }

    public final int hashCode() {
        return Float.hashCode(this.f8282g) + ((this.f8281f.hashCode() + AbstractC1254i.a(this.f8280e, AbstractC1254i.a(this.f8279d, AbstractC1254i.a(this.f8278c, Integer.hashCode(this.f8277b) * 31, 31), 31), 31)) * 31);
    }

    @Override // y0.Q
    public final n j() {
        return new m0(this.f8277b, this.f8278c, this.f8279d, this.f8280e, this.f8281f, this.f8282g);
    }

    @Override // y0.Q
    public final void k(n nVar) {
        m0 m0Var = (m0) nVar;
        m0Var.I.setValue(this.f8281f);
        m0Var.f13839J.setValue(new C1338h0(this.f8278c));
        int i5 = m0Var.f13832A;
        int i6 = this.f8277b;
        int i7 = this.f8279d;
        int i8 = this.f8280e;
        float f5 = this.f8282g;
        if (i5 == i6 && m0Var.f13833B == i7 && m0Var.f13834C == i8 && T0.e.a(m0Var.f13835D, f5)) {
            return;
        }
        m0Var.f13832A = i6;
        m0Var.f13833B = i7;
        m0Var.f13834C = i8;
        m0Var.f13835D = f5;
        m0Var.T0();
    }

    public final String toString() {
        return "MarqueeModifierElement(iterations=" + this.f8277b + ", animationMode=" + ((Object) C1338h0.a(this.f8278c)) + ", delayMillis=" + this.f8279d + ", initialDelayMillis=" + this.f8280e + ", spacing=" + this.f8281f + ", velocity=" + ((Object) T0.e.b(this.f8282g)) + ')';
    }
}
