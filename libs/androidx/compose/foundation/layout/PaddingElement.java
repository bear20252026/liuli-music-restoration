package androidx.compose.foundation.layout;

import T0.e;
import Z.n;
import f1.AbstractC0703a;
import v.K;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class PaddingElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final float f8334b;

    /* renamed from: c, reason: collision with root package name */
    public final float f8335c;

    /* renamed from: d, reason: collision with root package name */
    public final float f8336d;

    /* renamed from: e, reason: collision with root package name */
    public final float f8337e;

    public PaddingElement(float f5, float f6, float f7, float f8) {
        this.f8334b = f5;
        this.f8335c = f6;
        this.f8336d = f7;
        this.f8337e = f8;
        if ((f5 < 0.0f && !e.a(f5, Float.NaN)) || ((f6 < 0.0f && !e.a(f6, Float.NaN)) || ((f7 < 0.0f && !e.a(f7, Float.NaN)) || (f8 < 0.0f && !e.a(f8, Float.NaN))))) {
            throw new IllegalArgumentException("Padding must be non-negative".toString());
        }
    }

    public final boolean equals(Object obj) {
        PaddingElement paddingElement = obj instanceof PaddingElement ? (PaddingElement) obj : null;
        return paddingElement != null && e.a(this.f8334b, paddingElement.f8334b) && e.a(this.f8335c, paddingElement.f8335c) && e.a(this.f8336d, paddingElement.f8336d) && e.a(this.f8337e, paddingElement.f8337e);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC0703a.a(this.f8337e, AbstractC0703a.a(this.f8336d, AbstractC0703a.a(this.f8335c, Float.hashCode(this.f8334b) * 31, 31), 31), 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [v.K, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f15594A = this.f8334b;
        nVar.f15595B = this.f8335c;
        nVar.f15596C = this.f8336d;
        nVar.f15597D = this.f8337e;
        nVar.f15598E = true;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        K k5 = (K) nVar;
        k5.f15594A = this.f8334b;
        k5.f15595B = this.f8335c;
        k5.f15596C = this.f8336d;
        k5.f15597D = this.f8337e;
        k5.f15598E = true;
    }
}
