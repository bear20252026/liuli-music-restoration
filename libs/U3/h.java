package U3;

import N3.Q;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public abstract class h extends Q {

    /* renamed from: p, reason: collision with root package name */
    public final c f7303p;

    public h(int i5, int i6, long j5, String str) {
        this.f7303p = new c(i5, i6, j5, str);
    }

    @Override // N3.AbstractC0413s
    public final void S(InterfaceC1493i interfaceC1493i, Runnable runnable) {
        c.f(this.f7303p, runnable, false, 6);
    }

    @Override // N3.AbstractC0413s
    public final void T(InterfaceC1493i interfaceC1493i, Runnable runnable) {
        c.f(this.f7303p, runnable, true, 2);
    }
}
