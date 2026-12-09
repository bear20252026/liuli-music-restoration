package G;

import B2.C0042f;

/* renamed from: G.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0189s extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0185n f2656o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f2657p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f2658q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C0042f f2659r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ o3.g f2660s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0189s(C0185n c0185n, int i5, int i6, C0042f c0042f, o3.g gVar) {
        super(0);
        this.f2656o = c0185n;
        this.f2657p = i5;
        this.f2658q = i6;
        this.f2659r = c0042f;
        this.f2660s = gVar;
    }

    @Override // B3.a
    public final Object a() {
        int intValue = ((Number) this.f2660s.getValue()).intValue();
        C0042f c0042f = this.f2659r;
        boolean z4 = c0042f.f581o;
        boolean z5 = c0042f.j() == 1;
        C0185n c0185n = this.f2656o;
        H0.G g5 = (H0.G) c0185n.f2640e;
        int i5 = this.f2657p;
        long k5 = g5.k(i5);
        int i6 = H0.I.f2847c;
        int i7 = (int) (k5 >> 32);
        H0.G g6 = (H0.G) c0185n.f2640e;
        int e5 = g6.e(i7);
        H0.n nVar = g6.f2837b;
        if (e5 != intValue) {
            int i8 = nVar.f2901f;
            i7 = intValue >= i8 ? g6.h(i8 - 1) : g6.h(intValue);
        }
        int i9 = (int) (k5 & 4294967295L);
        if (g6.e(i9) != intValue) {
            int i10 = nVar.f2901f;
            i9 = intValue >= i10 ? g6.d(i10 - 1, false) : g6.d(intValue, false);
        }
        int i11 = this.f2658q;
        if (i7 == i11) {
            return c0185n.b(i9);
        }
        if (i9 == i11) {
            return c0185n.b(i7);
        }
        if (!(z4 ^ z5) ? i5 >= i7 : i5 > i9) {
            i7 = i9;
        }
        return c0185n.b(i7);
    }
}
