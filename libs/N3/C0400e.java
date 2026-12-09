package N3;

/* renamed from: N3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0400e implements k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6058a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f6059b;

    public /* synthetic */ C0400e(int i5, Object obj) {
        this.f6058a = i5;
        this.f6059b = obj;
    }

    public final void a(Throwable th) {
        switch (this.f6058a) {
            case 0:
                ((B3.c) this.f6059b).invoke(th);
                return;
            default:
                ((H) this.f6059b).a();
                return;
        }
    }

    public final String toString() {
        switch (this.f6058a) {
            case 0:
                return "CancelHandler.UserSupplied[" + ((B3.c) this.f6059b).getClass().getSimpleName() + '@' + AbstractC0419y.k(this) + ']';
            default:
                return "DisposeOnCancel[" + ((H) this.f6059b) + ']';
        }
    }
}
