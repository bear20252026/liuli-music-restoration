package e4;

/* loaded from: classes.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public A f9304a;

    /* renamed from: b, reason: collision with root package name */
    public y f9305b;

    /* renamed from: d, reason: collision with root package name */
    public String f9307d;

    /* renamed from: e, reason: collision with root package name */
    public p f9308e;

    /* renamed from: g, reason: collision with root package name */
    public M2.n f9310g;

    /* renamed from: h, reason: collision with root package name */
    public D f9311h;

    /* renamed from: i, reason: collision with root package name */
    public D f9312i;

    /* renamed from: j, reason: collision with root package name */
    public D f9313j;

    /* renamed from: k, reason: collision with root package name */
    public long f9314k;

    /* renamed from: l, reason: collision with root package name */
    public long f9315l;

    /* renamed from: m, reason: collision with root package name */
    public B1.n f9316m;

    /* renamed from: c, reason: collision with root package name */
    public int f9306c = -1;

    /* renamed from: f, reason: collision with root package name */
    public L1.c f9309f = new L1.c(2);

    public static void b(D d5, String str) {
        if (d5 != null) {
            if (d5.f9324t != null) {
                throw new IllegalArgumentException(str.concat(".body != null").toString());
            }
            if (d5.f9325u != null) {
                throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
            }
            if (d5.f9326v != null) {
                throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
            }
            if (d5.f9327w != null) {
                throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
            }
        }
    }

    public final D a() {
        int i5 = this.f9306c;
        if (i5 < 0) {
            throw new IllegalStateException(("code < 0: " + this.f9306c).toString());
        }
        A a5 = this.f9304a;
        if (a5 == null) {
            throw new IllegalStateException("request == null".toString());
        }
        y yVar = this.f9305b;
        if (yVar == null) {
            throw new IllegalStateException("protocol == null".toString());
        }
        String str = this.f9307d;
        if (str != null) {
            return new D(a5, yVar, str, i5, this.f9308e, this.f9309f.i(), this.f9310g, this.f9311h, this.f9312i, this.f9313j, this.f9314k, this.f9315l, this.f9316m);
        }
        throw new IllegalStateException("message == null".toString());
    }
}
