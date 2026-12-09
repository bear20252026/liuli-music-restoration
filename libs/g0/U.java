package g0;

import android.graphics.Shader;

/* loaded from: classes.dex */
public final class U extends AbstractC0739p {

    /* renamed from: a, reason: collision with root package name */
    public final long f9647a;

    public U(long j5) {
        this.f9647a = j5;
    }

    @Override // g0.AbstractC0739p
    public final void a(float f5, long j5, x1.q qVar) {
        qVar.h(1.0f);
        long j6 = this.f9647a;
        if (f5 != 1.0f) {
            j6 = C0743u.c(C0743u.e(j6) * f5, j6);
        }
        qVar.j(j6);
        if (((Shader) qVar.f16701p) != null) {
            qVar.o(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof U) {
            return C0743u.d(this.f9647a, ((U) obj).f9647a);
        }
        return false;
    }

    public final int hashCode() {
        int i5 = C0743u.f9688h;
        return Long.hashCode(this.f9647a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) C0743u.j(this.f9647a)) + ')';
    }
}
