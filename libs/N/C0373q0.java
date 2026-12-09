package N;

/* renamed from: N.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0373q0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0371p0 f5706a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5707b;

    /* renamed from: c, reason: collision with root package name */
    public final L0 f5708c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f5709d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f5710e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f5711f = true;

    public C0373q0(AbstractC0371p0 abstractC0371p0, Object obj, boolean z4, L0 l02, boolean z5) {
        this.f5706a = abstractC0371p0;
        this.f5707b = z4;
        this.f5708c = l02;
        this.f5709d = z5;
        this.f5710e = obj;
    }

    public final Object a() {
        if (this.f5707b) {
            return null;
        }
        Object obj = this.f5710e;
        if (obj != null) {
            return obj;
        }
        C0346d.z("Unexpected form of a provided value");
        throw null;
    }
}
