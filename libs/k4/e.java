package k4;

import C3.l;
import r4.C1392h;
import r4.F;
import r4.J;
import r4.q;

/* loaded from: classes.dex */
public final class e implements F {

    /* renamed from: n, reason: collision with root package name */
    public final q f10988n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f10989o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ g f10990p;

    public e(g gVar) {
        this.f10990p = gVar;
        this.f10988n = new q(gVar.f10993b.a());
    }

    @Override // r4.F
    public final J a() {
        return this.f10988n;
    }

    @Override // r4.F, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f10989o) {
            return;
        }
        this.f10989o = true;
        g gVar = this.f10990p;
        gVar.getClass();
        q qVar = this.f10988n;
        J j5 = qVar.f14173e;
        qVar.f14173e = J.f14128d;
        j5.a();
        j5.b();
        gVar.f10994c = 3;
    }

    @Override // r4.F
    public final void e(C1392h c1392h, long j5) {
        l.f(c1392h, "source");
        if (!(!this.f10989o)) {
            throw new IllegalStateException("closed".toString());
        }
        f4.b.c(c1392h.f14154o, 0L, j5);
        this.f10990p.f10993b.e(c1392h, j5);
    }

    @Override // r4.F, java.io.Flushable
    public final void flush() {
        if (this.f10989o) {
            return;
        }
        this.f10990p.f10993b.flush();
    }
}
