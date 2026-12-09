package N3;

import C.A0;
import java.util.concurrent.CancellationException;
import s3.AbstractC1485a;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class i0 extends AbstractC1485a implements Y {

    /* renamed from: o, reason: collision with root package name */
    public static final i0 f6075o = new AbstractC1485a(C0414t.f6098o);

    @Override // N3.Y
    public final H B(B3.c cVar) {
        return j0.f6078n;
    }

    @Override // N3.Y
    public final CancellationException C() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // N3.Y
    public final InterfaceC0406k H(f0 f0Var) {
        return j0.f6078n;
    }

    @Override // N3.Y
    public final Object Q(InterfaceC1488d interfaceC1488d) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // N3.Y
    public final boolean b() {
        return true;
    }

    @Override // N3.Y
    public final void c(CancellationException cancellationException) {
    }

    @Override // N3.Y
    public final H j(boolean z4, boolean z5, A0 a02) {
        return j0.f6078n;
    }

    @Override // N3.Y
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }
}
