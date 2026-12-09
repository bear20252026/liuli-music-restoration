package K1;

/* loaded from: classes.dex */
public final /* synthetic */ class I implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f4363n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ N f4364o;

    public /* synthetic */ I(N n5, int i5) {
        this.f4363n = i5;
        this.f4364o = n5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4363n) {
            case 0:
                this.f4364o.f4403U = true;
                return;
            case 1:
                this.f4364o.v();
                return;
            default:
                N n5 = this.f4364o;
                if (n5.f4409a0) {
                    return;
                }
                InterfaceC0317x interfaceC0317x = n5.f4389E;
                interfaceC0317x.getClass();
                interfaceC0317x.b(n5);
                return;
        }
    }
}
