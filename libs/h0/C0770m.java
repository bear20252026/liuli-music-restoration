package h0;

/* renamed from: h0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0770m implements InterfaceC0766i {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f9839n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0774q f9840o;

    public /* synthetic */ C0770m(C0774q c0774q, int i5) {
        this.f9839n = i5;
        this.f9840o = c0774q;
    }

    @Override // h0.InterfaceC0766i
    public final double g(double d5) {
        switch (this.f9839n) {
            case 0:
                return m4.d.o(this.f9840o.f9855k.g(d5), r0.f9849e, r0.f9850f);
            default:
                return this.f9840o.f9858n.g(m4.d.o(d5, r0.f9849e, r0.f9850f));
        }
    }
}
