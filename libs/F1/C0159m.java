package F1;

/* renamed from: F1.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0159m {

    /* renamed from: a, reason: collision with root package name */
    public boolean f2445a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2446b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2447c;

    public final C0160n a() {
        if (this.f2445a || !(this.f2446b || this.f2447c)) {
            return new C0160n(this);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
    }
}
