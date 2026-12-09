package G;

import C.AbstractC0073f0;

/* loaded from: classes.dex */
public final class r implements InterfaceC0181j {

    /* renamed from: b, reason: collision with root package name */
    public static final r f2649b = new r(0);

    /* renamed from: c, reason: collision with root package name */
    public static final r f2650c = new r(1);

    /* renamed from: d, reason: collision with root package name */
    public static final C0188q f2651d = new C0188q(0);

    /* renamed from: e, reason: collision with root package name */
    public static final C0188q f2652e = new C0188q(1);

    /* renamed from: f, reason: collision with root package name */
    public static final C0188q f2653f = new C0188q(2);

    /* renamed from: g, reason: collision with root package name */
    public static final C0188q f2654g = new C0188q(3);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2655a;

    public /* synthetic */ r(int i5) {
        this.f2655a = i5;
    }

    @Override // G.InterfaceC0181j
    public long a(C0185n c0185n, int i5) {
        switch (this.f2655a) {
            case 0:
                String str = ((H0.G) c0185n.f2640e).f2836a.f2826a.f2873a;
                return J2.a.w(AbstractC0073f0.o(str, i5), AbstractC0073f0.n(str, i5));
            default:
                return ((H0.G) c0185n.f2640e).k(i5);
        }
    }
}
