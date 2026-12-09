package Q1;

/* renamed from: Q1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0432d implements C {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0434f f6587a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6588b;

    /* renamed from: c, reason: collision with root package name */
    public final long f6589c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final long f6590d;

    /* renamed from: e, reason: collision with root package name */
    public final long f6591e;

    /* renamed from: f, reason: collision with root package name */
    public final long f6592f;

    /* renamed from: g, reason: collision with root package name */
    public final long f6593g;

    public C0432d(InterfaceC0434f interfaceC0434f, long j5, long j6, long j7, long j8, long j9) {
        this.f6587a = interfaceC0434f;
        this.f6588b = j5;
        this.f6590d = j6;
        this.f6591e = j7;
        this.f6592f = j8;
        this.f6593g = j9;
    }

    @Override // Q1.C
    public final boolean g() {
        return true;
    }

    @Override // Q1.C
    public final B j(long j5) {
        D d5 = new D(j5, C0433e.a(this.f6587a.p(j5), this.f6589c, this.f6590d, this.f6591e, this.f6592f, this.f6593g));
        return new B(d5, d5);
    }

    @Override // Q1.C
    public final long l() {
        return this.f6588b;
    }
}
