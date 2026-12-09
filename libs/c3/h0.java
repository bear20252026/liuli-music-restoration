package c3;

import java.util.Map;

/* loaded from: classes.dex */
public final class h0 extends AbstractC0586O {

    /* renamed from: q, reason: collision with root package name */
    public final transient AbstractC0584M f8864q;

    /* renamed from: r, reason: collision with root package name */
    public final transient Object[] f8865r;

    /* renamed from: s, reason: collision with root package name */
    public final transient int f8866s;

    /* renamed from: t, reason: collision with root package name */
    public final transient int f8867t;

    public h0(AbstractC0584M abstractC0584M, Object[] objArr, int i5, int i6) {
        this.f8864q = abstractC0584M;
        this.f8865r = objArr;
        this.f8866s = i5;
        this.f8867t = i6;
    }

    @Override // c3.AbstractC0577F
    public final int c(int i5, Object[] objArr) {
        return a().c(i5, objArr);
    }

    @Override // c3.AbstractC0577F, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        return value != null && value.equals(this.f8864q.get(key));
    }

    @Override // c3.AbstractC0577F
    public final boolean g() {
        return true;
    }

    @Override // c3.AbstractC0577F
    /* renamed from: h */
    public final u0 iterator() {
        return a().listIterator(0);
    }

    @Override // c3.AbstractC0586O
    public final AbstractC0582K l() {
        return new g0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f8867t;
    }
}
