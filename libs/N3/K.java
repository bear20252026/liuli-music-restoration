package N3;

/* loaded from: classes.dex */
public final class K extends M {

    /* renamed from: p, reason: collision with root package name */
    public final InterfaceC0401f f6024p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ O f6025q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(O o5, long j5, C0403h c0403h) {
        super(j5);
        this.f6025q = o5;
        this.f6024p = c0403h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6024p.e(this.f6025q);
    }

    @Override // N3.M
    public final String toString() {
        return super.toString() + this.f6024p;
    }
}
