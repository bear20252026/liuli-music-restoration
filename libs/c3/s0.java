package c3;

/* loaded from: classes.dex */
public final class s0 extends AbstractC0586O {

    /* renamed from: q, reason: collision with root package name */
    public final transient Object f8910q;

    public s0(Object obj) {
        obj.getClass();
        this.f8910q = obj;
    }

    @Override // c3.AbstractC0586O, c3.AbstractC0577F
    public final AbstractC0582K a() {
        return AbstractC0582K.p(this.f8910q);
    }

    @Override // c3.AbstractC0577F
    public final int c(int i5, Object[] objArr) {
        objArr[i5] = this.f8910q;
        return i5 + 1;
    }

    @Override // c3.AbstractC0577F, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f8910q.equals(obj);
    }

    @Override // c3.AbstractC0577F
    public final boolean g() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [c3.u0, c3.S, java.lang.Object] */
    @Override // c3.AbstractC0577F
    /* renamed from: h */
    public final u0 iterator() {
        ?? obj = new Object();
        obj.f8823n = this.f8910q;
        return obj;
    }

    @Override // c3.AbstractC0586O, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f8910q.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f8910q.toString() + ']';
    }
}
