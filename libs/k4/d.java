package k4;

import C3.l;
import f1.AbstractC0703a;
import i4.j;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import r4.C1392h;

/* loaded from: classes.dex */
public final class d extends a {

    /* renamed from: q, reason: collision with root package name */
    public long f10986q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ g f10987r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, long j5) {
        super(gVar);
        this.f10987r = gVar;
        this.f10986q = j5;
        if (j5 == 0) {
            b();
        }
    }

    @Override // k4.a, r4.H
    public final long G(C1392h c1392h, long j5) {
        l.f(c1392h, "sink");
        if (j5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.f(j5, "byteCount < 0: ").toString());
        }
        if (!(!this.f10977o)) {
            throw new IllegalStateException("closed".toString());
        }
        long j6 = this.f10986q;
        if (j6 == 0) {
            return -1L;
        }
        long G4 = super.G(c1392h, Math.min(j6, j5));
        if (G4 == -1) {
            ((j) this.f10987r.f10996e).k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            b();
            throw protocolException;
        }
        long j7 = this.f10986q - G4;
        this.f10986q = j7;
        if (j7 == 0) {
            b();
        }
        return G4;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f10977o) {
            return;
        }
        if (this.f10986q != 0 && !f4.b.h(this, TimeUnit.MILLISECONDS)) {
            ((j) this.f10987r.f10996e).k();
            b();
        }
        this.f10977o = true;
    }
}
