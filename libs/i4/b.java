package i4;

import B1.n;
import java.io.IOException;
import java.net.ProtocolException;
import r4.C1392h;
import r4.F;
import r4.o;

/* loaded from: classes.dex */
public final class b extends o {

    /* renamed from: o, reason: collision with root package name */
    public final long f10146o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f10147p;

    /* renamed from: q, reason: collision with root package name */
    public long f10148q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f10149r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ n f10150s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(n nVar, F f5, long j5) {
        super(f5);
        C3.l.f(f5, "delegate");
        this.f10150s = nVar;
        this.f10146o = j5;
    }

    public final IOException b(IOException iOException) {
        if (this.f10147p) {
            return iOException;
        }
        this.f10147p = true;
        return this.f10150s.i(false, true, iOException);
    }

    @Override // r4.o, r4.F, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f10149r) {
            return;
        }
        this.f10149r = true;
        long j5 = this.f10146o;
        if (j5 != -1 && this.f10148q != j5) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            super.close();
            b(null);
        } catch (IOException e5) {
            throw b(e5);
        }
    }

    @Override // r4.o, r4.F
    public final void e(C1392h c1392h, long j5) {
        C3.l.f(c1392h, "source");
        if (!(!this.f10149r)) {
            throw new IllegalStateException("closed".toString());
        }
        long j6 = this.f10146o;
        if (j6 == -1 || this.f10148q + j5 <= j6) {
            try {
                super.e(c1392h, j5);
                this.f10148q += j5;
                return;
            } catch (IOException e5) {
                throw b(e5);
            }
        }
        throw new ProtocolException("expected " + j6 + " bytes but received " + (this.f10148q + j5));
    }

    @Override // r4.o, r4.F, java.io.Flushable
    public final void flush() {
        try {
            super.flush();
        } catch (IOException e5) {
            throw b(e5);
        }
    }
}
