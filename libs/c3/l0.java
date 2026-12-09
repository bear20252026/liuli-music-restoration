package c3;

/* loaded from: classes.dex */
public final class l0 extends AbstractC0586O {

    /* renamed from: v, reason: collision with root package name */
    public static final Object[] f8886v;

    /* renamed from: w, reason: collision with root package name */
    public static final l0 f8887w;

    /* renamed from: q, reason: collision with root package name */
    public final transient Object[] f8888q;

    /* renamed from: r, reason: collision with root package name */
    public final transient int f8889r;

    /* renamed from: s, reason: collision with root package name */
    public final transient Object[] f8890s;

    /* renamed from: t, reason: collision with root package name */
    public final transient int f8891t;

    /* renamed from: u, reason: collision with root package name */
    public final transient int f8892u;

    static {
        Object[] objArr = new Object[0];
        f8886v = objArr;
        f8887w = new l0(0, 0, 0, objArr, objArr);
    }

    public l0(int i5, int i6, int i7, Object[] objArr, Object[] objArr2) {
        this.f8888q = objArr;
        this.f8889r = i5;
        this.f8890s = objArr2;
        this.f8891t = i6;
        this.f8892u = i7;
    }

    @Override // c3.AbstractC0577F
    public final int c(int i5, Object[] objArr) {
        Object[] objArr2 = this.f8888q;
        int i6 = this.f8892u;
        System.arraycopy(objArr2, 0, objArr, i5, i6);
        return i5 + i6;
    }

    @Override // c3.AbstractC0577F, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f8890s;
            if (objArr.length != 0) {
                int u4 = AbstractC0614r.u(obj);
                while (true) {
                    int i5 = u4 & this.f8891t;
                    Object obj2 = objArr[i5];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    u4 = i5 + 1;
                }
            }
        }
        return false;
    }

    @Override // c3.AbstractC0577F
    public final Object[] d() {
        return this.f8888q;
    }

    @Override // c3.AbstractC0577F
    public final int e() {
        return this.f8892u;
    }

    @Override // c3.AbstractC0577F
    public final int f() {
        return 0;
    }

    @Override // c3.AbstractC0577F
    public final boolean g() {
        return false;
    }

    @Override // c3.AbstractC0577F
    /* renamed from: h */
    public final u0 iterator() {
        return a().listIterator(0);
    }

    @Override // c3.AbstractC0586O, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f8889r;
    }

    @Override // c3.AbstractC0586O
    public final AbstractC0582K l() {
        return AbstractC0582K.i(this.f8892u, this.f8888q);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f8892u;
    }
}
