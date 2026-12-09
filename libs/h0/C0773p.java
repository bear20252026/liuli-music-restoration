package h0;

/* renamed from: h0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0773p extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f9845o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0774q f9846p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0773p(C0774q c0774q, int i5) {
        super(1);
        this.f9845o = i5;
        this.f9846p = c0774q;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f9845o) {
            case 0:
                double doubleValue = ((Number) obj).doubleValue();
                return Double.valueOf(this.f9846p.f9858n.g(m4.d.o(doubleValue, r10.f9849e, r10.f9850f)));
            default:
                return Double.valueOf(m4.d.o(this.f9846p.f9855k.g(((Number) obj).doubleValue()), r10.f9849e, r10.f9850f));
        }
    }
}
