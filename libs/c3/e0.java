package c3;

/* loaded from: classes.dex */
public final class e0 extends AbstractC0575D {

    /* renamed from: v, reason: collision with root package name */
    public static final e0 f8852v = new e0();

    /* renamed from: q, reason: collision with root package name */
    public final transient Object f8853q;

    /* renamed from: r, reason: collision with root package name */
    public final transient Object[] f8854r;

    /* renamed from: s, reason: collision with root package name */
    public final transient int f8855s;

    /* renamed from: t, reason: collision with root package name */
    public final transient int f8856t;

    /* renamed from: u, reason: collision with root package name */
    public final transient e0 f8857u;

    public e0() {
        this.f8853q = null;
        this.f8854r = new Object[0];
        this.f8855s = 0;
        this.f8856t = 0;
        this.f8857u = this;
    }

    @Override // c3.AbstractC0584M
    public final h0 b() {
        return new h0(this, this.f8854r, this.f8855s, this.f8856t);
    }

    @Override // c3.AbstractC0584M
    public final i0 d() {
        return new i0(this, new j0(this.f8854r, this.f8855s, this.f8856t));
    }

    @Override // c3.AbstractC0584M, java.util.Map
    public final Object get(Object obj) {
        Object i5 = k0.i(this.f8853q, this.f8854r, this.f8856t, this.f8855s, obj);
        if (i5 == null) {
            return null;
        }
        return i5;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f8856t;
    }

    public e0(int i5, Object[] objArr) {
        this.f8854r = objArr;
        this.f8856t = i5;
        this.f8855s = 0;
        int i6 = i5 >= 2 ? AbstractC0586O.i(i5) : 0;
        Object h5 = k0.h(objArr, i5, i6, 0);
        if (!(h5 instanceof Object[])) {
            this.f8853q = h5;
            Object h6 = k0.h(objArr, i5, i6, 1);
            if (!(h6 instanceof Object[])) {
                this.f8857u = new e0(h6, objArr, i5, this);
                return;
            }
            throw ((C0583L) ((Object[]) h6)[2]).a();
        }
        throw ((C0583L) ((Object[]) h5)[2]).a();
    }

    public e0(Object obj, Object[] objArr, int i5, e0 e0Var) {
        this.f8853q = obj;
        this.f8854r = objArr;
        this.f8855s = 1;
        this.f8856t = i5;
        this.f8857u = e0Var;
    }
}
