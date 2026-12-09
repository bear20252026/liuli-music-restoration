package q;

/* loaded from: classes.dex */
public final class E0 extends Z.n implements y0.l0 {

    /* renamed from: A, reason: collision with root package name */
    public H0 f13681A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f13682B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f13683C;

    @Override // y0.l0
    public final void C(F0.i iVar) {
        F0.s.g(iVar);
        F0.g gVar = new F0.g(new D0(this, 0), new D0(this, 1), this.f13682B);
        if (this.f13683C) {
            F0.t tVar = F0.p.f2204p;
            I3.d dVar = F0.s.f2218a[11];
            tVar.a(iVar, gVar);
        } else {
            F0.t tVar2 = F0.p.f2203o;
            I3.d dVar2 = F0.s.f2218a[10];
            tVar2.a(iVar, gVar);
        }
    }
}
