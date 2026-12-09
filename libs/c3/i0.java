package c3;

/* loaded from: classes.dex */
public final class i0 extends AbstractC0586O {

    /* renamed from: q, reason: collision with root package name */
    public final transient AbstractC0584M f8870q;

    /* renamed from: r, reason: collision with root package name */
    public final transient AbstractC0582K f8871r;

    public i0(AbstractC0584M abstractC0584M, j0 j0Var) {
        this.f8870q = abstractC0584M;
        this.f8871r = j0Var;
    }

    @Override // c3.AbstractC0586O, c3.AbstractC0577F
    public final AbstractC0582K a() {
        return this.f8871r;
    }

    @Override // c3.AbstractC0577F
    public final int c(int i5, Object[] objArr) {
        return this.f8871r.c(i5, objArr);
    }

    @Override // c3.AbstractC0577F, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f8870q.get(obj) != null;
    }

    @Override // c3.AbstractC0577F
    public final boolean g() {
        return true;
    }

    @Override // c3.AbstractC0577F
    /* renamed from: h */
    public final u0 iterator() {
        return this.f8871r.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f8870q.size();
    }
}
