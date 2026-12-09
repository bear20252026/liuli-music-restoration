package a4;

/* loaded from: classes.dex */
public final class P implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public final W3.a f8083a = f0.f8120a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f8084b = new a0(f0.f8121b);

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        if (cVar.j()) {
            return cVar.u(this.f8083a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && P.class == obj.getClass() && C3.l.a(this.f8083a, ((P) obj).f8083a);
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return this.f8084b;
    }

    public final int hashCode() {
        return this.f8083a.hashCode();
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        C3.l.f(dVar, "encoder");
        if (obj != null) {
            dVar.e(this.f8083a, obj);
        } else {
            dVar.d();
        }
    }
}
