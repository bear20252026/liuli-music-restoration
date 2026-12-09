package L2;

import l0.AbstractC0944b;

/* loaded from: classes.dex */
public final class g extends i {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0944b f4930a;

    public g(AbstractC0944b abstractC0944b) {
        this.f4930a = abstractC0944b;
    }

    @Override // L2.i
    public final AbstractC0944b a() {
        return this.f4930a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && C3.l.a(this.f4930a, ((g) obj).f4930a);
    }

    public final int hashCode() {
        AbstractC0944b abstractC0944b = this.f4930a;
        if (abstractC0944b == null) {
            return 0;
        }
        return abstractC0944b.hashCode();
    }

    public final String toString() {
        return "Loading(painter=" + this.f4930a + ')';
    }
}
