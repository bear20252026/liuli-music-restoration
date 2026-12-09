package G;

/* renamed from: G.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0183l implements W0.x {

    /* renamed from: a, reason: collision with root package name */
    public final Z.c f2633a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0184m f2634b;

    /* renamed from: c, reason: collision with root package name */
    public long f2635c = 0;

    public C0183l(Z.c cVar, InterfaceC0184m interfaceC0184m) {
        this.f2633a = cVar;
        this.f2634b = interfaceC0184m;
    }

    @Override // W0.x
    public final long a(T0.i iVar, long j5, T0.k kVar, long j6) {
        long a5 = this.f2634b.a();
        if (!e3.d.P(a5)) {
            a5 = this.f2635c;
        }
        this.f2635c = a5;
        return T0.h.c(T0.h.c(m4.l.a(iVar.f7200a, iVar.f7201b), m4.l.H(a5)), this.f2633a.a(j6, 0L, kVar));
    }
}
