package M2;

import r4.InterfaceC1394j;
import r4.u;

/* loaded from: classes.dex */
public final class p extends n {

    /* renamed from: n, reason: collision with root package name */
    public final E3.a f5452n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f5453o;

    /* renamed from: p, reason: collision with root package name */
    public final InterfaceC1394j f5454p;

    public p(InterfaceC1394j interfaceC1394j, E3.a aVar) {
        this.f5452n = aVar;
        this.f5454p = interfaceC1394j;
    }

    @Override // M2.n, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f5453o = true;
        InterfaceC1394j interfaceC1394j = this.f5454p;
        if (interfaceC1394j != null) {
            Z2.e.a(interfaceC1394j);
        }
    }

    @Override // M2.n
    public final E3.a g() {
        return this.f5452n;
    }

    @Override // M2.n
    public final synchronized InterfaceC1394j i() {
        InterfaceC1394j interfaceC1394j;
        try {
            if (!(!this.f5453o)) {
                throw new IllegalStateException("closed".toString());
            }
            interfaceC1394j = this.f5454p;
            if (interfaceC1394j == null) {
                u uVar = r4.n.f14170a;
                C3.l.c(null);
                uVar.l(null);
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return interfaceC1394j;
    }
}
