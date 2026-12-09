package k4;

import C3.l;
import r4.C1392h;
import r4.F;
import r4.InterfaceC1393i;
import r4.J;
import r4.q;

/* loaded from: classes.dex */
public final class b implements F {

    /* renamed from: n, reason: collision with root package name */
    public final q f10979n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f10980o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ g f10981p;

    public b(g gVar) {
        this.f10981p = gVar;
        this.f10979n = new q(gVar.f10993b.a());
    }

    @Override // r4.F
    public final J a() {
        return this.f10979n;
    }

    @Override // r4.F, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f10980o) {
            return;
        }
        this.f10980o = true;
        this.f10981p.f10993b.K("0\r\n\r\n");
        g gVar = this.f10981p;
        q qVar = this.f10979n;
        gVar.getClass();
        J j5 = qVar.f14173e;
        qVar.f14173e = J.f14128d;
        j5.a();
        j5.b();
        this.f10981p.f10994c = 3;
    }

    @Override // r4.F
    public final void e(C1392h c1392h, long j5) {
        l.f(c1392h, "source");
        if (!(!this.f10980o)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j5 == 0) {
            return;
        }
        g gVar = this.f10981p;
        gVar.f10993b.h(j5);
        InterfaceC1393i interfaceC1393i = gVar.f10993b;
        interfaceC1393i.K("\r\n");
        interfaceC1393i.e(c1392h, j5);
        interfaceC1393i.K("\r\n");
    }

    @Override // r4.F, java.io.Flushable
    public final synchronized void flush() {
        if (this.f10980o) {
            return;
        }
        this.f10981p.f10993b.flush();
    }
}
