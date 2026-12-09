package L2;

import l0.AbstractC0944b;

/* loaded from: classes.dex */
public final class f extends i {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0944b f4928a;

    /* renamed from: b, reason: collision with root package name */
    public final V2.e f4929b;

    public f(AbstractC0944b abstractC0944b, V2.e eVar) {
        this.f4928a = abstractC0944b;
        this.f4929b = eVar;
    }

    @Override // L2.i
    public final AbstractC0944b a() {
        return this.f4928a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return C3.l.a(this.f4928a, fVar.f4928a) && C3.l.a(this.f4929b, fVar.f4929b);
    }

    public final int hashCode() {
        AbstractC0944b abstractC0944b = this.f4928a;
        return this.f4929b.hashCode() + ((abstractC0944b == null ? 0 : abstractC0944b.hashCode()) * 31);
    }

    public final String toString() {
        return "Error(painter=" + this.f4928a + ", result=" + this.f4929b + ')';
    }
}
