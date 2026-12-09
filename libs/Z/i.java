package Z;

import B1.s;

/* loaded from: classes.dex */
public final class i implements o {

    /* renamed from: b, reason: collision with root package name */
    public final o f7928b;

    /* renamed from: c, reason: collision with root package name */
    public final o f7929c;

    public i(o oVar, o oVar2) {
        this.f7928b = oVar;
        this.f7929c = oVar2;
    }

    @Override // Z.o
    public final Object a(Object obj, B3.e eVar) {
        return this.f7929c.a(this.f7928b.a(obj, eVar), eVar);
    }

    @Override // Z.o
    public final boolean d(B3.c cVar) {
        return this.f7928b.d(cVar) && this.f7929c.d(cVar);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (C3.l.a(this.f7928b, iVar.f7928b) && C3.l.a(this.f7929c, iVar.f7929c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f7929c.hashCode() * 31) + this.f7928b.hashCode();
    }

    public final String toString() {
        return s.k(new StringBuilder("["), (String) a("", h.f7927o), ']');
    }
}
