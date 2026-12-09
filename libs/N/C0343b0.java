package N;

/* renamed from: N.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0343b0 implements InterfaceC0348e {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0348e f5605a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5606b;

    /* renamed from: c, reason: collision with root package name */
    public int f5607c;

    public C0343b0(InterfaceC0348e interfaceC0348e, int i5) {
        this.f5605a = interfaceC0348e;
        this.f5606b = i5;
    }

    @Override // N.InterfaceC0348e
    public final void a(int i5, Object obj) {
        this.f5605a.a(i5 + (this.f5607c == 0 ? this.f5606b : 0), obj);
    }

    @Override // N.InterfaceC0348e
    public final void b(Object obj) {
        this.f5607c++;
        this.f5605a.b(obj);
    }

    @Override // N.InterfaceC0348e
    public final void c(int i5, Object obj) {
        this.f5605a.c(i5 + (this.f5607c == 0 ? this.f5606b : 0), obj);
    }

    @Override // N.InterfaceC0348e
    public final void clear() {
        C0346d.y("Clear is not valid on OffsetApplier");
        throw null;
    }

    @Override // N.InterfaceC0348e
    public final void e(int i5, int i6, int i7) {
        int i8 = this.f5607c == 0 ? this.f5606b : 0;
        this.f5605a.e(i5 + i8, i6 + i8, i7);
    }

    @Override // N.InterfaceC0348e
    public final Object f() {
        return this.f5605a.f();
    }

    @Override // N.InterfaceC0348e
    public final void g(int i5, int i6) {
        this.f5605a.g(i5 + (this.f5607c == 0 ? this.f5606b : 0), i6);
    }

    @Override // N.InterfaceC0348e
    public final void h() {
        int i5 = this.f5607c;
        if (!(i5 > 0)) {
            C0346d.y("OffsetApplier up called with no corresponding down");
            throw null;
        }
        this.f5607c = i5 - 1;
        this.f5605a.h();
    }
}
