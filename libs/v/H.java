package v;

/* loaded from: classes.dex */
public final class H implements X {

    /* renamed from: a, reason: collision with root package name */
    public final X f15587a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15588b = 32;

    public H(U u4) {
        this.f15587a = u4;
    }

    @Override // v.X
    public final int a(T0.b bVar, T0.k kVar) {
        return 0;
    }

    @Override // v.X
    public final int b(T0.b bVar, T0.k kVar) {
        return 0;
    }

    @Override // v.X
    public final int c(T0.b bVar) {
        return 0;
    }

    @Override // v.X
    public final int d(T0.b bVar) {
        return this.f15587a.d(bVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h5 = (H) obj;
        if (C3.l.a(this.f15587a, h5.f15587a)) {
            if (this.f15588b == h5.f15588b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f15588b) + (this.f15587a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.f15587a);
        sb.append(" only ");
        StringBuilder sb2 = new StringBuilder("WindowInsetsSides(");
        StringBuilder sb3 = new StringBuilder();
        int i5 = this.f15588b;
        int i6 = AbstractC1557c.f15654c;
        if ((i5 & i6) == i6) {
            AbstractC1557c.h(sb3, "Start");
        }
        int i7 = AbstractC1557c.f15656e;
        if ((i5 & i7) == i7) {
            AbstractC1557c.h(sb3, "Left");
        }
        if ((i5 & 16) == 16) {
            AbstractC1557c.h(sb3, "Top");
        }
        int i8 = AbstractC1557c.f15655d;
        if ((i5 & i8) == i8) {
            AbstractC1557c.h(sb3, "End");
        }
        int i9 = AbstractC1557c.f15657f;
        if ((i5 & i9) == i9) {
            AbstractC1557c.h(sb3, "Right");
        }
        if ((i5 & 32) == 32) {
            AbstractC1557c.h(sb3, "Bottom");
        }
        String sb4 = sb3.toString();
        C3.l.e(sb4, "StringBuilder().apply(builderAction).toString()");
        sb2.append(sb4);
        sb2.append(')');
        sb.append((Object) sb2.toString());
        sb.append(')');
        return sb.toString();
    }
}
