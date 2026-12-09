package S3;

import N3.A;
import N3.AbstractC0413s;
import N3.C0403h;
import N3.D;
import N3.H;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class n extends AbstractC0413s implements D {

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ D f7170p;

    /* renamed from: q, reason: collision with root package name */
    public final AbstractC0413s f7171q;

    /* renamed from: r, reason: collision with root package name */
    public final String f7172r;

    /* JADX WARN: Multi-variable type inference failed */
    public n(AbstractC0413s abstractC0413s, String str) {
        D d5 = abstractC0413s instanceof D ? (D) abstractC0413s : null;
        this.f7170p = d5 == null ? A.f6017a : d5;
        this.f7171q = abstractC0413s;
        this.f7172r = str;
    }

    @Override // N3.D
    public final H F(long j5, Runnable runnable, InterfaceC1493i interfaceC1493i) {
        return this.f7170p.F(j5, runnable, interfaceC1493i);
    }

    @Override // N3.AbstractC0413s
    public final void S(InterfaceC1493i interfaceC1493i, Runnable runnable) {
        this.f7171q.S(interfaceC1493i, runnable);
    }

    @Override // N3.AbstractC0413s
    public final void T(InterfaceC1493i interfaceC1493i, Runnable runnable) {
        this.f7171q.T(interfaceC1493i, runnable);
    }

    @Override // N3.AbstractC0413s
    public final boolean U(InterfaceC1493i interfaceC1493i) {
        return this.f7171q.U(interfaceC1493i);
    }

    @Override // N3.D
    public final void o(long j5, C0403h c0403h) {
        this.f7170p.o(j5, c0403h);
    }

    @Override // N3.AbstractC0413s
    public final String toString() {
        return this.f7172r;
    }
}
