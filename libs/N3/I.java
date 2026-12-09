package N3;

import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class I extends b0 {

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f6021r;

    /* renamed from: s, reason: collision with root package name */
    public final Object f6022s;

    public /* synthetic */ I(int i5, Object obj) {
        this.f6021r = i5;
        this.f6022s = obj;
    }

    @Override // N3.b0
    public final boolean k() {
        switch (this.f6021r) {
            case 0:
                return false;
            case 1:
                return false;
            default:
                return false;
        }
    }

    @Override // N3.b0
    public final void l(Throwable th) {
        switch (this.f6021r) {
            case 0:
                ((H) this.f6022s).a();
                return;
            case 1:
                ((B3.c) this.f6022s).invoke(th);
                return;
            default:
                ((InterfaceC1488d) this.f6022s).resumeWith(o3.z.f13166a);
                return;
        }
    }
}
