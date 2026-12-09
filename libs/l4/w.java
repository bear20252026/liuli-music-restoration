package l4;

import java.io.IOException;
import java.net.SocketTimeoutException;
import r4.C1389e;

/* loaded from: classes.dex */
public final class w extends C1389e {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ x f11507m;

    public w(x xVar) {
        this.f11507m = xVar;
    }

    @Override // r4.C1389e
    public final IOException j(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // r4.C1389e
    public final void k() {
        this.f11507m.e(9);
        p pVar = this.f11507m.f11509b;
        synchronized (pVar) {
            long j5 = pVar.f11455C;
            long j6 = pVar.f11454B;
            if (j5 < j6) {
                return;
            }
            pVar.f11454B = j6 + 1;
            pVar.f11456D = System.nanoTime() + 1000000000;
            pVar.f11473v.c(new h4.b(B1.s.l(new StringBuilder(), pVar.f11468q, " ping"), pVar, 2), 0L);
        }
    }

    public final void l() {
        if (i()) {
            throw j(null);
        }
    }
}
