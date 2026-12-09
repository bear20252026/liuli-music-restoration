package k4;

import C3.l;
import F1.Q;
import K3.o;
import K3.v;
import e4.q;
import e4.s;
import e4.x;
import f1.AbstractC0703a;
import i4.j;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import r4.C1392h;

/* loaded from: classes.dex */
public final class c extends a {

    /* renamed from: q, reason: collision with root package name */
    public final s f10982q;

    /* renamed from: r, reason: collision with root package name */
    public long f10983r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f10984s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ g f10985t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, s sVar) {
        super(gVar);
        l.f(sVar, "url");
        this.f10985t = gVar;
        this.f10982q = sVar;
        this.f10983r = -1L;
        this.f10984s = true;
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
        if (!this.f10984s) {
            return -1L;
        }
        long j6 = this.f10983r;
        g gVar = this.f10985t;
        if (j6 == 0 || j6 == -1) {
            if (j6 != -1) {
                gVar.f10992a.r();
            }
            try {
                this.f10983r = gVar.f10992a.N();
                String obj = o.N0(gVar.f10992a.r()).toString();
                if (this.f10983r < 0 || (obj.length() > 0 && !v.g0(false, obj, ";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f10983r + obj + '\"');
                }
                if (this.f10983r == 0) {
                    this.f10984s = false;
                    gVar.f10998g = ((Q) gVar.f10997f).q();
                    x xVar = (x) gVar.f10995d;
                    l.c(xVar);
                    q qVar = (q) gVar.f10998g;
                    l.c(qVar);
                    j4.e.b(xVar.f9490w, this.f10982q, qVar);
                    b();
                }
                if (!this.f10984s) {
                    return -1L;
                }
            } catch (NumberFormatException e5) {
                throw new ProtocolException(e5.getMessage());
            }
        }
        long G4 = super.G(c1392h, Math.min(j5, this.f10983r));
        if (G4 != -1) {
            this.f10983r -= G4;
            return G4;
        }
        ((j) gVar.f10996e).k();
        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
        b();
        throw protocolException;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f10977o) {
            return;
        }
        if (this.f10984s && !f4.b.h(this, TimeUnit.MILLISECONDS)) {
            ((j) this.f10985t.f10996e).k();
            b();
        }
        this.f10977o = true;
    }
}
