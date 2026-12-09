package m1;

/* renamed from: m1.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1054o implements InterfaceC1053n {

    /* renamed from: n, reason: collision with root package name */
    public final int f11857n;

    /* renamed from: o, reason: collision with root package name */
    public int f11858o = -1;

    /* renamed from: p, reason: collision with root package name */
    public int f11859p = -1;

    public C1054o(int i5) {
        this.f11857n = i5;
    }

    @Override // m1.InterfaceC1053n
    public final Object e() {
        return this;
    }

    @Override // m1.InterfaceC1053n
    public final boolean i(CharSequence charSequence, int i5, int i6, C1059t c1059t) {
        int i7 = this.f11857n;
        if (i5 > i7 || i7 >= i6) {
            return i6 <= i7;
        }
        this.f11858o = i5;
        this.f11859p = i6;
        return false;
    }
}
