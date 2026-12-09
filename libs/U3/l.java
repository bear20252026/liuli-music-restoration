package U3;

import N3.AbstractC0413s;
import S3.n;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class l extends AbstractC0413s {

    /* renamed from: p, reason: collision with root package name */
    public static final l f7313p = new AbstractC0413s();

    @Override // N3.AbstractC0413s
    public final void S(InterfaceC1493i interfaceC1493i, Runnable runnable) {
        e.f7301q.f7303p.c(runnable, true, false);
    }

    @Override // N3.AbstractC0413s
    public final void T(InterfaceC1493i interfaceC1493i, Runnable runnable) {
        e.f7301q.f7303p.c(runnable, true, true);
    }

    @Override // N3.AbstractC0413s
    public final AbstractC0413s V(int i5, String str) {
        S3.a.c(i5);
        return i5 >= k.f7310d ? str != null ? new n(this, str) : this : super.V(i5, str);
    }

    @Override // N3.AbstractC0413s
    public final String toString() {
        return "Dispatchers.IO";
    }
}
