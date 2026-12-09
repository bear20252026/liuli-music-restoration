package Q3;

/* loaded from: classes.dex */
public final class K implements J {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6786a;

    @Override // Q3.J
    public final InterfaceC0444e a(R3.D d5) {
        switch (this.f6786a) {
            case 0:
                H h5 = H.f6780n;
                return new C0446g();
            default:
                return new C0446g(new M(d5, null));
        }
    }

    public final String toString() {
        switch (this.f6786a) {
            case 0:
                return "SharingStarted.Eagerly";
            default:
                return "SharingStarted.Lazily";
        }
    }
}
