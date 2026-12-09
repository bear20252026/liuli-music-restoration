package androidx.compose.foundation.layout;

import T0.e;
import Z.n;
import f1.AbstractC0703a;
import v.I;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class OffsetElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final float f8331b;

    /* renamed from: c, reason: collision with root package name */
    public final float f8332c;

    public OffsetElement(float f5, float f6) {
        this.f8331b = f5;
        this.f8332c = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        OffsetElement offsetElement = obj instanceof OffsetElement ? (OffsetElement) obj : null;
        if (offsetElement == null) {
            return false;
        }
        return e.a(this.f8331b, offsetElement.f8331b) && e.a(this.f8332c, offsetElement.f8332c);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC0703a.a(this.f8332c, Float.hashCode(this.f8331b) * 31, 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [v.I, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f15589A = this.f8331b;
        nVar.f15590B = this.f8332c;
        nVar.f15591C = true;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        I i5 = (I) nVar;
        i5.f15589A = this.f8331b;
        i5.f15590B = this.f8332c;
        i5.f15591C = true;
    }

    public final String toString() {
        return "OffsetModifierElement(x=" + ((Object) e.b(this.f8331b)) + ", y=" + ((Object) e.b(this.f8332c)) + ", rtlAware=true)";
    }
}
