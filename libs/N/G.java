package N;

/* loaded from: classes.dex */
public final class G implements z0 {

    /* renamed from: n, reason: collision with root package name */
    public final B3.c f5505n;

    /* renamed from: o, reason: collision with root package name */
    public H f5506o;

    public G(B3.c cVar) {
        this.f5505n = cVar;
    }

    @Override // N.z0
    public final void a() {
        this.f5506o = (H) this.f5505n.invoke(C0346d.f5617h);
    }

    @Override // N.z0
    public final void b() {
    }

    @Override // N.z0
    public final void d() {
        H h5 = this.f5506o;
        if (h5 != null) {
            h5.a();
        }
        this.f5506o = null;
    }
}
