package s0;

import java.util.concurrent.CancellationException;

/* renamed from: s0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1475j extends CancellationException {
    public C1475j(long j5) {
        super("Timed out waiting for " + j5 + " ms");
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(AbstractC1480o.f14636b);
        return this;
    }
}
