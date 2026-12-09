package L2;

import l0.AbstractC0944b;

/* loaded from: classes.dex */
public final class h extends i {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0944b f4931a;

    /* renamed from: b, reason: collision with root package name */
    public final V2.p f4932b;

    public h(AbstractC0944b abstractC0944b, V2.p pVar) {
        this.f4931a = abstractC0944b;
        this.f4932b = pVar;
    }

    @Override // L2.i
    public final AbstractC0944b a() {
        return this.f4931a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return C3.l.a(this.f4931a, hVar.f4931a) && C3.l.a(this.f4932b, hVar.f4932b);
    }

    public final int hashCode() {
        return this.f4932b.hashCode() + (this.f4931a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(painter=" + this.f4931a + ", result=" + this.f4932b + ')';
    }
}
