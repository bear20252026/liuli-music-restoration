package D1;

/* renamed from: D1.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0127l implements Y {

    /* renamed from: n, reason: collision with root package name */
    public final w0 f1624n;

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC0126k f1625o;

    /* renamed from: p, reason: collision with root package name */
    public AbstractC0120e f1626p;

    /* renamed from: q, reason: collision with root package name */
    public Y f1627q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f1628r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f1629s;

    public C0127l(InterfaceC0126k interfaceC0126k, x1.t tVar) {
        this.f1625o = interfaceC0126k;
        this.f1624n = new w0(tVar);
    }

    @Override // D1.Y
    public final void d(u1.Q q5) {
        Y y2 = this.f1627q;
        if (y2 != null) {
            y2.d(q5);
            q5 = this.f1627q.j();
        }
        this.f1624n.d(q5);
    }

    @Override // D1.Y
    public final u1.Q j() {
        Y y2 = this.f1627q;
        return y2 != null ? y2.j() : this.f1624n.f1747r;
    }

    @Override // D1.Y
    public final boolean k() {
        if (this.f1628r) {
            this.f1624n.getClass();
            return false;
        }
        Y y2 = this.f1627q;
        y2.getClass();
        return y2.k();
    }

    @Override // D1.Y
    public final long l() {
        if (this.f1628r) {
            return this.f1624n.l();
        }
        Y y2 = this.f1627q;
        y2.getClass();
        return y2.l();
    }
}
