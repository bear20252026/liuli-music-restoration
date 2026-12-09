package S0;

import g0.AbstractC0739p;
import g0.C0743u;

/* loaded from: classes.dex */
public final class c implements m {

    /* renamed from: a, reason: collision with root package name */
    public final long f7061a;

    public c(long j5) {
        this.f7061a = j5;
        if (j5 == 16) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.".toString());
        }
    }

    @Override // S0.m
    public final float a() {
        return C0743u.e(this.f7061a);
    }

    @Override // S0.m
    public final long b() {
        return this.f7061a;
    }

    @Override // S0.m
    public final AbstractC0739p c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && C0743u.d(this.f7061a, ((c) obj).f7061a);
    }

    public final int hashCode() {
        int i5 = C0743u.f9688h;
        return Long.hashCode(this.f7061a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) C0743u.j(this.f7061a)) + ')';
    }
}
