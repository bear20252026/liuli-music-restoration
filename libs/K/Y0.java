package K;

import f1.AbstractC0703a;
import g0.C0743u;
import q.InterfaceC1328c0;
import y0.InterfaceC1759l;

/* loaded from: classes.dex */
public final class Y0 implements InterfaceC1328c0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f3849a;

    /* renamed from: b, reason: collision with root package name */
    public final float f3850b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3851c;

    public Y0(boolean z4, float f5, long j5) {
        this.f3849a = z4;
        this.f3850b = f5;
        this.f3851c = j5;
    }

    @Override // q.InterfaceC1328c0
    public final InterfaceC1759l b(u.l lVar) {
        E e5 = new E(1, this);
        return new G(lVar, this.f3849a, this.f3850b, e5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y0)) {
            return false;
        }
        Y0 y02 = (Y0) obj;
        if (this.f3849a == y02.f3849a && T0.e.a(this.f3850b, y02.f3850b) && C3.l.a(null, null)) {
            return C0743u.d(this.f3851c, y02.f3851c);
        }
        return false;
    }

    public final int hashCode() {
        int a5 = AbstractC0703a.a(this.f3850b, Boolean.hashCode(this.f3849a) * 31, 961);
        int i5 = C0743u.f9688h;
        return Long.hashCode(this.f3851c) + a5;
    }
}
