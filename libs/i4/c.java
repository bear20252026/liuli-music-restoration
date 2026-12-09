package i4;

import B1.n;
import e4.C0690b;
import java.io.IOException;
import java.net.ProtocolException;
import r4.C1392h;
import r4.H;
import r4.p;

/* loaded from: classes.dex */
public final class c extends p {

    /* renamed from: o, reason: collision with root package name */
    public final long f10151o;

    /* renamed from: p, reason: collision with root package name */
    public long f10152p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f10153q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f10154r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f10155s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ n f10156t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(n nVar, H h5, long j5) {
        super(h5);
        C3.l.f(h5, "delegate");
        this.f10156t = nVar;
        this.f10151o = j5;
        this.f10153q = true;
        if (j5 == 0) {
            b(null);
        }
    }

    @Override // r4.p, r4.H
    public final long G(C1392h c1392h, long j5) {
        C3.l.f(c1392h, "sink");
        if (!(!this.f10155s)) {
            throw new IllegalStateException("closed".toString());
        }
        try {
            long G4 = this.f14172n.G(c1392h, j5);
            if (this.f10153q) {
                this.f10153q = false;
                n nVar = this.f10156t;
                C0690b c0690b = (C0690b) nVar.f409d;
                h hVar = (h) nVar.f408c;
                c0690b.getClass();
                C3.l.f(hVar, "call");
            }
            if (G4 == -1) {
                b(null);
                return -1L;
            }
            long j6 = this.f10152p + G4;
            long j7 = this.f10151o;
            if (j7 == -1 || j6 <= j7) {
                this.f10152p = j6;
                if (j6 == j7) {
                    b(null);
                }
                return G4;
            }
            throw new ProtocolException("expected " + j7 + " bytes but received " + j6);
        } catch (IOException e5) {
            throw b(e5);
        }
    }

    public final IOException b(IOException iOException) {
        if (this.f10154r) {
            return iOException;
        }
        this.f10154r = true;
        n nVar = this.f10156t;
        if (iOException == null && this.f10153q) {
            this.f10153q = false;
            ((C0690b) nVar.f409d).getClass();
            C3.l.f((h) nVar.f408c, "call");
        }
        return nVar.i(true, false, iOException);
    }

    @Override // r4.p, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f10155s) {
            return;
        }
        this.f10155s = true;
        try {
            super.close();
            b(null);
        } catch (IOException e5) {
            throw b(e5);
        }
    }
}
