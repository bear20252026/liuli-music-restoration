package androidx.compose.foundation;

import C3.l;
import Z.n;
import d0.C0637c;
import g0.AbstractC0739p;
import g0.S;
import q.C1350t;
import y0.Q;

/* loaded from: classes.dex */
public final class BorderModifierNodeElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final float f8254b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC0739p f8255c;

    /* renamed from: d, reason: collision with root package name */
    public final S f8256d;

    public BorderModifierNodeElement(float f5, AbstractC0739p abstractC0739p, S s5) {
        this.f8254b = f5;
        this.f8255c = abstractC0739p;
        this.f8256d = s5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) obj;
        return T0.e.a(this.f8254b, borderModifierNodeElement.f8254b) && l.a(this.f8255c, borderModifierNodeElement.f8255c) && l.a(this.f8256d, borderModifierNodeElement.f8256d);
    }

    public final int hashCode() {
        return this.f8256d.hashCode() + ((this.f8255c.hashCode() + (Float.hashCode(this.f8254b) * 31)) * 31);
    }

    @Override // y0.Q
    public final n j() {
        return new C1350t(this.f8254b, this.f8255c, this.f8256d);
    }

    @Override // y0.Q
    public final void k(n nVar) {
        C1350t c1350t = (C1350t) nVar;
        float f5 = c1350t.f13894D;
        float f6 = this.f8254b;
        boolean a5 = T0.e.a(f5, f6);
        C0637c c0637c = c1350t.f13897G;
        if (!a5) {
            c1350t.f13894D = f6;
            c0637c.P0();
        }
        AbstractC0739p abstractC0739p = c1350t.f13895E;
        AbstractC0739p abstractC0739p2 = this.f8255c;
        if (!l.a(abstractC0739p, abstractC0739p2)) {
            c1350t.f13895E = abstractC0739p2;
            c0637c.P0();
        }
        S s5 = c1350t.f13896F;
        S s6 = this.f8256d;
        if (l.a(s5, s6)) {
            return;
        }
        c1350t.f13896F = s6;
        c0637c.P0();
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) T0.e.b(this.f8254b)) + ", brush=" + this.f8255c + ", shape=" + this.f8256d + ')';
    }
}
