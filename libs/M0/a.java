package M0;

/* loaded from: classes.dex */
public final class a implements p {

    /* renamed from: a, reason: collision with root package name */
    public final int f5247a;

    public a(int i5) {
        this.f5247a = i5;
    }

    @Override // M0.p
    public final k a(k kVar) {
        int i5 = this.f5247a;
        return (i5 == 0 || i5 == Integer.MAX_VALUE) ? kVar : new k(m4.d.q(kVar.f5266n + i5, 1, 1000));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f5247a == ((a) obj).f5247a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5247a);
    }

    public final String toString() {
        return B1.s.j(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.f5247a, ')');
    }
}
