package androidx.compose.foundation.layout;

import T0.e;
import Z.n;
import v.V;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class UnspecifiedConstraintsElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final float f8344b;

    /* renamed from: c, reason: collision with root package name */
    public final float f8345c;

    public UnspecifiedConstraintsElement(float f5, float f6) {
        this.f8344b = f5;
        this.f8345c = f6;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof UnspecifiedConstraintsElement)) {
            return false;
        }
        UnspecifiedConstraintsElement unspecifiedConstraintsElement = (UnspecifiedConstraintsElement) obj;
        return e.a(this.f8344b, unspecifiedConstraintsElement.f8344b) && e.a(this.f8345c, unspecifiedConstraintsElement.f8345c);
    }

    public final int hashCode() {
        return Float.hashCode(this.f8345c) + (Float.hashCode(this.f8344b) * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Z.n, v.V] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f15618A = this.f8344b;
        nVar.f15619B = this.f8345c;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        V v4 = (V) nVar;
        v4.f15618A = this.f8344b;
        v4.f15619B = this.f8345c;
    }
}
