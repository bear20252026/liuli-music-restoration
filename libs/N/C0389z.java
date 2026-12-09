package N;

/* renamed from: N.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0389z extends AbstractC0371p0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5814b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final Object f5815c;

    public C0389z(B3.a aVar, L0 l02) {
        super(aVar);
        this.f5815c = l02;
    }

    @Override // N.AbstractC0371p0
    public final C0373q0 a(Object obj) {
        switch (this.f5814b) {
            case 0:
                return new C0373q0(this, obj, obj == null, null, true);
            default:
                return new C0373q0(this, obj, obj == null, (L0) this.f5815c, true);
        }
    }

    @Override // N.AbstractC0371p0
    public X0 b() {
        switch (this.f5814b) {
            case 0:
                return (A) this.f5815c;
            default:
                return super.b();
        }
    }

    public C0389z() {
        super(C0340a.f5601q);
        this.f5815c = new A();
    }
}
